/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

/**
 *
 * @author Ramakrishna
 */
public class PaypointMTConstants {

    public static final String BCO_MOBILE = "BCO_MOBILE";
    public static final String BCO_PIN = "BCO_PIN";
    public static final String CUSMOBILE = "CUS_MOBILE";
    public static final String OPERATOR_CODE = "OPERATOR_CODE";
    public static final String AMOUNT = "TransferAmount";
    public static final String SERVICE_TYPE = "SERVICE_TYPE";
    public static final String TRANSID = "TRANSID";
    
    public static final String  Title= "Title";
     public static final String  CustomerName= "CustomerName";
     public static final String TPIN="TPIN";
     public static final String  BirthDate= "BirthDate";
     public static final String  VerificationCode= "VerificationCode";
     public static final String  BeneficiaryName= "BeneficiaryName";
     public static final String  BeneficiaryMobile= "BeneficiaryMobile";
     public static final String  BeneficiaryBankName= "BeneficiaryBankName";
     public static final String  BeneficiaryBankAccNo= "BeneficiaryBankAccNo";
     public static final String  BeneficiaryIFSCCode= "BeneficiaryIFSCCode";
     public static final String  BeneficiaryBranchName= "BeneficiaryBranchName";
     public static final String  ChangeStatus= "ChangeStatus";
     public static final String  BankName= "BankName";
     public static final String  State= "State";
     public static final String  City= "City";
     public static final String  Branch= "Branch";
     public static final String  TranMode= "TranMode";
     public static final String  InterfaceTranNo= "InterfaceTranNo";
     public static final String  MTRequestNo= "MTRequestNo";
    
    
    
    
    public static final String GetCustomerStatus_URL = "/PaypointMTClient/getCustomerStatus?";
    public static final String RegisterCustomer_URL = "/PaypointMTClient/registerCustomer?";
    public static final String VerifyCustomerOTP_URL = "/PaypointMTClient/verifyCustomerOTP?";
    public static final String RegenerateCustomerOTP_URL = "/PaypointMTClient/regenerateCustomerOTP?";
    public static final String GetBeneficiaryList_URL = "/PaypointMTClient/getBeneficiaryList";
    public static final String ActivateDeactivateBeneficiary_URL = "/PaypointMTClient/activateDeactivateBeneficiary";
    public static final String GetBankList_URL = "/PaypointMTClient/getBankList";
    public static final String GetIFSCCode_URL = "/PaypointMTClient/getIFSCCode?";
    public static final String SubmitPaymentDetails_URL = "/PaypointMTClient/submitPaymentDetails?";
    public static final String GetTransactionStatus_URL = "/PaypointMTClient/getTransactionStatus?";
    public static final String ResetWalletPIN_URL = "/PaypointMTClient/resetWalletPIN?";
}
