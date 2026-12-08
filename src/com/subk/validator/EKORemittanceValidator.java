/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.EKORemittanceDao;
import com.subk.util.Constants;
import com.subk.util.EKOCommisionsWithGSTCal;
import com.subk.util.MyException;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class EKORemittanceValidator {

    private Logger logger = Logger.getLogger(EKORemittanceValidator.class);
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

    public boolean isValidAddCustomerRequest(String bcoMobile, String bcoPin, String cusMobileNo, String cusName) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }


        if (cusName == null) {
            reason = "Customer name is missing";
            return false;
        }


        return true;
    }

    public boolean isValidResendOTPRequest(String bcoMobile, String bcoPin, String cusMobileNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        return true;
    }

    public boolean isValidVerifyCustomerIdentityRequest(String bcoMobile, String bcoPin, String cusMobileNo, String otp) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }
        if (otp == null) {
            reason = "OTP is missing";
            return false;
        }
        return true;
    }

    public boolean isValidGetBankDetailRequest(String bcoMobile, String bcoPin, String bankCode) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (bankCode == null) {
            reason = "bankcode is missing";
            return false;
        }

        return true;
    }

    public boolean isValidAccountNameInfoRequest(String bcoMobile, String bcoPin, String cusMobileNo, String accNo, String bankCode) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        if (accNo == null) {
            reason = "Account number is missing";
            return false;
        }

        if (bankCode == null) {
            reason = "bank code is missing";
            return false;
        }

        return true;
    }

    public boolean isValidAddRecipientRequest(String bcoMobile, String bcoPin, String cusMobileNo, String recipientMobile, String accNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        if (recipientMobile == null) {
            reason = "Recipient mobile number is missing";
            return false;
        }

        if (accNo == null) {
            reason = "Account number is missing";
            return false;
        }



        return true;
    }

    public boolean isValidGetAllRecipientsRequest(String bcoMobile, String bcoPin, String cusMobileNo) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        return true;
    }

    public boolean isValidGetRecipientRequest(String bcoMobile, String bcoPin, String cusMobileNo, String recipientId) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        if (recipientId == null) {
            reason = "Recipient Id is missing";
            return false;
        }

        return true;
    }

    public boolean isValidDeleteRecipientRequest(String bcoMobile, String bcoPin, String cusMobileNo, String recipientId) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobileNo == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        if (recipientId == null) {
            reason = "Recipient Id is missing";
            return false;
        }

        return true;
    }

    public boolean isValidGetAllBanksRequest(String bcoMobile, String bcoPin) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }

        return true;
    }

    public boolean isValidSubmitTransactionRequest(String bcoMobile, String bcoPin, String cusMobile, String recipientId, String transAmount, String channel) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (cusMobile == null) {
            reason = "Customer Mobile is missing";
            return false;
        }

        if (transAmount == null) {
            reason = "Transaction Amount is missing";
            return false;
        }

        if (recipientId == null) {
            reason = "Recipient Id is missing";
            return false;
        }
        if (channel == null) {
            reason = "Channel is missing";
            return false;
        }

        TransactionValidator tValidator = new TransactionValidator();

        if (!tValidator.isServiceUp(Constants.EKO_REMITTANCE, "EKO")) {
            reason = tValidator.getReason();
            return false;
        }

        float totalAmt = 0f;
        try {
    // ################Commented by subash for EKO Commisions Cal with GST###################
//            EKOCommisionsCal comCal = new EKOCommisionsCal(Float.valueOf(transAmount));
//            if (Integer.valueOf(channel) == 1) {
//                comCal.calNEFTCommision();
//            } else if (Integer.valueOf(channel) == 2) {
//                comCal.calIMPSCommision();
//            } else {
//                reason = "Invalid transaction mode";
//                return false;
//            }
            String kycStatus = "NON-KYC";
            logger.info("KYC Status:" + kycStatus);
            EKOCommisionsWithGSTCal comCal = new EKOCommisionsWithGSTCal(Float.valueOf(transAmount),kycStatus);
            float totalCom = comCal.getTotalCustCharges();
            logger.info("calculated total commision:" + totalCom);
            totalAmt = Float.valueOf(transAmount) + totalCom;
            totalAmt = Float.valueOf(String.format("%.2f", totalAmt));
            logger.info("Total amount:" + totalAmt);
        } catch (Exception e) {
            reason = "Unable to calculate commissions";
            logger.error(MyException.getExceptionLog(e));
            return false;
        }


        EKORemittanceDao eDao = new EKORemittanceDao();
        int bcoId = eDao.getBcoId(bcoMobile);
        eDao.closeDBConnections();
        if (!tValidator.isBcoHaveValidFloat(bcoId, totalAmt, Constants.DEC_FLOAT_FLAG)) {
            reason = tValidator.getReason();
            return false;
        }

        if (!tValidator.isCustomerTxnWithinTxnLimits("EKO", cusMobile, Integer.valueOf(transAmount), Constants.EKO_REMITTANCE)) {
            reason = tValidator.getReason();
            return false;
        }

        return true;
    }

    public boolean isValidRefundTransactionRequest(String bcoMobile, String bcoPin, String transId, String ekoTransId, String otp) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }


        if (transId == null && ekoTransId == null) {
            reason = "Transaction id missing";
            return false;
        }

        if (otp == null) {
            reason = "OTP is missing";
            return false;
        }


        return true;
    }

    public boolean isValidResendRefundTransactionRequest(String bcoMobile, String bcoPin, String transId, String ekoTransId) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }


        if (transId == null && ekoTransId == null) {
            reason = "Transaction id missing";
            return false;
        }



        return true;
    }

    public boolean isValidTransactionStatusRequest(String bcoMobile, String bcoPin, String transId) {
        if (!initValid(bcoMobile, bcoPin)) {
            return false;
        }
        if (transId == null) {
            reason = "Transid is missing";
            return false;
        }



        return true;
    }
}
