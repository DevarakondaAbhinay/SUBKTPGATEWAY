/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.RUPAYDao;
import com.subk.dao.TransactionDao;
import com.subk.form.RUPAY_TransactionForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.MCAB_RUPAY_KeyExchange_TransactionProcessor;
import com.subk.util.ParseInputStream;
import com.subk.util.SB_RUPAY_KeyExchange_TransactionProcessor;
import com.subk.util.TransactionProcessor;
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
public class RUPAY_keyExchange_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
//    private Log log = new Log();
//    private Logger logger = log.getLogger(AEPS_Action.class);
    private Logger logger = Logger.getLogger(RUPAY_keyExchange_Action.class);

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
        String transDateTime = "";

        TransactionDao transDao = null;
        RUPAYDao rupayDao = null;



        logger.info("#######################  RUPAY Keyexchange Transaction #######################");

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
                transDateTime = rupayForm.getTransDatetime();
                logger.info("bcoMobile" + bcoMobile);
//                logger.info("bcoPin" + bcoPin);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.info("transDateTime" + transDateTime);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                rupayForm.setStatus("S5");
                rupayForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }



            if (bcoMobile == null || bcoPin == null || serviceType == null) {
                rupayForm.setStatus("S5");
                rupayForm.setReason("Pass all input parameters");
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




            int bcoId = transDao.getBcoId(bcoMobile);
            rupayForm.setBcoID(String.valueOf(bcoId));
            rupayForm.setTransAMT("0");

            TransactionProcessor transProcessor = null;


            if (bcoBank == null) {
                rupayForm.setStatus("S5");
                rupayForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            } else if (bcoBank.equalsIgnoreCase("SB")) {
                logger.info("SB key exchange");
                transProcessor = new SB_RUPAY_KeyExchange_TransactionProcessor(rupayForm);

            } else if (bcoBank.equalsIgnoreCase("MCAB")) {
                logger.info("MCAB key exchange");
                transProcessor = new MCAB_RUPAY_KeyExchange_TransactionProcessor(rupayForm);

            } else {
                rupayForm.setStatus("S5");
                rupayForm.setReason("Key Exchange is not supported for this bank");
                return mapping.findForward(RESPONSE);

            }



            String status = rupayForm.getStatus();

            String transDatetime = DateTimeUtil.getDateTime();
            if (status != null && status.equalsIgnoreCase("00")) {
                rupayDao = new RUPAYDao();
                rupayDao.updateKeyExchangeDatetime(bcoId, transDatetime);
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

            if (transDao != null) {
                transDao.closeDBConnections();
            }
            if (rupayDao != null) {
                rupayDao.closeDBConnections();
            }


            logger.info("Final Response Status:" + rupayForm.getStatus());
            logger.info("Final Response Reason:" + rupayForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
