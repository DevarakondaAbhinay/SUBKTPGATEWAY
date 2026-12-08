/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.rbl;

/**
 *
 * @author suresh
 */
public class AEPSResponse {
    
    public String bcagentid;
    public String devicecode;
    public String terminalid;
    public String requestid;
    public String maskeduidvid;
    public String purpose;
    public String iin;
    public String amount;
    public String refid;
    public String rrn;
    public String id;
    public String balamt;
    public String authcode;
    public String npcimsgid;
    public String ministatement;
    public String status;
    public String responsecode;
    public String responsetime;
    public String responsemessage;

    public String getBcagentid() {
        return bcagentid;
    }

    public void setBcagentid(String bcagentid) {
        this.bcagentid = bcagentid;
    }

    public String getDevicecode() {
        return devicecode;
    }

    public void setDevicecode(String devicecode) {
        this.devicecode = devicecode;
    }

    public String getTerminalid() {
        return terminalid;
    }

    public void setTerminalid(String terminalid) {
        this.terminalid = terminalid;
    }

    public String getRequestid() {
        return requestid;
    }

    public void setRequestid(String requestid) {
        this.requestid = requestid;
    }

    public String getMaskeduidvid() {
        return maskeduidvid;
    }

    public void setMaskeduidvid(String maskeduidvid) {
        this.maskeduidvid = maskeduidvid;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getIin() {
        return iin;
    }

    public void setIin(String iin) {
        this.iin = iin;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getRefid() {
        return refid;
    }

    public void setRefid(String refid) {
        this.refid = refid;
    }

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBalamt() {
        return balamt;
    }

    public void setBalamt(String balamt) {
        this.balamt = balamt;
    }

    public String getAuthcode() {
        return authcode;
    }

    public void setAuthcode(String authcode) {
        this.authcode = authcode;
    }

    public String getNpcimsgid() {
        return npcimsgid;
    }

    public void setNpcimsgid(String npcimsgid) {
        this.npcimsgid = npcimsgid;
    }

    public String getMinistatement() {
        return ministatement;
    }

    public void setMinistatement(String ministatement) {
        this.ministatement = ministatement;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResponsecode() {
        return responsecode;
    }

    public void setResponsecode(String responsecode) {
        this.responsecode = responsecode;
    }

    public String getResponsetime() {
        return responsetime;
    }

    public void setResponsetime(String responsetime) {
        this.responsetime = responsetime;
    }

    public String getResponsemessage() {
        return responsemessage;
    }

    public void setResponsemessage(String responsemessage) {
        this.responsemessage = responsemessage;
    }

    @Override
    public String toString() {
        return "AEPSResponse{" + "bcagentid=" + bcagentid + ", devicecode=" + devicecode + ", terminalid=" + terminalid + ", requestid=" + requestid + ", maskeduidvid=" + maskeduidvid + ", purpose=" + purpose + ", iin=" + iin + ", amount=" + amount + ", refid=" + refid + ", rrn=" + rrn + ", id=" + id + ", balamt=" + balamt + ", authcode=" + authcode + ", npcimsgid=" + npcimsgid + ", ministatement=" + ministatement + ", status=" + status + ", responsecode=" + responsecode + ", responsetime=" + responsetime + ", responsemessage=" + responsemessage + '}';
    }    
}
