package com.subk.xml;

import java.util.ArrayList;

/**
 *
 * @author subash
 */
public class Tracker {
    private String cscMobile;
    private String password;
    private ArrayList<TrackingData> dataList;

    /**
     * @return the cscMobile
     */
    public String getCscMobile() {
        return cscMobile;
    }

    /**
     * @param cscMobile the cscMobile to set
     */
    public void setCscMobile(String cscMobile) {
        this.cscMobile = cscMobile;
    }

    /**
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return the dataList
     */
    public ArrayList<TrackingData> getDataList() {
        return dataList;
    }

    /**
     * @param dataList the dataList to set
     */
    public void setDataList(ArrayList<TrackingData> dataList) {
        this.dataList = dataList;
    }

    @Override
    public String toString() {
        return "Tracker{" + "cscMobile=" + cscMobile + ", password=" + password + ", dataList=" + dataList + '}';
    }
    
}
