package com.uniphore.forms;

import java.util.Date;
import org.apache.struts.action.ActionForm;

/**
 *
 * @author Thaneswaran KC
 *
 */
public class BCOLoginForm extends ActionForm {

    private String serviceType;
    private String bcoMobile;
    private String bcoPin;
    private String bcoDistrict;
    private int bcoID;
    private String bcoLocation;
    private String bcoName;
    private String bcoState;
    private String bcoMandal;
    private String bcoReason;
    private String bcoBank;
    private String bcoStatus;
    private String transService;
    private float currentFloat;
    private String fsAuthRequired;
    private String bcoLocationID = null;
    private int bcoBp_id;
    // added by Ramana for Bc Name on the print receipt
    private String bcName;
    private String villageID;
    private String lastCustID;
    private String branchID;
    private String branchID_sno;
    private String pincode;
    private String hubID;
    private String empID;
    private String hubID_Sno;
    private String fpAuthication;
    private String terminalId;
    private String deviceId;
    private String pdsShopNo;
    private String encryptedKey;
    private String rsaPublicKey;
    private String rsaPrivateKey;
    private String sysMacID;
    private String agentLastLogin;
    private boolean isFirstTimeLogin;
    private boolean isAggrementAccepted;
    private boolean isFPCaptured;
    private long authPinExpiryNearByDays;
    private String aadhaarNo;
    private String floatStatus;
    private long imeiNumber;
    private String androidId;
    private boolean validateIMEIandAndroidId;
    private String passwordSessionKey;
    private boolean isOneTimeFeePaid;
    private boolean isVaccinationCompleted;
    private Date vaccinationDatetime;
    private String vaccinationStatus;
    private String subkStatus;

    public String getSubkStatus() {
        return subkStatus;
    }

    public void setSubkStatus(String subkStatus) {
        this.subkStatus = subkStatus;
    }

    
    public String getSysMacID() {
        return sysMacID;
    }

    public void setSysMacID(String sysMacID) {
        this.sysMacID = sysMacID;
    }

    public String getAgentLastLogin() {
        return agentLastLogin;
    }

    public void setAgentLastLogin(String agentLastLogin) {
        this.agentLastLogin = agentLastLogin;
    }

    public boolean isIsFirstTimeLogin() {
        return isFirstTimeLogin;
    }

    public void setIsFirstTimeLogin(boolean isFirstTimeLogin) {
        this.isFirstTimeLogin = isFirstTimeLogin;
    }

    public boolean isIsAggrementAccepted() {
        return isAggrementAccepted;
    }

    public void setIsAggrementAccepted(boolean isAggrementAccepted) {
        this.isAggrementAccepted = isAggrementAccepted;
    }

    public boolean isIsFPCaptured() {
        return isFPCaptured;
    }

    public void setIsFPCaptured(boolean isFPCaptured) {
        this.isFPCaptured = isFPCaptured;
    }

    public long getAuthPinExpiryNearByDays() {
        return authPinExpiryNearByDays;
    }

    public void setAuthPinExpiryNearByDays(long authPinExpiryNearByDays) {
        this.authPinExpiryNearByDays = authPinExpiryNearByDays;
    }
   
    public String getAadhaarNo() {
        return aadhaarNo;
    }

    public void setAadhaarNo(String aadhaarNo) {
        this.aadhaarNo = aadhaarNo;
    }
    
    
    public String getRsaPublicKey() {
        return rsaPublicKey;
    }

    public void setRsaPublicKey(String rsaPublicKey) {
        this.rsaPublicKey = rsaPublicKey;
    }

    public String getRsaPrivateKey() {
        return rsaPrivateKey;
    }

    public void setRsaPrivateKey(String rsaPrivateKey) {
        this.rsaPrivateKey = rsaPrivateKey;
    }

    
    public String getEncryptedKey() {
        return encryptedKey;
    }

    public void setEncryptedKey(String encryptedKey) {
        this.encryptedKey = encryptedKey;
    }

    
    public String getPdsShopNo() {
        return pdsShopNo;
    }

