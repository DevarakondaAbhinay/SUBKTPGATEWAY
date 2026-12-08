/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.PDS_AEPS_Dao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.TransactionDetailsForm;
import java.text.SimpleDateFormat;

/**
 *
 * @author Ramakrishna-IT
 */
public class PDS_SB_AEPS_ReversalTransactionProcessor extends AEPS_TransactionProcessor implements IReversalProcessor {

    String rrn_NIC;

    public PDS_SB_AEPS_ReversalTransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("POS_SB_AEPS_ReversalTransactionProcessor.");
    }

    @Override
    public void initTransactionFlow() {
        logger.info("PDS_SB_AEPS_ReversalTransactionProcessor... initTransactionFlow");
//        this.rootObject = rootObject;
        if (!setVariables() || !setDBVariables() || !generateRRN() || !saveTransDetails() || !saveRequestDetails() || !createServerRequest() || !sendServerRequest() || !readSeverResponse()
                || !saveResponseDetails()) {
            setFinalResponse();
            return;
        }







        logger.info("POS_SB_AEPS_ReversalTransactionProcessor... initTransactionFlow");
        respCode = "UNI9999";
//        if (serviceType.equalsIgnoreCase(Constants.PDS_AEPS_CASHWITHDRAWAL)) {
        if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
            if (!setReversalVariables() || !generateReversalRRN() || !saveReversalRequest()
                    || !createReversalRequest() || !sendReversalRequest() || !readReversalResponse() || !saveReversalResponse()) {
                return;
            }
        }




        NIC_TransactionStatusUpdate nicStatus = new NIC_TransactionStatusUpdate();
//        boolean reversal = false;
        boolean flag = false;
        if (respCodeR != null && respCodeR.equalsIgnoreCase("00")) {
            transStatus = "Fail";
            flag = nicStatus.pushRevesalTransactionStatus(aepsForm.getRrnReversal(), srcAadhaarNo, transactionDatetime, "S", respCodeR, transAmt, aepsForm.getShopNo(), srcIINNo);
            updateTransStatus();
        } else {
//            transStatus = "Fail";
            flag = nicStatus.pushRevesalTransactionStatus(aepsForm.getRrnReversal(), srcAadhaarNo, transactionDatetime, "F", respCodeR, transAmt, aepsForm.getShopNo(), srcIINNo);
        }
        if (!flag) {
//                respCode = nicStatus.getStatus();
//                reason = nicStatus.getReason();
//                aepsForm.setStatus(respCode);
//                aepsForm.setReason(reason);
//                transStatus = "Fail";
//                reversal = true;
            logger.info("NIC status not updated.Status:" + nicStatus.getStatus() + ", Reason:" + nicStatus.getReason());
        }



        setFinalResponse();

    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

        // Receive from POS
//        rrn_NIC = aepsForm.getRrn();
        rrn_NIC = aepsForm.getRrnReversal();
//        stan = Long.valueOf(aepsForm.getStan());
        terminalId = aepsForm.getTerminalId();
//        transactionDatetime = aepsForm.getTransDatetime();
//        transAmt = transAmt.substring(0, transAmt.length() - 2);
//        transAmt = Long.valueOf(transAmt) + "";

