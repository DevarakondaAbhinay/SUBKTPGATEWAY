/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.google.gson.Gson;
import com.subk.biometric.BiometricAPIService;
import com.subk.biometric.BiometricAPIServiceImpl;
import com.subk.biometric.BiometricVerificationRequest;
import com.subk.biometric.BiometricVerificationResponse;
import com.subk.core.APIResponse;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.RBL_BC_CSR_MappingDao;
import com.subk.dao.TransactionDao;
import com.subk.encryption.BcoAadhaarFPEncryptor;
import com.subk.form.AEPS_TransactionForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.FINO_AEPS_AadharAuthentication;
import com.subk.util.KB_AEPS_AadharAuthentication;
import com.subk.util.Kotak_AEPS_AadharAuthentication;
import com.subk.util.RB_AEPS_AadhaarAuthentication;
import com.subk.util.SB_AEPS_AadhaarAuthentication;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class BcoFpValidator {

    private Logger logger = Logger.getLogger(BcoFpValidator.class);
    private String status;
    private String reason;

    public String getStatus() {
        return status;
    }

   

    public String getReason() {
        return reason;
    }

    

    public String isValidFP(String bcoMobile, String fingerPrint,String skey,String hmac,String expdate,String biometricType,String posmode,
                            String dpId,String rdSid,String rdSver,String dc,String mi,String mc,String latitude,String longitude,String track2) throws Exception {
        logger.info("####################### Bcsa BioAuthentication #######################");
        TransactionDao tDao=new TransactionDao();
        try {
            if (bcoMobile == null || bcoMobile.length() < 10) {
                return "Invalid bco mobile";
            }
            if (fingerPrint == null) {
                return "Invalid bco fingerprint";
            }
            int bcoId = tDao.getBcoId(bcoMobile);
            String bcoBank = tDao.getBCOBank(bcoMobile);
            logger.info("BcoId:" + bcoId);
            logger.info("Bco Bank:" + bcoBank);

            if (bcoId == 0) {
                logger.info("Invalid bco");
                return "Invalid bco";
            }

            BCOProfileDao bDao = new BCOProfileDao();
            if (!bDao.isBioAuthEnabled(bcoId)) {
                logger.info("Biometric authentication not enabled");
                return "Biometric authentication not enabled";
            }


            String aadhaaNo = bDao.getBcAadhaarNo(bcoId);
            if (aadhaaNo == null || aadhaaNo.length() != 12) {
                logger.info("Aadhaar number not mapped to BC");
                return "Aadhaar number not mapped to BC";
            }


            AEPS_TransactionForm aepsForm = new AEPS_TransactionForm();
            aepsForm.setBcoMobile(bcoMobile);
            aepsForm.setFingerPrint(fingerPrint);
            aepsForm.setSrcAadhaarNo(aadhaaNo);
            aepsForm.setBcoID(String.valueOf(bcoId));
            aepsForm.setBcoBank(bcoBank);
            
            aepsForm.setSessionKey(skey);
            aepsForm.setHmac(hmac);
            aepsForm.setPublicKeyExpDate(expdate);
            aepsForm.setBiometricType(biometricType);
            aepsForm.setPosMode(posmode);
            
            aepsForm.setDpId(dpId);
            aepsForm.setRdServiceId(rdSid);
            aepsForm.setRdServiceVersion(rdSver);
            aepsForm.setDc(dc);
            aepsForm.setMi(mi);
            aepsForm.setMc(mc);
            aepsForm.setTrack2(track2);
//            if(track2 != null || !"".equalsIgnoreCase(track2)){
//                aepsForm.setProcessingCode("320000");
//            }
            
            aepsForm.setLatitude(latitude);
            aepsForm.setLongitude(longitude);
            
            aepsForm.setRdChecking("YES");

//            BcoAadhaarFPEncryptor fpEnc = BcoAadhaarFPEncryptor.getInstatnce();
//            boolean encFlag = fpEnc.encData(aepsForm);
//            if (!encFlag) {
//                logger.info("Unable to encrypt");
//                return "Unable to encrypt";
//            }
            logger.info("HMAC:" + aepsForm.getHmac());
            logger.info("skey:" + aepsForm.getSessionKey());
            logger.info("track2: "+aepsForm.getTrack2());

            String dateTime= DateTimeUtil.getDateTime();
            aepsForm.setTransDatetime(dateTime);
            
            if(bcoBank != null && ("RB".equalsIgnoreCase(bcoBank)||"SKO".equalsIgnoreCase(bcoBank))){
                boolean isRB_BC = true;
                if("SKO".equalsIgnoreCase(bcoBank)){
                    isRB_BC= validateSKO(bcoId);
                }
                if(isRB_BC){
                   logger.info("Enter into RB Adhaar Authentication");
                
                RB_AEPS_AadhaarAuthentication aepsTransation = new RB_AEPS_AadhaarAuthentication(aepsForm);
                if(aepsForm.getStatus().equalsIgnoreCase("00") && aepsForm.getStatus() != null){
                    status = "SUCCESS";
                    return status;
                }else{
                    status = aepsForm.getStatus();
                } 
                }else{
                    logger.info("Enter into FINO Adhaar Authentication");
                
                FINO_AEPS_AadharAuthentication aepsTransation = new FINO_AEPS_AadharAuthentication(aepsForm);
                if(aepsForm.getStatus().equalsIgnoreCase("00") && aepsForm.getStatus() != null){
                    status = "SUCCESS";
                    return status;
                }else{
                    status = aepsForm.getStatus();
                }
                }
              
                
            }
//            else if(bcoBank != null && "ING".equalsIgnoreCase(bcoBank)){
//                logger.info("Kotak Aadhar Authentication");
//                Kotak_AEPS_AadharAuthentication aadharAuthentication = new Kotak_AEPS_AadharAuthentication(aepsForm);
//                if(aepsForm.getStatus().equalsIgnoreCase("00") && aepsForm.getStatus() != null){
//                    status = "SUCCESS";
//                    return status;
//                }else{
//                    return aepsForm.getStatus();
//                }
//            }
            else if(bcoBank != null && "KB".equalsIgnoreCase(bcoBank)){
                logger.info("Karnataka Bank Aadhar Authentication");
                KB_AEPS_AadharAuthentication aadharAuthentication = new KB_AEPS_AadharAuthentication(aepsForm);
                if(aepsForm.getStatus().equalsIgnoreCase("00") && aepsForm.getStatus() != null){
                    status = "SUCCESS";
                    return status;
                }else{
                    return aepsForm.getStatus();
                }
            }
            
//            if (bcoBank != null && bcoBank.equalsIgnoreCase("SB")) {
//                SB_AEPS_AadhaarAuthentication aepsTransation = new SB_AEPS_AadhaarAuthentication(aepsForm);
//            }else if (bcoBank != null && bcoBank.equalsIgnoreCase("RB")) {
//                RB_AEPS_AadhaarAuthentication aepsTransation = new RB_AEPS_AadhaarAuthentication(aepsForm);
//            } else {
//                logger.info("Invalid bco Bank");
//                return "Invalid bco Bank";
//            }

//             status = aepsForm.getStatus();
//             reason = aepsForm.getReason();

//            ResourceBundle rb = ResourceBundleObject.getInstance();
//            String biometricUrl = rb.getString("BiometricApiUrl");
//            if (biometricUrl == null) {
//                status = "S5";
//                reason = "BiometricApiUrl is not defined";
//                return reason;
//            }
//
//            BiometricVerificationRequest verificationRequest=new BiometricVerificationRequest();
//            verificationRequest.setBcoID(aepsForm.getBcoID());
//            verificationRequest.setFpTemplate(fingerPrint);
//            
//            String biometricRequest = new Gson().toJson(verificationRequest);
//            biometricUrl+="/doVerifyAgentFingerPrint";
//            logger.info("biometricUrl:" + biometricUrl);
//            logger.info("Biometric Request:" + biometricRequest);
//            BiometricAPIService biometricAPIService = new BiometricAPIServiceImpl();
//            APIResponse apiResponse = biometricAPIService.doVerifyAgentFingerPrint(biometricRequest, biometricUrl);
//            String biometricResponse = apiResponse.getResponseBody();
//            logger.info("Biometric Response:" + biometricResponse);
//            
//            BiometricVerificationResponse verificationResponse = new Gson().fromJson(biometricResponse, BiometricVerificationResponse.class);
//
//             status = verificationResponse.getStatus();
//             reason = verificationResponse.getReason();
//
//            logger.info("status:" + status);
//            logger.info("reason:" + reason);

            if (status != null && status.equalsIgnoreCase("00")) {
                return "SUCCESS";
            } else {
                return reason;
            }



        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return "Unable to process";
        }
    }
    
     public boolean validateSKO(int bcoId){
        RBL_BC_CSR_MappingDao mappingDao = new RBL_BC_CSR_MappingDao();
            if (!mappingDao.getMappingData(bcoId)) {
                return false;
            }
            return true;
    }
}
