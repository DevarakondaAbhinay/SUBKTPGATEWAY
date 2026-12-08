/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.paytm.pg.merchant.CheckSumServiceHelper;
import com.subk.form.PaytmForm;
import java.util.TreeMap;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class PaytmServerRequest {

    private Logger logger = Logger.getLogger(PaytmServerRequest.class);

    public String formTxnRequest(PaytmForm pForm) {
        String orderId = pForm.getOrderId();
        int txnAmount = pForm.getTransAmount().intValue();
        String mobileNo = pForm.getCusMobileNo();
        String requestType = pForm.getRequestType();
        String paymentMode = pForm.getPaymentMode();
        String email = pForm.getEmailId();
        String pincode = pForm.getPincode();
        String posId = pForm.getPosId();
        String website = pForm.getWebsite();
        String refId = pForm.getRefId();
        String otp = pForm.getOtp();
        String mbid = pForm.getMbId();
        String bankName = pForm.getBankName();
        String mid = pForm.getMid();
        String merchantKey = pForm.getMerchantKey();

        String checksum = "";
        CheckSumServiceHelper checkSumServiceHelper = CheckSumServiceHelper.getCheckSumServiceHelper();
        TreeMap<String, String> checksummap = new TreeMap<String, String>();
        checksummap.put("REQUEST_TYPE", requestType);
        checksummap.put("PAYMENTMODE", paymentMode);
        checksummap.put("ORDER_ID", orderId);
        checksummap.put("TXN_AMOUNT", String.valueOf(txnAmount));
        checksummap.put("TXN_CURRENCY", "INR");
        checksummap.put("MOBILE_NO", mobileNo);
        checksummap.put("EMAIL_ID", email);
        checksummap.put("PINCODE", pincode);
        checksummap.put("POS_ID", posId);
        checksummap.put("REFERENCE_ID", refId);
        checksummap.put("MBID", mbid);
        checksummap.put("WEBSITE", website);
        if (otp != null) {
            checksummap.put("OTP", otp);
        }
        checksummap.put("BANK_NAME", bankName);
        checksummap.put("MID", mid);
        checksummap.put("IS_STATUS_QRY", "F");
        try {
            checksum = checkSumServiceHelper.genrateCheckSum(merchantKey, checksummap);

            logger.info("checksum:" + checksum);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());

            return null;
        }
        String request = "";

        if (otp == null) {
            request = "JsonData={\"BANK_NAME\": \"" + bankName + "\",\"MID\": \"" + mid + "\",\"IS_STATUS_QRY\": \"F\",\"Detail\": {\"REQUEST_TYPE\": \"" + requestType + "\",\"PAYMENTMODE\":\""+paymentMode+"\",\"ORDER_ID\":\"" + orderId + "\",\"TXN_AMOUNT\": \"" + txnAmount + "\",\"TXN_CURRENCY\": \"INR\",\"MOBILE_NO\": \"" + mobileNo + "\",\"EMAIL_ID\": \"" + email + "\",\"PINCODE\": \"" + pincode + "\",\"POS_ID\": \"" + posId + "\",\"MBID\": \"" + mbid + "\",\"WEBSITE\": \"" + website + "\",\"REFERENCE_ID\": \"" + refId + "\",\"CHECKSUMHASH\":\"" + checksum + "\"}}";
        } else {
            request = "JsonData={\"BANK_NAME\": \"" + bankName + "\",\"MID\": \"" + mid + "\",\"IS_STATUS_QRY\": \"F\",\"Detail\": {\"REQUEST_TYPE\": \"" + requestType + "\",\"PAYMENTMODE\":\""+paymentMode+"\",\"ORDER_ID\":\"" + orderId + "\",\"TXN_AMOUNT\": \"" + txnAmount + "\",\"TXN_CURRENCY\": \"INR\",\"MOBILE_NO\": \"" + mobileNo + "\",\"EMAIL_ID\": \"" + email + "\",\"PINCODE\": \"" + pincode + "\",\"POS_ID\": \"" + posId + "\",\"MBID\": \"" + mbid + "\",\"WEBSITE\": \"" + website + "\",\"REFERENCE_ID\": \"" + refId + "\",\"OTP\":\"" + otp + "\",\"CHECKSUMHASH\":\"" + checksum + "\"}}";
        }
        logger.info("Formed Request:" + request);
        return request;
    }

    public String formWalletVerificationRequest(PaytmForm pForm) {

        String bankName = pForm.getBankName();
        String orderId = pForm.getOrderId();
        int txnAmount = pForm.getTransAmount().intValue();
        String mobileNo = pForm.getCusMobileNo();
        String mid = pForm.getMid();
        String checksum = "";
         String paymentMode = pForm.getPaymentMode();
        CheckSumServiceHelper checkSumServiceHelper = CheckSumServiceHelper.getCheckSumServiceHelper();
        TreeMap parameters = new TreeMap();
        String merchantKey = pForm.getMerchantKey(); //Key provided by Paytm

        parameters.put("BANK_NAME", bankName);
        parameters.put("ORDER_ID", orderId);
        parameters.put("TXN_AMOUNT",String.valueOf(txnAmount));
        parameters.put("TXN_CURRENCY", "INR");
        parameters.put("MOBILE_NO", mobileNo);
        parameters.put("MID", mid);
        parameters.put("IS_VALIDATION", "T");
        parameters.put("REQUEST_TYPE", "Add_Money_S2S");
        parameters.put("PAYMENTMODE", pForm.getPaymentMode());
        parameters.put("IS_ALLOW", "1");

        try {
            logger.info("Merchant key:"+merchantKey);
            checksum = checkSumServiceHelper.genrateCheckSum(merchantKey, parameters);
            logger.info("checksum:" + checksum);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error while forming checksum:" + e.getMessage());
            return null;
        }
        String request = "JsonData={\"BANK_NAME\":\"" + bankName + "\",\"ORDER_ID\":\"" + orderId + "\",\"TXN_AMOUNT\":\"" + txnAmount + "\",\"TXN_CURRENCY\":\"INR\",\"MOBILE_NO\":\"" + mobileNo + "\",\"MID\":\"" + mid + "\",\"IS_VALIDATION\":\"T\",\"REQUEST_TYPE\":\"Add_Money_S2S\",\"PAYMENTMODE\":\""+paymentMode+"\",\"IS_ALLOW\":\"1\",\"CHECKSUMHASH\":\"" + checksum + "\"}";
        logger.info("Formed Request:" + request);
        return request;
    }

    public String formTxnStatusRequest(PaytmForm pForm) {

        String mid = pForm.getMid();
        String orderId = pForm.getOrderId();
        String bankName = pForm.getBankName();
        String paymentMode = pForm.getPaymentMode();
        String request = "JsonData={\"BANK_NAME\":\"" + bankName + "\",\"ORDER_ID\":\"" + orderId + "\",\"MID\":\"" + mid + "\",\"PAYMENTMODE\":\"" + paymentMode + "\"}";
        logger.info("Request:" + request);
        return request;
    }
}
