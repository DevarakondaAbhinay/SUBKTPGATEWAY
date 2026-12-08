/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.dao.TransactionDao;
import com.subk.form.RUPAY_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.MCAB_RUPAY_TransactionProcessor;
import com.subk.util.ParseInputStream;
import com.subk.util.SB_RUPAY_TransactionProcessor;
import com.subk.util.TransactionProcessor;
import com.subk.validator.RUPAY_BalanceEnquiry_Validator;
import com.subk.validator.RUPAY_CashDeposit_Validator;
import com.subk.validator.RUPAY_CashWithdrawal_Validator;
import com.subk.validator.RUPAY_Ministatement_Validator;
import com.subk.validator.RUPAY_Validator;
import com.subk.validator.TransactionValidator;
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
public class RUPAY_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
//    private Log log = new Log();
//    private Logger logger = log.getLogger(AEPS_Action.class);
    private Logger logger = Logger.getLogger(RUPAY_Action.class);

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
        String srcCustName = "";
        String transAmount = "0";
        String cusPin = "";
        String transDateTime = "";
        String posMode = null;

        String track2 = null;
        String deviceSerialNo = null;
        String pinBlock = null;

        TransactionDao transDao = null;



        logger.info("#######################  RUPAY  Transaction #######################");

        RUPAY_TransactionForm rupayForm = (RUPAY_TransactionForm) form;
        try {
            try {
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
//                logger.info("Input Content:" + map);
                rupayForm.initializeParameters(map);
                bcoMobile = rupayForm.getBcoMobile();
                bcoPin = rupayForm.getBcoPin();
                channel = rupayForm.getChannel();
                authType = rupayForm.getAuthType();
                serviceType = rupayForm.getServiceType();
                rupayForm.setTransType(serviceType);
                transAmount = rupayForm.getTransAMT();
                cusPin = rupayForm.getSrcCUSPIN();
                transDateTime = rupayForm.getTransDatetime();
                srcCustName = rupayForm.getCusName();
//                posMode = rupayForm.getPosMode();

                track2 = rupayForm.getTrack2();
                deviceSerialNo = rupayForm.getDeviceSerialNo();
                pinBlock = rupayForm.getPinBlock();
                logger.info("bcoMobile" + bcoMobile);
//                logger.info("bcoPin" + bcoPin);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.info("transAmount" + transAmount);
//                logger.info("Cus PIN" + pinBlock);
                logger.info("transDateTime" + transDateTime);
                logger.info("srcCustName" + srcCustName);
                logger.info("track2:" + track2);
                logger.info("deviceSerialNo:" + deviceSerialNo);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                rupayForm.setStatus("S5");
                rupayForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }



            if (bcoMobile == null || bcoPin == null || serviceType == null || track2 == null || deviceSerialNo == null || pinBlock == null) {
                rupayForm.setStatus("S5");
                rupayForm.setReason("Pass all input parameters");
                return mapping.findForward(RESPONSE);
            }




            logger.info("Sessions in static:" + StaticClass.UIDMAP);
            if (StaticClass.UIDMAP.put(deviceSerialNo, track2) != null) {
                logger.info("Duplicate request");
                Thread.sleep(30000);
                rupayForm.setStatus("S5");
                rupayForm.setReason("Transaction is in process");
                StaticClass.UIDMAP.remove(deviceSerialNo);
                return mapping.findForward(RESPONSE);
            }


            TransactionValidator tvalidator = new TransactionValidator();
            if (!tvalidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info("Bco profile validation failed" + tvalidator.getReason());
                rupayForm.setStatus("S5");
                rupayForm.setReason(tvalidator.getReason());
                return mapping.findForward(RESPONSE);
            }


            transDao = new TransactionDao();
            String bcoBank = transDao.getBCOBank(bcoMobile);

            logger.info("BCO Bank:" + bcoBank);

            int bcoId = transDao.getBcoId(bcoMobile);
            rupayForm.setBcoID(String.valueOf(bcoId));
            rupayForm.setServicePro(bcoBank);
            rupayForm.setBankAssociated(bcoBank);


            if (serviceType.equalsIgnoreCase(Constants.RUPAY_CASHWITHDRAWAL)) {
                logger.info("Cash Withdrawal");
                RUPAY_Validator validator = new RUPAY_CashWithdrawal_Validator(rupayForm);
                if (!validator.isValid()) {
                    rupayForm.setStatus("S5");
                    rupayForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                rupayForm.setFloatChecking(validator.getFloatChecking());
            } else if (serviceType.equalsIgnoreCase(Constants.RUPAY_CASHDEPOSIT)) {
                logger.info("Cash Deposit");
                RUPAY_Validator validator = new RUPAY_CashDeposit_Validator(rupayForm);
                if (!validator.isValid()) {
                    rupayForm.setStatus("S5");
                    rupayForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                rupayForm.setFloatChecking(validator.getFloatChecking());
            } else if (serviceType.equalsIgnoreCase(Constants.RUPAY_BALANCEENQUIRY)) {
                logger.info("Balance Enquiry");
                RUPAY_Validator validator = new RUPAY_BalanceEnquiry_Validator(rupayForm);
                if (!validator.isValid()) {
                    rupayForm.setStatus("S5");
                    rupayForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            } else if (serviceType.equalsIgnoreCase(Constants.RUPAY_MINISTATEMENT)) {
                logger.info(" Ministatement ");
                RUPAY_Validator validator = new RUPAY_Ministatement_Validator(rupayForm);
                if (!validator.isValid()) {
                    rupayForm.setStatus("S5");
                    rupayForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            } else {
                logger.info("Invalid service type");
                rupayForm.setStatus("S5");
                rupayForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }




            String custCardNo = track2.substring(0, 16);


            custCardNo = custCardNo.substring(0, 6) + "******" + custCardNo.substring(12, 16);
            rupayForm.setCustCardNo(custCardNo);

            TransactionProcessor transProcessor = null;

            if (bcoBank == null) {
                rupayForm.setStatus("S5");
                rupayForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            } else if (bcoBank.equalsIgnoreCase("SB")) {
                transProcessor = new SB_RUPAY_TransactionProcessor(rupayForm);
            } else if (bcoBank.equalsIgnoreCase("MCAB")) {
                transProcessor = new MCAB_RUPAY_TransactionProcessor(rupayForm);
            } else {
                rupayForm.setStatus("S5");
                rupayForm.setReason("Rupay transaction are not supported for this bank");
                return mapping.findForward(RESPONSE);
            }


            String respCode = rupayForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            rupayForm.setStatus("S5");
            rupayForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            try {
                logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
                StaticClass.UIDMAP.remove(deviceSerialNo);
                logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }
            logger.info("Final Response Status:" + rupayForm.getStatus());
            logger.info("Final Response Reason:" + rupayForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
