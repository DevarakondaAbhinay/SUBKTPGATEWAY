package com.uniphore.forms;

import org.apache.struts.action.ActionForm;
/**
 * 
 * @author Thaneswaran KC
 *
 */
public class ErrorUCIDFormTrans extends ActionForm{

	private long ucid;
	private long stan;
	private String authStatus;
	private String cusSRCACC;
	public String getCusSRCACC() {
		return cusSRCACC;
	}
	public void setCusSRCACC(String cusSRCACC) {
		this.cusSRCACC = cusSRCACC;
	}
	public String getCusDSTACC() {
		return cusDSTACC;
	}
	public void setCusDSTACC(String cusDSTACC) {
		this.cusDSTACC = cusDSTACC;
	}
	private String cusDSTACC;
	private String cusMobile;
	private String rescode;
	private String desp;
	public String getRescode() {
		return rescode;
	}
	public void setRescode(String rescode) {
		this.rescode = rescode;
	}
	public String getDesp() {
		return desp;
	}
	public void setDesp(String desp) {
		this.desp = desp;
	}
	private String bank;
	//private String cusMobile;
	private long bcoID;
	public long getStan() {
		return stan;
	}
	public void setStan(long stan) {
		this.stan = stan;
	}
	private long transID;
	private String tranID;
	private String tranIDStatus;
	public String getTranIDStatus() {
		return tranIDStatus;
	}
	public void setTranIDStatus(String tranIDStatus) {
		this.tranIDStatus = tranIDStatus;
	}
	private String transDateTime;
	private String srcBal;
	public String getTranID() {
		return tranID;
	}
	public void setTranID(String tranID) {
		this.tranID = tranID;
	}
	public String getTransDateTime() {
		return transDateTime;
	}
	public void setTransDateTime(String transDateTime) {
		this.transDateTime = transDateTime;
	}
	public String getSrcBal() {
		return srcBal;
	}
	public void setSrcBal(String srcBal) {
		this.srcBal = srcBal;
	}
	
	
	
	

	public long getBcoID() {
		return bcoID;
	}
	public void setBcoID(long bcoID) {
		this.bcoID = bcoID;
	}
	public long getTransID() {
		return transID;
	}
	public void setTransID(long transID) {
		this.transID = transID;
	}
	public String getBank() {
		return bank;
	}
	public void setBank(String bank) {
		this.bank = bank;
	}
	public long getUcid() {
		return ucid;
	}
	public void setUcid(long ucid) {
		this.ucid = ucid;
	}
	public String getAuthStatus() {
		return authStatus;
	}
	public void setAuthStatus(String authStatus) {
		this.authStatus = authStatus;
	}
	public String getCusMobile() {
		return cusMobile;
	}
	public void setCusMobile(String cusMobile) {
		this.cusMobile = cusMobile;
	}
	

}
