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
@XmlRootElement(name="OperationskApplication")
public class OperationskApplication {
    private Long applicationId;
    private String applicantName;
    private String cusMobileNo;
    private String state="AP";
    private String permanentAddress;
    private String businessAddress="27, AADARSH COLONY, MALA ROAD, KOTA,RAJASTHAN-324002";
    private String natureOfBusiness;
    private String csrName;
    private String csrMobileNo="9666369796";
    private String unitName="assda";

    @XmlElement(name="ApplicationId")
    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    @XmlElement(name="ApplicantName")
    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    @XmlElement(name="CusMobileNo")
    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    @XmlElement(name="State")
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
    
    @XmlElement(name="PermanentAddress")
    public String getPermanentAddress() {
        return permanentAddress;
    }

    public void setPermanentAddress(String permanentAddress) {
        this.permanentAddress = permanentAddress;
    }

    @XmlElement(name="BusinessAddress")
    public String getBusinessAddress() {
        return businessAddress;
    }

    public void setBusinessAddress(String businessAddress) {
        this.businessAddress = businessAddress;
    }

    @XmlElement(name="NatureOfBusiness")
    public String getNatureOfBusiness() {
        return natureOfBusiness;
    }

    public void setNatureOfBusiness(String natureOfBusiness) {
        this.natureOfBusiness = natureOfBusiness;
    }
    
    @XmlElement(name="CsrName")
    public String getCsrName() {
        return csrName;
    }

    public void setCsrName(String csrName) {
        this.csrName = csrName;
    }

    @XmlElement(name="CsrMobileNo")
    public String getCsrMobileNo() {
        return csrMobileNo;
    }

    public void setCsrMobileNo(String csrMobileNo) {
        this.csrMobileNo = csrMobileNo;
    }

    @XmlElement(name="UnitName")
    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }
    
    
}
