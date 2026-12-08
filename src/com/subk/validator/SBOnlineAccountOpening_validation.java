/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.action.SBAccountOpeningAPIAction;
import com.subk.dao.TransactionDao;
import com.subk.form.SBAccount;
import com.subk.util.Constants;
import com.uniphore.forms.TransactionForm2;
import java.util.HashMap;
import org.apache.log4j.Logger;

/**
 *
 * @author abhilashd
 */
public class SBOnlineAccountOpening_validation extends SBOnlineAccountOpening_Transactionvalidator {
private Logger logger = Logger.getLogger(SBOnlineAccountOpening_validation.class);
    protected boolean isValid;
    protected String terminalId;
    protected String branchId;
//    protected String reason;
    protected String status;
    protected int bcoId;
    protected String serviceprovider;
    public boolean isIsValid() {
        return isValid;
    }

    public void setIsValid(boolean isValid) {
        this.isValid = isValid;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getBcoId() {
        return bcoId;
    }

    public void setBcoId(int bcoId) {
        this.bcoId = bcoId;
    }

    public String getServiceprovider() {
        return serviceprovider;
    }

    public void setServiceprovider(String serviceprovider) {
        this.serviceprovider = serviceprovider;
    }

    
    public SBOnlineAccountOpening_validation(SBAccount transForm) {

        try {
            String bcoMobile = transForm.getBcoMobile();
            String bcoPin = transForm.getBcoPin();
            String cusMobile = transForm.getCustMobile();
            String serviceType = transForm.getServiceType();

            logger.info("bcoMobile:" + bcoMobile);
//            logger.info("bcoPin:" + bcoPin);
            logger.info("cusMobile:" + cusMobile);
            logger.info("serviceType:" + serviceType);

            TransactionDao tDao = new TransactionDao();
            int bcoID = tDao.getBcoId(bcoMobile);

            String serviceProvider = tDao.getBCOBank(bcoMobile);
            serviceprovider = serviceProvider;
            HashMap bcvalidation = bcovalidationcheck(transForm);
            String bcVStatus = String.valueOf(bcvalidation.get("status"));
            if (serviceType.equals("101")) {
                System.out.println("serviceType    101 validation");
                if (!"00".equalsIgnoreCase(bcVStatus) || !isServiceUp(serviceType, serviceProvider) || !isvalidatenewdedupFileds(transForm)) {
                    status = bcvalidation.get("status").toString();
                    reason = reason;
                    isValid = false;
                } else {
                    terminalId = String.valueOf(bcvalidation.get("TerminalID"));
                    branchId = String.valueOf(bcvalidation.get("BranchID"));
                    isValid = true;

                    System.out.println("terminalId:::::::  " + terminalId);
                    System.out.println("branchId:::::::  " + branchId);
                }
            } else if (serviceType.equals("102")) {
                if (!"00".equalsIgnoreCase(bcVStatus) || !isServiceUp(serviceType, serviceProvider) || !isvalidateFileds(transForm)) {
                    status = bcvalidation.get("status").toString();
                   reason = reason;
                    isValid = false;
                } else {
                    terminalId = String.valueOf(bcvalidation.get("TerminalID"));
                    branchId = String.valueOf(bcvalidation.get("BranchID"));
                    bcoId=bcoID;
                    isValid = true;
                    System.out.println("terminalId:::::::  " + terminalId);
                    System.out.println("branchId:::::::  " + branchId);
                }
            }

        } catch (Exception e) {
            isValid = false;
            reason = e.getMessage();
        }
    }

}
