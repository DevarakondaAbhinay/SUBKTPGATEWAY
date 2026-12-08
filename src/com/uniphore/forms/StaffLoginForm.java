package com.uniphore.forms;

import org.apache.struts.action.ActionForm;
/**
 * 
 * @author Thaneswaran KC
 *
 */
public class StaffLoginForm extends ActionForm{

	private String serviceType;
	private long refID;
	private String staffMobile;
	private String staffPin;
	private String staffDistrict;
	private String staffID;
	public String getStaffID() {
		return staffID;
	}
	public void setStaffID(String staffID) {
		this.staffID = staffID;
	}
	private String staffLocation;
	private String staffName;
	private String staffState;
	private String staffReason;
	private String staffBank;
	private String staffStatus;
	private String transService;
	private String staffDesp;
	private String staffAccess;
	public String getStaffAccess() {
		return staffAccess;
	}
	public void setStaffAccess(String staffAccess) {
		this.staffAccess = staffAccess;
	}
	public String getStaffDesp() {
		return staffDesp;
	}
	public void setStaffDesp(String staffDesp) {
		this.staffDesp = staffDesp;
	}
	public String getServiceType() {
		return serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public long getRefID() {
		return refID;
	}
	public void setRefID(long refID) {
		this.refID = refID;
	}
	public String getStaffMobile() {
		return staffMobile;
	}
	public void setStaffMobile(String staffMobile) {
		this.staffMobile = staffMobile;
	}
	public String getStaffPin() {
		return staffPin;
	}
	public void setStaffPin(String staffPin) {
		this.staffPin = staffPin;
	}
	public String getStaffDistrict() {
		return staffDistrict;
	}
	public void setStaffDistrict(String staffDistrict) {
		this.staffDistrict = staffDistrict;
	}

	public String getStaffLocation() {
		return staffLocation;
	}
	public void setStaffLocation(String staffLocation) {
		this.staffLocation = staffLocation;
	}
	public String getStaffName() {
		return staffName;
	}
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}
	public String getStaffState() {
		return staffState;
	}
	public void setStaffState(String staffState) {
		this.staffState = staffState;
	}
	public String getStaffReason() {
		return staffReason;
	}
	public void setStaffReason(String staffReason) {
		this.staffReason = staffReason;
	}
	public String getStaffBank() {
		return staffBank;
	}
	public void setStaffBank(String staffBank) {
		this.staffBank = staffBank;
	}
	public String getStaffStatus() {
		return staffStatus;
	}
	public void setStaffStatus(String staffStatus) {
		this.staffStatus = staffStatus;
	}
	public String getTransService() {
		return transService;
	}
	public void setTransService(String transService) {
		this.transService = transService;
	}

}
