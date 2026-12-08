/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import java.util.Date;

/**
 *
 * @author suresh
 */
public class AndroidVersionDetailsResponse extends Response{
    private  String versionCode;
    private  String versionName;
    private  String visibleVersionName;
    private  boolean active;
    private  Date createdDateTime;
    private boolean isMandatory;

    public String getVersionCode() {
        return versionCode;
    }

    public void setVersionCode(String versionCode) {
        this.versionCode = versionCode;
    }

    public String getVersionName() {
        return versionName;
    }

    public void setVersionName(String versionName) {
        this.versionName = versionName;
    }

    public String getVisibleVersionName() {
        return visibleVersionName;
    }

    public void setVisibleVersionName(String visibleVersionName) {
        this.visibleVersionName = visibleVersionName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Date getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public boolean isIsMandatory() {
        return isMandatory;
    }

    public void setIsMandatory(boolean isMandatory) {
        this.isMandatory = isMandatory;
    }

    @Override
    public String toString() {
        return "AndroidVersionDetailsResponse{" + "versionCode=" + versionCode + ", versionName=" + versionName + ", visibleVersionName=" + visibleVersionName + ", active=" + active + ", createdDateTime=" + createdDateTime + ", isMandatory=" + isMandatory + '}';
    }

}
