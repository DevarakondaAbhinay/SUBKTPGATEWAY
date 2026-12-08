package com.uniphore.forms;

import org.apache.struts.action.ActionForm;
/**
 * 
 * @author Thaneswaran KC
 *
 */
public class STANForm extends ActionForm{

	private long stanvalue;
	
	private String stanBankID;

	public long getStanvalue() {
		return stanvalue;
	}

	public void setStanvalue(long stanvalue) {
		this.stanvalue = stanvalue;
	}

	public String getStanBankID() {
		return stanBankID;
	}

	public void setStanBankID(String stanBankID) {
		this.stanBankID = stanBankID;
	}
	

	
}
