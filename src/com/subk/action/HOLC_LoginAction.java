/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.FS_TransactionDao;
import com.subk.form.HOLC_TransactionForm;
import com.subk.util.ParseInputStream;
import com.subk.validator.HOLCValidator;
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
 * @author suresh
 */
public class HOLC_LoginAction extends org.apache.struts.action.Action{
    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(HOLC_LoginAction.class);
        logger.info("##############-- HOLC Login --##############");
        String status = "";
        String reason = "";
        int empId = 0;
        String password = "";
        String designation="";
        
        HOLC_TransactionForm holctf = (HOLC_TransactionForm) form;
        HOLCValidator validator=new HOLCValidator();
        try{
            try {
                InputStream is = request.getInputStream();

//               System.out.println("InputStram obj:"+is);
//               logger.info("InputStram obj:"+is);

                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);
                holctf.initializeParameters(hm);
                empId = holctf.getEmpId();
                password = holctf.getPassword();
                designation = holctf.getDesignation();
                
                logger.info("HOLC ID:" + empId);
                logger.info("HOLC Password:" + password);
                logger.info("HOLC designation:" + designation);
            
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                return mapping.findForward(RESPONSE);
            }
            if (empId == 0 || password == null || designation == null) {
                status = "S5";
                reason = "Pass all input parameters";
                return mapping.findForward(RESPONSE);
            }
            if (!validator.validateHOLCProfile(empId, password, designation)) {
                status = validator.getStatus();
                reason = validator.getReason();
                return mapping.findForward(RESPONSE);
            } else {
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
            holctf.setStatus(status);
            holctf.setReason(reason);
            holctf.setEmpName(validator.getEmpName());
            holctf.setRole(validator.getRole());
            holctf.setDesignation(validator.getDesignation());
            logger.info("Final Response:" + reason);
            logger.info("--------------End -------------");

        }
    }
}
