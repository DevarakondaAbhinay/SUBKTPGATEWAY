/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 *
 * @author suresh
 */
public class FINOFundTransferAPIRequest {

    private String clientUniqueRefId;
    private String customerMobileNo;
    private String customerName;
    private String beneIFSCCode;
    private String beneAccountNo;
    private String beneName;
    private String amount;
    private String rfu1;
    private String rfu2;
    private String rfu3;

    public String getClientUniqueRefId() {
        return clientUniqueRefId;
    }

    public void setClientUniqueRefId(String clientUniqueRefId) {
        this.clientUniqueRefId = clientUniqueRefId;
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
        return "FINOFundTransferAPIRequest{" + "clientUniqueRefId=" + clientUniqueRefId + ", customerMobileNo=" + customerMobileNo + ", customerName=" + customerName + ", beneIFSCCode=" + beneIFSCCode + ", beneAccountNo=" + beneAccountNo + ", beneName=" + beneName + ", amount=" + amount + ", rfu1=" + rfu1 + ", rfu2=" + rfu2 + ", rfu3=" + rfu3 + '}';
    }

}
