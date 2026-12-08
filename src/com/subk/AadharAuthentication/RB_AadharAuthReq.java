/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.AadharAuthentication;

/**
 *
 * @author Sai Ampolu
 */
public class RB_AadharAuthReq {
    
    private String bcAgentId;
    private String mc;
    private String mi;
    private String pidData;
    private String rdsId;
    private String rdsVer;
    private String sessionKey;
    private String hmac;
    private String dpId;
    private String dc;
    private String expDate;
    private String geoLocation;
    private String ipAddress;
    
    public String getBcAgentId(){
        return bcAgentId;
    }
    
    public void setBcAgentId(String bcAgentId){
        this.bcAgentId = bcAgentId;
    }
    
    public String getMc(){
        return mc;
    }
    
    public void setMc(String mc){
        this.mc = mc ;
    }
    
    public String getMi(){
        return mi;
    }
    
    public void setMi(String mi){
        this.mi = mi;
    }
    
    public String getPidData(){
        return pidData;
    }
    
    public void setPidData(String pidData){
        this.pidData = pidData;
    }
    
    public String getRdsId(){
        return rdsId;
    }
    
    public void setRdsId(String rdsId){
        this.rdsId = rdsId;
    }
    
    public String getRdsVer(){
        return rdsVer;
    }
    
    public void setRdsVer(String rdsVer){
        this.rdsVer = rdsVer;
    }
    
    public String getSessionKey(){
        return sessionKey;
    }
    
    public void setSessionKey(String sessionKey){
        this.sessionKey = sessionKey;
    }
    
    public String getHmac(){
        return hmac;
    }
    
    public void setHmac(String hmac){
        this.hmac = hmac;
    }
    
    public String getDpId(){
        return dpId;
    }
    
    public void setDpId(String dpId){
        this.dpId = dpId;
    }
    
    public String getDc(){
        return dc;
    }
    
    public void setDc(String dc){
        this.dc = dc;
    }
    
    public String getExpDate(){
        return expDate;
    }
    
    public void setExpDate(String expDate){
        this.expDate = expDate;
    }
    
    public String getGeoLocation(){
        return geoLocation;
    }
    
    public void setGeoLocation(String geoLocation){
        this.geoLocation = geoLocation;
    }
    
    public String getIpAddress(){
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress){
        this.ipAddress = ipAddress;
    }
    
    
    
    public void assignValues(String bcAgentId, String mc, String mi, String data, String rdsId, String rdsVer, 
            String skey, String hmac, String dpId, String dc, String expDate, String geoLocation, String ipAddress){
        
        this.bcAgentId = bcAgentId;
        this.mc = mc;
        this.mi = mi;
        this.pidData = data;
        this.rdsId = rdsId;
        this.rdsVer = rdsVer;
        this.sessionKey = skey;
        this.hmac = hmac;
        this.dpId = dpId;
        this.dc = dc;
        this.expDate = expDate;
        this.geoLocation = geoLocation;
        this.ipAddress = ipAddress;
    }
}
