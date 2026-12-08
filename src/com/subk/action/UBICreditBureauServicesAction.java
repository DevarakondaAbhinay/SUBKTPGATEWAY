/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import static com.subk.core.UniqueKeyGenerator.sessionKeyGenerator;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.FS_TransactionDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBICreditBureauDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.form.CreditBureauData;
import com.subk.form.CreditBureauResponse;
import com.subk.form.FieldStaffLoginForm;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.DateTimeUtil;
import com.subk.util.GenerateSubkID;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanImageConverter;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.CIBILValidator;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import com.subk.xml.XMLParser;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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

/**
 *
 * @author suresh
 */
public class UBICreditBureauServicesAction extends DispatchAction {

    private static final String SUCCESS = "success";

    private Logger logger = Logger.getLogger(UBICreditBureauServicesAction.class);

    public ActionForward getOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction getOTP Start#########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String mobileNo = null;
        String aadharNumber = null;
        String finalResp = "";
        CreditBureauData cbData = null;
        UBICreditBureauDao cbDao = null;
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> requestmap = new ParseInputStream().parseByDom(is);
                logger.info("*************getOTP Request map:" + requestmap);
                
                loginId = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                mobileNo = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.MOBILENO));
                aadharNumber = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.AADHARNO));

                if (designation == null || designation.equalsIgnoreCase("BC")) {
                    designation = "BC";
                    CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                    if (!loginDao.isUserExist()) {
                        logger.info("User not found");
                        logger.info(loginDao.getReason());
                        finalResp = xmlGen.sendresponse("S5", loginDao.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                } else {
                    FieldStaffValidator staffVal = new FieldStaffValidator();
                    if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.sendresponse("S5", staffVal.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                    hDao = new HibernateDAO();
                    FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                    designation = staffObj.getDesignation();
                    logger.info("Staff designation:" + designation);
                }
                cbDao = new UBICreditBureauDao();
                boolean isExist = cbDao.checkCustomermobilenoisExist(mobileNo, aadharNumber);
                if (isExist) {
                    try {
                        HashMap map = generateOTP(mobileNo);
                        String status = (String) map.get("STATUS");
                        String reason = (String) map.get("REASON");
                        if (status.equals("00") && reason.equals("SUCCESS")) {
                            finalResp = xmlGen.response(map);
                            out.print(finalResp);
                            return mapping.findForward("");
                        }else{
                            finalResp = xmlGen.response(map);
                            out.print(finalResp);
                            return mapping.findForward("");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        log.info("Exception Occured While Generationg OTP........." +e.getMessage());
                    }
                } else {
                    finalResp = xmlGen.sendresponse("S5", "Custome Already Register with this Mobile No or AddharNumber");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.sendresponse("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
//            HashMap map = new HashMap();
//            map.put("STATUS", "00");
//            map.put("REASON", "Success");
//            finalResp = xmlGen.response(map);
            out.print(finalResp);
            logger.info(" ########## UBICreditBureauServicesAction getOTP End#########  ");
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.sendresponse("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
            logger.info(" ########## UBICreditBureauServicesAction getOTP End#########  ");
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }

    }
    public ActionForward verifyOTP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction verifyOTP Start#########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String mobileNo = null;
        String aadharNumber = null;
        String sessionKey = null;
        String otp = null;
        HibernateDAO hDao = null;
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
             out = response.getWriter();
            try {
                
                 InputStream is = request.getInputStream();
                HashMap<String, String> requestmap = new ParseInputStream().parseByDom(is);
                logger.info("*************getOTP Request map:" + requestmap);
                
                loginId = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                mobileNo = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.MOBILENO));
                sessionKey = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.SESSION_KEY));
                otp = Base64Coder.decodeString(requestmap.get(UBILoanOriginationConstants.OTP));
                System.out.println("mobileNo:"+mobileNo);
                System.out.println("sessionKey:"+sessionKey);
                System.out.println("otp:"+otp);
                

                if (designation == null || designation.equalsIgnoreCase("BC")) {
                    designation = "BC";
                    CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                    if (!loginDao.isUserExist()) {
                        logger.info("User not found");
                        logger.info(loginDao.getReason());
                        finalResp = xmlGen.sendresponse("S5", loginDao.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                } else {
                    FieldStaffValidator staffVal = new FieldStaffValidator();
                    if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.sendresponse("S5", staffVal.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                    hDao = new HibernateDAO();
                    FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
                    designation = staffObj.getDesignation();
                    logger.info("Staff designation:" + designation);
                }
                HashMap respMap=  validateOTP(mobileNo, sessionKey, otp);
                finalResp = xmlGen.response(respMap);
                logger.info(" ########## UBICreditBureauServicesAction verifyOTP Start#########  ");
                out.print(finalResp);
                return mapping.findForward("");

            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.sendresponse("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.sendresponse("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        }
    }
    public ActionForward uploadKYCFilesInMultiPart(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction uploadKYCFilesInMultiPart  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String kycUpload1 = null;
        String kycUpload2 = null;
        String cibilConcernFormUpload = null;
        String aadharFrontUpload = null;
        String aadharBackUpload = null;
        String applicantName = null;
        String shopName = null;
        String address = null;
        String mobileNo = null;
        String loanAmount = null;
        String aadharNumber = null;
        String applicationId = null;
        String customerType = null;
        String subkId = "";
        String branchId = null;
        int filesCount = 0;
        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao = null;
        CreditBureauData cbData = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
//                InputStream is = request.getInputStream();
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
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
                        map.put(fieldname, String.valueOf(Base64Coder.encode(bytes)));
                    }
                }
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                cbData = new CreditBureauData();
                if (map.get(UBILoanOriginationConstants.KYCUPLOAD1) != null && map.get(UBILoanOriginationConstants.KYCUPLOAD1).trim() != "") {
                    kycUpload1 = map.get(UBILoanOriginationConstants.KYCUPLOAD1);
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.KYCUPLOAD2) != null && map.get(UBILoanOriginationConstants.KYCUPLOAD2).trim() != "") {
                    kycUpload2 = map.get(UBILoanOriginationConstants.KYCUPLOAD2);
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.CIBILCONCERNUPLOAD) != null && map.get(UBILoanOriginationConstants.CIBILCONCERNUPLOAD).trim() != "") {
                    cibilConcernFormUpload = map.get(UBILoanOriginationConstants.CIBILCONCERNUPLOAD);
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.AADHARFRONTUPLOAD) != null && map.get(UBILoanOriginationConstants.AADHARFRONTUPLOAD).trim() != "") {
                    aadharFrontUpload = map.get(UBILoanOriginationConstants.AADHARFRONTUPLOAD);
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.AADHARBACKUPLOAD) != null && map.get(UBILoanOriginationConstants.AADHARBACKUPLOAD).trim() != "") {
                    aadharBackUpload = map.get(UBILoanOriginationConstants.AADHARBACKUPLOAD);
                    filesCount++;
                }
                CreditBureauData requestData = (CreditBureauData) new JAXBUtil().convertXmlToObject(map.get("data"), CreditBureauData.class);
                if (requestData.getApplicantName() != null && requestData.getApplicantName().trim() != "") {
                    applicantName = Base64Coder.decodeString(requestData.getApplicantName());
                }
                if (requestData.getShopName() != null && requestData.getShopName().trim() != "") {
                    shopName = Base64Coder.decodeString(requestData.getShopName());
                }
                if (requestData.getAddress() != null && requestData.getAddress().trim() != "") {
                    address = Base64Coder.decodeString(requestData.getAddress());
                }
                if (requestData.getMobileNo() != null && requestData.getMobileNo().trim() != "") {
                    mobileNo = Base64Coder.decodeString(requestData.getMobileNo());
                }
                if (requestData.getLoanAmount() != null && requestData.getLoanAmount().trim() != "") {
                    loanAmount = Base64Coder.decodeString(requestData.getLoanAmount());
                }
                if (requestData.getAadharNumber() != null && requestData.getAadharNumber().trim() != "") {
                    aadharNumber = Base64Coder.decodeString(requestData.getAadharNumber());
                }
                if (requestData.getApplicationId() != null && requestData.getApplicationId().trim() != "") {
                    applicationId = Base64Coder.decodeString(requestData.getApplicationId());
                }
                if (requestData.getCustomerType() != null && requestData.getCustomerType().trim() != "") {
                    customerType = Base64Coder.decodeString(requestData.getCustomerType());
                }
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
            if (filesCount < 2) {
                logger.info("Mandatory files missing");
                finalResp = xmlGen.response("S5", "Mandatory files missing");
                out.print(finalResp);
                return mapping.findForward("");

            }
            if (UBILoanConstants.GuarantorType.Guarantor.toString().equalsIgnoreCase(customerType)
                    || UBILoanConstants.GuarantorType.Coapplicant.toString().equalsIgnoreCase(customerType)) {
                if (applicationId == null || applicationId.equalsIgnoreCase("")) {
                    logger.info("ApplicationId Missing in Guarantor/Coapplicant");
                    finalResp = xmlGen.response("S5", "ApplicationId Missing in Guarantor/Coapplicant");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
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
            cbData.setFieldStaffId(loginId);
            cbData.setFieldStaffUpdatedDatetime(DateTimeUtil.getDateTime());
            cbData.setCbVerificationStatus(UBILoanConstants.PENDING);
            cbData.setCbStatus(UBILoanConstants.PROCESS);

            cbDao = new UBICreditBureauDao();
            cbData.setCbId((Long) cbDao.saveAndFlush(cbData));
            branchId = cbDao.getBranchIdByStaffId(designation, loginId);
            cbData.setBranchId(branchId);

            cbData.setKycUpload1(kycUpload1);
            cbData.setKycUpload2(kycUpload2);
            cbData.setCibilConcernFormUpload(cibilConcernFormUpload);
            cbData.setAadharFrontUpload(aadharFrontUpload);
            cbData.setAadharBackUpload(aadharBackUpload);
            cbData.setApplicantName(applicantName);
            cbData.setShopName(shopName);
            cbData.setAddress(address);
            cbData.setMobileNo(mobileNo);
            cbData.setLoanAmount(loanAmount);
            cbData.setAadharNumber(aadharNumber);
            if (UBILoanConstants.GuarantorType.Guarantor.toString().equalsIgnoreCase(customerType)
                    || UBILoanConstants.GuarantorType.Coapplicant.toString().equalsIgnoreCase(customerType)) {
                cbData.setApplicationId(applicationId);
                cbData.setCustomerType(customerType);
            } else {
                Hashtable respHT = GenerateSubkID.getCustomerSubkID(loginId);
                if ("00".equalsIgnoreCase((String) respHT.get("STATUS"))) {
                    subkId = String.valueOf(respHT.get("SUBKID"));

                }
            }
            cbData.setSubkId(subkId);

            UBILoanImageConverter converter = new UBILoanImageConverter();
            converter.createCreditBureauKYCFiles(cbData, branchId, customerType);
            cbDao.updateAndFlush(cbData);

            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            finalResp = xmlGen.response(map);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward uploadKYCFiles(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction uploadKYCFiles  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String kycUpload1 = null;
        String kycUpload2 = null;
        String cibilConcernFormUpload = null;
        String aadharFrontUpload = null;
        String aadharBackUpload = null;
        String applicantName = null;
        String shopName = null;
        String address = null;
        String mobileNo = null;
        String loanAmount = null;
        String aadharNumber = null;
        String applicationId = null;
        String customerType = null;
        String subkId = "";
        String branchId = null;
        int filesCount = 0;
        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao = null;
        CreditBureauData cbData = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                cbData = new CreditBureauData();
                if (map.get(UBILoanOriginationConstants.KYCUPLOAD1) != null && map.get(UBILoanOriginationConstants.KYCUPLOAD1).trim() != "") {
                    kycUpload1 = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.KYCUPLOAD1));
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.KYCUPLOAD2) != null && map.get(UBILoanOriginationConstants.KYCUPLOAD2).trim() != "") {
                    kycUpload2 = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.KYCUPLOAD2));
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.CIBILCONCERNUPLOAD) != null && map.get(UBILoanOriginationConstants.CIBILCONCERNUPLOAD).trim() != "") {
                    cibilConcernFormUpload = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILCONCERNUPLOAD));
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.AADHARFRONTUPLOAD) != null && map.get(UBILoanOriginationConstants.AADHARFRONTUPLOAD).trim() != "") {
                    aadharFrontUpload = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.AADHARFRONTUPLOAD));
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.AADHARBACKUPLOAD) != null && map.get(UBILoanOriginationConstants.AADHARBACKUPLOAD).trim() != "") {
                    aadharBackUpload = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.AADHARBACKUPLOAD));
                    filesCount++;
                }
                if (map.get(UBILoanOriginationConstants.APPLICANTNAME) != null && map.get(UBILoanOriginationConstants.APPLICANTNAME).trim() != "") {
                    applicantName = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICANTNAME));
                }
                if (map.get(UBILoanOriginationConstants.SHOPNAME) != null && map.get(UBILoanOriginationConstants.SHOPNAME).trim() != "") {
                    shopName = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.SHOPNAME));
                }
                if (map.get(UBILoanOriginationConstants.ADDRESS) != null && map.get(UBILoanOriginationConstants.ADDRESS).trim() != "") {
                    address = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.ADDRESS));
                }
                if (map.get(UBILoanOriginationConstants.MOBILENO) != null && map.get(UBILoanOriginationConstants.MOBILENO).trim() != "") {
                    mobileNo = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.MOBILENO));
                }
                if (map.get(UBILoanOriginationConstants.LOANAMOUNTCB) != null && map.get(UBILoanOriginationConstants.LOANAMOUNTCB).trim() != "") {
                    loanAmount = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOANAMOUNTCB));
                }
                if (map.get(UBILoanOriginationConstants.AADHARNO) != null && map.get(UBILoanOriginationConstants.AADHARNO).trim() != "") {
                    aadharNumber = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.AADHARNO));
                }
                if (map.get(UBILoanOriginationConstants.APPLICATIONID) != null && map.get(UBILoanOriginationConstants.APPLICATIONID).trim() != "") {
                    applicationId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
                }
                if (map.get("CustomerType") != null && map.get("CustomerType").trim() != "") {
                    customerType = Base64Coder.decodeString(map.get("CustomerType"));
                }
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
            if (filesCount < 2) {
                logger.info("Mandatory files missing");
                finalResp = xmlGen.response("S5", "Mandatory files missing");
                out.print(finalResp);
                return mapping.findForward("");

            }
            if (UBILoanConstants.GuarantorType.Guarantor.toString().equalsIgnoreCase(customerType)
                    || UBILoanConstants.GuarantorType.Coapplicant.toString().equalsIgnoreCase(customerType)) {
                if (applicationId == null || applicationId.equalsIgnoreCase("")) {
                    logger.info("ApplicationId Missing in Guarantor/Coapplicant");
                    finalResp = xmlGen.response("S5", "ApplicationId Missing in Guarantor/Coapplicant");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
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
            cbData.setFieldStaffId(loginId);
            cbData.setFieldStaffUpdatedDatetime(DateTimeUtil.getDateTime());
            cbData.setCbVerificationStatus(UBILoanConstants.PENDING);
            cbData.setCbStatus(UBILoanConstants.PROCESS);

            cbDao = new UBICreditBureauDao();
            cbData.setCbId((Long) cbDao.saveAndFlush(cbData));
            branchId = cbDao.getBranchIdByStaffId(designation, loginId);
            cbData.setBranchId(branchId);

            cbData.setKycUpload1(kycUpload1);
            cbData.setKycUpload2(kycUpload2);
            cbData.setCibilConcernFormUpload(cibilConcernFormUpload);
            cbData.setAadharFrontUpload(aadharFrontUpload);
            cbData.setAadharBackUpload(aadharBackUpload);
            cbData.setApplicantName(applicantName);
            cbData.setShopName(shopName);
            cbData.setAddress(address);
            cbData.setMobileNo(mobileNo);
            cbData.setLoanAmount(loanAmount);
            cbData.setAadharNumber(aadharNumber);
            if (UBILoanConstants.GuarantorType.Guarantor.toString().equalsIgnoreCase(customerType)
                    || UBILoanConstants.GuarantorType.Coapplicant.toString().equalsIgnoreCase(customerType)) {
                cbData.setApplicationId(applicationId);
                cbData.setCustomerType(customerType);
            } else {
                Hashtable respHT = GenerateSubkID.getCustomerSubkID(loginId);
                if ("00".equalsIgnoreCase((String) respHT.get("STATUS"))) {
                    subkId = String.valueOf(respHT.get("SUBKID"));

                }
            }
            cbData.setSubkId(subkId);

            UBILoanImageConverter converter = new UBILoanImageConverter();
            converter.createCreditBureauKYCFiles(cbData, branchId, customerType);
            cbDao.updateAndFlush(cbData);

            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            finalResp = xmlGen.response(map);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward pendingForCIBILApproval(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction pendingForCIBILApproval  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String customerType = null;
        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                if (map.get("CustomerType") != null && map.get("CustomerType").trim() != "") {
                    customerType = Base64Coder.decodeString(map.get("CustomerType"));
                }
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

            cbDao = new UBICreditBureauDao();

            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauApplications(cbDao.pendingForCIBILApproval(loginId, customerType));

            finalResp = new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward CIBILClearedApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction CIBILClearedApplications  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String customerType = null;
        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                if (map.get("CustomerType") != null && map.get("CustomerType").trim() != "") {
                    customerType = Base64Coder.decodeString(map.get("CustomerType"));
                }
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

            cbDao = new UBICreditBureauDao();

            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauApplications(cbDao.CIBILClearedApplications(loginId, customerType));

            finalResp = new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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
    
    public ActionForward getCIBILRejectedApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getCIBILRejectedApplicationsCount  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String verificationStatus = null;
        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao=null;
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
                verificationStatus = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.VERIFICATIONSSTATUS));
                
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
             if (UBILoanConstants.BC.equalsIgnoreCase(designation)) {
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");

                }
            } else if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }
            cbDao=new UBICreditBureauDao();
            int ApplicationsCount = 0;
            List<String> csrList = new ArrayList<String>();
            if (UBILoanConstants.BC.equalsIgnoreCase(designation)) {
                csrList.add(loginId);
            } else {
                csrList = cbDao.getCSRListByTeId(Integer.parseInt(loginId));
            }
            if(UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus))
             ApplicationsCount=cbDao.getCbCIBILRejectedApplicationsCount(csrList);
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
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
    
    public ActionForward CIBILRejectedApplicationsWebAPI(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction CIBILRejectedApplications  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        String paginationData[]=new String[2];
        String currentRecord="";
        String entriesPerPage="";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.BC.equalsIgnoreCase(designation)) {
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");

                }
            } else if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            List<String> csrList = new ArrayList<String>();
            if (UBILoanConstants.BC.equalsIgnoreCase(designation)) {
                csrList.add(loginId);
            } else {
                csrList = cbDao.getCSRListByTeId(Integer.parseInt(loginId));
            }
            logger.info("CSR List=" + csrList);
            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauApplications(cbDao.CIBILRejectedApplications(csrList, Integer.parseInt(currentRecord), Integer.parseInt(entriesPerPage)));
            
            System.out.println("Credit BureaResponse:::::::::::::::::   "+creditBureauResponse.getCreditBureauApplications());

            finalResp =  new Gson().toJson(creditBureauResponse); //new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally { 
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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
    
    public ActionForward CIBILRejectedApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction CIBILRejectedApplicationsMobileAPI  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.BC.equalsIgnoreCase(designation)) {
                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");

                }
            } else if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            List<String> csrList = new ArrayList<String>();
            if (UBILoanConstants.BC.equalsIgnoreCase(designation)) {
                csrList.add(loginId);
            } else {
                csrList = cbDao.getCSRListByTeId(Integer.parseInt(loginId));
            }
            logger.info("CSR List=" + csrList);
            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauApplications(cbDao.CIBILRejectedApplicationsForMobile(csrList));

            finalResp = new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally { 
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward pendingForReportUploadCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction pendingForReportUploadCount  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            int ApplicationsCount = 0;
            List<String> unitsList = cbDao.getUnitsListByTeId(Integer.parseInt(loginId));
            logger.info("Units List=" + unitsList);
               ApplicationsCount=cbDao.getpendingForReportUploadCount(unitsList);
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
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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
    
    public ActionForward pendingForReportUpload(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction pendingForReportUpload  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        String paginationData[]=new String[2];
        String currentRecord="";
        String entriesPerPage="";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            List<String> unitsList = cbDao.getUnitsListByTeId(Integer.parseInt(loginId));
            logger.info("Units List=" + unitsList);
            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauApplications(cbDao.pendingForReportUpload(unitsList, Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage)));

            finalResp = new Gson().toJson(creditBureauResponse);//new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward getCreditBureauDataByCibilId(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction getCreditBureauDataByCibilId  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String cibilId = null;
        String finalResp = "";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                cibilId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILID));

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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation) || UBILoanConstants.CM.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauData(cbDao.getCreditBureauDataByCibilId(Long.parseLong(cibilId)));

            finalResp = new Gson().toJson(creditBureauResponse);//new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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
    
    public ActionForward ReportUploadedApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction pendingForReportUpload  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            int ApplicationsCount =0;
            List<String> unitsList = cbDao.getUnitsListByTeId(Integer.parseInt(loginId));
            logger.info("Units List=" + unitsList);
            ApplicationsCount=cbDao.getReportUploadedApplicationsCount(unitsList);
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
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward ReportUploadedApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction pendingForReportUpload  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        String paginationData[]=new String[2];
        String currentRecord="";
        String entriesPerPage="";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            List<String> unitsList = cbDao.getUnitsListByTeId(Integer.parseInt(loginId));
            logger.info("Units List=" + unitsList);
            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauApplications(cbDao.ReportUploadedApplications(unitsList, Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage)));

            finalResp = new Gson().toJson(creditBureauResponse);//new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);//new Gson().toJson(creditBureauResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward uploadCibilReport(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction uploadCibilReport  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String cibilId = null;
        String cibilScore = null;
        String cibilReportUpload = null;
        String cbRemarks = null;
        String branchId = null;
        String finalResp = "";
        UBICreditBureauDao cbDao = null;
        CreditBureauData cbData = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                cibilId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILID));
                cibilScore = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILSCORE));
                cibilReportUpload = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILUPLOAD));
                cbRemarks = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CBREMARKS));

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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }
            if (cibilId == null || cibilId.equalsIgnoreCase("") || cibilScore == null || cibilScore.equalsIgnoreCase("") || cibilReportUpload == null || cibilReportUpload.equalsIgnoreCase("")) {
                logger.info("Mandatory fields missing");
                finalResp = xmlGen.response("S5", "Mandatory fields missing");
                out.print(finalResp);
                return mapping.findForward("");

            }
            cbDao = new UBICreditBureauDao();
            cbData = (CreditBureauData) cbDao.loadObject(CreditBureauData.class, Long.parseLong(cibilId));
            if (cbData == null) {
                logger.info("No CB data for CBID=" + cibilId);
                finalResp = xmlGen.response("S5", "No CB data for CBID=" + cibilId);
                out.print(finalResp);
                return mapping.findForward("");

            }
            cbData.setCibilScore(cibilScore);
            cbData.setCibilReportUpload(cibilReportUpload);
            cbData.setCbUpdatedDatetime(DateTimeUtil.getDateTime());
            branchId = cbDao.getBranchIdByStaffId(null, cbData.getFieldStaffId());

            UBILoanImageConverter converter = new UBILoanImageConverter();
            converter.createCreditBureauPDFFiles(cbData, branchId);
            int cibilScoreInt = Integer.parseInt(cibilScore);
            CIBILValidator cibilValidator = new CIBILValidator();
            if (cbRemarks.equalsIgnoreCase("true")) {
                if (cibilValidator.canReject(cibilScoreInt)) {
                    logger.info("Cibil Score not Reached,Automatically Application Rejected");
                    cbData.setCbVerificationStatus(UBILoanConstants.REJECTED);
                    cbData.setCbRemarks("Cibil Score not Reached");
                    cbData.setCbStatus(UBILoanConstants.REJECTED);
                } else if (cibilValidator.isInTERecommendation(cibilScoreInt)) {
                    logger.info("TE Recomended");
                    cbData.setCbVerificationStatus(UBILoanConstants.APPROVED);
                    cbData.setCbRemarks("TE Recomended");
                    cbData.setCbStatus(UBILoanConstants.APPROVED);
                } else if (cibilValidator.canSendToHOLC(cibilScoreInt)) {
                    logger.info("Send to Cluster manager");
                    cbData.setCbVerificationStatus(UBILoanConstants.APPROVED);
                    cbData.setCbRemarks("Send to Cluster manager");
                    cbData.setCmVerificationStatus(UBILoanConstants.PENDING);
                } else {
                    logger.info("Application Rejected because no criteria matched");
                    cbData.setCbVerificationStatus(UBILoanConstants.REJECTED);
                    cbData.setCbRemarks("Application Rejected because no criteria matched");
                    cbData.setCbStatus(UBILoanConstants.REJECTED);
                }
            } else {
                logger.info("TE not Recomended");
                cbData.setCbVerificationStatus(UBILoanConstants.REJECTED);
                cbData.setCbRemarks("TE not Recomended");
                cbData.setCbStatus(UBILoanConstants.REJECTED);
            }
            cbDao.updateAndFlush(cbData);

            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            finalResp = xmlGen.response(map);

            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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

    public ActionForward getApplicantDetailsById(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction getApplicantDetailsById  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        Long applicationId = 0l;

        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId = Long.parseLong(Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID)));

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

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);

            if (applicationId == null || applicationId == 0l) {
                logger.info("ApplicationId Missing ");
                finalResp = xmlGen.response("S5", "ApplicationId Missing");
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

            cbDao = new UBICreditBureauDao();

            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();

            HashMap applicantDetailsMap = cbDao.getApplicantDetailsById(applicationId, bcoIdslist);
            HashMap map = cbDao.getOdAndCibilByApplicationId(String.valueOf(applicationId));
            if (map != null) {
                int od = (Integer) map.get("OD");
                int cibilScore = (Integer) map.get("Cibil");
                if (od < 10) {
                    if (cibilScore < 750) {
                        creditBureauResponse.setCustomerType(UBILoanConstants.GuarantorType.Guarantor.toString());
                    } else {
                        creditBureauResponse.setCustomerType(UBILoanConstants.GuarantorType.Coapplicant.toString());
                    }
                } else if (cibilScore < 800) {
                    creditBureauResponse.setCustomerType(UBILoanConstants.GuarantorType.Guarantor.toString());
                } else {
                    creditBureauResponse.setCustomerType(UBILoanConstants.GuarantorType.Coapplicant.toString());
                }
            } else {
                logger.info("Theres is No ODStatus Percentage for ApplicationId=" + applicationId);
                creditBureauResponse.setStatus("S5");
                creditBureauResponse.setReason("Theres is No ODStatus Percentage for ApplicationId=" + applicationId);
                finalResp = new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            if (applicantDetailsMap != null) {
                creditBureauResponse.setStatus("00");
                creditBureauResponse.setReason("Success");
                creditBureauResponse.setApplicantName((String) applicantDetailsMap.get("ApplicantName"));
                creditBureauResponse.setCus_MobileNo((String) applicantDetailsMap.get("MobileNo"));
            } else {
                creditBureauResponse.setStatus("S5");
                creditBureauResponse.setReason("No Records Found");
            }
            finalResp = new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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
//    public ActionForward CIBILClearedGuarantorApplicationsByApplicationId(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBICreditBureauServicesAction CIBILClearedGuarantorApplicationsByApplicationId  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
//        String applicationId=null;
//        String finalResp = "";
//        HibernateDAO hDao = null;
//        UBICreditBureauDao cbDao=null;
//        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
//        try{
//            out = response.getWriter();
//            try{
//                InputStream is = request.getInputStream();
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
//                logger.info("map:" + map);
//                
//                loginId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
//                password=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
//                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
//                applicationId=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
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
//            } catch (Exception e) {
//                e.printStackTrace();
//                //logger.error("Error:" + MyException.getExceptionLog(e));
//                finalResp = xmlGen.response("S5", "Unable to parse request");
//                out.print(out);
//                return mapping.findForward("");
//            }
//            if(applicationId==null||applicationId.equalsIgnoreCase("")){
//                    logger.info("ApplicationId Missing in Guarantor/Coapplicant");
//                    finalResp = xmlGen.response("S5", "ApplicationId Missing in Guarantor/Coapplicant");
//                    out.print(finalResp);
//                    return mapping.findForward("");
//            }
//            if (designation == null || designation.equalsIgnoreCase("BC")) {
//                designation = "BC";
//                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
//                if (!loginDao.isUserExist()) {
//                    logger.info("User not found");
//                    logger.info(loginDao.getReason());
//                    finalResp = xmlGen.response("S5", loginDao.getReason());
//                    out.print(finalResp);
//                    return mapping.findForward("");
//                }
//
////                logger.info("Invalid user to access this service");
////                finalResp = xmlGen.response("S5", "Invalid user to access this service");
////                out.print(finalResp);
////                return mapping.findForward("");
//            } else {
//                FieldStaffValidator staffVal = new FieldStaffValidator();
//                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
//                    logger.info(staffVal.getReason());
//                    finalResp = xmlGen.response("S5", staffVal.getReason());
//                    out.print(finalResp);
//                    return mapping.findForward("");
//                }
//
//                hDao = new HibernateDAO();
//                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
//                designation = staffObj.getDesignation();
//                logger.info("Staff designation:" + designation);
//
//            }
//            
//            cbDao=new UBICreditBureauDao();
//            
//            CreditBureauResponse creditBureauResponse=new CreditBureauResponse();
//            List<CreditBureauData> list=cbDao.CIBILClearedGuarantorApplicationsByApplicationId(applicationId);
//            if(list!=null&&!list.isEmpty()){
//                creditBureauResponse.setStatus("00");
//                creditBureauResponse.setReason("Success");
//                creditBureauResponse.setCreditBureauApplications(list);
//            }else{
//                creditBureauResponse.setStatus("S5");
//                creditBureauResponse.setReason("No Guarantor Available for This Application AT Cibil level");
//                creditBureauResponse.setCreditBureauApplications(Arrays.asList(new CreditBureauData()));
//            }
//            
//            finalResp = new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);
//            out.print(finalResp);
//            return mapping.findForward("");
//        } catch (Exception e) {
//            logger.error("Error:" + MyException.getExceptionLog(e));
//            finalResp = xmlGen.response("S5", "Unable to process request");
//            out.print(finalResp);
//            return mapping.findForward("");
//        } finally {
//            if (cbDao != null) {
//                cbDao.closeDBConnections();
//            }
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

    public HashMap generateOTP(String mobileNo) throws Exception {
        InputStream ins = null;
        HashMap map = null;
        String otp_Url = "";
        String sKey = sessionKeyGenerator.nextKey();
        try{
                    ResourceBundle rb = ResourceBundleObject.getInstance();
                     otp_Url = rb.getString("UBI_OTP_URL");
                }catch(Exception e){
                        e.printStackTrace();
                }
        URL url = new URL(String.format(otp_Url,
                mobileNo, sKey,"true"));
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        if (conn.getResponseCode() != 200) {
            throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
        }
        ins = conn.getInputStream();
        XMLParser parser = new XMLParser(ins);
        map = parser.getMap();
        map.put("SessionKey", sKey);
        System.out.println("Response From OTP..............   " + map);
        return map;
    }
    
    public HashMap validateOTP(String mobileNo, String sessionkey, String otp) {
        InputStream ins = null;
        HashMap map = null;
        String otp_Url = "";
        try{
                    ResourceBundle rb = ResourceBundleObject.getInstance();
                     otp_Url = rb.getString("UBI_VERIFY_OTP_URL");
                }catch(Exception e){
                        e.printStackTrace();
                }
        try {
            URL url = new URL(
                    String.format(otp_Url,
                            mobileNo, sessionkey, otp));
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            if (conn.getResponseCode() != 200) {
                throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
            }
            ins = conn.getInputStream();
            XMLParser parser = new XMLParser(ins);
            map = parser.getMap();
            System.out.println("Verification Success.......  "+map);

        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("Exception Ocuured OTP Verification Failed.....");
        }
        return map;
    }
    
    public ActionForward CB_CIBILPendingAtCMApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBICreditBureauServicesAction CIBILPendingAtCMApplicationsCount  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            int ApplicationsCount =0;
            List<String> unitsList = cbDao.getUnitsListByTeId(Integer.parseInt(loginId));
            logger.info("Units List=" + unitsList);
            ApplicationsCount=cbDao.getCIBILPendingAtCMApplicationsCount(unitsList);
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
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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
    
    public ActionForward CB_CIBILPendingAtCMApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
         logger.info(" ########## UBICreditBureauServicesAction CB_CIBILPendingAtCMApplications  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String finalResp = "";
        String paginationData[]=new String[2];
        String currentRecord="";
        String entriesPerPage="";
        UBICreditBureauDao cbDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);

                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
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
            if (UBILoanConstants.CB.equalsIgnoreCase(designation)) {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                finalResp = xmlGen.response("S5", "Invalid Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }

            cbDao = new UBICreditBureauDao();
            List<String> unitsList = cbDao.getUnitsListByTeId(Integer.parseInt(loginId));
            logger.info("Units List=" + unitsList);
            CreditBureauResponse creditBureauResponse = new CreditBureauResponse();
            creditBureauResponse.setStatus("00");
            creditBureauResponse.setReason("Success");
            creditBureauResponse.setCreditBureauApplications(cbDao.CIBILPendingAtCMApplications(unitsList, Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage)));

            finalResp = new Gson().toJson(creditBureauResponse);//new JAXBUtil().convertObjectToXml(creditBureauResponse, CreditBureauResponse.class);//new Gson().toJson(creditBureauResponse);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }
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
