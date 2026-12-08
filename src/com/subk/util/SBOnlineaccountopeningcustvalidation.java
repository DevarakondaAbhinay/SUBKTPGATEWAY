/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.SBOnlineAccOpeningDao;
import com.subk.dao.TransactionDao;
import com.subk.form.SBAccount;
import java.util.HashMap;

/**
 *
 * @author abhilashd
 */
public class SBOnlineaccountopeningcustvalidation extends SBOnlineAccOpeningDao {

    protected String status;
    protected String reason;
    protected boolean isValid;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public boolean isIsValid() {
        return isValid;
    }

    public void setIsValid(boolean isValid) {
        this.isValid = isValid;
    }

    public SBOnlineaccountopeningcustvalidation(String aadharno, String mobileno) {

        try {
            logger.info("bcoMobile:" + mobileno);
//            logger.info("bcoPin:" + bcoPin);
            logger.info("cusMobile:" + mobileno);
            SBOnlineAccOpeningDao dAO = new SBOnlineAccOpeningDao();
            int count = dAO.Customervalidationcheck(aadharno, mobileno);
            if (count == 0) {
                int ismobileexists = dAO.Customermobilenovalidationcheck(aadharno, mobileno);
                if (ismobileexists >= 3) {
                    isValid = false;
                    status = "s5";
                    reason = "Invalid Customer mobile number mapped to more than 3 accounts";
                } else {
                    isValid = true;
                    status = "00";
                    reason = "Success";
                }
            } else {
                isValid = false;
                status = "s5";
                reason = "Customer Already Exists";
            }

        } catch (Exception e) {
            isValid = false;
            reason = e.getMessage();
        }
    }

}
