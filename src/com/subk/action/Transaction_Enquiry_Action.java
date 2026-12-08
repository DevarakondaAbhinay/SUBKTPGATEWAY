/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.BCOProfile;
import com.subk.form.ISO_Response;
import com.subk.form.TransactionSummaryForm;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.subk.form.TransactionDetails;
import com.uniphore.log.Log;
import java.io.PrintWriter;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
public class Transaction_Enquiry_Action extends org.apache.struts.action.Action{
    
     private Log log = new Log();
    private Logger logger = log.getLogger(Transaction_Enquiry_Action.class);
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception{
        logger = log.getLogger(Transaction_Enquiry_Action.class);
        String serviceType = "";
        String bcoMobile = "0";
        String bcoPin = "";
        String transDate="";
        String currentPage="";
        String entriesPerPage="";
        int totalTransactions=0;
        int currentPageIntValue=0,entriesPerPageIntValue=0;
        
        java.util.Map<Long,String> idsMap=new HashMap<Long, String>();
        List<Long> ids=new ArrayList<Long>();
        String finalResp = "";
        PrintWriter out = response.getWriter();
        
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
                currentPage=transForm.getCurrentPage();
                entriesPerPage=transForm.getEntriesPerPage();
                
                
                currentPageIntValue=Integer.parseInt(currentPage);
                entriesPerPageIntValue=Integer.parseInt(entriesPerPage);
                
                logger.info("serviceType" + serviceType);
                logger.info("bcoMobile" + bcoMobile);
                logger.info("transDate" + transDate);
                logger.info("currentPage" + currentPage);
                logger.info("entriesPerPage" + entriesPerPage);
            }catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                transForm.setStatus("S5");
                transForm.setReason("Pass all parameters");
                finalResp = transForm.getXmlResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            if (serviceType == null) {
                transForm.setStatus("S5");
                transForm.setReason("Service Type Missing");
                finalResp = transForm.getXmlResponse();
                out.println(finalResp);
                return mapping.findForward("");
            } else{
                TransactionValidator validator=new TransactionValidator();
                if (!validator.isValidBcoProfile(bcoMobile, bcoPin)){
                    transForm.setStatus("S5");
                    transForm.setReason(validator.getReason());
                    finalResp = transForm.getXmlResponse();
                    out.println(finalResp);
                    return mapping.findForward("");
                }
                //do DB related code here
                HibernateDAO hDao = new HibernateDAO();
                TransactionDao tDao = new TransactionDao();
                
                int bcoId = tDao.getBcoId(bcoMobile);
                List<String> serviceTypes=(List<String>)Arrays.asList(serviceType.split("\\|"));
                logger.info("serviceTypes="+serviceTypes);
                totalTransactions=hDao.getTotalTransactions(TransactionDetails.class, transDate, serviceTypes,bcoId);
                logger.info("totalTransactions="+totalTransactions);
                if(currentPage==null||currentPage.trim().length()==0||entriesPerPage==null||entriesPerPage.trim().length()==0||currentPageIntValue<=0||entriesPerPageIntValue<=0){
                    transForm.setStatus("S5");
                    transForm.setReason("Page Details Not Found in request");
                    finalResp = transForm.getXmlResponse();
                    out.println(finalResp);
                    return mapping.findForward("");
                }else if(totalTransactions<=0){
                     transForm.setStatus("S5");
                    transForm.setReason("No Records Found");
                    finalResp = transForm.getXmlResponse();
                    out.println(finalResp);
                    return mapping.findForward("");
                }else if(transForm.getPageCount(totalTransactions,entriesPerPageIntValue)>=currentPageIntValue){
                    
                    List<TransactionDetails> lists=hDao.getAllTransaction(TransactionDetails.class, transDate, serviceTypes,bcoId,(Integer.parseInt(currentPage)-1)*Integer.parseInt(entriesPerPage),Integer.parseInt(entriesPerPage));
                    logger.info("lists="+lists);
                    for(TransactionDetails list:lists){
                        ids.add(list.getTransID());
                    }
                    logger.info("ids.size()"+ids.size());
                    transForm.setDetails(lists);
                    List<ISO_Response> responses=hDao.getAllTransactionsWithBalance(ISO_Response.class,ids);
                    for(ISO_Response response1:responses){
                        idsMap.put(response1.getTransNumber(), response1.getBalance());
                    }
                    transForm.setIdsWithBalance(idsMap);
                }else{
                    transForm.setStatus("S5");
                    transForm.setReason("Page End");
                    finalResp = transForm.getXmlResponse();
                    out.println(finalResp);
                    return mapping.findForward("");
                }
                BCOProfile bCOProfile=(BCOProfile)hDao.loadObject(BCOProfile.class, bcoMobile);
                transForm.setbCOProfile(bCOProfile);
                
                transForm.setCurrentPage(currentPage);
                transForm.setEntriesPerPage(entriesPerPage);
                
                transForm.setStatus("00");
                transForm.setReason("SUCCESS");
                finalResp = transForm.getXmlResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
        }
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            transForm.setStatus("S5");
            transForm.setReason("Unable to process");
            finalResp = transForm.getXmlResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            
            logger.info("Final Response Status:" + transForm.getStatus());
            logger.info("Final Response Reason:" + transForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
