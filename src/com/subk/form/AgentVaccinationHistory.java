/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.Date;

/**
 *
 * @author suresh
 */
public class AgentVaccinationHistory {
    private long id;
    private long agentId;
    private String vaccinationStatus;
    private Date vaccinationDatetime;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getAgentId() {
        return agentId;
    }

    public void setAgentId(long agentId) {
        this.agentId = agentId;
    }

    public String getVaccinationStatus() {
        return vaccinationStatus;
    }

    public void setVaccinationStatus(String vaccinationStatus) {
        this.vaccinationStatus = vaccinationStatus;
    }

    public Date getVaccinationDatetime() {
        return vaccinationDatetime;
    }

    public void setVaccinationDatetime(Date vaccinationDatetime) {
        this.vaccinationDatetime = vaccinationDatetime;
    }

    @Override
    public String toString() {
        return "AgentVaccinationHistory{" + "id=" + id + ", agentId=" + agentId + ", vaccinationStatus=" + vaccinationStatus + ", vaccinationDatetime=" + vaccinationDatetime + '}';
    }
  
}
