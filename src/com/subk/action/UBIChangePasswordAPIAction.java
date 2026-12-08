/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.FieldStaffLoginForm;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Suresh
 */
public class UBIChangePasswordAPIAction extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBIChangePasswordAPIAction.class);
    public ActionForward origination(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIChangePasswordAPIAction #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        String password = null;
        String newPassword = null;
        String designation = null;
        HibernateDAO hDao = null;
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                newPassword = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.NEWPASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                
                
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            
            if (loginId == null||loginId.equals("") || password == null|| password.equals("") || designation == null|| designation.equals("") || newPassword == null|| newPassword.equals("")) {
                finalResp = xmlGen.response("S5", "Parameter Missing");
                out.print(finalResp);
                return mapping.findForward("");
            }
            
            if (designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                BCOProfileDao profileDao = new BCOProfileDao();
                boolean rslt = profileDao.updateBcoPassword(loginId, newPassword);
                if (!rslt) {
                    finalResp = xmlGen.response("S5", "Unable to update pin");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                if (!staffVal.validateInputStaffNewPassword(newPassword)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);
                hDao.updateFieldStaffPassword(FieldStaffLoginForm.class,newPassword, loginId);

            }
            
            finalResp = xmlGen.response("00", "Success");
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
