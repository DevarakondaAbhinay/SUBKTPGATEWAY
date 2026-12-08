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
public class LoanCollectionDataResponse {
    private String status="00";
    private String reason="success";
    private long paymentID;
    private float paymentAmount;
    private String paymentDatetime;
    
    private LoanCollectionTransDetails transdetails;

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

    public long getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(long paymentID) {
        this.paymentID = paymentID;
    }

    public float getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(float paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentDatetime() {
        return paymentDatetime;
    }

    public void setPaymentDatetime(String paymentDatetime) {
        this.paymentDatetime = paymentDatetime;
    }
    
    public LoanCollectionTransDetails getTransdetails() {
        return transdetails;
    }

    public void setTransdetails(LoanCollectionTransDetails transdetails) {
        this.transdetails = transdetails;
    }

    @Override
    public String toString() {
        return "LoanCollectionDataResponse{" + "status=" + status + ", reason=" + reason + ", paymentID=" + paymentID + ", paymentAmount=" + paymentAmount + ", paymentDatetime=" + paymentDatetime + ", transdetails=" + transdetails + '}';
    }
    
    
}
