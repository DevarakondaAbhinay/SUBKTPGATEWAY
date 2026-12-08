/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import java.util.List;

/**
 *
 * @author suresh
 */
public class LoanCollectionDataAPIResponse {

    private int statusCode;
    private String message;
    
    private LoanCollectionTransDetails transdetails;

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LoanCollectionTransDetails getTransdetails() {
        return transdetails;
    }

    public void setTransdetails(LoanCollectionTransDetails transdetails) {
        this.transdetails = transdetails;
    }

    @Override
    public String toString() {
        return "LoanCollectionDataAPIResponse{" + "statusCode=" + statusCode + ", message=" + message + ", transdetails=" + transdetails + '}';
    }
	
    

}
