/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.core.Response;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.FINO_DMT_Dao;
import com.subk.dao.TransactionDao;
import com.subk.encryption.Base64CoderForAES;
import com.subk.encryption.Encrypter2;
import com.subk.form.DMTGetCustomerChargesRequest;
import com.subk.form.DMTGetCustomerChargesResponse;
import com.subk.form.FINOAddBeneFiciaryRequest;
import com.subk.form.FINODMTResponse;
import com.subk.form.FINODeleteBeneficiaryRequest;
import com.subk.form.FINOEncryptedRequest;
import com.subk.form.FINOFetchBeneficiaryRequest;
import com.subk.form.FINOFundTransferRequest;
import com.subk.form.FINOFundTransferResponse;
import com.subk.form.FINOFundTransferTxnStatusRequest;
import com.subk.json.FINOAddBeneficiaryAPIRequest;
import com.subk.json.FINODMTPreviousTransactionsRequest;
import com.subk.json.FINODeleteBeneficiaryAPIRequest;
import com.subk.json.FINOFetchBeneficiaryAPIRequest;
import com.subk.json.FINOFundTransferAPIResponse;
import com.subk.json.FINOFundTransferTxnStatusAPIRequest;
import com.subk.json.FINORefundResponse;
import com.subk.json.GenerateIFSCCodesRequest;
import com.subk.json.GenerateIFSCCodesResponse;
import com.subk.util.Constants;
import com.subk.util.FINO_DMT_Processor;
import com.subk.validator.FINODMTValidator;
import com.subk.validator.IIMPS_Validator;
import com.subk.validator.TransactionValidator;
import com.uniphore.common.UrlHit;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author suresh
 */
public class FINO_FundTransfer_Action extends DispatchAction {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";

    private Logger logger = Logger.getLogger(FINO_FundTransfer_Action.class);

    FINO_DMT_Dao dmtDao = new FINO_DMT_Dao();

