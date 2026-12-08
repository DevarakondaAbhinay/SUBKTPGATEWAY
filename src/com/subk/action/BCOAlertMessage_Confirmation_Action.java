/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.form.BCOAlertMessage;
import com.subk.form.BCOAlertResponseHistory;
import com.subk.util.DateTimeUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import java.io.PrintWriter;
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
public class BCOAlertMessage_Confirmation_Action extends org.apache.struts.action.Action{
    private Log log = new Log();
    private Logger logger = log.getLogger(BCOAlertMessage_Confirmation_Action.class);
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception{
        
        String bcoMobile = "0";
        String bcoPin = "";
        long messageId=0;
        String isAgreed="";
        String description="";
        PrintWriter out = response.getWriter();
        
        logger.info("####################### BCOAlertMessage_Confirmation_Action #######################");
        BCOAlertMessage alertMessage=new BCOAlertMessage();
        try{
            try{
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
                logger.info("Input Content:" + map);
                if (map.get("BCO_MOBILE") != null) {
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE").toString());
                }
                if (map.get("BCO_PIN") != null) {
                bcoPin = Base64Coder.decodeString(map.get("BCO_PIN").toString());
                }
                if (map.get("MSG_ID") != null) {
                messageId = Long.parseLong(Base64Coder.decodeString(map.get("MSG_ID").toString()));
                }
                if (map.get("IS_AGREED") != null) {
                isAgreed = Base64Coder.decodeString(map.get("IS_AGREED").toString());
                }
                if (map.get("DESCRIPTION") != null) {
                description = Base64Coder.decodeString(map.get("DESCRIPTION").toString());
                }
                
                logger.info("bcoMobile" + bcoMobile);
                logger.info("messageId" + messageId);
                logger.info("isAgreed" + isAgreed);
                logger.info("description" + description);
            }catch (Exception e) {
                logger.error("Exception while Parsing Data:" + e.getMessage());
                alertMessage.setStatus("S5");
                alertMessage.setReason("Pass all parameters");
                out.println(formResponse(alertMessage));
                return mapping.findForward("");
            }
            
            if(isAgreed!=null&&messageId>0&&bcoMobile!=null&&bcoPin!=null){
                TransactionValidator validator=new TransactionValidator();
                if (!validator.isValidBcoProfile(bcoMobile, bcoPin)){
                    logger.info("BCO Alert Confirmation Authentication Failed Reason:" + validator.getReason());
                    alertMessage.setStatus("S5");
                    alertMessage.setReason(validator.getReason());
                    out.println(formResponse(alertMessage));
                    return mapping.findForward("");
                }
                
                HibernateDAO hDao = new HibernateDAO();
                                
                if("yes".equalsIgnoreCase(isAgreed)){
                    hDao.updateMessageAlertConfirmation(BCOAlertMessage.class,"Agree",DateTimeUtil.getDateTime(),"BC Agreed This Message",messageId);
                }else{
                    hDao.updateMessageAlertConfirmation(BCOAlertMessage.class,"DisAgree",DateTimeUtil.getDateTime(),description,messageId);
                    BCOAlertResponseHistory responseHistory=new BCOAlertResponseHistory();
                    responseHistory.setMessageId(messageId);
                    responseHistory.setResponseDateTime(DateTimeUtil.getDateTime());
                    responseHistory.setResponse(description);
                    hDao.saveAndFlush(responseHistory);
                }
                alertMessage.setStatus("00");
                alertMessage.setReason("process Success");
                out.println(formResponse(alertMessage));
                return mapping.findForward("");
            }else{
                alertMessage.setStatus("S5");
                alertMessage.setReason("Unable to process,Values Con't Null");
                out.println(formResponse(alertMessage));
                return mapping.findForward("");
            }
            
        }
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            alertMessage.setStatus("S5");
            alertMessage.setReason("Unable to process");
            out.println(formResponse(alertMessage));
            return mapping.findForward("");
        } finally {
            logger.info("*****************FINALLY -END*****************");

        }
    }
    public String formResponse(BCOAlertMessage alertMessage){
        String resp = "";
        resp += "<TP_GATEWAY>";
        if(alertMessage!=null){
        resp += "<STATUS>" + alertMessage.getStatus() + "</STATUS>";
        resp += "<REASON>" + alertMessage.getReason() + "</REASON>";
        }
        resp += "</TP_GATEWAY>";
        return resp;
    }
    
    
}
