/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="LoanCollectionResponse")//SUBK_TP
public class LoanCollectionResponse {
    private String Status;
    private String Reason;
    private RBLLoanCollectionData loanCollection;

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

    @XmlElement(name="Collections")
    public RBLLoanCollectionData getLoanCollection() {
        return loanCollection;
    }

    public void setLoanCollection(RBLLoanCollectionData loanCollection) {
        this.loanCollection = loanCollection;
    }
    
    
}
