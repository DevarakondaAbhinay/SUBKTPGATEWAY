package com.subk.json;

public class GenerateIFSCCodesRequest {

	private String bankAccountNumber;
	private String bankDefaulstIFSCCode;

	public String getBankAccountNumber() {
		return bankAccountNumber;
	}

	public void setBankAccountNumber(String bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
	}

	public String getBankDefaulstIFSCCode() {
		return bankDefaulstIFSCCode;
	}

	public void setBankDefaulstIFSCCode(String bankDefaulstIFSCCode) {
		this.bankDefaulstIFSCCode = bankDefaulstIFSCCode;
	}

	@Override
	public String toString() {
		return "GenerateIFSCCodesRequest [bankAccountNumber=" + bankAccountNumber + ", bankDefaulstIFSCCode="
				+ bankDefaulstIFSCCode + "]";
	}

}
