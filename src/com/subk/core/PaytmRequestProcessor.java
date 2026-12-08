/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.PaytmDao;
import com.subk.form.PaytmForm;
import com.subk.json.PaytmParser;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.HttpsConnection;
import com.subk.util.PaytmResponse;
import com.subk.util.PaytmServerRequest;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class PaytmRequestProcessor {

    static String bankName = null;
    static String mid = null;
    static String key = null;
    static String mbid = null;
    static boolean isLoaded = false;
    String url = null;
    private Logger logger = Logger.getLogger(PaytmRequestProcessor.class);
    ResourceBundle rb = null;

    public PaytmRequestProcessor() {
        if (!isLoaded) {
            init();
        }
    }

    private boolean init() {
        try {
            rb = ResourceBundleObject.getInstance();
            bankName = rb.getString("Paytm_Bank_Name");
            mid = rb.getString("Paytm_MID");
            key = rb.getString("Paytm_KEY");
            mbid = rb.getString("Paytm_MBID");
//        url = rb.getString("Paytm_URL");
        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
//            e.printStackTrace();
        }
        return true;
    }

    public String processTxnRequest(PaytmForm payForm) throws Exception {

        String finalResp = "";
        String bcoMobile = payForm.getBcoMobile();
//        String bcoPin = payForm.getBcoPin();
        String serviceType = payForm.getServiceType();
        int transAmt = payForm.getTransAmount().intValue();
        String cusMobile = payForm.getCusMobileNo();


        url = rb.getString("Paytm_TXN_Auth_URL");

        if (bankName == null || mid == null || key == null || mbid == null || url == null) {
            payForm.setStatus("S5");
            payForm.setReason("Paytm data not configured");
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }

        payForm.setBankName(bankName);
        payForm.setMid(mid);
        payForm.setMerchantKey(key);
        payForm.setMbId(mbid);

        PaytmDao pDao = new PaytmDao();
        int bcoId = pDao.getBcoId(bcoMobile);
        long transId = pDao.insertTxnDetails(bcoId, transAmt, serviceType, cusMobile, "Inprogress", null);
        if (transId == 0) {
            payForm.setStatus("S5");
            payForm.setReason(pDao.getReason());
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }
        payForm.setTransId(transId);
        String orderId = "NEFT" + transId;
        logger.info("Order Id:" + orderId);
        payForm.setOrderId(orderId);

        SimpleDateFormat sdf = new SimpleDateFormat("MMddHHmm");

        String requestType = "Add_Money_S2S";
        String paymentMode = "CASH_PT";
        String posId = sdf.format(new Date());
        String website = "paytm";
        String refId = sdf.format(new Date());


        payForm.setRequestType(requestType);
        payForm.setPaymentMode(paymentMode);
        payForm.setPosId(posId);
        payForm.setWebsite(website);
        payForm.setRefId(refId);


        pDao.saveRequestDetails(payForm);


        String serverRequest = new PaytmServerRequest().formTxnRequest(payForm);
        if (serverRequest == null) {
            payForm.setStatus("S5");
            payForm.setReason("Unable to form server request");
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }

        try {
            String response = new HttpsConnection().sendHttpsPost(url, serverRequest);

//            String response = "{\"BANK_NAME\":\"WALLETTOPUP\",\"Detail\":{\"TXN_ID\":\"447865\",\"ORDER_ID\":\"NEFT11231227\",\"TXN_AMOUNT\":\"100.00\",\"TXN_CURRENCY\":\"INR\",\"MOBILE_NO\":\"9642447929\",\"EMAIL_ID\":\"yrkrama@gmail.com\",\"TXN_STATUS\":\"TXN_SUCCESS\",\"REFUND_AMOUNT\":\"0.00\",\"RESPONSE_CODE\":\"01\",\"RESPONSE_MSG\":\"Txn Successful.\",\"CHECKSUMHASH\":\"AIB2Lm6517uZcBbeedjwbrJ4ldy6wrOpUk0Lfsqs0OiDDOUgDu/7/XbyDEBTeFd0sk043HacedXvdMvgY8LCQ6U6Ju21Gjd6aLkgHjEhVPU=\"}}";


            logger.info("Response:" + response);

            if (response == null || response.equalsIgnoreCase("")) {
                payForm.setStatus("S5");
                payForm.setReason("Server connection error");

                finalResp = PaytmResponse.formResponse(payForm);
                return finalResp;
            }

            payForm = new PaytmParser(response).parseTxnResponse();
            if (payForm.getResponseCode() != null && (payForm.getResponseCode().equalsIgnoreCase("00") || payForm.getResponseCode().equalsIgnoreCase("01"))) {
                payForm.setStatus("00");
                payForm.setReason("Success");
                payForm.setTransDatetime(DateTimeUtil.getDateTime());
                payForm.setBankName("Paytm");
                payForm.setBcoId(pDao.getBcoId(bcoMobile));
            } else {
                payForm.setStatus(payForm.getResponseCode());
                payForm.setReason(payForm.getResponseMessage());
            }
            payForm.setPaytmTransid(transId + "");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            payForm = new PaytmForm();
            payForm.setStatus("S5");
            payForm.setReason("Paytm server connectivity problem");

            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }
        pDao.saveResponseDetails(payForm);
        String respCode = payForm.getResponseCode();
        String bankTxnId = payForm.getBankTxnId();
        if (respCode.equalsIgnoreCase("00") || respCode.equalsIgnoreCase("01")) {

            boolean flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, transAmt, transId, bankTxnId);
            logger.info("Float update Status:" + flag);
            if (!flag) {
                flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, transAmt, transId, bankTxnId);
                logger.info("Float update Status:" + flag);
                if (!flag) {
                    flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, transAmt, transId, bankTxnId);
                    logger.info("Float update Status:" + flag);
                }
            }
            if (!flag) {
                pDao.updateTransactionStatus(transId, "Fail", pDao.getReason());

                payForm.setStatus("S5");
                payForm.setReason(pDao.getReason());
                finalResp = PaytmResponse.formResponse(payForm);
                return finalResp;
            }
            flag = pDao.updateTransactionStatus(transId, "Success", bankTxnId);
            logger.info("Transaction details update Status:" + flag);
            payForm.setStatus("00");
            payForm.setReason("Success");
            payForm.setPaytmTransid(transId + "");
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        } else {
            String respMessage = payForm.getResponseMessage();
            logger.info("Response message:" + respMessage);
            pDao.updateTransactionStatus(transId, "Fail", respMessage);
            payForm.setStatus(respCode);
            payForm.setReason(respMessage);
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }
    }

    public String processWalletVerificationRequest(PaytmForm payForm) throws Exception {

        String finalResp = "";
        url = rb.getString("Paytm_TXN_Auth_URL");

        if (bankName == null || mid == null || key == null || mbid == null || url == null) {
            payForm.setStatus("S5");
            payForm.setReason("Paytm data not configured");
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }

        payForm.setBankName(bankName);
        payForm.setMid(mid);
        payForm.setMerchantKey(key);

        PaytmDao pDao = new PaytmDao();


        String dt = DateTimeUtil.getDateTime();
        Long transId = Long.valueOf(dt.substring(0, 10));

        payForm.setTransId(transId);
        String orderId = "NEFT" + transId;
        logger.info("Order Id:" + orderId);
        payForm.setOrderId(orderId);

        SimpleDateFormat sdf = new SimpleDateFormat("MMddHHmm");

        String requestType = "Add_Money_S2S";
//        String paymentMode = "NEFT";
         String paymentMode = "CASH_PT";
        String posId = sdf.format(new Date());
        String website = "paytm";
        String refId = sdf.format(new Date());


        payForm.setRequestType(requestType);
        payForm.setPaymentMode(paymentMode);
        payForm.setPosId(posId);
        payForm.setWebsite(website);
        payForm.setRefId(refId);

        pDao.saveRequestDetails(payForm);


        String serverRequest = new PaytmServerRequest().formWalletVerificationRequest(payForm);
        logger.info("Final Request:" + serverRequest);
        if (serverRequest == null) {
            payForm.setStatus("S5");
            payForm.setReason("Unable to form server request");
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }


        try {
            String response = new HttpsConnection().sendHttpsPost(url, serverRequest);

            logger.info("Response:" + response);

            if (response == null || response.equalsIgnoreCase("")) {
                payForm.setStatus("S5");
                payForm.setReason("Server connection error");

                finalResp = PaytmResponse.formResponse(payForm);
                return finalResp;
            }
            payForm = new PaytmParser(response).parseWalletVerificationResponse();

            pDao.saveResponseDetails(payForm);

            if (payForm.getResponseCode() != null && (payForm.getResponseCode().equalsIgnoreCase("00") || payForm.getResponseCode().equalsIgnoreCase("01"))) {
                payForm.setStatus("00");
                payForm.setReason("Success");
            } else {
                payForm.setStatus(payForm.getResponseCode());
                payForm.setReason(payForm.getResponseMessage());
            }

            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;


        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            payForm = new PaytmForm();
            payForm.setStatus("S5");
            payForm.setReason("Paytm server connectivity problem");

            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }

    }

    public String processTxnStatusRequest(PaytmForm payForm) throws Exception {

        String finalResp = "";
        url = rb.getString("Paytm_Status_URL");

        if (bankName == null || mid == null || key == null || mbid == null || url == null) {
            payForm.setStatus("S5");
            payForm.setReason("Paytm data not configured");
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }

        payForm.setBankName(bankName);
        payForm.setMid(mid);
        payForm.setMerchantKey(key);

        PaytmDao pDao = new PaytmDao();


        Long transId = payForm.getTransId();
        String orderId = "NEFT" + transId;
        logger.info("Order Id:" + orderId);
        payForm.setOrderId(orderId);

        SimpleDateFormat sdf = new SimpleDateFormat("MMddHHmm");

        String requestType = "Add_Money_S2S";
//        String paymentMode = "NEFT";
         String paymentMode = "CASH_PT";
        String posId = sdf.format(new Date());
        String website = "paytm";
        String refId = sdf.format(new Date());


        payForm.setRequestType(requestType);
        payForm.setPaymentMode(paymentMode);
        payForm.setPosId(posId);
        payForm.setWebsite(website);
        payForm.setRefId(refId);

        pDao.saveRequestDetails(payForm);


        String serverRequest = new PaytmServerRequest().formTxnStatusRequest(payForm);
        logger.info("Final Request:" + serverRequest);
        if (serverRequest == null) {
            payForm.setStatus("S5");
            payForm.setReason("Unable to form server request");
            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }


        try {
            String response = new HttpsConnection().sendHttpsPost(url, serverRequest);

            logger.info("Response:" + response);

            if (response == null || response.equalsIgnoreCase("")) {
                payForm.setStatus("S5");
                payForm.setReason("Server connection error");

                finalResp = PaytmResponse.formResponse(payForm);
                return finalResp;
            }
            payForm = new PaytmParser(response).parseTxnStatusResponse();

            pDao.saveResponseDetails(payForm);

            if (payForm.getResponseCode() != null && (payForm.getResponseCode().equalsIgnoreCase("00") || payForm.getResponseCode().equalsIgnoreCase("01"))) {
                payForm.setStatus("00");
                payForm.setReason("Success");
            } else {
                payForm.setStatus(payForm.getResponseCode());
                payForm.setReason(payForm.getResponseMessage());
            }

            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;


        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            payForm = new PaytmForm();
            payForm.setStatus("S5");
            payForm.setReason("Paytm server connectivity problem");

            finalResp = PaytmResponse.formResponse(payForm);
            return finalResp;
        }

    }
}
