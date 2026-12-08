/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.dao.TransactionDao;
import com.subk.form.FI_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.KMB_FI_TransactionProcessor;
import com.subk.util.ParseInputStream;
import com.subk.util.TransactionProcessor;
import com.subk.validator.BalanceEnquiry_Validator;
import com.subk.validator.CashDeposit_Validator;
import com.subk.validator.CashWithdrawal_Validator;
import com.subk.validator.EbtValidator;
import com.subk.validator.FundTransfer_Validator;
import com.subk.validator.Ministatement_Validator;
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
public class FI_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    private Log log = new Log();
    private Logger logger = log.getLogger(FI_Action.class);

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
        logger = log.getLogger(FI_Action.class);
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
        boolean isEBT = false;
        logger.info("####################### FI  Transaction #######################");

        FI_TransactionForm fiForm = (FI_TransactionForm) form;
        try {
            try {
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
//                logger.info("Input Content:" + map);
                fiForm.initializeParameters(map);
                bcoMobile = fiForm.getBcoMobile();
                bcoPin = fiForm.getBcoPin();
                channel = fiForm.getChannel();
                authType = fiForm.getAuthType();
                serviceType = fiForm.getServiceType();
                fiForm.setTransType(serviceType);
                cusMobile = fiForm.getSrcCUSMob();
                dstMobile = fiForm.getDstCUSMob();
                transAmount = fiForm.getTransAMT();
                cusPin = fiForm.getSrcCUSPIN();
//                skey = fiForm.getSessionKey();
                fingerPrint = fiForm.getFingerPrint();
//                expDate = fiForm.getPublicKeyExpDate();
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
//                logger.info("expDate" + expDate);
//                System.out.println("fingerPrint:" + (fingerPrint));


//                logger.info("skey" + skey);
//                logger.info("expDate" + expDate);




            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                fiForm.setStatus("S5");
                fiForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }

            try {
                logger.info("Sessions in static:" + StaticClass.UIDMAP);
                if (StaticClass.UIDMAP.put(cusMobile, fiForm) != null) {
                    logger.info("Duplicate request");
                    Thread.sleep(30000);
                    fiForm.setStatus("S5");
                    fiForm.setReason("Transaction is in process");
                    StaticClass.UIDMAP.remove(cusMobile);
                    return mapping.findForward(RESPONSE);
                }
            } catch (Exception e) {
                logger.equals("Exception while checking static table:" + e.getMessage());
            }


            if (serviceType == null) {
                fiForm.setStatus("S5");
                fiForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (serviceType.equalsIgnoreCase(Constants.deposit_Type)) {

                logger.info("Cash Deposit");
                fiForm.setTransType("Cash Deposit");
                CashDeposit_Validator validator = new CashDeposit_Validator(fiForm);
                if (!validator.isValid()) {
                    fiForm.setStatus("S5");
                    fiForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            } else if (serviceType.equalsIgnoreCase(Constants.withdrawal_Type)) {
                logger.info("Cash Withdrawal");
                fiForm.setTransType("Cash Withdrawal");

                EbtValidator ebtValidator = new EbtValidator();
                if (ebtValidator.isEbtEnabledCustomer(cusMobile) && ebtValidator.isCustomerHaveEbtAmt(cusMobile)) {
                    if (!ebtValidator.validateDetails(bcoMobile, bcoPin, cusMobile, transAmount)) {
                        fiForm.setStatus("S5");
                        fiForm.setReason(ebtValidator.getReason());
                        return mapping.findForward(RESPONSE);
                    } else {
                        isEBT = true;
                        fiForm.setEBT(true);
                    }

                } else {
                    CashWithdrawal_Validator validator = new CashWithdrawal_Validator(fiForm);
                    if (!validator.isValid()) {
                        fiForm.setStatus("S5");
                        fiForm.setReason(validator.getReason());
                        return mapping.findForward(RESPONSE);
                    }
                }
            } else if (serviceType.equalsIgnoreCase(Constants.fundTransfer_Type)) {
                logger.info("Fund transfer");
                fiForm.setTransType("Fund transfer");
                FundTransfer_Validator validator = new FundTransfer_Validator(fiForm);
                if (!validator.isValid()) {
                    logger.info("Validations failed:" + validator.getReason());
                    fiForm.setStatus("S5");
                    fiForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            } else if (serviceType.equalsIgnoreCase(Constants.balanceEnquiry_Type)) {
                logger.info("Balance Enquiry");
                fiForm.setTransType("Balance Enquiry");

                BalanceEnquiry_Validator validator = new BalanceEnquiry_Validator(fiForm);
                if (!validator.isValid()) {
                    fiForm.setStatus("S5");
                    fiForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                logger.info("checking last ebt txn finished or not");
                if (!(new EbtValidator()).isLastEBTTxnFinished(cusMobile)) {
                    fiForm.setStatus("S5");
                    fiForm.setReason("Last EBT transaction is Inprocess");
                    return mapping.findForward(RESPONSE);
                }
            } else if (serviceType.equalsIgnoreCase(Constants.ministatement_Type)) {
                logger.info("Ministatement");
                fiForm.setTransType("Ministatement");
                Ministatement_Validator validator = new Ministatement_Validator(fiForm);
                if (!validator.isValid()) {
                    fiForm.setStatus("S5");
                    fiForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                logger.info("checking last ebt txn finished or not");
                if (!(new EbtValidator()).isLastEBTTxnFinished(cusMobile)) {
                    fiForm.setStatus("S5");
                    fiForm.setReason("Last EBT transaction is Inprocess");
                    return mapping.findForward(RESPONSE);
                }
            } else {
                logger.info("Invalid service type");
                fiForm.setStatus("S5");
                fiForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }


            String bcoBank = new TransactionDao().getBCOBank(bcoMobile);

            TransactionProcessor transProcessor = null;
            if (bcoBank == null) {
                fiForm.setStatus("S5");
                fiForm.setReason("BCO is not mapped to any bank");
                return mapping.findForward(RESPONSE);
            } else if (bcoBank.equalsIgnoreCase("ING")) {
                logger.info("ING  Transaction ");
                transProcessor = new KMB_FI_TransactionProcessor(fiForm);
            } else {
                fiForm.setStatus("S5");
                fiForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            }




            String respCode = fiForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            fiForm.setStatus("S5");
            fiForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
            StaticClass.UIDMAP.remove(cusMobile);
            logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            logger.info("Final Response Status:" + fiForm.getStatus());
            logger.info("Final Response Reason:" + fiForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
