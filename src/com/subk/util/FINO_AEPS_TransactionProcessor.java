/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;
import com.google.gson.Gson;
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
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class FINO_AEPS_TransactionProcessor extends AEPS_TransactionProcessor implements IReversalProcessor {

    private int totalAmount;
    private String jsonRequest;
    private String response;
    private Map<String, String> map;

    public FINO_AEPS_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("FINO_AEPS_TransactionProcessor.");
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("FINO_AEPS_TransactionProcessor... initTransactionFlow");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
        if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL) || serviceType.equalsIgnoreCase(Constants.AEPS_RD_FUNDTRANSFER)) {
            if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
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
        if ("YES".equalsIgnoreCase(FloatChecking)) {
            if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        } else {
            floatFlag = null;//No Float Update for FloatSkipper BCO's
        }

//        mti = AEPSConstants.SB_MTI;
        Version = AEPSConstants.FINO_VERSION;
        logger.info("Version:" + Version);
        ServiceID = AEPSConstants.FINO_SERVICEID.get(serviceType);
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

        if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_CASHWITHDRAWAL)) {
            serverUrl = serverUrl + "/FINOAEPSCashwithdrawal";
        } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_BALANCE_ENQUIRY)) {
            serverUrl = serverUrl + "/FINOAEPSBalanceEnquiry";
        }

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
        if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_CASHWITHDRAWAL)) {
            FINOCashwithdrawalRequest requestObj = new FINOCashwithdrawalRequest();
            String merchantID = "99" + String.valueOf(bcoId);
            logger.info("Merchant ID::" + merchantID);
//            requestObj.setBcomobile(merchantID);
            requestObj.setBcomobile(bcoMobile);
            requestObj.setServiceID(ServiceID);
            requestObj.setClientRefID(clientRefID);
            requestObj.setMobileNo(customerMobileNO);
            requestObj.setAadharNo(srcAadhaarNo);
            totalAmount = Integer.parseInt(transAmt);
            requestObj.setTotalAmount(totalAmount);
            requestObj.setBankName(custBankName);
            requestObj.setPidData(pidData);
            requestObj.setnBIN(srcIINNo);
            requestObj.setTerminalId(terminalId);
            requestObj.setiPAddress(ipAddress);
            requestObj.setLatitude(latitude);
            requestObj.setLongitude(longitude);
            requestObj.setiMEIMAC(imeiMac);
            requestObj.setDeviceNo(deviceNO);
            checkSum = clientRefID + "+" + transAmt + "+" + srcAadhaarNo;
            requestObj.setCheckSum(checkSum);
            Gson g = new Gson();
            jsonRequest = g.toJson(requestObj);
            logger.info("FINO CASHWITHDRAWAL JSON REQUEST IS:" + jsonRequest);
        } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_BALANCE_ENQUIRY)) {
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
            requestObj.setTotalAmount(totalAmount);
            requestObj.setBankName(custBankName);
            requestObj.setPidData(pidData);
            requestObj.setnBIN(srcIINNo);
            requestObj.setTerminalId(terminalId);
            requestObj.setiPAddress(ipAddress);
            requestObj.setLatitude(latitude);
            requestObj.setLongitude(longitude);
            requestObj.setiMEIMAC(imeiMac);
            requestObj.setDeviceNo(deviceNO);
            checkSum = clientRefID + "+" + transAmt + "+" + srcAadhaarNo;
            requestObj.setCheckSum(checkSum);
            Gson g = new Gson();
            jsonRequest = g.toJson(requestObj);
            logger.info("FINO BALANCE ENQUIRY JSON REQUEST IS:" + jsonRequest);
        }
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
        String aadhaarVaultResponse = sendTransactionDataToAadhaarVault(transID, encryptAadhaarNo(srcAadhaarNo));
        if (!"success".equalsIgnoreCase(aadhaarVaultResponse)) {
            logger.info("Saving Transaction details(Aadhaar Vault) failed:" + aadhaarVaultResponse);
            status = "S5";
            reason = aadhaarVaultResponse;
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

    @Override
    public boolean setReversalVariables() {
        java.util.Date today = new java.util.Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        ucidR = formatter.format(new java.sql.Timestamp(today.getTime()));
        logger.info(ucidR);
        transactionDatetimeR = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("Reversal TransDatetime:" + transactionDatetimeR);
        mtiR = AEPSConstants.SB_MTI_R;
        logger.info("Reversal MTI:" + mtiR);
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
            return transDao.insertIsoRequestDetails(transID, srcAadhaarNo, dstAadhaarNo, stanR + "", procCode, field60, transAmt, serviceType, rrnR,
                    mtiR, field90, nwMsgId, aiic, srcIINNo, dstIINNo, cancelId, cancelMob, ccyCode, pan, branchId,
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
            serverRequest = "<AEPSRequest>";
            if (mtiR != null) {
                serverRequest += "<" + AEPSConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + AEPSConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + AEPSConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + AEPSConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + AEPSConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + AEPSConstants.TRANSAMT + ">";
            }
            if (transactionDatetimeR != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + AEPSConstants.TRANSDATETIME + ">";
            }
            if (stanR != 0) {
                serverRequest += "<" + AEPSConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + AEPSConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + AEPSConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + AEPSConstants.RRN + ">";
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

            if (transactionDatetime != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + AEPSConstants.TRANSDATETIME_O + ">";
            }

            if (rrn != null) {
                serverRequest += "<" + AEPSConstants.RRN_O + ">" + Base64Coder.encodeString(rrn) + "</" + AEPSConstants.RRN_O + ">";
            }

            if (posMode != null) {
                serverRequest += "<" + AEPSConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + AEPSConstants.POSMODE + ">";
            }

            serverRequest += "</AEPSRequest>";

            logger.info("Reversal requet:" + serverRequest);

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
            logger.info("respMtiR:" + balanceR);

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
                if (stan != Long.valueOf(respStan)) {
                    respCode = "S21";
                    transStatus = "Fail";
                } else {
                    transStatus = "Success";
                }
            }
            logger.info("Req Stan:" + stanR);
            logger.info("Response Stan:" + respStanR);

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
