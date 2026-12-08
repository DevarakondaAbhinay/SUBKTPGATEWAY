/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class FSRegistrationForm extends ActionForm{
    
    	private String serviceType;
        private String managerMobile;
        private String managerPin;
        private String staffMobile;
	private String staffPin;
	private String reason;
	private String status;
	private String transType;
	private String staffAccess;
        private String fingerPrint;

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getManagerMobile() {
        return managerMobile;
    }

    public void setManagerMobile(String managerMobile) {
        this.managerMobile = managerMobile;
    }

    public String getManagerPin() {
        return managerPin;
    }

    public void setManagerPin(String managerPin) {
        this.managerPin = managerPin;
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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getStaffAccess() {
        return staffAccess;
    }

    public void setStaffAccess(String staffAccess) {
        this.staffAccess = staffAccess;
    }

    public String getFingerPrint() {
        return fingerPrint;
    }

    public void setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
    }
        
        
        
        
    
}
