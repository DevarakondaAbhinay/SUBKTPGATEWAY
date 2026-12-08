/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.util.DateTimeUtil;
import com.subk.validator.BSFLJLGValidator;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Ramakrishna
 */
public class BSFLSubkDao extends TransactionDao {

    protected Connection con;
    protected PreparedStatement pst;
    protected ResultSet rest = null;
    protected Statement st;
    protected BSFLJLGValidator vln = new BSFLJLGValidator();

    public boolean updateBcoFloat(int bcoID, String floatFlag, float transAmt, long transID, String remarks) {
        return super.updateBcoFloat(bcoID, floatFlag, transAmt, "NO", transID, remarks, "", "", "", ""); //To change body of generated methods, choose Tools | Templates.
    }

    public boolean saveJLGRecoRequest(BSFLJlgGroupLoanDetails groupDetails) {
        logger.info("Saving JLG Loan Recovery Request.....");

        try {
            String comCode = groupDetails.getCompCode();
            String mainCode = groupDetails.getMainCode();
            String unitCode = groupDetails.getUnitCode();
            String jlgType = groupDetails.getJlgLoan();
            String dateTime = DateTimeUtil.getDateTime();
            String serviceType = groupDetails.getServiceType();
            ArrayList<BSFLJlgLoanDetails> list = groupDetails.getLoanDetailsList();
            int row = 0;
            String lsrId = groupDetails.getLsrId();
//        String mobTransId = groupDetails.getMobTransId();
//        String mobTransDateTime = groupDetails.getMobTransDateTime();
            String jlgGroupNo = groupDetails.getJlgGroupNo();
            String query = "insert into BSFLLoanRecoveryRequestAudit(LSR_ID,Company_Code,MainCode,Unit_Code,Service_Type,DateTime,Loan_No,Customer_Name,Customer_Mobile,Customer_Mobile_Update,PaidAmount,Group_No,LoanType) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
            con = getConnection1();
            pst = con.prepareStatement(query);
            pst.setString(1, lsrId);
            pst.setString(2, comCode);
            pst.setString(3, mainCode);
            pst.setString(4, unitCode);
            pst.setString(5, serviceType);
            pst.setString(6, dateTime);
            pst.setString(12, jlgGroupNo);
            pst.setString(13, jlgType);

            if (list == null) {
                pst.setString(7, null);
                pst.setString(8, null);
                pst.setString(9, null);
                pst.setString(10, null);
                pst.setString(11, null);
                row = pst.executeUpdate();
            } else {
                BSFLJlgLoanDetails details;
                String loanNumber;
                String amount;
                String custName;
                String custMobile;
                String mobileNoUpdate;
                for (int i = 0; i < list.size(); i++) {
                    details = list.get(i);
                    loanNumber = details.getLoanNumber();
                    amount = details.getCollectedAmount();
                    custName = details.getCustomerName();
                    custMobile = details.getCustMobile();
                    mobileNoUpdate = details.getCustMobUpdation();
                    pst.setString(7, loanNumber);
                    pst.setString(8, custName);
                    pst.setString(9, custMobile);
                    pst.setString(10, mobileNoUpdate);
                    pst.setString(11, amount);

                    row = pst.executeUpdate();
                }
            }
            if (row >= 1) {
                logger.info("Loan Recovery Request Saved Successfully.");
                return true;
            } else {
                logger.info("Loan Recovery Request Not Saved.");
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in saveJLGRecoRequest:" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean saveJLGRecoResponse(BSFLJlgGroupLoanDetails groupDetails) {
        logger.info("Saving JLG Loan Recovery Response.....");


        try {
            String comCode = groupDetails.getCompCode();
            String mainCode = groupDetails.getMainCode();
            String unitCode = groupDetails.getUnitCode();
            String dateTime = DateTimeUtil.getDateTime();
            String transId = groupDetails.getTransId();
            String jlgType = groupDetails.getJlgLoan();
            String status = groupDetails.getStatus();
            reason = groupDetails.getReason();
            String serviceType = groupDetails.getServiceType();


            ArrayList<BSFLJlgLoanDetails> list = groupDetails.getLoanDetailsList();
            int row = 0;
            String lsrId = groupDetails.getLsrId();
            String jlgGroupNo = groupDetails.getJlgGroupNo();
            String query = "insert into BSFLLoanRecoveryResponseAudit(LSR_ID,Company_Code,MainCode,Unit_Code,Service_Type,DateTime,Trans_ID,Loan_No,Customer_Name,Customer_Mobile,PaidAmount,Status,Reason,Group_No,LoanType) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            pst = con.prepareStatement(query);
            pst.setString(1, lsrId);
            pst.setString(2, comCode);
            pst.setString(3, mainCode);
            pst.setString(4, unitCode);
            pst.setString(5, serviceType);
            pst.setString(6, dateTime);
            pst.setString(7, transId);
            pst.setString(12, status);
            pst.setString(13, reason);
            pst.setString(14, jlgGroupNo);
            pst.setString(15, jlgType);

            if (list == null) {
                pst.setString(8, null);
                pst.setString(9, null);
                pst.setString(10, null);
                pst.setString(11, null);

                row = pst.executeUpdate();
            } else {
                BSFLJlgLoanDetails details;
                String loanNumber;
                String amount;
                String custName;
                String custMobile;
                for (int i = 0; i < list.size(); i++) {
                    details = list.get(i);
                    loanNumber = vln.validateLoanNo(details.getLoanNumber());
                    amount = details.getCollectedAmount();
                    custName = details.getCustomerName();
                    custMobile = details.getCustMobile();
                    pst.setString(8, loanNumber);
                    pst.setString(9, custName);
                    pst.setString(10, custMobile);
                    pst.setString(11, amount);
                    row = pst.executeUpdate();
                }
            }
            if (row >= 1) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            logger.error("Ex in saveJLGRecoResponse:" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean saveDelphixRecoRequest(BSFLJlgGroupLoanDetails groupDetails) {
        logger.info("Saving Delphix Loan Recovery Request.....");

        try {
            String comCode = groupDetails.getCompCode();
            String mainCode = groupDetails.getMainCode();
            String unitCode = groupDetails.getUnitCode();
            String serviceType = groupDetails.getServiceType();
            String dateTime = DateTimeUtil.getDateTime();
            String transId = groupDetails.getTransId();
            String jlgType = groupDetails.getJlgLoan();



            ArrayList<BSFLJlgLoanDetails> list = groupDetails.getLoanDetailsList();
            int row = 0;
            String lsrId = groupDetails.getLsrId();
            String jlgGroupNo = groupDetails.getJlgGroupNo();
            String query = "insert into Delphix_Loan_Recovery_Request(LSR_ID,Company_Code,MainCode,Unit_Code,Service_Type,DateTime,Trans_ID,Loan_No,Customer_Name,Customer_Mobile,Customer_Mobile_Update,PaidAmount,SHG_Group_No,LoanType) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            con = getConnection1();
            pst = con.prepareStatement(query);
            pst.setString(1, lsrId);
            pst.setString(2, comCode);
            pst.setString(3, mainCode);
            pst.setString(4, unitCode);
            pst.setString(5, serviceType);
            pst.setString(6, dateTime);
            pst.setString(7, transId);
            pst.setString(13, jlgGroupNo);
            pst.setString(14, jlgType);

            if (list == null) {
                pst.setString(8, null);
                pst.setString(9, null);
                pst.setString(10, null);
                pst.setString(11, null);
                pst.setString(12, null);
                row = pst.executeUpdate();
            } else {
                BSFLJlgLoanDetails details;
                String loanNumber;
                String amount;
                String custName;
                String custMobile;
                String cusMobileUpdate;
                for (int i = 0; i < list.size(); i++) {
                    details = list.get(i);
                    loanNumber = vln.validateLoanNo(details.getLoanNumber());
                    amount = details.getCollectedAmount();
                    custName = details.getCustomerName();
                    custMobile = details.getCustMobile();
                    cusMobileUpdate = details.getCustMobUpdation();

                    pst.setString(8, loanNumber);
                    pst.setString(9, custName);
                    pst.setString(10, custMobile);
                    pst.setString(11, cusMobileUpdate);
                    pst.setString(12, amount);

                    row = pst.executeUpdate();
                }
            }
            if (row >= 1) {
                logger.info("Delphix Loan Recovery Request Saved Successfully.");
                return true;
            } else {
                logger.info("Delphix Loan Recovery Request Not Saved.");
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in saveDelphixRecoRequest:" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean saveDelphixRecoResponse(BSFLJlgGroupLoanDetails groupDetails) throws SQLException {
        logger.info("Saving Delphix Loan Recovery Response.....");

        try {
            String comCode = groupDetails.getCompCode();
            String mainCode = groupDetails.getMainCode();
            String unitCode = groupDetails.getUnitCode();
            String dateTime = DateTimeUtil.getDateTime();
            String transId = groupDetails.getTransId();
            String jlgType = groupDetails.getJlgLoan();
            String status = groupDetails.getStatus();
            reason = groupDetails.getReason();
            String serviceType = groupDetails.getServiceType();


            ArrayList<BSFLJlgLoanDetails> list = groupDetails.getLoanDetailsList();
            int row = 0;
            String lsrId = groupDetails.getLsrId();
            String jlgGroupNo = groupDetails.getJlgGroupNo();
            String query = "insert into Delphix_Loan_Recovery_Response(LSR_ID,Company_Code,MainCode,Unit_Code,Service_Type,DateTime,Trans_ID,Receipt_No,Loan_No,Customer_Name,Customer_Mobile,PaidAmount,Status,Reason,SHG_Group_No,LoanType) "
                    + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            con = getConnection1();
            pst = con.prepareStatement(query);
            pst.setString(1, lsrId);
            pst.setString(2, comCode);
            pst.setString(3, mainCode);
            pst.setString(4, unitCode);
            pst.setString(5, serviceType);
            pst.setString(6, dateTime);
            pst.setString(7, transId);
            pst.setString(13, status);
            pst.setString(14, reason);
            pst.setString(15, jlgGroupNo);
            pst.setString(16, jlgType);

            if (list == null) {
                pst.setString(8, null);
                pst.setString(9, null);
                pst.setString(10, null);
                pst.setString(11, null);
                pst.setString(12, null);
                row = pst.executeUpdate();
            } else {
                BSFLJlgLoanDetails details;
                String loanNumber;
                String amount;
                String custName;
                String custMobile;
                String receiptNo;

                for (int i = 0; i < list.size(); i++) {
                    details = list.get(i);
                    loanNumber = details.getLoanNumber();
                    amount = details.getCollectedAmount();
                    custName = details.getCustomerName();
                    custMobile = details.getCustMobile();
                    receiptNo = details.getReceiptNumber();

                    pst.setString(8, receiptNo);
                    pst.setString(9, loanNumber);
                    pst.setString(10, custName);
                    pst.setString(11, custMobile);
                    pst.setString(12, amount);
                    row = pst.executeUpdate();
                }
            }
            if (row >= 1) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex in saveDelphixRecoResponse:" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
