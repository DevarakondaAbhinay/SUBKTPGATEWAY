/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.FIG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import java.text.SimpleDateFormat;

/**
 *
 * @author Ramakrishna-IT
 */
public class SB_FIG_Ac_TransactionProcessor extends FIG_TransactionProcessor implements IReversalProcessor {

    String srcIINNo;
    String dstIINNo;
    long stanR;
    String rrnR;
    String ucidR;
    public String mtiR;
    String transactionDatetimeR;
    String respProcCodeR;
    String respTransAmtR;
    String respStanR;
    String respDatetimeR;
    String respCodeR;
    String respMtiR;
    String balanceR;

    public SB_FIG_Ac_TransactionProcessor(FIG_TransactionForm figForm) {
        super(figForm);
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();

//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }

        if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
            if (serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHWITHDRAWAL)) {
                if (!setReversalVariables() || !generateReversalRRN() || !saveReversalRequest()
                        || !createReversalRequest() || !sendReversalRequest() || !readReversalResponse() || !saveReversalResponse()) {
                    return;
                }
            }
        }


    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }
//        figForm = (FIG_TransactionForm) rootObject;
        encSKey = figForm.getSessionKey();
        expDate = figForm.getPublicKeyExpDate();
        cusAcNo = figForm.getAccount_No();
        dstAcNo = figForm.getDstAccNo();

        if("YES".equalsIgnoreCase(FloatChecking)){
            if (serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        }else{
            floatFlag=null;//No Float Update for FloatSkipper BCO's
        }


        mti = FIGConstants.SB_MTI;
        logger.info("MTI:" + mti);
        procCode = FIGConstants.SB_PROCODE.get(serviceType);
        logger.info("procCode:" + procCode);
        if (mti == null || procCode == null) {
            logger.info("Bank Constans are not defined");
            status = "S5";
            reason = "Bank Constans are not defined";
            return false;
        }


        return true;
    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }
        cusName = figForm.getCusName();
        try {
            serverUrl = "http://" + serverUrl + FIGConstants.SB_FIG_Ac_DEMO_URL;
            logger.info("URL:" + serverUrl);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e);
            status = "S5";
            reason = e.getMessage();
            return false;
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
            reason = e.getMessage();
            return false;
        } finally {
            sDao.closeDBConnections();
        }
    }

    public boolean saveTransDetails() {
        TransactionDao transDao = new TransactionDao();
        transID = transDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, cusAcNo, serviceProvider, transStatus, channel, authType, remarks);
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
    public boolean saveRequestDetails() {
        TransactionDao transDao = new TransactionDao();
        try {
            return transDao.insertIsoRequestDetails(transID, cusAcNo, dstAcNo, stan + "", procCode, field60, transAmt, serviceType, rrn,
                    mti, field90, nwMsgId, aiic, cat1, cat2, cancelId, cancelMob, ccyCode, pan, branchId,
                    serviceProvider, cancelCustId, ucid);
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
    public boolean createServerRequest() {
        try {
            serverRequest = "<FIGRequest>";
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
            if (terminalLoc != null) {
                serverRequest += "<" + FIGConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + FIGConstants.TERMINALLOC + ">";
            }
//            if (agentID != null) {
//                serverRequest += "<" + FIGConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + FIGConstants.AGENTID + ">";
//            }
            if (stateId != null) {
                serverRequest += "<" + FIGConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + FIGConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + FIGConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + FIGConstants.BCONAME + ">";
            }
            System.out.println("cusName:" + cusName);
            if (cusName != null) {
                serverRequest += "<" + FIGConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + FIGConstants.CUSTNAME + ">";
            }
            if (custMobile != null) {
                serverRequest += "<" + FIGConstants.CUSTMOBILE + ">" + Base64Coder.encodeString(custMobile) + "</" + FIGConstants.CUSTMOBILE + ">";
            }
            if (DstMobile != null) {
                serverRequest += "<" + FIGConstants.BENMOBILE + ">" + Base64Coder.encodeString(DstMobile) + "</" + FIGConstants.BENMOBILE + ">";
            }


            if (bcoPinCode != null) {
                serverRequest += "<" + FIGConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + FIGConstants.BCOPINCODE + ">";
            }

            if (fingerPrint != null) {
                serverRequest += "<" + FIGConstants.BIODATA + ">" + fingerPrint + "</" + FIGConstants.BIODATA + ">";
            }

            if (encSKey != null) {
                serverRequest += "<" + FIGConstants.SESSIONKEY + ">" + encSKey + "</" + FIGConstants.SESSIONKEY + ">";
            }



//            if (fingerPrint != null) {
//                serverRequest += "<" + FIGConstants.BIODATA + ">" + Base64Coder.encodeString(fingerPrint) + "</" + FIGConstants.BIODATA + ">";
//            }
//
//            if (encSKey != null) {
//                serverRequest += "<" + FIGConstants.SESSIONKEY + ">" + Base64Coder.encodeString(encSKey) + "</" + FIGConstants.SESSIONKEY + ">";
//            }

            if (expDate != null) {
                serverRequest += "<" + FIGConstants.EXPDATE + ">" + Base64Coder.encodeString(expDate) + "</" + FIGConstants.EXPDATE + ">";
            }


            if (cusAcNo != null) {
                serverRequest += "<" + FIGConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + FIGConstants.CUSTACCNO + ">";
            }

            if (dstAcNo != null) {
                serverRequest += "<" + FIGConstants.BENACCNO + ">" + Base64Coder.encodeString(dstAcNo) + "</" + FIGConstants.BENACCNO + ">";
            }

            serverRequest += "</FIGRequest>";

            logger.info("serverRequest:" + serverRequest);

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
            logger.info("serverRequest:" + serverRequest);
//            serverResponse = new UrlHit().hitServer(serverUrl, serverRequest);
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
        if (!super.readSeverResponse()) {
            return false;
        }

        if (serverResponse.get(FIGConstants.CUSTNAME) != null) {
            cusName = serverResponse.get(FIGConstants.CUSTNAME).toString();
        }
        logger.info("cusName:" + cusName);

        remarks = serverResponse.get(FIGConstants.EXTDATA) == null ? null : serverResponse.get(FIGConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);

        return true;

    }

    @Override
    public boolean saveResponseDetails() {
        TransactionDao transDao = new TransactionDao();
        try {
            if (respCode != null && respCode.equalsIgnoreCase("00")) {
                logger.info("Request Stan:" + stan);
                logger.info("Response Stan:" + respStan);
                if (stan != Long.valueOf(respStan)) {
                    respCode = "S21";
                    transStatus = "Fail";
                } else {
                    transStatus = "Success";
                }
            }
            return transDao.insertIsoResponseDetails(transID, cusAcNo, dstAcNo, String.valueOf(stan), respProcCode,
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
        figForm.setStatus(status);
        figForm.setReason(reason);
        figForm.setTransId(String.valueOf(transID));
        figForm.setCusName(cusName);
        figForm.setAccount_No(cusAcNo);
        figForm.setDstAccNo(dstAcNo);
        figForm.setBcoID(String.valueOf(bcoId));
        figForm.setTransDatetime(transactionDatetime);
        figForm.setStan(String.valueOf(stan));
        figForm.setRrn(rrn);
        figForm.setServicePro(serviceProvider);
        figForm.setBalance(balance);


        return true;
    }

    @Override
    public boolean setReversalVariables() {

        java.util.Date today = new java.util.Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        ucidR = formatter.format(new java.sql.Timestamp(today.getTime()));
        logger.info(ucidR);
        transactionDatetimeR = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("Reversal TransDatetime:" + transactionDatetimeR);


        mtiR = FIGConstants.SB_MTI_R;
        logger.info("mtiR:" + mtiR);

        if (mtiR == null) {
            logger.info("Bank Reversal Constans are not defined");
            status = "S5";
            reason = "Bank Reversal Constans are not defined";
            return false;
        }

        return true;

    }

    @Override
    public boolean generateReversalRRN() {
//        TransactionDao transDao = new TransactionDao();
        StanDao sDao = new StanDao();
        try {
            stanR = sDao.getStan(bankId);
            logger.info("Stan Reversal:" + stanR);
//            rrn = new RRN_Formation().formRRN(String.valueOf(stan), serviceProvider);
            rrnR = new RRN_Formation().formRRN2(String.valueOf(stanR));
            logger.info("RRN Reversal:" + rrnR);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            sDao.closeDBConnections();
        }

    }

    @Override
    public boolean saveReversalRequest() {
        TransactionDao transDao = new TransactionDao();
        try {
            return transDao.insertIsoRequestDetails(transID, cusAcNo, dstAcNo, String.valueOf(stanR), procCode, field60, transAmt, serviceType, rrnR,
                    mtiR, field90, nwMsgId, aiic, cat1, cat2, cancelId, cancelMob, ccyCode, pan, branchId,
                    serviceProvider, cancelCustId, ucidR);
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
    public boolean createReversalRequest() {

        try {
            serverRequest = "<FIGRequest>";
            if (mtiR != null) {
                serverRequest += "<" + FIGConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + FIGConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + FIGConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + FIGConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + FIGConstants.TRANSAMT + ">" + (transAmt == null ? null : Base64Coder.encodeString(transAmt)) + "</" + FIGConstants.TRANSAMT + ">";
            }
            if (transactionDatetimeR != null) {
                serverRequest += "<" + FIGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + FIGConstants.TRANSDATETIME + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + FIGConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + FIGConstants.TRANSDATETIME_O + ">";
            }
            if (stanR != 0) {
                serverRequest += "<" + FIGConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + FIGConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + FIGConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + FIGConstants.RRN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + FIGConstants.RRN_O + ">" + Base64Coder.encodeString(rrn) + "</" + FIGConstants.RRN_O + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + FIGConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + FIGConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + FIGConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + FIGConstants.TERMINALLOC + ">";
            }

            if (stateId != null) {
                serverRequest += "<" + FIGConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + FIGConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + FIGConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + FIGConstants.BCONAME + ">";
            }
            if (cusName != null) {
                serverRequest += "<" + FIGConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + FIGConstants.CUSTNAME + ">";
            }
            if (custMobile != null) {
                serverRequest += "<" + FIGConstants.CUSTMOBILE + ">" + Base64Coder.encodeString(custMobile) + "</" + FIGConstants.CUSTMOBILE + ">";
            }
            if (DstMobile != null) {
                serverRequest += "<" + FIGConstants.BENMOBILE + ">" + Base64Coder.encodeString(DstMobile) + "</" + FIGConstants.BENMOBILE + ">";
            }

            if (cusAcNo != null) {
                serverRequest += "<" + FIGConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + FIGConstants.CUSTACCNO + ">";
            }

            if (dstAcNo != null) {
                serverRequest += "<" + FIGConstants.BENACCNO + ">" + Base64Coder.encodeString(dstAcNo) + "</" + FIGConstants.BENACCNO + ">";
            }

            if (bcoPinCode != null) {
                serverRequest += "<" + FIGConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + FIGConstants.BCOPINCODE + ">";
            }

            serverRequest += "</FIGRequest>";
            logger.info("Reversal Req:" + serverRequest);

            return true;

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }



    }

    @Override
    public boolean sendReversalRequest() {
        return sendServerRequest();
    }

    @Override
    public boolean readReversalResponse() {
        try {
            respProcCodeR = serverResponse.get(AEPSConstants.PROCCODE) == null ? null : serverResponse.get(AEPSConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCodeR);
            respTransAmtR = serverResponse.get(AEPSConstants.TRANSAMT) == null ? null : serverResponse.get(AEPSConstants.TRANSAMT).toString();
            logger.info("respTransAmtR:" + respTransAmtR);
            respStanR = serverResponse.get(AEPSConstants.STAN) == null ? null : serverResponse.get(AEPSConstants.STAN).toString();
            logger.info("respStanR:" + respStanR);
            respDatetimeR = serverResponse.get(AEPSConstants.TRANSDATETIME) == null ? null : serverResponse.get(AEPSConstants.TRANSDATETIME).toString();
            logger.info("respDatetimeR:" + respDatetimeR);
            respCodeR = serverResponse.get(AEPSConstants.RESPCODE) == null ? null : serverResponse.get(AEPSConstants.RESPCODE).toString();
            logger.info("respCodeR:" + respCodeR);
            respMtiR = serverResponse.get(AEPSConstants.MTI) == null ? null : serverResponse.get(AEPSConstants.MTI).toString();
            logger.info("respMtiR:" + respMtiR);
            balanceR = serverResponse.get(AEPSConstants.BALANCE) == null ? null : serverResponse.get(AEPSConstants.BALANCE).toString();
            logger.info("balanceR:" + balanceR);

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }


    }

    @Override
    public boolean saveReversalResponse() {
        TransactionDao transDao = new TransactionDao();
        try {
            if (respCode != null && respCode.equalsIgnoreCase("00")) {
                logger.info("Request Stan:" + stan);
                logger.info("Response Stan:" + respStan);
                if (stan != Long.valueOf(respStan)) {
                    respCode = "S21";
                    transStatus = "Fail";
                } else {
                    transStatus = "Success";
                }
            }

            return transDao.insertIsoResponseDetails(transID, cusAcNo, dstAcNo, String.valueOf(stanR), respProcCodeR,
                    field60, respCodeR, respTransAmtR, balanceR, respMtiR, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetimeR, 0);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;

        } finally {
            transDao.closeDBConnections();
        }
    }
}
