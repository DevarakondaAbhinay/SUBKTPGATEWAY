/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.google.gson.Gson;
import com.subk.dao.FINO_DMT_Dao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.CustomerChargesRateCard;
import com.subk.form.FINOFundTransferRequest;
import com.subk.json.FINOFundTransferAPIRequest;
import com.subk.json.FINOFundTransferAPIResponse;
import com.subk.validator.TransactionValidator;
import com.uniphore.common.UrlHit;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.ResourceBundle;
import java.util.logging.Level;
import org.apache.log4j.Logger;

/**
 *
 * @author Karthik
 */
public class FINO_DMT_Processor {

    public Logger logger = Logger.getLogger(FINO_DMT_Processor.class);
    public String bcoMobile;
    public String custMobile;
    public String transAmt;
    public String serviceType;
    public String cusName;
    public String ucid;
    public String FloatChecking;
    public String transactionDatetime;
    public String floatFlag;
    public String transType;
    public String serverUrl;
    public String serverRequest;
    public HashMap serverResponse;
    public String clientUniqueID;
    public long stan;
    public String rrn;
    public long transID;
    public String bankId;
    public int bcoId;
    private String jsonRequest;
    public String response;
    public String status;
    public String reason;
    public String respCode;
    public String remarks;
    public String transStatus = "Inprocess";
    public String serviceProvider;
    public String finalTransAmount;
    public double subk_Comm;
    public double sp_Comm;
    public float agent_CommAmt;
    public String channel;
    public String authType;
    public float accountVerificationAmt;
    FINOFundTransferRequest fundTransferRequest;
    FINOFundTransferAPIResponse apiResponse;
    CustomerChargesRateCard rateCard;

    public FINO_DMT_Processor(FINOFundTransferRequest fINOFundTransferRequest, String transType, String floatChecking) {
        this.fundTransferRequest = fINOFundTransferRequest;
        this.transType = transType;
        this.FloatChecking = floatChecking;
        initTransactionFlow();
    }

    private void initTransactionFlow() {
        logger.info("FINO_DMT_Processor... initTransactionFlow");
//        this.rootObject = rootObject;
        if (!setVariables() || !setDBVariables() || !generateRRN() || !saveTransDetails() || !updateAgentfloat() || !saveRequestDetails() || !createServerRequest() || !sendServerRequest() || !readSeverResponse()
                || !saveResponseDetails()) {
            setFinalResponse();
            return;
        }

        if (respCode == null) {
            status = "S5";
            reason = "Mapping server Error";
            transStatus = "Fail";
            floatFlag = Constants.INC_FLOAT_FLAG;
            updateAgentfloat();
        } else if (!respCode.equalsIgnoreCase("00")) {
            status = respCode;
//            ResponseCodeMessage2 rcm = new ResponseCodeMessage2(serviceProvider);
//            reason = rcm.getMessge(respCode);
            TransactionDao transDao = new TransactionDao();
            reason = transDao.getResponseCodeMessge(respCode, serviceProvider);

            transStatus = "Fail";
            floatFlag = Constants.INC_FLOAT_FLAG;
            updateAgentfloat();
        } else {
            status = respCode;
            reason = "Success";
            transStatus = "Success";
            saveCommissionCharges();
            if (!transType.equalsIgnoreCase("AccVerification")) {
                if (!updateBcofloatToAddAgentsCommission()) {
                    if (!updateBcofloatToAddAgentsCommission()) {
                        if (!updateBcofloatToAddAgentsCommission()) {
                            transStatus = "Fail";
                            status = "S5";
                            remarks = "Unable to update BCO float";
                        }
                    }
                }
            }
            updateCustomerTxnLimits();
        }
        updateTransStatus();
        setFinalResponse();

    }

    private boolean setVariables() {
        bcoMobile = fundTransferRequest.getBcoMobileNo();
        custMobile = fundTransferRequest.getCustomerMobileNo();
        transAmt = fundTransferRequest.getAmount();
        rateCard = getCalculatedSubkCCFValue(Float.parseFloat(transAmt));
        if (transType.equalsIgnoreCase("AccVerification")) {
            finalTransAmount = String.valueOf(transAmt);
            accountVerificationAmt = Float.parseFloat(transAmt) - 2;
            logger.info("Account Verification Transaction Amount::" + accountVerificationAmt);
            sp_Comm = Float.parseFloat(transAmt) - accountVerificationAmt;
            logger.info("Service Provider Charges::" + sp_Comm);
        } else {
            finalTransAmount = rateCard.getFinalTransAmt();
        }
        logger.info("finalTransAmount=" + finalTransAmount);
        serviceType = fundTransferRequest.getServiceType();
        cusName = fundTransferRequest.getCustomerName();
        remarks = "FINO DMT - " + transType;
        java.util.Date today = new java.util.Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        ucid = formatter.format(new java.sql.Timestamp(today.getTime()));
        logger.info(ucid);
        transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("TransDatetime:" + transactionDatetime);
        if ("YES".equalsIgnoreCase(FloatChecking)) {
            if (serviceType.equalsIgnoreCase(Constants.FINODMT_FUNDTRANSFER_TRANSACTION)) {
                floatFlag = Constants.DEC_FLOAT_FLAG;
            } else {
                floatFlag = null;
            }
        }
        return true;
    }

