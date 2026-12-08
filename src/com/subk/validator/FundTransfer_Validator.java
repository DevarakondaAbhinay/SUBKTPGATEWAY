/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.uniphore.forms.TransactionForm2;

/**
 *
 * @author Ramakrishna-IT
 */
public class FundTransfer_Validator extends TransactionValidator {

    protected boolean isValid;

    public boolean isValid() {
        return isValid;
    }

    public FundTransfer_Validator(TransactionForm2 transForm) {

        TransactionDao tDao = new TransactionDao();
        try {
            String bcoMobile = transForm.getBcoMobile();
            String bcoPin = transForm.getBcoPin();
            String cusMobile = transForm.getSrcCUSMob();
            String cusPin = transForm.getSrcCUSPIN();
            String dstCustMobile = transForm.getDstCUSMob();
            String serviceType = transForm.getServiceType();
            String cusFP = transForm.getFingerPrint();
            String amt = transForm.getTransAMT();


            int transAmt = Integer.parseInt(transForm.getTransAMT());
            int bcoId = tDao.getBcoId(bcoMobile);
            String serviceProvider = tDao.getBCOBank(bcoMobile);

            if (!isValidBcoProfile(bcoMobile, bcoPin)
                    || !validateCustomerPin(cusMobile, cusPin)
                    || !isValidCustomerMapping(cusMobile, bcoMobile)
                    || !isValidDstCustomerMapping(dstCustMobile, bcoMobile)
                    || !isTxnHaveproperTimegap(cusMobile, bcoId)
                    || !isServiceUp(serviceType, serviceProvider)
                    || !isBcoHaveValidFloat(bcoId, transAmt, Constants.INC_FLOAT_FLAG)
                    || !isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, transAmt, serviceType)
                    || !isValidFP(cusMobile, cusFP)) {
                System.out.println("Fail...");
                isValid = false;
            } else {
                isValid = true;
            }
        } catch (Exception e) {
            isValid = false;
            reason = e.getMessage();
        }

    }

    public boolean isBcoHaveValidFloat(int bcoID, float depositAmount, String floatFlag) {
        return true;
    }
}
