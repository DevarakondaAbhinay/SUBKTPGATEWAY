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
public class AgentPasswordChangeHistory {
    private long id;
    private long agentId;
    private String oldAuthPin;
    private Date lastUpdatedDatetime;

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

    public String getOldAuthPin() {
        return oldAuthPin;
    }

    public void setOldAuthPin(String oldAuthPin) {
        this.oldAuthPin = oldAuthPin;
    }

    public Date getLastUpdatedDatetime() {
        return lastUpdatedDatetime;
    }

    public void setLastUpdatedDatetime(Date lastUpdatedDatetime) {
        this.lastUpdatedDatetime = lastUpdatedDatetime;
    }

    @Override
    public String toString() {
        return "AgentPasswordChangeHistory{" + "id=" + id + ", agentId=" + agentId + ", oldAuthPin=" + oldAuthPin + ", lastUpdatedDatetime=" + lastUpdatedDatetime + '}';
    }
}
