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
public class TransactionDetails implements Serializable{
    private int bcoID;
    private String transType;
    private String transDateTime;
    private String cusMob;
    private long stan;
    private String subkRRN;
    private long transID;
    private String transStatus;
    private int transAMT;

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    public String getCusMob() {
        return cusMob;
    }

    public void setCusMob(String cusMob) {
        this.cusMob = cusMob;
    }

    public long getStan() {
        return stan;
    }

    public void setStan(long stan) {
        this.stan = stan;
    }

    public String getSubkRRN() {
        return subkRRN;
    }

    public void setSubkRRN(String subkRRN) {
        this.subkRRN = subkRRN;
    }

    public long getTransID() {
        return transID;
    }

    public void setTransID(long transID) {
        this.transID = transID;
    }

    public String getTransStatus() {
        return transStatus;
    }

    public void setTransStatus(String transStatus) {
        this.transStatus = transStatus;
    }

    public int getTransAMT() {
        return transAMT;
    }

    public void setTransAMT(int transAMT) {
        this.transAMT = transAMT;
    }
}
