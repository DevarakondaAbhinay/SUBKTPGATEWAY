/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.TransactionForm2;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class FI_TransactionForm extends TransactionForm2 {

    String reason;
    boolean ebt;
    String transId;
    String transDatetime;
    String balance;
    String rrn;
    String stan;

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public boolean isEbt() {
        return ebt;
    }

    public void setEbt(boolean ebt) {
        this.ebt = ebt;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public boolean isEBT() {
        return ebt;
    }

    public void setEBT(boolean ebt) {
        this.ebt = ebt;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);

        if (hm.get("REASON") != null) {
            reason = Base64Coder.decodeString(hm.get("REASON").toString());
        }
    }
}
