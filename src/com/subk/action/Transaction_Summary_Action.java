/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.TransactionSummaryForm;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.uniphore.log.Log;
import com.uniphore.forms.TransactionDetailsForm;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Arrays;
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
public class Transaction_Summary_Action extends org.apache.struts.action.Action{
   
    private static final String RESPONSE = "response";
    private Log log = new Log();
    private Logger logger = log.getLogger(Transaction_Summary_Action.class);
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        logger = log.getLogger(Transaction_Summary_Action.class);
        String serviceType = "";
        String bcoMobile = "0";
        String bcoPin = "";
        String transDate="";
        
        logger.info("####################### Transaction_Summary_Action #######################");
        TransactionSummaryForm transForm = (TransactionSummaryForm) form;
        try{
            try{
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
                logger.info("Input Content:" + map);
                transForm.initializeParameters(map);
                
                serviceType = transForm.getServiceType();
                bcoMobile = transForm.getBcoMobile();
                bcoPin = transForm.getBcoPin();
                transDate=transForm.getTransDate();
                
                logger.info("serviceType" + serviceType);
                logger.info("bcoMobile" + bcoMobile);
                logger.info("transDate" + transDate);
            }catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                transForm.setStatus("S5");
                transForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }
            
            if (serviceType == null) {
                transForm.setStatus("S5");
                transForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else{
                TransactionValidator validator=new TransactionValidator();
                if (!validator.isValidBcoProfile(bcoMobile, bcoPin)){
                    transForm.setStatus("S5");
                    transForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                HibernateDAO hDao = new HibernateDAO();
                TransactionDao tDao = new TransactionDao();
                
                int bcoId = tDao.getBcoId(bcoMobile);
                List<String> serviceTypes=(List<String>)Arrays.asList(serviceType.split("\\|"));
                logger.info("serviceTypes="+serviceTypes);
                
                List<TransactionDetailsForm> forms=(List<TransactionDetailsForm>)hDao.loadObjectsList(TransactionDetailsForm.class, transDate, serviceTypes,bcoId);
                
                int transCount=0,successCount=0,failCount=0,successAmount=0,failAmount=0,totalAmount=0;
                for(TransactionDetailsForm transform:forms){
                    if("Success".equalsIgnoreCase(transform.getTransStatus())){
                        successCount++;
                        successAmount=+transform.getTransAMT();
                    }
                    if("fail".equalsIgnoreCase(transform.getTransStatus())){
                        failCount++;
                        failAmount=+transform.getTransAMT();
                    }
                }
                transCount=successCount+failCount;
                totalAmount=successAmount+failAmount;
                        
                transForm.setTransCount(String.valueOf(transCount));
                transForm.setSuccessCount(String.valueOf(successCount));
                transForm.setFailCount(String.valueOf(failCount));
                transForm.setTotalAmount(String.valueOf(totalAmount));
                transForm.setSuccessAmount(String.valueOf(successAmount));
                transForm.setFailAmount(String.valueOf(failAmount));
                transForm.setStatus("00");
                transForm.setReason("process Success");
                 return mapping.findForward(RESPONSE);
            }
        }
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            transForm.setStatus("S5");
            transForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            
            logger.info("Final Response Status:" + transForm.getStatus());
            logger.info("Final Response Reason:" + transForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
