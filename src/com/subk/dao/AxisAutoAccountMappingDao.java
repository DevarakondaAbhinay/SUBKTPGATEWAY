/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class AxisAutoAccountMappingDao {

    private String driver;
    private String url;
    private String userName;
    private String password;
    private Connection connection;
    Logger logger = new Log().getLogger(AxisAutoAccountMappingDao.class);

    public AxisAutoAccountMappingDao() throws Exception {
        ResourceBundle rb = ResourceBundleObject.getInstance();
        driver = rb.getString("DRIVER");
        url = rb.getString("AXIS_DB_URL");
        userName = rb.getString("AXIS_DB_USER");
        password = rb.getString("AXIS_DB_PASSWORD");
        init();
    }

    private void init() throws Exception {
        Class.forName(driver);
        connection = DriverManager.getConnection(url, userName, password);
        logger.info("Connection:" + connection);
    }

    public Integer getMaxBankCustomerId() {
        String id = "0";
        try {
            String query = "select max(SUBSTRING(Bank_Customer_ID,3,40)) Max_ID from Axis_Auto_Account_Mapping";
            logger.info("Query to get max of BankCustomer id:" + query);
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                id = rs.getString("Max_ID");
            }
            logger.info("id:" + id);
            if (id == null) {
                return 0;
            } else {
                return Integer.valueOf(id);
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public boolean insertAccountMappingDetails(String custMobile, String accountNo, String bankCustID, int bcoID, String date) {
        try {
            String query = "insert into Axis_Auto_Account_Mapping values(?,?,?,?,?)";
            logger.info("Query to update Acc Details:" + query);
            PreparedStatement pstmt = connection.prepareCall(query);
            pstmt.setString(1, custMobile);
            pstmt.setString(2, accountNo);
            pstmt.setString(3, bankCustID);
            pstmt.setInt(4, bcoID);
            pstmt.setString(5,date);
            int result = pstmt.executeUpdate();
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }

    }

    public void closeConnection() {
        try {
            if (connection != null) {
                connection.close();
            }
        } catch (Exception e) {
        }
    }
}
