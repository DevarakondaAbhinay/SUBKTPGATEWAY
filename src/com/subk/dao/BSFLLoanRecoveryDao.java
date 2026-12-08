/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class BSFLLoanRecoveryDao extends TransactionDao {

    public boolean saveBSFLDelphixAudit(String loanNumber, String cusMobileNo, String centerCode, String status) {
        try {
            String date = "replace(replace(replace(CONVERT([varchar],getdate(),(120)),'-',''),':',''),' ','')";
            String query = "INSERT INTO BSFL_DELPHIX_AUDIT(LOAN_NO,CUS_MOBILENO,CENTER_CODE,Trans_DateTime,STATUS)VALUES('" + loanNumber + "','" + cusMobileNo + "','" + centerCode + "'," + date + ",'" + status + "')";
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }

    public boolean saveBSFLLoanRequest(String loanNumber, String transAmt, String skoMobile) {
        try {
            String date = DateTimeUtil.getDateTime();
            String query = "insert into BSFL_LOAN_LSR_REQUEST (LOAN_NUMBER,Req_amount,SKO_Mobile,Trans_DateTime) VALUES ('" + loanNumber + "','" + transAmt + "','" + skoMobile + "'," + date + ")";
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }

    public int getCntrlNo(String loanNumber, String cusMobileNo, String status) {

        try {
            String query = "select top 1 CNTRL_NO from BSFL_DELPHIX_AUDIT where LOAN_NO='" + loanNumber + "' and CUS_MOBILENO='" + cusMobileNo + "' and STATUS='" + status + "' order by CNTRL_NO desc";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return 0;
            }
            HashMap map = (HashMap) list.get(0);
            String cntrlNo = (String) map.get("CNTRL_NO");
            return Integer.valueOf(cntrlNo);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return 0;
        }
    }

    public int getLoantransCount(String LoanNumber) {

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
            String date = sdf.format(new Date());
            String transCount_Query = "select COUNT(*)  as transactions from Transaction_details where CusMobileNo='" + LoanNumber + "' and Trans_DateTime like '" + date + "%' and Trans_Status='success'";
            logger.info(transCount_Query);
            List list = executeRawQuery(transCount_Query);
            if (list.isEmpty()) {
                return 0;
            }
            HashMap map = (HashMap) list.get(0);
            return (Integer) map.get("transactions");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return 0;
        }
    }

    public boolean updateBSFLDelphixAuditStatus(String loanNumber, String status, String cntrlNo) {

        try {
            String query = "UPDATE BSFL_DELPHIX_AUDIT set  LOAN_NO='" + loanNumber + "',STATUS='" + status + "' where CNTRL_NO=" + cntrlNo;
            logger.info(query);
            int rst = executeUpdate(status);
            if (rst == 0) {
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }

    }

    public Integer getBSFLLoanMaxAmtPerTxn() {
        try {
            String date1 = "replace(replace(replace(CONVERT([varchar],getdate(),(120)),'-',''),':',''),' ','')";
            String query = "select BLL_Max_Lmt_Per_Txn from BSFL_Loan_Limits where bll_effective_fromdate <=" + date1 + " and (BLL_Effective_ToDate is null or BLL_Effective_ToDate >=" + date1 + ") and BLL_LS_Service_Ref='046' ";
            logger.info("limit query " + query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return ((BigDecimal) map.get("BLL_Max_Lmt_Per_Txn")).intValue();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public Integer getBSFLLoanNoofTxnsPerDay() {
        try {
            String date1 = "replace(replace(replace(CONVERT([varchar],getdate(),(120)),'-',''),':',''),' ','')";
            String query = "select BLL_No_Of_Txn_Per_Day from BSFL_Loan_Limits where bll_effective_fromdate <=" + date1 + " and (BLL_Effective_ToDate is null or BLL_Effective_ToDate >=" + date1 + ") and BLL_LS_Service_Ref='046' ";
            logger.info("query " + query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (Integer) map.get("BLL_No_Of_Txn_Per_Day");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public String getBLRPseqno() {
        logger.info("Storing Transaction details");
        int random_num = 0;
        String receiptId = null;
        try {
            String seq = "BLRP_Seq";
            CallableStatement cstmt = getCallableStatement("{ call Get_NewSeqVal1(?,?)}");
            logger.info("Get_NewSeqVal1 parameters:");
            logger.info("seq:" + seq);
            cstmt.setString(1, seq);
            cstmt.registerOutParameter(2, java.sql.Types.BIGINT);
            cstmt.execute();

            random_num = cstmt.getInt(2);
            logger.info("random_num:" + random_num);

            String pattern = "000000";
            DecimalFormat myFormatter = new DecimalFormat(pattern);
            receiptId = "BLRP" + myFormatter.format(random_num);
            return receiptId;
        } catch (Exception e) {
            logger.error("Exception occured while inserting details:" + e.getMessage());
            reason = "Unable to process";
            return receiptId;
        }
    }

    public String getRatecardId(String bcoMobile) {
        logger.info("Storing Transaction details");
        String rateCardId = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        try {
            cstmt = getCallableStatement("exec pro_GetRateCardId ?");
            logger.info("bcoMobile:" + bcoMobile);
            cstmt.setString(1, bcoMobile);
            rs = cstmt.executeQuery();
            while (rs.next()) {
                if (rs.getString("Service_Ref").equalsIgnoreCase(Constants.bsflLoanRePayment_Type)) {
                    rateCardId = rs.getString("BSM_RD_ID");
                }
            }
            return rateCardId;
        } catch (Exception e) {
            logger.error("Exception occured while getRatecardId:" + e.getMessage());
            reason = "Unable to process";
            return rateCardId;
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (cstmt != null) {
                    cstmt.close();
                }
            } catch (Exception e) {
            }
        }
    }

    public Double getServiceCharge(String ctKey, String rateCardId, String amount) {
        logger.info("Storing Transaction details");
        double skoServCharge = 0;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        try {
            cstmt = getCallableStatement("{ call Pro_ServiceCharge(?,?,?,?) }");
            cstmt.setString(1, ctKey);
            cstmt.setString(2, amount);
            cstmt.setString(3, rateCardId);
            cstmt.registerOutParameter(4, java.sql.Types.DOUBLE);
            cstmt.execute();
            skoServCharge = cstmt.getDouble(4);
            return skoServCharge;
        } catch (Exception e) {
            logger.error("Exception occured while getRatecardId:" + e.getMessage());
            reason = "Unable to process";
            return null;
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (cstmt != null) {
                    cstmt.close();
                }
            } catch (Exception e) {
            }
        }
    }

    public boolean insertBPTransaction(String outletId, String dateTime, String status, float amount, String receiptId, long transId, String customerId, String transType) {
        try {
            int ssmId = getSSMID(transType);
            if (ssmId == 0) {
                return false;
            }
            String query = "INSERT INTO Bp_Transaction (BT_Outlet_Id,BT_CreatedDate,BT_Status,BT_TransactionAmt,BT_Receipt_Id,BT_transaction_Id,BT_Cus_Id,BT_SSMID) VALUES ('" + outletId + "','" + dateTime + "','" + status + "'," + amount + ",'" + receiptId + "'," + transId + ",'" + customerId + "'," + ssmId + ")";
            logger.info(query);
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "Details not saved in BP_Tansaction";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;

        }


    }

    public int getSSMID(String transType) {
        try {
            String query = "SELECT SSM_ID FROM SP_SRVC_MAP WHERE SSM_ListOfServices_Ref=" + transType;
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "TransType not mapped to Service provider";
                return 0;
            }
            HashMap map = (HashMap) list.get(0);
            String ssmId = "" + (Integer) map.get("SSM_ID");
            return Integer.valueOf(ssmId);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get SSMID";
            return 0;
        }
    }

    public boolean addRecoveryComm(String ctKey, String bcoMobile, String bcoId, String transId, String date1, String amt) {
        try {
            String ratecardId = getRatecardId(bcoMobile);
            if (ratecardId == null) {
                return false;
            }
            Double skoServiceCharge = getServiceCharge(ctKey, transId, amt);
            if (skoServiceCharge == null) {
                return false;
            }
            String query = "insert into BLRP_COMM(BC_BCO_ID,BC_Trans_ID,BC_Trans_DateTime,BC_Trans_Amt,BC_Trans_Comm,BC_Type)"
                    + "	values('" + bcoId + "','" + transId + "'," + date1 + ",'" + amt + "','" + skoServiceCharge + "','" + ctKey + "')";
            int rslt = executeUpdate(query);
            if (rslt == 0) {
                reason = "Commission not updated for SKO";
                return false;
            } else {
                return true;
            }


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to add commision for SKo";
            return false;
        }


    }

    public String getLSRMappedToSKO(String skoMobile) {
        try {
            String query = "select LSR_MobileNo from LSR_Profile lp, BCO_LSR_Mapping blm where lp.LSR_ID=blm.BLM_LSR_ID and blm.BLM_BCO_ID=(select BCO_ID from BCO_Profile where BCO_MobileNo='" + skoMobile + "')";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "SKO not mapped to LSR";
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                String lsrMobile = (String) map.get("LSR_MobileNo");
                return lsrMobile;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to get LSR mapped to SKO";
            return null;
        }
    }

    public HashMap getPFloanDetails(String loanNo, String centerCode) {
        try {
            String query = "select * from PFLoanDetails where LoanNo='" + loanNo + "' and UnitNo=" + centerCode;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            return (HashMap) list.get(0);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public String getPFloanOutstandingAmt(String loanNo, String centerCode) {
        try {
            String query = "select Outstandingamt,MobileNo from PFLoanDetails where LoanNo='" + loanNo + "' and UnitNo=" + centerCode;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("Outstandingamt");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public String getPFloanContactNo(String loanNo, String centerCode) {
        try {
            String query = "select MobileNo from PFLoanDetails where LoanNo='" + loanNo + "' and UnitNo=" + centerCode;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("MobileNo");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public HashMap getTransDetails(String transId, String bcoMob, String serviceType) {

        HashMap hm = new HashMap();
        try {
            String query = "select bt.BT_Receipt_Id,bp.BCO_Name,bp.BCO_MobileNo,td.Trans_DateTime,td.Trans_Amount,"
                    + " td.Trans_Status, td.Trans_ID,td.BCO_ID,td.CusMobileNo as loanNumber,td.Remarks"
                    + "  from Transaction_details td,BCO_Profile bp,Bp_Transaction bt where td.BCO_ID=bp.BCO_ID"
                    + "  and td.Trans_Type='" + serviceType + "' and td.Trans_Status='success' "
                    + " and bp.BCO_MobileNo='" + bcoMob + "' "
                    + " and td.BCO_ID=bt.BT_Outlet_Id and td.Trans_ID=bt.BT_transaction_Id and td.Trans_ID='" + transId + "'";

            logger.info("getTransDetails query is  " + query);
            List list = executeRawQuery(query);

            if (!list.isEmpty()) {
                HashMap map = (HashMap) list.get(0);
                String cusName = "";
                String unitCode = "";
                String remarks = (String) map.get("Remarks");
                if (remarks.contains("~")) {
                    cusName = remarks.substring(0, remarks.indexOf('~'));
                    unitCode = remarks.substring(remarks.indexOf('~') + 1, remarks.length());

                } else {
                    cusName = "Improper Name";
                    unitCode = "Improper UnitCode";
                }
                hm.put("bcoName", (String) map.get("BCO_Name"));
                hm.put("bcoMob", (String) map.get("BCO_MobileNo"));
                hm.put("transDate", (String) map.get("Trans_DateTime"));
                hm.put("transAmt", String.format("%.2f", (BigDecimal) map.get("Trans_Amount")));
                hm.put("transStatus", (String) map.get("Trans_Status"));
                hm.put("transId", (Long) map.get("Trans_ID"));
                hm.put("bcoId", (Long) map.get("BCO_ID"));
                hm.put("loanNo", (String) map.get("loanNumber"));
                hm.put("cusName", cusName);
                hm.put("unitCode", unitCode);
                hm.put("receiptId", (String) map.get("BT_Receipt_Id"));
            }
            logger.info("getTransDetails returns:" + hm);
            return hm;

        } catch (Exception e) {
            logger.info("Exception:" + e.getMessage());
            System.out.println(e);
            return null;
        }
    }

    public String getLsrVillageMap(String vilPin) {
        try {
            logger.info("vill pin " + vilPin);
            String query = "select LVM_LSR_MobileNo from LSR_Village_Map where LVM_Village_Pin='" + vilPin + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap map = (HashMap) list.get(0);
                return (String) map.get("LVM_LSR_MobileNo");
            } else {
                return null;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }

    }

    public String getLastTransactions(String bcoMob, String serviceType) {
        try {
            // String servicType="049";
            String query = "select top 5 bt.BT_Receipt_Id,bp.BCO_Name,bp.BCO_MobileNo,td.Trans_DateTime,td.Trans_Amount,"
                    + " td.Trans_Status, td.Trans_ID,td.BCO_ID,td.CusMobileNo as loanNumber,td.Remarks"
                    + "  from Transaction_details td,BCO_Profile bp ,Bp_Transaction bt where td.BCO_ID=bp.BCO_ID"
                    + "  and td.Trans_Type='" + serviceType + "'   and td.Trans_Status='success' "
                    + " and bp.BCO_MobileNo='" + bcoMob + "' "
                    + " and td.BCO_ID=bt.BT_Outlet_Id and td.Trans_ID=bt.BT_transaction_Id order by td.Trans_DateTime desc";

            logger.info("getLastTransactions query:" + query);
            StringBuilder result = new StringBuilder();
            logger.info(" Last tx details for serviceType:" + serviceType);
            List list = executeRawQuery(query);

            for (int i = 0; i < list.size(); i++) {

                HashMap map = (HashMap) list.get(i);
                result = result.append(map.get("Trans_ID")).append("|").append(String.format("%.2f", map.get("Trans_Amount"))).append("|").append(map.get("loanNumber")).append("|").append(map.get("Trans_DateTime")).append("#");
            }
            return result.toString();

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            return null;
        }

    }
}
