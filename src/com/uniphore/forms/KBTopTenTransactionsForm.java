/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.forms;

import java.math.BigDecimal;
import org.apache.struts.action.ActionForm;

/**
 *
 * @author Admin
 */
public class KBTopTenTransactionsForm extends ActionForm {

    private Long transID;
    private String transType;
    private long bcoID;
    private BigDecimal transAMT;
    private String transDateTime;
    private String transStatus;
    private String cusMobileNo;
    private String bankType;

    public Long getTransID() {
        return transID;
    }

    public void setTransID(Long transID) {
        this.transID = transID;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public long getBcoID() {
        return bcoID;
    }

    public void setBcoID(long bcoID) {
        this.bcoID = bcoID;
    }

    public BigDecimal getTransAMT() {
        return transAMT;
    }

    public void setTransAMT(BigDecimal transAMT) {
        this.transAMT = transAMT;
    }

    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    public String getTransStatus() {
        return transStatus;
    }

    public void setTransStatus(String transStatus) {
        this.transStatus = transStatus;
    }

    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    public String getBankType() {
        return bankType;
    }

    public void setBankType(String bankType) {
        this.bankType = bankType;
    }

    @Override
    public String toString() {
        return "KBTopTenTransactionsForm{" + "tranID=" + transID + ", transType=" + transType + ", bcoID=" + bcoID + ", transAMT=" + transAMT + ", transDateTime=" + transDateTime + ", transStatus=" + transStatus + ", cusMobileNo=" + cusMobileNo + ", bankType=" + bankType + '}';
    }

}
