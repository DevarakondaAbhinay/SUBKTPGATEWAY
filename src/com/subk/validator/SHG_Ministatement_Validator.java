/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.SHG_TransactionForm;

/**
 *
 * @author Suresh
 */
public class SHG_Ministatement_Validator extends SHG_Validator implements ISHG_Ministatement_Validator{
    
    public SHG_Ministatement_Validator(SHG_TransactionForm transForm) {
        super(transForm);
    }

    @Override
    public void extraValdiate(SHG_TransactionForm transForm) {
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
    
    public boolean isValidRegisteredDeviceDetails(String dpId,String rdServiceId,String rdServiceVersion,String dc,String mi,String mc) {

        if (dpId == null||rdServiceId == null||rdServiceVersion == null||dc == null||mi == null||mc == null) {
            reason = "Invalid AEPS Registered Device Details";
            return false;
        }
        return true;
    }
    
}
