/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import org.apache.struts.action.ActionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class InitialDepositForm extends ActionForm{
    private String bcoMobileNo;
    private String bcoPin;
    private String customerMobileNo;
    private String accType;
    private String amount;
    private String serviceType;
    private String transType;
    private String status;
    private String reason;
    private String remarks;
    private String serviceProvider;
    private String transid;
    private String transDateTime;
    private String termType;

   private String bioData;

    public String getTermType() {
        return termType;
    }

    public void setTermType(String termType) {
        this.termType = termType;
    }

   
   
    public String getBioData() {
        return bioData;
    }

    public void setBioData(String bioData) {
        this.bioData = bioData;
    }
   
    
   
    
    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }
                  


    
    
    public String getTransid() {
        return transid;
    }

    public void setTransid(String transid) {
        this.transid = transid;
    }
    
    
    
    
    private int bcoID;

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }
    
    
    
    public String getServiceProvider() {
        return serviceProvider;
    }

    public void setServiceProvider(String serviceProvider) {
        this.serviceProvider = serviceProvider;
    }
    
    

    public String getBcoMobileNo() {
        return bcoMobileNo;
    }

    public void setBcoMobileNo(String bcoMobileNo) {
        this.bcoMobileNo = bcoMobileNo;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getCustomerMobileNo() {
        return customerMobileNo;
    }

    public void setCustomerMobileNo(String customerMobileNo) {
        this.customerMobileNo = customerMobileNo;
    }

    public String getAccType() {
        return accType;
    }

    public void setAccType(String accType) {
        this.accType = accType;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    
    public void initializeProperties(HashMap reqFields){
        
        
       if(reqFields.get("BCO_MOBILE")!=null){
           bcoMobileNo=String.valueOf(reqFields.get("BCO_MOBILE"));
           bcoMobileNo=Base64Coder.decodeString(bcoMobileNo);
       }
       
       if(reqFields.get("BCO_PIN")!=null){
           bcoPin=String.valueOf(reqFields.get("BCO_PIN"));
           bcoPin=Base64Coder.decodeString(bcoPin);
       }
 
       
      if(reqFields.get("SOURCE_CUST_MOBILE")!=null){
           customerMobileNo=String.valueOf(reqFields.get("SOURCE_CUST_MOBILE"));
           customerMobileNo=Base64Coder.decodeString(customerMobileNo);
       }
      if(reqFields.get("AC_TYPE")!=null){
           accType=String.valueOf(reqFields.get("AC_TYPE"));
           accType=Base64Coder.decodeString(accType);
       }
       if(reqFields.get("TRANS_AMOUNT")!=null){
           amount=String.valueOf(reqFields.get("TRANS_AMOUNT"));
           amount=Base64Coder.decodeString(amount);
       }
       
        if(reqFields.get("TRANS_TYPE")!=null){
           transType=String.valueOf(reqFields.get("TRANS_TYPE"));
           transType=Base64Coder.decodeString(transType);
       }
                
       if(reqFields.get("SERVICE_TYPE")!=null){
           serviceType=String.valueOf(reqFields.get("SERVICE_TYPE"));
           serviceType=Base64Coder.decodeString(serviceType);
       }
       
         if(reqFields.get("BIO_DATA")!=null){
           bioData=String.valueOf(reqFields.get("BIO_DATA"));
           bioData=Base64Coder.decodeString(bioData);
       }

        
           if (reqFields.get("RD_TERMTYPE") != null) {
               termType=reqFields.get("RD_TERMTYPE").toString();
               termType= Base64Coder.decodeString(termType);  
                }
        
        
    }
    
    
    
}
