package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class Master_TxionLimitForm extends ActionForm {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer id,perDay,perWeek,permonth,noOfTxionDay,mintxion,maxtxion;
	private String serviceProvider;

              
        private String transTypes;

    public String getTransTypes() {
        return transTypes;
    }

    public void setTransTypes(String transTypes) {
        this.transTypes = transTypes;
    }
        
        
    
        
	public String getServiceProvider() {
		return serviceProvider;
	}

	public void setServiceProvider(String serviceProvider) {
		this.serviceProvider = serviceProvider;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getPerDay() {
		return perDay;
	}

	public void setPerDay(Integer perDay) {
		this.perDay = perDay;
	}

	public Integer getPerWeek() {
		return perWeek;
	}

	public void setPerWeek(Integer perWeek) {
		this.perWeek = perWeek;
	}

	public Integer getPermonth() {
		return permonth;
	}

	public void setPermonth(Integer permonth) {
		this.permonth = permonth;
	}

	public Integer getNoOfTxionDay() {
		return noOfTxionDay;
	}

	public void setNoOfTxionDay(Integer noOfTxionDay) {
		this.noOfTxionDay = noOfTxionDay;
	}

	public Integer getMintxion() {
		return mintxion;
	}

	public void setMintxion(Integer mintxion) {
		this.mintxion = mintxion;
	}

	public Integer getMaxtxion() {
		return maxtxion;
	}

	public void setMaxtxion(Integer maxtxion) {
		this.maxtxion = maxtxion;
	}
	
	


}
