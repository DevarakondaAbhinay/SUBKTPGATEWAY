/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.PioneerDao;
import com.subk.form.PioneerFarmerProfileForm;
import com.subk.form.PioneerSeedsOrderForm;
import com.subk.util.ParseInputStream;
import com.subk.validator.PioneerValidator;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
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
public class PioneerSeedsCommonAction extends DispatchAction {

    Logger logger = new Log().getLogger(PioneerSeedsCommonAction.class);
    public static final String RESPONSE = "response";

    public ActionForward getFarmerName(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        String bcoMobile = null;
        String bcoPin = null;
        String farmerMobile = null;
        String resp = null;
        PrintWriter out = null;
        PioneerDao pDao = null;
        logger.info("--- Farmer Name fetching ---");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);

                bcoMobile = Base64Coder.decodeString(reqData.get("BCO_MOBILE"));
                bcoPin = Base64Coder.decodeString(reqData.get("BCO_PIN"));
                farmerMobile = Base64Coder.decodeString(reqData.get("FARMER_MOBILE"));

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                resp = formResponse("S5", "Invalid input", "");
                out.print(resp);
                return mapping.findForward("");
            }
            logger.info("bcoMobile:" + bcoMobile);
            logger.info("farmerMobile:" + farmerMobile);


            if (bcoMobile == null || bcoPin == null || farmerMobile == null) {
                logger.info("Parameters missing");
                resp = formResponse("S5", "Parameters missing", "");
                out.print(resp);
                return mapping.findForward("");
            }

            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info(tValidator.getReason());
                resp = formResponse("S5", tValidator.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }

            pDao = new PioneerDao();
            PioneerFarmerProfileForm profileForm = pDao.fetchFarmerProfile(farmerMobile);
            if (profileForm == null) {
                logger.info("Farmer profile not found");
                resp = formResponse("S5", "Farmer profile not found", "");
                out.print(resp);
                return mapping.findForward("");
            }

            resp = formResponse("00", "SUCCESS", profileForm.getFarmerName());
            out.print(resp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            resp = formResponse("S5", "Unable to process", "");
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
            logger.info("-------- END -------");
        }
    }

    public ActionForward getProductDetails(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        String resp = null;
        PrintWriter out = null;
        PioneerDao pDao = null;
        logger.info("---- Product Details ------");
        try {
            out = response.getWriter();
            pDao = new PioneerDao();
            String result = pDao.getproductsDetails();
            if (result == null) {
                logger.info("Farmer profile not found");
                resp = formResponse("S5", pDao.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }

            resp = formResponse("00", "SUCCESS", result);
            out.print(resp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            resp = formResponse("S5", "Unable to process", "");
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
            logger.info("------------- END --------");
        }
    }

    public ActionForward getFarmerPendingOrders(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        String bcoMobile = null;
        String bcoPin = null;
        String farmerMobile = null;
        String resp = null;
        PrintWriter out = null;
        PioneerDao pDao = null;
        logger.info("---- Farmer Pending Orders ------");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);

                bcoMobile = Base64Coder.decodeString(reqData.get("BCO_MOBILE"));
                bcoPin = Base64Coder.decodeString(reqData.get("BCO_PIN"));
                farmerMobile = Base64Coder.decodeString(reqData.get("FARMER_MOBILE"));

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                resp = formResponse("S5", "Invalid input", "");
                out.print(resp);
                return mapping.findForward("");
            }

            logger.info("bcoMobile:" + bcoMobile);

            if (bcoMobile == null || bcoPin == null) {
                logger.info("Parameters missing");
                resp = formResponse("S5", "Parameters missing", "");
                out.print(resp);
                return mapping.findForward("");
            }


            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info(tValidator.getReason());
                resp = formResponse("S5", tValidator.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }


            pDao = new PioneerDao();
            PioneerFarmerProfileForm profileForm = pDao.fetchFarmerProfile(farmerMobile);
            if (profileForm == null) {
                logger.info("Farmer profile not found");
                resp = formResponse("S5", "Farmer profile not found", "");
                out.print(resp);
                return mapping.findForward("");
            }



            pDao = new PioneerDao();



            String result = pDao.getPendingOrders(farmerMobile);
            if (result == null) {
                logger.info(pDao.getReason());
                resp = formResponse("S5", pDao.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }


//            resp = formResponse("00", "SUCCESS", result);
            resp = formResponse("00", "SUCCESS", result, profileForm.getFarmerName());

            out.print(resp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            resp = formResponse("S5", "Unable to process", "");
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
            logger.info("------------- END --------");
        }
    }

    public ActionForward getOrderStatus(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        String bcoMobile = null;
        String bcoPin = null;
        String transId = null;
        String resp = null;
        PrintWriter out = null;
        PioneerDao pDao = null;
        logger.info("------ OrderStatus  -------");

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);

                bcoMobile = Base64Coder.decodeString(reqData.get("BCO_MOBILE"));
                bcoPin = Base64Coder.decodeString(reqData.get("BCO_PIN"));
                transId = Base64Coder.decodeString(reqData.get("TRANS_ID"));

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                resp = formResponse("S5", "Invalid input", "");
                out.print(resp);
                return mapping.findForward("");
            }

            logger.info("bcoMobile:" + bcoMobile);
            if (bcoMobile == null || bcoPin == null) {
                logger.info("Parameters missing");
                resp = formResponse("S5", "Parameters missing", "");
                out.print(resp);
                return mapping.findForward("");
            }


            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info(tValidator.getReason());
                resp = formResponse("S5", tValidator.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }

            pDao = new PioneerDao();

            String rslt = pDao.getOrderdetails(Long.valueOf(transId));
            logger.info(rslt);

            if (rslt == null) {
                logger.info(pDao.getReason());
                resp = formResponse("S5", pDao.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }


            PioneerSeedsOrderForm orderForm = pDao.getOrderDetails(Long.valueOf(transId));
            PioneerFarmerProfileForm profile = pDao.fetchFarmerProfile(orderForm.getFarmerMobile());
            String farmerName = profile.getFarmerName();
           String bcoName= pDao.getBCOName(bcoMobile);
            resp = formResponse("00", "SUCCESS", rslt, farmerName+"|"+bcoName);
            out.print(resp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            resp = formResponse("S5", "Unable to process", "");
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
            logger.info("------------- END --------");
        }
    }

    public ActionForward getLast5Order(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        String bcoMobile = null;
        String bcoPin = null;
        String resp = null;
        PrintWriter out = null;
        PioneerDao pDao = null;
        logger.info("------ OrderStatus  -------");

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);

                bcoMobile = Base64Coder.decodeString(reqData.get("BCO_MOBILE"));
                bcoPin = Base64Coder.decodeString(reqData.get("BCO_PIN"));

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                resp = formResponse("S5", "Invalid input", "");
                out.print(resp);
                return mapping.findForward("");
            }

            logger.info("bcoMobile:" + bcoMobile);
            if (bcoMobile == null || bcoPin == null) {
                logger.info("Parameters missing");
                resp = formResponse("S5", "Parameters missing", "");
                out.print(resp);
                return mapping.findForward("");
            }


            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info(tValidator.getReason());
                resp = formResponse("S5", tValidator.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }

            pDao = new PioneerDao();
            int bcoId = pDao.getBcoId(bcoMobile);
            String rslt = pDao.getLast5Orderdetails(bcoId);
            logger.info(rslt);

            if (rslt == null) {
                logger.info(pDao.getReason());
                resp = formResponse("S5", pDao.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }

            resp = formResponse("00", "SUCCESS", rslt);
            out.print(resp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            resp = formResponse("S5", "Unable to process", "");
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
            logger.info("------------- END --------");
        }
    }

    public ActionForward couponValidate(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

//        String bcoMobile = null;
//        String bcoPin = null;
        String couponNo = null;
        String resp = null;
        PrintWriter out = null;
        PioneerDao pDao = null;
        logger.info("------ Coupon Validate  -------");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);

