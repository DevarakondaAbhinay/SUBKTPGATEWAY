/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.validator.TransactionValidator;
import com.uniphore.forms.TransactionForm2;
import com.uniphore.util.HttpRequestHandler;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public abstract class TransactionProcessor implements ITransactionProcessor {

//    private Log log = new Log();
//    public Logger logger = log.getLogger(TransactionProcessor.class);
    public Logger logger = Logger.getLogger(TransactionProcessor.class);
    // public Object rootObject;
    TransactionForm2 transForm;
    //Input variables
    public String bcoMobile;
    public String custMobile;
    public String DstMobile;
    public String transAmt;
    public String fingerPrint;
    public String serviceType;
    public String channel;
    public String authType;
    public String cusName;
    //Generated Fields
    public int bcoId;
    public String serviceProvider;
    public String bankId;
    public long stan;
    public String respStan;
    public String respTransAmt;
    public String rrn;
    public long transID;
    public String transactionDatetime;
    public String respDatetime;
    public String status;
    public String reason;
    public String procCode;
    public String procCodeTag;
    public String respProcCode;
    public String transType;
    public String serverUrl;
    public String serverRequest;
    public HashMap serverResponse;
    public String field54;
    public String field60;
    public String field90;
    public String nwMsgId;
    public String aiic;
    public String respAiic;
    public String mti;
    public String respMti;
    public String respCode;
    public String cat1;
    public String cat2;
    public String cancelId;
    public String cancelMob;
    public String ccyCode;
    public String pan;
    public String branchId;
    public String cancelCustId;
    public String ucid;
    public String remarks;
    public String transStatus = "Inprocess";
    public String balance;
    public int emailStatus;
    public String miniStmt;
    public String floatFlag;
    public String FloatChecking;
    //FINO
    public String Version;
    public String ServiceID;
    public String clientRefID;
    public String customerMobileNO;
    public String custBankName;
    public String pidData;
    public String rc="Y";
    public String ipAddress;
    public String latitude;
    public String longitude;
    public String imeiMac;
    public String deviceNO;
    public String checkSum;
    
    public TransactionProcessor(TransactionForm2 transForm) {
        this.transForm = transForm;
        initTransactionFlow();
    }

    @Override
    public void initTransactionFlow() {
        logger.info("TransactionProcessor... initTransactionFlow");
//        this.rootObject = rootObject;
        if (!setVariables() || !setDBVariables() || !generateRRN() || !saveTransDetails() || !saveRequestDetails() || !createServerRequest() || !sendServerRequest() || !readSeverResponse()
                || !saveResponseDetails()) {
            setFinalResponse();
            return;
        }

        if (respCode == null) {
            status = "S5";
            reason = "Mapping server Error";
            transStatus = "Fail";
        } else if (!respCode.equalsIgnoreCase("00")) {
            status = respCode;
//            ResponseCodeMessage2 rcm = new ResponseCodeMessage2(serviceProvider);
//            reason = rcm.getMessge(respCode);
            TransactionDao transDao = new TransactionDao();
            reason = transDao.getResponseCodeMessge(respCode, serviceProvider);

            transStatus = "Fail";
        } else {
            status = respCode;
            reason = "Success";
            transStatus = "Success";
            if (!updateBcofloat()) {
                if (!updateBcofloat()) {
                    if(!updateBcofloat()){
                        transStatus="Fail";
                        status="S5";
                        remarks="Unable to update BCO float";
                    }
                }
            }
            updateCustomerTxnLimits();
        }
        updateTransStatus();
        setFinalResponse();

    }

    @Override
    public boolean setVariables() {
        //  TransactionForm2 transForm = (TransactionForm2) rootObject;
        bcoMobile = transForm.getBcoMobile();
        custMobile = transForm.getSrcCUSMob();
        DstMobile = transForm.getDstCUSMob();
        transAmt = transForm.getTransAMT();
        fingerPrint = transForm.getFingerPrint();
        serviceType = transForm.getServiceType();
        channel = transForm.getChannel();
        authType = transForm.getAuthType();
        cusName = transForm.getCusName();
        FloatChecking=transForm.getFloatChecking();
        
        java.util.Date today = new java.util.Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        ucid = formatter.format(new java.sql.Timestamp(today.getTime()));
        logger.info(ucid);
        transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("TransDatetime:" + transactionDatetime);


        return true;
    }

    @Override
    public boolean setDBVariables() {

        TransactionDao transDao = new TransactionDao();

        try {
            bcoId = Integer.valueOf(transDao.getBcoId(bcoMobile));
            logger.info("BcoId:" + bcoId);
            serviceProvider = transDao.getBCOBank(bcoMobile);
            logger.info("Service provider:" + serviceProvider);
            bankId = transDao.getBankId(serviceProvider);
            logger.info("Bank id:" + bankId);
            cusName = transDao.getCustomerName(custMobile);
            logger.info("Customer Name:" + cusName);
            return true;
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
    public boolean generateRRN() {
//        TransactionDao transDao = new TransactionDao();
        StanDao sDao = new StanDao();
        try {
            stan = sDao.getStan(bankId);
            logger.info("Stan:" + stan);
            rrn = new RRN_Formation().formRRN(String.valueOf(stan), serviceProvider);
            logger.info("RRN:" + rrn);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            if(sDao!=null)
            sDao.closeDBConnections();
        }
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
        transID = transDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, custMobile, serviceProvider, transStatus, channel, authType, remarks);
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
    public boolean saveRequestDetails() {
        TransactionDao transDao = new TransactionDao();
        try {
            return transDao.insertIsoRequestDetails(transID, custMobile, DstMobile, stan + "", procCode, field60, transAmt, serviceType, rrn,
                    mti, field90, nwMsgId, aiic, cat1, cat2, cancelId, cancelMob, ccyCode, pan, branchId,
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
    public boolean sendServerRequest() {
        try {
            logger.info("serverUrl:" + serverUrl);
            logger.info("serverRequest:" + serverRequest);
//            serverResponse = new UrlHit().hitServer(serverUrl, serverRequest);
           if (serverUrl.contains("http:")) {
                logger.info("http Request");
                HttpRequestHandler httpRequest = new HttpRequestHandler();
                serverResponse = httpRequest.httpRequestHandler(serverUrl, serverRequest);
            } else if (serverUrl.contains("https:")) {
                logger.info("https Request");
                HttpsConnection httpsRequest = new HttpsConnection();
                serverResponse = httpsRequest.httpsRequestHandler(serverUrl, serverRequest);
            }
            logger.info("Server Response:" + serverResponse);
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
        try {
            respProcCode = serverResponse.get("ProcCode") == null ? null : serverResponse.get("ProcCode").toString();
            logger.info("respProcCode:" + respProcCode);
            respTransAmt = serverResponse.get("TransAmt") == null ? null : serverResponse.get("TransAmt").toString();
            logger.info("respTransAmt:" + respTransAmt);
            respStan = serverResponse.get("SysTracNum") == null ? null : serverResponse.get("SysTracNum").toString();
            logger.info("respStan:" + respStan);
            respDatetime = serverResponse.get("TransTime") == null ? null : serverResponse.get("TransTime").toString();
            logger.info("respDatetime:" + respDatetime);
            respAiic = serverResponse.get("AIIC") == null ? null : serverResponse.get("AIIC").toString();
            logger.info("respAiic:" + respAiic);
            respCode = serverResponse.get("ResCode") == null ? null : serverResponse.get("ResCode").toString();
            logger.info("respCode:" + respCode);
            respMti = serverResponse.get("MTI") == null ? null : serverResponse.get("MTI").toString();
            logger.info("respMti:" + respMti);
            field54 = serverResponse.get("Field54") == null ? null : serverResponse.get("Field54").toString();
            logger.info("field54:" + field54);
            balance = serverResponse.get("Balance") == null ? null : serverResponse.get("Balance").toString();
            logger.info("balance:" + balance);
            field60 = serverResponse.get("Field60") == null ? null : serverResponse.get("Field60").toString();
            logger.info("field60:" + field60);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean saveResponseDetails() {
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
        try {
            TransactionDao transDao = new TransactionDao();
            boolean rslt = transDao.updateBcoFloat(bcoId, floatFlag, Float.valueOf(transAmt), "NO", transID, remarks, "", "", "", "");
            if (!rslt) {
                status = "S5";
                reason = transDao.getReason();
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean updateTransStatus() {
        TransactionDao transDao = new TransactionDao();
        try {
            boolean rslt = transDao.updateTransactionStatus(transID, transStatus, remarks);
            if (!rslt) {
                status = "S5";
                reason = transDao.getReason();
                return false;
            }
            return true;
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
    public boolean updateCustomerTxnLimits() {
        TransactionDao transDao = new TransactionDao();
        try {
            SimpleDateFormat formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            String updatetime = formatter2.format(new java.sql.Timestamp(new java.util.Date().getTime()));
            transDao.insertCustomerLimitAmt(custMobile, Float.valueOf(transAmt), serviceType, updatetime);
            return true;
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
    public boolean setFinalResponse() {
        logger.info("setFinalResponse");
        try {
//            TransactionForm2 transForm = (TransactionForm2) rootObject;
            transForm.setBcoID(String.valueOf(bcoId));
            transForm.setBankAssociated(serviceProvider);
            transForm.setBcoMobile(bcoMobile);
            transForm.setCusMobileNo(custMobile);
            transForm.setTransType(transType);
            transForm.setServiceType(serviceType);
            transForm.setTransAMT(transAmt);
            transForm.setBcoStatus(status);
            transForm.setBcoReason(reason);
            transForm.setCusName(cusName);


            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }
    }
}
