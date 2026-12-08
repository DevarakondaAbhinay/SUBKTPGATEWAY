/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 *
 * @author suresh
 */
public class FINOFundTransferAPIResponse {

    private String status;
    private String reason;
    private String responseCode;
    private Long txnId;
    private Double amountRequested;
    private Double chargesDeducted;
    private Double totalAmount;
    private String beneName;
    private String rfu1;
    private String rfu2;
    private String rfu3;
    private String transactionDatetime;
    private String txnStatus;
    private String txnDescription;

    //commissionRelated
    private String subkShareExcGst;
    private String agentCommission;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public Long getTxnId() {
        return txnId;
    }

    public void setTxnId(Long txnId) {
        this.txnId = txnId;
    }

    public Double getAmountRequested() {
        return amountRequested;
    }

    public void setAmountRequested(Double amountRequested) {
        this.amountRequested = amountRequested;
    }

    public Double getChargesDeducted() {
        return chargesDeducted;
    }

    public void setChargesDeducted(Double chargesDeducted) {
        this.chargesDeducted = chargesDeducted;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBeneName() {
        return beneName;
    }

    public void setBeneName(String beneName) {
        this.beneName = beneName;
    }

    public String getRfu1() {
        return rfu1;
    }

    public void setRfu1(String rfu1) {
        this.rfu1 = rfu1;
    }

    public String getRfu2() {
        return rfu2;
    }

    public void setRfu2(String rfu2) {
        this.rfu2 = rfu2;
    }

    public String getRfu3() {
        return rfu3;
    }

    public void setRfu3(String rfu3) {
        this.rfu3 = rfu3;
    }

    public String getTransactionDatetime() {
        return transactionDatetime;
    }

    public void setTransactionDatetime(String transactionDatetime) {
        this.transactionDatetime = transactionDatetime;
    }

    public String getTxnStatus() {
        return txnStatus;
    }

    public void setTxnStatus(String txnStatus) {
        this.txnStatus = txnStatus;
    }

    public String getTxnDescription() {
        return txnDescription;
    }

    public void setTxnDescription(String txnDescription) {
        this.txnDescription = txnDescription;
    }

    public String getSubkShareExcGst() {
        return subkShareExcGst;
    }

    public void setSubkShareExcGst(String subkShareExcGst) {
        this.subkShareExcGst = subkShareExcGst;
    }

    public String getAgentCommission() {
        return agentCommission;
    }

    public void setAgentCommission(String agentCommission) {
        this.agentCommission = agentCommission;
    }

    @Override
    public String toString() {
        return "FINOFundTransferAPIResponse{" + "status=" + status + ", reason=" + reason + ", responseCode=" + responseCode + ", txnId=" + txnId + ", amountRequested=" + amountRequested + ", chargesDeducted=" + chargesDeducted + ", totalAmount=" + totalAmount + ", beneName=" + beneName + ", rfu1=" + rfu1 + ", rfu2=" + rfu2 + ", rfu3=" + rfu3 + ", transactionDatetime=" + transactionDatetime + ", txnStatus=" + txnStatus + ", txnDescription=" + txnDescription + ", subkShareExcGst=" + subkShareExcGst + ", agentCommission=" + agentCommission + '}';
    }

}
