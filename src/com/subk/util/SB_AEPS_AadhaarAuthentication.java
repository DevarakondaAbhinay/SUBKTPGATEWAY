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
public class SB_AEPS_AadhaarAuthentication extends AEPS_TransactionProcessor {

    public SB_AEPS_AadhaarAuthentication(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
    }

    @Override
    public boolean setVariables() {
        super.setVariables();
        mti = AEPSConstants.SB_MTI;
        logger.info("MTI:" + mti);
//        procCode = AEPSConstants.SB_PROCODE.get(serviceType);
        procCode ="100000";
         srcIINNo="607580";
         posMode="019";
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
        super.setDBVariables();
        serverUrl = "http://" + serverUrl + AEPSConstants.SB_RD_AEPS_DEMO_URL;
        logger.info("URL:" + serverUrl);
        return true;


    }

    
    @Override
    public boolean saveTransDetails() {
        return true;
    }

    @Override
    public boolean updateBcofloat() {
        return true;
    }
    
    
    
    
    @Override
    public boolean updateTransStatus() {
        return true;
    }
}
