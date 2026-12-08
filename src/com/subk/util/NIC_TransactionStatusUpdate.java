/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class NIC_TransactionStatusUpdate {

    private Logger logger = Logger.getLogger(NIC_TransactionStatusUpdate.class);
    private String reason;
    private String status;

    public boolean pushTransactionStatus(String rrnNIC, String uid, String datetime, String transStatus, String transResponse, String transAmount, String shopNo) {

        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String serverUrl = rb.getString("SubK_NIC_Switch_IP");
            if (serverUrl == null) {
                status = "R6";
                reason = "Subk_NIC_Switch IP is not defined";
                return false;
            }
            //code to set Complete server url
            logger.info("ServerIP:" + serverUrl);
            serverUrl = "http://" + serverUrl + "/SubK_NIC_Switch/CashlessTransUpdate?";


            String dt2 = datetime.substring(0, 4) + "-" + datetime.substring(4, 6) + "-" + datetime.substring(6, 8) + "T" + datetime.substring(8, 10) + ":" + datetime.substring(10, 12) + ":" + datetime.substring(12, 14);
            serverUrl += "temp_trans_id=" + rrnNIC + "&uid=" + uid + "&time_stamp=" + dt2 + "&trans_status=" + transStatus + "&trans_response=" + transResponse + "&trans_amount=" + transAmount + "&shop_no=" + shopNo;
            logger.info("URL:" + serverUrl);
            HttpRequestHandler2 httpRequest = new HttpRequestHandler2();
            String serverResp = httpRequest.sendHttpGet(serverUrl);
            logger.info("NIC response:" + serverResp);

            if (serverResp != null || serverResp.equalsIgnoreCase("null")) {
                String[] resp = serverResp.split("\\|");

                status = resp[0];
                logger.info("Status:" + status);
                reason = resp[1];
                logger.info("Reason:" + reason);
                if (status != null && status.equalsIgnoreCase("00")) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }


        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            status = "R7";
            reason = "NIC switch not available";
            return false;
        }

    }

    public boolean pushRevesalTransactionStatus(String rrnReversal, String uid, String datetime, String transStatus, String transResponseCode, String transAmount, String shopNo, String iin) {
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String serverUrl = rb.getString("SubK_NIC_Switch_IP");
            if (serverUrl == null) {
                status = "R6";
                reason = "Subk_NIC_Switch IP is not defined";
                return false;
            }
            //code to set Complete server url
            logger.info("ServerIP:" + serverUrl);
            serverUrl = "http://" + serverUrl + "/SubK_NIC_Switch/CashLessTransReversal?";

            String dt2 = datetime.substring(0, 4) + "-" + datetime.substring(4, 6) + "-" + datetime.substring(6, 8) + "T" + datetime.substring(8, 10) + ":" + datetime.substring(10, 12) + ":" + datetime.substring(12, 14);

            serverUrl += "temp_trans_id=" + rrnReversal + "&uid=" + uid + "&time_stamp=" + dt2 + "&trans_status=" + transStatus + "&trnas_resp_code=" + transResponseCode + "&amount=" + transAmount + "&shop_no=" + shopNo + "&acquiring_bank_code=" + iin;
            logger.info("URL:" + serverUrl);
            HttpRequestHandler2 httpRequest = new HttpRequestHandler2();
            String serverResp = httpRequest.sendHttpGet(serverUrl);
            logger.info("NIC response:" + serverResp);


            String[] resp = serverResp.split("\\|");

            status = resp[0];
            logger.info("Status:" + status);
            reason = resp[1];
            logger.info("Reason:" + reason);
            if (status != null && status.equalsIgnoreCase("00")) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            status = "R7";
            reason = "NIC switch not available";
            return false;
        }

    }

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }
}
