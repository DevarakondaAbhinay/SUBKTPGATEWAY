/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.subk.util.UBILoanOriginationConstants;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="CreditBureauData")
public class CreditBureauData {
    private long cbId;
    private String kycUpload1;
    private String kycUpload2;
    private String cibilConcernFormUpload;
    private String aadharFrontUpload;
    private String aadharBackUpload;
    private String applicantName;
    private String shopName;
    private String address;
    private String mobileNo;
    private String loanAmount;
    private String aadharNumber;
    private String applicationId;
    private String customerType;
    private String subkId;
    private String cibilScore;
    private String cibilReportUpload;
    private String cbStatus;
    private String fieldStaffId;
    private String holcVerificationStatus;
    private String holcUpdatedDatetime;
    private String holcRemarks;
    private String opVerificationStatus;
    private String opUpdatedDatetime;
    private String opRemarks;
    private String fieldStaffUpdatedDatetime;
    private String cbVerificationStatus;
    private String cbUpdatedDatetime;
    private String cbRemarks;
    private String cmVerificationStatus;
    private String cmUpdatedDatetime;
    private String cmRemarks;
    
    private String branchId;

    @XmlElement(name="CbId")
    public long getCbId() {
        return cbId;
    }

    public void setCbId(long cbId) {
        this.cbId = cbId;
    }

    @XmlElement(name="KycUpload1")
    public String getKycUpload1() {
        return kycUpload1;
    }

    public void setKycUpload1(String kycUpload1) {
        this.kycUpload1 = kycUpload1;
    }

    @XmlElement(name="KycUpload2")
    public String getKycUpload2() {
        return kycUpload2;
    }

    public void setKycUpload2(String kycUpload2) {
        this.kycUpload2 = kycUpload2;
    }

    @XmlElement(name="CibilConcernFormUpload")
    public String getCibilConcernFormUpload() {
        return cibilConcernFormUpload;
    }

    public void setCibilConcernFormUpload(String cibilConcernFormUpload) {
        this.cibilConcernFormUpload = cibilConcernFormUpload;
    }

    @XmlElement(name="AadharFrontUpload")
    public String getAadharFrontUpload() {
        return aadharFrontUpload;
    }

    public void setAadharFrontUpload(String aadharFrontUpload) {
        this.aadharFrontUpload = aadharFrontUpload;
    }

    @XmlElement(name="AadharBackUpload")
    public String getAadharBackUpload() {
        return aadharBackUpload;
    }

    public void setAadharBackUpload(String aadharBackUpload) {
        this.aadharBackUpload = aadharBackUpload;
    }

