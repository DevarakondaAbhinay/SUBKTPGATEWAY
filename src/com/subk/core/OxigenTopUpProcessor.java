/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.OxigenDao;
import com.subk.form.OxigenTopupForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.HttpRequestHandler2;
import com.uniphore.forms.OXIDTHProviderForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class OxigenTopUpProcessor {

    private Logger logger = Logger.getLogger(OxigenTopUpProcessor.class);

    public String processMobileTopupRequest(OxigenTopupForm oxigenForm) {
        logger.info("processETopRequest..");
        OxigenDao oxiDao = new OxigenDao();
        try {

            String bcoMobile = oxigenForm.getBcoMobile();
            int bcoId = oxiDao.getBcoId(bcoMobile);
            oxigenForm.setBcoId(bcoId + "");
            String ucid = DateTimeUtil.getDateTimeMillisec();
            oxigenForm.setUcid(ucid);
            String transAMT = oxigenForm.getTransAmount();
            String serviceType = oxigenForm.getServiceType();
            String cusMobile = oxigenForm.getCusMobile();
            String channel = oxigenForm.getChannel();
            String authType = oxigenForm.getAuthType();
            String datetime = DateTimeUtil.getDateTime();
            oxigenForm.setTransDatetime(datetime);
            //   String bcoBank = oxiDao.getBCOBank(bcoMobile);


            Long transID = oxiDao.insertTxnDetails("0", String.valueOf(bcoId), ucid, Float.valueOf(transAMT), serviceType, cusMobile, "OXIGEN", "Inprocess", channel, authType, null);
            logger.info("Transid:" + transID);

            String transIdS = transID + "";

            if (transID == 0) {
                oxigenForm.setStatus("S5");
                oxigenForm.setReason(oxiDao.getReason());
                return oxigenForm.formResponse();
            }
            oxigenForm.setTransId(transIdS);

            String merchantRefNo = "etop," + cusMobile;
            oxigenForm.setMerchantRefNo(merchantRefNo);
            boolean flag = oxiDao.insertOxiRequestParams(merchantRefNo, transAMT, datetime, 0, bcoMobile, ucid, "MobilePrePaid", transID);
            logger.info("OXI_RequestParameters update flag:" + flag);

            long bankRefNo = oxiDao.getOxiTransId(transIdS);
            logger.info("bankRefNo:" + bankRefNo);


            String oxiRefId = "UNI" + bankRefNo;


//            oxigenForm.setOxiTransId(oxiRefId);


//            oxigenForm.setMerchantRefNo(merchantRefNo);
//            oxigenForm.setStatus("0");
//            oxigenForm.setTransDatetime(datetime);
//            oxigenForm.setBankRefNo(bankRefNo+"");
//            oxigenForm.setBcoMobile(bcoMobile);
//            oxigenForm.setServcice("000");
//            String walletRefNo = "PAYWALLET*OXICASH," + bcoMobile;
//            oxigenForm.setWalletRefNo(walletRefNo);
//            oxigenForm.setProductCode("");


            String reqData = "Transid=" + oxiRefId + "&merchantrefno="
                    + merchantRefNo + "&Amount=" + transAMT + "&requestdate="
                    + datetime + "&status=0&bankrefno=" + bankRefNo
                    + "&opt1=" + oxigenForm.getOpt1() + "&opt2=" + oxigenForm.getOpt2();

            logger.info("Req Data:" + reqData);


            ResourceBundle rb = ResourceBundleObject.getInstance();
            String authKey = rb.getString("Auth-Key");
            String url = rb.getString("SERVER-URL");


            HttpRequestHandler2 httpReq = new HttpRequestHandler2();


//            String response = httpReq.sendGet(url, reqData, authKey);
            String response = "0|Transaction Successful OxiTransID - 07162435940309201406 |";
            

            logger.info("server response:" + response);

            String status = "";
            String reason = "";
            String oxiStatus = "";
            String oxigenTransId = "";
            if (response == null || response.equalsIgnoreCase("")) {
                logger.info("Invalid response from server:" + response);
                status = "00";
                reason = "Success";
                oxiStatus = "No Response";
            } else {
                String s[] = response.split("\\|");

                for (int i = 0; i < s.length; i++) {
                    if (i == 0) {
                        logger.info("Response Code:" + s[i]);
                        status = s[0];
                    }
                    if (i == 1) {
                        logger.info("Response Message:" + s[i]);
                        reason = s[1];
                        oxiStatus = s[1];
                    }
                }

                try {
                    if (response.contains("OxiTransID")) {
                        oxigenTransId = response.substring(response.indexOf("OxiTransID") + 10, response.length());
                        oxigenTransId = oxigenTransId.replace(" ", "");
                        oxigenTransId = oxigenTransId.replace("-", "");
                        logger.info("OXI Trans ID=" + oxigenTransId);
                    } else {
                        oxigenTransId = "";
                    }
                } catch (Exception e) {
                    logger.error("Ex while fetching OxiTransID:" + e.getMessage());
                }
            }


            logger.info("status:" + status);
            logger.info("reason:" + reason);
            logger.info("OXI Trans ID=:" + oxigenTransId);


            flag = oxiDao.insertOxiTransaction(bankRefNo + "", status, reason, bcoMobile, ucid, datetime, oxigenTransId);
            logger.info("oxi_transaction save flag:" + flag);


            if (status.equalsIgnoreCase("0") || status.equalsIgnoreCase("00")) {
                status = "00";
                flag = oxiDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(transAMT), "NO", transID, oxigenTransId, "", "", "", "");
                logger.info("Float update status:" + flag);

                flag = oxiDao.updateTransStatus(transID, "Success", oxiStatus, oxigenTransId);
                logger.info("Transaction status update flag:" + flag);

            } else {
                flag = oxiDao.updateTransStatus(transID, "Fail", oxiStatus, oxigenTransId);
                logger.info("Transaction status update flag:" + flag);
            }
            oxigenForm.setStatus(status);
            oxigenForm.setReason(reason);

            return oxigenForm.formResponse();

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            oxigenForm.setStatus("S5");
            oxigenForm.setReason("Unable to process");
            return oxigenForm.formResponse();
        }


    }

    public String processDTHTopupRequest(OxigenTopupForm oxigenForm) {
        logger.info("processETopRequest..");
        OxigenDao oxiDao = new OxigenDao();
        boolean flag = false;
        try {

            String bcoMobile = oxigenForm.getBcoMobile();
            int bcoId = oxiDao.getBcoId(bcoMobile);
            oxigenForm.setBcoId(bcoId + "");
            String ucid = DateTimeUtil.getDateTimeMillisec();
            oxigenForm.setUcid(ucid);
            String transAMT = oxigenForm.getTransAmount();
            String serviceType = oxigenForm.getServiceType();
            String cusMobile = oxigenForm.getCusMobile();
            String channel = oxigenForm.getChannel();
            String authType = oxigenForm.getAuthType();
            String datetime = DateTimeUtil.getDateTime();
            oxigenForm.setTransDatetime(datetime);
            //   String bcoBank = oxiDao.getBCOBank(bcoMobile);


            Long transID = oxiDao.insertTxnDetails("0", String.valueOf(bcoId), ucid, Float.valueOf(transAMT), serviceType, cusMobile, "OXIGEN", "Inprocess", channel, authType, null);
            logger.info("Transid:" + transID);

            String transIdS = transID + "";

            if (transID == 0) {
                oxigenForm.setStatus("S5");
                oxigenForm.setReason(oxiDao.getReason());
                return oxigenForm.formResponse();
            }
            oxigenForm.setTransId(transIdS);

            flag = oxiDao.updateSubscriberId(transID, oxigenForm.getSubscriberId());
            logger.info("Subscriber id update status:" + flag);

            OXIDTHProviderForm operatorsForm = oxiDao.getOxigenDTHProviders(Integer.valueOf(oxigenForm.getServiceProviderId()));
            String operator = operatorsForm.getProvider();
            logger.info("Operator name:" + operator);

            String merchantRefNo = "";

            if (operator.equalsIgnoreCase("TATASKY")) {
                merchantRefNo = "Etop*Tatasky*Allindia," + oxigenForm.getSubscriberId() + "," + oxigenForm.getCusMobile();
            } else {
                merchantRefNo = "ETOP*" + operator + "," + oxigenForm.getSubscriberId() + "," + oxigenForm.getCusMobile();
            }
            logger.info("Merchant ref No:" + merchantRefNo);
            oxigenForm.setMerchantRefNo(merchantRefNo);
            flag = oxiDao.insertOxiRequestParams(merchantRefNo, transAMT, datetime, 0, bcoMobile, ucid, "MobilePrePaid", transID);
            logger.info("OXI_RequestParameters update flag:" + flag);

            long bankRefNo = oxiDao.getOxiTransId(transIdS);
            logger.info("bankRefNo:" + bankRefNo);
            String oxiRefId = "UNI" + bankRefNo;





            String reqData = "Transid=" + oxiRefId + "&merchantrefno="
                    + merchantRefNo + "&Amount=" + transAMT + "&requestdate="
                    + datetime + "&status=0&bankrefno=" + bankRefNo
                    + "&opt1=" + oxigenForm.getOpt1() + "&opt2=" + oxigenForm.getOpt2();

            logger.info("Req Data:" + reqData);


            ResourceBundle rb = ResourceBundleObject.getInstance();
            String authKey = rb.getString("Auth-Key");
            String url = rb.getString("SERVER-URL");


            HttpRequestHandler2 httpReq = new HttpRequestHandler2();


//            String response = httpReq.sendGet(url, reqData, authKey);
            String response = "0|Transaction Successful OxiTransID - 07162435940309201406 |";
//            String response = "18610|Invalid SmartCard Number!&lt;!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http OxiTransID - 07197523580609201413 | ";

            logger.info("server response:" + response);

            String status = "";
            String reason = "";
            String oxiStatus = "";
            String oxigenTransId = "";
            if (response == null || response.equalsIgnoreCase("")) {
                logger.info("Invalid response from server:" + response);
                status = "00";
                reason = "Success";
                oxiStatus = "No Response";
            } else {
                String s[] = response.split("\\|");

                for (int i = 0; i < s.length; i++) {
                    if (i == 0) {
                        logger.info("Response Code:" + s[i]);
                        status = s[0];
                    }
                    if (i == 1) {
                        logger.info("Response Message:" + s[i]);
                        reason = s[1];
                        oxiStatus = s[1];
                    }
                }

                try {
                    if (response.contains("OxiTransID")) {
                        oxigenTransId = response.substring(response.indexOf("OxiTransID") + 10, response.length());
                        oxigenTransId = oxigenTransId.replace(" ", "");
                        oxigenTransId = oxigenTransId.replace("-", "");
                        logger.info("OXI Trans ID=" + oxigenTransId);
                    } else {
                        oxigenTransId = "";
                    }
                } catch (Exception e) {
                    logger.error("Ex while fetching OxiTransID:" + e.getMessage());
                }
            }


            logger.info("status:" + status);
            logger.info("reason:" + reason);
            logger.info("OXI Trans ID=:" + oxigenTransId);


            flag = oxiDao.insertOxiTransaction(bankRefNo + "", status, reason, bcoMobile, ucid, datetime, oxigenTransId);
            logger.info("oxi_transaction save flag:" + flag);


            if (status.equalsIgnoreCase("0") || status.equalsIgnoreCase("00")) {
                status = "00";
                flag = oxiDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(transAMT), "NO", transID, oxigenTransId, "", "", "", "");
                logger.info("Float update status:" + flag);

                flag = oxiDao.updateTransStatus(transID, "Success", oxiStatus, oxigenTransId);
                logger.info("Transaction status update flag:" + flag);

            } else {
                flag = oxiDao.updateTransStatus(transID, "Fail", oxiStatus, oxigenTransId);
                logger.info("Transaction status update flag:" + flag);
            }
            oxigenForm.setStatus(status);
            oxigenForm.setReason(reason);

            return oxigenForm.formResponse();

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            oxigenForm.setStatus("S5");
            oxigenForm.setReason("Unable to process");
            return oxigenForm.formResponse();
        }


    }
}
