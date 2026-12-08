/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import org.apache.struts.action.ActionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class FieldStaffFloatForm extends ActionForm{
    
    
	private long fsID,lastTransID;
	private float currentFloatAmount;
	private float allowedFloat,lastFloatAmount;
	private float depositAmount;
	private String updatedDateTime,userID;
        private String  perDay,maxtxion;

    public long getFsID() {
        return fsID;
    }

    public void setFsID(long fsID) {
        this.fsID = fsID;
    }

        
        
        
        
    public String getMaxtxion() {
        return maxtxion;
    }

    public void setMaxtxion(String maxtxion) {
        this.maxtxion = maxtxion;
    }

    public String getPerDay() {
        return perDay;
    }

    public void setPerDay(String perDay) {
        this.perDay = perDay;
    }

   

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }
 
	
	
	
	public long getLastTransID() {
		return lastTransID;
	}
	public void setLastTransID(long lastTransID) {
		this.lastTransID = lastTransID;
	}
	public String getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(String updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	public float getLastFloatAmount() {
		return lastFloatAmount;
	}
	public void setLastFloatAmount(float lastFloatAmount) {
		this.lastFloatAmount = lastFloatAmount;
	}

	public float getCurrentFloatAmount() {
		return currentFloatAmount;
	}
	public void setCurrentFloatAmount(float currentFloatAmount) {
		this.currentFloatAmount = currentFloatAmount;
	}
	public float getAllowedFloat() {
		return allowedFloat;
	}
	public void setAllowedFloat(float allowedFloat) {
		this.allowedFloat = allowedFloat;
	}
	public float getDepositAmount() {
		return depositAmount;
	}
	public void setDepositAmount(float depositAmount) {
		this.depositAmount = depositAmount;
	}
    
    
}
