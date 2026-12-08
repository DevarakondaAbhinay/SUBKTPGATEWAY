/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.core.PaypointMTprocessor;
import com.subk.form.PaypointMTBenificiaryForm;
import com.subk.form.PaypointMTForm;
import com.subk.util.ParseInputStream;
import com.subk.util.PaypointMTConstants;
import com.subk.validator.PaypointMTValidator;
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
public class PaypointMTAction extends DispatchAction {

    public ActionForward getCustomerStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT customer status --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }
                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }

                logger.info("Customer Mobile:" + cusMobile);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidCustomerStatusRequest(bcoMobile, bcoPin, cusMobile)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.getCustomerStatus(bcoMobile, cusMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward registerCustomer(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Register customer --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String cusTitle = null;
        String dob = null;
        String cusName = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }
                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }
                logger.info("Customer Mobile:" + cusMobile);
                cusTitle = map.get("Title");
                if (cusTitle != null) {
                    cusTitle = Base64Coder.decodeString(cusTitle);
                }
                logger.info("Customer title:" + cusTitle);

                cusName = map.get("CustomerName");
                if (cusName != null) {
                    cusName = Base64Coder.decodeString(cusName);
                }
                logger.info("Customer Name:" + cusName);
                dob = map.get("BirthDate");
                if (dob != null) {
                    dob = Base64Coder.decodeString(dob);
                }

                logger.info("Customer dob:" + dob);


            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidRegisterCustomerRequest(bcoMobile, bcoPin, cusMobile, cusTitle, cusName, dob)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.registerCustomer(bcoMobile, cusMobile, cusTitle, cusName, dob);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward verifyCustomerOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Verify customer OTP --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String verificationCode = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }
                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }

                logger.info("Customer Mobile:" + cusMobile);

                verificationCode = map.get("VerificationCode");
                if (verificationCode != null) {
                    verificationCode = Base64Coder.decodeString(verificationCode);
                }



            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidVerifyCustomerOTPRequest(bcoMobile, bcoPin, cusMobile, verificationCode)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.verifyCustomerOTP(bcoMobile, cusMobile, verificationCode);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward regenerateCustomerOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Regenerate customer OTP --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);
                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }
                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }

                logger.info("Customer Mobile:" + cusMobile);





            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidRegenerateCustomerOTPRequest(bcoMobile, bcoPin, cusMobile)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.regenerateCustomerOTP(bcoMobile, cusMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getBeneficiaryList(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Get Benificiary List --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
//        String bcoPin = null;
        String cusMobile = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);
//                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
//                if (bcoPin != null) {
//                    bcoPin = Base64Coder.decodeString(bcoPin);
//                }
                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }

                logger.info("Customer Mobile:" + cusMobile);


            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
