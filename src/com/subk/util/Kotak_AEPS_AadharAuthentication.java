/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.util;

import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.kotak.AadharAuthRequest;
import com.subk.kotak.AadharAuthResponse;
import com.subk.kotak.KotakAPIService;
import com.subk.kotak.KotakAPIServiceImpl;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Sai Ampolu
 */
public class Kotak_AEPS_AadharAuthentication extends AEPS_TransactionProcessor{
    
    String serverResponse;
    String txnId;
    public Kotak_AEPS_AadharAuthentication(AEPS_TransactionForm aepsForm){
        super(aepsForm);
    }
    
     @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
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
            
                serverUrl = serverUrl + "/doAadharAuthentication";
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
        AadharAuthRequest authRequest = new AadharAuthRequest();
        authRequest.setUid(srcAadhaarNo);
        authRequest.setData(aepsForm.getFingerPrint());
        authRequest.setDpId(aepsForm.getDpId());
        authRequest.setCi(aepsForm.getPublicKeyExpDate());
        authRequest.setMc(aepsForm.getMc());
        authRequest.setMi(aepsForm.getMi());
        authRequest.setRdsId(aepsForm.getRdServiceId());
        authRequest.setRdsVer(aepsForm.getRdServiceVersion());
        authRequest.setSkey(aepsForm.getSessionKey());
        authRequest.setUdc(terminalId);
        authRequest.setTxnId(String.valueOf(stan));
        authRequest.setHmac(aepsForm.getHmac());
        authRequest.setDc(aepsForm.getDc());
        
        serverRequest = new Gson().toJson(authRequest);
        return true;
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
        AadharAuthResponse authResponse = new Gson().fromJson(serverResponse, AadharAuthResponse.class);
        respCode = authResponse.getStatus();
        reason = authResponse.getReason();
        txnId = authResponse.getTxnId();
        return true;
        
    }

     @Override
    public boolean setFinalResponse() {
        aepsForm.setStatus(respCode);
        return true;
    }
    
    
}
