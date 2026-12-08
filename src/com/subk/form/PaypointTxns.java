/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author kalpana
 */
public class PaypointTxns {

    private Long transId;
    private String transAmount;
    private Long bcoId;
    private String serviceProvider;
    private String custMobileNo;
    private String remarks;
    private String transDateTime;
    private String optrCode;

    public Long getTransId() {
        return transId;
    }

    public void setTransId(Long transId) {
        this.transId = transId;
    }

    public String getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(String transAmount) {
        this.transAmount = transAmount;
    }

    public Long getBcoId() {
        return bcoId;
    }

    public void setBcoId(Long bcoId) {
        this.bcoId = bcoId;
    }

    public String getServiceProvider() {
        return serviceProvider;
    }

    public void setServiceProvider(String serviceProvider) {
        this.serviceProvider = serviceProvider;
    }

    public String getCustMobileNo() {
        return custMobileNo;
    }

    public void setCustMobileNo(String custMobileNo) {
        this.custMobileNo = custMobileNo;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    public String getOptrCode() {
        return optrCode;
    }

    public void setOptrCode(String optrCode) {
        this.optrCode = optrCode;
    }

    @Override
    public String toString() {
        return "PaypointTxns{" + "transId=" + transId + ", transAmount=" + transAmount + ", bcoId=" + bcoId + ", serviceProvider=" + serviceProvider + ", custMobileNo=" + custMobileNo + ", remarks=" + remarks + ", transDateTime=" + transDateTime + ", optrCode=" + optrCode + '}';
    }

}
