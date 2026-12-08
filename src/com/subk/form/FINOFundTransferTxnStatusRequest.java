/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Karthik
 */
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FINOFundTransferTxnStatusRequest {

    @SerializedName("bcoMobileNo")
    @Expose
    private String bcoMobileNo;
    @SerializedName("bcoPin")
    @Expose
    private String bcoPin;
    @SerializedName("serviceType")
    @Expose
    private String serviceType;
    @SerializedName("txnId")
    @Expose
    private String txnId;

    public String getBcoMobileNo() {
        return bcoMobileNo;
    }

    public void setBcoMobileNo(String bcoMobileNo) {
        this.bcoMobileNo = bcoMobileNo;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getTxnId() {
        return txnId;
    }

    public void setTxnId(String txnId) {
        this.txnId = txnId;
    }
}
