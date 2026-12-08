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
@XmlRootElement(name="UBIHDPendingForCallingResponse")
public class UBIHDPendingForCallingResponse {
    private String Status;
    private String Reason;
    private List<HelpdeskApplication> helpdeskApplications;
    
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

    @XmlElement(name="HelpdeskApplications")
    public List<HelpdeskApplication> getHelpdeskApplications() {
        return helpdeskApplications;
    }

    public void setHelpdeskApplications(List<HelpdeskApplication> helpdeskApplications) {
        this.helpdeskApplications = helpdeskApplications;
    }
    
}
