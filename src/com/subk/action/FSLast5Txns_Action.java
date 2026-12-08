/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.FS_TransactionDao;
import com.subk.form.FS_TransactionForm;
import com.subk.util.FS_TransactionUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.FieldStaffValidator;
import com.uniphore.log.Log;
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
public class FSLast5Txns_Action extends org.apache.struts.action.Action {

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

        logger = log.getLogger(FS_LoginAction.class);
        logger.info("############## FieldStaff Last5Txns  ##############");
        String status = "";
        String reason = "";
        String fsID = "";
        String fsPin = "";
        String imeiNumber = "";
        String simNo = "";

        FS_TransactionForm fstf = (FS_TransactionForm) form;
        FieldStaffValidator fieldStaffProfileValidator = new FieldStaffValidator();
        FS_TransactionUtil fstu = new FS_TransactionUtil();
        try {
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
                fstf.initializeParameters(hm);
                fsID = fstf.getFsID();
                fsPin = fstf.getFsPin();
                imeiNumber = fstf.getImeiNo();
                simNo = fstf.getSimNo();
                logger.info("FieldStaff ID:" + fsID);
                logger.info("FieldStaff Pin:" + fsPin);
                logger.info("FieldStaff IMEI Number:" + imeiNumber);
                logger.info("FieldStaff SIM No:" + simNo);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                return mapping.findForward(RESPONSE);
            }

            if (fsID == null || fsPin == null || imeiNumber == null || simNo == null) {
                status = "S5";
                reason = "Pass all input parameters";
                return mapping.findForward(RESPONSE);
            }


            if (!fieldStaffProfileValidator.validateFieldStaffProfile(fsID, fsPin, imeiNumber, simNo)) {
                status = fieldStaffProfileValidator.getStatus();
                reason = fieldStaffProfileValidator.getReason();
                return mapping.findForward(RESPONSE);
            } else {

                FS_TransactionDao fsDao = new FS_TransactionDao();
                try {
                    fstu.setFSProfileDetails(fstf);
                    fstf.setTransDetails(fsDao.getLast5Txns(Integer.parseInt(fsID)));
                } catch (Exception e) {
                    logger.error("Ex:" + e.getMessage());
                } finally {
                    fsDao.closeDBConnections();
                }
                status = "00";
                reason = "SUCCESS";
                return mapping.findForward(RESPONSE);
            }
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
