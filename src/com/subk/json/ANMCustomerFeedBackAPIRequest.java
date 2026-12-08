/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.json;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

/**
 *
 * @author kalpana
 */
@Generated("jsonschema2pojo")
public class ANMCustomerFeedBackAPIRequest {

    @SerializedName("staffId")
    @Expose
    private String staffId;

    @SerializedName("qtnAnswersList")
    @Expose

    private List<QtnAnswers> qtnAnswersList = new ArrayList<>();

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public List<QtnAnswers> getQtnAnswersList() {
        return qtnAnswersList;
    }

    public void setQtnAnswersList(List<QtnAnswers> qtnAnswersList) {
        this.qtnAnswersList = qtnAnswersList;
    }

    @Override
    public String toString() {
        return "ANMCustomerFeedBackAPIRequest{" + "staffId=" + staffId + ", qtnAnswersList=" + qtnAnswersList + '}';
    }

}