    private boolean setDBVariables() {
        TransactionDao transDao = new TransactionDao();
        bcoId = Integer.valueOf(transDao.getBcoId(bcoMobile));
        logger.info("BcoId:" + bcoId);
        serviceProvider = transDao.getBCOBank(bcoMobile);
        logger.info("Service provider:" + serviceProvider);
        if ("SKO".equalsIgnoreCase(serviceProvider)) {
            bankId = "027";
        } else {
            bankId = transDao.getBankId(serviceProvider);
        }
        ResourceBundle rb;
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_DMT");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_AEPS_TransactionProcessor.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (serviceType.equalsIgnoreCase(Constants.FINODMT_FUNDTRANSFER_TRANSACTION)) {
            if (transType.equalsIgnoreCase("NEFT")) {
                serverUrl = serverUrl + "/FINODMTNEFTTransaction";
            } else if (transType.equalsIgnoreCase("AccVerification")) {
                try {
                    rb = ResourceBundleObject.getInstance();
                    serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_Bene");
                } catch (Exception ex) {
                    java.util.logging.Logger.getLogger(FINO_AEPS_TransactionProcessor.class.getName()).log(Level.SEVERE, null, ex);
                }
                serverUrl = serverUrl + "/FINOAccountVerification";
            } else {
                serverUrl = serverUrl + "/FINODMTIMPSTransaction";
            }

        } else if (serviceType.equalsIgnoreCase(Constants.FINODMT_TRANSACTION_ENQUIRY)) {
            serverUrl =   serverUrl + "/FINODMTTransactionStatus";
        }
        logger.info("URL:" + serverUrl);
        return true;
    }

    private boolean generateRRN() {
        //        TransactionDao transDao = new TransactionDao();
        StanDao sDao = new StanDao();
        try {
            stan = sDao.getStan(bankId);
            logger.info("Stan:" + stan);
//            rrn = new RRN_Formation().formRRN(String.valueOf(stan), serviceProvider);
            rrn = new RRN_Formation().formRRN2(String.valueOf(stan));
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

    private boolean saveTransDetails() {
        FINO_DMT_Dao dmtDao = new FINO_DMT_Dao();

        System.out.println("TransInprocess before TransID");
        if (transType.equalsIgnoreCase("AccVerification")) {
            transID = dmtDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, accountVerificationAmt, serviceType, custMobile, serviceProvider, transStatus, channel, authType, remarks);
        } else {
            transID = dmtDao.insertTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, custMobile, serviceProvider, transStatus, channel, authType, remarks);
        }
        logger.info("transID:" + transID);
        clientUniqueID = String.valueOf(transID);
        if (transID == 0) {
            logger.info("Inserting Transaction details failed:" + dmtDao.getReason());
            status = "S5";
            reason = dmtDao.getReason();
            return false;
        }
        return true;
    }

    private boolean saveRequestDetails() {
        return true;
    }

    private boolean createServerRequest() {
        if (serviceType.equalsIgnoreCase(Constants.FINODMT_FUNDTRANSFER_TRANSACTION)) {
            FINOFundTransferAPIRequest apiRequest = new FINOFundTransferAPIRequest();
            apiRequest.setClientUniqueRefId(clientUniqueID);
            apiRequest.setCustomerMobileNo(custMobile);
            apiRequest.setCustomerName(cusName);
            apiRequest.setBeneIFSCCode(fundTransferRequest.getBeneIFSCCode());
            apiRequest.setBeneAccountNo(fundTransferRequest.getBeneAccountNo());
            apiRequest.setBeneName(fundTransferRequest.getBeneName());
            if (transType.equalsIgnoreCase("AccVerification")) {
                apiRequest.setAmount(String.valueOf(accountVerificationAmt));
            } else {
                apiRequest.setAmount(transAmt);
            }
            apiRequest.setRfu1(fundTransferRequest.getRfu1());
            apiRequest.setRfu2(fundTransferRequest.getRfu2());
            apiRequest.setRfu3(fundTransferRequest.getRfu3());
            Gson g = new Gson();
            jsonRequest = g.toJson(apiRequest);
            logger.info("FINO FundTransfer JSON REQUEST IS:" + jsonRequest);
        } else if (serviceType.equalsIgnoreCase(Constants.FINODMT_TRANSACTION_ENQUIRY)) {

        }
        return true;
    }

    private boolean sendServerRequest() {
        try {
            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();

            ins = urlHit.hitHttpJSONData(serverUrl, jsonRequest);
            HttpRequestHandler httpRequest = new HttpRequestHandler();
            logger.info("serverUrl1:" + serverUrl);
            if (ins.available() > 0) {
                System.out.println("input stream : " + ins);
                BufferedReader br = null;
                StringBuilder sb = new StringBuilder();
                String line;
                try {
                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("sb : " + sb);
                response = sb.toString();
                System.out.println("response : " + response);
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    private boolean readSeverResponse() {
        Gson g = new Gson();
        apiResponse = g.fromJson(response, FINOFundTransferAPIResponse.class);
        if ((!(transType.equalsIgnoreCase("AccVerification"))) && (apiResponse.getStatus().equalsIgnoreCase("00"))) {
            logger.info("Server Response:" + apiResponse.toString());
            agent_CommAmt = Float.parseFloat(apiResponse.getAgentCommission());
            logger.info("Agent Commission::" + agent_CommAmt);
            double subkShare = Double.parseDouble(apiResponse.getSubkShareExcGst()) - Double.parseDouble(apiResponse.getAgentCommission());
            subk_Comm = subkShare;
            logger.info("SubK Commission::" + subk_Comm);
        }
        if (apiResponse.getStatus().equalsIgnoreCase("00")) {
            logger.info("transStatus = \"Success\"");
            reason = "Success";
            respCode = "00";
        } else {
            logger.info("transStatus = \"Fail\"");
            transStatus = "Fail";
        }
        return true;
    }

    private boolean saveResponseDetails() {
        return true;
    }

    private boolean setFinalResponse() {
        return true;
    }
    private boolean updateAgentfloat() {
        if (!updateBcofloat()) {
            if (!updateBcofloat()) {
                if (!updateBcofloat()) {
                    transStatus = "Fail";
                    status = "S5";
                    remarks = "Unable to update BCO float";
                    return false;
                }
            }
        }
        return true;
    }

    private boolean updateBcofloat() {
        logger.info("BCO FLOAT UPDATE");
        if (floatFlag == null) {
            return true;
        }
        try {
            TransactionDao transDao = new TransactionDao();
            boolean rslt = transDao.updateBcoFloat(bcoId, floatFlag, Float.valueOf(finalTransAmount), "NO", transID, remarks, "", "", "", "");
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

    private boolean updateCustomerTxnLimits() {
        logger.info("Customer Txn LIMITS UPDATE");
        TransactionDao transDao = new TransactionDao();
        try {
            SimpleDateFormat formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            String updatetime = formatter2.format(new java.sql.Timestamp(new java.util.Date().getTime()));
            transDao.insertCustomerLimitAmt(custMobile, Float.valueOf(finalTransAmount), serviceType, updatetime);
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

    private boolean updateTransStatus() {
        FINO_DMT_Dao dmtDao = new FINO_DMT_Dao();
        try {
            boolean rslt = dmtDao.updateTransactionStatus(transID, transStatus, remarks);
            if (!rslt) {
                status = "S5";
                reason = dmtDao.getReason();
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            dmtDao.closeDBConnections();
        }
    }

    private CustomerChargesRateCard getCalculatedSubkCCFValue(float amount) {
        DecimalFormat format = new DecimalFormat("0.00");

        CustomerChargesRateCard rateCard = new CustomerChargesRateCard();

        float transAmount = amount;
        float customerCharges = 0.0f;
        if (transAmount == 1) {
            logger.info("ABC");
        } else if (transAmount >= 2 && transAmount <= 1000) {
            customerCharges = 10f;
        } else if (transAmount > 1000) {
            customerCharges = (float) (transAmount * (1.00 / 100));
            customerCharges = (float) Math.ceil(customerCharges);
        }
        float finalAmount = transAmount + customerCharges;
        logger.info("customerCharges=" + customerCharges);
        rateCard.setCustomerCharges((format.format(customerCharges)));
        rateCard.setFinalTransAmt(format.format(finalAmount));
        logger.info("finalAmount=" + finalAmount);

        return rateCard;
    }

    private boolean saveCommissionCharges() {
        FINO_DMT_Dao dmtDao = new FINO_DMT_Dao();
        try {
            boolean rslt = dmtDao.saveCommissionCharges(subk_Comm, sp_Comm, agent_CommAmt, transID);
            if (!rslt) {
                status = "S5";
                reason = dmtDao.getReason();
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            dmtDao.closeDBConnections();
        }
    }

    private boolean updateBcofloatToAddAgentsCommission() {
        logger.info("BCO FLOAT UPDATE TO ADD AGENT'S COMMISSION");
        floatFlag = Constants.INC_FLOAT_FLAG;
        try {
            TransactionDao transDao = new TransactionDao();
            boolean rslt = transDao.updateBcoFloat(bcoId, floatFlag, Float.valueOf(agent_CommAmt), "NO", transID, remarks, "", "", "", "");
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

}
