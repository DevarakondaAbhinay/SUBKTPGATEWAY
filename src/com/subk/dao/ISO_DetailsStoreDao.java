/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public class ISO_DetailsStoreDao extends DatabaseDao {

    String transNumber;
    String SRCMobile;
    String DSTMobile;
    String STAN;
    String processingCode;
    String field60Reserved;
    String transAMT;
    String transTYPE;
    String RRN;
    String messageType;
    String field90Reserved;
    String networkMessageID;
    String AIIC;
    String CATI_Ser1;
    String CATI_Ser2;
    String CANL_ID;
    String CANL_Mobile;
    String CCYCode;
    String PAN;
    String BRANCH_ID;
    String Bank_Associated;
    String CANL_CustID;
    String UCID;
    String responseCode;
    String balance;
    String field54Reserved;
    String emailStatus;
    String miniStatement;
    String previousFloat;
    String currentFloat;
    String bcoID;
    String dateTime;
    String floatFlag;
    String floatUpdateFlag;

//    String status;
//    String reason;
//    String floatReason;
    public ISO_DetailsStoreDao(HashMap detailsHM) {



        transNumber = String.valueOf(detailsHM.get("TransNumber"));
        SRCMobile = String.valueOf(detailsHM.get("SRCMobile"));
        DSTMobile = String.valueOf(detailsHM.get("DSTMobile"));
        STAN = String.valueOf(detailsHM.get("STAN"));
        processingCode = String.valueOf(detailsHM.get("ProcessingCode"));
        field60Reserved = String.valueOf(detailsHM.get("Field60Reserved"));
        transAMT = String.valueOf(detailsHM.get("TransAMT"));
        transTYPE = String.valueOf(detailsHM.get("TransTYPE"));
        RRN = String.valueOf(detailsHM.get("RRN"));
        messageType = String.valueOf(detailsHM.get("MessageType"));
        field90Reserved = String.valueOf(detailsHM.get("Field90Reserved"));
        networkMessageID = String.valueOf(detailsHM.get("NetworkMessageID"));
        AIIC = String.valueOf(detailsHM.get("AIIC"));
        CATI_Ser1 = String.valueOf(detailsHM.get("CATI_Ser1"));
        CATI_Ser2 = String.valueOf(detailsHM.get("CATI_Ser2"));
        CANL_ID = String.valueOf(detailsHM.get("CANL_ID"));
        CANL_Mobile = String.valueOf(detailsHM.get("CANL_Mobile"));
        CCYCode = String.valueOf(detailsHM.get("CCYCode"));
        PAN = String.valueOf(detailsHM.get("PAN"));
        BRANCH_ID = String.valueOf(detailsHM.get("BRANCH_ID"));
        Bank_Associated = String.valueOf(detailsHM.get("Bank_Associated"));
        CANL_CustID = String.valueOf(detailsHM.get("CANL_CustID"));
        UCID = String.valueOf(detailsHM.get("UCID"));
        responseCode = String.valueOf(detailsHM.get("ResponseCode"));
        balance = String.valueOf(detailsHM.get("BALANCE"));
        field54Reserved = String.valueOf(detailsHM.get("Field54Reserved"));
        emailStatus = String.valueOf(detailsHM.get("Email_Status"));
        miniStatement = String.valueOf(detailsHM.get("MiniStatement"));
        previousFloat = String.valueOf(detailsHM.get("previousFloat"));
        currentFloat = String.valueOf(detailsHM.get("currentFloat"));
        bcoID = String.valueOf(detailsHM.get("BCOID"));
        dateTime = String.valueOf(detailsHM.get("DateTime"));
        floatFlag = String.valueOf(detailsHM.get("FloatFlag"));
        floatUpdateFlag = String.valueOf(detailsHM.get("FloatUpdateFlag"));

    }

    public boolean insertIsoRequest() {

        Connection con = null;
        CallableStatement cstmt = null;
        try {


            if (transNumber == null) {
                transNumber = "0";
            }
            if (transAMT == null) {
                transAMT = "0";
            }
            if (CANL_ID == null) {
                CANL_ID = "0";
            }
            if (CCYCode == null) {
                CCYCode = "0";
            }
            if (UCID == null) {
                UCID = "0";
            }

//            cstmt = getCallableStatement("{call ISORequest(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

            try {
                con = getConnection1();
                con.close();
            } catch (Exception e) {
                logger.error("Exception while close conn:" + e.getMessage());
            }

            con = getConnection1();
            cstmt = con.prepareCall("{call ISORequest(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

            logger.info("Collable obj:" + cstmt);

            cstmt.setLong(1, Long.parseLong(transNumber));
            cstmt.setString(2, SRCMobile);
            cstmt.setString(3, DSTMobile);
            cstmt.setString(4, STAN);
            cstmt.setString(5, processingCode);
            cstmt.setString(6, field60Reserved);
            cstmt.setFloat(7, Float.valueOf(transAMT));
            cstmt.setString(8, transTYPE);
            cstmt.setString(9, RRN);
            cstmt.setString(10, messageType);
            cstmt.setString(11, field90Reserved);
            cstmt.setString(12, networkMessageID);
            cstmt.setString(13, AIIC);
            cstmt.setString(14, CATI_Ser1);
            cstmt.setString(15, CATI_Ser2);
            cstmt.setInt(16, Integer.valueOf(CANL_ID));
            cstmt.setString(17, CANL_Mobile);
            cstmt.setInt(18, Integer.valueOf(CCYCode));
            cstmt.setString(19, PAN);
            cstmt.setString(20, BRANCH_ID);
            cstmt.setString(21, Bank_Associated);
            cstmt.setString(22, CANL_CustID);
            cstmt.setString(23, UCID);


            int result = cstmt.executeUpdate();
            logger.info("No of records effected  in iso_request procedure:" + result);

            if (result == 0) {
                return false;
            } else {
                return true;
            }


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }

    }

    public boolean insertIsoResponse() {

        Connection con = null;
        CallableStatement cstmt = null;
        try {
            try {
                con = getConnection1();
                con.close();
            } catch (Exception e) {
                logger.error("Exception while close conn:" + e.getMessage());
            }
            con = getConnection1();
            cstmt = con.prepareCall("{call ISOResponse(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

            logger.info("Collable obj:" + cstmt);

            cstmt.setLong(1, Long.parseLong(transNumber));
            cstmt.setString(2, SRCMobile);
            cstmt.setString(3, DSTMobile);
            cstmt.setString(4, STAN);
            cstmt.setString(5, processingCode);
            cstmt.setString(6, field60Reserved);
            cstmt.setString(7, responseCode);
            cstmt.setFloat(8, Float.valueOf(transAMT));
            cstmt.setString(9, balance);
            cstmt.setString(10, messageType);
            cstmt.setString(11, AIIC);
            cstmt.setString(12, field90Reserved); //Field 90
            cstmt.setString(13, field54Reserved);
            cstmt.setString(14, Bank_Associated);
            cstmt.setInt(15, Integer.valueOf("0"));
            cstmt.setString(16, miniStatement);
            cstmt.setFloat(17, Float.valueOf(previousFloat));
            cstmt.setFloat(18, Float.valueOf(currentFloat));
            cstmt.setString(19, bcoID);
            cstmt.setString(20, dateTime);
            cstmt.setInt(21, Integer.valueOf(floatFlag));


            int result = cstmt.executeUpdate();
            logger.info("No of records effected  in iso_response procedure:" + result);
            if (result == 0) {
                return false;
            } else {
                return true;
            }


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }


    }
}
