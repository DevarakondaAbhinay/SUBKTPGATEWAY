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
public class RemittanceRegistrationForm extends ActionForm {

    private String bcoMobile;
    private String bcoPin;
    private String cusMobile;
    private String cusName;
    private String dob;
    private String occupation;
    private String gender;
    private String marritalStatus;
    private String addLine1;
    private String addLine2;
    private String city;
    private String state;
    private String pincode;
    private String idProof;
    private String idProofNo;
    private String idProfFile;
    private String addressProof;
    private String addressProofNo;
    private String addressProofFile;
    private String fpData;
    private String otp;
    private String serviceType;
    private String transType;
    private String bcoID;
    private String villageID;
    private String isFpcaptured;
    
    private String bcoBank;
    
    
    private String cusID;
    
    private String skey;
    private String datetime;
    
    
    private String status;
    private String reason;

    public String getIsFpcaptured() {
        return isFpcaptured;
    }

    public void setIsFpcaptured(String isFpcaptured) {
        this.isFpcaptured = isFpcaptured;
    }

    
    
    
    
    public String getBcoBank() {
        return bcoBank;
    }

    public void setBcoBank(String bcoBank) {
        this.bcoBank = bcoBank;
    }

    
    
    public String getCusID() {
        return cusID;
    }

    public void setCusID(String cusID) {
        this.cusID = cusID;
    }

    
    
    
    public String getBcoID() {
        return bcoID;
    }

    public void setBcoID(String bcoID) {
        this.bcoID = bcoID;
    }

    public String getVillageID() {
        return villageID;
    }

    public void setVillageID(String villageID) {
        this.villageID = villageID;
    }

    
    
    
    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    
    
    
    public String getSkey() {
        return skey;
    }

