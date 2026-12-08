/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.NonPerformanceAssetsForm;
import com.subk.form.TPD_TransactionForm;

/**
 *
 * @author suresh
 */
public class NPA_LoanCollection_Validator extends SB_NPA_Validator{
    
    public NPA_LoanCollection_Validator(NonPerformanceAssetsForm assetsForm) {
        super(assetsForm);
        if(!isValid)
        return;
       if (assetsForm.getAccount_No()==null||assetsForm.getAccount_No().length()<14) {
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
