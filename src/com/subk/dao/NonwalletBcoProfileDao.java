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
public class NonwalletBcoProfileDao extends DatabaseDao {

    private String bcoId;
    private String bcoName;
    private String bcoMobile;
    private String supervisorId;
    private String status;
    private String areaName;
    private String cityName;
    private String remarks;

    public NonwalletBcoProfileDao(String bcoId) {
        fetchDetails(bcoId);
    }

    public  boolean fetchDetails(String bcoId) {
        String query = "select BCO_ID,BCO_Name,BCO_MobileNo,SupervisorID,Status,AreaName,CityName,Remarks from NonWallet_Bco_Profile where BCO_ID='" + bcoId + "'";
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return false;
        }
        HashMap map = (HashMap) list.get(0);
        this.bcoId = (String) map.get("BCO_ID");
        bcoName = (String) map.get("BCO_Name");
        bcoMobile = (String) map.get("BCO_MobileNo");
        supervisorId = (String) map.get("SupervisorID");
        status = (String) map.get("Status");
        areaName = (String) map.get("AreaName");
        cityName = (String) map.get("CityName");
        remarks = (String) map.get("Remarks");
        return true;

    }

    public String getBcoId() {
        return bcoId;
    }

    public String getBcoName() {
        return bcoName;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public String getSupervisorId() {
        return supervisorId;
    }

    public String getStatus() {
        return status;
    }

    public String getAreaName() {
        return areaName;
    }

    public String getCityName() {
        return cityName;
    }

    public String getRemarks() {
        return remarks;
    }
}
