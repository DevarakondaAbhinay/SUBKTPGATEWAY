/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.FIG_TransactionForm;

/**
 *
 * @author Ramakrishna-IT
 */
public class FIG_Ac_FundTransfer_Validator extends FundTransfer_Validator {

    public FIG_Ac_FundTransfer_Validator(FIG_TransactionForm transForm) {
        super(transForm);
        if (!isValid) {
            return;
        }
        if (transForm.getSessionKey() == null || transForm.getPublicKeyExpDate() == null || transForm.getFingerPrint() == null || transForm.getAccount_No() == null || transForm.getDstAccNo() == null || transForm.getCusName() == null) {
            isValid = false;
            reason = "Invalid Data";
            return;
        }
        isValid = true;
    }

    @Override
    public boolean isValidFP(String customerMobileNo, String fpData) {
        System.out.println("validateFP in FIG_FundTransfer_Validator");
        return true;
    }

    @Override
    public boolean isValidCustomerMapping(String cusMobile, String bcoMobile) {
        return true;
    }

//    @Override
//    public boolean checkTransInprocess(String sourceCusMobile, int BCOID) {
//        return true;
//    }
    @Override
    public boolean isCustomerTxnWithinTxnLimits(String serviceProvider, String customerMobileNo, int amount, String serviceType) {
        return true;
    }

    @Override
    public boolean validateCustomerPin(String customerMobile, String cusPin) {
        return true;
    }

    @Override
    public boolean isValidDstCustomerMapping(String dstMobile, String bcoMobileno) {
        return true;
    }
}
