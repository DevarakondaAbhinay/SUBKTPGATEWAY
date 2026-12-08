/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.YES_Bank_Loan_Details;
import com.subk.form.YES_Bank_SHG_Group_Details;
import com.subk.util.Constants;
import com.subk.util.YES_Bank_Constants;
import com.uniphore.log.Log;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class Delphix_Loan_RecoveryDao extends TransactionDao {

    private long id;
    private String Trans_ID;
    private String Trans_Type;
    private String Service_Type;
    private String LSR_ID;
    private String SHG_Group_No;
    private String Loan_No;
    private String Customer_Name;
    private String Customer_Mobile;
    private String ToBeCollectedAmount;
    private String OutstandingAmount;
    private String PaidAmount;
    private String Unit_Code;
    private String Company_Code;
    private String RepayType;
    private String MainCode;
    private String DateTime;
    private String Status;
    private String Reason;
    private String Remarks;
    static Log log = new Log();
    static Logger logger = null;

    public Delphix_Loan_RecoveryDao() {
        logger = log.getLogger(Delphix_Loan_RecoveryDao.class);
    }

    public long saveRequestDetails(HashMap inputDetails) {
        initParameters(inputDetails);
        long id = 0;
        Connection con = null;
        PreparedStatement pstmt = null;
        try {

            String query = "insert into Delphix_Loan_Recovery_Request(Trans_ID,Service_Type,LSR_ID,SHG_Group_No,Loan_No,Customer_Name,"
                    + "Customer_Mobile,ToBeCollectedAmount,OutstandingAmount,PaidAmount,Unit_Code,Company_Code,RepayType,MainCode,DateTime) "
                    + "values ('" + Trans_ID + "','" + Service_Type + "','" + LSR_ID + "','" + SHG_Group_No + "','" + Loan_No + "','" + Customer_Name + "','" + Customer_Mobile + "','" + ToBeCollectedAmount + "','" + OutstandingAmount + "','" + PaidAmount + "','" + Unit_Code + "','" + Company_Code + "','" + RepayType + "','" + MainCode + "','" + DateTime + "')";
            logger.info(query);

            long returnID = executeUpdate(query);

            if (returnID == 0) {
                return returnID;
            }
            ResultSet rs = executeQuery("select SCOPE_IDENTITY()");
            System.out.println("RS:" + rs);
            if (rs.next()) {
                id = rs.getLong(1);
                logger.info("ID:" + id);
            }
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }


    }

    public boolean saveResponseDetails(HashMap inputDetails) {
        initParameters(inputDetails);
        PreparedStatement pstmt = null;

        try {

            String query = "insert into Delphix_Loan_Recovery_Response(Trans_ID,Service_Type,LSR_ID,SHG_Group_No,Loan_No,Customer_Name,"
                    + "Customer_Mobile,ToBeCollectedAmount,OutstandingAmount,PaidAmount,Unit_Code,Company_Code,RepayType,MainCode,Status,Reason,Remarks,DateTime) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            System.out.println(query);
            pstmt = getPrepareStatement(query);
            pstmt.setString(1, Trans_ID);
            pstmt.setString(2, Service_Type);
            pstmt.setString(3, LSR_ID);
            pstmt.setString(4, SHG_Group_No);
            pstmt.setString(5, Loan_No);
            pstmt.setString(6, Customer_Name);
            pstmt.setString(7, Customer_Mobile);
            pstmt.setString(8, ToBeCollectedAmount);
            pstmt.setString(9, OutstandingAmount);
            pstmt.setString(10, PaidAmount);
            pstmt.setString(11, Unit_Code);
            pstmt.setString(12, Company_Code);
            pstmt.setString(13, RepayType);
            pstmt.setString(14, MainCode);

            pstmt.setString(15, Status);
            pstmt.setString(16, Reason);
            pstmt.setString(17, Remarks);
            pstmt.setString(18, DateTime);

            int a = pstmt.executeUpdate();
            System.out.println("rows:" + a);
            if (a > 0) {
                return true;
            } else {
                return false;
            }


        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }


    }

    private void initParameters(HashMap inputDetails) {
        Trans_ID = String.valueOf(inputDetails.get(YES_Bank_Constants.TtransID));
         Service_Type= String.valueOf(inputDetails.get(YES_Bank_Constants.TserviceType));
        LSR_ID = String.valueOf(inputDetails.get(YES_Bank_Constants.TlsrID));
        SHG_Group_No = String.valueOf(inputDetails.get(YES_Bank_Constants.TshgNumber));
        Loan_No = String.valueOf(inputDetails.get(YES_Bank_Constants.TloanNumber));
        Customer_Name = String.valueOf(inputDetails.get(YES_Bank_Constants.TcustomerName));
        Customer_Mobile = String.valueOf(inputDetails.get(YES_Bank_Constants.TcustomerMobile));
        ToBeCollectedAmount = String.valueOf(inputDetails.get(YES_Bank_Constants.TtoBeCollectedAmount));
        OutstandingAmount = String.valueOf(inputDetails.get(YES_Bank_Constants.ToutstandingAmount));
        PaidAmount = String.valueOf(inputDetails.get(YES_Bank_Constants.TpaidAmount));
        Unit_Code = String.valueOf(inputDetails.get(YES_Bank_Constants.TunitCode));
        Company_Code = String.valueOf(inputDetails.get(YES_Bank_Constants.TcompanyCode));
        RepayType = String.valueOf(inputDetails.get(YES_Bank_Constants.TrepayType));
        MainCode = String.valueOf(inputDetails.get(YES_Bank_Constants.TmainCode));
        DateTime = String.valueOf(inputDetails.get(YES_Bank_Constants.TdateTime));

        Status = String.valueOf(inputDetails.get(YES_Bank_Constants.Tstatus));
        Reason = String.valueOf(inputDetails.get(YES_Bank_Constants.Treason));
        Remarks = String.valueOf(inputDetails.get(YES_Bank_Constants.Tremarks));

    }

    public long saveTransactionDetails(long stanNo, String BcoID, String Ucid, String TransAMT, String TransDateTime, String CapDateTime, String TransType, String TransStatus, String CusMob, String BcoBank, String Channel, String AuthType, String Remarks) {

        long identity = 0;
        CallableStatement cstmt = null;
        try {
            //  String query = "insert into transaction_details(SysTraceAuditNo,BCO_ID,UCID,Trans_Amount,Trans_DateTime,Capture_Date,Trans_Type,Trans_Status,CusMobileNo,Service_Provider_name,channel,Auth_Type,Remarks) values (?,?,?,?,?,?,?,?,?,?,?,?,?)";

            String query = "{call TRANSACTION_DTLS_INSERT_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
            cstmt = getCallableStatement(query);
            cstmt.setLong(1, stanNo);
            cstmt.setInt(2, Integer.parseInt(BcoID));
            cstmt.setString(3, Ucid);
            cstmt.setFloat(4, Float.parseFloat(TransAMT));
            cstmt.setString(5, TransDateTime);
            cstmt.setString(6, CapDateTime);
            cstmt.setString(7, TransType);
            cstmt.setString(8, TransStatus);
            cstmt.setString(9, CusMob);
            cstmt.setString(10, BcoBank);
            cstmt.setString(11, Channel);
            cstmt.setString(12, AuthType);
            cstmt.setString(13, Remarks);
            cstmt.registerOutParameter(14, java.sql.Types.LONGVARCHAR);

//            if(pstmt.executeUpdate()==0){
//                return 0;
//            }
////            if (!pstmt.execute()) {
////                return 0;
////            }
//
////            ResultSet rs = pstmt.executeQuery("select @@IDENTITY");
//            ResultSet rs = pstmt.getResultSet();
//            System.out.println("RS:" + rs);
//            while (rs.next()) {
//                identity = rs.getLong(1);
//                System.out.println("Identity:" + identity);
//            }

            cstmt.execute();
            identity = cstmt.getLong(14);


            return identity;

        } catch (Exception e) {
            e.printStackTrace();
            return 0;

        }



    }

//    public long getStanNo(String bankName) throws Exception {
//
//        String applicationName = "SUBKDB";
//
//        DBHelper dBHelper = new DBHelper();
//        String bankID = dBHelper.getBankIdByName(bankName);
//
//        STAN_Generation stanGen = new STAN_Generation();
//        return stanGen.getStan(getSession(), applicationName, bankID);
//
//
//
//    }

    public boolean updateTransactionStatus(long transID, String trans_Status, String remarks) {
        String query = "";
        try {
            if (trans_Status != null && trans_Status.equalsIgnoreCase("Success")) {
                query = "update Transaction_details set Trans_Status='" + trans_Status + "' where Trans_ID=" + transID;

            } else {
                query = "update Transaction_details set Trans_Status='" + trans_Status + "',FailureReason='" + remarks + "' where Trans_ID=" + transID;
            }



            System.out.println(query);
            return execute(query);
        } catch (Exception e) {
            logger.error("Ex:"+e.getMessage());
            return false;
        }

    }

   public boolean updateBCOFloat(int bcoID, String floatFlag, float transAmt, long transID) {

       
       String paymentUpdateFlag = "No";
        String mode = null;
        String cheque = null;
        String depositedbank = null;
        String cash = null;
        String remarks=null;
        return super.updateBcoFloat(bcoID, floatFlag, transAmt, paymentUpdateFlag, transID, remarks, mode, cheque, depositedbank, cash);
    }

    public String fetchSGHDetails(String bcoId) {

        String resp = "";
        try {
            String query = "select TOP 5 convert(varchar,Trans_ID)+'!'+CusMobileNo+'!'+convert(varchar,Trans_Amount)+'!'+Trans_DateTime response from Transaction_details where Bco_Id=" + bcoId + " and  Trans_Type='" + Constants.YESBank_SHG_Loan_Recovery + "' and Trans_Status='Success' order by Trans_ID desc";
            logger.info(query);
            ArrayList al2 = (ArrayList) executeRawQuery(query);
            logger.info(al2);
            if (!al2.isEmpty()) {
                for (int i = 0; i < al2.size(); i++) {
                    HashMap hm = (HashMap) al2.get(i);
                    resp += hm.get("response") + "#";
                }
            } else {
                return null;
            }
            logger.info(resp);
            return resp;
        } catch (Exception e) {
            logger.error(e.getMessage());
            return null;
        }
    }

    public YES_Bank_SHG_Group_Details fetchTransIdDetails(String transId) {

        YES_Bank_SHG_Group_Details groupDetails = null;
        try {
            String query = "select Trans_ID,Service_Type,LSR_ID,SHG_Group_No,Loan_No,Customer_Name,Customer_Mobile,OutstandingAmount,PaidAmount,Unit_Code,Company_Code,MainCode,Status,Reason,DateTime from Delphix_Loan_Recovery_Response where Trans_ID='" + transId + "'";
            logger.info(query);
            ArrayList al2 = (ArrayList) executeRawQuery(query);
            logger.info(al2);
            ArrayList<YES_Bank_Loan_Details> al = new ArrayList<YES_Bank_Loan_Details>();
            if (!al2.isEmpty()) {
                groupDetails = new YES_Bank_SHG_Group_Details();
                for (int i = 0; i < al2.size(); i++) {
                    YES_Bank_Loan_Details loanDetails = new YES_Bank_Loan_Details();
                    HashMap map = (HashMap) al2.get(i);
                    groupDetails.setShgNumber(String.valueOf(map.get("SHG_Group_No")));
                    groupDetails.setTransID(String.valueOf(map.get("Trans_ID")));
                    groupDetails.setLsrID(String.valueOf(map.get("LSR_ID")));
                    groupDetails.setUnitCode(String.valueOf(map.get("Unit_Code")));
                    groupDetails.setCompanyCode(String.valueOf(map.get("Company_Code")));
                    groupDetails.setMainCode(String.valueOf(map.get("MainCode")));
                    groupDetails.setStatus(String.valueOf(map.get("Status")));
                    groupDetails.setReason(String.valueOf(map.get("Reason")));
                    groupDetails.setDateTime(String.valueOf(map.get("DateTime")));

                    loanDetails.setLoanNumber(String.valueOf(map.get("Loan_No")));
                    loanDetails.setCustomerName(String.valueOf(map.get("Customer_Name")));
                    loanDetails.setCustomerMobile(String.valueOf(map.get("Customer_Mobile")));
                    loanDetails.setOutstandingAmount(String.valueOf(map.get("OutstandingAmount")));
                    loanDetails.setPaidAmount(String.valueOf(map.get("PaidAmount")));

                    al.add(loanDetails);




                }
            }else{
                return null;
            }
            groupDetails.setLoanDetailsList(al);

            return groupDetails;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error(e.getMessage());
            return groupDetails;
        }
    }
}
