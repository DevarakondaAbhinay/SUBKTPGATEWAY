/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.FIG_TransactionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class FIG_FundTransfer_Validator extends FundTransfer_Validator {


    public boolean isValid() {
        return isValid;
    }

    public FIG_FundTransfer_Validator(FIG_TransactionForm transForm) {
        super(transForm);
        if (!isValid) {
            return;
        }
        if (transForm.getSessionKey() == null || transForm.getPublicKeyExpDate() == null || transForm.getFingerPrint() == null) {
            isValid = false;
            reason = "Invalid Data";
            return;
        }
        isValid = true;
    }

    @Override
    public boolean isValidFP(String customerMobileNo, String fpData) {
        System.out.println("validateFP in FIG_FundTransfer_Validator");
        return true;
    }
}
