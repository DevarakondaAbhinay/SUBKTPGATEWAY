/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.RUPAY_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import java.text.SimpleDateFormat;

/**
 *
 * @author Ramakrishna-IT
 */
public class SB_RUPAY_TransactionProcessor extends RUPAY_TransactionProcessor implements IReversalProcessor {

    public SB_RUPAY_TransactionProcessor(RUPAY_TransactionForm rupayForm) {
        super(rupayForm);
        logger.info("SB_RUPAY_TransactionProcessor.");
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("SB_RUPAY_TransactionProcessor... initTransactionFlow");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
        if (serviceType.equalsIgnoreCase(Constants.RUPAY_CASHWITHDRAWAL) || serviceType.equalsIgnoreCase(Constants.RUPAY_CASHDEPOSIT)) {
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
        if("YES".equalsIgnoreCase(FloatChecking)){
            if (serviceType.equalsIgnoreCase(Constants.RUPAY_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.RUPAY_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            }
        }else{
            floatFlag=null;//No Float Update for FloatSkipper BCO's
        }


        mti = RUPAYConstants.SB_MTI;
        logger.info("MTI:" + mti);
        procCode = RUPAYConstants.SB_PROCODE.get(serviceType);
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

        serverUrl = "http://" + serverUrl + RUPAYConstants.SB_RUPAY_DEMO_URL;
        logger.info("URL:" + serverUrl);
        return true;
    }

    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }

        if (serverResponse.get(FIGConstants.CUSTNAME) != null) {
            cusName = serverResponse.get(FIGConstants.CUSTNAME).toString();
        }
        logger.info("cusName:" + cusName);


        remarks = serverResponse.get(RUPAYConstants.EXTDATA) == null ? null : serverResponse.get(RUPAYConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);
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
        mtiR = RUPAYConstants.SB_MTI_R;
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
            rrnR = new RRN_Formation().formRRN2(String.valueOf(stanR));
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
            return transDao.insertIsoRequestDetails(transID, custCardNo, "0", stanR + "", procCode, field60, transAmt, serviceType, rrnR,
                    mtiR, field90, nwMsgId, aiic, null, null, cancelId, cancelMob, ccyCode, pan, branchId,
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
            serverRequest = "<RUPAYRequest>";
            if (mtiR != null) {
                serverRequest += "<" + RUPAYConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + RUPAYConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + RUPAYConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + RUPAYConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + RUPAYConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + RUPAYConstants.TRANSAMT + ">";
            }
            if (transactionDatetimeR != null) {
                serverRequest += "<" + RUPAYConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + RUPAYConstants.TRANSDATETIME + ">";
            }
            if (stanR != 0) {
                serverRequest += "<" + RUPAYConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + RUPAYConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + RUPAYConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + RUPAYConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + RUPAYConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + RUPAYConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + RUPAYConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + RUPAYConstants.TERMINALLOC + ">";
            }

            if (stateId != null) {
                serverRequest += "<" + RUPAYConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + RUPAYConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + RUPAYConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + RUPAYConstants.BCONAME + ">";
            }

            if (bcoPinCode != null) {
                serverRequest += "<" + RUPAYConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + RUPAYConstants.BCOPINCODE + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + RUPAYConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + RUPAYConstants.TRANSDATETIME_O + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + RUPAYConstants.RRN_O + ">" + Base64Coder.encodeString(rrn) + "</" + RUPAYConstants.RRN_O + ">";
            }
            serverRequest += "</RUPAYRequest>";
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
            respProcCodeR = serverResponse.get(RUPAYConstants.PROCCODE) == null ? null : serverResponse.get(RUPAYConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCodeR);
            respTransAmtR = serverResponse.get(RUPAYConstants.TRANSAMT) == null ? null : serverResponse.get(RUPAYConstants.TRANSAMT).toString();
            logger.info("respTransAmtR:" + respTransAmtR);
            respStanR = serverResponse.get(RUPAYConstants.STAN) == null ? null : serverResponse.get(RUPAYConstants.STAN).toString();
            logger.info("respStanR:" + respStanR);
            respDatetimeR = serverResponse.get(RUPAYConstants.TRANSDATETIME) == null ? null : serverResponse.get(RUPAYConstants.TRANSDATETIME).toString();
            logger.info("respDatetimeR:" + respDatetimeR);
            respCodeR = serverResponse.get(RUPAYConstants.RESPCODE) == null ? null : serverResponse.get(RUPAYConstants.RESPCODE).toString();
            logger.info("respCodeR:" + respCodeR);
            respMtiR = serverResponse.get(RUPAYConstants.MTI) == null ? null : serverResponse.get(RUPAYConstants.MTI).toString();
            logger.info("respMtiR:" + respMtiR);

            balanceR = serverResponse.get(RUPAYConstants.BALANCE) == null ? null : serverResponse.get(RUPAYConstants.BALANCE).toString();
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

            return transDao.insertIsoResponseDetails(transID, custCardNo, "0", String.valueOf(stanR), respProcCodeR,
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
