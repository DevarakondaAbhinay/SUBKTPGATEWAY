/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.log.Log;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class YES_Bank_Loan_Details {
    
    private String loanNumber;
    private String customerName;
    private String toBeCollectedAmount;
    private String customerMobile;
    private String paidAmount;
    private String outstandingAmount;
    private String status;
    private String reason;
    
     private String mobileNoUpdation;
    
     private Log log=new Log();
    private Logger logger;

    public String getMobileNoUpdation() {
        return mobileNoUpdation;
    }

    public void setMobileNoUpdation(String mobileNoUpdation) {
        this.mobileNoUpdation = mobileNoUpdation;
    }

    
    
    
    public YES_Bank_Loan_Details() {
    logger=log.getLogger(YES_Bank_Loan_Details.class);
            
    }
    
    

    public String getLoanNumber() {
        return loanNumber;
    }

    public void setLoanNumber(String loanNumber) {
        logger.info("loanNumber:"+loanNumber);
        this.loanNumber = loanNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        logger.info("customerName:"+customerName);
        this.customerName = customerName;
    }

    public String getToBeCollectedAmount() {
        return toBeCollectedAmount;
    }

    public void setToBeCollectedAmount(String toBeCollectedAmount) {
        logger.info("toBeCollectedAmount:"+toBeCollectedAmount);
        this.toBeCollectedAmount = toBeCollectedAmount;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        logger.info("customerMobile:"+customerMobile);
        this.customerMobile = customerMobile;
    }

    public String getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(String paidAmount) {
        logger.info("paidAmount:"+paidAmount);
        this.paidAmount = paidAmount;
    }

    public String getOutstandingAmount() {
        return outstandingAmount;
    }

    public void setOutstandingAmount(String outstandingAmount) {
        logger.info("outstandingAmount:"+outstandingAmount);
        this.outstandingAmount = outstandingAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        logger.info("status:"+status);
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        logger.info("reason:"+reason);
        this.reason = reason;
    }
    
    
    
    
}
