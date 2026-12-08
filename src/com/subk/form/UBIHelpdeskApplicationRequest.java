/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="UBIHelpdeskApplicationRequest")
public class UBIHelpdeskApplicationRequest {
    private String loginId = null;
    private String password = null;
    private String designation = null;
    private String applicationId=null;
    private String hdRemarksId=null;
    private String cusMobileNo=null;
    private String callStatus=null;
    private HelpDeskCallData callData;

    @XmlElement(name="LoginId")
    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    @XmlElement(name="Password")
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @XmlElement(name="Designation")
    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @XmlElement(name="ApplicationId")
    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    @XmlElement(name="HDRemarks")
    public String getHdRemarksId() {
        return hdRemarksId;
    }

    public void setHdRemarksId(String hdRemarksId) {
        this.hdRemarksId = hdRemarksId;
    }

    @XmlElement(name="Cus_MobileNo")
    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    @XmlElement(name="CallStatus")
    public String getCallStatus() {
        return callStatus;
    }

    public void setCallStatus(String callStatus) {
        this.callStatus = callStatus;
    }

    @XmlElement(name="CallData")
    public HelpDeskCallData getCallData() {
        return callData;
    }

    public void setCallData(HelpDeskCallData callData) {
        this.callData = callData;
    }
    
    
    
}
