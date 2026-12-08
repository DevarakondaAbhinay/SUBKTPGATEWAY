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
public class BCOAlertMessage implements Serializable{
    private long messageId;
    private int bcoID;
    private String message;
    private String messageType;
    private String confirmationStatus;
    private String confirmationDate;
    private String lastSentDate;
    private int messageSentCount;
    private String sendOnceInADay;
    private String expiryDate;
    private String createdDate;
    private int maxSendCount;
    private String bcResponse;
    
    private String status;
    private String reason;

    public long getMessageId() {
        return messageId;
    }

    public void setMessageId(long messageId) {
        this.messageId = messageId;
    }

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getConfirmationStatus() {
        return confirmationStatus;
    }

    public void setConfirmationStatus(String confirmationStatus) {
        this.confirmationStatus = confirmationStatus;
    }

    public String getConfirmationDate() {
        return confirmationDate;
    }

    public void setConfirmationDate(String confirmationDate) {
        this.confirmationDate = confirmationDate;
    }

    public String getLastSentDate() {
        return lastSentDate;
    }

    public void setLastSentDate(String lastSentDate) {
        this.lastSentDate = lastSentDate;
    }

    public int getMessageSentCount() {
        return messageSentCount;
    }

    public void setMessageSentCount(int messageSentCount) {
        this.messageSentCount = messageSentCount;
    }

    public String getSendOnceInADay() {
        return sendOnceInADay;
    }

    public void setSendOnceInADay(String sendOnceInADay) {
        this.sendOnceInADay = sendOnceInADay;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public int getMaxSendCount() {
        return maxSendCount;
    }

    public void setMaxSendCount(int maxSendCount) {
        this.maxSendCount = maxSendCount;
    }

    public String getBcResponse() {
        return bcResponse;
    }

    public void setBcResponse(String bcResponse) {
        this.bcResponse = bcResponse;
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
    
    
    
}
