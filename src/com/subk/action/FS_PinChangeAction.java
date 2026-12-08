/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.DatabaseDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.FS_TransactionForm;
import com.subk.form.FieldStaffLoginForm;
import com.subk.util.Constants;
import com.subk.util.FS_TransactionUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.FieldStaffValidator;
import com.uniphore.log.Log;
import com.uniphore.util.TripleDES;
import java.io.InputStream;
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
public class FS_PinChangeAction extends org.apache.struts.action.Action {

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
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        logger = log.getLogger(FS_PinChangeAction.class);
        logger.info("############## FieldStaff Pin Change ##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        String fsNewPin = "";
        String imeiNumber = "";
        String simNo = "";

        FS_TransactionForm fstf = (FS_TransactionForm) form;
        FieldStaffValidator fieldStaffProfileValidator = new FieldStaffValidator();
        try {
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
                fstf.initializeParameters(hm);
                fsID = fstf.getFsID();
                fsPin = fstf.getFsPin();
                fsNewPin = fstf.getFsNewPin();
                imeiNumber = fstf.getImeiNo();
                simNo = fstf.getSimNo();

                logger.info("FieldStaff ID:" + fsID);
                logger.info("FieldStaff Pin:" + fsPin);
                logger.info("FieldStaff New Pin:" + fsNewPin);
                logger.info("FieldStaff IMEI Number:" + imeiNumber);
                logger.info("FieldStaff SIM Number:" + simNo);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                fstf.setStatus(status);
                fstf.setReason(reason);
                return mapping.findForward(RESPONSE);
            }

            if (fsID == null || fsPin == null || fsNewPin == null || imeiNumber == null || simNo == null) {
                status = "S5";
                reason = "Pass all input parameters";
                return mapping.findForward(RESPONSE);
            }


            if (!fieldStaffProfileValidator.validateFieldStaffProfile(fsID, fsPin, imeiNumber, simNo) && !fieldStaffProfileValidator.getStatus().equalsIgnoreCase(Constants.STAFF_PIN_UPDATE_STATUS_RESPCODE)) {
                status = fieldStaffProfileValidator.getStatus();
                reason = fieldStaffProfileValidator.getReason();
                fstf.setStatus(status);
                fstf.setReason(reason);
                return mapping.findForward(RESPONSE);
            } else if (!fieldStaffProfileValidator.validateInputStaffPin(fsNewPin)) {
                status = fieldStaffProfileValidator.getStatus();
                //  reason = fieldStaffProfileValidator.getReason();
                reason = Constants.STAFF_INVALID_NEW_PIN;
                fstf.setStatus(status);
                fstf.setReason(reason);
                return mapping.findForward(RESPONSE);
            } else if (fsPin.equalsIgnoreCase(fsNewPin)) {
                status = "S5";
                reason = Constants.STAFF_OLD_NEW_PIN_SAME;
                fstf.setStatus(status);
                fstf.setReason(reason);
                return mapping.findForward(RESPONSE);
            }
//            DatabaseDao dao = new DatabaseDao();
            HibernateDAO hDao = new HibernateDAO();
            try {
                String key = "THISISASAMPLETRIPLEDESKEY";
                TripleDES tdes = new TripleDES(key);
                //dao.flushSession();
                FieldStaffLoginForm fieldStaffLoginForm = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.parseInt(fsID));
                logger.info("Loaded Object:" + fieldStaffLoginForm);
                logger.info("Loaded ID:" + fieldStaffLoginForm.getEmpID());
                logger.info("Loaded Name:" + fieldStaffLoginForm.getEmpName());
                fieldStaffLoginForm.setPinUpdateStatus("YES");
                fieldStaffLoginForm.setAuthPin(tdes.encrypt(fsNewPin));
                //dao.saveOrUpdateObject(fieldStaffLoginForm);
                hDao.saveAndFlush(fieldStaffLoginForm);
                status = "00";
                reason = "SUCCESS";
                logger.info(reason);
                fstf.setStatus(status);
                fstf.setReason(reason);
            } catch (Exception e) {
                logger.error("Exception occured while updating FieldStaff details:" + e.getMessage());
            } finally {
                hDao.closeDBConnections();
            }
            FS_TransactionUtil fstu = new FS_TransactionUtil();
            try {
                fstu.setFSProfileDetails(fstf);
                fstu.setFSFloatDetails(fstf);

            } catch (Exception e) {
            }
            return mapping.findForward(RESPONSE);
        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            return mapping.findForward(RESPONSE);
        } finally {
            fstf.setStatus(status);
            fstf.setReason(reason);
            fieldStaffProfileValidator.closeDBConnections();
            logger.info("Final Response:" + reason);
            logger.info("--------------End -------------");

        }
    }
}
