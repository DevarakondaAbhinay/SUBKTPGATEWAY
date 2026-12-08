/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.form.SHG_TransactionForm;

/**
 *
 * @author Suresh
 */
public class SHG_FundTransfer_Validator extends SHG_Validator implements ISHG_FundTransfer_Validator{
   public SHG_FundTransfer_Validator(SHG_TransactionForm transForm) {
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
        
        if (!isValidTransAmount(transForm.getTransAMT()) ||!isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, transAmt, serviceType) || !isValidTCustomerAadhaar(transForm.getDstAadhaarNo()) || !isValidTCustomerIIN(transForm.getDstIINNo()) || !isValidCustomerName(transForm.getCusName())) {
            isValid = false;
        } else {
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
   
   @Override
    public boolean isValidTCustomerAadhaar(String targetCustomerAadhaar) {
        logger.debug("TargetCustomerAadhaar:" + targetCustomerAadhaar);
        if (targetCustomerAadhaar == null || targetCustomerAadhaar.length() < 12) {
            reason = "Invalid Target customer Aadhaar number";
            return false;
        }

        return true;
    }

    @Override
    public boolean isValidTCustomerIIN(String targetCustomerIIN) {
        logger.info("TargetCustomerIIN:" + targetCustomerIIN);
        if (targetCustomerIIN == null || targetCustomerIIN.length() < 6) {
            reason = "Invalid Target customer IIN number";
            return false;
        }
        return true;
    }

    @Override
    public boolean isValidCustomerName(String customerName) {
        logger.info("CustomerName:" + customerName);
        if (customerName == null || customerName.length() == 0) {
            reason = "Invalid customer name";
            return false;
        } else {
            return true;
        }
    }
    
    public boolean isValidRegisteredDeviceDetails(String dpId,String rdServiceId,String rdServiceVersion,String dc,String mi,String mc) {

        if (dpId == null||rdServiceId == null||rdServiceVersion == null||dc == null||mi == null||mc == null) {
            reason = "Invalid AEPS Registered Device Details";
            return false;
        }
        return true;
    }
}
