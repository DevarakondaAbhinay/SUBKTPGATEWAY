/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.rbl;

/**
 *
 * @author Sai Ampolu
 */
public class AEPSAadharAuthResponse {
    
    private String status;
    private String reason;
    private String requestId;
    private String rrn;
    private String responseTime;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(String responseTime) {
        this.responseTime = responseTime;
    }

    @Override
    public String toString() {
        return "AEPSAadharAuthResponse{" + "status=" + status + ", reason=" + reason + ", requestId=" + requestId + ", rrn=" + rrn + ", responseTime=" + responseTime + '}';
    }
    
    
}
