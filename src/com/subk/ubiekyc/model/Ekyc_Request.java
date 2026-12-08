/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.ubiekyc.model;

/**
 *
 * @author abhilashd
 */
public class Ekyc_Request {
        
        private long request_Id;
        private String VendorCode;
        private String TerminalID;
        private String Aadhaar_VID;
        private String STAN;
        private String RRN;
        private String TransactionDateTime;
        private String TransactionDate;
        private String TransactionTime;
        private String fCount;
        private String fType;
        private String iCount;
        private String iType;
        private String pCount;
        private String pType;
        private String nmPoints;
        private String qScore;
        private String dpId;
        private String rdsId;
        private String rdsVer;
        private String dc;
        private String mi;
        private String mc;
        private String Skey;
        private String ci;
        private String Hmac;
        private String Data;
        private String type;

    public String getVendorCode() {
        return VendorCode;
    }

    public void setVendorCode(String VendorCode) {
        this.VendorCode = VendorCode;
    }

    public String getTerminalID() {
        return TerminalID;
    }

    public void setTerminalID(String TerminalID) {
        this.TerminalID = TerminalID;
    }

    public String getAadhaar_VID() {
        return Aadhaar_VID;
    }

    public void setAadhaar_VID(String Aadhaar_VID) {
        this.Aadhaar_VID = Aadhaar_VID;
    }

    public String getSTAN() {
        return STAN;
    }

    public void setSTAN(String STAN) {
        this.STAN = STAN;
    }

    public String getRRN() {
        return RRN;
    }

    public void setRRN(String RRN) {
        this.RRN = RRN;
    }

    public String getTransactionDateTime() {
        return TransactionDateTime;
    }

    public void setTransactionDateTime(String TransactionDateTime) {
        this.TransactionDateTime = TransactionDateTime;
    }

    public String getTransactionDate() {
        return TransactionDate;
    }

    public void setTransactionDate(String TransactionDate) {
        this.TransactionDate = TransactionDate;
    }

    public String getTransactionTime() {
        return TransactionTime;
    }

    public void setTransactionTime(String TransactionTime) {
        this.TransactionTime = TransactionTime;
    }

    public String getfCount() {
        return fCount;
    }

    public void setfCount(String fCount) {
        this.fCount = fCount;
    }

    public String getfType() {
        return fType;
    }

    public void setfType(String fType) {
        this.fType = fType;
    }

    public String getiCount() {
        return iCount;
    }

    public void setiCount(String iCount) {
        this.iCount = iCount;
    }

    public String getiType() {
        return iType;
    }

    public void setiType(String iType) {
        this.iType = iType;
    }

    public String getpCount() {
        return pCount;
    }

    public void setpCount(String pCount) {
        this.pCount = pCount;
    }

    public String getpType() {
        return pType;
    }

    public void setpType(String pType) {
        this.pType = pType;
    }

    public String getNmPoints() {
        return nmPoints;
    }

    public void setNmPoints(String nmPoints) {
        this.nmPoints = nmPoints;
    }

    public String getqScore() {
        return qScore;
    }

    public void setqScore(String qScore) {
        this.qScore = qScore;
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

    public String getSkey() {
        return Skey;
    }

    public void setSkey(String Skey) {
        this.Skey = Skey;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getHmac() {
        return Hmac;
    }

    public void setHmac(String Hmac) {
        this.Hmac = Hmac;
    }

    public String getData() {
        return Data;
    }

    public void setData(String Data) {
        this.Data = Data;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public long getRequest_Id() {
        return request_Id;
    }

    public void setRequest_Id(long request_Id) {
        this.request_Id = request_Id;
    }

    @Override
    public String toString() {
        return "Ekyc_Request{" + "request_Id=" + request_Id + ", VendorCode=" + VendorCode + ", TerminalID=" + TerminalID + ", Aadhaar_VID=" + Aadhaar_VID + ", STAN=" + STAN + ", RRN=" + RRN + ", TransactionDateTime=" + TransactionDateTime + ", TransactionDate=" + TransactionDate + ", TransactionTime=" + TransactionTime + ", fCount=" + fCount + ", fType=" + fType + ", iCount=" + iCount + ", iType=" + iType + ", pCount=" + pCount + ", pType=" + pType + ", nmPoints=" + nmPoints + ", qScore=" + qScore + ", dpId=" + dpId + ", rdsId=" + rdsId + ", rdsVer=" + rdsVer + ", dc=" + dc + ", mi=" + mi + ", mc=" + mc + ", Skey=" + Skey + ", ci=" + ci + ", Hmac=" + Hmac + ", Data=" + Data + ", type=" + type + '}';
    }
        
}
