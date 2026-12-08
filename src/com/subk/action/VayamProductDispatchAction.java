/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.VayamProdDistributionDao;
import com.subk.form.VayamProdDistributionForm;
import com.subk.form.VayamProductForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.OTP_RequestHandler;
import com.subk.util.OTP_RequestHandler2;
import com.subk.util.ParseInputStream;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.TransactionValidator;
import com.subk.validator.VayamValidator;
import com.uniphore.forms.BCOLoginForm;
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
public class VayamProductDispatchAction extends DispatchAction {

    Logger logger = new Log().getLogger(VayamProductDispatchAction.class);

    public ActionForward initiateTxn(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        logger.info("############## Vayam products Txn initiation ##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        String imeiNumber = "";
        String bcoID = "";
        String transAmt = "";
        String serviceType = "";
        String simNo = "";
//        String otp = null;
        String skey = null;
        String result = null;
     

        VayamProdDistributionForm fstf = new VayamProdDistributionForm();
        VayamProdDistributionDao disDao = new VayamProdDistributionDao();
        PrintWriter out = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
                logger.info("Request:" + hm);
                fstf.initializeParameters(hm);
                fsID = fstf.getFsID();
                fsPin = fstf.getFsPin();
                imeiNumber = fstf.getImeiNo();
                bcoID = fstf.getBcoID();
                transAmt = fstf.getTransAmt();
                serviceType = fstf.getServcieType();
                simNo = fstf.getSimNo();
//                otp = fstf.getOtp();
                skey = fstf.getSkey();
                logger.info("FieldStaff ID:" + fsID);
                logger.info("imeiNumber:" + imeiNumber);
                logger.info("SIM number:" + simNo);
                logger.info("bcoID:" + bcoID);
                logger.info("transAmt:" + transAmt);
                logger.info("serviceType:" + serviceType);
//                logger.info("otp:" + otp);
                logger.info("skey:" + skey);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
//                return mapping.findForward(RESPONSE);
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            if (fsID == null || fsPin == null || bcoID == null || transAmt == null || serviceType == null || skey == null) {
                status = "S5";
                reason = "Pass all input parameters";
//                return mapping.findForward(RESPONSE);
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (!serviceType.equalsIgnoreCase(Constants.VAYAM_PRODUCTS_DISPATCH_Type)) {
                status = "S5";
                reason = "Invalid Service Type";
//                return mapping.findForward(RESPONSE);
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            FieldStaffValidator fieldStaffValidator = new FieldStaffValidator();
            if (!fieldStaffValidator.validateFieldStaffProfile(fsID, fsPin)) {
                status = fieldStaffValidator.getStatus();
                reason = fieldStaffValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

//            if (!fieldStaffValidator.validateBcoProfile(Integer.parseInt(bcoID))) {
//                status = "S5";
//                reason = fieldStaffValidator.getReason();
//                return mapping.findForward(RESPONSE);
//            }

            BCOProfileDao pDao = new BCOProfileDao();
            BCOLoginForm bcoProfile = pDao.getBcoProfile(Integer.parseInt(bcoID));
            if (bcoProfile == null) {
                reason = "Bco profile not found";
//               return false;
                result = formResponse("S5", reason);
                out.print(result);
                return mapping.findForward("");
            }


            TransactionValidator tvalidator = new TransactionValidator();
            boolean floatStatus = tvalidator.isBcoHaveValidFloat(Integer.valueOf(bcoID), Float.valueOf(transAmt), Constants.DEC_FLOAT_FLAG);
            if (!floatStatus) {
                reason = tvalidator.getReason();
                result = formResponse("S5", reason);
                out.print(result);
                return mapping.findForward("");
            }



            VayamValidator vayamValidator = new VayamValidator();
            if (!vayamValidator.isValidTotalTransAmount(fstf)) {
                status = "S5";
                reason = vayamValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }






            String bcoMobile = bcoProfile.getBcoMobile();
            String alternateNo = pDao.getAlternateContactNo(Integer.parseInt(bcoID));
            if (alternateNo == null || alternateNo.length() < 10) {
                reason = "Invalid BC alternate number";
                result = formResponse("S5", reason);
                out.print(result);
                return mapping.findForward("");
            }

            String prodQuan = "";
            VayamProductForm[] prods = fstf.getProducts();
            String pCode = null;
            VayamProductForm vForm = null;
            String prodName = null;
            float pr = 0;
            for (int i = 0; i < prods.length; i++) {
                pCode = prods[i].getProductCode();
                vForm = disDao.getProdDetails(pCode);
                prodName = vForm.getProductName();
                prodQuan += "product-" + prodName + ",quantity " +prods[i].getQuantity()  + ",";

            }
            
            String message = "Dear BCSA, you have ordered the " + prodQuan + "  worth of Rs " + transAmt + "/- . Please share this  OTP ?@ with the CRO for the delivery. Your float will be deducted accordingly.";

            logger.info("SMS message:"+message);

            OTP_RequestHandler2 otpHandler = new OTP_RequestHandler2();
            if (!otpHandler.otpGeneration(alternateNo, skey, serviceType, message)) {
                result = formResponse(otpHandler.getStatus(), otpHandler.getReason());
                out.print(result);
                return mapping.findForward("");
            }

            fstf.setStatus("Initiated");
            disDao = new VayamProdDistributionDao();
            boolean dbFlag = disDao.saveDistributionProducts(fstf);

            if (!dbFlag) {
                reason = disDao.getReason();
//                    disDao.updateTransactionStatus(transId, "Fail", reason);

                result = formResponse("S5", reason);
                out.print(result);
                return mapping.findForward("");
            }
            
            logger.info("Transaction initiation  is SUCCESS");
            status = "00";
            reason = "Sucessfully initiated transaction. Otp sent to BC";
            result = formResponse(status, reason, "");
            out.print(result);
            return mapping.findForward("");

        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.print(result);
            return mapping.findForward("");
        } finally {
            disDao.closeDBConnections();
            logger.info("Status:" + status);
            logger.info("Reason:" + reason);
            fstf.setStatus(status);
            fstf.setReason(reason);
            logger.info("Final Response:" + reason);
            logger.info("--------------End -------------");

        }
    }

    public ActionForward processTxn(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        logger.info("############## Vayam  Txn processing ##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        String imeiNumber = "";
        String bcoID = "";
        String transAmt = "";
        String serviceType = "";
        String simNo = "";
        String otp = null;
        String skey = null;
        String result = null;
        VayamProdDistributionForm fstf = new VayamProdDistributionForm();
        VayamProdDistributionDao disDao = new VayamProdDistributionDao();
        PrintWriter out = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
                logger.info("Request:" + hm);
                fstf.initializeParameters(hm);
                fsID = fstf.getFsID();
                fsPin = fstf.getFsPin();
                imeiNumber = fstf.getImeiNo();
                bcoID = fstf.getBcoID();
                transAmt = fstf.getTransAmt();
                serviceType = fstf.getServcieType();
                simNo = fstf.getSimNo();
                otp = fstf.getOtp();
                skey = fstf.getSkey();
                logger.info("FieldStaff ID:" + fsID);
                logger.info("imeiNumber:" + imeiNumber);
                logger.info("SIM number:" + simNo);
                logger.info("bcoID:" + bcoID);
                logger.info("transAmt:" + transAmt);
                logger.info("serviceType:" + serviceType);
                logger.info("otp:" + otp);
                logger.info("skey:" + skey);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
//                return mapping.findForward(RESPONSE);
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            if (fsID == null || fsPin == null || transAmt == null||bcoID==null || serviceType == null || otp == null || skey == null) {
                status = "S5";
                reason = "Pass all input parameters";
//                return mapping.findForward(RESPONSE);
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (!serviceType.equalsIgnoreCase(Constants.VAYAM_PRODUCTS_DISPATCH_Type)) {
                status = "S5";
                reason = "Invalid Service Type";
//                return mapping.findForward(RESPONSE);
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            FieldStaffValidator fieldStaffValidator = new FieldStaffValidator();
            if (!fieldStaffValidator.validateFieldStaffProfile(fsID, fsPin)) {
                status = fieldStaffValidator.getStatus();
                reason = fieldStaffValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

//            if (!fieldStaffValidator.validateBcoProfile(Integer.parseInt(bcoID))) {
//                status = "S5";
//                reason = fieldStaffValidator.getReason();
//                return mapping.findForward(RESPONSE);
//            }

            BCOProfileDao pDao = new BCOProfileDao();
            BCOLoginForm bcoProfile = pDao.getBcoProfile(Integer.parseInt(bcoID));
            if (bcoProfile == null) {
                reason = "Bco profile not found";
//               return false;
                result = formResponse("S5", reason);
                out.print(result);
                return mapping.findForward("");
            }

//            String bcoMobile = bcoProfile.getBcoMobile();
            String alternateNo=pDao.getAlternateContactNo(Integer.parseInt(bcoID));
            OTP_RequestHandler otpReqhandler = new OTP_RequestHandler();
            boolean otpValFlag = otpReqhandler.otpValidation(alternateNo, skey, otp);
            if (!otpValFlag) {
                status = "S5";
                reason = otpReqhandler.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            VayamProdDistributionForm disForm = disDao.getProdDistributionDetails(skey);

            if (disForm == null) {
                status = "S5";
                reason = disDao.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            VayamProductForm[] prodForms = disForm.getProducts();
            float totAmt = 0;
            String transStatus = null;
            boolean isInvalidTxn = false;
            for (int i = 0; i < prodForms.length; i++) {
                transStatus = prodForms[i].getTransStatus();
                if (!"Initiated".equalsIgnoreCase(transStatus)) {
                    isInvalidTxn = true;
                    break;
                } else {
                    totAmt += prodForms[i].getTotalAmt();
                }
            }

            if (isInvalidTxn) {
                status = "S5";
                logger.info("Invalid transaction status:" + transStatus);
                reason = "Invalid transaction.";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            float transAmount = Float.valueOf(transAmt);
            if (transAmount != totAmt) {
                status = "S5";
                logger.info("Transamount and total amount are not matched");
                reason = "Transamount and total amount are not matched";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }






            TransactionValidator tvalidator = new TransactionValidator();
            boolean floatStatus = tvalidator.isBcoHaveValidFloat(Integer.valueOf(bcoID), Float.valueOf(transAmt), Constants.DEC_FLOAT_FLAG);
            if (!floatStatus) {
                reason = tvalidator.getReason();
                result = formResponse("S5", reason);
                out.print(result);
                return mapping.findForward("");
            }






//            VayamValidator vayamValidator = new VayamValidator();
//            if (!vayamValidator.isValidTotalTransAmount(fstf)) {
//                status = "S5";
//                reason = vayamValidator.getReason();
//                result = formResponse(status, reason);
//                out.print(result);
//                return mapping.findForward("");
//            }


//            FS_TransactionUtil fstu = new FS_TransactionUtil();

//            FS_TransactionDao fsDao = new FS_TransactionDao();
            try {
                String unique = DateTimeUtil.getDateTimeMillisec();
                logger.info("UCID:" + unique);

                long transId = disDao.saveTxnDetails(serviceType, Integer.valueOf(fsID), Float.valueOf(transAmt), "SUCCESS", "VAYAM", Integer.valueOf(bcoID), "OTP", null, 0f);

                if (transId == 0) {
                    status = "S5";
                    reason = disDao.getReason();
                    logger.info("Transaction failed");
                    logger.info("Status:" + status);
                    logger.info("Reason:" + reason);
                    result = formResponse(status, reason);
                    out.print(result);
                    return mapping.findForward("");


                }


//                fstf.setTransID(transId + "");
                fstf.setStatus("Success");
                boolean dbFlag = false;
                disDao = new VayamProdDistributionDao();
//                boolean dbFlag = disDao.saveDistributionProducts(fstf);

//                if (!dbFlag) {
//                    reason = disDao.getReason();
//                    disDao.updateTransactionStatus(transId, "Fail", reason);
//
//                    result = formResponse("S5", reason);
//                    out.print(result);
//                    return mapping.findForward("");
//                }


                dbFlag = disDao.updateBcoFloat(Integer.valueOf(bcoID), Constants.DEC_FLOAT_FLAG, Float.valueOf(transAmt), transId, reason);
                if (!dbFlag) {
                    reason = disDao.getReason();
                    fstf.setStatus("Fail");
                    disDao.updateTransactionStatus(transId, "Fail", reason);
                    disDao.updateDistProds(skey, transId, "Fail", reason);

                    status = "S5";
                    logger.info("Transaction failed");
                    logger.info("Status:" + status);
                    logger.info("Reason:" + reason);
                    result = formResponse(status, reason);
                    out.print(result);
                    return mapping.findForward("");
                } else {
                    disDao.updateDistProds(skey, transId, "Success", null);
                }
                logger.info("Transaction is SUCCESS");
                status = "00";
                reason = "SUCCESS";
                result = formResponse(status, reason, transId + "");
                out.print(result);
                return mapping.findForward("");
            } catch (Exception e) {
                logger.error("Unable to process the transaction");
                logger.error("Unable to process the transaction");
                status = "S5";
                reason = "Unable to process transaction.";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.print(result);
            return mapping.findForward("");
        } finally {
            disDao.closeDBConnections();
            logger.info("Status:" + status);
            logger.info("Reason:" + reason);
            fstf.setStatus(status);
            fstf.setReason(reason);
            logger.info("Final Response:" + reason);
            logger.info("--------------End -------------");

        }

    }

    private String formResponse(String status, String reason) {
        String resp = "";
        resp += "<TP_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</TP_GATEWAY>";
        logger.info(resp);
        return resp;

    }

    private String formResponse(String status, String reason, String transId) {
        String resp = "";
        resp += "<TP_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<TRANSID>" + transId + "</TRANSID>";
        resp += "</TP_GATEWAY>";
        logger.info(resp);
        return resp;

    }
}
