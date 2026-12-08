/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

/**
 *
 * @author Lenovo
 */
import java.io.Serializable;


public class FINOCashwithdrawalRequest implements Serializable {

    private String bcomobile;
    private String serviceID;
    private String clientRefID;
    private String mobileNo;
    private String aadharNo;
    private Integer totalAmount;
    private String bankName;
    private String pidData;
    private String nBIN;
    private String terminalId;
    private String iPAddress;
    private String latitude;
    private String longitude;
    private String iMEIMAC;
    private String deviceNo;
    private String checkSum;

    public String getBcomobile() {
        return bcomobile;
    }

    public void setBcomobile(String bcomobile) {
        this.bcomobile = bcomobile;
    }

    public String getServiceID() {
        return serviceID;
    }

    public void setServiceID(String serviceID) {
        this.serviceID = serviceID;
    }

    public String getClientRefID() {
        return clientRefID;
    }

    public void setClientRefID(String clientRefID) {
        this.clientRefID = clientRefID;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getAadharNo() {
        return aadharNo;
    }

    public void setAadharNo(String aadharNo) {
        this.aadharNo = aadharNo;
    }

    public Integer getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Integer totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getPidData() {
        return pidData;
    }

    public void setPidData(String pidData) {
        this.pidData = pidData;
    }

    public String getnBIN() {
        return nBIN;
    }

    public void setnBIN(String nBIN) {
        this.nBIN = nBIN;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getiPAddress() {
        return iPAddress;
    }

    public void setiPAddress(String iPAddress) {
        this.iPAddress = iPAddress;
    }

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

    public String getiMEIMAC() {
        return iMEIMAC;
    }

    public void setiMEIMAC(String iMEIMAC) {
        this.iMEIMAC = iMEIMAC;
    }

    public String getDeviceNo() {
        return deviceNo;
    }

    public void setDeviceNo(String deviceNo) {
        this.deviceNo = deviceNo;
    }

    public String getCheckSum() {
        return checkSum;
    }

    public void setCheckSum(String checkSum) {
        this.checkSum = checkSum;
    }

    @Override
    public String toString() {
        return "FINOCashwithdrawalRequest{" + "bcomobile=" + bcomobile + ", serviceID=" + serviceID + ", clientRefID=" + clientRefID + ", mobileNo=" + mobileNo + ", aadharNo=" + aadharNo + ", totalAmount=" + totalAmount + ", bankName=" + bankName + ", pidData=" + pidData + ", nBIN=" + nBIN + ", terminalId=" + terminalId + ", iPAddress=" + iPAddress + ", latitude=" + latitude + ", longitude=" + longitude + ", iMEIMAC=" + iMEIMAC + ", deviceNo=" + deviceNo + ", checkSum=" + checkSum + '}';
    }


}
