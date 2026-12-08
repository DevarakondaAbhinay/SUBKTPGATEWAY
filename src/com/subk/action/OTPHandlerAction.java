/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.util.OTP_RequestHandler;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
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
import org.apache.struts.util.MessageResources;

/**
 *
 * @author Ramakrishna-IT
 */
public class OTPHandlerAction extends DispatchAction {

    Log log = new Log();
    Logger logger = null;

    public ActionForward generateOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(OTPHandlerAction.class);


        logger.info("-------- Generate OTP-----------");

        MessageResources messageResources = getResources(request);
        int BCOID = 0;
        String villageID = "";
        String resp = "";
        PrintWriter out = null;

        //  RemittanceRegistrationForm regForm = (RemittanceRegistrationForm) form;

        //  RemittanceRegistrationForm regForm = new RemittanceRegistrationForm();
        //   request.setAttribute("RemittanceRegistration", regForm);

        try {

//            String bcoMobile = null;
//            String bcoPin = null;
            String cusMobile = null;
//            String fpData = null;
            String serviceType = null;
            String transType = null;
            String skey = null;

            out = response.getWriter();
            try {

                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
//                if (hm.get("BCO_MOBILE") != null) {
//                    bcoMobile = String.valueOf(hm.get("BCO_MOBILE"));
//                    bcoMobile = Base64Coder.decodeString(bcoMobile);
//                }
//
//                if (hm.get("BCO_PIN") != null) {
//                    bcoPin = String.valueOf(hm.get("BCO_PIN"));
//                    bcoPin = Base64Coder.decodeString(bcoPin);
//                }


                if (hm.get("CUS_MOBILE") != null) {
                    cusMobile = String.valueOf(hm.get("CUS_MOBILE"));
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }


                if (hm.get("SKEY") != null) {
                    skey = String.valueOf(hm.get("SKEY"));
                    skey = Base64Coder.decodeString(skey);
                }
                if (hm.get("SERVICE_TYPE") != null) {
                    serviceType = String.valueOf(hm.get("SERVICE_TYPE"));
                    serviceType = Base64Coder.decodeString(serviceType);
                }



            } catch (Exception e) {
                e.printStackTrace();
            }


            logger.info("Input data");
//            logger.info("bcoMobile:" + bcoMobile);
//            logger.info("bcoPin:" + bcoPin);
            logger.info("cusMobile:" + cusMobile);
            logger.info("skey:" + skey);
            logger.info("serviceType:" + serviceType);





            if ( cusMobile == null || skey == null |serviceType==null) {

                resp = generateResponse("S5", "Pass all parameters");
                out.print(resp);
                return mapping.findForward("");

            }

//            TransactionValidator validator = new TransactionValidator();
//            if (!validator.isValidBcoProfile(bcoMobile, bcoPin)) {
//                resp = generateResponse("S5", validator.getReason());
//                out.print(resp);
//                return mapping.findForward("");
//            }



            //  if (serviceType.equalsIgnoreCase(Constants.REMITTANCE)) {
          /*      RemittanceValidator rcValidator = new RemittanceValidator();
             if (!rcValidator.isCustomerExist(cusMobile)) {
             resp = generateResponse("S5", "Customer is not registered");
             out.print(resp);
             return mapping.findForward("");
             }*/
            //  }



            //Code to send request to OTP

            OTP_RequestHandler otpHandler = new OTP_RequestHandler();
            if (!otpHandler.otpGeneration(cusMobile, skey,serviceType)) {
                resp = generateResponse(otpHandler.getStatus(), otpHandler.getReason());
                out.print(resp);
                return mapping.findForward("");
            }

            resp = generateResponse("00", "OTP is sent to Customer Mobile");
            out.print(resp);
            return mapping.findForward("");


        } catch (Exception e) {
            e.printStackTrace();

            resp = generateResponse("S5", "Unable to process request");
            out.print(resp);
            return mapping.findForward("");


        } finally {
            logger.info("Final Response:" + resp);
        }


    }

    public String generateResponse(String status, String reason) {
        String resp = "<SUBK_GATEWAY>"
                + "<STATUS>" + status + "</STATUS>"
                + "<REASON>" + reason + "</REASON>"
                + "</SUBK_GATEWAY>";


        return resp;
    }
}
