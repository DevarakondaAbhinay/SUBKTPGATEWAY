/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.FS_TransactionDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBILoanDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.dao.UBILoanUpdateDao;
import com.subk.form.AppraisalCreditScore;
import com.subk.form.FXAppraisalForm;
import com.subk.form.FXAppraisalPlusForm;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.HolcApprovels;
import com.subk.form.LoanOrigination;
import com.subk.form.LoanOriginationForm;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanImageConverter;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.HOLCValidator;
import com.subk.validator.UBILoan_Appraisal_GuarantorValidator;
import com.subk.validator.UBILoan_Appraisal_Validator;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.UnmarshalException;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.xml.sax.SAXParseException;

/**
 *
 * @author Suresh
 */
public class UBILoanFXAppraisalAPIAction extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBILoanFXAppraisalAPIAction.class);
    
    public ActionForward saveOrUpdateFXAppraisalDetailsInMultiPart(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction saveOrUpdateFXAppraisalDetailsInMultiPart  #########  ");
        PrintWriter out = null;
        InputStream is=null;
        HibernateDAO hDao = null;
        UBILoanReportsDao reportsDao=null;
        FS_TransactionDao fsDao=null;
        UBILoanUpdateDao updateDao =null;
        CSCProfileDao loginDao=null;
        
        FXAppraisalForm appraisalFormRequest=new FXAppraisalForm();
        FXAppraisalForm appraisalFormResponse=new FXAppraisalForm();
        FXAppraisalPlusForm appraisalPlusForm=new FXAppraisalPlusForm();
        try{
            out = response.getWriter();
            //is = request.getInputStream();
            List<FileItem> items = new ServletFileUpload(new DiskFileItemFactory()).parseRequest(request);
                logger.info("Received Fields:" + items);
                HashMap<String, String> map = new HashMap<String, String>();
                for (FileItem item : items) {
                    if (item.isFormField()) {
                        String fieldname = item.getFieldName();
                        String fieldvalue = item.getString();
                        logger.info("FieldName:" + fieldname + ";  fieldvalue:" + fieldvalue);
                        map.put(fieldname, fieldvalue);
                        fieldvalue = fieldvalue.trim();
                    } else {
                        String fieldname = item.getFieldName();
                        String filename = FilenameUtils.getName(item.getName());
                        // InputStream filecontent = item.getInputStream();
                        logger.info("fieldname:" + fieldname);
                        logger.info("filename:" + filename);
                        byte[] bytes = IOUtils.toByteArray(item.getInputStream());
                        map.put(fieldname, Base64Coder.encodeString(String.valueOf(Base64Coder.encode(bytes))));
                    }
                }
                logger.info("map:" + map);
            ////////////
           /*java.util.Scanner s = new java.util.Scanner(is);
        s.useDelimiter("\\A");

    String streamString = s.hasNext() ? s.next() : "";
    logger.info("INPUT S="+streamString);*/
            ////////
            appraisalFormRequest=(FXAppraisalForm)new JAXBUtil().convertXmlToObject(map.get("data"), FXAppraisalForm.class);
            appraisalFormRequest.setImageParameters(map);
            logger.info("INput Object="+appraisalFormRequest.toString());
            logger.debug("GuarantorITRLastYear1Upload="+appraisalFormRequest.getGuarantorITRLastYear1Upload());
            logger.debug("GuarantorITRLastYear2Upload="+appraisalFormRequest.getGuarantorITRLastYear2Upload());
            appraisalFormRequest=appraisalFormRequest.checkNullInDataAndDecodeModel();
           // appraisalFormRequest.decodeModel();
            logger.info("INput Object="+appraisalFormRequest.toString());
            logger.debug("GuarantorITRLastYear1Upload="+appraisalFormRequest.getGuarantorITRLastYear1Upload());
            logger.debug("GuarantorITRLastYear2Upload="+appraisalFormRequest.getGuarantorITRLastYear2Upload());
        }catch(IllegalArgumentException ia){
            logger.info("Exception:"+ia);
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Some of the Data not in Base64");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        logger.info("Request="+appraisalFormRequest.toString());
        String loginId = appraisalFormRequest.getLoginId();
        String password = appraisalFormRequest.getPassword();
        String designation = appraisalFormRequest.getDesignation();
        if(loginId==null||loginId==""||password==null||password==""||designation==null||designation==""){
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Login Details Mandatory in Request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        try{
        logger.info("LoginId:" + loginId);
        logger.info("Designation:" + designation);

            if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                 loginDao= new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());             
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(loginDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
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
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(staffVal.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }

             reportsDao= new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
              
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason("No BC mapped");
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
        
        if(appraisalFormRequest.getApplicationId()!=null){
            try{
            Long.parseLong(appraisalFormRequest.getApplicationId());
            }catch(NumberFormatException nfe){
                logger.info("Exception:"+nfe);
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason("ApplicationId is Not a Number");
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
        }else{
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("ApplicationId is Mandatory in request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        if(!FXAppraisalForm.SOURCED.WEB.toString().equalsIgnoreCase(appraisalFormRequest.getAppraisal_SourcedFrom())&&
           !FXAppraisalForm.SOURCED.TAB.toString().equalsIgnoreCase(appraisalFormRequest.getAppraisal_SourcedFrom()))
        {
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("SourcedFrom is Missing in request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        hDao=new HibernateDAO();
        
        logger.info("ApplicationId="+appraisalFormRequest.getApplicationId());
        /*List l=dAO.loadObjectsList(FXAppraisalForm.class,"ApplicationId",appraisalForm.getApplicationId());
        if(l.isEmpty()){
            logger.info("No record so save");
           dAO1.saveAndFlush(appraisalForm); 
        }
        else {
            logger.info("record so update");
           dAO1.updateAndFlush(appraisalForm);  
        }*/
        UBILoan_Appraisal_Validator validator = new UBILoan_Appraisal_Validator(appraisalFormRequest);
        if (!validator.isValid()) {
            appraisalFormResponse.setStatus(validator.getStatus());
            appraisalFormResponse.setReason(validator.getReason());
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        LoanOrigination loanOrigination=(LoanOrigination)hDao.loadObject(LoanOrigination.class, Long.parseLong(appraisalFormRequest.getApplicationId()));
        logger.info("SolId="+loanOrigination.getSolId());
        UBILoanImageConverter converter=new UBILoanImageConverter();
        converter.createFiles(appraisalFormRequest, loanOrigination.getSolId());
        appraisalPlusForm.setFxAppraisalPlusFormData(appraisalFormRequest);
        saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
//        hDao.saveOrUpdateObject(appraisalFormRequest);
//        if("101".equalsIgnoreCase(appraisalFormRequest.getProductCode())){
//            FXAppraisalPlusForm appraisalPlusForm=new FXAppraisalPlusForm();
//            appraisalPlusForm.setFxAppraisalPlusFormData(appraisalFormRequest);
//            hDao.saveOrUpdateObject(appraisalPlusForm);
//        }
        if(appraisalFormRequest.getSubmission()!=null && (appraisalFormRequest.getSubmission().equalsIgnoreCase("NotFinal")||appraisalFormRequest.getSubmission().equalsIgnoreCase("Final"))){
            //Credit Score here
            AppraisalCreditScore score = reportsDao.getCreditScoreForAppraisalApplication(appraisalFormRequest.getApplicationId());
            if (score == null) {
                logger.info("CreditScore details not fetched:" + reportsDao.getReason());
                appraisalFormRequest.setCredit_Score(String.valueOf(0.0));
                saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason(reportsDao.getReason());
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
            score.calculateCreditScores();
            logger.info("Score="+score.toString());
            appraisalFormRequest.setCredit_Score(String.valueOf(score.getCredit_Score()));
            saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
            if(score.getCredit_Score()<600){
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason("Credit Score is less,Appraisal Not Approved");
                appraisalFormResponse.setTotal_Weighted_Score(score.getTotal_Weighted_Score());
                appraisalFormResponse.setCredit_Score(String.valueOf(score.getCredit_Score()));
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
            logger.info("Appraisal Final Submit");
            updateDao= new UBILoanUpdateDao();
            if(appraisalFormRequest.getSubmission().equalsIgnoreCase("Final")){
                if (!updateDao.updateVerificationStatus(Long.valueOf(appraisalFormRequest.getApplicationId()), appraisalFormRequest.getDesignation(), UBILoanConstants.APPRAISALAPPROVED, null)) {
                    logger.info(updateDao.getReason());              
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(updateDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }
            }
            appraisalFormResponse.setTotal_Weighted_Score(score.getTotal_Weighted_Score());
            appraisalFormResponse.setCredit_Score(String.valueOf(score.getCredit_Score()));
        }else{
            saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
        }
        appraisalFormResponse.setStatus("00");
        appraisalFormResponse.setReason(SUCCESS);
        appraisalFormResponse.setApplicationId(appraisalFormRequest.getApplicationId());
        out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
        logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
        return mapping.findForward("");
        }catch(Exception e){
            logger.error("Error:" + MyException.getExceptionLog(e));
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Unable to process request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }finally{
           if(out!=null) 
            out.close();
           if(is!=null)
            is.close();
           if(hDao!=null)
            hDao.closeDBConnections();
           if(reportsDao!=null)
            reportsDao.closeDBConnections(); 
           if(fsDao!=null)
            fsDao.closeDBConnections();
           if(updateDao!=null)
            updateDao.closeDBConnections();
           if(loginDao!=null)
            loginDao.closeDBConnections();
            System.out.println("Finally close");
        }
    }
    
    public ActionForward saveOrUpdateFXAppraisalDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction saveOrUpdateFXAppraisalDetails  #########  ");
        PrintWriter out = null;
        InputStream is=null;
        HibernateDAO hDao = null;
        UBILoanReportsDao reportsDao=null;
        FS_TransactionDao fsDao=null;
        UBILoanUpdateDao updateDao =null;
        CSCProfileDao loginDao=null;
        
        FXAppraisalForm appraisalFormRequest=new FXAppraisalForm();
        FXAppraisalForm appraisalFormResponse=new FXAppraisalForm();
        FXAppraisalPlusForm appraisalPlusForm=new FXAppraisalPlusForm();
        try{
            out = response.getWriter();
            is = request.getInputStream();
            ////////////
           /*java.util.Scanner s = new java.util.Scanner(is);
        s.useDelimiter("\\A");

    String streamString = s.hasNext() ? s.next() : "";
    logger.info("INPUT S="+streamString);*/
            ////////
            appraisalFormRequest=(FXAppraisalForm)new JAXBUtil().convertInputStreamToObject(is, FXAppraisalForm.class);
            logger.info("INput Object="+appraisalFormRequest.toString());
            logger.debug("GuarantorITRLastYear1Upload="+appraisalFormRequest.getGuarantorITRLastYear1Upload());
            logger.debug("GuarantorITRLastYear2Upload="+appraisalFormRequest.getGuarantorITRLastYear2Upload());
            appraisalFormRequest=appraisalFormRequest.checkNullInDataAndDecodeModel();
           // appraisalFormRequest.decodeModel();
            logger.info("INput Object="+appraisalFormRequest.toString());
            logger.debug("GuarantorITRLastYear1Upload="+appraisalFormRequest.getGuarantorITRLastYear1Upload());
            logger.debug("GuarantorITRLastYear2Upload="+appraisalFormRequest.getGuarantorITRLastYear2Upload());
        }catch(UnmarshalException um){
            logger.info("Exception:"+um);
            um.printStackTrace();
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Request Xml not in Proper");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }catch(IllegalArgumentException ia){
            logger.info("Exception:"+ia);
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Some of the Data not in Base64");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        logger.info("Request="+appraisalFormRequest.toString());
        String loginId = appraisalFormRequest.getLoginId();
        String password = appraisalFormRequest.getPassword();
        String designation = appraisalFormRequest.getDesignation();
        if(loginId==null||loginId==""||password==null||password==""||designation==null||designation==""){
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Login Details Mandatory in Request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        try{
        logger.info("LoginId:" + loginId);
        logger.info("Designation:" + designation);

            if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                 loginDao= new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());             
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(loginDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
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
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(staffVal.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }

             reportsDao= new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
              
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason("No BC mapped");
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
        
        if(appraisalFormRequest.getApplicationId()!=null){
            try{
            Long.parseLong(appraisalFormRequest.getApplicationId());
            }catch(NumberFormatException nfe){
                logger.info("Exception:"+nfe);
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason("ApplicationId is Not a Number");
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
        }else{
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("ApplicationId is Mandatory in request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        if(!FXAppraisalForm.SOURCED.WEB.toString().equalsIgnoreCase(appraisalFormRequest.getAppraisal_SourcedFrom())&&
           !FXAppraisalForm.SOURCED.TAB.toString().equalsIgnoreCase(appraisalFormRequest.getAppraisal_SourcedFrom()))
        {
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("SourcedFrom is Missing in request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        hDao=new HibernateDAO();
        
        logger.info("ApplicationId="+appraisalFormRequest.getApplicationId());
        /*List l=dAO.loadObjectsList(FXAppraisalForm.class,"ApplicationId",appraisalForm.getApplicationId());
        if(l.isEmpty()){
            logger.info("No record so save");
           dAO1.saveAndFlush(appraisalForm); 
        }
        else {
            logger.info("record so update");
           dAO1.updateAndFlush(appraisalForm);  
        }*/
        UBILoan_Appraisal_Validator validator = new UBILoan_Appraisal_Validator(appraisalFormRequest);
        if (!validator.isValid()) {
            appraisalFormResponse.setStatus(validator.getStatus());
            appraisalFormResponse.setReason(validator.getReason());
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        LoanOrigination loanOrigination=(LoanOrigination)hDao.loadObject(LoanOrigination.class, Long.parseLong(appraisalFormRequest.getApplicationId()));
        logger.info("SolId="+loanOrigination.getSolId());
        UBILoanImageConverter converter=new UBILoanImageConverter();
        converter.createFiles(appraisalFormRequest, loanOrigination.getSolId());
        appraisalPlusForm.setFxAppraisalPlusFormData(appraisalFormRequest);
        saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
//        hDao.saveOrUpdateObject(appraisalFormRequest);
//        if("101".equalsIgnoreCase(appraisalFormRequest.getProductCode())){
//            FXAppraisalPlusForm appraisalPlusForm=new FXAppraisalPlusForm();
//            appraisalPlusForm.setFxAppraisalPlusFormData(appraisalFormRequest);
//            hDao.saveOrUpdateObject(appraisalPlusForm);
//        }
        if(appraisalFormRequest.getSubmission()!=null && (appraisalFormRequest.getSubmission().equalsIgnoreCase("NotFinal")||appraisalFormRequest.getSubmission().equalsIgnoreCase("Final"))){
            //Credit Score here
            AppraisalCreditScore score = reportsDao.getCreditScoreForAppraisalApplication(appraisalFormRequest.getApplicationId());
            if (score == null) {
                logger.info("CreditScore details not fetched:" + reportsDao.getReason());
                appraisalFormRequest.setCredit_Score(String.valueOf(0.0));
                saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason(reportsDao.getReason());
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
            score.calculateCreditScores();
            logger.info("Score="+score.toString());
            appraisalFormRequest.setCredit_Score(String.valueOf(score.getCredit_Score()));
            saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
            if(score.getCredit_Score()<600){
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason("Credit Score is less,Appraisal Not Approved");
                appraisalFormResponse.setTotal_Weighted_Score(score.getTotal_Weighted_Score());
                appraisalFormResponse.setCredit_Score(String.valueOf(score.getCredit_Score()));
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
            logger.info("Appraisal Final Submit");
            updateDao= new UBILoanUpdateDao();
            if(appraisalFormRequest.getSubmission().equalsIgnoreCase("Final")){
                if (!updateDao.updateVerificationStatus(Long.valueOf(appraisalFormRequest.getApplicationId()), appraisalFormRequest.getDesignation(), UBILoanConstants.APPRAISALAPPROVED, null)) {
                    logger.info(updateDao.getReason());              
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(updateDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }
            }
            appraisalFormResponse.setTotal_Weighted_Score(score.getTotal_Weighted_Score());
            appraisalFormResponse.setCredit_Score(String.valueOf(score.getCredit_Score()));
        }else{
            saveAppraisalData(hDao,appraisalFormRequest,appraisalPlusForm);
        }
        appraisalFormResponse.setStatus("00");
        appraisalFormResponse.setReason(SUCCESS);
        appraisalFormResponse.setApplicationId(appraisalFormRequest.getApplicationId());
        out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
        logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
        return mapping.findForward("");
        }catch(Exception e){
            logger.error("Error:" + MyException.getExceptionLog(e));
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Unable to process request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }finally{
           if(out!=null) 
            out.close();
           if(is!=null)
            is.close();
           if(hDao!=null)
            hDao.closeDBConnections();
           if(reportsDao!=null)
            reportsDao.closeDBConnections(); 
           if(fsDao!=null)
            fsDao.closeDBConnections();
           if(updateDao!=null)
            updateDao.closeDBConnections();
           if(loginDao!=null)
            loginDao.closeDBConnections();
            System.out.println("Finally close");
        }
    }
    private void saveAppraisalData(HibernateDAO hDao,FXAppraisalForm appraisalForm,FXAppraisalPlusForm appraisalPlusForm)throws Exception{
        hDao.saveOrUpdateObject(appraisalForm);
            if("101".equalsIgnoreCase(appraisalForm.getProductCode())){
                
                hDao.saveOrUpdateObject(appraisalPlusForm);
            }
    }
    public ActionForward UpdateFXAppraisalGuarantorDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction UpdateFXAppraisalGuarantorDetails  #########  ");
        PrintWriter out = null;
        InputStream is=null;
        HibernateDAO hDao = null;
        UBILoanReportsDao reportsDao=null;
        FS_TransactionDao fsDao=null;
        UBILoanUpdateDao updateDao =null;
        CSCProfileDao loginDao=null;
        
        FXAppraisalForm appraisalFormRequest=new FXAppraisalForm();
        FXAppraisalForm appraisalFormResponse=new FXAppraisalForm();
        try{
            out = response.getWriter();
            is = request.getInputStream();
            ////////////
           /*java.util.Scanner s = new java.util.Scanner(is);
        s.useDelimiter("\\A");

    String streamString = s.hasNext() ? s.next() : "";
    logger.info("INPUT S="+streamString);*/
            ////////
            appraisalFormRequest=(FXAppraisalForm)new JAXBUtil().convertInputStreamToObject(is, FXAppraisalForm.class);
            System.out.println("INput Object="+appraisalFormRequest.toString());
            appraisalFormRequest=appraisalFormRequest.checkNullInDataAndDecodeModel();
           // appraisalFormRequest.decodeModel();
            System.out.println("INput Object="+appraisalFormRequest.toString());
        }catch(UnmarshalException um){
            logger.info("Exception:"+um);
            um.printStackTrace();
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Request Xml not in Proper");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }catch(IllegalArgumentException ia){
            logger.info("Exception:"+ia);
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Some of the Data not in Base64");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        logger.info("Request="+appraisalFormRequest.toString());
        String loginId = appraisalFormRequest.getLoginId();
        String password = appraisalFormRequest.getPassword();
        String designation = appraisalFormRequest.getDesignation();
        if(loginId==null||loginId==""||password==null||password==""||designation==null||designation==""){
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Login Details Mandatory in Request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        try{
        logger.info("LoginId:" + loginId);
        logger.info("Designation:" + designation);

            if (designation == null || designation.equalsIgnoreCase("BC")) {
                designation = "BC";
                 loginDao= new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());             
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(loginDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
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
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason(staffVal.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }

             reportsDao= new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
              
                    appraisalFormResponse.setStatus("S5");
                    appraisalFormResponse.setReason("No BC mapped");
                    out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
        
        if(appraisalFormRequest.getApplicationId()!=null){
            try{
            Long.parseLong(appraisalFormRequest.getApplicationId());
            }catch(NumberFormatException nfe){
                logger.info("Exception:"+nfe);
                appraisalFormResponse.setStatus("S5");
                appraisalFormResponse.setReason("ApplicationId is Not a Number");
                out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
        }else{
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("ApplicationId is Mandatory in request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        if(!FXAppraisalForm.SOURCED.WEB.toString().equalsIgnoreCase(appraisalFormRequest.getAppraisal_SourcedFrom())&&
           !FXAppraisalForm.SOURCED.TAB.toString().equalsIgnoreCase(appraisalFormRequest.getAppraisal_SourcedFrom()))
        {
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("SourcedFrom is Missing in request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        hDao=new HibernateDAO();
        
        logger.info("ApplicationId="+appraisalFormRequest.getApplicationId());
        /*List l=dAO.loadObjectsList(FXAppraisalForm.class,"ApplicationId",appraisalForm.getApplicationId());
        if(l.isEmpty()){
            logger.info("No record so save");
           dAO1.saveAndFlush(appraisalForm); 
        }
        else {
            logger.info("record so update");
           dAO1.updateAndFlush(appraisalForm);  
        }*/
        UBILoan_Appraisal_Validator validator = new UBILoan_Appraisal_GuarantorValidator(appraisalFormRequest);
        if (!validator.isValid()) {
            appraisalFormResponse.setStatus(validator.getStatus());
            appraisalFormResponse.setReason(validator.getReason());
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }
        LoanOrigination loanOrigination=(LoanOrigination)hDao.loadObject(LoanOrigination.class, Long.parseLong(appraisalFormRequest.getApplicationId()));
        logger.info("SolId="+loanOrigination.getSolId());
        UBILoanImageConverter converter=new UBILoanImageConverter();
        converter.updateGuarantorFiles(appraisalFormRequest, loanOrigination.getSolId());
        hDao.UpdateGuarantorDetailsInFXAppraisal(appraisalFormRequest);
        
        appraisalFormResponse.setStatus("00");
        appraisalFormResponse.setReason(SUCCESS);
        appraisalFormResponse.setApplicationId(appraisalFormRequest.getApplicationId());
        out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
        logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
        return mapping.findForward("");
        }catch(Exception e){
            logger.error("Error:" + MyException.getExceptionLog(e));
            appraisalFormResponse.setStatus("S5");
            appraisalFormResponse.setReason("Unable to process request");
            out.print(new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(appraisalFormResponse, FXAppraisalForm.class));
            return mapping.findForward("");
        }finally{
           if(out!=null) 
            out.close();
           if(is!=null)
            is.close();
           if(hDao!=null)
            hDao.closeDBConnections();
           if(reportsDao!=null)
            reportsDao.closeDBConnections(); 
           if(fsDao!=null)
            fsDao.closeDBConnections();
           if(updateDao!=null)
            updateDao.closeDBConnections();
           if(loginDao!=null)
            loginDao.closeDBConnections();
            System.out.println("Finally close");
        }
    }
    public ActionForward getPendingForAppraisal(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction getPendingForAppraisal  #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("FX_Appraisal");
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);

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

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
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

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                FS_TransactionDao fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
                    finalResp = xmlGen.response("S5", "No BC mapped");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
            /////code here
            List<LoanOriginationForm> loansList = reportsDao.getPendingForAppraisalApplications(bcoIdslist, designation);
            System.out.println("Abhiiiiiiiiii  :  "+loansList);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            if (designation.equalsIgnoreCase("FX")) {
                List<LoanOriginationForm> loansListForCibilreport = new ArrayList<LoanOriginationForm>();
                for (LoanOriginationForm originationForm : loansList) {
                    if (originationForm.getCibilId() != null && !originationForm.getCibilId().equals("null") && !originationForm.equals("")) {
                        String cibilreport_url = hDao.getUploadedCibilReportUrl(Long.parseLong(originationForm.getCibilId()));
                        if (cibilreport_url != null) {
                            originationForm.setCibilReportUpload(cibilreport_url);
                            loansListForCibilreport.add(originationForm);
                        }
                    }
                }
                loansList = loansListForCibilreport;
            }
            ///////
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("FX_Appraisal");
            finalResp = xml.responseForPendingForAppraisal(loansList);
            out.print(finalResp);
            System.out.println("Abhiiiiii   "+finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        
    }
    public ActionForward getGroupOfApplicationsByGroupId(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction getGroupOfApplicationsByGroupId  #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("FX_Appraisal");
        String loginId = null;
        String password = null;
        String designation = null;
        String groupId = null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                groupId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.GROUPID));
                
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);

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

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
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

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                FS_TransactionDao fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
                    finalResp = xmlGen.response("S5", "No BC mapped");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
            HashMap<String,String> hashMap=reportsDao.getGroupDetailsByGroupId(groupId);
            /////code here
            List<LoanOriginationForm> loansList = reportsDao.getGroupOfApplicationsByGroupId(bcoIdslist, designation,groupId);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            ///////
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("FX_Appraisal");
            finalResp = xml.responseForGroupDetails(loansList,hashMap);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        
    }
    public ActionForward getCompletedAppraisal(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction getCompletedAppraisals  #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("FX_Appraisal");
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);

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

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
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

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                FS_TransactionDao fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
                    finalResp = xmlGen.response("S5", "No BC mapped");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
            /////code here
            List<LoanOriginationForm> loansList = reportsDao.getCompletedAppraisalApplications(bcoIdslist, designation);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            ///////
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("FX_Appraisal");
            finalResp = xml.response(loansList);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        
    }
    
    public ActionForward getAppraisalApplicationDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction getAppraisalApplicationDetails  #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("FX_Appraisal");
        String loginId = null;
        String password = null;
        String designation = null;
        String applicationId=null;
        HibernateDAO hDao = null;
        InputStream is=null;
        try {
            out = response.getWriter();
            try {
                 is= request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            if(applicationId==null){
                logger.info("ApplicationId is Missing in Request");
                finalResp = xmlGen.response("S5", "ApplicationId is Missing in Request");
                out.print(finalResp);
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

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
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

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                FS_TransactionDao fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
                    finalResp = xmlGen.response("S5", "No BC mapped");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
            /////code here
            HashMap<String,String> fxData= (HashMap<String,String>)reportsDao.getAppraisalApplicationDetails(applicationId);
            if (fxData == null || fxData.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info(fxData);
            hDao=new HibernateDAO();
            FXAppraisalForm FxFormresponse=new FXAppraisalForm();
            List listOfForms=hDao.loadObjectsList(FXAppraisalForm.class,"ApplicationId", applicationId);
            if(!listOfForms.isEmpty()){
                FxFormresponse=(FXAppraisalForm)listOfForms.get(listOfForms.size()-1);
            }
            FXAppraisalPlusForm FxPlusFormresponse=new FXAppraisalPlusForm();
            List listOfPlusForms=hDao.loadObjectsList(FXAppraisalPlusForm.class,"ApplicationIdPlus", applicationId);
            if(!listOfPlusForms.isEmpty()){
                FxPlusFormresponse=(FXAppraisalPlusForm)listOfPlusForms.get(listOfPlusForms.size()-1);
            }
            FxPlusFormresponse.setFxAppraisalFormData(FxFormresponse);
                FxFormresponse.setApplicationDate(fxData.get("Date"));
                FxFormresponse.setApplicationId(applicationId);
                FxFormresponse.setApplicantname(fxData.get("Applicantname"));
                FxFormresponse.setMobileNo(fxData.get("MobileNo"));
                FxFormresponse.setFX_Name(fxData.get("FX_Name"));
                FxFormresponse.setUH_Name(fxData.get("UH_Name"));
                FxFormresponse.setMonthly_InstalmentAmount(fxData.get("InstalmentAmount"));
                FxFormresponse.setLoanAmount(fxData.get("LoanAmount"));
                FxFormresponse.setNo_Of_Instalments(fxData.get("No_Of_Instalments"));
                FxFormresponse.setGender(fxData.get("Gender"));
                FxFormresponse.setIDProofValue(fxData.get("IDProofValue"));
                FxFormresponse.setAddressProofValue(fxData.get("AddressProofValue"));
                FxFormresponse.setIDProofType(fxData.get("IDProofType"));
                FxFormresponse.setAddressProofType(fxData.get("AddressProofType"));
                FxFormresponse.setAnnualIncome(fxData.get("AnnualIncome"));
                FxFormresponse.setFamilyExpenditure(fxData.get("FamilyExpenditure"));
                FxFormresponse.setProductCode(fxData.get("ProductCode"));
                FxFormresponse.setTypeOfApplication(fxData.get("GroupLeaderName"));
                FxFormresponse.setGroupId(fxData.get("GroupId"));
                FxFormresponse.setGroupName(fxData.get("GroupName"));
            if("Approved".equalsIgnoreCase(fxData.get("Status"))){
                //Credit Score here
                AppraisalCreditScore score = reportsDao.getCreditScoreForAppraisalApplication(applicationId);
                if (score == null) {
                    logger.info("CreditScore details not fetched:" + reportsDao.getReason());
                    FxFormresponse.setStatus("S5");
                    FxFormresponse.setReason(reportsDao.getReason());
                    out.print(new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
                    logger.info("Response="+new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
                    return mapping.findForward("");
                }
                score.calculateCreditScores();
                logger.info("Score="+score.toString());
                FxFormresponse.setTotal_Weighted_Score(score.getTotal_Weighted_Score());
                FxFormresponse.setCredit_Score(String.valueOf(score.getCredit_Score()));
            }
                FxFormresponse.setStatus("00");
                FxFormresponse.setReason(SUCCESS);
            ///////
            out.print(new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
            Gson g=new Gson();
            logger.info("Response In JSON="+g.toJson(FxFormresponse));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if(out!=null)
                out.close();
            if(hDao!=null)
                hDao.closeDBConnections();
            if(is!=null)
                is.close();
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        
    }
    
    
    public ActionForward getCreditScoreForAppraisalApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction getCreditScoreForAppraisalApplication  #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("FX_Appraisal");
        String loginId = null;
        String password = null;
        String designation = null;
        String applicationId=null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);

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

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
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

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                FS_TransactionDao fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
                    finalResp = xmlGen.response("S5", "No BC mapped");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
            if(applicationId==null){
                logger.info("ApplicationId is Missing in Request");
                finalResp = xmlGen.response("S5", "ApplicationId is Missing in Request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            /////code here
            AppraisalCreditScore score = reportsDao.getCreditScoreForAppraisalApplication(applicationId);
            if (score == null) {
                logger.info("CreditScore details not fetched:" + reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            score.calculateCreditScores();
            logger.info("Score="+score.toString());
            HashMap resMap=new HashMap();
            resMap.put("Sum_Of_Weighted_Scores", score.getTotal_Weighted_Score());
            resMap.put("Credit_Score", score.getCredit_Score());
            resMap.put("Status", "00");
            resMap.put("Reason", "SUCCESS");
            finalResp = xmlGen.response(resMap);
            ///////
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        
    }
    
     public ActionForward rejectAppraisalApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction rejectAppraisalApplication  #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("FX_Appraisal");
        String loginId = null;
        String password = null;
        String designation = null;
        String applicationId=null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            if(applicationId==null){
                logger.info("ApplicationId is Missing in Request");
                finalResp = xmlGen.response("S5", "ApplicationId is Missing in Request");
                out.print(finalResp);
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

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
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

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
            if (designation.equalsIgnoreCase("BC")) {
                int bcoId = reportsDao.getBcoId(loginId);
                bcoIdslist.add(bcoId + "");
            } else {
                FS_TransactionDao fsDao = new FS_TransactionDao();
                String bcos = fsDao.findListOfBcsMappedToFS(Integer.valueOf(loginId));
                logger.info("BCos mapped to Fs:" + bcos);
                if (bcos == null || bcos.equalsIgnoreCase("")) {
                    logger.info("No BC mapped");
                    finalResp = xmlGen.response("S5", "No BC mapped");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                String[] bcs = bcos.split("\\|");
//                for (String bc : bcs) {
//                    bcoIdslist.add(bc);
//                }

                bcoIdslist = Arrays.asList(bcs);
                logger.info("BCOs list:" + bcoIdslist);

            }
            /////code here
            FXAppraisalForm FxFormresponse=new FXAppraisalForm();
            UBILoanUpdateDao updateDao = new UBILoanUpdateDao();
            if (!updateDao.updateVerificationStatus(Long.valueOf(applicationId), designation, UBILoanConstants.APPRAISALREJECTED, null)) {
                logger.info(updateDao.getReason());              
                FxFormresponse.setStatus("S5");
                FxFormresponse.setReason(updateDao.getReason());
                out.print(new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
                logger.info("Response="+new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
                return mapping.findForward("");
            }
                FxFormresponse.setStatus("00");
                FxFormresponse.setReason(SUCCESS);
            ///////
            out.print(new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
            Gson g=new Gson();
            logger.info("Response In JSON="+g.toJson(FxFormresponse));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        
    }
    
    public ActionForward getRecommendationsDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBILoanFXAppraisalAPIAction getRecommendationsDetails  #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("FX_Appraisal");
        String loginId = null;
        String password = null;
        String designation = null;
        String applicationId=null;
        HibernateDAO hDao = null;
        InputStream is=null;
        try {
            out = response.getWriter();
            try {
                 is= request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            if(applicationId==null){
                logger.info("ApplicationId is Missing in Request");
                finalResp = xmlGen.response("S5", "ApplicationId is Missing in Request");
                out.print(finalResp);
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

//                logger.info("Invalid user to access this service");
//                finalResp = xmlGen.response("S5", "Invalid user to access this service");
//                out.print(finalResp);
//                return mapping.findForward("");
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

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            
            /////code here
            HashMap<String,String> fxData= (HashMap<String,String>)reportsDao.getAppraisalApplicationDetails(applicationId);
            if (fxData == null || fxData.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info(fxData);
            hDao=new HibernateDAO();
            Map map=hDao.getRecommendations(applicationId);
            FXAppraisalForm FxFormresponse=new FXAppraisalForm();
            System.out.println("map"+map);
            FxFormresponse.setGender(fxData.get("Gender"));
            FxFormresponse.setProductCode(fxData.get("ProductCode"));
            if(UBILoanConstants.UH.toString().equalsIgnoreCase(designation)){
                FxFormresponse.setFX_Recommended_LoanAmount((String)map.get("FX_Recommended_LoanAmount"));
                FxFormresponse.setFX_Recommended_InstalmentAmount((String)map.get("FX_Recommended_InstalmentAmount"));
                FxFormresponse.setFX_Recommended_NoOfMonths((String)map.get("FX_Recommended_NoOfMonths"));
                FxFormresponse.setLoanAmount((String)map.get("LoanAmount"));
            }else if(UBILoanConstants.HOLC.toString().equalsIgnoreCase(designation)){
                UBILoanDao loanDao=new UBILoanDao();
                HolcApprovels  holcApprovel=loanDao.getLatestHolcApprovelByApplicationid(Long.parseLong(applicationId));
                if(holcApprovel!=null){
                    FxFormresponse.setUH_Recommended_LoanAmount((String)map.get("UH_Recommended_LoanAmount"));
                    FxFormresponse.setUH_Recommended_InstalmentAmount((String)map.get("UH_Recommended_InstalmentAmount"));
                    FxFormresponse.setUH_Recommended_NoOfMonths((String)map.get("UH_Recommended_NoOfMonths"));
                    FxFormresponse.setUH_Appraisal_Comments((String)map.get("UH_Appraisal_Comments"));
                    String holcEmpName=loanDao.getHolcProfiles(Arrays.asList(holcApprovel.getEmpid())).get(0).getEmpName();
                    FxFormresponse.setHOLC_EmpName(holcEmpName);
                    FxFormresponse.setHOLC_Recommended_LoanAmount(holcApprovel.getRecommendedLoanAmount());
                    FxFormresponse.setHOLC_Recommended_InstalmentAmount(holcApprovel.getRecommendedInstalmentAmount());
                    FxFormresponse.setHOLC_Recommended_NoOfMonths(holcApprovel.getRecommendedNoOfMonths());
                    FxFormresponse.setHOLC_Remarks(holcApprovel.getRemarks());
                    FxFormresponse.setLoanAmount((String)map.get("LoanAmount"));
                }else{
                    FxFormresponse.setUH_Recommended_LoanAmount((String)map.get("UH_Recommended_LoanAmount"));
                    FxFormresponse.setUH_Recommended_InstalmentAmount((String)map.get("UH_Recommended_InstalmentAmount"));
                    FxFormresponse.setUH_Recommended_NoOfMonths((String)map.get("UH_Recommended_NoOfMonths"));
                    FxFormresponse.setUH_Appraisal_Comments((String)map.get("UH_Appraisal_Comments"));
                    FxFormresponse.setLoanAmount((String)map.get("LoanAmount"));
                }
            }
            FxFormresponse.setStatus("00");
            FxFormresponse.setReason(SUCCESS);
            ///////
            out.print(new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
            logger.info("Response="+new JAXBUtil().convertObjectToXml(FxFormresponse, FXAppraisalForm.class));
            Gson g=new Gson();
            logger.info("Response In JSON="+g.toJson(FxFormresponse));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if(out!=null)
                out.close();
            if(hDao!=null)
                hDao.closeDBConnections();
            if(is!=null)
                is.close();
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        
    }
    
    
    public ActionForward TestMethod(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info("TestMethod=");
         HibernateDAO dAO=new HibernateDAO();
         FXAppraisalForm appraisalForm=(FXAppraisalForm)dAO.loadObject(FXAppraisalForm.class, "1000130241");
         logger.info("No_Of_Depend="+appraisalForm.getNo_of_Dependents());
         
         FXAppraisalForm appraisalForm1=new FXAppraisalForm();
         appraisalForm1.setApplicationId("1000130241");
         appraisalForm1.setNo_of_Dependents("27");
         dAO.mergeAndFlush(appraisalForm1);
         logger.info("No_Of_Depend="+appraisalForm.getNo_of_Dependents());
        return mapping.findForward("");
    }
}
