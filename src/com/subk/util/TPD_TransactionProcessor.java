/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.FIG_TransactionForm;
import com.subk.form.TPD_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Suresh
 */
public class TPD_TransactionProcessor extends TransactionProcessor{
    String terminalId;
    String terminalLoc;
    TPD_TransactionForm tpdForm;
    String cusAcNo;
    String dstAcNo;
    String agentID;
    String stateId;
    String bcName;
    String authCode;
    String bcoPinCode;
    String posMode;

    public TPD_TransactionProcessor(TPD_TransactionForm tpdForm) {
        super(tpdForm);

    }
    
    @Override
    public boolean setVariables() {
        if(!super.setVariables()){
            return false;
        }
        tpdForm = (TPD_TransactionForm) transForm;
        posMode=tpdForm.getPosMode();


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
            if (agentID != null) {
                serverRequest += "<" + TPDConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + TPDConstants.AGENTID + ">";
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


            if (bcoPinCode != null) {
                serverRequest += "<" + TPDConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + TPDConstants.BCOPINCODE + ">";
            }

            serverRequest += "</TPDRequest>";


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

            respProcCode = serverResponse.get(TPDConstants.PROCCODE) == null ? null : serverResponse.get(TPDConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCode);
            respTransAmt = serverResponse.get(TPDConstants.TRANSAMT) == null ? null : serverResponse.get(TPDConstants.TRANSAMT).toString();
            logger.info("respTransAmt:" + respTransAmt);
            respStan = serverResponse.get(TPDConstants.STAN) == null ? null : serverResponse.get(TPDConstants.STAN).toString();
            logger.info("respStan:" + respStan);
            respDatetime = serverResponse.get(TPDConstants.TRANSDATETIME) == null ? null : serverResponse.get(TPDConstants.TRANSDATETIME).toString();
            logger.info("respDatetime:" + respDatetime);
            respCode = serverResponse.get(TPDConstants.RESPCODE) == null ? null : serverResponse.get(TPDConstants.RESPCODE).toString();
            logger.info("respCode:" + respCode);
            respMti = serverResponse.get(TPDConstants.MTI) == null ? null : serverResponse.get(TPDConstants.MTI).toString();
            logger.info("respMti:" + respMti);
            balance = serverResponse.get(TPDConstants.BALANCE) == null ? null : serverResponse.get(TPDConstants.BALANCE).toString();
            logger.info("balance:" + balance);
            cusAcNo = serverResponse.get(TPDConstants.CUSTACCNO) == null ? null : serverResponse.get(TPDConstants.CUSTACCNO).toString();
            logger.info("cusAcNo:" + cusAcNo);
            dstAcNo = serverResponse.get(TPDConstants.BENACCNO) == null ? null : serverResponse.get(TPDConstants.BENACCNO).toString();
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
        tpdForm.setBalance(balance);
        tpdForm.setBcoName(bcName);
        tpdForm.setAgentId(agentID);
        tpdForm.setTerminalId(terminalId);
        tpdForm.setTerminalLoc(terminalLoc);


        return true;
    }
}
