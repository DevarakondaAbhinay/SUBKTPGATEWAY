/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.encryption.SB_FIG_EncData;
import com.subk.form.FIG_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.EBT_SB_FIG_TransactionProcessor;
import com.subk.util.SB_FIG_TransactionProcessor;
import com.subk.util.ParseInputStream;
import com.subk.util.TransactionProcessor;
import com.subk.validator.CashDeposit_Validator;
import com.subk.validator.EbtValidator;
import com.subk.validator.FIG_BalanceEnquiry_Validator;
import com.subk.validator.FIG_CashDeposit_Validator;
import com.subk.validator.FIG_CashWithdrawal_Validator;
import com.subk.validator.FIG_FundTransfer_Validator;
import com.subk.validator.FIG_Ministatement_Validator;
import com.uniphore.base64Coder.Base64Coder;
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
public class SB_FIG_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    private Log log = new Log();
    private Logger logger = log.getLogger(SB_FIG_Action.class);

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
        logger = log.getLogger(SB_FIG_Action.class);
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";
        String cusMobile = "0";
        String dstMobile = "0";
        String transAmount = "0";
        String cusPin = "";
        String fingerPrint = "";
        String skey = "";
        String expDate = "";
        logger.info("####################### SB FIG  Transaction #######################");

        FIG_TransactionForm figForm = (FIG_TransactionForm) form;
        try {
            try {
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
//                logger.info("Input Content:" + map);
                figForm.initializeParameters(map);
                bcoMobile = figForm.getBcoMobile();
                bcoPin = figForm.getBcoPin();
                channel = figForm.getChannel();
                authType = figForm.getAuthType();
                serviceType = figForm.getServiceType();
                figForm.setTransType(serviceType);
                cusMobile = figForm.getSrcCUSMob();
                dstMobile = figForm.getDstCUSMob();
                transAmount = figForm.getTransAMT();
                cusPin = figForm.getSrcCUSPIN();
                skey = figForm.getSessionKey();
                fingerPrint = figForm.getFingerPrint();
                expDate = figForm.getPublicKeyExpDate();
                logger.info("bcoMobile" + bcoMobile);
//                logger.info("bcoPin" + bcoPin);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.info("CusMobile" + cusMobile);
                logger.info("dstMobile" + dstMobile);
                logger.info("transAmount" + transAmount);
//                logger.info("Cus PIN" + cusPin);
//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                System.out.println("fingerPrint:" + (fingerPrint));


                if (map.get("MOBILE_TYPE") != null) {
                    String build = Base64Coder.decodeString(map.get("MOBILE_TYPE").toString());
                    if (build != null && build.equalsIgnoreCase("Nokia")) {
                        SB_FIG_EncData encData = SB_FIG_EncData.getInstatnce();
                        encData.encData(figForm);
                    }
                    skey = figForm.getSessionKey();
                    fingerPrint = figForm.getFingerPrint();
                    expDate = figForm.getPublicKeyExpDate();
                }
//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);




            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                figForm.setStatus("S5");
                figForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }

            try {
                logger.info("Sessions in static:" + StaticClass.UIDMAP);
                if (StaticClass.UIDMAP.put(cusMobile, figForm) != null) {
                    logger.info("Duplicate request");
                    Thread.sleep(30000);
                    figForm.setStatus("S5");
                    figForm.setReason("Transaction is in process");
                    StaticClass.UIDMAP.remove(cusMobile);
                    return mapping.findForward(RESPONSE);
                }
            } catch (Exception e) {
                logger.equals("Exception while checking static table:" + e.getMessage());
            }


            if (serviceType == null) {
                figForm.setStatus("S5");
                figForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHDEPOSIT)) {

                logger.info("Cash Deposit");
                figForm.setTransType("Cash Deposit");
                CashDeposit_Validator validator = new FIG_CashDeposit_Validator(figForm);
                if (!validator.isValid()) {
                    figForm.setStatus("S5");
                    figForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                figForm.setFloatChecking(validator.getFloatChecking());
            } else if (serviceType.equalsIgnoreCase(Constants.SB_FIG_CASHWITHDRAWAL)) {
                logger.info("Cash Withdrawal");
                figForm.setTransType("Cash Withdrawal");

                EbtValidator ebtValidator = new EbtValidator();
                if (ebtValidator.isEbtEnabledCustomer(cusMobile) && ebtValidator.isCustomerHaveEbtAmt(cusMobile)) {
                    if (!ebtValidator.validateDetails(bcoMobile, bcoPin, cusMobile, transAmount)) {
                        figForm.setStatus("S5");
                        figForm.setReason(ebtValidator.getReason());
                        return mapping.findForward(RESPONSE);
                    } else {
                        logger.info("EBT Transaction......");
                        figForm.setServiceType(Constants.EBT_Type);
                        TransactionProcessor transProcessor = new EBT_SB_FIG_TransactionProcessor(figForm);
                        figForm.setServiceType(Constants.SB_FIG_CASHWITHDRAWAL);
                        String respCode = figForm.getStatus();
                        logger.info("EBT Response Code:" + respCode);
                        return mapping.findForward(RESPONSE);
                    }

                }


                FIG_CashWithdrawal_Validator validator = new FIG_CashWithdrawal_Validator(figForm);
                if (!validator.isValid()) {
                    figForm.setStatus("S5");
                    figForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                figForm.setFloatChecking(validator.getFloatChecking());
            } else if (serviceType.equalsIgnoreCase(Constants.SB_FIG_FUNDTRANSFER)) {
                logger.info("Fund transfer");
                figForm.setTransType("Fund transfer");
                FIG_FundTransfer_Validator validator = new FIG_FundTransfer_Validator(figForm);
                if (!validator.isValid()) {
                    logger.info("Validations failed:" + validator.getReason());
                    figForm.setStatus("S5");
                    figForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            } else if (serviceType.equalsIgnoreCase(Constants.SB_FIG_BALANCEENQUIRY)) {
                logger.info("Balance Enquiry");
                figForm.setTransType("Balance Enquiry");





                FIG_BalanceEnquiry_Validator validator = new FIG_BalanceEnquiry_Validator(figForm);
                if (!validator.isValid()) {
                    figForm.setStatus("S5");
                    figForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                logger.info("checking last ebt txn finished or not");
                if (!(new EbtValidator()).isLastEBTTxnFinished(cusMobile)) {
                    figForm.setStatus("S5");
                    figForm.setReason("Last EBT transaction is Inprocess");
                    return mapping.findForward(RESPONSE);
                }
            } else if (serviceType.equalsIgnoreCase(Constants.SB_FIG_MINISTATEMENT)) {
                logger.info("Ministatement");
                figForm.setTransType("Ministatement");
                FIG_Ministatement_Validator validator = new FIG_Ministatement_Validator(figForm);
                if (!validator.isValid()) {
                    figForm.setStatus("S5");
                    figForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                logger.info("checking last ebt txn finished or not");
                if (!(new EbtValidator()).isLastEBTTxnFinished(cusMobile)) {
                    figForm.setStatus("S5");
                    figForm.setReason("Last EBT transaction is Inprocess");
                    return mapping.findForward(RESPONSE);
                }
            } else {
                logger.info("Invalid service type");
                figForm.setStatus("S5");
                figForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }
            TransactionProcessor transProcessor = new SB_FIG_TransactionProcessor(figForm);
            String respCode = figForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            figForm.setStatus("S5");
            figForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
            StaticClass.UIDMAP.remove(cusMobile);
            logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            logger.info("Final Response Status:" + figForm.getStatus());
            logger.info("Final Response Reason:" + figForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
