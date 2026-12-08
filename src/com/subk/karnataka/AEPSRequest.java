/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.karnataka;

/**
 *
 * @author suresh
 */
public class AEPSRequest {
    private String amount;
    private String custAadhaarNo;
    private String beneAadhaarNo;
    private String custIIN;
    private String data;
    private String dc;
    private String dpId;
    private String hmac;
    private String mc;
    private String mi;
    private String proc_code;
    private String rdsId;
    private String rdsVer;
    private String rrn;
    private String skey;
    private String expDate;
    private String biometricType;
    private String stan;
    private String terminalId;
    private String terminalLocation;
    private String bcoId;
    private String stateId;
    private String txn_type;
    private String ipAddress;
    private String panNumber;
    private String pincode;
    private String latitude;
    private String longitude;

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }
    
    

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
    
    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCustAadhaarNo() {
        return custAadhaarNo;
    }

    public void setCustAadhaarNo(String custAadhaarNo) {
        this.custAadhaarNo = custAadhaarNo;
    }

    public String getBeneAadhaarNo() {
        return beneAadhaarNo;
    }

    public void setBeneAadhaarNo(String beneAadhaarNo) {
        this.beneAadhaarNo = beneAadhaarNo;
    }

    public String getCustIIN() {
        return custIIN;
    }

    public void setCustIIN(String custIIN) {
        this.custIIN = custIIN;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDc() {
        return dc;
    }

    public void setDc(String dc) {
        this.dc = dc;
    }

    public String getDpId() {
        return dpId;
    }

    public void setDpId(String dpId) {
        this.dpId = dpId;
    }

    public String getHmac() {
        return hmac;
    }

    public void setHmac(String hmac) {
        this.hmac = hmac;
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

    public String getProc_code() {
        return proc_code;
    }

    public void setProc_code(String proc_code) {
        this.proc_code = proc_code;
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

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getSkey() {
        return skey;
    }

    public void setSkey(String skey) {
        this.skey = skey;
    }

    public String getExpDate() {
        return expDate;
    }

    public void setExpDate(String expDate) {
        this.expDate = expDate;
    }

    public String getBiometricType() {
        return biometricType;
    }

    public void setBiometricType(String biometricType) {
        this.biometricType = biometricType;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getTerminalLocation() {
        return terminalLocation;
    }

    public void setTerminalLocation(String terminalLocation) {
        this.terminalLocation = terminalLocation;
    }

    public String getBcoId() {
        return bcoId;
    }

    public void setBcoId(String bcoId) {
        this.bcoId = bcoId;
    }

    public String getStateId() {
        return stateId;
    }

    public void setStateId(String stateId) {
        this.stateId = stateId;
    }

    public String getTxn_type() {
        return txn_type;
    }

    public void setTxn_type(String txn_type) {
        this.txn_type = txn_type;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    @Override
    public String toString() {
        return "AEPSRequest{" + "amount=" + amount + ", custAadhaarNo=" + custAadhaarNo + ", beneAadhaarNo=" + beneAadhaarNo + ", custIIN=" + custIIN + ", data=" + data + ", dc=" + dc + ", dpId=" + dpId + ", hmac=" + hmac + ", mc=" + mc + ", mi=" + mi + ", proc_code=" + proc_code + ", rdsId=" + rdsId + ", rdsVer=" + rdsVer + ", rrn=" + rrn + ", skey=" + skey + ", expDate=" + expDate + ", stan=" + stan + ", terminalId=" + terminalId + ", terminalLocation=" + terminalLocation + ", bcoId=" + bcoId + ", stateId=" + stateId + ", txn_type=" + txn_type + ", ipAddress=" + ipAddress + '}';
    }

}
