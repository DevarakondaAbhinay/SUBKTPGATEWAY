/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.PaypointMTBenificiaryForm;
import com.subk.form.PaypointMTForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author Ramakrishna
 */
public class PaypointMTDao extends TransactionDao {

    public Long saveTransactionDetails(int bcoId, int transAmt, String serviceType, String cusMobile, float commAmount, String transStatus, String remarks, float subkComm, float serviceProviderComm) {
        try {
            String ucid = DateTimeUtil.getDateTimeMillisec();
            String serviceProvider = "EKO";
            String channel = "GPRS";
            Connection con = getConnection1();
            String query = "insert into transaction_details(SysTraceAuditNo,Trans_Type,BCO_ID,Trans_Amount,Trans_DateTime,Capture_Date,Trans_Status,ucid,Service_Provider_name,CusMobileNo,COMM_AMT,channel,Remarks,Subk_Comm,SP_Comm) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pstmt = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, "0");
            pstmt.setString(2, serviceType);
            pstmt.setLong(3, bcoId);
            pstmt.setInt(4, transAmt);
            pstmt.setString(5, DateTimeUtil.getDateTime());
            pstmt.setString(6, DateTimeUtil.getDateTime());
            pstmt.setString(7, transStatus);
            pstmt.setString(8, ucid);
            pstmt.setString(9, serviceProvider);
            pstmt.setString(10, cusMobile);
            pstmt.setFloat(11, commAmount);
            pstmt.setString(12, channel);
            pstmt.setString(13, remarks);
            pstmt.setFloat(14, subkComm);
            pstmt.setFloat(15, serviceProviderComm);

            int rslt = pstmt.executeUpdate();
            logger.info("Updated records:" + rslt);
            if (rslt == 0) {
                reason = "Transaction details not saved";
                return null;
            }
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                long transId = rs.getLong(1);
                logger.info("Transid:" + transId);
                return transId;
            } else {
                reason = "Unable to get transid";
                return null;
            }


        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unable to save transaction details";
            return null;
        }
    }

    public boolean updateBcoFloat(int bcoID, String floatFlag, float transAmt, long transID, String remarks) {
        String paymentUpdateFlag = "No";
        String mode = null;
        String cheque = null;
        String depositedbank = null;
        String cash = null;
        return super.updateBcoFloat(bcoID, floatFlag, transAmt, paymentUpdateFlag, transID, remarks, mode, cheque, depositedbank, cash);
    }

    public boolean savePaypointRequestAudit(PaypointMTForm pForm) {
        try {
            String dateTime = DateTimeUtil.getDateTime();

            String query = "Insert into PaypointMTRequestAudit(RefNo,ServiceType,TransDatetime,CusMobileNo,SubKTransId,SPTransId,Amount,TransMode,CusTitle,CusName,CusDOB,BankName,BranchName,City,District,State,BenName,BenMobile,BenBankName,BenBranchName,BenBankAccNo,BenIFSCCode,BenStatus,ChangeStatus) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);


            pstmt.setString(1, pForm.getRefNo());
            pstmt.setString(2, pForm.getServiceType());
            pstmt.setString(3, dateTime);
            pstmt.setString(4, pForm.getCusMobileNo());
            pstmt.setString(5, pForm.getTransId());
            pstmt.setString(6, pForm.getSpTransId());
            pstmt.setString(7, pForm.getAmount());
            pstmt.setString(8, pForm.getTransMode());
            pstmt.setString(9, pForm.getCusTitle());
            pstmt.setString(10, pForm.getCusName());
            pstmt.setString(11, pForm.getCusDOB());
            pstmt.setString(12, pForm.getBankName());
            pstmt.setString(13, pForm.getBranchName());
            pstmt.setString(14, pForm.getCity());
            pstmt.setString(15, pForm.getDistrict());
            pstmt.setString(16, pForm.getState());


            String benName = null;
            String benMobile = null;
            String benBankName = null;
            String benBankAccNo = null;
            String benIFSCCode = null;
            String benBranchName = null;
            String benStatus = null;
            String changeStatus = null;

            PaypointMTBenificiaryForm benForm = pForm.getBenificiaryForm();

            if (benForm != null) {
                benName = benForm.getBenName();
                benMobile = benForm.getBenMobile();
                benBankName = benForm.getBenBankName();
                benBankAccNo = benForm.getBenBankAccNo();
                benIFSCCode = benForm.getBenIFSCCode();
                benBranchName = benForm.getBenStatus();
                changeStatus = benForm.getChangeStatus();
            }

            pstmt.setString(17, benName);
            pstmt.setString(18, benMobile);
            pstmt.setString(19, benBankName);
            pstmt.setString(20, benBranchName);
            pstmt.setString(21, benBankAccNo);
            pstmt.setString(22, benIFSCCode);
            pstmt.setString(23, benStatus);
            pstmt.setString(24, changeStatus);






            int rslt = pstmt.executeUpdate();
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                reason = "PaypointMT request details not saved";
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in savePaypointRequestAudit:" + MyException.getExceptionLog(e));
            reason = "Unable to savePaypointRequestAudit";
            return false;
        }
    }

    public boolean savePaypointResponseAudit(PaypointMTForm pForm) {
        try {

            String query = "insert into PaypointMTResponseAudit(RefNo,Status,ErrorNo,ErrorDesc,SubKTransId,SPTransId,Amount,CusMobileNo,CusName,CardStatus,NEFTCharge,ServiceFee,ServiceTax,TransCharge) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            logger.debug(query);
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, pForm.getRefNo());
            pstmt.setString(2, pForm.getStatus());
            pstmt.setString(3, pForm.getErrorNo());
            pstmt.setString(4, pForm.getErrorDesc());
            pstmt.setString(5, pForm.getTransId());
            pstmt.setString(6, pForm.getSpTransId());
            pstmt.setString(7, pForm.getAmount());
            pstmt.setString(8, pForm.getCusMobileNo());
            pstmt.setString(9, pForm.getCusName());
            pstmt.setString(10, pForm.getCardStatus());
            pstmt.setString(11, pForm.getNeftCharge());
            pstmt.setString(12, pForm.getServiceFee());
            pstmt.setString(13, pForm.getServiceTax());
            pstmt.setString(14, pForm.getTransCharge());

            int rslt = pstmt.executeUpdate();
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                reason = "PaypointMT response details not saved";
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in savePaypointResponseAudit:" + MyException.getExceptionLog(e));
            reason = "Unable to savePaypointResponseAudit";
            return false;
        }
    }

   public boolean updateTransactionStatus(long transID, String spTransId, String transStatus, String remarks) {
        try {
            String query = "update transaction_details set Trans_Status='" + transStatus + "',SP_Trans_ID='" + spTransId + "', Remarks='" + remarks + "' where trans_id=" + transID;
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
}
