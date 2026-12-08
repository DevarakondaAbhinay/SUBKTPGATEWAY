/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.core.RB_BC_LoginProcessor;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.RBL_BC_CSR_MappingDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.kotak.KotakAPIService;
import com.subk.kotak.KotakAPIServiceImpl;
import com.subk.rb.dao.TransactionRBDao;
import com.subk.rbl.AEPSRequest;
import com.subk.rbl.AEPSResponse;
import com.subk.rbl.RblAPIService;
import com.subk.rbl.RblAPIServiceImpl;
import com.subk.util.AEPSConstants;
import com.subk.util.AEPS_TransactionProcessor;
import com.subk.util.Constants;
import com.subk.util.MyException;
import com.subk.util.RRN_Formation;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

/**
 *
 * @author suresh
 */
public class RB_AEPS_XML_TransactionProcessor extends AEPS_TransactionProcessor{
    
    private String deviceId;
    private String csrId;
    private String csrPassword;
    private String freshnessFactor;
    public String serverResponse;
    public long requestID;
    
    public RB_AEPS_XML_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("RBL_AEPS_TransactionProcessor.");
    }
    
    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("RB_AEPS_TransactionProcessor... initTransactionFlow");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
        if (respCode != null && (respCode.equalsIgnoreCase("1156"))) {
            logger.info("FreshessFactor mismatch");
//            RB_BC_LoginProcessor loginProcessor = new RB_BC_LoginProcessor();
//            loginProcessor.doLogin(bcoId);
        }


        if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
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
        if("YES".equalsIgnoreCase(FloatChecking)){
            if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        }else{
            floatFlag=null;//No Float Update for FloatSkipper BCO's
        }
       
        
        mti = AEPSConstants.RB_MTI;
        logger.info("MTI:" + mti);
        logger.info("procCode before:" + AEPSConstants.RB_PROCODE);
        procCode = AEPSConstants.RB_PROCODE.get(serviceType);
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

        TransactionDao tDao = null;
        RBL_BC_CSR_MappingDao mappingDao = null;
        BCOTerminalDetailsDao terminalDao=null;
        try {
            tDao = new TransactionDao();

            bcoId = (tDao.getBcoId(bcoMobile));
            logger.info("BcoId:" + bcoId);
            serviceProvider = tDao.getBCOBank(bcoMobile);
            logger.info("Service provider:" + serviceProvider);
            if("SKO".equalsIgnoreCase(serviceProvider))
                bankId="002";
            else
                bankId = tDao.getBankId(serviceProvider);
            logger.info("Bank id:" + bankId);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("RblApiUrl");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }

            if(Constants.AEPS_RD_CASHWITHDRAWAL.equalsIgnoreCase(serviceType))
                serverUrl = serverUrl + "/doCashWithdrawal";
            else if(Constants.AEPS_RD_BALANCEENQUIRY.equalsIgnoreCase(serviceType))
                serverUrl = serverUrl + "/doBalanceEnquiry";
//            else if(Constants.AEPS_RD_CASHDEPOSIT.equalsIgnoreCase(serviceType))
//                serverUrl = serverUrl + "/doCashDeposit";
            else{
                logger.info("Invalid service type");
                status = "S5";
                reason = "Invalid Service Type";
                return false;
            }
            logger.info("URL:" + serverUrl);

            mappingDao = new RBL_BC_CSR_MappingDao();
            if (!mappingDao.getMappingData(bcoId)) {
                status = "S5";
                reason = "BC Vs CSR mapping data is not available in server";
                return false;
            }

            terminalId = mappingDao.getImei();
            deviceId = mappingDao.getDeviceId();
            csrId = mappingDao.getCsrId();
            csrPassword = mappingDao.getCsrPassword();
            freshnessFactor = mappingDao.getFreshnessFactor();
//            imei = mappingDao.getImei();

            terminalDao= new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(bcoId)) {
                status = "S5";
                reason = "Bco terminal Details are not found";
                return false;
            }
            bcoPinCode = terminalDao.getPincode();
            logger.info("bcoPinCode:" + bcoPinCode);
            
            logger.info("terminalId:" + terminalId);
            logger.info("deviceId:" + deviceId);
            logger.info("csrId:" + csrId);
            logger.info("freshnessFactor:" + freshnessFactor);
