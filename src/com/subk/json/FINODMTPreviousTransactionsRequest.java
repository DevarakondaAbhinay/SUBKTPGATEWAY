/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

/**
 *
 * @author Admin
 */
public class FINODMTPreviousTransactionsRequest {

    private String bcoMobileNo;
    private String bcoPin;
    private String custMobile;
    private String type;

    public String getBcoMobile() {
        return bcoMobileNo;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobileNo = bcoMobile;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getCustMobile() {
        return custMobile;
    }

    public void setCustMobile(String custMobile) {
        this.custMobile = custMobile;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "FINODMTPreviousTransactionsRequest{" + "bcoMobileNo=" + bcoMobileNo + ", bcoPin=" + bcoPin + ", custMobile=" + custMobile + ", type=" + type + '}';
    }

}
