/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.AEPS_TransactionForm;

/**
 *
 * @author Ramakrishna
 */
public interface IAEPS_Validator {

    void extraValdiate(AEPS_TransactionForm transForm);

    boolean isValidCustomerAadhaar(String customerAadhaarNo);

    boolean isValidCustomerIIN(String customerIIN);

    boolean isValidSkey(String skey);

    boolean isValidHmac(String hmac);

    boolean isValidCustomerFP(String customerFP);

    boolean isValidRequestDateTime(String dateTime);

    boolean isValidPublicKeyExpDate(String expiryDatetime);
    
    boolean isValidPOSMode(String posMode);


}
