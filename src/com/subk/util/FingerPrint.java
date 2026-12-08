/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import java.util.HashMap;
import java.util.Hashtable;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class FingerPrint {

    org.apache.log4j.Logger logger;

    public FingerPrint(Logger logger) {
        this.logger = logger;
    }

    public HashMap authenticateFP(String URL, String customerId, String fp) {
        boolean Fp_authentication = false;

        logger.info("authenticateFP parameter");
        URL = URL + "fpAuthentication";
        logger.info("url:" + URL);
        logger.info("Custome ID:" + customerId);
       // logger.info("FingerPrint:" + fp);
        HashMap responseHT = null;

        fp = Base64Coder.decodeString(fp);
       // logger.info("FingerPrint2:" + fp);


        String xmlRequest = "<BIOMETRIC_REQ>"
                //  + "<TRANSTYPE>Mw==</TRANSTYPE>"
                + "<CUSTOMER_ID>" + Base64Coder.encodeString(customerId) + "</CUSTOMER_ID>"
                //  + "<BIOMETRICDATA>" + Base64Coder.encodeString(fp) + "</BIOMETRICDATA>"
                + "<FP_TEMPLATE>" + fp + "</FP_TEMPLATE>"
                // + "<INDEX></INDEX>"
                //   + "<USERNAME>VW5pcGhvcmVTdWJL</USERNAME>"
                //   + "<PASSWORD>VW5pcGhvcmUxMjM=</PASSWORD>"
                + "</BIOMETRIC_REQ>";
       // System.out.println("xml:" + xmlRequest);
        try {
            HttpRequestHandler hr = new HttpRequestHandler();
            responseHT = hr.HttpRequestHandle(URL, xmlRequest);

            //  Hashtable responseHT = new HttpRequest().httpRequestHandler(URL, xmlRequest);
            String statusResponse = (String) responseHT.get("STATUS");
            String reasonResponse = (String) responseHT.get("REASON");
            if (statusResponse == null || statusResponse.equals("") || statusResponse.equalsIgnoreCase("null")) {
                logger.info("Improper Response From Server");
                Fp_authentication = false;
                responseHT.put("STATUS", "S1");
                responseHT.put("REASON", "Improper Response From Biometric server");
            }
            if (statusResponse.equals("00")) {
                Fp_authentication = true;
            } else {
                logger.info("Biometric Verification Failed.Reason:" + reasonResponse);
                Fp_authentication = false;
            }
        } catch (Exception ex) {
            logger.error("Parsing Error:" + ex.getMessage());
            Fp_authentication = false;
        }
        return responseHT;
    }

    
     public HashMap authenticateFP2(String URL, String customerId, String fp) {
        boolean Fp_authentication = false;

        logger.info("authenticateFP parameter");
        URL = URL + "fpAuthentication";
        logger.info("url:" + URL);
        logger.info("Custome ID:" + customerId);
//        logger.info("FingerPrint:" + fp);
        HashMap responseHT = null;

//        fp = Base64Coder.decodeString(fp);
       // logger.info("FingerPrint2:" + fp);


        String xmlRequest = "<BIOMETRIC_REQ>"
                //  + "<TRANSTYPE>Mw==</TRANSTYPE>"
                + "<CUSTOMER_ID>" + Base64Coder.encodeString(customerId) + "</CUSTOMER_ID>"
                //  + "<BIOMETRICDATA>" + Base64Coder.encodeString(fp) + "</BIOMETRICDATA>"
                + "<FP_TEMPLATE>" + fp + "</FP_TEMPLATE>"
                // + "<INDEX></INDEX>"
                //   + "<USERNAME>VW5pcGhvcmVTdWJL</USERNAME>"
                //   + "<PASSWORD>VW5pcGhvcmUxMjM=</PASSWORD>"
                + "</BIOMETRIC_REQ>";
        System.out.println("xml:" + xmlRequest);
        try {
            HttpRequestHandler hr = new HttpRequestHandler();
            responseHT = hr.HttpRequestHandle(URL, xmlRequest);

            //  Hashtable responseHT = new HttpRequest().httpRequestHandler(URL, xmlRequest);
            String statusResponse = (String) responseHT.get("STATUS");
            String reasonResponse = (String) responseHT.get("REASON");
            if (statusResponse == null || statusResponse.equals("") || statusResponse.equalsIgnoreCase("null")) {
                logger.info("Improper Response From Server");
                Fp_authentication = false;
                responseHT.put("STATUS", "S1");
                responseHT.put("REASON", "Improper Response From Biometric server");
            }
            if (statusResponse.equals("00")) {
                Fp_authentication = true;
            } else {
                logger.info("Biometric Verification Failed.Reason:" + reasonResponse);
                Fp_authentication = false;
            }
        } catch (Exception ex) {
            logger.error("Parsing Error:" + ex.getMessage());
            Fp_authentication = false;
        }
        return responseHT;
    }
    
    
    //Code for Registration
    public HashMap fpRegisration(String URL, String bcoID, String customerId, String fp, String villageID) {
        boolean Fp_authentication = false;
        HashMap responseHT = null;
        logger.info("---FPRegisration--");
        URL = URL + "customerRegistration";
        logger.info("url:" + URL);
        logger.info("Custome ID:" + customerId);
        System.out.println("FingerPrint1:" + fp);

        try {
            fp = Base64Coder.decodeString(fp);
          System.out.println("FingerPrint2:" + fp);

            fp = Base64Coder.decodeString(fp);

            if (bcoID == null) {
                bcoID = "0";
            }

            if (villageID == null) {
                villageID = "0";
            }


            String xmlRequest = "<BIOMETRIC_REQ>"
                    + "<TRANSTYPE>MQ==</TRANSTYPE>"
                    + "<BCO_ID>" + Base64Coder.encodeString(bcoID) + "</BCO_ID>"
                    + "<CUSTOMER_ID>" + Base64Coder.encodeString(customerId) + "</CUSTOMER_ID>"
                    //  + "<BIOMETRICDATA>" + Base64Coder.encodeString(fp) + "</BIOMETRICDATA>"
                    + "<FP_TEMPLATE>" + fp + "</FP_TEMPLATE>"
                    + "<VILLAGE_ID>" + Base64Coder.encodeString(villageID) + "</VILLAGE_ID>"
                    + "<INDEX></INDEX>"
                    + "<USERNAME>VW5pcGhvcmVTdWJL</USERNAME>"
                    + "<PASSWORD>VW5pcGhvcmUxMjM=</PASSWORD>"
                    + "</BIOMETRIC_REQ>";
//            System.out.println("xml:" + xmlRequest);
            try {
                HttpRequestHandler hr = new HttpRequestHandler();
                responseHT = hr.HttpRequestHandle(URL, xmlRequest);

                //  Hashtable responseHT = new HttpRequest().httpRequestHandler(URL, xmlRequest);
                String statusResponse = (String) responseHT.get("STATUS");
                String reasonResponse = (String) responseHT.get("REASON");
                if (statusResponse == null || statusResponse.equals("") || statusResponse.equalsIgnoreCase("null")) {
                    logger.info("Improper Response From Server");
                    Fp_authentication = false;
                    responseHT.put("STATUS", "S1");
                    responseHT.put("REASON", "Improper Response From Biometric server");


                }
                if (statusResponse.equals("00")) {
                    Fp_authentication = true;
                } else {
                    logger.info("Biometric Registration Failed.Reason:" + reasonResponse);
                    Fp_authentication = false;
                }
            } catch (Exception ex) {
                logger.error("Parsing Error:" + ex.getMessage());
                responseHT.put("STATUS", "S2");
                responseHT.put("REASON", "Exception in customer regisration1");

            }

        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception occured in fpRegistration():" + e.getMessage());
            responseHT.put("STATUS", "S2");
            responseHT.put("REASON", "Exception in customer regisration2");
        }
        return responseHT;
    }

    public HashMap sendFPtoRB(String URL, String customerId, String fp, String trans_type) {
        
        logger.info("--sendFPtoRB--");
        boolean Fp_authentication = false;
        HashMap responseHT = null;
        
        
        logger.info("url:"+URL);
        logger.info("customer id:"+customerId);
        logger.info("transaction type:"+trans_type);
       // logger.info("fp:"+fp);

        
        
        try {
            
             fp = Base64Coder.decodeString(fp);
           // logger.info("FingerPrint2:" + fp);

           // fp = Base64Coder.decodeString(fp);
            
            
            String xmlRequest = "<BIOMETRIC_REQ>"
                    + "<TRANSTYPE>" + Base64Coder.encodeString(trans_type) + "</TRANSTYPE>"
                    + "<CUSTOMERID>" + Base64Coder.encodeString(customerId) + "</CUSTOMERID>"
                    + "<BIOMETRICDATA>" + (fp) + "</BIOMETRICDATA>"
                    + "<INDEX></INDEX>"
                    + "<USERNAME>VW5pcGhvcmVTdWJL</USERNAME>"
                    + "<PASSWORD>VW5pcGhvcmUxMjM=</PASSWORD>"
                    + "</BIOMETRIC_REQ>";

//            System.out.println("xml:" + xmlRequest);
            try {
                HttpRequestHandler hr = new HttpRequestHandler();
                responseHT = hr.HttpRequestHandle(URL, xmlRequest);
            
                //  Hashtable responseHT = new HttpRequest().httpRequestHandler(URL, xmlRequest);
                String statusResponse = (String) responseHT.get("STATUS");
                String reasonResponse = (String) responseHT.get("REASON");
                if (statusResponse == null || statusResponse.equals("") || statusResponse.equalsIgnoreCase("null")) {
                    logger.info("Improper Response From Server");
                    Fp_authentication = false;
                    responseHT.put("STATUS", "S1");
                    responseHT.put("REASON", "Improper Response From Biometric server");

                }
                if (statusResponse.equals("00")) {
                    Fp_authentication = true;
                } else {
                    logger.info("Biometric Registration Failed.Reason:" + reasonResponse);
                    Fp_authentication = false;
                }
            } catch (Exception ex) {
                logger.error("Parsing Error:" + ex.getMessage());
                responseHT.put("STATUS", "S2");
                responseHT.put("REASON", "Exception in customer regisration1");

            }

        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception occured in fpRegistration():" + e.getMessage());
            responseHT.put("STATUS", "S2");
            responseHT.put("REASON", "Exception in customer regisration2");
        }
        return responseHT;
    }
}
