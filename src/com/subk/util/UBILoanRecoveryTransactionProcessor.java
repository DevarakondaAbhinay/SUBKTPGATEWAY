/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.UBILoanRecoveryDao;
import com.subk.form.UBILoanRecoveryForm;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class UBILoanRecoveryTransactionProcessor extends TransactionProcessor {

    String terminalId;
    UBILoanRecoveryForm loanForm;
    String cusAcNo;
    String customerId;

    public UBILoanRecoveryTransactionProcessor(UBILoanRecoveryForm loanForm) {
        super(loanForm);

    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }
        loanForm = (UBILoanRecoveryForm) transForm;
//        expDate = loanForm.getPublicKeyExpDate();
        custMobile = loanForm.getLoanAcNo();
        transAmt = loanForm.getTransAmount();
        cusAcNo = loanForm.getLoanAcNo();
        serviceType = Constants.UBI_LOAN_RECOVERY;



        //Code to set Flaot Flag
        floatFlag = Constants.DEC_FLOAT_FLAG;

        //Code to set Bank constants
        mti = "1200";
        logger.info("MTI:" + mti);
        procCode = "400000";
        logger.info("procCode:" + procCode);
//        if (mti == null || procCode == null) {
//            logger.info("Bank Constans are not defined");
//            status = "S5";
//            reason = "Bank Constans are not defined";
//            return false;
//        }

        return true;
    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }

        BCOTerminalDetailsDao terminalDao = null;
        UBILoanRecoveryDao loanDao = null;
        try {

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }


            //code to set Complete server url

            serverUrl = "http://" + serverUrl + UBILoanConstants.UBI_CR_DEMO_URL;
            logger.info("URL:" + serverUrl);

//            serverUrl = "http://" + serverUrl + FIGConstants.SB_FIG_DEMO_URL;
//            logger.info("URL:" + serverUrl);


            terminalDao = new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(Integer.valueOf(loanForm.getBcoID()))) {
                status = "S5";
                reason = "Bco terminal Details are not found";
                return false;
            }
            terminalId = terminalDao.getTerminalId();
            logger.info("terminalId:" + terminalId);
