/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.OxigenWalletIntegrationForm;

/**
 *
 * @author Ramakrishna
 */
public class OxigenWalletIntegrationRequestResponse {

    public String getOxiVerifyWalletRequest(OxigenWalletIntegrationForm form) {
        String xml = "mobilenumber=" + form.getCustomerMobileNo();
        return xml;
    }
    
      public String getOxiVerificationCodeRequest(OxigenWalletIntegrationForm form) {
        String xml = "mobilenumber=" + form.getCustomerMobileNo();
        return xml;
    }

    public String getOxiCreateWalletRequest(OxigenWalletIntegrationForm form) {
        String xml = "";
        xml += "mobilenumber=" + form.getCustomerMobileNo() + "&";
        xml += "dob=" + form.getDob() + "&";
        xml += "name=" + form.getCustomerName() + "&";
        xml += "VerificationCode=" + form.getOtp() + "&";
        xml += "emailid=" + form.getEmail() + "&";
        xml += "lastname=" + form.getCustomerLName() + "&";
        xml += "pincode=" + form.getPincode() + "&";
        xml += "gender=" + form.getGender();
        return xml;
    }

    public String getOxiBalanceEnqRequest(OxigenWalletIntegrationForm form) {
        String xml = "mobilenumber=" + form.getCustomerMobileNo();
        return xml;
    }

    public String getOxiSendOTPRequest(OxigenWalletIntegrationForm form) {
        String xml = "";
        xml += "mobilenumber=" + form.getCustomerMobileNo() + "&";
        xml += "otptype=15";
        return xml;
    }

    public String getOxiLoadRequest(OxigenWalletIntegrationForm form) {
        String xml = "";
        xml += "mobilenumber=" + form.getCustomerMobileNo() + "&";
        xml += "amount=" + form.getAmount() + "00&";
        xml += "transid=" + form.getTransId() + "&";
        xml += "keyword=" + form.getKeyword() + "&";
        xml += "roid=" + form.getRoId() + "&";
        xml += "mpin=" + form.getmPin() + "&";
        xml += "source=NB";

        return xml;
    }

    public String getOxiWalletToBankRequest(OxigenWalletIntegrationForm form) {
        String xml = "";
        xml += "mobilenumber=" + form.getCustomerMobileNo() + "&";
        xml += "amount=" + form.getAmount() + "00&";
        xml += "transid=" + form.getTransId() + "&";
        xml += "otp=" + form.getOtp() + "&";
        xml += "accountnumber=" + form.getAccountNo() + "&";
        xml += "beneficiaryname=" + form.getBenificiaryName() + "&";
        xml += "keyword=" + form.getKeyword() + "&";
        xml += "ifsccode=" + form.getIfscCode() + "&";
        return xml;
    }

    public String getOxiAccountVerificationRequest(OxigenWalletIntegrationForm form) {
        String xml = "";
        xml += "mobilenumber=" + form.getCustomerMobileNo() + "&";
        xml += "accountnumber=" + form.getAccountNo() + "&";
        xml += "ifsccode=" + form.getIfscCode() + "&";
        xml += "beneficiaryname=" + form.getBenificiaryName() + "&";
        xml += "otp=" + form.getOtp() + "&";
        xml += "transid=" + form.getId()+ "&";
        xml += "keyword=" + form.getKeyword() + "&";
        return xml;
    }

    public String getTPResponse(OxigenWalletIntegrationForm form) {
        String xml = "";
        xml += "<SUBK_GATEWAY>";
        xml += "<BCOMOBILE>" + form.getBcoMobile() + "</BCOMOBILE>";
        xml += "<TRANSID>" + form.getTransId() + "</TRANSID>";
        xml += "<CUSMOBILE>" + form.getCustomerMobileNo() + "</CUSMOBILE>";
        xml += "<TRANS_AMOUNT>" + form.getAmount() + "</TRANS_AMOUNT>";
        xml += "<TRANSDATETIME>" + form.getTransDatetime() + "</TRANSDATETIME>";
        xml += "<BANK>Oxigen</BANK>";
        xml += "<BALANCE>" + form.getBalance() + "</BALANCE>";
        xml += "<STATUS>" + form.getResponseCode()+ "</STATUS>";
        xml += "<REASON>" + form.getResponseMessage()+ "</REASON>";
        xml += "<REFID>" + form.getReferenceId() + "</REFID>";
        xml += "<OXITRANSID>" + form.getOxigenTransId() + "</OXITRANSID>";
        xml += "<CUSNAME>" + form.getBenificiaryAccountName() + "</CUSNAME>";
        xml += "</SUBK_GATEWAY>";
        return xml;
    }
}
