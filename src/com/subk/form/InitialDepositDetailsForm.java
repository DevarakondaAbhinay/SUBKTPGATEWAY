/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Ramakrishna-IT
 */
public class InitialDepositDetailsForm {
    
   private String id;
   private String cusMobileNo;
   private String acType;
   private int amount;
   private String bankName;
   private String depositDateTime;
   private String downloadDateTime;
   private String acStatus;
   private String refundStatus;
   private String remarks;
   
   private Long bcoID;
   private Long stan;

    public Long getBcoID() {
        return bcoID;
    }

    public void setBcoID(Long bcoID) {
        this.bcoID = bcoID;
    }

    public Long getStan() {
        return stan;
    }

    public void setStan(Long stan) {
        this.stan = stan;
    }
   
   
   
   
   private long transID;

    public long getTransID() {
        return transID;
    }

    public void setTransID(long transID) {
        this.transID = transID;
    }
   
   
   

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

   
   
   
    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }



    public String getAcType() {
        return acType;
    }

    public void setAcType(String acType) {
        this.acType = acType;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getDepositDateTime() {
        return depositDateTime;
    }

    public void setDepositDateTime(String depositDateTime) {
        this.depositDateTime = depositDateTime;
    }

    public String getDownloadDateTime() {
        return downloadDateTime;
    }

    public void setDownloadDateTime(String downloadDateTime) {
        this.downloadDateTime = downloadDateTime;
    }

    public String getAcStatus() {
        return acStatus;
    }

    public void setAcStatus(String acStatus) {
        this.acStatus = acStatus;
    }

    public String getRefundStatus() {
        return refundStatus;
    }

    public void setRefundStatus(String refundStatus) {
        this.refundStatus = refundStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
   
   
   
    
}
