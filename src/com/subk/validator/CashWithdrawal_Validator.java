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
public class CashWithdrawal_Validator extends TransactionValidator {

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

    public CashWithdrawal_Validator(TransactionForm2 transForm) {

        try {
            String bcoMobile = transForm.getBcoMobile();
            String bcoPin = transForm.getBcoPin();
            String cusMobile = transForm.getSrcCUSMob();
            String cusPin = transForm.getSrcCUSPIN();
            String serviceType = transForm.getServiceType();
            String cusFP = transForm.getFingerPrint();

            int transAmt = Integer.parseInt(transForm.getTransAMT());
            TransactionDao tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);

            String serviceProvider = tDao.getBCOBank(bcoMobile);

            if (!isValidBcoProfile(bcoMobile, bcoPin)
                    || !validateCustomerPin(cusMobile, cusPin)
                    || !isValidCustomerMapping(cusMobile, bcoMobile)
                    || !isTxnHaveproperTimegap(cusMobile, bcoId)
                    || !isServiceUp(serviceType, serviceProvider)
                    || !isBcoHaveValidFloat(bcoId, transAmt, Constants.INC_FLOAT_FLAG,bcoMobile,serviceType)
                    || !isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, transAmt, serviceType)
                    || !isValidFP(cusMobile, cusFP)) {
                isValid = false;
            } else {
                isValid = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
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
