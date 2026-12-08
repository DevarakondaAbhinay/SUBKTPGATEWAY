/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author kalpana
 */
public class PaypointPreviousTxnsRequest {

    private String bcoMobile;
    private String statusType;

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getStatusType() {
        return statusType;
    }

    public void setStatusType(String statusType) {
        this.statusType = statusType;
    }

    @Override
    public String toString() {
        return "PaypointPreviousTxnsRequest{" + "bcoMobile=" + bcoMobile + ", statusType=" + statusType + '}';
    }

}