    public void setPdsShopNo(String pdsShopNo) {
        this.pdsShopNo = pdsShopNo;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getBcoMandal() {
        return bcoMandal;
    }

    public void setBcoMandal(String bcoMandal) {
        this.bcoMandal = bcoMandal;
    }

    public String getFpAuthication() {
        return fpAuthication;
    }

    public void setFpAuthication(String fpAuthication) {
        this.fpAuthication = fpAuthication;
    }

    public String getHubID_Sno() {
        return hubID_Sno;
    }

    public void setHubID_Sno(String hubID_Sno) {
        this.hubID_Sno = hubID_Sno;
    }

    public String getHubID() {
        return hubID;
    }

    public void setHubID(String hubID) {
        this.hubID = hubID;
    }

    public String getEmpID() {
        return empID;
    }

    public void setEmpID(String empID) {
        this.empID = empID;
    }

    public String getBranchID_sno() {
        return branchID_sno;
    }

    public void setBranchID_sno(String branchID_sno) {
        this.branchID_sno = branchID_sno;
    }

    public String getBranchID() {
        return branchID;
    }

    public void setBranchID(String branchID) {
        this.branchID = branchID;
    }

    public String getVillageID() {
        return villageID;
    }

    public void setVillageID(String villageID) {
        this.villageID = villageID;
    }

    public String getLastCustID() {
        return lastCustID;
    }

    public void setLastCustID(String lastCustID) {
        this.lastCustID = lastCustID;
    }

    public String getBcName() {
        return bcName;
    }

    public void setBcName(String bcName) {
        this.bcName = bcName;
    }

    // end of bc name
    public int getBcoBp_id() {
        return bcoBp_id;
    }

    public void setBcoBp_id(int bcoBp_id) {
        this.bcoBp_id = bcoBp_id;
    }

    public String getBcoLocationID() {
        return bcoLocationID;
    }

    public void setBcoLocationID(String bcoLocationID) {
        this.bcoLocationID = bcoLocationID;
    }

    public float getCurrentFloat() {
        return currentFloat;
    }

    public void setCurrentFloat(float currentFloat) {
        this.currentFloat = currentFloat;
    }

    public String getCommMonthBCO() {
        return commMonthBCO;
    }

    public void setCommMonthBCO(String commMonthBCO) {
        this.commMonthBCO = commMonthBCO;
    }
    private String commMonthBCO;

    public String getTransService() {
        return transService;
    }

    public void setTransService(String transService) {
        this.transService = transService;
    }
    private String bcoDesp;

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
        this.bcoPin = bcoPin;
    }

    public String getBcoDistrict() {
        return bcoDistrict;
    }

    public void setBcoDistrict(String bcoDistrict) {
        this.bcoDistrict = bcoDistrict;
    }

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getBcoName() {
        return bcoName;
    }

    public void setBcoName(String bcoName) {
        this.bcoName = bcoName;
    }

    public String getBcoState() {
        return bcoState;
    }

    public void setBcoState(String bcoState) {
        this.bcoState = bcoState;
    }

    public String getBcoLocation() {
        return bcoLocation;
    }

    public void setBcoLocation(String bcoLocation) {
        this.bcoLocation = bcoLocation;
    }

    public String getBcoBank() {
        return bcoBank;
    }

    public void setBcoBank(String bcoBank) {
        this.bcoBank = bcoBank;
    }

    public void setBcoReason(String bcoReason) {
        this.bcoReason = bcoReason;
    }

    public String getBcoReason() {
        return bcoReason;
    }

    public void setBcoStatus(String bcoStatus) {
        this.bcoStatus = bcoStatus;
    }

    public String getBcoStatus() {
        return bcoStatus;
    }

    public void setBcoDesp(String bcoDesp) {
        this.bcoDesp = bcoDesp;
    }

    public String getBcoDesp() {
        return bcoDesp;
    }

    public String getFsAuthRequired() {
        return fsAuthRequired;
    }

    public void setFsAuthRequired(String fsAuthRequired) {
        this.fsAuthRequired = fsAuthRequired;
    }

    public String getFloatStatus() {
        return floatStatus;
    }

    public void setFloatStatus(String floatStatus) {
        this.floatStatus = floatStatus;
    }
    
    public long getImeiNumber() {
        return imeiNumber;
    }

    public void setImeiNumber(long imeiNumber) {
        this.imeiNumber = imeiNumber;
    }

    public String getAndroidId() {
        return androidId;
    }

    public void setAndroidId(String androidId) {
        this.androidId = androidId;
    }

    public boolean isValidateIMEIandAndroidId() {
        return validateIMEIandAndroidId;
    }

    public void setValidateIMEIandAndroidId(boolean validateIMEIandAndroidId) {
        this.validateIMEIandAndroidId = validateIMEIandAndroidId;
    }

    public String getPasswordSessionKey() {
        return passwordSessionKey;
    }

    public void setPasswordSessionKey(String passwordSessionKey) {
        this.passwordSessionKey = passwordSessionKey;
    }

    public boolean isIsOneTimeFeePaid() {
        return isOneTimeFeePaid;
    }

    public void setIsOneTimeFeePaid(boolean isOneTimeFeePaid) {
        this.isOneTimeFeePaid = isOneTimeFeePaid;
    }

    public boolean isIsVaccinationCompleted() {
        return isVaccinationCompleted;
    }

    public void setIsVaccinationCompleted(boolean isVaccinationCompleted) {
        this.isVaccinationCompleted = isVaccinationCompleted;
    }

    public Date getVaccinationDatetime() {
        return vaccinationDatetime;
    }

    public void setVaccinationDatetime(Date vaccinationDatetime) {
        this.vaccinationDatetime = vaccinationDatetime;
    }

    public String getVaccinationStatus() {
        return vaccinationStatus;
    }

    public void setVaccinationStatus(String vaccinationStatus) {
        this.vaccinationStatus = vaccinationStatus;
    }
    
}
