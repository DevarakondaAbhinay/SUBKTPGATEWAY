package com.subk.ubiekyc.dao;

import com.subk.dao.DatabaseDao;
import com.subk.dao.StanDao;
import com.subk.ubiekyc.model.BCOProfile;
import com.uniphore.forms.STANForm;
import com.uniphore.dao.ConnectionManager;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Session;

/**
 *
 * @author subashkumar.s
 */
public class EkycDao {
    private static String APPLICATION_NAME;

    /**
     * @return the APPLICATION_NAME
     */
    public static String getAPPLICATION_NAME() {
        return APPLICATION_NAME;
    }

    /**
     * @param aAPPLICATION_NAME the APPLICATION_NAME to set
     */
    public static void setAPPLICATION_NAME(String aAPPLICATION_NAME) {
        APPLICATION_NAME = aAPPLICATION_NAME;
    }
    Logger log = Logger.getLogger(EkycDao.class);
    public static synchronized int getStan(String bankId) {
        Logger logger = Logger.getLogger(EkycDao.class);
        Session session = null;
        long stanvalue = 0;
        try {
            session = ConnectionManager.getHibernateSession(APPLICATION_NAME);
            logger.info("STAN_Generation");
            STANForm sf = new STANForm();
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
            return 0;
        }
    }

    public String getTerminalId(String mobileno){
        BCOProfile bcProfile = null;
        List<BCOProfile> list= null;
        Session session = null;
        log.info("mobileno: "+mobileno);
        String query = "from BCOProfile where mobileno= :mobileno";
        try {
            session = ConnectionManager.getHibernateSession(APPLICATION_NAME);
            list= session.createQuery(query)
                .setParameter("mobileno", mobileno)
                .list();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        if(list.size()>0){
            bcProfile = (BCOProfile)list.get(0);
            return bcProfile.getTerminalid();
            
        }else{
            return null;
        }
    }
    public String getBankAssociated(String mobileno){
        BCOProfile bcProfile = null;
        Session session = null;
        List<BCOProfile> list = null;
        log.info("mobileno: "+mobileno);
        String query = "from BCOProfile where mobileno= :mobileno";
        try {
            session = ConnectionManager.getHibernateSession(APPLICATION_NAME);
            list= session.createQuery(query)
                .setParameter("mobileno", mobileno)
                .list();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        if(list.size()>0){
            bcProfile = (BCOProfile)list.get(0);
            return bcProfile.getBankAssociated();
        }else{
            return null;
        }
    }
    
     public Long saveOrUpdateObject(Object object) throws Exception {
        log.info("**************Ekyc Request or response saveOrUpdateObject Dao Start************ ");
        Session session = null;
        Long userrefNumber = 0l;
//        session=getSession();
        try{
       session = ConnectionManager.getHibernateSession(APPLICATION_NAME);
         userrefNumber = (Long) session.save(object);
        }catch(Exception e){
            e.printStackTrace();
            log.info("saveOrUpdateObject Exception Occured ::: "+e.getMessage());
        }
        System.out.println("saveOrUpdateObject    " + userrefNumber);
        session.flush(); 
        session.clear();
        log.info("**************Ekyc Request or response saveOrUpdateObject Dao End************ ");
        return userrefNumber;
    }
    
}
