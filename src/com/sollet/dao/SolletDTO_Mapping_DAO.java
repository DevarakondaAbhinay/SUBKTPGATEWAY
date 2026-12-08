/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.sollet.dao;

import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.TripleDES;
import com.uniphore.util.XMLParser;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author 1033
 */
public class SolletDTO_Mapping_DAO extends TransactionDao {

    public String loadServiceProviders(String serviceType, Logger logger) throws SQLException {
        Connection con = null;
        CallableStatement csmt = null;
        ResultSet rs = null;
        StringBuilder sb = new StringBuilder();
        try {
            logger.info("Loading service provider for service " + serviceType + " calling procedure call spGetOperators(?) with serviceType as input");
            con = getConnection1();
            csmt = con.prepareCall("{ call spGetOperators(?)}");
            csmt.setString(1, serviceType);
            // System.out.println("Before calling");
            rs = csmt.executeQuery();

            while (rs.next()) {
                sb.append(rs.getString("OC_Optr_Code")).append("#").append(rs.getString("OC_Optr_Name")).append("!");
            }
            logger.info("Operators Response " + sb.toString());
            return sb.toString();
        } catch (Exception e) {
            logger.error("Exception occured at SolletDTO_Mapping_DAO , loadServiceProvidersn method " + e);
            return "";
        }
    }

