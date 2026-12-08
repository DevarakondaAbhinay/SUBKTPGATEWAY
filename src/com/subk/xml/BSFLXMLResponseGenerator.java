/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.util.BSFLConstants;
import java.util.ArrayList;
import org.apache.log4j.Logger;

/**
 *
 * @author subashkumar.s
 */
public class BSFLXMLResponseGenerator {

    static Logger log = Logger.getLogger(BSFLXMLResponseGenerator.class);

   
    public static String getResponseXML(String reason, String resCode) {
        String responseData = "<Bsfl_Loan_Recovery>";
        responseData += "<Reason>" + (reason) + "</Reason>";
        responseData += "<Status_Code>" + (resCode) + "</Status_Code>";
        responseData += "</Bsfl_Loan_Recovery>";
        log.info("Response:" + responseData);

        return responseData;
    }

  

  

    public static String getLastFiveTransXML(String result, String unitName) {
        String responseData = "<LSR_DETAILS>";
        responseData += "<Trans_Details>" + result + "</Trans_Details>";
        responseData += "<Unit_Name>" + (unitName) + "</Unit_Name>";
        responseData += "<Reason>" + ("Success") + "</Reason>";
        responseData += "<Status_Code>" + ("00") + "</Status_Code>";
        responseData += "</LSR_DETAILS>";
        log.info("Response:" + responseData);

        return responseData;
    }

    public static String getTransSummaryXML(String result, String unitName, String lsrID, String lsrName, String dateTime) {
        String responseData = "<LSR_DETAILS>";
        responseData += "<Trans_Details>" + result + "</Trans_Details>";
        responseData += "<Unit_Name>" + (unitName) + "</Unit_Name>";
        responseData += "<LSR_Id>" + (lsrID) + "</LSR_Id>";
        responseData += "<Trans_DateTime>" + (dateTime) + "</Trans_DateTime>";
        responseData += "<LSR_Name>" + (lsrName) + "</LSR_Name>";
        responseData += "<Reason>" + ("Success") + "</Reason>";
        responseData += "<Status_Code>" + ("00") + "</Status_Code>";
        responseData += "</LSR_DETAILS>";
        log.info("Response:" + responseData);

        return responseData;
    }

    public static String getTransDetailsXML(ArrayList<String> result, String unitName) {
        String responseData = "<Bsfl_Loan_Recovery>";
        for (int i = 0; i < result.size(); i++) {
            String details = result.get(i);
            String data[] = details.split("\\|");
            String lsrid = data[0];
            String transid = data[1];
            String receiptno = data[2];
            String loanno = data[3];
            String name = data[4];
            String paidamt = data[5];
            String dateTime = data[6];
            String CusMobile = data[7];
            log.info("LSR_ID : " + lsrid);
            log.info("Trans_Id : " + transid);
            log.info("Loan_Number : " + loanno);
            log.info("Name : " + name);
            log.info("Receipt_Number : " + receiptno);
            log.info("Paid_Amount : " + paidamt);
            log.info("Trans_DateTime : " + dateTime);
            log.info("Customer Mobile No : " + CusMobile);

            responseData += "<Customer>";
            responseData += "<LSR_Id>" + (lsrid) + "</LSR_Id>";
            responseData += "<Trans_Id>" + (transid) + "</Trans_Id>";
            responseData += "<Loan_Number>" + (loanno) + "</Loan_Number>";
            responseData += "<Name>" + (name) + "</Name>";
            responseData += "<Receipt_Number>" + (receiptno) + "</Receipt_Number>";
            responseData += "<Paid_Amount>" + (paidamt) + "</Paid_Amount>";
            responseData += "<Trans_DateTime>" + (dateTime) + "</Trans_DateTime>";
            responseData += "<Phone_Number>" + (CusMobile) + "</Phone_Number>";
            responseData += "</Customer>";
        }
        responseData += "<Unit_Name>" + (unitName) + "</Unit_Name>";
        responseData += "<Reason>" + ("Success") + "</Reason>";
        responseData += "<Status_Code>" + ("00") + "</Status_Code>";
        responseData += "</Bsfl_Loan_Recovery>";
        log.info("Response:" + responseData);

        return responseData;
    }

  

   
  

   

