/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.FIG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import java.text.SimpleDateFormat;

/**
 *
 * @author Ramakrishna-IT
 */
public class Axis_FIG_TransactionProcessor extends FIG_TransactionProcessor implements IReversalProcessor {

    //Reversal Fields
    long stanR;
    String rrnR;
    String ucidR;
    public String mtiR;
    String transactionDatetimeR;
    String respProcCodeR;
    String respTransAmtR;
    String respStanR;
    String respDatetimeR;
    String respCodeR;
    String respMtiR;
    String balanceR;

    public Axis_FIG_TransactionProcessor(FIG_TransactionForm figForm) {
        super(figForm);
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();

//        respCode = "UNI9999";
        if (respCode != null && respCode.equalsIgnoreCase("UNI9999") ) {
         if(serviceType.equalsIgnoreCase(Constants.AXIS_FIG_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.AXIS_FIG_CASHWITHDRAWAL) || serviceType.equalsIgnoreCase(Constants.AXIS_FIG_FUNDTRANSFER))
            if (!setReversalVariables() || !generateReversalRRN() || !saveReversalRequest()
                    || !createReversalRequest() || !sendReversalRequest() || !readReversalResponse() || !saveReversalResponse()) {
                return;
            }
        }


    }

    @Override
    public boolean setVariables() {
        if(!super.setVariables())
            return false;
//        figForm = (FIG_TransactionForm) transForm;

        if (serviceType.equalsIgnoreCase(Constants.AXIS_FIG_CASHDEPOSIT)) {
            floatFlag = Constants.DEC_FLOAT_FLAG;
        } else if (serviceType.equalsIgnoreCase(Constants.AXIS_FIG_CASHWITHDRAWAL)) {
            floatFlag = Constants.INC_FLOAT_FLAG;
        }


        mti = FIGConstants.AXIS_MTI;
        logger.info("MTI:" + mti);
        procCode = FIGConstants.AXIS_PROCODE.get(serviceType);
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
        serverUrl = "http://" + serverUrl + FIGConstants.AXIS_FIG_DEMO_URL;
        logger.info("URL:" + serverUrl);

        return true;


    }

    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }

        authCode = serverResponse.get(AEPSConstants.AUTHCODE) == null ? null : serverResponse.get(AEPSConstants.AUTHCODE).toString();
        logger.info("authCode:" + authCode);

        return true;
    }

    @Override
    public boolean setFinalResponse() {
        if(!super.setFinalResponse())
            return false;
        figForm.setAuthCode(authCode);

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


        mtiR = AEPSConstants.AXIS_MTI_R;
        logger.info("MTI:" + mti);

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
            return transDao.insertIsoRequestDetails(transID, custMobile, DstMobile, stanR + "", procCode, field60, transAmt, serviceType, rrnR,
                    mtiR, field90, nwMsgId, aiic, cat1, cat2, cancelId, cancelMob, ccyCode, pan, branchId,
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

            serverRequest = "<FIGRequest>";
            if (mtiR != null) {
                serverRequest += "<" + FIGConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + FIGConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + FIGConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + FIGConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + FIGConstants.TRANSAMT + ">" + (transAmt == null ? null : Base64Coder.encodeString(transAmt)) + "</" + FIGConstants.TRANSAMT + ">";
            }
            if (transactionDatetimeR != null) {
                serverRequest += "<" + FIGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + FIGConstants.TRANSDATETIME + ">";
            }
            if (stanR != 0) {
                serverRequest += "<" + FIGConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + FIGConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + FIGConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + FIGConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + FIGConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + FIGConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + FIGConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + FIGConstants.TERMINALLOC + ">";
            }
            if (agentID != null) {
                serverRequest += "<" + FIGConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + FIGConstants.AGENTID + ">";
            }
            if (stateId != null) {
                serverRequest += "<" + FIGConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + FIGConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + FIGConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + FIGConstants.BCONAME + ">";
            }
            if (cusName != null) {
                serverRequest += "<" + FIGConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + FIGConstants.CUSTNAME + ">";
            }
            if (custMobile != null) {
                serverRequest += "<" + FIGConstants.CUSTMOBILE + ">" + Base64Coder.encodeString(custMobile) + "</" + FIGConstants.CUSTMOBILE + ">";
            }
            if (DstMobile != null) {
                serverRequest += "<" + FIGConstants.BENMOBILE + ">" + Base64Coder.encodeString(DstMobile) + "</" + FIGConstants.BENMOBILE + ">";
            }


            if (bcoPinCode != null) {
                serverRequest += "<" + FIGConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + FIGConstants.BCOPINCODE + ">";
            }


            if (transactionDatetime != null) {
                serverRequest += "<" + FIGConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + FIGConstants.TRANSDATETIME_O + ">";
            }


            if (rrn != null) {
                serverRequest += "<" + FIGConstants.RRN_O + ">" + Base64Coder.encodeString(rrn) + "</" + FIGConstants.RRN_O + ">";
            }

            serverRequest += "</FIGRequest>";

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
            logger.info("balanceR:" + balanceR);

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
            return transDao.insertIsoResponseDetails(transID, custMobile, DstMobile, respStanR, respProcCodeR,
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
