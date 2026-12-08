package com.subk.sperry;

public class ResendOTP_API_Request {
	public String projectName;
	public String projectAuthCode;
	
	public String mobileNo;
	public String sessionKey;
	
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getProjectAuthCode() {
		return projectAuthCode;
	}
	public void setProjectAuthCode(String projectAuthCode) {
		this.projectAuthCode = projectAuthCode;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getSessionKey() {
		return sessionKey;
	}
	public void setSessionKey(String sessionKey) {
		this.sessionKey = sessionKey;
	}
	@Override
	public String toString() {
		return "ResendOTP_API_Request [projectName=" + projectName + ", projectAuthCode=" + projectAuthCode
				+ ", mobileNo=" + mobileNo + ", sessionKey=" + sessionKey + "]";
	}
	
	
}
