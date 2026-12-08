/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.AEPS_TransactionForm;
import com.subk.util.DateTimeUtil;
import com.uniphore.forms.TransactionDetailsForm;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class PDS_AEPS_Dao extends TransactionDao {

    private String errorCode;

    public String getErrorCode() {
        return errorCode;
    }

    public long saveTransactionDetails(String stan, int bcoId, float transAmt, String serviceType, String cusMobile, String transStatus, String remarks, String subkRRN, String nicRRN, String channel, String serviceProvider) {
        try {
            String ucid = DateTimeUtil.getDateTimeMillisec();
            Connection con = getConnection1();
            String query = "insert into transaction_details(SysTraceAuditNo,Trans_Type,BCO_ID,Trans_Amount,Trans_DateTime,Capture_Date,Trans_Status,ucid,Service_Provider_name,CusMobileNo,channel,Remarks,SP_Trans_ID,Auth_Type,Subk_RRN) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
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
            pstmt.setString(11, channel);
            pstmt.setString(12, remarks);
            pstmt.setString(13, nicRRN);
            pstmt.setString(14, null);
            pstmt.setString(15, subkRRN);
            int rslt = pstmt.executeUpdate();
            logger.info("Updated records:" + rslt);
            if (rslt == 0) {
                errorCode = "R5";
                reason = "Transaction details not saved";
                return 0;
            }
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                long transId = rs.getLong(1);
                logger.info("Transid:" + transId);
                return transId;
            } else {
                errorCode = "R5";
                reason = "Unable to get transid";
                return 0;
            }


        } catch (Exception e) {
            errorCode = "R5";
            logger.error("Exception:" + e.getMessage());
            reason = "Unable to save transaction details";
            return 0;
        }
    }

    public TransactionDetailsForm getNICRRNTransDetails(String rrnNIC) {
        String query = "select Trans_ID,SysTraceAuditNo,Trans_Type,Trans_Status,Trans_DateTime,CusMobileNo,Subk_RRN from transaction_details where SP_Trans_ID='" + rrnNIC + "'";
        List<HashMap> list = executeRawQuery(query);

        if (list == null || list.isEmpty()) {
            return null;
        }
        TransactionDetailsForm tForm = new TransactionDetailsForm();
        HashMap map = list.get(0);

        tForm.setTransType((String) map.get("Trans_Type"));
        tForm.setTransStatus((String) map.get("Trans_Status"));
        tForm.setStan((Long) map.get("SysTraceAuditNo"));
        tForm.setSubkRRN((String) map.get("Subk_RRN"));
        tForm.setTransID((Long) map.get("Trans_ID"));
        return tForm;

    }

    public String getShopNo(int bcoId) {
        try {
            String query = "select PDS_ShopNo From BCO_Profile where bco_id=" + bcoId;
            this.logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap ht = (HashMap) list.get(0);
            return (String) ht.get("PDS_ShopNo");
        } catch (Exception e) {
            this.logger.error(e.getMessage());
        }
        return null;
    }
}
