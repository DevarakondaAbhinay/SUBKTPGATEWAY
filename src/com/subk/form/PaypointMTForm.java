/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.ArrayList;

/**
 *
 * @author Ramakrishna
 */
public class PaypointMTForm {

    private String bcoMobile;
    private String bcoPin;
    private String refNo;
    private String transId;
    private String spTransId;
    private String amount;
    private String transMode;
    private String cusMobileNo;
    private String cusTitle;
    private String cusName;
    private String tpin;
    private String cusDOB;
    private String verificationCode;
    private String cardBalance;
    private String cusEmailId;
    private String cardStatus;
    private String kycTypeName;
    private String errorNo;
    private String errorDesc;
    private String serviceType;
    private String status;
    private String reason;
    private String state;
    private String district;
    private String city;
    private String branchName;
    private String benName;
    private String bankName;
    private String neftCharge;
    private String serviceFee;
    private String serviceTax;
    private String transCharge;
    private String totalAmount;
    private ArrayList<PaypointMTBenificiaryForm> benificiaryList;
    private ArrayList<PaypointMTBankForm> bankList;
    private PaypointMTBenificiaryForm benificiaryForm;
    private ArrayList<PaypointMTIFSCForm> ifscList;

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getServiceTax() {
        return serviceTax;
    }

    public String getTpin() {
        return tpin;
    }

    public void setTpin(String tpin) {
        this.tpin = tpin;
    }

    public void setServiceTax(String serviceTax) {
        this.serviceTax = serviceTax;
    }

    public String getNeftCharge() {
        return neftCharge;
    }

    public void setNeftCharge(String neftCharge) {
        this.neftCharge = neftCharge;
    }

    public String getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(String serviceFee) {
        this.serviceFee = serviceFee;
    }

    public String getTransCharge() {
        return transCharge;
    }

    public void setTransCharge(String transCharge) {
        this.transCharge = transCharge;
    }

    public String getTransMode() {
        return transMode;
    }

