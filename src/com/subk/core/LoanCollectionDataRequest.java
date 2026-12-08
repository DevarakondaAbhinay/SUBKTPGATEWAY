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
public class LoanCollectionDataRequest {
    private String bcoMobile;
    private String bcoPin;
    
    private String fetchRefId;
    private String bankCode;
    private String depositorName;
    private String depositorMobile;
    
    private  List<LoanCollectionPaymentDetails> paymentDetails;
    
    private long existingTransactionId;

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

    public List<LoanCollectionPaymentDetails> getPaymentDetails() {
        return paymentDetails;
    }

    public void setPaymentDetails(List<LoanCollectionPaymentDetails> paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public long getExistingTransactionId() {
        return existingTransactionId;
    }

    public void setExistingTransactionId(long existingTransactionId) {
        this.existingTransactionId = existingTransactionId;
    }

    @Override
    public String toString() {
        return "LoanCollectionDataRequest{" + "bcoMobile=" + bcoMobile + ", bcoPin=" + bcoPin + ", fetchRefId=" + fetchRefId + ", bankCode=" + bankCode + ", depositorName=" + depositorName + ", depositorMobile=" + depositorMobile + ", paymentDetails=" + paymentDetails + ", existingTransactionId=" + existingTransactionId + '}';
    }
    
    
}
