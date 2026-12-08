/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

/**
 *
 * @author suresh
 */
public class FINOFundTransferTxnStatusAPIRequest {

    private String clientUniqueId;

    public String getClientUniqueId() {
        return clientUniqueId;
    }

    public void setClientUniqueId(String clientUniqueId) {
        this.clientUniqueId = clientUniqueId;
    }

    @Override
    public String toString() {
        return "FINOFundTransferTxnStatusAPIRequest{" + "clientUniqueId=" + clientUniqueId + '}';
    }

}