//            terminalLoc = terminalDao.getTerminalLocation();
//            logger.info("terminalLoc:" + terminalLoc);
//            agentID = terminalDao.getAgentId();
//            logger.info("agentID:" + agentID);
//            stateId = terminalDao.getStateId();
//            logger.info("stateId:" + stateId);
//            bcName = terminalDao.getBcName();
//            logger.info("bcName:" + bcName);
//            bcoPinCode = terminalDao.getPincode();
//            logger.info("bcoPinCode:" + bcoPinCode);

            if (terminalId == null) {
                status = "S5";
                reason = "Bco terminal data is null";
                return false;
            }

            loanDao = new UBILoanRecoveryDao();
            customerId = loanDao.getBankCustomerId(loanForm.getLoanAcNo());
            logger.info("BankCustomerId:" + customerId);

            if (customerId == null) {
                status = "S5";
                reason = loanDao.getReason();
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e);
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            if (terminalDao != null) {
                terminalDao.closeDBConnections();
            }
        }
    }

    @Override
    public boolean generateRRN() {
//        TransactionDao transDao = new TransactionDao();
        StanDao sDao = new StanDao();
        try {
            stan = sDao.getStan(bankId);
            logger.info("Stan:" + stan);
            rrn = new RRN_Formation().formRRN2(String.valueOf(stan));
            logger.info("RRN:" + rrn);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = "Unable to genearate RRN";
            return false;
        } finally {
            sDao.closeDBConnections();
        }
    }

    @Override
    public boolean saveTransDetails() {
        System.out.println("TransInprocess before TransID");
        logger.info("Thread ID :" + Thread.currentThread().getId());
        logger.info("Thread Name :" + Thread.currentThread().getName());

        TransactionValidator tValidator = new TransactionValidator();
        if (!tValidator.isTxnHaveproperTimegap(custMobile, bcoId)) {
            status = "S5";
            reason = tValidator.getReason();
            return false;
        }

        UBILoanRecoveryDao transDao = new UBILoanRecoveryDao();
//        transID = transDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, custMobile, serviceProvider, transStatus, channel, authType, remarks);
        transID = transDao.saveTransactionDetails(String.valueOf(stan), bcoId, Float.valueOf(transAmt), serviceType, custMobile, loanForm.getLoanRefNo(), transStatus, remarks, rrn, channel);

        logger.info("transID:" + transID);
        if (transID == 0) {
            logger.info("Inserting Transaction details failed:" + transDao.getReason());
            status = "S5";
            reason = transDao.getReason();
            return false;
        }
        return true;
    }

    @Override
    public boolean createServerRequest() {
        try {
            serverRequest = "<LoanRecovery>";
            if (mti != null) {
                serverRequest += "<" + FIGConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + FIGConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + FIGConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + FIGConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + FIGConstants.TRANSAMT + ">" + (transAmt == null ? null : Base64Coder.encodeString(transAmt)) + "</" + FIGConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + FIGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + FIGConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + FIGConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + FIGConstants.STAN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + FIGConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + FIGConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + FIGConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + FIGConstants.TERMINALID + ">";
            }

            if (cusAcNo != null) {
                serverRequest += "<" + FIGConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + FIGConstants.CUSTACCNO + ">";
            }

            if (customerId != null) {
                serverRequest += "<CustBankId>" + Base64Coder.encodeString(customerId) + "</CustBankId>";
            }





            serverRequest += "</LoanRecovery>";


            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean sendServerRequest() {
        try {
            logger.info("serverUrl:" + serverUrl);
//            logger.info("serverRequest:" + serverRequest);
            HttpRequestHandler httpRequest = new HttpRequestHandler();
            serverResponse = httpRequest.HttpRequestHandle(serverUrl, serverRequest);
            logger.info("Server Response:" + serverResponse);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean readSeverResponse() {
//        super.readSeverResponse();
        try {

            respProcCode = serverResponse.get(FIGConstants.PROCCODE) == null ? null : serverResponse.get(FIGConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCode);
            respTransAmt = serverResponse.get(FIGConstants.TRANSAMT) == null ? null : serverResponse.get(FIGConstants.TRANSAMT).toString();
            logger.info("respTransAmt:" + respTransAmt);
            respStan = serverResponse.get(FIGConstants.STAN) == null ? null : serverResponse.get(FIGConstants.STAN).toString();
            logger.info("respStan:" + respStan);
            respDatetime = serverResponse.get(FIGConstants.TRANSDATETIME) == null ? null : serverResponse.get(FIGConstants.TRANSDATETIME).toString();
            logger.info("respDatetime:" + respDatetime);
            respCode = serverResponse.get(FIGConstants.RESPCODE) == null ? null : serverResponse.get(FIGConstants.RESPCODE).toString();
            logger.info("respCode:" + respCode);
            respMti = serverResponse.get(FIGConstants.MTI) == null ? null : serverResponse.get(FIGConstants.MTI).toString();
            logger.info("respMti:" + respMti);
            balance = serverResponse.get(FIGConstants.BALANCE) == null ? null : serverResponse.get(FIGConstants.BALANCE).toString();
            logger.info("balance:" + balance);
            cusAcNo = serverResponse.get(FIGConstants.CUSTACCNO) == null ? null : serverResponse.get(FIGConstants.CUSTACCNO).toString();
            logger.info("cusAcNo:" + cusAcNo);




//            respCode="UNI9999";

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean saveResponseDetails() {
        UBILoanRecoveryDao transDao = new UBILoanRecoveryDao();
        try {
            if (respCode != null && respCode.equalsIgnoreCase("00")) {
                transStatus = "Success";
                transDao.updateRecoveryMaster(loanForm.getLoanRefNo(), "Y");
            }
            logger.info("Req Stan:" + stan);
            logger.info("Response Stan:" + respStan);

            return transDao.insertIsoResponseDetails(transID, custMobile, DstMobile, String.valueOf(stan), respProcCode,
                    field60, respCode, respTransAmt, balance, respMti, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetime, 0);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;

        } finally {
            transDao.closeDBConnections();
        }
    }

    @Override
    public boolean setFinalResponse() {
        if (!super.setFinalResponse()) {
            return false;
        }

        loanForm.setStatus(status);
        loanForm.setReason(reason);
        loanForm.setTransId(String.valueOf(transID));
        loanForm.setCusName(loanForm.getCusName());
        loanForm.setAccount_No(cusAcNo);
        loanForm.setBcoID(String.valueOf(bcoId));
        loanForm.setTransDatetime(transactionDatetime);
        loanForm.setStan(String.valueOf(stan));
        loanForm.setRrn(rrn);
        loanForm.setServicePro(serviceProvider);
        loanForm.setBalance(balance);
//        loanForm.setAgentId(agentID);
        loanForm.setTerminalId(terminalId);
//        loanForm.setTerminalLoc(terminalLoc);


        return true;
    }
}
