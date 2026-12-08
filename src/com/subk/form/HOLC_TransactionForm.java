/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import org.apache.struts.action.ActionForm;

/**
 *
 * @author suresh
 */
public class HOLC_TransactionForm extends ActionForm{
    private int empId;
    private String empName;
    private String designation;
    private int role;
    private String password;
    private String createDateTime;
    private String updateDateTime;
    private String holcStatus;
    
    private String status;
    private String reason;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCreateDateTime() {
        return createDateTime;
    }

    public void setCreateDateTime(String createDateTime) {
        this.createDateTime = createDateTime;
    }

    public String getUpdateDateTime() {
        return updateDateTime;
    }

    public void setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
    }

    public String getHolcStatus() {
        return holcStatus;
    }

    public void setHolcStatus(String holcStatus) {
        this.holcStatus = holcStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
    
    public void initializeParameters(HashMap fields) {

        if (fields.get("HOLC_ID") != null) {
            empId = Integer.parseInt(Base64Coder.decodeString(String.valueOf(fields.get("HOLC_ID"))));
        }

        if (fields.get("HOLC_PASSWORD") != null) {
            password = Base64Coder.decodeString(String.valueOf(fields.get("HOLC_PASSWORD")));
        }

        if (fields.get("DESIGNATION") != null) {
            designation = Base64Coder.decodeString(String.valueOf(fields.get("DESIGNATION")));
        }

    }
}
