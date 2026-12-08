/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

/**
 *
 * @author suresh
 */
public class APIResponse {
    
    private int httpstatuscode;
	private String httpsReason;
	private String responseBody;

	public int getHttpstatuscode() {
		return httpstatuscode;
	}

	public void setHttpstatuscode(int httpstatuscode) {
		this.httpstatuscode = httpstatuscode;
	}

	public String getHttpsReason() {
		return httpsReason;
	}

	public void setHttpsReason(String httpsReason) {
		this.httpsReason = httpsReason;
	}

	public String getResponseBody() {
		return responseBody;
	}

	public void setResponseBody(String responseBody) {
		this.responseBody = responseBody;
	}

	@Override
	public String toString() {
		return "APIResponse [httpstatuscode=" + httpstatuscode + ", httpsReason=" + httpsReason + ", responseBody="
				+ responseBody + "]";
	}
        
}
