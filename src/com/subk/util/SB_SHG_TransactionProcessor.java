/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.SHG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import java.text.SimpleDateFormat;

/**
 *
 * @author Suresh
 */
public class SB_SHG_TransactionProcessor extends SHG_TransactionProcessor implements IReversalProcessor{
   public SB_SHG_TransactionProcessor(SHG_TransactionForm shgForm) {
        super(shgForm);
        logger.info("SB_SHG_TransactionProcessor.");
    } 
   
   @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();
        logger.info("SB_SHG_TransactionProcessor... initTransactionFlow");
//        if (respCode != null && respCode.equalsIgnoreCase("00")) {
//            respCode = "UNI9999";
//        }
        if (serviceType.equalsIgnoreCase(Constants.SHG_CASHDEPOSIT) || serviceType.equalsIgnoreCase(Constants.SHG_CASHWITHDRAWAL)) {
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
            if (serviceType.equalsIgnoreCase(Constants.SHG_CASHDEPOSIT)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else if (serviceType.equalsIgnoreCase(Constants.SHG_CASHWITHDRAWAL)) {
                floatFlag = Constants.INC_FLOAT_FLAG;
            }
        }else{
            floatFlag=null;//No Float Update for FloatSkipper BCO's
        }

        mti = SHGConstants.SB_MTI;
        logger.info("MTI:" + mti);
        procCode = SHGConstants.SB_PROCODE.get(serviceType);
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
      if("YES".equalsIgnoreCase(RdChecking))
          serverUrl = "http://" + serverUrl + SHGConstants.SB_SHG_DEMO_URL;
      else  
          serverUrl = "http://" + serverUrl + SHGConstants.SB_SHG_DEMO_URL;
      logger.info("URL:" + serverUrl);
        return true;
    }

    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }

        remarks = serverResponse.get(SHGConstants.EXTDATA) == null ? null : serverResponse.get(SHGConstants.EXTDATA).toString();
        logger.info("remarks:" + remarks);
        return true;

    }

