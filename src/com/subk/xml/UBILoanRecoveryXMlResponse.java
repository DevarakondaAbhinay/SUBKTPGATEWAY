/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.UBILoanRecoveryForm;
import com.subk.form.UBILoanRecoveryTxnForm;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanRecoveryXMlResponse {

    public String formXmlResponse(UBILoanRecoveryTxnForm transForm) {

        String xml = "";

        xml += "<LoanRecovery>";

        xml += "<Status>" + transForm.getStatus() + "</Status>";
        xml += "<Reason>" + transForm.getReason() + "</Reason>";
        xml += "<SuccesTxnsCount>" + transForm.getSuccessTxnsCount() + "</SuccesTxnsCount>";
        xml += "<FailTxnsCount>" + transForm.getFailTxnsCount() + "</FailTxnsCount>";
        xml += "<TotalTxnAmount>" + transForm.getTotalTransAmount() + "</TotalTxnAmount>";
        xml += "<BcoFloat>" + transForm.getBcoFloat() + "</BcoFloat>";

        if (transForm.getLoanRecoveryTxnList() != null) {
            for (UBILoanRecoveryForm loanForm : transForm.getLoanRecoveryTxnList()) {
                xml += "<Loandata>";
                xml += "<LoanStatus>" + loanForm.getStatus() + "</LoanStatus>";
                xml += "<LoanReason>" + loanForm.getReason() + "</LoanReason>";
                xml += "<TransId>" + loanForm.getTransId() + "</TransId>";
                xml += "<Stan>" + loanForm.getStan() + "</Stan>";
                xml += "<Rrn>" + loanForm.getRrn() + "</Rrn>";
                xml += "<LoanRefNo>" + loanForm.getLoanRefNo() + "</LoanRefNo>";
                xml += "<AccountNo>" + loanForm.getLoanAcNo() + "</AccountNo>";
                xml += "<CustomerName>" + loanForm.getCusName() + "</CustomerName>";
                xml += "<Branch>" + loanForm.getBranch() + "</Branch>";
                xml += "<TerminalId>" + loanForm.getTerminalId() + "</TerminalId>";
                xml += "<BcoName>" + loanForm.getBcoName() + "</BcoName>";
                xml += "<BcoId>" + loanForm.getBcoID() + "</BcoId>";
                xml += "<TransAmount>" + loanForm.getTransAmount() + "</TransAmount>";

                try {
                    String dateTime = loanForm.getTransDatetime();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
                    Date dt = sdf.parse(dateTime);
                    sdf = new SimpleDateFormat("MM/dd/yyyy hh:mm a");
                    dateTime = sdf.format(dt);
                    xml += "<TransDatetime>" + dateTime + "</TransDatetime>";
                } catch (Exception e) {
                }

                xml += "</Loandata>";
            }
        }

        xml += "</LoanRecovery>";
        return xml;


    }
}
