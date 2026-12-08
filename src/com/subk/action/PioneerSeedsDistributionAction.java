/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.OTP_Dao;
import com.subk.dao.PioneerDao;
import com.subk.form.PioneerSeedsOrderForm;
import com.subk.util.OTP_RequestHandler;
import com.subk.util.ParseInputStream;
import com.subk.validator.OTP_Customer_Validator;
import com.subk.validator.PioneerDistributionValidator;
import com.subk.validator.TransactionValidator;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna
 */
public class PioneerSeedsDistributionAction extends Action {

    Logger logger = new Log().getLogger(PioneerSeedsDistributionAction.class);
    public static final String RESPONSE = "response";

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        logger.info("-------------Pioneer seeds distribution --------------------");
        PioneerSeedsOrderForm distributionForm = (PioneerSeedsOrderForm) form;
        PioneerDao pDao = null;
        try {
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);
//                orderForm = new PioneerSeedsOrderForm();
                distributionForm.initProperites(reqData);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                distributionForm.setStatus("S5");
                distributionForm.setReason("Invalid input data");
                return mapping.findForward(RESPONSE);
            }

            logger.info("bcoMobile:" + distributionForm.getBcoMobile());
            logger.info("farmer mobile:" + distributionForm.getFarmerMobile());
            logger.info("otp:" + distributionForm.getOtp());
            logger.info("skey:" + distributionForm.getSkey());
            logger.info("Distributing Quantity:" + distributionForm.getDistributedQuantity());

            if (distributionForm.getBcoMobile() == null || distributionForm.getBcoPin() == null || distributionForm.getFarmerMobile() == null || distributionForm.getOtp() == null || distributionForm.getSkey() == null || distributionForm.getDistributedQuantity() == null || distributionForm.getTransID() == null) {
                logger.info("Parameters missing");
                distributionForm.setStatus("S5");
                distributionForm.setReason("Parameters missing");
                return mapping.findForward(RESPONSE);
            }

            pDao = new PioneerDao();


            TransactionValidator tV = new TransactionValidator();
            if (!tV.isValidBcoProfile(distributionForm.getBcoMobile(), distributionForm.getBcoPin())) {
                logger.info("Reason:" + tV.getReason());
                distributionForm.setStatus("S5");
                distributionForm.setReason(tV.getReason());
                return mapping.findForward(RESPONSE);
            }

            PioneerDistributionValidator regValidator = new PioneerDistributionValidator();
            if (!regValidator.isValid(distributionForm)) {
                logger.info("Reason:" + regValidator.getReason());
                distributionForm.setStatus("S5");
                distributionForm.setReason(regValidator.getReason());
                return mapping.findForward(RESPONSE);
            }

            int bcoId = pDao.getBcoId(distributionForm.getBcoMobile());
            distributionForm.setBcoID(bcoId);




            OTP_RequestHandler otpReqhandler = new OTP_RequestHandler();
            boolean otpValFlag = otpReqhandler.otpValidation(distributionForm.getFarmerMobile(), distributionForm.getSkey(), distributionForm.getOtp());
            if (!otpValFlag) {
                distributionForm.setStatus("S5");
                distributionForm.setReason(otpReqhandler.getReason());
                return mapping.findForward(RESPONSE);
            }

            boolean updateFlag = pDao.updateDistributingQuanity(distributionForm.getTransID(), distributionForm.getDistributedQuantity());
            logger.info("Distribution update status:" + updateFlag);
            if (!updateFlag) {
                distributionForm.setStatus("S5");
                distributionForm.setReason(pDao.getReason());
                return mapping.findForward(RESPONSE);
            }



            PioneerSeedsOrderForm orderForm = pDao.getOrderDetails(distributionForm.getTransID());

            boolean rslt = pDao.saveDistribution(distributionForm.getTransID(), orderForm.getOrderQuantity(), distributionForm.getDistributedQuantity());
            logger.info("DistributeQuantity audit update:" + rslt);
            distributionForm.setOrderQuantity(orderForm.getOrderQuantity());
            distributionForm.setOrderStatus(orderForm.getOrderStatus());

            distributionForm.setStatus("00");
            distributionForm.setReason("Success");
            return mapping.findForward(RESPONSE);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            distributionForm.setStatus("00");
            distributionForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
            logger.info("-------------- END ----------");
        }
    }
}
