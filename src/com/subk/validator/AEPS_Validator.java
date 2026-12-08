/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.AEPS_TransactionForm;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna
 */
public abstract class AEPS_Validator extends TransactionValidator implements IAEPS_Validator {

    protected boolean isValid;
    protected String FloatChecking;
    protected String RdChecking;
//    protected String reason;
//    protected Logger logger = new Log().getLogger(AEPS_Validator.class);
//
    public boolean isValid() {
        return isValid;
    }

    public String getFloatChecking() {
        return FloatChecking;
    }
    
    public String getRdChecking() {
        return RdChecking;
    }
//
//    public String getReason() {
//        return reason;
//    }

    public AEPS_Validator(AEPS_TransactionForm transForm) {
        initValidate(transForm);
    }
       
    private void initValidate(AEPS_TransactionForm transForm) {
        if (!isValidBcoProfile(transForm.getBcoMobile(), transForm.getBcoPin()) || !isValidCustomerAadhaar(transForm.getSrcAadhaarNo()) || !isValidCustomerIIN(transForm.getSrcIINNo()) || !isValidCustomerFP(transForm.getFingerPrint()) || !isValidHmac(transForm.getHmac()) || !isValidSkey(transForm.getSessionKey()) || !isValidPublicKeyExpDate(transForm.getPublicKeyExpDate()) || !isValidPOSMode(transForm.getPosMode()) || !isValidRequestDateTime(transForm.getTransDatetime())) {
            isValid = false;
            return;
        } else {
            isValid = true;
        } 

        extraValdiate(transForm);
    }

    @Override
    public boolean isValidCustomerAadhaar(String customerAadhaar) {
        logger.debug("customerAadhaar:" + customerAadhaar);
        if (customerAadhaar == null || customerAadhaar.length() < 12) {
            reason = "Invalid customer Aadhaar number";
            return false;
        }

        return true;
    }

    @Override
    public boolean isValidCustomerIIN(String customerIIN) {
        logger.info("customerIIN:" + customerIIN);
        if (customerIIN == null || customerIIN.length() < 6) {
            reason = "Invalid customer IIN number";
            return false;
        }
        return true;
    }

    @Override
    public boolean isValidSkey(String skey) {
//        logger.info("skey:" + skey);
        if (skey == null) {
            reason = "Invalid Skey";
            return false;
        }
        return true;
    }

    @Override
    public boolean isValidHmac(String hmac) {
//        logger.info("hmac:" + hmac);
        if (hmac == null) {
            reason = "Invalid HMAC";
            return false;
        }
        return true;
    }

    @Override
    public boolean isValidCustomerFP(String fp) {
//        logger.info("fp:" + fp);
        if (fp == null) {
            reason = "Invalid Customer FP";
            return false;
        }
        return true;
    }

    @Override
    public boolean isValidRequestDateTime(String reqDateTime) {
        logger.info("ReqDateTime:" + reqDateTime);
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String allowedDiff = rb.getString("AllowedMntsDiff");
            logger.info("allowedDiff:" + allowedDiff);
            if (allowedDiff == null) {
                reason = "Allowed Time is not Defined in Server";
                return false;
            }
            int allowedMinDiff = Integer.valueOf(allowedDiff);
            if (reqDateTime == null || allowedMinDiff == 0) {
                reason = "Invalid ReqDateTime";
                return false;
            }
            Date dt = new Date();
            logger.info("Current Date Time:" + dt);
            long currTime = dt.getTime();
            logger.info("Current Date Time in MillSec:" + currTime);
            SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
            logger.info("Req Date Time:" + df.parse(reqDateTime));
            long reqTime = df.parse(reqDateTime).getTime();
            logger.info("Req datetime in MillSec: " + reqTime);
            long diff = currTime - reqTime;
            logger.info("Time diff:" + diff);
            if (diff < -(180*1000)) {
                reason = "Mobile/System time is faster than server time, please go to settings and change the time";
                return false;
            }
            int mints = (int) (diff / (60 * 1000));
            logger.info("Diff in Mints:" + mints);
            if (mints <= allowedMinDiff) {
                return true;
            } else {
                reason = "Invalid User Time ";
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getStackTrace());
            reason = e.getMessage();
            return false;
        }

    }

    @Override
    public boolean isValidPublicKeyExpDate(String expiryDatetime) {
        logger.info("ExpiryDatetime:" + expiryDatetime);
        if (expiryDatetime == null) {
            reason = "Invalid publickey expiry date";
            return false;
        }
        return true;
    }

    @Override
    public boolean isValidPOSMode(String posMode) {
        logger.info("posMode:" + posMode);
        if (posMode == null) {
            reason = "Invalid POSMode";
            return false;
        }
        return true;
    }

    public boolean isBcoHaveValidFloat(int bcoID, float transAmount, String floatFlag) {
        TransactionValidator tvalidator = new TransactionValidator();
        if (!tvalidator.isBcoHaveValidFloat(bcoID, transAmount, floatFlag)) {
            reason = tvalidator.getReason();
            return false;
        }

        return true;
    }
    
    public boolean isBcoHaveValidFloat(int bcoID, float transAmount, String floatFlag,String bcoMobile,String serviceType){
 
        TransactionValidator tvalidator = new TransactionValidator();
        int floatChecking=isBcoTransTypeValidForFloatChecking(bcoMobile,serviceType);
        if(floatChecking==1){
            if (!tvalidator.isBcoHaveValidFloat(bcoID, transAmount, floatFlag)) {
                reason = tvalidator.getReason();
                return false;
            }
           FloatChecking="YES";
        }else if(floatChecking==2){
           reason = tvalidator.getReason();
           return false;
        }
         return true;
     }
    }
