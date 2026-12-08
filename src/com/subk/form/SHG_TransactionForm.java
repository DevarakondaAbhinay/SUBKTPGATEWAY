/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Suresh
 */
@XmlRootElement(name = "TP_GATEWAY")
public class SHG_TransactionForm extends AEPS_TransactionForm{
    private String accountInfo;
    
    private String srcAadhaarNo1;
    private String sessionKey1;
    private String publicKeyExpDate1;
    private String hmac1;
    private String posMode1;

    private String fingerPrint1;

    private String dpId1;
    private String rdServiceId1;
    private String rdServiceVersion1;
    private String dc1;
    private String mi1;
    private String mc1;
    
    private String groupAccNo;

    public String getAccountInfo() {
        return accountInfo;
    }

    public void setAccountInfo(String accountInfo) {
        this.accountInfo = accountInfo;
    }

    public String getSrcAadhaarNo1() {
        return srcAadhaarNo1;
    }

    public void setSrcAadhaarNo1(String srcAadhaarNo1) {
        this.srcAadhaarNo1 = srcAadhaarNo1;
    }
    
    public String getSessionKey1() {
        return sessionKey1;
    }

    public void setSessionKey1(String sessionKey1) {
        this.sessionKey1 = sessionKey1;
    }

    public String getPublicKeyExpDate1() {
        return publicKeyExpDate1;
    }

    public void setPublicKeyExpDate1(String publicKeyExpDate1) {
        this.publicKeyExpDate1 = publicKeyExpDate1;
    }

    public String getHmac1() {
        return hmac1;
    }

    public void setHmac1(String hmac1) {
        this.hmac1 = hmac1;
    }

    public String getPosMode1() {
        return posMode1;
    }

    public void setPosMode1(String posMode1) {
        this.posMode1 = posMode1;
    }

    public String getFingerPrint1() {
        return fingerPrint1;
    }

    public void setFingerPrint1(String fingerPrint1) {
        this.fingerPrint1 = fingerPrint1;
    }

    public String getDpId1() {
        return dpId1;
    }

    public void setDpId1(String dpId1) {
        this.dpId1 = dpId1;
    }

    public String getRdServiceId1() {
        return rdServiceId1;
    }

    public void setRdServiceId1(String rdServiceId1) {
        this.rdServiceId1 = rdServiceId1;
    }

    public String getRdServiceVersion1() {
        return rdServiceVersion1;
    }

    public void setRdServiceVersion1(String rdServiceVersion1) {
        this.rdServiceVersion1 = rdServiceVersion1;
    }

    public String getDc1() {
        return dc1;
    }

    public void setDc1(String dc1) {
        this.dc1 = dc1;
    }

    public String getMi1() {
        return mi1;
    }

    public void setMi1(String mi1) {
        this.mi1 = mi1;
    }

    public String getMc1() {
        return mc1;
    }

    public void setMc1(String mc1) {
        this.mc1 = mc1;
    }

    public String getGroupAccNo() {
        return groupAccNo;
    }

    public void setGroupAccNo(String groupAccNo) {
        this.groupAccNo = groupAccNo;
    }
    
    
    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);
        try {
            if (hm.get("SOURCE_AADHAAR_NO1") != null) {
                srcAadhaarNo1 = Base64Coder.decodeString(hm.get("SOURCE_AADHAAR_NO1").toString());
            }
            
            if (hm.get("SKEY1") != null) {
                sessionKey1 = (hm.get("SKEY1").toString());
            }
            
            if (hm.get("EXPDATE1") != null) {
                publicKeyExpDate1 = Base64Coder.decodeString(hm.get("EXPDATE1").toString());
            }
            
            if (hm.get("HMAC1") != null) {
                hmac1 = (hm.get("HMAC1").toString());
            }
            
            if (hm.get("POS_MODE1") != null) {
                posMode1 = Base64Coder.decodeString(hm.get("POS_MODE1").toString());
            }
            
            if (hm.get("BIO_DATA1") != null) {
                fingerPrint1 = (hm.get("BIO_DATA1").toString());
            }
            
            if (hm.get("DPID1") != null) {
                dpId1 = Base64Coder.decodeString(hm.get("DPID1").toString());
            }
            
            if (hm.get("RDSID1") != null) {
                rdServiceId1 = Base64Coder.decodeString(hm.get("RDSID1").toString());
            }
            
            if (hm.get("RDSVER1") != null) {
                rdServiceVersion1 = Base64Coder.decodeString(hm.get("RDSVER1").toString());
            }
            
            if (hm.get("DC1") != null) {
                dc1 = Base64Coder.decodeString(hm.get("DC1").toString());
            }
            
            if (hm.get("MI1") != null) {
                mi1 = Base64Coder.decodeString(hm.get("MI1").toString());
            }
            
            if (hm.get("MC1") != null) {
                mc1 = Base64Coder.decodeString(hm.get("MC1").toString());
            }
            
            if (hm.get("GROUPACCNO") != null) {
                groupAccNo = Base64Coder.decodeString(hm.get("GROUPACCNO").toString());
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
