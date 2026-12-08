/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.Delphix_Loan_RecoveryDao;
import com.subk.form.YES_Bank_Loan_Details;
import com.subk.form.YES_Bank_SHG_Group_Details;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class YESBankLoanRecoveryUtil {

    private static Log log = new Log();
    private static Logger logger = log.getLogger(YESBankLoanRecoveryUtil.class);

    ;

    public static YES_Bank_SHG_Group_Details decodeDetails(YES_Bank_SHG_Group_Details groupDetails) {


        if (groupDetails.getBcoMobile() != null) {
            groupDetails.setBcoMobile(Base64Coder.decodeString(groupDetails.getBcoMobile()));
        }

        if (groupDetails.getBcoPin() != null) {
            groupDetails.setBcoPin(Base64Coder.decodeString(groupDetails.getBcoPin()));
        }

        if (groupDetails.getShgNumber() != null) {
            groupDetails.setShgNumber(Base64Coder.decodeString(groupDetails.getShgNumber()));
        }



        ArrayList<YES_Bank_Loan_Details> loanDetailsList = groupDetails.getLoanDetailsList();
        if (loanDetailsList != null && !loanDetailsList.isEmpty()) {
            for (int i = 0; i < loanDetailsList.size(); i++) {
                YES_Bank_Loan_Details loanDetails = loanDetailsList.get(i);
                if (loanDetails.getLoanNumber() != null) {
                    loanDetails.setLoanNumber(Base64Coder.decodeString(loanDetails.getLoanNumber()));
                }
                if (loanDetails.getCustomerMobile() != null) {
                    loanDetails.setCustomerMobile(Base64Coder.decodeString(loanDetails.getCustomerMobile()));
                }

                if (loanDetails.getCustomerName() != null) {
                    loanDetails.setCustomerName(Base64Coder.decodeString(loanDetails.getCustomerName()));
                }


                if (loanDetails.getOutstandingAmount() != null) {
                    loanDetails.setOutstandingAmount(Base64Coder.decodeString(loanDetails.getOutstandingAmount()));
                }


                if (loanDetails.getPaidAmount() != null) {
                    loanDetails.setPaidAmount(Base64Coder.decodeString(loanDetails.getPaidAmount()));
                }

                if (loanDetails.getToBeCollectedAmount() != null) {
                    loanDetails.setToBeCollectedAmount(Base64Coder.decodeString(loanDetails.getToBeCollectedAmount()));
                }

            }
        }



        return groupDetails;
    }

    public boolean storeLoanRequestDetails(YES_Bank_SHG_Group_Details groupDetails) {

        logger = log.getLogger(YESBankLoanRecoveryUtil.class);
        logger.info("Storing Loan Request Details");
        String transID = null, transType = null, lsrID = null, shgNo = null, unitCode = null, companyCode = null,serviceType=null,
                repayType = null, mainCode = null, loanNo = null, name = null, mobile = null, toBeCollectedAmt = null, outStandingAmt = null, paidAmout = null;
        HashMap map = new HashMap();
        Delphix_Loan_RecoveryDao dao = null;
        boolean reslt = true;

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String dateTime = sdf.format(new Date());
        try {
            transID = groupDetails.getTransID();
            transType = groupDetails.getTransType();
            lsrID = groupDetails.getLsrID();
            shgNo = groupDetails.getShgNumber();
            unitCode = groupDetails.getUnitCode();
            companyCode = groupDetails.getCompanyCode();
            repayType = groupDetails.getRepayType();
            mainCode = groupDetails.getMainCode();
           serviceType= groupDetails.getServiceType();

            map.put(YES_Bank_Constants.TtransID, transID);
            map.put(YES_Bank_Constants.TserviceType, serviceType);
            map.put(YES_Bank_Constants.TlsrID, lsrID);
            map.put(YES_Bank_Constants.TshgNumber, shgNo);
            map.put(YES_Bank_Constants.TunitCode, unitCode);
            map.put(YES_Bank_Constants.TcompanyCode, companyCode);
            map.put(YES_Bank_Constants.TrepayType, repayType);
            map.put(YES_Bank_Constants.TmainCode, mainCode);
            map.put(YES_Bank_Constants.TdateTime, dateTime);
            

            ArrayList<YES_Bank_Loan_Details> loanDetailsList = groupDetails.getLoanDetailsList();
            System.out.println("Individual Det:" + loanDetailsList);
            if (loanDetailsList != null) {
                for (int i = 0; i < loanDetailsList.size(); i++) {
                    YES_Bank_Loan_Details loanDetails = loanDetailsList.get(i);
                    loanNo = loanDetails.getLoanNumber();
                    name = loanDetails.getCustomerName();
                    mobile = loanDetails.getCustomerMobile();
                    toBeCollectedAmt = loanDetails.getToBeCollectedAmount();
                    outStandingAmt = loanDetails.getOutstandingAmount();
                    paidAmout = loanDetails.getPaidAmount();



                    map.put(YES_Bank_Constants.TloanNumber, loanNo);
                    map.put(YES_Bank_Constants.TcustomerName, name);
                    map.put(YES_Bank_Constants.TcustomerMobile, mobile);
                    map.put(YES_Bank_Constants.TtoBeCollectedAmount, toBeCollectedAmt);
                    map.put(YES_Bank_Constants.ToutstandingAmount, outStandingAmt);
                    map.put(YES_Bank_Constants.TpaidAmount, paidAmout);



                    dao = new Delphix_Loan_RecoveryDao();
                    dao.saveRequestDetails(map);
//                    if (!dao.saveRequestDetails(map)) {
//                        reslt = false;
//                        break;
//                    }
                }
            } else {
                dao = new Delphix_Loan_RecoveryDao();
                dao.saveRequestDetails(map);
            }
            return reslt;
        } catch (Exception e) {
            logger.error("Exception while inserting:" + e.getMessage());
            return false;
        } finally {
            dao.closeDBConnections();
        }
    }

    public boolean storeLoanResponseDetails(YES_Bank_SHG_Group_Details groupDetails) {


        logger.info("Storing Loan Response Details");
        String transID = null, transType = null, lsrID = null, shgNo = null, unitCode = null, companyCode = null,serviceType=null,
                repayType = null, mainCode = null, loanNo = null, name = null, mobile = null, toBeCollectedAmt = null, outStandingAmt = null, paidAmout = null, status = null, reason = null;
        HashMap map = new HashMap();
        Delphix_Loan_RecoveryDao dao = null;
        boolean reslt = true;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String dateTime = sdf.format(new Date());
        try {
            transID = groupDetails.getTransID();
            transType = groupDetails.getTransType();
            lsrID = groupDetails.getLsrID();
            shgNo = groupDetails.getShgNumber();
            unitCode = groupDetails.getUnitCode();
            companyCode = groupDetails.getCompanyCode();
            repayType = groupDetails.getRepayType();
            mainCode = groupDetails.getMainCode();
            status = groupDetails.getStatus();
            reason = groupDetails.getReason();
            serviceType= groupDetails.getServiceType();

            map.put(YES_Bank_Constants.TtransID, transID);
             map.put(YES_Bank_Constants.TserviceType, serviceType);
            map.put(YES_Bank_Constants.TlsrID, lsrID);
            map.put(YES_Bank_Constants.TshgNumber, shgNo);
            map.put(YES_Bank_Constants.Tstatus, status);
            map.put(YES_Bank_Constants.Treason, reason);
            map.put(YES_Bank_Constants.TdateTime, dateTime);

            ArrayList<YES_Bank_Loan_Details> loanDetailsList = groupDetails.getLoanDetailsList();
            dao = new Delphix_Loan_RecoveryDao();
            if (loanDetailsList != null || !loanDetailsList.isEmpty()) {
                for (int i = 0; i < loanDetailsList.size(); i++) {
                    YES_Bank_Loan_Details loanDetails = loanDetailsList.get(i);
                    loanNo = loanDetails.getLoanNumber();
                    name = loanDetails.getCustomerName();
                    mobile = loanDetails.getCustomerMobile();
                    toBeCollectedAmt = loanDetails.getToBeCollectedAmount();
                    outStandingAmt = loanDetails.getOutstandingAmount();
                    paidAmout = loanDetails.getPaidAmount();


                    map.put(YES_Bank_Constants.TloanNumber, loanNo);
                    map.put(YES_Bank_Constants.TcustomerName, name);
                    map.put(YES_Bank_Constants.TcustomerMobile, mobile);
                    map.put(YES_Bank_Constants.TtoBeCollectedAmount, toBeCollectedAmt);
                    map.put(YES_Bank_Constants.ToutstandingAmount, outStandingAmt);
                    map.put(YES_Bank_Constants.TpaidAmount, paidAmout);
                    map.put(YES_Bank_Constants.TunitCode, unitCode);
                    map.put(YES_Bank_Constants.TcompanyCode, companyCode);
                    map.put(YES_Bank_Constants.TrepayType, repayType);
                    map.put(YES_Bank_Constants.TmainCode, mainCode);
                  


                    if (!dao.saveResponseDetails(map)) {
                        reslt = false;
                        break;
                    }
                }
            } else {
                dao = new Delphix_Loan_RecoveryDao();
                dao.saveResponseDetails(map);
            }
            return reslt;
        } catch (Exception e) {
            logger.error("Exception while inserting:" + e.getMessage());
            return false;
        } finally {
            dao.closeDBConnections();
        }
    }
}
