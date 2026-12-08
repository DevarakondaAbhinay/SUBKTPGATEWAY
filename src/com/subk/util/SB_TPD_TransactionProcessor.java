/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.TPD_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import java.text.SimpleDateFormat;

/**
 *
 * @author Suresh
 */
public class SB_TPD_TransactionProcessor extends TPD_TransactionProcessor implements IReversalProcessor{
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
    
    public SB_TPD_TransactionProcessor(TPD_TransactionForm tpdForm) {
        super(tpdForm);
    }
    
    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();

//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }

        if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
            if (serviceType.equalsIgnoreCase(Constants.SB_TPD_CASHDEPOSIT)) {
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

        cusAcNo = tpdForm.getAccount_No();

        /*if("YES".equalsIgnoreCase(FloatChecking)){
            if (serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        }else{
            floatFlag=null;//No Float Update for FloatSkipper BCO's
        }*/
        floatFlag=null;//No Float Update for SB TPD Transaction

        mti = TPDConstants.SB_MTI;
        logger.info("MTI:" + mti);
        procCode = TPDConstants.SB_PROCODE.get(serviceType);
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
        cusName = tpdForm.getCusName();
        try {
            serverUrl = "http://" + serverUrl + TPDConstants.SB_TPD_DEMO_URL;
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
            serverRequest = "<TPDRequest>";
            if (mti != null) {
                serverRequest += "<" + TPDConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + TPDConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + TPDConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + TPDConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + TPDConstants.TRANSAMT + ">" + (transAmt == null ? null : Base64Coder.encodeString(transAmt)) + "</" + TPDConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + TPDConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + TPDConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + TPDConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + TPDConstants.STAN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + TPDConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + TPDConstants.RRN + ">";
            }
            if (posMode != null) {
                serverRequest += "<" + TPDConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + TPDConstants.POSMODE + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + TPDConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + TPDConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + TPDConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + TPDConstants.TERMINALLOC + ">";
            }
//            if (agentID != null) {
//                serverRequest += "<" + TPDConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + TPDConstants.AGENTID + ">";
//            }
            if (stateId != null) {
                serverRequest += "<" + TPDConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + TPDConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + TPDConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + TPDConstants.BCONAME + ">";
            }
            System.out.println("cusName:" + cusName);
            if (cusName != null) {
                serverRequest += "<" + TPDConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + TPDConstants.CUSTNAME + ">";
            }
            if (custMobile != null) {
                serverRequest += "<" + TPDConstants.CUSTMOBILE + ">" + Base64Coder.encodeString(custMobile) + "</" + TPDConstants.CUSTMOBILE + ">";
            }
            if (DstMobile != null) {
                serverRequest += "<" + TPDConstants.BENMOBILE + ">" + Base64Coder.encodeString(DstMobile) + "</" + TPDConstants.BENMOBILE + ">";
            }


            if (bcoPinCode != null) {
                serverRequest += "<" + TPDConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + TPDConstants.BCOPINCODE + ">";
            }




//            if (fingerPrint != null) {
//                serverRequest += "<" + TPDConstants.BIODATA + ">" + Base64Coder.encodeString(fingerPrint) + "</" + TPDConstants.BIODATA + ">";
//            }
//
//            if (encSKey != null) {
//                serverRequest += "<" + TPDConstants.SESSIONKEY + ">" + Base64Coder.encodeString(encSKey) + "</" + TPDConstants.SESSIONKEY + ">";
//            }



            if (cusAcNo != null) {
                serverRequest += "<" + TPDConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + TPDConstants.CUSTACCNO + ">";
            }


            serverRequest += "</TPDRequest>";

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

        if (serverResponse.get(TPDConstants.CUSTNAME) != null) {
            cusName = serverResponse.get(TPDConstants.CUSTNAME).toString();
        }
        logger.info("cusName:" + cusName);

        remarks = serverResponse.get(TPDConstants.EXTDATA) == null ? null : serverResponse.get(TPDConstants.EXTDATA).toString();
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
        tpdForm.setStatus(status);
        tpdForm.setReason(reason);
        tpdForm.setTransId(String.valueOf(transID));
        tpdForm.setCusName(cusName);
        tpdForm.setAccount_No(cusAcNo);
        tpdForm.setBcoID(String.valueOf(bcoId));
        tpdForm.setTransDatetime(transactionDatetime);
        tpdForm.setStan(String.valueOf(stan));
        tpdForm.setRrn(rrn);
        tpdForm.setServicePro(serviceProvider);
        tpdForm.setBalance("----");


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


        mtiR = TPDConstants.SB_MTI_R;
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
            serverRequest = "<TPDRequest>";
            if (mtiR != null) {
                serverRequest += "<" + TPDConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + TPDConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + TPDConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + TPDConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + TPDConstants.TRANSAMT + ">" + (transAmt == null ? null : Base64Coder.encodeString(transAmt)) + "</" + TPDConstants.TRANSAMT + ">";
            }
            if (transactionDatetimeR != null) {
                serverRequest += "<" + TPDConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + TPDConstants.TRANSDATETIME + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + TPDConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + TPDConstants.TRANSDATETIME_O + ">";
            }
            if (stanR != 0) {
                serverRequest += "<" + TPDConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + TPDConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + TPDConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + TPDConstants.RRN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + TPDConstants.RRN_O + ">" + Base64Coder.encodeString(rrn) + "</" + TPDConstants.RRN_O + ">";
            }
            if (posMode != null) {
                serverRequest += "<" + TPDConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + TPDConstants.POSMODE + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + TPDConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + TPDConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + TPDConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + TPDConstants.TERMINALLOC + ">";
            }

            if (stateId != null) {
                serverRequest += "<" + TPDConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + TPDConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + TPDConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + TPDConstants.BCONAME + ">";
            }
            if (cusName != null) {
                serverRequest += "<" + TPDConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + TPDConstants.CUSTNAME + ">";
            }
            if (custMobile != null) {
                serverRequest += "<" + TPDConstants.CUSTMOBILE + ">" + Base64Coder.encodeString(custMobile) + "</" + TPDConstants.CUSTMOBILE + ">";
            }
            if (DstMobile != null) {
                serverRequest += "<" + TPDConstants.BENMOBILE + ">" + Base64Coder.encodeString(DstMobile) + "</" + TPDConstants.BENMOBILE + ">";
            }

            if (cusAcNo != null) {
                serverRequest += "<" + TPDConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + TPDConstants.CUSTACCNO + ">";
            }

            if (dstAcNo != null) {
                serverRequest += "<" + TPDConstants.BENACCNO + ">" + Base64Coder.encodeString(dstAcNo) + "</" + TPDConstants.BENACCNO + ">";
            }

            if (bcoPinCode != null) {
                serverRequest += "<" + TPDConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + TPDConstants.BCOPINCODE + ">";
            }

            serverRequest += "</TPDRequest>";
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
