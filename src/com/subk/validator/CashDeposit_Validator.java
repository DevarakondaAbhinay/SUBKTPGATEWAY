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
public class CashDeposit_Validator extends TransactionValidator implements ICashDeposit_Validator {

    protected boolean isValid;
    protected String FloatChecking;

    public String getFloatChecking() {
        return FloatChecking;
    }

    public void setFloatChecking(String FloatChecking) {
        this.FloatChecking = FloatChecking;
    }
    
    
    public boolean isValid() {
        return isValid;
    }

    public CashDeposit_Validator(TransactionForm2 transForm) {

        try {
            String bcoMobile = transForm.getBcoMobile();
            String bcoPin = transForm.getBcoPin();
            String cusMobile = transForm.getSrcCUSMob();
            String serviceType = transForm.getServiceType();
            String amt = transForm.getTransAMT();


            logger.info("bcoMobile:" + bcoMobile);
//            logger.info("bcoPin:" + bcoPin);
            logger.info("cusMobile:" + cusMobile);
            logger.info("serviceType:" + serviceType);
            logger.info("amt:" + amt);

            int transAmt = Integer.parseInt(transForm.getTransAMT());
            TransactionDao tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);

            String serviceProvider = tDao.getBCOBank(bcoMobile);

            if (!isValidBcoProfile(bcoMobile, bcoPin)
                    || !isValidCustomerMapping(cusMobile, bcoMobile)
                    || !isTxnHaveproperTimegap(cusMobile, bcoId)
                    || !isServiceUp(serviceType, serviceProvider)
                    || !isBcoHaveValidFloat(bcoId, transAmt, Constants.DEC_FLOAT_FLAG,bcoMobile,serviceType)
                    || !isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, transAmt, serviceType)) {
                isValid = false;
            } else {
                isValid = true;
            }
        } catch (Exception e) {
            isValid = false;
            reason = e.getMessage();
        }
    }
    
    public boolean isBcoHaveValidFloat(int bcoID, float transAmount, String floatFlag,String bcoMobile,String serviceType){
 
        TransactionValidator tvalidator = new TransactionValidator();
        int floatChecking=isBcoTransTypeValidForFloatChecking(bcoMobile,serviceType);
        if(floatChecking==1){
            if (!tvalidator.isBcoHaveValidFloat(bcoID, transAmount, floatFlag)) {
                reason = tvalidator.getReason();
                return false;
            }
           FloatChecking="YES";
        }else if(floatChecking==2){
           reason = tvalidator.getReason();
           return false;
        }
         return true;
     }
}
