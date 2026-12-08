/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.forms;

/**
 *
 * @author Ramana
 */
public class SubkSwitchBean {
     /*<SUBK_GATEWAY>
            <TRANSTYPE>001/002/003/004</TRANSTYPE>
 *          <TRANSAMT></TRANSAMT>
 *          <CUSTBANKCODE>UNION/SBI/GGB/SYND/PNB/CANARA/ETC</CUSTBANKCODE>
            <BCOMOBILE></BCOMOBILE>
 *          <BCOBANKCODE></BCOBANKCODE>
            <CUSTACCNO></CUSTACCNO> // last 10 digits of identification no
            <SUBKPOOLACCNO></SUBKPOOLACCNO>
            <BENEFICIARYACCNO></BENEFICIARYACCNO>            //This is for Funds Transfer Only
            <FP></FP> // FMR IN BASE64 FORMAT
 *          <STAN></STAN>
 *          <RRN></RRN>    
            <USERID>VW5pcGhvcmVTdWJL</USERID>// subk tp user id
            <PASSWORD>VW5pcGhvcmUxMjM=</PASSWORD> // subk tp password
            <AUTHKEY>YXF3aGprb2J4Znlx</AUTHKEY>
         </SUBK_GATEWAY>*/
 
    String transType;
    String transAmt;
     String transDatetime;
    String custBankCode;
    String bcoMobile;
    String bcoBankcode;
    String custAccNo;
    String subkMobileNo;
    String beneficiaryAccNo;
    String stan;
    String rrn;
    String fpImage;
    String userId;
    String password;
    String authKey;
    String beneficiaryBankcode;
    

    public String getTransDatetime() {
        return transDatetime;
    }

    public void setTransDatetime(String transDatetime) {
        this.transDatetime = transDatetime;
    }

    public String getBeneficiaryBankcode() {
        return beneficiaryBankcode;
    }

    public void setBeneficiaryBankcode(String beneficiaryBankcode) {
        this.beneficiaryBankcode = beneficiaryBankcode;
    }

    public String getSubkMobileNo() {
        return subkMobileNo;
    }

    public void setSubkMobileNo(String subkMobileNo) {
        this.subkMobileNo = subkMobileNo;
    }

    
    
    public String getAuthKey() {
        return authKey;
    }

    public void setAuthKey(String authKey) {
        this.authKey = authKey;
    }

    public String getBcoBankcode() {
        return bcoBankcode;
    }

    public void setBcoBankcode(String bcoBankcode) {
        this.bcoBankcode = bcoBankcode;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public void setBcoMobile(String bcoMobile) {
        this.bcoMobile = bcoMobile;
    }

    public String getBeneficiaryAccNo() {
        return beneficiaryAccNo;
    }

    public void setBeneficiaryAccNo(String beneficiaryAccNo) {
        this.beneficiaryAccNo = beneficiaryAccNo;
    }

    public String getCustAccNo() {
        return custAccNo;
    }

    public void setCustAccNo(String custAccNo) {
        this.custAccNo = custAccNo;
    }

    public String getCustBankCode() {
        return custBankCode;
    }

    public void setCustBankCode(String custBankCode) {
        this.custBankCode = custBankCode;
    }

    public String getFpImage() {
        return fpImage;
    }

    public void setFpImage(String fpImage) {
        this.fpImage = fpImage;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getsubkMobileNo() {
        return subkMobileNo;
    }

    public void setsubkMobileNo(String subkMobileNo) {
        this.subkMobileNo = subkMobileNo;
    }

    public String getTransAmt() {
        return transAmt;
    }

    public void setTransAmt(String transAmt) {
        this.transAmt = transAmt;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    
}
