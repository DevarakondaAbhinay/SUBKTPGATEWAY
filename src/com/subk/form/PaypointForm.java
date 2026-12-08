/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.subk.util.PaypointConstants;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class PaypointForm {

    private String bcoMobile;
    private String bcoPin;
    private String transId;
    private String amount;
    private String customerId;
    private String operatorCode;
    private String serviceType;
    private String status;
    private String reason;
    
    private String paypointTransId;

    public String getPaypointTransId() {
        return paypointTransId;
    }

    public void setPaypointTransId(String paypointTransId) {
        this.paypointTransId = paypointTransId;
    }
    
    
    

    // private String clientCode;
    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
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

    public String getOperatorCode() {
        return operatorCode;
    }

    public void setOperatorCode(String operatorCode) {
        this.operatorCode = operatorCode;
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

    public void init(HashMap<String, String> map) {
        if (map.get(PaypointConstants.BCO_MOBILE) != null) {
            bcoMobile = Base64Coder.decodeString(map.get(PaypointConstants.BCO_MOBILE));
        }

        if (map.get(PaypointConstants.BCO_PIN) != null) {
            bcoPin = Base64Coder.decodeString(map.get(PaypointConstants.BCO_PIN));
        }

        if (map.get(PaypointConstants.CUST_ID) != null) {
            customerId = Base64Coder.decodeString(map.get(PaypointConstants.CUST_ID));
        }


        if (map.get(PaypointConstants.OPERATOR_CODE) != null) {
            operatorCode = Base64Coder.decodeString(map.get(PaypointConstants.OPERATOR_CODE));
        }

        if (map.get(PaypointConstants.AMOUNT) != null) {
            amount = Base64Coder.decodeString(map.get(PaypointConstants.AMOUNT));
        }


        if (map.get(PaypointConstants.SERVICE_TYPE) != null) {
            serviceType = Base64Coder.decodeString(map.get(PaypointConstants.SERVICE_TYPE));
        }
        
         if (map.get(PaypointConstants.TRANSID) != null) {
            transId = Base64Coder.decodeString(map.get(PaypointConstants.TRANSID));
        }

    }
    
    
   public  String formResponse() {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<TRANSID>" + transId + "</TRANSID>";
        resp += "</SUBK_GATEWAY>";
        return resp;
    }
    
}
