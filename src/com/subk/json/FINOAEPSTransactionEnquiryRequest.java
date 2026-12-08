/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

/**
 *
 * @author Lenovo
 */
public class FINOAEPSTransactionEnquiryRequest {

    private String serviceID;
    private String clientRefId;

    public String getServiceID() {
        return serviceID;
    }

    public void setServiceID(String serviceID) {
        this.serviceID = serviceID;
    }

    public String getClientRefId() {
        return clientRefId;
    }

    public void setClientRefId(String clientRefId) {
        this.clientRefId = clientRefId;
    }

    @Override
    public String toString() {
        return "FINOAEPSTransactionEnquiryRequest{" + "serviceID=" + serviceID + ", clientRefId=" + clientRefId + '}';
    }

}
