/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.util.Constants;

/**
 *
 * @author Ramakrishna-IT
 */
public class AEPS_CashDeposit_Validator extends AEPS_Validator implements IAEPS_CashDeposit_Validator {

    public AEPS_CashDeposit_Validator(AEPS_TransactionForm transForm) {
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

        int bcoId=new TransactionDao().getBcoId(transForm.getBcoMobile());
            if (!isBcoHaveValidFloat(bcoId, Float.valueOf(transForm.getTransAMT()), Constants.DEC_FLOAT_FLAG,bcoMobile,serviceType)) {
                isValid = false;
                return;
            }
        
        isValid = true;
    }

    @Override
    public boolean isValidTransAmount(String amount) {
        logger.info("amount:" + amount);
        try {
            if (amount == null || Integer.valueOf(amount) == 0) {
                reason = "Invalid transaction Amount";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Invalid Transaction Amount";
            return false;
        }
    }
}
