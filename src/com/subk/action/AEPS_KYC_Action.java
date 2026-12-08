/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.form.AEPS_TransactionForm;
import com.subk.util.Axis_AEPS_KYC_TransactionProcessor;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.util.TransactionProcessor;
import com.subk.validator.AEPS_EKYC_Validator;
import com.subk.validator.AEPS_Validator;
import com.subk.validator.TransactionValidator;
import com.uniphore.log.Log;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna-IT
 */
public class AEPS_KYC_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    private Log log = new Log();
    private Logger logger = log.getLogger(AEPS_KYC_Action.class);

    /**
     * This is the action called from the Struts framework.
     *
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @throws java.lang.Exception
     * @return
     */
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        logger = log.getLogger(AEPS_KYC_Action.class);
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String authType = null;
        String serviceType = null;
        String srcAadhaarNo = null;
        String srcIINNo = null;
        String srcAccNo = null;
        String fingerPrint = null;
        String skey = null;
        String expDate = null;
        String hmac = null;
        String transDateTime = null;
        String posMode = null;

        logger.info("#######################  AEPS KYC Transaction #######################");

        AEPS_TransactionForm aepsForm = (AEPS_TransactionForm) form;
        try {
            try {
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
//                logger.info("Input Content:" + map);
                aepsForm.initializeParameters(map);
                bcoMobile = aepsForm.getBcoMobile();
                bcoPin = aepsForm.getBcoPin();
                channel = aepsForm.getChannel();
                authType = aepsForm.getAuthType();
                serviceType = aepsForm.getServiceType();
                aepsForm.setTransType(serviceType);
                srcAadhaarNo = aepsForm.getSrcAadhaarNo();
                skey = aepsForm.getSessionKey();
                fingerPrint = aepsForm.getFingerPrint();
                expDate = aepsForm.getPublicKeyExpDate();
                hmac = aepsForm.getHmac();
                transDateTime = aepsForm.getTransDatetime();
                srcIINNo = aepsForm.getSrcIINNo();
                srcAccNo = aepsForm.getAccount_No();
                posMode = aepsForm.getPosMode();

                logger.info("bcoMobile" + bcoMobile);
//                logger.info("bcoPin" + bcoPin);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.debug("Src Aadhaar" + srcAadhaarNo);
                logger.info("Src IIN" + srcIINNo);
                logger.info("srcAccNo" + srcAccNo);
//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                logger.info("hmac" + hmac);
                logger.info("transDateTime" + transDateTime);
//                System.out.println("fingerPrint:" + (fingerPrint));
                logger.info("posMode" + posMode);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                aepsForm.setStatus("S5");
                aepsForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }

            if (bcoMobile == null || bcoPin == null || serviceType == null || srcAadhaarNo == null || srcIINNo == null || srcAccNo == null
                    || fingerPrint == null || skey == null || expDate == null || hmac == null || transDateTime == null || posMode == null) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Pass all input parameters");
                return mapping.findForward(RESPONSE);
            }

            TransactionValidator validator = new TransactionValidator();
            if (!validator.isValidBcoProfile(bcoMobile, bcoPin)) {
                aepsForm.setStatus("S1");
                aepsForm.setReason(validator.getReason());
                return mapping.findForward(RESPONSE);
            }

            AEPS_Validator aepsValidator = new AEPS_EKYC_Validator(aepsForm);

            if (!aepsValidator.isValidRequestDateTime(transDateTime)) {
                aepsForm.setStatus("S1");
                aepsForm.setReason(validator.getReason());
                return mapping.findForward(RESPONSE);
            }


            if (serviceType == null) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_KYC)) {
                aepsForm.setTransType("KYC");
            } else {
                logger.info("Invalid service type");
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }







            TransactionProcessor transProcessor = new Axis_AEPS_KYC_TransactionProcessor(aepsForm);




            String respCode = aepsForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            aepsForm.setStatus("S5");
            aepsForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            logger.info("Final Response Status:" + aepsForm.getStatus());
            logger.info("Final Response Reason:" + aepsForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
