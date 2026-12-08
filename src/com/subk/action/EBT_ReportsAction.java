/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.EBTDao;
import com.subk.dao.TransactionDao;
import com.subk.util.ParseInputStream;
import com.subk.validator.Validations;
import com.subk.validator.EbtValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Ramakrishna-IT
 */
public class EBT_ReportsAction extends DispatchAction {

    Log log = new Log();
    Logger logger = null;
    static final String BCO_EBT_REPORT = "BCO_EBT_REPORT";
    static final String BCO_EBT_TRANS_REPORT = "BCO_EBT_TRANS_REPORT";
    static final String CUS_EBT_AMOUNT = "CUS_EBT_AMOUNT";
    static final String STATUS = "STATUS";
    static final String REASON = "REASON";

    public ActionForward getBcoEbtReport(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        logger = log.getLogger(EBT_ReportsAction.class);
        logger.info("#### BCO EBT Report ####");
        String bcoMobile = null;
        String bcoPin = null;
        PrintWriter out = null;
        HashMap respHM = new HashMap();
        String result = "";
        try {
            out=response.getWriter();
           
            InputStream is= request.getInputStream();
            ParseInputStream pis=new ParseInputStream();
           HashMap hm= pis.parseByDom(is);
            
            try {
                bcoMobile = Base64Coder.decodeString(String.valueOf(hm.get("BCO_MOBILE")));
                bcoPin = Base64Coder.decodeString(String.valueOf(hm.get("BCO_PIN")));
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
            }
            
            logger.info(bcoMobile);
            
            Validations validations = new Validations();
            HashMap bcValidationHM = validations.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                respHM.put(STATUS, bcVStatus);
                respHM.put(REASON, bcValidationHM.get("REASON").toString());
                result = formResp(respHM);
                out.println(result);
                return mapping.findForward("");
            }

            String bcoID =String.valueOf(new TransactionDao().getBcoId(bcoMobile));
            
            EbtValidator ebtValidator = new EbtValidator();
            if (!ebtValidator.isEbtEnabledBC(bcoID)) {
                respHM.put(STATUS, "S5");
                respHM.put(REASON, "EBT is not Enabled to BC");
                result = formResp(respHM);
                out.println(result);
                return mapping.findForward("");
            }
            EBTDao eBTDao = new EBTDao();
            String ebtReport = eBTDao.getBcoEbtReport(bcoID);
            respHM.put(BCO_EBT_REPORT, ebtReport);
            respHM.put(STATUS, "00");
            respHM.put(REASON, "Success");
            result = formResp(respHM);
            out.println(result);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Exception occured:" + e.getMessage());
            respHM.put(STATUS, "S5");
            respHM.put(REASON, "Unable to process");
            result = formResp(respHM);
            out.println(result);
            return mapping.findForward("");
        } finally {
            logger.info("Final Resp:" + result);
            logger.info("------- END ---------");
        }
    }

    
    
    
 /*    public ActionForward getBcoEbtTxnsReport(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {

        logger = log.getLogger(EBT_ReportsAction.class);
        logger.info("#### BCO EBT Transactions Report ####");
        String bcoMobile = null;
        String bcoPin = null;
        PrintWriter out = null;
        HashMap respHM = new HashMap();
        String result = "";
        try {
            out = response.getWriter();
            try {
                bcoMobile = Base64Coder.decodeString(request.getParameter("BCO_MOBILE"));
                bcoPin = Base64Coder.decodeString(request.getParameter("BCO_PIN"));
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
            }
            Validations validations = new Validations();
            HashMap bcValidationHM = validations.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                respHM.put(STATUS, bcVStatus);
                respHM.put(REASON, bcValidationHM.get("REASON").toString());
                result = formResp(respHM);
                return mapping.findForward("");
            }

            DBHelper dBHelper = new DBHelper();
            String bcoID = dBHelper.getBCO_Id(bcoMobile);
            EbtValidator ebtValidator = new EbtValidator();
            if (!ebtValidator.isEbtEnabledBC(bcoID)) {
                respHM.put(STATUS, "S5");
                respHM.put(REASON, "EBT is not Enabled to BC");
                result = formResp(respHM);
                return mapping.findForward("");
            }
            
            
            
            EBTDao eBTDao = new EBTDao();
            String ebtReport = eBTDao.getBcoEbtTxnsDetails(bcoID);
            respHM.put(BCO_EBT_TRANS_REPORT, ebtReport);
            respHM.put(STATUS, "00");
            respHM.put(REASON, "Success");
            result = formResp(respHM);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Exception occured:" + e.getMessage());
            respHM.put(STATUS, "S5");
            respHM.put(REASON, "Unable to process");
            result = formResp(respHM);
            return mapping.findForward("");
        } finally {
            logger.info("Final Resp:" + result);
            logger.info("------- END ---------");
        }
    }
    */
   /*  public ActionForward getCusEbtAmount(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {

        logger = log.getLogger(EBT_ReportsAction.class);
        logger.info("#### Customer EBT Amount ####");
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile=null;
        PrintWriter out = null;
        HashMap respHM = new HashMap();
        String result = "";
        try {
            out = response.getWriter();
            try {
                bcoMobile = Base64Coder.decodeString(request.getParameter("BCO_MOBILE"));
                bcoPin = Base64Coder.decodeString(request.getParameter("BCO_PIN"));
                cusMobile = Base64Coder.decodeString(request.getParameter("CUS_MOBILE"));
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
            }
            Validations validations = new Validations();
            HashMap bcValidationHM = validations.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                respHM.put(STATUS, bcVStatus);
                respHM.put(REASON, bcValidationHM.get("REASON").toString());
                result = formResp(respHM);
                return mapping.findForward("");
            }

              HashMap cusValidationHM = validations.validateCustomerProfile(cusMobile, bcoMobile);
            logger.info("Validation response of cus_profile:" + cusValidationHM);
            String cusVStatus = String.valueOf(cusValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(cusVStatus)) {
                 respHM.put(STATUS,cusVStatus);
                 respHM.put(REASON,cusValidationHM.get("REASON").toString());
               result = formResp(respHM);
                return mapping.findForward("");
            }
            
            
            DBHelper dBHelper = new DBHelper();
            String bcoID = dBHelper.getBCO_Id(bcoMobile);
            EbtValidator ebtValidator = new EbtValidator();
            if (!ebtValidator.isEbtEnabledBC(bcoID)) {
                respHM.put(STATUS, "S5");
                respHM.put(REASON, "EBT is not Enabled to BC");
                result = formResp(respHM);
                return mapping.findForward("");
            }
            
             if (!ebtValidator.isEbtEnabledCustomer(cusMobile)) {
                respHM.put(STATUS, "S5");
                respHM.put(REASON, "EBT is not Enabled to Customer");
                result = formResp(respHM);
                return mapping.findForward("");
            }
             
             
            
            EBTDao eBTDao = new EBTDao();
            String ebtAmount = eBTDao.getCusEbtAmount(cusMobile);
            respHM.put(CUS_EBT_AMOUNT, ebtAmount);
            respHM.put(STATUS, "00");
            respHM.put(REASON, "Success");
            result = formResp(respHM);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Exception occured:" + e.getMessage());
            respHM.put(STATUS, "S5");
            respHM.put(REASON, "Unable to process");
            result = formResp(respHM);
            return mapping.findForward("");
        } finally {
            logger.info("Final Resp:" + result);
            logger.info("------- END ---------");
        }
    }
    */ 
     
     
     
    
    public String formResp(HashMap<String, String> map) {
        String xml = "";
        xml += "<TPGATEWAY>";
        xml += "<" + BCO_EBT_REPORT + ">" + map.get("BCO_EBT_REPORT") + "</" + BCO_EBT_REPORT + ">";
     //   xml += "<" + BCO_EBT_TRANS_REPORT + ">" + map.get("BCO_EBT_TRANS_REPORT") + "</" + BCO_EBT_TRANS_REPORT + ">";
     //   xml += "<" + CUS_EBT_AMOUNT + ">" + map.get("CUS_EBT_AMOUNT") + "</" + CUS_EBT_AMOUNT + ">";
        xml += "<" + STATUS + ">" + map.get("STATUS") + "</" + STATUS + ">";
        xml += "<" + REASON + ">" + map.get("REASON") + "</" + REASON + ">";
        xml += "</TPGATEWAY>";
        return xml;
    }
}