    @XmlElement(name="ApplicantName")
    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    @XmlElement(name="ShopName")
    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    @XmlElement(name="Address")
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @XmlElement(name="MobileNo")
    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    @XmlElement(name="LoanAmount")
    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount;
    }

    @XmlElement(name="AadharNumber")
    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    @XmlElement(name="ApplicationId")
    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    @XmlElement(name="CustomerType")
    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
    
    @XmlElement(name="SubkId")
    public String getSubkId() {
        return subkId;
    }

    public void setSubkId(String subkId) {
        this.subkId = subkId;
    }
    
    @XmlElement(name="CibilScore")
    public String getCibilScore() {
        return cibilScore;
    }

    public void setCibilScore(String cibilScore) {
        this.cibilScore = cibilScore;
    }

    @XmlElement(name="CibilReportUpload")
    public String getCibilReportUpload() {
        return cibilReportUpload;
    }

    public void setCibilReportUpload(String cibilReportUpload) {
        this.cibilReportUpload = cibilReportUpload;
    }

    public String getCbStatus() {
        return cbStatus;
    }

    public void setCbStatus(String cbStatus) {
        this.cbStatus = cbStatus;
    }

    public String getFieldStaffId() {
        return fieldStaffId;
    }

    public void setFieldStaffId(String fieldStaffId) {
        this.fieldStaffId = fieldStaffId;
    }

    @XmlElement(name="HolcVerificationStatus")
    public String getHolcVerificationStatus() {
        return holcVerificationStatus;
    }

    public void setHolcVerificationStatus(String holcVerificationStatus) {
        this.holcVerificationStatus = holcVerificationStatus;
    }

    @XmlElement(name="HolcUpdatedDatetime")
    public String getHolcUpdatedDatetime() {
        return holcUpdatedDatetime;
    }

    public void setHolcUpdatedDatetime(String holcUpdatedDatetime) {
        this.holcUpdatedDatetime = holcUpdatedDatetime;
    }

    @XmlElement(name="HolcRemarks")
    public String getHolcRemarks() {
        return holcRemarks;
    }

    public void setHolcRemarks(String holcRemarks) {
        this.holcRemarks = holcRemarks;
    }

    @XmlElement(name="OpVerificationStatus")
    public String getOpVerificationStatus() {
        return opVerificationStatus;
    }

    public void setOpVerificationStatus(String opVerificationStatus) {
        this.opVerificationStatus = opVerificationStatus;
    }

    @XmlElement(name="OpUpdatedDatetime")
    public String getOpUpdatedDatetime() {
        return opUpdatedDatetime;
    }

    public void setOpUpdatedDatetime(String opUpdatedDatetime) {
        this.opUpdatedDatetime = opUpdatedDatetime;
    }

    @XmlElement(name="OpRemarks")
    public String getOpRemarks() {
        return opRemarks;
    }

    public void setOpRemarks(String opRemarks) {
        this.opRemarks = opRemarks;
    }

    @XmlElement(name="FieldStaffUpdatedDatetime")
    public String getFieldStaffUpdatedDatetime() {
        return fieldStaffUpdatedDatetime;
    }

    public void setFieldStaffUpdatedDatetime(String fieldStaffUpdatedDatetime) {
        this.fieldStaffUpdatedDatetime = fieldStaffUpdatedDatetime;
    }

    @XmlElement(name="CbVerificationStatus")
    public String getCbVerificationStatus() {
        return cbVerificationStatus;
    }

    public void setCbVerificationStatus(String cbVerificationStatus) {
        this.cbVerificationStatus = cbVerificationStatus;
    }
    
    @XmlElement(name="CbUpdatedDatetime")
    public String getCbUpdatedDatetime() {
        return cbUpdatedDatetime;
    }

    public void setCbUpdatedDatetime(String cbUpdatedDatetime) {
        this.cbUpdatedDatetime = cbUpdatedDatetime;
    }

    @XmlElement(name="CbRemarks")
    public String getCbRemarks() {
        return cbRemarks;
    }

    public void setCbRemarks(String cbRemarks) {
        this.cbRemarks = cbRemarks;
    }

    @XmlElement(name="CmVerificationStatus")
    public String getCmVerificationStatus() {
        return cmVerificationStatus;
    }

    public void setCmVerificationStatus(String cmVerificationStatus) {
        this.cmVerificationStatus = cmVerificationStatus;
    }

    @XmlElement(name="CmUpdatedDatetime")
    public String getCmUpdatedDatetime() {
        return cmUpdatedDatetime;
    }

    public void setCmUpdatedDatetime(String cmUpdatedDatetime) {
        this.cmUpdatedDatetime = cmUpdatedDatetime;
    }

    @XmlElement(name="CmRemarks")
    public String getCmRemarks() {
        return cmRemarks;
    }

    public void setCmRemarks(String cmRemarks) {
        this.cmRemarks = cmRemarks;
    }
    
    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }
    

    public boolean init(HashMap<String, String> map) {
        
        String temp = null;

        
        if ((temp = map.get(UBILoanOriginationConstants.MOBILENO)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                mobileNo = temp;
            }
        } else {
            System.out.println("*********************");
        }
        if ((temp = map.get(UBILoanOriginationConstants.LOANAMOUNTCB)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                loanAmount = temp;
            }
        } 
        if ((temp = map.get(UBILoanOriginationConstants.SHOPNAME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                shopName = temp;
            }
        } 
        if ((temp = map.get(UBILoanOriginationConstants.CIBILSCORE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                cibilScore = temp;
            }
        } 
        if ((temp = map.get(UBILoanOriginationConstants.APPLICANTNAME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                applicantName = temp;
            }
        } 
        if ((temp = map.get(UBILoanOriginationConstants.CbVerificationStatus)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                cbVerificationStatus = temp;
            }
        } 
        if ((temp = map.get(UBILoanOriginationConstants.FieldStaffUpdatedDatetime)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                fieldStaffUpdatedDatetime = temp;
            }
        } 
        if ((temp = map.get(UBILoanOriginationConstants.CbStatus)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                cbStatus = temp;
            }
        } 
            return true;
    }
    
    @Override
    public String toString() {
        return "CreditBureauData{" + "cbId=" + cbId + ", kycUpload1=" + kycUpload1 + ", kycUpload2=" + kycUpload2 + ", cibilConcernFormUpload=" + cibilConcernFormUpload + ", aadharFrontUpload=" + aadharFrontUpload + ", aadharBackUpload=" + aadharBackUpload + ", applicantName=" + applicantName + ", shopName=" + shopName + ", address=" + address + ", mobileNo=" + mobileNo + ", loanAmount=" + loanAmount + ", aadharNumber=" + aadharNumber + ", applicationId=" + applicationId + ", customerType=" + customerType + ", subkId=" + subkId + ", cibilScore=" + cibilScore + ", cibilReportUpload=" + cibilReportUpload + ", cbStatus=" + cbStatus + ", fieldStaffId=" + fieldStaffId + ", holcVerificationStatus=" + holcVerificationStatus + ", holcUpdatedDatetime=" + holcUpdatedDatetime + ", holcRemarks=" + holcRemarks + ", opVerificationStatus=" + opVerificationStatus + ", opUpdatedDatetime=" + opUpdatedDatetime + ", opRemarks=" + opRemarks + ", fieldStaffUpdatedDatetime=" + fieldStaffUpdatedDatetime + ", cbVerificationStatus=" + cbVerificationStatus + ", cbUpdatedDatetime=" + cbUpdatedDatetime + ", cbRemarks=" + cbRemarks + ", cmVerificationStatus=" + cmVerificationStatus + ", cmUpdatedDatetime=" + cmUpdatedDatetime + ", cmRemarks=" + cmRemarks + ", branchId=" + branchId + '}';
    }
    
    
}
