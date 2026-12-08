package com.uniphore.forms;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import org.apache.struts.action.ActionForm;

public class DepositForm extends ActionForm {

    private String serviceType;
    private String bcoMobile;
    private int prizeMoney = 0;
    private String bcoPin, bcoID, saccount, daccount;
    private String rdTermType;
    private String rdTermAmt;

    public String getRdTermType() {
        return rdTermType;
    }

    public void setRdTermType(String rdTermType) {
        this.rdTermType = rdTermType;
    }

    public String getRdTermAmt() {
        return rdTermAmt;
    }

    public void setRdTermAmt(String rdTermAmt) {
        this.rdTermAmt = rdTermAmt;
    }

    
    
    
    
      private String fingerPrint;
        public String getFingerPrint() {
        return fingerPrint;
    }

    public void setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
    }
    
    public String getSaccount() {
        return saccount;
    }

    public void setSaccount(String saccount) {
        this.saccount = saccount;
    }

    public String getDaccount() {
        return daccount;
    }

    public void setDaccount(String daccount) {
        this.daccount = daccount;
    }
    private String srcCUSMob, srcCUSPIN, cusName, transType, bank, balance, status, reason, transDateTime;

    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    public String getBcoID() {
        return bcoID;
    }

    public void setBcoID(String bcoID) {
        this.bcoID = bcoID;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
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

    public String getTransid() {
        return transid;
    }

    public void setTransid(String transid) {
        this.transid = transid;
    }
    private String dstCUSMob, authType, isDummy, transAMT, channel, transid;

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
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

    public String getSrcCUSMob() {
        return srcCUSMob;
    }

    public void setSrcCUSMob(String srcCUSMob) {
        this.srcCUSMob = srcCUSMob;
    }

    public String getSrcCUSPIN() {
        return srcCUSPIN;
    }

    public void setSrcCUSPIN(String srcCUSPIN) {
        this.srcCUSPIN = srcCUSPIN;
    }

    public String getDstCUSMob() {
        return dstCUSMob;
    }

    public void setDstCUSMob(String dstCUSMob) {
        this.dstCUSMob = dstCUSMob;
    }

    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public String getIsDummy() {
        return isDummy;
    }

    public void setIsDummy(String isDummy) {
        this.isDummy = isDummy;
    }

    public String getTransAMT() {
        return transAMT;
    }

    public void setTransAMT(String transAMT) {
        this.transAMT = transAMT;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public void setPrizeMoney(int prizeMoney) {
        this.prizeMoney = prizeMoney;
    }
    
    public void initializeParameters(HashMap hm){
        
         try {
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
                if (hm.get("SOURCE_CUST_MOBILE") != null) {
                srcCUSMob=hm.get("SOURCE_CUST_MOBILE").toString();
                 srcCUSMob= Base64Coder.decodeString(srcCUSMob);
                }
                if (hm.get("SOURCE_CUST_PIN") != null) {
               srcCUSPIN=hm.get("SOURCE_CUST_PIN").toString();
                 srcCUSPIN= Base64Coder.decodeString(srcCUSPIN);  
                }
                if (hm.get("DEST_CUST_MOBILE") != null) {
                dstCUSMob=hm.get("DEST_CUST_MOBILE").toString();
                  dstCUSMob= Base64Coder.decodeString(dstCUSMob);  
                }
                if (hm.get("AUTH_TYPE") != null) {
                 authType=hm.get("AUTH_TYPE").toString();
                  authType= Base64Coder.decodeString(authType);  
                }
//                if (hm.get("IS_DUMMY") != null) {
//                    transGeneralForm.setIsDummy(hm.get("IS_DUMMY").toString());
//                }
                if (hm.get("TRANS_AMOUNT") != null) {
               transAMT=hm.get("TRANS_AMOUNT").toString();
               transAMT= Base64Coder.decodeString(transAMT);  
                }
                if (hm.get("CHANNEL") != null) {
               channel=hm.get("CHANNEL").toString();
               channel= Base64Coder.decodeString(channel);  
                }
                
                if (hm.get("RD_TERMTYPE") != null) {
               rdTermType=hm.get("RD_TERMTYPE").toString();
               rdTermType= Base64Coder.decodeString(rdTermType);  
                }
                                
                if (hm.get("RD_TERMAMT") != null) {
               rdTermAmt=hm.get("RD_TERMAMT").toString();
               rdTermAmt= Base64Coder.decodeString(rdTermAmt);  
                }
                
                
//                if (hm.get("USER_ID") != null) {
//                    transGeneralForm.setUserID(hm.get("USER_ID").toString());
//                }
//                if (hm.get("PASSWORD") != null) {
//                    transGeneralForm.setPassWord(hm.get("PASSWORD").toString());
//                }
//                if (hm.get("AUTH_KEY") != null) {
//                    transGeneralForm.setAuthKey(hm.get("AUTH_KEY").toString());
//                }

                if (hm.get("BIO_DATA") != null) {
                 fingerPrint=hm.get("BIO_DATA").toString();
                }
               // logger.info("Customer FP:"+transGeneralForm.getFingerPrint());
                
                
                
                
       /*         if (hm.get("SUBSCRIBER_ID") != null) {
                    transGeneralForm.setSubscrID(hm.get("SUBSCRIBER_ID").toString());
                }

                if (hm.get("SERVICE_PRO") != null) {
                    transGeneralForm.setServicePro(hm.get("SERVICE_PRO").toString());
                }

                if(hm.get("MANAGER_MOBILE")!=null){
                    transGeneralForm.setManagerMobile(hm.get("MANAGER_MOBILE").toString());
                }
                if(hm.get("MANAGER_PIN")!=null){
                    transGeneralForm.setManagerPin(hm.get("MANAGER_PIN").toString());
                }


                if (hm.get("STAFF_MOBILE") != null) {
                    transGeneralForm.setStaffMobile(hm.get("STAFF_MOBILE").toString());
                }

                if (hm.get("STAFF_PIN") != null) {
                    transGeneralForm.setStaffPin(hm.get("STAFF_PIN").toString());
                }

                if (hm.get("CUS_MOBILE") != null) {
                 transGeneralForm.setCusMobileNo(hm.get("CUS_MOBILE").toString());
                }

                if (hm.get("CUS_PIN") != null) {
                    transGeneralForm.setCusPin(hm.get("CUS_PIN").toString());
                }

                if (hm.get("REG_FP_FLAG") != null) {
                    transGeneralForm.setRegFPFlag(hm.get("REG_FP_FLAG").toString());
                }

*/

            } catch (Exception e) {
                e.printStackTrace();
               
            }
        
    }
    
    
    
}
