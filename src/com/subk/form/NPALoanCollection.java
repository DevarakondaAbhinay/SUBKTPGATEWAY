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
@XmlRootElement(name="NPALoanCollection")
public class NPALoanCollection {
    private long transactionId;
    private String Account_No;
    private String npaType;
    private String collectionDate;
    private String submittedDate;
    private String amount;
    private String bcoId;
    private String incentiveAmount;

    @XmlElement(name="TRANS_ID")
    public long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(long transactionId) {
        this.transactionId = transactionId;
    }

    @XmlElement(name="CUSTACCNO")
    public String getAccount_No() {
        return Account_No;
    }

    public void setAccount_No(String Account_No) {
        this.Account_No = Account_No;
    }

    @XmlElement(name="NPA_TYPE")
    public String getNpaType() {
        return npaType;
    }

    public void setNpaType(String npaType) {
        this.npaType = npaType;
    }

    @XmlElement(name="COLLECTION_DATE")
    public String getCollectionDate() {
        return collectionDate;
    }

    public void setCollectionDate(String collectionDate) {
        this.collectionDate = collectionDate;
    }

    @XmlElement(name="SUBMITTED_DATE")
    public String getSubmittedDate() {
        return submittedDate;
    }

    public void setSubmittedDate(String submittedDate) {
        this.submittedDate = submittedDate;
    }

    @XmlElement(name="AMOUNT")
    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getBcoId() {
        return bcoId;
    }

    public void setBcoId(String bcoId) {
        this.bcoId = bcoId;
    }

    public String getIncentiveAmount() {
        return incentiveAmount;
    }

    public void setIncentiveAmount(String incentiveAmount) {
        this.incentiveAmount = incentiveAmount;
    }
    
    
}
