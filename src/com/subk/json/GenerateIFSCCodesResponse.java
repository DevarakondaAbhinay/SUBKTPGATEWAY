package com.subk.json;

public class GenerateIFSCCodesResponse {

    private String status;
    private String reason;
    private String bankAccountNumber;
    private String bankIFSCCode;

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

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public void setBankAccountNumber(String bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }

    public String getBankIFSCCode() {
        return bankIFSCCode;
    }

    public void setBankIFSCCode(String bankIFSCCode) {
        this.bankIFSCCode = bankIFSCCode;
    }

    @Override
    public String toString() {
        return "GenerateIFSCCodesResponse{" + "status=" + status + ", reason=" + reason + ", bankAccountNumber=" + bankAccountNumber + ", bankIFSCCode=" + bankIFSCCode + '}';
    }

}
