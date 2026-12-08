/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author suresh
 */
public class FINOAddBeneFiciaryRequest {

    private String customerMobileNo;
    private String beneName;
    private String beneAccNo;
    private String beneIFSC;
    private String isAccountVerified;
    private String bank;

    public String getCustomerMobileNo() {
        return customerMobileNo;
    }

    public void setCustomerMobileNo(String customerMobileNo) {
        this.customerMobileNo = customerMobileNo;
    }

    public String getBeneName() {
        return beneName;
    }

    public void setBeneName(String beneName) {
        this.beneName = beneName;
    }

    public String getBeneAccNo() {
        return beneAccNo;
    }

    public void setBeneAccNo(String beneAccNo) {
        this.beneAccNo = beneAccNo;
    }

    public String getBeneIFSC() {
        return beneIFSC;
    }

    public void setBeneIFSC(String beneIFSC) {
        this.beneIFSC = beneIFSC;
    }

    public String getIsAccountVerified() {
        return isAccountVerified;
    }

    public void setIsAccountVerified(String isAccountVerified) {
        this.isAccountVerified = isAccountVerified;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    @Override
    public String toString() {
        return "FINOAddBeneFiciaryRequest{" + "customerMobileNo=" + customerMobileNo + ", beneName=" + beneName + ", beneAccNo=" + beneAccNo + ", beneIFSC=" + beneIFSC + ", isAccountVerified=" + isAccountVerified + ", bank=" + bank + '}';
    }

   

}
