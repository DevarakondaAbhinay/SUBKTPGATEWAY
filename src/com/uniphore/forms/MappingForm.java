package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class MappingForm extends ActionForm {
	/**
	 * 
	 */
	private String subkMapBank_ID;

	public String getSubkMapBank_ID() {
		return subkMapBank_ID;
	}
	public void setSubkMapBank_ID(String subkMapBank_ID) {
		this.subkMapBank_ID = subkMapBank_ID;
	}
	private int  sno ;
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	private String subkMapUrl;
	public String getSubkMapUrl() {
		return subkMapUrl;
	}
	public void setSubkMapUrl(String subkMapUrl) {
		this.subkMapUrl = subkMapUrl;
	}
	public String getSubkMapBank() {
		return subkMapBank;
	}
	public void setSubkMapBank(String subkMapBank) {
		this.subkMapBank = subkMapBank;
	}
	public String getSubkMapStaticIP() {
		return subkMapStaticIP;
	}
	public void setSubkMapStaticIP(String subkMapStaticIP) {
		this.subkMapStaticIP = subkMapStaticIP;
	}
	private String subkMapBank;
	private String subkMapStaticIP;


}
