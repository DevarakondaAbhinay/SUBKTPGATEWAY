/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.form.FINOFundTransferRequest;
import com.subk.util.Constants;
import java.util.HashMap;

/**
 *
 * @author Karthik
 */
public abstract class FINODMTValidator extends TransactionValidator implements IFINODMT_Validator {

    private com.uniphore.log.Log log = new com.uniphore.log.Log();
    protected org.apache.log4j.Logger logger = log.getLogger(FINODMTValidator.class);
    protected boolean isValid;
    protected String FloatChecking;
    protected String reason;
    protected String transType;

    Validations validations = new Validations();

    public String getFloatChecking() {
        return FloatChecking;
    }

    public String getReason() {
        return reason;
    }

    public boolean isValid() {
        return isValid;
    }

    public FINODMTValidator(FINOFundTransferRequest finoFundTransferRequest, String transType) {
        this.transType = transType;
        initValidate(finoFundTransferRequest);
    }

    public FINODMTValidator() {
    }

    private void initValidate(FINOFundTransferRequest finoFundTransferRequest) {
        if (!validateBcoProfile(finoFundTransferRequest.getBcoMobileNo(), finoFundTransferRequest.getBcoPin()) || !validateCustomerDetails(finoFundTransferRequest.getCustomerMobileNo(), finoFundTransferRequest.getCustomerName()) || !validateBeneficiearyDetails(finoFundTransferRequest.getBeneName(), finoFundTransferRequest.getBeneAccountNo(), finoFundTransferRequest.getBeneIFSCCode()) || !validateAmount(finoFundTransferRequest.getAmount())) {
            isValid = false;
            return;
        } else {
            isValid = true;
        }
        extraValdiate(finoFundTransferRequest);
    }

    @Override
    public boolean validateBcoProfile(String bcoMobile, String bcoPin) {
        if (bcoMobile == null || bcoPin == null) {
            reason = "Invalid BCO Details";
            return false;
        }
        HashMap bcValidationHM = validations.validateBCProfile(bcoMobile, bcoPin);
        logger.info("Validation response of bco_profile:" + bcValidationHM);
        String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(bcVStatus)) {
            reason = bcValidationHM.get("REASON").toString();
            return false;
        }

        return true;
    }

    @Override
    public boolean validateCustomerDetails(String custMobileNo, String custName) {
        if ((custMobileNo == null) || (custMobileNo.length() < 10) || custMobileNo.equalsIgnoreCase("")) {
            reason = "Invalid Customer Mobile Number";
            return false;
        }
        if ((custName == null) || custName.equalsIgnoreCase("")) {
            reason = "Invalid Customer Name";
            return false;
        }
        return true;
    }

    @Override
    public boolean validateBeneficiearyDetails(String beneName, String beneAccNo, String beneIFSC) {
        if ((beneName == null) || beneName.equalsIgnoreCase("")) {
            reason = "Invalid Beneficiary Name";
            return false;
        }
        if ((beneAccNo == null) || beneAccNo.equalsIgnoreCase("")) {
            reason = "Invalid Beneficiary Account Number";
            return false;
        }
        if (beneIFSC == null || beneIFSC.equalsIgnoreCase("")) {
            reason = "Invalid Beneficiary IFSC Details";
            return false;
        }
        return true;
    }

    @Override
    public boolean validateAmount(String amount) {
        logger.info("amount:" + amount);
        try {
            if (amount == null || Integer.valueOf(amount) == 0) {
                reason = "Invalid transaction Amount";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Invalid Transaction Amount";
            return false;
        }
    }

    @Override
    public boolean isBcoHaveValidFloat(int bcoID, float transAmount, String floatFlag, String bcoMobile, String serviceType) {

        TransactionValidator tvalidator = new TransactionValidator();
        int floatChecking = isBcoTransTypeValidForFloatChecking(bcoMobile, serviceType);
        if (floatChecking == 1) {
            if (!tvalidator.isBcoHaveValidFloat(bcoID, transAmount, floatFlag)) {
                reason = tvalidator.getReason();
                return false;
            }
            FloatChecking = "YES";
        } else if (floatChecking == 2) {
            reason = tvalidator.getReason();
            return false;
        }
        return true;
    }

    private void extraValdiate(FINOFundTransferRequest finoFundTransferRequest) {
        String bcoMobile = finoFundTransferRequest.getBcoMobileNo();
        String serviceProvider = new TransactionDao().getBCOBank(bcoMobile);
        String cusMobile = finoFundTransferRequest.getCustomerMobileNo();
        int transAmt = Integer.parseInt(finoFundTransferRequest.getAmount());
        String serviceType = finoFundTransferRequest.getServiceType();

        if (!isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, transAmt, serviceType)) {
            isValid = false;
            return;
        }

        int bcoId = new TransactionDao().getBcoId(finoFundTransferRequest.getBcoMobileNo());
        if (!isBcoHaveValidFloat(bcoId, Float.valueOf(finoFundTransferRequest.getAmount()), Constants.DEC_FLOAT_FLAG, bcoMobile, serviceType)) {
            isValid = false;
            return;
        }

        isValid = true;
    }

}
