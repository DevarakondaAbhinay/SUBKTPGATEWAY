/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.core.OxigenWalletIntegrationprocessor;
import com.subk.form.OxigenWalletIntegrationForm;
import com.subk.util.MyException;
import com.subk.util.OxigenWalletIntegrationRequestResponse;
import com.subk.util.ParseInputStream;
import com.subk.validator.OxigenWalletIntegrationValidator;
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
public class OxigenWalletIntegrationAction extends DispatchAction {

    private Logger logger = Logger.getLogger(OxigenWalletIntegrationAction.class);

    public ActionForward verifyWallet(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen Verifiy Wallet #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);

            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidVerifyWalletRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

          
            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.verifyWallet(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }

    public ActionForward createWallet(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen Create Wallet #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);
            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidCreatWalletRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

           
            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.createWallet(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }

    public ActionForward balance(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen Balance #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);

            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidBalanceRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

           
            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.balance(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }

    public ActionForward sendOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen Send OTP #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);

            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidSendOTPRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

            
            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.sendOTP(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }

    public ActionForward topup(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen topup #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);

            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidLoadRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

          
          
          


            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.load(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }
    
    
     public ActionForward walletToBank(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen Wallet to Bank #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);

            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidWalletToBankRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

           

            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.walletToBank(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }
     
     
     
       public ActionForward accountVerification(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen Account verification #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);

            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidAccountVerificationRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

            

            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.accountVerification(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }
       
       
         public ActionForward verificationCode(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        PrintWriter out = null;
        String finalResp = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        try {
            logger.info("########## Oxigen Verification Code #########");
            out = response.getWriter();
            HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
            oxiForm.init(map);

            OxigenWalletIntegrationValidator oxiValidator = new OxigenWalletIntegrationValidator();
            if (!oxiValidator.isValidVerificationCodeRequest(oxiForm)) {
                oxiForm.setResponseCode("S5");
                oxiForm.setResponseMessage(oxiValidator.getReason());
                finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
                out.println(finalResp);
                return mapping.findForward("");
            }

           
            OxigenWalletIntegrationprocessor oxiProcessor = new OxigenWalletIntegrationprocessor();
            finalResp = oxiProcessor.verificationCode(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Unable to process");

            finalResp = new OxigenWalletIntegrationRequestResponse().getTPResponse(oxiForm);
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------- END  -------");
        }

    }
}