//            PaypointMTValidator pValidator = new PaypointMTValidator();
//            if (!pValidator.isValidGetBeneficiaryListRequest(bcoMobile, bcoPin, cusMobile)) {
//                pForm.setStatus("S5");
//                pForm.setReason(pValidator.getReason());
//                finalResp = pForm.formTPResponse();
//                out.println(finalResp);
//                return mapping.findForward("");
//            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.getBeneficiaryList(bcoMobile, cusMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward activateDeactivateBeneficiary(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Activate Deactivate beneficiary  --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String benName = null;
        String benMobile = null;
        String benBankName = null;
        String benBankaccNo = null;
        String benIFSCCode = null;
        String benBranchName = null;
        String changeStatus = null;
        PaypointMTBenificiaryForm bForm = new PaypointMTBenificiaryForm();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);
                bForm.setBcoMobile(bcoMobile);
                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }

                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }
                logger.info("Customer Mobile:" + cusMobile);
                bForm.setCusMobileNo(cusMobile);

                benName = map.get(PaypointMTConstants.BeneficiaryName);
                if (benName != null) {
                    benName = Base64Coder.decodeString(benName);
                }
                logger.info("beneficiary Name:" + benName);
                bForm.setBenName(benName);

                benMobile = map.get(PaypointMTConstants.BeneficiaryMobile);
                if (benMobile != null) {
                    benMobile = Base64Coder.decodeString(benMobile);
                }
                logger.info("beneficiary Mobile:" + benMobile);
                bForm.setBenMobile(benMobile);

                benBankName = map.get(PaypointMTConstants.BeneficiaryBankName);
                if (benBankName != null) {
                    benBankName = Base64Coder.decodeString(benBankName);
                }
                logger.info("beneficiary Bank name:" + benBankName);
                bForm.setBenBankName(benBankName);

                benBankaccNo = map.get(PaypointMTConstants.BeneficiaryBankAccNo);
                if (benBankaccNo != null) {
                    benBankaccNo = Base64Coder.decodeString(benBankaccNo);
                }
                logger.info("beneficiary Bank Acc No:" + benBankaccNo);
                bForm.setBenBankAccNo(benBankaccNo);

                benIFSCCode = map.get(PaypointMTConstants.BeneficiaryIFSCCode);
                if (benIFSCCode != null) {
                    benIFSCCode = Base64Coder.decodeString(benIFSCCode);
                }
                logger.info("beneficiary Ifsc code:" + benIFSCCode);
                bForm.setBenIFSCCode(benIFSCCode);

                benBranchName = map.get(PaypointMTConstants.BeneficiaryBranchName);
                if (benBranchName != null) {
                    benBranchName = Base64Coder.decodeString(benBranchName);
                }
                logger.info("beneficiary branch:" + benBranchName);
                bForm.setBenBranchName(benBranchName);

                changeStatus = map.get(PaypointMTConstants.ChangeStatus);
                if (changeStatus != null) {
                    changeStatus = Base64Coder.decodeString(changeStatus);
                }
                logger.info("beneficiary branch:" + changeStatus);
                bForm.setChangeStatus(changeStatus);

                pForm.setBenificiaryForm(bForm);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidActivateDeactivateBeneficiaryRequest(bcoMobile, bcoPin, cusMobile, bForm)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.activateDeactivateBeneficiary(bForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getBankList(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Get Bank List --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;

        try {
            out = response.getWriter();
            ParseInputStream pis = new ParseInputStream();
            InputStream is = request.getInputStream();
            HashMap<String, String> map = pis.parseByDom(is);
            bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
            if (bcoMobile != null) {
                bcoMobile = Base64Coder.decodeString(bcoMobile);
            }
            logger.info("Bco Mobile:" + bcoMobile);


            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.getBankList(bcoMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward getIFSCCode(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Get IFSC code --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String bankName = null;
        String state = null;
        String city = null;
        String branch = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);

                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }

                bankName = map.get(PaypointMTConstants.BankName);
                if (bankName != null) {
                    bankName = Base64Coder.decodeString(bankName);
                }
                logger.info("Bank name:" + bankName);


                state = map.get(PaypointMTConstants.State);
                if (state != null) {
                    state = Base64Coder.decodeString(state);
                }
                logger.info("State:" + state);



                city = map.get(PaypointMTConstants.City);
                if (city != null) {
                    city = Base64Coder.decodeString(city);
                }
                logger.info("City:" + city);

                branch = map.get(PaypointMTConstants.Branch);
                if (branch != null) {
                    branch = Base64Coder.decodeString(branch);
                }
                logger.info("branch:" + branch);



            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidIFSCCodeRequest(bcoMobile, bcoPin, bankName, state, city, branch)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.getIFSCCode(bcoMobile, bankName, state, city, branch);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward submitPaymentDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Submit payment details  --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String tpin = null;
        String benName = null;
        String benMobile = null;
        String benBankName = null;
        String benBankaccNo = null;
        String benIFSCCode = null;
        String benBranchName = null;
        String changeStatus = null;
        String transAmount = null;
        String transMode = null;



        PaypointMTBenificiaryForm bForm = new PaypointMTBenificiaryForm();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);
                bForm.setBcoMobile(bcoMobile);
                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }

                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }
                logger.info("Customer Mobile:" + cusMobile);
                bForm.setCusMobileNo(cusMobile);


                transAmount = map.get(PaypointMTConstants.AMOUNT);
                if (transAmount != null) {
                    transAmount = Base64Coder.decodeString(transAmount);
                }
                logger.info("transAmount:" + transAmount);
                pForm.setAmount(cusMobile);

                transMode = map.get(PaypointMTConstants.TranMode);
                if (transMode != null) {
                    transMode = Base64Coder.decodeString(transMode);
                }
                logger.info("transMode:" + transMode);
                pForm.setTransMode(transMode);



                tpin = map.get(PaypointMTConstants.TPIN);
                if (tpin != null) {
                    tpin = Base64Coder.decodeString(tpin);
                }




                benName = map.get(PaypointMTConstants.BeneficiaryName);
                if (benName != null) {
                    benName = Base64Coder.decodeString(benName);
                }
                logger.info("beneficiary Name:" + benName);
                bForm.setBenName(benName);

                benMobile = map.get(PaypointMTConstants.BeneficiaryMobile);
                if (benMobile != null) {
                    benMobile = Base64Coder.decodeString(benMobile);
                }
                logger.info("beneficiary Mobile:" + benMobile);
                bForm.setBenMobile(benMobile);

                benBankName = map.get(PaypointMTConstants.BeneficiaryBankName);
                if (benBankName != null) {
                    benBankName = Base64Coder.decodeString(benBankName);
                }
                logger.info("beneficiary Bank name:" + benBankName);
                bForm.setBenBankName(benBankName);

                benBankaccNo = map.get(PaypointMTConstants.BeneficiaryBankAccNo);
                if (benBankaccNo != null) {
                    benBankaccNo = Base64Coder.decodeString(benBankaccNo);
                }
                logger.info("beneficiary Bank Acc No:" + benBankaccNo);
                bForm.setBenBankAccNo(benBankaccNo);

                benIFSCCode = map.get(PaypointMTConstants.BeneficiaryIFSCCode);
                if (benIFSCCode != null) {
                    benIFSCCode = Base64Coder.decodeString(benIFSCCode);
                }
                logger.info("beneficiary Ifsc code:" + benIFSCCode);
                bForm.setBenIFSCCode(benIFSCCode);

                benBranchName = map.get(PaypointMTConstants.BeneficiaryBranchName);
                if (benBranchName != null) {
                    benBranchName = Base64Coder.decodeString(benBranchName);
                }
                logger.info("beneficiary branch:" + benBranchName);
                bForm.setBenBranchName(benBranchName);



                pForm.setBenificiaryForm(bForm);

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidSubmitPaymentDetailsRequest(bcoMobile, bcoPin, cusMobile, tpin, transAmount, transMode, bForm)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.submitPaymentDetails(bcoMobile, cusMobile, tpin, transAmount, transMode, bForm);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }

    public ActionForward resetWalletPIN(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(PaypointMTAction.class);
        logger.info("##############-- PaypintMT Reset Wallet PIN --##############");
        PrintWriter out = null;
        String finalResp = "";
        PaypointMTForm pForm = new PaypointMTForm();
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;


        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();

                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                bcoMobile = map.get(PaypointMTConstants.BCO_MOBILE);
                if (bcoMobile != null) {
                    bcoMobile = Base64Coder.decodeString(bcoMobile);
                }
                logger.info("Bco Mobile:" + bcoMobile);

                bcoPin = map.get(PaypointMTConstants.BCO_PIN);
                if (bcoPin != null) {
                    bcoPin = Base64Coder.decodeString(bcoPin);
                }



                cusMobile = map.get(PaypointMTConstants.CUSMOBILE);
                if (cusMobile != null) {
                    cusMobile = Base64Coder.decodeString(cusMobile);
                }
                logger.info("Customer Mobile:" + cusMobile);




            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                pForm.setStatus("S5");
                pForm.setReason("Invalid input data");
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTValidator pValidator = new PaypointMTValidator();
            if (!pValidator.isValidResetWalletPinRequest(bcoMobile, bcoPin, cusMobile)) {
                pForm.setStatus("S5");
                pForm.setReason(pValidator.getReason());
                finalResp = pForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            PaypointMTprocessor processor = new PaypointMTprocessor();
            finalResp = processor.resetWalletPIN(bcoMobile, cusMobile);
            out.println(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process request");
            finalResp = pForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
}
