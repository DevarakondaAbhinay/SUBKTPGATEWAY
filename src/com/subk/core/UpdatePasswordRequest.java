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
public class UpdatePasswordRequest {
    private String mobileNo;
    private String passwordSessionKey;
    private String newPassword;

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getPasswordSessionKey() {
        return passwordSessionKey;
    }

    public void setPasswordSessionKey(String passwordSessionKey) {
        this.passwordSessionKey = passwordSessionKey;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    @Override
    public String toString() {
        return "UpdatePasswordRequest{" + "mobileNo=" + mobileNo + ", passwordSessionKey=" + passwordSessionKey + ", newPassword=" + newPassword + '}';
    }
    
}
