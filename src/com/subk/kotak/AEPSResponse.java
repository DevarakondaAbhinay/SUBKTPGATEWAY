/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.kotak;

/**
 *
 * @author suresh
 */
public class AEPSResponse {
    
    public String proc_code;
    public String amount;
    public String stan;
    public String transm_date_time;
    public String responsecode;
    public String customer_balance;
    public String uidai_authcode;
    public String switch_rrn;

    public String getProc_code() {
        return proc_code;
    }

    public void setProc_code(String proc_code) {
        this.proc_code = proc_code;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getTransm_date_time() {
        return transm_date_time;
    }

    public void setTransm_date_time(String transm_date_time) {
        this.transm_date_time = transm_date_time;
    }

    public String getResponsecode() {
        return responsecode;
    }

    public void setResponsecode(String responsecode) {
        this.responsecode = responsecode;
    }

    public String getCustomer_balance() {
        return customer_balance;
    }

    public void setCustomer_balance(String customer_balance) {
        this.customer_balance = customer_balance;
    }

    public String getUidai_authcode() {
        return uidai_authcode;
    }

    public void setUidai_authcode(String uidai_authcode) {
        this.uidai_authcode = uidai_authcode;
    }

    public String getSwitch_rrn() {
        return switch_rrn;
    }

    public void setSwitch_rrn(String switch_rrn) {
        this.switch_rrn = switch_rrn;
    }

    @Override
    public String toString() {
        return "AEPSResponse{" + "proc_code=" + proc_code + ", amount=" + amount + ", stan=" + stan + ", transm_date_time=" + transm_date_time + ", responsecode=" + responsecode + ", customer_balance=" + customer_balance + ", uidai_authcode=" + uidai_authcode + ", switch_rrn=" + switch_rrn + '}';
    }
}
