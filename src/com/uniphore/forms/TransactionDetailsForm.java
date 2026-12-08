package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

/**
 *
 * @author Thaneswaran KC
 *
 */
public class TransactionDetailsForm extends ActionForm {

    private String srcCUSMob;
    private String cusMob;
    private String srcCUSPIN;
    private String authType;
    private String dstCUSMob;
    private int transAMT;
    private String isDummy;
    private String channel;
    private String bcoDistrict;
    private int bcoID;
    private String bcoName;
    private String bcoState;
    private String bcoBank;
    private String bcoReason;
    private String bcoStatus;
    private long ucid;
    private String serviceType;
    private String bcoMobile;
    private String bcoPin;
    private String bcoLocation;
    private String bcoDesp;
    private String tranID;
    private String transDateTime;
    private String transType;
    private String srcBal;
    private String dstBal;
    private String subscriberId;
    private String cusName;
    //private String channel1;
    //private int processStatus;
    private long stan;
    private long transID;
    private String remarks;
    private String status;
    private String receiptId;
    private String empID;
    private String spTransId;
    private String subkRRN;

    public String getSpTransId() {
        return spTransId;
    }

    public void setSpTransId(String spTransId) {
        this.spTransId = spTransId;
    }

    public String getSubkRRN() {
        return subkRRN;
    }

    public void setSubkRRN(String subkRRN) {
        this.subkRRN = subkRRN;
    }

    public String getEmpID() {
        return empID;
    }

    public void setEmpID(String empID) {
        this.empID = empID;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(String receiptId) {
        this.receiptId = receiptId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public long getTransID() {
        return transID;
    }

    public void setTransID(long transID) {
        this.transID = transID;
    }
    private String transStatus;

    //zahir
    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public long getUcid() {
        return ucid;
    }

    public void setUcid(long uniqueint) {
        this.ucid = uniqueint;
    }

    public String getCusMob() {
        return cusMob;
    }

    public void setCusMob(String cusMob) {
        this.cusMob = cusMob;
    }

    public long getStan() {
        return stan;
    }

    public void setStan(long stan) {
        this.stan = stan;
    }

    public String getTransStatus() {
        return transStatus;
    }

    public void setTransStatus(String transStatus) {
        this.transStatus = transStatus;
    }

    public String getCapDateTime() {
        return capDateTime;
    }

    public void setCapDateTime(String capDateTime) {
        this.capDateTime = capDateTime;
    }
    private String capDateTime;
    //private String transType;

    /*
     public int getProcessStatus() {
     return processStatus;
     }
     public void setProcessStatus(int processStatus) {
     this.processStatus = processStatus;
     }
     */
    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getTranID() {
        return tranID;
    }

    public void setTranID(String tranID) {
        this.tranID = tranID;
    }

    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getSrcBal() {
        return srcBal;
    }

    public void setSrcBal(String srcBal) {
        this.srcBal = srcBal;
    }

    public String getDstBal() {
        return dstBal;
    }

    public void setDstBal(String dstBal) {
        this.dstBal = dstBal;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getBcoDesp() {
        return bcoDesp;
    }

    public void setBcoDesp(String bcoDesp) {
        this.bcoDesp = bcoDesp;
    }
    private String cusMobileNo;

    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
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

    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public String getDstCUSMob() {
        return dstCUSMob;
    }

    public void setDstCUSMob(String dstCUSMob) {
        this.dstCUSMob = dstCUSMob;
    }

    public int getTransAMT() {
        return transAMT;
    }

    public void setTransAMT(int i) {
        this.transAMT = i;
    }

    public String getIsDummy() {
        return isDummy;
    }

    public void setIsDummy(String isDummy) {
        this.isDummy = isDummy;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getBcoDistrict() {
        return bcoDistrict;
    }

    public void setBcoDistrict(String bcoDistrict) {
        this.bcoDistrict = bcoDistrict;
    }

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getBcoName() {
        return bcoName;
    }

    public void setBcoName(String bcoName) {
        this.bcoName = bcoName;
    }

    public String getBcoState() {
        return bcoState;
    }

    public void setBcoState(String bcoState) {
        this.bcoState = bcoState;
    }

    public String getBcoBank() {
        return bcoBank;
    }

    public void setBcoBank(String bcoBank) {
        this.bcoBank = bcoBank;
    }

    public String getBcoReason() {
        return bcoReason;
    }

    public void setBcoReason(String bcoReason) {
        this.bcoReason = bcoReason;
    }

    public String getBcoStatus() {
        return bcoStatus;
    }

    public void setBcoStatus(String bcoStatus) {
        this.bcoStatus = bcoStatus;
    }

    public String getBcoLocation() {
        return bcoLocation;
    }

    public void setBcoLocation(String bcoLocation) {
        this.bcoLocation = bcoLocation;
    }
}
