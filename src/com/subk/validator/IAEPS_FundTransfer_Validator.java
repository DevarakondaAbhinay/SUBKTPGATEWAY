/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

/**
 *
 * @author Ramakrishna
 */
public interface IAEPS_FundTransfer_Validator extends IAEPS_Validator {

    boolean isValidTransAmount(String amount);

    boolean isValidTCustomerAadhaar(String targetCustomerAadhaar);

    boolean isValidTCustomerIIN(String targetIIN);
    
    boolean isValidCustomerName(String customerName);
}
