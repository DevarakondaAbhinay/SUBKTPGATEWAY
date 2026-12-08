/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

/**
 *
 * @author subash
 */
public class TrackingData {
    private String latitude;
    private String longitude;
    private String battery;
    private String dateTime;

    /**
     * @return the latitude
     */
    public String getLatitude() {
        return latitude;
    }

    /**
     * @param latitude the latitude to set
     */
    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    /**
     * @return the longitude
     */
    public String getLongitude() {
        return longitude;
    }

    /**
     * @param longitude the longitude to set
     */
    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    /**
     * @return the battery
     */
    public String getBattery() {
        return battery;
    }

    /**
     * @param battery the battery to set
     */
    public void setBattery(String battery) {
        this.battery = battery;
    }

    /**
     * @return the dateTime
     */
    public String getDateTime() {
        return dateTime;
    }

    /**
     * @param dateTime the dateTime to set
     */
    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return "TrackingData{" + "latitude=" + latitude + ", longitude=" + longitude + ", battery=" + battery + ", dateTime=" + dateTime + '}';
    }
    
}
