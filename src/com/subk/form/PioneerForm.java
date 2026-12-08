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
 * @author Ramakrishna
 */
public class PioneerForm extends ActionForm {

    private String bcoMobile;
    private String bcoPin;
    private String farmerMobile;
    private String farmerName;
    private String status;
    private String reason;
    private String otp;
    private String skey;
    private String transType;
    
     public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }
    
     public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getSkey() {
        return skey;
    }

    public void setSkey(String skey) {
        this.skey = skey;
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

    public String getFarmerMobile() {
        return farmerMobile;
    }

    public void setFarmerMobile(String farmerMobile) {
        this.farmerMobile = farmerMobile;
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

    public boolean initProperites(HashMap<String, String> map) {


        if (map.get("BCO_MOBILE") != null) {
            bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE"));
        }
        if (map.get("BCO_PIN") != null) {
            bcoPin = Base64Coder.decodeString(map.get("BCO_PIN"));
        }


        if (map.get("FARMER_MOBILE") != null) {
            farmerMobile = Base64Coder.decodeString(map.get("FARMER_MOBILE"));
        }

          if (map.get("FARMER_NAME") != null) {
            farmerName = Base64Coder.decodeString(map.get("FARMER_NAME"));
        }
          
          
        if (map.get("OTP") != null) {
            otp = Base64Coder.decodeString(map.get("OTP"));
        }

        if (map.get("SKEY") != null) {
            skey = Base64Coder.decodeString(map.get("SKEY"));
        }
        
        
        if (map.get("SERVICE_TYPE") != null) {
            transType = Base64Coder.decodeString(map.get("SERVICE_TYPE"));
        }

        return true;

    }
}
