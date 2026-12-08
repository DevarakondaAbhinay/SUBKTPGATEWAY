package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class BCORegistration_Actionform extends ActionForm {
	
	private String staffMobile;
	private String staffPin;
	private String service;
	private String bcoMobile;
	private String bcoPin;
	private String reason;
	private String returncode;
	private int bcoID;
	
	//
	public String getReason() {
		return this.reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getReturncode() {
		return this.returncode;
	}
	public void setReturncode(String returncode) {
		this.returncode = returncode;
	}
	public int getBcoID() {
		return this.bcoID;
	}
	public void setBcoID(int bcoID) {
		this.bcoID = bcoID;
	}
	public String getStaffMobile() {
		return this.staffMobile;
	}
	public void setStaffMobile(String staffMobile) {
		this.staffMobile = staffMobile;
	}
	public String getStaffPin() {
		return this.staffPin;
	}
	public void setStaffPin(String staffPin) {
		this.staffPin = staffPin;
	}
	public String getService() {
		return this.service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getBcoMobile() {
		return this.bcoMobile;
	}
	public void setBcoMobile(String bcoMobile) {
		this.bcoMobile = bcoMobile;
	}
	public String getBcoPin() {
		return this.bcoPin;
	}
	public void setBcoPin(String bcoPin) {
		this.bcoPin = bcoPin;
	}
	
	

}
