/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.TransactionDao;
import com.subk.fino.FinoRegistrationForm;
import com.subk.util.FinoRegistrationProcessor;
import com.subk.fino.FinoServiceResponseForm;
import com.subk.form.AEPS_TransactionForm;
import com.subk.util.ParseInputStream;
import com.subk.util.TransactionProcessor;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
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
public class FinoRegistrationAction extends Action{
    
     private Logger logger = Logger.getLogger(FinoRegistrationAction.class);


    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## FINORegistrationAction #########  ");
        PrintWriter out = null; 
        String result = null;
        TransactionProcessor transProcessor = null;
        TransactionDao tDao = new TransactionDao();
//        FinoRegistrationProcessor finoRegistrationProcessor = new FinoRegistrationProcessor();
        FinoRegistrationForm responseForm = new FinoRegistrationForm();
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("TP_GATEWAY");
        String bcoMobile = null;
        String aadharNo = null;
        AEPS_TransactionForm aepsForm = new AEPS_TransactionForm();
//        FinoRegistrationForm regForm = new FinoRegistrationForm();
        
        
        String bcoID = "";
        String bioData = "";
        String latitude = "";
        String longitude = "";
        String ipAddress = "";
        String deviceNo ="";
//        String serviceProvider = null;
//        
//        HibernateDAO hDao = null;
        BCOProfileDao profileDao = new BCOProfileDao();
        try{
            out = response.getWriter();
           
            
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                System.out.println(map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
//                while (it.hasNext()) {
//                    key = it.next();
//                    try {
//                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
//                    } catch (Exception e) {
//                    }
//                }
                
                if(map.get("BCO_MOBILE") != null && !"".equalsIgnoreCase(map.get("BCO_MOBILE"))){
                    bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE"));
                }
                logger.info("Bco Mobile: "+bcoMobile);
                
                if(Base64Coder.decodeString(map.get("ADHAAR_NO")).length() == 12 && Base64Coder.decodeString(map.get("ADHAAR_NO")) != null){
                    aadharNo = Base64Coder.decodeString(map.get("ADHAAR_NO"));
                    logger.info("AadharNumber: XXXXXXXX"+aadharNo.substring(8, 12));
                }
                
                if(bcoMobile == null || ("".equalsIgnoreCase(bcoMobile)) || (bcoMobile.length()!=10)){
                    responseForm.setStatus("S5");
                    responseForm.setReason("Invalid BcoMobile Number");
                    result = FormResponse(responseForm);
                    out.print(result);
                    return mapping.findForward("");
                }
                
                if(map.get("BIO_DATA") == null || "".equalsIgnoreCase(map.get("BIO_DATA"))){
                    responseForm.setStatus("S5");
                    responseForm.setReason("Finger Data is Missing");
                    result = FormResponse(responseForm);
                    out.print(result);
                    return mapping.findForward("");
                }else{
                    bioData = map.get("BIO_DATA");
                }
                
                if(map.get("LATITUDE") != null || !"".equalsIgnoreCase(map.get("LATITUDE"))){
                    latitude = Base64Coder.decodeString(map.get("LATITUDE"));
                }
                
                if(map.get("LONGITUDE") != null || !"".equalsIgnoreCase(map.get("LONGITUDE"))){
                    longitude = Base64Coder.decodeString(map.get("LONGITUDE"));
                }
                
                if(map.get("IPADDRESS") != null || !"".equalsIgnoreCase(map.get("IPADDRESS"))){
                    ipAddress = Base64Coder.decodeString(map.get("IPADDRESS"));
                }
            
                
                if(map.get("DEVICE_NO") != null || !"".equalsIgnoreCase(map.get("DEVICE_NO"))){
                    deviceNo = Base64Coder.decodeString(map.get("DEVICE_NO"));
                }else{
                    deviceNo = "0";
                }
                 
                 
                
            }catch(Exception ex){
                ex.printStackTrace();
                
            }
            
            BCOLoginForm bcoProfile = profileDao.getBcoProfile(bcoMobile);
            
            if((bcoProfile.getAadhaarNo() == null || "".equalsIgnoreCase(bcoProfile.getAadhaarNo())) && ("".equalsIgnoreCase(aadharNo) || aadharNo == null)){
                responseForm.setStatus("S5");
                responseForm.setReason("AadharNo not found in DataBase, please provide");
                result = FormResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }else if(( bcoProfile.getAadhaarNo() == null || "".equalsIgnoreCase(bcoProfile.getAadhaarNo())) && (!"".equalsIgnoreCase(aadharNo) && aadharNo.length() ==12)){
                boolean isAadharUpdated = profileDao.updateBcoAadharNo(aadharNo, bcoMobile);
                if(!isAadharUpdated){
                    responseForm.setStatus("S5");
                    responseForm.setReason("unable to update Aadhar Number");
                    result = FormResponse(responseForm);
                    out.print(result);
                    return mapping.findForward("");
                }
            }
            
            String dbAadhar = profileDao.getBcAadhaarNo(bcoProfile.getBcoID());
            if(aadharNo != null || !"".equalsIgnoreCase(aadharNo)){
                if(!aadharNo.equalsIgnoreCase(dbAadhar) ){
                    logger.info("Reason: AadharNumber misMatch");
                    responseForm.setStatus("S5");
                    responseForm.setReason("AadharNumber misMatch. Please contact Support Team");
                    result = FormResponse(responseForm);
                    out.print(result);
                    return mapping.findForward("");
            }
            }
            
            aepsForm.setSrcAadhaarNo(aadharNo);
            aepsForm.setBcoMobile(bcoMobile);
            aepsForm.setPidData(bioData);
            aepsForm.setLatitude(latitude);
            aepsForm.setLongitude(longitude);
            aepsForm.setIpAddress(ipAddress);
            aepsForm.setImeiMac("0");
            aepsForm.setDeviceNo(deviceNo);
            transProcessor = new FinoRegistrationProcessor(aepsForm);
            
            if(aepsForm.getStatus() != null || "".equalsIgnoreCase(aepsForm.getStatus())){
                responseForm.setStatus(aepsForm.getStatus());
                responseForm.setReason(aepsForm.getReason());
                responseForm.setRefId(aepsForm.getSwitchRRN());
                result = FormResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }
        }catch(Exception ex){
            ex.printStackTrace();
            responseForm.setStatus("S5");
            responseForm.setReason("Unable to Process");
            result = FormResponse(responseForm);
            out.print(result);
            return mapping.findForward("");
        }  
        responseForm.setStatus("S5");
        responseForm.setReason("Unable to Process");
        result = FormResponse(responseForm);
        out.print(result);
        return mapping.findForward("");
    }
    
    public String FormResponse(FinoRegistrationForm response){
        String resp="";
        resp += "<TPGATEWAY>";
        resp += "<STATUS>"+response.getStatus()+"</STATUS>";
        resp += "<REASON>"+response.getReason()+"</REASON>";
        resp += "<REFID>"+response.getRefId()+"</REFID>";
        resp += "</TPGATEWAY>";
        return resp;
    }
}
