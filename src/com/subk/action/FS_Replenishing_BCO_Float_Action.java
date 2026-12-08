/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.FS_TransactionDao;
import com.subk.form.FS_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.FS_TransactionUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.FieldStaffValidator;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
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
public class FS_Replenishing_BCO_Float_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;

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
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(FS_Replenishing_BCO_Float_Action.class);
        logger.info("############## FieldStaff Replenishing BCO Float ##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        String imeiNumber = "";
        String bcoID = "";
        String transAmt = "";
        String serviceType = "";
        String simNo = "";


        FS_TransactionForm fstf = (FS_TransactionForm) form;
        FieldStaffValidator fieldStaffValidator = new FieldStaffValidator();

        try {
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
                fstf.initializeParameters(hm);
                fsID = fstf.getFsID();
                fsPin = fstf.getFsPin();
                imeiNumber = fstf.getImeiNo();
                bcoID = fstf.getBcoID();
                transAmt = fstf.getTransAmt();
                serviceType = fstf.getServcieType();
                simNo = fstf.getSimNo();
                logger.info("FieldStaff ID:" + fsID);
                logger.info("FieldStaff Pin:" + fsPin);
                logger.info("imeiNumber:" + imeiNumber);
                logger.info("SIM number:" + simNo);
                logger.info("bcoID:" + bcoID);
                logger.info("transAmt:" + transAmt);
                logger.info("serviceType:" + serviceType);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                return mapping.findForward(RESPONSE);
            }
            if (fsID == null || fsPin == null || imeiNumber == null || simNo == null || bcoID == null || transAmt == null || serviceType == null || transAmt == null) {
                status = "S5";
                reason = "Pass all input parameters";
                return mapping.findForward(RESPONSE);
            }

            if (!serviceType.equalsIgnoreCase(Constants.BCOFLOAT_REPLENISHMENT_Type)) {
                status = "S5";
                reason = "Invalid Service Type";
                return mapping.findForward(RESPONSE);
            }


            if (!fieldStaffValidator.validateFieldStaffProfile(fsID, fsPin, imeiNumber, simNo)) {
                status = fieldStaffValidator.getStatus();
                reason = fieldStaffValidator.getReason();
                return mapping.findForward(RESPONSE);
            }

            if (!fieldStaffValidator.validateBcoProfile(Integer.parseInt(bcoID))) {
                status = "S5";
                reason = fieldStaffValidator.getReason();
                return mapping.findForward(RESPONSE);
            }




            FS_TransactionUtil fstu = new FS_TransactionUtil();

            FS_TransactionDao fsDao = new FS_TransactionDao();
            try {
                SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                String unique = formatter.format(new java.sql.Timestamp(new Date().getTime()));
                logger.info("UCID:" + unique);
//                boolean resp = fsDao.storeTxnDetails(Integer.parseInt(fsID), Long.parseLong(bcoID), Float.parseFloat(transAmt), Constants.INC_FLOAT_FLAG, Constants.INC_FLOAT_FLAG, serviceType, unique);
                boolean resp = fsDao.storeTxnDetails(Integer.parseInt(fsID), Long.parseLong(bcoID), Float.parseFloat(transAmt), Constants.DEC_FLOAT_FLAG, Constants.INC_FLOAT_FLAG, serviceType, unique);
                
                if (resp && fsDao.getStatus().equalsIgnoreCase("00")) {
                    logger.info("Transaction is SUCCESS");
                    status = "00";
                    reason = "SUCCESS";
                    fstf.setTransID(fsDao.getTransID());
                    fstf.setTransDateTime(DateTimeUtil.getDateTime());
                    fstu.setFSDetails(fstf);
                    fstu.setBCODetails(fstf);

                    try {
                        fstu.sendSMS(fstf.getBcoMobile(), Integer.parseInt(bcoID), Constants.INC_FLOAT_FLAG, Float.parseFloat(transAmt), fstf.getBcoCurrentFloat());

                    } catch (Exception e) {
                        logger.error("Ex:"+e.getMessage());
                    }



                    return mapping.findForward(RESPONSE);
                } else {
                    status = "S5";
                    reason = fsDao.getReason();
                    logger.info("Transaction is failed");
                    logger.info("Status:" + status);
                    logger.info("Reason:" + reason);
                    return mapping.findForward(RESPONSE);
                }

            } catch (Exception e) {
                logger.error("Unable to process the transaction");
                logger.error("Unable to process the transaction");
                status = "S5";
                reason = "Unable to process transaction.";
                return mapping.findForward(RESPONSE);
            } finally {
                fsDao.closeDBConnections();
            }

        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            return mapping.findForward(RESPONSE);
        } finally {
            logger.info("Status:" + status);
            logger.info("Reason:" + reason);
            fstf.setStatus(status);
            fstf.setReason(reason);
            fieldStaffValidator.closeDBConnections();
            logger.info("Final Response:" + reason);
            logger.info("--------------End -------------");

        }
    }
}
