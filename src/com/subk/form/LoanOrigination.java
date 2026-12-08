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
public class LoanOrigination {
    private Long applicationId;
    private String applicationStatus;
    private String bCVerificationStatus;
    private String bCUpdatedDatetime;
    private String hdVerificationStatus;
    private String hdUpdatedDatetime;
    private String cmVerificationStatus;
    private String cmUpdatedDatetime;
    private String opVerificationStatus;
    private String opUpdatedDatetime;
    private String fXVerificationStatus;
    private String fxUpdatedDatetime;
    private String fXAppraisalVerificationStatus;
    private String fxAppraisalUpdatedDatetime;
    private String tEVerificationStatus;
    private String tEUpdatedDatetime;
    private String uHVerificationStatus;
    private String uHUpdatedDatetime;
    private String HOLCVerificationStatus;
    private String HOLCUpdatedDatetime;
    private String bankVerificationStatus;
    private String bankUpdatedDatetime;
    private String pickedByHelpDeskId;
    private String solId;
    private String mobileNoUpdationFlag;
    private String callDataReviewFlag;
    
    private String subkId;
    private String interestRate;
    private String activityCode;
    private String productCode;
    
    private String state;
    private String csrName;
    private String unitName;
    private String businessAddress;
    
    private LoanPreacquisition loanPreacquisition;

    public LoanPreacquisition getLoanPreacquisition() {
        return loanPreacquisition;
    }

    public void setLoanPreacquisition(LoanPreacquisition loanPreacquisition) {
        this.loanPreacquisition = loanPreacquisition;
    }
    
    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public String getbCVerificationStatus() {
        return bCVerificationStatus;
    }

    public void setbCVerificationStatus(String bCVerificationStatus) {
        this.bCVerificationStatus = bCVerificationStatus;
    }

    public String getbCUpdatedDatetime() {
        return bCUpdatedDatetime;
    }

    public void setbCUpdatedDatetime(String bCUpdatedDatetime) {
        this.bCUpdatedDatetime = bCUpdatedDatetime;
    }

    public String getHdVerificationStatus() {
        return hdVerificationStatus;
    }

    public void setHdVerificationStatus(String hdVerificationStatus) {
        this.hdVerificationStatus = hdVerificationStatus;
    }

    public String getHdUpdatedDatetime() {
        return hdUpdatedDatetime;
    }

    public void setHdUpdatedDatetime(String hdUpdatedDatetime) {
        this.hdUpdatedDatetime = hdUpdatedDatetime;
    }

    public String getCmVerificationStatus() {
        return cmVerificationStatus;
    }

    public void setCmVerificationStatus(String cmVerificationStatus) {
        this.cmVerificationStatus = cmVerificationStatus;
    }

    public String getCmUpdatedDatetime() {
        return cmUpdatedDatetime;
    }

    public void setCmUpdatedDatetime(String cmUpdatedDatetime) {
        this.cmUpdatedDatetime = cmUpdatedDatetime;
    }
    
    public String getOpVerificationStatus() {
        return opVerificationStatus;
    }

    public void setOpVerificationStatus(String opVerificationStatus) {
        this.opVerificationStatus = opVerificationStatus;
    }

    public String getOpUpdatedDatetime() {
        return opUpdatedDatetime;
    }

    public void setOpUpdatedDatetime(String opUpdatedDatetime) {
        this.opUpdatedDatetime = opUpdatedDatetime;
    }
    
    public String getfXVerificationStatus() {
        return fXVerificationStatus;
    }

    public void setfXVerificationStatus(String fXVerificationStatus) {
        this.fXVerificationStatus = fXVerificationStatus;
    }

    public String getFxUpdatedDatetime() {
        return fxUpdatedDatetime;
    }

    public void setFxUpdatedDatetime(String fxUpdatedDatetime) {
        this.fxUpdatedDatetime = fxUpdatedDatetime;
    }

