/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.uniphore.forms.TransactionForm2;

/**
 *
 * @author suresh
 */
public class SB_NPA_Validator extends TransactionValidator implements ICashDeposit_Validator{
    protected boolean isValid;
    protected int bcoId;
    
    public boolean isValid() {
        return isValid;
    }

    public int getBcoId() {
        return bcoId;
    }
    
    public SB_NPA_Validator(TransactionForm2 transForm) {

        try {
            String bcoMobile = transForm.getBcoMobile();
            String bcoPin = transForm.getBcoPin();
            String serviceType = transForm.getServiceType();


            logger.info("bcoMobile:" + bcoMobile);
//            logger.info("bcoPin:" + bcoPin);
            logger.info("serviceType:" + serviceType);

            TransactionDao tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);
            this.bcoId=bcoId;

            String serviceProvider = tDao.getBCOBank(bcoMobile);

            if (!isValidBcoProfile(bcoMobile, bcoPin)
                    || !isServiceUp(serviceType, serviceProvider)) {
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
