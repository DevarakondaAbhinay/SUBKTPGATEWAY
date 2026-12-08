/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.DateTimeUtil;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class FS_TransactionDao extends TransactionDao {

    String transDateTime = "";
    String transID = "0";
    String status;

    public String getStatus() {
        return status;
    }

    public String getTransDateTime() {
        return transDateTime;
    }

    public String getTransID() {
        return transID;
    }

    public boolean storeTxnDetails(int fsID, long bcoID, float transAmt, String fsFloatFlag, String bcoFloatFlag, String serType, String ucid) {

        String pro = "{call pro_FS_BCO_FloatManagement(?,?,?,?,?,?,?,?,?,?,?)}";
        logger.info("storing Txn Details");
        logger.info("fsID:" + fsID);
        logger.info("bcoID:" + bcoID);
        logger.info("transAmt:" + transAmt);
        logger.info("fsFloatFlag:" + fsFloatFlag);
        logger.info("bcoFloatFlag:" + bcoFloatFlag);
        logger.info("TransType:" + serType);
        logger.info("ucid:" + ucid);
        CallableStatement cstmt = null;
        try {
            cstmt = getCallableStatement(pro);
            cstmt.setInt(1, fsID);
            cstmt.setLong(2, bcoID);
            cstmt.setFloat(3, transAmt);
            cstmt.setString(4, fsFloatFlag);
            cstmt.setString(5, bcoFloatFlag);
            cstmt.setString(6, serType);
            cstmt.setString(7, ucid);
            cstmt.registerOutParameter(8, java.sql.Types.VARCHAR);
            cstmt.registerOutParameter(9, java.sql.Types.VARCHAR);
            cstmt.registerOutParameter(10, java.sql.Types.VARCHAR);
            cstmt.registerOutParameter(11, java.sql.Types.VARCHAR);
            cstmt.execute();
            status = cstmt.getString(8);
            reason = cstmt.getString(9);
            transID = cstmt.getString(10);
            transDateTime = cstmt.getString(11);
            logger.info("Response details");
            logger.info("status:" + status);
            logger.info("reason:" + reason);
            logger.info("transID:" + transID);
            logger.info("transDateTime:" + transDateTime);
            return true;
        } catch (Exception e) {
            reason = "Unable to process the request";
            logger.error("Unable to store txn details :" + e.getMessage());
            return false;
        }
    }

    public String findListOfServicesMappedFS(int empID) throws Exception {
        logger.info("Finding list of services mapped to EmpID:" + empID);
        String servicesList = "";
        String SPsql = "EXEC pro_FSListOfServices ?";   // for stored proc taking 1 parameter        
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = getPrepareStatement(SPsql);
            pst.setEscapeProcessing(true);
            pst.setInt(1, empID);
            rs = pst.executeQuery();
            while (rs.next()) {
                String service_status = rs.getString("Serivce_Status");
                if (service_status.equalsIgnoreCase("UP")) {
                    servicesList += rs.getString("Service_Ref") + "|1|#";
                } else {
                    servicesList += rs.getString("Service_Ref") + "|0|" + rs.getString("Reason") + "#";
                }
            }
        } catch (SQLException ex) {
            logger.error("EX:" + ex.getMessage());
            return null;
        }
        logger.info("services mapped to FS:" + servicesList);
        return servicesList;
    }

    public String findListOfBcsMappedToFS(int empID) throws Exception {
        logger.info("Finding list of Bcs Mapped to FS:" + empID);
        String SPsql = "EXEC pro_BCOsMappedToFS ?";   // for stored proc taking 1 parameter        
        PreparedStatement pst = null;
        ResultSet rs = null;
        String bcoIDs = "";
        try {
            pst = getPrepareStatement(SPsql);
            pst.setEscapeProcessing(true);
            pst.setInt(1, empID);
            rs = pst.executeQuery();
            while (rs.next()) {
                bcoIDs += rs.getString("BCO_ID") + "|";
            }
        } catch (SQLException ex) {
            logger.error("Ex:" + ex.getMessage());
            return null;
        }
        logger.info("BcoIDs :" + bcoIDs);
        return bcoIDs;
    }

    public String getLast5Txns(int fsID) {
        logger.info("Last 5 txns for FS id:" + fsID);
        String details = "";
        try {
            String query = "select td.Trans_ID,td.Trans_Type,td.FS_ID,td.Trans_Amount,td.Trans_DateTime,td.BCO_ID,bp.BCO_MobileNo,bp.BCO_Name,fa.CurrentFloat_Amount,fa.PreviousFloat_Amount  from (SELECT top 5 Trans_ID,Trans_Type,FS_ID,Trans_Amount,Trans_datetime,BCO_ID FROM FS_TRANSACTION_DETAILS where FS_ID=" + fsID + " and Trans_Status='SUCCESS' order by Trans_DateTime desc) td  inner join BCO_Profile bp on td.bco_id=bp.bco_id inner join float_audit fa on td.trans_id=fa.trans_id";
            logger.info("Query:" + query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                details += map.get("Trans_ID") + "|"
                        + map.get("Trans_Type") + "|"
                        + map.get("Trans_Amount") + "|"
                        + map.get("Trans_DateTime") + "|"
                        + map.get("BCO_ID") + "|"
                        + map.get("BCO_MobileNo") + "|"
                        + map.get("BCO_Name") + "|"
                        + map.get("CurrentFloat_Amount") + "|"
                        + map.get("PreviousFloat_Amount") + "#";
            }
            logger.info("Details:" + details);
            return details;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public long saveTxnDetails(String transType, int fsID, float transAmt, String transStatus, String serviceProvider, int bcoID, String authType, String remarks, Float commAmt) {

        logger.info("storing Txn Details");
        logger.info("fsID:" + fsID);
        logger.info("bcoID:" + bcoID);
        logger.info("transAmt:" + transAmt);
        logger.info("TransType:" + transType);
//        logger.info("ucid:" + ucid);
        String ucid = DateTimeUtil.getDateTimeMillisec();
        String transDatetime = DateTimeUtil.getDateTime();
        try {
            String query = "Insert into FS_Transaction_details(Trans_Type,FS_ID,Service_Provider_name,BCO_ID,Trans_Amount,Trans_DateTime,Capture_Date,Trans_Status,UCID,Auth_Type,Remarks,COMM_AMT) "
                    + "values ('" + transType + "'," + fsID + ",'" + serviceProvider + "'," + bcoID + "," + transAmt + ",'" + transDatetime + "','" + transDatetime + "','" + transStatus + "','" + ucid + "','" + authType + "','" + remarks + "'," + commAmt + ")";
           logger.info(query);
            Connection con = getConnection1();
//            PreparedStatement psmt = con.prepareStatement(query);
//            psmt.setString(1, transType);
//            psmt.setInt(2, fsID);
//            psmt.setString(3, serviceProvider);
//            psmt.setInt(4, bcoID);
//            psmt.setFloat(5, transAmt);
//            psmt.setString(6, transDatetime);
//            psmt.setString(7, transDatetime);
//            psmt.setString(8, transStatus);
//            psmt.setString(9, ucid);
//            psmt.setString(10, authType);
//            psmt.setString(11, remarks);
//            psmt.setFloat(12, commAmt);
            statement1=con.createStatement();

            long returnID = statement1.executeUpdate(query);

            if (returnID == 0) {
                return returnID;
            }
            ResultSet rs = statement1.executeQuery("select @@IDENTITY");
            System.out.println("RS:" + rs);
            while (rs.next()) {
                returnID = rs.getLong(1);
                logger.info("Identity:" + returnID);
            }
            logger.info("Return Value:" + returnID);
            return returnID;
        } catch (Exception e) {
            reason = "Unable to process the request";
            logger.error("Unable to store txn details :" + e.getMessage());
            return 0;
        }
    }
}
