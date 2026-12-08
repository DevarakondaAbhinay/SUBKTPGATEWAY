/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.RUPAY_TransactionForm;
import com.subk.util.Constants;

/**
 *
 * @author RK
 */
public class RUPAY_CashWithdrawal_Validator extends RUPAY_Validator{

    public RUPAY_CashWithdrawal_Validator(RUPAY_TransactionForm transForm) {
        super(transForm);
    }
    
    @Override
    public void extraValdiate(RUPAY_TransactionForm transForm) {
      isValid=isValidTransAmt(transForm.getTransAMT());
        //suresh added code
        String bcoMobile = transForm.getBcoMobile();
        String serviceType = transForm.getServiceType();
        
       //Adding float validation
        if (!isBcoHaveValidFloat(Integer.valueOf(transForm.getBcoID()), Float.valueOf(transForm.getTransAMT()), Constants.INC_FLOAT_FLAG,bcoMobile,serviceType)) {
            reason = getReason();
            isValid = false;
        }
    }
    
}
