/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.uniphore.forms.TransactionForm2;

/**
 *
 * @author Ramakrishna-IT
 */
public class BalanceEnquiry_Validator extends TransactionValidator {

    protected boolean isValid;

    public boolean isValid() {
        return isValid;
    }

    public BalanceEnquiry_Validator(TransactionForm2 transForm) {
        try {
            String bcoMobile = transForm.getBcoMobile();
            String bcoPin = transForm.getBcoPin();
            String cusMobile = transForm.getSrcCUSMob();
             String cusPin=transForm.getSrcCUSPIN();
            String serviceType = transForm.getServiceType();
           
            String cusFP = transForm.getFingerPrint();

                TransactionDao tDao=new TransactionDao();
             int bcoId =tDao.getBcoId(bcoMobile);
             
             String serviceProvider = tDao.getBCOBank(bcoMobile);
            if (!isValidBcoProfile(bcoMobile, bcoPin)
                    || !validateCustomerPin(cusMobile, cusPin)
                    || !isValidCustomerMapping(cusMobile, bcoMobile)
                    || !isTxnHaveproperTimegap(cusMobile, bcoId)
                    || !isServiceUp(serviceType, serviceProvider)
                    || !isValidFP(cusMobile, cusFP)) {
                isValid = false;
            } else {
                isValid = true;
            }
        } catch (Exception e) {
            isValid = false;
            reason = e.getMessage();
        }

    }

  
}
