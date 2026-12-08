/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="HelpdeskApplication")
public class HelpdeskApplication {
    private Long applicationId;
    private String applicantName;
    private String cusMobileNo;
    private String state;
    private String permanentAddress;
    private String businessAddress;
    private String natureOfBusiness;
    private String csrName;
    private String unitName;
    private String helpdeskUserName;
    private String opRemarks;
    
    private String dateOfSubmision;
    private String approvedBy;
    private String rejectedBy;
    private String updatedDatetime;
    
    private String villageName;
    private String shopName;
    private String loanAmount;
    private String loanPurpose;
    private String interestRate;
    private String EMI;
    private String paymentMode="Debited from Saving Account";
    private String activity;
    private String loanProcessingFee;
    

    @XmlElement(name="ApplicationId")
    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    @XmlElement(name="ApplicantName")
    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    @XmlElement(name="CusMobileNo")
    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    @XmlElement(name="State")
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @XmlElement(name="PermanentAddress")
    public String getPermanentAddress() {
        return permanentAddress;
    }

    public void setPermanentAddress(String permanentAddress) {
        this.permanentAddress = permanentAddress;
    }

    @XmlElement(name="BusinessAddress")
    public String getBusinessAddress() {
        return businessAddress;
    }

    public void setBusinessAddress(String businessAddress) {
        this.businessAddress = businessAddress;
    }

    @XmlElement(name="NatureOfBusiness")
    public String getNatureOfBusiness() {
        return natureOfBusiness;
    }

    public void setNatureOfBusiness(String natureOfBusiness) {
        this.natureOfBusiness = natureOfBusiness;
    }

    @XmlElement(name="CsrName")
    public String getCsrName() {
        return csrName;
    }

    public void setCsrName(String csrName) {
        this.csrName = csrName;
    }

    @XmlElement(name="UnitName")
    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    @XmlElement(name="HelpdeskUserName")
    public String getHelpdeskUserName() {
        return helpdeskUserName;
    }

    public void setHelpdeskUserName(String helpdeskUserName) {
        this.helpdeskUserName = helpdeskUserName;
    }

    @XmlElement(name="OpRemarks")
    public String getOpRemarks() {
        return opRemarks;
    }

    public void setOpRemarks(String opRemarks) {
        this.opRemarks = opRemarks;
    }

    @XmlElement(name="DateOfSubmision")
    public String getDateOfSubmision() {
        return dateOfSubmision;
    }

    public void setDateOfSubmision(String dateOfSubmision) {
        this.dateOfSubmision = dateOfSubmision;
    }

    @XmlElement(name="ApprovedBy")
    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    @XmlElement(name="RejectedBy")
    public String getRejectedBy() {
        return rejectedBy;
    }

    public void setRejectedBy(String rejectedBy) {
        this.rejectedBy = rejectedBy;
    }

    @XmlElement(name="UpdatedDatetime")
    public String getUpdatedDatetime() {
        return updatedDatetime;
    }

    public void setUpdatedDatetime(String updatedDatetime) {
        this.updatedDatetime = updatedDatetime;
    }

    @XmlElement(name="VillageName")
    public String getVillageName() {
        return villageName;
    }

    public void setVillageName(String villageName) {
        this.villageName = villageName;
    }

    
    @XmlElement(name="ShopName")
    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }
    
    @XmlElement(name="LoanAmount")
    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount;
    }

    @XmlElement(name="LoanPurpose")
    public String getLoanPurpose() {
        return loanPurpose;
    }

    public void setLoanPurpose(String loanPurpose) {
        this.loanPurpose = loanPurpose;
    }

    @XmlElement(name="InterestRate")
    public String getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    @XmlElement(name="EMI")
    public String getEMI() {
        return EMI;
    }

    public void setEMI(String EMI) {
        this.EMI = EMI;
    }

    @XmlElement(name="PaymentMode")
    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    @XmlElement(name="Activity")
    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    @XmlElement(name="LoanProcessingFee")
    public String getLoanProcessingFee() {
        return loanProcessingFee;
    }

    public void setLoanProcessingFee(String loanProcessingFee) {
        this.loanProcessingFee = loanProcessingFee;
    }
    
    
}
