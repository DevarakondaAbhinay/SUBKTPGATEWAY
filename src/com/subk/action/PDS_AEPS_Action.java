/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.dao.HibernateDAO;
import com.subk.form.AEPS_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.MyException;
import com.subk.util.PDS_SB_AEPS_ReversalTransactionProcessor;
import com.subk.util.PDS_SB_AEPS_TransactionProcessor;
import com.subk.util.ParseInputStream;
import com.subk.util.TransactionProcessor;
import com.subk.validator.AEPS_ReversalValidator;
import com.subk.validator.AEPS_Validator;
import com.subk.validator.PDS_AEPS_BalanceEnquiry_Validator;
import com.subk.validator.PDS_AEPS_CashWithdrawal_Validator;
import com.subk.validator.PDS_AEPS_ReversalValidator;
import com.uniphore.forms.BCOLoginForm;
import java.util.HashMap;
import java.util.List;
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
public class PDS_AEPS_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
//    private Log log = new Log();
//    private Logger logger = log.getLogger(AEPS_Action.class);
    private Logger logger = Logger.getLogger(PDS_AEPS_Action.class);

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
//        logger = log.getLogger(AEPS_Action.class);
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";
        String srcAadhaarNo = "0";
        String dstAadhaarNo = "0";

        String srcIINNo = "0";
        String dstIINNo = "0";

        String srcCustName = "";

        String transAmount = "0";
        String cusPin = "";
        String fingerPrint = "";
        String skey = "";
        String expDate = "";
        String hmac = "";
        String transDateTime = "";
        String posMode = null;
        HibernateDAO hDao = null;
        String mti;
        String errorCode;

        logger.info("####################### PDS AEPS  Transaction #######################");

        AEPS_TransactionForm aepsForm = (AEPS_TransactionForm) form;
        try {
            try {
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
                logger.debug("Input Content:" + map);
                aepsForm.initializeParameters(map);
                bcoMobile = aepsForm.getBcoMobile();
                bcoPin = aepsForm.getBcoPin();
                channel = aepsForm.getChannel();
                authType = aepsForm.getAuthType();
                serviceType = aepsForm.getServiceType();
                aepsForm.setTransType(serviceType);
                srcAadhaarNo = aepsForm.getSrcAadhaarNo();
                dstAadhaarNo = aepsForm.getDstAadhaarNo();
                transAmount = aepsForm.getTransAMT();
                cusPin = aepsForm.getSrcCUSPIN();
                skey = aepsForm.getSessionKey();
                fingerPrint = aepsForm.getFingerPrint();
                expDate = aepsForm.getPublicKeyExpDate();
                hmac = aepsForm.getHmac();
                transDateTime = aepsForm.getTransDatetime();
                srcIINNo = aepsForm.getSrcIINNo();
                dstIINNo = aepsForm.getDstIINNo();
                srcCustName = aepsForm.getCusName();
                posMode = aepsForm.getPosMode();
                mti = aepsForm.getMti();


                logger.info("bcoMobile" + bcoMobile);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.debug("Src Aadhaar" + srcAadhaarNo);
                logger.debug("dst Aadhaar" + dstAadhaarNo);
                logger.info("Src IIN" + srcIINNo);
                logger.info("dst IIN" + dstIINNo);
                logger.info("transAmount" + transAmount);
                logger.info("expDate" + expDate);
                logger.info("transDateTime" + transDateTime);
                logger.info("srcCustName" + srcCustName);
                logger.info("posMode" + posMode);
                logger.info("expDate" + expDate);
                logger.info("terminalid:" + aepsForm.getTerminalId());
                logger.info("Device Id:" + aepsForm.getDeviceId());
                logger.info("MTI:" + mti);
                logger.info("NIC RRN:" + aepsForm.getRrn());
                logger.info("NIC STAN:" + aepsForm.getStan());

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                aepsForm.setStatus("K1");
                aepsForm.setReason("Invalid request data");
                return mapping.findForward(RESPONSE);
            }

            //To avoid null value validations
//            aepsForm.setSrcCUSMob("0");
//            aepsForm.setDstCUSMob("0");

//            if (bcoMobile == null || bcoPin == null || serviceType == null || srcAadhaarNo == null || srcIINNo == null
//                    || fingerPrint == null || skey == null || expDate == null || hmac == null || transDateTime == null || posMode == null) {
//                aepsForm.setStatus("S5");
//                aepsForm.setReason("Pass all input parameters");
//                return mapping.findForward(RESPONSE);
//            }

            if (srcAadhaarNo == null) {
                aepsForm.setStatus("K2");
                aepsForm.setReason("Invalid Customer Aadhaar No.");
                return mapping.findForward(RESPONSE);
            }


            logger.info("Sessions in static:" + StaticClass.UIDMAP);
            if (StaticClass.UIDMAP.put(srcAadhaarNo, Thread.currentThread()) != null) {
                logger.info("Duplicate request");
                Thread.sleep(30000);
                aepsForm.setStatus("K3");
                aepsForm.setReason("Transaction is in process");
                StaticClass.UIDMAP.remove(srcAadhaarNo);
                return mapping.findForward(RESPONSE);
            }



            if (serviceType == null) {
                aepsForm.setStatus("K4");
                aepsForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (serviceType.equalsIgnoreCase(Constants.PDS_AEPS_CASHWITHDRAWAL)) {
                logger.info("PDS AEPS Cash Withdrawal");
                aepsForm.setTransType("Cash Withdrawal");
                if (mti.equalsIgnoreCase("1200")) {
                    AEPS_Validator validator = new PDS_AEPS_CashWithdrawal_Validator(aepsForm);
                    if (!validator.isValid()) {
                        aepsForm.setStatus("K1");
                        errorCode = ((PDS_AEPS_CashWithdrawal_Validator) validator).getErrorCode();
                        if (errorCode != null) {
                            aepsForm.setStatus(errorCode);
                        }
                        aepsForm.setReason(validator.getReason());
                        return mapping.findForward(RESPONSE);
                    }
                } else if (mti.equalsIgnoreCase("420") || mti.equalsIgnoreCase("0420")) {
                    AEPS_ReversalValidator validator = new PDS_AEPS_ReversalValidator(aepsForm);
                    if (!validator.isValid()) {
                        aepsForm.setStatus("K1");
                        errorCode = ((PDS_AEPS_ReversalValidator) validator).getErrorCode();
                        if (errorCode != null) {
                            aepsForm.setStatus(errorCode);
                        }
                        aepsForm.setReason(validator.getReason());
                        return mapping.findForward(RESPONSE);
                    }

                }
            } else if (serviceType.equalsIgnoreCase(Constants.PDS_AEPS_BALANCEENQUIRY)) {
                logger.info("Balance Enquiry");
                aepsForm.setTransType("Balance Enquiry");
                AEPS_Validator validator = new PDS_AEPS_BalanceEnquiry_Validator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            } else {
                logger.info("Invalid service type");
                aepsForm.setStatus("K5");
                aepsForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }

            String bcoBank = aepsForm.getBcoBank();
            logger.info("BCO bank:" + bcoBank);

            TransactionProcessor transProcessor = null;
            if (bcoBank == null) {
                aepsForm.setStatus("K7");
                aepsForm.setReason("Invalid Agent bank");
                return mapping.findForward(RESPONSE);
            } else if (bcoBank.equalsIgnoreCase("SB")) {
                logger.info("PDS SB AEPS  Transaction ");


                if (mti.equalsIgnoreCase("1200")) {
                    transProcessor = new PDS_SB_AEPS_TransactionProcessor(aepsForm);
                } else if (mti.equalsIgnoreCase("420") || mti.equalsIgnoreCase("0420")) {
                    transProcessor = new PDS_SB_AEPS_ReversalTransactionProcessor(aepsForm);
                } else {
                    aepsForm.setStatus("K8");
                    aepsForm.setReason("Invalid MTI");
                    return mapping.findForward(RESPONSE);
                }
            } else {
                aepsForm.setStatus("K7");
                aepsForm.setReason("Invalid Agent bank");
                return mapping.findForward(RESPONSE);
            }

            String respCode = aepsForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            aepsForm.setStatus("RK");
            aepsForm.setReason("Unable to process the request");
            return mapping.findForward(RESPONSE);
        } finally {
            try {
                logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
                StaticClass.UIDMAP.remove(srcAadhaarNo);
                logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }
            logger.info("Final Response Status:" + aepsForm.getStatus());
            logger.info("Final Response Reason:" + aepsForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
