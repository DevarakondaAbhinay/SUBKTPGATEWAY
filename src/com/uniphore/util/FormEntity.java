package com.uniphore.util;

import org.apache.struts.action.ActionForm;

public class FormEntity extends ActionForm{
	private String serviceType;
	private String bcoMobile;
	private String bcoPin;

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
	

}
