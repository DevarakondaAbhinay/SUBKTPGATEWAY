/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.dao.FS_TransactionDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBILoanReportsDao;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.LoanAccountOpenstatus;
import com.subk.form.LoanOriginationForm;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Ramakrishna
 */
public class UBIWebPortalServicesAction extends DispatchAction {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    /**
     * This is the action called from the Struts framework.
     *
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @throws java.lang.Exception
     * @return
     */
    private Logger logger = Logger.getLogger(UBIWebPortalServicesAction.class);

    public ActionForward getPendingAtSuperior(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Pending at Superior Applications #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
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

            List<LoanOriginationForm> loansList = reportsDao.getPendingAtSuperiorApplications(bcoIdslist, designation);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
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

    public ActionForward getPendingAtSubordinate(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Pending at Subordinate Applications #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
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
//                CSCProfileDao loginDao = new CSCProfileDao(loginId, password);
//                if (!loginDao.isUserExist()) {
//                    logger.info("User not found");
//                    logger.info(loginDao.getReason());
//                    finalResp = xmlGen.response("S5", loginDao.getReason());
//                    out.print(finalResp);
//                    return mapping.findForward("");
//                }

                logger.info("Invalid user to access this service");
                finalResp = xmlGen.response("S5", "Invalid user to access this service");
                out.print(finalResp);
                return mapping.findForward("");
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
//                int bcoId = reportsDao.getBcoId(loginId);
//                bcoIdslist.add(bcoId + "");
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

            List<LoanOriginationForm> loansList = reportsDao.getPendingAtSubordinateApplications(bcoIdslist, designation);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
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

    public ActionForward getPendingForReview(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Pending for review Applications #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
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

            List<LoanOriginationForm> loansList = reportsDao.getPendingForReviewApplications(bcoIdslist, designation);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            String MaxLoanAmountInJLG = "";
            String MIN_JLGMembers = "";
            String MAX_JLGMembers = "";
            if (designation.equalsIgnoreCase("BC")) {
                List<String> subkIdslist = new ArrayList<String>();
                for(LoanOriginationForm originationForm:loansList){
                    subkIdslist.add(originationForm.getSubkId());
                }
                HashMap<String,String> map=reportsDao.getSubDistrictAndVillageBySubkIds(subkIdslist);
                List<LoanOriginationForm> loansListForBC=new ArrayList<LoanOriginationForm>();
                for(LoanOriginationForm originationForm:loansList){
                    originationForm.setfXVerificationStatus(originationForm.getLoanAmount());
                    originationForm.setfXAppraisalVerificationStatus(originationForm.getVillageCode());
                    originationForm.settEVerificationStatus(map.get(originationForm.getSubkId()));
                    originationForm.setuHVerificationStatus(originationForm.getGroupLeaderName());
                    loansListForBC.add(originationForm);
                }
                loansList=loansListForBC;
                try{
                    ResourceBundle rb = ResourceBundleObject.getInstance();
                    MIN_JLGMembers = rb.getString("UBI_MIN_JLGMembers");
                    MAX_JLGMembers = rb.getString("UBI_MAX_JLGMembers");
                    MaxLoanAmountInJLG = rb.getString("UBI_MaxLoanAmountInJLG");
                }catch(Exception e){
                    e.printStackTrace();
                }
            }else if (designation.equalsIgnoreCase("FX")){
                 List<LoanOriginationForm> loansListForCibilreport=new ArrayList<LoanOriginationForm>();
                for(LoanOriginationForm originationForm:loansList){
                    if(originationForm.getCibilId()!=null && !originationForm.getCibilId().equals("")){
                   String cibilreport_url = hDao.getUploadedCibilReportUrl(Long.parseLong(originationForm.getCibilId()));
                   if(cibilreport_url!=null){
                       originationForm.setCibilReportUpload(cibilreport_url);
                       loansListForCibilreport.add(originationForm);
                   }
                   }
                }
                loansList=loansListForCibilreport;
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            if (designation.equalsIgnoreCase("BC")) 
                finalResp = xml.responseForBC(loansList,MIN_JLGMembers,MAX_JLGMembers,MaxLoanAmountInJLG);
            else    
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

    public ActionForward getApproved(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Approved Applications #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        String password = null;
        String designation = null;
//        HibernateDAO hDao = null;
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

//                hDao = new HibernateDAO();
//                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
//                designation = staffObj.getDesignation();
//                logger.info("Staff designation:" + designation);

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

            List<LoanOriginationForm> loansList = reportsDao.getApprovedLoans(bcoIdslist);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            finalResp = xml.response3(loansList);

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

    public ActionForward getReturned(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Returned Applications #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        String password = null;
        String designation = null;
//        HibernateDAO hDao = null;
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

//                hDao = new HibernateDAO();
//                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
//                designation = staffObj.getDesignation();
//                logger.info("Staff designation:" + designation);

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

            List<LoanOriginationForm> loansList = reportsDao.getReturnedLoans(bcoIdslist);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            finalResp = xml.response2(loansList);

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

    public ActionForward getRejected(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Rejected Applications #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        String password = null;
        String designation = null;
//        HibernateDAO hDao = null;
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

//                hDao = new HibernateDAO();
//                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
//                designation = staffObj.getDesignation();
//                logger.info("Staff designation:" + designation);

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

            List<LoanOriginationForm> loansList = reportsDao.getRejectedLoans(bcoIdslist);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            Collections.sort(loansList);
            finalResp = xml.response2(loansList);
            System.out.println("Sorted List:::::::::  "+finalResp);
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
    
     public ActionForward getapplicantAccountOpenStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Applications  Account Open Status#########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        String password = null;
        String designation = null;
//        HibernateDAO hDao = null;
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
//            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
//            }

            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
//            if (designation.equalsIgnoreCase("BC")) {
//                int bcoId = reportsDao.getBcoId(loginId);
//                bcoIdslist.add(bcoId + "");
//            } else {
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

//            }

            List<LoanAccountOpenstatus> loansList = reportsDao.getApplicantsAccountStatus(bcoIdslist);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            finalResp = xml.accountopenresponse(loansList);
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
}
