/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="CallData")
public class HelpDeskCallData implements Serializable{
    private long applicationId;
    private String applicantNameRadio;
    private String applicantNameRemark;
    private String applicantVillNameRadio;
    private String applicantVillNameRemark;
    private String applicantShopNameRadio;
    private String applicantShopNameRemark;
    private String applicantActivityRadio;
    private String applicantActivityRemark;
    
    private String loanProductKnownFrom;
    private String loanProductKnownFromRemark;
    
    private String loanAppliedAmountRadio;
    private String loanAppliedAmountRemark;
    private String loanPurposeRadio;
    private String loanPurposeRemark;
    private String loanROIRadio;
    private String loanROIRemark;
    private String loanLPFRadio;
    private String loanLPFRemark;
    private String loanEMIRadio;
    private String loanEMIRemark;
    private String loanPaymentModeRadio;
    private String loanPaymentModeRemark;
    
    private String visitedFrmSubK;
    private String visitedFrmSubKRemark;
    private String visitorFrmSubKName;
    private String visitorFrmSubKNameRemark;
    private String noOfVisitCount;
    private String noOfVisitCountRemark;
    
    private String visitedFrmSubKBehaviour;
    private String visitedFrmSubKBehaviourRemark;
    private String haveMoneyGivenToAnyone;
    private String haveMoneyGivenToAnyoneRemark;
    private String moneyGivenToName;
    private String moneyGivenToNameRemark;
    private String moneyGivenAmount;
    private String moneyGivenAmountRemark;
    private String moneyGivenReason;
    private String moneyGivenReasonRemark;

    public long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(long applicationId) {
        this.applicationId = applicationId;
    }

    public String getApplicantNameRadio() {
        return applicantNameRadio;
    }

    public void setApplicantNameRadio(String applicantNameRadio) {
        this.applicantNameRadio = applicantNameRadio;
    }

    public String getApplicantNameRemark() {
        return applicantNameRemark;
    }

    public void setApplicantNameRemark(String applicantNameRemark) {
        this.applicantNameRemark = applicantNameRemark;
    }

    public String getApplicantVillNameRadio() {
        return applicantVillNameRadio;
    }

    public void setApplicantVillNameRadio(String applicantVillNameRadio) {
        this.applicantVillNameRadio = applicantVillNameRadio;
    }

    public String getApplicantVillNameRemark() {
        return applicantVillNameRemark;
    }

    public void setApplicantVillNameRemark(String applicantVillNameRemark) {
        this.applicantVillNameRemark = applicantVillNameRemark;
    }

    public String getApplicantShopNameRadio() {
        return applicantShopNameRadio;
    }

    public void setApplicantShopNameRadio(String applicantShopNameRadio) {
        this.applicantShopNameRadio = applicantShopNameRadio;
    }

    public String getApplicantShopNameRemark() {
        return applicantShopNameRemark;
    }

    public void setApplicantShopNameRemark(String applicantShopNameRemark) {
        this.applicantShopNameRemark = applicantShopNameRemark;
    }

    public String getApplicantActivityRadio() {
        return applicantActivityRadio;
    }

    public void setApplicantActivityRadio(String applicantActivityRadio) {
        this.applicantActivityRadio = applicantActivityRadio;
    }

    public String getApplicantActivityRemark() {
        return applicantActivityRemark;
    }

    public void setApplicantActivityRemark(String applicantActivityRemark) {
        this.applicantActivityRemark = applicantActivityRemark;
    }

    public String getLoanProductKnownFrom() {
        return loanProductKnownFrom;
    }

    public void setLoanProductKnownFrom(String loanProductKnownFrom) {
        this.loanProductKnownFrom = loanProductKnownFrom;
    }

    public String getLoanProductKnownFromRemark() {
        return loanProductKnownFromRemark;
    }

    public void setLoanProductKnownFromRemark(String loanProductKnownFromRemark) {
        this.loanProductKnownFromRemark = loanProductKnownFromRemark;
    }

    public String getLoanAppliedAmountRadio() {
        return loanAppliedAmountRadio;
    }

    public void setLoanAppliedAmountRadio(String loanAppliedAmountRadio) {
        this.loanAppliedAmountRadio = loanAppliedAmountRadio;
    }

    public String getLoanAppliedAmountRemark() {
        return loanAppliedAmountRemark;
    }

    public void setLoanAppliedAmountRemark(String loanAppliedAmountRemark) {
        this.loanAppliedAmountRemark = loanAppliedAmountRemark;
    }

    public String getLoanPurposeRadio() {
        return loanPurposeRadio;
    }

    public void setLoanPurposeRadio(String loanPurposeRadio) {
        this.loanPurposeRadio = loanPurposeRadio;
    }

    public String getLoanPurposeRemark() {
        return loanPurposeRemark;
    }

    public void setLoanPurposeRemark(String loanPurposeRemark) {
        this.loanPurposeRemark = loanPurposeRemark;
    }

    public String getLoanROIRadio() {
        return loanROIRadio;
    }

    public void setLoanROIRadio(String loanROIRadio) {
        this.loanROIRadio = loanROIRadio;
    }

    public String getLoanROIRemark() {
        return loanROIRemark;
    }

    public void setLoanROIRemark(String loanROIRemark) {
        this.loanROIRemark = loanROIRemark;
    }

    public String getLoanLPFRadio() {
        return loanLPFRadio;
    }

