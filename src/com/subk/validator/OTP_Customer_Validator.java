/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.OTP_Dao;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.util.ArrayList;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class OTP_Customer_Validator {

    private String reason;
    Log log = new Log();
    Logger logger = log.getLogger(OTP_Customer_Validator.class);

    public String getReason() {
        return reason;
    }

    public boolean isFailureLimitReached(String mobileNo) {
        try {
            OTP_Dao otpDao = new OTP_Dao();
            int cnt = otpDao.getFailureCount(mobileNo);
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String blockLimit = rb.getString("FailureBlockLimit");
            if (blockLimit == null) {
                logger.info("Failure Block limit is not definied in server");
                reason = "Failure Block limit is not definied in server";
                return true;
            }
            int blockLmt = Integer.parseInt(blockLimit);
            if (cnt >= blockLmt) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify OTP Failure limit";
            return false;
        }
    }
}
