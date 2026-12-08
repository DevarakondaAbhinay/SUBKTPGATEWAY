/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.TPStatic.StaticClass;
import com.subk.form.CashlessCashback;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
//import com.subk.xml.TrackingData;
//import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.SubkConfForm;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class TransactionDao extends DatabaseDao {
    

    public long insertTxnDetailsUpdateFloat(String stan, String bcoID, String ucid, String transAmt, String serviceType, String cusMobile, String bcoBank, String transStatus, String floatFlat, String remarks) {
        logger.info("Storing Transaction details");
        long transID = 0;
        String status = null;
        try {
            String transDateTime = ucid.substring(0, 14);
            PreparedStatement pstmt = getPrepareStatement("exec TRANSACTION_INSERT_FLOAT_UPDATE ?,?,?,?,?,?,?,?,?,?,?,?,?,?");
            logger.info("TRANSACTION_INSERT_FLOAT_UPDATE parameters:");
            logger.info("stan:" + stan);
            logger.info("bcoID:" + bcoID);
            logger.info("ucid:" + ucid);
            logger.info("transAmt:" + transAmt);
            logger.info("transDateTime:" + transDateTime);
            logger.info("serviceType:" + serviceType);
            logger.info("transStatus:" + transStatus);
            logger.info("cusMobile:" + cusMobile);
            logger.info("bcoBank:" + bcoBank);
//            logger.info("Float Flag:" + Constants.DEC_FLOAT_FLAG);
            logger.info("Float Flag:" + floatFlat);

            pstmt.setString(1, stan);
            pstmt.setString(2, bcoID);
            pstmt.setString(3, ucid);
            pstmt.setFloat(4, Float.parseFloat(transAmt));
            pstmt.setString(5, transDateTime);
            pstmt.setString(6, transDateTime);
            pstmt.setString(7, serviceType);
            pstmt.setString(8, transStatus);
            pstmt.setString(9, cusMobile);
            pstmt.setString(10, bcoBank);
            pstmt.setString(11, "GPRS");
            pstmt.setString(12, "FP");
            pstmt.setString(13, remarks);
            pstmt.setString(14, floatFlat);

            ResultSet rs = pstmt.executeQuery();
            logger.info("ResultSet:" + rs);

            while (rs.next()) {
                status = rs.getString("STATUS");
                reason = rs.getString("REASON");
                transID = Long.valueOf(rs.getString("TRANSID"));
            }
            // logger.info("status:" + status);
            logger.info("reason:" + getReason());
            logger.info("transID:" + transID);

            return transID;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception occured while inserting details:" + e.getMessage());
            reason = "Unable to process";
            return transID;
        }
    }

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
    
    public long insertAEPSTxnDetails(String stan, String bcoID, String ucid, float transAmt, String transType, String cusMobile,
            String bcoBank, String transStatus, String channel, String authType, String remarks,String loanAccountNo) {
        logger.info("Storing Transaction details");
        long transID = 0;
        try {
            String transDateTime = ucid.substring(0, 14);
            CallableStatement cstmt = getCallableStatement("exec TRANSACTION_DTLS_INSERT_PROC_AEPS ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?");
            logger.info("TRANSACTION_DTLS_INSERT_PROC_AEPS parameters:");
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
            logger.info("LoanAccountNo:" + loanAccountNo);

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
            cstmt.setString(15, loanAccountNo);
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

    public String getTransactionStatus(long transID) {
        try {
            String query = "select Trans_Status from Transaction_Details where Trans_Id=" + transID;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("Trans_Status");
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to update Status";
            return null;
        }

    }
    
    public CashlessCashback getCashlessCashbackDetails() {
        try {
            String query = "select * from Cashless_Cashback_Master";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            CashlessCashback cashback=new CashlessCashback();
            for(int i=0;i<5;i++){
                HashMap map = (HashMap) list.get(i);
            
                if("SLAB1".equalsIgnoreCase((String) map.get("Slab"))){
                    cashback.setSLAB1_Amount((Integer) map.get("SlabAmount"));
                    cashback.setSLAB1_Count((Integer) map.get("Count"));
                    cashback.setSLAB1_Percentage((Integer) map.get("Percentage"));
                }
                else if("SLAB2".equalsIgnoreCase((String) map.get("Slab"))){
                    cashback.setSLAB2_Amount((Integer) map.get("SlabAmount"));
                    cashback.setSLAB2_Count((Integer) map.get("Count"));
                    cashback.setSLAB2_Percentage((Integer) map.get("Percentage"));
                }
                else if("SLAB3".equalsIgnoreCase((String) map.get("Slab"))){
                    cashback.setSLAB3_Amount((Integer) map.get("SlabAmount"));
                    cashback.setSLAB3_Count((Integer) map.get("Count"));
                    cashback.setSLAB3_Percentage((Integer) map.get("Percentage"));
                }
                else if("SLAB4".equalsIgnoreCase((String) map.get("Slab"))){
                    cashback.setSLAB4_Amount((Integer) map.get("SlabAmount"));
                    cashback.setSLAB4_Count((Integer) map.get("Count"));
                    cashback.setSLAB4_Percentage((Integer) map.get("Percentage"));
                }
                else if("SLAB5".equalsIgnoreCase((String) map.get("Slab"))){
                    cashback.setSLAB5_Amount((Integer) map.get("SlabAmount"));
                    cashback.setSLAB5_Count((Integer) map.get("Count"));
                    cashback.setSLAB5_Percentage((Integer) map.get("Percentage"));
                }
            }
            return cashback;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            reason = "Unble to update Status";
            return null;
        }

    }
    
    public boolean resetCashbackCounts() {
        try {
            String query = "update Cashless_Cashback_Master set Count=0";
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
    
    public boolean updateCashbackCount(String slab,CashlessCashback cashback) {
        try {
            String query = "update Cashless_Cashback_Master ";
            if("SLAB1".equalsIgnoreCase(slab))
                query+="set Count=" + (cashback.getSLAB1_Count()+1) + ",Datetime='" + DateTimeUtil.getDateTime() + "' where Slab='" + slab+"'";
            else if("SLAB2".equalsIgnoreCase(slab))
                query+="set Count=" + (cashback.getSLAB2_Count()+1) + ",Datetime='" + DateTimeUtil.getDateTime() + "' where Slab='" + slab+"'";
            else if("SLAB3".equalsIgnoreCase(slab))
                query+="set Count=" + (cashback.getSLAB3_Count()+1) + ",Datetime='" + DateTimeUtil.getDateTime() + "' where Slab='" + slab+"'";
            else if("SLAB4".equalsIgnoreCase(slab))
                query+="set Count=" + (cashback.getSLAB4_Count()+1) + ",Datetime='" + DateTimeUtil.getDateTime() + "' where Slab='" + slab+"'";
            else if("SLAB5".equalsIgnoreCase(slab))
                query+="set Count=" + (cashback.getSLAB5_Count()+1) + ",Datetime='" + DateTimeUtil.getDateTime() + "' where Slab='" + slab+"'";
            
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
    
    public boolean saveCashlessTxnCashback(String transID, String cashbackAmount, String mobileNo, String message, String dateTime) {
        String query = "insert into Cashless_Txn_Cashback_History(Trans_ID,Cashback_Amount,Customer_MobileNO,Message,Datetime) values ('" + transID + "','" + cashbackAmount + "','" + mobileNo + "','" + message + "','" + dateTime + "')";
        logger.info(query);
        int rslt = executeUpdate(query);
        if (rslt == 0) {
            return false;
        } else {
            return true;
        }
    }

    public boolean updateBcoFloat(int bcoID, String floatFlag, float transAmt, String paymentUpdateFlag, long transID,
            String remarks, String mode, String cheque, String depositedbank, String cash) {

        try {

            if (StaticClass.UIDMAP.put(bcoID, transAmt) != null) {
                logger.info("Another request for BC Float update is processing with Amount:"+StaticClass.UIDMAP.get(bcoID));
                reason = "Another request for BC Float update is processing";
                StaticClass.UIDMAP.remove(bcoID);
                return false;
            }
           Connection con= getConnection1();
            CallableStatement cstmt =con.prepareCall("exec pro_BCOFloatUpdate ?,?,?,?,?,?,?,?,?,?,?");
            logger.info("pro_BCOFloatUpdate parameters:");
            logger.info("bcoID:" + bcoID);
            logger.info("floatFlag:" + floatFlag);
            logger.info("transAmt:" + transAmt);
            logger.info("paymentUpdateFlag:" + paymentUpdateFlag);
            logger.info("transID:" + transID);
            logger.info("remarks:" + remarks);
            logger.info("mode:" + mode);
            logger.info("cheque:" + cheque);
            logger.info("depositedbank:" + depositedbank);
            logger.info("cash:" + cash);

            cstmt.setInt(1, bcoID);
            cstmt.setString(2, floatFlag);
            cstmt.setFloat(3, transAmt);
            cstmt.setString(4, paymentUpdateFlag);
            cstmt.setLong(5, transID);
            cstmt.setString(6, remarks);
            cstmt.setString(7, mode);
            cstmt.setString(8, cheque);
            cstmt.setString(9, depositedbank);
            cstmt.setString(10, cash);
            cstmt.registerOutParameter(11, java.sql.Types.VARCHAR);
            cstmt.executeUpdate();

            String resp = cstmt.getString(11);
            logger.info("Response:" + resp);
            if (resp == null) {
                reason = "Invalid response in Bco float updation";
                return false;
            } else if (resp.equalsIgnoreCase("success")) {
                reason = "Success";
                return true;
            } else {
                reason = resp;
                return false;
            }


        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
//            e.printStackTrace();
            reason = "Unable to update Bco float";
            return false;
        } finally {
            try {
                StaticClass.UIDMAP.remove(bcoID);
            } catch (Exception e) {
            }
        }
    }

    public boolean insertIsoRequestDetails(long transId, String srcMob, String dstMob, String stan, String procCode,
            String field60, String transAmt, String transType, String rrn, String msgType, String field90, String nwMsgId,
            String aiic, String cat1, String cat2, String cancelId, String cancelMob, String ccyCode, String pan, String branchId,
            String bankAssociated, String cancelCustId, String ucid) {
        Connection con = null;
        try {
            try {
                con = getConnection1();
                con.close();
            } catch (Exception e) {
                logger.error("Exception while close conn:" + e.getMessage());
            }
            con = getConnection1();

//            CallableStatement cstmt = getCallableStatement("{call ISORequest(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
            CallableStatement cstmt = con.prepareCall("{call ISORequest(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
            logger.info("call ISORequest");
            cstmt.setLong(1, transId);
            cstmt.setString(2, srcMob);
            cstmt.setString(3, dstMob);
            cstmt.setString(4, stan);
            cstmt.setString(5, procCode);
            cstmt.setString(6, field60);
            cstmt.setString(7, transAmt);
            cstmt.setString(8, transType);
            cstmt.setString(9, rrn);
            cstmt.setString(10, msgType);
            cstmt.setString(11, field90);
            cstmt.setString(12, nwMsgId);
            cstmt.setString(13, aiic);
            cstmt.setString(14, cat1);
            cstmt.setString(15, cat2);
            cstmt.setString(16, cancelId);
            cstmt.setString(17, cancelMob);
            cstmt.setString(18, ccyCode);
            cstmt.setString(19, pan);
            cstmt.setString(20, branchId);
            cstmt.setString(21, bankAssociated);
            cstmt.setString(22, cancelCustId);
            cstmt.setString(23, ucid);
            int rslt = cstmt.executeUpdate();
            logger.info("No of records Effected:" + rslt);
            if (rslt == 0) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    public boolean insertIsoResponseDetails(long transId, String srcMob, String dstMob, String stan, String procCode,
            String field60, String responseCode, String transAmt, String balance, String mti, String aiic, String field90, String field54,
            String bankAssociated, int emailStatus, String miniStmt, float prevFloat, float currentFloat, int bcoId, String dateTime, int floatFlag) {
        try {

            Connection con = null;
            try {
                con = getConnection1();
                con.close();
            } catch (Exception e) {
                logger.error("Exception while close conn:" + e.getMessage());
            }
            con = getConnection1();
//            CallableStatement cstmt = getCallableStatement("{call ISOResponse(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
            CallableStatement cstmt = con.prepareCall("{call ISOResponse(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
            logger.info("call ISOResponse");

            cstmt.setLong(1, transId);
            cstmt.setString(2, srcMob);
            cstmt.setString(3, dstMob);
            cstmt.setString(4, stan);
            cstmt.setString(5, procCode);
            cstmt.setString(6, field60);
            cstmt.setString(7, responseCode);
            cstmt.setString(8, transAmt);
            cstmt.setString(9, balance);
            cstmt.setString(10, mti);
            cstmt.setString(11, aiic);
            cstmt.setString(12, field90); //Field 90
            cstmt.setString(13, field54);
            cstmt.setString(14, bankAssociated);
            cstmt.setInt(15, emailStatus);
            cstmt.setString(16, miniStmt);
            cstmt.setFloat(17, prevFloat);
            cstmt.setFloat(18, currentFloat);
            cstmt.setInt(19, bcoId);
            cstmt.setString(20, dateTime);
            cstmt.setInt(21, floatFlag);
            int rslt = cstmt.executeUpdate();
            logger.info("No of records Effected:" + rslt);
            if (rslt == 0) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    public String getAssociatedBankMappingUrl(String bankName) {
        String url = null;
        try {
            String query = "select URL from AssociateBank_MappingURL where AssociateBank='" + bankName + "'";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return url;
            }
            HashMap map = (HashMap) list.get(0);
            url = (String) map.get("URL");
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
        }
        return url;
    }

    public boolean insertCustomerLimitAmt(String cusMobile, float transAmt, String transType, String transDatetime) {
        try {

//            String query = "insert into Customer_LimitAmt(CusMobileNumber,TransAmount,Trans_Type,TransDate)values ('" + cusMobile + "'," + transAmt + ",'" + transType + "'," + transDatetime + ")";
            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            try {
                // logger.info("Customer id " + customer_id);

                logger.debug("source mobile " + cusMobile);
                claf.setTransAmount(transAmt);
                claf.setCusMobileNumber(cusMobile);
                claf.setTransDate(transDatetime);
                claf.setTransType(transType);
                getSession().save(claf);
                getSession().flush();
            } catch (Exception limiterr) {
                logger.info("limiterr " + limiterr);
                limiterr.printStackTrace();
            }

//            logger.info(query);
//            int rslt = executeUpdate(query);
//            if (rslt > 0) {
//                return true;
//            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public String getCustomerName(String cusMobile) {

        if (cusMobile == null || cusMobile.equalsIgnoreCase("") || cusMobile.equalsIgnoreCase("0")) {
            return null;
        }
        String name = null;
        String query = "select Cus_Name from Cus_Profile where Cus_MobileNo='" + cusMobile + "'";
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return null;
        }
        HashMap map = (HashMap) list.get(0);
        name = (String) map.get("Cus_Name");
        return name;
    }

    public int getBcoVillageId(long bcoId) {
        int villageId = 0;
        String query = "select ISNULL(BD_Village_ID,0) villageId from bco_profile where BCO_ID=" + bcoId;
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return 0;
        }
        HashMap map = (HashMap) list.get(0);
        villageId = (Integer) map.get("villageId");
        return villageId;
    }

    public String getBankId(String serviceProvider) {
        SubkConfForm subk = new SubkConfForm();
        String bankID = null;
        HibernateDAO hDao = new HibernateDAO();
        try {
            subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
            bankID = subk.getSubkBankID();
            logger.info(" getSubkBankID :" + bankID);
            return bankID;
        } catch (Exception e) {
            logger.info("invalid_bankname_Subkconfig" + e.getMessage());
            return null;
        } finally {
            hDao.closeDBConnections();
        }
    }

    public String getResponseCodeMessge(String respCode, String bank) {
        String respMessage = "Fail";
        ResultSet rs = null;
        Statement stmt = null;
        PreparedStatement pstmt = null;
        try {
            if (bank.equalsIgnoreCase(BANK_SUBK)) {
                String query = "select RespMessage from subk_responsecodes where RespCode=?";
                logger.info(query);
                pstmt = getConnection1().prepareCall(query);
                pstmt.setString(1, respCode);
                rs = pstmt.executeQuery();
                if (rs.next()) {
                    respMessage = rs.getString("RespMessage");
                }
                logger.info("RespMessage:" + respMessage);
                return respMessage;
            } else {
                String query = "select Response from ResponseCodes where RespCode='" + respCode + "' and Bank_Associated='" + bank + "'";
                logger.info("REsponse code query:" + query);
                List list = executeRawQuery(query);
                if (list.size() > 0) {
                    HashMap map = (HashMap) list.get(0);
                    respMessage = (String) map.get("Response");
                }
                logger.info("RespMessage:" + respMessage);
                return respMessage;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return respMessage;
        }
    }

    public int getBcoId(String bcoMobile) {
        long bcoId = 0;
        try {
            String query = "select BCO_ID  from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return 0;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (Long) map.get("BCO_ID");
                return (int) bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return 0;
        }
    }
    
    public int getBPId(String bcoMobile) {
        int bp_id = 0;
        try {
            String query = "select BD_BP_ID  from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return 0;
            } else {
                HashMap map = (HashMap) list.get(0);
                bp_id = (Integer) map.get("BD_BP_ID");
                return (int) bp_id;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return 0;
        }
    }
    public String getServicesByBPId(String serviceProvider,int bp_id) {
        String bcoId = null;
        try {
            String query = "select Services  from BCOFloatSkipper where Bank='" + serviceProvider + "' and BP_Id="+bp_id;
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (String) map.get("Services");
                return bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }
    public String getBCOBank(String bcoMobile) {
        String bcoId = null;
        try {
            String query = "select Bank_Associated  from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (String) map.get("Bank_Associated");
                return bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }

    public String getBCOName(String bcoMobile) {
        String bcoId = null;
        try {
            String query = "select BCO_Name  from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (String) map.get("BCO_Name");
                return bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }

    public List getServiceDowndetails(String serviceType, String serviceProvider) {
        try {
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(new Date().getTime()));
            String query = "select *from servicedown_details where service_ref='" + serviceType + "' and from_date<='" + transactionDatetime + "' and to_date>='" + transactionDatetime + "' and Bank_Name='" + serviceProvider + "'";
            logger.info(query);
            return executeRawQuery(query);
        } catch (Exception e) {
            logger.error("EX:" + e.getMessage());
            return null;
        }
    }

    public boolean saveFloatUpdateSMS(String bcoMobile, String bcoId, String message, String amount, String dateTime, String smsStatus) {
        String query = "insert into SMS_FloatUpdate(BcoMobile,BcoId,Message,Updated_Amt,Date_Time,SMSStatus) values ('" + bcoMobile + "','" + bcoId + "','" + message + "'," + amount + ",getDate(),'" + smsStatus + "')";
        logger.info(query);
        int rslt = executeUpdate(query);
        if (rslt == 0) {
            return false;
        } else {
            return true;
        }
    }

    public String getBcoCustLastTransDatetime(int bcoId, String cusMobile) {
        try {
            String query = "SELECT TOP 1 Trans_DateTime FROM Transaction_details WHERE CusMobileNo = '" + cusMobile + "' and BCO_ID = " + bcoId + "  ORDER BY Trans_ID DESC";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("Trans_DateTime");
        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
            return null;
        }
    }
    public String getRRN(long transID){
       String rrn = null;
        try {
            String query = "select RRN  from ISO_Request ir WHERE TransNumber ='" + transID + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                rrn = (String) map.get("RRN");
                return rrn;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }
    
    public String getPanNumber(int bcoId){
        String panNo;
        try {
            String query = "select PAN_Number  from BCO_Profile where BCO_ID='" + bcoId + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                panNo = (String) map.get("PAN_Number");
                return panNo;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }
    
    public String getOriginLocationOfAgent(String bcoMobile){
        String latNlot;
        try{
            String query = "select Latitude,Longitude from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                latNlot = (String) map.get("Latitude") +"#"+(String) map.get("Longitude");
                return latNlot;
            }
        }catch (Exception ex){
            logger.error("Exception:"+ex.getMessage());
            return null;
        }
    }
    
    public boolean saveLatNLoncord(String bcoMobileNo, String orgLat,String orgLon, String curLat, String curLon , String status){
        String query = "insert into LoginLocationAudit(bcoMobileNo,dateandtime,origin_latitude,origin_longitude,current_latitude,current_longitude,message) values ('" + bcoMobileNo +"',getDate(),'" + orgLat + "','" + orgLon + "','" + curLat +"','" + curLon +"','" + status + "')";
        logger.info(query);
        int rslt = executeUpdate(query);
        if (rslt == 0) {
            return false;
        } else {
            return true;
        }
    }
//    public int getBcoTimeInterval(String bcoMobile) {
//        int timeInteraval = 0;
//        try {
//            String query = "select TIME_INTERVAL  from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
//            logger.info(query);
//            List list = executeRawQuery(query);
//            logger.info(list);
//            if (list.isEmpty()) {
//                return 0;
//            } else {
//                HashMap map = (HashMap) list.get(0);
//                timeInteraval = Integer.parseInt((String)map.get("TIME_INTERVAL"));
//                return timeInteraval;
//            }
//        } catch (Exception ex) {
//            logger.error("Exception:" + ex.getMessage());
//            return 0;
//        }
//    }
//    
//    public boolean saveTrackingData(int empId,String latitude,String longitude,int battery,String datetime) {
//        try {
//            String query = "insert into EmpTracker(EmpId,Latitude,Longitude,Datetime,BatteryLevel) values("+empId+",'"+latitude+"','"+longitude+"','"+datetime+"',"+battery+")";
//            logger.info(query);
//            int count = executeUpdate(query);
//            logger.info("No Of Record inserted.."+count);
//            if (count>0) {
//                return true;
//            } else {
//                return false;
//            }
//        } catch (Exception ex) {
//            logger.error("Exception:" + ex.getMessage());
//            return false;
//        }
//    }
//    public boolean saveTrackingData(int empId,ArrayList<TrackingData> dataList) {
//        logger.info("***********saveTrackingData() Start*************");
//        String query = "insert into EmpTracker(EmpId,Latitude,Longitude,Datetime,BatteryLevel) values(?,?,?,?,?)";
//        logger.info(query);
//        int count = 0;
//        PreparedStatement ps = getPrepareStatement(query);
//        try {
//            for(TrackingData data : dataList){
//                logger.info(data.toString());
//                ps.setInt(1, empId);
//                ps.setString(2, Base64Coder.decodeString(data.getLatitude()));
//                ps.setString(3, Base64Coder.decodeString(data.getLongitude()));
//                ps.setString(4, Base64Coder.decodeString(data.getDateTime()));
//                ps.setInt(5, Integer.parseInt(Base64Coder.decodeString(data.getBattery())));
//                ps.executeUpdate();
//                count++;
//            }
//            logger.info("No Of Record inserted.."+count);
//        } catch (Exception ex) {
//            reason = ex.getCause().getMessage();
//            logger.error("Exception:" + ex.getMessage());
//            
//            logger.info("***********saveTrackingData() End*************");
//            return false;
//        }finally{
//            if(ps != null)
//               try{ ps.close();}catch(Exception e){}
//        }
//        logger.info("***********saveTrackingData() End*************");
//        return true;
//    }

//    public static void main(String[] args){
//        TransactionDao transDao = new TransactionDao();
//        transDao.closeDBConnections();
//        transDao.init2();
//    }
    
    
}
