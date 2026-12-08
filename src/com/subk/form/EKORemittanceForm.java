/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.subk.util.EKORemittanceConstants;
import java.util.ArrayList;

/**
 *
 * @author Ramakrishna
 */
public class EKORemittanceForm {

    private String refNo;
    private String bcoMobile;
    private String bcoPin;
    private int bcoId;
    private String serviceType;
    private String transType;
    private String customerMobileNo;
    private String status;
    private String reason;
    private String txDesc;
    private String txStatus;
    private String recipientId;
    private String recipient_name;
    private String recipient_mobile;
    private String serviceTax;
    private String currency;
    private String amount;
    private String commAmount;
    private String fee;
    private String bankRefNum;
    private String timeStamp;
    private String txStatusDesc;
    private String branch;
    private String transId;
    private String ekoTransId;
    private String channel;
    private Long response_type_id;
    private String response_status_id;
    private String customer_id;
    private String otp;
    private String state;
    private String name;
    private String customer_id_type;
    private String state_desc;
    private String bank_code;
    private String ifsc;
    private String account;
    private Long available_channels;
    private Long service;
    private Long ifscStatus;
    private Object isVerificationAvailable;
    private String is_name_editable;
    private String totalComm;
    private String refundTransId;
    private String totalAmount;

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    
    
    public String getRefundTransId() {
        return refundTransId;
    }

    public void setRefundTransId(String refundTransId) {
        this.refundTransId = refundTransId;
    }
    
    
    

    public int getBcoId() {
        return bcoId;
    }

    public void setBcoId(int bcoId) {
        this.bcoId = bcoId;
    }
    
    
    

    public String getTotalComm() {
        return totalComm;
    }

    public void setTotalComm(String totalComm) {
        this.totalComm = totalComm;
    }

    public String getIs_name_editable() {
        return is_name_editable;
    }

    public void setIs_name_editable(String is_name_editable) {
        this.is_name_editable = is_name_editable;
    }
    
    

    public String getCommAmount() {
        return commAmount;
    }

    public void setCommAmount(String commAmount) {
        this.commAmount = commAmount;
    }

    public Long getAvailable_channels() {
        return available_channels;
    }

    public void setAvailable_channels(Long available_channels) {
        this.available_channels = available_channels;
    }

    public Long getService() {
        return service;
    }

    public void setService(Long service) {
        this.service = service;
    }

    public Long getIfscStatus() {
        return ifscStatus;
    }

    public void setIfscStatus(Long ifscStatus) {
        this.ifscStatus = ifscStatus;
    }

    public Object getIsVerificationAvailable() {
        return isVerificationAvailable;
    }

    public void setIsVerificationAvailable(Object isVerificationAvailable) {
        this.isVerificationAvailable = isVerificationAvailable;
    }

    public String getRecipient_mobile() {
        return recipient_mobile;
    }

