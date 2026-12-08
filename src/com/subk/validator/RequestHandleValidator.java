/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.RequestHandleDao;
import com.subk.util.MyException;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class RequestHandleValidator extends Validations {

    public boolean isUrlBlocked(String url) {
        RequestHandleDao rDao = new RequestHandleDao();

        try {
            List list = rDao.getBlockedUrls();
            if (list == null || list.isEmpty()) {
                return false;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                String path = (String) map.get("Url");

                if (url.contains(path)) {
                    reason = (String) map.get("Reason");
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            return true;
        }
    }
}
