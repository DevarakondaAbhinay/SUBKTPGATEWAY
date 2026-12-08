/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="CreditBureauResponse")
public class CreditBureauResponse {
    private String Status;
    private String Reason;
    private String applicantName;
    private String cus_MobileNo;
    private String customerType;
    private CreditBureauData creditBureauData;
    private List<CreditBureauData> creditBureauApplications;

    @XmlElement(name="Status")
    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    @XmlElement(name="Reason")
    public String getReason() {
        return Reason;
    }

    public void setReason(String Reason) {
        this.Reason = Reason;
    }
    
    @XmlElement(name="ApplicantName")
     public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    @XmlElement(name="Cus_MobileNo")
    public String getCus_MobileNo() {
        return cus_MobileNo;
    }

    public void setCus_MobileNo(String cus_MobileNo) {
        this.cus_MobileNo = cus_MobileNo;
    }

    @XmlElement(name="CustomerType")
    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
    
    @XmlElement(name="CreditBureauData")
    public CreditBureauData getCreditBureauData() {
        return creditBureauData;
    }

    public void setCreditBureauData(CreditBureauData creditBureauData) {
        this.creditBureauData = creditBureauData;
    }

    @XmlElement(name="CreditBureauApplications")
    public List<CreditBureauData> getCreditBureauApplications() {
        return creditBureauApplications;
    }

    public void setCreditBureauApplications(List<CreditBureauData> creditBureauApplications) {
        this.creditBureauApplications = creditBureauApplications;
    }
    
    
}
