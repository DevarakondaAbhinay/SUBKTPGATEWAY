/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.form.SHG_TransactionForm;
import com.subk.util.Constants;

/**
 *
 * @author Suresh
 */
public class SHG_CashDeposit_Validator extends SHG_Validator implements ISHG_CashDeposit_Validator{
    public SHG_CashDeposit_Validator(SHG_TransactionForm transForm) {
        super(transForm);
    }

    @Override
    public void extraValdiate(SHG_TransactionForm transForm) {
        //suresh added code
        String bcoMobile = transForm.getBcoMobile();
        String serviceProvider = new TransactionDao().getBCOBank(bcoMobile);
        String cusMobile = transForm.getSrcAadhaarNo();
        int transAmt = Integer.parseInt(transForm.getTransAMT());
        String serviceType = transForm.getServiceType();
        
        if (!isValidTransAmount(transForm.getTransAMT())||!isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, transAmt, serviceType)) {
            isValid = false;
            return;
        }

        int bcoId=new TransactionDao().getBcoId(transForm.getBcoMobile());
            if (!isBcoHaveValidFloat(bcoId, Float.valueOf(transForm.getTransAMT()), Constants.DEC_FLOAT_FLAG,bcoMobile,serviceType)) {
                isValid = false;
                return;
            }
        if(!isValidRegisteredDeviceDetails(transForm.getDpId(),transForm.getRdServiceId(),transForm.getRdServiceVersion(),transForm.getDc(),transForm.getMi(),transForm.getMc())){
            isValid = false;
            return;
        }
        if(!isValidCustomerFP(transForm.getFingerPrint1()) || !isValidHmac(transForm.getHmac1()) || !isValidSkey(transForm.getSessionKey1()) || !isValidPublicKeyExpDate(transForm.getPublicKeyExpDate1()) || !isValidPOSMode(transForm.getPosMode1())){
            isValid = false;
            return;
        }
        if(!isValidRegisteredDeviceDetails(transForm.getDpId1(),transForm.getRdServiceId1(),transForm.getRdServiceVersion1(),transForm.getDc1(),transForm.getMi1(),transForm.getMc1())){
            isValid = false;
            return;
        }
        RdChecking="YES";
        isValid = true;
    }

    @Override
    public boolean isValidTransAmount(String amount) {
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
    
    public boolean isValidRegisteredDeviceDetails(String dpId,String rdServiceId,String rdServiceVersion,String dc,String mi,String mc) {

        if (dpId == null||rdServiceId == null||rdServiceVersion == null||dc == null||mi == null||mc == null) {
            reason = "Invalid Registered Device Details";
            return false;
        }
        return true;
    }
}
