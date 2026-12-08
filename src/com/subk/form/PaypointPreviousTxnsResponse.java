/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kalpana
 */
public class PaypointPreviousTxnsResponse {
    private String status="00";
    private String reason="success";
    private List<PaypointTxns>topupTxns=new ArrayList<>();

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

    public List<PaypointTxns> getTopupTxns() {
        return topupTxns;
    }

    public void setTopupTxns(List<PaypointTxns> topupTxns) {
        this.topupTxns = topupTxns;
    }

    @Override
    public String toString() {
        return "PaypointPreviousTxnsResponse{" + "status=" + status + ", reason=" + reason + ", topupTxns=" + topupTxns + '}';
    }
    
    
    
    
    
}
