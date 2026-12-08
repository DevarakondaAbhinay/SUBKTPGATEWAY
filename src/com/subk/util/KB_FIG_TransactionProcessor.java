/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.evolute.mbs.util.HexString;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.FIG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class KB_FIG_TransactionProcessor extends FIG_TransactionProcessor implements IReversalProcessor {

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

    public KB_FIG_TransactionProcessor(FIG_TransactionForm figForm) {
        super(figForm);

    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();

//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }

        if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
            if (serviceType.equalsIgnoreCase(Constants.KB_FIG_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.KB_FIG_CASHWITHDRAWAL)) {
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
        // figForm = (FIG_TransactionForm) rootObject;
        //   encSKey = figForm.getSessionKey();
        // expDate = figForm.getPublicKeyExpDate();


        if (serviceType.equalsIgnoreCase(Constants.KB_FIG_CASHDEPOSIT)) {
            floatFlag = Constants.DEC_FLOAT_FLAG;
        } else if (serviceType.equalsIgnoreCase(Constants.KB_FIG_CASHWITHDRAWAL)) {
            floatFlag = Constants.INC_FLOAT_FLAG;
        }


        mti = FIGConstants.KB_MTI;
        logger.info("MTI:" + mti);
        procCode = FIGConstants.KB_PROCODE.get(serviceType);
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


        HibernateDAO hDao = new HibernateDAO();
        BCOTerminalDetailsDao terminalDao = new BCOTerminalDetailsDao();
        TransactionDao transDao = new TransactionDao();
        try {




            BCOLoginForm bcoProfile = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);

            bcoId = bcoProfile.getBcoID();
            bcName = bcoProfile.getBcoName();
            terminalId = bcoId + "";
            terminalDao.loadTerminalDetails(bcoId);
            stateId = terminalDao.getStateId();
            terminalLoc = bcoProfile.getBcoLocation();
            bcoPinCode = bcoProfile.getPincode();
            serviceProvider=bcoProfile.getBcoBank();

            
             bankId = transDao.getBankId(serviceProvider);
            logger.info("Bank id:" + bankId);
            cusName = transDao.getCustomerName(custMobile);
            logger.info("Customer Name:" + cusName);
            
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }


            logger.info("terminalId:" + terminalId);
            logger.info("terminalLoc:" + terminalLoc);
            logger.info("stateId:" + stateId);
            logger.info("bcName:" + bcName);
            logger.info("bcoPinCode:" + bcoPinCode);


            if (stateId == null) {
                status = "S5";
                reason = "Bco state Id missing";
                return false;
            }
            if (bcoPinCode == null) {
                status = "S5";
                reason = "bco PinCode missing";
                return false;
            }


            serverUrl =  serverUrl + FIGConstants.KB_FIG_DEMO_URL;//(Changed "https://" + serverUrl to serverUrl)
            logger.info("URL:" + serverUrl);




            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e);
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            hDao.closeDBConnections();
            terminalDao.closeDBConnections();
        }
    }

    @Override
    public boolean createServerRequest() {

        try {
            if (fingerPrint != null) {
                fingerPrint = Base64Coder.decodeString(fingerPrint);
                fingerPrint = new String(Base64Coder.encode(HexString.hexToBuffer(fingerPrint)));
            }
        } catch (Exception e) {
            reason = "Invalid Biometric format";
            return false;

        }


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
                //  serverRequest += "<" + FIGConstants.BIODATA + ">" + Base64Coder.encodeString(fingerPrint) + "</" + FIGConstants.BIODATA + ">";
                serverRequest += "<" + FIGConstants.BIODATA + ">" + (fingerPrint) + "</" + FIGConstants.BIODATA + ">";
            }

            if (encSKey != null) {
                //  serverRequest += "<" + FIGConstants.SESSIONKEY + ">" + Base64Coder.encodeString(encSKey) + "</" + FIGConstants.SESSIONKEY + ">";
                serverRequest += "<" + FIGConstants.SESSIONKEY + ">" + (encSKey) + "</" + FIGConstants.SESSIONKEY + ">";
            }

            if (expDate != null) {
                serverRequest += "<" + FIGConstants.EXPDATE + ">" + Base64Coder.encodeString(expDate) + "</" + FIGConstants.EXPDATE + ">";
            }



            serverRequest += "</FIGRequest>";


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
            dstAcNo = serverResponse.get(FIGConstants.BENACCNO) == null ? null : serverResponse.get(FIGConstants.BENACCNO).toString();
            logger.info("dstAcNo:" + dstAcNo);

            remarks = serverResponse.get(FIGConstants.EXTDATA) == null ? null : serverResponse.get(FIGConstants.EXTDATA).toString();
            logger.info("remarks:" + remarks);


            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }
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


        mtiR = FIGConstants.KB_MTI_R;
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
        try {
            stanR = StanDao.getStan(bankId);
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
        }

    }

    @Override
    public boolean saveReversalRequest() {
        TransactionDao transDao = new TransactionDao();
        try {
            return transDao.insertIsoRequestDetails(transID, custMobile, DstMobile, stanR + "", procCode, field60, transAmt, serviceType, rrnR,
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
            respProcCodeR = serverResponse.get(FIGConstants.PROCCODE) == null ? null : serverResponse.get(FIGConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCodeR);
            respTransAmtR = serverResponse.get(FIGConstants.TRANSAMT) == null ? null : serverResponse.get(FIGConstants.TRANSAMT).toString();
            logger.info("respTransAmtR:" + respTransAmtR);
            respStanR = serverResponse.get(FIGConstants.STAN) == null ? null : serverResponse.get(FIGConstants.STAN).toString();
            logger.info("respStanR:" + respStanR);
            respDatetimeR = serverResponse.get(FIGConstants.TRANSDATETIME) == null ? null : serverResponse.get(FIGConstants.TRANSDATETIME).toString();
            logger.info("respDatetimeR:" + respDatetimeR);
            respCodeR = serverResponse.get(FIGConstants.RESPCODE) == null ? null : serverResponse.get(FIGConstants.RESPCODE).toString();
            logger.info("respCodeR:" + respCodeR);
            respMtiR = serverResponse.get(FIGConstants.MTI) == null ? null : serverResponse.get(FIGConstants.MTI).toString();
            logger.info("respMtiR:" + respMtiR);
            balanceR = serverResponse.get(FIGConstants.BALANCE) == null ? null : serverResponse.get(FIGConstants.BALANCE).toString();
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
//            if (respCode != null && respCode.equalsIgnoreCase("00")) {
//                if (stan != Long.valueOf(respStan)) {
//                    respCode = "S21";
//                    transStatus = "Fail";
//                } else {
//                    transStatus = "Success";
//                }
//            }
            return transDao.insertIsoResponseDetails(transID, custMobile, DstMobile, String.valueOf(stanR), respProcCodeR,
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
