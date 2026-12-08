/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.NonWalletReplenishmentDao;
import com.subk.dao.NonwalletBcoProfileDao;
import com.subk.form.FS_TransactionForm;
import com.subk.mail.MailSender;
import com.subk.util.Constants;
import com.subk.util.FS_TransactionUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.NonWalletBcoProfileValidator;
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
public class FS_Replenishing_NonWallet_BCO_Float_Action extends org.apache.struts.action.Action {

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
        logger = log.getLogger(FS_Replenishing_NonWallet_BCO_Float_Action.class);
        logger.info("############## FieldStaff Replenishing Nonwallet BCO ##############");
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
        NonWalletReplenishmentDao nonWalletDao = new NonWalletReplenishmentDao();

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
            if (fsID == null || fsPin == null || imeiNumber == null || simNo == null || bcoID == null || transAmt == null || serviceType == null) {
                status = "S5";
                reason = "Pass all input parameters";
                return mapping.findForward(RESPONSE);
            }

            if (!serviceType.equalsIgnoreCase(Constants.NONWALLET_BCOFLOAT_REPLENISHMENT_Type)) {
                status = "S5";
                reason = "Invalid Service Type";
                return mapping.findForward(RESPONSE);
            }


            if (!fieldStaffValidator.validateFieldStaffProfile(fsID, fsPin, imeiNumber, simNo)) {
                status = fieldStaffValidator.getStatus();
                reason = fieldStaffValidator.getReason();
                return mapping.findForward(RESPONSE);
            }

            NonWalletBcoProfileValidator bcoValidator = new NonWalletBcoProfileValidator();
            if (!bcoValidator.isBcoAvailable(bcoID)) {
                status = "S5";
                reason = bcoValidator.getReason();
                return mapping.findForward(RESPONSE);
            }

            if (!bcoValidator.isBcoMappedToFS(bcoID, fsID)) {
                status = "S5";
                reason = bcoValidator.getReason();
                return mapping.findForward(RESPONSE);
            }

            FS_TransactionUtil fstu = new FS_TransactionUtil();
            try {
                SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                String unique = formatter.format(new java.sql.Timestamp(new Date().getTime()));
                logger.info("UCID:" + unique);
                boolean resp = nonWalletDao.updateWallet(Integer.parseInt(fsID), bcoID, Float.parseFloat(transAmt), Constants.DEC_FLOAT_FLAG, serviceType);

                if (resp) {
                    logger.info("Transaction is SUCCESS");
                    status = "00";
                    reason = "SUCCESS";
                    fstf.setTransID(String.valueOf(nonWalletDao.getTransId()));
                    fstf.setTransDateTime(unique.substring(0, 14));
                    fstu.setFSDetails(fstf);
//                    fstu.setBCODetails(fstf);
                    NonwalletBcoProfileDao bcoProfile = new NonwalletBcoProfileDao(bcoID);
                    String bcoName = bcoProfile.getBcoName();
                    String bcoMobile = bcoProfile.getBcoMobile();
                    String cityName = bcoProfile.getCityName();
                    String areaName = bcoProfile.getAreaName();
                    String fsName=fstf.getFsName();
                    fstf.setBcoMobile(bcoMobile);
                    fstf.setBcoName(bcoName);
                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        String depositDate = sdf.format(new Date());

                        MailSender mailSender = new MailSender();
                        mailSender.sendNonwalletReplenishmentMail(bcoID, bcoName, areaName, cityName, transAmt, depositDate, "RBL Remittance", fsID,fsName );
                        fstu.sendSMStoNonWalletBco(bcoMobile, bcoID, bcoName, Integer.valueOf(transAmt), fsName);
                        
                    } catch (Exception e) {
                        logger.error("Unable to send mail" + e.getMessage());
                    }
                    return mapping.findForward(RESPONSE);
                } else {
                    status = "S5";
                    reason = nonWalletDao.getReason();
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
