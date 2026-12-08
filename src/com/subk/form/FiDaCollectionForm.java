/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.ArrayList;

/**
 *
 * @author Ramakrishna
 */
public class FiDaCollectionForm {

    private Integer categoryId;
    private String fsId;
    private String fsPin;
    private ArrayList<FiDaDataField> dataFields;
    private Integer bcoId;
    private String latitude;
    private String longitude;
    private String battery;

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getBattery() {
        return battery;
    }

    public void setBattery(String battery) {
        this.battery = battery;
    }
    
    public Integer getBcoId() {
        return bcoId;
    }

    public void setBcoId(Integer bcoId) {
        this.bcoId = bcoId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getFsId() {
        return fsId;
    }

    public void setFsId(String fsId) {
        this.fsId = fsId;
    }

    public String getFsPin() {
        return fsPin;
    }

    public void setFsPin(String fsPin) {
        this.fsPin = fsPin;
    }

    public ArrayList<FiDaDataField> getDataFields() {
        return dataFields;
    }

    public void setDataFields(ArrayList<FiDaDataField> dataFields) {
        this.dataFields = dataFields;
    }
}
