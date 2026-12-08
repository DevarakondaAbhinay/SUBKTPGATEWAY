/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.forms.TransactionForm2;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public class AEPS_TransactionForm extends TransactionForm2 {

    private String srcAadhaarNo;
    private String dstAadhaarNo;
    private String srcIINNo;
    private String dstIINNo;
    private String sessionKey;
    private String publicKeyExpDate;
    private String biometricType;
    private String dstAccNo;
    private String balance;
    private String status;
    private String reason;
    private String transId;
    private String transDatetime;
    private String rrn;
    private String stan;
    private String dstCusName;
    private String hmac;
    private String agentId;
    private String terminalId;
    private String terminalLoc;
    private String authCode;
    private String bcoPincode;
    private String posMode;
    private String track2;
    private String mti;
    private String processingCode;
    private String rrnReversal;
    private String shopNo;
    private String deviceId;

    private String dpId;
    private String rdServiceId;
    private String rdServiceVersion;
    private String dc;
    private String mi;
    private String mc;
    private String srno;
    private String nmpoints;
    private String qscore;
    private String networkcarrier;
    private String networkstrength;
    private String osversion;
    private String osversiontype;
    private String appversion;
    private String RdChecking;
    private String loanAccountNo;
    private String cashbackAmount;
    private String bankIIN;
    private String mappingStatus;
    private String bankName;

    //Fino
    private String pidData;
    private String deviceNo;
    private String ipAddress;
    private String imeiMac;
    private String latitude;
    private String longitude;
    private String custMobile_NO;
    private String custBankName;

    public String getCustBankName() {
        return custBankName;
    }

    public void setCustBankName(String custBankName) {
        this.custBankName = custBankName;
    }


    public String getCustMobile_NO() {
        return custMobile_NO;
    }

    public void setCustMobile_NO(String custMobileNO) {
        this.custMobile_NO = custMobileNO;
    }
    
    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }
    
    public String getPidData() {
        return pidData;
    }

    public void setPidData(String pidData) {
        this.pidData = pidData;
    }

    public String getDeviceNo() {
        return deviceNo;
    }

    public void setDeviceNo(String deviceNo) {
        this.deviceNo = deviceNo;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getImeiMac() {
        return imeiMac;
    }

    public void setImeiMac(String imeiMac) {
        this.imeiMac = imeiMac;
    }

    
    private String switchRRN;

    public String getDpId() {
        return dpId;
    }

    public void setDpId(String dpId) {
        this.dpId = dpId;
    }

    public String getRdServiceId() {
        return rdServiceId;
    }

    public void setRdServiceId(String rdServiceId) {
        this.rdServiceId = rdServiceId;
    }

    public String getRdServiceVersion() {
        return rdServiceVersion;
    }

    public void setRdServiceVersion(String rdServiceVersion) {
        this.rdServiceVersion = rdServiceVersion;
    }

    public String getDc() {
        return dc;
    }

    public void setDc(String dc) {
        this.dc = dc;
    }

    public String getMi() {
        return mi;
    }

    public void setMi(String mi) {
        this.mi = mi;
    }

    public String getMc() {
        return mc;
    }

    public void setMc(String mc) {
        this.mc = mc;
    }

    public String getSrno() {
        return srno;
    }

    public void setSrno(String srno) {
        this.srno = srno;
    }

    public String getNmpoints() {
        return nmpoints;
    }

    public void setNmpoints(String nmpoints) {
        this.nmpoints = nmpoints;
    }

    public String getQscore() {
        return qscore;
    }

    public void setQscore(String qscore) {
        this.qscore = qscore;
    }

    public String getNetworkcarrier() {
        return networkcarrier;
    }

    public void setNetworkcarrier(String networkcarrier) {
        this.networkcarrier = networkcarrier;
    }

    public String getNetworkstrength() {
        return networkstrength;
    }

    public void setNetworkstrength(String networkstrength) {
        this.networkstrength = networkstrength;
    }

    public String getOsversion() {
        return osversion;
    }

    public void setOsversion(String osversion) {
        this.osversion = osversion;
    }

    public String getOsversiontype() {
        return osversiontype;
    }

    public void setOsversiontype(String osversiontype) {
        this.osversiontype = osversiontype;
    }

    public String getAppversion() {
        return appversion;
    }

    public void setAppversion(String appversion) {
        this.appversion = appversion;
    }

    public String getRdChecking() {
        return RdChecking;
    }

    public void setRdChecking(String RdChecking) {
        this.RdChecking = RdChecking;
    }

    public String getLoanAccountNo() {
        return loanAccountNo;
    }

    public void setLoanAccountNo(String loanAccountNo) {
        this.loanAccountNo = loanAccountNo;
    }
    public String getCashbackAmount() {
        return cashbackAmount;
    }

    public void setCashbackAmount(String cashbackAmount) {
        this.cashbackAmount = cashbackAmount;
    }
    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getShopNo() {
        return shopNo;
    }

    public void setShopNo(String shopNo) {
        this.shopNo = shopNo;
    }

    public String getMti() {
        return mti;
    }

    public void setMti(String mti) {
        this.mti = mti;
    }

    public String getProcessingCode() {
        return processingCode;
    }

    public void setProcessingCode(String processingCode) {
        this.processingCode = processingCode;
    }

    public String getRrnReversal() {
        return rrnReversal;
    }

    public void setRrnReversal(String rrnReversal) {
        this.rrnReversal = rrnReversal;
    }

    public String getTrack2() {
        return track2;
    }

    public void setTrack2(String track2) {
        this.track2 = track2;
    }

    public String getPosMode() {
        return posMode;
    }

    public void setPosMode(String posMode) {
        this.posMode = posMode;
    }

    public String getBcoPincode() {
        return bcoPincode;
    }

    public void setBcoPincode(String bcoPincode) {
        this.bcoPincode = bcoPincode;
    }

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getTerminalLoc() {
        return terminalLoc;
    }

    public void setTerminalLoc(String terminalLoc) {
        this.terminalLoc = terminalLoc;
    }
    private int allowedMntsDiff;

    public int getAllowedMntsDiff() {
        return allowedMntsDiff;
    }

    public void setAllowedMntsDiff(int allowedMntsDiff) {
        this.allowedMntsDiff = allowedMntsDiff;
    }

    public String getDstCusName() {
        return dstCusName;
    }

    public void setDstCusName(String dstCusName) {
        this.dstCusName = dstCusName;
    }

    public String getSrcIINNo() {
        return srcIINNo;
    }

    public void setSrcIINNo(String srcIINNo) {
        this.srcIINNo = srcIINNo;
    }

    public String getDstIINNo() {
        return dstIINNo;
    }

    public void setDstIINNo(String dstIINNo) {
        this.dstIINNo = dstIINNo;
    }

    public String getSrcAadhaarNo() {
        return srcAadhaarNo;
    }

    public void setSrcAadhaarNo(String srcAadhaarNo) {
        this.srcAadhaarNo = srcAadhaarNo;
    }

    public String getDstAadhaarNo() {
        return dstAadhaarNo;
    }

    public void setDstAadhaarNo(String dstAadhaarNo) {
        this.dstAadhaarNo = dstAadhaarNo;
    }

    public String getHmac() {
        return hmac;
    }

    public void setHmac(String hmac) {
        this.hmac = hmac;
    }

    public String getRrn() {
        return rrn;
    }

    public void setRrn(String rrn) {
        this.rrn = rrn;
    }

    public String getStan() {
        return stan;
    }

    public void setStan(String stan) {
        this.stan = stan;
    }

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public String getPublicKeyExpDate() {
        return publicKeyExpDate;
    }

    public void setPublicKeyExpDate(String publicKeyExpDate) {
        this.publicKeyExpDate = publicKeyExpDate;
    }

    public String getBiometricType() {
        return biometricType;
    }

    public void setBiometricType(String biometricType) {
        this.biometricType = biometricType;
    }
    
    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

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

    public String getDstAccNo() {
        return dstAccNo;
    }

    public void setDstAccNo(String dstAccNo) {
        this.dstAccNo = dstAccNo;
    }

    public String getBankIIN() {
        return bankIIN;
    }

    public void setBankIIN(String bankIIN) {
        this.bankIIN = bankIIN;
    }

    public String getMappingStatus() {
        return mappingStatus;
    }

    public void setMappingStatus(String mappingStatus) {
        this.mappingStatus = mappingStatus;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
   
    public String getSwitchRRN() {
        return switchRRN;
    }

    public void setSwitchRRN(String switchRRN) {
        this.switchRRN = switchRRN;
    }
    
    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);
        try {

            if (hm.get("SOURCE_AADHAAR_NO") != null) {
                srcAadhaarNo = Base64Coder.decodeString(hm.get("SOURCE_AADHAAR_NO").toString());
            }

            if (hm.get("DEST_AADHAAR_NO") != null) {
                dstAadhaarNo = Base64Coder.decodeString(hm.get("DEST_AADHAAR_NO").toString());
            }

            if (hm.get("SOURCE_IIN_NO") != null) {
                srcIINNo = Base64Coder.decodeString(hm.get("SOURCE_IIN_NO").toString());
            }

            if (hm.get("DEST_IIN_NO") != null) {
                dstIINNo = Base64Coder.decodeString(hm.get("DEST_IIN_NO").toString());
            }

            if (hm.get("SKEY") != null) {
                sessionKey = (hm.get("SKEY").toString());
            }
            if (hm.get("EXPDATE") != null) {
                publicKeyExpDate = Base64Coder.decodeString(hm.get("EXPDATE").toString());
            }
            
            if (hm.get("BIOMETRIC_TYPE") != null) {
                biometricType = Base64Coder.decodeString(hm.get("BIOMETRIC_TYPE").toString());
            }

            if (hm.get("HMAC") != null) {
                hmac = (hm.get("HMAC").toString());
            }

            if (hm.get("TRANSDATETIME") != null) {
                transDatetime = Base64Coder.decodeString(hm.get("TRANSDATETIME").toString());
            }

            if (hm.get("CUSTACCNO") != null) {
                setAccount_No(Base64Coder.decodeString(hm.get("CUSTACCNO").toString()));
            }

            if (hm.get("POS_MODE") != null) {
                posMode = (Base64Coder.decodeString(hm.get("POS_MODE").toString()));
            }

            if (hm.get("TRACK2") != null) {
                track2 = (Base64Coder.decodeString(hm.get("TRACK2").toString()));
            }

            if (hm.get("MTI") != null) {
                mti = Base64Coder.decodeString(hm.get("MTI").toString());
            }
            if (hm.get("PROCESSINGCODE") != null) {
                processingCode = Base64Coder.decodeString(hm.get("PROCESSINGCODE").toString());
            }
            if (hm.get("RRNR") != null) {
                rrnReversal = Base64Coder.decodeString(hm.get("RRNR").toString());
            }

            if (hm.get("RRN") != null) {
                setRrn((Base64Coder.decodeString(hm.get("RRN").toString())));
            }

            if (hm.get("STAN") != null) {
                setStan((Base64Coder.decodeString(hm.get("STAN").toString())));
            }

            if (hm.get("TERMINALID") != null) {
                setTerminalId((Base64Coder.decodeString(hm.get("TERMINALID").toString())));
            }

            if (hm.get("TERMINALLOC") != null) {
                setTerminalLoc((Base64Coder.decodeString(hm.get("TERMINALLOC").toString())));
            }

            if (hm.get("DEVICEID") != null) {
                setDeviceId((Base64Coder.decodeString(hm.get("DEVICEID").toString())));
//                setBcoID((Base64Coder.decodeString(hm.get("DEVICEID").toString())));
            }

            if (hm.get("DPID") != null) {
                setDpId((Base64Coder.decodeString(hm.get("DPID").toString())));
            }

            if (hm.get("RDSID") != null) {
                setRdServiceId((Base64Coder.decodeString(hm.get("RDSID").toString())));
            }

            if (hm.get("RDSVER") != null) {
                setRdServiceVersion((Base64Coder.decodeString(hm.get("RDSVER").toString())));
            }

            if (hm.get("DC") != null) {
                setDc((Base64Coder.decodeString(hm.get("DC").toString())));
            }

            if (hm.get("MI") != null) {
                setMi((Base64Coder.decodeString(hm.get("MI").toString())));
            }

            if (hm.get("MC") != null) {
                setMc((Base64Coder.decodeString(hm.get("MC").toString())));
            }

            if (hm.get("SRNO") != null) {
                setSrno((Base64Coder.decodeString(hm.get("SRNO").toString())));
            }
            
            if (hm.get("NMPOINTS") != null) {
                setNmpoints((Base64Coder.decodeString(hm.get("NMPOINTS").toString())));
            }
            
            if (hm.get("QSCORE") != null) {
                setQscore((Base64Coder.decodeString(hm.get("QSCORE").toString())));
            }
            
            if (hm.get("NETWORKCARRIER") != null) {
                setNetworkcarrier((Base64Coder.decodeString(hm.get("NETWORKCARRIER").toString())));
            }
            
            if (hm.get("NETWORKSTRENGTH") != null) {
                setNetworkstrength((Base64Coder.decodeString(hm.get("NETWORKSTRENGTH").toString())));
            }
            
            if (hm.get("OSVERSION") != null) {
                setOsversion((Base64Coder.decodeString(hm.get("OSVERSION").toString())));
            }
            
            if (hm.get("OSVERSIONTYPE") != null) {
                setOsversiontype((Base64Coder.decodeString(hm.get("OSVERSIONTYPE").toString())));
            }
            
            if (hm.get("APPVERSION") != null) {
                setAppversion((Base64Coder.decodeString(hm.get("APPVERSION").toString())));
            }
            
            if (hm.get("LOAN_ACCOUNT_NO") != null) {
                loanAccountNo = (Base64Coder.decodeString(hm.get("LOAN_ACCOUNT_NO").toString()));
            }

            if (hm.get("PID_DATA") != null) {
                pidData = hm.get("PID_DATA").toString();
            }
            if (hm.get("IP_ADDRESS") != null) {
                ipAddress = (Base64Coder.decodeString(hm.get("IP_ADDRESS").toString()));
            }
            if (hm.get("IMEI_MAC") != null) {
                imeiMac = (Base64Coder.decodeString(hm.get("IMEI_MAC").toString()));
            }
            if (hm.get("DEVICE_NO") != null) {
                deviceNo = (Base64Coder.decodeString(hm.get("DEVICE_NO").toString()));
            }
            if (hm.get("LATITUDE") != null) {
                latitude = (Base64Coder.decodeString(hm.get("LATITUDE").toString()));
            }
            if (hm.get("LONGITUDE") != null) {
                longitude = (Base64Coder.decodeString(hm.get("LONGITUDE").toString()));
            }
            if (hm.get("CUST_MOBILE") != null) {
                custMobile_NO = (Base64Coder.decodeString(hm.get("CUST_MOBILE").toString()));
            }
            if (hm.get("CUST_BANKNAME") != null) {
                custBankName = (Base64Coder.decodeString(hm.get("CUST_BANKNAME").toString()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
