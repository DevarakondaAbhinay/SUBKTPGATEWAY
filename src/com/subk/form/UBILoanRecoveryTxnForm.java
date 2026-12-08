/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.List;

/**
 *
 * @author Ramakrishna
 */
//@XmlRootElement(name = "LoanRecovery")
//@XmlAccessorType(XmlAccessType.FIELD)
public class UBILoanRecoveryTxnForm extends UBILoanRecoveryForm {

    private List<UBILoanRecoveryForm> loanRecoveryTxnList;
    private String totalTransAmount;
    private int bcoId;
    private String channel;
    private String recoveryId;
    private int successTxnsCount;
    private int failTxnsCount;
    private String bcoFloat;

    public String getBcoFloat() {
        return bcoFloat;
    }

    public void setBcoFloat(String bcoFloat) {
        this.bcoFloat = bcoFloat;
    }

    public int getSuccessTxnsCount() {
        return successTxnsCount;
    }

    public void setSuccessTxnsCount(int successTxnsCount) {
        this.successTxnsCount = successTxnsCount;
    }

    public int getFailTxnsCount() {
        return failTxnsCount;
    }

    public void setFailTxnsCount(int failTxnsCount) {
        this.failTxnsCount = failTxnsCount;
    }

    public String getRecoveryId() {
        return recoveryId;
    }

//    @XmlJavaTypeAdapter(Base64StringAdapter.class)
//    @XmlElement(name = "RecoveryId")
    public void setRecoveryId(String recoveryId) {
        this.recoveryId = recoveryId;
    }

    @Override
    public String getChannel() {
        return channel;
    }

//    @XmlJavaTypeAdapter(Base64StringAdapter.class)
//    @XmlElement(name = "Channel")
    @Override
    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getBcoId() {
        return bcoId;
    }

//    @XmlElement(name = "BcoId")
    public void setBcoId(int bcoId) {
        this.bcoId = bcoId;
    }

    public String getTotalTransAmount() {
        return totalTransAmount;
    }

//    @XmlJavaTypeAdapter(Base64StringAdapter.class)
//    @XmlElement(name = "TotalTransAmount")
    public void setTotalTransAmount(String totalTransAmount) {
        this.totalTransAmount = totalTransAmount;
    }

    public List<UBILoanRecoveryForm> getLoanRecoveryTxnList() {
        return loanRecoveryTxnList;
    }

//     @XmlElement(name = "Loandata")
    public void setLoanRecoveryTxnList(List<UBILoanRecoveryForm> loanRecoveryTxnList) {
        this.loanRecoveryTxnList = loanRecoveryTxnList;
    }
}
