/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.SHG_TransactionForm;
import org.apache.log4j.Logger;

/**
 *
 * @author Suresh
 */
public class SB_SHG_AadhaarAuthentication extends SHG_TransactionProcessor{
   // public Logger logger = Logger.getLogger(SB_SHG_AadhaarAuthentication.class);
    public SB_SHG_AadhaarAuthentication(SHG_TransactionForm shgForm) {
        super(shgForm);
    }

    @Override
    public boolean setVariables() {
        super.setVariables();
        mti = SHGConstants.SB_MTI;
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
        serverUrl = "http://" + serverUrl + SHGConstants.SB_SHG_DEMO_URL;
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
