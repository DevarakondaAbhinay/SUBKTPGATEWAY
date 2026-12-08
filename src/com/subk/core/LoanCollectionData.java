/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

/**
 *
 * @author suresh
 */
public class LoanCollectionData {
    
    private String customerName;
    private String customerId;
    private String loanAccountNumber;
    private String emiAmount;
    private String dueDate;
    private float savingAmount;
    private float overdueAmount;
    private String branchEmailId;
    private String branchName;
    private int csrId;
    private String csrName;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getLoanAccountNumber() {
        return loanAccountNumber;
    }

    public void setLoanAccountNumber(String loanAccountNumber) {
        this.loanAccountNumber = loanAccountNumber;
    }

    public String getEmiAmount() {
        return emiAmount;
    }

    public void setEmiAmount(String emiAmount) {
        this.emiAmount = emiAmount;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public float getSavingAmount() {
        return savingAmount;
    }

    public void setSavingAmount(float savingAmount) {
        this.savingAmount = savingAmount;
    }

    public float getOverdueAmount() {
        return overdueAmount;
    }

    public void setOverdueAmount(float overdueAmount) {
        this.overdueAmount = overdueAmount;
    }

    public String getBranchEmailId() {
        return branchEmailId;
    }

    public void setBranchEmailId(String branchEmailId) {
        this.branchEmailId = branchEmailId;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public int getCsrId() {
        return csrId;
    }

    public void setCsrId(int csrId) {
        this.csrId = csrId;
    }

    public String getCsrName() {
        return csrName;
    }

    public void setCsrName(String csrName) {
        this.csrName = csrName;
    }

    @Override
    public String toString() {
        return "LoanCollectionData{" + "customerName=" + customerName + ", customerId=" + customerId + ", loanAccountNumber=" + loanAccountNumber + ", emiAmount=" + emiAmount + ", dueDate=" + dueDate + ", savingAmount=" + savingAmount + ", overdueAmount=" + overdueAmount + ", branchEmailId=" + branchEmailId + ", branchName=" + branchName + ", csrId=" + csrId + ", csrName=" + csrName + '}';
    }
     
    
}
