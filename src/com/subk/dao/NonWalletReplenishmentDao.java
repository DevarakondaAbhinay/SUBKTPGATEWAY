/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class NonWalletReplenishmentDao extends DatabaseDao {

    private long transId;

    public long getTransId() {
        return transId;
    }

    public String getNonWalletBcsMappedToFS(int empID) throws Exception {
        String bcoIds = "";
        logger.info("Finding list of Bcs Mapped to FS:" + empID);
        String procName = "pro_NonWalletBCOsMappedToFS";   // for stored proc taking 1 parameter     
        logger.info("procName:" + procName);
        ArrayList inputParams = new ArrayList();
        inputParams.add(empID);
        ArrayList restList = executeProcReturnReturnSet(procName, inputParams);
        if (restList.isEmpty()) {
            return null;
        }
        String status = "";
        for (int i = 0; i < restList.size(); i++) {
            HashMap map = (HashMap) restList.get(i);
            logger.info("map:" + map);
            status = (String) map.get("Status");
            if (status != null && status.equalsIgnoreCase("Active")) {
                bcoIds += map.get("BCO_ID") + "|";
            }
        }
        logger.info("BcoIDs :" + bcoIds);
        return bcoIds;
    }

    public boolean updateWallet(int fsID, String bcoID, float transAmt, String fsFloatFlag, String serType) {

        logger.info("updating details");

        String pro = "pro_FS_FloatManagement";

        logger.info("fsID:" + fsID);
        logger.info("bcoID:" + bcoID);
        logger.info("transAmt:" + transAmt);
        logger.info("fsFloatFlag:" + fsFloatFlag);
        logger.info("TransType:" + serType);
        ArrayList inputParams = new ArrayList();
        inputParams.add(fsID);
        inputParams.add(bcoID);
        inputParams.add(transAmt);
        inputParams.add(fsFloatFlag);
        inputParams.add(serType);
        try {
            ArrayList resptList = executeProcReturnsOutParams(pro, inputParams, 2);
            logger.info("resp:" + resptList);
            reason = (String) resptList.get(0);
            if (reason != null && reason.equalsIgnoreCase("SUCCESS")) {
                if (resptList.get(1) != null && !resptList.get(1).equals("")) {
                    transId = Long.valueOf((String) resptList.get(1));
                }
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Unable to store txn details :" + e.getMessage());
            reason = "Unable to save details in server";
            return false;

        }
    }

    public List getNonWalletBcoProfile(String bcoId) {

        try {
            String query = "Select * from NonWallet_BCO_Profile where Bco_Id='" + bcoId + "'";
            logger.info(query);
            return executeRawQuery(query);


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;

        }

    }
}
