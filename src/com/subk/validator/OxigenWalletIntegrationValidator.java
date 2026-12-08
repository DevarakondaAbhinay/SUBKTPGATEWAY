/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.form.OxigenWalletIntegrationForm;
import com.subk.util.Constants;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class OxigenWalletIntegrationValidator {

    private Logger logger = Logger.getLogger(OxigenWalletIntegrationValidator.class);
    private String reason;

    public String getReason() {
        return reason;
    }

    public boolean initValid(OxigenWalletIntegrationForm oxiForm) {
        String bcoMobile = oxiForm.getBcoMobile();
        logger.info("bcoMobile:" + bcoMobile);
        if (bcoMobile == null) {
            reason = "Bco Mobile missing";
            return false;
        }
        String bcoPin = oxiForm.getBcoPin();

        if (bcoPin == null) {
            reason = "Bco pin missing";
            return false;
        }

        TransactionValidator tValidator = new TransactionValidator();
        if (!tValidator.isValidBcoProfile(oxiForm.getBcoMobile(), oxiForm.getBcoPin())) {
            reason = tValidator.getReason();
            return false;
        }

        String cusMobile = oxiForm.getBcoMobile();
        logger.info("cusMobile:" + cusMobile);

        if (cusMobile == null) {
            reason = "customer mobile missing";
            return false;
        }

       


        return true;
    }

    public boolean isValidVerifyWalletRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }
        return true;
    }

    public boolean isValidCreatWalletRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }

        String dob = oxiForm.getDob();
        logger.info("dob:" + dob);

        if (oxiForm.getDob() == null) {
            reason = "DOB missing";
            return false;
        }

        String customerName = oxiForm.getCustomerName();
        logger.info("customerName:" + customerName);

        if (customerName == null) {
            reason = "Name missing";
            return false;
        }

        String otp = oxiForm.getCustomerName();
        logger.info("OTP:" + otp);

        if (otp == null) {
            reason = "OTP missing";
            return false;
        }

        
         String serviceType = oxiForm.getServiceType();
        logger.info("serviceType:" + serviceType);

        if (serviceType == null) {
            reason = "Service Type missing";
            return false;
        }


        if (!(oxiForm.getServiceType()).equalsIgnoreCase(Constants.OXIGEN_WALLET_CREATION)) {
            reason = "Invalid service type";
            return false;
        }
        
        
        return true;
    }

    public boolean isValidBalanceRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }


        String serviceType = oxiForm.getServiceType();
        logger.info("serviceType:" + serviceType);

        if (serviceType == null) {
            reason = "Service Type missing";
            return false;
        }


        if (!(oxiForm.getServiceType()).equalsIgnoreCase(Constants.OXIGEN_WALLET_BALANCE)) {
            reason = "Invalid service type";
            return false;
        }
        
        

        return true;
    }

    public boolean isValidSendOTPRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }
        return true;
    }

    public boolean isValidLoadRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }

        String amount = oxiForm.getAmount();
        logger.info("amount:" + amount);

        if (amount == null) {
            reason = "Amount missing";
            return false;
        }

        TransactionValidator tValidator = new TransactionValidator();

        TransactionDao tDao = new TransactionDao();
        int bcoId = tDao.getBcoId(oxiForm.getBcoMobile());
        tDao.closeDBConnections();
        if (!tValidator.isBcoHaveValidFloat(bcoId, Integer.valueOf(oxiForm.getAmount()), Constants.DEC_FLOAT_FLAG)) {
            reason = tValidator.getReason();
            return false;

        }
        
        
        String serviceType = oxiForm.getServiceType();
        logger.info("serviceType:" + serviceType);

        if (serviceType == null) {
            reason = "Service Type missing";
            return false;
        }


        if (!(oxiForm.getServiceType()).equalsIgnoreCase(Constants.OXIGEN_WALLET_TOPUP)) {
            reason = "Invalid service type";
            return false;
        }
        
        
        return true;
    }

    public boolean isValidWalletToBankRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }

        String accountNo = oxiForm.getAccountNo();
        logger.info("amount:" + accountNo);

        if (oxiForm.getAccountNo() == null) {
            reason = "Account number missing";
            return false;
        }

        String ifscCode = oxiForm.getIfscCode();
        logger.info("ifscCode:" + ifscCode);

        if (oxiForm.getIfscCode() == null) {
            reason = "IFSC missing";
            return false;
        }


        if (oxiForm.getBenificiaryName() == null) {
            reason = "Benificiary Name missing";
            return false;
        }

        String otp = oxiForm.getOtp();
        logger.info("OTP:" + otp);

        if (otp == null) {
            reason = "OTP missing";
            return false;
        }

        String amount = oxiForm.getAmount();
        logger.info("amount:" + amount);

        if (oxiForm.getAmount() == null) {
            reason = "Amount missing";
            return false;
        }
        
        
        
         String serviceType = oxiForm.getServiceType();
        logger.info("serviceType:" + serviceType);

        if (serviceType == null) {
            reason = "Service Type missing";
            return false;
        }


        if (!(oxiForm.getServiceType()).equalsIgnoreCase(Constants.OXIGEN_WALLET_TO_BANK)) {
            reason = "Invalid service type";
            return false;
        }
        
        

        return true;
    }

    public boolean isValidAccountVerificationRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }

        String accountNumber = oxiForm.getAccountNo();
        logger.info("accountNumber:" + accountNumber);

        if (oxiForm.getAccountNo() == null) {
            reason = "Account number missing";
            return false;
        }

        String ifscCode = oxiForm.getIfscCode();
        logger.info("ifscCode:" + ifscCode);

        if (oxiForm.getIfscCode() == null) {
            reason = "IFSC missing";
            return false;
        }

        String benificiaryName = oxiForm.getBenificiaryName();
        logger.info("benificiaryName:" + benificiaryName);

        if (benificiaryName == null) {
            reason = "Benificiary Name missing";
            return false;
        }

        String otp = oxiForm.getOtp();
        logger.info("OTP:" + otp);

        if (otp == null) {
            reason = "OTP missing";
            return false;
        }



        return true;
    }

    public boolean isValidVerificationCodeRequest(OxigenWalletIntegrationForm oxiForm) {

        if (!initValid(oxiForm)) {
            return false;
        }
        return true;
    }
}
