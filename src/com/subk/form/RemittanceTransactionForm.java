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
public class RemittanceTransactionForm extends ActionForm {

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
    private String transAmt;
    private String saveBenificiary;
    private String fpData;
    private String otp;
    private String serviceType;
    private String transType;
    private String bcoID;
    private String villageID;
    private String bcoBank;
//    private String cusID;
    private String paymentMode;
    private String skey;
    private String datetime;
    private String transID;
    private String stan;
    private String ucid;
    private String transStatus;
    private String readStatus;
    
    
    private String refundStatus;
    private String remarks;
    
    private String status;
    private String reason;

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    
    
    public String getRefundStatus() {
        return refundStatus;
    }

    public void setRefundStatus(String refundStatus) {
        this.refundStatus = refundStatus;
    }

    
    
    
    public String getReadStatus() {
        return readStatus;
    }

    public void setReadStatus(String readStatus) {
        this.readStatus = readStatus;
    }

    public String getTransStatus() {
        return transStatus;
    }

    public void setTransStatus(String transStatus) {
        this.transStatus = transStatus;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getTransID() {
        return transID;
    }

    public void setTransID(String transID) {
        this.transID = transID;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getUcid() {
        return ucid;
    }

    public void setUcid(String ucid) {
        this.ucid = ucid;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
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

    public String getTransAmt() {
        return transAmt;
    }

    public void setTransAmt(String transAmt) {
        this.transAmt = transAmt;
    }

    public String getSaveBenificiary() {
        return saveBenificiary;
    }

    public void setSaveBenificiary(String saveBenificiary) {
        this.saveBenificiary = saveBenificiary;
    }

    public String getFpData() {
        return fpData;
    }

    public void setFpData(String fpData) {
        this.fpData = fpData;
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

    public String getBcoBank() {
        return bcoBank;
    }

    public void setBcoBank(String bcoBank) {
        this.bcoBank = bcoBank;
    }

    public String getSkey() {
        return skey;
    }

    public void setSkey(String skey) {
        this.skey = skey;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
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

    public void initParameters(HashMap hm) {
        try {
//            if (hm.get("ADD_LINE1") != null) {
//                benAddLine1 = hm.get("ADD_LINE1").toString();
//                benAddLine1 = Base64Coder.decodeString(benAddLine1);
//            }
//
//            if (hm.get("ADD_LINE2") != null) {
//                benAddLine2 = hm.get("ADD_LINE2").toString();
//                benAddLine2 = Base64Coder.decodeString(benAddLine2);
//            }
//
//            if (hm.get("CITY") != null) {
//                benCity = hm.get("CITY").toString();
//                benCity = Base64Coder.decodeString(benCity);
//            }
//
//            if (hm.get("STATE") != null) {
//                benState = hm.get("STATE").toString();
//                benState = Base64Coder.decodeString(benState);
//            }
//
//            if (hm.get("PINCODE") != null) {
//                benPincode = hm.get("PINCODE").toString();
//                benPincode = Base64Coder.decodeString(benPincode);
//            }

            if (hm.get("SERVICE_TYPE") != null) {
                serviceType = hm.get("SERVICE_TYPE").toString();
                serviceType = Base64Coder.decodeString(serviceType);
            }
            if (hm.get("TRANS_TYPE") != null) {
                transType = hm.get("TRANS_TYPE").toString();
                transType = Base64Coder.decodeString(transType);
            }
            if (hm.get("BCO_MOBILE") != null) {
                bcoMobile = hm.get("BCO_MOBILE").toString();
                bcoMobile = Base64Coder.decodeString(bcoMobile);
            }

            if (hm.get("BCO_PIN") != null) {
                bcoPin = hm.get("BCO_PIN").toString();
                bcoPin = Base64Coder.decodeString(bcoPin);
            }
            if (hm.get("CUS_MOBILE") != null) {
                cusMobile = hm.get("CUS_MOBILE").toString();
                cusMobile = Base64Coder.decodeString(cusMobile);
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

            if (hm.get("PAYMENT_MODE") != null) {
                paymentMode = hm.get("PAYMENT_MODE").toString();
                paymentMode = Base64Coder.decodeString(paymentMode);
            }




            if (hm.get("SKEY") != null) {
                skey = hm.get("SKEY").toString();
                skey = Base64Coder.decodeString(skey);
            }

            if (hm.get("OTP") != null) {
                otp = hm.get("OTP").toString();
                otp = Base64Coder.decodeString(otp);
            }


            if (hm.get("BIO_DATA") != null) {
                fpData = hm.get("BIO_DATA").toString();
            }

            if (hm.get("TRANS_AMOUNT") != null) {
                transAmt = hm.get("TRANS_AMOUNT").toString();
                transAmt = Base64Coder.decodeString(transAmt);

            }

            if (hm.get("TRANS_ID") != null) {
                transID = hm.get("TRANS_ID").toString();
                transID = Base64Coder.decodeString(transID);

            }

        } catch (Exception e) {
            System.out.println("Exception:"+e);
        }



    }
}
