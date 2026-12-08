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
public class RemittanceBenificiaryForm extends ActionForm{
    
    private String bcoMobile;
    private String bcoPin;
    private String cusMobile;
    private String benMobile;
   
    private String benName;
    private String benAddLine1;
    private String benAddLine2;
    private String benCity;
    private String benState;
    private String benPincode;
    private String benAcNumber;
    private String benAcType;
    private String benBank;
    private String benIFSCcode;
    private String benEMail;
 //   private String removeOldBen;
    private String oldBenID;
    private String bcoBank;
    private String datetime;
    private String benificiaryDetails;
    private String benId;
    
    private String paymentMode;
    
    private String status;
    private String reason;

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    
    
    
    
    public String getBenificiaryDetails() {
        return benificiaryDetails;
    }

    public void setBenificiaryDetails(String benificiaryDetails) {
        this.benificiaryDetails = benificiaryDetails;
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

    public String getBenMobile() {
        return benMobile;
    }

    public void setBenMobile(String benMobile) {
        this.benMobile = benMobile;
    }

    public String getBenName() {
        return benName;
    }

    public void setBenName(String benName) {
        this.benName = benName;
    }

    public String getBenAddLine1() {
        return benAddLine1;
    }

    public void setBenAddLine1(String benAddLine1) {
        this.benAddLine1 = benAddLine1;
    }

    public String getBenAddLine2() {
        return benAddLine2;
    }

    public void setBenAddLine2(String benAddLine2) {
        this.benAddLine2 = benAddLine2;
    }

    public String getBenCity() {
        return benCity;
    }

    public void setBenCity(String benCity) {
        this.benCity = benCity;
    }

    public String getBenState() {
        return benState;
    }

    public void setBenState(String benState) {
        this.benState = benState;
    }

    public String getBenPincode() {
        return benPincode;
    }

    public void setBenPincode(String benPincode) {
        this.benPincode = benPincode;
    }

    public String getBenAcNumber() {
        return benAcNumber;
    }

    public void setBenAcNumber(String benAcNumber) {
        this.benAcNumber = benAcNumber;
    }

    public String getBenAcType() {
        return benAcType;
    }

    public void setBenAcType(String benAcType) {
        this.benAcType = benAcType;
    }

    public String getBenBank() {
        return benBank;
    }

    public void setBenBank(String benBank) {
        this.benBank = benBank;
    }

    public String getBenIFSCcode() {
        return benIFSCcode;
    }

    public void setBenIFSCcode(String benIFSCcode) {
        this.benIFSCcode = benIFSCcode;
    }

    public String getBenEMail() {
        return benEMail;
    }

    public void setBenEMail(String benEMail) {
        this.benEMail = benEMail;
    }

 /*   public String getRemoveOldBen() {
        return removeOldBen;
    }

    public void setRemoveOldBen(String removeOldBen) {
        this.removeOldBen = removeOldBen;
    }
*/
    public String getOldBenID() {
        return oldBenID;
    }

    public void setOldBenID(String oldBenID) {
        this.oldBenID = oldBenID;
    }

    public String getBcoBank() {
        return bcoBank;
    }

    public void setBcoBank(String bcoBank) {
        this.bcoBank = bcoBank;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public String getBenId() {
        return benId;
    }

    public void setBenId(String benId) {
        this.benId = benId;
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
                
                if (hm.get("BEN_MOBILE") != null) {
                benMobile = hm.get("BEN_MOBILE").toString();
                benMobile = Base64Coder.decodeString(benMobile);
            }


            if (hm.get("BEN_NAME") != null) {
                benName = hm.get("BEN_NAME").toString();
                benName = Base64Coder.decodeString(benName);
            }

            if (hm.get("BEN_ADDLINE1") != null) {
                benAddLine1 = hm.get("BEN_ADDLINE1").toString();
                benAddLine1 = Base64Coder.decodeString(benAddLine1);
            }

            if (hm.get("BEN_ADDLINE2") != null) {
                benAddLine2 = hm.get("BEN_ADDLINE2").toString();
                benAddLine2 = Base64Coder.decodeString(benAddLine2);
            }

            if (hm.get("BEN_CITY") != null) {
                benCity = hm.get("BEN_CITY").toString();
                benCity = Base64Coder.decodeString(benCity);
            }

            if (hm.get("BEN_STATE") != null) {
                benState = hm.get("BEN_STATE").toString();
                benState = Base64Coder.decodeString(benState);
            }

            if (hm.get("BEN_PINCODE") != null) {
                benPincode = hm.get("BEN_PINCODE").toString();
                benPincode = Base64Coder.decodeString(benPincode);
            }

            if (hm.get("BEN_ACNO") != null) {
                benAcNumber = hm.get("BEN_ACNO").toString();
                benAcNumber = Base64Coder.decodeString(benAcNumber);
            }


            if (hm.get("BEN_ACTYPE") != null) {
                benAcType = hm.get("BEN_ACTYPE").toString();
                benAcType = Base64Coder.decodeString(benAcType);
            }

            if (hm.get("BEN_BANK") != null) {
                benBank = hm.get("BEN_BANK").toString();
                benBank = Base64Coder.decodeString(benBank);
            }
            
                  if (hm.get("BEN_IFSC_CODE") != null) {
                benIFSCcode = hm.get("BEN_IFSC_CODE").toString();
                benIFSCcode = Base64Coder.decodeString(benIFSCcode);
            }      
            
             if (hm.get("BEN_EMAIL") != null) {
                benEMail = hm.get("BEN_EMAIL").toString();
                benEMail = Base64Coder.decodeString(benEMail);
            } 
                  

            } catch (Exception e) {
                e.printStackTrace();
               
            }
        
        
        
    }
    
    
    
    
    
}
