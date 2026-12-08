/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.forms.TransactionForm2;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanRecoveryForm extends TransactionForm2 {

    private String loanRefNo;
    private String loanAcNo;
    private String transAmount;
    private String transDatetime;
    private String rrn;
    private String stan;
    private String terminalId;
    private String reason;
    private String transId;
    private String balance;
    private String branch;

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getLoanAcNo() {
        return loanAcNo;
    }

//    @XmlJavaTypeAdapter(Base64StringAdapter.class)
//    @XmlElement(name = "LoanRefNo")
    public void setLoanAcNo(String loanAcNo) {
        this.loanAcNo = loanAcNo;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getLoanRefNo() {
        return loanRefNo;
    }

    public void setLoanRefNo(String loanRefNo) {
        this.loanRefNo = loanRefNo;
    }

    public String getTransAmount() {
        return transAmount;
    }

//    @XmlJavaTypeAdapter(Base64StringAdapter.class)
//    @XmlElement(name = "TransAmount")
    public void setTransAmount(String transAmount) {
        this.transAmount = transAmount;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
