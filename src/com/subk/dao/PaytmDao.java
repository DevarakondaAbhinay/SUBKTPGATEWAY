/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.PaytmForm;
import com.subk.util.DateTimeUtil;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author Ramakrishna
 */
public class PaytmDao extends TransactionDao {

    public long insertTxnDetails(int bcoId, float transAmt, String transType, String cusMobileNo, String transStatus, String remarks) {
        String ucid = DateTimeUtil.getDateTimeMillisec();
        long transID = insertTxnDetails("0", String.valueOf(bcoId), ucid, transAmt, transType, cusMobileNo, "Paytm", transStatus, "GPRS", "", remarks);
        return transID;
    }

    public boolean saveRequestDetails(PaytmForm paytmForm) {

        Connection con = null;
        try {


            Long transId = paytmForm.getTransId();
            String orderId = paytmForm.getOrderId();
            String serviceType = paytmForm.getServiceType();
            BigDecimal transAmt = paytmForm.getTransAmount();
            String cusMobile = paytmForm.getCusMobileNo();
            String transCurrency = paytmForm.getTransCurrency();
            String bankName = paytmForm.getBankName();
            String mid = paytmForm.getMid();
            String requestType = paytmForm.getRequestType();
            String paymentMode = paytmForm.getPaymentMode();
            String emailId = paytmForm.getEmailId();
            String pincode = paytmForm.getPincode();
            String posId = paytmForm.getPosId();
            String mbid = paytmForm.getMbId();
            String website = paytmForm.getWebsite();
            String refId = paytmForm.getRefId();
            String checkSum = paytmForm.getChecksum();

            String isNewWallet = "";
            if (paytmForm.getOtp() != null) {
                isNewWallet = "YES";
            }

            String query = "insert into PaytmRequestAudit(Trans_ID,OrderId,ServiceType,TransAmount,CusMobileNo,TransCurrency,BankName,MID,RequestType,PaymentMode,EmailId,PinCode,PosId,MBID,Website,ReferenceId,CheckSumValue,IsNewWallet) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setLong(1, transId);
            pstmt.setString(2, orderId);
            pstmt.setString(3, serviceType);
            if (transAmt != null) {
                pstmt.setDouble(4, transAmt.doubleValue());
            } else {
                pstmt.setDouble(4, 0);
            }
            pstmt.setString(5, cusMobile);
            pstmt.setString(6, transCurrency);
            pstmt.setString(7, bankName);
            pstmt.setString(8, mid);
            pstmt.setString(9, requestType);
            pstmt.setString(10, paymentMode);
            pstmt.setString(11, emailId);
            pstmt.setString(12, pincode);
            pstmt.setString(13, posId);
            pstmt.setString(14, mbid);
            pstmt.setString(15, website);
            pstmt.setString(16, refId);
            pstmt.setString(17, checkSum);
            pstmt.setString(18, isNewWallet);
            

            int updateCount = pstmt.executeUpdate();
            if (updateCount > 0) {
                return true;
            } else {
                reason = "Request Details not saved";
                return false;

            }

        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception:" + e.getMessage());
            reason = "Unable to save request details";
            return false;

        }



    }

    public boolean saveResponseDetails(PaytmForm paytmForm) {

        Connection con = null;
        try {


            String bankName = paytmForm.getBankName();
            String paytmTransId = paytmForm.getPaytmTransid();
            String orderId = paytmForm.getOrderId();
            BigDecimal transAmt = paytmForm.getTransAmount();
            String transCurrency = paytmForm.getTransCurrency();
            String cusMobile = paytmForm.getCusMobileNo();
            logger.info("CusMobile:" + cusMobile);
            String emailId = paytmForm.getEmailId();
            String transStatus = paytmForm.getTransStatus();
            String refundAmt = paytmForm.getRefundAmount();
            String responseCode = paytmForm.getResponseCode();
            String responseMessage = paytmForm.getResponseMessage();
            String checkSum = paytmForm.getChecksum();



            String query = "insert into PaytmResponseAudit (BankName,Paytm_TransId,OrderId,Trans_Amount,Trans_Currency,CusMobileNo,EmailId,TransStatus,RefundAmount,ResponseCode,ResponseMessage,CheckSumValue) values (?,?,?,?,?,?,?,?,?,?,?,?)";
            con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, bankName);
            pstmt.setString(2, paytmTransId);
            pstmt.setString(3, orderId);
            if (transAmt != null) {
                pstmt.setDouble(4, transAmt.doubleValue());
            } else {
                pstmt.setDouble(4, 0);
            }
            pstmt.setString(5, transCurrency);
            pstmt.setString(6, cusMobile);
            pstmt.setString(7, emailId);
            pstmt.setString(8, transStatus);
            pstmt.setString(9, refundAmt);
            pstmt.setString(10, responseCode);
            pstmt.setString(11, responseMessage);
            pstmt.setString(12, checkSum);

            int updateCount = pstmt.executeUpdate();
            if (updateCount > 0) {
                return true;
            } else {
                reason = "Response Details not saved";
                return false;

            }

        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception:" + e.getMessage());
            reason = "Unable to save request details";
            return false;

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
}
