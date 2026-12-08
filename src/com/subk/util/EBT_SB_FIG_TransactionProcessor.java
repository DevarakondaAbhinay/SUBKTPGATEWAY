/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.EBTDao;
import com.subk.form.FIG_TransactionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class EBT_SB_FIG_TransactionProcessor extends SB_FIG_TransactionProcessor {

    public EBT_SB_FIG_TransactionProcessor(FIG_TransactionForm figForm) {
        super(figForm);

    }

    @Override
    public boolean updateBcofloat() {

        try {
            EBTDao ebtDao = new EBTDao();
            boolean rslt = ebtDao.updateEbtForBcoCustomer(transID, bcoId, custMobile, Integer.valueOf(transAmt));
            logger.info("EBT update status:" + rslt);
            if (!rslt) {
                status = "S30";
                reason = ebtDao.getReason();
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
        return true;
    }
}
