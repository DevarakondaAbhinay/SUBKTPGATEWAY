package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class OFFUS_FI_FORM extends ActionForm {

	private String serviceType;
	private String bcoMobile;
	private String bcoPin;        
        private String customerUID;
	private String customerPIN;
	private String transactionAmount;
	private String customerFP;
	private String beneficiaryUID;
        private String authType;
        private String channel;        
        private String userName;
        private String password;
        private String authKey;
        // For ESSECOM request
        private String biometricURL;
        private String bcoBankCode;
        private String customerBankCode;

    public String getBiometricURL() {
        return biometricURL;
    }

    public void setBiometricURL(String biometricURL) {
        this.biometricURL = biometricURL;
    }

    public String getBcoBankCode() {
        return bcoBankCode;
    }

    public void setBcoBankCode(String bcoBankCode) {
        this.bcoBankCode = bcoBankCode;
    }

    public String getCustomerBankCode() {
        return customerBankCode;
    }

    public void setCustomerBankCode(String customerBankCode) {
        this.customerBankCode = customerBankCode;
    } 
       
    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String ServiceType) {
        this.serviceType = ServiceType;
    }

    public String getAuthKey() {
        return authKey;
    }

    public void setAuthKey(String authKey) {
        this.authKey = authKey;
    }

    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getBeneficiaryUID() {
        return beneficiaryUID;
    }

    public void setBeneficiaryUID(String beneficiaryUID) {
        this.beneficiaryUID = beneficiaryUID;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCustomerFP() {
        return customerFP;
    }

    public void setCustomerFP(String customerFP) {
        this.customerFP = customerFP;
    }

    public String getCustomerPIN() {
        return customerPIN;
    }

    public void setCustomerPIN(String customerPIN) {
        this.customerPIN = customerPIN;
    }

    public String getCustomerUID() {
        return customerUID;
    }

    public void setCustomerUID(String customerUID) {
        this.customerUID = customerUID;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(String transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public boolean verifyNullorEmpty() {
        if(IsNullOrEmpty("serviceType",this.serviceType)) return true;
        if(IsNullOrEmpty("bcoMobile",this.bcoMobile)) return true;
        if(IsNullOrEmpty("bcoPin",this.bcoPin)) return true;
        if(IsNullOrEmpty("customerUID",this.customerUID)) return true;
        if(IsNullOrEmpty("customerPIN",this.customerPIN)) return true;
        if(IsNullOrEmpty("transactionAmount",this.transactionAmount)) return true;
        if(IsNullOrEmpty("customerFP",this.customerFP)) return true;
        if(IsNullOrEmpty("beneficiaryUID",this.beneficiaryUID)) return true;
        if(IsNullOrEmpty("authType",this.authType)) return true;
        if(IsNullOrEmpty("channel",this.channel)) return true;
        if(IsNullOrEmpty("userName",this.userName)) return true;
        if(IsNullOrEmpty("password",this.password)) return true;
        if(IsNullOrEmpty("authKey",this.authKey)) return true;
        if(IsNullOrEmpty("biometricURL",this.biometricURL)) return true;
        if(IsNullOrEmpty("bcoBankCode",this.bcoBankCode)) return true;
        if(IsNullOrEmpty("customerBankCode",this.customerBankCode)) return true;
        else return false;
    }
    
    public boolean IsNullOrEmpty(String name,String stringVal) {
        System.out.println(name+" :"+stringVal);
        if(stringVal == null) return true;
        else {
            if(stringVal.trim().length() == 0) return true;
            else return false;
        }
    }
}
