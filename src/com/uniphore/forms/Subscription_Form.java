package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

public class Subscription_Form extends ActionForm {
	/**
	 * 
	 */
	
	private String mobilemNumber;
	private int isReg;
	private int pinscrReg;
	private String optscrLang;
        private String registeredBy;
        private char reEnrollAccess;
        private String phrase;
        private String registeredDatetime;

    public String getRegisteredBy() {
        return registeredBy;
    }

    public void setRegisteredBy(String registeredBy) {
        this.registeredBy = registeredBy;
    }

    public char getReEnrollAccess() {
        return reEnrollAccess;
    }

    public void setReEnrollAccess(char reEnrollAccess) {
        this.reEnrollAccess = reEnrollAccess;
    }

    public String getPhrase() {
        return phrase;
    }

    public void setPhrase(String phrase) {
        this.phrase = phrase;
    }

    public String getRegisteredDatetime() {
        return registeredDatetime;
    }

    public void setRegisteredDatetime(String registeredDatetime) {
        this.registeredDatetime = registeredDatetime;
    }
        
        
        
        
        
	
	public String getMobilemNumber() {
		return mobilemNumber;
	}
	public void setMobilemNumber(String mobilemNumber) {
		this.mobilemNumber = mobilemNumber;
	}
	public int getIsReg() {
		return isReg;
	}
	public void setIsReg(int isReg) {
		this.isReg = isReg;
	}
	public int getPinscrReg() {
		return pinscrReg;
	}
	public void setPinscrReg(int pinscrReg) {
		this.pinscrReg = pinscrReg;
	}
	public String getOptscrLang() {
		return optscrLang;
	}
	public void setOptscrLang(String optscrLang) {
		this.optscrLang = optscrLang;
	}
	
}
