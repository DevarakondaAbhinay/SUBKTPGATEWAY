/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.uniphore.forms.TransactionForm2;

/**
 *
 * @author Ramakrishna
 */
public class KB_FIG_BalanceEnquiry_Validator extends BalanceEnquiry_Validator{

    public KB_FIG_BalanceEnquiry_Validator(TransactionForm2 transForm) {
        super(transForm);
    }

    
    @Override
    public boolean isValidFP(String customerMobileNo, String fpData) {
        return  true;
    }

    
}
