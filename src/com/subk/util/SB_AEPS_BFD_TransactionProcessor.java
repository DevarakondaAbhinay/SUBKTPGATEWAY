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
public class SB_AEPS_BFD_TransactionProcessor extends AEPS_TransactionProcessor {

    public SB_AEPS_BFD_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
    }

    @Override
    public boolean setVariables() {
       if(!super.setVariables())
           return false;
        cusAcNo = transForm.getAccount_No();
        mti = AEPSConstants.SB_MTI;
        logger.info("MTI:" + mti);
        procCode = AEPSConstants.SB_PROCODE.get(serviceType);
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
        if(!super.setDBVariables())
            return false;
        serverUrl = "http://" + serverUrl + AEPSConstants.SB_AEPS_DEMO_URL;
        logger.info("URL:" + serverUrl);
        return true;


    }

    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }

        remarks = serverResponse.get(AEPSConstants.EXTDATA) == null ? null : serverResponse.get(AEPSConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);
        return true;

    }
    
//    @Override
//    public boolean saveTransDetails() {
//        return true;
//    }
//    @Override
//    public boolean updateTransStatus() {
//        return true;
//    }
}
