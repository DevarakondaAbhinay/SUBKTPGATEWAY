package com.subk.sperry;

public class API_Response {
	public String status;
	public String reason;
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	@Override
	public String toString() {
		return "API_Response [status=" + status + ", reason=" + reason + "]";
	}
}
