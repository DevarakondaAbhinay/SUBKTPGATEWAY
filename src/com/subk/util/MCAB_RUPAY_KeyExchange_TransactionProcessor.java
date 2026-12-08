/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.RUPAY_TransactionForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class MCAB_RUPAY_KeyExchange_TransactionProcessor extends RUPAY_TransactionProcessor {

    public MCAB_RUPAY_KeyExchange_TransactionProcessor(RUPAY_TransactionForm rupayForm) {
        super(rupayForm);
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }
        mti = "0800";
        logger.info("MTI:" + mti);
        procCode = "920000";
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


        TransactionDao tDao = null;
        try {
            tDao = new TransactionDao();
            bcoId = (tDao.getBcoId(bcoMobile));
            logger.info("BcoId:" + bcoId);
            serviceProvider = tDao.getBCOBank(bcoMobile);
            logger.info("Service provider:" + serviceProvider);
            bankId = tDao.getBankId(serviceProvider);
            logger.info("Bank id:" + bankId);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_DEMO_IP");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }

            //code to set Complete server url

//            serverUrl = "http://" + serverUrl + RUPAYConstants.AXIS_AEPS_DEMO_URL;
//            logger.info("URL:" + serverUrl);



            BCOTerminalDetailsDao terminalDao = new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(bcoId)) {
                status = "S5";
                reason = "Bco terminal Details are not found";
                return false;
            }

            terminalId = terminalDao.getTerminalId();
            logger.info("terminalId:" + terminalId);
            terminalLoc = terminalDao.getTerminalLocation();
            logger.info("terminalLoc:" + terminalLoc);
            stateId = terminalDao.getStateId();
            logger.info("stateId:" + stateId);
            bcName = terminalDao.getBcName();
            logger.info("bcName:" + bcName);
            bcoPinCode = terminalDao.getPincode();
            logger.info("bcoPinCode:" + bcoPinCode);

            if (terminalId == null) {
                status = "S5";
                reason = "Bco terminal Details are null";
                return false;
            }


            serverUrl = "http://" + serverUrl + RUPAYConstants.MCAB_RUPAY_DEMO_URL;
            logger.info("URL:" + serverUrl);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            if (tDao != null) {
                tDao.closeDBConnections();
            }
        }

    }

    @Override
    public boolean generateRRN() {
        StanDao sDao = new StanDao();
        try {
            stan = StanDao.getStan(bankId);
            logger.info("Stan:" + stan);
            if (stan == 0) {
                status = "S5";
                reason = "STAN not genereated";
                return false;
            }
//            rrn = new RRN_Formation().formRRN(String.valueOf(stan), serviceProvider);
            rrn = null;
            logger.info("RRN:" + rrn);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            sDao.closeDBConnections();
        }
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

            return transDao.insertIsoResponseDetails(transID, String.valueOf(bcoId), "0", String.valueOf(stan), respProcCode,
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
