/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class OxigenWalletIntegrationForm {

    private String bcoMobile;
    private String bcoPin;
    private String serviceType;
    private String transType;
    private String id;
    private String customerMobileNo;
    private String customerName;
    private String dob;
    private String otpType;
    private String amount;
    private String transId;
    private String accountNo;
    private String benificiaryName;
    private String ifscCode;
    private String responseCode;
    private String responseMessage;
    private String referenceId;
    private String balance;
    private String oxigenTransId;
    private String benificiaryAccountName;
    private String otp;
    private String customerLName;
    private String email;
    private String gender;
    private String pincode;
    private String roId;
    private String mPin;
    private String keyword;

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getRoId() {
        return roId;
    }

    public void setRoId(String roId) {
        this.roId = roId;
    }

    public String getmPin() {
        return mPin;
    }

    public void setmPin(String mPin) {
        this.mPin = mPin;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
    private String transDatetime;

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getCustomerLName() {
        return customerLName;
    }

    public void setCustomerLName(String customerLName) {
        this.customerLName = customerLName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getBenificiaryAccountName() {
        return benificiaryAccountName;
    }

    public void setBenificiaryAccountName(String benificiaryAccountName) {
        this.benificiaryAccountName = benificiaryAccountName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getOtpType() {
        return otpType;
    }

    public void setOtpType(String otpType) {
        this.otpType = otpType;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getBenificiaryName() {
        return benificiaryName;
    }

    public void setBenificiaryName(String benificiaryName) {
        this.benificiaryName = benificiaryName;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getOxigenTransId() {
        return oxigenTransId;
    }

    public void setOxigenTransId(String oxigenTransId) {
        this.oxigenTransId = oxigenTransId;
    }

    public void init(HashMap<String, String> map) {
        if (map.get("BCO_MOBILE") != null) {
            bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE"));
        }

        if (map.get("BCO_PIN") != null) {
            bcoPin = Base64Coder.decodeString(map.get("BCO_PIN"));
        }

        if (map.get("SERVICE_TYPE") != null) {
            serviceType = Base64Coder.decodeString(map.get("SERVICE_TYPE"));
        }


        if (map.get("TRANS_TYPE") != null) {
            transType = Base64Coder.decodeString(map.get("TRANS_TYPE"));
        }


        if (map.get("CUS_MOBILE") != null) {
            customerMobileNo = Base64Coder.decodeString(map.get("CUS_MOBILE"));
        }



        if (map.get("DOB") != null) {
            dob = Base64Coder.decodeString(map.get("DOB"));
        }

        if (map.get("OTP") != null) {
            otp = Base64Coder.decodeString(map.get("OTP"));
        }


        if (map.get("CUSNAME") != null) {
            customerName = Base64Coder.decodeString(map.get("CUSNAME"));
        }



        if (map.get("CUSLNAME") != null) {
            customerLName = Base64Coder.decodeString(map.get("CUSLNAME"));
        }



        if (map.get("EMAIL") != null) {
            email = Base64Coder.decodeString(map.get("EMAIL"));
        }



        if (map.get("PINCODE") != null) {
            pincode = Base64Coder.decodeString(map.get("PINCODE"));
        }


        if (map.get("GENDER") != null) {
            gender = Base64Coder.decodeString(map.get("GENDER"));
        }


        if (map.get("TRANS_AMOUNT") != null) {
            amount = Base64Coder.decodeString(map.get("TRANS_AMOUNT"));
        }


        if (map.get("CUSACCOUNTNO") != null) {
            accountNo = Base64Coder.decodeString(map.get("CUSACCOUNTNO"));
        }

        if (map.get("IFSCCODE") != null) {
            ifscCode = Base64Coder.decodeString(map.get("IFSCCODE"));
        }


          if (map.get("BENNAME") != null) {
            benificiaryName = Base64Coder.decodeString(map.get("BENNAME"));
        }

    }
}
