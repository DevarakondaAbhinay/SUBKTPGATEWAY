/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.AgentPasswordChangeHistory;
import com.subk.form.AgentPasswordDetails;
import com.subk.form.FieldStaffLoginForm;
import com.subk.sperry.API_Response;
import com.subk.sperry.SperryAPIService;
import com.subk.sperry.SperryAPIServiceImpl;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.PasswordValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.io.InputStream;
import java.io.PrintWriter;
import java.security.SecureRandom;
import java.sql.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author suresh
 */
public class AgentChangePasswordAPIAction extends DispatchAction{
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(AgentChangePasswordAPIAction.class);
    
    public ActionForward changePassword(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## AgentChangePasswordAPIAction method:changePassword #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("TP_GATEWAY");
        String loginId = null;
        String password = null;
        String newPassword = null;
        HibernateDAO hDao = null;
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                newPassword = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.NEWPASSWORD));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            
            if (loginId == null||loginId.equals("") || password == null|| password.equals("") || newPassword == null|| newPassword.equals("")) {
                finalResp = xmlGen.response("S5", "Parameter Missing");
                out.print(finalResp);
                return mapping.findForward("");
            }
            PasswordValidator passwordValidator=new PasswordValidator();
            if(!passwordValidator.isValidPassword(password)){
                finalResp = xmlGen.response("S5", "password in weak policy");
                out.print(finalResp);
                return mapping.findForward("");
            }
            if(!passwordValidator.isValidPassword(newPassword)){
                finalResp = xmlGen.response("S5", "newPassword in weak policy");
                out.print(finalResp);
                return mapping.findForward("");
            }
            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;
            myEncryptor = new TripleDES(key);
            password = myEncryptor.encrypt(password);
            newPassword = myEncryptor.encrypt(newPassword);
            
                BCOProfileDao profileDao = new BCOProfileDao();
                BCOLoginForm loginForm=profileDao.getBcoProfile(loginId);
                if (loginForm!=null) {
                    if(!loginForm.getBcoPin().equalsIgnoreCase(password)){
                        logger.info("Password Missmatch");
                        finalResp = xmlGen.response("S5", "Password Missmatch");
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                }else{
                    logger.info("User not found");
                    logger.info(profileDao.getReason());
                    finalResp = xmlGen.response("S5", profileDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                
                HibernateDAO hdao=new HibernateDAO();
                //here checkig whether the Agent(SKO/BCO) having Password Policy or not
                List passwordDetailsList=hdao.loadObjectsList(AgentPasswordDetails.class, "agentId", loginForm.getBcoID());
                if(passwordDetailsList.isEmpty()){
                    logger.info("Error: No PasswordDetails Found,You don't have Password Policy at Present,Contact Support Team");
                    finalResp = xmlGen.response("S5", "You don't have Password Policy at Present,Contact Support Team");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                //here checking the, is there any old password is matching the new password 
                List passwordChangeHistoryList=hdao.top3LoadObjectsList("from AgentPasswordChangeHistory where agentId="+loginForm.getBcoID()+" order by lastUpdatedDatetime desc ");
                if(!passwordChangeHistoryList.isEmpty()){
                    for(int i=0;i<passwordChangeHistoryList.size();i++){
                        AgentPasswordChangeHistory passwordChangeHistory=(AgentPasswordChangeHistory)passwordChangeHistoryList.get(i);
                        if(passwordChangeHistory.getOldAuthPin().equalsIgnoreCase(newPassword)){
                            logger.info("Error: one of your old password is matched with new password");
                            finalResp = xmlGen.response("S5", "one of your old password is matched with new password");
                            out.print(finalResp);
                            return mapping.findForward("");
                        }
                    }
                }
                
                boolean rslt = profileDao.updateBcoPasswordAndFirstTimeLoginFlag(loginId, newPassword);
                if (!rslt) {
                    finalResp = xmlGen.response("S5", "Unable to update pin");
                    out.print(finalResp);
                    return mapping.findForward("");
                }else{
                    //here the changes related to updating the new password with date time
                    AgentPasswordDetails agentPasswordDetails=(AgentPasswordDetails)passwordDetailsList.get(0);
                    agentPasswordDetails.setNewAuthPin(newPassword);
                    agentPasswordDetails.setUpdatedDatetime(new java.util.Date());
                    hdao.saveOrUpdateObject(agentPasswordDetails);
                    logger.info("list.size()="+agentPasswordDetails.toString());
                    
                    //here the changes related to keeping the old password with date time in password history table
                    AgentPasswordChangeHistory passwordChangeHistory=new AgentPasswordChangeHistory();
                    passwordChangeHistory.setAgentId(loginForm.getBcoID());
                    passwordChangeHistory.setOldAuthPin(password);
                    passwordChangeHistory.setLastUpdatedDatetime(new java.util.Date());
                    hdao.saveAndFlush(passwordChangeHistory);
                   
                }
            
            
            finalResp = xmlGen.response("00", "Success");
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
    
    public ActionForward generatePassword(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## AgentChangePasswordAPIAction method:generatePassword #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("TP_GATEWAY");
        String loginId = null;
        String plainPassword = null;
        String encryptPassword = null;
        HibernateDAO hDao = null;
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            if (loginId == null||loginId.equals("")) {
                finalResp = xmlGen.response("S5", "Parameter Missing");
                out.print(finalResp);
                return mapping.findForward("");
            }
            BCOProfileDao profileDao = new BCOProfileDao();
            BCOLoginForm loginForm=profileDao.getBcoProfile(loginId);
            if (loginForm!=null) {
                String key = "THISISASAMPLETRIPLEDESKEY";
                TripleDES myEncryptor = null;
                myEncryptor = new TripleDES(key);
                
                HibernateDAO hdao=new HibernateDAO();
                //here checkig whether the Agent(SKO/BCO) having Password Policy or not
                List passwordDetailsList=hdao.loadObjectsList(AgentPasswordDetails.class, "agentId", loginForm.getBcoID());
                if(passwordDetailsList.isEmpty()){
                    logger.info("Error: No PasswordDetails Found,You don't have Password Policy at Present,Contact Support Team");
                    finalResp = xmlGen.response("S5", "You don't have Password Policy at Present,Contact Support Team");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                SecureRandom rand = new SecureRandom();
                //here checking the, is there any old password is matching the new password 
                List passwordChangeHistoryList=hdao.top3LoadObjectsList("from AgentPasswordChangeHistory where agentId="+loginForm.getBcoID()+" order by lastUpdatedDatetime desc ");
                if(!passwordChangeHistoryList.isEmpty()){
                    boolean isOldPassword=false;
                    do{  
                        isOldPassword=false;
                        int randomNumber = rand.nextInt((999 - 100) + 1) + 100;
                        plainPassword="Subk@"+String.valueOf(randomNumber);
                        encryptPassword = myEncryptor.encrypt(plainPassword);
                        
                        for(int i=0;i<passwordChangeHistoryList.size();i++){
                            AgentPasswordChangeHistory passwordChangeHistory=(AgentPasswordChangeHistory)passwordChangeHistoryList.get(i);
                            if(passwordChangeHistory.getOldAuthPin().equalsIgnoreCase(encryptPassword)){
                                isOldPassword=true;
                                break;
                            }
                        }
                        logger.info("isOldPassword="+isOldPassword);
                    }while(isOldPassword);  
                }else{
                    int randomNumber = rand.nextInt((999 - 100) + 1) + 100;
                    plainPassword="Subk@"+String.valueOf(randomNumber);
                    encryptPassword = myEncryptor.encrypt(plainPassword);
                }
                
                boolean rslt = profileDao.updateBcoPin(loginId, plainPassword);
                if (!rslt) {
                    finalResp = xmlGen.response("S5", "Unable to update pin");
                    out.print(finalResp);
                    return mapping.findForward("");
                }else{
                    //here the changes related to updating the new password with date time
                    AgentPasswordDetails agentPasswordDetails=(AgentPasswordDetails)passwordDetailsList.get(0);
                    agentPasswordDetails.setNewAuthPin(encryptPassword);
                    agentPasswordDetails.setUpdatedDatetime(new java.util.Date());
                    hdao.saveOrUpdateObject(agentPasswordDetails);
                    logger.info("list.size()="+agentPasswordDetails.toString());
                    
                    //here the changes related to keeping the old password with date time in password history table
                    AgentPasswordChangeHistory passwordChangeHistory=new AgentPasswordChangeHistory();
                    passwordChangeHistory.setAgentId(loginForm.getBcoID());
                    passwordChangeHistory.setOldAuthPin(loginForm.getBcoPin());
                    passwordChangeHistory.setLastUpdatedDatetime(new java.util.Date());
                    hdao.saveAndFlush(passwordChangeHistory);
                
                    ResourceBundle rb = ResourceBundleObject.getInstance();
                    String sperryApiUrl = rb.getString("SperryApiUrl");
                    logger.info("sperryApiUrl="+sperryApiUrl);
                    
                    SperryAPIService sperryAPIService=new SperryAPIServiceImpl();
                    String message = "Dear "+loginForm.getBcoName()+", welcome to Sub-K. Your password for login to Sub-k Mitr App is "+plainPassword+". User ID is your registered phone number";
                    API_Response api_Response=sperryAPIService.sendOtp(loginId,message,sperryApiUrl);
                    if("00".equalsIgnoreCase(api_Response.getStatus())) {
                        finalResp = xmlGen.response("00", "Password Generation Success,new password is sent to registered phone number through sms");
                        out.print(finalResp);
                        return mapping.findForward("");

                    }else {
                        logger.error("Password Generation Success,Unable To Sent SMS to registered phone number ");
                        finalResp = xmlGen.response("S5", "Password Generation Success,Unable To Sent SMS to registered phone number ");
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                }
            }else{
                logger.info("User not found");
                logger.info(profileDao.getReason());
                finalResp = xmlGen.response("S5", profileDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
         
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
