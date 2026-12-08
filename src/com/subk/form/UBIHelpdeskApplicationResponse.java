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
@XmlRootElement(name="UBIHelpdeskApplicationResponse")
public class UBIHelpdeskApplicationResponse {
    private String Status;
    private String Reason;
    private String callStatus;
    private String clusterManager;
    private HelpDeskCallData callData;
    private HelpdeskApplication helpdeskApplication;
    private List<HelpdeskApplication> helpdeskApplications;
    private List<HelpDeskRemarks> remarksList;
    private List<HelpDeskHistory> helpDeskHistories;
    private List<ClusterManagerHistory> operationsHistories;
    
    public UBIHelpdeskApplicationResponse() {
    }
    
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
    
    @XmlElement(name="HelpdeskApplications")
    public HelpdeskApplication getHelpdeskApplication() {
        return helpdeskApplication;
    }

    public void setHelpdeskApplication(HelpdeskApplication helpdeskApplication) {
        this.helpdeskApplication = helpdeskApplication;
    }

    @XmlElement(name="HelpdeskApplicationsForCM")
    public List<HelpdeskApplication> getHelpdeskApplications() {
        return helpdeskApplications;
    }

    public void setHelpdeskApplications(List<HelpdeskApplication> helpdeskApplications) {
        this.helpdeskApplications = helpdeskApplications;
    }
    
    @XmlElement(name="RemarksList")
    public List<HelpDeskRemarks> getRemarksList() {
        return remarksList;
    }

    public void setRemarksList(List<HelpDeskRemarks> remarksList) {
        this.remarksList = remarksList;
    }

    @XmlElement(name="HelpDeskHistories")
    public List<HelpDeskHistory> getHelpDeskHistories() {
        return helpDeskHistories;
    }

    public void setHelpDeskHistories(List<HelpDeskHistory> helpDeskHistories) {
        this.helpDeskHistories = helpDeskHistories;
    }

    @XmlElement(name="OperationsHistories")
    public List<ClusterManagerHistory> getOperationsHistories() {
        return operationsHistories;
    }

    public void setOperationsHistories(List<ClusterManagerHistory> operationsHistories) {
        this.operationsHistories = operationsHistories;
    }
    
    @XmlElement(name="ClusterManager")
    public String getClusterManager() {
        return clusterManager;
    }

    public void setClusterManager(String clusterManager) {
        this.clusterManager = clusterManager;
    }
}