    public void setSkey(String skey) {
        this.skey = skey;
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

    public String getCusMobile() {
        return cusMobile;
    }

    public void setCusMobile(String cusMobile) {
        this.cusMobile = cusMobile;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMarritalStatus() {
        return marritalStatus;
    }

    public void setMarritalStatus(String marritalStatus) {
        this.marritalStatus = marritalStatus;
    }

    public String getIdProof() {
        return idProof;
    }

    public void setIdProof(String idProof) {
        this.idProof = idProof;
    }

    public String getIdProofNo() {
        return idProofNo;
    }

    public void setIdProofNo(String idProofNo) {
        this.idProofNo = idProofNo;
    }

    public String getIdProfFile() {
        return idProfFile;
    }

    public void setIdProfFile(String idProfFile) {
        this.idProfFile = idProfFile;
    }

    public String getAddressProof() {
        return addressProof;
    }

    public void setAddressProof(String addressProof) {
        this.addressProof = addressProof;
    }

    public String getAddressProofNo() {
        return addressProofNo;
    }

    public void setAddressProofNo(String addressProofNo) {
        this.addressProofNo = addressProofNo;
    }

    public String getAddressProofFile() {
        return addressProofFile;
    }

    public void setAddressProofFile(String addressProofFile) {
        this.addressProofFile = addressProofFile;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getFpData() {
        return fpData;
    }

    public void setFpData(String fpData) {
        this.fpData = fpData;
    }

    public String getAddLine1() {
        return addLine1;
    }

    public void setAddLine1(String addLine1) {
        this.addLine1 = addLine1;
    }

    public String getAddLine2() {
        return addLine2;
    }

    public void setAddLine2(String addLine2) {
        this.addLine2 = addLine2;
    }



    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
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
    
    
    
    
    
    public void init(HashMap hm){
        
         try {
             
             
            if (hm.get("ADD_LINE1") != null) {
                   addLine1= hm.get("ADD_LINE1").toString();
                  addLine1= Base64Coder.decodeString(addLine1);
                }
            
               if (hm.get("ADD_LINE2") != null) {
                   addLine2= hm.get("ADD_LINE2").toString();
                  addLine2= Base64Coder.decodeString(addLine2);
                }
               
               if (hm.get("CITY") != null) {
                   city= hm.get("CITY").toString();
                  city= Base64Coder.decodeString(city);
                }
               
               if (hm.get("STATE") != null) {
                   state= hm.get("STATE").toString();
                  state= Base64Coder.decodeString(state);
                }
               
                  if (hm.get("PINCODE") != null) {
                   pincode= hm.get("PINCODE").toString();
                  pincode= Base64Coder.decodeString(pincode);
                }      
                  
                if (hm.get("SERVICE_TYPE") != null) {
                   serviceType= hm.get("SERVICE_TYPE").toString();
                  serviceType= Base64Coder.decodeString(serviceType);
                }
                  if (hm.get("TRANS_TYPE") != null) {
                   transType=hm.get("TRANS_TYPE").toString();
                   transType= Base64Coder.decodeString(transType);
                }
                if (hm.get("BCO_MOBILE") != null) {
                  bcoMobile=hm.get("BCO_MOBILE").toString();
                bcoMobile= Base64Coder.decodeString(bcoMobile);
                }
                
                if (hm.get("BCO_PIN") != null) {
                  bcoPin=hm.get("BCO_PIN").toString();
                  bcoPin= Base64Coder.decodeString(bcoPin);
                }
                if (hm.get("CUS_MOBILE") != null) {
                cusMobile=hm.get("CUS_MOBILE").toString();
                 cusMobile= Base64Coder.decodeString(cusMobile);
                }

                if (hm.get("CUS_NAME") != null) {
                cusName=hm.get("CUS_NAME").toString();
                 cusName= Base64Coder.decodeString(cusName);
                }
            if (hm.get("DOB") != null) {
                dob=hm.get("DOB").toString();
                 dob= Base64Coder.decodeString(dob);
                }
            
            if (hm.get("OCCUPATION") != null) {
                occupation=hm.get("OCCUPATION").toString();
                 occupation= Base64Coder.decodeString(occupation);
                }
        
                if (hm.get("GENDER") != null) {
                gender=hm.get("GENDER").toString();
                 gender= Base64Coder.decodeString(gender);
                }
            
                 if (hm.get("MARITAL_STATUS") != null) {
                marritalStatus=hm.get("MARITAL_STATUS").toString();
                 marritalStatus= Base64Coder.decodeString(marritalStatus);
                }       
            

                 if (hm.get("ID_PROF") != null) {
                idProof=hm.get("ID_PROF").toString();
                 idProof= Base64Coder.decodeString(idProof);
                }    
                 
                 if (hm.get("ID_PROF_NUMBER") != null) {
                idProofNo=hm.get("ID_PROF_NUMBER").toString();
                 idProofNo= Base64Coder.decodeString(idProofNo);
                }    
                 
                 if (hm.get("ID_PROF_FILE") != null) {
                idProfFile=hm.get("ID_PROF_FILE").toString();
                 idProfFile= Base64Coder.decodeString(idProfFile);
                }    
                 
                 
                if (hm.get("ADDR_PROF") != null) {
                addressProof=hm.get("ADDRESS_PROF").toString();
                 addressProof= Base64Coder.decodeString(addressProof);
                }    
                 
                 if (hm.get("ADDR_PROF_NUMBER") != null) {
                addressProofNo=hm.get("ADDRESS_PROF_NUMBER").toString();
                 addressProofNo= Base64Coder.decodeString(addressProofNo);
                }    
                 
                 if (hm.get("ADDR_PROF_FILE") != null) {
                addressProofFile=hm.get("ID_PROF_FILE").toString();
                 addressProofFile= Base64Coder.decodeString(addressProofFile);
                }  
   
                 if (hm.get("ADDR_PROF_FILE") != null) {
                addressProofFile=hm.get("ID_PROF_FILE").toString();
                 addressProofFile= Base64Coder.decodeString(addressProofFile);
                }  
                
                if (hm.get("SKEY") != null) {
                skey=hm.get("SKEY").toString();
                 skey= Base64Coder.decodeString(skey);
                }  
                 
                if (hm.get("OTP") != null) {
                otp=hm.get("OTP").toString();
                 otp= Base64Coder.decodeString(otp);
                }
                
                 
                if (hm.get("BIO_DATA") != null) {
                 fpData=hm.get("BIO_DATA").toString();
                }


            } catch (Exception e) {
                e.printStackTrace();
               
            }
        
        
        
    }
    
    public void setParameters(String fieldname,String fieldvalue){
        
        try{
                if(fieldname.equalsIgnoreCase("BCO_MOBILE")){
                    bcoMobile=fieldvalue;
                    bcoMobile=Base64Coder.decodeString(bcoMobile);
                }else if(fieldname.equalsIgnoreCase("BCO_PIN")){
                    bcoPin=fieldvalue;
                    bcoPin=Base64Coder.decodeString(bcoPin);
                }else if(fieldname.equalsIgnoreCase("CUS_MOBILE")){
                    cusMobile=fieldvalue;
                    cusMobile=Base64Coder.decodeString(cusMobile);
                }else if(fieldname.equalsIgnoreCase("CUS_NAME")){
                   cusName=fieldvalue;
                   cusName=Base64Coder.decodeString(cusName);
                }else if(fieldname.equalsIgnoreCase("DOB")){
                    dob=fieldvalue;
                    dob=Base64Coder.decodeString(dob);
                }else if(fieldname.equalsIgnoreCase("OCCUPATION")){
                    occupation=fieldvalue;
                    occupation=Base64Coder.decodeString(occupation);
                }else if(fieldname.equalsIgnoreCase("GENDER")){
                    gender=fieldvalue;
                    gender=Base64Coder.decodeString(gender);
                }else if(fieldname.equalsIgnoreCase("MARITAL_STATUS")){
                    marritalStatus=fieldvalue;
                    marritalStatus=Base64Coder.decodeString(marritalStatus);
                }else if(fieldname.equalsIgnoreCase("ADD_LINE1")){
                    addLine1=fieldvalue;
                    addLine1=Base64Coder.decodeString(addLine1);
                }else if(fieldname.equalsIgnoreCase("ADD_LINE2")){
                    addLine2=fieldvalue;
                    addLine2=Base64Coder.decodeString(addLine2);
                }else if(fieldname.equalsIgnoreCase("CITY")){
                    city=fieldvalue;
                    city=Base64Coder.decodeString(city);
                }else if(fieldname.equalsIgnoreCase("STATE")){
                    state=fieldvalue;
                    state=Base64Coder.decodeString(state);
                }else if(fieldname.equalsIgnoreCase("PINCODE")){
                    pincode=fieldvalue;
                    pincode=Base64Coder.decodeString(pincode);
                }else if(fieldname.equalsIgnoreCase("ID_PROF")){
                    idProof=fieldvalue;
                    idProof=Base64Coder.decodeString(idProof);
                }else if(fieldname.equalsIgnoreCase("ID_PROF_NUMBER")){
                    idProofNo=fieldvalue;
                    idProofNo=Base64Coder.decodeString(idProofNo);
                }else if(fieldname.equalsIgnoreCase("ID_PROF_FILE")){
                    idProfFile=fieldvalue;
                  //  idProfFile=Base64Coder.decodeString(idProfFile);
                }else if(fieldname.equalsIgnoreCase("ADDR_PROF")){
                    addressProof=fieldvalue;
                    addressProof=Base64Coder.decodeString(addressProof);
                }else if(fieldname.equalsIgnoreCase("ADDR_PROF_NUMBER")){
                    addressProofNo=fieldvalue;
                    addressProofNo=Base64Coder.decodeString(addressProofNo);
                }else if(fieldname.equalsIgnoreCase("ADDR_PROF_FILE")){
                    addressProofFile=fieldvalue;
                   // addressProofFile=Base64Coder.decodeString(addressProofFile);
                }else if(fieldname.equalsIgnoreCase("BIO_DATA")){
                    fpData=fieldvalue;
                 //   fpData=Base64Coder.decodeString(fpData);
                }else if(fieldname.equalsIgnoreCase("OTP")){
                    otp=fieldvalue;
                    otp=Base64Coder.decodeString(otp);
                }else if(fieldname.equalsIgnoreCase("SERVICE_TYPE")){
                    serviceType=fieldvalue;
                    System.out.println("len:"+serviceType.length());
                    serviceType=Base64Coder.decodeString(serviceType);
                }else if(fieldname.equalsIgnoreCase("TRANS_TYPE")){
                    transType=fieldvalue;
                    transType=Base64Coder.decodeString(transType);
                }else if(fieldname.equalsIgnoreCase("SKEY")){
                    skey=fieldvalue;
                    skey=Base64Coder.decodeString(skey);
                }
               
            
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
    
    
    
}
