/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.RecurringDepositDao;
import com.uniphore.log.Log;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class RecurringDepositValidator extends TransactionValidator{

    Log log = new Log();
    Logger logger = log.getLogger(RecurringDepositValidator.class);
    private String reason;

    public String getReason() {
        return reason;
    }

    public boolean isValidateTxnAmt(String cusMobile, int amt) {

        RecurringDepositDao rdDao = new RecurringDepositDao();
        try {
            boolean detailsFlag = rdDao.readRDDetails(cusMobile);
            if (!detailsFlag) {
                reason = "Customer Recurring Deposit details are not found in Server";
                return false;
            }
            float termAmt = Float.parseFloat(rdDao.getTermAmt());
            logger.info("Amt:" + amt);
            logger.info("Term amt:" + termAmt);
            logger.info("hi:" + amt % Math.round(termAmt));
            if (amt % Math.round(termAmt) != 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:"+e.getMessage());
            reason = "Unable to verify";
            return false;
        }
    }
}
