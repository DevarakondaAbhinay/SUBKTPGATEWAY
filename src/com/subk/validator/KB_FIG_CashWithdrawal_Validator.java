/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.uniphore.forms.TransactionForm2;

/**
 *
 * @author Ramakrishna-IT
 */
public class KB_FIG_CashWithdrawal_Validator extends CashWithdrawal_Validator {

    public KB_FIG_CashWithdrawal_Validator(TransactionForm2 transForm) {
        super(transForm);
    }

    @Override
    public boolean isValidFP(String customerMobileNo, String fpData) {
        return  true;
    }

  
    
    
}
