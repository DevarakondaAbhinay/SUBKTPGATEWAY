/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.rbl;

/**
 *
 * @author Sai Ampolu
 */
public class AEPSAadharAuthRequest {
    
    private String bcAgentId;
    private String requestId;
    private String mc;
    private String mi;
    private String pid;
    private String rdsId;
    private String rdsVer;
    private String sessionKey;
    private String hmac;
    private String dpId;
    private String dc;
    private String ci;
    private String geoLocation;
    private String ipAddress;

    public String getBcAgentId() {
        return bcAgentId;
    }

    public void setBcAgentId(String bcAgentId) {
        this.bcAgentId = bcAgentId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getMc() {
        return mc;
    }

    public void setMc(String mc) {
        this.mc = mc;
    }

    public String getMi() {
        return mi;
    }

    public void setMi(String mi) {
        this.mi = mi;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getRdsId() {
        return rdsId;
    }

    public void setRdsId(String rdsId) {
        this.rdsId = rdsId;
    }

    public String getRdsVer() {
        return rdsVer;
    }

    public void setRdsVer(String rdsVer) {
        this.rdsVer = rdsVer;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public String getHmac() {
        return hmac;
    }

    public void setHmac(String hmac) {
        this.hmac = hmac;
    }

    public String getDpId() {
        return dpId;
    }

    public void setDpId(String dpId) {
        this.dpId = dpId;
    }

    public String getDc() {
        return dc;
    }

    public void setDc(String dc) {
        this.dc = dc;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getGeoLocation() {
        return geoLocation;
    }

    public void setGeoLocation(String geoLocation) {
        this.geoLocation = geoLocation;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    @Override
    public String toString() {
        return "AEPSAadharAuthRequest{" + "bcAgentId=" + bcAgentId + ", requestId=" + requestId + ", mc=" + mc + ", mi=" + mi + ", pid=" + pid + ", rdsId=" + rdsId + ", rdsVer=" + rdsVer + ", sessionKey=" + sessionKey + ", hmac=" + hmac + ", dpId=" + dpId + ", dc=" + dc + ", ci=" + ci + ", geoLocation=" + geoLocation + ", ipAddress=" + ipAddress + '}';
    }
    
    
}
