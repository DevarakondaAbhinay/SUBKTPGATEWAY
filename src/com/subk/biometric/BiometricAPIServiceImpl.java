/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.biometric;

import com.subk.core.APIResponse;
import com.subk.util.HttpConnection;

/**
 *
 * @author suresh
 */
public class BiometricAPIServiceImpl implements BiometricAPIService{
    HttpConnection httpConnection=null;

    public BiometricAPIServiceImpl() {
        httpConnection=new HttpConnection();
    }
    
    public APIResponse doAgentFingerPrintRegistration(String biometricRequest,String biometricApiUrl){
        APIResponse apiResponse=httpConnection.httpsPostRequest(biometricApiUrl, biometricRequest);
	return apiResponse;
    }
    
    public APIResponse doVerifyAgentFingerPrint(String biometricRequest,String biometricApiUrl){
        APIResponse apiResponse=httpConnection.httpsPostRequest(biometricApiUrl, biometricRequest);
	return apiResponse;
    }
}
