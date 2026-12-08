/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Karthik
 */
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FINODMTResponse {

    @SerializedName("txnId")
    @Expose
    private Long txnId;
    @SerializedName("amountRequested")
    @Expose
    private Double amountRequested;
    @SerializedName("chargesDeducted")
    @Expose
    private Double chargesDeducted;
    @SerializedName("totalAmount")
    @Expose
    private Double totalAmount;
    @SerializedName("beneName")
    @Expose
    private String beneName;
    @SerializedName("rfu1")
    @Expose
    private String rfu1;
    @SerializedName("rfu2")
    @Expose
    private String rfu2;
    @SerializedName("rfu3")
    @Expose
    private String rfu3;
    @SerializedName("transactionDatetime")
    @Expose
    private String transactionDatetime;
    @SerializedName("txnStatus")
    @Expose
    private String txnStatus;
    @SerializedName("txnDescription")
    @Expose
    private String txnDescription;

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

    public String getTxnDescription() {
        return txnDescription;
    }

    public void setTxnDescription(String txnDescription) {
        this.txnDescription = txnDescription;
    }

    public String getTxnStatus() {
        return txnStatus;
    }

    public void setTxnStatus(String txnStatus) {
        this.txnStatus = txnStatus;
    }

    @Override
    public String toString() {
        return "FINODMTResponse{" + "txnId=" + txnId + ", amountRequested=" + amountRequested + ", chargesDeducted=" + chargesDeducted + ", totalAmount=" + totalAmount + ", beneName=" + beneName + ", rfu1=" + rfu1 + ", rfu2=" + rfu2 + ", rfu3=" + rfu3 + ", transactionDatetime=" + transactionDatetime + ", txnDescription=" + txnDescription + ", txnStatus=" + txnStatus + '}';
    }

}
