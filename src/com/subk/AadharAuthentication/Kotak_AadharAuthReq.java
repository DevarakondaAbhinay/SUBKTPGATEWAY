/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.AadharAuthentication;

/**
 *
 * @author Sai Ampolu
 */
public class Kotak_AadharAuthReq {
    
    private String uid;
    private String dpId;
    private String rdsId;
    private String rdsVer;
    private String dc;
    private String mi;
    private String mc;
    private String ci;
    private String skey;
    private String data;
    private String hmac;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getDpId() {
        return dpId;
    }

    public void setDpId(String dpId) {
        this.dpId = dpId;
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

    public String getDc() {
        return dc;
    }

    public void setDc(String dc) {
        this.dc = dc;
    }

    public String getMi() {
        return mi;
    }

    public void setMi(String mi) {
        this.mi = mi;
    }

    public String getMc() {
        return mc;
    }

    public void setMc(String mc) {
        this.mc = mc;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getSkey() {
        return skey;
    }

    public void setSkey(String skey) {
        this.skey = skey;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHmac() {
        return hmac;
    }

    public void setHmac(String hmac) {
        this.hmac = hmac;
    }

    @Override
    public String toString() {
        return "Kotak_AadharAuthReq{" + "uid=" + uid + ", dpId=" + dpId + ", rdsId=" + rdsId + ", rdsVer=" + rdsVer + ", dc=" + dc + ", mi=" + mi + ", mc=" + mc + ", ci=" + ci + ", skey=" + skey + ", data=" + data + ", hmac=" + hmac + '}';
    }
    
    public void assignValues(String uid,String expDate, String dc, String dpId, String hmac, String mc, String mi,
            String rdsId, String rdsVer, String sessionKey, String pidData){
        this.uid = uid;
        this.ci = expDate;
        this.data = pidData;
        this.dc = dc;
        this.dpId = dpId;
        this.hmac = hmac;
        this.mc = mc;
        this.mi = mi;
        this.rdsId = rdsId;
        this.rdsVer = rdsVer;
        this.skey = sessionKey;
    }
}
