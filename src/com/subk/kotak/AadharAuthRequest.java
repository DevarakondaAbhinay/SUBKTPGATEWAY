/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.kotak;

/**
 *
 * @author Sai Ampolu
 */
public class AadharAuthRequest {
    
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
    private String txnId;
    private String udc;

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

    public String getTxnId() {
        return txnId;
    }

    public void setTxnId(String txnId) {
        this.txnId = txnId;
    }

    public String getUdc() {
        return udc;
    }

    public void setUdc(String udc) {
        this.udc = udc;
    }

    @Override
    public String toString() {
        return "AadharAuthRequest{" + "uid=" + uid + ", dpId=" + dpId + ", rdsId=" + rdsId + ", rdsVer=" + rdsVer + ", dc=" + dc + ", mi=" + mi + ", mc=" + mc + ", ci=" + ci + ", skey=" + skey + ", data=" + data + ", hmac=" + hmac + ", txnId=" + txnId + ", udc=" + udc + '}';
    }

   
}
