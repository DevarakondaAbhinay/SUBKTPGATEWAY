/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

/**
 *
 * @author Karthik
 */

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;



@Generated("jsonschema2pojo")
public class ANMCustomerFeedBackRequest {

    @SerializedName("staffId")
    @Expose
    private String staffId;
    @SerializedName("bcoId")
    @Expose
    private String bcoId;
    @SerializedName("Name")
    @Expose
    private String name;
    @SerializedName("Location")
    @Expose
    private String location;
    @SerializedName("phone Number")
    @Expose
    private String phoneNumber;
    @SerializedName("WhatsApp available")
    @Expose
    private String whatsAppAvailable;
    @SerializedName("WhatsApp Number")
    @Expose
    private String whatsAppNumber;
    @SerializedName("qtnAnswersList")
    @Expose
    private List<QtnAnswers> qtnAnswersList = null;

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getBcoId() {
        return bcoId;
    }

    public void setBcoId(String bcoId) {
        this.bcoId = bcoId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getWhatsAppAvailable() {
        return whatsAppAvailable;
    }

    public void setWhatsAppAvailable(String whatsAppAvailable) {
        this.whatsAppAvailable = whatsAppAvailable;
    }

    public String getWhatsAppNumber() {
        return whatsAppNumber;
    }

    public void setWhatsAppNumber(String whatsAppNumber) {
        this.whatsAppNumber = whatsAppNumber;
    }

    public List<QtnAnswers> getQtnAnswersList() {
        return qtnAnswersList;
    }

    public void setQtnAnswersList(List<QtnAnswers> qtnAnswersList) {
        this.qtnAnswersList = qtnAnswersList;
    }

}
