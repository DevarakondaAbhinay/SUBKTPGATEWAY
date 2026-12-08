/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.RBL_BC_CSR_MappingDao;
import com.subk.dao.TransactionDao;
import com.subk.fino.FinoServiceResponseForm;
import com.subk.util.ParseInputStream;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.TripleDES;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Iterator;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Saiampolu
 */
public class FinoLoginAction extends Action{
    
    private Logger logger = Logger.getLogger(FinoLoginAction.class);


    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## FINOLoginAction #########  ");
        PrintWriter out = null; 
        String result = null;
        TransactionDao tDao = new TransactionDao();
        FinoServiceResponseForm responseForm = new FinoServiceResponseForm();
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("TP_GATEWAY");
        String bcoMobile = null;
        String bcoPin = null;
        String auth = null;
        
        
        String bcoID = "";
//        String serviceProvider = null;
//        
//        HibernateDAO hDao = null;
        BCOProfileDao profileDao = null;
        try{
            out = response.getWriter();
            try {
                InetAddress LocalIp = InetAddress.getLocalHost();
                request.getHeader("x-forwarded-for");
                String ClientAddr = request.getRemoteAddr();
                String ClientHost = request.getRemoteHost();
                //  System.out.println("IP:"+thisIp.getHostAddress());
                logger.info("LocalIp :" + LocalIp);
                logger.info("ClientAddr :" + ClientAddr);
                logger.info("ClientHost :" + ClientHost);

                //thread


                logger.info("Thread ID :" + Thread.currentThread().getId());
                logger.info("Thread Name :" + Thread.currentThread().getName());


            } catch (Exception IPe) {
                logger.info("IP error :" + IPe);
            }
            
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                System.out.println(map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                String Triplekey = "THISISASAMPLETRIPLEDESKEY";
                TripleDES enc = new TripleDES(Triplekey);
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE"));
                bcoPin = enc.decrypt(map.get("BCO_PIN"));
                System.out.println(bcoMobile);
//                System.out.println(bcoPin);
            }catch(Exception ex){
                    System.out.print("Exception handled 1");
                        ex.printStackTrace();
                        
                        }
           
            if(bcoMobile == null && bcoPin == null && bcoMobile.equalsIgnoreCase("") && bcoPin.equalsIgnoreCase("")){
                responseForm.setStatus("S5");
                responseForm.setReason("Invalid User/Pin");
                result = formResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }
            
            if(!bcoPin.equalsIgnoreCase("123456")){
                responseForm.setStatus("S5");
                responseForm.setReason("Authentication Failed");
                result = formResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }
            
            int bcoId = tDao.getBcoId(bcoMobile);
            String bcoBank = tDao.getBCOBank(bcoMobile);
            System.out.println(bcoBank);
            
            
            if(!validateBcoMobile(bcoMobile)){
                responseForm.setStatus("S5");
                responseForm.setReason("Invalid FINO BCO");
                result = formResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }else{
                responseForm.setStatus("00");
                responseForm.setReason("SUCCESS");
                result = formResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }
            
        }catch(Exception ex){
            logger.info("exception raising");
            ex.printStackTrace();
            responseForm.setStatus("S5");
            responseForm.setReason("NO BCO Found");
            result = formResponse(responseForm);
            out.print(result);
            return mapping.findForward("");
            
        }
    }
    
    public String formResponse(FinoServiceResponseForm response){
        String resp ="";
        resp+="<TP_GATEWAY>";
        resp += "<STATUS>"+response.getStatus()+"</STATUS>";
        resp += "<REASON>"+response.getReason()+"</REASON>";
        resp += "</TP_GATEWAY>";
        return resp;
    }
    
    public boolean validateBcoMobile(String bcoMobile){
        TransactionDao tDao = new TransactionDao();
//        BCOProfileDao bcoprofileDao = null;
        try{
            int bcoId = tDao.getBcoId(bcoMobile);
            String bcoBank = tDao.getBCOBank(bcoMobile);
//            BCOLoginForm bcoLoginForm = bcoprofileDao.getBcoProfile(bcoMobile);
//            System.out.println(bcoLoginForm);
            if(bcoId != 0){
                if(bcoBank.equalsIgnoreCase("SKO")){
                    if(isFinoSKO(bcoId)){
                        logger.info("SKO Belongs to FINO Bank");
                        return true;
                    }else{
                        logger.info("SKO not belongs to FINO Bank");
                        return false;
                    }
                }else{
                    logger.info("You are not Authorised to do Login");
                    return false;
                }
            }else{
                logger.info("No BcoProfile found");
                return false;
            }
        }catch(Exception ex){
            ex.printStackTrace();
            
             return false;
        }
    }
    
     public boolean isFinoSKO(int bcoId){
        RBL_BC_CSR_MappingDao mappingDao = new RBL_BC_CSR_MappingDao();
            if (!mappingDao.getMappingData(bcoId)) {
                return true;
            }
            return false;
    }
}
