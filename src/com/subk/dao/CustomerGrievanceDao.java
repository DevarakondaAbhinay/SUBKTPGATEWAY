/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.ANMCollectionForm;
import com.subk.form.ANMDataField;
import com.subk.util.DateTimeUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author suresh
 */
public class CustomerGrievanceDao extends TransactionDao {

    public String getGrievanceTypes() {
        try {
            String query = "select Department_Name from Customer_Grievance_Type_Master where status='Active'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            String res = "";
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                res += (String) map.get("Department_Name") + "|";
            }
            return res.substring(0, res.length() - 1).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean saveGrievanceCollections(int bcoId, String grievanceType, String grievanceRemarks, String submissionDateTime) {
        Connection con = null;
        PreparedStatement pstmt = null;
        long bcId = 0l;
        try {
            String query = "Insert into Customer_Grievance_Collection(BCO_ID,Type,Grievance,Datetime,Status) values (?,?,?,?,?)";

            con = getConnection1();

            pstmt = con.prepareStatement(query);

            pstmt.setString(1, String.valueOf(bcoId));
            pstmt.setString(2, grievanceType);
            pstmt.setString(3, grievanceRemarks);
            pstmt.setString(4, submissionDateTime);
            pstmt.setString(5, "Pending");
            int reslt = pstmt.executeUpdate();
            logger.info(reslt);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            reason = "Unable to insert data";
            return false;
        }
    }

    public String getEmailId(String grievanceType) {
        Connection con = null;
        PreparedStatement pstmt = null;
        Statement stmt = null;
        long bcId = 0l;
        String emailId = null;
        try {
            String query = "select Mail_ID from Customer_Grievance_Type_Master where Department_Name =?";
            con = getConnection1();

            pstmt = con.prepareStatement(query);
            pstmt.setString(1, grievanceType);
            ResultSet reslt = pstmt.executeQuery();

            while (reslt.next()) {
                emailId = reslt.getString("Mail_ID");

            }

            logger.info("EmailID " + emailId);
            return emailId;
        } catch (Exception e) {
            e.printStackTrace();
            reason = "Unable to get Email Id";
            return null;
        }
    }

}
