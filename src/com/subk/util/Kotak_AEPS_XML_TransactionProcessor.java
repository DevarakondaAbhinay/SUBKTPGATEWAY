/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.kotak.AEPSRequest;
import com.subk.kotak.KotakAPIService;
import com.subk.kotak.KotakAPIServiceImpl;
import com.subk.kotak.AEPSResponse;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author suresh
 */
public class Kotak_AEPS_XML_TransactionProcessor extends AEPS_TransactionProcessor{
    
    public Kotak_AEPS_XML_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("Kotak_AEPS_TransactionProcessor.");
    }
    
    public String serverResponse;
    
    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("Kotak_AEPS_TransactionProcessor");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
        if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)
                || serviceType.equalsIgnoreCase(Constants.AEPS_RD_FUNDTRANSFER)) {
            if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
                //TODO Reversal
            }
        }
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

//        if (serviceType.equalsIgnoreCase(Constants.SB_AEPS_CASHDEPOSIT)) {
//            floatFlag = Constants.DEC_FLOAT_FLAG;
//        } else if (serviceType.equalsIgnoreCase(Constants.SB_AEPS_CASHWITHDRAWAL)) {
//            floatFlag = Constants.INC_FLOAT_FLAG;
//        }
        if ("YES".equalsIgnoreCase(FloatChecking)) {
            if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        } else {
            floatFlag = null;//No Float Update for FloatSkipper BCO's
        }

        mti = "1200";
        logger.info("MTI:" + mti);
        logger.info("procCode before:" + AEPSConstants.Kotak_PROCODE);
        procCode = AEPSConstants.Kotak_PROCODE.get(serviceType);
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

        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();
        try {
            bcoId = (tDao.getBcoId(bcoMobile));
            logger.info("BcoId:" + bcoId);
            serviceProvider = tDao.getBCOBank(bcoMobile);
            logger.info("Service provider:" + serviceProvider);
            bankId = tDao.getBankId(serviceProvider);
            logger.info("Bank id:" + bankId);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("KotakApiUrl");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }

            //code to set Complete server url
            if(Constants.AEPS_RD_CASHWITHDRAWAL.equalsIgnoreCase(serviceType))
                serverUrl = serverUrl + "/doCashWithdrawal";
            else if(Constants.AEPS_RD_BALANCEENQUIRY.equalsIgnoreCase(serviceType))
                serverUrl = serverUrl + "/doBalanceEnquiry";
            else{
                logger.info("Invalid service type");
                status = "S5";
                reason = "Invalid Service Type";
                return false;
            }
            logger.info("URL:" + serverUrl);

            BCOTerminalDetailsDao terminalDao = new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(bcoId)) {
                status = "S5";
                reason = "Bco terminal Details are not found";
                return false;
            }
            stateId = terminalDao.getStateId();
            logger.info("stateId:" + stateId);
            if (!terminalDao.loadStateCodeDetails(stateId)) {
                status = "S5";
                reason = "Bco State Code is not Found";
                return false;
            }
            stateId = terminalDao.getStateId();
            logger.info("stateCode:" + stateId);

            BCOLoginForm bcoProfile = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
            bcoId = bcoProfile.getBcoID();
            bcName = bcoProfile.getBcoName();
            terminalId = bcoId + "";
            terminalLoc = bcoProfile.getBcoLocation();
            bcoPinCode = bcoProfile.getPincode();
            serviceProvider = bcoProfile.getBcoBank();

            if (terminalLoc == null) {
                status = "S5";
                reason = "Bco location is null";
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
            hDao.closeDBConnections();
        }

    }
    
    @Override
    public boolean createServerRequest() {
        try {
            AEPSRequest aepsRequest=new AEPSRequest();
            aepsRequest.setProc_code(procCode);
            aepsRequest.setAmount(transAmt);
            aepsRequest.setStan(String.valueOf(stan));
            aepsRequest.setRrn(rrn);
            aepsRequest.setTerminalId(terminalId);
            aepsRequest.setTerminalLocation(terminalLoc);
            aepsRequest.setBcoId(String.valueOf(bcoId));
            aepsRequest.setStateId(stateId);
            aepsRequest.setIpAddress(ipAddress);

//            if (agentID != null) {
//                serverRequest += "<" + AEPSConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + AEPSConstants.AGENTID + ">";
//            }
         
            aepsRequest.setData(fingerPrint);
            
//            if (cusName != null) {
//                serverRequest += "<" + AEPSConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + AEPSConstants.CUSTNAME + ">";
//            }
            aepsRequest.setSkey(encSKey);
            aepsRequest.setExpDate(expDate);
            aepsRequest.setHmac(hmac);
            aepsRequest.setCustAadhaarNo(srcAadhaarNo);
 
//            if (bcoPinCode != null) {
//                serverRequest += "<" + AEPSConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + AEPSConstants.BCOPINCODE + ">";
//            }
            aepsRequest.setCustIIN(srcIINNo);
            
            if("YES".equalsIgnoreCase(RdChecking)){
                aepsRequest.setDpId(aepsForm.getDpId());
                aepsRequest.setRdsId(aepsForm.getRdServiceId());
                aepsRequest.setRdsVer(aepsForm.getRdServiceVersion());
                aepsRequest.setDc(aepsForm.getDc());
                aepsRequest.setMi(aepsForm.getMi());
                aepsRequest.setMc(aepsForm.getMc());
            }

            serverRequest = new Gson().toJson(aepsRequest);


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
            KotakAPIService kotakAPIService=new KotakAPIServiceImpl();
            APIResponse apiResponse=kotakAPIService.doCashWithdrawal(serverRequest, serverUrl);
            serverResponse=apiResponse.getResponseBody();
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
        AEPSResponse aepsResponse = new Gson().fromJson(serverResponse, AEPSResponse.class);
        respProcCode=aepsResponse.getProc_code();
        respTransAmt=aepsResponse.getAmount();
        respStan=aepsResponse.getStan();
        respDatetime=aepsResponse.getTransm_date_time();
        respCode=aepsResponse.getResponsecode();
        balance=aepsResponse.getCustomer_balance();
        authCode=aepsResponse.getUidai_authcode();
        switchRRN =aepsResponse.getSwitch_rrn();
        
        return true;

    }
    @Override
    public boolean setFinalResponse() {
        if (!super.setFinalResponse()) {
            return false;
        }
         aepsForm.setSwitchRRN(switchRRN);

        return true;
    }

}
