package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class WithDrawalForm extends ActionForm {

    private String serviceType;
    private String bcoMobile;
    private String bcoPin, bcoID;
    private String unique, saccount, daccount;
    // add a new variable for prize money
    private int prizeMoney = 0;
   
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

    public String getUnique() {
        return unique;
    }

    public void setUnique(String unique) {
        this.unique = unique;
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
}
