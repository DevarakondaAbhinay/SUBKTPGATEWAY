package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class NVRBioMetric_Actionform extends ActionForm {
	private String uniqueid;
	private String biouserID;
	private String bioTransType;
	public String getBioTransType() {
		return bioTransType;
	}
	public void setBioTransType(String bioTransType) {
		this.bioTransType = bioTransType;
	}
	public String getBiouserID() {
		return biouserID;
	}
	public void setBiouserID(String biouserID) {
		this.biouserID = biouserID;
	}
	private int id;
	
	
	public String getUniqueid() {
		return this.uniqueid;
	}
	public void setUniqueid(String uniqueid) {
		this.uniqueid = uniqueid;
	}
	public int getId() {
		return this.id;
	}
	public void setId(int id) {
		this.id = id;
	}

}
