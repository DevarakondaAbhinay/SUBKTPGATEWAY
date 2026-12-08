/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.io.Serializable;

/**
 *
 * @author suresh
 */
public class AgentLoanCollectionPaymentIDGenerator implements Serializable{
    
    private long paymentID;
    private long fetchRefID;
    private String datetime;

    public long getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(long paymentID) {
        this.paymentID = paymentID;
    }

    public long getFetchRefID() {
        return fetchRefID;
    }

    public void setFetchRefID(long fetchRefID) {
        this.fetchRefID = fetchRefID;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    @Override
    public String toString() {
        return "AgentLoanCollectionPaymentIDGenerator{" + "paymentID=" + paymentID + ", fetchRefID=" + fetchRefID + ", datetime=" + datetime + '}';
    }
    
    
}
