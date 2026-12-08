/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.PaypointForm;
import com.subk.form.PaypointPreviousTxnsResponse;
import com.subk.form.PaypointTxns;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class PaypointDao extends TransactionDao {

    public Long saveTransactionDetails(int bcoId, int transAmt, String serviceType, String cusMobile, String operatorCode, String transStatus, String remarks) {
        try {
            String ucid = DateTimeUtil.getDateTimeMillisec();
            String serviceProvider = "Paypoint";
            String channel = "GPRS";
            Connection con = getConnection1();
            String query = "insert into transaction_details(SysTraceAuditNo,Trans_Type,BCO_ID,Trans_Amount,Trans_DateTime,Capture_Date,Trans_Status,ucid,Service_Provider_name,CusMobileNo,Optr_Code,channel,Remarks) values (?,?,?,?,?,?,?,?,?,?,?,?,?)";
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
            pstmt.setString(11, operatorCode);
            pstmt.setString(12, channel);
            pstmt.setString(13, remarks);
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


//            CallableStatement csmt = con.prepareCall("{ call spTransaction_InsertTransaction(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
//
//            csmt.setString(1, serviceType);
//            csmt.setString(2, bcoMobile);
//            csmt.setString(3, String.valueOf(transAmt));
//            csmt.setString(4, ucid);
//            csmt.setString(6, channel);
//
//            csmt.setString(5, cusMobile);
//            csmt.setString(7, "");
//
//
//            csmt.setString(8, null);
//            csmt.setString(9, operatorCode);
//            csmt.setString(10, "");
//            csmt.registerOutParameter(11, java.sql.Types.VARCHAR);
//            csmt.registerOutParameter(12, java.sql.Types.VARCHAR);
//            csmt.registerOutParameter(13, java.sql.Types.VARCHAR);
//            csmt.registerOutParameter(14, java.sql.Types.VARCHAR);
//            csmt.executeUpdate();
//            // Retreving values
//            String status = csmt.getString(11);
//            reason = csmt.getString(12);
//            String transId = csmt.getString(13);
//            String insTxnsDateTime = csmt.getString(14);
//            logger.info("status:" + status);
//            logger.info("reason:" + reason);
//            logger.info("transId:" + transId);
//
//            if("success".equalsIgnoreCase(status)){
//                return Long.valueOf(transId);
//            }else
//                return null;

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

    public boolean savePaypointRequestAudit(long TransId, String customerId, String amount, String operatorCode) {
        try {
            String dateTime = DateTimeUtil.getDateTime();

            String query = "insert into PaypointRequestResponseAudit(Subk_TransId,CustomerId,Amount,OperatorCode,Trans_Datetime) values (?,?,?,?,?)";
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setLong(1, TransId);
            pstmt.setString(2, customerId);
            pstmt.setString(3, amount);
            pstmt.setString(4, operatorCode);
            pstmt.setString(5, dateTime);
            int rslt = pstmt.executeUpdate();
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                reason = "Paypoint request details not saved";
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in savePaypointRequestAudit:" + MyException.getExceptionLog(e));
            reason = "Unable to savePaypointRequestAudit";
            return false;
        }
    }
    
    
      public boolean updatePaypointResponseAudit(long TransId, String paypointTransId, String respCode, String respMessage) {
        try {
            String dateTime = DateTimeUtil.getDateTime();

            String query = "update PaypointRequestResponseAudit set Updated_Datetime=?,Paypoint_TransId=?,ResponseCode=?,ResponseMessage=? where Subk_TransId=?";
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, dateTime);
            pstmt.setString(2, paypointTransId);
            pstmt.setString(3, respCode);
            pstmt.setString(4, respMessage);
            pstmt.setLong(5, TransId);
            int rslt = pstmt.executeUpdate();
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                reason = "Paypoint response details not updated";
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in updatePaypointResponseAudit:" + MyException.getExceptionLog(e));
            reason = "Unable to updatePaypointResponseAudit";
            return false;
        }
    }
     
      public PaypointForm getRequestDetails(String transId){
          
          PaypointForm pForm = null;
        try {
            String query = "select Subk_TransId,CustomerId,Amount,OperatorCode,Trans_Datetime,Updated_Datetime,Paypoint_TransId,ResponseCode,ResponseMessage From PaypointRequestResponseAudit where Subk_TransId='"+transId+"'";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            pForm = new PaypointForm();
            HashMap map = (HashMap) list.get(0);
            pForm.setTransId(transId);
            
            pForm.setCustomerId((String)map.get("CustomerId"));
            pForm.setAmount((String)map.get("Amount"));
            pForm.setOperatorCode((String)map.get("OperatorCode"));
            pForm.setPaypointTransId((String)map.get("Paypoint_TransId"));
            pForm.setStatus((String)map.get("ResponseCode"));
            pForm.setReason((String)map.get("ResponseMessage"));
            return pForm;
        } catch (Exception e) {
            reason="Unable to get Transaction request details";
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    
          
          
          
      }
      
    public PaypointPreviousTxnsResponse getPaypointTxns(int bcoId,String statusType) {
        PaypointPreviousTxnsResponse paypointPreviousTxnsResponse = new PaypointPreviousTxnsResponse();
        List<PaypointTxns> paypointTxnsList = new ArrayList<>();
        PaypointForm pForm = null;
        try {
            String query = "select BCO_ID,Trans_Amount,Trans_DateTime,Service_Provider_name,CusMobileNo,Remarks,Trans_ID,Optr_Code from Transaction_details where Service_Provider_name='Paypoint' and Trans_Status='"+statusType+"' and BCO_ID=" + bcoId;
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                paypointPreviousTxnsResponse.setStatus("PP07");
                reason = "No records found";
                paypointPreviousTxnsResponse.setReason(reason);
                return paypointPreviousTxnsResponse;
            }
            for (int i = 0; i < list.size(); i++) {
                PaypointTxns paypointTxns = new PaypointTxns();
                HashMap map = (HashMap) list.get(i);
                paypointTxns.setBcoId((Long) map.get("BCO_ID"));
                paypointTxns.setCustMobileNo((String) map.get("CusMobileNo"));
                paypointTxns.setOptrCode((String) map.get("Optr_Code"));
                paypointTxns.setRemarks((String) map.get("Remarks"));
                paypointTxns.setServiceProvider((String) map.get("Service_Provider_name"));
                BigDecimal b = ((BigDecimal)map.get("Trans_Amount"));
                paypointTxns.setTransAmount(b.toString());
                paypointTxns.setTransDateTime((String) map.get("Trans_DateTime"));
                paypointTxns.setTransId((Long) map.get("Trans_ID"));
                paypointTxnsList.add(paypointTxns);
            }
            paypointPreviousTxnsResponse.setTopupTxns(paypointTxnsList);

            return paypointPreviousTxnsResponse;
        } catch (Exception e) {
            paypointPreviousTxnsResponse.setStatus("PP06");
            reason = "Unable to get Paypoint txns Details";
            paypointPreviousTxnsResponse.setReason(reason);

            logger.error("Ex:" + e.getMessage());
            return paypointPreviousTxnsResponse;
        }

    }
}
