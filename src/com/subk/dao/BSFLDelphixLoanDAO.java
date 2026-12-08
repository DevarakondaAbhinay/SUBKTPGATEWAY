package com.subk.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import oracle.jdbc.OracleTypes;
import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.validator.BSFLJLGValidator;
import com.uniphore.log.Log;
import java.util.ArrayList;
import org.apache.log4j.Logger;

/**
 *
 * @author subashkumar.s
 */
public class BSFLDelphixLoanDAO extends DelphixLoanDAO {

    boolean result = false;
    private BSFLJLGValidator vln = new BSFLJLGValidator();
    private Logger logger = new Log().getLogger(BSFLDelphixLoanDAO.class);
    private String reason;

    public String getReason() {
        return reason;
    }

    public BSFLDelphixLoanDAO() throws Exception {
    }

    public BSFLJlgGroupLoanDetails callJlgQry(String comCode, String mainCode, String unitCode, String jlgType, String jlgLoanNo, String lsrid)
            throws SQLException {
        BSFLJlgGroupLoanDetails grpDetailsList = new BSFLJlgGroupLoanDetails();
        String query = "{call jlg_loans_qry(?,?,?,?,?,?,?,?)}";
        logger.info(query);
        cstmt = con.prepareCall(query);
        cstmt.setString(1, comCode);
        cstmt.setString(2, mainCode);
        cstmt.setString(3, unitCode);
        cstmt.setString(4, jlgType);
        cstmt.setString(5, jlgLoanNo);
        cstmt.setString(6, lsrid);
        cstmt.registerOutParameter(7, OracleTypes.CURSOR);
        cstmt.registerOutParameter(8, OracleTypes.VARCHAR);
        cstmt.execute();

        rs = (ResultSet) cstmt.getObject(7);
        String errorMsg = cstmt.getString(8);
        log.info("errorMsg : " + errorMsg);

        String loanNo = null;
        String customerName = null;
        String osAmount = null;
        String odAmount = null;
        String odDays = null;
        String tobecollAmt = null;
        String repayType = null;
        String cusMobile = null;
        String jlgGroup=null;

        if (rs != null) {
            log.info("COM_CODE : " + comCode);
            log.info("MAIN_CODE : " + mainCode);
            log.info("UNIT_CODE : " + unitCode);
            log.info("LSR_ID :" + lsrid);

            grpDetailsList.setLsrId(lsrid);
            grpDetailsList.setCompCode(comCode);
            grpDetailsList.setMainCode(mainCode);
            grpDetailsList.setUnitCode(unitCode);
            ArrayList<BSFLJlgLoanDetails> detailsList = new ArrayList<BSFLJlgLoanDetails>();
            while (rs.next()) {
                loanNo = rs.getString("LOAN_NO");
                customerName = rs.getString("CLIENT_NAME");
                osAmount = rs.getString("OS_AMT");
                odAmount = rs.getString("OD_AMT");
                odDays = rs.getString("OD_DAYS");
                tobecollAmt = rs.getString("TO_BE_COLL_AMT");
                repayType = rs.getString("TO_BE_COLL_REPAY_SCHEDULE");
                cusMobile = rs.getString("PHONE_NO");
//               jlgGroup= rs.getString("group_no");
                 jlgGroup= " ";
                log.info("LOAN_NO:" + loanNo);
                log.info("CUSTOMER_NAME:" + customerName);
                log.info("OS_AMOUNT :" + osAmount);
                log.info("OD_AMOUNT:" + odAmount);
                log.info("OD_DAYS:" + odDays);
                log.info("TO_BE_COLL_AMT:" + tobecollAmt);
                log.info("TO_BE_COLL_REPAY_SCHEDULE :" + repayType);
                log.info("PHONE_NUMBER:" + cusMobile);
                log.info("Group no:" +jlgGroup);

                BSFLJlgLoanDetails details = new BSFLJlgLoanDetails();
                details.setLoanNumber(loanNo);
                details.setCustomerName(customerName);
                details.setOsAmount(osAmount);
                details.setOdAmount(odAmount);
                details.setOdDays(odDays);
                details.setTobecollAmount(tobecollAmt);
                details.setTobecollrepaySchedule(repayType);
                details.setCustMobile(cusMobile);
                detailsList.add(details);
                
            }
            grpDetailsList.setJlgGroupNo(jlgGroup);
            grpDetailsList.setLoanDetailsList(detailsList);
            grpDetailsList.setStatus("00");
            grpDetailsList.setReason("SUCCESS");
        } else {
            grpDetailsList.setStatus("S5");
            grpDetailsList.setReason(errorMsg);
        }
        return grpDetailsList;
    }

