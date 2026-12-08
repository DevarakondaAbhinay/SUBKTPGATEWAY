/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.RUPAY_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class RUPAY_TransactionProcessor extends TransactionProcessor {

//    Log log = new Log();
//    Logger logger = log.getLogger(FIG_TransactionProcessor.class);
    String terminalId;
    String terminalLoc;
   // AEPS_TransactionForm transForm;
     RUPAY_TransactionForm rupayForm;
    String cusAcNo;
    String dstAcNo;
    String stateId;
    String bcName;
    String authCode;
    String bcoPinCode;
    //Reversal Fields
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
    String posMode;
    String track2;
    
     String deviceSerialNo;
     String tpkKey;
     String pinBlock;
      String custCardNo;
    
    

    public RUPAY_TransactionProcessor(RUPAY_TransactionForm rupayForm) {
        super(rupayForm);
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

        //transForm = (AEPS_TransactionForm) rootObject;
        rupayForm=(RUPAY_TransactionForm)transForm;
        cusName = rupayForm.getCusName();
//        posMode=rupayForm.getPosMode();
        track2=rupayForm.getTrack2();
        pinBlock=rupayForm.getPinBlock();
        track2=rupayForm.getTrack2();
        custCardNo=rupayForm.getCustCardNo();
//        if(track2!=null){
//            custCardNo=track2.substring(0, 16);
//            custCardNo=custCardNo.substring(0, 6)+"******"+custCardNo.substring(12);
//        }

        //Code to set Flaot Flag
        //Code to set Bank constants

        return true;
    }

    @Override
    public boolean setDBVariables() {

        TransactionDao tDao=new TransactionDao();
        try {
            bcoId =(tDao.getBcoId(bcoMobile));
            logger.info("BcoId:" + bcoId);
            serviceProvider = tDao.getBCOBank(bcoMobile);
            logger.info("Service provider:" + serviceProvider);
            bankId = tDao.getBankId(serviceProvider);
            logger.info("Bank id:" + bankId);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }

            //code to set Complete server url

//            serverUrl = "http://" + serverUrl + RUPAYConstants.AXIS_AEPS_DEMO_URL;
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
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }finally{
            tDao.closeDBConnections();
        }


    }

    @Override
    public boolean generateRRN() {
//        TransactionDao transDao = new TransactionDao();
        StanDao sDao = new StanDao();
        try {
            stan = StanDao.getStan(bankId);
            logger.info("Stan:" + stan);
//            rrn = new RRN_Formation().formRRN(String.valueOf(stan), serviceProvider);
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

    @Override
    public boolean saveTransDetails() {
        TransactionDao transDao = new TransactionDao();
        transID = transDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, custCardNo, serviceProvider, transStatus, channel, authType, remarks);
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
            
           
            
            return transDao.insertIsoRequestDetails(transID, custCardNo, "0", stan + "", procCode, field60, transAmt, serviceType, rrn,
                    mti, field90, nwMsgId, aiic, "0","0", cancelId, cancelMob, ccyCode, pan, branchId,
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
            serverRequest = "<RUPAYRequest>";
            if (mti != null) {
                serverRequest += "<" + RUPAYConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + RUPAYConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + RUPAYConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + RUPAYConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + RUPAYConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + RUPAYConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + RUPAYConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + RUPAYConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + RUPAYConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + RUPAYConstants.STAN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + RUPAYConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + RUPAYConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + RUPAYConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + RUPAYConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + RUPAYConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + RUPAYConstants.TERMINALLOC + ">";
            }
            
            if (stateId != null) {
                serverRequest += "<" + RUPAYConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + RUPAYConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + RUPAYConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + RUPAYConstants.BCONAME + ">";
            }
           
            if (cusName != null) {
                serverRequest += "<" + RUPAYConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + RUPAYConstants.CUSTNAME + ">";
            }
         
            if (bcoPinCode != null) {
                serverRequest += "<" + RUPAYConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + RUPAYConstants.BCOPINCODE + ">";
            }

          

            if (cusAcNo != null) {
                serverRequest += "<" + RUPAYConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + RUPAYConstants.CUSTACCNO + ">";
            }

            if (cusName != null) {
                serverRequest += "<" + RUPAYConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + RUPAYConstants.CUSTNAME + ">";
            }

            if (posMode != null) {
                serverRequest += "<" + RUPAYConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + RUPAYConstants.POSMODE + ">";
            }

              if (track2 != null) {
                serverRequest += "<" + RUPAYConstants.TRACK2 + ">" + Base64Coder.encodeString(track2) + "</" + RUPAYConstants.TRACK2 + ">";
            }
              
               if (pinBlock != null) {
                serverRequest += "<" + RUPAYConstants.PINBLOCK + ">" + Base64Coder.encodeString(pinBlock) + "</" + RUPAYConstants.PINBLOCK + ">";
            }
              
              
            serverRequest += "</RUPAYRequest>";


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
//        super.readSeverResponse();
        try {

            respProcCode = serverResponse.get(RUPAYConstants.PROCCODE) == null ? null : serverResponse.get(RUPAYConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCode);
            respTransAmt = serverResponse.get(RUPAYConstants.TRANSAMT) == null ? null : serverResponse.get(RUPAYConstants.TRANSAMT).toString();
            logger.info("respTransAmt:" + respTransAmt);
            respStan = serverResponse.get(RUPAYConstants.STAN) == null ? null : serverResponse.get(RUPAYConstants.STAN).toString();
            logger.info("respStan:" + respStan);
            respDatetime = serverResponse.get(RUPAYConstants.TRANSDATETIME) == null ? null : serverResponse.get(RUPAYConstants.TRANSDATETIME).toString();
            logger.info("respDatetime:" + respDatetime);
            respCode = serverResponse.get(RUPAYConstants.RESPCODE) == null ? null : serverResponse.get(RUPAYConstants.RESPCODE).toString();
            logger.info("respCode:" + respCode);
            respMti = serverResponse.get(RUPAYConstants.MTI) == null ? null : serverResponse.get(RUPAYConstants.MTI).toString();
            logger.info("respMti:" + respMti);
            balance = serverResponse.get(RUPAYConstants.BALANCE) == null ? null : serverResponse.get(RUPAYConstants.BALANCE).toString();
            logger.info("balance:" + balance);
            cusAcNo = serverResponse.get(RUPAYConstants.CUSTACCNO) == null ? null : serverResponse.get(RUPAYConstants.CUSTACCNO).toString();
            logger.info("cusAcNo:" + cusAcNo);
            dstAcNo = serverResponse.get(RUPAYConstants.BENACCNO) == null ? null : serverResponse.get(RUPAYConstants.BENACCNO).toString();
            logger.info("dstAcNo:" + dstAcNo);
            authCode = serverResponse.get(RUPAYConstants.AUTHCODE) == null ? null : serverResponse.get(RUPAYConstants.AUTHCODE).toString();
            logger.info("authCode:" + authCode);

            cusName = serverResponse.get(RUPAYConstants.CUSTNAME) == null ? null : serverResponse.get(RUPAYConstants.CUSTNAME).toString();
            logger.info("cusName:" + cusName);

//             respCode = "UNI9999";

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
//            if (respCode != null && respCode.equalsIgnoreCase("00")) {
//                if (stan != Long.valueOf(respStan)) {
//                    respCode = "S21";
//                    transStatus = "Fail";
//                } else {
//                    transStatus = "Success";
//                }
//            }
            logger.info("Req Stan:"+stan);
            logger.info("Response Stan:"+respStan);      
            return transDao.insertIsoResponseDetails(transID, custCardNo, "0", String.valueOf(stan), respProcCode,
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

        rupayForm.setStatus(status);
        rupayForm.setReason(reason);
        rupayForm.setTransId(String.valueOf(transID));
        rupayForm.setAccount_No(cusAcNo);
        rupayForm.setDstAccNo(dstAcNo);
        rupayForm.setBcoID(String.valueOf(bcoId));
        rupayForm.setTransDatetime(transactionDatetime);
        rupayForm.setStan(String.valueOf(stan));
        rupayForm.setRrn(rrn);
        rupayForm.setServicePro(serviceProvider);
        rupayForm.setBalance(balance);
        rupayForm.setCustCardNo(custCardNo);
        rupayForm.setBcoName(bcName);
        rupayForm.setTerminalLoc(terminalLoc);
        rupayForm.setTerminalId(terminalId);
        rupayForm.setAuthCode(authCode);
        rupayForm.setTpkKey(tpkKey);

        return true;
    }

    @Override
    public boolean updateCustomerTxnLimits() {
        return true;
    }
}
