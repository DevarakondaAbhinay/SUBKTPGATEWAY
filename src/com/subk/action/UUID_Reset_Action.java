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
import com.subk.core.ValidateOTPRequest;
import com.subk.dao.BCOProfileDao;
import com.subk.sperry.API_Response;
import com.subk.sperry.SendOTP_API_Response;
import com.subk.sperry.SperryAPIService;
import com.subk.sperry.SperryAPIServiceImpl;
import com.subk.util.MyException;
import com.subk.util.RateLimiter;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.io.PrintWriter;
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
public class UUID_Reset_Action extends DispatchAction{
    private Logger logger = Logger.getLogger(UUID_Reset_Action.class);
    
    public ActionForward sendOtp(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UUID_Reset_Action sendOtp  #########  ");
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
//            String otpMessage="Dear Customer, your loan payment confirmation OTP is ?@" + "\r\n" + "Regards, Sub-K IMPACT Solutions Ltd.";
            String otpMessage="Dear customer, Greetings from Sub-K. ?@ is the OTP. Sub-K IMPACT Solutions Ltd.";
            SendOTP_API_Response api_Response=sperryAPIService.sendOtp(sendOtpRequest.getMobileNo(),otpMessage,sperryApiUrl);
		if("00".equalsIgnoreCase(api_Response.getStatus())) {
			sendOtpResponse.setSessionKey(api_Response.getSessionKey());
			
		}else {
			logger.error(api_Response.getReason());
                        sendOtpResponse.setStatus("S5");
                        sendOtpResponse.setReason("Please Try after some time");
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
    public ActionForward validateOTPAndResetUUID(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UUID_Reset_Action validateOTPAndResetUUID  #########  ");
        PrintWriter out = null;
        ValidateOTPRequest validateOTPRequest=new ValidateOTPRequest();
        Response validateOTPResponse=new Response();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                
                java.util.Scanner s = new java.util.Scanner(is);
                    s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                logger.info("INPUT S="+streamString);
                
                validateOTPRequest=new Gson().fromJson(streamString, ValidateOTPRequest.class);
                logger.info("ValidateOTPRequest="+validateOTPRequest.toString());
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
            
            API_Response api_Response=sperryAPIService.validateOtp(validateOTPRequest.getCustomerMobile(),validateOTPRequest.getSessionKey(),validateOTPRequest.getOtp(),sperryApiUrl);
                if("00".equalsIgnoreCase(api_Response.getStatus())) {
                    BCOProfileDao profileDao=new BCOProfileDao();
                    boolean flag=profileDao.updateBCO_UUID(validateOTPRequest.getCustomerMobile());
                    if(!flag){
                        logger.error("UUID Reset Failed");
                        validateOTPResponse.setStatus("S5");
                        validateOTPResponse.setReason("UUID Reset Failed");
                    }
		}else {
			logger.error("Unable To Verify OTP");
                        validateOTPResponse.setStatus("S5");
                        validateOTPResponse.setReason("Unable To Verify OTP");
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
    public ActionForward resendOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UUID_Reset_Action resendOTP  #########  ");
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
