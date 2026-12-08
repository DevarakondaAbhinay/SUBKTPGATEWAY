/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.PioneerDao;
import com.subk.form.PioneerFarmerProfileForm;
import com.subk.util.OTP_RequestHandler;
import com.subk.util.ParseInputStream;
import com.subk.validator.PioneerFarmerRegValidator;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.io.PrintWriter;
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
public class PioneerFarmerRegAction extends Action {

    Logger logger = new Log().getLogger(PioneerFarmerRegAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {

        PrintWriter out = null;
        String resp = null;
        PioneerFarmerProfileForm farmerProfile = null;
        logger.info("---------- Pioneer farmer registration --------");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> reqData = new ParseInputStream().parseByDom(is);
                logger.info("Request:" + reqData);
                farmerProfile = new PioneerFarmerProfileForm();
                farmerProfile.initProperites(reqData);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                resp = formResponse("S5", "Invalid input data");
                out.print(resp);
                return mapping.findForward("");
            }

            logger.info("Bco mobile:" + farmerProfile.getBcoMobile());
            logger.info("Farmer mobile:" + farmerProfile.getFarmerMobile());
            logger.info("Farmer Name:" + farmerProfile.getFarmerName());
            logger.info("ALTERNATE_MOBILE:" + farmerProfile.getAlternatMobile());
            logger.info("DISTRICT:" + farmerProfile.getDistrict());
            logger.info("HOUSENO:" + farmerProfile.getHno());
            logger.info("LANDMARK:" + farmerProfile.getLandmark());
            logger.info("MANDAL:" + farmerProfile.getMandal());
            logger.info("OTHER_CROP:" + farmerProfile.getOtherCropAcres());
            logger.info("PINCODE:" + farmerProfile.getPincode());
            logger.info("RICE:" + farmerProfile.getRiceAcres());
            logger.info("STATE:" + farmerProfile.getState());
            logger.info("STREET:" + farmerProfile.getStreet());
            logger.info("VILLAGE:" + farmerProfile.getVillage());
            logger.info("OTP:" + farmerProfile.getOtp());
            logger.info("SKEY:" + farmerProfile.getSkey());


            PioneerFarmerRegValidator regValidator = new PioneerFarmerRegValidator();
            if (!regValidator.isValid(farmerProfile)) {
                logger.info("Reason:" + regValidator.getReason());
                resp = formResponse("S5", regValidator.getReason());
                out.print(resp);
                return mapping.findForward("");
            }

            OTP_RequestHandler otpHandler = new OTP_RequestHandler();
            if (!otpHandler.otpValidation(farmerProfile.getFarmerMobile(), farmerProfile.getSkey(), farmerProfile.getOtp())) {
                logger.info("OTP validation failed");
                logger.info("Reason:" + otpHandler.getReason());
                resp = formResponse(otpHandler.getStatus(), otpHandler.getReason());
                out.print(resp);
                return mapping.findForward("");
            }

            PioneerDao pDao = new PioneerDao();
            farmerProfile.setBcoId(pDao.getBcoId(farmerProfile.getBcoMobile()));
            boolean reslt = pDao.saveFarmerProfile(farmerProfile);
            if (!reslt) {
                logger.info("Reason:" + pDao.getReason());
                resp = formResponse("S5", pDao.getReason());
                out.print(resp);
                return mapping.findForward("");
            } else {
                resp = formResponse("00", "Success");
                out.print(resp);
                return mapping.findForward("");
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            resp = formResponse("S5", "Unable to process");
            out.print(resp);
            return mapping.findForward("");
        }finally{
            logger.info("---------- END -----------");
        }
    }

    public String formResponse(String status, String reason) {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</SUBK_GATEWAY>";
        logger.info("Response:" + resp);
        return resp;

    }
}
