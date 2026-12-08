/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.core.ResendOTPRequest;
import com.subk.core.Response;
import com.subk.core.SendOtpRequest;
import com.subk.core.SendOtpResponse;
import com.subk.core.UpdatePasswordRequest;
import com.subk.core.ValidateOTPRequest;
import com.subk.core.ValidatePasswordOTPRequest;
import com.subk.core.ValidatePasswordOTPResponse;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.AgentPasswordChangeHistory;
import com.subk.form.AgentPasswordDetails;
import com.subk.sperry.API_Response;
import com.subk.sperry.SendOTP_API_Response;
import com.subk.sperry.SperryAPIService;
import com.subk.sperry.SperryAPIServiceImpl;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.RateLimiter;
import com.subk.util.StringUtil;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.PasswordValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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
public class AgentForgotPasswordAPIAction extends DispatchAction{
    private Logger logger = Logger.getLogger(AgentForgotPasswordAPIAction.class);
    
    public ActionForward sendPasswordOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## AgentForgotPasswordAPIAction sendPasswordOTP  #########  ");
        
        String ipAddress = request.getRemoteAddr();  // Get the IP address of the client
        // Check if the user has exceeded the rate limit
        if (RateLimiter.isRateLimited(ipAddress)) {
            response.setStatus(429);  // HTTP 429
            response.getWriter().write("Rate limit exceeded. Please try again later.");
            return mapping.findForward("");
        } 
        
