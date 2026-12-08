/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.LoanAccountOpenstatus;
import com.subk.form.LoanOriginationForm;
import java.sql.ResultSet;

/**
 *
 * @author abhilashd
 */
public class AccountopenstatusResultsetMapper {

    public boolean mapResultset(LoanAccountOpenstatus form, ResultSet rs) throws Exception {

        form.setApplicationid(rs.getString("Applicationid"));
        form.setApplicantName(rs.getString("ApplicantName"));
        form.setUhUpdateddatetime(rs.getString("UHUpdateddatetime"));
        form.setBankupdateddatetime(rs.getString("Bankupdateddatetime"));
        form.setSavingaccountno(rs.getString("Savingaccountno"));
        form.setSavingAccountOpenDate(rs.getString("SavingAccountOpenDate"));
        form.setSavingAccountOpenstatus(rs.getString("SavingAccountOpenStatus"));
        form.setSavingRemarks(rs.getString("SavingRemarks"));
        form.setLoanAcNo(rs.getString("LoanAcNo"));
        form.setLoanAccountOpenDate(rs.getString("LoanAccountOpenDate"));
        form.setLoanAccountOpenstatus(rs.getString("LoanAccountOpenStatus"));
        form.setLoanRemarks(rs.getString("LoanRemarks"));
        return true;
    }
}
