package com.subk.ubiekyc.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author subashkumar.s
 */
@XmlRootElement(name = "EkycRequest")
public class EkycRequest {

    private String VendorCode;
    private String TerminalID;
    private String AadharNumber;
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
    private String ServerUrl;

    /**
     * @return the VendorCode
     */
    @XmlElement(name = "VendorCode")
    public String getVendorCode() {
        return VendorCode;
    }

    /**
     * @param VendorCode the VendorCode to set
     */
    public void setVendorCode(String VendorCode) {
        this.VendorCode = VendorCode;
    }

    /**
     * @return the TerminalID
     */
    @XmlElement(name = "TerminalID")
    public String getTerminalID() {
        return TerminalID;
    }

    /**
     * @param TerminalID the TerminalID to set
     */
    public void setTerminalID(String TerminalID) {
        this.TerminalID = TerminalID;
    }

    /**
     * @return the AadharNumber
     */
    @XmlElement(name = "AadharNumber")
    public String getAadharNumber() {
        return AadharNumber;
    }

    /**
     * @param AadharNumber the AadharNumber to set
     */
    public void setAadharNumber(String AadharNumber) {
        this.AadharNumber = AadharNumber;
    }

    /**
     * @return the STAN
     */
    @XmlElement(name = "STAN")
    public String getSTAN() {
        return STAN;
    }

    /**
     * @param STAN the STAN to set
     */
    public void setSTAN(String STAN) {
        this.STAN = STAN;
    }

    /**
     * @return the RRN
     */
    @XmlElement(name = "RRN")
    public String getRRN() {
        return RRN;
    }

    /**
     * @param RRN the RRN to set
     */
    public void setRRN(String RRN) {
        this.RRN = RRN;
    }

    /**
     * @return the TransactionDateTime
     */
    @XmlElement(name = "TransactionDateTime")
    public String getTransactionDateTime() {
        return TransactionDateTime;
    }

    /**
     * @param TransactionDateTime the TransactionDateTime to set
     */
    public void setTransactionDateTime(String TransactionDateTime) {
        this.TransactionDateTime = TransactionDateTime;
    }

    /**
     * @return the TransactionDate
     */
    @XmlElement(name = "TransactionDate")
    public String getTransactionDate() {
        return TransactionDate;
    }

    /**
     * @param TransactionDate the TransactionDate to set
     */
    public void setTransactionDate(String TransactionDate) {
        this.TransactionDate = TransactionDate;
    }

    /**
     * @return the TransactionTime
     */
    @XmlElement(name = "TransactionTime")
    public String getTransactionTime() {
        return TransactionTime;
    }

    /**
     * @param TransactionTime the TransactionTime to set
     */
    public void setTransactionTime(String TransactionTime) {
        this.TransactionTime = TransactionTime;
    }

    /**
     * @return the fCount
     */
    @XmlElement(name = "fCount")
    public String getfCount() {
        return fCount;
    }

    /**
     * @param fCount the fCount to set
     */
    @XmlElement(name = "")
    public void setfCount(String fCount) {
        this.fCount = fCount;
    }

    /**
     * @return the fType
     */
    @XmlElement(name = "fType")
    public String getfType() {
        return fType;
    }

    /**
     * @param fType the fType to set
     */
    public void setfType(String fType) {
        this.fType = fType;
    }

    /**
     * @return the iCount
     */
    @XmlElement(name = "iCount")
    public String getiCount() {
        return iCount;
    }

    /**
     * @param iCount the iCount to set
     */
    public void setiCount(String iCount) {
        this.iCount = iCount;
    }

    /**
     * @return the iType
     */
    @XmlElement(name = "iType")
    public String getiType() {
        return iType;
    }

    /**
     * @param iType the iType to set
     */
    public void setiType(String iType) {
        this.iType = iType;
    }

    /**
     * @return the pCount
     */
    @XmlElement(name = "pCount")
    public String getpCount() {
        return pCount;
    }

