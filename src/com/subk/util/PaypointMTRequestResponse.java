/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.PaypointMTBenificiaryForm;

/**
 *
 * @author Ramakrishna
 */
public class PaypointMTRequestResponse {

    public String getCustomerStatusRequest(String mobileNo) {
        String xml = "";
        xml += "<GetCustomerStatus>";
        xml += "<MobileNo>" + mobileNo + "</MobileNo>";
        xml += "</GetCustomerStatus>";
        return xml;
    }

    public String getRegisterCustomerRequest(String cusMobile, String cusTitle, String cusName, String dob) {
        String xml = "";
        xml += "<RegisterCustomer>";
        xml += "<MobileNo>" + cusMobile + "</MobileNo>";
        if (cusTitle != null) {
            xml += "<Title>" + cusTitle + "</Title>";
        }

        if (cusName != null) {
            xml += "<CustomerName>" + cusName + "</CustomerName>";
        }
        if (dob != null) {
            xml += "<BirthDate>" + dob + "</BirthDate>";
        }
        xml += "</RegisterCustomer>";
        return xml;
    }

    public String getVerifyCustomerOTPRequest(String mobileNo, String verificationCode) {
        String xml = "<VerifyCustomerOTP> "
                + "<MobileNo>" + mobileNo + "</MobileNo> "
                + "<VerificationCode>" + verificationCode + "</VerificationCode> "
                + "</VerifyCustomerOTP>";

        return xml;
    }

    public String getRegenerateCustomerOTPRequest(String mobileNo) {
        String xml = "<RegenerateCustomerOTP> "
                + "<MobileNo>" + mobileNo + "</MobileNo> "
                + "</RegenerateCustomerOTP>";

        return xml;
    }

    public String getBeneficiaryListRequest(String mobileNo) {
        String xml = "<GetBeneficiaryList> "
                + "<MobileNo>" + mobileNo + "</MobileNo> "
                + "</GetBeneficiaryList>";

        return xml;
    }

    public String getActivateDeactivateBeneficiaryRequest(PaypointMTBenificiaryForm benForm) {

        //String mobileNo, String benMobile, String benBankName, String benBankAccNo, String benIFSCCode, String benBranchName, String changeStatus

        String xml = "<ActivateDeactivateBeneficiary> "
                + "<Mobile>" + benForm.getCusMobileNo() + "</Mobile> "
                + "<BeneficiaryName>" + benForm.getBenName() + "</BeneficiaryName> "
                + "<BeneficiaryMobile>" + benForm.getBenMobile() + "</BeneficiaryMobile> "
                + "<BeneficiaryBankName>" + benForm.getBenBankName() + "</BeneficiaryBankName> "
                + "<BeneficiaryBankAccNo>" + benForm.getBenBankAccNo() + "</BeneficiaryBankAccNo> "
                + "<BeneficiaryIFSCCode>" + benForm.getBenIFSCCode() + "</BeneficiaryIFSCCode> "
                + "<BeneficiaryBranchName>" + benForm.getBenBranchName() + "</BeneficiaryBranchName> "
                + "<ChangeStatus>" + benForm.getChangeStatus() + "</ChangeStatus> "
                + "</ActivateDeactivateBeneficiary>";

        return xml;
    }

    public String getBankListRequest() {
        String xml = "";

        return xml;
    }

    public String getIFSCCodeRequest(String bankName, String state, String city, String branch) {
        String xml = "<GetIFSCCode> "
                + "<BankName>" + bankName + "</BankName> "
                + "<State>" + state + "</State> "
                + "<City>" + city + "</City> "
                + "<Branch>" + branch + "</Branch> "
                + "</GetIFSCCode>";

        return xml;
    }

    public String getSubmitPaymentDetailsRequest(String transId, String cusMobile, String tpin, String transAmt, String transMode, PaypointMTBenificiaryForm benForm) {
        String xml = "<SubmitPaymentDetails> "
                + "<Mobile>" + cusMobile + "</Mobile> "
                + "<BeneficiaryName>" + benForm.getBenName() + "</BeneficiaryName> "
                + "<BeneficiaryMobile>" + benForm.getBenMobile() + "</BeneficiaryMobile> "
                + "<BeneficiaryBankName>" + benForm.getBenBankName() + "</BeneficiaryBankName> "
                + "<BeneficiaryBankAccNo>" + benForm.getBenBankAccNo() + "</BeneficiaryBankAccNo> "
                + "<BeneficiaryIFSCCode>" + benForm.getBenIFSCCode() + "</BeneficiaryIFSCCode> "
                + "<BeneficiaryBranchName>" + benForm.getBenBranchName() + "</BeneficiaryBranchName> "
                + "<TransferAmount>" + transAmt + "</TransferAmount> "
                + "<TranMode>" + transMode + "</TranMode> "
                + "<TPIN>" + tpin + "</TPIN> "
                + "<InterfaceTranNo>" + transId + "</InterfaceTranNo> "
                + "</SubmitPaymentDetails>";

        return xml;
    }

    public String getTransactionStatusRequest(String mobileNo, String mtRequestNo) {
        String xml = "<GetTransactionStatus> "
                + "<MTRequestNo>" + mtRequestNo + "</MTRequestNo> "
                + "<MobileNo>" + mobileNo + "</MobileNo > "
                + "</GetTransactionStatus>";

        return xml;
    }

    public String resetWalletPIN(String mobileNo) {
        String xml = "<ResetWalletPin>"
                + "<Mobile>" + mobileNo + "</Mobile>"
                + "</ResetWalletPin>";

        return xml;
    }
}
