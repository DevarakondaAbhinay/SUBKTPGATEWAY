/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.UBILoanConstants;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanUpdateDao extends TransactionDao {

    public boolean updateVerificationStatus(Long applicationId, String designation, String verificationStatus, String remarks) {
        logger.info("updateVerificationStatus applicationId:" + applicationId + ", Staff Designation:" + designation + ", Verification status:" + verificationStatus + ", Remarks:" + remarks);

        String query = "update LoanOrigination set ";
        if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPROVED)) {

            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXVerificationStatus='" + verificationStatus + "', FxUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',FXRemarks='" + remarks + "',FXAppraisalVerificationStatus='" + UBILoanConstants.PENDING + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                query += "TEVerificationStatus='" + verificationStatus + "', TEUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',TERemarks='" + remarks + "',UHVerificationStatus='" + UBILoanConstants.PENDING + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                query += "UHVerificationStatus='" + verificationStatus + "', UHUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',UHRemarks='" + remarks + "',BankVerificationStatus='" + UBILoanConstants.PENDING + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
                query += "BankVerificationStatus='" + verificationStatus + "', BankUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',BankRemarks='" + remarks + "',ApplicationStatus='" + UBILoanConstants.APPROVED + "'";
            }

        } else if (verificationStatus.equalsIgnoreCase(UBILoanConstants.REJECTED) || verificationStatus.equalsIgnoreCase(UBILoanConstants.RETURNED)) {

            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXVerificationStatus='" + verificationStatus + "', FxUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',FXRemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                query += "TEVerificationStatus='" + verificationStatus + "', TEUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',TERemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                query += "UHVerificationStatus='" + verificationStatus + "', UHUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',UHRemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
                query += "BankVerificationStatus='" + verificationStatus + "', BankUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',BankRemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            }

        } else if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPRAISALAPPROVED)) {
            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXAppraisalVerificationStatus='" + UBILoanConstants.APPROVED + "', FxAppraisalUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',TEVerificationStatus='" + UBILoanConstants.PENDING + "'";
            }else{
               reason = designation+" Appraisal Approved not Allowed";
                logger.info(reason);
                return false; 
            }
        }else if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPRAISALREJECTED)) {
            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXAppraisalVerificationStatus='" + UBILoanConstants.REJECTED + "', FxAppraisalUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',ApplicationStatus='" + UBILoanConstants.REJECTED + "'";
            }else{
               reason = designation+" Appraisal Rejected not Allowed";
                logger.info(reason);
                return false; 
            }
        }else {
            reason = "Invalid verification status";
            logger.info(reason);
            return false;
        }
        query+=", UpdatedDatetime='" + DateTimeUtil.getDateTime() + "'";
        
        query += " where ApplicationId=" + applicationId;
        logger.info(query);
        try {
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "Verification status is not updated";
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to update " + e.getMessage();
            return false;
        }
    }
    public boolean updateVerificationStatus(boolean holcStatus,Long procCode,Long applicationId, String designation, String verificationStatus, String remarks) {
        logger.info("updateVerificationStatus applicationId:" + applicationId + ", Staff Designation:" + designation + ", Verification status:" + verificationStatus + ", Remarks:" + remarks);

        String query = "update LoanOrigination set ";
        if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPROVED)) {

            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXVerificationStatus='" + verificationStatus + "', FxUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',FXRemarks='" + remarks + "',FXAppraisalVerificationStatus='" + UBILoanConstants.PENDING + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                query += "TEVerificationStatus='" + verificationStatus + "', TEUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',TERemarks='" + remarks + "',UHVerificationStatus='" + UBILoanConstants.PENDING + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                if(procCode==100)
                    query += "UHVerificationStatus='" + verificationStatus + "', UHUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',UHRemarks='" + remarks + "',BankVerificationStatus='" + UBILoanConstants.PENDING + "'";
                else
                    query += "UHVerificationStatus='" + verificationStatus + "', UHUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',UHRemarks='" + remarks + "',HOLCVerificationStatus='" + UBILoanConstants.PENDING + "'";
            }else if (designation.equalsIgnoreCase(UBILoanConstants.HOLC)) {
                if(holcStatus)
                    query += "HOLCVerificationStatus='" + verificationStatus + "', HOLCUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',BankVerificationStatus='" + UBILoanConstants.PENDING + "'";
                else
                    query += "HOLCVerificationStatus='" + UBILoanConstants.PENDING + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
                query += "BankVerificationStatus='" + verificationStatus + "', BankUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',BankRemarks='" + remarks + "',ApplicationStatus='" + UBILoanConstants.APPROVED + "'";
            }

        } else if (verificationStatus.equalsIgnoreCase(UBILoanConstants.REJECTED) || verificationStatus.equalsIgnoreCase(UBILoanConstants.RETURNED)) {

            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXVerificationStatus='" + verificationStatus + "', FxUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',FXRemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                query += "TEVerificationStatus='" + verificationStatus + "', TEUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',TERemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                query += "UHVerificationStatus='" + verificationStatus + "', UHUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',UHRemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            } else if (designation.equalsIgnoreCase(UBILoanConstants.HOLC)) {
                query += "HOLCVerificationStatus='" + verificationStatus + "', HOLCUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',ApplicationStatus='" + verificationStatus + "'";
            }else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
                query += "BankVerificationStatus='" + verificationStatus + "', BankUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',BankRemarks='" + remarks + "',ApplicationStatus='" + verificationStatus + "'";
            }

        } else if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPRAISALAPPROVED)) {
            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXAppraisalVerificationStatus='" + UBILoanConstants.APPROVED + "', FxAppraisalUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',TEVerificationStatus='" + UBILoanConstants.PENDING + "'";
            }else{
               reason = designation+" Appraisal Approved not Allowed";
                logger.info(reason);
                return false; 
            }
        }else if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPRAISALREJECTED)) {
            if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                query += "FXAppraisalVerificationStatus='" + UBILoanConstants.REJECTED + "', FxAppraisalUpdatedDatetime='" + DateTimeUtil.getDateTime() + "',ApplicationStatus='" + UBILoanConstants.REJECTED + "'";
            }else{
               reason = designation+" Appraisal Rejected not Allowed";
                logger.info(reason);
                return false; 
            }
        }else {
            reason = "Invalid verification status";
            logger.info(reason);
            return false;
        }
        query+=", UpdatedDatetime='" + DateTimeUtil.getDateTime() + "'";
        
        query += " where ApplicationId=" + applicationId;
        logger.info(query);
        try {
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "Verification status is not updated";
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to update " + e.getMessage();
            return false;
        }
    }
    public boolean updateBCVerificationStatus(List<String> appIds, String verificationStatus) {
        logger.info("updateBCVerificationStatus AppIds list:" + appIds);
        String apps = "(";
        for (int i = 0; i < appIds.size(); i++) {
            apps += appIds.get(i) + ",";
        }
        apps = apps.substring(0, apps.length() - 1);
        apps += ")";
        try {
            String query = "update LoanOrigination set BCVerificationStatus='" + verificationStatus + "',hdVerificationStatus='Pending' where ApplicationId in " + apps;
            logger.info(query);
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                reason = "Unble to update Status";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to update Status";
            return false;
        }

    }

    public boolean updateGroupId(List<String> appIds, String groupId) {
        logger.info("updateGroupId AppIds list:" + appIds);
        String apps = "(";
        for (int i = 0; i < appIds.size(); i++) {
            apps += appIds.get(i) + ",";
        }
        apps = apps.substring(0, apps.length() - 1);
        apps += ")";
        try {
            String query = "update LoanPreacquisition set GroupId='" + groupId + "'  where ApplicationId in " + apps;
            logger.info(query);
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                reason = "Groupid not updated";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to update Groupid";
            return false;
        }

    }
    private int groupId;

    public int getGroupId() {
        return groupId;
    }

    public boolean createGroup(String groupName, String createdBy) {




        try {
            String query = "insert into UBIGroupProfile(GroupName,CreatedBy,CreatedDatetime) values (?,?,?)";
            logger.info(query);

            PreparedStatement pstmt = getConnection1().prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            pstmt.setString(1, groupName);
            pstmt.setString(2, createdBy);
            pstmt.setString(3, DateTimeUtil.getDateTime());
            int rslt = pstmt.executeUpdate();
            if (rslt == 0) {
                reason = "Application status not saved ";
                return false;
            }
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                groupId = rs.getInt(1);
                return true;
            } else {
                reason = "Group Id not created";
                return false;
            }
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to save Application status";
            return false;
        }
    }

    public boolean updateSanctionDetails(String applicationId, String approvedAmount, String noOfTerms, String interestRate, String emiAmount) {
        logger.info("updateSanctionDetails");

        try {
            String query = "update LoanOrigination set LoanAmountSanctioned='" + approvedAmount + "', InstalmentAmount='" + emiAmount + "', NoOfInstalments='" + noOfTerms + "',InterestRateSanctioned='" + interestRate + "' where ApplicationId="+applicationId;
            logger.info(query);
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                reason = "Unble to updateSanctionDetails";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to updateSanctionDetails";
            return false;
        }

    }
    
    public boolean updateSanctionDetailsForExistingCustomer(String applicationId, String approvedAmount, String noOfTerms, String interestRate, String emiAmount, String savingAccnumber,String bankCustId) {
        logger.info("updateSanctionDetails");

        try {
            String query = "update LoanOrigination set LoanAmountSanctioned='" + approvedAmount + "', InstalmentAmount='" + emiAmount + "', NoOfInstalments='" + noOfTerms + "',InterestRateSanctioned='" + interestRate + "',SavingAccountNo='"+savingAccnumber+"',BankCustomerId='"+bankCustId+"' where ApplicationId="+applicationId;
            logger.info(query);
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                reason = "Unble to updateSanctionDetails";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to updateSanctionDetails";
            return false;
        }

    }
    
    public boolean updateBankCustID(String bankCustId) {
        logger.info("updateSanctionDetails");

        try {
            String query = "update LoanOrigination set BankCustomerId=NULL where BankCustomerId='"+bankCustId+"'";
            logger.info(query);
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                reason = "Unble to updateBankCustID";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to updateBankCustID";
            return false;
        }

    }
    
    public boolean updateSavingAccountOpenStatus(String subkId) { 
        logger.info("updateSanctionDetails");
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        String date = df.format(new Date());
        try { 
            String query = "update SavingAccountProfile set AccountOpenStatus='Success',AccountOpenDate='"+date+"' where SubKId='"+subkId+"'";
            logger.info(query);
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                reason = "Unble to updateAccountOpenStatus in Saving Account Open Status........";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to updateAccountOpenStatus in Saving Account Open Status........";
            return false;
        }

    }
}
