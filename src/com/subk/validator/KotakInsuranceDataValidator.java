/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.KotakInsuranceDataDao;
import com.subk.util.MyException;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class KotakInsuranceDataValidator extends TransactionValidator {

    public boolean isValidApplicationNo(long applicationNo) {

        KotakInsuranceDataDao dao = new KotakInsuranceDataDao();
        boolean flag = false;
        reason = "invalid application number series";
        try {
            List list = dao.getAllowedSeries();
            logger.info("Allowed series:" + list);
            if (list == null || list.isEmpty()) {
                reason = "ApplicationNo series are not available in database";
                return false;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                long start = (Long) map.get("StartNo");
                long end = (Long) map.get("EndNo");
                if (start <= applicationNo && end >= applicationNo) {
                    flag = true;
                    break;
                }
            }
            return flag;

        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to validate ApplicationNo";
            return false;
        }
    }
}
