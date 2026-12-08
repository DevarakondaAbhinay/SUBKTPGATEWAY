/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.BSFLLoanRecoveryDao;

/**
 *
 * @author Ramakrishna-IT
 */
public class BSFLLoanRecoveryValidator extends TransactionValidator {

    public boolean isBSFLoanTxnWithinLimits(String loanNumber,int amount) {
        BSFLLoanRecoveryDao bsflDao = new BSFLLoanRecoveryDao();
        try {
            Integer maxAmount = bsflDao.getBSFLLoanMaxAmtPerTxn();
            if (maxAmount == null) {
                reason = "Max amount per transaction is not defined";
                return false;
            }
            if (amount > maxAmount) {
                reason = "Transaction amount exceeds max limit amount";
                return false;
            }

            Integer perDayTxns = bsflDao.getBSFLLoanNoofTxnsPerDay();
            if (perDayTxns == null) {
                reason = "Number of transactions per day not defined";
                return false;
            }
         int tpCount=   bsflDao.getLoantransCount(loanNumber);
            if (tpCount > perDayTxns) {
                reason = "Transactions exceeds per day transactions limit";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify transaction limits";
            return false;

        }


    }

    private boolean isSKOMapToLSR(String skoMobile) {
        BSFLLoanRecoveryDao bsflDao = new BSFLLoanRecoveryDao();
        try {
            String lsrId = bsflDao.getLSRMappedToSKO(skoMobile);
            if (lsrId != null) {
                return true;
            } else {
                reason = bsflDao.getReason();
                return false;
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            reason = "Unable to verify SKO, LSR mapping";
            return false;
        } finally {
            bsflDao.closeDBConnections();
        }
    }
}
