/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.io.Serializable;

/**
 *
 * @author suresh
 */
public class CustomerConsentConfirmation implements Serializable{
    
    private long id;
    private String bcoId;
    private String srcAadhaarNo;
    private String serviceType;
    private String consentStatus;
    private String dateTime;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBcoId() {
        return bcoId;
    }

    public void setBcoId(String bcoId) {
        this.bcoId = bcoId;
    }

    public String getSrcAadhaarNo() {
        return srcAadhaarNo;
    }

    public void setSrcAadhaarNo(String srcAadhaarNo) {
        this.srcAadhaarNo = srcAadhaarNo;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getConsentStatus() {
        return consentStatus;
    }

    public void setConsentStatus(String consentStatus) {
        this.consentStatus = consentStatus;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
}
