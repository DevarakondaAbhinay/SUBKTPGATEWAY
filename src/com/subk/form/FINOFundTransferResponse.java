/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

/**
 *
 * @author Karthik
 */
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FINOFundTransferResponse {

    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("reason")
    @Expose
    private String reason;
    @SerializedName("bcoMobileNo")
    @Expose
    private String bcoMobileNo;
    @SerializedName("finoDMTResponse")
    @Expose
    private FINODMTResponse finoDMTResponse;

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

    public String getBcoMobileNo() {
        return bcoMobileNo;
    }

    public void setBcoMobileNo(String bcoMobileNo) {
        this.bcoMobileNo = bcoMobileNo;
    }

    public FINODMTResponse getFinoDMTResponse() {
        return finoDMTResponse;
    }

    public void setFINODMTResponse(FINODMTResponse finoDMTResponse) {
        this.finoDMTResponse = finoDMTResponse;
    }

    @Override
    public String toString() {
        return "FINOFundTransferResponse{" + "status=" + status + ", reason=" + reason + ", bcoMobileNo=" + bcoMobileNo + ", finoDMTResponse=" + finoDMTResponse + '}';
    }

}
