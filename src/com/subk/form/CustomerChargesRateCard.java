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
public class CustomerChargesRateCard {

    private String customerCharges;
    private String finalTransAmt;

    public String getCustomerCharges() {
        return customerCharges;
    }

    public void setCustomerCharges(String customerCharges) {
        this.customerCharges = customerCharges;
    }

    public String getFinalTransAmt() {
        return finalTransAmt;
    }

    public void setFinalTransAmt(String finalTransAmt) {
        this.finalTransAmt = finalTransAmt;
    }

    @Override
    public String toString() {
        return "CustomerChargesRateCard{" + "customerCharges=" + customerCharges + ", finalTransAmt=" + finalTransAmt + '}';
    }

}
