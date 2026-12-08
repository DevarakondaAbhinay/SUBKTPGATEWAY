/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.OxigenWalletIntegrationForm;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author Ramakrishna
 */
public class OxigenWalletIntegrationDao extends TransactionDao {

    public boolean saveRequestDetails(OxigenWalletIntegrationForm form) {
        try {
            Connection con = getConnection1();
            String query = "insert into OxigenRequestResponseAudit(id,CustMobileNo,ServiceType,CustomerName,dob,amount,transid,accountNo,benificiaryName,ifscCode) values (?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, form.getId());
            pstmt.setString(2, form.getCustomerMobileNo());
            pstmt.setString(3, form.getTransType());
            pstmt.setString(4, form.getCustomerName());
            pstmt.setString(5, form.getDob());
            pstmt.setString(6, form.getAmount());
            pstmt.setString(7, form.getTransId());
            pstmt.setString(8, form.getAccountNo());
            pstmt.setString(9, form.getBenificiaryName());
            pstmt.setString(10, form.getIfscCode());

            int rslt = pstmt.executeUpdate();
            if (rslt > 0) {
                return true;
            } else {
                reason="Oxigen request details not saved";
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception in saveRequstDetails:" + e.getMessage());
            reason = "Unable to save Oxigen integration request details";
            return false;
        }
    }
    
    
    
     public boolean updateResponseDetails(OxigenWalletIntegrationForm form) {
        try {
            Connection con = getConnection1();
            String query = "update OxigenRequestResponseAudit set ResponseCode=?, ResponseMessage=?,ReferenceId=?,balance=?,oxiTransId=?,BenificiaryAccName=? where id=?";
            logger.info(query);
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, form.getResponseCode());
            pstmt.setString(2, form.getResponseMessage());
            pstmt.setString(3, form.getReferenceId());
            pstmt.setString(4, form.getBalance());
            pstmt.setString(5, form.getOxigenTransId());
            pstmt.setString(6, form.getBenificiaryAccountName());
            pstmt.setString(7, form.getId());
            int rslt = pstmt.executeUpdate();
            if (rslt > 0) {
                return true;
            } else {
                reason="Oxigen response details not saved";
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception in updateResponseDetails:" + e.getMessage());
            reason = "Unable to save Oxigen integration response details";
            return false;
        }
    }
     
     
     
      public long insertTxnDetails(int bcoId, float transAmt, String transType, String cusMobileNo, String transStatus, String ucid,String remarks) {
        long transID = insertTxnDetails("0", String.valueOf(bcoId), ucid, transAmt, transType, cusMobileNo, "Oxigen", transStatus, "GPRS", "", remarks);
        return transID;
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
