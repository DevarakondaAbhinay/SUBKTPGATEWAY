/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

/**
 *
 * @author suresh
 */
public class Kotak_AEPS_TransactionProcessor extends AEPS_TransactionProcessor implements IReversalProcessor {

    public Kotak_AEPS_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("Kotak_AEPS_TransactionProcessor.");
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("Kotak_AEPS_TransactionProcessor");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
        if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)
                || serviceType.equalsIgnoreCase(Constants.AEPS_RD_FUNDTRANSFER)) {
            if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
                if (!setReversalVariables() || !generateReversalRRN() || !saveReversalRequest()
                        || !createReversalRequest() || !sendReversalRequest() || !readReversalResponse() || !saveReversalResponse()) {
                    return;
                }
            }
        }
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

//        if (serviceType.equalsIgnoreCase(Constants.SB_AEPS_CASHDEPOSIT)) {
//            floatFlag = Constants.DEC_FLOAT_FLAG;
//        } else if (serviceType.equalsIgnoreCase(Constants.SB_AEPS_CASHWITHDRAWAL)) {
//            floatFlag = Constants.INC_FLOAT_FLAG;
//        }
        if ("YES".equalsIgnoreCase(FloatChecking)) {
            if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        } else {
            floatFlag = null;//No Float Update for FloatSkipper BCO's
        }

        mti = "1200";
        logger.info("MTI:" + mti);
        logger.info("procCode before:" + AEPSConstants.Kotak_PROCODE);
        procCode = AEPSConstants.Kotak_PROCODE.get(serviceType);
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

        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();
        try {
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
            serverUrl = serverUrl + AEPSConstants.Kotak_RD_AEPS_DEMO_URL;//(Changed "https://" + serverUrl to serverUrl)

            logger.info("URL:" + serverUrl);

            BCOTerminalDetailsDao terminalDao = new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(bcoId)) {
                status = "S5";
                reason = "Bco terminal Details are not found";
                return false;
            }
            stateId = terminalDao.getStateId();
            logger.info("stateId:" + stateId);
            if (!terminalDao.loadStateCodeDetails(stateId)) {
                status = "S5";
                reason = "Bco State Code is not Found";
                return false;
            }
            stateId = terminalDao.getStateId();
            logger.info("stateCode:" + stateId);

            BCOLoginForm bcoProfile = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
            bcoId = bcoProfile.getBcoID();
            bcName = bcoProfile.getBcoName();
            terminalId = bcoId + "";
            terminalLoc = bcoProfile.getBcoLocation();
            bcoPinCode = bcoProfile.getPincode();
            serviceProvider = bcoProfile.getBcoBank();

            if (terminalLoc == null) {
                status = "S5";
                reason = "Bco location is null";
                return false;
            }
            if (stateId == null) {
                status = "S5";
                reason = "Bco state Id missing";
                return false;
            }
            if (bcoPinCode == null) {
                status = "S5";
                reason = "bco PinCode missing";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            tDao.closeDBConnections();
            hDao.closeDBConnections();
        }

    }

    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }

        remarks = serverResponse.get(AEPSConstants.EXTDATA) == null ? null : serverResponse.get(AEPSConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);
        //newly adding switchRRN
        switchRRN = serverResponse.get(AEPSConstants.SWITCHRRN) == null ? null : serverResponse.get(AEPSConstants.SWITCHRRN).toString();
        logger.info("switchRRN:" + switchRRN);
        
        return true;

    }
    @Override
    public boolean setFinalResponse() {
        if (!super.setFinalResponse()) {
            return false;
        }
         aepsForm.setSwitchRRN(switchRRN);

        return true;
    }

    @Override
    public boolean setReversalVariables() {
        java.util.Date today = new java.util.Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        ucidR = formatter.format(new java.sql.Timestamp(today.getTime()));
        logger.info(ucidR);
        transactionDatetimeR = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("Reversal TransDatetime:" + transactionDatetimeR);
        mtiR = AEPSConstants.Kotak_MTI_R;
        logger.info("Reversal MTI:" + mtiR);
        if (mtiR == null) {
            logger.info("Bank Reversal Constans are not defined");
            status = "S5";
            reason = "Bank Reversal Constans are not defined";
            return false;
        }

        return true;

    }

    @Override
    public boolean generateReversalRRN() {
//        TransactionDao transDao = new TransactionDao();
        StanDao sDao = new StanDao();
        try {
            stanR = sDao.getStan(bankId);
            logger.info("Stan Reversal:" + stanR);
//            rrn = new RRN_Formation().formRRN(String.valueOf(stan), serviceProvider);
            //rrnR = new RRN_Formation().formRRN2(String.valueOf(stanR));
            rrnR = "";
            logger.info("RRN Reversal:" + rrnR);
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
    public boolean saveReversalRequest() {
        TransactionDao transDao = new TransactionDao();
        try {
            return transDao.insertIsoRequestDetails(transID, srcAadhaarNo, dstAadhaarNo, stanR + "", procCode, field60, transAmt, serviceType, rrnR,
                    mtiR, field90, nwMsgId, aiic, srcIINNo, dstIINNo, cancelId, cancelMob, ccyCode, pan, branchId,
                    serviceProvider, cancelCustId, ucidR);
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
    public boolean createReversalRequest() {

        try {
            serverRequest = "<AEPSRequest>";
            if (mtiR != null) {
                serverRequest += "<" + AEPSConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + AEPSConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + AEPSConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + AEPSConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + AEPSConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + AEPSConstants.TRANSAMT + ">";
            }
            if (transactionDatetimeR != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + AEPSConstants.TRANSDATETIME + ">";
            }
            if (stanR != 0) {
                serverRequest += "<" + AEPSConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + AEPSConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + AEPSConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + AEPSConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + AEPSConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + AEPSConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + AEPSConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + AEPSConstants.TERMINALLOC + ">";
            }
            if (agentID != null) {
                serverRequest += "<" + AEPSConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + AEPSConstants.AGENTID + ">";
            }
            if (stateId != null) {
                serverRequest += "<" + AEPSConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + AEPSConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + AEPSConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + AEPSConstants.BCONAME + ">";
            }
            if (fingerPrint != null) {
                serverRequest += "<" + AEPSConstants.BIODATA + ">" + fingerPrint + "</" + AEPSConstants.BIODATA + ">";
            }
            if (cusName != null) {
                serverRequest += "<" + AEPSConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + AEPSConstants.CUSTNAME + ">";
            }
            if (encSKey != null) {
                serverRequest += "<" + AEPSConstants.SESSIONKEY + ">" + encSKey + "</" + AEPSConstants.SESSIONKEY + ">";
            }
            if (expDate != null) {
                serverRequest += "<" + AEPSConstants.EXPDATE + ">" + Base64Coder.encodeString(expDate) + "</" + AEPSConstants.EXPDATE + ">";
            }
            if (hmac != null) {
                serverRequest += "<" + AEPSConstants.HMAC + ">" + hmac + "</" + AEPSConstants.HMAC + ">";
            }
            if (srcAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTAADHAAR + ">" + Base64Coder.encodeString(srcAadhaarNo) + "</" + AEPSConstants.CUSTAADHAAR + ">";
            }
            if (dstAadhaarNo != null) {
                serverRequest += "<" + AEPSConstants.BENAADHAAR + ">" + Base64Coder.encodeString(dstAadhaarNo) + "</" + AEPSConstants.BENAADHAAR + ">";
            }
            if (bcoPinCode != null) {
                serverRequest += "<" + AEPSConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + AEPSConstants.BCOPINCODE + ">";
            }

            if (srcIINNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTIIN + ">" + Base64Coder.encodeString(srcIINNo) + "</" + AEPSConstants.CUSTIIN + ">";
            }
            if (dstIINNo != null) {
                serverRequest += "<" + AEPSConstants.BENIIN + ">" + Base64Coder.encodeString(dstIINNo) + "</" + AEPSConstants.BENIIN + ">";
            }

            if (cusAcNo != null) {
                serverRequest += "<" + AEPSConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + AEPSConstants.CUSTACCNO + ">";
            }

            if (cusName != null) {
                serverRequest += "<" + AEPSConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + AEPSConstants.CUSTNAME + ">";
            }

            if (transactionDatetime != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + AEPSConstants.TRANSDATETIME_O + ">";
            }

            if (rrn != null) {
                serverRequest += "<" + AEPSConstants.RRN_O + ">" + Base64Coder.encodeString(rrn) + "</" + AEPSConstants.RRN_O + ">";
            }

            if (posMode != null) {
                serverRequest += "<" + AEPSConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + AEPSConstants.POSMODE + ">";
            }

            if (aepsForm.getDpId() != null) {
                serverRequest += "<" + AEPSConstants.RD_DPID + ">" + Base64Coder.encodeString(aepsForm.getDpId()) + "</" + AEPSConstants.RD_DPID + ">";
            }
            if (aepsForm.getRdServiceId() != null) {
                serverRequest += "<" + AEPSConstants.RD_RDSID + ">" + Base64Coder.encodeString(aepsForm.getRdServiceId()) + "</" + AEPSConstants.RD_RDSID + ">";
            }
            if (aepsForm.getRdServiceVersion() != null) {
                serverRequest += "<" + AEPSConstants.RD_RDSVER + ">" + Base64Coder.encodeString(aepsForm.getRdServiceVersion()) + "</" + AEPSConstants.RD_RDSVER + ">";
            }
            if (aepsForm.getDc() != null) {
                serverRequest += "<" + AEPSConstants.RD_DC + ">" + Base64Coder.encodeString(aepsForm.getDc()) + "</" + AEPSConstants.RD_DC + ">";
            }
            if (aepsForm.getMi() != null) {
                serverRequest += "<" + AEPSConstants.RD_MI + ">" + Base64Coder.encodeString(aepsForm.getMi()) + "</" + AEPSConstants.RD_MI + ">";
            }
            if (aepsForm.getMc() != null) {
                serverRequest += "<" + AEPSConstants.RD_MC + ">" + aepsForm.getMc() + "</" + AEPSConstants.RD_MC + ">";
            }
            serverRequest += "</AEPSRequest>";

            logger.info("Reversal requet:" + serverRequest);

            return true;

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }

    }

    @Override
    public boolean sendReversalRequest() {
        return sendServerRequest();
    }

    @Override
    public boolean readReversalResponse() {
        try {
            respProcCodeR = serverResponse.get(AEPSConstants.PROCCODE) == null ? null : serverResponse.get(AEPSConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCodeR);
            respTransAmtR = serverResponse.get(AEPSConstants.TRANSAMT) == null ? null : serverResponse.get(AEPSConstants.TRANSAMT).toString();
            logger.info("respTransAmtR:" + respTransAmtR);
            respStanR = serverResponse.get(AEPSConstants.STAN) == null ? null : serverResponse.get(AEPSConstants.STAN).toString();
            logger.info("respStanR:" + respStanR);
            respDatetimeR = serverResponse.get(AEPSConstants.TRANSDATETIME) == null ? null : serverResponse.get(AEPSConstants.TRANSDATETIME).toString();
            logger.info("respDatetimeR:" + respDatetimeR);
            respCodeR = serverResponse.get(AEPSConstants.RESPCODE) == null ? null : serverResponse.get(AEPSConstants.RESPCODE).toString();
            logger.info("respCodeR:" + respCodeR);
            respMtiR = serverResponse.get(AEPSConstants.MTI) == null ? null : serverResponse.get(AEPSConstants.MTI).toString();
            logger.info("respMtiR:" + respMtiR);

            balanceR = serverResponse.get(AEPSConstants.BALANCE) == null ? null : serverResponse.get(AEPSConstants.BALANCE).toString();
            logger.info("respMtiR:" + balanceR);

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }

    }

    @Override
    public boolean saveReversalResponse() {
        TransactionDao transDao = new TransactionDao();
        try {
            if (respCode != null && respCode.equalsIgnoreCase("00")) {
                if (stan != Long.valueOf(respStan)) {
                    respCode = "S21";
                    transStatus = "Fail";
                } else {
                    transStatus = "Success";
                }
            }
            logger.info("Req Stan:" + stanR);
            logger.info("Response Stan:" + respStanR);

            return transDao.insertIsoResponseDetails(transID, custMobile, DstMobile, String.valueOf(stanR), respProcCodeR,
                    field60, respCodeR, respTransAmtR, balanceR, respMtiR, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetimeR, 0);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;

        } finally {
            transDao.closeDBConnections();
        }
    }
}
