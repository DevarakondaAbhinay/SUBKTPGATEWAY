/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.TransactionDao;
import com.subk.dao.UBILoanRecoveryDao;
import com.subk.form.UBILoanRecoveryForm;
import com.subk.form.UBILoanRecoveryMasterForm;
import com.subk.form.UBILoanRecoveryTxnForm;
import com.subk.util.Constants;
import com.subk.util.MyException;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanRecoveryTxnValidator extends TransactionValidator {

    private UBILoanRecoveryTxnForm txnForm;

    public UBILoanRecoveryTxnValidator(UBILoanRecoveryTxnForm txnForm) {
        this.txnForm = txnForm;
    }

    public boolean isValid() {

        if (!isValidTxn() || !isBcoHaveValidFloat(txnForm.getBcoId(), Float.valueOf(txnForm.getTotalTransAmount()), Constants.DEC_FLOAT_FLAG)) {
            return false;
        }


        return true;
    }

    public boolean isValidTxn() {

        List<UBILoanRecoveryForm> loansList = txnForm.getLoanRecoveryTxnList();
        UBILoanRecoveryDao recoveryDao = null;
        TransactionDao tDao = null;

        try {
            int bcoID = txnForm.getBcoId();
            UBILoanRecoveryMasterForm masterForm = null;
            UBILoanRecoveryMasterForm.LoanRecoveryMasterForm loanData = null;

            double totalAmount = 0;

            recoveryDao = new UBILoanRecoveryDao();
            tDao = new TransactionDao();
            for (UBILoanRecoveryForm loanForm : loansList) {
                masterForm = recoveryDao.getLoanMasterData(Integer.valueOf(loanForm.getLoanRefNo()));
                if (masterForm == null) {
                    reason = "Invalid Loan refId";
                    loanForm.setStatus("S5");
                    loanForm.setReason(reason);
//                    return false;
                    continue;

                }
                loanData = masterForm.getLoandata().get(0);
                loanForm.setLoanAcNo(loanData.getAccountNo());
                loanForm.setCusName(loanData.getAccountName());
                loanForm.setBranch(loanData.getBranchName());
                int bcoId = loanData.getBcoId();;
                if (bcoID != bcoId) {
                    reason = "BC is not autherized for this loan recovery";
                    loanForm.setStatus("S5");
                    loanForm.setReason(reason);
//                    return false;
                    continue;
                }
                if (loanData.getRecoveryStatus().equalsIgnoreCase("Y")) {
                    reason = "Recovery is already done for loan account no:" + loanData.getAccountNo();
                    loanForm.setStatus("S5");
                    loanForm.setReason(reason);
//                    return false;
                    continue;
                }
//                totalAmount +=Double.valueOf(loanForm.getTransAmount());
            }
            logger.info("Total Amount" + Double.valueOf(txnForm.getTotalTransAmount()));
            logger.info("Calculated total amount:" + totalAmount);
//            if (totalAmount != Double.valueOf(txnForm.getTotalTransAmount())) {
//                reason = "Total transaction amount is not matched to cumulative loans amount";
//                return false;
//            }
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            return false;
        } finally {
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            if (recoveryDao != null) {
                recoveryDao.closeDBConnections();
            }
        }


        return true;
    }
}
