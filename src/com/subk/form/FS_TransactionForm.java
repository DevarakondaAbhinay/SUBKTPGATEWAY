/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import java.util.Hashtable;
import org.apache.struts.action.ActionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class FS_TransactionForm extends ActionForm {

    private String fsID;
    private String fsMobile;
    private String fsName;
    private String fsPin;
    private String fsNewPin;
    private float fsPrevFloat;
    private float fsCurrentFloat;
    private String bcoID;
    private float bcoPrevFloat;
    private float bcoCurrentFloat;
    private float bcoAllowedFloat;
    private String bcoName;
    private String bcoMobile;
    private String transAmt;
    private String servcieType;
    private String transType;
    private String imeiNo;
    private String fingerPrint;
    private String status;
    private String reason;
    private String transID;
    private String transDateTime;
    private String bank;
    private String designation;
    private String servicesList;
    private String bcoIDs;
    private String simNo;
    private String transDetails;

    public float getBcoAllowedFloat() {
        return bcoAllowedFloat;
    }

    public void setBcoAllowedFloat(float bcoAllowedFloat) {
        this.bcoAllowedFloat = bcoAllowedFloat;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getTransDetails() {
        return transDetails;
    }

    public void setTransDetails(String transDetails) {
        this.transDetails = transDetails;
    }

    public String getSimNo() {
        return simNo;
    }

    public void setSimNo(String simNo) {
        this.simNo = simNo;
    }

    public String getServicesList() {
        return servicesList;
    }

    public void setServicesList(String servicesList) {
        this.servicesList = servicesList;
    }

    public String getBcoIDs() {
        return bcoIDs;
    }

    public void setBcoIDs(String bcoIDs) {
        this.bcoIDs = bcoIDs;
    }

    public String getFsMobile() {
        return fsMobile;
    }

    public void setFsMobile(String fsMobile) {
        this.fsMobile = fsMobile;
    }

    public String getFsName() {
        return fsName;
    }

    public void setFsName(String fsName) {
        this.fsName = fsName;
    }

    public String getFsPin() {
        return fsPin;
    }

    public void setFsPin(String fsPin) {
        this.fsPin = fsPin;
    }

    public String getFsNewPin() {
        return fsNewPin;
    }

    public void setFsNewPin(String fsNewPin) {
        this.fsNewPin = fsNewPin;
    }

    public float getFsPrevFloat() {
        return fsPrevFloat;
    }

    public void setFsPrevFloat(float fsPrevFloat) {
        this.fsPrevFloat = fsPrevFloat;
    }

    public float getFsCurrentFloat() {
        return fsCurrentFloat;
    }

    public void setFsCurrentFloat(float fsCurrentFloat) {
        this.fsCurrentFloat = fsCurrentFloat;
    }

    public float getBcoPrevFloat() {
        return bcoPrevFloat;
    }

    public void setBcoPrevFloat(float bcoPrevFloat) {
        this.bcoPrevFloat = bcoPrevFloat;
    }

    public float getBcoCurrentFloat() {
        return bcoCurrentFloat;
    }

    public void setBcoCurrentFloat(float bcoCurrentFloat) {
        this.bcoCurrentFloat = bcoCurrentFloat;
    }

    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getTransID() {
        return transID;
    }

    public void setTransID(String transID) {
        this.transID = transID;
    }

    public String getFsID() {
        return fsID;
    }

    public void setFsID(String fsID) {
        this.fsID = fsID;
    }

    public String getBcoID() {
        return bcoID;
    }

    public void setBcoID(String bcoID) {
        this.bcoID = bcoID;
    }

    public String getBcoName() {
        return bcoName;
    }

    public void setBcoName(String bcoName) {
        this.bcoName = bcoName;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getTransAmt() {
        return transAmt;
    }

    public void setTransAmt(String transAmt) {
        this.transAmt = transAmt;
    }

    public String getServcieType() {
        return servcieType;
    }

    public void setServcieType(String servcieType) {
        this.servcieType = servcieType;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getImeiNo() {
        return imeiNo;
    }

    public void setImeiNo(String imeiNo) {
        this.imeiNo = imeiNo;
    }

    public String getFingerPrint() {
        return fingerPrint;
    }

    public void setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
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

    public void initializeParameters(HashMap fields) {

        if (fields.get("FS_ID") != null) {
            fsID = Base64Coder.decodeString(String.valueOf(fields.get("FS_ID")));
        }

        if (fields.get("FS_PIN") != null) {
            fsPin = Base64Coder.decodeString(String.valueOf(fields.get("FS_PIN")));
        }

        if (fields.get("FS_NEW_PIN") != null) {
            fsNewPin = Base64Coder.decodeString(String.valueOf(fields.get("FS_NEW_PIN")));
        }

        if (fields.get("BCO_ID") != null) {
            bcoID = Base64Coder.decodeString(String.valueOf(fields.get("BCO_ID")));
        }

        if (fields.get("AMOUNT") != null) {
            transAmt = Base64Coder.decodeString(String.valueOf(fields.get("AMOUNT")));
        }

        if (fields.get("SERVICE_TYPE") != null) {
            servcieType = Base64Coder.decodeString(String.valueOf(fields.get("SERVICE_TYPE")));
        }

        if (fields.get("TRANS_TYPE") != null) {
            transType = Base64Coder.decodeString(String.valueOf(fields.get("TRANS_TYPE")));
        }

        if (fields.get("IMEI_NO") != null) {
            imeiNo = Base64Coder.decodeString(String.valueOf(fields.get("IMEI_NO")));
        }

        if (fields.get("BIO_DATA") != null) {
            fingerPrint = Base64Coder.decodeString(String.valueOf(fields.get("BIO_DATA")));
        }

        if (fields.get("SIM_NO") != null) {
            simNo = Base64Coder.decodeString(String.valueOf(fields.get("SIM_NO")));
        }


    }
}