//            logger.info("IMEI:"+ imei);

            RB_BC_LoginProcessor loginProcessor = new RB_BC_LoginProcessor();

            if (freshnessFactor == null) {
                boolean flag = loginProcessor.doLogin(bcoId);
                if (!flag) {
                    status = "S5";
                    reason = loginProcessor.getReason();
                    return false;
                } else {
                    freshnessFactor = loginProcessor.getFreshnessFactor();
                }
            }

            return true;

        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            reason = "Unable to get DB varibles";
            return false;
        } finally {
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            if (mappingDao != null) {
                mappingDao.closeDBConnections();
            }
            if (terminalDao != null) {
                terminalDao.closeDBConnections();
            }
        }
    }

    @Override
    public boolean createServerRequest() {
        try {
            AEPSRequest aepsRequest=new AEPSRequest();
            aepsRequest.setRequestid(String.valueOf(requestID));
            if(Constants.AEPS_RD_BALANCEENQUIRY.equalsIgnoreCase(serviceType)){
                aepsRequest.setAmount("0");
            }else{
                aepsRequest.setAmount(transAmt);
            }
            
            aepsRequest.setTerminalid(terminalId);
            aepsRequest.setLocation(terminalLoc);
            aepsRequest.setSessionkey(encSKey);
            aepsRequest.setExpDate(expDate);
            aepsRequest.setHmac(hmac);
            aepsRequest.setPiddata(fingerPrint);
            aepsRequest.setCustAadhaarNo(srcAadhaarNo);
            aepsRequest.setIin(srcIINNo);
            aepsRequest.setBcagentid(csrId);
            aepsRequest.setDevicecode(deviceId);
            aepsRequest.setPincode(bcoPinCode);
            
            if("YES".equalsIgnoreCase(RdChecking)){
                aepsRequest.setDpid(aepsForm.getDpId());
                aepsRequest.setRdsid(aepsForm.getRdServiceId());
                aepsRequest.setRdsver(aepsForm.getRdServiceVersion());
                aepsRequest.setDc(aepsForm.getDc());
                aepsRequest.setMi(aepsForm.getMi());
                aepsRequest.setMc(aepsForm.getMc());
            }
            
            aepsRequest.setSrno(aepsForm.getSrno());
            aepsRequest.setNmpoints(aepsForm.getNmpoints());
            aepsRequest.setNetworkcarrier(aepsForm.getNetworkcarrier());
            aepsRequest.setNetworkstrength(aepsForm.getNetworkstrength());
            aepsRequest.setOsversion(aepsForm.getOsversion());
            if("UPSIDE_DOWN_CAKE".equalsIgnoreCase(aepsForm.getOsversiontype())){
                aepsRequest.setOsversiontype("UPSIDEDOWNCAKE");
            }else{
                aepsRequest.setOsversiontype(aepsForm.getOsversiontype());
            }
            
            aepsRequest.setAppversion(aepsForm.getAppversion());
            
            aepsRequest.setIpaddress(ipAddress);
            aepsRequest.setGeoloclat(latitude);
            aepsRequest.setGeoloclong(longitude);
            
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
            RblAPIService rblAPIService=new RblAPIServiceImpl();
            APIResponse apiResponse=rblAPIService.doAEPSTransaction(serverRequest, serverUrl);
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
        
        respTransAmt=aepsResponse.getAmount();
        respStan=aepsResponse.getRequestid();
        respDatetime=aepsResponse.getResponsetime();
        respCode=aepsResponse.getResponsecode();
        balance=aepsResponse.getBalamt();
        authCode=aepsResponse.getAuthcode();
        
        
        return true;

    }

    @Override
    public boolean saveResponseDetails() {
        TransactionDao transDao = new TransactionDao();
        RBL_BC_CSR_MappingDao mappindDao=new RBL_BC_CSR_MappingDao();
        
        try {
             boolean flag = mappindDao.updateFreshnessFactor(bcoId, freshnessFactor);
            logger.info("Freshness factor update status:"+flag);
            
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
            mappindDao.closeDBConnections();
        }
    }
    
    
    
    
    // newly added methods from its super class
    
     @Override
    public boolean updateTransStatus() {
        TransactionRBDao transDao = new TransactionRBDao();
        try {
            boolean rslt = transDao.updateTransactionStatus(transID, transStatus, remarks);
            if (!rslt) {
                status = "S5";
                reason = transDao.getReason();
                return false;
            }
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
    public boolean saveTransDetails() {     
        TransactionRBDao transDao = new TransactionRBDao();
        logger.info("This RB_AEPS_Xml");
        if(Constants.AEPS_RD_BALANCEENQUIRY.equalsIgnoreCase(serviceType)){
                transAmt="0";
           }
        
        requestID = transDao.getTransId(bcoId);
        logger.info("lastRequestId from 2FA: "+requestID);
        transID = transDao.insertAEPSTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, String.valueOf(requestID), serviceProvider, transStatus, channel, authType, remarks,aepsForm.getLoanAccountNo());
       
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
        transDao.closeDBConnections();
        return true;
    }
    

}
