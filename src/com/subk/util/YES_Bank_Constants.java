/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

/**
 *
 * @author Ramakrishna-IT
 */
public interface YES_Bank_Constants {

    String TRoot = "TP_GATEWAY";
    String TbcoMobile="Bco_Mobile";
    String TbcoPin="Bco_Pin";
    String TbcoId="Bco_Id";
    String TlsrID = "LSR_Id";
    String TshgNumber = "SHG_No";
    String TtotalPaidAmout = "Total_Amount";
    String TunitCode = "Unit_Code";
    String TcompanyCode = "Company_Code";
    String TrepayType = "Repay_Type";
    String TmainCode = "Main_Code";
    String TtransID = "Trans_Id";
    String TtransType="Trans_Type";
    String TdateTime = "Date";
    String Tcustomer = "Customer";
    String TloanNumber = "Loan_Number";
    String TcustomerName = "Name";
    String TtoBeCollectedAmount = "To_Be_Collected_Amount";
    String TcustomerMobile = "Phone";
    String TpaidAmount = "Collected_Amount";
    String ToutstandingAmount = "Outstanding_Amount";
    String Tstatus = "Status";
    String Treason = "Reason";
    String Tremarks="Remarks";
    String TserviceType="Service_Type";
    
    
      String TmobileNoUpdate = "MobileNo_Update";
    
    String TshgDetails="SHG_Details";
    String TtransDetails="Trans_Details";
    
    
    String fetchLoanDetailsURL="/ViTranSPDelphixIntegration/IndividualDetailsRequest";
    String fetchSHGGroupDetailURL="/ViTranSPDelphixIntegration/SHGDetailsRequest";
    String loanRecoveryURL="/ViTranSPDelphixIntegration/IndivRecoReqDetails";
    String shgGroupRecoveryURL="/ViTranSPDelphixIntegration/SHGRecoReqDetails";
    String mobileNoUpdationURL="/ViTranSPDelphixIntegration/MobileNoUpdation";
            
         
    String MOBILENO_UPDATION="MobileNo Updation";

    String SHG_DETAILS="SHG Group Fetching";
    String LOAN_DETAILS="Loan Fetching";
    
    String SHG_RECOVERY="SHG Group Recovery";
    String LOAN_RECOVERY="Loan Recovery";
    
    
    
    
    
    
}
