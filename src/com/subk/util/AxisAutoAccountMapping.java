/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.AxisAutoAccountMappingDao;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Ramakrishna-IT
 */
public class AxisAutoAccountMapping {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    public synchronized Map mapAccountNumber(String bcoID, String custMobile, String solID, String solIDSNo) {
        logger = log.getLogger(AxisAutoAccountMapping.class);
        logger.info("@@@ Auto Account mapping Start @@");
        logger.info("bcoID:" + bcoID);
        logger.info("custMobile:" + custMobile);
        logger.info("solID:" + solID);
        logger.info("solID sno:" + solIDSNo);
        HashMap mapDetails = new HashMap();
        int lastID = 0;

        String accNo = "SK/";
        String reqSolID = "0000";
        String reqCustID = "0000000";
        //  String bankCustID="SK1";
        String bankCustID = "SK";

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String date = sdf.format(new Date());

//        ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources.uniphoreResource");
//        String driver = rb.getString("DRIVER");
//        String url = rb.getString("AXIS_DB_URL");
//        String userName = rb.getString("AXIS_DB_USER");
//        String password = rb.getString("AXIS_DB_PASSWORD");

        //String urerName= rb.getString("USERNAME");
        // String password=rb.getString("PASSWORD");

        AxisAutoAccountMappingDao mappingDao = null;

        try {
            mappingDao = new AxisAutoAccountMappingDao();
            /*   dbhelper = new DataBaseHelper(driver, url, userName, password);
             String getCustIDQuery = "select max(SUBSTRING(Bank_Customer_ID,3,40)) Max_ID from Axis_Auto_Account_Mapping";
             logger.info("Query to get max of BankCustomer id:" + getCustIDQuery);
             List list = dbhelper.exeQuery(getCustIDQuery);
             logger.info("Result:" + list);
             //if(list.size()>0){
             HashMap map = (HashMap) list.get(0);
             if (map.get("Max_ID") != null) {
             String id = map.get("Max_ID").toString();
             logger.info("Max id:" + id);
             try {
             lastID = Integer.parseInt(id);
             } catch (Exception e) {
             }
             logger.info("Max of BankCustomer id:" + lastID);
             }
             */

            Integer maxId = mappingDao.getMaxBankCustomerId();
            logger.info("Max of bank customer Id:" + maxId);
            if (maxId == null) {
                logger.error("Bank customer id is null. cant be processed");
                mapDetails.put("STATUS", "S5");
                mapDetails.put("REASON", "Unable to process Account mapping");
                return mapDetails;
            }
            lastID = maxId;
            lastID++;


//code to get sol id serial number     
       /*
             String solidSNQuery="SELECT BRANCHID_SNO FROM BCO_Profile WHERE BCO_ID="+bcoID;
             ArrayList  alist=(ArrayList) dbhelper.exeQuery(solidSNQuery);
             HashMap sNoMap=(HashMap) alist.get(0);
             if(map.get("BRANCHID_SNO")!=null){
             solIDSNo= sNoMap.get("BRANCHID_SNO").toString();
             logger.info("soldID Sno:"+solIDSNo);
        
             }else{
          
             logger.info("Branch id serial number is not set. Plz contact customercare");
             mapDetails.put("STATUS", "S1");
             mapDetails.put("REASON", "Branch id serial number is not set. Plz contact customercare");  
             return mapDetails;
             }
        
             */

            String solIDsnoReq = "00";
            solIDsnoReq = solIDsnoReq.substring(0, solIDsnoReq.length() - solIDSNo.length()) + solIDSNo;

            logger.info("Final solid sno:" + solIDSNo);
            reqSolID = reqSolID.substring(0, reqSolID.length() - solID.length()) + solID;
            logger.info("Final solID:" + reqSolID);
            accNo += reqSolID + "01" + solIDsnoReq + "1" + custMobile.substring(6);
            System.out.println("Final AccNo:" + accNo);

            reqCustID = reqCustID.substring(0, reqCustID.length() - (lastID + "").length()) + lastID;
            bankCustID += reqCustID;
            logger.info("BankCustomerID:" + bankCustID);


            boolean rslt = mappingDao.insertAccountMappingDetails(custMobile, accNo, bankCustID, Integer.valueOf(bcoID), date);
            if (rslt) {
                mapDetails.put("STATUS", "00");
                mapDetails.put("REASON", "SUCCESS");
                mapDetails.put("AC_NO", accNo);
                mapDetails.put("BANK_CUST_ID", bankCustID);

            } else {
                mapDetails.put("STATUS", "S2");
                mapDetails.put("REASON", "Unable to insert Account mapping details");
            }


            /*    String accountUpdateQuery = "insert into Axis_Auto_Account_Mapping values(" + custMobile + ",'" + accNo + "','" + bankCustID + "'," + bcoID + ",'" + date + "')";
             logger.info("Query to update Acc Details:" + accountUpdateQuery);
             int result = dbhelper.exeUpdadeQuery(accountUpdateQuery);
             System.out.println("Result:" + result);
             if (result > 0) {
             mapDetails.put("STATUS", "00");
             mapDetails.put("REASON", "SUCCESS");
             mapDetails.put("AC_NO", accNo);
             mapDetails.put("BANK_CUST_ID", bankCustID);
             } else {
             mapDetails.put("STATUS", "S2");
             mapDetails.put("REASON", "Unable to insert Account mapping details");
             }*/


        } catch (Exception e) {
            logger.error("Exception occured mapAccountNumber:" + e.getMessage());
            mapDetails.put("STATUS", "S1");
            mapDetails.put("REASON", "Unable to process Account mapping");
        } finally {
            if (mappingDao != null) {
                mappingDao.closeConnection();
            }
        }


        return mapDetails;
    }

    public static void main(String ar[]) {
        AxisAutoAccountMapping acc = new AxisAutoAccountMapping();
        HashMap res = (HashMap) acc.mapAccountNumber("99999999", "3333330008", "1101", "01");
        System.out.println("Final Resulst :" + res);
    }
}