    public void setRecipient_mobile(String recipient_mobile) {
        this.recipient_mobile = recipient_mobile;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getRecipient_name() {
        return recipient_name;
    }

    public void setRecipient_name(String recipient_name) {
        this.recipient_name = recipient_name;
    }

    public String getIfsc() {
        return ifsc;
    }

    public void setIfsc(String ifsc) {
        this.ifsc = ifsc;
    }

    public String getBank_code() {
        return bank_code;
    }

    public void setBank_code(String bank_code) {
        this.bank_code = bank_code;
    }

    public String getBcoMobile() {
        return bcoMobile;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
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

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getCustomerMobileNo() {
        return customerMobileNo;
    }

    public void setCustomerMobileNo(String customerMobileNo) {
        this.customerMobileNo = customerMobileNo;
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

    public String getTxDesc() {
        return txDesc;
    }

    public void setTxDesc(String txDesc) {
        this.txDesc = txDesc;
    }

    public String getTxStatus() {
        return txStatus;
    }

    public void setTxStatus(String txStatus) {
        this.txStatus = txStatus;
    }

    public String getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(String recipientId) {
        this.recipientId = recipientId;
    }

    public String getServiceTax() {
        return serviceTax;
    }

    public void setServiceTax(String serviceTax) {
        this.serviceTax = serviceTax;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getFee() {
        return fee;
    }

    public void setFee(String fee) {
        this.fee = fee;
    }

    public String getBankRefNum() {
        return bankRefNum;
    }

    public void setBankRefNum(String bankRefNum) {
        this.bankRefNum = bankRefNum;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getTxStatusDesc() {
        return txStatusDesc;
    }

    public void setTxStatusDesc(String txStatusDesc) {
        this.txStatusDesc = txStatusDesc;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getEkoTransId() {
        return ekoTransId;
    }

    public void setEkoTransId(String ekoTransId) {
        this.ekoTransId = ekoTransId;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public Long getResponse_type_id() {
        return response_type_id;
    }

    public void setResponse_type_id(Long response_type_id) {
        this.response_type_id = response_type_id;
    }

    public String getResponse_status_id() {
        return response_status_id;
    }

    public void setResponse_status_id(String response_status_id) {
        this.response_status_id = response_status_id;
    }

   

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCustomer_id_type() {
        return customer_id_type;
    }

    public void setCustomer_id_type(String customer_id_type) {
        this.customer_id_type = customer_id_type;
    }

    public String getState_desc() {
        return state_desc;
    }

    public void setState_desc(String state_desc) {
        this.state_desc = state_desc;
    }
    private ArrayList<EKORemittanceBankForm> banks;
    private ArrayList<EKORemittanceRecipientForm> recipients;

    public ArrayList<EKORemittanceBankForm> getBanks() {
        return banks;
    }

    public void setBanks(ArrayList<EKORemittanceBankForm> banks) {
        this.banks = banks;
    }

    public ArrayList<EKORemittanceRecipientForm> getRecipients() {
        return recipients;
    }

    public void setRecipients(ArrayList<EKORemittanceRecipientForm> recipients) {
        this.recipients = recipients;
    }

    public String formTPResponse() {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<TRANSID>" + transId + "</TRANSID>";
        resp += "<amount>" + amount + "</amount>";
        resp += "<tx_status>" + txStatus + "</tx_status>";
        resp += "<tx_desc>" + txStatus + "</tx_desc>";
        resp += "<txstatus_desc>" + txStatusDesc + "</txstatus_desc>";
        resp += "<is_name_editable>" + is_name_editable + "</is_name_editable>";
        resp += "<total_comm>" + totalComm + "</total_comm>";
        resp += "<trans_fee>" + fee + "</trans_fee>";
        resp += "<total_amount>" + totalAmount + "</total_amount>";
                
        resp += "<" + EKORemittanceConstants.CUSNAME + ">" + name + "</" + EKORemittanceConstants.CUSNAME + ">";
        resp += "<" + EKORemittanceConstants.RECIPIENT_NAME + ">" + recipient_name + "</" + EKORemittanceConstants.RECIPIENT_NAME + ">";
        if(ifsc==null)
        resp += "<" + EKORemittanceConstants.IFSC + "></" + EKORemittanceConstants.IFSC + ">";
        else
            resp += "<" + EKORemittanceConstants.IFSC + ">"+ifsc+"</" + EKORemittanceConstants.IFSC + ">";
        if (banks != null) {
            resp += "<BANKS>";
            for (int i = 0; i < banks.size(); i++) {
                EKORemittanceBankForm bankForm = banks.get(i);
                resp += bankForm.getName() + "|" + bankForm.getCode() + "|" + bankForm.getAllowedChannel() + "|" + bankForm.getService() + "|" + bankForm.getIfscStatus() + "|" + bankForm.getIsVerificationAvailable() + "#";
            }
            resp += "</BANKS>";
        } else {
            resp += "<BANKS>";
            resp += name + "|" + bank_code + "|" + available_channels + "|" + service + "|" + ifscStatus + "|" + isVerificationAvailable + "#";
            resp += "</BANKS>";
        }

        
         resp += "<RECIPIENTS>";
         if (recipients != null) {
            for (int i = 0; i < recipients.size(); i++) {
                EKORemittanceRecipientForm rForm = recipients.get(i);
                resp += rForm.getRecipientId() + "|" +rForm.getRecipientName()+"|"+rForm.getRecipientMobile()+"|"+rForm.getBank()+"|"+rForm.getAccount()+"|"+rForm.getIfsc()+"|"+rForm.getAllowedChannel()+ "#";
            }
        }
         resp += "</RECIPIENTS>";
//         else{
//             resp += "<RECIPIENTS>";
//              resp += recipientId + "|" +recipient_name+"|"+recipient_mobile+"|"+bank_code+"|"+account+"|"+ifsc+"|"+""+ "#";
//              resp += "</RECIPIENTS>";
//         }
         
        resp += "</SUBK_GATEWAY>";
        return resp;
    }
}
