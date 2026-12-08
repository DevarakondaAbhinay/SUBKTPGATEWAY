/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.form.TPD_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.util.SB_TPD_TransactionProcessor;
import com.subk.util.TransactionProcessor;
import com.subk.validator.CashDeposit_Validator;
import com.subk.validator.FIG_Ac_CashDeposit_Validator;
import com.subk.validator.TPD_CashDeposit_Validator;
import com.uniphore.log.Log;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Suresh
 */
public class SB_TPD_Action extends org.apache.struts.action.Action{
    
    private Log log = new Log();
    private Logger logger = log.getLogger(SB_TPD_Action.class);
    private static final String RESPONSE = "response";
    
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
            HttpServletRequest request, HttpServletResponse response) {
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";

        String cusAccountNo = "0";


        String transAmount = "0";
        logger.info("####################### SB TPD Transaction #######################");
        TPD_TransactionForm tpdForm=(TPD_TransactionForm)form;
        try{
            try{
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
                tpdForm.initializeParameters(map);
                
                bcoMobile = tpdForm.getBcoMobile();
                bcoPin = tpdForm.getBcoPin();
                channel = tpdForm.getChannel();
                authType = tpdForm.getAuthType();
                serviceType = tpdForm.getServiceType();
                tpdForm.setTransType(serviceType);
                cusAccountNo = tpdForm.getAccount_No();

                transAmount = tpdForm.getTransAMT();
                logger.info("bcoMobile" + bcoMobile);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.info("cusAccountNo" + cusAccountNo);
                logger.info("transAmount" + transAmount);
                logger.info("PosMode" + tpdForm.getPosMode());
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                tpdForm.setStatus("S5");
                tpdForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }
            try {
                logger.info("Sessions in static:" + StaticClass.UIDMAP);
                if (StaticClass.UIDMAP.put(cusAccountNo, tpdForm) != null) {
                    logger.info("Duplicate request");
                    Thread.sleep(30000);
                    tpdForm.setStatus("S5");
                    tpdForm.setStatus("Transaction is in process");
                    StaticClass.UIDMAP.remove(cusAccountNo);
                    return mapping.findForward(RESPONSE);
                }
            } catch (Exception e) {
                logger.equals("Exception while checking static table:" + e.getMessage());
            }
            
            if (serviceType == null) {
                tpdForm.setStatus("S5");
                tpdForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (serviceType.equalsIgnoreCase(Constants.SB_TPD_CASHDEPOSIT)) {
                logger.info("SB TPD Cash Deposit");
                tpdForm.setTransType("Cash Deposit");
                CashDeposit_Validator validator = new TPD_CashDeposit_Validator(tpdForm);
                if (!validator.isValid()) {
                    tpdForm.setStatus("S5");
                    tpdForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                tpdForm.setFloatChecking(validator.getFloatChecking());
            }else {
                logger.info("Invalid service type");
                tpdForm.setStatus("S5");
                tpdForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }
            TransactionProcessor transProcessor = new SB_TPD_TransactionProcessor(tpdForm);
            String respCode = tpdForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }catch (Exception err) {
            logger.info("err" + err.getMessage());
            err.printStackTrace();
            tpdForm.setStatus("S5");
            tpdForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
            StaticClass.UIDMAP.remove(cusAccountNo);
            logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            logger.info("Final Response Status:" + tpdForm.getStatus());
            logger.info("Final Response Reason:" + tpdForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
    
}
