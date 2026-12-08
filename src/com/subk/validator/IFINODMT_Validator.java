/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

/**
 *
 * @author suresh
 */
public interface IFINODMT_Validator {
    
     boolean validateBcoProfile(String bcoMobile, String bcoPin);
    
    boolean validateCustomerDetails(String custMobileNo, String custName);

    boolean validateBeneficiearyDetails(String beneName, String beneAccNo, String beneIFSC);
    
    boolean isBcoHaveValidFloat(int bcoID, float transAmount, String floatFlag,String bcoMobile,String serviceType);
    
    boolean validateAmount(String amount);
    
}
