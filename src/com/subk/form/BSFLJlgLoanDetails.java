/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.io.Serializable;

/**
 *
 * @author subashkumar.s
 */
public class BSFLJlgLoanDetails implements Serializable{
    private String customerName;
    private String osAmount;
    private String odAmount;
    private String odDays;
    private String custMobile;
    private String custMobUpdation;
    private String loanNumber;
    private String jlgNumber;
    private String collectedAmount;
    private String receiptNumber;
    private String tobecollAmount;
    private String tobecollrepaySchedule;
    private String delphixTransId;

    public String getDelphixTransId() {
        return delphixTransId;
    }

    public void setDelphixTransId(String delphixTransId) {
        this.delphixTransId = delphixTransId;
    }
    
    
    

    
    
    /**
     * @return the loanNumber
     */
    public String getLoanNumber() {
        return loanNumber;
    }

    /**
     * @param loanNumber the loanNumber to set
     */
    public void setLoanNumber(String loanNumber) {
        this.loanNumber = loanNumber;
    }

    /**
     * @return the osAmount
     */
    public String getOsAmount() {
        return osAmount;
    }

    /**
     * @param osAmount the osAmount to set
     */
    public void setOsAmount(String osAmount) {
        this.osAmount = osAmount;
    }

    /**
     * @return the odAmount
     */
    public String getOdAmount() {
        return odAmount;
    }

    /**
     * @param odAmount the odAmount to set
     */
    public void setOdAmount(String odAmount) {
        this.odAmount = odAmount;
    }

    /**
     * @return the odDays
     */
    public String getOdDays() {
        return odDays;
    }

    /**
     * @param odDays the odDays to set
     */
    public void setOdDays(String odDays) {
        this.odDays = odDays;
    }

    /**
     * @return the customerName
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * @param customerName the customerName to set
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * @return the receiptNumber
     */
    public String getReceiptNumber() {
        return receiptNumber;
    }

    /**
     * @param receiptNumber the receiptNumber to set
     */
    public void setReceiptNumber(String receiptNumber) {
        this.receiptNumber = receiptNumber;
    }

    /**
     * @return the collectedAmount
     */
    public String getCollectedAmount() {
        return collectedAmount;
    }

    /**
     * @param collectedAmount the collectedAmount to set
     */
    public void setCollectedAmount(String collectedAmount) {
        this.collectedAmount = collectedAmount;
    }

    /**
     * @return the tobecollAmount
     */
    public String getTobecollAmount() {
        return tobecollAmount;
    }

    /**
     * @param tobecollAmount the tobecollAmount to set
     */
    public void setTobecollAmount(String tobecollAmount) {
        this.tobecollAmount = tobecollAmount;
    }

    /**
     * @return the tobecollrepaySchedule
     */
    public String getTobecollrepaySchedule() {
        return tobecollrepaySchedule;
    }

    /**
     * @param tobecollrepaySchedule the tobecollrepaySchedule to set
     */
    public void setTobecollrepaySchedule(String tobecollrepaySchedule) {
        this.tobecollrepaySchedule = tobecollrepaySchedule;
    }

    /**
     * @return the jlgNumber
     */
    public String getJlgNumber() {
        return jlgNumber;
    }

    /**
     * @param jlgNumber the jlgNumber to set
     */
    public void setJlgNumber(String jlgNumber) {
        this.jlgNumber = jlgNumber;
    }

    /**
     * @return the custMobile
     */
    public String getCustMobile() {
        return custMobile;
    }

    /**
     * @param custMobile the custMobile to set
     */
    public void setCustMobile(String custMobile) {
        this.custMobile = custMobile;
    }

    /**
     * @return the custMobUpdation
     */
    public String getCustMobUpdation() {
        return custMobUpdation;
    }

    /**
     * @param custMobUpdation the custMobUpdation to set
     */
    public void setCustMobUpdation(String custMobUpdation) {
        this.custMobUpdation = custMobUpdation;
    }

}
