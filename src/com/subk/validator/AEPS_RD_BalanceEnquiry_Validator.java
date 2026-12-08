/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.AEPS_TransactionForm;

/**
 *
 * @author Suresh
 */
public class AEPS_RD_BalanceEnquiry_Validator extends AEPS_BalanceEnquiry_Validator{
    
    public AEPS_RD_BalanceEnquiry_Validator(AEPS_TransactionForm transForm) {
        super(transForm);
    }
    
    @Override
    public void extraValdiate(AEPS_TransactionForm transForm) {
        super.extraValdiate(transForm);
        if(!isValid)
            return;
        if(!isValidRegisteredDeviceDetails(transForm.getDpId(),transForm.getRdServiceId(),transForm.getRdServiceVersion(),transForm.getDc(),transForm.getMi(),transForm.getMc())){
            isValid = false;
            return;
        }
        RdChecking="YES";
    }
    
    public boolean isValidRegisteredDeviceDetails(String dpId,String rdServiceId,String rdServiceVersion,String dc,String mi,String mc) {

        if (dpId == null||rdServiceId == null||rdServiceVersion == null||dc == null||mi == null||mc == null) {
            reason = "Invalid AEPS Registered Device Details";
            return false;
        }
        return true;
    }
}
