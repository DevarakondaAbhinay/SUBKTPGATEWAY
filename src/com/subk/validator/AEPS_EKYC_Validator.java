/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.AEPS_TransactionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class AEPS_EKYC_Validator extends AEPS_RD_BalanceEnquiry_Validator {

    public AEPS_EKYC_Validator(AEPS_TransactionForm transForm) {
        super(transForm);
    }

//    @Override
//    public void extraValdiate(AEPS_TransactionForm transForm) {
//    }

    @Override
    public boolean isValidCustomerIIN(String customerIIN) {
        return true;
    }
}