    /**
     * @param pCount the pCount to set
     */
    public void setpCount(String pCount) {
        this.pCount = pCount;
    }

    /**
     * @return the pType
     */
    @XmlElement(name = "pType")
    public String getpType() {
        return pType;
    }

    /**
     * @param pType the pType to set
     */
    public void setpType(String pType) {
        this.pType = pType;
    }

    /**
     * @return the nmPoints
     */
    @XmlElement(name = "nmPoints")
    public String getNmPoints() {
        return nmPoints;
    }

    /**
     * @param nmPoints the nmPoints to set
     */
    public void setNmPoints(String nmPoints) {
        this.nmPoints = nmPoints;
    }

    /**
     * @return the qScore
     */
    @XmlElement(name = "qScore")
    public String getqScore() {
        return qScore;
    }

    /**
     * @param qScore the qScore to set
     */
    public void setqScore(String qScore) {
        this.qScore = qScore;
    }

    /**
     * @return the dpId
     */
    @XmlElement(name = "dpId")
    public String getDpId() {
        return dpId;
    }

    /**
     * @param dpId the dpId to set
     */
    public void setDpId(String dpId) {
        this.dpId = dpId;
    }

    /**
     * @return the rdsId
     */
    @XmlElement(name = "rdsId")
    public String getRdsId() {
        return rdsId;
    }

    /**
     * @param rdsId the rdsId to set
     */
    public void setRdsId(String rdsId) {
        this.rdsId = rdsId;
    }

    /**
     * @return the rdsVer
     */
    @XmlElement(name = "rdsVer")
    public String getRdsVer() {
        return rdsVer;
    }

    /**
     * @param rdsVer the rdsVer to set
     */
    public void setRdsVer(String rdsVer) {
        this.rdsVer = rdsVer;
    }

    /**
     * @return the dc
     */
    @XmlElement(name = "dc")
    public String getDc() {
        return dc;
    }

    /**
     * @param dc the dc to set
     */
    public void setDc(String dc) {
        this.dc = dc;
    }

    /**
     * @return the mi
     */
    @XmlElement(name = "mi")
    public String getMi() {
        return mi;
    }

    /**
     * @param mi the mi to set
     */
    public void setMi(String mi) {
        this.mi = mi;
    }

    /**
     * @return the mc
     */
    @XmlElement(name = "mc")
    public String getMc() {
        return mc;
    }

    /**
     * @param mc the mc to set
     */
    public void setMc(String mc) {
        this.mc = mc;
    }

    /**
     * @return the Skey
     */
    @XmlElement(name = "Skey")
    public String getSkey() {
        return Skey;
    }

    /**
     * @param Skey the Skey to set
     */
    public void setSkey(String Skey) {
        this.Skey = Skey;
    }

    /**
     * @return the ci
     */
    @XmlElement(name = "ci")
    public String getCi() {
        return ci;
    }

    /**
     * @param ci the ci to set
     */
    public void setCi(String ci) {
        this.ci = ci;
    }

    /**
     * @return the Hmac
     */
    @XmlElement(name = "Hmac")
    public String getHmac() {
        return Hmac;
    }

    /**
     * @param Hmac the Hmac to set
     */
    public void setHmac(String Hmac) {
        this.Hmac = Hmac;
    }

    /**
     * @return the Data
     */
    @XmlElement(name = "Data")
    public String getData() {
        return Data;
    }

    /**
     * @param Data the Data to set
     */
    public void setData(String Data) {
        this.Data = Data;
    }

    /**
     * @return the type
     */
    @XmlElement(name = "type")
    public String getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * @return the ServerUrl
     */
    public String getServerUrl() {
        return ServerUrl;
    }

    /**
     * @param ServerUrl the ServerUrl to set
     */
    public void setServerUrl(String ServerUrl) {
        this.ServerUrl = ServerUrl;
    }
}
