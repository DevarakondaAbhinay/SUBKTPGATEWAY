/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.TPD_TransactionForm;

/**
 *
 * @author Suresh
 */
public class TPD_CashDeposit_Validator extends CashDeposit_Validator{
    
    public TPD_CashDeposit_Validator(TPD_TransactionForm tpdForm) {
        super(tpdForm);
        if(!isValid)
        return;
       if (tpdForm.getAccount_No()==null||tpdForm.getAccount_No().length()!=14) {
            isValid = false;
            reason = "Invalid Account No";
            return;
        }
        isValid=true;


    }

     @Override
    public boolean isValidCustomerMapping(String cusMobile, String bcoMobile) {
        return true;
    }
     
     @Override
    public boolean isCustomerTxnWithinTxnLimits(String serviceProvider, String customerMobileNo, int amount, String serviceType) {
        return true;
    }
}
