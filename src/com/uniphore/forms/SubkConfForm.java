package com.uniphore.forms;

import org.apache.struts.action.ActionForm;
/**
 * 
 * @author Thaneswaran KC
 *
 */
public class SubkConfForm extends ActionForm{

	private String subkAcc;
	
	public String getSubkAcc() {
		return subkAcc;
	}
	public void setSubkAcc(String subkAcc) {
		this.subkAcc = subkAcc;
	}

	private String isoService;
	public String getIsoService() {
		return isoService;
	}
	public void setIsoService(String isoService) {
		this.isoService = isoService;
	}
	/*
	public int getSubkAcc() {
		return subkAcc;
	}
	public void setSubkAcc(int subkAcc) {
		this.subkAcc = subkAcc;
	}
	*/
	public String getSubkBankID() {
		return subkBankID;
	}
	public void setSubkBankID(String subkBankID) {
		this.subkBankID = subkBankID;
	}
	public String getSubkBank() {
		return subkBank;
	}
	public void setSubkBank(String subkBank) {
		this.subkBank = subkBank;
	}
	public String getSubkMobile() {
		return subkMobile;
	}
	public void setSubkMobile(String subkMobile) {
		this.subkMobile = subkMobile;
	}

	private String subkBankID;
	private String subkBank;
	private String subkMobile;
	private String subkCusID;
	public String getSubkCusID() {
		return subkCusID;
	}
	public void setSubkCusID(String subkCusID) {
		this.subkCusID = subkCusID;
	}
	
}
