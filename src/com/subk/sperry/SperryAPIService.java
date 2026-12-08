/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.sperry;

/**
 *
 * @author suresh
 */
public interface SperryAPIService {
    public SendOTP_API_Response sendOtp(String mobile,String otpMessage,String sperryApiUrl);
    public API_Response validateOtp(String mobile,String sessionKey,String otp,String sperryApiUrl);
    public API_Response resendOtp(String mobile,String sessionKey,String sperryApiUrl);
    public API_Response sendSms(String mobile, String message,String sperryApiUrl);
}
