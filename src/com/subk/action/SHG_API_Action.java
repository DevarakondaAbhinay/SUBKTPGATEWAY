/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.TransactionDao;
import com.subk.form.SHG_TransactionForm;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.ParseInputStream;
import com.subk.util.SB_SHG_AccountEnquiryProcessor;
import com.subk.util.SB_SHG_TransactionProcessor;
import com.subk.util.TransactionProcessor;
import com.subk.validator.TransactionValidator;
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
 * @author Suresh
 */
public class SHG_API_Action extends DispatchAction{
    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(SHG_API_Action.class);
    
    public ActionForward accountEnquiry(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## SHG_API_Action accountEnquiry  #########  ");
        PrintWriter out = null;
        InputStream is=null;
        String bcoMobile = "0";
        String bcoPin = "";
        String groupAccountNo = "0";
        
        SHG_TransactionForm shgForm=(SHG_TransactionForm) form;
        try{
            out = response.getWriter();
            is = request.getInputStream();
            
            HashMap map = new ParseInputStream().parseByDom(is);
//                logger.info("Input Content:" + map);
            shgForm.initializeParameters(map);
            
            bcoMobile = shgForm.getBcoMobile();
            bcoPin = shgForm.getBcoPin();
            groupAccountNo=shgForm.getGroupAccNo();
            
            logger.info("bcoMobile" + bcoMobile);
            logger.debug("groupAccountNo" + groupAccountNo);
        }catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            shgForm.setStatus("S5");
            shgForm.setReason("Request Xml not in Proper");
            return mapping.findForward(RESPONSE);
        }
        
        if (groupAccountNo == null) {
                shgForm.setStatus("S5");
                shgForm.setReason("Invalid Group Customer Account No.");
                return mapping.findForward(RESPONSE);
        }
        
        TransactionValidator validator = new TransactionValidator();
                if (!validator.isValidBcoProfile(bcoMobile, bcoPin)) {
                    shgForm.setStatus("S5");
                    shgForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
        
        String bcoBank = new TransactionDao().getBCOBank(bcoMobile);
        
        SB_SHG_AccountEnquiryProcessor enquiryProcessor = null;
            if (bcoBank == null) {
                shgForm.setStatus("S5");
                shgForm.setReason("BCO is not mapped to any bank");
                return mapping.findForward(RESPONSE);
            }else if (bcoBank.equalsIgnoreCase("SB")) {
                logger.info("SB SHG  accountEnquiry ");
                enquiryProcessor = new SB_SHG_AccountEnquiryProcessor(shgForm);
            }else {
                shgForm.setStatus("S5");
                shgForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            }        
        String respCode = shgForm.getStatus();
        logger.info("Response Code:" + respCode);
        return mapping.findForward(RESPONSE);
    }
}
