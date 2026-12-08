/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.LoanOriginationDao;
import com.subk.form.LoanOriginationForm;
import com.subk.util.MyException;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;

/**
 *
 * @author Ramakrishna
 */
public class LoanOriginationValidator extends TransactionValidator {
    
    public boolean isValidApplicationtoResubmit(long applicationId, String designation) {

        LoanOriginationDao dao = null;
        try {
            dao = new LoanOriginationDao();
            LoanOriginationForm form = dao.getLoanOriginationData(applicationId);

            if (form == null) {
                reason = dao.getReason();
                return false;
            }
            String appStatus = form.getApplicationStatus();
            logger.info("Application status:" + appStatus);
            String temp = null;

            if (appStatus.equalsIgnoreCase(UBILoanOriginationConstants.RETURNED)) {
                
                
                
                
                
                return true;
            } else if (appStatus.equalsIgnoreCase(UBILoanOriginationConstants.PROCESS) && designation.equalsIgnoreCase(UBILoanConstants.BC)) {
                if (form.getfXVerificationStatus() == null || form.getfXVerificationStatus().equalsIgnoreCase(UBILoanOriginationConstants.PENDING)) {
                    return true;
                } else {
                    reason = designation + " can not edit this application";
                    return false;
                }
            } else if (appStatus.equalsIgnoreCase(UBILoanOriginationConstants.PROCESS) && designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                if (form.gettEVerificationStatus() == null || form.gettEVerificationStatus().equalsIgnoreCase(UBILoanOriginationConstants.PENDING)) {
                    return true;
                } else {
                    reason = designation + " can not edit this application";
                    return false;
                }
            } else if (appStatus.equalsIgnoreCase(UBILoanOriginationConstants.PROCESS) && designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                if (form.getuHVerificationStatus() == null || form.getuHVerificationStatus().equalsIgnoreCase(UBILoanOriginationConstants.PENDING)) {
                    return true;
                } else {
                    reason = designation + " can not edit this application";
                    return false;
                }
            } else if (appStatus.equalsIgnoreCase(UBILoanOriginationConstants.PROCESS) && designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                if (form.getBankVerificationStatus() == null || form.getBankVerificationStatus().equalsIgnoreCase(UBILoanOriginationConstants.PENDING)) {
                    return true;
                } else {
                    reason = designation + " can not edit this application";
                    return false;
                }
            } else {
                reason = "Application can not be edited";
                return false;
            }
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate Title code";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }
        }
    }

    public boolean isValidtoUpdateStatus(long applicationId, String designation) {
        logger.info("isValidtoUpdateStatus applicationId:" + applicationId + ", designation:" + designation);
        LoanOriginationDao dao = null;
        try {

            dao = new LoanOriginationDao();
            LoanOriginationForm form = dao.getLoanOriginationData(applicationId);
            if (form == null) {
                reason = "Application details not found";
                return false;
            }
            String appStatus = form.getApplicationStatus();
            if (!appStatus.equalsIgnoreCase(UBILoanConstants.PROCESS)) {
                reason = "Application status is " + appStatus + ". It can not be changed";
                return false;
            }
            String temp = null;
            if (designation.equalsIgnoreCase(UBILoanConstants.BC)) {
                if (form.getfXVerificationStatus() == null || form.getfXVerificationStatus().equalsIgnoreCase(UBILoanConstants.PENDING)) {
                    return true;
                } else {
                    reason = "Do not have enough permissions. Superior already updated the status";
                    return false;
                }
            } else if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {



                if (form.getbCVerificationStatus() != null && form.getbCVerificationStatus().equalsIgnoreCase(UBILoanConstants.APPROVED) && (form.gettEVerificationStatus() == null || form.gettEVerificationStatus().equals(UBILoanConstants.PENDING))) {
                    return true;
                } else {
                    reason = "Do not have enough permissions to update the status";
                    return false;
                }
            } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                if (form.getfXVerificationStatus() != null && form.getfXVerificationStatus().equalsIgnoreCase(UBILoanConstants.APPROVED) && (form.getuHVerificationStatus() == null || form.getuHVerificationStatus().equals(UBILoanConstants.PENDING))) {
                    return true;
                } else {
                    reason = "Do not have enough permissions to update the status";
                    return false;
                }
            } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                if (form.gettEVerificationStatus() != null && form.gettEVerificationStatus().equalsIgnoreCase(UBILoanConstants.APPROVED) && (form.getBankVerificationStatus() == null || form.getBankVerificationStatus().equals(UBILoanConstants.PENDING))) {
                    return true;
                } else {
                    reason = "Do not have enough permissions to update the status";
                    return false;
                }
            } else if (designation.equalsIgnoreCase(UBILoanConstants.HOLC)) {
                if (form.getuHVerificationStatus() != null && form.getuHVerificationStatus().equalsIgnoreCase(UBILoanConstants.APPROVED)) {
                    return true;
                } else {
                    reason = "Do not have enough permissions to update the status";
                    return false;
                }
            }else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
                if (form.getuHVerificationStatus()!= null && form.getuHVerificationStatus().equalsIgnoreCase(UBILoanConstants.APPROVED)) {
                    return true;
                } else {
                    reason = "Do not have enough permissions to update the status";
                    return false;
                }
            } else {
                reason = "Application can not be updated";
                return false;
            }
        } catch (Exception e) {
            reason = "Unable to check validaty for Updation";
            return false;
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }
    
    public boolean isBankCustIDExists(String bankcustID){
        logger.info("isValidtoUpdateStatus applicationId:" + bankcustID );
         LoanOriginationDao dao = null;
        try {
            dao = new LoanOriginationDao();
            LoanOriginationForm form = dao.isBankCustIdExists(bankcustID);
            if(form == null){
                return false;
            }else if(form.getAccountOperationType()!=null && form.getSavingAccountNo()!=null && form.getBankCustomerId()!=null){
                return true;
            }else{
                return false;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
