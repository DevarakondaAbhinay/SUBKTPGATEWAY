package com.uniphore.forms;

import org.apache.struts.action.ActionForm;
/**
 * 
 * @author Thaneswaran KC
 *
 */
public class ResponseCodeForm extends ActionForm{

	private String id ;
	private String response;
	private String respCode;
	private String bank_Associated;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
	public String getRespCode() {
		return respCode;
	}
	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}
	public String getBank_Associated() {
		return bank_Associated;
	}
	public void setBank_Associated(String bank_Associated) {
		this.bank_Associated = bank_Associated;
	}
	

}
