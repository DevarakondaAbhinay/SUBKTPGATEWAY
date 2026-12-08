/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public interface Constants {

    String deposit_Type = "001";
    String withdrawal_Type = "002";
    String fundTransfer_Type = "003";
    String mobileTopup_Type = "004";
    String balanceEnquiry_Type = "005";
    String ministatement_Type = "008";
    String dthTopup_Type = "009";
    String newDeposit_Type = "026";
    String newWithdrawal_Type = "027";
    String newFundTransfer_Type = "028";
    String newBalanceEnquiry_Type = "029";
    String newRegistration_Type = "030";

    String PIONEERSEEDS_ORDER="033";
    String PIONEERSEEDS_CANCEL="034";

    String bsflLoanRePayment_Type = "046";
    String pfLoanRecovery_Type = "049";
    String newMobileTopup_Type = "052";
    String newDthTopup_Type = "053";
    String initialDeposit_Type = "055";
    String initialDepositRefund_Type = "056";
    String BANK_LOAN_RECOVERY = "057";
    String Axis_IMPS = "025";
    String REMITTANCE = "058";
    String YESBank_SHG_Loan_Recovery="059";  
    String RECURRING_DEPOSIT = "032";
    String SB_FIG_CASHDEPOSIT = "061";
    String SB_FIG_CASHWITHDRAWAL = "062";
    String SB_FIG_FUNDTRANSFER = "063";
    String SB_FIG_BALANCEENQUIRY = "064";
    String SB_FIG_MINISTATEMENT = "065";

     String IIMPS_REG="058";
     String IIMPS_TXN="060";

//    String AXIS_AEPS_CASHDEPOSIT = "071";
//    String AXIS_AEPS_CASHWITHDRAWAL = "072";
//    String AXIS_AEPS_FUNDTRANSFER = "073";
//    String AXIS_AEPS_BALANCEENQUIRY = "074";
//    String AXIS_AEPS_MINISTATEMENT = "075";
//    String AXIS_AEPS_BFD = "076";
//    String AXIS_AEPS_KYC = "077";
    String RUPAY_CASHDEPOSIT = "041";
    String RUPAY_CASHWITHDRAWAL = "042";
    String RUPAY_BALANCEENQUIRY = "044";
    String RUPAY_MINISTATEMENT = "045";
    String AEPS_CASHDEPOSIT = "071";
    String AEPS_CASHWITHDRAWAL = "072";
    String AEPS_FUNDTRANSFER = "073";
    String AEPS_BALANCEENQUIRY = "074";
    String AEPS_MINISTATEMENT = "075";
    String AEPS_BFD = "076";
    String AEPS_KYC = "077";
    String AEPS_eKYC = "078";
    String AADHAAR_SEEDING = "079";
    String AADHAAR_SEEDING_STATUS_ENQUIRY = "225";

    String AEPS_MERCHANT_PAYMENT = "080";

    String AEPS_RD_CASHDEPOSIT = "066";
    String AEPS_RD_CASHWITHDRAWAL = "067";
    String AEPS_RD_FUNDTRANSFER = "068";
    String AEPS_RD_BALANCEENQUIRY = "069";
    String AEPS_RD_BFD = "070";
    
    String AEPS_RD_FINO_CASHWITHDRAWAL="231";
    String AEPS_RD_FINO_BALANCE_ENQUIRY="230";
    String FINOAEPS_TRANSACTION_ENQUIRY = "232";
    
    String FINODMT_FUNDTRANSFER_TRANSACTION="233";
    String FINODMT_TRANSACTION_ENQUIRY="234";
    
    String AXIS_FIG_CASHDEPOSIT = "081";
    String AXIS_FIG_CASHWITHDRAWAL = "082";
    String AXIS_FIG_FUNDTRANSFER = "083";
    String AXIS_FIG_BALANCEENQUIRY = "084";
    String AXIS_FIG_MINISTATEMENT = "085";
    String AXIS_FIG_BFD = "086";
    String AXIS_FIG_KYC = "087";

    String SB_TPD_CASHDEPOSIT = "088";

    String SB_NPA_LOANCOLLECTION = "089";
    String SB_NPA_COLLECTIONHISTORY = "090";

    String SB_Online_AccountOpening_NewDeup = "101";
    String SB_Online_AccountOpening_DataPush = "102";

    String PAYPOINT_MOBILE_TOPUP="037";
    String PAYPOINT_DTH_TOPUP="038";
    String PAYPOINT_MT="039";
    String EKO_REMITTANCE="040";

    String OXIGEN_WALLET_CREATION="091";
    String OXIGEN_WALLET_TOPUP="092";
    String OXIGEN_WALLET_BALANCE="093";
    String OXIGEN_WALLET_TO_BANK="094";

    String SHG_CASHDEPOSIT = "096";
    String SHG_CASHWITHDRAWAL = "097";
    String SHG_FUNDTRANSFER = "098";
    String SHG_BALANCEENQUIRY = "099";
    String SHG_MINISTATEMENT="100";

    String KB_FIG_CASHDEPOSIT = "201";
    String KB_FIG_CASHWITHDRAWAL = "202";
    String KB_FIG_FUNDTRANSFER = "203";
    String KB_FIG_BALANCEENQUIRY = "204";
    String KB_FIG_MINISTATEMENT = "205";

    String UBI_GROUP_REGISTRATION="211";
    String UBI_LOAN_ORIGINATION="212";
    String UBI_PENDING_REVIEW="213";
    String UBI_PENDING_SUBORDINATE="214";
    String UBI_PENDING_SUPERIOR="215";
    String UBI_APPROVED_LOANS="216";
    String UBI_REJECTED_LOANS="217";
    String UBI_RETURNED_LOANS="218";
    String UBI_LOAN_RECOVERY_HISTORY="219";
    String UBI_LOAN_RECOVERY="220";

    String PDS_AEPS_CASHWITHDRAWAL = "221";
    String PDS_AEPS_BALANCEENQUIRY = "222";

    String REMITTANCE_STATUS_0="Pending at Subk";
    String REMITTANCE_STATUS_1="Pending at Bank";
    String REMITTANCE_REFUND_STATUS="Fail";

    String EBT_Type = "013";
    String CLAB_BANKID = "014";
    String BCOFLOAT_REPLENISHMENT_Type = "101";
    String NONWALLET_BCOFLOAT_REPLENISHMENT_Type = "102";
    String VAYAM_PRODUCTS_DISPATCH_Type = "103";

    String PROD_CODE_RD = "02";
    String INVALID_STAFF_ID = "Invalid Staff ID";
    String INVALID_STAFF_PIN = "Invalid Staff Pin";
    String INVALID_HOLC_ID = "Invalid HOLC ID";
    String INVALID_HOLC_PASSWORD = "Invalid HOLC PASSWORD";
    String NO_HOLC_FOUND = "No HOLC found";
    String INVALID_STAFF_NEW_PASSWORD = "Invalid Staff New Password";
    String NO_STAFF_FOUND = "No Staff found";
    String AUTH_FAILED = "Authentication Failed";
    String STAFF_INVALID_NEW_PIN = "Invalid Staff New Pin";
    String STAFF_OLD_NEW_PIN_SAME = "Old pin and New pin are same";
    String BC_NOT_MAPPED_TO_FS = "BCO is not mapped to this FS";
    String STAFF_PIN_UPDATE_STATUS_RESPCODE = "S26";
    String IMEI_MISSING_IN_SERVER_RESPCODE = "S27";
    String SIM_MISSING_IN_SERVER_RESPCODE = "S28";
    String INC_FLOAT_FLAG = "INC";
    String DEC_FLOAT_FLAG = "DEC";
    String RD_INVALID_AMT = "Transaction amount should be multiple of Term Amount";
    String SUCCESS_SMS_RESP = "Messages Sent Successfully";

    
    
    HashMap<String, String> VENDOR_CODE =new HashMap<String, String>(){
        {
            put("001","07");
            put("001","07");
        }
    };

    String ROOTT = "SUBK_GATEWAY";
    String BCOIDT = "BCOID";
    String BCOMOBILET = "BCOMOBILE";
    String BCOPINT = "BCO_PIN";
    String TRANSIDT = "TRANSID";
    String CUSMOBILET = "CUSMOBILE";
    String CUSNAMET = "CUSNAME";
    String TRANSTYPET = "TRANSTYPE";
    String SERVICETYPET = "SERVICE_TYPE";
    String AMOUNTT = "TRANSAMT";
    String TRANSDATETIMET = "TRANSDATETIME";
    String BANKT = "BANK";
    String CUSTACCNOT = "CUSTACCNO";
    String TCUSTACCNOT = "TCUSTACCNO";
    String BALANCET = "BALANCE";
    String STATUST = "STATUS";
    String REASONT = "REASON";
    String REMARKST = "REMARKS";
    String FPT = "BIO_DATA";
    String FREQUENCYT = "FREQUENCY";

}
