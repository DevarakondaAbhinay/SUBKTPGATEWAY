package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class ISORequestForm extends ActionForm {
	private long stn;
	private String ser1;
	private long transNumber;
	
	
	public long getTransNumber() {
		return transNumber;
	}
	public void setTransNumber(long transNumber) {
		this.transNumber = transNumber;
	}
	public long getStn() {
		return stn;
	}
	public void setStn(long stn) {
		this.stn = stn;
	}
	public String getSer1() {
		return ser1;
	}
	public void setSer1(String ser1) {
		this.ser1 = ser1;
	}

}
