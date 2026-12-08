package com.subk.sperry;

public class SendOTP_API_Request {
	
	public String projectName;
	public String projectAuthCode;
	public String mobileNo;
	public String message;
	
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
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	@Override
	public String toString() {
		return "SendOTP_API_Request [projectName=" + projectName + ", projectAuthCode=" + projectAuthCode
				+ ", mobileNo=" + mobileNo + ", message=" + message + "]";
	}
	
}
