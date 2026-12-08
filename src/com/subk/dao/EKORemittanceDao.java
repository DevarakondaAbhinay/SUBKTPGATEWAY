/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.EKORemittanceForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.EKOCommisionsWithGSTCal;
import com.subk.util.MyException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class EKORemittanceDao extends TransactionDao {

//     public long insertTxnDetails(int bcoId, float transAmt, String transType, String cusMobileNo, String transStatus, String remarks) {
//        String ucid = DateTimeUtil.getDateTimeMillisec();
//        long transID = insertTxnDetails("0", String.valueOf(bcoId), ucid, transAmt, transType, cusMobileNo, "EKO", transStatus, "GPRS", "", remarks);
//        return transID;
//    }
    public Long saveTransactionDetails(int bcoId, int transAmt, String serviceType, String cusMobile, float commAmount, String transStatus, String remarks, float subkComm, float serviceProviderComm) {
        try {
            String ucid = DateTimeUtil.getDateTimeMillisec();
            String serviceProvider = "EKO";
            String channel = "GPRS";
            Connection con = getConnection1();
            String query = "insert into transaction_details(SysTraceAuditNo,Trans_Type,BCO_ID,Trans_Amount,Trans_DateTime,Capture_Date,Trans_Status,ucid,Service_Provider_name,CusMobileNo,COMM_AMT,channel,Remarks,Subk_Comm,SP_Comm) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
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
            pstmt.setFloat(11, commAmount);
            pstmt.setString(12, channel);
            pstmt.setString(13, remarks);
            pstmt.setFloat(14, subkComm);
            pstmt.setFloat(15, serviceProviderComm);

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

    public boolean saveRequestAudit(EKORemittanceForm ekoForm) {
        try {
            String dateTime = DateTimeUtil.getDateTime();

            String query = "insert into EKORemittanceRequestAudit(RefNo,ServiceType,TransDatetime,CustomerMobileNo,Name,Customer_id,Bank_code,Ifsc,Account,Recipient_name,Recipient_id,Amount,TransId,Branch,Channel,State,BankRefNum,Recipient_mobile) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);


            pstmt.setString(1, ekoForm.getRefNo());
            pstmt.setString(2, ekoForm.getServiceType());
            pstmt.setString(3, dateTime);
            pstmt.setString(4, ekoForm.getCustomerMobileNo());
            pstmt.setString(5, ekoForm.getName());
            pstmt.setString(6, ekoForm.getCustomer_id());
            pstmt.setString(7, ekoForm.getBank_code());
            pstmt.setString(8, ekoForm.getIfsc());
            pstmt.setString(9, ekoForm.getAccount());
            pstmt.setString(10, ekoForm.getRecipient_name());
            pstmt.setString(11, ekoForm.getRecipientId());
            pstmt.setString(12, ekoForm.getAmount());
            pstmt.setString(13, ekoForm.getTransId());
            pstmt.setString(14, ekoForm.getBranch());
            pstmt.setString(15, ekoForm.getChannel());
            pstmt.setString(16, ekoForm.getState());
            pstmt.setString(17, ekoForm.getBankRefNum());
            pstmt.setString(18, ekoForm.getRecipient_mobile());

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

    public boolean saveResponseAudit(EKORemittanceForm ekoForm) {
        try {
            String query = "insert into EKORemittanceResponseAudit(RefNo,CustomerMobileNo,Name,Customer_id,Bank_code,Ifsc,Account,Recipient_name,Recipient_id,Amount,TransId,Branch,Channel,State,BankRefNum,status,Reason,TxDesc,TxStatus,ServiceTax,Fee,TxStatusDesc,Response_type_id,Response_status_id,Customer_id_type,State_desc,EKO_TransId,Refund_Tid) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, ekoForm.getRefNo());
            pstmt.setString(2, ekoForm.getCustomerMobileNo());
            pstmt.setString(3, ekoForm.getName());
            pstmt.setString(4, ekoForm.getCustomer_id());
            pstmt.setString(5, ekoForm.getBank_code());
            pstmt.setString(6, ekoForm.getIfsc());
            pstmt.setString(7, ekoForm.getAccount());
            pstmt.setString(8, ekoForm.getRecipient_name());
            pstmt.setString(9, ekoForm.getRecipientId());
            pstmt.setString(10, ekoForm.getAmount());
            pstmt.setString(11, ekoForm.getTransId());
            pstmt.setString(12, ekoForm.getBranch());
            pstmt.setString(13, ekoForm.getChannel());
            pstmt.setString(14, ekoForm.getState());
            pstmt.setString(15, ekoForm.getBankRefNum());

            pstmt.setObject(16, ekoForm.getStatus());
            pstmt.setString(17, ekoForm.getReason());
            pstmt.setString(18, ekoForm.getTxDesc());
            pstmt.setString(19, ekoForm.getTxStatus());
            pstmt.setString(20, ekoForm.getServiceTax());
            pstmt.setString(21, ekoForm.getFee());
            pstmt.setString(22, ekoForm.getTxStatusDesc());
            pstmt.setString(23, ekoForm.getResponse_type_id() + "");
            pstmt.setString(24, ekoForm.getResponse_status_id() + "");
            pstmt.setString(25, ekoForm.getCustomer_id_type());
            pstmt.setString(26, ekoForm.getState_desc());
            pstmt.setString(27, ekoForm.getEkoTransId());
            pstmt.setString(28, ekoForm.getRefundTransId());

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

    public String getBanks() {
        try {
            String selectQuery = "select BankName,BankCode from EKO_Banks";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                reason = "Bank codes not found";
                return null;
            }
            HashMap map = null;
            String rslt = "";
            for (int i = 0; i < list.size(); i++) {
                map = (HashMap) list.get(i);
                rslt += map.get("BankName") + "|" + map.get("BankCode") + "#";
            }
            return rslt;
        } catch (Exception e) {
            logger.error("Error in  getBanks: " + e.getMessage());
            reason = "Unable to get bank codes";
            return null;
        }
    }

    public EKORemittanceForm getTransDetailBasedonSubkTransId(String subTransId) {
        try {
            String selectQuery = "select Trans_ID,Trans_Type,BCO_ID,Trans_Amount,Trans_DateTime,Trans_Status,UCID,Service_Provider_name,CusMobileNo,SP_Trans_ID,COMM_AMT from transaction_details  where Trans_ID=" + subTransId;
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                reason = "Bank codes not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            EKORemittanceForm eForm = new EKORemittanceForm();
            eForm.setTransId(subTransId);
            eForm.setTransType((String) map.get("Trans_Type"));
            long id = (Long) map.get("BCO_ID");
            eForm.setBcoId((int) id);
            BigDecimal bd = (BigDecimal) map.get("Trans_Amount");
            eForm.setAmount(bd.intValue() + "");
//            eForm.setTransType((String)map.get("Trans_DateTime"));
            eForm.setStatus((String) map.get("Trans_Status"));
            eForm.setCustomerMobileNo((String) map.get("CusMobileNo"));
            eForm.setEkoTransId((String) map.get("SP_Trans_ID"));
            bd = (BigDecimal) map.get("COMM_AMT");
            if (bd != null) {
                eForm.setCommAmount(bd.intValue() + "");
            }

            return eForm;
        } catch (Exception e) {
            logger.error("Error in  get transaction details: " + e.getMessage());
            reason = "Unable to get Transaction details";
            logger.error(MyException.getExceptionLog(e));
            return null;
        }
    }

    public EKORemittanceForm getTransDetailBasedonEKOTransId(String ekoTransId) {
        try {
            String selectQuery = "select Trans_ID,Trans_Type,BCO_ID,Trans_Amount,Trans_DateTime,Trans_Status,UCID,Service_Provider_name,CusMobileNo,Remarks,COMM_AMT from transaction_details  where SP_Trans_ID='" + ekoTransId + "'";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                reason = "Bank codes not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            EKORemittanceForm eForm = new EKORemittanceForm();

            long tid = (Long) map.get("Trans_ID");
            eForm.setTransId(tid + "");
            eForm.setTransType((String) map.get("Trans_Type"));
            long id = (Long) map.get("BCO_ID");
            eForm.setBcoId((int) id);
            BigDecimal bd = (BigDecimal) map.get("Trans_Amount");
            eForm.setAmount(bd.intValue() + "");
//            eForm.setTransType((String)map.get("Trans_DateTime"));
            eForm.setStatus((String) map.get("Trans_Status"));
            eForm.setCustomerMobileNo((String) map.get("CusMobileNo"));
            eForm.setEkoTransId((String) map.get("Remarks"));
            bd = (BigDecimal) map.get("COMM_AMT");
            if (bd != null) {
                eForm.setCommAmount(bd.intValue() + "");
            }

            return eForm;
        } catch (Exception e) {
            logger.error("Error in  get transaction details: " + e.getMessage());
            reason = "Unable to get Transaction details";
            logger.error(MyException.getExceptionLog(e));
            return null;
        }
    }

    public boolean updateTransactionStatus(long transID, String spTransId, String transStatus, String remarks) {
        try {
            String query = "update transaction_details set Trans_Status='" + transStatus + "',SP_Trans_ID='" + spTransId + "', Remarks='" + remarks + "' where trans_id=" + transID;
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

    public boolean insertCustomerLimitAmt(String cusMobile, float transAmt, String transType) {
        SimpleDateFormat formatter2 = new SimpleDateFormat("MM/dd/yyyy");
        String updatetime = formatter2.format(new java.sql.Timestamp(new java.util.Date().getTime()));
        insertCustomerLimitAmt(cusMobile, Float.valueOf(transAmt), transType, updatetime);
        return true;

    }
    public boolean saveEkoComm(long transId,int bcoId, int transAmt,EKOCommisionsWithGSTCal comCal,String kycType) {
        try {
            String dateTime = DateTimeUtil.getDateTime();

            String query = "insert into EKO_Commission(Trans_ID, BCO_ID, Trans_Amount, Trans_DateTime, KYC_Type, Cust_Charges, GST_On_Cust_Charges, Total_Cust_Charges,"
                    + "Eko_Share, GST_On_Eko_Share, Impact_Of_Increased_GST, Total_Eko_Share, "
                    + "Subk_Comm, GST_On_Subk_Comm, Total_Subk_Comm,TDS_On_SubK_Comm,Net_Credited_In_Wallet,BC_Comm) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);
           
            pstmt.setLong(1, transId);
            pstmt.setInt(2, bcoId);
            pstmt.setInt(3, transAmt);
            pstmt.setString(4, dateTime);
            pstmt.setString(5, kycType);
            pstmt.setFloat(6, comCal.getCustCharges());
            pstmt.setFloat(7, comCal.getGstOnCustCharges());
            pstmt.setFloat(8, comCal.getTotalCustCharges());
            pstmt.setFloat(9, comCal.getEkoFee());
            pstmt.setFloat(10, comCal.getGstOnEkoFee());
            pstmt.setFloat(11, comCal.getImpactOfIncreasedGst());
            pstmt.setFloat(12, comCal.getTotalEkoFee());
            pstmt.setFloat(13, comCal.getSubkComm());
            pstmt.setFloat(14, comCal.getGstOnSubkComm());
            pstmt.setFloat(15, comCal.getTotalSubkComm());
            pstmt.setFloat(16, comCal.getTdsOnSubkComm());
            pstmt.setFloat(17, comCal.getNetCreditedInWallet());
            pstmt.setFloat(18, comCal.getBcComm());

            int rslt = pstmt.executeUpdate();
            logger.info("Result:" + rslt);
            if (rslt > 0) {
                return true;
            } else {
                reason = "EkoComm request details not saved";
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in saveEkoCommRequestAudit:" + MyException.getExceptionLog(e));
            reason = "Unable to saveEkoCommRequestAudit";
            return false;
        }
    }
    public String getEKOCustKycType(String CustomerMobileNo) {
        try {
            String selectQuery = "select top 1 Reason from EKORemittanceResponseAudit  where CustomerMobileNo='" + CustomerMobileNo + "' order by RefNo desc";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                reason = "Customer not found";
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            String rslt = (String)map.get("Reason");
            if(rslt.contains("Non-KYC active"))
                return "Non-KYC";
            else
                return "KYC";
        } catch (Exception e) {
            logger.error("Error in  getEKOCustKycType: " + e.getMessage());
            reason = "Unable to get Customer KYC Status";
            return null;
        }
    }
}
