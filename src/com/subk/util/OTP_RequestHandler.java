/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.OTP_Dao;
import com.subk.validator.OTP_Customer_Validator;
import com.uniphore.log.Log;
import com.uniphore.util.HttpRequestHandler;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class OTP_RequestHandler {

    Log log = new Log();
    Logger logger = null;
    private String status;
    private String reason;

    public OTP_RequestHandler() {
        logger = log.getLogger(OTP_RequestHandler.class);
    }

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public boolean otpGeneration(String mobileNo, String skey, String serviceType) {

        if (mobileNo == null || mobileNo.length() != 10) {
            status = "S5";
            reason = "Invalid Mobile Number";
            return false;
        }

        if (skey == null) {
            status = "S5";
            reason = "Invalid Skey";
            return false;
        }

        if (serviceType == null) {
            status = "S5";
            reason = "Invalid service type";
            return false;
        }

         String message = null;
        if(serviceType.equalsIgnoreCase("033-1")){
            message="Your Pioneer Registration OTP is ?@?.  Please share this OTP to the Agent.";
        }else if(serviceType.equalsIgnoreCase("033-2")){
            message="Your Pioneer Order Distribution  OTP is ?@?.  Please share this OTP to the Agent.";
        }else if(serviceType.equalsIgnoreCase("034")){
            message="Your order cancellation OTP is ?@?.  Please share this OTP to the Agent.";
        }else{
            message="Your transaction OTP is ?@?.";
        }
        
        
       


        logger.info("sending request to generate otp ");
        try {
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources.uniphoreResource");
            String otp_url = rb.getString("OTP_URL");
            otp_url = otp_url + "otp.do?method=generateOTP&";
            String reqParams = "mobileNo=" + mobileNo + "&skey=" + skey + "&servicetype=" + serviceType + "&message=" + message;
            logger.info("OTP generation Url:" + otp_url);
            logger.info("OTP generation req:" + reqParams);
            HttpRequestHandler httpReq = new HttpRequestHandler();
            HashMap resp = httpReq.httpRequestHandler(otp_url, reqParams);
            status = String.valueOf(resp.get("STATUS"));
            reason = String.valueOf(resp.get("REASON"));
            if (status == null || !status.equalsIgnoreCase("00")) {
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("Exception while sending request for OTP generation:" + e.getMessage());
            status = "S5";
            reason = "Unable to send  requet for OTP generation";
            return false;
        } finally {
            logger.info("Status:" + status);
            logger.info("Reason:" + reason);
        }
    }

    public boolean otpValidation(String mobileNo, String skey, String otp) {


        if (mobileNo == null || mobileNo.length() != 10) {
            status = "S5";
            reason = "Invalid Mobile Number";
            return false;
        }

        if (skey == null) {
            status = "S5";
            reason = "Invalid Skey";
            return false;
        }
        if (otp == null) {
            status = "S5";
            reason = "Invalid OTP";
            return false;
        }




        logger.info("sending request to Validate otp ");
        try {
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources.uniphoreResource");
            String otp_url = rb.getString("OTP_URL");
            otp_url = otp_url + "otp.do?method=validateOTP&";
            //String reqParams = "mobileNo=" + mobileNo + "&skey=" + skey;
            String reqParams = "mobileNo=" + mobileNo + "&skey=" + skey + "&otp=" + otp;
            logger.info("OTP Validation Url:" + otp_url);
            logger.info("OTP Validation req:" + reqParams);
            HttpRequestHandler httpReq = new HttpRequestHandler();
            HashMap resp = httpReq.httpRequestHandler(otp_url, reqParams);

            status = String.valueOf(resp.get("STATUS"));
            reason = String.valueOf(resp.get("REASON"));
            if (status == null) {
                status = "S5";
                reason = "Invalid response from OTP Application";
            }
            if (!status.equalsIgnoreCase("00")) {
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error("Exception while sending request for OTP Validation:" + e.getMessage());
            status = "S5";
            reason = "Unable to send requet for OTP Validation";
            return false;
        } finally {
            logger.info("Status:" + status);
            logger.info("Reason:" + reason);
        }
    }
}
