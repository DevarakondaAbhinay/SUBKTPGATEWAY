/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.core.PaypointProcessor;
import com.subk.dao.PaypointDao;
import com.subk.form.PaypointForm;
import com.subk.form.PaypointPreviousTxnsRequest;
import com.subk.form.PaypointPreviousTxnsResponse;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Ramakrishna
 */
public class PaypointAction extends DispatchAction {

    public ActionForward doTransaction(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaytmAction.class);
        logger.info("##############-- Paypint transaction  --##############");
        PrintWriter out = null;
        PaypointForm pForm = new PaypointForm();
        String finalResp = "";
        PaypointDao pDao = new PaypointDao();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);

                pForm.init(map);

                logger.info("Bco Mobile:" + pForm.getBcoMobile());
//                System.out.println("Bcopin:"+pForm.getBcoPin());
                logger.info("Customer ID:" + pForm.getCustomerId());
                logger.info("Operator code:" + pForm.getOperatorCode());
                logger.info("Trans Amount:" + pForm.getAmount());
                logger.info("Service type:" + pForm.getServiceType());

            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (pForm.getBcoMobile() == null || pForm.getBcoPin() == null || pForm.getCustomerId() == null || pForm.getAmount() == null || pForm.getServiceType() == null) {
                pForm.setStatus("S5");
                pForm.setReason("Parameter missing");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (pForm.getServiceType().equalsIgnoreCase(Constants.PAYPOINT_MOBILE_TOPUP)) {
                logger.info("Mobile topup");
            } else if (pForm.getServiceType().equalsIgnoreCase(Constants.PAYPOINT_DTH_TOPUP)) {
                logger.info("DTH topup");
            } else {
                pForm.setStatus("S5");
                pForm.setReason("Invalid service type");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            TransactionValidator validations = new TransactionValidator();
            if (!validations.isValidBcoProfile(pForm.getBcoMobile(), pForm.getBcoPin())) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            if (!validations.isServiceUp(pForm.getServiceType(), "Paypoint")) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            int bcoId = pDao.getBcoId(pForm.getBcoMobile());
            if (!validations.isBcoHaveValidFloat(bcoId, Integer.valueOf(pForm.getAmount()), Constants.DEC_FLOAT_FLAG)) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointProcessor processor = new PaypointProcessor();
            finalResp = processor.processRecharge(pForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward gettransStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaytmAction.class);
        logger.info("##############--Paytm  --##############");
        PrintWriter out = null;
        PaypointForm pForm = new PaypointForm();
        String finalResp = "";
        PaypointDao pDao = new PaypointDao();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);

                pForm.init(map);

                logger.info("Bco Mobile:" + pForm.getBcoMobile());
                logger.info("Trans ID:" + pForm.getTransId());

            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (pForm.getBcoMobile() == null || pForm.getBcoPin() == null || pForm.getTransId() == null) {
                pForm.setStatus("S5");
                pForm.setReason("Parameter missing");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            TransactionValidator validations = new TransactionValidator();
            if (!validations.isValidBcoProfile(pForm.getBcoMobile(), pForm.getBcoPin())) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }

            PaypointForm detailsForm=pDao.getRequestDetails(pForm.getTransId());
            if(detailsForm==null){
                pForm.setStatus("S5");
                pForm.setReason("Invalid Transaction Id");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }else if(detailsForm.getStatus().equalsIgnoreCase("3")){
                pForm.setStatus("F");
                pForm.setReason(detailsForm.getReason());
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }else if(detailsForm.getStatus().equalsIgnoreCase("2")){
                pForm.setStatus("00");
                pForm.setReason("Transaction is success");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }else if(detailsForm.getPaypointTransId()==null && detailsForm.getStatus().equalsIgnoreCase("1")){
                pForm.setStatus("00");
                pForm.setReason("Waiting for Operator Status update");
                finalResp = pForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            logger.info("Paypint transaction ID form DB:"+detailsForm.getPaypointTransId());
            pForm.setTransId(detailsForm.getPaypointTransId());
            PaypointProcessor processor = new PaypointProcessor();
            finalResp = processor.processTrasStatus(pForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getPreviousTopUpTxns(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointAction.class);
        logger.info("##############--getPreviousTopUpTxns Paypoint  --##############");
        PrintWriter out = null;
        PaypointPreviousTxnsRequest apiRequest = new PaypointPreviousTxnsRequest();
        PaypointPreviousTxnsResponse apiResponse = new PaypointPreviousTxnsResponse();
        String finalResp = "";

        PaypointDao pDao = new PaypointDao();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                BufferedReader br = null;
                StringBuilder sb = new StringBuilder();
                String line;

                try {
                    out = response.getWriter();
                    br = new BufferedReader(new InputStreamReader(is));
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                    System.out.println("Line : " + line);
                } catch (IOException e) {
                    e.printStackTrace();
                }

                System.out.println(
                        "sb : " + sb);

                String requestJson = sb.toString();

                System.out.println(
                        "requestJson : " + requestJson);
                apiRequest = new Gson().fromJson(requestJson, PaypointPreviousTxnsRequest.class);
            } catch (Exception e) {
                e.printStackTrace();
                logger.info("Ex:" + e.getMessage());
                apiResponse.setStatus("PP05");
                apiResponse.setReason("Invalid request");
                finalResp = new Gson().toJson(apiResponse);
                out.println(finalResp);
                return mapping.findForward("");
            }

            logger.info("Bcomobile is " + apiRequest.getBcoMobile());
            logger.info("statusType is " + apiRequest.getStatusType());
            if (apiRequest.getBcoMobile() == null || apiRequest.getBcoMobile().isEmpty() || "".equals(apiRequest.getBcoMobile())) {
                apiResponse.setStatus("PP01");
                apiResponse.setReason("BcoMobile parameter missing");
                finalResp = new Gson().toJson(apiResponse);
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (apiRequest.getStatusType() == null || apiRequest.getStatusType().isEmpty()) {
                apiResponse.setStatus("PP02");
                apiResponse.setReason("StatusType parameter missing");
                finalResp = new Gson().toJson(apiResponse);
                out.println(finalResp);
                return mapping.findForward("");
            }
            
            if(apiRequest.getBcoMobile().length()!=10){
                apiResponse.setStatus("PP09");
                apiResponse.setReason("Invalid BcoMobile.Length should be 10");
                finalResp = new Gson().toJson(apiResponse);
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (!("Success".equalsIgnoreCase(apiRequest.getStatusType())) && !("Fail".equalsIgnoreCase(apiRequest.getStatusType())) && !("Inprocess".equalsIgnoreCase(apiRequest.getStatusType()))) {
                apiResponse.setStatus("PP03");
                apiResponse.setReason("Invalid StatusType.StatusType should be Success/Fail/Inprocess");
                finalResp = new Gson().toJson(apiResponse);
                out.println(finalResp);
                return mapping.findForward("");
            }

            int bcoId = pDao.getBcoId(apiRequest.getBcoMobile());
            logger.info("The bcoId is " + bcoId);
            if (bcoId == 0) {
                apiResponse.setStatus("PP08");
                apiResponse.setReason("BCOID not found");
                finalResp = new Gson().toJson(apiResponse);
                out.println(finalResp);
                return mapping.findForward("");
            }
            apiResponse = pDao.getPaypointTxns(bcoId,apiRequest.getStatusType());
            logger.info("apiResponse is " + apiResponse);
            finalResp = new Gson().toJson(apiResponse);
            out.print(finalResp);

            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            apiResponse.setStatus("PP04");
            apiResponse.setReason("Unable to process request");
            finalResp = new Gson().toJson(apiResponse);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
}
