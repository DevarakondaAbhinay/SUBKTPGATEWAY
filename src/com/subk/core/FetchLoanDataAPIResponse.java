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
public class FetchLoanDataAPIResponse {
    
    private int statusCode;
    private String message;
    private long fetchRefId;
    private List<LoanCollectionGroup> loanCollectionGroup;

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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
        return "FetchLoanDataAPIResponse{" + "statusCode=" + statusCode + ", message=" + message + ", fetchRefId=" + fetchRefId + ", loanCollectionGroup=" + loanCollectionGroup + '}';
    }
    
}