    public static String getRespLoanRecXML(BSFLJlgGroupLoanDetails grpDetails) {
        String responseData = null;
        try {
            responseData = "<"+BSFLConstants.Root+">";
            responseData += "<"+BSFLConstants.LSR_ID+">" + grpDetails.getLsrId() + "</"+BSFLConstants.LSR_ID+">";
            responseData += "<"+BSFLConstants.CompanyCode+">" + grpDetails.getCompCode() + "</"+BSFLConstants.CompanyCode+">";
            responseData += "<"+BSFLConstants.MainCode+">" + grpDetails.getMainCode() + "</"+BSFLConstants.MainCode+">";
            responseData += "<"+BSFLConstants.UnitCode+">" + grpDetails.getUnitCode() + "</"+BSFLConstants.UnitCode+">";
            responseData += "<"+BSFLConstants.UnitName+">" + grpDetails.getUnitName() + "</"+BSFLConstants.UnitName+">";
            responseData += "<"+BSFLConstants.BCOID+">" + grpDetails.getBcoId() + "</"+BSFLConstants.BCOID+">";
            responseData += "<"+BSFLConstants.TransId+">" + grpDetails.getTransId() + "</"+BSFLConstants.TransId+">";
            responseData += "<"+BSFLConstants.DateTime+">" + grpDetails.getTransDateTime() + "</"+BSFLConstants.DateTime+">";
            responseData += "<"+BSFLConstants.totalPaidAmout+">" + grpDetails.getTotColAmount() + "</"+BSFLConstants.totalPaidAmout+">";
            responseData += "<"+BSFLConstants.JlgGroupNumber+">" + grpDetails.getJlgGroupNo() + "</"+BSFLConstants.JlgGroupNumber+">";
            ArrayList<BSFLJlgLoanDetails> detailsList = grpDetails.getLoanDetailsList();
            
            for (int i = 0; i < detailsList.size(); i++) {
                BSFLJlgLoanDetails details = detailsList.get(i);
                responseData += "<"+BSFLConstants.Customer+">";
                responseData += "<"+BSFLConstants.customerName+">" + details.getCustomerName() + "</"+BSFLConstants.customerName+">";
                responseData += "<"+BSFLConstants.LoanNumber+">" +details.getLoanNumber() + "</"+BSFLConstants.LoanNumber+">";
                responseData += "<"+BSFLConstants.Receipt_Number+">" +details.getReceiptNumber()+ "</"+BSFLConstants.Receipt_Number+">";
                responseData += "<"+BSFLConstants.paidAmount+">" + details.getCollectedAmount()+ "</"+BSFLConstants.paidAmount+">";
                responseData += "<"+BSFLConstants.osAmount+">" + details.getOsAmount()+ "</"+BSFLConstants.osAmount+">";
                responseData += "<"+BSFLConstants.odAmount+">" + details.getOdAmount()+ "</"+BSFLConstants.odAmount+">";
                responseData += "<"+BSFLConstants.odDays+">" + details.getOdDays()+ "</"+BSFLConstants.odDays+">";
                responseData += "<"+BSFLConstants.toBeCollectedAmount+">" + details.getTobecollAmount()+ "</"+BSFLConstants.toBeCollectedAmount+">";
                responseData += "<"+BSFLConstants.repaySchedule+">" + details.getTobecollrepaySchedule()+ "</"+BSFLConstants.repaySchedule+">";
                responseData += "</"+BSFLConstants.Customer+">";
            }
            responseData += "<"+BSFLConstants.status+">" + grpDetails.getStatus() + "</"+BSFLConstants.status+">";
            responseData += "<"+BSFLConstants.reason+">" + grpDetails.getReason() + "</"+BSFLConstants.reason+">";
            responseData += "</"+BSFLConstants.Root+">";
            log.info("Response:" + responseData);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Ex in getRespLoanRecXML:"+e.getMessage());
        }
        return responseData;
    }
   
}
