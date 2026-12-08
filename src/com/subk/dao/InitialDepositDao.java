/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.InitialDepositDetailsForm;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class InitialDepositDao extends TransactionDao {

    public boolean insertRDCutomerDetails(String cusMobile, String termType, int amountI) {
        try {
            String query = "insert into RD_Cus_Details(Cus_MobileNo,TermType,TermAmt) values ('" + cusMobile + "','" + termType + "'," + amountI + ")";
            logger.info(query);
            int rslt = executeUpdate(query);
            logger.info(rslt);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.info("Ex:" + e.getMessage());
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

    public InitialDepositDetailsForm getInitialDepositDetails(String customerMobile, String acType) {

        InitialDepositDetailsForm initialDepositDetails = null;
        try {
//            String detailQuery = "from InitialDepositDetailsForm where cusMobileNo='" + customerMobile + "' and acType='" + acType + "'";
            String detailQuery = "select ID,CusMobileNo,AcType,amount,BankName,DepositDateTime,DownloadDateTime,AcStatus,RefundStatus,Remarks,Trans_ID,BCO_ID,STAN from InitialDeposit_details where CusMobileNo='" + customerMobile + "' and AcType='" + acType + "'";

            logger.info("Query to get details:" + detailQuery);

            List detailList = executeRawQuery(detailQuery);
            if (detailList.isEmpty()) {
                logger.info("Initial Deposit Details are not found.");
                return null;
            }

            initialDepositDetails = new InitialDepositDetailsForm();
            HashMap map = (HashMap) detailList.get(0);
            
            initialDepositDetails.setId(String.valueOf(map.get("ID")));
            initialDepositDetails.setCusMobileNo(customerMobile);
            initialDepositDetails.setAcType(String.valueOf(map.get("AcType")));
            
            BigDecimal bd=new BigDecimal(String.valueOf(map.get("amount")));
            
            initialDepositDetails.setAmount(bd.intValue());
            initialDepositDetails.setBankName(String.valueOf(map.get("BankName")));
            initialDepositDetails.setDepositDateTime(String.valueOf(map.get("DepositDateTime")));
            initialDepositDetails.setDownloadDateTime(String.valueOf(map.get("DownloadDateTime")));
            initialDepositDetails.setAcStatus(String.valueOf(map.get("AcStatus")));
            initialDepositDetails.setRefundStatus(String.valueOf(map.get("RefundStatus")));
            initialDepositDetails.setRemarks(String.valueOf(map.get("Remarks")));
            bd=new BigDecimal(String.valueOf(map.get("Trans_ID")));
            initialDepositDetails.setTransID(bd.longValue());
             bd=new BigDecimal(String.valueOf(map.get("BCO_ID")));
            initialDepositDetails.setBcoID(bd.longValue());
            bd=new BigDecimal(String.valueOf(map.get("STAN")));
            initialDepositDetails.setStan(bd.longValue());
//            initialDepositDetails = (InitialDepositDetailsForm) detailList.get(0);
            
//            logger.info("initialDepositDetails:" + initialDepositDetails);

            return initialDepositDetails;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return initialDepositDetails;
        }

    }

    public List getAcTypeDetails(String bank) {

        try {
//            String queryAccTypeDetails = "select AcCode,AcDesc,Amount from master_accounttype where bank='" + bank + "' and AcCode!='04'";
            String queryAccTypeDetails = "select AcCode,AcDesc from master_accounttype where bank='" + bank + "' and AcCode!='04'";
            return executeRawQuery(queryAccTypeDetails);
        } catch (Exception e) {
            logger.error("EX:" + e.getMessage());
            return null;
        }
    }

    public List getcustomerInitialDepositDetails(String cusMobileNo, String accType) {
        String query = "select * from InitialDeposit_details where CusMobileNo='" + cusMobileNo + "' and AcType='" + accType + "'";
        logger.info(query);
        return executeRawQuery(query);

    }
}
