/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import java.util.ArrayList;

/**
 *
 * @author Ramakrishna
 */
public class BSFLJLGValidator {

    public String validateLoanNo(String loanNo) {
        String zeros = "";
        if (loanNo.length() != 7) {
            for (int i = 0; i < (7 - loanNo.length()); i++) {
                zeros += "0";
            }
        }
        loanNo = zeros + loanNo;
        return loanNo;
    }

    public boolean isValidRequest(BSFLJlgGroupLoanDetails grpDetails) {
        ArrayList<BSFLJlgLoanDetails> detailsList = grpDetails.getLoanDetailsList();
        boolean flag = false;
        for (int i = 0; i < detailsList.size(); i++) {
            BSFLJlgLoanDetails indDetails = detailsList.get(i);
            if (indDetails.getLoanNumber() != null && !"".equals(indDetails.getLoanNumber()) && indDetails.getCollectedAmount() != null && !"".equals(indDetails.getCollectedAmount())) {
                String loanNo = indDetails.getLoanNumber();
                indDetails.setLoanNumber(validateLoanNo(loanNo));

                flag = true;
            } else {
                flag = false;
            }
        }
        return flag;

    }
}