    public BSFLJlgGroupLoanDetails callJlgRecovery(String comCode, String mainCode, String unitCode, String transId, BSFLJlgGroupLoanDetails groupDetails) throws SQLException {
        boolean result = false;

        con.setAutoCommit(false);
        String lsrId = groupDetails.getLsrId();
        String crtdBy = lsrId;
        String cntrlNum = transId;
        ArrayList<BSFLJlgLoanDetails> list = groupDetails.getLoanDetailsList();
        logger.info("preparing to call jlg_rec stored procedure......");
        logger.info("comCode:" + comCode);
        logger.info("mainCode:" + mainCode);
        logger.info("unitCode:" + unitCode);
        logger.info("lsrId:" + lsrId);
        logger.info("transId:" + transId);
        logger.info("crtdBy:" + crtdBy);
        logger.info("Cntrl Number :" + cntrlNum);
        String query = "{call jlg_rec(?,?,?,?,?,?,?,?,?,?,?)}";
        logger.info(query);
        BSFLJlgLoanDetails details;
        String loanNumber;
        String amount;
        for (int i = 0; i < list.size(); i++) {
            details = list.get(i);
            loanNumber = vln.validateLoanNo(details.getLoanNumber());
            amount = details.getCollectedAmount();
            logger.info("loanNo:" + loanNumber);
            logger.info("Collected Amount:" + amount);
            cstmt = con.prepareCall(query);
            cstmt.setString(1, comCode);
            cstmt.setString(2, mainCode);
            cstmt.setString(3, unitCode);
            cstmt.setString(4, loanNumber);
            cstmt.setString(5, crtdBy);
            cstmt.setString(6, amount);
            cstmt.setString(7, transId); //v_tRN_ID IN OUT
            cstmt.registerOutParameter(7, OracleTypes.VARCHAR); //v_tRN_ID OUT
            cstmt.registerOutParameter(8, OracleTypes.VARCHAR); //O_STATUS OUT
            cstmt.registerOutParameter(9, OracleTypes.VARCHAR); //V_RECEIPT_NO OUT
            cstmt.setString(10, cntrlNum);
            cstmt.registerOutParameter(10, OracleTypes.VARCHAR); //V_IN_CNTRL_NO IN OUT
            cstmt.registerOutParameter(11, OracleTypes.VARCHAR); //v_errmsg OUT

            logger.info("Executing:" + query);
            cstmt.execute();

            String delphixTransId = cstmt.getString(7);
            log.info("Delphix TransId:" + delphixTransId);
            details.setDelphixTransId(delphixTransId);
            String status = cstmt.getString(8);
            log.info("status:" + status);
            groupDetails.setStatus(status);
            String receiptNo = cstmt.getString(9);
            log.info("receiptNo:" + receiptNo);
            details.setReceiptNumber(receiptNo);
            String subkTransId = cstmt.getString(10);
            reason = cstmt.getString(11);
            log.info("reason:" + reason);
            groupDetails.setReason(reason);
            logger.info("delphixTransId:" + delphixTransId);
            logger.info("Status:" + status);
            logger.info("receipt Number:" + receiptNo);

            logger.info("subkTransId :" + subkTransId);
            logger.info("reason:" + reason);

            callMobRecStatUpdate(status, amount, receiptNo, crtdBy, reason, comCode, mainCode, unitCode, transId, loanNumber, cntrlNum);

            if (!status.equalsIgnoreCase("SUCCESS")) {
                groupDetails.setStatus("S5");
                groupDetails.setReason(reason);
                result = false;
                break;
            }
            result = true;
        }
        if (result) {
            groupDetails.setStatus("00");
            groupDetails.setReason("SUCCESS");
            con.commit();
        } else {
            con.rollback();
        }
        return groupDetails;
    }

