/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.Date;

/**
 *
 * @author suresh
 */
public class AgentPasswordDetails {
    private long id;
    private long agentId;
    private String newAuthPin;
    private int expiryDays;
    private Date updatedDatetime;
    private int allowedLoginAttempts;
    private int failedLoginAttempts;
    private String passwordStatus;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getAgentId() {
        return agentId;
    }

    public void setAgentId(long agentId) {
        this.agentId = agentId;
    }

    public String getNewAuthPin() {
        return newAuthPin;
    }

    public void setNewAuthPin(String newAuthPin) {
        this.newAuthPin = newAuthPin;
    }

    public int getExpiryDays() {
        return expiryDays;
    }

    public void setExpiryDays(int expiryDays) {
        this.expiryDays = expiryDays;
    }

    public Date getUpdatedDatetime() {
        return updatedDatetime;
    }

    public void setUpdatedDatetime(Date updatedDatetime) {
        this.updatedDatetime = updatedDatetime;
    }

    public int getAllowedLoginAttempts() {
        return allowedLoginAttempts;
    }

    public void setAllowedLoginAttempts(int allowedLoginAttempts) {
        this.allowedLoginAttempts = allowedLoginAttempts;
    }

    public int getFailedLoginAttempts() {
        return failedLoginAttempts;
    }

    public void setFailedLoginAttempts(int failedLoginAttempts) {
        this.failedLoginAttempts = failedLoginAttempts;
    }

    public String getPasswordStatus() {
        return passwordStatus;
    }

    public void setPasswordStatus(String passwordStatus) {
        this.passwordStatus = passwordStatus;
    }

    @Override
    public String toString() {
        return "AgentPasswordDetails{" + "id=" + id + ", agentId=" + agentId + ", newAuthPin=" + newAuthPin + ", expiryDays=" + expiryDays + ", updatedDatetime=" + updatedDatetime + ", allowedLoginAttempts=" + allowedLoginAttempts + ", failedLoginAttempts=" + failedLoginAttempts + ", passwordStatus=" + passwordStatus + '}';
    }
    
    
}
