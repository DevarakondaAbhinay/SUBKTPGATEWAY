/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.TransactionForm2;
import java.util.HashMap;

/**
 *
 * @author Suresh
 */
public class TPD_TransactionForm extends TransactionForm2{
    
    private String balance;
    private String status;
    private String reason;
    private String transId;
    private String transDatetime;
    private String rrn;
    private String stan;
    private String authCode;
    private String posMode;
    
    
    private String agentId;
    private String terminalId;
    private String terminalLoc;

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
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

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }

    public String getPosMode() {
        return posMode;
    }

    public void setPosMode(String posMode) {
        this.posMode = posMode;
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

    
    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);
        try{
            if (hm.get("CUSTACCNO") != null) {
               setAccount_No(Base64Coder.decodeString(hm.get("CUSTACCNO").toString()));
            }
            if (hm.get("POS_MODE") != null) {
                posMode = (Base64Coder.decodeString(hm.get("POS_MODE").toString()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
