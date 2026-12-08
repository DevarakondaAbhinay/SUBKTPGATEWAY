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
public class AgentLoanCollectionDatafetch implements Serializable{
    
    private long id;
    private String bank;
    private String fetchAccnoOrCustid;
    private String datetime;
    private String fetchResponse;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getFetchAccnoOrCustid() {
        return fetchAccnoOrCustid;
    }

    public void setFetchAccnoOrCustid(String fetchAccnoOrCustid) {
        this.fetchAccnoOrCustid = fetchAccnoOrCustid;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public String getFetchResponse() {
        return fetchResponse;
    }

    public void setFetchResponse(String fetchResponse) {
        this.fetchResponse = fetchResponse;
    }

    @Override
    public String toString() {
        return "AgentLoanCollectionDatafetch{" + "id=" + id + ", bank=" + bank + ", fetchAccnoOrCustid=" + fetchAccnoOrCustid + ", datetime=" + datetime + ", fetchResponse=" + fetchResponse + '}';
    }
    
    
}
