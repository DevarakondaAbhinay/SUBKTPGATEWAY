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

public class DMTGetCustomerChargesRequest {

    @SerializedName("bcoMobile")
    @Expose
    private String bcoMobile;
    @SerializedName("bcoPin")
    @Expose
    private String bcoPin;
    @SerializedName("transAmount")
    @Expose
    private String transAmount;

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

    public String getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(String transAmount) {
        this.transAmount = transAmount;
    }

    @Override
    public String toString() {
        return "DMTGetCustomerChargesRequest{" + "bcoMobile=" + bcoMobile + ", bcoPin=" + bcoPin + ", transAmount=" + transAmount + '}';
    }

}
