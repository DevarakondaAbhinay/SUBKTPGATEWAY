/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.ArrayList;

/**
 *
 * @author subashkumar.s
 */
public class BSFLJlgGroupLoanDetails {
    private String bcoMobile;
    private String bcoPin;
    private int bcoId;
    private String lsrId;
    private String compCode;
    private String mainCode;
    private String unitCode;
    private String unitName;
    private String transId;
    private String jlgLoan;
    private String jlgGroupNo;
    private String totColAmount;
    private String serviceType;
//    private String mobTransId;
    private String transDateTime;
//    private String CntrlNumber;
    private String status;
    private String reason;
    private ArrayList<BSFLJlgLoanDetails> loanDetailsList;

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    
    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }
    
    
    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    
    public int getBcoId() {
        return bcoId;
    }

    public void setBcoId(int bcoId) {
        this.bcoId = bcoId;
    }

    
    
    
    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    
    
    /**
     * @return the lsrId
     */
    public String getLsrId() {
        return lsrId;
    }

    /**
     * @param lsrId the lsrId to set
     */
    public void setLsrId(String lsrId) {
        this.lsrId = lsrId;
    }

    /**
     * @return the compCode
     */
    public String getCompCode() {
        return compCode;
    }

    /**
     * @param compCode the compCode to set
     */
    public void setCompCode(String compCode) {
        this.compCode = compCode;
    }

    /**
     * @return the mainCode
     */
    public String getMainCode() {
        return mainCode;
    }

    /**
     * @param mainCode the mainCode to set
     */
    public void setMainCode(String mainCode) {
        this.mainCode = mainCode;
    }

    /**
     * @return the unitCode
     */
    public String getUnitCode() {
        return unitCode;
    }

    /**
     * @param unitCode the unitCode to set
     */
    public void setUnitCode(String unitCode) {
        this.unitCode = unitCode;
    }

    /**
     * @return the transId
     */
    public String getTransId() {
        return transId;
    }

    /**
     * @param transId the transId to set
     */
    public void setTransId(String transId) {
        this.transId = transId;
    }

    /**
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return the reason
     */
    public String getReason() {
        return reason;
    }

    /**
     * @param reason the reason to set
     */
    public void setReason(String reason) {
        this.reason = reason;
    }

    /**
     * @return the loanDetailsList
     */
    public ArrayList<BSFLJlgLoanDetails> getLoanDetailsList() {
        return loanDetailsList;
    }

    /**
     * @param loanDetailsList the loanDetailsList to set
     */
    public void setLoanDetailsList(ArrayList<BSFLJlgLoanDetails> loanDetailsList) {
        this.loanDetailsList = loanDetailsList;
    }
 

    /**
     * @return the jlgLoan
     */
    public String getJlgLoan() {
        return jlgLoan;
    }

    /**
     * @param jlgLoan the jlgLoan to set
     */
    public void setJlgLoan(String jlgLoan) {
        this.jlgLoan = jlgLoan;
    }

    /**
     * @return the totColAmount
     */
    public String getTotColAmount() {
        return totColAmount;
    }

    /**
     * @param totColAmount the totColAmount to set
     */
    public void setTotColAmount(String totColAmount) {
        this.totColAmount = totColAmount;
    }

   

    /**
     * @return the jlgGroupNo
     */
    public String getJlgGroupNo() {
        return jlgGroupNo;
    }

    /**
     * @param jlgGroupNo the jlgGroupNo to set
     */
    public void setJlgGroupNo(String jlgGroupNo) {
        this.jlgGroupNo = jlgGroupNo;
    }
}
