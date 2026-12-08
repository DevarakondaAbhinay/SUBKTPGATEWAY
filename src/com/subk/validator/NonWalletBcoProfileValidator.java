/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.NonWalletReplenishmentDao;
import com.uniphore.log.Log;
import java.util.List;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class NonWalletBcoProfileValidator {

    private Log log = new Log();
    private Logger logger = log.getLogger(NonWalletBcoProfileValidator.class);
    private String reason;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public boolean isBcoAvailable(String bcoId) {
        NonWalletReplenishmentDao nonWalletDao = new NonWalletReplenishmentDao();
        try {
            List list = nonWalletDao.getNonWalletBcoProfile(bcoId);
            if (list==null|| list.isEmpty()) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }

    public boolean isBcoMappedToFS(String bcoId, String fsId) {

        boolean mappingFlag = false;
        try {
            NonWalletReplenishmentDao nonWalletDao = new NonWalletReplenishmentDao();
            String bcos = nonWalletDao.getNonWalletBcsMappedToFS(Integer.valueOf(fsId));
            logger.info("bcoids mapped:"+bcos);
            if (bcos == null || bcos.equalsIgnoreCase("")) {
                reason="No Bco mapped to Staff";
                return false;
            }
            String[] bcoIds = bcos.split("\\|");
            for (int i = 0; i < bcoIds.length; i++) {
                if (bcoId.equalsIgnoreCase(bcoIds[i])) {
                    mappingFlag = true;
                    break;
                }
            }
            if(!mappingFlag)
                reason="BCO not mapped Staff";
            return mappingFlag;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason="Unable to verify mapping ";
            return false;
        }

    }
}
