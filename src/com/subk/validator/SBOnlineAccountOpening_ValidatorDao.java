/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.TripleDES;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author abhilashd
 */
public class SBOnlineAccountOpening_ValidatorDao {
    private com.uniphore.log.Log log = new com.uniphore.log.Log();
    protected org.apache.log4j.Logger logger = log.getLogger(Validations.class);
    protected String reason;
   

    public String getReason() {
        return reason;
    }
    
    
    public HashMap SBOnlineAccountvalidateBCProfile(String bcoMobileno, String bcoPin) {
//        logger.info("validateBCProfile for bcoMobileno:" + bcoMobileno + ",bcoPin:" + bcoPin);
        HashMap respHM = new HashMap();
        String respCode;
        String respMsg;
        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();
        try {
            if (bcoMobileno == null || bcoMobileno.length() < 10) {
                respCode = "S1";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg = "Invalid bco mobile";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            } else if (bcoPin == null || bcoPin.length() < 4) {
                respCode = "S2";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg = "Bco pin missing";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }


            BCOLoginForm bcDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobileno);

            if (bcDetails == null) {
                respCode = "S5";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", "BCO not found");
                return respHM;
            }

            String bcPin = bcDetails.getBcoPin();
            TripleDES tdes = new TripleDES("THISISASAMPLETRIPLEDESKEY");
            String encPin = tdes.encrypt(bcoPin);
            if (!bcPin.equalsIgnoreCase(encPin)) {
                respCode = "S3";
                respMsg ="Bco authentication failed";
//                 respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            if (!"Active".equalsIgnoreCase(bcDetails.getBcoStatus())) {
                respCode = "S4";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                  respMsg ="BC not active";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            if (bcDetails.getBcoBank() == null) {
                respCode = "S8";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                  respMsg ="BC is not mapped to bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            
            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            respHM.put("TerminalID", bcDetails.getTerminalId());
            respHM.put("BranchID", bcDetails.getBranchID());
            respHM.put("BCoId", bcDetails.getBcoID());
            return respHM;


        } catch (Exception e) {
            respCode = "S5";
            logger.error("Exception occured in validateBCProfile:" + e.getMessage());
//            respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
            respMsg = "Invalid BCO";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;

        } finally {
            tDao.closeDBConnections();
            hDao.closeDBConnections();
        }

    }
    
    
     public HashMap validateSeviceDown(String serviceType, String serviceProvider) {
        logger.info("validateSeviceDown for serviceType:" + serviceType + ", serviceProvider:" + serviceProvider);

        HashMap respHM = new HashMap();
        String respCode = null;
        String respMsg = null;
        TransactionDao tDao = new TransactionDao();
        try {

            List list = tDao.getServiceDowndetails(serviceType, serviceProvider);
            if (list != null && !list.isEmpty()) {
                HashMap map = (HashMap) list.get(0);
                respCode = "S05";
                respMsg = (String) map.get("Reason");
                logger.info("Service_Down:" + respMsg);
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            respHM.put("STATUS", "00");
            respHM.put("REASON", "Success");
            return respHM;


        } catch (Exception e) {
            logger.error("Exception occured in validateSeviceDown:" + e.getMessage());
            respCode = "S5";
            respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;
        } finally {
            tDao.closeDBConnections();
        }


    }
}
