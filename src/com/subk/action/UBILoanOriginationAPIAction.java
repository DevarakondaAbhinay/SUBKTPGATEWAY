/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.core.UBILoanProductsSingleton;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBICreditBureauDao;
import com.subk.dao.UBILoanDao;
import com.subk.dao.UBITempLoanOriginationDAO;
import com.subk.form.CreditBureauData;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.LoanOrigination;
import com.subk.form.UBILoanProduct;
import com.subk.form.UBILoanProductResponse;
import com.subk.form.UBIOPCIBILResponse;
import com.subk.form.UBITempLoanOrigination;
import com.subk.form.UBITempLoanOriginationResponse;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.HOLCValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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
public class UBILoanOriginationAPIAction extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBILoanOriginationAPIAction.class);
    
    public ActionForward origination(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction Origination  #########  ");
        UBITempLoanOrigination loanResponse=new UBITempLoanOrigination();
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        
        out = response.getWriter();
        InputStream is = request.getInputStream();
        /////////////////////////
        /*java.util.Scanner s = new java.util.Scanner(is);
        s.useDelimiter("\\A");

    String streamString = s.hasNext() ? s.next() : "";
    logger.info("INPUT S="+streamString);*/
        //////////////////////
        UBITempLoanOrigination loan=(UBITempLoanOrigination)new JAXBUtil().convertInputStreamToObject(is, UBITempLoanOrigination.class);
        loginId=loan.getLoginId();
        password=loan.getPassword();
        designation=loan.getDesignation();
        
        System.out.println("@@@@@@@@@@@TEMP: "+loan.getTempApplicationNo());
        System.out.println("@@@@@@@@@MOBILE: "+loan.getMobileNo());
        System.out.println("@@@@@@@@@@@@permVillage: "+loan.getPermVillage());
        System.out.println("@@@@@@@@@@@@getEkyc_AuthCode: "+loan.getEkyc_AuthCode());
         System.out.println("@@@@@@@@@@@@getEkyc_createdDatetime: "+loan.getEkyc_createdDatetime());
         
        logger.info("Appl1Age(Without Base64)="+loan.getAppl1Age());
        logger.info("Education(Without Base64)="+loan.getEducation());
        logger.info("CibilId="+loan.getCibilId());
        logger.info("Temp Obj.....................    "+loan.toString());
        
        if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    loanResponse.setStatus("S5");
                    loanResponse.setReason(loginDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
                    return mapping.findForward("");
                }

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    loanResponse.setStatus("S5");
                    loanResponse.setReason(staffVal.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }
            logger.info("TempApplicationNo="+loan.getTempApplicationNo());
            UBITempLoanOriginationDAO dAO=new UBITempLoanOriginationDAO();
            if(!loan.getTempApplicationNo().equalsIgnoreCase("false")){
                    dAO.updateOriginationData(loan);
                    loanResponse.setTempApplicationNo(Base64Coder.encodeString(loan.getTempApplicationNo()));
            }
            else{
                   UBICreditBureauDao cbDao=new UBICreditBureauDao();
                   CreditBureauData  cbData=(CreditBureauData)cbDao.loadObject(CreditBureauData.class, Long.parseLong(loan.getCibilId()));
                    if (cbData==null) {
                        logger.info("No CB data for CBID="+loan.getCibilId());
                        loanResponse.setStatus("S5");
                        loanResponse.setReason("No CB data for CBID="+loan.getCibilId());
                        out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
                        return mapping.findForward("");
                    }
                   long tempid=dAO.saveOriginationData(loan);  
                   loanResponse.setTempApplicationNo(Base64Coder.encodeString(String.valueOf(tempid)));
                   cbData.setCbStatus(UBILoanConstants.COMPLETED);
                   cbDao.updateAndFlush(cbData);
            }
            if(dAO.getReason()!=null){
                loanResponse.setStatus("S5");
                loanResponse.setReason(dAO.getReason());
                out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
                return mapping.findForward("");
            }
                
            dAO.closeAllConnections();
        loanResponse.setStatus("00");
        loanResponse.setReason("SUCCESS");
        loanResponse.setDesignation(Base64Coder.encodeString(designation));
        loanResponse.setLoginId(Base64Coder.encodeString(loginId));
        loanResponse.setPassword(Base64Coder.encodeString(password));
        /*System.out.println("In Action get Temp ID="+loanResponse.getTempApplicationNo());
        loanResponse.setTempApplicationNo(loanResponse.getTempApplicationNo());*/
        out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
        logger.info("Response="+new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
        return mapping.findForward("");
    }
    
    public ActionForward getAllDraftApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getAllDraftApplications  #########  ");
        String drafts = null;
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        HashMap resMap=new HashMap();
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        
        out = response.getWriter();
        InputStream is = request.getInputStream();
        UBITempLoanOrigination loan=(UBITempLoanOrigination)new JAXBUtil().convertInputStreamToObject(is, UBITempLoanOrigination.class);
        loginId=loan.getLoginId();
        password=loan.getPassword();
        designation=loan.getDesignation();
        
        
        if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    resMap.put("Status", "S5");
                    resMap.put("Reason", loginDao.getReason());
                    resMap.put("Loans", "");
                    finalResp = xmlGen.response(resMap);
                    out.print(finalResp);
                    return mapping.findForward("");
                }

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    resMap.put("Status", "S5");
                    resMap.put("Reason", staffVal.getReason());
                    resMap.put("Loans", "");
                    finalResp = xmlGen.response(resMap);
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }
            
            UBITempLoanOriginationDAO dAO=new UBITempLoanOriginationDAO();
            drafts=dAO.getDraftAllApplicationDetails(loginId);
            dAO.closeAllConnections();
            if(drafts !=null && !drafts.equals("")){ 
                drafts = drafts.substring(0, drafts.length()-1);
                resMap.put("Loans", drafts);
                resMap.put("Status", "00");
                resMap.put("Reason", "SUCCESS");
            }else{
                resMap.put("Loans", "");
                resMap.put("Status", "S5");
                resMap.put("Reason", "No Data Found");
            }
            finalResp = xmlGen.response(resMap);
            out.print(finalResp);
             logger.info("Response="+finalResp);
            return mapping.findForward("");
    }
    
    public ActionForward getDraftApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getDraftApplication  #########  ");
        UBITempLoanOriginationResponse loanResponse=new UBITempLoanOriginationResponse();
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String applNo="";
        String readLine="";
        HibernateDAO hDao = null;
        
        out = response.getWriter();
        InputStream is = request.getInputStream();
        /*BufferedReader br = new BufferedReader(new InputStreamReader(is));
        while (((readLine = br.readLine()) != null)) {
logger.info("request="+readLine);
}*/
        UBITempLoanOrigination loan=(UBITempLoanOrigination)new JAXBUtil().convertInputStreamToObject(is, UBITempLoanOrigination.class);
        loginId=loan.getLoginId();
        password=loan.getPassword();
        designation=loan.getDesignation();
        applNo= loan.getTempApplicationNo();
        log.info("TEMP APPLICATION NO: "+applNo);
        
        
        if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    loanResponse.setStatus("S5");
                    loanResponse.setReason(loginDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
                    return mapping.findForward("");
                }

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    loanResponse.setStatus("S5");
                    loanResponse.setReason(staffVal.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }
            
            UBITempLoanOriginationDAO dAO=new UBITempLoanOriginationDAO();
            UBITempLoanOriginationResponse loanOrigination=dAO.getDraftApplicationDetails(applNo);
            dAO.closeAllConnections();
            if(loanOrigination!=null){
                    loanResponse=loanOrigination;
            }
            else{
                  loanResponse.setStatus("S5");
                  loanResponse.setReason("No Data Found for Temp APP ID"+applNo);
                    out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOriginationResponse.class));
                    return mapping.findForward("");
            }
        loanResponse.setStatus("00");
        loanResponse.setReason("SUCCESS");
        loanResponse.setDesignation(Base64Coder.encodeString(designation));
        loanResponse.setLoginId(Base64Coder.encodeString(loginId));
        loanResponse.setPassword(Base64Coder.encodeString(password));
        loanResponse.setTempApplicationNo((applNo));
        logger.info("response="+new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOriginationResponse.class));
        out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOriginationResponse.class));
        return mapping.findForward("");
    }
    
    public ActionForward deleteDraftApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction deleteDraftApplication  #########  ");
        UBITempLoanOrigination loanResponse=new UBITempLoanOrigination();
        PrintWriter out = null;
        String TempApplicationNo = null;
        
        out = response.getWriter();
        InputStream is = request.getInputStream();
      
        UBITempLoanOrigination loan=(UBITempLoanOrigination)new JAXBUtil().convertInputStreamToObject(is, UBITempLoanOrigination.class);
        TempApplicationNo=loan.getTempApplicationNo();
        logger.info("Deleting TempApplicationNo="+TempApplicationNo);
            
        UBITempLoanOriginationDAO dAO=new UBITempLoanOriginationDAO();
        if(dAO.deleteDraftApplicationDetails(TempApplicationNo)){
            loanResponse.setStatus("00");
            loanResponse.setReason("SUCCESS");
            logger.info("TempApplicationNo "+TempApplicationNo+" was deleted success");
        }else{
            loanResponse.setStatus("S5");
            loanResponse.setReason("TempApplicationNo not yet deleted");
            logger.info("TempApplicationNo "+TempApplicationNo+" was deleted Fail");
        }
        dAO.closeAllConnections();
               
        out.print(new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
        logger.info("Response="+new JAXBUtil().convertObjectToXml(loanResponse, UBITempLoanOrigination.class));
        
         return mapping.findForward("");
    }
    public ActionForward getUBILoanProducts(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getUBILoanProducts  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
            
            if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");

                }
            }else if("HOLC".equalsIgnoreCase(designation)){
                HOLCValidator validator=new HOLCValidator();
                if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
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

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }
            UBILoanProductResponse productResponse=new UBILoanProductResponse();
            productResponse.setStatus("00");
            productResponse.setReason("Success");
            productResponse.setLoanProducts((List<UBILoanProduct>)UBILoanProductsSingleton.getUBILoanProductsList());
            //finalResp = new JAXBUtil().convertObjectToXml(productResponse, UBILoanProductResponse.class);
            out.print(new Gson().toJson(productResponse));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
    public ActionForward getUBILoanProductByProcCode(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getUBILoanProducts  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String procCode=null;
        String finalResp = "";
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                procCode= Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PRODUCTCODE));
                
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
            
            if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");

                }
            }else if("HOLC".equalsIgnoreCase(designation)){
                HOLCValidator validator=new HOLCValidator();
                if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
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

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }
            UBILoanDao loanDao=new UBILoanDao();
            UBILoanProduct loanProduct=loanDao.getUBILoanProductByProcCode(Long.parseLong(procCode));
            UBILoanProductResponse productResponse=new UBILoanProductResponse();
            productResponse.setStatus("00");
            productResponse.setReason("Success");
            productResponse.setLoanProduct(loanProduct);
            productResponse.setLoanProducts(Arrays.asList(loanProduct));
            //finalResp = new JAXBUtil().convertObjectToXml(productResponse, UBILoanProductResponse.class);
            out.print(new Gson().toJson(productResponse));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
    public ActionForward getPendingForReviewCountForHOLC(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getPendingForReviewCountForHOLC  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
            HOLCValidator validator=new HOLCValidator();
            if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
            }
            UBILoanDao loanDao=new UBILoanDao();
            int ApplicationsCount=loanDao.getHOLCPendingApplicationsCount();
            logger.info("ApplicationsCount="+ApplicationsCount);
            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put("ApplicationsCount", ApplicationsCount);
            finalResp = xmlGen.response(map);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
    public ActionForward getPendingForReviewForHOLC(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getPendingForReviewForHOLC  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String paginationData[]=new String[2];
        String currentRecord="";
        String entriesPerPage="";
        String finalResp = "";
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                paginationData=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PAGINATIONDATA)).split(",");
                currentRecord=paginationData[0];
                entriesPerPage=paginationData[1];
          
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
            HOLCValidator validator=new HOLCValidator();
            if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
            }
            UBILoanDao loanDao=new UBILoanDao();
            List<LoanOrigination> list=loanDao.getHOLCPendingApplications(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            
            UBILoanProductResponse productResponse=new UBILoanProductResponse();
            productResponse.setStatus("00");
            productResponse.setReason("Success");
            productResponse.setLoanApplications(loanDao.getLoans(list));
            finalResp = new Gson().toJson(productResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
//    public ActionForward getPendingForCIBILClearenceCount(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBILoanOriginationAPIAction getPendingForCIBILClearenceCount  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
//        String finalResp = "";
//        HibernateDAO hDao = null;
//        UBICreditBureauDao cbDao=null;
//        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
//        try{
//            out = response.getWriter();
//            try {
//                InputStream is = request.getInputStream();
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
//                logger.debug("map:" + map);
//                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
//                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
//                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
//                
//                Iterator<String> it = map.keySet().iterator();
//                String key = null;
//                while (it.hasNext()) {
//                    key = it.next();
//                    try {
//                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
//                    } catch (Exception e) {
//                    }
//                }
//                
//            } catch (Exception e) {
//                e.printStackTrace();
//                //logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
//                out.print(out);
//                return mapping.findForward("");
//            }
//            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
//                FieldStaffValidator staffVal = new FieldStaffValidator();
//                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
//                        logger.info(staffVal.getReason());
//                        finalResp = xmlGen.response("S5", staffVal.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else if(UBILoanConstants.HOLC.equalsIgnoreCase(designation)){
//                HOLCValidator validator=new HOLCValidator();
//                if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
//                        logger.info(validator.getReason());
//                        finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else {
//                logger.info("Invalid staff Designation");
//                finalResp = xmlGen.response("S5", "Invalid staff Designation");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//            cbDao=new UBICreditBureauDao();
//            int ApplicationsCount=cbDao.getPendingForCIBILClearenceCount();
//            logger.info("ApplicationsCount="+ApplicationsCount);
//            HashMap map = new HashMap();
//            map.put("Status", "00");
//            map.put("Reason", "Success");
//            map.put("ApplicationsCount", ApplicationsCount);
//            finalResp = xmlGen.response(map);
//
//            out.print(finalResp);
//            return mapping.findForward("");
//        } catch (Exception e) {
//            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
//            out.print(finalResp);
//            return mapping.findForward("");
//        } finally {
////            if (histDao != null) {
////                histDao.closeDBConnections();
////            }
////
////            if (hDao != null) {
////                hDao.closeDBConnections();
////            }
////            if (savingDao != null) {
////                savingDao.closeDBConnections();
////            }
//
//            logger.info("Final response:" + finalResp);
//            logger.info("--------- END -----------");
//        }
//    }
//    public ActionForward getPendingForCIBILClearence(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBILoanOriginationAPIAction getPendingForCIBILClearence  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
//        String paginationData[]=new String[2];
//        String currentRecord="";
//        String entriesPerPage="";
//        String finalResp = "";
//        HibernateDAO hDao = null;
//        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
//        try{
//            out = response.getWriter();
//            try {
//                InputStream is = request.getInputStream();
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
//                logger.debug("map:" + map);
//                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
//                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
//                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
//                paginationData=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PAGINATIONDATA)).split(",");
//                currentRecord=paginationData[0];
//                entriesPerPage=paginationData[1];
//          
//                Iterator<String> it = map.keySet().iterator();
//                String key = null;
//                while (it.hasNext()) {
//                    key = it.next();
//                    try {
//                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
//                    } catch (Exception e) {
//                    }
//                }
//                
//            } catch (Exception e) {
//                e.printStackTrace();
//                //logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
//                out.print(out);
//                return mapping.findForward("");
//            }
//            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
//                FieldStaffValidator staffVal = new FieldStaffValidator();
//                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
//                        logger.info(staffVal.getReason());
//                        finalResp = xmlGen.response("S5", staffVal.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else if(UBILoanConstants.HOLC.equalsIgnoreCase(designation)){
//                HOLCValidator validator=new HOLCValidator();
//                if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
//                        logger.info(validator.getReason());
//                        finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else {
//                logger.info("Invalid staff Designation");
//                finalResp = xmlGen.response("S5", "Invalid staff Designation");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//            UBICreditBureauDao bureauDao=new UBICreditBureauDao();
//            List<CreditBureauData> list=bureauDao.getPendingForCIBILClearence(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
//            logger.info("list.size()="+list.size());
//            
//            UBIOPCIBILResponse cibilResponse=new UBIOPCIBILResponse();
//            cibilResponse.setStatus("00");
//            cibilResponse.setReason("Success");
//            cibilResponse.setBureauApplications(bureauDao.getApplications(list));
//            finalResp = new JAXBUtil().convertObjectToXml(cibilResponse, UBIOPCIBILResponse.class);
//            out.print(finalResp);
//            return mapping.findForward("");
//        } catch (Exception e) {
//            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
//            out.print(finalResp);
//            return mapping.findForward("");
//        } finally {
////            if (histDao != null) {
////                histDao.closeDBConnections();
////            }
////
////            if (hDao != null) {
////                hDao.closeDBConnections();
////            }
////            if (savingDao != null) {
////                savingDao.closeDBConnections();
////            }
//
//            logger.info("Final response:" + finalResp);
//            logger.info("--------- END -----------");
//        }
//    }
    
//    public ActionForward submitCreditBureauApplication(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBIOPWebPortalServicesAction submitCreditBureauApplication  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
//        Long cbId=0l;
//        String holcRemarks=null;
//        String verificationStatus = null;
//        String finalResp = "";
//        HibernateDAO hDao = null;
//        UBICreditBureauDao cbDao=null;
//        CreditBureauData cbData=null;
//        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
//        try{
//            out = response.getWriter();
//            try {
//                InputStream is = request.getInputStream();
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
//                logger.debug("map:" + map);
//                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
//                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
//                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
//                cbId=Long.parseLong(Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILID)));
//                holcRemarks=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.HOLCREMARKS));
//                verificationStatus = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.VERIFICATIONSSTATUS));
//                
//                Iterator<String> it = map.keySet().iterator();
//                String key = null;
//                while (it.hasNext()) {
//                    key = it.next();
//                    try {
//                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
//                    } catch (Exception e) {
//                    }
//                }
//                
//            } catch (Exception e) {
//                e.printStackTrace();
//                //logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
//                out.print(out);
//                return mapping.findForward("");
//            }
//            HOLCValidator validator=new HOLCValidator();
//            if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
//                    logger.info(validator.getReason());
//                    finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
//                    out.print(finalResp);
//                    return mapping.findForward("");
//            }
//            cbDao=new UBICreditBureauDao();
//            cbData=(CreditBureauData)cbDao.loadObject(CreditBureauData.class, cbId);
//            if (cbData==null) {
//                logger.info("No CB data for CBID="+cbId);
//                finalResp = xmlGen.response("S5", "No CB data for CBID="+cbId);
//                out.print(finalResp);
//                return mapping.findForward("");
//
//            }
//            if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)){
//                cbData.setHolcVerificationStatus(UBILoanConstants.APPROVED);
//                cbData.setCbStatus(UBILoanConstants.APPROVED);
//            }else if(UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus)){
//                cbData.setHolcVerificationStatus(UBILoanConstants.REJECTED);
//                cbData.setCbStatus(UBILoanConstants.REJECTED);
//            }
//            cbData.setHolcUpdatedDatetime(DateTimeUtil.getDateTime());
//            cbData.setHolcRemarks(holcRemarks);
//            
//            cbDao.updateAndFlush(cbData);
//            
//            HashMap map = new HashMap();
//            map.put("Status", "00");
//            map.put("Reason", "Success");
//            finalResp = xmlGen.response(map);
//
//            out.print(finalResp);
//            return mapping.findForward("");
//        } catch (Exception e) {
//            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
//            out.print(finalResp);
//            return mapping.findForward("");
//        } finally {
////            if (histDao != null) {
////                histDao.closeDBConnections();
////            }
////
////            if (hDao != null) {
////                hDao.closeDBConnections();
////            }
////            if (savingDao != null) {
////                savingDao.closeDBConnections();
////            }
//
//            logger.info("Final response:" + finalResp);
//            logger.info("--------- END -----------");
//        }
//    }
//    public ActionForward getHOLCCIBILApplicationsCount(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBILoanOriginationAPIAction getHOLCCIBILApplicationsCount  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
//        String verificationStatus = null;
//        String finalResp = "";
//        HibernateDAO hDao = null;
//        UBICreditBureauDao cbDao=null;
//        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
//        try{
//            out = response.getWriter();
//            try {
//                InputStream is = request.getInputStream();
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
//                logger.debug("map:" + map);
//                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
//                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
//                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
//                verificationStatus = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.VERIFICATIONSSTATUS));
//                
//                Iterator<String> it = map.keySet().iterator();
//                String key = null;
//                while (it.hasNext()) {
//                    key = it.next();
//                    try {
//                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
//                    } catch (Exception e) {
//                    }
//                }
//                
//            } catch (Exception e) {
//                e.printStackTrace();
//                //logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
//                out.print(out);
//                return mapping.findForward("");
//            }
//            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
//                FieldStaffValidator staffVal = new FieldStaffValidator();
//                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
//                        logger.info(staffVal.getReason());
//                        finalResp = xmlGen.response("S5", staffVal.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else if(UBILoanConstants.HOLC.equalsIgnoreCase(designation)){
//                HOLCValidator validator=new HOLCValidator();
//                if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
//                        logger.info(validator.getReason());
//                        finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else {
//                logger.info("Invalid staff Designation");
//                finalResp = xmlGen.response("S5", "Invalid staff Designation");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//            cbDao=new UBICreditBureauDao();
//            int ApplicationsCount=0;
//            if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)||UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus))
//                ApplicationsCount=cbDao.getHOLCCIBIApplicationsCount(verificationStatus);
//            logger.info("ApplicationsCount="+ApplicationsCount);
//            HashMap map = new HashMap();
//            map.put("Status", "00");
//            map.put("Reason", "Success");
//            map.put("ApplicationsCount", ApplicationsCount);
//            finalResp = xmlGen.response(map);
//
//            out.print(finalResp);
//            return mapping.findForward("");
//        } catch (Exception e) {
//            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
//            out.print(finalResp);
//            return mapping.findForward("");
//        } finally {
////            if (histDao != null) {
////                histDao.closeDBConnections();
////            }
////
////            if (hDao != null) {
////                hDao.closeDBConnections();
////            }
////            if (savingDao != null) {
////                savingDao.closeDBConnections();
////            }
//
//            logger.info("Final response:" + finalResp);
//            logger.info("--------- END -----------");
//        }
//    }
//    public ActionForward getHOLCCIBILApplications(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBILoanOriginationAPIAction getHOLCCIBILApplications  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
//        String verificationStatus = null;
//        String paginationData[]=new String[2];
//        String currentRecord="";
//        String entriesPerPage="";
//        String finalResp = "";
//        HibernateDAO hDao = null;
//        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
//        try{
//            out = response.getWriter();
//            try {
//                InputStream is = request.getInputStream();
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
//                logger.debug("map:" + map);
//                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
//                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
//                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
//                verificationStatus = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.VERIFICATIONSSTATUS));
//                paginationData=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PAGINATIONDATA)).split(",");
//                currentRecord=paginationData[0];
//                entriesPerPage=paginationData[1];
//          
//                Iterator<String> it = map.keySet().iterator();
//                String key = null;
//                while (it.hasNext()) {
//                    key = it.next();
//                    try {
//                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
//                    } catch (Exception e) {
//                    }
//                }
//                
//            } catch (Exception e) {
//                e.printStackTrace();
//                //logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
//                out.print(out);
//                return mapping.findForward("");
//            }
//            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
//                FieldStaffValidator staffVal = new FieldStaffValidator();
//                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
//                        logger.info(staffVal.getReason());
//                        finalResp = xmlGen.response("S5", staffVal.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else if(UBILoanConstants.HOLC.equalsIgnoreCase(designation)){
//                HOLCValidator validator=new HOLCValidator();
//                if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
//                        logger.info(validator.getReason());
//                        finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                }
//            }else {
//                logger.info("Invalid staff Designation");
//                finalResp = xmlGen.response("S5", "Invalid staff Designation");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//            UBICreditBureauDao bureauDao=new UBICreditBureauDao();
//            List<CreditBureauData> list=new ArrayList<CreditBureauData>();
//            if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)||UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus))
//                list=bureauDao.getHOLCCIBILApplications(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage),verificationStatus);
//            logger.info("list.size()="+list.size());
//            
//            UBIOPCIBILResponse cibilResponse=new UBIOPCIBILResponse();
//            cibilResponse.setStatus("00");
//            cibilResponse.setReason("Success");
//            cibilResponse.setBureauApplications(bureauDao.getApplications(list));
//            finalResp = new JAXBUtil().convertObjectToXml(cibilResponse, UBIOPCIBILResponse.class);
//            out.print(finalResp);
//            return mapping.findForward("");
//        } catch (Exception e) {
//            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
//            out.print(finalResp);
//            return mapping.findForward("");
//        } finally {
////            if (histDao != null) {
////                histDao.closeDBConnections();
////            }
////
////            if (hDao != null) {
////                hDao.closeDBConnections();
////            }
////            if (savingDao != null) {
////                savingDao.closeDBConnections();
////            }
//
//            logger.info("Final response:" + finalResp);
//            logger.info("--------- END -----------");
//        }
//    }
    public ActionForward getApplicationsCountForHOLC(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getPendingForReviewCountForHOLC  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String applicationStatus=null;
        String finalResp = "";
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationStatus=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONSTATUS));
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
            HOLCValidator validator=new HOLCValidator();
            if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
            }
            UBILoanDao loanDao=new UBILoanDao();
            int ApplicationsCount=loanDao.getHOLCApplicationsCount(applicationStatus);
            logger.info("ApplicationsCount="+ApplicationsCount);
            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put("ApplicationsCount", ApplicationsCount);
            finalResp = xmlGen.response(map);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
    public ActionForward getApplicationsForHOLC(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanOriginationAPIAction getPendingForReviewForHOLC  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String paginationData[]=new String[2];
        String currentRecord="";
        String entriesPerPage="";
        String applicationStatus=null;
        String finalResp = "";
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationStatus=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONSTATUS));
                paginationData=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PAGINATIONDATA)).split(",");
                currentRecord=paginationData[0];
                entriesPerPage=paginationData[1];
          
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
            HOLCValidator validator=new HOLCValidator();
            if (!validator.validateHOLCProfile(Integer.parseInt(loginId), password, designation)) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response(validator.getStatus(), validator.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
            }
            UBILoanDao loanDao=new UBILoanDao();
            List<LoanOrigination> list=loanDao.getHOLCApplications(applicationStatus,Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            
            UBILoanProductResponse productResponse=new UBILoanProductResponse();
            productResponse.setStatus("00");
            productResponse.setReason("Success");
            productResponse.setLoanApplications(loanDao.getLoans(list));
            finalResp = new Gson().toJson(productResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
