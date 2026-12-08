/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

import java.util.HashMap;

/**
 *
 * @author Murali
 */
public class EKYC {
    private String mcc;
    private String posEntryMode;
    private String posCode;
    private String caTid;
    private String caId;
    private String caTa;
    private String bio;
    private String bt;
    private String udc;
//    private String pip;
//    private String fdc;
//    private String idc;
//    private String lot;
//    private String lov;
    private String ci;
    private String encodedSk;
    private String type;
    private String encodedValue;
    private String encodedHmac;
    private String uid;
    private String pidTs;

    //Added in eKyc 2.1 RD services
    private String dpid;
    private String rdsid;
    private String rdsver;
    private String dc;
    private String mi;
    private String mc;
    //added in 2.5
    private String communicatioId;
    /**
     * @return the mcc
     */
    public String getMcc() {
        return mcc;
    }

    /**
     * @param mcc the mcc to set
     */
    public void setMcc(String mcc) {
        this.mcc = mcc;
    }

    /**
     * @return the posEntryMode
     */
    public String getPosEntryMode() {
        return posEntryMode;
    }

    /**
     * @param posEntryMode the posEntryMode to set
     */
    public void setPosEntryMode(String posEntryMode) {
        this.posEntryMode = posEntryMode;
    }

    /**
     * @return the posCode
     */
    public String getPosCode() {
        return posCode;
    }

    /**
     * @param posCode the posCode to set
     */
    public void setPosCode(String posCode) {
        this.posCode = posCode;
    }

    /**
     * @return the caTid
     */
    public String getCaTid() {
        return caTid;
    }

    /**
     * @param caTid the caTid to set
     */
    public void setCaTid(String caTid) {
        this.caTid = caTid;
    }

    /**
     * @return the caId
     */
    public String getCaId() {
        return caId;
    }

    /**
     * @param caId the caId to set
     */
    public void setCaId(String caId) {
        this.caId = caId;
    }

    /**
     * @return the caTa
     */
    public String getCaTa() {
        return caTa;
    }

    /**
     * @param caTa the caTa to set
     */
    public void setCaTa(String caTa) {
        this.caTa = caTa;
    }

    /**
     * @return the bio
     */
    public String getBio() {
        return bio;
    }

    /**
     * @param bio the bio to set
     */
    public void setBio(String bio) {
        this.bio = bio;
    }

    /**
     * @return the bt
     */
    public String getBt() {
        return bt;
    }

    /**
     * @param bt the bt to set
     */
    public void setBt(String bt) {
        this.bt = bt;
    }

    /**
     * @return the udc
     */
    public String getUdc() {
        return udc;
    }

    /**
     * @param udc the udc to set
     */
    public void setUdc(String udc) {
        this.udc = udc;
    }

//    /**
//     * @return the pip
//     */
//    public String getPip() {
//        return pip;
//    }
//
//    /**
//     * @param pip the pip to set
//     */
//    public void setPip(String pip) {
//        this.pip = pip;
//    }
//
//    /**
//     * @return the fdc
//     */
//    public String getFdc() {
//        return fdc;
//    }
//
//    /**
//     * @param fdc the fdc to set
//     */
//    public void setFdc(String fdc) {
//        this.fdc = fdc;
//    }
//
//    /**
//     * @return the idc
//     */
//    public String getIdc() {
//        return idc;
//    }
//
//    /**
//     * @param idc the idc to set
//     */
//    public void setIdc(String idc) {
//        this.idc = idc;
//    }
//
//    /**
//     * @return the lot
//     */
//    public String getLot() {
//        return lot;
//    }
//
//    /**
//     * @param lot the lot to set
//     */
//    public void setLot(String lot) {
//        this.lot = lot;
//    }
//
//    /**
//     * @return the lov
//     */
//    public String getLov() {
//        return lov;
//    }
//
//    /**
//     * @param lov the lov to set
//     */
//    public void setLov(String lov) {
//        this.lov = lov;
//    }
    /**
     * @return the ci
     */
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
     * @return the encodedSk
     */
    public String getEncodedSk() {
        return encodedSk;
    }

    /**
     * @param encodedSk the encodedSk to set
     */
    public void setEncodedSk(String encodedSk) {
        this.encodedSk = encodedSk;
    }

    /**
     * @return the type
     */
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
     * @return the encodedValue
     */
    public String getEncodedValue() {
        return encodedValue;
    }

    /**
     * @param encodedValue the encodedValue to set
     */
    public void setEncodedValue(String encodedValue) {
        this.encodedValue = encodedValue;
    }

