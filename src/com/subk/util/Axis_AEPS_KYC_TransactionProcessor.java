/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.AEPS_TransactionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class Axis_AEPS_KYC_TransactionProcessor extends AEPS_TransactionProcessor {

    public Axis_AEPS_KYC_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }
        cusAcNo = transForm.getAccount_No();
        mti = AEPSConstants.AXIS_MTI;
        logger.info("MTI:" + mti);
        procCode = AEPSConstants.AXIS_PROCODE.get(serviceType);
        logger.info("procCode:" + procCode);
        if (mti == null || procCode == null) {
            logger.info("Bank Constans are not defined");
            status = "S5";
            reason = "Bank Constans are not defined";
            return false;
        }

        return true;
    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }
        serverUrl = "http://" + serverUrl + AEPSConstants.AXIS_AEPS_DEMO_URL;
        logger.info("URL:" + serverUrl);
        return true;


    }

//    @Override
//    public boolean saveTransDetails() {
//        return true;
//    }
//
//    @Override
//    public boolean updateTransStatus() {
//        return true;
//    }

    
   
}