//        if (serviceType.equalsIgnoreCase(Constants.SB_AEPS_CASHDEPOSIT)) {
//            floatFlag = Constants.DEC_FLOAT_FLAG;
//        } else if (serviceType.equalsIgnoreCase(Constants.SB_AEPS_CASHWITHDRAWAL)) {
//            floatFlag = Constants.INC_FLOAT_FLAG;
//        }

        floatFlag = null;


        mti = aepsForm.getMti();
        logger.info("MTI:" + mti);

        procCode = aepsForm.getProcessingCode();
        logger.info("procCode:" + procCode);
        if (mti == null || procCode == null) {
            logger.info("Bank Constans are not defined");
            status = "K9";
            reason = "Bank Constans are not defined";
            return false;
        }
        if (mti.equalsIgnoreCase("1200")) {
            mti = "0200";
        }
        if (procCode.equalsIgnoreCase("011000")) {
            procCode = "010000";
        }

        return true;
    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }
        serverUrl = "http://" + serverUrl + AEPSConstants.SB_AEPS_DEMO_URL;
        logger.info("URL:" + serverUrl);


        PDS_AEPS_Dao pDao = new PDS_AEPS_Dao();
        TransactionDetailsForm tForm = pDao.getNICRRNTransDetails(rrn_NIC);
        rrn = tForm.getSubkRRN();
        stan = tForm.getStan();
        transID = tForm.getTransID();



        return true;
    }

    @Override
    public boolean generateRRN() {
        return true;
    }

    @Override
    public boolean saveTransDetails() {

        return true;
    }

    @Override
    public boolean saveRequestDetails() {
        return true;
    }

    @Override
    public boolean createServerRequest() {
        return true;
    }

    @Override
    public boolean sendServerRequest() {
        return true;
    }

    @Override
    public boolean readSeverResponse() {

        return true;

    }

    @Override
    public boolean saveResponseDetails() {
        return true;
    }

    @Override
    public boolean updateBcofloat() {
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
        mtiR = AEPSConstants.SB_MTI_R;
        logger.info("Reversal MTI:" + mtiR);
        if (mtiR == null) {
            logger.info("Bank Reversal Constans are not defined");
            status = "K9";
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
            status = "RK";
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
            status = "RK";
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

             serverRequest += "<PIDTYPE>" + Base64Coder.encodeString("P") + "</PIDTYPE>";
            
            serverRequest += "</AEPSRequest>";

            logger.info("Reversal requet:" + serverRequest);

            return true;

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "RK";
            reason = e.getMessage();
            return false;
        }



    }

    @Override
    public boolean sendReversalRequest() {
        return super.sendServerRequest();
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
            status = "RK";
            return false;
        }


    }

    @Override
    public boolean saveReversalResponse() {
        TransactionDao transDao = new TransactionDao();
        try {
            if (respCodeR != null && respCodeR.equalsIgnoreCase("00")) {
                transStatus = "Fail";
                status = "00";
                reason = "Success";
            }
            logger.info("Req Stan:" + stanR);
            logger.info("Response Stan:" + respStanR);

            return transDao.insertIsoResponseDetails(transID, custMobile, DstMobile, String.valueOf(stanR), respProcCodeR,
                    field60, respCodeR, respTransAmtR, balanceR, respMtiR, respAiic, field90, field54, serviceProvider, emailStatus, miniStmt, 0, 0, bcoId, respDatetimeR, 0);
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "RK";
            reason = e.getMessage();
            return false;

        } finally {
            transDao.closeDBConnections();
        }
    }

    @Override
    public boolean updateTransStatus() {
        TransactionDao transDao = new TransactionDao();
        try {
            boolean rslt = transDao.updateTransactionStatus(transID, transStatus, remarks);
            if (!rslt) {
                status = "R5";
                reason = transDao.getReason();
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
           status = "RK";
            reason = e.getMessage();
            return false;
        } finally {
            transDao.closeDBConnections();
        }
    }

    @Override
    public boolean setFinalResponse() {
        if (!super.setFinalResponse()) {
            return false;
        }

        aepsForm.setStatus(status);
        aepsForm.setReason(reason);
        aepsForm.setTransId(String.valueOf(transID));
        aepsForm.setAccount_No(cusAcNo);
        aepsForm.setDstAccNo(dstAcNo);
        aepsForm.setBcoID(String.valueOf(bcoId));
        aepsForm.setTransDatetime(transactionDatetimeR);
        aepsForm.setStan(String.valueOf(stan));
        aepsForm.setRrn(rrn_NIC);
        aepsForm.setServicePro(serviceProvider);
        aepsForm.setBalance(balance);
        aepsForm.setSrcAadhaarNo(srcAadhaarNo);
        aepsForm.setDstAadhaarNo(dstAadhaarNo);
        aepsForm.setBcoName(bcName);
        aepsForm.setAgentId(agentID);
        aepsForm.setTerminalLoc(terminalLoc);
        aepsForm.setTerminalId(terminalId);
        aepsForm.setAuthCode(authCode);

        return true;
    }
}
