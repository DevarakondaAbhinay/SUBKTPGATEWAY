/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.core.PaytmRequestProcessor;
import com.subk.dao.PaytmDao;
import com.subk.dao.TransactionDao;
import com.subk.form.PaytmForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.util.PaytmResponse;
import com.subk.validator.TransactionValidator;
import com.uniphore.log.Log;
import java.io.InputStream;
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
public class PaytmAction extends DispatchAction {

    public static final String SERVICE_TYPE = "036";

    public ActionForward paytment(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = new Log().getLogger(PaytmAction.class);
        logger.info("##############--Paytm  --##############");


        PrintWriter out = null;
        PaytmForm pForm = new PaytmForm();
        String finalResp = "";
        PaytmDao pDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);

                pForm.init(map);

                logger.info("Bco Mobile:" + pForm.getBcoMobile());
                logger.info("Cust Mobile:" + pForm.getCusMobileNo());
                logger.info("Trans Amount:" + pForm.getTransAmount());
                logger.info("OTP:" + pForm.getOtp());

            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }



            if (pForm.getBcoMobile() == null || pForm.getBcoPin() == null || pForm.getCusMobileNo() == null || pForm.getTransAmount() == null || pForm.getServiceType() == null) {
                pForm.setStatus("S5");
                pForm.setReason("Parameter missing");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (!pForm.getServiceType().equalsIgnoreCase(SERVICE_TYPE)) {
                pForm.setStatus("S5");
                pForm.setReason("Invalid service type");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }


            TransactionValidator validations = new TransactionValidator();
            //Validating Bco profile

            if (!validations.isValidBcoProfile(pForm.getBcoMobile(), pForm.getBcoPin())) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }


            if (!validations.isServiceUp(SERVICE_TYPE, "PAYTM")) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

            int bcoId = new TransactionDao().getBcoId(pForm.getBcoMobile());

            if (!validations.isBcoHaveValidFloat(bcoId, pForm.getTransAmount().intValue(), Constants.DEC_FLOAT_FLAG)) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

            PaytmRequestProcessor processor = new PaytmRequestProcessor();


            
            finalResp = processor.processTxnRequest(pForm);


            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = PaytmResponse.formResponse(pForm);
            out.println(finalResp);
            return mapping.findForward("");

        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
    

    public ActionForward verifyWallet(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = new Log().getLogger(PaytmAction.class);
        logger.info("##############--Paytm  wallet veification--##############");


        PrintWriter out = null;
        PaytmForm pForm = new PaytmForm();
        String finalResp = "";
        PaytmDao pDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);

                pForm.init(map);

                logger.info("Bco Mobile:" + pForm.getBcoMobile());
                logger.info("Cust Mobile:" + pForm.getCusMobileNo());
                logger.info("Trans Amount:" + pForm.getTransAmount());

            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }



            if (pForm.getBcoMobile() == null || pForm.getBcoPin() == null || pForm.getCusMobileNo() == null || pForm.getTransAmount() == null || pForm.getServiceType() == null) {
                pForm.setStatus("S5");
                pForm.setReason("Parameter missing");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (!pForm.getServiceType().equalsIgnoreCase(SERVICE_TYPE)) {
                pForm.setStatus("S5");
                pForm.setReason("Invalid service type");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }


            TransactionValidator validations = new TransactionValidator();
            //Validating Bco profile

            if (!validations.isValidBcoProfile(pForm.getBcoMobile(), pForm.getBcoPin())) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }


            if (!validations.isServiceUp(SERVICE_TYPE, "PAYTM")) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }



            PaytmRequestProcessor processor = new PaytmRequestProcessor();

            pDao = new PaytmDao();

            finalResp = processor.processWalletVerificationRequest(pForm);


            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = PaytmResponse.formResponse(pForm);
            out.println(finalResp);
            return mapping.findForward("");

        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
    
    
      public ActionForward txnStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = new Log().getLogger(PaytmAction.class);
        logger.info("##############--Paytm  Status Enquiry--##############");


        PrintWriter out = null;
        PaytmForm pForm = new PaytmForm();
        String finalResp = "";
        PaytmDao pDao = null;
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
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }



            if (pForm.getBcoMobile() == null || pForm.getBcoPin() == null || pForm.getServiceType() == null || pForm.getTransId()==null ) {
                pForm.setStatus("S5");
                pForm.setReason("Parameter missing");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (!pForm.getServiceType().equalsIgnoreCase(SERVICE_TYPE)) {
                pForm.setStatus("S5");
                pForm.setReason("Invalid service type");
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }


            TransactionValidator validations = new TransactionValidator();
            //Validating Bco profile

            if (!validations.isValidBcoProfile(pForm.getBcoMobile(), pForm.getBcoPin())) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }


            if (!validations.isServiceUp(SERVICE_TYPE, "PAYTM")) {
                pForm.setStatus("S5");
                pForm.setReason(validations.getReason());
                finalResp = PaytmResponse.formResponse(pForm);
                out.println(finalResp);
                return mapping.findForward("");
            }



            PaytmRequestProcessor processor = new PaytmRequestProcessor();

            pDao = new PaytmDao();

            finalResp = processor.processTxnStatusRequest(pForm);


            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = PaytmResponse.formResponse(pForm);
            out.println(finalResp);
            return mapping.findForward("");

        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
      
    
}