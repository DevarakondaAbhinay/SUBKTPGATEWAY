/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.log.Log;
import java.util.ArrayList;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class YES_Bank_SHG_Group_Details {

    private String bcoMobile;
    private String bcoPin;
    private String bcoID;
    private String lsrID;
    private String shgNumber;
    private ArrayList<YES_Bank_Loan_Details> loanDetailsList;
    private String totalPaidAmout;
    private String unitCode;
    private String companyCode;
    private String repayType;
    private String mainCode;
    private String transID;
    private String transType;
    private String dateTime;
    private String status;
    private String reason;
    
    private String serviceType;
    
    
    
     private Log log=new Log();
    private Logger logger;

    public YES_Bank_SHG_Group_Details() {
    logger=log.getLogger(YES_Bank_SHG_Group_Details.class);
    }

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
        logger.info("bcoMobile:"+bcoMobile);
        this.bcoMobile = bcoMobile;
    }

    public String getBcoPin() {
        return bcoPin;
    }

    public void setBcoPin(String bcoPin) {
//        logger.info("bcoPin:"+bcoPin);
        this.bcoPin = bcoPin;
    }

    
    
    
    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        logger.info("dateTime:"+dateTime);
        this.dateTime = dateTime;
    }

    
    
    public String getLsrID() {
        return lsrID;
    }

    public void setLsrID(String lsrID) {
        logger.info("lsrID:"+lsrID);
        this.lsrID = lsrID;
    }

    
    
    public String getBcoID() {
        return bcoID;
    }

    public void setBcoID(String bcoID) {
        logger.info("bcoID:"+bcoID);
        this.bcoID = bcoID;
    }

    public String getShgNumber() {
        return shgNumber;
    }

    public void setShgNumber(String shgNumber) {
        logger.info("shgNumber:"+shgNumber);
        this.shgNumber = shgNumber;
    }

    public ArrayList<YES_Bank_Loan_Details> getLoanDetailsList() {
        return loanDetailsList;
    }

    public void setLoanDetailsList(ArrayList<YES_Bank_Loan_Details> loanDetailsList) {
        this.loanDetailsList = loanDetailsList;
    }

    public String getTotalPaidAmout() {
        return totalPaidAmout;
    }

    public void setTotalPaidAmout(String totalPaidAmout) {
         logger.info("totalPaidAmout:"+totalPaidAmout);
        this.totalPaidAmout = totalPaidAmout;
    }

    public String getUnitCode() {
        return unitCode;
    }

    public void setUnitCode(String unitCode) {
         logger.info("unitCode:"+unitCode);
        this.unitCode = unitCode;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
         logger.info("companyCode:"+companyCode);
        this.companyCode = companyCode;
    }

    public String getRepayType() {
        return repayType;
    }

    public void setRepayType(String repayType) {
         logger.info("repayType:"+repayType);
        this.repayType = repayType;
    }

    public String getMainCode() {
        return mainCode;
    }

    public void setMainCode(String mainCode) {
         logger.info("mainCode:"+mainCode);
        this.mainCode = mainCode;
    }

    public String getTransID() {
        return transID;
    }

    public void setTransID(String transID) {
         logger.info("transID:"+transID);
        this.transID = transID;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
         logger.info("transType:"+transType);
        this.transType = transType;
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
