/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.UBILoanRecoveryForm;
import com.subk.form.UBILoanRecoveryMasterForm;
import com.subk.form.UBILoanRecoveryTxnForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.UBILoanRecoveryMasterResultsetMapper;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanRecoveryDao extends TransactionDao {

    public UBILoanRecoveryMasterForm getMappedLoansData(int bcoId, String recoveryId, String recoveryType, String dueDate) {

        try {
            String columns = "LoanRefNo,BCO_ID,SolId,BranchName,AccountName,AccountNo,SchemeCode,DisbursementAmount,InterestRate,CurrentBalance,DueDate,PrincipalDue,InterestDue,TotalDue,UpdateDatetime,RecoveryStatus";

            String accounts = getLoanAccounts(recoveryId,recoveryType);
            if (accounts == null) {
                accounts = "'" + recoveryId + "'";
            }
            String query = "select " + columns + " from UBILoanRecoveryMaster where BCO_ID=" + bcoId + " and DueDate='" + dueDate + "' and RecoveryStatus='N'  and AccountNo in (" + accounts + ")";
            
            
            logger.info(query);






            ResultSet rs = executeQuery(query);
            if (rs == null) {
                reason = "No recovery found";
                return null;
            }
            return new UBILoanRecoveryMasterResultsetMapper().mapResultset(rs);
        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
        }
        return null;
    }

    public UBILoanRecoveryMasterForm getLoanMasterData(int loanRefNo) {
        try {
            String query = "select LoanRefNo,BCO_ID,SolId,BranchName,AccountName,AccountNo,SchemeCode,DisbursementAmount,InterestRate,CurrentBalance,DueDate,PrincipalDue,InterestDue,TotalDue,UpdateDatetime,RecoveryStatus from UBILoanRecoveryMaster where LoanRefNo=" + loanRefNo;
            logger.info(query);
            ResultSet rs = executeQuery(query);
            if (rs == null) {
                return null;
            }
            UBILoanRecoveryMasterResultsetMapper mapper = new UBILoanRecoveryMasterResultsetMapper();
            UBILoanRecoveryMasterForm masterForm = mapper.mapResultset(rs);
            return masterForm;
        } catch (Exception e) {
            logger.error("" + MyException.getExceptionLog(e));
            return null;
        }
    }

    public String getLoanAccounts(String recoveryId, String recoveryType) {
        String accoutns = "";
        String query = "";
        try {

            if (recoveryType.equalsIgnoreCase("I")) {
                return recoveryId;
            } else if (recoveryType.equalsIgnoreCase("G")) {
                query = "select LoanAcNo From LoanPreacquisition a, LoanOrigination b where a.ApplicationId=b.ApplicationId and (a.GroupId='" + recoveryId + "' or b.LoanAcNo='" + recoveryId + "')";
            }
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            for (HashMap map : list) {
                accoutns += "'" + map.get("LoanAcNo") + "'" + ",";
            }
            accoutns = accoutns.substring(0, accoutns.length() - 1);
            return accoutns;
        } catch (Exception e) {
            logger.error("" + MyException.getExceptionLog(e));
            return null;
        }
    }

    /*
     public long saveTransaction(UBILoanRecoveryTxnForm txnForm) {
     try {
     long transID = insertTxnDetails("0", String.valueOf(txnForm.getBcoId()), DateTimeUtil.getDateTimeMillisec(), Float.valueOf(txnForm.getTotalTransAmount()), Constants.UBI_LOAN_RECOVERY, txnForm.getRecoveryId(), "UBI", "Success", txnForm.getChannel(), "", "");
     logger.info("transID:" + transID);
     return transID;
     } catch (Exception e) {
     logger.error("Ex in saveTransaction:" + MyException.getExceptionLog(e));
     reason = "Unable to save transaction details";
     return 0;
     }
     }

     public boolean saveLoanRecoverySummary(UBILoanRecoveryTxnForm transForm) {

     TransactionDao tDao = null;
     long transId = 0;
     String recoveryingLoans = "";
     try {
     String query = "";
     transId = Long.valueOf(transForm.getTransId());
     boolean insertFlag = false;


     List<UBILoanRecoveryForm> loansList = transForm.getLoanRecoveryTxnList();
     if (loansList == null || loansList.isEmpty()) {
     reason = "Invalid Recovery details";
     return false;
     }
     tDao = new TransactionDao();
     for (UBILoanRecoveryForm loanForm : loansList) {
     recoveryingLoans += loanForm.getLoanRefNo() + ",";
     query = "insert into UBILoanRecoverySummary(LoanRefNo,Trans_ID,Trans_Amount,Trans_Status,UpdateDatetime,Remarks) values (" + loanForm.getLoanRefNo() + "," + transId + "," + loanForm.getTransAmount() + ",'Success','" + DateTimeUtil.getDateTime() + "','')";
     int rslt = tDao.executeUpdate(query);
     if (rslt > 0) {
     insertFlag = true;
     }
     if (!insertFlag) {
     break;
     }
     }
     recoveryingLoans = recoveryingLoans.substring(0, recoveryingLoans.length() - 1);
     logger.info("recoverd Loans Ref Nos:" + recoveryingLoans);
     if (!insertFlag) {
     updateRecoverySummary(transId, "Fail", "All loans are not able to be saved");
     reason = "Recovery summary not saved";
     return false;
     } else {
     updateRecoveryMaster(recoveryingLoans, "Y");
     return true;
     }

     } catch (Exception e) {
     logger.error("Ex in isBODDone:" + MyException.getExceptionLog(e));
     updateRecoverySummary(transId, "Fail", "Unable to save all loans");
     reason = "Unable to save loan recovery summary";
     return false;
     }
     }
     */
    /*   public boolean updateRecoverySummary(long transId, String transStatus, String remarks) {
     try {
     String query = "update UBILoanRecoverySummary set Trans_Status='" + transStatus + "',Remarks='" + remarks + "' where Trans_ID=" + transId;
     int rslt = executeUpdate(query);
     if (rslt == 0) {
     return false;
     } else {
     return true;
     }
     } catch (Exception e) {
     logger.error("Ex in clearRecoverySummary:" + MyException.getExceptionLog(e));
     return false;
     }
     }
     */
    public boolean updateRecoveryMaster(String recoveredLoans, String status) {
        try {

            String query = "update UBILoanRecoveryMaster set RecoveryStatus='" + status + "' where LoanRefNo in (" + recoveredLoans + ")";

            int rslt = executeUpdate(query);
            if (rslt == 0) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Ex in updateRecoveryMaster:" + MyException.getExceptionLog(e));
            return false;
        }
    }

    public String getBankCustomerId(String loanAcNo) {
        String customerId = null;
        try {
            String query = "select BankCustomerId from LoanOrigination where LoanAcNo='" + loanAcNo + "'";
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Bank customer id not found for " + loanAcNo;
                return null;
            }
            customerId = (String) list.get(0).get("BankCustomerId");
            return customerId;

        } catch (Exception e) {
            logger.error("" + MyException.getExceptionLog(e));
            reason = "Unable to find Bank customer id in Loan origination Data";
            return null;
        }
    }

    public UBILoanRecoveryTxnForm getTransactionReport(int bcoId, String transDate) {
        try {
            String query = "select  Trans_ID,SysTraceAuditNo,Trans_Amount,Trans_DateTime,Trans_Status,CusMobileNo,channel,SP_Trans_ID,Subscriber_Id,(select top 1 AccountName from UBILoanRecoveryMaster where AccountNo=t.CusMobileNo) CusName,(select BCO_Name From BCO_Profile where BCO_ID=t.BCO_ID ) BcoName, (select Branch_Name From BCO_Profile where BCO_ID=t.BCO_ID) BcoBranch,(select TerminalID From BCO_Profile where BCO_ID=t.BCO_ID) TerminalId from transaction_details t where BCO_ID=" + bcoId + " and Trans_Type='" + Constants.UBI_LOAN_RECOVERY + "' and left(Trans_DateTime,8)='" + transDate + "' order by 1 desc";
            List<HashMap> list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "No data found";
                return null;
            }

            UBILoanRecoveryTxnForm txnForm = new UBILoanRecoveryTxnForm();
            List<UBILoanRecoveryForm> loanList = new ArrayList<UBILoanRecoveryForm>();
            DecimalFormat df2 = new DecimalFormat(".##");
            double amount = 0;
            String status = null;
            for (HashMap map : list) {
                UBILoanRecoveryForm loanForm = new UBILoanRecoveryForm();
                loanForm.setTransId(String.valueOf((Long) map.get("Trans_ID")));
                loanForm.setBcoName((String) map.get("BcoName"));
                loanForm.setBcoID(String.valueOf(bcoId));
                loanForm.setBranch((String) map.get("BcoBranch"));
                loanForm.setServiceType(("LoanRecovery"));
                loanForm.setTerminalId((String) map.get("TerminalId"));
                loanForm.setLoanAcNo((String) map.get("CusMobileNo"));
                loanForm.setCusName((String) map.get("CusName"));
                loanForm.setStan(String.valueOf((Long) map.get("SysTraceAuditNo")));
                loanForm.setRrn((String) map.get("SP_Trans_ID"));
                loanForm.setTransDatetime((String) map.get("Trans_DateTime"));
                amount = ((BigDecimal) map.get("Trans_Amount")).doubleValue();
                loanForm.setTransAmount(String.valueOf(df2.format(amount)));
                loanForm.setLoanRefNo((String) map.get("Subscriber_Id"));
                status = (String) map.get("Trans_Status");
                if (status.equalsIgnoreCase("Success")) {
                    loanForm.setStatus("00");
                } else {
                    loanForm.setStatus("S5");
                }
                loanForm.setReason(status);

                loanList.add(loanForm);
            }
            txnForm.setLoanRecoveryTxnList(loanList);
            return txnForm;

        } catch (Exception e) {
            logger.error("" + MyException.getExceptionLog(e));
            reason = "Unable to find Bank customer id in Loan origination Data";
            return null;
        }
    }

    public long saveTransactionDetails(String stan, int bcoId, float transAmt, String serviceType, String cusMobile, String loanRefNo, String transStatus, String remarks, String rrn, String channel) {
        try {
            String ucid = DateTimeUtil.getDateTimeMillisec();
            String serviceProvider = "UBI";
            Connection con = getConnection1();
            String query = "insert into transaction_details(SysTraceAuditNo,Trans_Type,BCO_ID,Trans_Amount,Trans_DateTime,Capture_Date,Trans_Status,ucid,Service_Provider_name,CusMobileNo,Subscriber_Id,channel,Remarks,SP_Trans_ID) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pstmt = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, stan);
            pstmt.setString(2, serviceType);
            pstmt.setLong(3, bcoId);
            pstmt.setFloat(4, transAmt);
            pstmt.setString(5, DateTimeUtil.getDateTime());
            pstmt.setString(6, DateTimeUtil.getDateTime());
            pstmt.setString(7, transStatus);
            pstmt.setString(8, ucid);
            pstmt.setString(9, serviceProvider);
            pstmt.setString(10, cusMobile);
            pstmt.setString(11, loanRefNo);
            pstmt.setString(12, channel);
            pstmt.setString(13, remarks);
            pstmt.setString(14, rrn);

            int rslt = pstmt.executeUpdate();
            logger.info("Updated records:" + rslt);
            if (rslt == 0) {
                reason = "Transaction details not saved";
                return 0;
            }
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                long transId = rs.getLong(1);
                logger.info("Transid:" + transId);
                return transId;
            } else {
                reason = "Unable to get transid";
                return 0;
            }


        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unable to save transaction details";
            return 0;
        }
    }
}
