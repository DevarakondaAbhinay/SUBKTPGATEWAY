/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.PaypointMTBenificiaryForm;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class PaypointMTValidator {

    private Logger logger = Logger.getLogger(PaypointMTValidator.class);
    private String reason;

    public String getReason() {
        return reason;
    }

    public boolean initValid(String bcoMobile, String bcoPin) {
        logger.info("bcoMobile:" + bcoMobile);
        if (bcoMobile == null) {
            reason = "Bco Mobile missing";
            return false;
        }

        if (bcoPin == null) {
            reason = "Bco pin missing";
            return false;
        }

        TransactionValidator tValidator = new TransactionValidator();
        if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
            reason = tValidator.getReason();
            return false;
        }

//        String cusMobile = oxiForm.getBcoMobile();
//        logger.info("cusMobile:" + cusMobile);
//
//        if (cusMobile == null) {
//            reason = "customer mobile missing";
//            return false;
//        }




        return true;
    }

    public boolean isValidCustomerStatusRequest(String bcoMobile, String bcoPin, String cusMobileNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }
        return true;
    }

    public boolean isValidRegisterCustomerRequest(String bcoMobile, String bcoPin, String cusMobileNo, String title, String cusName, String cusDOB) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

//        if (title == null) {
//            reason = "Title is missing";
//            return false;
//        }
//        if (cusName == null) {
//            reason = "Customer name is missing";
//            return false;
//        }

//        if (cusDOB == null) {
//            reason = "Customer DOB is missing";
//            return false;
//        }
        return true;
    }

    public boolean isValidVerifyCustomerOTPRequest(String bcoMobile, String bcoPin, String cusMobileNo, String verificationCode) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }
        if (verificationCode == null) {
            reason = "Verification code is missing";
            return false;
        }
        return true;
    }

    public boolean isValidRegenerateCustomerOTPRequest(String bcoMobile, String bcoPin, String cusMobileNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        return true;
    }

    public boolean isValidGetBeneficiaryListRequest(String bcoMobile, String bcoPin, String cusMobileNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        return true;
    }

    public boolean isValidActivateDeactivateBeneficiaryRequest(String bcoMobile, String bcoPin, String cusMobileNo, PaypointMTBenificiaryForm benForm) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer mobile is missing";
            return false;
        }

        if (benForm == null) {
            reason = "Benificiary details is missing";
            return false;
        }

        if (benForm.getBenName() == null) {
            reason = "Benificiary name is missing";
            return false;
        }


        if (benForm.getBenBankName() == null) {
            reason = "Benificiary bank name is missing";
            return false;
        }

        if (benForm.getBenBankAccNo() == null) {
            reason = "Benificiary bank account is missing";
            return false;
        }

        if (benForm.getBenIFSCCode() == null) {
            reason = "Benificiary ifsc code is missing";
            return false;
        }

        if (benForm.getBenBranchName() == null) {
            reason = "Benificiary branch name is missing";
            return false;
        }

        if (benForm.getChangeStatus() == null) {
            reason = "Change status is missing";
            return false;
        }

        return true;
    }

    public boolean isValidBankListRequest(String bcoMobile, String bcoPin) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        return true;
    }

    public boolean isValidIFSCCodeRequest(String bcoMobile, String bcoPin, String bankName, String state, String city, String branch) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }

        if (bankName == null) {
            reason = "Bank name is missing";
            return false;
        }

        if (state == null) {
            reason = "city is missing";
            return false;
        }

        if (branch == null) {
            reason = "Branch is missing";
            return false;
        }


        return true;
    }

    public boolean isValidSubmitPaymentDetailsRequest(String bcoMobile, String bcoPin, String cusMobile,String tpin, String transAmt, String transMode, PaypointMTBenificiaryForm benForm) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobile == null) {
            reason = "Customer Mobile is missing";
            return false;
        }
        
         if (tpin == null) {
            reason = "Customer TPIN is missing";
            return false;
        }

        if (transAmt == null) {
            reason = "Transaction amount is missing";
            return false;
        }

        if (transMode == null) {
            reason = "Transaction mode  is missing";
            return false;
        }
       
        if (benForm == null) {
            reason = "Benificiary details missing";
            return false;
        }
        
        if (benForm.getBenName()== null) {
            reason = "Benificiary name is missing";
            return false;
        }
        
        if (benForm.getBenBankName() == null) {
            reason = "Benificiary ifsc code is missing";
            return false;
        }

        if (benForm.getBenMobile() == null) {
            reason = "Benificiary mobile is missing";
            return false;
        }

        if (benForm.getBenBankName() == null) {
            reason = "Bank name is missing";
            return false;
        }

        if (benForm.getBenBankAccNo() == null) {
            reason = "Benificiary bank account number is missing";
            return false;
        }

        if (benForm.getBenIFSCCode() == null) {
            reason = "IFSC code is missing";
            return false;
        }

        if (benForm.getBenBranchName() == null) {
            reason = "Branch name is missing";
            return false;
        }

        return true;
    }

    public boolean isValidTransactionStatusRequest(String bcoMobile, String bcoPin, String cusMobileNo, String mtRequestNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        if (mtRequestNo == null) {
            reason = "MTRequestNo is missing";
            return false;
        }

        return true;
    }
    
    
      public boolean isValidResetWalletPinRequest(String bcoMobile, String bcoPin, String cusMobileNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }


        return true;
    }
      
      
}
