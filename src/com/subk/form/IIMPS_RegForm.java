package com.subk.form;

public class IIMPS_RegForm
{
  String cusMobile;
  String bcoID;
  String amount;
  String status;
  String createdDatetime;
  String updateDatetime;
  String refundStatus;
  String remarks;
  String transID;
  String stan;

  public String getTransID()
  {
    return this.transID;
  }

  public void setTransID(String transID) {
    this.transID = transID;
  }

  public String getStan() {
    return this.stan;
  }

  public void setStan(String stan) {
    this.stan = stan;
  }

  public String getCusMobile()
  {
    return this.cusMobile;
  }

  public void setCusMobile(String cusMobile) {
    this.cusMobile = cusMobile;
  }

  public String getBcoID() {
    return this.bcoID;
  }

  public void setBcoID(String bcoID) {
    this.bcoID = bcoID;
  }

  public String getAmount() {
    return this.amount;
  }

  public void setAmount(String amount) {
    this.amount = amount;
  }

  public String getStatus() {
    return this.status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public String getCreatedDatetime() {
    return this.createdDatetime;
  }

  public void setCreatedDatetime(String createdDatetime) {
    this.createdDatetime = createdDatetime;
  }

  public String getUpdateDatetime() {
    return this.updateDatetime;
  }

  public void setUpdateDatetime(String updateDatetime) {
    this.updateDatetime = updateDatetime;
  }

  public String getRefundStatus() {
    return this.refundStatus;
  }

  public void setRefundStatus(String refundStatus) {
    this.refundStatus = refundStatus;
  }

  public String getRemarks() {
    return this.remarks;
  }

  public void setRemarks(String remarks) {
    this.remarks = remarks;
  }
}