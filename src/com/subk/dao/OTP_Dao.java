/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class OTP_Dao extends DatabaseDao {

    public boolean blockCustomer(String cusMobile, String reason, String remarks) {

        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String blockDuration = rb.getString("OTP_BLOCK_DURATION");
            if (blockDuration == null) {
                logger.info("OTP block Duration not defined in Server");
                return true;
            }

            int duration = Integer.parseInt(blockDuration);
            java.util.Date today = new java.util.Date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String blockedFrom = sdf.format(new Date());
            String blockedTo = sdf.format(new java.sql.Timestamp(today.getTime() + (1000 * 60 * duration)));
            System.out.println("blockedTo:" + blockedTo);
            String query = "insert into BlockedList(Mobile,Reason,BlockedFrom,BlockedTo,Remarks) values ('" + cusMobile + "','" + reason + "','" + blockedFrom + "','" + blockedTo + "','" + remarks + "')";
            logger.info(query);
            int rst = executeUpdate(query);
            logger.info("Rslt:" + rst);
            if (rst > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }

    }

    public boolean isBlockedCustomer(String cusMobile) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String date = sdf.format(new Date());
        try {
           String query = "select top 1 Reason from blockedlist where  mobile='" + cusMobile + "' and blockedfrom<'" + date + "' and BlockedTo>'" + date + "' order by sno desc";
            logger.info(query);
            TransactionDao tdao = new TransactionDao();
            List list = tdao.executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return false;
            }else{
                 HashMap map = (HashMap) list.get(0);
            logger.info("map:" + map);
            reason = "Customer blocked "+map.get("Reason");
            return true;
            }
           
        } catch (Exception e) {
             logger.error("Ex:" + e.getMessage());
            return true;
        }

    }

    public boolean insertOTPFailureStatus(String mobile) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String dateTime = sdf.format(new Date());
            String query = "Insert into OTPFailures(Mobile,DateTime) values ('" + mobile + "','" + dateTime + "')";
            logger.info(query);
            int rst = executeUpdate(query);
            if (rst > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }

    public boolean clearOTPFailures(String mobile) {
        try {
            String query = "delete from OTPFailures where Mobile='" + mobile + "'";
            logger.info(query);
            int rst = executeUpdate(query);
            if (rst > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }

    public int getFailureCount(String mobileNo) {
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");
        String date1 = sdf2.format(new Date());
        String query = "select COUNT(*) cnt from OTPFailures where Mobile='" + mobileNo + "' and DateTime like '" + date1 + "%'";
        logger.info(query);
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return 0;
        }
        HashMap map = (HashMap) list.get(0);
        return Integer.valueOf(map.get("cnt").toString());
    }
}
