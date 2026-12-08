/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

/**
 *
 * @author suresh
 */
public class LoanCollectionPaymentDetails {
    
    private String customerId;
    private String loanAccountNumber;
    private String groupId;
    private float transAmount;
    private String custMobile;
    private String customerName;
    private String loanPaymentType;

    private long transactionId;
    private String receiptId;
    private String receiptUrl;

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getLoanAccountNumber() {
        return loanAccountNumber;
    }

    public void setLoanAccountNumber(String loanAccountNumber) {
        this.loanAccountNumber = loanAccountNumber;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public float getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(float transAmount) {
        this.transAmount = transAmount;
    }

    public String getCustMobile() {
        return custMobile;
    }

    public void setCustMobile(String custMobile) {
        this.custMobile = custMobile;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getLoanPaymentType() {
        return loanPaymentType;
    }

    public void setLoanPaymentType(String loanPaymentType) {
        this.loanPaymentType = loanPaymentType;
    }

    public long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(long transactionId) {
        this.transactionId = transactionId;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(String receiptId) {
        this.receiptId = receiptId;
    }

    public String getReceiptUrl() {
        return receiptUrl;
    }

    public void setReceiptUrl(String receiptUrl) {
        this.receiptUrl = receiptUrl;
    }

    @Override
    public String toString() {
        return "LoanCollectionPaymentDetails{" + "customerId=" + customerId + ", loanAccountNumber=" + loanAccountNumber + ", groupId=" + groupId + ", transAmount=" + transAmount + ", custMobile=" + custMobile + ", customerName=" + customerName + ", loanPaymentType=" + loanPaymentType + ", transactionId=" + transactionId + ", receiptId=" + receiptId + ", receiptUrl=" + receiptUrl + '}';
    }

    
    
    
}
