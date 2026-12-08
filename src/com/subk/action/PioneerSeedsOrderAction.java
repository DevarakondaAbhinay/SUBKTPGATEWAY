/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.PioneerDao;
import com.subk.form.PioneerSeedsMasterForm;
import com.subk.form.PioneerSeedsOrderForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.util.PioneerConstants;
import com.subk.validator.PioneerOrderValidator;
import com.subk.validator.TransactionValidator;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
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
public class PioneerSeedsOrderAction extends Action {

    Logger logger = new Log().getLogger(PioneerSeedsOrderAction.class);
    public static final String RESPONSE = "response";

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        PioneerSeedsOrderForm orderForm = (PioneerSeedsOrderForm) form;
        logger.info("------ Pioneer seeds Order --------");
         PioneerDao pDao=null;
        try {
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);
//                orderForm = new PioneerSeedsOrderForm();
                orderForm.initProperites(reqData);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                orderForm.setStatus("S5");
                orderForm.setReason("Invalid input data");
                return mapping.findForward(RESPONSE);
            }
            
            
            
            logger.info("BcoMobile:"+orderForm.getBcoMobile());
            logger.info("FarmerMobile:"+orderForm.getFarmerMobile());
            logger.info("Product type:"+orderForm.getProductType());
            logger.info("Hybrid type:"+orderForm.getHybridType());
            logger.info("Order Quantity:"+orderForm.getOrderQuantity());
            logger.info("Total amout:"+orderForm.getTotalAmt());
            
            logger.info("Discount amout:"+orderForm.getDiscountAmount());
            logger.info("Coupon code:"+orderForm.getCouponCode());
            logger.info("TransType:"+orderForm.getTransType());
            
            
            
            
            
            if (orderForm.getBcoMobile() == null || orderForm.getBcoPin() == null || orderForm.getFarmerMobile() == null || orderForm.getProductType()==null || orderForm.getHybridType()==null || orderForm.getOrderQuantity()==null || orderForm.getTotalAmt()==null || orderForm.getTransType()==null) {
                logger.info("Parameters missing");
                orderForm.setStatus("S5");
                orderForm.setReason("Parameters missing");
                return mapping.findForward(RESPONSE);
            }
            
            
            if(orderForm.getTransType()==null || !(orderForm.getTransType().equalsIgnoreCase(Constants.PIONEERSEEDS_ORDER))){
                 logger.info("Invalid service");
                orderForm.setStatus("S5");
                orderForm.setReason("Invalid service");
                return mapping.findForward(RESPONSE);
            }
            
            TransactionValidator tVa=new TransactionValidator();
            if(!tVa.isValidBcoProfile(orderForm.getBcoMobile(), orderForm.getBcoPin())){
                logger.info(tVa.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(tVa.getReason());
                return mapping.findForward(RESPONSE);
            }
            
            
            
             pDao = new PioneerDao();
            
            PioneerOrderValidator regValidator = new PioneerOrderValidator();
            if (!regValidator.isValid(orderForm)) {
                logger.info("Reason:" + regValidator.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(regValidator.getReason());
                return mapping.findForward(RESPONSE);
            }
            

            int bcoId = pDao.getBcoId(orderForm.getBcoMobile());
            orderForm.setBcoID(bcoId);
           orderForm.setBcoName(pDao.getBCOName(orderForm.getBcoMobile()));
           orderForm.setFarmerName(pDao.fetchFarmerProfile(orderForm.getFarmerMobile()).getFarmerName());
           orderForm.setServiceProvider(PioneerConstants.SERVICE_PROVIDER_NAME);
            float orderAmt = orderForm.getTotalAmt();

            long transId = pDao.saveTransactionUpdatFloat(orderForm);
            logger.info("TransId:"+transId);
            if (transId == 0) {
                logger.info("Reason:" + pDao.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(pDao.getReason());
                return mapping.findForward(RESPONSE);
            }

            orderForm.setTransID(transId);
            
            PioneerSeedsMasterForm prodForm= pDao.getProductDetails(orderForm.getProductType(), orderForm.getHybridType());
            orderForm.setPricePerKg(prodForm.getPricePerKg().floatValue());
            
              if(orderForm.getCouponCode()==null){
                orderForm.setDiscountAmount(0f);
                orderForm.setDiscountAmtPerKg(0f);
              }else{
            orderForm.setDiscountAmtPerKg(prodForm.getDiscountAmtPerKg().floatValue());
              }
            orderForm.setDistributedQuantity(0f);
          
            
            SimpleDateFormat sdf=new SimpleDateFormat("yyyyMMddHHmmss");
           String date= sdf.format(new Date());
            logger.info(date);
            orderForm.setTransDatetime(date);

            boolean rslt = pDao.saveSeedsOrder(orderForm);
            logger.info("Saving order details:" + rslt);
            if (!rslt) {
                boolean txnUpdateFlag = pDao.updateTransactionStatus(transId, "Fail", pDao.getReason());
                logger.info("Trans status update:" + txnUpdateFlag);
                boolean floatReundFlag = pDao.refundFloat(bcoId, orderAmt, transId, Constants.INC_FLOAT_FLAG, pDao.getReason());
                logger.info("float Refund status:" + floatReundFlag);

                logger.info("Reason:" + pDao.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(pDao.getReason());
                return mapping.findForward(RESPONSE);
            }
            orderForm.setOrderStatus(PioneerConstants.ORDER_INIT_STATUS);
            
            orderForm.setStatus("00");
            orderForm.setReason("Success");

            return mapping.findForward(RESPONSE);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            orderForm.setStatus("S5");
            orderForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        }finally{
            if(pDao!=null)
                pDao.closeDBConnections();
            logger.info("-------  END -------- ");
        }
    }


    public ActionForward orderStatus(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
        PioneerSeedsOrderForm orderForm = (PioneerSeedsOrderForm) form;
        try {
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);
//                orderForm = new PioneerSeedsOrderForm();
                orderForm.initProperites(reqData);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                orderForm.setStatus("S5");
                orderForm.setReason("Invalid input data");
                return mapping.findForward(RESPONSE);
            }

             if (orderForm.getBcoMobile() == null || orderForm.getBcoPin() == null || orderForm.getFarmerMobile() == null) {
                logger.info("Parameters missing");
                orderForm.setStatus("S5");
                orderForm.setReason("Parameters missing");
                return mapping.findForward(RESPONSE);
            }

            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isValidBcoProfile(orderForm.getBcoMobile(), orderForm.getBcoPin())) {
                orderForm.setStatus("S5");
                orderForm.setReason(tValidator.getReason());
                return mapping.findForward(RESPONSE);
            }

            PioneerOrderValidator regValidator = new PioneerOrderValidator();
            if (!regValidator.isValid(orderForm)) {
                logger.info("Reason:" + regValidator.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(regValidator.getReason());
                return mapping.findForward(RESPONSE);
            }

            PioneerDao pDao = new PioneerDao();
            int bcoId = pDao.getBcoId(orderForm.getBcoMobile());
            float orderAmt = orderForm.getTotalAmt().floatValue();

            if (!tValidator.isBcoHaveValidFloat(bcoId, orderAmt, Constants.DEC_FLOAT_FLAG)) {
                logger.info("Reason:" + regValidator.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(regValidator.getReason());
                return mapping.findForward(RESPONSE);
            }




            long transId = pDao.saveTransactionUpdatFloat(orderForm);
            if (transId == 0) {
                logger.info("Reason:" + pDao.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(pDao.getReason());
                return mapping.findForward(RESPONSE);
            }

            orderForm.setTransID(transId);

            boolean rslt = pDao.saveSeedsOrder(orderForm);
            logger.info("Saving order details:" + rslt);
            if (!rslt) {
                boolean txnUpdateFlag = pDao.updateTransactionStatus(transId, "Fail", pDao.getReason());
                logger.info("Trans status update:" + txnUpdateFlag);
                boolean floatReundFlag = pDao.refundFloat(bcoId, orderAmt, transId, Constants.INC_FLOAT_FLAG, pDao.getReason());
                logger.info("float Refund status:" + floatReundFlag);

                logger.info("Reason:" + pDao.getReason());
                orderForm.setStatus("S5");
                orderForm.setReason(pDao.getReason());
                return mapping.findForward(RESPONSE);

            }



            orderForm.setStatus("00");
            orderForm.setReason("Success");

            return mapping.findForward(RESPONSE);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            orderForm.setStatus("00");
            orderForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        }
    }
}