//    @Override
//    public boolean setFinalResponse() {
//         super.setFinalResponse(); //To change body of generated methods, choose Tools | Templates.
//         if(serviceType.equalsIgnoreCase(Constants.AEPS_MERCHANT_PAYMENT))
//         aepsForm.setBalance(null);
//         return true;
//    }
    @Override
    public boolean setReversalVariables() {
        java.util.Date today = new java.util.Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        ucidR = formatter.format(new java.sql.Timestamp(today.getTime()));
        logger.info(ucidR);
        transactionDatetimeR = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("Reversal TransDatetime:" + transactionDatetimeR);
        mtiR = SHGConstants.SB_MTI_R;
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
            serverRequest = "<SHGRequest>";
            if (mtiR != null) {
                serverRequest += "<" + SHGConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + SHGConstants.MTI + ">";
            }
            if (procCode != null) {
                serverRequest += "<" + SHGConstants.PROCCODE + ">" + Base64Coder.encodeString(procCode) + "</" + SHGConstants.PROCCODE + ">";
            }
            if (transAmt != null) {
                serverRequest += "<" + SHGConstants.TRANSAMT + ">" + Base64Coder.encodeString(transAmt) + "</" + SHGConstants.TRANSAMT + ">";
            }
            if (transactionDatetimeR != null) {
                serverRequest += "<" + SHGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + SHGConstants.TRANSDATETIME + ">";
            }
            if (stanR != 0) {
                serverRequest += "<" + SHGConstants.STAN + ">" + Base64Coder.encodeString(String.valueOf(stanR)) + "</" + SHGConstants.STAN + ">";
            }
            if (rrnR != null) {
                serverRequest += "<" + SHGConstants.RRN + ">" + Base64Coder.encodeString(rrnR) + "</" + SHGConstants.RRN + ">";
            }
            if (terminalId != null) {
                serverRequest += "<" + SHGConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + SHGConstants.TERMINALID + ">";
            }
            if (terminalLoc != null) {
                serverRequest += "<" + SHGConstants.TERMINALLOC + ">" + Base64Coder.encodeString(terminalLoc) + "</" + SHGConstants.TERMINALLOC + ">";
            }
            if (agentID != null) {
                serverRequest += "<" + SHGConstants.AGENTID + ">" + Base64Coder.encodeString(agentID) + "</" + SHGConstants.AGENTID + ">";
            }
            if (stateId != null) {
                serverRequest += "<" + SHGConstants.STATEID + ">" + Base64Coder.encodeString(stateId) + "</" + SHGConstants.STATEID + ">";
            }
            if (bcName != null) {
                serverRequest += "<" + SHGConstants.BCONAME + ">" + Base64Coder.encodeString(bcName) + "</" + SHGConstants.BCONAME + ">";
            }
            if (fingerPrint != null) {
                serverRequest += "<" + SHGConstants.BIODATA + ">" + fingerPrint + "</" + SHGConstants.BIODATA + ">";
            }
            if (cusName != null) {
                serverRequest += "<" + SHGConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + SHGConstants.CUSTNAME + ">";
            }
            if (encSKey != null) {
                serverRequest += "<" + SHGConstants.SESSIONKEY + ">" + encSKey + "</" + SHGConstants.SESSIONKEY + ">";
            }
            if (expDate != null) {
                serverRequest += "<" + SHGConstants.EXPDATE + ">" + Base64Coder.encodeString(expDate) + "</" + SHGConstants.EXPDATE + ">";
            }
            if (hmac != null) {
                serverRequest += "<" + SHGConstants.HMAC + ">" + hmac + "</" + SHGConstants.HMAC + ">";
            }
            if (srcAadhaarNo != null) {
                serverRequest += "<" + SHGConstants.CUSTAADHAAR + ">" + Base64Coder.encodeString(srcAadhaarNo) + "</" + SHGConstants.CUSTAADHAAR + ">";
            }
            if (dstAadhaarNo != null) {
                serverRequest += "<" + SHGConstants.BENAADHAAR + ">" + Base64Coder.encodeString(dstAadhaarNo) + "</" + SHGConstants.BENAADHAAR + ">";
            }
            if (bcoPinCode != null) {
                serverRequest += "<" + SHGConstants.BCOPINCODE + ">" + Base64Coder.encodeString(bcoPinCode) + "</" + SHGConstants.BCOPINCODE + ">";
            }

            if (srcIINNo != null) {
                serverRequest += "<" + SHGConstants.CUSTIIN + ">" + Base64Coder.encodeString(srcIINNo) + "</" + SHGConstants.CUSTIIN + ">";
            }
            if (dstIINNo != null) {
                serverRequest += "<" + SHGConstants.BENIIN + ">" + Base64Coder.encodeString(dstIINNo) + "</" + SHGConstants.BENIIN + ">";
            }

            if (cusAcNo != null) {
                serverRequest += "<" + SHGConstants.CUSTACCNO + ">" + Base64Coder.encodeString(cusAcNo) + "</" + SHGConstants.CUSTACCNO + ">";
            }

            if (cusName != null) {
                serverRequest += "<" + SHGConstants.CUSTNAME + ">" + Base64Coder.encodeString(cusName) + "</" + SHGConstants.CUSTNAME + ">";
            }

            if (transactionDatetime != null) {
                serverRequest += "<" + SHGConstants.TRANSDATETIME_O + ">" + Base64Coder.encodeString(transactionDatetime) + "</" + SHGConstants.TRANSDATETIME_O + ">";
            }

            if (rrn != null) {
                serverRequest += "<" + SHGConstants.RRN_O + ">" + Base64Coder.encodeString(rrn) + "</" + SHGConstants.RRN_O + ">";
            }

            if (posMode != null) {
                serverRequest += "<" + SHGConstants.POSMODE + ">" + Base64Coder.encodeString(posMode) + "</" + SHGConstants.POSMODE + ">";
            }

            serverRequest += "</SHGRequest>";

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
            respProcCodeR = serverResponse.get(SHGConstants.PROCCODE) == null ? null : serverResponse.get(SHGConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCodeR);
            respTransAmtR = serverResponse.get(SHGConstants.TRANSAMT) == null ? null : serverResponse.get(SHGConstants.TRANSAMT).toString();
            logger.info("respTransAmtR:" + respTransAmtR);
            respStanR = serverResponse.get(SHGConstants.STAN) == null ? null : serverResponse.get(SHGConstants.STAN).toString();
            logger.info("respStanR:" + respStanR);
            respDatetimeR = serverResponse.get(SHGConstants.TRANSDATETIME) == null ? null : serverResponse.get(SHGConstants.TRANSDATETIME).toString();
            logger.info("respDatetimeR:" + respDatetimeR);
            respCodeR = serverResponse.get(SHGConstants.RESPCODE) == null ? null : serverResponse.get(SHGConstants.RESPCODE).toString();
            logger.info("respCodeR:" + respCodeR);
            respMtiR = serverResponse.get(SHGConstants.MTI) == null ? null : serverResponse.get(SHGConstants.MTI).toString();
            logger.info("respMtiR:" + respMtiR);

            balanceR = serverResponse.get(SHGConstants.BALANCE) == null ? null : serverResponse.get(SHGConstants.BALANCE).toString();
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