    public void setTransMode(String transMode) {
        this.transMode = transMode;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBenName() {
        return benName;
    }

    public void setBenName(String benName) {
        this.benName = benName;
    }

    public String getSpTransId() {
        return spTransId;
    }

    public void setSpTransId(String spTransId) {
        this.spTransId = spTransId;
    }

    public ArrayList<PaypointMTIFSCForm> getIfscList() {
        return ifscList;
    }

    public void setIfscList(ArrayList<PaypointMTIFSCForm> ifscList) {
        this.ifscList = ifscList;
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

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public void setCusMobileNo(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    public String getCusTitle() {
        return cusTitle;
    }

    public void setCusTitle(String cusTitle) {
        this.cusTitle = cusTitle;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getCusDOB() {
        return cusDOB;
    }

    public void setCusDOB(String cusDOB) {
        this.cusDOB = cusDOB;
    }

    public String getVerificationCode() {
        return verificationCode;
    }

    public void setVerificationCode(String verificationCode) {
        this.verificationCode = verificationCode;
    }

    public String getCardBalance() {
        return cardBalance;
    }

    public void setCardBalance(String cardBalance) {
        this.cardBalance = cardBalance;
    }

    public String getCusEmailId() {
        return cusEmailId;
    }

    public void setCusEmailId(String cusEmailId) {
        this.cusEmailId = cusEmailId;
    }

    public String getCardStatus() {
        return cardStatus;
    }

    public void setCardStatus(String cardStatus) {
        this.cardStatus = cardStatus;
    }

    public String getKycTypeName() {
        return kycTypeName;
    }

    public void setKycTypeName(String kycTypeName) {
        this.kycTypeName = kycTypeName;
    }

    public String getErrorNo() {
        return errorNo;
    }

    public void setErrorNo(String errorNo) {
        this.errorNo = errorNo;
    }

    public String getErrorDesc() {
        return errorDesc;
    }

    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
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

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public ArrayList<PaypointMTBenificiaryForm> getBenificiaryList() {
        return benificiaryList;
    }

    public void setBenificiaryList(ArrayList<PaypointMTBenificiaryForm> benificiaryList) {
        this.benificiaryList = benificiaryList;
    }

    public ArrayList<PaypointMTBankForm> getBankList() {
        return bankList;
    }

    public void setBankList(ArrayList<PaypointMTBankForm> bankList) {
        this.bankList = bankList;
    }

    public PaypointMTBenificiaryForm getBenificiaryForm() {
        return benificiaryForm;
    }

    public void setBenificiaryForm(PaypointMTBenificiaryForm benificiaryForm) {
        this.benificiaryForm = benificiaryForm;
    }

//    public void init(HashMap<String, String> map) {
//        if (map.get(PaypointMTConstants.BCO_MOBILE) != null) {
//            bcoMobile = Base64Coder.decodeString(map.get(PaypointMTConstants.BCO_MOBILE));
//        }
//
//        if (map.get(PaypointMTConstants.BCO_PIN) != null) {
//            bcoPin = Base64Coder.decodeString(map.get(PaypointMTConstants.BCO_PIN));
//        }
//
//        if (map.get(PaypointMTConstants.CUSMOBILE) != null) {
//            cusMobileNo = Base64Coder.decodeString(map.get(PaypointMTConstants.CUSMOBILE));
//        }
//
//
//        if (map.get(PaypointMTConstants.AMOUNT) != null) {
//            amount = Base64Coder.decodeString(map.get(PaypointMTConstants.AMOUNT));
//        }
//
//
//        if (map.get(PaypointMTConstants.SERVICE_TYPE) != null) {
//            serviceType = Base64Coder.decodeString(map.get(PaypointMTConstants.SERVICE_TYPE));
//        }
//
//        if (map.get(PaypointMTConstants.TRANSID) != null) {
//            transId = Base64Coder.decodeString(map.get(PaypointMTConstants.TRANSID));
//        }
//        
//        
//         if (map.get(PaypointMTConstants.TRANSID) != null) {
//            transId = Base64Coder.decodeString(map.get(PaypointMTConstants.TRANSID));
//        }
//        
//        
//          if (map.get(PaypointMTConstants.BankName) != null) {
//             bankName= Base64Coder.decodeString(map.get(PaypointMTConstants.BankName));
//        }
//          
//           if (map.get(PaypointMTConstants.BeneficiaryName) != null) {
//             benName= Base64Coder.decodeString(map.get(PaypointMTConstants.BeneficiaryName));
//        }
//           
//            if (map.get(PaypointMTConstants.Branch) != null) {
//             branchName= Base64Coder.decodeString(map.get(PaypointMTConstants.Branch));
//        }
//         
//        
//        
//
//    }
    public String formTPResponse() {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<TransID>" + transId + "</TransID>";
        resp += "<SPTransID>" + spTransId + "</SPTransID>";
        resp += "<TransID>" + transId + "</TransID>";
        resp += "<TransID>" + transId + "</TransID>";
        resp += "<CardBalance>" + cardBalance + "</CardBalance>";
        resp += "<CustomerName>" + cusName + "</CustomerName>";
        resp += "<EmailID>" + cusEmailId + "</EmailID>";
        resp += "<MobileNo>" + cusMobileNo + "</MobileNo>";
        resp += "<CardStatus>" + cardStatus + "</CardStatus>";
        resp += "<KYCTypeName>" + kycTypeName + "</KYCTypeName>";
        resp += "<Title>" + cusTitle + "</Title>";
        resp += "<BirthDate>" + cusDOB + "</BirthDate>";
        resp += "<TransferAmount>" + amount + "</TransferAmount>";

        resp += "<BankName>" + bankName + "</BankName>";
        resp += "<BranchName>" + branchName + "</BranchName>";
        resp += "<BenName>" + benName + "</BenName>";


        resp += "<trans_fee>" + transCharge + "</trans_fee>";
        resp += "<total_amount>" + totalAmount + "</total_amount>";



        if (benificiaryForm != null) {
            resp += "<Beneficiary>";
            resp += benificiaryForm.getBenName() + "|" + benificiaryForm.getBenMobile() + "|" + benificiaryForm.getBenBankName() + "|" + benificiaryForm.getBenBankAccNo() + "|" + benificiaryForm.getBenIFSCCode() + "|" + benificiaryForm.getBenBranchName() + "|" + benificiaryForm.getBenStatus() + "#";
            resp += "</Beneficiary>";
        } else if (benificiaryList != null && !benificiaryList.isEmpty()) {
            resp += "<Beneficiary>";
            for (int i = 0; i < benificiaryList.size(); i++) {
                PaypointMTBenificiaryForm benForm = benificiaryList.get(i);
                resp += benForm.getBenName() + "|" + benForm.getBenMobile() + "|" + benForm.getBenBankName() + "|" + benForm.getBenBankAccNo() + "|" + benForm.getBenIFSCCode() + "|" + benForm.getBenBranchName() + "|" + benForm.getBenStatus() + "#";
            }
            resp += "</Beneficiary>";
        }

        if (bankList != null && !bankList.isEmpty()) {
            resp += "<Bank>";
            for (int i = 0; i < bankList.size(); i++) {
                PaypointMTBankForm bankForm = bankList.get(i);
                resp += bankForm.getBankName() + "|" + bankForm.getNeftCharge() + "|" + bankForm.getServiceTaxPer() + "#";
            }
            resp += "</Bank>";
        }

        if (ifscList != null && !ifscList.isEmpty()) {
            resp += "<IFSC>";
            for (int i = 0; i < ifscList.size(); i++) {
                PaypointMTIFSCForm ifscForm = ifscList.get(i);
                resp += ifscForm.getIfscCode() + "|" + ifscForm.getBankName() + "|" + ifscForm.getBranchName() + "|" + ifscForm.getCity() + "|" + ifscForm.getDistrict() + "|" + ifscForm.getState() + "#";
            }
            resp += "</IFSC>";
        }






        resp += "</SUBK_GATEWAY>";
        return resp;
    }
}
