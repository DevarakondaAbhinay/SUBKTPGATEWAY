/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.io.Serializable;

/**
 *
 * @author Suresh
 */
public class BCOProfile implements Serializable{
    private String bcoMobile;
    private int bcoID;
    private String bcoName;
    private String agentId;
    private String terminalId;
    private String terminalLoc;

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }
    
    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getBcoName() {
        return bcoName;
    }

    public void setBcoName(String bcoName) {
        this.bcoName = bcoName;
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
    
    
}