    public ActionForward doNEFTTransaction(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action neftTransaction  **********  ");
        PrintWriter out = null;
        FINOFundTransferRequest fINOFundTransferRequest = new FINOFundTransferRequest();
        FINOFundTransferResponse fINOFundTransferResponse = new FINOFundTransferResponse();
        Response finoresponse = new Response();
        String floatChecking = "";
        String transType = "NEFT";
        FINOFundTransferAPIResponse apiResponse;
        out = response.getWriter();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            InputStream is = request.getInputStream();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            Gson gson = new Gson();
            fINOFundTransferRequest = gson.fromJson(requestJson, FINOFundTransferRequest.class);
            logger.info("Request::" + fINOFundTransferRequest.toString());
        }
        String bcoID = String.valueOf(dmtDao.getBcoId(fINOFundTransferRequest.getBcoMobileNo()));
        logger.info("BCO_ID::" + bcoID);
        if (fINOFundTransferRequest.getServiceType() == null || fINOFundTransferRequest.getServiceType().equalsIgnoreCase("")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Service Type Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (fINOFundTransferRequest.getServiceType().equalsIgnoreCase(Constants.FINODMT_FUNDTRANSFER_TRANSACTION)) {
            logger.info("FINO FUND TRANSFER - NEFT TRANSACTION");
            FINODMTValidator validator = new FINODMTValidator(fINOFundTransferRequest, transType) {
            };
            if (!validator.isValid()) {
                logger.info("Reason::" + validator.getReason());
                finoresponse.setStatus("S5");
                finoresponse.setReason(validator.getReason());
                String finalResp = new Gson().toJson(finoresponse);
                out.print(finalResp);
                return mapping.findForward("");
            }
            floatChecking = validator.getFloatChecking();
        } else {
            logger.info("Invalid service type");
            finoresponse.setStatus("S5");
            finoresponse.setReason("Invalid Service Type");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        FINO_DMT_Processor transProcessor = new FINO_DMT_Processor(fINOFundTransferRequest, transType, floatChecking);
        String apiResp = transProcessor.response;
        apiResponse = new Gson().fromJson(apiResp, FINOFundTransferAPIResponse.class);
        logger.info("APIRESPONSE::" + apiResponse.toString());
        FINODMTResponse dMTResponse = new FINODMTResponse();
        dMTResponse.setTxnId(transProcessor.transID);
        dMTResponse.setAmountRequested(apiResponse.getAmountRequested());
        dMTResponse.setChargesDeducted(apiResponse.getChargesDeducted());
        dMTResponse.setTotalAmount(apiResponse.getTotalAmount());
        dMTResponse.setBeneName(apiResponse.getBeneName());
        dMTResponse.setRfu1(apiResponse.getRfu1());
        dMTResponse.setRfu2(apiResponse.getRfu2());
        dMTResponse.setRfu3(apiResponse.getRfu3());
        dMTResponse.setTransactionDatetime(apiResponse.getTransactionDatetime());
        dMTResponse.setTxnStatus(apiResponse.getTxnStatus());
        dMTResponse.setTxnDescription(apiResponse.getTxnDescription());
        fINOFundTransferResponse.setStatus(apiResponse.getStatus());
        fINOFundTransferResponse.setReason(apiResponse.getReason());
        fINOFundTransferResponse.setBcoMobileNo(fINOFundTransferRequest.getBcoMobileNo());
        fINOFundTransferResponse.setFINODMTResponse(dMTResponse);
        String finalResp = new Gson().toJson(fINOFundTransferResponse);
        out.print(finalResp);
        return mapping.findForward("");
    }

    public ActionForward doIMPSTransaction(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action impsTransaction  **********  ");
        PrintWriter out = null;
        FINOFundTransferRequest fINOFundTransferRequest = new FINOFundTransferRequest();
        FINOFundTransferResponse fINOFundTransferResponse = new FINOFundTransferResponse();
        Response finoresponse = new Response();
        String transType = "IMPS";
        String floatChecking = "";
        FINOFundTransferAPIResponse apiResponse;
        out = response.getWriter();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            InputStream is = request.getInputStream();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            Gson gson = new Gson();
            fINOFundTransferRequest = gson.fromJson(requestJson, FINOFundTransferRequest.class);
            logger.info("Request::" + fINOFundTransferRequest.toString());
        }
        String bcoID = String.valueOf(dmtDao.getBcoId(fINOFundTransferRequest.getBcoMobileNo()));
        if (fINOFundTransferRequest.getServiceType() == null || fINOFundTransferRequest.getServiceType().equalsIgnoreCase("")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Service Type Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (fINOFundTransferRequest.getServiceType().equalsIgnoreCase(Constants.FINODMT_FUNDTRANSFER_TRANSACTION)) {
            logger.info("FINO FUND TRANSFER - IMPS TRANSACTION");
            FINODMTValidator validator = new FINODMTValidator(fINOFundTransferRequest, transType) {
            };
            if (!validator.isValid()) {
                logger.info("Reason::" + validator.getReason());
                finoresponse.setStatus("S5");
                finoresponse.setReason(validator.getReason());
                String finalResp = new Gson().toJson(finoresponse);
                out.print(finalResp);
                return mapping.findForward("");
            }
            floatChecking = validator.getFloatChecking();
        } else {
            logger.info("Invalid service type");
            finoresponse.setStatus("S5");
            finoresponse.setReason("Invalid Service Type");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        FINO_DMT_Processor transProcessor = new FINO_DMT_Processor(fINOFundTransferRequest, transType, floatChecking);
        String apiResp = transProcessor.response;
        apiResponse = new Gson().fromJson(apiResp, FINOFundTransferAPIResponse.class);
        logger.info("APIRESPONSE::" + apiResponse.toString());
        if (apiResponse == null) {
            logger.info("No Response from Switch");
            finoresponse.setStatus("S5");
            finoresponse.setReason("Mapping server Error");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        FINODMTResponse dMTResponse = new FINODMTResponse();
        dMTResponse.setTxnId(transProcessor.transID);
        dMTResponse.setAmountRequested(apiResponse.getAmountRequested());
        dMTResponse.setChargesDeducted(apiResponse.getChargesDeducted());
        dMTResponse.setTotalAmount(apiResponse.getTotalAmount());
        dMTResponse.setBeneName(apiResponse.getBeneName());
        dMTResponse.setRfu1(apiResponse.getRfu1());
        dMTResponse.setRfu2(apiResponse.getRfu2());
        dMTResponse.setRfu3(apiResponse.getRfu3());
        dMTResponse.setTransactionDatetime(apiResponse.getTransactionDatetime());
        dMTResponse.setTxnStatus(apiResponse.getTxnStatus());
        dMTResponse.setTxnDescription(apiResponse.getTxnDescription());
        fINOFundTransferResponse.setStatus(apiResponse.getStatus());
        fINOFundTransferResponse.setReason(apiResponse.getReason());
        fINOFundTransferResponse.setBcoMobileNo(fINOFundTransferRequest.getBcoMobileNo());
        fINOFundTransferResponse.setFINODMTResponse(dMTResponse);
        String finalResp = new Gson().toJson(fINOFundTransferResponse);
        out.print(finalResp);
        return mapping.findForward("");
    }

    public ActionForward doDMTTxnStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action dmtTxnStatus  **********  ");
        FINOFundTransferResponse fINOFundTransferResponse = new FINOFundTransferResponse();
        String status = "";
        String reason = "";
        String bcoMobile = "";
        String bcoPin = "";
        String txnId = "";
        String serviceType = "";
        String clientUniqueId = "";
        Response finoresponse = new Response();
        FINOFundTransferAPIResponse apiResponse;
        InputStream is = null;
        FINOFundTransferTxnStatusRequest txnStatusRequest = new FINOFundTransferTxnStatusRequest();
        String result = "";
        ResourceBundle rb;
        String serverUrl = "";
        PrintWriter out = null;
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_DMT");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINODMTTransactionStatus";
        String responseJsonString = "";
        Map<String, String> map;
        TransactionValidator transactionValidator = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            Gson gson = new Gson();
            txnStatusRequest = gson.fromJson(requestJson, FINOFundTransferTxnStatusRequest.class);
            logger.info("Request::" + txnStatusRequest.toString());
        }
        bcoMobile = txnStatusRequest.getBcoMobileNo();
        bcoPin = txnStatusRequest.getBcoPin();
        txnId = txnStatusRequest.getTxnId();
        serviceType = txnStatusRequest.getServiceType();
        if (bcoMobile == null || bcoMobile.equalsIgnoreCase("")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Bco MobileNo. Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (bcoPin == null || bcoPin.equalsIgnoreCase("")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Bco PIN Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (txnId == null || txnId.equalsIgnoreCase("")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Transaction ID Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (serviceType == null || serviceType.equalsIgnoreCase("")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Service Type Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (!(serviceType.equalsIgnoreCase(Constants.FINODMT_TRANSACTION_ENQUIRY))) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Invalid Service Type");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

        transactionValidator = new TransactionValidator();
        if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
            finoresponse.setStatus("S5");
            finoresponse.setReason(transactionValidator.getReason());
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        clientUniqueId = txnId;
        logger.info("clientUniqueId:" + clientUniqueId);
        FINOFundTransferTxnStatusAPIRequest finoTxnStatusAPIRequest = new FINOFundTransferTxnStatusAPIRequest();
        finoTxnStatusAPIRequest.setClientUniqueId(clientUniqueId);
        String jsonRequest = new Gson().toJson(finoTxnStatusAPIRequest);
        logger.info("FINO Fund Transfer Txn Status TP REQUEST:" + jsonRequest);
        try {

            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();
            ins = urlHit.hitHttpJSONData(serverUrl, jsonRequest);
            StringBuilder stringBuilder = new StringBuilder();

            if (ins.available() > 0) {
                try {

                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        stringBuilder.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("stringBuilder : " + stringBuilder);
                responseJsonString = stringBuilder.toString();
                System.out.println("response : " + responseJsonString);
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
        }
        Gson g = new Gson();
        apiResponse = new Gson().fromJson(responseJsonString, FINOFundTransferAPIResponse.class);
        logger.info("APIRESPONSE::" + apiResponse.toString());
        if (apiResponse == null) {
            logger.info("No Response from Switch");
            finoresponse.setStatus("S5");
            finoresponse.setReason("Mapping server Error");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        if (apiResponse.getStatus().equalsIgnoreCase("00")) {
            fINOFundTransferResponse.setReason("Success");
        }
        FINODMTResponse dMTResponse = new FINODMTResponse();
        dMTResponse.setTxnId(Long.parseLong(txnId));
        dMTResponse.setAmountRequested(apiResponse.getAmountRequested());
        dMTResponse.setChargesDeducted(apiResponse.getChargesDeducted());
        dMTResponse.setTotalAmount(apiResponse.getTotalAmount());
        dMTResponse.setBeneName(apiResponse.getBeneName());
        dMTResponse.setRfu1(apiResponse.getRfu1());
        dMTResponse.setRfu2(apiResponse.getRfu2());
        dMTResponse.setRfu3(apiResponse.getRfu3());
        dMTResponse.setTransactionDatetime(apiResponse.getTransactionDatetime());
        dMTResponse.setTxnStatus(apiResponse.getTxnStatus());
        dMTResponse.setTxnDescription(apiResponse.getTxnDescription());
        fINOFundTransferResponse.setStatus(apiResponse.getStatus());
        fINOFundTransferResponse.setReason(apiResponse.getReason());
        fINOFundTransferResponse.setBcoMobileNo(txnStatusRequest.getBcoMobileNo());
        fINOFundTransferResponse.setFINODMTResponse(dMTResponse);
        String finalJsonResp = new Gson().toJson(fINOFundTransferResponse);
        out.print(finalJsonResp);
        return mapping.findForward("");
    }

    public ActionForward addBeneficiary(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action addBeneficiary  **********  ");
        FINOAddBeneFiciaryRequest addBeneFiciaryRequest = new FINOAddBeneFiciaryRequest();
        FINOEncryptedRequest encryptedRequest = new FINOEncryptedRequest();
        Response apiResponse = new Response();
        PrintWriter out = null;
        String customerMobileNo = "";
        String status = "";
        String reason = "";
        String beneName = "";
        String beneAccNo = "";
        String beneIFSC = "";
        String isAccountVerified = "";
        String bank = "";
        ResourceBundle rb;
        String serverUrl = "";
        String responseJsonString = "";
        InputStream is = null;
        String bcoMobile = "";
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_Bene");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINOAddBeneficiary";
        logger.info("Server URL::" + serverUrl);
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            encryptedRequest = gson.fromJson(requestJson, FINOEncryptedRequest.class);
            if (encryptedRequest.getBcoMobile() != null) {
                bcoMobile = Base64CoderForAES.decodeString(encryptedRequest.getBcoMobile().toString());
                logger.info("bcoMobile:" + bcoMobile);
            }
            if (encryptedRequest.getData() != null) {
                data = Base64CoderForAES.decode(encryptedRequest.getData().trim());
            }
            //AEPS Decryption Related code to be here

            BCOProfileDao bDao = new BCOProfileDao();
            BCOLoginForm loginForm = bDao.getBcoProfile(bcoMobile);
            //String requestInput=RSA_Algorithm.decrypt(data, loginForm.getRsaPrivateKey().getBytes());
            logger.info("ENC KEY: =" + loginForm.getEncryptedKey());
            Encrypter2 encrypter2 = new Encrypter2();
//            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode("JTKW6QzqRIPiF4Zq2qSbI1UJ/2Q7p/tmxsizS5tA/QE="), data);
            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
            InputStream inputStream = new ByteArrayInputStream(requestInput);
            BufferedReader br1 = null;
            StringBuilder sb1 = new StringBuilder();
            String line1;
            try {
                out = response.getWriter();
                br1 = new BufferedReader(new InputStreamReader(inputStream));
                while ((line1 = br1.readLine()) != null) {
                    sb1.append(line1);
                }
                System.out.println("Line : " + line1);
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("sb1 : " + sb1);

            String finalrequestJson = sb1.toString();
            System.out.println("response : " + finalrequestJson);
            if (finalrequestJson != null) {
                addBeneFiciaryRequest = gson.fromJson(finalrequestJson, FINOAddBeneFiciaryRequest.class);
                logger.info("Request::" + addBeneFiciaryRequest.toString());
            }
        }

        customerMobileNo = addBeneFiciaryRequest.getCustomerMobileNo();
        logger.info("Cust Mobile No::" + customerMobileNo);
        beneName = addBeneFiciaryRequest.getBeneName();
        logger.info("Bene Name::" + beneName);
        beneAccNo = addBeneFiciaryRequest.getBeneAccNo();
        logger.info("BeneAccNo::" + beneAccNo);
        beneIFSC = addBeneFiciaryRequest.getBeneIFSC();
        logger.info("Bene IFSC::" + beneIFSC);
        isAccountVerified = addBeneFiciaryRequest.getIsAccountVerified();
        logger.info("IS Account Verified::" + isAccountVerified);
        bank = addBeneFiciaryRequest.getBank();
        logger.info("Bank::" + bank);
        if (customerMobileNo == null || customerMobileNo.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Customer MobileNo. Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (beneName == null || beneName.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Beneficiary Name Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (beneAccNo == null || beneAccNo.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Beneficiary Account No Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (beneIFSC == null || beneIFSC.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Beneficiary IFSC Code Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (isAccountVerified == null || isAccountVerified.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Is Account Verified Tag Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (bank == null || bank.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Bank Name Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        FINOAddBeneficiaryAPIRequest apiRequest = new FINOAddBeneficiaryAPIRequest();
        apiRequest.setCustomerMobileNo(Long.parseLong(customerMobileNo));
        apiRequest.setBeneName(beneName);
        apiRequest.setBeneAccNo(beneAccNo);
        apiRequest.setBeneIFSC(beneIFSC);
        apiRequest.setIsAccountVerified(isAccountVerified);
        apiRequest.setBank(bank);
        String jsonRequest = new Gson().toJson(apiRequest);
        logger.info("FINO Add Beneficiary Json Request is::" + jsonRequest);
        try {

            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();
            ins = urlHit.hitHttpJSONData(serverUrl, jsonRequest);
            StringBuilder stringBuilder = new StringBuilder();

            if (ins.available() > 0) {
                try {

                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        stringBuilder.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("stringBuilder : " + stringBuilder);
                responseJsonString = stringBuilder.toString();
                System.out.println("response : " + responseJsonString);
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            apiResponse.setStatus("S5");
            apiResponse.setReason(e.getMessage());
        }
        logger.info("Response::" + responseJsonString);
        out.print(responseJsonString);
        return mapping.findForward("");

    }

    public ActionForward fetchBeneficiary(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action fetchBeneficiary  **********  ");
        FINOFetchBeneficiaryRequest fINOFetchBeneficiaryRequest = new FINOFetchBeneficiaryRequest();
        FINOEncryptedRequest encryptedRequest = new FINOEncryptedRequest();
        Response apiResponse = new Response();
        PrintWriter out = null;
        String customerMobileNo = "";
        ResourceBundle rb;
        String serverUrl = "";
        String responseJsonString = "";
        String bcoMobile = "";
        InputStream is = null;
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_Bene");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINOFetchBeneficiary";
        logger.info("Server URL::" + serverUrl);
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            encryptedRequest = gson.fromJson(requestJson, FINOEncryptedRequest.class);
            if (encryptedRequest.getBcoMobile() != null) {
                bcoMobile = Base64CoderForAES.decodeString(encryptedRequest.getBcoMobile().toString());
            }
            if (encryptedRequest.getData() != null) {
                data = Base64CoderForAES.decode(encryptedRequest.getData().toString());
            }
            //AEPS Decryption Related code to be here

            BCOProfileDao bDao = new BCOProfileDao();
            BCOLoginForm loginForm = bDao.getBcoProfile(bcoMobile);
            //String requestInput=RSA_Algorithm.decrypt(data, loginForm.getRsaPrivateKey().getBytes());
            Encrypter2 encrypter2 = new Encrypter2();
//            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode("JTKW6QzqRIPiF4Zq2qSbI1UJ/2Q7p/tmxsizS5tA/QE="), data);
            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
            InputStream inputStream = new ByteArrayInputStream(requestInput);
            BufferedReader br1 = null;
            StringBuilder sb1 = new StringBuilder();
            String line1;
            try {
                out = response.getWriter();
                br1 = new BufferedReader(new InputStreamReader(inputStream));
                while ((line1 = br1.readLine()) != null) {
                    sb1.append(line1);
                }
                System.out.println("Line : " + line1);
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("sb1 : " + sb1);

            String finalrequestJson = sb1.toString();
            System.out.println("response : " + finalrequestJson);
            if (finalrequestJson != null) {

                fINOFetchBeneficiaryRequest = gson.fromJson(finalrequestJson, FINOFetchBeneficiaryRequest.class);
                logger.info("Request::" + fINOFetchBeneficiaryRequest.toString());
            }
        }
        customerMobileNo = fINOFetchBeneficiaryRequest.getCustMobile();
        logger.info("Cust Mobile No::" + customerMobileNo);
        if (customerMobileNo == null || customerMobileNo.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Customer MobileNo. Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        FINOFetchBeneficiaryAPIRequest apiRequest = new FINOFetchBeneficiaryAPIRequest();
        apiRequest.setCustMobile(Long.parseLong(customerMobileNo));
        String jsonRequest = new Gson().toJson(apiRequest);
        logger.info("FINO Add Beneficiary Json Request is::" + jsonRequest);
        try {

            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();
            ins = urlHit.hitHttpJSONData(serverUrl, jsonRequest);
            StringBuilder stringBuilder = new StringBuilder();

            if (ins.available() > 0) {
                try {

                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        stringBuilder.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("stringBuilder : " + stringBuilder);
                responseJsonString = stringBuilder.toString();
                System.out.println("response : " + responseJsonString);
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            apiResponse.setStatus("S5");
            apiResponse.setReason(e.getMessage());
        }
        logger.info("Response::" + responseJsonString);
        out.print(responseJsonString);
        return mapping.findForward("");
    }

    public ActionForward deleteBeneficiary(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action deleteBeneficiary  **********  ");
        FINODeleteBeneficiaryRequest deleteBeneficiaryRequest = new FINODeleteBeneficiaryRequest();
        FINOEncryptedRequest encryptedRequest = new FINOEncryptedRequest();
        Response apiResponse = new Response();
        PrintWriter out = null;
        String beneId = "";
        String responseJsonString = "";
        String bcoMobile = "";
        ResourceBundle rb;
        String serverUrl = "";
        InputStream is = null;
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_Bene");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINODeleteBeneficiary";
        logger.info("Server URL::" + serverUrl);
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            encryptedRequest = gson.fromJson(requestJson, FINOEncryptedRequest.class);
            if (encryptedRequest.getBcoMobile() != null) {
                bcoMobile = Base64CoderForAES.decodeString(encryptedRequest.getBcoMobile().toString());
            }
            logger.info("bcoMobile:" + bcoMobile);
            if (encryptedRequest.getData() != null) {
                data = Base64CoderForAES.decode(encryptedRequest.getData().toString());
            }
            logger.info("Data:" + data);
            //AEPS Decryption Related code to be here

            BCOProfileDao bDao = new BCOProfileDao();
            BCOLoginForm loginForm = bDao.getBcoProfile(bcoMobile);
            //String requestInput=RSA_Algorithm.decrypt(data, loginForm.getRsaPrivateKey().getBytes());
            Encrypter2 encrypter2 = new Encrypter2();
            logger.info("ENC KEY: =" + loginForm.getEncryptedKey());
//            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode("JTKW6QzqRIPiF4Zq2qSbI1UJ/2Q7p/tmxsizS5tA/QE="), data);
            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
            InputStream inputStream = new ByteArrayInputStream(requestInput);
            BufferedReader br1 = null;
            StringBuilder sb1 = new StringBuilder();
            String line1;
            try {
                out = response.getWriter();
                br1 = new BufferedReader(new InputStreamReader(inputStream));
                while ((line1 = br1.readLine()) != null) {
                    sb1.append(line1);
                }
                System.out.println("Line : " + line1);
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("sb1 : " + sb1);

            String finalrequestJson = sb1.toString();
            System.out.println("response : " + finalrequestJson);
            if (finalrequestJson != null) {
                deleteBeneficiaryRequest = gson.fromJson(finalrequestJson, FINODeleteBeneficiaryRequest.class);
                logger.info("Request::" + deleteBeneficiaryRequest.toString());
            }
        }
        beneId = deleteBeneficiaryRequest.getBeneId();
        logger.info("Beneficiary ID::" + beneId);
        if (beneId == null || beneId.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Beneficiary ID Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        FINODeleteBeneficiaryAPIRequest apiRequest = new FINODeleteBeneficiaryAPIRequest();
        apiRequest.setBeneId(Long.parseLong(beneId));
        String jsonRequest = new Gson().toJson(apiRequest);
        logger.info("FINO Add Beneficiary Json Request is::" + jsonRequest);
        try {

            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();
            ins = urlHit.hitHttpJSONData(serverUrl, jsonRequest);
            StringBuilder stringBuilder = new StringBuilder();

            if (ins.available() > 0) {
                try {

                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        stringBuilder.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("stringBuilder : " + stringBuilder);
                responseJsonString = stringBuilder.toString();
                System.out.println("response : " + responseJsonString);
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            apiResponse.setStatus("S5");
            apiResponse.setReason(e.getMessage());
        }
        logger.info("Response::" + responseJsonString);
        out.print(responseJsonString);
        return mapping.findForward("");
    }

    public ActionForward accountVerification(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        logger.info(" ********** FINO_FundTransfer_Action accountVerification  **********  ");
        FINOFundTransferRequest fundTransferRequest = new FINOFundTransferRequest();
        FINOEncryptedRequest encryptedRequest = new FINOEncryptedRequest();
        PrintWriter out = null;
        String customerMobileNo = "";
        ResourceBundle rb;
        String serverUrl = "";
        String responseJsonString = "";
        String bcoMobile = "";
        InputStream is = null;
        String transType = "AccVerification";
        String floatChecking = "";
        float transAmt;
        Response response1 = new Response();
        FINOFundTransferAPIResponse apiResponse;
        Response finoresponse = new Response();
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            encryptedRequest = gson.fromJson(requestJson, FINOEncryptedRequest.class);
            if (encryptedRequest.getBcoMobile() != null) {
                bcoMobile = Base64CoderForAES.decodeString(encryptedRequest.getBcoMobile().toString());
            }
            if (encryptedRequest.getData() != null) {
                data = Base64CoderForAES.decode(encryptedRequest.getData().toString());
            }
            //AEPS Decryption Related code to be here

            BCOProfileDao bDao = new BCOProfileDao();
            BCOLoginForm loginForm = bDao.getBcoProfile(bcoMobile);
            //String requestInput=RSA_Algorithm.decrypt(data, loginForm.getRsaPrivateKey().getBytes());
            Encrypter2 encrypter2 = new Encrypter2();
//            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode("JTKW6QzqRIPiF4Zq2qSbI1UJ/2Q7p/tmxsizS5tA/QE="), data);
            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
            InputStream inputStream = new ByteArrayInputStream(requestInput);
            BufferedReader br1 = null;
            StringBuilder sb1 = new StringBuilder();
            String line1;
            try {
                out = response.getWriter();
                br1 = new BufferedReader(new InputStreamReader(inputStream));
                while ((line1 = br1.readLine()) != null) {
                    sb1.append(line1);
                }
                System.out.println("Line : " + line1);
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("sb1 : " + sb1);

            String finalrequestJson = sb1.toString();
            System.out.println("response : " + finalrequestJson);
            if (finalrequestJson != null) {

                fundTransferRequest = gson.fromJson(finalrequestJson, FINOFundTransferRequest.class);
                logger.info("Request::" + fundTransferRequest.toString());
            }
        }
        String bcoID = String.valueOf(dmtDao.getBcoId(fundTransferRequest.getBcoMobileNo()));
        transAmt = Float.parseFloat(fundTransferRequest.getAmount());
        if (fundTransferRequest.getServiceType() == null || fundTransferRequest.getServiceType().equalsIgnoreCase("")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Service Type Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (transAmt != 3) {
            logger.info("InValid Transaction Amount for Account Verification");
            finoresponse.setStatus("S5");
            finoresponse.setReason("InValid Transaction Amount - For Account Verification Amount Should always be Rs3");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (fundTransferRequest.getServiceType().equalsIgnoreCase(Constants.FINODMT_FUNDTRANSFER_TRANSACTION)) {
            logger.info("FINO FUND TRANSFER - AccVerification IMPS TRANSACTION");
            FINODMTValidator validator = new FINODMTValidator(fundTransferRequest, transType) {
            };
            if (!validator.isValid()) {
                logger.info("Reason::" + validator.getReason());
                finoresponse.setStatus("S5");
                finoresponse.setReason(validator.getReason());
                String finalResp = new Gson().toJson(finoresponse);
                out.print(finalResp);
                return mapping.findForward("");
            }
            floatChecking = validator.getFloatChecking();
        } else {
            logger.info("Invalid service type");
            finoresponse.setStatus("S5");
            finoresponse.setReason("Invalid Service Type");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        FINO_DMT_Processor transProcessor = new FINO_DMT_Processor(fundTransferRequest, transType, floatChecking);
        String apiResp = transProcessor.response;
        apiResponse = new Gson().fromJson(apiResp, FINOFundTransferAPIResponse.class);
        logger.info("APIRESPONSE::" + apiResponse.toString());
        if (apiResponse == null) {
            logger.info("No Response from Switch");
            finoresponse.setStatus("S5");
            finoresponse.setReason("Mapping server Error");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        finoresponse.setStatus(apiResponse.getStatus());
        finoresponse.setReason(apiResponse.getReason());
        String finalResp = new Gson().toJson(finoresponse);
        out.print(finalResp);
        return mapping.findForward("");
    }

    public ActionForward getCustomerCharges(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        logger.info(" ********** FINO_FundTransfer_Action getCustomerCharges  **********  ");
        DMTGetCustomerChargesRequest chargesRequest = new DMTGetCustomerChargesRequest();
        FINOEncryptedRequest encryptedRequest = new FINOEncryptedRequest();
        PrintWriter out = null;
        String customerMobileNo = "";
        ResourceBundle rb;
        String serverUrl = "";
        String responseJsonString = "";
        String bcoMobile = "";
        String bcoPin = "";
        String transAmount = "";
        InputStream is = null;
        String transType = "AccVerification";
        Response apiResponse = new Response();
        DMTGetCustomerChargesResponse finoresponse = new DMTGetCustomerChargesResponse();

        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("sb : " + sb);

        String requestJson = sb.toString();
        System.out.println("response : " + requestJson);
        if (requestJson != null) {
            byte[] data = null;
            Gson gson = new Gson();
            encryptedRequest = gson.fromJson(requestJson, FINOEncryptedRequest.class);
            if (encryptedRequest.getBcoMobile() != null) {
                bcoMobile = Base64CoderForAES.decodeString(encryptedRequest.getBcoMobile().toString());
            }
            if (encryptedRequest.getData() != null) {
                data = Base64CoderForAES.decode(encryptedRequest.getData().toString());
            }
            //AEPS Decryption Related code to be here

            BCOProfileDao bDao = new BCOProfileDao();
            BCOLoginForm loginForm = bDao.getBcoProfile(bcoMobile);
            //String requestInput=RSA_Algorithm.decrypt(data, loginForm.getRsaPrivateKey().getBytes());
            Encrypter2 encrypter2 = new Encrypter2();
//            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode("JTKW6QzqRIPiF4Zq2qSbI1UJ/2Q7p/tmxsizS5tA/QE="), data);
            byte[] requestInput = encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
            InputStream inputStream = new ByteArrayInputStream(requestInput);
            BufferedReader br1 = null;
            StringBuilder sb1 = new StringBuilder();
            String line1;
            try {
                out = response.getWriter();
                br1 = new BufferedReader(new InputStreamReader(inputStream));
                while ((line1 = br1.readLine()) != null) {
                    sb1.append(line1);
                }
                System.out.println("Line : " + line1);
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("sb1 : " + sb1);

            String finalrequestJson = sb1.toString();
            System.out.println("response : " + finalrequestJson);
            if (finalrequestJson != null) {

                chargesRequest = gson.fromJson(finalrequestJson, DMTGetCustomerChargesRequest.class);
                logger.info("Request::" + chargesRequest.toString());
            }
        }
        bcoMobile = chargesRequest.getBcoMobile();
        logger.info("Bco MobileNo::" + bcoMobile);
        bcoPin = chargesRequest.getBcoPin();
        logger.info("Bco PIN::" + bcoPin);
        transAmount = chargesRequest.getTransAmount();
        logger.info("Trans Amount::" + transAmount);
        TransactionValidator validator = new TransactionValidator();
        FINODMTValidator validations = new FINODMTValidator() {
        };
        if (bcoMobile == null || bcoMobile.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Bco MobileNo Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (bcoPin == null || bcoPin.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Bco PIN Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (transAmount == null || transAmount.equalsIgnoreCase("")) {
            apiResponse.setStatus("S5");
            apiResponse.setReason("Trans Amount Missing");
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (!validator.isValidBcoProfile(bcoMobile, bcoPin)) {
            logger.info("BCO authentiction failed");
            apiResponse.setStatus("S5");
            apiResponse.setReason(validator.getReason());
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (!validations.validateAmount(transAmount)) {
            apiResponse.setStatus("S5");
            apiResponse.setReason(validations.getReason());
            String finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else {
            finoresponse.setStatus("00");
            finoresponse.setReason("Success");
            finoresponse.setTransAmount(transAmount);
            DecimalFormat format = new DecimalFormat("0.00");
            float transAmt = 0.0f, customerCharges = 0.0f;
            transAmt = Float.parseFloat(transAmount);
            if (transAmt == 1) {
                apiResponse.setStatus("S5");
                apiResponse.setReason("Transaction Amount Should always be Greater than Rs1");
                String finalResp = new Gson().toJson(apiResponse);
                out.print(finalResp);
                return mapping.findForward("");
            } else if (transAmt >= 2 && transAmt <= 1000) {
                customerCharges = 10f;
            } else if (transAmt > 1000) {
                customerCharges = (float) (transAmt * (1.00 / 100));
                customerCharges = (float) Math.ceil(customerCharges);
            }

            float finalAmount = transAmt + customerCharges;
            logger.info("customerCharges=" + customerCharges);
            finoresponse.setCustomerCharges((format.format(customerCharges)));
            finoresponse.setFinalAmount(format.format(finalAmount));
            logger.info("finalAmount=" + finalAmount);

            String jsonResponse = new Gson().toJson(finoresponse);
            logger.info("FINO Get Customer Charges Json Response is::" + jsonResponse);

            out.print(jsonResponse);
            return mapping.findForward("");
        }

    }

    //API to implement Refund Transaction
    public ActionForward doRefundTransaction(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action dmtTxnStatus  **********  ");
        FINOFundTransferResponse fINOFundTransferResponse = new FINOFundTransferResponse();
        String status = "";
        String reason = "";
        String bcoMobile = "";
        String bcoPin = "";
        String txnId = "";
        String serviceType = "";
        String clientUniqueId = "";
        Response finoresponse = new Response();
        FINORefundResponse apiResponse;
        String floatFlag;
        double subk_Comm;
        double sp_Comm;
        float agent_CommAmt;
        InputStream is = null;
        FINOFundTransferTxnStatusRequest txnStatusRequest = new FINOFundTransferTxnStatusRequest();
        String result = "";
        ResourceBundle rb;
        String serverUrl = "";
        PrintWriter out = null;

        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_DMT");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINORefundTransaction";
        String responseJsonString = "";
        Map<String, String> map;
        TransactionValidator transactionValidator = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;

        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println(
                "sb : " + sb);

        String requestJson = sb.toString();

        System.out.println(
                "response : " + requestJson);
        if (requestJson
                != null) {
            Gson gson = new Gson();
            txnStatusRequest = gson.fromJson(requestJson, FINOFundTransferTxnStatusRequest.class);
            logger.info("Request::" + txnStatusRequest.toString());
        }
        bcoMobile = txnStatusRequest.getBcoMobileNo();
        bcoPin = txnStatusRequest.getBcoPin();
        txnId = txnStatusRequest.getTxnId();
        serviceType = txnStatusRequest.getServiceType();
        if (bcoMobile
                == null || bcoMobile.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Bco MobileNo. Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (bcoPin
                == null || bcoPin.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Bco PIN Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (txnId
                == null || txnId.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Transaction ID Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (serviceType
                == null || serviceType.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Service Type Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (!(serviceType.equalsIgnoreCase(Constants.FINODMT_TRANSACTION_ENQUIRY))) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Invalid Service Type");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

        transactionValidator = new TransactionValidator();

        if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
            finoresponse.setStatus("S5");
            finoresponse.setReason(transactionValidator.getReason());
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }
        clientUniqueId = txnId;

        logger.info(
                "clientUniqueId:" + clientUniqueId);
        FINOFundTransferTxnStatusAPIRequest finoTxnStatusAPIRequest = new FINOFundTransferTxnStatusAPIRequest();

        finoTxnStatusAPIRequest.setClientUniqueId(clientUniqueId);
        String jsonRequest = new Gson().toJson(finoTxnStatusAPIRequest);

        logger.info(
                "FINO Fund Transfer Txn Status TP REQUEST:" + jsonRequest);
        try {

            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();
            ins = urlHit.hitHttpJSONData(serverUrl, jsonRequest);
            StringBuilder stringBuilder = new StringBuilder();

            if (ins.available() > 0) {
                try {

                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        stringBuilder.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("stringBuilder : " + stringBuilder);
                responseJsonString = stringBuilder.toString();
                System.out.println("response : " + responseJsonString);
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
        }
        Gson g = new Gson();
        apiResponse = new Gson().fromJson(responseJsonString, FINORefundResponse.class);

        logger.info(
                "APIRESPONSE::" + apiResponse.toString());
        if (apiResponse
                == null) {
            logger.info("No Response from Switch");
            finoresponse.setStatus("S5");
            finoresponse.setReason("Mapping server Error");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

        if (apiResponse.getStatus()
                .equalsIgnoreCase("00")) {

            float finalAmount = Float.parseFloat(apiResponse.getFinalamount());
            float agentCommission = Float.parseFloat(apiResponse.getAgentCommission());
            try {
                floatFlag = Constants.INC_FLOAT_FLAG;
                TransactionDao transDao = new TransactionDao();
                int bcoId = Integer.valueOf(transDao.getBcoId(bcoMobile));
                boolean rslt = transDao.updateBcoFloat(bcoId, floatFlag, Float.valueOf(finalAmount), "NO", Long.parseLong(txnId), "Refund", "", "", "", "");
                if (!rslt) {
                    finoresponse.setStatus("S5");
                    finoresponse.setReason(transDao.getReason());
                    String finalResp = new Gson().toJson(finoresponse);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                finoresponse.setStatus("S5");
                finoresponse.setReason(e.getMessage());
                String finalResp = new Gson().toJson(finoresponse);
                out.print(finalResp);
                return mapping.findForward("");
            }

            try {
                floatFlag = Constants.DEC_FLOAT_FLAG;
                TransactionDao transDao = new TransactionDao();
                int bcoId = Integer.valueOf(transDao.getBcoId(txnStatusRequest.getBcoMobileNo()));
                boolean rslt = transDao.updateBcoFloat(bcoId, floatFlag, Float.valueOf(agentCommission), "NO", Long.parseLong(txnId), "Refund", "", "", "", "");
                if (!rslt) {
                    finoresponse.setStatus("S5");
                    finoresponse.setReason(transDao.getReason());
                    String finalResp = new Gson().toJson(finoresponse);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                finoresponse.setStatus("S5");
                finoresponse.setReason(e.getMessage());
                String finalResp = new Gson().toJson(finoresponse);
                out.print(finalResp);
                return mapping.findForward("");
            }

            finoresponse.setStatus("00");
            finoresponse.setReason("A Refund of Amount:" + apiResponse.getFinalamount() + " has been credited into Agent's Wallet!");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else {
            finoresponse.setStatus(apiResponse.getStatus());
            finoresponse.setReason(apiResponse.getReason());
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

    }

    //API to fetch the previous transactions of the customer based on his mobile no.
    public ActionForward getPreviousTransactions(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action dmtTxnStatus  **********  ");
        FINOFundTransferResponse fINOFundTransferResponse = new FINOFundTransferResponse();
        String status = "";
        String reason = "";
        String bcoMobile = "";
        String bcoPin = "";
        String txnId = "";
        String serviceType = "";
        String clientUniqueId = "";
        Response finoresponse = new Response();
        FINORefundResponse apiResponse;
        String custMobile;
        String type;
        InputStream is = null;
        FINODMTPreviousTransactionsRequest previousRequest = new FINODMTPreviousTransactionsRequest();
        String result = "";
        ResourceBundle rb;
        String serverUrl = "";
        PrintWriter out = null;

        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_DMT");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINOGetCustomersPreviousTransactions/";
        String responseJsonString = "";
        Map<String, String> map;
        TransactionValidator transactionValidator = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;

        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println(
                "sb : " + sb);

        String requestJson = sb.toString();

        System.out.println(
                "response : " + requestJson);
        if (requestJson
                != null) {
            Gson gson = new Gson();
            previousRequest = gson.fromJson(requestJson, FINODMTPreviousTransactionsRequest.class);
            logger.info("Request::" + previousRequest.toString());
        }
        bcoMobile = previousRequest.getBcoMobile();
        bcoPin = previousRequest.getBcoPin();
        custMobile = previousRequest.getCustMobile();
        type = previousRequest.getType();
        if (bcoMobile
                == null || bcoMobile.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Bco MobileNo. Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (bcoPin
                == null || bcoPin.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Bco PIN Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (custMobile
                == null || custMobile.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Customer Mobile Number Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        } else if (type
                == null || type.equalsIgnoreCase(
                        "")) {
            finoresponse.setStatus("S5");
            finoresponse.setReason("Transaction Type Missing");
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

        transactionValidator = new TransactionValidator();

        if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
            finoresponse.setStatus("S5");
            finoresponse.setReason(transactionValidator.getReason());
            String finalResp = new Gson().toJson(finoresponse);
            out.print(finalResp);
            return mapping.findForward("");
        }

        logger.info(
                "FINO Fund Transfer Txn Status TP REQUEST:" + custMobile + ", Type::" + type);
        try {

            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();
            ins = urlHit.hitHttpGETData(serverUrl + custMobile + "/" + type);
            StringBuilder stringBuilder = new StringBuilder();

            if (ins.available() > 0) {
                try {

                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        stringBuilder.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("stringBuilder : " + stringBuilder);
                responseJsonString = stringBuilder.toString();
                System.out.println("response : " + responseJsonString);
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
        }
        out.print(responseJsonString);
        return mapping.findForward("");

    }

    //API to fetch API to fetch Get BankNames With DefaultIFSCCodes.
    public ActionForward getBankNamesWithDefaultIFSCCodes(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action dmtTxnStatus  **********  ");
        FINOFundTransferResponse fINOFundTransferResponse = new FINOFundTransferResponse();
        String status = "";
        String reason = "";
        String bcoMobile = "";
        String bcoPin = "";
        String txnId = "";
        String serviceType = "";
        String clientUniqueId = "";
        Response finoresponse = new Response();
        FINORefundResponse apiResponse;
        String custMobile;
        InputStream is = null;
        FINODMTPreviousTransactionsRequest previousRequest = new FINODMTPreviousTransactionsRequest();
        String result = "";
        ResourceBundle rb;
        String serverUrl = "";
        PrintWriter out = null;
        String finalResponse = "";
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_DMT");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINOGetBankNamesWithDefaultIFSCCodes";
        String responseJsonString = "";
        Map<String, String> map;
        TransactionValidator transactionValidator = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;

        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {

            InputStream ins = null;
            logger.info("serverUrl:" + serverUrl);
            UrlHit urlHit = new UrlHit();
            ins = urlHit.hitHttpGETData(serverUrl);
            StringBuilder stringBuilder = new StringBuilder();

            if (ins.available() > 0) {
                try {

                    br = new BufferedReader(new InputStreamReader(ins));
                    while ((line = br.readLine()) != null) {
                        stringBuilder.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("stringBuilder : " + stringBuilder);
                responseJsonString = stringBuilder.toString();
                System.out.println("response : " + responseJsonString);
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
        }
        System.out.println("response : " + responseJsonString);
        finalResponse = responseJsonString;
        out.print(finalResponse);
        return mapping.findForward("");
    }

    //API to Generate IFSCCodes.
    public ActionForward generateIFSCCodes(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ********** FINO_FundTransfer_Action dmtTxnStatus  **********  ");
        GenerateIFSCCodesResponse generateIFSCCodesResponse = new GenerateIFSCCodesResponse();
        String status = "";
        String reason = "";
        String bcoMobile = "";
        String bcoPin = "";
        String txnId = "";
        String serviceType = "";
        String clientUniqueId = "";
        Response finoresponse = new Response();
        FINORefundResponse apiResponse;
        String custMobile;
        InputStream is = null;
        GenerateIFSCCodesRequest generateIFSCCodesRequest = new GenerateIFSCCodesRequest();
        String result = "";
        ResourceBundle rb;
        String serverUrl = "";
        PrintWriter out = null;
        String finalResponse = "";
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_DMT");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_FundTransfer_Action.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINOGetBankNamesWithDefaultIFSCCodes";
        String responseJsonString = "";
        Map<String, String> map;
        TransactionValidator transactionValidator = null;
        is = request.getInputStream();
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        String line;

        try {
            out = response.getWriter();
            br = new BufferedReader(new InputStreamReader(is));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            System.out.println("Line : " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println(
                "sb : " + sb);

        String requestJson = sb.toString();

        System.out.println(
                "response : " + requestJson);
        if (requestJson
                != null) {
            Gson gson = new Gson();
            generateIFSCCodesRequest = gson.fromJson(requestJson, GenerateIFSCCodesRequest.class);
            logger.info("Request::" + generateIFSCCodesRequest.toString());
        }

        String arr[] = generateIFSCCodesRequest.getBankDefaulstIFSCCode().split("\\|");
        String defaultIFSCCode = arr[0];
        String defaultIFSCStatus = arr[1];
        String defaoultAccountNumber = "";
        String IFSCCode = "";
        logger.info("DefaultIFSCCode::" + defaultIFSCCode + " DefaultIFSCStatus::" + defaultIFSCStatus);

        if (defaultIFSCStatus.equalsIgnoreCase("2")) {
            defaoultAccountNumber = generateIFSCCodesRequest.getBankAccountNumber().substring(0, 4);
            defaultIFSCCode = defaultIFSCCode.substring(0, defaultIFSCCode.length() - 4);
            IFSCCode = defaultIFSCCode + defaoultAccountNumber;
            logger.info("IFSCCode::" + IFSCCode);
        } else if (defaultIFSCStatus.equalsIgnoreCase("6")) {
            defaoultAccountNumber = generateIFSCCodesRequest.getBankAccountNumber().substring(0, 6);
            defaultIFSCCode = defaultIFSCCode.substring(0, defaultIFSCCode.length() - 6);
            IFSCCode = defaultIFSCCode + defaoultAccountNumber;
            logger.info("IFSCCode::" + IFSCCode);
        } else if (defaultIFSCStatus.equalsIgnoreCase("3")) {
            IFSCCode = defaultIFSCCode;
            logger.info("IFSCCode::" + IFSCCode);
        } else {
            IFSCCode = defaultIFSCCode;
            logger.info("IFSCCode::" + IFSCCode);
        }
        generateIFSCCodesResponse.setStatus("00");
        generateIFSCCodesResponse.setReason("Success");
        generateIFSCCodesResponse.setBankIFSCCode(IFSCCode);
        generateIFSCCodesResponse.setBankAccountNumber(generateIFSCCodesRequest.getBankAccountNumber());
        finalResponse = new Gson().toJson(generateIFSCCodesResponse);
        out.print(finalResponse);
        return mapping.findForward("");
    }
}
