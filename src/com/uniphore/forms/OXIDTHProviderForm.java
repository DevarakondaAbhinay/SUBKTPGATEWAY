package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class OXIDTHProviderForm extends ActionForm {
	private int iD;
	private String provider;
	public int getiD() {
		return iD;
	}
	public void setiD(int iD) {
		this.iD = iD;
	}
	public String getProvider() {
		return provider;
	}
	public void setProvider(String provider) {
		this.provider = provider;
	}
	
}
