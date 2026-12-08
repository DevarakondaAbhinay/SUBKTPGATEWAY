/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.PaypointDao;
import com.subk.form.PaypointForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.HttpRequestHandler2;
import com.subk.util.ParseInputStream;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class PaypointProcessor {

    Logger logger = Logger.getLogger(PaypointProcessor.class);

    public String processRecharge(PaypointForm pForm) {
        String bcoMobile = pForm.getBcoMobile();
        String transAmt = pForm.getAmount();
        String cusMobile = pForm.getCustomerId();
        String operatorCode = pForm.getOperatorCode();
        String serviceType = pForm.getServiceType();

        try {
            PaypointDao pDao = new PaypointDao();
            int bcoId = pDao.getBcoId(bcoMobile);
            logger.info("Bcoid:" + bcoId);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            String ip = rb.getString("Paypoint_Axis2_IP");
            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint Axis2 ip not configured");
                return pForm.formResponse();
            }

            String mobileurl = "/MobileTopup";
            String dthurl = "/DTHTopup";
            String url = "";
            if (Constants.PAYPOINT_MOBILE_TOPUP.equalsIgnoreCase(serviceType)) {
                url = ip.trim() + mobileurl;
            } else if (Constants.PAYPOINT_DTH_TOPUP.equalsIgnoreCase(serviceType)) {
                url = ip.trim() + dthurl;
            } else {
                pForm.setStatus("S5");
                pForm.setReason("Invalid service type");
                return pForm.formResponse();
            }

            Long transId = pDao.saveTransactionDetails(bcoId, Integer.valueOf(transAmt), serviceType, cusMobile, operatorCode, "Inprocess", null);
            logger.info("transid:" + transId);
            if (transId == null || transId == 0) {
                pForm.setStatus("S5");
                pForm.setReason(pDao.getReason());
                return pForm.formResponse();
            }


            boolean flag = pDao.savePaypointRequestAudit(transId, cusMobile, transAmt, operatorCode);
            logger.info("Paypoint request details save status:" + flag);

            String xmlRequest = "";
            xmlRequest += "<paypoint>";
            xmlRequest += "<tranid>" + transId + "</tranid>";
            xmlRequest += "<customerid>" + cusMobile + "</customerid>";
            xmlRequest += "<operatorcode>" + operatorCode + "</operatorcode>";
            xmlRequest += "<amount>" + transAmt + "</amount>";
            xmlRequest += "</paypoint>";

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
            HashMap<String, String> respMap = new ParseInputStream().parseByDom(is);


            logger.info("Response:" + respMap);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            String reason = respMap.get("Msg");
            logger.info("reason:" + reason);

//            String paypointTransId = (String) respMap.get("TransactionId");

             String paypointTransId = (String) respMap.get("TransactionRefId");

            flag = pDao.updatePaypointResponseAudit(transId, paypointTransId, status, reason);
            logger.info("Response audit update status:" + flag);

            if (status != null && (status.equalsIgnoreCase("1") || status.equalsIgnoreCase("2"))) {
                pForm.setStatus("00");
                flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Integer.valueOf(transAmt), transId, paypointTransId);
                logger.info("Float update flag:" + flag);
                flag = pDao.updateTransactionStatus(transId, "Success", paypointTransId);
                if (!flag) {
                    flag = pDao.updateTransactionStatus(transId, "Success", paypointTransId);
                }
                logger.info("Transaction status update flag:" + flag);
//                pForm.setStatus(status);
                pForm.setReason(reason);
                pForm.setTransId(transId + "");

                try {
                    logger.info("Checking TransStatus from SP:"+ DateTimeUtil.getDateTimeMillisec());
                     flag=false;
                    for (int i = 0; i < 5; i++) {
                        Thread.sleep(1000);
                        logger.info(i+":"+DateTimeUtil.getDateTimeMillisec());
                        PaypointForm pf = pDao.getRequestDetails(transId + "");
                        String tpStatus = pf.getStatus();
                        if (tpStatus.equalsIgnoreCase("1")) {
                            continue;
                        } else if (tpStatus.equalsIgnoreCase("3")) {
                            flag=true;
                            pForm.setStatus("S5");
                            pForm.setReason(pf.getReason());
                            break;
                        }else if (tpStatus.equalsIgnoreCase("2")) {
                            flag=true;
                            pForm.setStatus("00");
                            pForm.setReason("Success");
                            break;
                        }
                    }
                    logger.info("Transaction status update from SP:"+flag);
                } catch (Exception e) {
                    logger.error("Ex while checking latest status:" + e.getMessage());
                }


                return pForm.formResponse();
            } else {
                flag = pDao.updateTransactionStatus(transId, "Fail", reason);
                logger.info("Float update flag:" + flag);
                pForm.setStatus(status);
                pForm.setReason(reason);
                pForm.setTransId(transId + "");
                return pForm.formResponse();
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            return pForm.formResponse();
        }
    }

    public String processTrasStatus(PaypointForm pForm) {

        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String ip = rb.getString("Paypoint_Axis2_IP");
            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint Axis2 ip not configured");
                return pForm.formResponse();
            }
            String url = "/TransStatus";
            url = ip.trim() + url;
            String xmlRequest = "";
            xmlRequest += "<paypoint>";
            xmlRequest += "<tranid>" + pForm.getTransId() + "</tranid>";
            xmlRequest += "</paypoint>";

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
            HashMap<String, String> respMap = new ParseInputStream().parseByDom(is);

            logger.info("Response:" + respMap);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            String reason = respMap.get("Msg");
            logger.info("reason:" + reason);
            if (reason == null) {
                reason = status;
            }

            pForm.setStatus(status);
            pForm.setReason(reason);
            return pForm.formResponse();

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            return pForm.formResponse();

        }
    }
}