        PrintWriter out = null;
        SendOtpRequest sendOtpRequest=new SendOtpRequest();
        SendOtpResponse sendOtpResponse=new SendOtpResponse();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                sendOtpRequest=new Gson().fromJson(streamString, SendOtpRequest.class);
                logger.info("SendOtpRequest="+sendOtpRequest.toString());
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                sendOtpResponse.setStatus("S5");
                sendOtpResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(sendOtpResponse));
                return mapping.findForward("");
            }
            
            BCOProfileDao profileDao=new BCOProfileDao();
            BCOLoginForm loginForm=profileDao.getBcoProfile(sendOtpRequest.getMobileNo());
            if(loginForm==null){
                logger.error("Error:" + "BCO "+profileDao.getReason());
                sendOtpResponse.setStatus("S5");
                sendOtpResponse.setReason("If the provided details are correct, you will receive an OTP.");
                out.print(new Gson().toJson(sendOtpResponse));
                return mapping.findForward("");
            }
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String sperryApiUrl = rb.getString("SperryApiUrl");
            logger.info("sperryApiUrl="+sperryApiUrl);
            if(!RateLimiter.isOtpRequestAllowed(sendOtpRequest.getMobileNo())){
                sendOtpResponse.setStatus("S5");
                sendOtpResponse.setReason("Unable to Send OTP, Please Try after sometime");
                out.print(new Gson().toJson(sendOtpResponse));
                return mapping.findForward("");
            }
            SperryAPIService sperryAPIService=new SperryAPIServiceImpl();
            String otpMessage="Dear customer, Greetings from Sub-K. ?@ is the OTP. Sub-K IMPACT Solutions Ltd.";
            SendOTP_API_Response api_Response=sperryAPIService.sendOtp(sendOtpRequest.getMobileNo(),otpMessage,sperryApiUrl);
		if("00".equalsIgnoreCase(api_Response.getStatus())) {
			sendOtpResponse.setSessionKey(api_Response.getSessionKey());
			
		}else {
			logger.error("Please Try After some time");
                        logger.info("Response from SperryGateway: "+api_Response.getReason());
                        sendOtpResponse.setStatus("S5");
                        sendOtpResponse.setReason("Please Try after sometime");
		}
            out.print(new Gson().toJson(sendOtpResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            sendOtpResponse.setStatus("S5");
            sendOtpResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(sendOtpResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            sendOtpResponse.setStatus("S5");
            sendOtpResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(sendOtpResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(sendOtpResponse));
            logger.info("--------- END -----------");
        }
    }
    
    public ActionForward validatePasswordOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## AgentForgotPasswordAPIAction validatePasswordOTP  #########  ");
        PrintWriter out = null;
        String ipAddress = request.getRemoteAddr();  // Get the IP address of the client
        System.out.println(ipAddress);
        // Check if the user has exceeded the rate limit
        if (RateLimiter.isRateLimited(ipAddress)) {
            response.setStatus(429);  // HTTP 429
            response.getWriter().write("Rate limit exceeded. Please try again later.");
            return mapping.findForward("");
        } 
        ValidatePasswordOTPRequest validatePasswordOTPRequest=new ValidatePasswordOTPRequest();
        ValidatePasswordOTPResponse validatePasswordOTPResponse=new ValidatePasswordOTPResponse();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                validatePasswordOTPRequest=new Gson().fromJson(streamString, ValidatePasswordOTPRequest.class);
                logger.info("ValidatePasswordOTPRequest="+validatePasswordOTPRequest.toString());
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                validatePasswordOTPResponse.setStatus("S5");
                validatePasswordOTPResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(validatePasswordOTPResponse));
                return mapping.findForward("");
            }
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String sperryApiUrl = rb.getString("SperryApiUrl");
            logger.info("sperryApiUrl="+sperryApiUrl);
            
            SperryAPIService sperryAPIService=new SperryAPIServiceImpl();
            
            API_Response api_Response=sperryAPIService.validateOtp(validatePasswordOTPRequest.getMobileNo(),validatePasswordOTPRequest.getSessionKey(),validatePasswordOTPRequest.getOtp(),sperryApiUrl);
                if("00".equalsIgnoreCase(api_Response.getStatus())) {
                    BCOProfileDao profileDao=new BCOProfileDao();
                    String sessionKey = StringUtil.getRandomString(30);
                    boolean flag=profileDao.updatePasswordSessionKey(sessionKey,validatePasswordOTPRequest.getMobileNo());
                    if(!flag){
                        logger.error("update PasswordSessionKey Failed");
                        validatePasswordOTPResponse.setStatus("S5");
                        validatePasswordOTPResponse.setReason("update PasswordSessionKey Failed");
                        out.print(new Gson().toJson(validatePasswordOTPResponse));
                        return mapping.findForward("");
                    }
                    validatePasswordOTPResponse.setPasswordSessionKey(sessionKey);
		}else {
			logger.error("Unable To Verify OTP");
                        validatePasswordOTPResponse.setStatus("S5");
                        validatePasswordOTPResponse.setReason(api_Response.getReason());
                        out.print(new Gson().toJson(validatePasswordOTPResponse));
                        return mapping.findForward("");
		}
		
            out.print(new Gson().toJson(validatePasswordOTPResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            validatePasswordOTPResponse.setStatus("S5");
            validatePasswordOTPResponse.setReason("Unable to Process");
            out.print(new Gson().toJson(validatePasswordOTPResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            validatePasswordOTPResponse.setStatus("S5");
            validatePasswordOTPResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(validatePasswordOTPResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(validatePasswordOTPResponse));
            logger.info("--------- END -----------");
        }
    }
    
    public ActionForward updatePassword(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## AgentForgotPasswordAPIAction method:updatePassword #########  ");
        PrintWriter out = null;
        UpdatePasswordRequest updatePasswordRequest=new UpdatePasswordRequest();
        Response updatePasswordResponse=new Response();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                updatePasswordRequest=new Gson().fromJson(streamString, UpdatePasswordRequest.class);
                logger.info("UpdatePasswordRequest="+updatePasswordRequest.toString());
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                updatePasswordResponse.setStatus("S5");
                updatePasswordResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(updatePasswordResponse));
                return mapping.findForward("");
            }
            
            if (updatePasswordRequest.getMobileNo() == null||updatePasswordRequest.getMobileNo().equals("") 
                    || updatePasswordRequest.getNewPassword() == null|| updatePasswordRequest.getNewPassword().equals("") 
                    || updatePasswordRequest.getPasswordSessionKey() == null|| updatePasswordRequest.getPasswordSessionKey().equals("")) {
                updatePasswordResponse.setStatus("S5");
                updatePasswordResponse.setReason("Parameter Missing");
                out.print(new Gson().toJson(updatePasswordResponse));
                return mapping.findForward("");
            }
            PasswordValidator passwordValidator=new PasswordValidator();
            if(!passwordValidator.isValidPassword(updatePasswordRequest.getNewPassword())){
                updatePasswordResponse.setStatus("S5");
                updatePasswordResponse.setReason("newPassword in weak policy");
                out.print(new Gson().toJson(updatePasswordResponse));
                return mapping.findForward("");
            }
            
            
            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;
            myEncryptor = new TripleDES(key);
            String newPassword = myEncryptor.encrypt(updatePasswordRequest.getNewPassword());
            
                BCOProfileDao profileDao = new BCOProfileDao();
                BCOLoginForm loginForm=profileDao.getBcoProfile(updatePasswordRequest.getMobileNo());
                if (loginForm==null) {
                    logger.info(profileDao.getReason());
                    updatePasswordResponse.setStatus("S5");
                    updatePasswordResponse.setReason(profileDao.getReason());
                    out.print(new Gson().toJson(updatePasswordResponse));
                    return mapping.findForward("");
                }else{
                
                    if(!updatePasswordRequest.getPasswordSessionKey().equalsIgnoreCase(loginForm.getPasswordSessionKey())){
                        logger.info("PasswordSessionKey Missmatch");
                        updatePasswordResponse.setStatus("S5");
                        updatePasswordResponse.setReason("PasswordSessionKey Missmatch");
                        out.print(new Gson().toJson(updatePasswordResponse));
                        return mapping.findForward("");
                    }
                    HibernateDAO hdao=new HibernateDAO();
                    //here checkig whether the Agent(SKO/BCO) having Password Policy or not
                    List passwordDetailsList=hdao.loadObjectsList(AgentPasswordDetails.class, "agentId", loginForm.getBcoID());
                    if(passwordDetailsList.isEmpty()){
                        logger.info("Error: No PasswordDetails Found,You don't have Password Policy at Present,Contact Support Team");
                        updatePasswordResponse.setStatus("S5");
                        updatePasswordResponse.setReason("You don't have Password Policy at Present,Contact Support Team");
                        out.print(new Gson().toJson(updatePasswordResponse));
                        return mapping.findForward("");
                    }
                    //here checking the, is there any old password is matching the new password 
                    List passwordChangeHistoryList=hdao.top3LoadObjectsList("from AgentPasswordChangeHistory where agentId="+loginForm.getBcoID()+" order by lastUpdatedDatetime desc ");
                    if(!passwordChangeHistoryList.isEmpty()){
                        for(int i=0;i<passwordChangeHistoryList.size();i++){
                            AgentPasswordChangeHistory passwordChangeHistory=(AgentPasswordChangeHistory)passwordChangeHistoryList.get(i);
                            if(passwordChangeHistory.getOldAuthPin().equalsIgnoreCase(newPassword)){
                                logger.info("Error: one of your old password is matched with new password");
                                updatePasswordResponse.setStatus("S5");
                                updatePasswordResponse.setReason("one of your old password is matched with new password");
                                out.print(new Gson().toJson(updatePasswordResponse));
                                return mapping.findForward("");
                            }
                        }
                    }

                    boolean rslt = profileDao.updateBcoPin(updatePasswordRequest.getMobileNo(), updatePasswordRequest.getNewPassword());
                    if (!rslt) {
                        updatePasswordResponse.setStatus("S5");
                        updatePasswordResponse.setReason("Unable to update pin");
                        out.print(new Gson().toJson(updatePasswordResponse));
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
                        passwordChangeHistory.setOldAuthPin(loginForm.getBcoPin());
                        passwordChangeHistory.setLastUpdatedDatetime(new java.util.Date());
                        hdao.saveAndFlush(passwordChangeHistory);

                    }
                }
            
            out.print(new Gson().toJson(updatePasswordResponse));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            updatePasswordResponse.setStatus("S5");
            updatePasswordResponse.setReason("Unable to process request");
            out.print(new Gson().toJson(updatePasswordResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + updatePasswordResponse.toString());
            logger.info("--------- END -----------");
        }
    }
    
    public ActionForward resendOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## AgentForgotPasswordAPIAction resendOTP  #########  ");
        PrintWriter out = null;
        ResendOTPRequest resendOTPRequest=new ResendOTPRequest();
        Response validateOTPResponse=new Response();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                resendOTPRequest=new Gson().fromJson(streamString, ResendOTPRequest.class);
                logger.info("ResendOTPRequest="+resendOTPRequest.toString());
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
                validateOTPResponse.setStatus("S5");
                validateOTPResponse.setReason("Unable to parse request");
                out.print(new Gson().toJson(validateOTPResponse));
                return mapping.findForward("");
            }
            
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String sperryApiUrl = rb.getString("SperryApiUrl");
            logger.info("sperryApiUrl="+sperryApiUrl);
            
            SperryAPIService sperryAPIService=new SperryAPIServiceImpl();
            
            API_Response api_Response=sperryAPIService.resendOtp(resendOTPRequest.getCustomerMobile(),resendOTPRequest.getSessionKey(),sperryApiUrl);
            if(!"00".equalsIgnoreCase(api_Response.getStatus())) {
			logger.error("Unable To resend OTP");
                    validateOTPResponse.setStatus("S5");
                    validateOTPResponse.setReason("Unable To resend OTP");
		}    	
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        }
        catch (org.hibernate.ObjectNotFoundException obj) {
            logger.error("Error:" + MyException.getExceptionLog(obj));
//            finalResp = xmlGen.response("S5", "No Account Found for A/c No:"+accountNo);
            validateOTPResponse.setStatus("S5");
            validateOTPResponse.setReason(MyException.getExceptionLog(obj));
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        }catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
            validateOTPResponse.setStatus("S5");
            validateOTPResponse.setReason(MyException.getExceptionLog(e));
            out.print(new Gson().toJson(validateOTPResponse));
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + new Gson().toJson(validateOTPResponse));
            logger.info("--------- END -----------");
        }
    }
}
