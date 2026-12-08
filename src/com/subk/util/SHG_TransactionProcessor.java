/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.SHG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Suresh
 */
public class SHG_TransactionProcessor extends TransactionProcessor{
    
   // public Logger logger = Logger.getLogger(SHG_TransactionProcessor.class);
    String terminalId;
    String terminalLoc;
    
    SHG_TransactionForm shgForm;
    String encSKey;
    String expDate;
    String hmac;
    String cusAcNo;
    String dstAcNo;
    String srcAadhaarNo;
    String dstAadhaarNo;
    String srcIINNo;
    String dstIINNo;
    String agentID;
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
    String groupAccNo;
    String RdChecking;

    public SHG_TransactionProcessor(SHG_TransactionForm shgForm) {
        super(shgForm);
    }
    
    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

        //transForm = (AEPS_TransactionForm) rootObject;
        shgForm=(SHG_TransactionForm)transForm;
        encSKey = shgForm.getSessionKey();
        expDate = shgForm.getPublicKeyExpDate();
        hmac = shgForm.getHmac();
        srcAadhaarNo = shgForm.getSrcAadhaarNo();
        dstAadhaarNo = shgForm.getDstAadhaarNo();
        srcIINNo = shgForm.getSrcIINNo();
        dstIINNo = shgForm.getDstIINNo();
        cusName = shgForm.getCusName();
        posMode=shgForm.getPosMode();
        track2=shgForm.getTrack2();
        groupAccNo=shgForm.getGroupAccNo();
        RdChecking=shgForm.getRdChecking();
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

//            serverUrl = "http://" + serverUrl + AEPSConstants.AXIS_AEPS_DEMO_URL;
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
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            tDao.closeDBConnections();
        }


    }
    
    @Override
    public boolean generateRRN() {
//        TransactionDao transDao = new TransactionDao();
        StanDao sDao = new StanDao();
        try {
            stan = sDao.getStan(bankId);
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
        transID = transDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, encryptAadhaarNo(srcAadhaarNo), serviceProvider, transStatus, channel, authType, remarks);
        logger.info("transID:" + transID);
        if (transID == 0) {
            logger.info("Inserting Transaction details failed:" + transDao.getReason());
            status = "S5";
            reason = transDao.getReason();
            return false;
        }
        return true;
    }

    public String encryptAadhaarNo(String aadhaarNo){
        String aadhaarNoEncrypted=null;
        try{
        String key = "THISISASAMPLETRIPLEDESKEY";
        TripleDES myEncryptor = null;
        myEncryptor = new TripleDES(key);
        //aadhaarNoEncrypted = myEncryptor.encrypt(aadhaarNo);
        String middle = aadhaarNo.substring(2, aadhaarNo.length()-4);
        aadhaarNoEncrypted=aadhaarNo.substring(0,2)+myEncryptor.encrypt(middle)+aadhaarNo.substring(aadhaarNo.length()-4, aadhaarNo.length());
        return aadhaarNoEncrypted;
       // logger.info("srcAadhaarNoEncrypted:" + srcAadhaarNoEncrypted+",length="+srcAadhaarNoEncrypted.length());
        }catch(Exception e){
           logger.error("Exception:" + e.getMessage());
           e.printStackTrace();
            status = "S5";
            reason = e.getMessage();
            return null; 
        }
    }
    @Override
    public boolean saveRequestDetails() {
        TransactionDao transDao = new TransactionDao();
        try {
            String dstAadhaarNoEncrypted=null;
            if(dstAadhaarNo!=null)
            dstAadhaarNoEncrypted=encryptAadhaarNo(dstAadhaarNo);
            return transDao.insertIsoRequestDetails(transID, srcAadhaarNo!=null?encryptAadhaarNo(srcAadhaarNo):null, dstAadhaarNoEncrypted, stan + "", procCode, field60, transAmt, serviceType, rrn,
                    mti, field90, nwMsgId, aiic, srcIINNo, dstIINNo, cancelId, cancelMob, ccyCode, pan, branchId,
                    serviceProvider, cancelCustId, ucid);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            if(transDao!=null)
            transDao.closeDBConnections();
        }
    }
    
    @Override
    public boolean createServerRequest() {
        try {
            serverRequest = "<SHGRequest>";
            if (mti != null) {
                serverRequest += "<" + SHGConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + SHGConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + SHGConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + SHGConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + SHGConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + SHGConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + SHGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + SHGConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + SHGConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + SHGConstants.STAN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + SHGConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + SHGConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + SHGConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + SHGConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + SHGConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + SHGConstants.TERMINALLOC + ">";
            }
            if (agentID != null) {
                serverRequest += "<" + SHGConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + SHGConstants.AGENTID + ">";
            }
            if (stateId != null) {
                serverRequest += "<" + SHGConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + SHGConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + SHGConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + SHGConstants.BCONAME + ">";
            }
            if (fingerPrint != null) {
                serverRequest += "<" + SHGConstants.BIODATA + ">" + fingerPrint + "</" + SHGConstants.BIODATA + ">";
            }
            if (cusName != null) {
                serverRequest += "<" + SHGConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + SHGConstants.CUSTNAME + ">";
            }
            if (encSKey != null) {
                serverRequest += "<" + SHGConstants.SESSIONKEY + ">" + encSKey + "</" + SHGConstants.SESSIONKEY + ">";
            }
            if (expDate != null) {
                serverRequest += "<" + SHGConstants.EXPDATE + ">" + Base64Coder.encodeString(expDate) + "</" + SHGConstants.EXPDATE + ">";
            }
            if (hmac != null) {
                serverRequest += "<" + SHGConstants.HMAC + ">" + hmac + "</" + SHGConstants.HMAC + ">";
            }
            if (srcAadhaarNo != null) {
                serverRequest += "<" + SHGConstants.CUSTAADHAAR + ">" + Base64Coder.encodeString(srcAadhaarNo) + "</" + SHGConstants.CUSTAADHAAR + ">";
            }
            if (dstAadhaarNo != null) {
                serverRequest += "<" + SHGConstants.BENAADHAAR + ">" + Base64Coder.encodeString(dstAadhaarNo) + "</" + SHGConstants.BENAADHAAR + ">";
            }
            if (bcoPinCode != null) {
                serverRequest += "<" + SHGConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + SHGConstants.BCOPINCODE + ">";
            }

            if (srcIINNo != null) {
                serverRequest += "<" + SHGConstants.CUSTIIN + ">" + Base64Coder.encodeString(srcIINNo) + "</" + SHGConstants.CUSTIIN + ">";
            }
            if (dstIINNo != null) {
                serverRequest += "<" + SHGConstants.BENIIN + ">" + Base64Coder.encodeString(dstIINNo) + "</" + SHGConstants.BENIIN + ">";
            }

            if (cusAcNo != null) {
                serverRequest += "<" + SHGConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + SHGConstants.CUSTACCNO + ">";
            }

            if (cusName != null) {
                serverRequest += "<" + SHGConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + SHGConstants.CUSTNAME + ">";
            }

            if (posMode != null) {
                serverRequest += "<" + SHGConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + SHGConstants.POSMODE + ">";
            }

            if (track2 != null) {
                serverRequest += "<" + SHGConstants.TRACK2 + ">" + Base64Coder.encodeString(track2) + "</" + SHGConstants.TRACK2 + ">";
            }
            
            if("YES".equalsIgnoreCase(RdChecking)){
                serverRequest += "<" + SHGConstants.RD_DPID + ">" + Base64Coder.encodeString(shgForm.getDpId()) + "</" + SHGConstants.RD_DPID + ">";
                serverRequest += "<" + SHGConstants.RD_RDSID + ">" + Base64Coder.encodeString(shgForm.getRdServiceId()) + "</" + SHGConstants.RD_RDSID + ">";
                serverRequest += "<" + SHGConstants.RD_RDSVER + ">" + Base64Coder.encodeString(shgForm.getRdServiceVersion()) + "</" + SHGConstants.RD_RDSVER + ">";
                serverRequest += "<" + SHGConstants.RD_DC + ">" + Base64Coder.encodeString(shgForm.getDc()) + "</" + SHGConstants.RD_DC + ">";
                serverRequest += "<" + SHGConstants.RD_MI + ">" + Base64Coder.encodeString(shgForm.getMi()) + "</" + SHGConstants.RD_MI + ">";
                serverRequest += "<" + SHGConstants.RD_MC + ">" + shgForm.getMc() + "</" + SHGConstants.RD_MC + ">";
                
            }
            
            
            if (groupAccNo!= null) {
                serverRequest += "<" + SHGConstants.GROUPACCOUNTNO + ">" + Base64Coder.encodeString(groupAccNo) + "</" + SHGConstants.GROUPACCOUNTNO + ">";
            }
            
            if (shgForm.getAuthCode()!= null) {
                serverRequest += "<" + SHGConstants.UIDAIAUTHCODE + ">" + Base64Coder.encodeString(shgForm.getAuthCode()) + "</" + SHGConstants.UIDAIAUTHCODE + ">";
            }

            serverRequest += "</SHGRequest>";

            return true;

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            e.printStackTrace();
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

            respProcCode = serverResponse.get(SHGConstants.PROCCODE) == null ? null : serverResponse.get(SHGConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCode);
            respTransAmt = serverResponse.get(SHGConstants.TRANSAMT) == null ? null : serverResponse.get(SHGConstants.TRANSAMT).toString();
            logger.info("respTransAmt:" + respTransAmt);
            respStan = serverResponse.get(SHGConstants.STAN) == null ? null : serverResponse.get(SHGConstants.STAN).toString();
            logger.info("respStan:" + respStan);
            respDatetime = serverResponse.get(SHGConstants.TRANSDATETIME) == null ? null : serverResponse.get(SHGConstants.TRANSDATETIME).toString();
            logger.info("respDatetime:" + respDatetime);
            respCode = serverResponse.get(SHGConstants.RESPCODE) == null ? null : serverResponse.get(SHGConstants.RESPCODE).toString();
            logger.info("respCode:" + respCode);
            respMti = serverResponse.get(SHGConstants.MTI) == null ? null : serverResponse.get(SHGConstants.MTI).toString();
            logger.info("respMti:" + respMti);
            balance = serverResponse.get(SHGConstants.BALANCE) == null ? null : serverResponse.get(SHGConstants.BALANCE).toString();
            logger.info("balance:" + balance);
            cusAcNo = serverResponse.get(SHGConstants.CUSTACCNO) == null ? null : serverResponse.get(SHGConstants.CUSTACCNO).toString();
            logger.info("cusAcNo:" + cusAcNo);
            dstAcNo = serverResponse.get(SHGConstants.BENACCNO) == null ? null : serverResponse.get(SHGConstants.BENACCNO).toString();
            logger.info("dstAcNo:" + dstAcNo);
            authCode = serverResponse.get(SHGConstants.AUTHCODE) == null ? null : serverResponse.get(SHGConstants.AUTHCODE).toString();
            logger.info("authCode:" + authCode);

            cusName = serverResponse.get(SHGConstants.CUSTNAME) == null ? null : serverResponse.get(SHGConstants.CUSTNAME).toString();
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
            if (respCode != null && respCode.equalsIgnoreCase("00")) {
                if (stan != Long.valueOf(respStan)) {
                    respCode = "S21";
                    transStatus = "Fail";
                } else {
                    transStatus = "Success";
                }
            }
            logger.info("Req Stan:" + stan);
            logger.info("Response Stan:" + respStan);
            String dstAadhaarNoEncrypted=null;
            if(dstAadhaarNo!=null)
            dstAadhaarNoEncrypted=encryptAadhaarNo(dstAadhaarNo);
            return transDao.insertIsoResponseDetails(transID, srcAadhaarNo!=null?encryptAadhaarNo(srcAadhaarNo):null, dstAadhaarNoEncrypted, String.valueOf(stan), respProcCode,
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

        shgForm.setStatus(status);
        shgForm.setReason(reason);
        shgForm.setTransId(String.valueOf(transID));
        shgForm.setAccount_No(cusAcNo);
        shgForm.setDstAccNo(dstAcNo);
        shgForm.setBcoID(String.valueOf(bcoId));
        shgForm.setTransDatetime(transactionDatetime);
        shgForm.setStan(String.valueOf(stan));
        shgForm.setRrn(rrn);
        shgForm.setServicePro(serviceProvider);
        shgForm.setBalance(balance);
        shgForm.setSrcAadhaarNo(srcAadhaarNo);
        shgForm.setDstAadhaarNo(dstAadhaarNo);
        shgForm.setBcoName(bcName);
        shgForm.setAgentId(agentID);
        shgForm.setTerminalLoc(terminalLoc);
        shgForm.setTerminalId(terminalId);
        shgForm.setAuthCode(authCode);

        return true;
    }

    @Override
    public boolean updateCustomerTxnLimits() {
        TransactionDao transDao = new TransactionDao();
        try {
            SimpleDateFormat formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            String updatetime = formatter2.format(new java.sql.Timestamp(new java.util.Date().getTime()));
            transDao.insertCustomerLimitAmt(srcAadhaarNo, Float.valueOf(transAmt), serviceType, updatetime);
            return true;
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
