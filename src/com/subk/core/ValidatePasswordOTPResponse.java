/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

/**
 *
 * @author suresh
 */
public class ValidatePasswordOTPResponse extends Response{
    private String passwordSessionKey;

    public String getPasswordSessionKey() {
        return passwordSessionKey;
    }

    public void setPasswordSessionKey(String passwordSessionKey) {
        this.passwordSessionKey = passwordSessionKey;
    }

    @Override
    public String toString() {
        return "ValidatePasswordOTPResponse{" + "passwordSessionKey=" + passwordSessionKey + '}';
    }
    
}
