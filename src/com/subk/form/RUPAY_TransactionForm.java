/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.forms.TransactionForm2;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public class RUPAY_TransactionForm extends TransactionForm2 {

    private String dstAccNo;
    private String balance;
    private String reason;
    private String transId;
    private String transDatetime;
    private String rrn;
    private String stan;
    private String dstCusName;
    private String agentId;
    private String terminalId;
    private String terminalLoc;
    private String authCode;
    private String bcoPincode;
    private String posMode;
    private String track2;
    private String deviceSerialNo;
    private String tpkKey;
    private String pinBlock;
    private String custCardNo;

    public String getCustCardNo() {
        return custCardNo;
    }

    public void setCustCardNo(String custCardNo) {
        this.custCardNo = custCardNo;
    }

    public String getTrack2() {
        return track2;
    }

    public void setTrack2(String track2) {
        this.track2 = track2;
    }

    public String getPosMode() {
        return posMode;
    }

    public void setPosMode(String posMode) {
        this.posMode = posMode;
    }

    public String getBcoPincode() {
        return bcoPincode;
    }

    public void setBcoPincode(String bcoPincode) {
        this.bcoPincode = bcoPincode;
    }

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getTerminalLoc() {
        return terminalLoc;
    }

    public void setTerminalLoc(String terminalLoc) {
        this.terminalLoc = terminalLoc;
    }
    private int allowedMntsDiff;

    public int getAllowedMntsDiff() {
        return allowedMntsDiff;
    }

    public void setAllowedMntsDiff(int allowedMntsDiff) {
        this.allowedMntsDiff = allowedMntsDiff;
    }

    public String getDstCusName() {
        return dstCusName;
    }

    public void setDstCusName(String dstCusName) {
        this.dstCusName = dstCusName;
    }

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getDstAccNo() {
        return dstAccNo;
    }

    public void setDstAccNo(String dstAccNo) {
        this.dstAccNo = dstAccNo;
    }

    public String getDeviceSerialNo() {
        return deviceSerialNo;
    }

    public void setDeviceSerialNo(String deviceSerialNo) {
        this.deviceSerialNo = deviceSerialNo;
    }

    public String getTpkKey() {
        return tpkKey;
    }

    public void setTpkKey(String tpkKey) {
        this.tpkKey = tpkKey;
    }

    public String getPinBlock() {
        return pinBlock;
    }

    public void setPinBlock(String pinBlock) {
        this.pinBlock = pinBlock;
    }

    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);


        if (hm.get("TRANSDATETIME") != null) {
            transDatetime = Base64Coder.decodeString(hm.get("TRANSDATETIME").toString());
        }

        if (hm.get("CUSTACCNO") != null) {
            setAccount_No(Base64Coder.decodeString(hm.get("CUSTACCNO").toString()));
        }

        if (hm.get("CUSTCARDNO") != null) {
            custCardNo = Base64Coder.decodeString((String) hm.get("CUSTCARDNO"));
        }

//        if (hm.get("POS_MODE") != null) {
//            posMode = (Base64Coder.decodeString(hm.get("POS_MODE").toString()));
//        }


        if (hm.get("TRACK2") != null) {
            track2 = (Base64Coder.decodeString(hm.get("TRACK2").toString()));
        }


        if (hm.get("DEVICESERIALNO") != null) {
            deviceSerialNo = Base64Coder.decodeString((String) hm.get("DEVICESERIALNO"));

        }

        if (hm.get("PINBLOCK") != null) {
            pinBlock = Base64Coder.decodeString((String) hm.get("PINBLOCK"));

        }

    }
}