    public void setLoanLPFRadio(String loanLPFRadio) {
        this.loanLPFRadio = loanLPFRadio;
    }

    public String getLoanLPFRemark() {
        return loanLPFRemark;
    }

    public void setLoanLPFRemark(String loanLPFRemark) {
        this.loanLPFRemark = loanLPFRemark;
    }

    public String getLoanEMIRadio() {
        return loanEMIRadio;
    }

    public void setLoanEMIRadio(String loanEMIRadio) {
        this.loanEMIRadio = loanEMIRadio;
    }

    public String getLoanEMIRemark() {
        return loanEMIRemark;
    }

    public void setLoanEMIRemark(String loanEMIRemark) {
        this.loanEMIRemark = loanEMIRemark;
    }

    public String getLoanPaymentModeRadio() {
        return loanPaymentModeRadio;
    }

    public void setLoanPaymentModeRadio(String loanPaymentModeRadio) {
        this.loanPaymentModeRadio = loanPaymentModeRadio;
    }

    public String getLoanPaymentModeRemark() {
        return loanPaymentModeRemark;
    }

    public void setLoanPaymentModeRemark(String loanPaymentModeRemark) {
        this.loanPaymentModeRemark = loanPaymentModeRemark;
    }

    public String getVisitedFrmSubK() {
        return visitedFrmSubK;
    }

    public void setVisitedFrmSubK(String visitedFrmSubK) {
        this.visitedFrmSubK = visitedFrmSubK;
    }

    public String getVisitedFrmSubKRemark() {
        return visitedFrmSubKRemark;
    }

    public void setVisitedFrmSubKRemark(String visitedFrmSubKRemark) {
        this.visitedFrmSubKRemark = visitedFrmSubKRemark;
    }

    public String getVisitorFrmSubKName() {
        return visitorFrmSubKName;
    }

    public void setVisitorFrmSubKName(String visitorFrmSubKName) {
        this.visitorFrmSubKName = visitorFrmSubKName;
    }

    public String getVisitorFrmSubKNameRemark() {
        return visitorFrmSubKNameRemark;
    }

    public void setVisitorFrmSubKNameRemark(String visitorFrmSubKNameRemark) {
        this.visitorFrmSubKNameRemark = visitorFrmSubKNameRemark;
    }

    public String getNoOfVisitCount() {
        return noOfVisitCount;
    }

    public void setNoOfVisitCount(String noOfVisitCount) {
        this.noOfVisitCount = noOfVisitCount;
    }

    public String getNoOfVisitCountRemark() {
        return noOfVisitCountRemark;
    }

    public void setNoOfVisitCountRemark(String noOfVisitCountRemark) {
        this.noOfVisitCountRemark = noOfVisitCountRemark;
    }

    public String getVisitedFrmSubKBehaviour() {
        return visitedFrmSubKBehaviour;
    }

    public void setVisitedFrmSubKBehaviour(String visitedFrmSubKBehaviour) {
        this.visitedFrmSubKBehaviour = visitedFrmSubKBehaviour;
    }

    public String getVisitedFrmSubKBehaviourRemark() {
        return visitedFrmSubKBehaviourRemark;
    }

    public void setVisitedFrmSubKBehaviourRemark(String visitedFrmSubKBehaviourRemark) {
        this.visitedFrmSubKBehaviourRemark = visitedFrmSubKBehaviourRemark;
    }

    public String getHaveMoneyGivenToAnyone() {
        return haveMoneyGivenToAnyone;
    }

    public void setHaveMoneyGivenToAnyone(String haveMoneyGivenToAnyone) {
        this.haveMoneyGivenToAnyone = haveMoneyGivenToAnyone;
    }

    public String getHaveMoneyGivenToAnyoneRemark() {
        return haveMoneyGivenToAnyoneRemark;
    }

    public void setHaveMoneyGivenToAnyoneRemark(String haveMoneyGivenToAnyoneRemark) {
        this.haveMoneyGivenToAnyoneRemark = haveMoneyGivenToAnyoneRemark;
    }

    public String getMoneyGivenToName() {
        return moneyGivenToName;
    }

    public void setMoneyGivenToName(String moneyGivenToName) {
        this.moneyGivenToName = moneyGivenToName;
    }

    public String getMoneyGivenToNameRemark() {
        return moneyGivenToNameRemark;
    }

    public void setMoneyGivenToNameRemark(String moneyGivenToNameRemark) {
        this.moneyGivenToNameRemark = moneyGivenToNameRemark;
    }

    public String getMoneyGivenAmount() {
        return moneyGivenAmount;
    }

    public void setMoneyGivenAmount(String moneyGivenAmount) {
        this.moneyGivenAmount = moneyGivenAmount;
    }

    public String getMoneyGivenAmountRemark() {
        return moneyGivenAmountRemark;
    }

    public void setMoneyGivenAmountRemark(String moneyGivenAmountRemark) {
        this.moneyGivenAmountRemark = moneyGivenAmountRemark;
    }

    public String getMoneyGivenReason() {
        return moneyGivenReason;
    }

    public void setMoneyGivenReason(String moneyGivenReason) {
        this.moneyGivenReason = moneyGivenReason;
    }

    public String getMoneyGivenReasonRemark() {
        return moneyGivenReasonRemark;
    }

    public void setMoneyGivenReasonRemark(String moneyGivenReasonRemark) {
        this.moneyGivenReasonRemark = moneyGivenReasonRemark;
    }
    
    
}
