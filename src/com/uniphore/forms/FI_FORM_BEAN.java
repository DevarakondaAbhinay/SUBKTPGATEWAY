package com.uniphore.forms;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import java.util.HashMap;
import org.apache.struts.action.ActionForm;



public class FI_FORM_BEAN extends ActionForm {

	private String serviceType;
	private String bcoMobile;
	private String bcoPin;        
        private String customerAccNo;
        private String beneficiaryAccNo;
        private String bcoBankCode;
        private String customerBankCode;
        private String beneficiaryBankCode;
        private String transactionAmount;
	private String customerFP;
        private String sessionKey;
        private String authType;
        private String channel;        
        private String userName;
        private String password;
        private String authKey;
        private String isDummy;
        private String publicKeyExpDate;
        MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
    public String getPublicKeyExpDate() {
        return publicKeyExpDate;
    }

    public void setPublicKeyExpDate(String publicKeyExpDate) {
        this.publicKeyExpDate = publicKeyExpDate;
    }
        
        
        
        
   
    public String getBeneficiaryBankCode() {
        return beneficiaryBankCode;
    }

    public void setBeneficiaryBankCode(String beneficiaryBankCode) {
        this.beneficiaryBankCode = beneficiaryBankCode;
    }

    public String getIsDummy() {
        return isDummy;
    }

    public void setIsDummy(String isDummy) {
        this.isDummy = isDummy;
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

    public String getBcoBankCode() {
        return bcoBankCode;
    }

    public void setBcoBankCode(String bcoBankCode) {
        this.bcoBankCode = bcoBankCode;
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

    public String getBeneficiaryAccNo() {
        return beneficiaryAccNo;
    }

    public void setBeneficiaryAccNo(String beneficiaryAccNo) {
        this.beneficiaryAccNo = beneficiaryAccNo;
    }

     

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCustomerAccNo() {
        return customerAccNo;
    }

    public void setCustomerAccNo(String customerAccNo) {
        this.customerAccNo = customerAccNo;
    }

    public String getCustomerBankCode() {
        return customerBankCode;
    }

    public void setCustomerBankCode(String customerBankCode) {
        this.customerBankCode = customerBankCode;
    }

    public String getCustomerFP() {
        return customerFP;
    }

    public void setCustomerFP(String customerFP) {
        this.customerFP = customerFP;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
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
        
        
   public void initializeByHash(HashMap map) throws Exception {
       System.out.println("inside initialize");
       
       this.serviceType= getString(map,"SERVICETYPE");
       this.bcoMobile= getString(map,"BCOMOBILE");
       this.bcoPin= getString(map,"BCOPIN");
      
       this.customerAccNo= getString(map,"CUSTACCNO");
       if(map.get("BENEFICIARYACCNO")!=null){
        this.beneficiaryAccNo= getString(map,"BENEFICIARYACCNO");
        this.beneficiaryBankCode= getString(map,"BENEFICIARYBANKCODE");
       }
     
         if(!this.serviceType.equalsIgnoreCase("B"))
       this.transactionAmount= getString(map,"TRANSAMT");
       this.bcoBankCode= getString(map,"BCOBANKCODE");
   
       this.customerBankCode= getString(map,"CUSTBANKCODE");
       this.customerFP= map.get("CUSTOMERFP").toString();
       this.sessionKey= map.get("SESSIONKEY").toString();
    
       this.authType= getString(map,"AUTHTYPE");
       this.channel= getString(map,"CHANNEL");
               System.out.println("after sessionkey");
       this.userName= getString(map,"USERNAME");
       this.password= getString(map,"PASSWORD");
       this.publicKeyExpDate=getString(map,"PUBLICKEYEXPDATE" );
       this.authKey= getString(map,"AUTHKEY");
       
   }
    
        
     
    
    public boolean IsNullOrEmpty(String name,String stringVal) {
        System.out.println(name+" :"+stringVal);
        if(stringVal == null) return true;
        else {
            if(stringVal.trim().length() == 0) return true;
            else return false;
        }
    }
    
     public String getString(HashMap hashMap,String tagName){
        String value=null;
        try{
        value= mes.decoder(hashMap.get(tagName).toString());
        }
          catch(Exception e){
            throw new RuntimeException("Missing Tag : "+tagName);
        }      
        
        return value;
    }
    
    
}
