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
public class LoanPreacquisition {
    private Long applicationId;
    private String createdDatetime;
    private String applicantName;
    private String cus_MobileNo;
    private String village;
    private String address;
    private String loanAmount;
    private String loanPurpose;
    private String EMI;
    private String CibilId;

    LoanOrigination loanOrigination;
    
    public LoanOrigination getLoanOrigination() {
        return loanOrigination;
    }

    public void setLoanOrigination(LoanOrigination loanOrigination) {
        this.loanOrigination = loanOrigination;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getCreatedDatetime() {
        return createdDatetime;
    }

    public void setCreatedDatetime(String createdDatetime) {
        this.createdDatetime = createdDatetime;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getCus_MobileNo() {
        return cus_MobileNo;
    }

    public void setCus_MobileNo(String cus_MobileNo) {
        this.cus_MobileNo = cus_MobileNo;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getLoanPurpose() {
        return loanPurpose;
    }

    public void setLoanPurpose(String loanPurpose) {
        this.loanPurpose = loanPurpose;
    }

    public String getEMI() {
        return EMI;
    }

    public void setEMI(String EMI) {
        this.EMI = EMI;
    }

    public String getCibilId() {
        return CibilId;
    }

    public void setCibilId(String CibilId) {
        this.CibilId = CibilId;
    }
    
}
