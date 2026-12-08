/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.UBILoanRecoveryMasterForm;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanRecoveryMasterResultsetMapper {

    Logger logger = Logger.getLogger(UBILoanRecoveryMasterResultsetMapper.class);

    public UBILoanRecoveryMasterForm mapResultset(ResultSet rs) {
        try {
            UBILoanRecoveryMasterForm masterForm = new UBILoanRecoveryMasterForm();
            List<UBILoanRecoveryMasterForm.LoanRecoveryMasterForm> list=new ArrayList<UBILoanRecoveryMasterForm.LoanRecoveryMasterForm>();
            while (rs.next()) {
                UBILoanRecoveryMasterForm.LoanRecoveryMasterForm loanForm = new UBILoanRecoveryMasterForm.LoanRecoveryMasterForm();
                loanForm.setLoanRefNo(rs.getInt("LoanRefNo"));
                loanForm.setBcoId(rs.getInt("BCO_ID"));
                loanForm.setSolId(rs.getString("SolId"));
                loanForm.setBranchName(rs.getString("BranchName"));
                loanForm.setAccountName(rs.getString("AccountName"));
                loanForm.setAccountNo(rs.getString("AccountNo"));
                loanForm.setSchemeCode(rs.getString("SchemeCode"));
                loanForm.setDisbursementAmount(rs.getBigDecimal("DisbursementAmount"));
                loanForm.setInterestRate(rs.getString("InterestRate"));
                loanForm.setCurrentBalance(rs.getBigDecimal("CurrentBalance"));
                loanForm.setDueDate(rs.getString("DueDate"));
                loanForm.setPrincipalDue(rs.getBigDecimal("PrincipalDue"));
                loanForm.setInterestDue(rs.getBigDecimal("InterestDue"));
                loanForm.setTotalDue(rs.getBigDecimal("TotalDue"));
                loanForm.setUpdateDatetime(rs.getString("UpdateDatetime"));
                loanForm.setRecoveryStatus(rs.getString("RecoveryStatus"));
               list.add(loanForm);
            }
            masterForm.setLoandata(list);
            return masterForm;
        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
           
            return null;
        }
    }
}
