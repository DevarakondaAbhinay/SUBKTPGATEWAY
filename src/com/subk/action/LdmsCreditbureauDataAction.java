/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBICreditBureauDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.form.CreditBureauData;
import com.subk.form.LoanOriginationForm;
import com.subk.util.GenerateSubkID;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanImageConverter;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author ganesh
 */
public class LdmsCreditbureauDataAction extends DispatchAction{
    private static final String SUCCESS = "success";
    private Logger logger = Logger.getLogger(LdmsCreditbureauDataAction.class);
    
    public ActionForward uploadLdmsCreditbureauData(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## LdmsCreditbureauDataAction uploadLdmsCreditbureauData  #########  ");
         PrintWriter out = null;
        String loginId = null;
        String designation = null;
        String subkId = "";
        String branchId = null;
        String kycupload1 = null;
        HashMap respmap = new HashMap();
        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao = null;
        CreditBureauData cbData = new CreditBureauData();
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        Gson jsonObj = new Gson();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                log.info("Request Map::::::::: "+map);
               cbData.init(map);
                loginId = map.get(UBILoanOriginationConstants.LOGINID);
                log.info("loginId*****"+loginId);
//                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation =map.get(UBILoanOriginationConstants.LOGINDESIGNATION);
                if((map.get(UBILoanOriginationConstants.KYCUPLOAD1))!=null&&!(map.get(UBILoanOriginationConstants.KYCUPLOAD1)).equals("")){
                 kycupload1 = map.get(UBILoanOriginationConstants.KYCUPLOAD1);
                }
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + map.get(key));
                    } catch (Exception e) {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(jsonObj.toJson(finalResp));
                return mapping.findForward("");
            }
            CreditBureauData data = new CreditBureauData();
            data.setFieldStaffId(loginId);
//            data.setFieldStaffUpdatedDatetime(cbData.getFieldStaffUpdatedDatetime());
            data.setCbVerificationStatus(cbData.getCbVerificationStatus());
            data.setCbStatus(UBILoanConstants.PROCESS);

            cbDao = new UBICreditBureauDao();
            data.setCbId((Long) cbDao.saveAndFlush(data));
            branchId = cbDao.getBranchIdByStaffId(designation, loginId);
            data.setBranchId(branchId);
            data.setCibilScore(cbData.getCibilScore());
            data.setKycUpload2(kycupload1);
//            cbData.setCibilReportUpload(cibilReportUpload);
//            cbData.setKycUpload1(kycUpload1);
//            
//            cbData.setCibilConcernFormUpload(cibilConcernFormUpload);
//            cbData.setAadharFrontUpload(aadharFrontUpload);
//            cbData.setAadharBackUpload(aadharBackUpload);
            data.setApplicantName(cbData.getApplicantName());
            data.setShopName(cbData.getShopName());
            data.setAddress(cbData.getAddress());
            data.setMobileNo(cbData.getMobileNo());
            data.setLoanAmount(cbData.getLoanAmount());
            data.setAadharNumber(cbData.getAadharNumber());
           
                Hashtable respHT = GenerateSubkID.getCustomerSubkID(loginId);
                if ("00".equalsIgnoreCase((String) respHT.get("STATUS"))) {
                    subkId = String.valueOf(respHT.get("SUBKID"));
                }
            data.setSubkId(subkId);
            data.setCbStatus(UBILoanConstants.APPROVED);
            UBILoanImageConverter converter = new UBILoanImageConverter();
            converter.createCreditBureauKYCFiles(data, branchId, "Applicant");
            cbDao.updateAndFlush(data);
            respmap.put("Status", "00");
            respmap.put("Reason", "Success");
//            finalResp = xmlGen.response(map);

            out.print(jsonObj.toJson(respmap));
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error:" + MyException.getExceptionLog(e));
            respmap.put("Status", "S5");
            respmap.put("Reason", "Unable to process request");
//            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(jsonObj.toJson(respmap));
            return mapping.findForward("");
        } finally {
            if (cbDao != null) {
                cbDao.closeDBConnections();
            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
  
    }
    
    //aadharno update
    
     public ActionForward getAadharUpdate(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## LdmsCreditbureauDataAction getAadharUpdate  #########  ");
        PrintWriter out = null;
        String finalResp = "";
        String loginId = null;
        String password = null;
        String designation = null;
        String cibilId= null;
        String aadharNumber = null;
        
        CreditBureauData cbData = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
         LoanOriginationForm oForm = new LoanOriginationForm();
        UBILoanReportsDao reportsDao = null;

        try {
            out = response.getWriter();
            try {
                
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                cibilId= Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILID));
                aadharNumber= Base64Coder.decodeString(map.get(UBILoanOriginationConstants.AADHARNO));
                logger.debug("map:" + map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                oForm.init(map);
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }

           if(loginId==null){
               logger.info("Login ID missing");
                finalResp = xmlGen.response("S5", "Login Id missing");
                out.print(finalResp);
                return mapping.findForward("");
           }
             cibilId = oForm.getCibilId();
            if (cibilId == null) {
                logger.info("cibilId ID missing");
                finalResp = xmlGen.response("S5", "cibilId Id missing");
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

            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

            }

           UBICreditBureauDao  cbDao=new UBICreditBureauDao();
            boolean issaved = cbDao.updateCibilAadharNo(aadharNumber,cibilId);
            if(issaved){
            finalResp = xmlGen.response("00","Status");    
            }else{
                finalResp = xmlGen.response("s5","Unable to proccess request...");
            }
//            finalResp = finalResp.replace("&", " &amp;");
            finalResp = new String(finalResp.getBytes(), "UTF-8");
            out.print(finalResp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
        } finally {
            if (reportsDao != null) {
                reportsDao.closeDBConnections();
            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }

        return mapping.findForward(SUCCESS);

}
}
