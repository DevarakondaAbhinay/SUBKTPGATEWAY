/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.SHG_TransactionForm;

/**
 *
 * @author Suresh
 */
public interface ISHG_Validator {
    void extraValdiate(SHG_TransactionForm transForm);

    boolean isValidCustomerAadhaar(String customerAadhaarNo);

    boolean isValidCustomerIIN(String customerIIN);

    boolean isValidSkey(String skey);

    boolean isValidHmac(String hmac);

    boolean isValidCustomerFP(String customerFP);

    boolean isValidRequestDateTime(String dateTime);

    boolean isValidPublicKeyExpDate(String expiryDatetime);
    
    boolean isValidPOSMode(String posMode);
    
    boolean isValidGroupAccountNo(String groupAccNo);
}
