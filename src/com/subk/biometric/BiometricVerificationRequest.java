/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.biometric;

/**
 *
 * @author suresh
 */
public class BiometricVerificationRequest {
    
    private String bcoID;
    private String fpTemplate;

    public String getBcoID() {
        return bcoID;
    }

    public void setBcoID(String bcoID) {
        this.bcoID = bcoID;
    }

    public String getFpTemplate() {
        return fpTemplate;
    }

    public void setFpTemplate(String fpTemplate) {
        this.fpTemplate = fpTemplate;
    }

    @Override
    public String toString() {
        return "BiometricVerificationRequest{" + "bcoID=" + bcoID + ", fpTemplate=" + fpTemplate + '}';
    }
}
