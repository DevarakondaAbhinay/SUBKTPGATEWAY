/**
 *
 */
package com.uniphore.forms;

import org.apache.struts.action.ActionForm;

/**
 * @author Jahir
 *
 */
public class CustomerFPRegForm extends ActionForm {

    private int customerID;//serviceType;
    private String cusMobileNo;
    private String status;
    private int isReg;
    private String authType;
    private String regFPFlag;
    private String channel = null;
    private String updatedDateTime;
    private String created_DateTime;
    private String hubID;

    public String getUpdatedDateTime() {
        return updatedDateTime;
    }

    public void setUpdatedDateTime(String updatedDateTime) {
        this.updatedDateTime = updatedDateTime;
    }

    public String getCreated_DateTime() {
        return created_DateTime;
    }

    public void setCreated_DateTime(String created_DateTime) {
        this.created_DateTime = created_DateTime;
    }

    public String getHubID() {
        return hubID;
    }

    public void setHubID(String hubID) {
        this.hubID = hubID;
    }
    private int bcoID;

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getRegFPFlag() {
        return regFPFlag;
    }

    public void setRegFPFlag(String regFPFlag) {
        this.regFPFlag = regFPFlag;
    }
    private String cusName;
    private String bankAssociated;
    private String returncode;
    private String bcoPin;
    private String bcoMobile;
    private String vpp_happened, fp_happened, isFPCaptured;

    public String getVpp_happened() {
        return vpp_happened;
    }

    public void setVpp_happened(String vpp_happened) {
        this.vpp_happened = vpp_happened;
    }

    public String getFp_happened() {
        return fp_happened;
    }

    public void setFp_happened(String fp_happened) {
        this.fp_happened = fp_happened;
    }

    public String getIsFPCaptured() {
        return isFPCaptured;
    }

    public void setIsFPCaptured(String isFPCaptured) {
        this.isFPCaptured = isFPCaptured;
    }
//private String dummyMobile;
    private String serviceType;
    private String cusPin;

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getCusPin() {
        return cusPin;
    }

    public void setCusPin(String cusPin) {
        this.cusPin = cusPin;
    }

    public String getDummy() {
        return this.dummy;
    }

    public void setDummy(String dummy) {
        this.dummy = dummy;
    }
    private String dummy;

    public String getBcoMobile() {
        return this.bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getBcoPin() {
        return this.bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getReturncode() {
        return this.returncode;
    }

    public void setReturncode(String returncode) {
        this.returncode = returncode;
    }

    public String getReason() {
        return this.reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
    private String reason;

    public String getCusName() {
        return this.cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getBankAssociated() {
        return this.bankAssociated;
    }

    public void setBankAssociated(String bankAssociated) {
        this.bankAssociated = bankAssociated;
    }

    public String getAuthType() {
        return this.authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public int getIsReg() {
        return this.isReg;
    }

    public void setIsReg(int isReg) {
        this.isReg = isReg;
    }

    public int getCustomerID() {
        return this.customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getCusMobileNo() {
        return this.cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
