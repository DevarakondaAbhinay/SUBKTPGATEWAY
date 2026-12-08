/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.math.BigDecimal;
import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Ramakrishna
 */
@XmlRootElement(name = "LoanRecovery")
public class UBILoanRecoveryMasterForm {

   
    private List<LoanRecoveryMasterForm> loandata;
    private String status;
    private String reason;
    private String recoveryId;

    public String getRecoveryId() {
        return recoveryId;
    }

    @XmlElement(name="RecoveryId")
    public void setRecoveryId(String recoveryId) {
        this.recoveryId = recoveryId;
    }

    public String getStatus() {
        return status;
    }

    @XmlElement(name="Status")
    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    @XmlElement(name="Reason")
    public void setReason(String reason) {
        this.reason = reason;
    }

    public List<LoanRecoveryMasterForm> getLoandata() {
        return loandata;
    }

     @XmlElement(name = "Loandata")
    public void setLoandata(List<LoanRecoveryMasterForm> loandata) {
        this.loandata = loandata;
    }

    public static class LoanRecoveryMasterForm {

        private int loanRefNo;
        private int bcoId;
        private String solId;
        private String branchName;
        private String accountName;
        private String accountNo;
        private String schemeCode;
        private BigDecimal disbursementAmount;
        private String interestRate;
        private BigDecimal currentBalance;
        private String dueDate;
        private BigDecimal principalDue;
        private BigDecimal interestDue;
        private BigDecimal totalDue;
        private String updateDatetime;
        private String recoveryStatus;

        public String getRecoveryStatus() {
            return recoveryStatus;
        }

        @XmlElement(name="RecoveryStatus")
        public void setRecoveryStatus(String recoveryStatus) {
            this.recoveryStatus = recoveryStatus;
        }

        public int getLoanRefNo() {
            return loanRefNo;
        }

        @XmlElement(name="LoanRefNo")
        public void setLoanRefNo(int loanRefNo) {
            this.loanRefNo = loanRefNo;
        }

        public int getBcoId() {
            return bcoId;
        }

        @XmlElement(name="BcoId")
        public void setBcoId(int bcoId) {
            this.bcoId = bcoId;
        }

        public String getSolId() {
            return solId;
        }

        @XmlElement(name="SolId")
        public void setSolId(String solId) {
            this.solId = solId;
        }

        public String getBranchName() {
            return branchName;
        }

        @XmlElement(name="BranchId")
        public void setBranchName(String branchName) {
            this.branchName = branchName;
        }

        public String getAccountName() {
            return accountName;
        }

        @XmlElement(name="CustomerName")
        public void setAccountName(String accountName) {
            this.accountName = accountName;
        }

        public String getAccountNo() {
            return accountNo;
        }

        @XmlElement(name="AccountNo")
        public void setAccountNo(String accountNo) {
            this.accountNo = accountNo;
        }

        public String getSchemeCode() {
            return schemeCode;
        }

        @XmlElement(name="SchemeCode")
        public void setSchemeCode(String schemeCode) {
            this.schemeCode = schemeCode;
        }

        public BigDecimal getDisbursementAmount() {
            return disbursementAmount;
        }

        @XmlElement(name="DisbursementAmount")
        public void setDisbursementAmount(BigDecimal disbursementAmount) {
            this.disbursementAmount = disbursementAmount;
        }

        public String getInterestRate() {
            return interestRate;
        }

        @XmlElement(name="InterestRate")
        public void setInterestRate(String interestRate) {
            this.interestRate = interestRate;
        }

        public BigDecimal getCurrentBalance() {
            return currentBalance;
        }

        @XmlElement(name="CurrentBalance")
        public void setCurrentBalance(BigDecimal currentBalance) {
            this.currentBalance = currentBalance;
        }

        public String getDueDate() {
            return dueDate;
        }

        @XmlElement(name="DueDate")
        public void setDueDate(String dueDate) {
            this.dueDate = dueDate;
        }

        public BigDecimal getPrincipalDue() {
            return principalDue;
        }

        @XmlElement(name="PrincipalDue")
        public void setPrincipalDue(BigDecimal principalDue) {
            this.principalDue = principalDue;
        }

        public BigDecimal getInterestDue() {
            return interestDue;
        }

        @XmlElement(name="InterestDue")
        public void setInterestDue(BigDecimal interestDue) {
            this.interestDue = interestDue;
        }

        public BigDecimal getTotalDue() {
            return totalDue;
        }

        @XmlElement(name="TotalDue")
        public void setTotalDue(BigDecimal totalDue) {
            this.totalDue = totalDue;
        }

        public String getUpdateDatetime() {
            return updateDatetime;
        }

        @XmlElement(name="UpdateDatetime")
        public void setUpdateDatetime(String updateDatetime) {
            this.updateDatetime = updateDatetime;
        }
    }
}
