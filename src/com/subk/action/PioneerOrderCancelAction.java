/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.OTP_Dao;
import com.subk.dao.PioneerDao;
import com.subk.form.PioneerSeedsOrderForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.OTP_RequestHandler;
import com.subk.util.ParseInputStream;
import com.subk.util.PioneerConstants;
import com.subk.validator.PioneerOrderCancelValidator;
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
public class PioneerOrderCancelAction extends Action {

    Logger logger = new Log().getLogger(PioneerOrderCancelAction.class);
    public static final String RESPONSE = "response";

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        PioneerSeedsOrderForm cancelForm = (PioneerSeedsOrderForm) form;
        logger.info("----- Pioneer order cancellation ----------");
         PioneerDao pDao =null;
        try {
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);
//                orderForm = new PioneerSeedsOrderForm();
                cancelForm.initProperites(reqData);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                cancelForm.setStatus("S5");
                cancelForm.setReason("Invalid input data");
                return mapping.findForward(RESPONSE);
            }

            logger.info("Bco mobile:" + cancelForm.getBcoMobile());
            logger.info("Farmer mobile:" + cancelForm.getFarmerMobile());
            logger.info("OTP:" + cancelForm.getOtp());
            logger.info("SKEY:" + cancelForm.getSkey());
            logger.info("transId:" + cancelForm.getTransID());
            logger.info("transtype:" + cancelForm.getTransType());
            
            
            
           if (cancelForm.getBcoMobile() == null || cancelForm.getBcoPin() == null || cancelForm.getFarmerMobile() == null || cancelForm.getOtp() == null || cancelForm.getSkey() == null ||cancelForm.getTransType()==null) {
                logger.info("Parameters missing");
                cancelForm.setStatus("S5");
                cancelForm.setReason("Parameters missing");
                return mapping.findForward(RESPONSE);
            }

            if(!cancelForm.getTransType().equalsIgnoreCase(Constants.PIONEERSEEDS_CANCEL)){
                 logger.info("Invalid service type");
                cancelForm.setStatus("S5");
                cancelForm.setReason("Invalid service type");
                return mapping.findForward(RESPONSE);
            }

            TransactionValidator tValidator=new TransactionValidator();
            if(!tValidator.isValidBcoProfile(cancelForm.getBcoMobile(), cancelForm.getBcoPin())){
                 cancelForm.setStatus("S5");
                cancelForm.setReason(tValidator.getReason());
                return mapping.findForward(RESPONSE); 
            }
            
  

            OTP_RequestHandler otpReqhandler = new OTP_RequestHandler();
            boolean otpValFlag = otpReqhandler.otpValidation(cancelForm.getFarmerMobile(), cancelForm.getSkey(), cancelForm.getOtp());
            if (!otpValFlag) {
               
                cancelForm.setStatus("S5");
                cancelForm.setReason(otpReqhandler.getReason());
                return mapping.findForward(RESPONSE);
            } 


             pDao = new PioneerDao();
            PioneerOrderCancelValidator cancelValidator = new PioneerOrderCancelValidator();
            if (!cancelValidator.isValid(cancelForm)) {
                logger.info("Reason:" + cancelValidator.getReason());
                cancelForm.setStatus("S5");
                cancelForm.setReason(cancelValidator.getReason());
                return mapping.findForward(RESPONSE);
            }
            int bcoId = pDao.getBcoId(cancelForm.getBcoMobile());
            cancelForm.setBcoID(bcoId);
             long transId = cancelForm.getTransID();
            PioneerSeedsOrderForm sOrder = pDao.getOrderDetails(transId);
            
            if(!cancelForm.getFarmerMobile().equalsIgnoreCase(sOrder.getFarmerMobile())){
                logger.info("Ordered customer and Cancelling customer are not same");
                cancelForm.setStatus("S5");
                cancelForm.setReason("Ordered customer and Cancelling customer are not same");
                return mapping.findForward(RESPONSE);
            }
                    
            float orderQuantity = sOrder.getOrderQuantity();
            float distQuantity = sOrder.getDistributedQuantity();
            float pricePerKg = sOrder.getPricePerKg();
            float disPerKg = sOrder.getDiscountAmtPerKg();
            float pendingQuantity = orderQuantity - distQuantity;
            float refundAmt = pendingQuantity * (pricePerKg - disPerKg);

            if (!tValidator.isBcoHaveValidFloat(bcoId, refundAmt, Constants.INC_FLOAT_FLAG)) {
                logger.info("Reason:" + tValidator.getReason());
                cancelForm.setStatus("S5");
                cancelForm.setReason(tValidator.getReason());
                return mapping.findForward(RESPONSE);
            }

            cancelForm.setTotalAmt(refundAmt);
            cancelForm.setServiceProvider(PioneerConstants.SERVICE_PROVIDER_NAME);
            String remarks = "Customer cancelled order";
           
//            boolean rslt = pDao.refundFloat(bcoId, refundAmt, transId, Constants.INC_FLOAT_FLAG, remarks);
//            logger.info("Refund float status:" + rslt);
//            if (!rslt) {
//                logger.info("Reason:" + pDao.getReason());
//                cancelForm.setStatus("S5");
//                cancelForm.setReason(pDao.getReason());
//                return mapping.findForward(RESPONSE);
//            }

//            boolean updateFlag = pDao.updateTransactionStatus(transId, "Fail", remarks);
//            logger.info("Trans status update:" + updateFlag);
            
             long cancelTransID = pDao.saveTransactionCancelUpdatFloat(cancelForm);
            logger.info("cancel TransID:"+cancelTransID);
            if (cancelTransID == 0) {
                logger.info("Reason:" + pDao.getReason());
                cancelForm.setStatus("S5");
                cancelForm.setReason(pDao.getReason());
                return mapping.findForward(RESPONSE);
            }

//         boolean   updateFlag = pDao.updateOrderStatus(transId, PioneerConstants.ORDER_CANCEL_STATUS, remarks);
           boolean   updateFlag = pDao.updateOrderCancelStatus(transId, PioneerConstants.ORDER_CANCEL_STATUS, cancelTransID, DateTimeUtil.getDateTime(), pendingQuantity, refundAmt, remarks);
         logger.info("order status update:" + updateFlag);

            cancelForm.setStatus("00");
            cancelForm.setReason("Success");

            return mapping.findForward(RESPONSE);

        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + e.getMessage());
            cancelForm.setStatus("00");
            cancelForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        }finally{
            if(pDao!=null){
                pDao.closeDBConnections();
            }
           logger.info("---------- END -----------");
        }
    }
}