    /**
     * @return the encodedHmac
     */
    public String getEncodedHmac() {
        return encodedHmac;
    }

    /**
     * @param encodedHmac the encodedHmac to set
     */
    public void setEncodedHmac(String encodedHmac) {
        this.encodedHmac = encodedHmac;
    }

    /**
     * @return the uid
     */
    public String getUid() {
        return uid;
    }

    /**
     * @param uid the uid to set
     */
    public void setUid(String uid) {
        this.uid = uid;
    }

    /**
     * @return the pidTs
     */
    public String getPidTs() {
        return pidTs;
    }

    /**
     * @param pidTs the pidTs to set
     */
    public void setPidTs(String pidTs) {
        this.pidTs = pidTs;
    }

    public String getJSONString(){
       return "{\"transactionInfo\":{\"mcc\":\""+ mcc +"\",\"posEntryMode\":\""+ posEntryMode +"\",\"posCode\":\""+ posCode +"\",\"caTid\":\""+ caTid +"\",\"caId\":\""+ caId +"\",\"caTa\":\""+ caTa +"\"},\"kycReqInfo\":{\"auth\":{\"uses\":{\"bio\":\""+ bio +"\",\"bt\":\""+ bt +"\"},\"meta\":{\"udc\":\""+ udc +"\",\"dpId\":\""+ getDpid() +"\",\"rdsId\":\""+ getRdsid() +"\",\"rdsVer\":\""+ getRdsver() +"\",\"dc\":\""+ getDc() +"\",\"mi\":\""+ getMi() +"\",\"mc\":\""+ getMc() +"\"},\"skey\":{\"ci\":\""+ ci +"\",\"encodedSk\":\""+ encodedSk +"\"},\"data\":{\"type\":\""+ type +"\",\"encodedValue\":\""+ encodedValue +"\"},\"uid\":\""+ uid +"\",\"encodedHmac\":\""+ encodedHmac +"\",\"rc\":\"Y\","+"\"communicationId\":\""+communicatioId+"\"},\"pfr\":\"Y\"}}";
    }

    public String getBioJSONString() {
        return "{\"transactionInfo\":{\"mcc\":\"" + mcc + "\",\"posEntryMode\":\"" + posEntryMode + "\",\"posCode\":\"" + posCode + "\",\"caTid\":\"" + caTid + "\",\"caId\":\"" + caId + "\",\"caTa\":\"" + caTa + "\"},\"auth\":{\"uses\":{\"bio\":\"" + bio + "\",\"bt\":\"" + bt + "\"},\"meta\":{\"rdsId\":\"" + getRdsid() + "\",\n"
                + "			\"rdsVer\":\"" + getRdsver() + "\",\n"
                + "			\"dpId\":\"" + getDpid() + "\",\"dc\":\"" + getDc() + "\",\"mi\":\"" + getMi() + "\",\"mc\":\"" + getMc() + "\"},\"skey\":{\"ci\":\"" + ci + "\",\"encodedSk\":\"" + encodedSk + "\"},\"data\":{\"type\":\"" + type + "\",\"encodedValue\":\"" + encodedValue + "\"},\"encodedHmac\":\"" + encodedHmac + "\",\"uid\":\"" + uid + "\",\"rc\":\"Y\"," + "\"communicationId\":\"" + communicatioId + "\"},\"txn\":\"\"}}";
    }

    /**
     * @return the dpid
     */
    public String getDpid() {
        return dpid;
    }

    /**
     * @param dpid the dpid to set
     */
    public void setDpid(String dpid) {
        this.dpid = dpid;
    }

    /**
     * @return the rdsid
     */
    public String getRdsid() {
        return rdsid;
    }

    /**
     * @param rdsid the rdsid to set
     */
    public void setRdsid(String rdsid) {
        this.rdsid = rdsid;
    }

    /**
     * @return the rdsver
     */
    public String getRdsver() {
        return rdsver;
    }

    /**
     * @param rdsver the rdsver to set
     */
    public void setRdsver(String rdsver) {
        this.rdsver = rdsver;
    }

    /**
     * @return the dc
     */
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
    public String getMc() {
        return mc;
    }

    /**
     * @param mc the mc to set
     */
    public void setMc(String mc) {
        this.mc = mc;
    }

    public String getCommunicatioId() {
        return communicatioId;
    }

    public void setCommunicatioId(String communicatioId) {
        this.communicatioId = communicatioId;
    }

}
