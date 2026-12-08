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
@XmlRootElement(name="UBIOPPendingForReviewResponse")
public class UBIOPPendingForReviewResponse {
    private String Status;
    private String Reason;
    private List<OperationskApplication> operationskApplications;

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

    @XmlElement(name="OperationskApplications")
    public List<OperationskApplication> getOperationskApplications() {
        return operationskApplications;
    }

    public void setOperationskApplications(List<OperationskApplication> operationskApplications) {
        this.operationskApplications = operationskApplications;
    }
    
    
}