    public void callMobRecStatUpdate(String status, String amount, String receiptNumber, String crtdBy, String reason, String comCode,
            String mainCode, String unitCode, String transId, String loanNumber, String cntrlNum) throws SQLException {
        logger.info("preparing to call mob_rec_stat_upd......");
        String query = "{call mob_rec_stat_upd(?,?,?,?,?,?,?,?,?,?)}";

        cstmt = con.prepareCall(query);
        cstmt.setString(1, status);
        cstmt.setString(2, amount);
        cstmt.setString(3, receiptNumber);
        cstmt.setString(4, crtdBy);
        cstmt.setString(5, reason);
        cstmt.setString(6, comCode);
        cstmt.setString(7, mainCode);
        cstmt.setString(8, unitCode);
        cstmt.setString(9, loanNumber);
        cstmt.setString(10, transId);

        logger.info("mob_rec_stat_upd result : " + cstmt.executeUpdate());
    }

    public boolean mobileNosUpdation(String comCode, String mainCode, String unitCode, BSFLJlgGroupLoanDetails groupDetails) {
        boolean result = false;
        try {
            String lsrId = groupDetails.getLsrId();
            ArrayList<BSFLJlgLoanDetails> indivList = groupDetails.getLoanDetailsList();


            con.setAutoCommit(false);

            BSFLJlgLoanDetails loanDetails;
            String loanNo;
            String mobileNo;
            String mobileNoUpdation;


            for (int i = 0; i < indivList.size(); i++) {
                loanDetails = indivList.get(i);
                loanNo = vln.validateLoanNo(loanDetails.getLoanNumber());
                mobileNo = loanDetails.getCustMobile();
                mobileNoUpdation = loanDetails.getCustMobUpdation();
                logger.info("MOBILE UPDATION:" + mobileNoUpdation);
                if (mobileNoUpdation != null && mobileNoUpdation.equalsIgnoreCase("YES")) {
                    String query = "{call phone_no_upd(?,?,?,?,?,?,?)}";
                    logger.info("COM CODE:" + comCode);
                    logger.info("MAIN CODE:" + mainCode);
                    logger.info("UNIT CODE:" + unitCode);
                    logger.info("LSR ID:" + lsrId);
                    logger.info("LOAN NUMBER:" + loanNo);
                    logger.info("CUSTOMER MOB:" + mobileNo);

                    cstmt = con.prepareCall(query);
                    cstmt.setString(1, comCode);
                    cstmt.setString(2, mainCode);
                    cstmt.setString(3, unitCode);
                    cstmt.setString(4, loanNo);
                    cstmt.setString(5, lsrId);
                    cstmt.setString(6, mobileNo);
                    cstmt.registerOutParameter(7, OracleTypes.VARCHAR);
                    cstmt.execute();
                    String status = cstmt.getString(7);
                    logger.info("MOBILE UPDATION STATUS:" + status);
                    con.commit();
                    result = true;
                }
            }
            return result;
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return result;
    }

    public BSFLJlgGroupLoanDetails callBODProc(String comCode, String mainCode, String unitCode, String lsrid)
            throws SQLException {
        BSFLJlgGroupLoanDetails grpDetailsList = new BSFLJlgGroupLoanDetails();
        String query = "{call GET_HR_LOAN_DTL(?,?,?)}";
        cstmt = con.prepareCall(query);
        cstmt.setString(1, unitCode);
        cstmt.setString(2, lsrid);
        cstmt.registerOutParameter(3, OracleTypes.CURSOR);
        cstmt.execute();

        rs = (ResultSet) cstmt.getObject(3);
        if (rs != null) {
            grpDetailsList.setLsrId(lsrid);
            grpDetailsList.setCompCode(comCode);
            grpDetailsList.setMainCode(mainCode);
            grpDetailsList.setUnitCode(unitCode);
            ArrayList<BSFLJlgLoanDetails> detailsList = new ArrayList<BSFLJlgLoanDetails>();
            while (rs.next()) {
                BSFLJlgLoanDetails details = new BSFLJlgLoanDetails();
                details.setJlgNumber(rs.getString("JLG_NO"));
                details.setLoanNumber(rs.getString("LOAN_NO"));
                details.setCustomerName(rs.getString("CUST_NAME"));
                details.setOsAmount(rs.getString("OS_AMT"));
                details.setOdAmount(rs.getString("OD_AMT"));
                details.setOdDays(rs.getString("OD_DAYS"));
                details.setTobecollAmount(rs.getString("TOBE_COLL"));
                details.setTobecollrepaySchedule(rs.getString("TOBE_COLL_SCH"));
                details.setCustMobile(rs.getString("MOBILE_NO"));
                detailsList.add(details);
            }
            grpDetailsList.setLoanDetailsList(detailsList);
        }
        return grpDetailsList;
    }
}