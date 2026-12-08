/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Ramakrishna
 */
public class EKORemittanceRecipientForm {

    private String recipientIdType;
    private Long allowedChannel;
    private Long recipientId;
    private Long ifscStatus;
    private String account;
    private String recipientMobile;
    private String bank;
    private String recipientName;
    private Long channel;
    private String ifsc;

    public String getRecipientIdType() {
        return recipientIdType;
    }

    public void setRecipientIdType(String recipientIdType) {
        this.recipientIdType = recipientIdType;
    }

    public Long getAllowedChannel() {
        return allowedChannel;
    }

    public void setAllowedChannel(Long allowedChannel) {
        this.allowedChannel = allowedChannel;
    }

    public Long getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(Long recipientId) {
        this.recipientId = recipientId;
    }

    public Long getIfscStatus() {
        return ifscStatus;
    }

    public void setIfscStatus(Long ifscStatus) {
        this.ifscStatus = ifscStatus;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getRecipientMobile() {
        return recipientMobile;
    }

    public void setRecipientMobile(String recipientMobile) {
        this.recipientMobile = recipientMobile;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public Long getChannel() {
        return channel;
    }

    public void setChannel(Long channel) {
        this.channel = channel;
    }

    public String getIfsc() {
        return ifsc;
    }

    public void setIfsc(String ifsc) {
        this.ifsc = ifsc;
    }
}
