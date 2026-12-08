/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.AgentVaccinationHistory;
import com.subk.form.BCOAlertMessage;
import com.subk.form.BCOAlertResponseHistory;
import com.subk.util.DateTimeUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.log.Log;
import com.uniphore.util.TripleDES;
import java.io.PrintWriter;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author suresh
 */
public class Vaccination_Confirmation_Action extends org.apache.struts.action.Action{
    private Log log = new Log();
    private Logger logger = log.getLogger(Vaccination_Confirmation_Action.class);
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception{
        
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("TP_GATEWAY");
        String bcoMobile = "0";
        String bcoPin = "";
        String vaccinationStatus="";
        PrintWriter out = response.getWriter();
        
        logger.info("####################### Vaccination_Confirmation_Action #######################");
        try{
            try{
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
                logger.info("Input Content:" + map);
                if (map.get("BCO_MOBILE") != null) {
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE").toString());
                }
                if (map.get("BCO_PIN") != null) {
                bcoPin = Base64Coder.decodeString(map.get("BCO_PIN").toString());
                }
                if (map.get("VACCINATION_STATUS") != null) {
                vaccinationStatus = Base64Coder.decodeString(map.get("VACCINATION_STATUS").toString());
                }
                
                logger.info("bcoMobile" + bcoMobile);
                logger.info("vaccinationStatus" + vaccinationStatus);
            }catch (Exception e) {
                logger.error("Exception while Parsing Data:" + e.getMessage());
                finalResp = xmlGen.response("S5", "Pass all parameters");
                out.print(finalResp);
                return mapping.findForward("");
            }
            
            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;
            myEncryptor = new TripleDES(key);
            bcoPin = myEncryptor.encrypt(bcoPin);
            
            BCOProfileDao profileDao = new BCOProfileDao();
            BCOLoginForm loginForm = profileDao.getBcoProfile(bcoMobile);
            if (loginForm != null) {
                if (!loginForm.getBcoPin().equalsIgnoreCase(bcoPin)) {
                    logger.info("Password Missmatch");
                    finalResp = xmlGen.response("S5", "Password Missmatch");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                logger.info("User not found");
                logger.info(profileDao.getReason());
                finalResp = xmlGen.response("S5", profileDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            //here the changes related to saving the VaccinationHistory with assoisated bco/sko
            HibernateDAO hdao=new HibernateDAO();
            
            AgentVaccinationHistory vaccinationHistory = new AgentVaccinationHistory();
            vaccinationHistory.setAgentId(loginForm.getBcoID());
            vaccinationHistory.setVaccinationStatus(vaccinationStatus);
            vaccinationHistory.setVaccinationDatetime(new java.util.Date());
            hdao.saveAndFlush(vaccinationHistory);
            
            boolean rslt = profileDao.updateBcoVaccinationDetails(bcoMobile, vaccinationStatus);
            if (!rslt) {
                finalResp = xmlGen.response("S5", "Unable to update VaccinationDetails");
                out.print(finalResp);
                return mapping.findForward("");
            }
                    
            finalResp = xmlGen.response("00", "Success");
            out.print(finalResp);
            return mapping.findForward("");
            
            
        }
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            finalResp = xmlGen.response("S5", "Unable to process");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("*****************FINALLY -END*****************");

        }
    }
    
    
}

