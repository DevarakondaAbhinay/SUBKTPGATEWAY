/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.sollet.forms;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

/**
 *
 * @author 1033
 */
public class SolletDTO_Mapping_Form extends org.apache.struts.action.ActionForm {

    private String bcoMob;
    private String bcoPin;
    private String rechargeNumbr;
    private String rechargeAmt;
    private String rechargeOperator;
    private String bcoFloat;
    
    public String getBcoMob() {
        return bcoMob;
    }
    
    public void setBcoMob(String bcoMob) {
        this.bcoMob = bcoMob;
    }
    
    public String getBcoPin() {
        return bcoPin;
    }
    
    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }
    
    public String getRechargeNumbr() {
        return rechargeNumbr;
    }

    public void setRechargeNumbr(String rechargeNumbr) {
        this.rechargeNumbr = rechargeNumbr;
    }

    public String getRechargeAmt() {
        return rechargeAmt;
    }

    public void setRechargeAmt(String rechargeAmt) {
        this.rechargeAmt = rechargeAmt;
    }

    public String getRechargeOperator() {
        return rechargeOperator;
    }

    public void setRechargeOperator(String rechargeOperator) {
        this.rechargeOperator = rechargeOperator;
    }

    public String getBcoFloat() {
        return bcoFloat;
    }

    public void setBcoFloat(String bcoFloat) {
        this.bcoFloat = bcoFloat;
    }
    
    
    
    
    public void resetAllFormData() {
        setBcoMob("");
        setBcoPin("");
        setBcoFloat("");
        setRechargeAmt("");
        setRechargeNumbr("");
        setRechargeOperator("");
    }
}
