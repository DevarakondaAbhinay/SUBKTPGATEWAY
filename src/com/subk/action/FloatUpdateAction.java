/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.FloatAccessUsersDao;
import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import java.io.PrintWriter;
import java.security.SecureRandom;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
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
public class FloatUpdateAction extends Action {

    Logger logger = Logger.getLogger(FloatUpdateAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
        logger.info("############  FLOAT update Request ########");
        String userName = null;
        String password = null;
        int bcoId = 0;
        float updateAmount = 0f;
        String updateFlag = null;
        String mode = null;
        String chequeId = null;
        String bank = null;
        String remarks = null;

        String result = null;
        PrintWriter out = null;
        TransactionDao tDao = null;
        FloatAccessUsersDao usersDao = null;
        BCOProfileDao bcoProfileDao = null;

        try {

            out = response.getWriter();
            try {
                HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
                userName = map.get("USERNAME");
                userName = Base64Coder.decodeString(userName);
                logger.info("UserName:" + userName);
                password = map.get("PASSWORD");

                password = Base64Coder.decodeString(password);
                System.out.println("Password:" + password);
                String bcoid = map.get("BCOID");
                bcoid = Base64Coder.decodeString(bcoid);
                bcoId = Integer.valueOf(bcoid);
                logger.info("BcoId:" + bcoId);

                String amount = map.get("AMOUNT");
                amount = Base64Coder.decodeString(amount);
                updateAmount = Float.valueOf(amount);
                logger.info("Update Amount:" + updateAmount);
                updateFlag = map.get("UPDATEFLAG");
                updateFlag = Base64Coder.decodeString(updateFlag);
                logger.info("updateFlag:" + updateFlag);

                mode = map.get("MODE");
                mode = Base64Coder.decodeString(mode);
                logger.info("mode:" + mode);

                chequeId = map.get("CHEQUEID");
                if (chequeId != null) {
                    chequeId = Base64Coder.decodeString(chequeId);
                }
                logger.info("chequeId:" + chequeId);

                bank = map.get("BANK");
                if (bank != null) {
                    bank = Base64Coder.decodeString(bank);
                }
                logger.info("bank:" + bank);

                remarks = map.get("REMARKS");
                if (remarks != null) {
                    remarks = Base64Coder.decodeString(remarks);
                }
                logger.info("remarks:" + remarks);



            } catch (Exception e) {
                logger.error("Exception while decoding input data:" + e.getMessage());
                result = formResponse("S5", "Invalid input Data");
                out.print(result);
                return mapping.findForward("");
            }

            if (userName == null || password == null || bcoId == 0 || updateAmount == 0f || updateFlag == null || mode == null) {
                logger.info("Paramer missing");
                result = formResponse("S5", "Paramer missing");
                out.print(result);
                return mapping.findForward("");
            }

            usersDao = new FloatAccessUsersDao(userName, password);
            if (!usersDao.isUserExist()) {
                logger.info("User not found");
                result = formResponse("S5", "User not found");
                out.print(result);
                return mapping.findForward("");
            }

            if (!usersDao.isActive()) {
                logger.info("User not found");
                result = formResponse("S5", "User not active");
                out.print(result);
                return mapping.findForward("");
            }

            usersDao.closeDBConnections();


            bcoProfileDao = new BCOProfileDao();
            BCOLoginForm bcoProfile = bcoProfileDao.getBcoProfile(bcoId);
            if (bcoProfile == null) {
                result = formResponse("S5", "BCO not found");
                out.print(result);
                return mapping.findForward("");
            }


            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isBcoHaveValidFloat(bcoId, updateAmount, updateFlag)) {
                result = formResponse("S5", tValidator.getReason());
                out.print(result);
                return mapping.findForward("");
            }
            String refId =getRefId();
            logger.info("RefId:"+refId);
            if (updateFlag.equalsIgnoreCase(Constants.INC_FLOAT_FLAG)) {
                remarks = remarks + " Float Replenishment Ref ID:" + refId;
            } else if (updateFlag.equalsIgnoreCase(Constants.DEC_FLOAT_FLAG)) {
                remarks = remarks + " Float Deduction Ref ID:" + refId;
            }
            tDao = new TransactionDao();

            boolean rslt = tDao.updateBcoFloat(bcoId, updateFlag, updateAmount, "YES", 0, remarks, mode, chequeId, bank, remarks);
            if (!rslt) {
                String reason = tDao.getReason();
                logger.info("Float updation failed:" + reason);
                result = formResponse("S5", tDao.getReason());
                out.print(result);
                return mapping.findForward("");
            }

            result = formResponse("00", "SUCCESS",refId);
            out.print(result);
            return mapping.findForward("");


        } catch (Exception e) {
            logger.error("Ex in execute():" + e.getMessage());
            result = formResponse("S5", "Unable to process request");
            out.print(result);
            return mapping.findForward("");

        } finally {
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            if (usersDao != null) {
                usersDao.closeDBConnections();
            }
            if (bcoProfileDao != null) {
                bcoProfileDao.closeDBConnections();
            }
            logger.info("-------- END  ---------");
        }
    }

    public String formResponse(String status, String reason) {
        String resp = "";
        resp += "<SUBK>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</SUBK>";
        logger.info("Final Response:" + resp);
        return resp;
    }

    public String formResponse(String status, String reason, String refId) {
        String resp = "";
        resp += "<SUBK>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<REFID>" + refId + "</REFID>";
        resp += "</SUBK>";
        logger.info("Final Response:" + resp);
        return resp;
    }

    public static synchronized String getRefId() {
        String l = "";
        SecureRandom r = new SecureRandom();
//        System.out.println("a:"+System.currentTimeMillis());
        l = System.currentTimeMillis() + "" + r.nextInt(10);
        return l;

    }
}
