/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.core.EKORemittanceProcessor;
import com.subk.dao.EKORemittanceDao;
import com.subk.form.EKORemittanceForm;
import com.subk.util.EKORemittanceConstants;
import com.subk.util.ParseInputStream;
import com.subk.util.PaypointMTConstants;
import com.subk.validator.EKORemittanceValidator;
import com.uniphore.base64Coder.Base64Coder;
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
public class EKORemittanceAction extends DispatchAction {

    public ActionForward getCustomer(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Get Customer--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                logger.info("Customer Mobile:" + cusMobile);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidCustomerStatusRequest(bcoMobile, bcoPin, cusMobile)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.getCustomerStatus(bcoMobile, cusMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward addCustomer(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Add Customer--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String cusName = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);
                cusName = map.get(EKORemittanceConstants.CUSNAME);
                cusName = Base64Coder.decodeString(cusName);
                logger.info("Customer Name:" + cusName);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidAddCustomerRequest(bcoMobile, bcoPin, cusMobile, cusName)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.addCustomer(bcoMobile, cusMobile, cusName);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward resendAddCustomerdOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance resend Add Customer otp--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String cusName = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidResendOTPRequest(bcoMobile, bcoPin, cusMobile)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.resendAddCustomerdOTP(bcoMobile, cusMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward verifyCustomerIdentity(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance verify customer identity--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String otp = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);
                otp = map.get(EKORemittanceConstants.OTP);
                otp = Base64Coder.decodeString(otp);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidVerifyCustomerIdentityRequest(bcoMobile, bcoPin, cusMobile, otp)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.verifyCustomerIdentity(bcoMobile, cusMobile, otp);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getBankDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance get bank details--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String bankCode = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);

                bankCode = map.get(EKORemittanceConstants.BANK_CODE);
                bankCode = Base64Coder.decodeString(bankCode);
                logger.info("bankcode:" + bankCode);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidGetBankDetailRequest(bcoMobile, bcoPin, bankCode)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.getBankDetails(bcoMobile, bankCode);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward accountNameInfo(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance account name info--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String account = null;
        String bankCode = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);
                account = map.get(EKORemittanceConstants.ACCOUNT);
                account = Base64Coder.decodeString(account);
                logger.info("Customer Mobile:" + account);

                bankCode = map.get(EKORemittanceConstants.BANK_CODE);
                bankCode = Base64Coder.decodeString(bankCode);
                logger.info("Bank code:" + bankCode);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidAccountNameInfoRequest(bcoMobile, bcoPin, cusMobile, account, bankCode)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.accountNameInfo(bcoMobile, cusMobile, account, bankCode);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward addRecipient(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance add recipient--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String account = null;
        String ifscCode = null;
        String recipientName = null;
        String recipientMobile = null;
        String bankCode = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                System.out.println(map);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);

                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }
                logger.info("Customer Mobile:" + cusMobile);

                recipientMobile = map.get(EKORemittanceConstants.RECIPIENT_MOBILE);
                if (recipientMobile != null) {
                    recipientMobile = Base64Coder.decodeString(recipientMobile);
                }
                logger.info("Recipient Mobile:" + recipientMobile);

                recipientName = map.get(EKORemittanceConstants.RECIPIENT_NAME);
                if (recipientName != null) {
                    recipientName = Base64Coder.decodeString(recipientName);
                }
                logger.info("Recipient Name:" + recipientName);


                account = map.get(EKORemittanceConstants.ACCOUNT);
                if (account != null) {
                    account = Base64Coder.decodeString(account);
                }
                logger.info("account:" + account);

                ifscCode = map.get(EKORemittanceConstants.IFSC);
                if (ifscCode != null) {
                    ifscCode = Base64Coder.decodeString(ifscCode);
                }
                logger.info("IFSC code:" + ifscCode);

                bankCode = map.get(EKORemittanceConstants.BANK_CODE);
                if (bankCode != null) {
                    bankCode = Base64Coder.decodeString(bankCode);
                }
                logger.info("Bank code:" + bankCode);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidAddRecipientRequest(bcoMobile, bcoPin, cusMobile, recipientMobile, account)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.addRecipient(bcoMobile, cusMobile, recipientName, recipientMobile, account, ifscCode, bankCode);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getAllRecipients(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Get all recipients--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String account = null;
        String ifscCode = null;
        String recipientName = null;
        String recipientMobile = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);


            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidGetAllRecipientsRequest(bcoMobile, bcoPin, cusMobile)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.getAllRecipients(bcoMobile, cusMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getRecipient(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Get  recipient--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String recipientId = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);

                recipientId = map.get(EKORemittanceConstants.RECIPIENT_ID);
                recipientId = Base64Coder.decodeString(recipientId);
                logger.info("Recipient Id:" + recipientId);


            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidGetRecipientRequest(bcoMobile, bcoPin, cusMobile, recipientId)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.getRecipient(bcoMobile, cusMobile, recipientId);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward deleteRecipient(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance delete  recipient--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String recipientId = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);

                recipientId = map.get(EKORemittanceConstants.RECIPIENT_ID);
                recipientId = Base64Coder.decodeString(recipientId);
                logger.info("Recipient Id:" + recipientId);


            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidDeleteRecipientRequest(bcoMobile, bcoPin, cusMobile, recipientId)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.deleteRecipient(bcoMobile, cusMobile, recipientId);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getAllBanks(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Get all banks--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String account = null;
        String ifscCode = null;
        String recipientName = null;
        String recipientMobile = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
//                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
//                bcoPin = Base64Coder.decodeString(bcoPin);


            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
//            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
//            if (!ekoValidator.isValidGetAllBanksRequest(bcoMobile, bcoPin)) {
//                ekoForm.setStatus("S5");
//                ekoForm.setReason(ekoValidator.getReason());
//                finalResp = ekoForm.formTPResponse();
//                out.println(finalResp);
//                return mapping.findForward("");
//            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.getAllBanks(bcoMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward doTransaction(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Transaction--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String transAmount = null;
        String ifscCode = null;
        String recipientId = null;
        String channel = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);

                cusMobile = map.get(EKORemittanceConstants.CUSMOBILE);
                cusMobile = Base64Coder.decodeString(cusMobile);
                logger.info("Customer Mobile:" + cusMobile);

                recipientId = map.get(EKORemittanceConstants.RECIPIENT_ID);
                recipientId = Base64Coder.decodeString(recipientId);
                logger.info("Recipient Id:" + recipientId);

                channel = map.get(EKORemittanceConstants.CHANNEL);
                channel = Base64Coder.decodeString(channel);
                logger.info("Channel:" + channel);

                transAmount = map.get(EKORemittanceConstants.AMOUNT);
                transAmount = Base64Coder.decodeString(transAmount);
                logger.info("Trans amount:" + transAmount);


            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidSubmitTransactionRequest(bcoMobile, bcoPin, cusMobile, recipientId, transAmount, channel)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.doTransaction(bcoMobile, cusMobile, recipientId, transAmount, channel);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward transactionEnquiry(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Transaction enquiry--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String transId = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                System.out.println(map);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                transId = map.get("TRANSID");
                if (transId != null) {
                    transId = Base64Coder.decodeString(transId);
                }
                logger.info("TransId:" + transId);




            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidTransactionStatusRequest(bcoMobile, bcoPin, transId)) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.transactionEnquiry(bcoMobile, transId);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward resendRefundOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance refund resend otp --##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String transId = null;
        String ekoTransId = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                System.out.println(map);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                transId = map.get("TRANSID");
                if (transId != null) {
                    transId = Base64Coder.decodeString(transId);
                }
                logger.info("TransId:" + transId);

                ekoTransId = map.get("EKO_TRANSID");
                if (ekoTransId != null) {
                    ekoTransId = Base64Coder.decodeString(ekoTransId);
                }
                logger.info("eko TransId:" + ekoTransId);



            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidResendRefundTransactionRequest(bcoMobile, bcoPin, transId, ekoTransId)){
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.resendRefundOTP(bcoMobile, transId, ekoTransId);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

   
 public ActionForward refundTransaction(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance refund transaction --##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;
        String bcoPin = null;
        String transId = null;
        String ekoTransId = null;
        String otp=null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                System.out.println(map);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(EKORemittanceConstants.BCO_PIN);
                bcoPin = Base64Coder.decodeString(bcoPin);
                transId = map.get("TRANSID");
                if (transId != null) {
                    transId = Base64Coder.decodeString(transId);
                }
                logger.info("TransId:" + transId);

                ekoTransId = map.get("EKO_TRANSID");
                if (ekoTransId != null) {
                    ekoTransId = Base64Coder.decodeString(ekoTransId);
                }
                logger.info("eko TransId:" + ekoTransId);

                 otp = map.get("otp");
                if (otp != null) {
                    otp = Base64Coder.decodeString(otp);
                }

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceValidator ekoValidator = new EKORemittanceValidator();
            if (!ekoValidator.isValidRefundTransactionRequest(bcoMobile, bcoPin, transId, ekoTransId, otp)){
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoValidator.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            EKORemittanceProcessor processor = new EKORemittanceProcessor();
            finalResp = processor.refundTransaction(bcoMobile, transId, ekoTransId, otp);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
    public ActionForward getBankCodes(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(EKORemittanceAction.class);
        logger.info("##############-- EKO Remittance Bank codes--##############");
        PrintWriter out = null;
        String finalResp = "";
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String bcoMobile = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(EKORemittanceConstants.BCO_MOBILE);
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                logger.info("Bco Mobile:" + bcoMobile);



            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid input data");
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }

            EKORemittanceDao eDao = new EKORemittanceDao();
            String banks = eDao.getBanks();
            if (banks == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(eDao.getReason());
                finalResp = ekoForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }


            finalResp = "";
            finalResp += "<SUBK_GATEWAY>";
            finalResp += "<STATUS>00</STATUS>";
            finalResp += "<REASON>Success</REASON>";
            finalResp += "<BANK_CODES>" + banks + "</BANK_CODES>";
            finalResp += "</SUBK_GATEWAY>";
            out.println(finalResp);

            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process request");
            finalResp = ekoForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
}
