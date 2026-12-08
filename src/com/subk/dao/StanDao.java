/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.dao.ConnectionManager;
import com.uniphore.forms.STANForm;
import com.uniphore.log.Log;
import org.apache.log4j.Logger;
import org.hibernate.Session;

/**
 *
 * @author Murali
 */
public class StanDao extends DatabaseDao {

    private static final String APPLICATION_NAME = "SUBKDB";


    /* public synchronized int getStan(String bankId) throws Exception {
     logger.info("Generating Stan for the bankId " + bankId);
     PreparedStatement pstmt = null;
     String query = "exec PRO_GETSTAN ?";
     pstmt = getPrepareStatement(query);
     pstmt.setString(1, bankId);
     ResultSet rs = pstmt.executeQuery();
     System.out.println("RS:" + rs);
     int stan = 0;
     while (rs.next()) {
     stan = (int) rs.getLong("STAN");
     }
     if (stan == 0) {
     logger.info("Stan generated 0, exception raised");
     throw new Exception("May be no bank found with the given id.");
     }
     logger.info("Stan generated successfully.. STAN: " + stan);
     return stan;
     }*/
    public static synchronized int getStan(String bankId) throws Exception {
        Logger logger = new Log().getLogger(StanDao.class);
        long stanvalue = 0;
        try {
            logger.info("STAN_Generation");
            STANForm sf = new STANForm();
            Session session = ConnectionManager.getHibernateSession(APPLICATION_NAME);
            sf = (STANForm) session.load(STANForm.class, bankId);
            logger.info("STANForm:" + sf);
            session.flush();
            stanvalue = sf.getStanvalue();
            long stanvalue1 = stanvalue + 1;
            sf.setStanvalue(stanvalue1);
            sf.setStanBankID(bankId);
            session.save(sf);
            session.flush();
            logger.info("Stan Value" + stanvalue);
            return (int) stanvalue;
        } catch (Exception errstan) {
            logger.error("Stan error" + errstan.getMessage());
//            errstan.printStackTrace();
            return 0;
        }



    }
}
