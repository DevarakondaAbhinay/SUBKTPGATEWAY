/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.FS_TransactionDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBILoanReportsDao;
import com.subk.dao.UBILoanUpdateDao;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.LoanOriginationForm;
import com.subk.util.EMICalculator;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.LoanOriginationValidator;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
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
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Ramakrishna
 */
public class UBIBankManagerServicesAction extends DispatchAction {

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
    private Logger logger = Logger.getLogger(UBIBankManagerServicesAction.class);

    public ActionForward getPendingForReview(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBI bank manager Pending for review Applications #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        final String designation = "BM";
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            hDao = new HibernateDAO();
            FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
            String des = staffObj.getDesignation();
            logger.info("Staff designation:" + designation);

            if (des == null || !des.equalsIgnoreCase(designation)) {
                finalResp = xmlGen.response("S5", "Invalid Sold Id");
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            List<String> bcoIdslist = new ArrayList<String>();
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



            List<LoanOriginationForm> loansList = reportsDao.getPendingForReviewApplications(bcoIdslist, designation);
            if (loansList == null || loansList.isEmpty()) {
                logger.info(reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            finalResp = xml.bmResponse(loansList);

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
        final String designation = "BM";
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            hDao = new HibernateDAO();
            FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
            String des = staffObj.getDesignation();
            logger.info("Staff designation:" + designation);

            if (des == null || !des.equalsIgnoreCase(designation)) {
                finalResp = xmlGen.response("S5", "Invalid Sold Id");
                out.print(finalResp);
                return mapping.findForward("");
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
        final String designation = "BM";
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            hDao = new HibernateDAO();
            FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
            String des = staffObj.getDesignation();
            logger.info("Staff designation:" + designation);

            if (des == null || !des.equalsIgnoreCase(designation)) {
                finalResp = xmlGen.response("S5", "Invalid Sold Id");
                out.print(finalResp);
                return mapping.findForward("");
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
        final String designation = "BM";
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            hDao = new HibernateDAO();
            FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
            String des = staffObj.getDesignation();
            logger.info("Staff designation:" + designation);

            if (des == null || !des.equalsIgnoreCase(designation)) {
                finalResp = xmlGen.response("S5", "Invalid Sold Id");
                out.print(finalResp);
                return mapping.findForward("");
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

    public ActionForward aplicationDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Loan Application details  #########  ");
        PrintWriter out = null;
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        UBILoanReportsDao reportsDao = null;
        HibernateDAO hDao = null;
        String loginId = null;
        final String designation = "BM";
        String applicationId = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                applicationId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            hDao = new HibernateDAO();
            FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
            String des = staffObj.getDesignation();
            logger.info("Staff designation:" + designation);

            if (des == null || !des.equalsIgnoreCase(designation)) {
                finalResp = xmlGen.response("S5", "Invalid Sold Id");
                out.print(finalResp);
                return mapping.findForward("");
            }
            reportsDao = new UBILoanReportsDao();
            LoanOriginationForm applicationDetails = reportsDao.getApplicationDetails(Long.valueOf(applicationId));

            if (applicationDetails == null) {
                logger.info("Application details not fetched:" + reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            finalResp = xml.response(applicationDetails);
            finalResp = finalResp.replace("&", " &amp;");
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

    public ActionForward updateVerificationStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Loan verification status update #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
//        String password = null;
       final String designation = "BM";
        HibernateDAO hDao = null;
        String applicationId = null;
        String verificationStatus = null;
        String remarks = null;
        String approvedAmount = null;
        String noOfTerms = null;
        String interestRate = null;
        String emiAmount = null;
        String savingAccnumber = null;
        String bankCustId = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
//                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
//                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
                verificationStatus = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.VERIFICATIONSSTATUS));
                try {
                    remarks = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.REMARKS));
                } catch (Exception e) {
                }


                try {
                    approvedAmount = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPROVEDLOANAMOUNT));
                } catch (Exception e) {
                }
                try {
                    noOfTerms = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.NOOFTERMS));
                } catch (Exception e) {
                }
                try {
                    interestRate = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.INTERESTRATE));
                } catch (Exception e) {
                }
                try {
                    emiAmount = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.EMIAMOUNT));
                } catch (Exception e) {
                }
                try {
                    savingAccnumber = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.SAVINGACCOUNTNO));
                } catch (Exception e) {
                }
                try {
                    bankCustId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.BANKCUSTOMERID));
                } catch (Exception e) {
                }

            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            logger.info("Application Id:" + applicationId);
            logger.info("VerificationStatus:" + verificationStatus);
            logger.info("Remarks:" + remarks);
            logger.info("Approved Amount:" + approvedAmount);
            logger.info("NoOfTerms:" + noOfTerms);
            logger.info("Interest Rate:" + interestRate);
            logger.info("EMI Amount:" + emiAmount);
            logger.info("savingAccnumber:" + savingAccnumber);
            logger.info("BankCustId:" + bankCustId);



            if (loginId == null || designation == null || applicationId == null || verificationStatus == null || remarks == null) {
                finalResp = xmlGen.response("S5", "Parameter Missing");
                out.print(finalResp);
                return mapping.findForward("");
            }



            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
      /*      FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            hDao = new HibernateDAO();
            FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(loginId));
            String des = staffObj.getDesignation();
            logger.info("Staff designation:" + designation);

            if (des == null || !des.equalsIgnoreCase(designation)) {
                finalResp = xmlGen.response("S5", "Invalid Sold Id");
                out.print(finalResp);
                return mapping.findForward("");
            }
*/

            LoanOriginationValidator iValidator = new LoanOriginationValidator();
            if (!iValidator.isValidtoUpdateStatus(Long.valueOf(applicationId), designation)) {
                logger.info(iValidator.getReason());
                finalResp = xmlGen.response("S5", iValidator.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }




            if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPROVED)) {
                EMICalculator emiCal = new EMICalculator();
                Double calEmi = emiCal.calcEmi(Double.valueOf(approvedAmount), Double.valueOf(interestRate), Double.valueOf(noOfTerms));

                long calEmiAmt = Math.round(calEmi);
                logger.info("Received EMI amount:" + emiAmount);
                logger.info("Calculated EMI amount:" + calEmiAmt);
                if (Long.valueOf(emiAmount) != calEmiAmt) {
                    logger.info("Received EMI amount is not correct");
                    finalResp = xmlGen.response("S5", "Received EMI amount is not correct");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

            }



            UBILoanUpdateDao updateDao = new UBILoanUpdateDao();
            if (!updateDao.updateVerificationStatus(Long.valueOf(applicationId), designation, verificationStatus, remarks)) {
                logger.info(updateDao.getReason());
                finalResp = xmlGen.response("S5", updateDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }



            if (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPROVED)) {
                if (!bankCustId.equals("") && !savingAccnumber.equals("")) {
                    if (iValidator.isBankCustIDExists(bankCustId)) {
                        boolean flag1 = updateDao.updateBankCustID(bankCustId);
                    }
                    boolean flag = updateDao.updateSanctionDetailsForExistingCustomer(applicationId, approvedAmount, noOfTerms, interestRate, emiAmount, savingAccnumber, bankCustId);
                    if(flag){
                        UBILoanReportsDao reportsDao = new UBILoanReportsDao();
                         String subkId = reportsDao.getSubKId(applicationId);
                          System.out.println("SubkID::::::::::::::::::::::::::::::::::   "+subkId);
                         updateDao.updateSavingAccountOpenStatus(subkId);
                    }
                }
                boolean flag = updateDao.updateSanctionDetails(applicationId, approvedAmount, noOfTerms, interestRate, emiAmount);
                logger.info("Saction details update status:" + flag);
            }
            finalResp = xmlGen.response("00", "Success");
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
