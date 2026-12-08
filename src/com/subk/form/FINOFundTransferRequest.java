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

public class FINOFundTransferRequest {

    @SerializedName("bcoMobileNo")
    @Expose
    private String bcoMobileNo;
    @SerializedName("bcoPin")
    @Expose
    private String bcoPin;
    @SerializedName("serviceType")
    @Expose
    private String serviceType;
    @SerializedName("CustomerMobileNo")
    @Expose
    private String customerMobileNo;
    @SerializedName("CustomerName")
    @Expose
    private String customerName;
    @SerializedName("BeneIFSCCode")
    @Expose
    private String beneIFSCCode;
    @SerializedName("BeneAccountNo")
    @Expose
    private String beneAccountNo;
    @SerializedName("BeneName")
    @Expose
    private String beneName;
    @SerializedName("Amount")
    @Expose
    private String amount;
    @SerializedName("Rfu1")
    @Expose
    private String rfu1;
    @SerializedName("Rfu2")
    @Expose
    private String rfu2;
    @SerializedName("Rfu3")
    @Expose
    private String rfu3;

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

    public String getCustomerMobileNo() {
        return customerMobileNo;
    }

    public void setCustomerMobileNo(String customerMobileNo) {
        this.customerMobileNo = customerMobileNo;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBeneIFSCCode() {
        return beneIFSCCode;
    }

    public void setBeneIFSCCode(String beneIFSCCode) {
        this.beneIFSCCode = beneIFSCCode;
    }

    public String getBeneAccountNo() {
        return beneAccountNo;
    }

    public void setBeneAccountNo(String beneAccountNo) {
        this.beneAccountNo = beneAccountNo;
    }

    public String getBeneName() {
        return beneName;
    }

    public void setBeneName(String beneName) {
        this.beneName = beneName;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getRfu1() {
        return rfu1;
    }

    public void setRfu1(String rfu1) {
        this.rfu1 = rfu1;
    }

    public String getRfu2() {
        return rfu2;
    }

    public void setRfu2(String rfu2) {
        this.rfu2 = rfu2;
    }

    public String getRfu3() {
        return rfu3;
    }

    public void setRfu3(String rfu3) {
        this.rfu3 = rfu3;
    }

    @Override
    public String toString() {
        return "FINOFundTransferRequest{" + "bcoMobileNo=" + bcoMobileNo + ", bcoPin=" + bcoPin + ", serviceType=" + serviceType + ", customerMobileNo=" + customerMobileNo + ", customerName=" + customerName + ", beneIFSCCode=" + beneIFSCCode + ", beneAccountNo=" + beneAccountNo + ", beneName=" + beneName + ", amount=" + amount + ", rfu1=" + rfu1 + ", rfu2=" + rfu2 + ", rfu3=" + rfu3 + '}';
    }

}