//                bcoMobile = Base64Coder.decodeString(reqData.get("BCO_MOBILE"));
//                bcoPin = Base64Coder.decodeString(reqData.get("BCO_PIN"));
                couponNo = Base64Coder.decodeString(reqData.get("COUPON_CODE"));

            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                resp = formResponse("S5", "Invalid input", "");
                out.print(resp);
                return mapping.findForward("");
            }

//            logger.info("bcoMobile:" + bcoMobile);
            logger.info("couponNo:" + couponNo);

//            if (bcoMobile == null || bcoPin == null || couponNo == null) {
//                logger.info("Parameters missing");
//                resp = formResponse("S5", "Parameters missing", "");
//                out.print(resp);
//                return mapping.findForward("");
//            }


//            TransactionValidator tValidator = new TransactionValidator();
//            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
//                logger.info(tValidator.getReason());
//                resp = formResponse("S5", tValidator.getReason(), "");
//                out.print(resp);
//                return mapping.findForward("");
//            }


            PioneerValidator pValidator = new PioneerValidator();
            if (!pValidator.isValidCoupon(couponNo)) {
                logger.info(pValidator.getReason());
                resp = formResponse("S5", pValidator.getReason(), "");
                out.print(resp);
                return mapping.findForward("");
            }

            resp = formResponse("00", "SUCCESS", "");
            out.print(resp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            resp = formResponse("S5", "Unable to process", "");
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
            logger.info("------------- END --------");
        }
    }

    private String formResponse(String status, String reason, String ext1) {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<EXT>" + ext1 + "</EXT>";
        resp += "</SUBK_GATEWAY>";
        logger.info("Resp:" + resp);
        return resp;

    }

    private String formResponse(String status, String reason, String ext1, String ext2) {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<EXT>" + ext1 + "</EXT>";
        resp += "<EXT2>" + ext2 + "</EXT2>";
        resp += "</SUBK_GATEWAY>";
        logger.info("Resp:" + resp);
        return resp;

    }
}
