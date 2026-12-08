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
import com.subk.karnataka.AEPSRequest;
import com.subk.karnataka.AEPSResponse;
import com.subk.karnataka.KarnatakaAPIService;
import com.subk.karnataka.KarnatakaAPIServiceImpl;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Saiampolu
 */
public class KB_AEPS_AadharAuthentication extends AEPS_TransactionProcessor{
    
    public String serverResponse;
    public KB_AEPS_AadharAuthentication(AEPS_TransactionForm aepsForm){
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
            panNo = tDao.getPanNumber(bcoId);
            logger.info("pan Number: "+panNo);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("KarnatakaApiUrl");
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
            
            if(panNo == null || "".equalsIgnoreCase(panNo)){
                status = "S6";
                reason = "PanNo is missing";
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
        AEPSRequest authRequest = new AEPSRequest();
        authRequest.setPanNumber(panNo);
        authRequest.setCustAadhaarNo(srcAadhaarNo);
        authRequest.setTerminalLocation(terminalLoc);
        authRequest.setBcoId(String.valueOf(bcoId));
        authRequest.setStateId(stateId);
        authRequest.setIpAddress(ipAddress);
        authRequest.setData(aepsForm.getFingerPrint());
        authRequest.setDpId(aepsForm.getDpId());
        authRequest.setExpDate(aepsForm.getPublicKeyExpDate());
        authRequest.setBiometricType(aepsForm.getBiometricType());
        authRequest.setMc(aepsForm.getMc());
        authRequest.setMi(aepsForm.getMi());
        authRequest.setRdsId(aepsForm.getRdServiceId());
        authRequest.setRdsVer(aepsForm.getRdServiceVersion());
        authRequest.setSkey(aepsForm.getSessionKey());
        authRequest.setTerminalId(terminalId);
        authRequest.setStan(String.valueOf(stan));
        authRequest.setHmac(aepsForm.getHmac());
        authRequest.setDc(aepsForm.getDc());
        authRequest.setPincode(bcoPinCode);
        authRequest.setLatitude(aepsForm.getLatitude());
        authRequest.setLongitude(aepsForm.getLongitude());
        
        
        if(!"".equalsIgnoreCase(aepsForm.getTrack2())){
            authRequest.setProc_code("320000");
        }else{
            authRequest.setProc_code("000000");
        }
        
        authRequest.setAmount("");
        authRequest.setRrn(rrn);
        
        serverRequest = new Gson().toJson(authRequest);
        return true;
    }
    
    @Override
    public boolean sendServerRequest() {
         try {
            logger.info("serverUrl:" + serverUrl);
            logger.info("serverRequest:" + serverRequest);
            KarnatakaAPIService karnatakaAPIService=new KarnatakaAPIServiceImpl();
            APIResponse apiResponse=karnatakaAPIService.doCashWithdrawal(serverRequest, serverUrl);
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
        AEPSResponse authResponse = new Gson().fromJson(serverResponse, AEPSResponse.class);
        respCode = authResponse.getResponsecode();
        return true;
        
    }
    
    @Override
    public boolean setFinalResponse() {
        aepsForm.setStatus(respCode);
        return true;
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
}
