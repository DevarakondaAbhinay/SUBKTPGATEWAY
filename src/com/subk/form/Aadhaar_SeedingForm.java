/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public class Aadhaar_SeedingForm extends AEPS_TransactionForm {
    
    private String custBankId;

    public String getCustBankId() {
        return custBankId;
    }

    public void setCustBankId(String custBankId) {
        this.custBankId = custBankId;
    }

    @Override
    public void initializeParameters(HashMap hm) {
        super.initializeParameters(hm);
        
          if (hm.get("CUST_BANK_ID") != null) {
                custBankId = Base64Coder.decodeString(hm.get("CUST_BANK_ID").toString());
            }
        
    }
    
    
    
    
}
