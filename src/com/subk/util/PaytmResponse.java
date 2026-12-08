/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.PaytmForm;

/**
 *
 * @author Ramakrishna
 */
public class PaytmResponse {

    public static synchronized String formResponse(PaytmForm pForm) {
        String resp = "";
        resp += "<" + PaytmTxnConstants.ROOT + ">";
        resp += "<" + PaytmTxnConstants.BCO_MOBILE + ">" + pForm.getBcoMobile() + "</" + PaytmTxnConstants.BCO_MOBILE + ">";
        resp += "<" + PaytmTxnConstants.PAYTM_TXN_ID + ">" + pForm.getPaytmTransid() + "</" + PaytmTxnConstants.PAYTM_TXN_ID + ">";
        resp += "<" + PaytmTxnConstants.ORDER_ID + ">" + pForm.getOrderId() + "</" + PaytmTxnConstants.ORDER_ID + ">";
        resp += "<" + PaytmTxnConstants.TXN_AMOUNT + ">" + pForm.getTransAmount() + "</" + PaytmTxnConstants.TXN_AMOUNT + ">";
        resp += "<" + PaytmTxnConstants.MOBILE_NO + ">" + pForm.getCusMobileNo() + "</" + PaytmTxnConstants.MOBILE_NO + ">";
        resp += "<" + PaytmTxnConstants.EMAIL_ID + ">" + pForm.getEmailId() + "</" + PaytmTxnConstants.EMAIL_ID + ">";
        resp += "<" + PaytmTxnConstants.TXN_STATUS + ">" + pForm.getTransStatus() + "</" + PaytmTxnConstants.TXN_STATUS + ">";
        resp += "<" + PaytmTxnConstants.REFUND_AMOUNT + ">" + pForm.getRefundAmount() + "</" + PaytmTxnConstants.REFUND_AMOUNT + ">";
        resp += "<" + PaytmTxnConstants.RESPONSE_CODE + ">" + pForm.getResponseCode() + "</" + PaytmTxnConstants.RESPONSE_CODE + ">";
        resp += "<" + PaytmTxnConstants.RESPONSE_MSG + ">" + pForm.getResponseMessage() + "</" + PaytmTxnConstants.RESPONSE_MSG + ">";
        resp += "<" + PaytmTxnConstants.STATUS + ">" + pForm.getStatus() + "</" + PaytmTxnConstants.STATUS + ">";
        resp += "<" + PaytmTxnConstants.REASON + ">" + pForm.getReason() + "</" + PaytmTxnConstants.REASON + ">";
        resp += "<" + PaytmTxnConstants.TRANS_DATETIME + ">" + pForm.getTransDatetime() + "</" + PaytmTxnConstants.TRANS_DATETIME + ">";
        resp += "<" + PaytmTxnConstants.BANK_NAME + ">" + pForm.getBankName() + "</" + PaytmTxnConstants.BANK_NAME + ">";
        resp += "<" + PaytmTxnConstants.SERVICETYPE + ">036</" + PaytmTxnConstants.SERVICETYPE + ">";
        resp += "<" + PaytmTxnConstants.BCOID + ">" + pForm.getBcoId()+ "</" +  PaytmTxnConstants.BCOID + ">";
        
        resp += "</" + PaytmTxnConstants.ROOT + ">";


        return resp;



    }
}
