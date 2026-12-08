package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class Cus_ProfileForm extends ActionForm {
	private int Customer_ID;
	private String Cus_MobileNo;
	private String Auth_Type;
	private String Subk_status;
	private String AccountOperationType;
	private String Account_No;
	public int getCustomer_ID() {
		return this.Customer_ID;
	}
	public void setCustomer_ID(int customer_ID) {
		this.Customer_ID = customer_ID;
	}
	public String getCus_MobileNo() {
		return this.Cus_MobileNo;
	}
	public void setCus_MobileNo(String cus_MobileNo) {
		this.Cus_MobileNo = cus_MobileNo;
	}
	public String getAuth_Type() {
		return this.Auth_Type;
	}
	public void setAuth_Type(String auth_Type) {
		this.Auth_Type = auth_Type;
	}
	public String getSubk_status() {
		return this.Subk_status;
	}
	public void setSubk_status(String subk_status) {
		this.Subk_status = subk_status;
	}
	public String getAccountOperationType() {
		return this.AccountOperationType;
	}
	public void setAccountOperationType(String accountOperationType) {
		this.AccountOperationType = accountOperationType;
	}
	public String getAccount_No() {
		return this.Account_No;
	}
	public void setAccount_No(String account_No) {
		this.Account_No = account_No;
	}

}
