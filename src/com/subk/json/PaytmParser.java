/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

import com.subk.form.PaytmForm;
import com.subk.util.PaytmStatusEnqConstants;
import com.subk.util.PaytmTxnConstants;
import com.subk.util.PaytmVerificationConstants;
import com.uniphore.log.Log;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.Logger;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

/**
 *
 * @author Murali
 */
public class PaytmParser {

    private final String jsonString;
    Logger logger = new Log().getLogger(PaytmParser.class);

    public PaytmParser(String jsonString) {
        this.jsonString = jsonString;
    }

    public PaytmForm parseTxnResponse() {
        logger.info("Parsing Data:" + jsonString);
        String str = jsonString;

        PaytmForm pForm = new PaytmForm();
        try {

            JSONParser jsonParser = new JSONParser();
            JSONObject jsonObject = (JSONObject) jsonParser.parse(str);

            pForm.setBankName((String) jsonObject.get(PaytmTxnConstants.BANK_NAME));

            JSONObject detailsJson = (JSONObject) jsonObject.get("Detail");

            pForm.setPaytmTransid((String) detailsJson.get(PaytmTxnConstants.PAYTM_TXN_ID));
            pForm.setOrderId((String) detailsJson.get(PaytmTxnConstants.ORDER_ID));

            String amt = (String) detailsJson.get(PaytmTxnConstants.TXN_AMOUNT);
            pForm.setTransAmount(new BigDecimal(amt));
            pForm.setTransCurrency((String) detailsJson.get(PaytmTxnConstants.TXN_CURRENCY));
            pForm.setCusMobileNo((String) detailsJson.get(PaytmTxnConstants.MOBILE_NO));
            pForm.setEmailId((String) detailsJson.get(PaytmTxnConstants.EMAIL_ID));
            pForm.setTransStatus((String) detailsJson.get(PaytmTxnConstants.TXN_STATUS));
            pForm.setRefundAmount((String) detailsJson.get(PaytmTxnConstants.REFUND_AMOUNT));
            pForm.setResponseCode((String) detailsJson.get(PaytmTxnConstants.RESPONSE_CODE));
            pForm.setResponseMessage((String) detailsJson.get(PaytmTxnConstants.RESPONSE_MSG));
            pForm.setChecksum((String) detailsJson.get(PaytmTxnConstants.CHECKSUMHASH));

            return pForm;

        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public PaytmForm parseTxnStatusResponse() {
        logger.info("Req1:" + jsonString);
        String str = jsonString;

        PaytmForm pForm = new PaytmForm();
        try {

            JSONParser jsonParser = new JSONParser();
            JSONObject jsonObject = (JSONObject) jsonParser.parse(str);

            pForm.setPaytmTransid((String) jsonObject.get(PaytmStatusEnqConstants.PAYTM_TXNID));
            pForm.setBankTxnId((String) jsonObject.get(PaytmStatusEnqConstants.BANKTXNID));
            pForm.setOrderId((String) jsonObject.get(PaytmStatusEnqConstants.ORDERID));
            try {
                String amt = (String) jsonObject.get(PaytmStatusEnqConstants.TXNAMOUNT);
                logger.info("Amount:" + amt);
                pForm.setTransAmount(new BigDecimal(amt));
            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Ex:" + e.getMessage());
            }
            pForm.setTransStatus((String) jsonObject.get(PaytmStatusEnqConstants.STATUS));
            pForm.setResponseCode((String) jsonObject.get(PaytmStatusEnqConstants.RESPCODE));
            pForm.setResponseMessage((String) jsonObject.get(PaytmStatusEnqConstants.RESPMSG));
            pForm.setMid((String) jsonObject.get(PaytmStatusEnqConstants.MID));
            pForm.setPaymentMode((String) jsonObject.get(PaytmStatusEnqConstants.PAYMENTMODE));
            pForm.setRefundAmount((String) jsonObject.get(PaytmStatusEnqConstants.REFUNDAMT));

            try {
                String dt = (String) jsonObject.get(PaytmStatusEnqConstants.TXNDATE);
                logger.info("Date:" + dt);
                Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.s").parse(dt);
                pForm.setBankTxnDateTime(date);
            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Ex:" + e.getMessage());

            }
            return pForm;

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }
    
    
    
     public PaytmForm parseWalletVerificationResponse() {
        logger.info("Req1:" + jsonString);
        String str = jsonString;

        PaytmForm pForm = new PaytmForm();
        try {
            JSONParser jsonParser = new JSONParser();
            JSONObject jsonObject = (JSONObject) jsonParser.parse(str);
            pForm.setBankName((String) jsonObject.get(PaytmVerificationConstants.BANK_NAME));
            pForm.setOrderId((String) jsonObject.get(PaytmVerificationConstants.ORDER_ID));
            pForm.setCurrentBalance((String) jsonObject.get(PaytmVerificationConstants.CURRENT_BALANCE));
            pForm.setAllowedBalance((String) jsonObject.get(PaytmVerificationConstants.ALLOWED_BALANCE));
            pForm.setTransCurrency((String) jsonObject.get(PaytmVerificationConstants.TXN_CURRENCY));
            pForm.setCusMobileNo((String) jsonObject.get(PaytmVerificationConstants.MOBILE_NO));
            pForm.setTransStatus((String) jsonObject.get(PaytmVerificationConstants.TXN_STATUS));
            pForm.setResponseCode((String) jsonObject.get(PaytmVerificationConstants.RESPONSE_CODE));
            pForm.setResponseMessage((String) jsonObject.get(PaytmVerificationConstants.RESPONSE_MSG));
            return pForm;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public static void main(String ar[]) {

        //txn response
//        String txnResp = "{\"BANK_NAME\":\"WALLETTOPUP\",\"Detail\":{\"TXN_ID\":\"447865\",\"ORDER_ID\":\"NEFT11231227\",\"TXN_AMOUNT\":\"100.00\",\"TXN_CURRENCY\":\"INR\",\"MOBILE_NO\":\"9642447929\",\"EMAIL_ID\":\"yrkrama@gmail.com\",\"TXN_STATUS\":\"TXN_SUCCESS\",\"REFUND_AMOUNT\":\"0.00\",\"RESPONSE_CODE\":\"01\",\"RESPONSE_MSG\":\"Txn Successful.\",\"CHECKSUMHASH\":\"AIB2Lm6517uZcBbeedjwbrJ4ldy6wrOpUk0Lfsqs0OiDDOUgDu/7/XbyDEBTeFd0sk043HacedXvdMvgY8LCQ6U6Ju21Gjd6aLkgHjEhVPU=\"}}";
//        PaytmParser p1 = new PaytmParser(txnResp);
//        PaytmForm pForm1 = p1.parseTxnResponse();
//
//        System.out.println("Status:" + pForm1.getTransStatus());
//        System.out.println("Checksum:" + pForm1.getChecksum());


        //status resp
        String statusResp = "{\"TXNID\":\"447865\",\"BANKTXNID\":\"NEFT11231227\",\"ORDERID\":\"NEFT11231227\",\"TXNAMOUNT\":\"100.00\",\"STATUS\":\"TXN_SUCCESS\",\"TXNTYPE\":\"SALE\",\"GATEWAYNAME\":\"WALLETTOPUP\",\"RESPCODE\":\"01\",\"RESPMSG\":\"Txn Successful.\",\"BANKNAME\":\"\",\"MID\":\"P2PTes27664592927446\",\"PAYMENTMODE\":\"NEFT\",\"REFUNDAMT\":\"0.00\",\"TXNDATE\":\"2015-11-23 12:14:01.0\"}";
        PaytmParser p2 = new PaytmParser(statusResp);
        PaytmForm pForm2 = p2.parseTxnStatusResponse();

        System.out.println("Status:" + pForm2.getTransStatus());
        System.out.println("Checksum:" + pForm2.getChecksum());


    }
}
