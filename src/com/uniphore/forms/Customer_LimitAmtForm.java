package com.uniphore.forms;

public class Customer_LimitAmtForm {
	
	private int id;
	private float transAmount;
	private String cusMobileNumber;
	private String transDate;
	
    private String transType;

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

        
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public float getTransAmount() {
		return transAmount;
	}
	public void setTransAmount(float transAmount) {
		this.transAmount = transAmount;
	}
	public String getCusMobileNumber() {
		return cusMobileNumber;
	}
	public void setCusMobileNumber(String cusMobileNumber) {
		this.cusMobileNumber = cusMobileNumber;
	}
	public String getTransDate() {
		return transDate;
	}
	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}
	
}
