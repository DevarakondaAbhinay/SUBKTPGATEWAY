/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.json.FINOAEPSTransactionEnquiryRequest;
import com.subk.util.AEPSConstants;
import com.subk.util.Constants;
import com.subk.util.FINO_AEPS_TransactionProcessor;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.common.UrlHit;
import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.log.Log;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Karthik
 */
public class FINO_AEPS_Transaction_Enquiry extends DispatchAction {

    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;

    public ActionForward getFINOAEPSTransactionStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(FINO_AEPS_Transaction_Enquiry.class);
        logger.info("##############--getFINOAEPSTransactionStatus --##############");
        String status = "";
        String reason = "";
        String bcoMobile = "0";
        String bcoPin = "";
        String transId = "";
        String clientRefID = "";
        String ServiceID = "";
        String serviceType = "";
        PrintWriter out = null;
        String result = "";
        ResourceBundle rb;
        String serverUrl = "";
        try {
            rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("SubK_FINO_FI_Switch_IP_AEPS");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(FINO_AEPS_TransactionProcessor.class.getName()).log(Level.SEVERE, null, ex);
        }
        serverUrl = serverUrl + "/FINOAEPSTransactionEnquiry";
        String responseJsonString = "";
        Map<String, String> map;
        TransactionValidator transactionValidator = null;
        TransactionDao tDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                bcoMobile = (String) hm.get("BCO_MOBILE");
                bcoPin = (String) hm.get("BCO_PIN");
                transId = (String) hm.get("TRANS_ID");
                serviceType = (String) hm.get("SERVICE_TYPE");
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                bcoPin = Base64Coder.decodeString(bcoPin);
                transId = Base64Coder.decodeString(transId);
                serviceType = Base64Coder.decodeString(serviceType);
                logger.info("bcoMobile:" + bcoMobile);
                logger.info("bcoPin:" + bcoPin);
                logger.info("transId:" + transId);
                logger.info("serviceType:" + serviceType);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
//                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null || transId == null || serviceType == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            if (!(serviceType.equalsIgnoreCase(Constants.FINOAEPS_TRANSACTION_ENQUIRY))) {
                status = "S5";
                reason = "In Valid ServiceType";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                status = "S5";
                reason = transactionValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            tDao = new TransactionDao();
            long trans_Id = Long.parseLong(transId);
            String rrn = tDao.getRRN(trans_Id);
            clientRefID = rrn;
            logger.info("CfientRefID:" + clientRefID);
            FINOAEPSTransactionEnquiryRequest finoAEPSTransactionEnquiryRequest = new FINOAEPSTransactionEnquiryRequest();
            ServiceID = AEPSConstants.FINO_SERVICEID.get(serviceType);
            finoAEPSTransactionEnquiryRequest.setServiceID(ServiceID);
            finoAEPSTransactionEnquiryRequest.setClientRefId(clientRefID);
            String requestJson = new Gson().toJson(finoAEPSTransactionEnquiryRequest);
            logger.info("FINO AEPS TRANSACTION ENQUIRY TP REQUEST:" + requestJson);
            try {
                InputStream ins = null;
                logger.info("serverUrl:" + serverUrl);
                UrlHit urlHit = new UrlHit();
                ins = urlHit.hitHttpJSONData(serverUrl, requestJson);
                logger.info("serverUrl1:" + serverUrl);
                if (ins.available() > 0) {
                    System.out.println("input stream : " + ins);
                    BufferedReader br = null;
                    StringBuilder sb = new StringBuilder();
                    String line;
                    try {
                        br = new BufferedReader(new InputStreamReader(ins));
                        while ((line = br.readLine()) != null) {
                            sb.append(line);
                        }
                        System.out.println("Line : " + line);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    System.out.println("sb : " + sb);
                    responseJsonString = sb.toString();
                    System.out.println("response : " + responseJsonString);
                }
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = e.getMessage();
            }
            Gson g = new Gson();
            Type stringStringMap = new TypeToken<Map<String, String>>() {
            }.getType();
            map = g.fromJson(responseJsonString, stringStringMap);
            result = formFINOAEPSTransactionStatusResponse(map);
            out.println(result);
            return mapping.findForward("");
        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
//            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {

            if (tDao != null) {
                tDao.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }

    private String formResponse(String status, String reason) {
        String resp = "";
        resp += "<TP_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</TP_GATEWAY>";
        return resp;
    }

    private String formFINOAEPSTransactionStatusResponse(Map map) {
        String result = "";
        if (map.get("status").toString().equalsIgnoreCase("00")) {
            result = "<TP_GATEWAY>";
            result += "<STATUS>" + map.get("status") + "</STATUS>";
            result += "<REASON>" + map.get("reason") + "</REASON>";
            result += "<SOURCE_AADHAAR_NO>" + map.get("adhaarNo") + "</SOURCE_AADHAAR_NO>";
            result += "<TRANSAMT>" + map.get("amount") + "</TRANSAMT>";
            result += "<TRANSDATETIME>" + map.get("transactionDateTime") + "</TRANSDATETIME>";
            result += "<TRANSACTION_STATUS>" + map.get("transactionStatus") + "</TRANSACTION_STATUS>";
            result += "</TP_GATEWAY>";
        } else {
            result = "<TP_GATEWAY>";
            result += "<STATUS>" + map.get("status") + "</STATUS>";
            result += "<REASON>" + map.get("reason") + "</REASON>";
            result += "</TP_GATEWAY>";
        }

        return result;
    }
}
