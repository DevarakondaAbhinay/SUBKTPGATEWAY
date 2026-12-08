/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.encryption.Base64CoderForAES;
import com.subk.encryption.Encrypter2;
import com.subk.form.CustomerConsentConfirmation;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.log.Log;
import com.uniphore.util.TripleDES;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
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
 * @author suresh
 */
public class SecuredCustomerConsent_Confirmation_Action extends org.apache.struts.action.Action{
    private Log log = new Log();
    private Logger logger = log.getLogger(CustomerConsent_Confirmation_Action.class);
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception{
        
        String status;
        String reason;
    
        String bcoMobile = "0";
        String bcoPin = "";
        String srcAadhaarNo="";
        String transAMT="";
        String serviceType="";
        String consentStatus="";
        
        PrintWriter out = response.getWriter();
        
        logger.info("####################### SecuredCustomerConsent_Confirmation_Action #######################");
        try{
            try{
                //AEPS Decryption Related code to be here
                byte[] data = null;
                HashMap encryptedMap = new ParseInputStream().parseByDom(request.getInputStream());
                logger.info("Input Content:" + encryptedMap);
                if (encryptedMap.get("BCO_MOBILE") != null) {
                bcoMobile = Base64Coder.decodeString(encryptedMap.get("BCO_MOBILE").toString());
                }
                if (encryptedMap.get("DATA") != null) {
                data=Base64CoderForAES.decode(encryptedMap.get("DATA").toString());
                }
                BCOProfileDao bDao = new BCOProfileDao();
                BCOLoginForm loginForm=bDao.getBcoProfile(bcoMobile);
                
                Encrypter2 encrypter2=new Encrypter2();
           
                byte[] requestInput=encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);

                InputStream inputStream=new ByteArrayInputStream(requestInput); 
            
                HashMap map = new ParseInputStream().parseByDom(inputStream);
                
                if (map.get("BCO_MOBILE") != null) {
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE").toString());
                }
                if (map.get("BCO_PIN") != null) {
                bcoPin = Base64Coder.decodeString(map.get("BCO_PIN").toString());
                }
                if (map.get("SRC_AADHAAR_NO") != null) {
                srcAadhaarNo = Base64Coder.decodeString(map.get("SRC_AADHAAR_NO").toString());
                }
                if (map.get("TRANS_AMT") != null) {
                transAMT = Base64Coder.decodeString(map.get("TRANS_AMT").toString());
                }
                if (map.get("SERVICE_TYPE") != null) {
                serviceType = Base64Coder.decodeString(map.get("SERVICE_TYPE").toString());
                }
                if (map.get("CONSENT_STATUS") != null) {
                consentStatus = Base64Coder.decodeString(map.get("CONSENT_STATUS").toString());
                }
                
                logger.info("bcoMobile=" + bcoMobile);
                logger.info("transAMT=" + transAMT);
                logger.info("serviceType=" + serviceType);
                logger.info("consentStatus=" + consentStatus);
            }catch (Exception e) {
                logger.error("Exception while Parsing Data:" + e.getMessage());
                status="S5";
                reason="Pass all parameters";
                out.println(formResponse(status,reason));
                return mapping.findForward("");
            }
            
            if(transAMT!=null&&serviceType!=null&&bcoMobile!=null&&bcoPin!=null&&consentStatus!=null){
                TransactionValidator validator=new TransactionValidator();
                if (!validator.isValidBcoProfile(bcoMobile, bcoPin)){
                    logger.info("BCO Authentication Failed Reason:" + validator.getReason());
                    status="S5";
                    reason=validator.getReason();
                    out.println(formResponse(status,reason));
                    return mapping.findForward("");
                }
              
                //Proceed,Cancel
                if("Proceed".equalsIgnoreCase(consentStatus)){
                    if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT)||
                        serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL)||
                        serviceType.equalsIgnoreCase(Constants.AEPS_RD_FUNDTRANSFER)){
                        String serviceProvider = new TransactionDao().getBCOBank(bcoMobile);
                        if (!validator.isCustomerTxnWithinTxnLimits(serviceProvider, srcAadhaarNo, Integer.parseInt(transAMT), serviceType)){
                            logger.info("CustomerTxnWithinTxnLimits Failed Reason:" + validator.getReason());
                            status="S5";
                            reason=validator.getReason();
                            out.println(formResponse(status,reason));
                            return mapping.findForward("");
                        }
                    }
                }
                
                int bcoId=new TransactionDao().getBcoId(bcoMobile);
                
                CustomerConsentConfirmation confirmation=new CustomerConsentConfirmation();
                confirmation.setBcoId(String.valueOf(bcoId));
                confirmation.setSrcAadhaarNo(encryptAadhaarNo(srcAadhaarNo));
                confirmation.setServiceType(serviceType);
                confirmation.setConsentStatus(consentStatus);
                confirmation.setDateTime(DateTimeUtil.getDateTime());
                
                HibernateDAO hDao = new HibernateDAO();
                
                long id=(Long)hDao.saveAndFlush(confirmation);
                logger.info("CustomerConsent Status="+consentStatus+",ID="+id);
                
                status="00";
                reason="Success";
                out.println(formResponse(status,reason));
                return mapping.findForward("");
            }else{
                status="S5";
                reason="Unable to process,Values Con't Null";
                out.println(formResponse(status,reason));
                return mapping.findForward("");
            }
        }
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            status="S5";
            reason="Unable to process";
            out.println(formResponse(status,reason));
            return mapping.findForward("");
        } finally {
            logger.info("*****************FINALLY -END*****************");

        }
    }
    public String encryptAadhaarNo(String aadhaarNo){
        String aadhaarNoEncrypted=null;
        try{
        String key = "THISISASAMPLETRIPLEDESKEY";
        TripleDES myEncryptor = null;
        myEncryptor = new TripleDES(key);
        //aadhaarNoEncrypted = myEncryptor.encrypt(aadhaarNo);
        String middle = aadhaarNo.substring(2, aadhaarNo.length()-4);
        aadhaarNoEncrypted=aadhaarNo.substring(0,2)+myEncryptor.encrypt(middle)+aadhaarNo.substring(aadhaarNo.length()-4, aadhaarNo.length());
        return aadhaarNoEncrypted;
       // logger.info("srcAadhaarNoEncrypted:" + srcAadhaarNoEncrypted+",length="+srcAadhaarNoEncrypted.length());
        }catch(Exception e){
           logger.error("Exception:" + e.getMessage());
           e.printStackTrace();
            return null; 
        }
    }
    public String formResponse(String status,String reason){
        String resp = "";
        resp += "<TP_GATEWAY>";
        if(status!=null&&reason!=null){
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        }
        resp += "</TP_GATEWAY>";
        return resp;
    }
}
