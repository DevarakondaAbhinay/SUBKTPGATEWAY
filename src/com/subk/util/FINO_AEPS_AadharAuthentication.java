/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.json.FINOBalanceEnquiryRequest;
import com.subk.json.FINOCashwithdrawalRequest;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.common.UrlHit;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Saiampolu
 */
public class FINO_AEPS_AadharAuthentication extends AEPS_TransactionProcessor {
    
    private int totalAmount;
    private String jsonRequest;
    private String response;
    private Map<String, String> map;

    public FINO_AEPS_AadharAuthentication(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("FINO_AEPS_Authentication_TransactionProcessor.");
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("FINO_AEPS_Authentication_TransactionProcessor... initTransactionFlow");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

//        mti = AEPSConstants.SB_MTI;
        Version = AEPSConstants.FINO_VERSION;
        logger.info("Version:" + Version);
        ServiceID = AEPSConstants.FINO_AUTH_SERVID;
        logger.info("ServiceID:" + ServiceID);
        if (Version == null || ServiceID == null) {
            logger.info("Bank Constans are not defined");
            status = "S5";
            reason = "Bank Constans are not defined";
            return false;
        }
        return true;
    }

    @Override
    public boolean setDBVariables() {

        TransactionDao tDao = null;
        tDao = new TransactionDao();
        bcoId = Integer.valueOf(tDao.getBcoId(bcoMobile));
        logger.info("BcoId:" + bcoId);
        serviceProvider = tDao.getBCOBank(bcoMobile);
        logger.info("Service provider:" + serviceProvider);
        if ("SKO".equalsIgnoreCase(serviceProvider)) {
            bankId = "027";
        } else {
            bankId = tDao.getBankId(serviceProvider);
        }
        logger.info("Bank id:" + bankId);
        ResourceBundle rb;
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_AEPS");
        } catch (Exception ex) {
            Logger.getLogger(FINO_AEPS_TransactionProcessor.class.getName()).log(Level.SEVERE, null, ex);
        }

            serverUrl = serverUrl + "/FINOAEPSAuthentication";
        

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
        if (terminalId == null) {
            status = "S5";
            reason = "Bco terminal Id is null";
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
        //code to set Complete server url
//            serverUrl = "http://" + serverUrl + AEPSConstants.AXIS_AEPS_DEMO_URL;
        logger.info("URL:" + serverUrl);
        return true;

    }

    @Override
    public boolean generateRRN() {
        if (!super.generateRRN()) {
            return false;
        }
//        char[] CHARSET_AZ_09 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
//        Random random = new SecureRandom();
//        char[] result = new char[25];
//        for (int i = 0; i < result.length; i++) {
//            // picks a random index out of character set > random character
//            int randomCharIndex = random.nextInt(CHARSET_AZ_09.length);
//            result[i] = CHARSET_AZ_09[randomCharIndex];
////   System.out.println(new String(result));
        return true;
    }

    @Override
    public boolean createServerRequest() {
        clientRefID = String.valueOf(transID);
        logger.info("clientRefID:" + clientRefID);
        
        FINOBalanceEnquiryRequest requestObj = new FINOBalanceEnquiryRequest();
        String merchantID = "99" + String.valueOf(bcoId);
        logger.info("Merchant ID::" + merchantID);
        //requestObj.setBcomobile(merchantID);
        requestObj.setBcomobile(bcoMobile);
        requestObj.setServiceID(ServiceID);
        requestObj.setClientRefID(clientRefID);
        requestObj.setMobileNo(customerMobileNO);
        requestObj.setAadharNo(srcAadhaarNo);
        totalAmount = Integer.parseInt(transAmt);
        requestObj.setTotalAmount(null);
        requestObj.setBankName(custBankName);
        requestObj.setPidData(aepsForm.getFingerPrint());
        requestObj.setnBIN("");
        requestObj.setTerminalId("");
        requestObj.setiPAddress("10.11.10.11");
        requestObj.setLatitude(latitude);
        requestObj.setLongitude(longitude);
        requestObj.setiMEIMAC("0");
        requestObj.setDeviceNo("0");
        checkSum = clientRefID + "+" + bcoMobile + "+" + srcAadhaarNo;
        requestObj.setCheckSum(checkSum);
        Gson g = new Gson();
        jsonRequest = g.toJson(requestObj);
        logger.info("FINO AUTHENTICATION JSON REQUEST IS:" + jsonRequest);
        
        return true;
    }

    @Override
    public boolean sendServerRequest() {
        try {
            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();

            ins = urlHit.hitHttpJSONData(serverUrl, jsonRequest);
            HttpRequestHandler httpRequest = new HttpRequestHandler();
            logger.info("serverUrl1:" + serverUrl);
            if (ins.available() > 0) {
                System.out.println("input stream : " + ins);
                BufferedReader br = null;
                StringBuilder sb = new StringBuilder();
                String line;
                try {
                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("sb : " + sb);
                response = sb.toString();
                System.out.println("response : " + response);
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

//    @Override
//    public boolean saveRequestDetails() {
//        return true;
//    }
//
//    @Override
//    public boolean saveResponseDetails() {
//        return true;
//    }
    @Override
    public boolean readSeverResponse() {

        Gson g = new Gson();
        Type stringStringMap = new TypeToken<Map<String, String>>() {
        }.getType();
        map = g.fromJson(response, stringStringMap);
        balance = map.get("availableBalance") == null ? null : map.get("availableBalance");
        respTransAmt = map.get("amount") == null ? null : map.get("amount");
        logger.info("Server Response:" + map);
        if (map.get("status").equalsIgnoreCase("00")) {
            logger.info("transStatus = \"Success\"");
            transStatus = "Success";
            respCode = "00";
        } else {
            logger.info("transStatus = \"Fail\"");
            transStatus = "Fail";
            respCode = map.get("status");
        }
        return true;

    }

    @Override
    public boolean saveTransDetails() {
        TransactionDao transDao = new TransactionDao();
        transID = transDao.insertAEPSTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, null, serviceProvider, transStatus, channel, authType, remarks, aepsForm.getLoanAccountNo());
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
    public boolean saveResponseDetails() {
        TransactionDao transDao = new TransactionDao();
        try {
            String dstAadhaarNoEncrypted = null;
            if (dstAadhaarNo != null) {
                dstAadhaarNoEncrypted = encryptAadhaarNo(dstAadhaarNo);
            }
            return transDao.insertIsoResponseDetails(transID, null, null, String.valueOf(stan), respProcCode,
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
        aepsForm.setBalance(map.get("availableBalance") == null ? null : map.get("availableBalance"));
        aepsForm.setSrcAadhaarNo(srcAadhaarNo);
        aepsForm.setDstAadhaarNo(dstAadhaarNo);
        aepsForm.setBcoName(bcName);
        aepsForm.setAgentId(agentID);
        aepsForm.setTerminalLoc(terminalLoc);
        aepsForm.setTerminalId(terminalId);
        aepsForm.setAuthCode(authCode);
        transForm.setBcoID(String.valueOf(bcoId));
        transForm.setBankAssociated(serviceProvider);
        transForm.setBcoMobile(bcoMobile);
        transForm.setCusMobileNo(custMobile);
        transForm.setTransType(transType);
        transForm.setServiceType(serviceType);
        transForm.setTransAMT(transAmt);
        transForm.setBcoStatus(status);
        transForm.setBcoReason(reason);
        transForm.setCusName(cusName);
        return true;
    }

}