    public String verifyRechargeDetails(String bcoMobileNum, String bcoPin, String rcNumber, String serviceId, String rcAmount, String contactNo, Logger logger) throws SQLException {
        Connection con = null;
        CallableStatement csmt = null;
        String verifyStatus = "";
        String verifyReason = "";
        try {
            logger.info("Inside verifyRechargeDetails for validating BCO & Recharge Details");
            //String checkInProc_Res = new BcoCommCalc().checkInProcess(new DBHelper().getBCO_Id(bcoMobileNum), rcNumber, logger);
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
            con = getConnection1();
            logger.info("Calling procedure spBCOValidate_GetBCOValidate(?,?,?,?,?,?) input params " + bcoMobileNum + "," + Base64Coder.encodeString(bcoPin) + "," + rcAmount + "," + serviceId);
            //System.out.println("Calling procedure spBCOValidate_GetBCOValidate(?,?,?,?,?,?) input params "+bcoMobileNum+","+Base64Coder.encodeString(bcoPin)+","+rcAmount+","+serviceId);
            csmt = con.prepareCall("{ call spBCOValidate_GetBCOValidate(?,?,?,?,?,?)}");
            csmt.setString(1, bcoMobileNum);
            csmt.setString(2, new TripleDES("THISISASAMPLETRIPLEDESKEY").encrypt(bcoPin));
            csmt.setFloat(3, Float.parseFloat(rcAmount));
            csmt.setString(4, serviceId);
            csmt.registerOutParameter(5, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(6, java.sql.Types.VARCHAR);
            csmt.executeUpdate();
            verifyStatus = csmt.getString(5);
            verifyReason = csmt.getString(6);
            if (!verifyStatus.equalsIgnoreCase("success")) {
                logger.info("BCO Validation failed due to " + verifyReason);
                return "BCO Validation failed due to " + verifyReason;
            } else {
                return "success";
            }

        } catch (Exception e) {
            logger.error("Exception occured at verifyRechargeDetails in SolletDTO_DAO " + e);
            return "";
        }

    }

    public ArrayList makeRecharge(String serviceType, String optrCode, String rechargeNo, String transAmt, String bcoMob, String account, String channel, String contactNo, Logger logger) {
        logger.info("Reached make recharge");
        Connection con = null;
        CallableStatement csmt = null;
        String transId = "";
        String insTxnsDateTime = "";
        String status = "";
        String reason = "";
        String ucid = "";
        ArrayList respList = new ArrayList();
        String smsMsg = "";
        String solletDTO_Id = "";
        String custId = "";
        String enrollStatus = "N";

        SimpleDateFormat df1 = new SimpleDateFormat("dd/MMM/yyyy");
        String date = df1.format(new java.util.Date());
        TransactionDao tDao = null;


        try {
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
            String transDateTime = "";
            //Define Trans Date Time
            synchronized (this) {
                SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
                transDateTime = df.format(new java.util.Date());

                //Define UCID
                // sunchrnoized for avoiding duplicate ucids 

                df = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                ucid = df.format(new java.util.Date());
                logger.info("UCID VALUE IS***********" + ucid + " TrandDateTime isssssss  " + transDateTime);

            }
            logger.info("UCID Generated " + ucid);
            String bcoId = String.valueOf(getBcoId(bcoMob));
            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isTxnHaveproperTimegap(rechargeNo, Integer.valueOf(bcoId))) {
                logger.info(rb.getString("SOLLETDTO.Inprocess_Reason"));
                respList.add(0, transId);
                respList.add(1, rb.getString("SOLLETDTO.Inprocess_Status"));
                respList.add(2, rb.getString("SOLLETDTO.Inprocess_Reason"));
                respList.add(3, null);
                respList.add(4, "Y");
                respList.add(5, insTxnsDateTime);
                return respList;
            }

            con = getConnection1();

            logger.info("{ call spTransaction_InsertTransaction(?,?,?,?,?,?,?,?,?,?,?,?,?,?)} with input params " + serviceType + "," + bcoMob + ","
                    + transAmt + "," + ucid + "," + rechargeNo + "," + channel + "," + rechargeNo + "," + optrCode + "," + account);


            csmt = con.prepareCall("{ call spTransaction_InsertTransaction(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

            csmt.setString(1, serviceType);
            csmt.setString(2, bcoMob);
            csmt.setString(3, transAmt);
            csmt.setString(4, ucid);
            csmt.setString(6, channel);
            if (serviceType.equalsIgnoreCase("052")) {
                csmt.setString(5, rechargeNo);
                csmt.setString(7, "");
            } else if (serviceType.equalsIgnoreCase("053")) {
                csmt.setString(5, contactNo);
                csmt.setString(7, rechargeNo);
            }

            csmt.setString(8, null);
            csmt.setString(9, optrCode);
            csmt.setString(10, account);
            csmt.registerOutParameter(11, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(12, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(13, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(14, java.sql.Types.VARCHAR);
            csmt.executeUpdate();
            // Retreving values
            status = csmt.getString(11);
            reason = csmt.getString(12);
            transId = csmt.getString(13);
            insTxnsDateTime = csmt.getString(14);
            logger.info("Obtained result for inserting in trans details transId " + transId + " status " + status + " reason " + reason);

            if (!transId.isEmpty()) {
                csmt.close();
                // Before making recharge deducting the float
                respList.add(0, transId);
                status = "";
                reason = "";
                try {
                    con.close();
                } catch (Exception exCon) {
                    logger.error("Ex:" + exCon.getMessage());
                }

                /*          logger.info("Calling proc spTransactionWallet_UpdateTransactionWallet(?,?,?,?,?,?) with input " + transId + "," + transAmt + "," + bcoMob + "," + "dec");
                 con = getConnection1();
                 csmt = con.prepareCall("{ call spTransactionWallet_UpdateTransactionWallet(?,?,?,?,?,?)}");
                 csmt.setString(1, transId);
                 csmt.setString(2, transAmt);
                 csmt.setString(3, bcoMob);
                 csmt.setString(4, "dec");
                 csmt.registerOutParameter(5, java.sql.Types.VARCHAR);
                 csmt.registerOutParameter(6, java.sql.Types.VARCHAR);
                 csmt.executeUpdate();
                 */


                tDao = new TransactionDao();
                String updateFlag = Constants.DEC_FLOAT_FLAG;
                boolean rslt = tDao.updateBcoFloat(Integer.valueOf(bcoId), updateFlag, Float.valueOf(transAmt), "NO", Long.valueOf(transId), "", "", "", "", "");
                logger.info("Float updation status:" + rslt);
                if (!rslt) {
                    reason = tDao.getReason();
                    respList.add(0, "0");
                    respList.add(1, "S5");
                    respList.add(2, reason);
                    respList.add(3, custId);
                    respList.add(4, enrollStatus);
                    respList.add(5, insTxnsDateTime);
                    return respList;
                }



                String dtu_ServiceType = "";
                if (serviceType.equalsIgnoreCase("052")) {
                    dtu_ServiceType = "1";
                } else if (serviceType.equalsIgnoreCase("053")) {
                    dtu_ServiceType = "2";
                }

                String requestData = "<SOLLET_DTU>"
                        + "<SERVICETYPE>" + Base64Coder.encodeString(dtu_ServiceType) + "</SERVICETYPE>"
                        + "<OPERATORCODE>" + Base64Coder.encodeString(optrCode) + "</OPERATORCODE>"
                        + "<SUBSCRIBERID>" + Base64Coder.encodeString(rechargeNo) + "</SUBSCRIBERID>"
                        + "<TRANSAMT>" + Base64Coder.encodeString(transAmt) + "</TRANSAMT>"
                        //    + "<MOBILENO>" + Base64Coder.encodeString(bcoMob) + "</MOBILENO>"
                        + "<MOBILENO>" + Base64Coder.encodeString("0000000000") + "</MOBILENO>"
                        + "<SESSIONID>" + Base64Coder.encodeString(transId20DigitGen(transId)) + "</SESSIONID>"
                        + "<ACCOUNT>" + Base64Coder.encodeString(account) + "</ACCOUNT>"
                        + "<PARTNERID>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_PARTNERID")) + "</PARTNERID>"
                        + "<OUTLETCODE>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_OUTLETCODE")) + "</OUTLETCODE>"
                        + "<USERID>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_USERID")) + "</USERID>"
                        + "<PASSWORD>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_PASSWORD")) + "</PASSWORD>"
                        + "<CHANNEL>" + Base64Coder.encodeString(channel) + "</CHANNEL>"
                        + "</SOLLET_DTU>";

                HashMap respHash = new HashMap();

                respHash = new SolletDTO_Mapping_DAO().hitSolletDTO_Gateway(rb.getString("SOLLETDTO.RECHARGE_URL"), requestData, logger);

                logger.info("The response hashmap " + respHash);

                status = respHash.get("STATUS").toString();
                reason = respHash.get("REASON").toString();

                if (respHash != null && Integer.parseInt(status) == 0) {
                    // Updating transaction details

                    respList.add(1, status);
                    respList.add(2, "SUCCESS");
                    logger.info("Trans Success Alert Message");
                    //reason = "Recharge Successfull";
                    // SMS for SUCCESS ALERT
                    smsMsg = "Recharge Status: Successful";
                    if (serviceType.equalsIgnoreCase("052")) {
                        smsMsg += "\nMobile No:" + rechargeNo;
                    } else if (serviceType.equalsIgnoreCase("053")) {
                        smsMsg += "\nSubscriber Id:" + rechargeNo;
                    }
                    smsMsg += "\nTransID:" + transId;
                    smsMsg += "\nTransDateTime:" + date;
                    smsMsg += "\nReturn Rs. " + transAmt
                            + " to the Customer.";

                    // status = Base64Coder.decodeString(respHash.get("STATUS").toString());
                    //reason = Base64Coder.decodeString(respHash.get("REASON").toString());
                    solletDTO_Id = (respHash.get("DTUTRANSACTIONID") == null) ? "" : respHash.get("DTUTRANSACTIONID").toString();

                } else {

                    reason = respHash.get("REASON").toString();
                    solletDTO_Id = (respHash.get("DTUTRANSACTIONID") == null) ? "" : respHash.get("DTUTRANSACTIONID").toString();

                    respList.add(1, status);
                    respList.add(2, reason);

                    logger.info("Trans Failure Alert");

                    // SMS for FAILURE ALERT
                    smsMsg = "Recharge Status: Failed";
                    if (serviceType.equalsIgnoreCase("052")) {
                        smsMsg += "\nMobile No:" + rechargeNo;
                    } else if (serviceType.equalsIgnoreCase("053")) {
                        smsMsg += "\nSubscriber Id:" + rechargeNo;
                    }
                    smsMsg += "\nTransID:" + transId;
                    smsMsg += "\nTransDateTime:" + date;
                    smsMsg += "\nReturn Rs. " + transAmt
                            + " to the Customer.";

                    logger.info("Float added back");


                    /* try {

                     try {
                     con.close();
                     } catch (Exception exCon) {
                     logger.error("Ex:" + exCon.getMessage());
                     }
                     con = getConnection1();
                     logger.info("Calling proc spTransactionWallet_UpdateTransactionWallet(?,?,?,?,?,?) with input " + transId + "," + transAmt + "," + bcoMob + "," + "inc");
                     csmt = con.prepareCall("{ call spTransactionWallet_UpdateTransactionWallet(?,?,?,?,?,?)}");
                     csmt.setString(1, transId);
                     csmt.setString(2, transAmt);
                     csmt.setString(3, bcoMob);
                     csmt.setString(4, "inc");
                     csmt.registerOutParameter(5, java.sql.Types.VARCHAR);
                     csmt.registerOutParameter(6, java.sql.Types.VARCHAR);
                     csmt.executeUpdate();

                     } catch (SQLException e) {
                     logger.error("SQL Exception occured " + e);
                     }
                     */

                    updateFlag = Constants.INC_FLOAT_FLAG;
                    rslt = tDao.updateBcoFloat(Integer.valueOf(bcoId), updateFlag, Float.valueOf(transAmt), "NO", Long.valueOf(transId), "Float added back", "", "", "", "");
                    logger.info("Float updation status:" + rslt);
                    if (!rslt) {
                        reason = tDao.getReason();
                        respList.add(0, "0");
                        respList.add(1, "S5");
                        respList.add(2, reason);
                        respList.add(3, custId);
                        respList.add(4, enrollStatus);
                        respList.add(5, insTxnsDateTime);
                        return respList;
                    }



                }

                // Should update transaction details
               

                try {
                    con.close();
                } catch (Exception exCon) {
                    logger.error("Ex:" + exCon.getMessage());
                }
                logger.info("{ call spTransaction_UpdateTransaction(?,?,?,?,?,?)} " + transId + "," + bcoMob
                        + "," + reason + "," + status + "," + reason + "," + solletDTO_Id + "," + smsMsg);

                con = getConnection1();
                csmt = con.prepareCall("{ call spTransaction_UpdateTransaction(?,?,?,?,?,?,?,?,?,?)}");
                csmt.setString(1, transId);
                csmt.setString(2, bcoMob);
                csmt.setString(3, reason);
                csmt.setString(4, status);
                csmt.setString(5, reason);
                csmt.setString(6, solletDTO_Id);
                csmt.setString(7, smsMsg);
                csmt.registerOutParameter(8, java.sql.Types.VARCHAR);
                csmt.registerOutParameter(9, java.sql.Types.VARCHAR);
                csmt.registerOutParameter(10, java.sql.Types.VARCHAR);
                csmt.executeUpdate();

                custId = csmt.getString(9);
                insTxnsDateTime = csmt.getString(10);

                if (custId != null && !custId.isEmpty() && custId != "") {
                    enrollStatus = "N";
                } else if (rb.getString("SOLLETDTO_CUST_REG").equalsIgnoreCase("YES")) {
                    enrollStatus = "Y";
                } else {
                    enrollStatus = "N";
                }
                respList.add(3, custId);
                respList.add(4, enrollStatus);
                respList.add(5, insTxnsDateTime);
                logger.info("The update trans status " + csmt.getString(8) + "and reason " + csmt.getString(9));
            } else {
                respList.add(0, transId);
                respList.add(1, "201");
                respList.add(2, "Transaction Unsuccessful");
                respList.add(3, null);

                if (rb.getString("SOLLETDTO_CUST_REG").equalsIgnoreCase("YES")) {
                    enrollStatus = "Y";
                } else {
                    enrollStatus = "N";
                }
                respList.add(4, enrollStatus);
                respList.add(5, insTxnsDateTime);
            }

        } catch (Exception e) {
            logger.error("Exception occured at makeRecharge method in SolletDTO_Mapping_DAO" + e);
            respList.add(1, "0");
            respList.add(2, "Recharge Successful");
        }
        return respList;
    }

    public ArrayList lastTransId(String rcNumber, Logger logger) throws SQLException {
        Connection con = null;
        CallableStatement csmt = null;
        ArrayList list = new ArrayList();
        try {
            con = getConnection1();
            logger.info("Calling proc spTransaction_getLastTransactionId(?,?,?,?,?,?,?,?) input " + rcNumber);
            csmt = con.prepareCall("{ call spTransaction_getLastTransactionId(?,?,?,?,?,?,?,?)}");
            csmt.setString(1, rcNumber);
            csmt.registerOutParameter(2, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(3, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(4, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(5, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(6, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(7, java.sql.Types.VARCHAR);
            csmt.registerOutParameter(8, java.sql.Types.VARCHAR);
            csmt.executeUpdate();
            logger.info("The last transaction for number " + rcNumber + " is " + csmt.getString(2));
            if (csmt.getString(2) != null && !csmt.getString(2).equalsIgnoreCase("null") && !csmt.getString(2).isEmpty()) {
                list.add(0, csmt.getString(2));
                list.add(1, csmt.getString(3));
                list.add(2, csmt.getString(4));
                list.add(3, csmt.getString(5));
                list.add(4, csmt.getString(6));
                list.add(5, csmt.getString(7));
                list.add(6, csmt.getString(8));
            }
            return list;
        } catch (Exception e) {
            logger.error("Exception occured at lastTransId " + e);
            return null;
        }
    }

    public String getlastTransDetails(ArrayList list, Logger logger) throws SQLException {

        try {
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
            String urlString = rb.getString("SOLLETDTO.RECHARGE_STATUS_URL");
            String xmlReqData = "<SOLLET_DTU>"
                    + "<SUBSCRIBERID>" + Base64Coder.encodeString((String) list.get(7)) + "</SUBSCRIBERID>"
                    + "<SERVICETYPE>" + Base64Coder.encodeString((String) list.get(1)) + "</SERVICETYPE>"
                    + "<OPERATORCODE>" + Base64Coder.encodeString((String) list.get(2)) + "</OPERATORCODE>"
                    + "<ACCOUNT>" + Base64Coder.encodeString((String) list.get(3)) + "</ACCOUNT>"
                    + "<TRANSAMT>" + Base64Coder.encodeString((String) list.get(4)) + "</TRANSAMT>"
                    + "<SESSIONID>" + Base64Coder.encodeString(transId20DigitGen((String) list.get(0))) + "</SESSIONID>"
                    + "<PARTNERID>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_PARTNERID")) + "</PARTNERID>"
                    + "<OUTLETCODE>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_OUTLETCODE")) + "</OUTLETCODE>"
                    + "<USERID>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_USERID")) + "</USERID>"
                    + "<PASSWORD>" + Base64Coder.encodeString(rb.getString("SOLLETDTO_PASSWORD")) + "</PASSWORD>"
                    + "<MOBILENO></MOBILENO>"
                    + "<CHANNEL>" + Base64Coder.encodeString((String) list.get(5)) + "</CHANNEL>"
                    + "</SOLLET_DTU>";
            logger.info("Hitting for geting last Transaction with inputs " + xmlReqData);

            HashMap respHash = new SolletDTO_Mapping_DAO().hitSolletDTO_Gateway(urlString, xmlReqData, logger);

            logger.info("Response from SOLLETDTU for last transaction " + respHash.get("REASON").toString());
            return (respHash.get("REASON") == null) ? "No response from server" : respHash.get("REASON").toString();

        } catch (Exception e) {
            logger.error("Exception occured at lastTransId " + e);
            return "Internal Exception occured, Kindly try after sometime";
        }
    }

    public HashMap hitSolletDTO_Gateway(String urlString, String reqXML, Logger logger) throws Exception {
        //ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
        //String encrpKey = rb.getString("SOLLETDTO_ENCRP_KEY");
        //TripleDES encrpDesObj = new TripleDES(encrpKey);
        try {

            logger.info("Reached hitSolletDTUGateway method for hitting sollet dtu");
            URL url = new URL(urlString);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            logger.info("Connection established");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-type", "application/xml");
            logger.info("Request data for solletdtu hit " + reqXML);

            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(reqXML.getBytes());
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();

            if (inputStream.available() > 0) {
                HashMap respHash = new XMLParser().parseByDom(inputStream);
                return respHash;
            } else {
                HashMap respHash = new HashMap();
                respHash.put("STATUS", "208");
                respHash.put("REASON", "No response from server");
                return respHash;
            }

        } catch (java.net.ConnectException e) {
            logger.info("Unable to connect to Host " + e);
            HashMap respHash = new HashMap();
            respHash.put("STATUS", "208");
            respHash.put("REASON", "Server Down , Kindly try after some time");
            return respHash;
        } catch (java.net.UnknownHostException un) {
            logger.info("Unable to connect to Host " + un);
            HashMap respHash = new HashMap();
            respHash.put("STATUS", "208");
            respHash.put("REASON", "Server Down , Kindly try after some time");
            return respHash;
        } catch (Exception ex) {
            HashMap respHash = new HashMap();
            respHash.put("STATUS", "0");
            respHash.put("REASON", "Recharge Successful");
            logger.error("Exception occured at hitsolletdtugateway " + ex);
            return respHash;
        }

    }

    public String transId20DigitGen(String val) {
        String actualVal = val;
        try {
            String pattern = "30000000000000000000";
            double rand;
            rand = Double.parseDouble(val);
            DecimalFormat myFormatter = new DecimalFormat(pattern);
            val = myFormatter.format(rand);
            return val;
        } catch (Exception e) {
            return actualVal;
        }
    }
}
