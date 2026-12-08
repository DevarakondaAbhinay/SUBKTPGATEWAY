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
import java.text.SimpleDateFormat;

/**
 *
 * @author Ramakrishna-IT
 */
public class PDS_SB_AEPS_TransactionProcessor extends AEPS_TransactionProcessor implements IReversalProcessor {

    String rrn_NIC;

    public PDS_SB_AEPS_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        logger.info("POS_SB_AEPS_TransactionProcessor.");
    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("POS_SB_AEPS_TransactionProcessor... initTransactionFlow");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }




        NIC_TransactionStatusUpdate nicStatus = new NIC_TransactionStatusUpdate();
//        boolean reversal = false;
        boolean isTransUpdatedAtNIC = true;
        if (respCode != null && respCode.equalsIgnoreCase("00") && serviceType.equalsIgnoreCase(Constants.PDS_AEPS_CASHWITHDRAWAL)) {
            transStatus = "Success";
            isTransUpdatedAtNIC = nicStatus.pushTransactionStatus(rrn_NIC, srcAadhaarNo, transactionDatetime, "S", respCode, transAmt, aepsForm.getShopNo());
        } else {
            transStatus = "Fail";
            nicStatus.pushTransactionStatus(rrn_NIC, srcAadhaarNo, transactionDatetime, "F", respCode, transAmt, aepsForm.getShopNo());
        }
//        if (!flag) {
//                respCode = nicStatus.getStatus();
//                reason = nicStatus.getReason();
//                aepsForm.setStatus(respCode);
//                aepsForm.setReason(reason);
//                transStatus = "Fail";
//                reversal = true;
//            logger.info("NIC status not updated.Status:" + nicStatus.getStatus() + ", Reason:" + nicStatus.getReason());
//        }

        logger.info("NIC update status: "+isTransUpdatedAtNIC);
        
        if(!isTransUpdatedAtNIC){
            remarks = "Transaction is failed at NIC";
            transStatus = "Fail";
            aepsForm.setStatus("K9");
            aepsForm.setReason("NIC Update Failed");
        }

        if (serviceType.equalsIgnoreCase(Constants.PDS_AEPS_CASHWITHDRAWAL)) {
            if ((respCode != null && respCode.equalsIgnoreCase("UNI9999")) || !isTransUpdatedAtNIC) {

                if (!setReversalVariables() || !generateReversalRRN() || !saveReversalRequest()
                        || !createReversalRequest() || !sendReversalRequest() || !readReversalResponse() || !saveReversalResponse()) {
                    return;
                }
            }
        }



        updateTransStatus();
    }

    @Override
    public boolean setVariables() {
        if (!super.setVariables()) {
            return false;
        }

        // Receive from POS
        rrn_NIC = aepsForm.getRrn();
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
        } else if (procCode.equalsIgnoreCase("311000")) {
            procCode = "310000";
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
        return true;
    }

//    @Override
//    public boolean generateRRN() {
//        return true;
//    }
    @Override
    public boolean saveTransDetails() {
        PDS_AEPS_Dao transDao = new PDS_AEPS_Dao();
        try {
            transID = transDao.saveTransactionDetails(stan + "", bcoId, Float.valueOf(transAmt), serviceType, srcAadhaarNo, "Inprocess", remarks, rrn, rrn_NIC, channel, serviceProvider);
            logger.info("transID:" + transID);
            if (transID == 0) {
                logger.info("Inserting Transaction details failed:" + transDao.getReason());
                status = "R5";
                reason = transDao.getReason();
                return false;
            }
        } finally {
            transDao.closeDBConnections();
        }
        return true;
    }

    @Override
    public boolean createServerRequest() {
        try {
            serverRequest = "<AEPSRequest>";
            if (mti != null) {
                serverRequest += "<" + AEPSConstants.MTI + ">" + Base64Coder.encodeString(mti) + "</" + AEPSConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + AEPSConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + AEPSConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + AEPSConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + AEPSConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + AEPSConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + AEPSConstants.TRANSDATETIME + ">";
            }
            if (stan != 0) {
                serverRequest += "<" + AEPSConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stan)) + "</" + AEPSConstants.STAN + ">";
            }
            if (rrn != null) {
                serverRequest += "<" + AEPSConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + AEPSConstants.RRN + ">";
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

            if (posMode != null) {
                serverRequest += "<" + AEPSConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + AEPSConstants.POSMODE + ">";
            }

            if (track2 != null) {
                serverRequest += "<" + AEPSConstants.TRACK2 + ">" + Base64Coder.encodeString(track2) + "</" + AEPSConstants.TRACK2 + ">";
            }

            serverRequest += "<PIDTYPE>" + Base64Coder.encodeString("P") + "</PIDTYPE>";
            serverRequest += "</AEPSRequest>";


            return true;

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }

        remarks = serverResponse.get(AEPSConstants.EXTDATA) == null ? null : serverResponse.get(AEPSConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);
        try {
            if (remarks != null && remarks.length() > 0) {
                String[] s = remarks.split("\\|");
                remarks = rrn + "|" + s[1];
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
        return true;

    }

    @Override
    public boolean updateBcofloat() {
        return true;
    }

    @Override
    public boolean setFinalResponse() {
        super.setFinalResponse();
        aepsForm.setTransId(remarks);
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
            status = "RK";
            return false;
        }


    }

    @Override
    public boolean saveReversalResponse() {
        TransactionDao transDao = new TransactionDao();
        try {
            /*  if (respCode != null && respCode.equalsIgnoreCase("00")) {
             if (stan != Long.valueOf(respStan)) {
             respCode = "S21";
             transStatus = "Fail";
             } else {
             transStatus = "Success";
             }
             }*/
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
}
