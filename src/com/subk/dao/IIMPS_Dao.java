package com.subk.dao;

import com.subk.form.IIMPS_RegForm;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class IIMPS_Dao extends TransactionDao {

    public IIMPS_RegForm loadIIMPSCustomer(String cusMobile) {
        this.logger.info("loadIIMPSCustomer for :" + cusMobile);
        IIMPS_RegForm iIMPS_RegForm = null;
        try {
            String query = "select Amount,Status,Created_DateTime,Updated_DateTime,Refund_Status,Remarks,Trans_ID,STAN from IIMPS_Registration where Cus_MobileNo=" + cusMobile;
            this.logger.info(query);
            List list = executeRawQuery(query);
            this.logger.info(list);
            if (list.isEmpty()) {
                return iIMPS_RegForm;
            }
            iIMPS_RegForm = new IIMPS_RegForm();
            HashMap ht = (HashMap) list.get(0);
            iIMPS_RegForm.setCusMobile(cusMobile);

            String transAmt = "";
            try {
                transAmt = String.valueOf(ht.get("Amount"));
                BigDecimal bd = new BigDecimal(transAmt);
                transAmt = String.valueOf(bd.intValue());

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }

            iIMPS_RegForm.setAmount(transAmt + ".00");


            iIMPS_RegForm.setStatus(String.valueOf(ht.get("Status")));
            iIMPS_RegForm.setCreatedDatetime(String.valueOf(ht.get("Created_DateTime")));
            iIMPS_RegForm.setUpdateDatetime(String.valueOf(ht.get("Updated_DateTime")));
            iIMPS_RegForm.setRefundStatus(String.valueOf(ht.get("Refund_Status")));
            iIMPS_RegForm.setRemarks(String.valueOf(ht.get("Remarks")));
            iIMPS_RegForm.setTransID(String.valueOf(ht.get("Trans_ID")));
            iIMPS_RegForm.setStan(String.valueOf(ht.get("STAN")));
        } catch (Exception e) {
            this.logger.error(e.getMessage());
        }

        return iIMPS_RegForm;
    }

    public boolean storeRegDetails(String Cus_MobileNo, float Amount, String Status, long transID, long stan, String frequency) {
        this.logger.info("storeRegDetails");
        this.logger.info("Cus_MobileNo:" + Cus_MobileNo);
        this.logger.info("Amount:" + Amount);
        this.logger.info("Status:" + Status);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String date = sdf.format(new Date());
        try {
            String query = "insert into IIMPS_Registration(Cus_MobileNo,Amount,Status,Created_DateTime,Updated_DateTime,Trans_ID,STAN,Frequency) values ('" + Cus_MobileNo + "','" + Amount + "','" + Status + "','" + date + "','" + date + "','" + transID + "','" + stan + "','" + frequency + "')";

            this.logger.info(query);
            int rst = executeUpdate(query);
            if (rst > 0) {
                return true;
            }
            this.reason = "Details not stored in IIMPS registration";
            return false;
        } catch (Exception e) {
            this.reason = "Unable to generate Unique ID";
            this.logger.error("Excpetion:" + e.getMessage());
        }
        return false;
    }

    public long storeTxnDetailsUpdateFloat(String stan, String bcoID, String ucid, String transAmt, String serviceType, String cusMobile, String bcoBank) {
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
            this.logger.info("Float Flag:DEC");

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

//    public long getStan(String bankID) {
//        String applicationName = "SUBKDB";
//        long stan = 0L;
//        try {
//            STAN_Generation stang = new STAN_Generation();
//            stan = stang.getStan(getSession(), applicationName, bankID);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return stan;
//    }
    boolean updateRefundStatus(String cusMobile) {
         SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String transDate = formatter.format(new Date());
        try {
             String query = "update IIMPS_Registration set Refund_Status='YES',Updated_DateTime='"+transDate+"' where cus_mobileno='" + cusMobile + "'";
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                this.reason = "Unble to update Status";
                return false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            this.logger.error("Exception:" + e.getMessage());
            this.reason = "Unble to update Status";
        }
        return false;
    }

    public boolean updateTransactionStatus(long transID) {
        try {
            String query = "update transaction_details set Trans_Status='Fail',Remarks='Registration rejected' where trans_id=" + transID;
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                this.reason = "Unble to update Status";
                return false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            this.logger.error("Exception:" + e.getMessage());
            this.reason = "Unble to update Status";
        }
        return false;
    }

    public boolean refundBCOFloat(int bcoID, String floatFlag, float transAmt, long transID) {
        try {

            this.logger.info("pro_BCOFloatUpdate parameters:");
            this.logger.info("bcoID:" + bcoID);
            this.logger.info("floatFlag:" + floatFlag);
            this.logger.info("transAmt:" + transAmt);
            this.logger.info("transID:" + transID);
            String procedureName = "pro_BCOFloatUpdate";
            ArrayList inparms = new ArrayList();
            inparms.add(Integer.valueOf(bcoID));
            inparms.add(floatFlag);
            inparms.add(Float.valueOf(transAmt));
            inparms.add("NO");
            inparms.add(Long.valueOf(transID));
            inparms.add("Refund");
            inparms.add("");
            inparms.add("");
            inparms.add("");
            inparms.add("");
            int outparmsCount = 1;
            ArrayList relt = executeProcReturnsOutParams(procedureName, inparms, outparmsCount);
            this.logger.info("result:" + relt);
            if (relt.isEmpty()) {
                this.reason = "Unable to process";
                return false;
            }
            String resp = String.valueOf(relt.get(0));
            if (resp.equalsIgnoreCase("success")) {
                this.reason = "Success";
                return true;
            }

            this.reason = resp;
            return false;
        } catch (Exception e) {
            this.logger.error("Exception:" + e.getMessage());
            e.printStackTrace();

            this.reason = e.getMessage();
        }
        return false;
    }

    public boolean refundReg(String bcoID, String cusMobile) {
        try {
            IIMPS_RegForm iimpsrf = loadIIMPSCustomer(cusMobile);
            String transID = iimpsrf.getTransID();
            String amount = iimpsrf.getAmount();

            boolean floatRev = refundBCOFloat(Integer.parseInt(bcoID), "INC", Float.valueOf(amount).floatValue(), Long.valueOf(transID).longValue());
            if (!floatRev) {
                return false;
            }

            if (!updateRefundStatus(cusMobile)) {
                this.logger.info("Unablt to update Refund status in IIMPS registration");
            }

            if (!updateTransactionStatus(Long.valueOf(transID).longValue())) {
                this.logger.info("Unablt to update Transaction status");
            }

            return true;
        } catch (Exception e) {
            this.reason = "Unable to process refund";
        }
        return false;
    }

    public String getCusName(String cusMobile) {
        try {
            String query = "select Cus_Name from Cus_Profile where Cus_MobileNo='" + cusMobile + "'";
            this.logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap ht = (HashMap) list.get(0);
            return String.valueOf(ht.get("Cus_Name"));
        } catch (Exception e) {
            this.logger.error(e.getMessage());
        }
        return null;
    }
}