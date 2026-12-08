/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

/**
 *
 * @author Subk
 */
public class STAN_Generation {
//    Log log=new Log();
//    Logger logger=log.getLogger(STAN_Generation.class);
//    
//     synchronized public long getStan(Session session_subk, String application_name, String bankID) throws Exception {
//        long stanvalue = 0;
//        try {
//            logger.info("STAN_Generation");
//            STANForm sf = new STANForm();
//            //check session
//            session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
//            sf = (STANForm) session_subk.load(STANForm.class, bankID);
//            logger.info("STANForm:"+sf);            
//            session_subk.flush();
//            stanvalue = sf.getStanvalue();
//            long stanvalue1 = stanvalue + 1;
//            sf.setStanvalue(stanvalue1);
//            sf.setStanBankID(bankID);
//            //check session
//            session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
//            //session_subk.merge(sf);
//            session_subk.save(sf);
//            session_subk.flush();
//          //  logger.info("Stan Value" + stanvalue);
//        } catch (Exception errstan) {
//            logger.info("Stan error" + errstan);
//            errstan.printStackTrace();
//            return 0;
//        }
//
//        logger.info(stanvalue);
//        return stanvalue;
//    }
}
