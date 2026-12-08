/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author abhilashd
 */
@XmlRootElement(name = "TP_GATEWAY")
public class SBnewdedup {

    Long userId;
//    String bankCode;
//    String transactionBranch;
    String aadhaarNumber;
    String panCard;
    String voterID;
    String passport;
    String drivingLicense;
    String mobileNo;

    @XmlElement(name = "UserId")
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

//    @XmlElement(name="BankCode")
//    public String getBankCode() {
//        return bankCode;
//    }
//
//    public void setBankCode(String bankCode) {
//        this.bankCode = bankCode;
//    }
//    
//    @XmlElement(name="TransactionBranch")
//    public String getTransactionBranch() {
//        return transactionBranch;
//    }
//    public void setTransactionBranch(String transactionBranch) {
//        this.transactionBranch = transactionBranch;
//    }
    @XmlElement(name = "AadhaarNumber")
    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    @XmlElement(name = "PanCard")
    public String getPanCard() {
        return panCard;
    }

    public void setPanCard(String panCard) {
        this.panCard = panCard;
    }

    @XmlElement(name = "VoterID")
    public String getVoterID() {
        return voterID;
    }

    public void setVoterID(String voterID) {
        this.voterID = voterID;
    }

    @XmlElement(name = "Passport")
    public String getPassport() {
        return passport;
    }

    public void setPassport(String passport) {
        this.passport = passport;
    }

    @XmlElement(name = "DrivingLicense")
    public String getDrivingLicense() {
        return drivingLicense;
    }

    public void setDrivingLicense(String drivingLicense) {
        this.drivingLicense = drivingLicense;
    }
    
    @XmlElement(name = "MobileNo")
    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }
    
    

    public void decodeModel() {
        //Step 1:Personal Details
        //Primary Details
//        if(userId!=null)this.userId=Base64Coder.decodeString(this.userId);
//        if(bankCode!=null)this.bankCode=Base64Coder.decodeString(this.bankCode);
//        if(transactionBranch!=null)this.transactionBranch=Base64Coder.decodeString(this.transactionBranch);
        if (aadhaarNumber != null) {
            this.aadhaarNumber = Base64Coder.decodeString(this.aadhaarNumber);
        }
        if (panCard != null) {
            this.panCard = Base64Coder.decodeString(this.panCard);
        }
        if (voterID != null) {
            this.voterID = Base64Coder.decodeString(this.voterID);
        }
        if (passport != null) {
            this.passport = Base64Coder.decodeString(this.passport);
        }
        if (drivingLicense != null) {
            this.drivingLicense = Base64Coder.decodeString(this.drivingLicense);
        }
        if(mobileNo != null){
            this.mobileNo = Base64Coder.decodeString(this.mobileNo);
        }
    }

    @Override
    public String toString() {
        return "SBnewdedup{" + "userId=" + userId + ", aadhaarNumber=" + aadhaarNumber + ", panCard=" + panCard + ", voterID=" + voterID + ", passport=" + passport + ", drivingLicense=" + drivingLicense + ", mobileNo=" + mobileNo + '}';
    }

}
