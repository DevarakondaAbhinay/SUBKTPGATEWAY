package com.uniphore.forms;

import org.apache.struts.action.ActionForm;
/**
 * 
 * @author Thaneswaran KC
 *
 */
public class MiniTransactionForm extends ActionForm{

	private String serviceType ;
	private String bcoMobile;
	private String bcoPin;
	private String srcCUSMob;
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
	private String ucid;
        
       private String fingerPrint;
        public String getFingerPrint() {
        return fingerPrint;
    }

    public void setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
    }
	public String getServiceType() {
		return serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getUcid() {
		return ucid;
	}
	public void setUcid(String ucid) {
		this.ucid = ucid;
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
	private String bcoLocation;
	private String bcoDesp;
	private String tranID;
	private String transDateTime;
	private String transType;
	private String srcBal;
	private String dstBal;
	
	private String cusName;
	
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
	public void setTransAMT(int transAMT) {
		this.transAMT = transAMT;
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
