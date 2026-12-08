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
@XmlRootElement(name="NPALoanCollectionResponse")
public class NPALoanCollectionResponse {
    private String Status;
    private String Reason;
    private String transactionId;
    private List<NPALoanCollection> collections;

    @XmlElement(name="Collections")
    public List<NPALoanCollection> getCollections() {
        return collections;
    }

    public void setCollections(List<NPALoanCollection> collections) {
        this.collections = collections;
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

    @XmlElement(name="TRANS_ID")
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
}
