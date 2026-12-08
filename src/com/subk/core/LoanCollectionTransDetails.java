/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import java.util.List;

/**
 *
 * @author suresh
 */
public class LoanCollectionTransDetails {
    
    private String transactionId;
    private String fetchRefId;
    private String bankCode;
    private String transStatus;
    private float  trans_totalAmount;
    private String depositorName;
    private String depositorMobile;
    private String partnerCode;
    private String subPartnerCode;
    private String clientRefId;
    private String sourceIp;
    private String dateTime;
    private List<LoanCollectionPaymentDetails> paymentDetails;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getFetchRefId() {
        return fetchRefId;
    }

    public void setFetchRefId(String fetchRefId) {
        this.fetchRefId = fetchRefId;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getTransStatus() {
        return transStatus;
    }

    public void setTransStatus(String transStatus) {
        this.transStatus = transStatus;
    }

    public float getTrans_totalAmount() {
        return trans_totalAmount;
    }

    public void setTrans_totalAmount(float trans_totalAmount) {
        this.trans_totalAmount = trans_totalAmount;
    }

    public String getDepositorName() {
        return depositorName;
    }

    public void setDepositorName(String depositorName) {
        this.depositorName = depositorName;
    }

    public String getDepositorMobile() {
        return depositorMobile;
    }

    public void setDepositorMobile(String depositorMobile) {
        this.depositorMobile = depositorMobile;
    }

    public String getPartnerCode() {
        return partnerCode;
    }

    public void setPartnerCode(String partnerCode) {
        this.partnerCode = partnerCode;
    }

    public String getSubPartnerCode() {
        return subPartnerCode;
    }

    public void setSubPartnerCode(String subPartnerCode) {
        this.subPartnerCode = subPartnerCode;
    }

    public String getClientRefId() {
        return clientRefId;
    }

    public void setClientRefId(String clientRefId) {
        this.clientRefId = clientRefId;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public List<LoanCollectionPaymentDetails> getPaymentDetails() {
        return paymentDetails;
    }

    public void setPaymentDetails(List<LoanCollectionPaymentDetails> paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    @Override
    public String toString() {
        return "LoanCollectionTransDetails{" + "transactionId=" + transactionId + ", fetchRefId=" + fetchRefId + ", bankCode=" + bankCode + ", transStatus=" + transStatus + ", trans_totalAmount=" + trans_totalAmount + ", depositorName=" + depositorName + ", depositorMobile=" + depositorMobile + ", partnerCode=" + partnerCode + ", subPartnerCode=" + subPartnerCode + ", clientRefId=" + clientRefId + ", sourceIp=" + sourceIp + ", dateTime=" + dateTime + ", paymentDetails=" + paymentDetails + '}';
    }
    
    
		
}
