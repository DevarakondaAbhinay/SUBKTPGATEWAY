/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Ramakrishna
 */
public class BcoServicesResponseForm {
    private String status;
    private String reason;
    private String accessToken;
    private String otaServices;
    private String defaultIp;
    private AccessIPDetailsForm[] accessIPs;
    private String upgradeURL;
    private HashMap[] serviceDownDetails;
    private String serverDatetime;
    private String deviceMACId;
    private List<BCOAlertMessage> alertMessages;
    private Map<String,String> typesMap;

    public String getDeviceMACId() {
        return deviceMACId;
    }

    public void setDeviceMACId(String deviceMACId) {
        this.deviceMACId = deviceMACId;
    }

    public String getServerDatetime() {
        return serverDatetime;
    }

    public void setServerDatetime(String serverDatetime) {
        this.serverDatetime = serverDatetime;
    }
    
    public HashMap[] getServiceDownDetails() {
        return serviceDownDetails;
    }

    public void setServiceDownDetails(HashMap[] serviceDownDetails) {
        this.serviceDownDetails = serviceDownDetails;
    }
    
    public String getDefaultIp() {
        return defaultIp;
    }

    public void setDefaultIp(String defaultIp) {
        this.defaultIp = defaultIp;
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

    public String getOtaServices() {
        return otaServices;
    }

    public void setOtaServices(String otaServices) {
        this.otaServices = otaServices;
    }

    public AccessIPDetailsForm[] getAccessIPs() {
        return accessIPs;
    }

    public void setAccessIPs(AccessIPDetailsForm[] accessIPs) {
        this.accessIPs = accessIPs;
    }

    public String getUpgradeURL() {
        return upgradeURL;
    }

    public void setUpgradeURL(String upgradeURL) {
        this.upgradeURL = upgradeURL;
    }

    public List<BCOAlertMessage> getAlertMessages() {
        return alertMessages;
    }

    public void setAlertMessages(List<BCOAlertMessage> alertMessages) {
        this.alertMessages = alertMessages;
    }

    public Map<String, String> getTypesMap() {
        return typesMap;
    }

    public void setTypesMap(Map<String, String> typesMap) {
        this.typesMap = typesMap;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
    
    
    
}