    public String getfXAppraisalVerificationStatus() {
        return fXAppraisalVerificationStatus;
    }

    public void setfXAppraisalVerificationStatus(String fXAppraisalVerificationStatus) {
        this.fXAppraisalVerificationStatus = fXAppraisalVerificationStatus;
    }

    public String getFxAppraisalUpdatedDatetime() {
        return fxAppraisalUpdatedDatetime;
    }

    public void setFxAppraisalUpdatedDatetime(String fxAppraisalUpdatedDatetime) {
        this.fxAppraisalUpdatedDatetime = fxAppraisalUpdatedDatetime;
    }

    public String gettEVerificationStatus() {
        return tEVerificationStatus;
    }

    public void settEVerificationStatus(String tEVerificationStatus) {
        this.tEVerificationStatus = tEVerificationStatus;
    }

    public String gettEUpdatedDatetime() {
        return tEUpdatedDatetime;
    }

    public void settEUpdatedDatetime(String tEUpdatedDatetime) {
        this.tEUpdatedDatetime = tEUpdatedDatetime;
    }

    public String getuHVerificationStatus() {
        return uHVerificationStatus;
    }

    public void setuHVerificationStatus(String uHVerificationStatus) {
        this.uHVerificationStatus = uHVerificationStatus;
    }

    public String getuHUpdatedDatetime() {
        return uHUpdatedDatetime;
    }

    public void setuHUpdatedDatetime(String uHUpdatedDatetime) {
        this.uHUpdatedDatetime = uHUpdatedDatetime;
    }

    public String getHOLCVerificationStatus() {
        return HOLCVerificationStatus;
    }

    public void setHOLCVerificationStatus(String HOLCVerificationStatus) {
        this.HOLCVerificationStatus = HOLCVerificationStatus;
    }

    public String getHOLCUpdatedDatetime() {
        return HOLCUpdatedDatetime;
    }

    public void setHOLCUpdatedDatetime(String HOLCUpdatedDatetime) {
        this.HOLCUpdatedDatetime = HOLCUpdatedDatetime;
    }

    public String getBankVerificationStatus() {
        return bankVerificationStatus;
    }

    public void setBankVerificationStatus(String bankVerificationStatus) {
        this.bankVerificationStatus = bankVerificationStatus;
    }

    public String getBankUpdatedDatetime() {
        return bankUpdatedDatetime;
    }

    public void setBankUpdatedDatetime(String bankUpdatedDatetime) {
        this.bankUpdatedDatetime = bankUpdatedDatetime;
    }

    public String getPickedByHelpDeskId() {
        return pickedByHelpDeskId;
    }

    public void setPickedByHelpDeskId(String pickedByHelpDeskId) {
        this.pickedByHelpDeskId = pickedByHelpDeskId;
    }

    public String getSolId() {
        return solId;
    }

    public void setSolId(String solId) {
        this.solId = solId;
    }

    public String getMobileNoUpdationFlag() {
        return mobileNoUpdationFlag;
    }

    public void setMobileNoUpdationFlag(String mobileNoUpdationFlag) {
        this.mobileNoUpdationFlag = mobileNoUpdationFlag;
    }

    public String getCallDataReviewFlag() {
        return callDataReviewFlag;
    }

    public void setCallDataReviewFlag(String callDataReviewFlag) {
        this.callDataReviewFlag = callDataReviewFlag;
    }
    
    public String getSubkId() {
        return subkId;
    }

    public void setSubkId(String subkId) {
        this.subkId = subkId;
    }
    
    public String getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    public String getActivityCode() {
        return activityCode;
    }

    public void setActivityCode(String activityCode) {
        this.activityCode = activityCode;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCsrName() {
        return csrName;
    }

    public void setCsrName(String csrName) {
        this.csrName = csrName;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public String getBusinessAddress() {
        return businessAddress;
    }

    public void setBusinessAddress(String businessAddress) {
        this.businessAddress = businessAddress;
    }
    
}
