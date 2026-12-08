package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class BCORegEmpAccess_Actionform extends ActionForm {
	
	private String mobile;
	private String pin;
	
	
	
	public String getMobile() {
		return this.mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getPin() {
		return this.pin;
	}
	public void setPin(String pin) {
		this.pin = pin;
	}
	

}
