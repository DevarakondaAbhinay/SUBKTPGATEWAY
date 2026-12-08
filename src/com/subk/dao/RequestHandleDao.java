/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.MyException;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class RequestHandleDao extends TransactionDao {

    public List getBlockedUrls() {
        try {
            String query = "select Url,Reason from BlockedUrl where BlockStatus='Y'";
            logger.info(query);
            List list = executeRawQuery(query);;
            logger.info(list);
            return list;
        } catch (Exception e) {
          logger.error(MyException.getExceptionLog(e));
            return null;
        }
    }
}
