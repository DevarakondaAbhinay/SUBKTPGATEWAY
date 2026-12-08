/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class BCOTerminalDetailsDao extends DatabaseDao {

    private String bcoId;
    private String terminalId;
    private String terminalLocation;
    private String agentId;
    private String stateId;
    private String bcName;
    private String pincode;
    
    private String stateCode;

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }
    

    public boolean loadTerminalDetails(int bcoId) {

        try {
            String query = "select TerminalId,TerminalLoc,BCO_Name,BD_State_ID,Agent_ID,Pincode from bco_profile where BCO_ID=" + bcoId;
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return false;
            }
            HashMap map = (HashMap) list.get(0);
            terminalId = (String) map.get("TerminalId");
            terminalLocation = (String) map.get("TerminalLoc");
            bcName=(String) map.get("BCO_Name");
            stateId=String.valueOf(map.get("BD_State_ID"));
            agentId=(String) map.get("Agent_ID");
            pincode=(String) map.get("Pincode");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean loadStateCodeDetails(String stateCodesId) {

        try {
            String query = "select StateCode from StateCodes where StateID=" + stateCodesId;
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return false;
            }
            HashMap map = (HashMap) list.get(0);
            stateId=(String) map.get("StateCode");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
      public String getStateCode(int bcoId) {

        try {
            String query = "select StateCode from bco_profile where BCO_ID=" + bcoId;
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            stateCode = (String) map.get("StateCode");
           
            return stateCode;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getBcoId() {
        return bcoId;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public String getTerminalLocation() {
        return terminalLocation;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getStateId() {
        return stateId;
    }

    public void setStateId(String stateId) {
        this.stateId = stateId;
    }

    public String getBcName() {
        return bcName;
    }

    public void setBcName(String bcName) {
        this.bcName = bcName;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
    
    
    
}
