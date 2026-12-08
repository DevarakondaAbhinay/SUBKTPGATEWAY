/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.forms.SubkConfForm;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author suresh
 */
public class FINO_DMT_Dao extends TransactionDao {

    public long insertTxnDetails(String stan, String bcoID, String ucid, float transAmt, String transType, String cusMobile,
            String bcoBank, String transStatus, String channel, String authType, String remarks) {
        logger.info("Storing Transaction details");
        long transID = 0;
        try {
            String transDateTime = ucid.substring(0, 14);
            CallableStatement cstmt = getCallableStatement("exec TRANSACTION_DTLS_INSERT_PROC ?,?,?,?,?,?,?,?,?,?,?,?,?,?");
            logger.info("TRANSACTION_DTLS_INSERT_PROC parameters:");
            logger.info("stan:" + stan);
            logger.info("bcoID:" + bcoID);
            logger.info("ucid:" + ucid);
            logger.info("transAmt:" + transAmt);
            logger.info("transDateTime:" + transDateTime);
            logger.info("captureDateTime:" + transDateTime);
            logger.info("Trans_Type:" + transType);
            logger.info("transStatus:" + transStatus);
            logger.info("cusMobile:" + cusMobile);
            logger.info("bcoBank:" + bcoBank);
            logger.info("Channel:" + channel);
            logger.info("AuthType:" + authType);
            logger.info("Remarks:" + remarks);

            cstmt.setString(1, stan);
            cstmt.setString(2, bcoID);
            cstmt.setString(3, ucid);
            cstmt.setFloat(4, (transAmt));
            cstmt.setString(5, transDateTime);
            cstmt.setString(6, transDateTime);
            cstmt.setString(7, transType);
            cstmt.setString(8, transStatus);
            cstmt.setString(9, cusMobile);
            cstmt.setString(10, bcoBank);
            cstmt.setString(11, channel);
            cstmt.setString(12, authType);
            cstmt.setString(13, remarks);
            cstmt.registerOutParameter(14, java.sql.Types.BIGINT);
            int rslt = cstmt.executeUpdate();
            if (rslt > 0) {
                transID = cstmt.getLong(14);
            }
            logger.info("transID:" + transID);
            return transID;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception occured while inserting details:" + e.getMessage());
            reason = "Unable to process";
            return transID;
        }
    }

    public long storeTxnDetailsUpdateFloat(String stan, String bcoID, String ucid, String transAmt, String serviceType, String cusMobile, String bcoBank, String transType) {
        this.logger.info("Storing Transaction details");
        long transID = 0L;
        String status = null;
        try {
            String transDateTime = ucid.substring(0, 14);
            PreparedStatement pstmt = getPrepareStatement("exec TRANSACTION_INSERT_FLOAT_UPDATE ?,?,?,?,?,?,?,?,?,?,?,?,?,?");
            this.logger.info("TRANSACTION_INSERT_FLOAT_UPDATE parameters:");
            this.logger.info("stan:" + stan);
            this.logger.info("bcoID:" + bcoID);
            this.logger.info("ucid:" + ucid);
            this.logger.info("transAmt:" + transAmt);
            this.logger.info("transDateTime:" + transDateTime);
            this.logger.info("serviceType:" + serviceType);
            this.logger.info("cusMobile:" + cusMobile);
            this.logger.info("bcoBank:" + bcoBank);
            this.logger.info("TransType:" + transType);
            this.logger.info("Float Flag:INC");

            pstmt.setString(1, stan);
            pstmt.setString(2, bcoID);
            pstmt.setString(3, ucid);
            pstmt.setFloat(4, Float.parseFloat(transAmt));
            pstmt.setString(5, transDateTime);
            pstmt.setString(6, transDateTime);
            pstmt.setString(7, serviceType);
            pstmt.setString(8, "SUCCESS");
            pstmt.setString(9, cusMobile);
            pstmt.setString(10, "IIMPS");
            pstmt.setString(11, "GPRS");
            pstmt.setString(12, "FP");
            pstmt.setString(13, null);
            pstmt.setString(14, "DEC");

            ResultSet rs = pstmt.executeQuery();
            this.logger.info("ResultSet:" + rs);

            while (rs.next()) {
                status = rs.getString("STATUS");
                this.reason = rs.getString("REASON");
                transID = Long.valueOf(rs.getString("TRANSID")).longValue();
            }

            this.logger.info("reason:" + this.reason);
            this.logger.info("transID:" + transID);

            return transID;
        } catch (Exception e) {
            e.printStackTrace();
            this.logger.error("Exception occured while inserting details:" + e.getMessage());
            this.reason = "Unable to process";
        }
        return transID;
    }

    @Override
    public boolean updateTransactionStatus(long transID, String transStatus, String remarks) {
        try {
            String query = "update transaction_details set Trans_Status='" + transStatus + "',Remarks='" + remarks + "' where trans_id=" + transID;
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

    public boolean saveCommissionCharges(double subk_Comm, double sp_Comm, float agent_CommAmt, long transID) {
        try {
            String query = "update transaction_details set Subk_Comm='" + subk_Comm + "',SP_Comm='" + sp_Comm + "',COMM_AMT='" + agent_CommAmt + "'where trans_id=" + transID;
//            String query = "insert into transaction_details(Subk_Comm,SP_Comm,COMM_AMT) values "
//                    + "('" + subk_Comm + "','" + sp_Comm + "','" + agent_CommAmt + "')";
            logger.info("Query:" + query);
            logger.debug(query);
            int rst = executeUpdate(query);
            if (rst == 0) {
                reason = "Unble to save CommissionCharges";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return false;
        }
    }

}
