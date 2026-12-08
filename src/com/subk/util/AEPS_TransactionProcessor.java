/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.common.UrlHit;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class AEPS_TransactionProcessor extends TransactionProcessor {

//    Log log = new Log();
//    Logger logger = log.getLogger(FIG_TransactionProcessor.class);
    String terminalId;
    String terminalLoc;
    // AEPS_TransactionForm transForm;
    AEPS_TransactionForm aepsForm;
    String encSKey;
    String expDate;
    String biometricType;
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
    String RdChecking;
    String switchRRN;
    String panNo;

    public AEPS_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

        //transForm = (AEPS_TransactionForm) rootObject;
        aepsForm=(AEPS_TransactionForm)transForm;
        encSKey = aepsForm.getSessionKey();
        expDate = aepsForm.getPublicKeyExpDate();
        biometricType = aepsForm.getBiometricType();
        hmac = aepsForm.getHmac();
        srcAadhaarNo = aepsForm.getSrcAadhaarNo();
        dstAadhaarNo = aepsForm.getDstAadhaarNo();
        srcIINNo = aepsForm.getSrcIINNo();
        dstIINNo = aepsForm.getDstIINNo();
        cusName = aepsForm.getCusName();
        posMode=aepsForm.getPosMode();
        track2=aepsForm.getTrack2();
        RdChecking=aepsForm.getRdChecking();
        customerMobileNO=aepsForm.getCustMobile_NO();
        custBankName=aepsForm.getCustBankName();
        pidData=aepsForm.getPidData();
        ipAddress=aepsForm.getIpAddress();
        imeiMac=aepsForm.getImeiMac();
        latitude=aepsForm.getLatitude();
        longitude=aepsForm.getLongitude();
        deviceNO=aepsForm.getDeviceNo();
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
        transID = transDao.insertAEPSTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, null, serviceProvider, transStatus, channel, authType, remarks,aepsForm.getLoanAccountNo());
        logger.info("transID:" + transID);
        if (transID == 0) {
            logger.info("Inserting Transaction details failed:" + transDao.getReason());
            status = "S5";
            reason = transDao.getReason();
            return false;
        }
        String aadhaarVaultResponse=sendTransactionDataToAadhaarVault(transID,encryptAadhaarNo(srcAadhaarNo));
        if(!"success".equalsIgnoreCase(aadhaarVaultResponse)){
            logger.info("Saving Transaction details(Aadhaar Vault) failed:" + aadhaarVaultResponse);
            status = "S5";
            reason = aadhaarVaultResponse;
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
//        logger.info("SAVEISOREQUEST");
        TransactionDao transDao = new TransactionDao();
        try {
            String dstAadhaarNoEncrypted=null;
            if(dstAadhaarNo!=null)
            dstAadhaarNoEncrypted=encryptAadhaarNo(dstAadhaarNo);
//            return transDao.insertIsoRequestDetails(transID, null, null, stan + "", procCode, field60, transAmt, serviceType, rrn,
//                    mti, field90, nwMsgId, aiic, srcIINNo, dstIINNo, cancelId, cancelMob, ccyCode, pan, branchId,
//                    serviceProvider, cancelCustId, ucid);
              return true;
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
            serverRequest = "<AEPSRequest>";
            if (mti != null) {
                serverRequest += "<" + AEPSConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + AEPSConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + AEPSConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + AEPSConstants.PROCCODE + ">";
            }
            if (procCodeTag != null) {
                serverRequest += "<" + AEPSConstants.PROCCODE_TAG + ">" + Base64Coder.encodeString(procCodeTag) + "</" + AEPSConstants.PROCCODE_TAG + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + AEPSConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + AEPSConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + AEPSConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + AEPSConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + AEPSConstants.STAN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + AEPSConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + AEPSConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + AEPSConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + AEPSConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + AEPSConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + AEPSConstants.TERMINALLOC + ">";
            }
            if (agentID != null) {
                serverRequest += "<" + AEPSConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + AEPSConstants.AGENTID + ">";
            }
            if (stateId != null) {
                serverRequest += "<" + AEPSConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + AEPSConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + AEPSConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + AEPSConstants.BCONAME + ">";
            }
            if (fingerPrint != null) {
                serverRequest += "<" + AEPSConstants.BIODATA + ">" + fingerPrint + "</" + AEPSConstants.BIODATA + ">";
            }
            if (cusName != null) {
                serverRequest += "<" + AEPSConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + AEPSConstants.CUSTNAME + ">";
            }
            if (encSKey != null) {
                serverRequest += "<" + AEPSConstants.SESSIONKEY + ">" + encSKey + "</" + AEPSConstants.SESSIONKEY + ">";
            }
            if (expDate != null) {
                serverRequest += "<" + AEPSConstants.EXPDATE + ">" + Base64Coder.encodeString(expDate) + "</" + AEPSConstants.EXPDATE + ">";
            }
            if (hmac != null) {
                serverRequest += "<" + AEPSConstants.HMAC + ">" + hmac + "</" + AEPSConstants.HMAC + ">";
            }
            if (srcAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTAADHAAR + ">" + Base64Coder.encodeString(srcAadhaarNo) + "</" + AEPSConstants.CUSTAADHAAR + ">";
            }
            if (dstAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.BENAADHAAR + ">" + Base64Coder.encodeString(dstAadhaarNo) + "</" + AEPSConstants.BENAADHAAR + ">";
            }
            if (bcoPinCode != null) {
                serverRequest += "<" + AEPSConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + AEPSConstants.BCOPINCODE + ">";
            }

            if (srcIINNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTIIN + ">" + Base64Coder.encodeString(srcIINNo) + "</" + AEPSConstants.CUSTIIN + ">";
            }
            if (dstIINNo != null) {
                serverRequest += "<" + AEPSConstants.BENIIN + ">" + Base64Coder.encodeString(dstIINNo) + "</" + AEPSConstants.BENIIN + ">";
            }

            if (cusAcNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + AEPSConstants.CUSTACCNO + ">";
            }

            if (cusName != null) {
                serverRequest += "<" + AEPSConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + AEPSConstants.CUSTNAME + ">";
            }

            if (posMode != null) {
                serverRequest += "<" + AEPSConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + AEPSConstants.POSMODE + ">";
            }

            if (track2 != null) {
                serverRequest += "<" + AEPSConstants.TRACK2 + ">" + Base64Coder.encodeString(track2) + "</" + AEPSConstants.TRACK2 + ">";
            }
            
            if("YES".equalsIgnoreCase(RdChecking)){
                serverRequest += "<" + AEPSConstants.RD_DPID + ">" + Base64Coder.encodeString(aepsForm.getDpId()) + "</" + AEPSConstants.RD_DPID + ">";
                serverRequest += "<" + AEPSConstants.RD_RDSID + ">" + Base64Coder.encodeString(aepsForm.getRdServiceId()) + "</" + AEPSConstants.RD_RDSID + ">";
                serverRequest += "<" + AEPSConstants.RD_RDSVER + ">" + Base64Coder.encodeString(aepsForm.getRdServiceVersion()) + "</" + AEPSConstants.RD_RDSVER + ">";
                serverRequest += "<" + AEPSConstants.RD_DC + ">" + Base64Coder.encodeString(aepsForm.getDc()) + "</" + AEPSConstants.RD_DC + ">";
                serverRequest += "<" + AEPSConstants.RD_MI + ">" + Base64Coder.encodeString(aepsForm.getMi()) + "</" + AEPSConstants.RD_MI + ">";
                serverRequest += "<" + AEPSConstants.RD_MC + ">" + aepsForm.getMc() + "</" + AEPSConstants.RD_MC + ">";
            }

            serverRequest += "</AEPSRequest>";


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
//            serverResponse = new UrlHit().hitServer(serverUrl, serverRequest);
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

            respProcCode = serverResponse.get(AEPSConstants.PROCCODE) == null ? null : serverResponse.get(AEPSConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCode);
            respTransAmt = serverResponse.get(AEPSConstants.TRANSAMT) == null ? null : serverResponse.get(AEPSConstants.TRANSAMT).toString();
            logger.info("respTransAmt:" + respTransAmt);
            respStan = serverResponse.get(AEPSConstants.STAN) == null ? null : serverResponse.get(AEPSConstants.STAN).toString();
            logger.info("respStan:" + respStan);
            respDatetime = serverResponse.get(AEPSConstants.TRANSDATETIME) == null ? null : serverResponse.get(AEPSConstants.TRANSDATETIME).toString();
            logger.info("respDatetime:" + respDatetime);
            respCode = serverResponse.get(AEPSConstants.RESPCODE) == null ? null : serverResponse.get(AEPSConstants.RESPCODE).toString();
            logger.info("respCode:" + respCode);
            respMti = serverResponse.get(AEPSConstants.MTI) == null ? null : serverResponse.get(AEPSConstants.MTI).toString();
            logger.info("respMti:" + respMti);
            balance = serverResponse.get(AEPSConstants.BALANCE) == null ? null : serverResponse.get(AEPSConstants.BALANCE).toString();
            logger.info("balance:" + balance);
            cusAcNo = serverResponse.get(AEPSConstants.CUSTACCNO) == null ? null : serverResponse.get(AEPSConstants.CUSTACCNO).toString();
            logger.info("cusAcNo:" + cusAcNo);
            dstAcNo = serverResponse.get(AEPSConstants.BENACCNO) == null ? null : serverResponse.get(AEPSConstants.BENACCNO).toString();
            logger.info("dstAcNo:" + dstAcNo);
            authCode = serverResponse.get(AEPSConstants.AUTHCODE) == null ? null : serverResponse.get(AEPSConstants.AUTHCODE).toString();
            logger.info("authCode:" + authCode);

            cusName = serverResponse.get(AEPSConstants.CUSTNAME) == null ? null : serverResponse.get(AEPSConstants.CUSTNAME).toString();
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
//            return transDao.insertIsoResponseDetails(transID, null, null, String.valueOf(stan), respProcCode,
//                    field60, respCode, respTransAmt, balance, respMti, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetime, 0);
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

    @Override
    public boolean setFinalResponse() {
        if (!super.setFinalResponse()) {
            return false;
        }

        aepsForm.setStatus(status);
        aepsForm.setReason(reason);
        aepsForm.setTransId(String.valueOf(transID));
        aepsForm.setAccount_No(cusAcNo);
        aepsForm.setDstAccNo(dstAcNo);
        aepsForm.setBcoID(String.valueOf(bcoId));
        aepsForm.setTransDatetime(transactionDatetime);
        aepsForm.setStan(String.valueOf(stan));
        aepsForm.setRrn(rrn);
        aepsForm.setServicePro(serviceProvider);
        aepsForm.setBalance(balance);
        aepsForm.setSrcAadhaarNo(srcAadhaarNo);
        aepsForm.setDstAadhaarNo(dstAadhaarNo);
        aepsForm.setBcoName(bcName);
        aepsForm.setAgentId(agentID);
        aepsForm.setTerminalLoc(terminalLoc);
        aepsForm.setTerminalId(terminalId);
        aepsForm.setAuthCode(authCode);
        aepsForm.setSwitchRRN(switchRRN);
       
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
    
    public String sendTransactionDataToAadhaarVault(Long transID,String aadhaarNo){
        ResourceBundle rb;
        try {
            rb = ResourceBundleObject.getInstance();
            String aadhaarVaultApiUrl=rb.getString("AadhaarVaultApiUrl");
            logger.info("aadhaarVaultApiUrl="+aadhaarVaultApiUrl);
            
            InputStream ins = null;
            aadhaarVaultApiUrl +="/saveTransactionAadhaarData";
            logger.info("aadhaarVaultApiUrl:" + aadhaarVaultApiUrl);
            UrlHit urlHit = new UrlHit();

            String jsonRequest="{\"aadhaarNo\": \""+aadhaarNo+"\",\"transId\": "+transID+"}";
            ins = urlHit.hitHttpJSONData(aadhaarVaultApiUrl, jsonRequest);
            HttpRequestHandler httpRequest = new HttpRequestHandler();
            logger.info("serverUrl1:" + aadhaarVaultApiUrl);
            if (ins.available() > 0) {
                logger.info("input stream : " + ins);
                BufferedReader br = null;
                StringBuilder sb = new StringBuilder();
                String line;
                try {
                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                    logger.info("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                logger.info("sb : " + sb);
                String jsonResponse = sb.toString();
                logger.info("response : " + jsonResponse);
                
                Type stringStringMap = new TypeToken<Map<String, String>>() {}.getType();
                Map<String, String> map = new Gson().fromJson(jsonResponse, stringStringMap);
                
                return map.get("reason");
            }else{
                return null;
            }
            
        } catch (Exception ex) {
            logger.info("Error:"+ex.getLocalizedMessage());
            logger.info("Error:"+ex.getMessage());
            return null;
        }
    }
    }
