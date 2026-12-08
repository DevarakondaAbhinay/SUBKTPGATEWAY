package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class Outdial_form extends ActionForm {
	//private int id;
	private long outDialID;
	private long transOutID;
        private String bcoPin;
	private String getDummy;
	public String getBcoPin() {
		return bcoPin;
	}
	public void setBcoPin(String bcoPin) {
		this.bcoPin = bcoPin;
	}
	public String getGetDummy() {
		return getDummy;
	}
	public void setGetDummy(String getDummy) {
		this.getDummy = getDummy;
	}

	public long getTransOutID() {
		return transOutID;
	}
	public void setTransOutID(long transOutID) {
		this.transOutID = transOutID;
	}
	public long getStanOutID() {
		return stanOutID;
	}
	public void setStanOutID(long stanOutID) {
		this.stanOutID = stanOutID;
	}
	private long stanOutID;
	public long getOutDialID() {
		return outDialID;
	}
	public void setOutDialID(long outDialID) {
		this.outDialID = outDialID;
	}
	private String callToMobilenumber;
	private String toMobilenumber;
	public String getToMobilenumber() {
		return toMobilenumber;
	}
	public void setToMobilenumber(String toMobilenumber) {
		this.toMobilenumber = toMobilenumber;
	}
	private String optOutLang;
	public String getOptOutLang() {
		return optOutLang;
	}
	public void setOptOutLang(String optOutLang) {
		this.optOutLang = optOutLang;
	}
	private int isLocked;
	private int retry;
	private String service;
	private int amount;
	private int authStatus;
	public int getAuthStatus() {
		return authStatus;
	}
	public void setAuthStatus(int authStatus) {
		this.authStatus = authStatus;
	}
	private long ucid;
	private String bcoMobileNumber;
	
	
	public String getBcoMobileNumber() {
		return bcoMobileNumber;
	}
	public void setBcoMobileNumber(String bcoMobileNumber) {
		this.bcoMobileNumber = bcoMobileNumber;
	}
	/*public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}*/
	public String getCallToMobilenumber() {
		return callToMobilenumber;
	}
	public void setCallToMobilenumber(String callToMobilenumber) {
		this.callToMobilenumber = callToMobilenumber;
	}
	public int getIsLocked() {
		return isLocked;
	}
	public void setIsLocked(int isLocked) {
		this.isLocked = isLocked;
	}
	public int getRetry() {
		return retry;
	}
	public void setRetry(int retry) {
		this.retry = retry;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public long getUcid() {
		return ucid;
	}
	public void setUcid(long ucid) {
		this.ucid = ucid;
	}
	

}
