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
import com.subk.core.Response;

public class DMTGetCustomerChargesResponse extends Response{

    @SerializedName("transAmount")
    @Expose
    private String transAmount;
    @SerializedName("customerCharges")
    @Expose
    private String customerCharges;
    @SerializedName("finalAmount")
    @Expose
    private String finalAmount;

    public String getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(String transAmount) {
        this.transAmount = transAmount;
    }

    public String getCustomerCharges() {
        return customerCharges;
    }

    public void setCustomerCharges(String customerCharges) {
        this.customerCharges = customerCharges;
    }

    public String getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(String finalAmount) {
        this.finalAmount = finalAmount;
    }

    @Override
    public String toString() {
        return "DMTGetCustomerChargesResponse{" + "transAmount=" + transAmount + ", customerCharges=" + customerCharges + ", finalAmount=" + finalAmount + '}';
    }

}
