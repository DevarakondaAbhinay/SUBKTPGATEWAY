/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.io.Serializable;

/**
 *
 * @author suresh
 */
public class AgentLoanCollectionPaymentDetails implements Serializable{
    
    private long id;
    private long paymentID;
    private long fetchRefId;
    private String bankCode;
    private String transStatus;
    private String depositorName;
    private long depositorMobile;
    private String patnerCode;
    private String subPartnerCode;
    private String sourceIP;
    private String datetime;
    private String customerID;
    private String loanAccountNo;
    private String centerName;
    private String groupName;
    private float transAmount;
    private long customerMobile;
    private String customerName;
    private String loanPaymentType;
    private String dataPostingStatus;
    private long bcoID;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(long paymentID) {
        this.paymentID = paymentID;
    }

    public long getFetchRefId() {
        return fetchRefId;
    }

    public void setFetchRefId(long fetchRefId) {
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

    public String getDepositorName() {
        return depositorName;
    }

    public void setDepositorName(String depositorName) {
        this.depositorName = depositorName;
    }

    public long getDepositorMobile() {
        return depositorMobile;
    }

    public void setDepositorMobile(long depositorMobile) {
        this.depositorMobile = depositorMobile;
    }

    public String getPatnerCode() {
        return patnerCode;
    }

    public void setPatnerCode(String patnerCode) {
        this.patnerCode = patnerCode;
    }

    public String getSubPartnerCode() {
        return subPartnerCode;
    }

    public void setSubPartnerCode(String subPartnerCode) {
        this.subPartnerCode = subPartnerCode;
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public void setSourceIP(String sourceIP) {
        this.sourceIP = sourceIP;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getLoanAccountNo() {
        return loanAccountNo;
    }

    public void setLoanAccountNo(String loanAccountNo) {
        this.loanAccountNo = loanAccountNo;
    }

    public String getCenterName() {
        return centerName;
    }

    public void setCenterName(String centerName) {
        this.centerName = centerName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public float getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(float transAmount) {
        this.transAmount = transAmount;
    }

    public long getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(long customerMobile) {
        this.customerMobile = customerMobile;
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

    public String getDataPostingStatus() {
        return dataPostingStatus;
    }

    public void setDataPostingStatus(String dataPostingStatus) {
        this.dataPostingStatus = dataPostingStatus;
    }

    public long getBcoID() {
        return bcoID;
    }

    public void setBcoID(long bcoID) {
        this.bcoID = bcoID;
    }

    @Override
    public String toString() {
        return "AgentLoanCollectionPaymentDetails{" + "id=" + id + ", paymentID=" + paymentID + ", fetchRefId=" + fetchRefId + ", bankCode=" + bankCode + ", transStatus=" + transStatus + ", depositorName=" + depositorName + ", depositorMobile=" + depositorMobile + ", patnerCode=" + patnerCode + ", subPartnerCode=" + subPartnerCode + ", sourceIP=" + sourceIP + ", datetime=" + datetime + ", customerID=" + customerID + ", loanAccountNo=" + loanAccountNo + ", centerName=" + centerName + ", groupName=" + groupName + ", transAmount=" + transAmount + ", customerMobile=" + customerMobile + ", customerName=" + customerName + ", loanPaymentType=" + loanPaymentType + ", dataPostingStatus=" + dataPostingStatus + ", bcoID=" + bcoID + '}';
    }

}
