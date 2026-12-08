/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import java.util.List;

/**
 *
 * @author suresh
 */
public class FetchLoanDataResponse {
    private String status="00";
    private String reason="success";
    private long fetchRefId;
    private List<LoanCollectionGroup> loanCollectionGroup;
    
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

    public long getFetchRefId() {
        return fetchRefId;
    }

    public void setFetchRefId(long fetchRefId) {
        this.fetchRefId = fetchRefId;
    }

    public List<LoanCollectionGroup> getLoanCollectionGroup() {
        return loanCollectionGroup;
    }

    public void setLoanCollectionGroup(List<LoanCollectionGroup> loanCollectionGroup) {
        this.loanCollectionGroup = loanCollectionGroup;
    }

    @Override
    public String toString() {
        return "FetchLoanDataResponse{" + "status=" + status + ", reason=" + reason + ", fetchRefId=" + fetchRefId + ", loanCollectionGroup=" + loanCollectionGroup + '}';
    }

    
    
    
}
