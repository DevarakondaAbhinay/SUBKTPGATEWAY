/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.sperry;

import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.core.LoanCollectionDataAPIResponse;
import com.subk.util.HttpConnection;

/**
 *
 * @author suresh
 */
public class SperryAPIServiceImpl implements SperryAPIService{
    HttpConnection httpConnection=null;

    public SperryAPIServiceImpl() {
        httpConnection=new HttpConnection();
    }
    
    public SendOTP_API_Response sendOtp(String mobile,String otpMessage,String sperryApiUrl) {
		SendOTP_API_Request api_Request=new SendOTP_API_Request();
		api_Request.setMobileNo(mobile);
		api_Request.setMessage(otpMessage);
		api_Request.setProjectAuthCode("12345");
		api_Request.setProjectName("OnboardViTransSPConnect");
                APIResponse apiResponse=httpConnection.httpsPostRequest(sperryApiUrl+"/generateOTPWithAlphanumeric", new Gson().toJson(api_Request));
		SendOTP_API_Response res = new Gson().fromJson(apiResponse.getResponseBody(), SendOTP_API_Response.class);
		return res;
	}
	public API_Response validateOtp(String mobile,String sessionKey,String otp,String sperryApiUrl) {
		ValidateOTP_API_Request api_Request=new ValidateOTP_API_Request();
		api_Request.setMobileNo(mobile);
		api_Request.setSessionKey(sessionKey);
		api_Request.setOtp(otp);
		api_Request.setProjectAuthCode("12345");
		api_Request.setProjectName("OnboardViTransSPConnect");
		APIResponse apiResponse=httpConnection.httpsPostRequest(sperryApiUrl+"/validateOTP", new Gson().toJson(api_Request));
		API_Response res = new Gson().fromJson(apiResponse.getResponseBody(), API_Response.class);
		return res;
	}
	public API_Response resendOtp(String mobile,String sessionKey,String sperryApiUrl) {
		ResendOTP_API_Request api_Request=new ResendOTP_API_Request();
		api_Request.setMobileNo(mobile);
		api_Request.setSessionKey(sessionKey);
		api_Request.setProjectAuthCode("12345");
		api_Request.setProjectName("OnboardViTransSPConnect");
                APIResponse apiResponse=httpConnection.httpsPostRequest(sperryApiUrl+"/resendOTP", new Gson().toJson(api_Request));
		API_Response res = new Gson().fromJson(apiResponse.getResponseBody(), API_Response.class);
		return res;
	}
	public API_Response sendSms(String mobile, String message,String sperryApiUrl){
		SendSMS_API_Request api_Request=new SendSMS_API_Request();
		api_Request.setMobileNo(mobile);
		api_Request.setMessage(message);
		api_Request.setProjectAuthCode("12345");
		api_Request.setProjectName("OnboardViTransSPConnect");
                APIResponse apiResponse=httpConnection.httpsPostRequest(sperryApiUrl+"/sendSMS", new Gson().toJson(api_Request));
		API_Response res = new Gson().fromJson(apiResponse.getResponseBody(), API_Response.class);
		return res;
    }
}
