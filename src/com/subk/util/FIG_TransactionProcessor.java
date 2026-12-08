/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.FIG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class FIG_TransactionProcessor extends TransactionProcessor {

    String terminalId;
    String terminalLoc;
    FIG_TransactionForm figForm;
    String encSKey;
    String expDate;
    String cusAcNo;
    String dstAcNo;
    String agentID;
    String stateId;
    String bcName;
    String authCode;
    String bcoPinCode;

    public FIG_TransactionProcessor(FIG_TransactionForm figForm) {
        super(figForm);

    }

    @Override
    public boolean setVariables() {
        if(!super.setVariables()){
            return false;
        }
        figForm = (FIG_TransactionForm) transForm;
        encSKey = figForm.getSessionKey();
        expDate = figForm.getPublicKeyExpDate();



        //Code to set Flaot Flag
        //Code to set Bank constants

        return true;
    }

    @Override
    public boolean setDBVariables() {
        if(!super.setDBVariables()){
            return false;
        }

        try {

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }


            //code to set Complete server url


//            serverUrl = "http://" + serverUrl + FIGConstants.SB_FIG_DEMO_URL;
//            logger.info("URL:" + serverUrl);


            BCOTerminalDetailsDao terminalDao = new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(bcoId)) {
                status = "S5";
                reason = "Bco terminal Details are not found";
                return false;
            }
            terminalId = terminalDao.getTerminalId();
            logger.info("terminalId:" + terminalId);
            terminalLoc = terminalDao.getTerminalLocation();
            logger.info("terminalLoc:" + terminalLoc);
            agentID = terminalDao.getAgentId();
            logger.info("agentID:" + agentID);
            stateId = terminalDao.getStateId();
            logger.info("stateId:" + stateId);
            bcName = terminalDao.getBcName();
            logger.info("bcName:" + bcName);
            bcoPinCode = terminalDao.getPincode();
            logger.info("bcoPinCode:" + bcoPinCode);

            if (terminalId == null || terminalLoc == null) {
                status = "S5";
                reason = "Bco terminal Details are null";
                return false;
            }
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
            reason = "Unable to genearate RRN";
            return false;
        } finally {
            sDao.closeDBConnections();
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
            if (agentID != null) {
                serverRequest += "<" + FIGConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + FIGConstants.AGENTID + ">";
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
            if (serverUrl.contains("http:")) {
                logger.info("http Request");
                HttpRequestHandler httpRequest = new HttpRequestHandler();
                serverResponse = httpRequest.httpRequestHandler(serverUrl, serverRequest);
            } else if (serverUrl.contains("https:")) {
                logger.info("https Request");
                HttpsConnection httpsRequest = new HttpsConnection();
                serverResponse = httpsRequest.httpsRequestHandler(serverUrl, serverRequest);
            }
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
            dstAcNo = serverResponse.get(FIGConstants.BENACCNO) == null ? null : serverResponse.get(FIGConstants.BENACCNO).toString();
            logger.info("dstAcNo:" + dstAcNo);



//            respCode="UNI9999";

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
                if (stan != Long.valueOf(respStan)) {
                    respCode = "S21";
                    transStatus = "Fail";
                } else {
                    transStatus = "Success";
                }
            }
            logger.info("Req Stan:"+stan);
            logger.info("Response Stan:"+respStan);
            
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
        if(!super.setFinalResponse()){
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
        figForm.setBcoName(bcName);
        figForm.setAgentId(agentID);
        figForm.setTerminalId(terminalId);
        figForm.setTerminalLoc(terminalLoc);


        return true;
    }
}
