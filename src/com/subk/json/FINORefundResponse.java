/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

/**
 *
 * @author Admin
 */
public class FINORefundResponse {

    private String status;
    private String reason;
    private String finalamount;
    private String agentCommission;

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

    
    public String getFinalamount() {
        return finalamount;
    }

    public void setFinalamount(String finalamount) {
        this.finalamount = finalamount;
    }

    public String getAgentCommission() {
        return agentCommission;
    }

    public void setAgentCommission(String agentCommission) {
        this.agentCommission = agentCommission;
    }

    @Override
    public String toString() {
        return "FINORefundResponse{" + "status=" + status + ", reason=" + reason + ", finalamount=" + finalamount + ", agentCommission=" + agentCommission + '}';
    }
    
}
