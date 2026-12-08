/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.biometric;

import com.subk.core.APIResponse;

/**
 *
 * @author suresh
 */
public interface BiometricAPIService {
    public APIResponse doAgentFingerPrintRegistration(String biometricRequest,String biometricApiUrl);
    public APIResponse doVerifyAgentFingerPrint(String biometricRequest,String biometricApiUrl);
}
