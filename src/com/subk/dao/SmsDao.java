/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Ramakrishna
 */
public class SmsDao extends DatabaseDao {

    public synchronized String[] getReceivedSMS() {
        String[] arrayOfString1 = new String[100];
        int i = 0;
        try {
            String query = "select ID, SendersNum, Message from ReceiveSMSTable where Status=2 and not left(Message, 4) = 'Rtne'";
            logger.info(query);
            ResultSet localResultSet = executeQuery(query);
            while (localResultSet.next()) {
                arrayOfString1[(i++)] = (localResultSet.getInt(1) + "#" + localResultSet.getString(2) + "#" + localResultSet.getString(3));
            }
            String[] arrayOfString2 = new String[i];
            for (int j = 0; j < i; j++) {
                arrayOfString2[j] = arrayOfString1[j];
            }
            logger.info("Msg received successfully..");
            return arrayOfString2;
        } catch (Exception localException) {
            logger.error("Msg Recived Error=" + localException);
        }
        return null;
    }

    public synchronized boolean saveSMS(String sendersNo, String receipientNo, int receipientPort, int messageType, String message, int smppID, int status, int sendThrouModem) {
        try {

            SimpleDateFormat localSimpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss");
            String dateTime = localSimpleDateFormat.format(new Date());
            String str2 = "insert into SendSMSTable (SendersNum, ReceipientNum, ReceipientPort, MessageType, Message, SMPPID, Status, TS, SendThrouModem) values ('" + sendersNo + "','" + receipientNo + "'," + receipientPort + ", " + messageType + ",'" + message + "', " + smppID + "," + status + ",'" + dateTime + "'," + sendThrouModem + ")";
            logger.info(str2);
            int rslt = executeUpdate(str2);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception localException2) {
            logger.error("Msg Stored Error=" + localException2);
        }
        return false;
    }

    public boolean updateStatus(int paramInt) {
        String str = "update ReceiveSMSTable set Status=3 where ID=" + paramInt;
        logger.info(str);
        try {
            int rslt = executeUpdate(str);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception localException) {
            logger.error("Status Update Error=" + localException);
        }
        return false;
    }
}
