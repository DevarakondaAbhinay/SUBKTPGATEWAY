/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.subk.util.PaytmTxnConstants;
import com.uniphore.base64Coder.Base64Coder;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class PaytmForm {

    private Long transId;
    private String bankTxnId;
    private String orderId;
    private String serviceType;
    private String bankName;
    private String mid;
    private String requestType;
    private String paymentMode;
    private BigDecimal transAmount;
    private String transCurrency;
    private String cusMobileNo;
    private String emailId;
    private String pincode;
    private String posId;
    private String mbId;
    private String website;
    private String refId;
    private String checksum;
    private Date bankTxnDateTime;
    private String paytmTransid;
    private String transStatus;
    private String refundAmount;
    private String responseCode;
    private String responseMessage;
    private String status;
    private String reason;
    private String bcoMobile;
    private String bcoPin;
    private String otp;
    private String merchantKey;
    private String currentBalance;
    private String allowedBalance;
    private String transDatetime;
    private Integer bcoId;

    public Integer getBcoId() {
        return bcoId;
    }

    public void setBcoId(Integer bcoId) {
        this.bcoId = bcoId;
    }
    
    

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }
    
    

    public String getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(String currentBalance) {
        this.currentBalance = currentBalance;
    }

    public String getAllowedBalance() {
        return allowedBalance;
    }

    public void setAllowedBalance(String allowedBalance) {
        this.allowedBalance = allowedBalance;
    }

    public String getMerchantKey() {
        return merchantKey;
    }

    public void setMerchantKey(String merchantKey) {
        this.merchantKey = merchantKey;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public Date getBankTxnDateTime() {
        return bankTxnDateTime;
    }

    public void setBankTxnDateTime(Date bankTxnDateTime) {
        this.bankTxnDateTime = bankTxnDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getBankTxnId() {
        return bankTxnId;
    }

    public void setBankTxnId(String bankTxnId) {
        this.bankTxnId = bankTxnId;
    }

    public Long getTransId() {
        return transId;
    }

    public void setTransId(Long transId) {
        this.transId = transId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getMid() {
        return mid;
    }

    public void setMid(String mid) {
        this.mid = mid;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public BigDecimal getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(BigDecimal transAmount) {
        this.transAmount = transAmount;
    }

    public String getTransCurrency() {
        return transCurrency;
    }

    public void setTransCurrency(String transCurrency) {
        this.transCurrency = transCurrency;
    }

    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getPosId() {
        return posId;
    }

    public void setPosId(String posId) {
        this.posId = posId;
    }

    public String getMbId() {
        return mbId;
    }

    public void setMbId(String mbId) {
        this.mbId = mbId;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getRefId() {
        return refId;
    }

    public void setRefId(String refId) {
        this.refId = refId;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getPaytmTransid() {
        return paytmTransid;
    }

    public void setPaytmTransid(String paytmTransid) {
        this.paytmTransid = paytmTransid;
    }

    public String getTransStatus() {
        return transStatus;
    }

    public void setTransStatus(String transStatus) {
        this.transStatus = transStatus;
    }

    public String getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(String refundAmount) {
        this.refundAmount = refundAmount;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public void init(HashMap<String, String> map) {
        if (map.get(PaytmTxnConstants.BCO_MOBILE) != null) {
            bcoMobile = Base64Coder.decodeString(map.get(PaytmTxnConstants.BCO_MOBILE));
        }

        if (map.get(PaytmTxnConstants.BCO_PIN) != null) {
            bcoPin = Base64Coder.decodeString(map.get(PaytmTxnConstants.BCO_PIN));
        }
        if (map.get(PaytmTxnConstants.SERVICETYPE) != null) {
            serviceType = Base64Coder.decodeString(map.get(PaytmTxnConstants.SERVICETYPE));
        }

        if (map.get(PaytmTxnConstants.OTP) != null) {
            otp = Base64Coder.decodeString(map.get(PaytmTxnConstants.OTP));
        }


        if (map.get(PaytmTxnConstants.CUS_MOBILE) != null) {
            cusMobileNo = Base64Coder.decodeString(map.get(PaytmTxnConstants.CUS_MOBILE));
        }

        if (map.get(PaytmTxnConstants.TXN_AMOUNT) != null) {
            transAmount = new BigDecimal(Base64Coder.decodeString(map.get(PaytmTxnConstants.TXN_AMOUNT)));
        }



        if (map.get(PaytmTxnConstants.EMAIL_ID) != null) {
            emailId = Base64Coder.decodeString(map.get(PaytmTxnConstants.EMAIL_ID));
        }

        if (map.get(PaytmTxnConstants.PINCODE) != null) {
            pincode = Base64Coder.decodeString(map.get(PaytmTxnConstants.PINCODE));
        }

        if (map.get(PaytmTxnConstants.PAYTM_TXN_ID) != null) {
            transId = Long.valueOf(Base64Coder.decodeString(map.get(PaytmTxnConstants.PAYTM_TXN_ID)));
        }


    }
}
