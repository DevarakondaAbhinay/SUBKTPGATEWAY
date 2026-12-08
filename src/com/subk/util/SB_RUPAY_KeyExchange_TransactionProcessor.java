/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.TransactionDao;
import com.subk.form.RUPAY_TransactionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class SB_RUPAY_KeyExchange_TransactionProcessor extends RUPAY_TransactionProcessor {

    public SB_RUPAY_KeyExchange_TransactionProcessor(RUPAY_TransactionForm rupayForm) {
        super(rupayForm);
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }
        mti = "0800";
        logger.info("MTI:" + mti);
        procCode = "KE0000";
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
        
        
        serverUrl = "http://" + serverUrl + RUPAYConstants.SB_RUPAY_DEMO_URL;
        logger.info("URL:" + serverUrl);
        return true;
    }

    @Override
    public boolean saveTransDetails() {

        return true;
    }

    @Override
    public boolean saveRequestDetails() {
        TransactionDao transDao = new TransactionDao();
        try {
            return transDao.insertIsoRequestDetails(transID, "" + bcoId, "0", stan + "", procCode, field60, transAmt, serviceType, rrn,
                    mti, field90, nwMsgId, aiic, "0", "0", cancelId, cancelMob, ccyCode, pan, branchId,
                    serviceProvider, cancelCustId, ucid);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            transDao.closeDBConnections();
        }
    }

    @Override
    public boolean readSeverResponse() {
        try {
            respProcCode = serverResponse.get(RUPAYConstants.PROCCODE) == null ? null : serverResponse.get(RUPAYConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCode);

            respStan = serverResponse.get(RUPAYConstants.STAN) == null ? null : serverResponse.get(RUPAYConstants.STAN).toString();
            logger.info("respStan:" + respStan);
            respDatetime = serverResponse.get(RUPAYConstants.TRANSDATETIME) == null ? null : serverResponse.get(RUPAYConstants.TRANSDATETIME).toString();
            logger.info("respDatetime:" + respDatetime);
            respCode = serverResponse.get(RUPAYConstants.RESPCODE) == null ? null : serverResponse.get(RUPAYConstants.RESPCODE).toString();
            logger.info("respCode:" + respCode);
            respMti = serverResponse.get(RUPAYConstants.MTI) == null ? null : serverResponse.get(RUPAYConstants.MTI).toString();
            logger.info("respMti:" + respMti);
            tpkKey = serverResponse.get(RUPAYConstants.TPKKEY) == null ? null : serverResponse.get(RUPAYConstants.TPKKEY).toString();
            logger.info("tpkKey:" + tpkKey);
            authCode = serverResponse.get(RUPAYConstants.AUTHCODE) == null ? null : serverResponse.get(RUPAYConstants.AUTHCODE).toString();
            logger.info("authCode:" + authCode);

            cusName = serverResponse.get(RUPAYConstants.CUSTNAME) == null ? null : serverResponse.get(RUPAYConstants.CUSTNAME).toString();
            logger.info("cusName:" + cusName);
            
            tpkKey = serverResponse.get(RUPAYConstants.TPKKEY) == null ? null : serverResponse.get(RUPAYConstants.TPKKEY).toString();
            logger.info("TPKKEY:" + tpkKey);
            

//             respCode = "UNI9999";

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean saveResponseDetails() {
        TransactionDao transDao = new TransactionDao();
        try {
           
             return transDao.insertIsoResponseDetails(transID,String.valueOf(bcoId), "0", String.valueOf(stan), respProcCode,
                    field60, respCode, respTransAmt, balance, respMti, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetime, 0);
           
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;

        } finally {
            transDao.closeDBConnections();
        }
    }

    @Override
    public boolean updateTransStatus() {
        return true;
    }
    
    
   
    

    @Override
    public boolean updateCustomerTxnLimits() {
        return true;
    }
}
