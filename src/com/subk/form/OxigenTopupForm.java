/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Ramakrishna
 */
public class OxigenTopupForm {

    private String bcoId;
    private String bcoMobile;
    private String transId;
    private String oxiTransId;
    private String cusMobile;
    private String transType;
    private String transAmount;
    private String transCom;
    private String transDatetime;
    private String subkId;
    private String enroll;
    private String status;
    private String reason;
    private String currentFloat;
    private String bankRefNo;
    private String merchantRefNo;
    private String ucid;
    private String servcice;
    private String serviceType;
    private String opt1;
    private String opt2;
    private String walletRefNo;
    private String productCode;
    private String authType;
    private String channel;
    private String subscriberId;
    private String  serviceProviderId;

    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getServiceProviderId() {
        return serviceProviderId;
    }

    public void setServiceProviderId(String serviceProviderId) {
        this.serviceProviderId = serviceProviderId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    
    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public String getWalletRefNo() {
        return walletRefNo;
    }

    public void setWalletRefNo(String walletRefNo) {
        this.walletRefNo = walletRefNo;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getOpt1() {
        return opt1;
    }

    public void setOpt1(String opt1) {
        this.opt1 = opt1;
    }

    public String getOpt2() {
        return opt2;
    }

    public void setOpt2(String opt2) {
        this.opt2 = opt2;
    }

    public String getServcice() {
        return servcice;
    }

    public void setServcice(String servcice) {
        this.servcice = servcice;
    }

    public String getUcid() {
        return ucid;
    }

    public void setUcid(String ucid) {
        this.ucid = ucid;
    }

    public String getMerchantRefNo() {
        return merchantRefNo;
    }

    public void setMerchantRefNo(String merchantRefNo) {
        this.merchantRefNo = merchantRefNo;
    }

    public String getBankRefNo() {
        return bankRefNo;
    }

    public void setBankRefNo(String bankRefNo) {
        this.bankRefNo = bankRefNo;
    }

    public String getOxiTransId() {
        return oxiTransId;
    }

    public void setOxiTransId(String oxiTransId) {
        this.oxiTransId = oxiTransId;
    }

    public String getBcoId() {
        return bcoId;
    }

    public void setBcoId(String bcoId) {
        this.bcoId = bcoId;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getCusMobile() {
        return cusMobile;
    }

    public void setCusMobile(String cusMobile) {
        this.cusMobile = cusMobile;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(String transAmount) {
        this.transAmount = transAmount;
    }

    public String getTransCom() {
        return transCom;
    }

    public void setTransCom(String transCom) {
        this.transCom = transCom;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public String getSubkId() {
        return subkId;
    }

    public void setSubkId(String subkId) {
        this.subkId = subkId;
    }

    public String getEnroll() {
        return enroll;
    }

    public void setEnroll(String enroll) {
        this.enroll = enroll;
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

    public String getCurrentFloat() {
        return currentFloat;
    }

    public void setCurrentFloat(String currentFloat) {
        this.currentFloat = currentFloat;
    }

    public String formResponse() {
        String resp = "<SUBK_GATEWAY>";

        resp += "<BCOID>" + bcoId + "</BCOID>";
        resp += "<BCOMOBILE>" + bcoMobile + "</BCOMOBILE>";
        resp += "<TRANSID>" + transId + "</TRANSID>";
        resp += "<CUSMOBILE>" + cusMobile + "</CUSMOBILE>";
        resp += "<TRANSTYPE>" + transType + "</TRANSTYPE>";
        resp += "<TRANSAMT>" + transAmount + "</TRANSAMT>";
        resp += "<TRANSCOM>0</TRANSCOM>";
        resp += "<TRANSDATETIME>" + transDatetime + "</TRANSDATETIME>";
        resp += "<SUBKID>" + subkId + "</SUBKID>";
        resp += "<ENROLL>" + enroll + "</ENROLL>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<CURRENTFLOAT>" + currentFloat + "</CURRENTFLOAT>";
        resp += "</SUBK_GATEWAY>";

        return resp;


    }
}