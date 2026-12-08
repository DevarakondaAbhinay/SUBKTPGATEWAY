/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

/**
 *
 * @author Ramakrishna-IT
 */
public interface ICashDeposit_Validator {

    boolean isValidBcoProfile(String bcoMobile, String bcoPin);

    boolean isValidCustomerMapping(String cusMobile, String bcoMobile);

    boolean isTxnHaveproperTimegap(String sourceCusMobile, int BCOID);

    boolean isServiceUp(String serviceType, String serviceProvider);
    
    boolean isBcoHaveValidFloat(int bcoID, float depositAmount, String floatFlag);
    
    boolean isCustomerTxnWithinTxnLimits(String serviceProvider, String customerMobileNo, int amount, String serviceType);
    
    
    
}
