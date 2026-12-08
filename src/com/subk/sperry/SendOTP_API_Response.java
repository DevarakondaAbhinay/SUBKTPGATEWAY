package com.subk.sperry;

public class SendOTP_API_Response extends API_Response{
	private String sessionKey;

	public String getSessionKey() {
		return sessionKey;
	}

	public void setSessionKey(String sessionKey) {
		this.sessionKey = sessionKey;
	}

	@Override
	public String toString() {
		return "SendOTP_API_Response [sessionKey=" + sessionKey + ", status=" + status + ", reason=" + reason + "]";
	}
}
