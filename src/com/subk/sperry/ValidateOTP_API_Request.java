package com.subk.sperry;

public class ValidateOTP_API_Request {
	public String projectName;
	public String projectAuthCode;
	
	public String mobileNo;
	public String sessionKey;
	public String otp;

	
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

	/**
	 * @return the sessionKey
	 */
	public String getSessionKey() {
		return sessionKey;
	}

	/**
	 * @param sessionKey
	 *            the sessionKey to set
	 */
	public void setSessionKey(String sessionKey) {
		this.sessionKey = sessionKey;
	}

	/**
	 * @return the otp
	 */
	public String getOtp() {
		return otp;
	}

	/**
	 * @param otp
	 *            the otp to set
	 */
	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	@Override
	public String toString() {
		return "ValidateOTP_API_Request [projectName=" + projectName + ", projectAuthCode=" + projectAuthCode
				+ ", mobileNo=" + mobileNo + ", sessionKey=" + sessionKey + ", otp=" + otp + "]";
	}
	
}
