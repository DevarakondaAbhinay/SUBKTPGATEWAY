/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.EBTDao;
import com.subk.dao.TransactionDao;
import com.subk.form.FI_TransactionForm;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import java.text.SimpleDateFormat;

/**
 *
 * @author Ramakrishna-IT
 */
public class KMB_FI_TransactionProcessor extends FI_TransactionProcessor implements IReversalProcessor {

    String srcIINNo;
    String dstIINNo;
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
    String cusAcNo;
    public boolean ebt;

    public KMB_FI_TransactionProcessor(FI_TransactionForm fiForm) {
        super(fiForm);

    }

    @Override
    public void initTransactionFlow() {
        super.initTransactionFlow();

        if (respCode != null && respCode.equalsIgnoreCase("UNI9999")) {
            if (serviceType.equalsIgnoreCase(Constants.deposit_Type) || serviceType.equalsIgnoreCase(Constants.withdrawal_Type)) {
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


        ebt = fiForm.isEBT();

        if (serviceType.equalsIgnoreCase("001")) {
            floatFlag = Constants.DEC_FLOAT_FLAG;
            mti = "9910";
        } else if (serviceType.equalsIgnoreCase("002")) {
            floatFlag = Constants.INC_FLOAT_FLAG;
            mti = "9910";
        } else if (serviceType.equalsIgnoreCase("005")) {
            transAmt = "0";
            mti = "9920";
        } else if (serviceType.equalsIgnoreCase("008")) {
            transAmt = "0";
            mti = "9930";
        }



        return true;
    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }
        serverUrl =  serverUrl + "/SubK_DEMO/KMB_FITransaction";//(Changed "http://" + serverUrl to serverUrl)
        logger.info("URL:" + serverUrl);
        return true;

    }

    @Override
    public boolean generateRRN() {

        stan = 0;
        logger.info("Stan:" + stan);
        rrn = null;
        logger.info("RRN:" + rrn);
        return true;

    }

    @Override
    public boolean saveTransDetails() {
        System.out.println("TransInprocess before TransID");
        logger.info("Thread ID :" + Thread.currentThread().getId());
        logger.info("Thread Name :" + Thread.currentThread().getName());

        TransactionValidator tValidator = new TransactionValidator();
        if (!tValidator.isTxnHaveproperTimegap(custMobile, bcoId)) {
            status = "S5";
            reason = tValidator.getReason();
            return false;
        }

        TransactionDao transDao = new TransactionDao();
        String tType = serviceType;
        if (ebt) {
            tType = Constants.EBT_Type;
        }
        transID = transDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), tType, custMobile, serviceProvider, transStatus, channel, authType, remarks);
        logger.info("transID:" + transID);
        if (transID == 0) {
            logger.info("Inserting Transaction details failed:" + transDao.getReason());
            status = "S5";
            reason = transDao.getReason();
            return false;
        }
        return true;
    }

    @Override
    public boolean readSeverResponse() {
        if (!super.readSeverResponse()) {
            return false;
        }

        cusAcNo = serverResponse.get("Account") == null ? null : serverResponse.get("Account").toString();
        logger.info("cusAcNo:" + cusAcNo);

        return true;


    }

    @Override
    public boolean saveResponseDetails() {
        TransactionDao transDao = new TransactionDao();
        try {

            return transDao.insertIsoResponseDetails(transID, custMobile, DstMobile, respStan, respProcCode,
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
    public boolean updateBcofloat() {
        if (floatFlag == null) {
            return true;
        }
        TransactionDao transDao = null;
        EBTDao ebtDao = null;
        try {
            if (!ebt) {
                transDao = new TransactionDao();
                boolean rslt = transDao.updateBcoFloat(bcoId, floatFlag, Float.valueOf(transAmt), "NO", transID, remarks, "", "", "", "");
                if (!rslt) {
                    status = "S5";
                    reason = transDao.getReason();
                    return false;
                }
            } else {
                ebtDao = new EBTDao();
                boolean rslt = ebtDao.updateEbtForBcoCustomer(transID, bcoId, custMobile, Integer.valueOf(transAmt));
                logger.info("EBT update status:" + rslt);
                if (!rslt) {
                    status = "S30";
                    reason = ebtDao.getReason();
                    return false;
                }


            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            if (transDao != null) {
                transDao.closeDBConnections();
            }
            if (ebtDao != null) {
                ebtDao.closeDBConnections();
            }
        }
    }

    @Override
    public boolean setFinalResponse() {
        if (!super.setFinalResponse()) {
            return false;
        }
        fiForm.setStatus(status);
        fiForm.setReason(reason);
        fiForm.setTransId(String.valueOf(transID));
        fiForm.setCusName(cusName);
        fiForm.setAccount_No(cusAcNo);
//        fiForm.setDstAccNo(dstAcNo);
        fiForm.setBcoID(String.valueOf(bcoId));
        fiForm.setTransDatetime(transactionDatetime);
//        fiForm.setStan(String.valueOf(stan));
//        fiForm.setRrn(rrn);
        fiForm.setServicePro(serviceProvider);
        fiForm.setBalance(balance);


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



        mtiR = "9950";

        return true;

    }

    @Override
    public boolean generateReversalRRN() {


        return true;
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

            if (transAmt != null) {
                serverRequest += "<" + FIGConstants.TRANSAMT + ">" + (transAmt == null ? null : Base64Coder.encodeString(transAmt)) + "</" + FIGConstants.TRANSAMT + ">";
            }
            if (transactionDatetime != null) {
                serverRequest += "<" + FIGConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(transactionDatetimeR) + "</" + FIGConstants.TRANSDATETIME + ">";
            }

            if (mti != null) {
                serverRequest += "<" + FIGConstants.MTI + ">" + Base64Coder.encodeString(mtiR) + "</" + FIGConstants.MTI + ">";
            }

            if (serviceType != null) {
                serverRequest += "<TransType>" + Base64Coder.encodeString(serviceType) + "</TransType>";
            }

            if (custMobile != null) {
                serverRequest += "<" + FIGConstants.CUSTMOBILE + ">" + Base64Coder.encodeString(custMobile) + "</" + FIGConstants.CUSTMOBILE + ">";
            }


            if (transID != 0) {
                serverRequest += "<TransID>" + Base64Coder.encodeString(transID + "") + "</TransID>";
            }


            serverRequest += "</FIGRequest>";
            logger.info("Reversal Req:" + serverRequest);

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
            respProcCodeR = serverResponse.get(FIGConstants.PROCCODE) == null ? null : serverResponse.get(FIGConstants.PROCCODE).toString();
            logger.info("respProcCode:" + respProcCodeR);
            respTransAmtR = serverResponse.get(FIGConstants.TRANSAMT) == null ? null : serverResponse.get(FIGConstants.TRANSAMT).toString();
            logger.info("respTransAmtR:" + respTransAmtR);
            respCodeR = serverResponse.get(FIGConstants.RESPCODE) == null ? null : serverResponse.get(FIGConstants.RESPCODE).toString();
            logger.info("respCodeR:" + respCodeR);
            respMtiR = serverResponse.get(FIGConstants.MTI) == null ? null : serverResponse.get(FIGConstants.MTI).toString();
            logger.info("respMtiR:" + respMtiR);
            balanceR = serverResponse.get(FIGConstants.BALANCE) == null ? null : serverResponse.get(FIGConstants.BALANCE).toString();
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
//            if (respCode != null && respCode.equalsIgnoreCase("00")) {
//                if (stan != Long.valueOf(respStan)) {
//                    respCode = "S21";
//                    transStatus = "Fail";
//                } else {
//                    transStatus = "Success";
//                }
//            }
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
