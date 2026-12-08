/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

/**
 *
 * @author Ramakrishna-IT
 */
public interface IBalanceEnquiry_Validator {

    boolean validateBcoProfile(String bcoMobile, String bcoPin);

    boolean validateCustomerPin(String customerMobile, String cusPin);
            
    boolean validateCustomerMapping(String cusMobile, String bcoMobile);

    boolean checkTransInprocess(String sourceCusMobile, int BCOID);

    boolean checkServiceDown(String serviceType, String serviceProvider);
    
    boolean validateFP(String customerMobileNo, String fpData);
    
}
