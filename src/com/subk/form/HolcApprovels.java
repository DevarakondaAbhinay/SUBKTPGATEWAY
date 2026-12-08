/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.io.Serializable;

/**
 *
 * @author suresh
 */
public class HolcApprovels implements Serializable{
    private long applicationid;
    private int empid;
    private String approvelStatus;
    private String updateDateTime;
    private String recommendedLoanAmount;
    private String recommendedInstalmentAmount;
    private String recommendedNoOfMonths;
    private String remarks;
    
    public long getApplicationid() {
        return applicationid;
    }

    public void setApplicationid(long applicationid) {
        this.applicationid = applicationid;
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getApprovelStatus() {
        return approvelStatus;
    }

    public void setApprovelStatus(String approvelStatus) {
        this.approvelStatus = approvelStatus;
    }

    public String getUpdateDateTime() {
        return updateDateTime;
    }

    public void setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
    }

    public String getRecommendedLoanAmount() {
        return recommendedLoanAmount;
    }

    public void setRecommendedLoanAmount(String recommendedLoanAmount) {
        this.recommendedLoanAmount = recommendedLoanAmount;
    }

    public String getRecommendedInstalmentAmount() {
        return recommendedInstalmentAmount;
    }

    public void setRecommendedInstalmentAmount(String recommendedInstalmentAmount) {
        this.recommendedInstalmentAmount = recommendedInstalmentAmount;
    }

    public String getRecommendedNoOfMonths() {
        return recommendedNoOfMonths;
    }

    public void setRecommendedNoOfMonths(String recommendedNoOfMonths) {
        this.recommendedNoOfMonths = recommendedNoOfMonths;
    }
    
    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {
        return "HolcApprovels{" + "applicationid=" + applicationid + ", empid=" + empid + ", approvelStatus=" + approvelStatus + ", updateDateTime=" + updateDateTime + ", recommendedLoanAmount=" + recommendedLoanAmount + ", recommendedInstalmentAmount=" + recommendedInstalmentAmount + ", recommendedNoOfMonths=" + recommendedNoOfMonths + ", remarks=" + remarks + '}';
    }

    
}
