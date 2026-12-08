/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;

/**
 *
 * @author Ramakrishna
 */
public class AEPS_MerchantPaymentValidator extends AEPS_CashDeposit_Validator{
    
    public AEPS_MerchantPaymentValidator(AEPS_TransactionForm transForm) {
        super(transForm);
    }
    
    @Override
    public void extraValdiate(AEPS_TransactionForm transForm) {
        //suresh added code
        String bcoMobile = transForm.getBcoMobile();
        String serviceProvider = new TransactionDao().getBCOBank(bcoMobile);
        String cusMobile = transForm.getSrcAadhaarNo();
        int transAmt = Integer.parseInt(transForm.getTransAMT());
        String serviceType = transForm.getServiceType();
        
        if (!isValidTransAmount(transForm.getTransAMT())||!isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, transAmt, serviceType)) {
            isValid = false;
            return;
        }
        isValid = true;
    }
}
