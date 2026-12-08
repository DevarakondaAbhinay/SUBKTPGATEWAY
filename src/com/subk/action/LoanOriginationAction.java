/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.core.FxAppraisal;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.LoanAppStatusHistoryDao;
import com.subk.dao.LoanOriginationDao;
import com.subk.dao.LoanPreacquisitionDao;
import com.subk.dao.SavingAcProfileDao;
import com.subk.dao.UBILoanDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.dao.UBILoanUpdateDao;
import com.subk.form.FXAppraisalForm;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.HOLC_TransactionForm;
import com.subk.form.HolcApprovels;
import com.subk.form.LoanOriginationForm;
import com.subk.form.UnitODStatus;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.PDFGeneration;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanImageConverter;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.util.UBILoanOriginationMultiPartDataPush;
import com.subk.util.UBIOriginationDataPushProcessor;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.HOLCValidator;
import com.subk.validator.LoanOriginationInputValidator;
import com.subk.validator.LoanOriginationValidator;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.CustomerFPRegWithPINForm;
import java.io.File;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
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
public class LoanOriginationAction extends DispatchAction {
  
    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    private static final ResourceBundle rb = ResourceBundle.getBundle("systempath");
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
    private Logger logger = Logger.getLogger(LoanOriginationAction.class);

    public ActionForward origination(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Loan Origination  #########  ");
        PrintWriter out = null;
        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        SavingAcProfileDao savingDao = null;
        LoanAppStatusHistoryDao histDao = null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                logger.info("Education(With Base64)= "+map.get(UBILoanOriginationConstants.EDUCATION));
                logger.info("Education(Without Base64)= "+Base64Coder.decodeString(map.get(UBILoanOriginationConstants.EDUCATION)));
                logger.info("AGE(With Base64)= "+map.get(UBILoanOriginationConstants.AGE));
                logger.info("AGE(Without Base64)= "+Base64Coder.decodeString(map.get(UBILoanOriginationConstants.AGE)));
                System.out.println("EKYC AUTH CODE:: "+Base64Coder.decodeString(map.get(UBILoanOriginationConstants.Ekyc_AuthCode)) + "CreatedDatetime      " +Base64Coder.decodeString(map.get(UBILoanOriginationConstants.Ekyc_createdDatetime)));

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
            System.out.println("EKYC>>>>>>>>>>>>>>>>  "+oForm.getEkyc_AuthCode());
            System.out.println("EKYC>>>>>>>>>>>>>>>>  "+oForm.getEkyc_createdDatetime());
            System.out.println("EKYC>>>>>>>>>>>>>>>>  "+oForm.getEkyc_ApplicantPhoto());

//            LoanOriginationInputValidator validator = new LoanOriginationInputValidator();
//            if (!validator.isValidBcoProfile(oForm.getBcoMobile(), oForm.getBcoPin())) {
//                logger.info(validator.getReason());
//                finalResp = xmlGen.response("S5", validator.getReason());
//                out.print(out);
//                return mapping.findForward("");
//            }

//            logger.debug("Idproof code:" + oForm.getRelationType());

            CSCProfileDao loginDao = new CSCProfileDao(oForm.getLoginId(), oForm.getPassword());
            if (!loginDao.isUserExist()) {
                logger.info("User not found");
                logger.info(loginDao.getReason());
                finalResp = xmlGen.response("S5", loginDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");

            }




            hDao = new HibernateDAO();
            BCOLoginForm bcoProfile = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, oForm.getLoginId());

            String solId = bcoProfile.getBranchID();
            int bcoId = bcoProfile.getBcoID();

            if (solId == null) {
                logger.info("Sol Id not mapped");
                finalResp = xmlGen.response("S5", "Sol Id not mapped");
                out.print(finalResp);
                return mapping.findForward("");
            }

            oForm.setSolID_CODE(solId);
            oForm.setBcoID(bcoId);
            oForm.setbCO_NAME(bcoProfile.getBcoName());
            oForm.setbCO_ID(bcoId + "");
            oForm.setApplicationStatus(UBILoanOriginationConstants.PROCESS);
            oForm.setbCVerificationStatus(UBILoanOriginationConstants.PENDING);

            LoanOriginationInputValidator validator = new LoanOriginationInputValidator(oForm);

            logger.info("Validation status:" + validator.isValid());
            logger.info("Validation status:" + validator.getReason());


            String savingAcInfo = oForm.getSavingACInfo();
            logger.info("Saving ac Info:" + savingAcInfo);

            if (savingAcInfo == null) {
                logger.info("Invalid saving A/C info");
                finalResp = xmlGen.response("S5", "Invalid saving A/C info");
                out.print(finalResp);
                return mapping.findForward("");
            }


            if (savingAcInfo.equalsIgnoreCase("NEW")) {
                if (!validator.isValidInputForNewSavingAC()) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response("S5", validator.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                if (oForm.getSubkId() == null || oForm.getSubkId().length() != 10) {
                    logger.info("Invalid subk id");
                    finalResp = xmlGen.response("S5", "Invalid customer Subk Id");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

            } else if (savingAcInfo.equalsIgnoreCase("EXISTING")) {
                if (!validator.isValid()) {
                    logger.info(validator.getReason());
                    finalResp = xmlGen.response("S5", validator.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                if (oForm.getSavingAccountNo() == null || oForm.getBankCustomerId() == null) {
                    logger.info("Invalid subk id");
                    finalResp = xmlGen.response("S5", "Missing customer saving Account details");
                    out.print(finalResp);
                    return mapping.findForward("");
                }

            } else if (!savingAcInfo.equalsIgnoreCase("OLD") && !savingAcInfo.equalsIgnoreCase("EXISTING")) {
                logger.info("Invalid Saving A/C info");
                finalResp = xmlGen.response("S5", "Invalid Saving A/C info");
                out.print(finalResp);
                return mapping.findForward("");
            }


            oForm.setCust_Status_CODE("OTH");



            LoanPreacquisitionDao preLoanDao = new LoanPreacquisitionDao();
            boolean flag = preLoanDao.savePreacquisitionData(oForm);
            logger.info("Loan Preacquisition data save flag:" + flag);

            if (!flag) {
                logger.info(preLoanDao.getReason());
                finalResp = xmlGen.response("S5", preLoanDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            Long applicationId = preLoanDao.getApplicationId();
            logger.info("Loan Application ID:" + applicationId);
            oForm.setApplicationId(applicationId);


            String bcRecom = oForm.getbCRecommendation();
            logger.info("BC recommendation:" + bcRecom);


            if (!bcRecom.equalsIgnoreCase("YES")) {
                logger.info("closing application with out Loan origination");
                finalResp = xmlGen.response("00", "Success");
                out.print(finalResp);
                return mapping.findForward("");
            }


            logger.info("Saving ac Info:" + savingAcInfo);


            if (savingAcInfo.equalsIgnoreCase("New")) {
                String regStatus = regCustomer(mapping, form, request, response, oForm);
                logger.info("Registration status:" + regStatus);


                if (regStatus == null || !regStatus.equalsIgnoreCase("Success")) {
                    logger.info("Customer profile creation failed with status :" + regStatus);
                    finalResp = xmlGen.response("S5", regStatus);
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                savingDao = new SavingAcProfileDao();
                savingDao.updateCusProfile(oForm);

//                oForm.setfXVerificationStatus(UBILoanOriginationConstants.PENDING);

                flag = savingDao.insertSavingACProfile(oForm);
                logger.info("Saving AC profile flag:" + flag);
                if (!flag) {
                    logger.info(savingDao.getReason());
                    finalResp = xmlGen.response("S5", savingDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

            }

            String bcRecommendation = oForm.getbCRecommendation();

            if (bcRecommendation != null && bcRecommendation.equalsIgnoreCase("YES")) {
                LoanOriginationDao originationDao = new LoanOriginationDao();
                flag = originationDao.insertOriginationData(oForm);
                logger.info("Saving origination data flag:" + flag);
                if (!flag) {
                    logger.info(originationDao.getReason());
                    finalResp = xmlGen.response("S5", originationDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            }


            histDao = new LoanAppStatusHistoryDao();
            histDao.saveHistory(applicationId, oForm.getApplicationStatus(), oForm.getLoginId(), null);


            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put(UBILoanOriginationConstants.APPLICATIONID, applicationId);
            map.put(UBILoanOriginationConstants.SUBKID, oForm.getSubkId());


            finalResp = xmlGen.response(map);
            out.print(finalResp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (histDao != null) {
                histDao.closeDBConnections();
            }

            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (savingDao != null) {
                savingDao.closeDBConnections();
            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }

    }

    public ActionForward groupOrIndividualFormation(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Grop or Individual formatio  #########  ");
        PrintWriter out = null;
        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        SavingAcProfileDao savingDao = null;
        LoanAppStatusHistoryDao histDao = null;
        HibernateDAO hDao = null;
        String applicationIds = null;
        UBILoanUpdateDao updateDao = null;
        String groupName = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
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
                applicationIds = Base64Coder.decodeString(map.get("ApplicationIds"));
                if (map.get(UBILoanOriginationConstants.GROUPNAME) != null) {
                    groupName = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.GROUPNAME));
                }
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }

            CSCProfileDao loginDao = new CSCProfileDao(oForm.getLoginId(), oForm.getPassword());
            if (!loginDao.isUserExist()) {
                logger.info("User not found");
                logger.info(loginDao.getReason());
                finalResp = xmlGen.response("S5", loginDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");

            }

            logger.info("Login id:" + oForm.getLoginId());

            String loanType = oForm.getLoanType();
            logger.info("LoanType:" + loanType);
            logger.info("ApplicationIds:" + applicationIds);


            if (loanType == null) {
                logger.info("Loan type is missing");
                finalResp = xmlGen.response("S5", "Loan type is missing");
                out.print(finalResp);
                return mapping.findForward("");
            }




            String[] apps = applicationIds.split("\\|");
            List<String> list = new ArrayList<String>();
            list = Arrays.asList(apps);
            boolean flag = false;
            updateDao = new UBILoanUpdateDao();
            int groupId = 0;
            if (loanType.equalsIgnoreCase("I")) {

                flag = updateDao.updateBCVerificationStatus(list, UBILoanOriginationConstants.APPROVED);
                logger.info("Update bc Verification status:" + flag);
                if (!flag) {
                    logger.info(updateDao.getReason());
                    finalResp = xmlGen.response("S5", updateDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else if (loanType.equalsIgnoreCase("G")) {

                flag = updateDao.createGroup(groupName, oForm.getLoginId());
                if (!flag) {
                    logger.info(updateDao.getReason());
                    finalResp = xmlGen.response("S5", updateDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                groupId = updateDao.getGroupId();
                logger.info("Group Id:" + groupId);
                flag = updateDao.updateBCVerificationStatus(list, UBILoanOriginationConstants.APPROVED);
                logger.info("BC verification status update flag:" + flag);

                flag = updateDao.updateGroupId(list, groupId + "");
                logger.info("Update GroupId:" + flag);
            } else {
                logger.info("Invalid loan type");
                finalResp = xmlGen.response("S5", "Invalid loan type");
                out.print(finalResp);
                return mapping.findForward("");
            }




            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put(UBILoanOriginationConstants.GROUPID, groupId);


            finalResp = xmlGen.response(map);
            out.print(finalResp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (histDao != null) {
                histDao.closeDBConnections();
            }

            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (savingDao != null) {
                savingDao.closeDBConnections();
            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }

    }

    public ActionForward aplicationDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Loan Application details  #########  ");
        PrintWriter out = null;
        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        UBILoanReportsDao reportsDao = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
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



//            CSCProfileDao loginDao = new CSCProfileDao(oForm.getBcoMobile(), oForm.getBcoPin());
//            if (!loginDao.isUserExist()) {
//                logger.info("User not found");
//                logger.info(loginDao.getReason());
//                finalResp = xmlGen.response("S5", loginDao.getReason());
//                out.print(finalResp);
//                return mapping.findForward("");
//
//            }




            Long applicationId = oForm.getApplicationId();
            if (applicationId == null) {
                logger.info("Application ID missing");
                finalResp = xmlGen.response("S5", "Application Id missing");
                out.print(finalResp);
                return mapping.findForward("");
            }


            reportsDao = new UBILoanReportsDao();
            LoanOriginationForm applicationDetails = reportsDao.getApplicationDetails(applicationId);
            if (applicationDetails == null) {
                logger.info("Application details not fetched:" + reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            finalResp = xml.response(applicationDetails);
            System.out.println("finalResp UBI Edit >>>>>>>>>>>>>   "+finalResp);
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

    public ActionForward communicationAddressDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Loan CommunicationAddress details  #########  ");
        PrintWriter out = null;
        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        UBILoanReportsDao reportsDao = null;

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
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



//            CSCProfileDao loginDao = new CSCProfileDao(oForm.getBcoMobile(), oForm.getBcoPin());
//            if (!loginDao.isUserExist()) {
//                logger.info("User not found");
//                logger.info(loginDao.getReason());
//                finalResp = xmlGen.response("S5", loginDao.getReason());
//                out.print(finalResp);
//                return mapping.findForward("");
//
//            }




            Long applicationId = oForm.getApplicationId();
            if (applicationId == null) {
                logger.info("Application ID missing");
                finalResp = xmlGen.response("S5", "Application Id missing");
                out.print(finalResp);
                return mapping.findForward("");
            }


            reportsDao = new UBILoanReportsDao();
            LoanOriginationForm applicationDetails = reportsDao.getCommunicationAddressDetails(applicationId);
            if (applicationDetails == null) {
                logger.info("Application details not fetched:" + reportsDao.getReason());
                finalResp = xmlGen.response("S5", reportsDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
            finalResp = xml.response4(applicationDetails);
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

    public ActionForward resubmit(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Loan resubmit  #########  ");
        PrintWriter out = null;
        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        SavingAcProfileDao savingDao = null;
        LoanAppStatusHistoryDao histDao = null;
        HibernateDAO hDao = null;
        UBILoanReportsDao reportsDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                logger.info("Education(With Base64)= "+map.get(UBILoanOriginationConstants.EDUCATION));
                logger.info("Education(Without Base64)= "+Base64Coder.decodeString(map.get(UBILoanOriginationConstants.EDUCATION)));
                logger.info("AGE(With Base64)= "+map.get(UBILoanOriginationConstants.AGE));
                logger.info("AGE(Without Base64)= "+Base64Coder.decodeString(map.get(UBILoanOriginationConstants.AGE)));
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

//            LoanOriginationInputValidator validator = new LoanOriginationInputValidator();
//            if (!validator.isValidBcoProfile(oForm.getBcoMobile(), oForm.getBcoPin())) {
//                logger.info(validator.getReason());
//                finalResp = xmlGen.response("S5", validator.getReason());
//                out.print(out);
//                return mapping.findForward("");
//            }


            String designation = oForm.getLoginDesignation();
            logger.info("Login Designation:" + designation);

            if (oForm.getLoginDesignation() == null || oForm.getLoginDesignation().equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(oForm.getLoginId(), oForm.getPassword());
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(oForm.getLoginId(), oForm.getPassword())) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(oForm.getLoginId()));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }



//            hDao = new HibernateDAO();
//            BCOLoginForm bcoProfile = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, oForm.getBcoMobile());
//
//            String solId = bcoProfile.getBranchID();
//            int bcoId = bcoProfile.getBcoID();
//
//            if (solId == null) {
//                logger.info("Sol Id not mapped");
//                finalResp = xmlGen.response("S5", "Sol Id not mapped");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }

//            LoanOriginationDao oDao = new LoanOriginationDao();
//            LoanOriginationForm originationForm = oDao.getLoanOriginationData(oForm.getApplicationId());
            logger.info("********************1" + oForm.getApplicationId());
            reportsDao = new UBILoanReportsDao();
            LoanOriginationForm originationForm = reportsDao.getApplicationDetails(oForm.getApplicationId());
            oForm.setSolID_CODE(originationForm.getSolID_CODE());
            oForm.setBcoID(originationForm.getBcoID());
            oForm.setbCO_ID(originationForm.getbCO_ID());
            oForm.setCust_Status_CODE("OTH");
            logger.info("********************2");

            LoanOriginationInputValidator validator = new LoanOriginationInputValidator(oForm);
            if (!validator.isValid()) {
                logger.info(validator.getReason());
                finalResp = xmlGen.response("S5", validator.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("Loan Application ID:" + oForm.getApplicationId());

            LoanOriginationValidator v = new LoanOriginationValidator();

            if (!v.isValidApplicationtoResubmit(oForm.getApplicationId(), designation)) {
                logger.info(v.getReason());
                finalResp = xmlGen.response("S5", v.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }


            oForm.setApplicationStatus(UBILoanOriginationConstants.PROCESS);



            if (designation.equalsIgnoreCase(UBILoanConstants.BC)) {
                if (originationForm.getApplicationStatus() != null && originationForm.getApplicationStatus().equalsIgnoreCase(UBILoanOriginationConstants.RETURNED)) {
                    oForm.setbCVerificationStatus(UBILoanConstants.APPROVED);
                    oForm.setbCUpdatedDatetime(DateTimeUtil.getDateTime());
                } else {
                    oForm.setbCVerificationStatus(UBILoanConstants.PENDING);
                }
                oForm.setbCUpdatedDatetime(DateTimeUtil.getDateTime());
            } else if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                oForm.setbCVerificationStatus(UBILoanConstants.APPROVED);
                oForm.setbCUpdatedDatetime(originationForm.getbCUpdatedDatetime());
                oForm.setfXVerificationStatus(UBILoanConstants.APPROVED);
                oForm.setFxUpdatedDatetime(DateTimeUtil.getDateTime());
            } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                oForm.setbCVerificationStatus(UBILoanConstants.APPROVED);
                oForm.setbCUpdatedDatetime(originationForm.getbCUpdatedDatetime());
                oForm.setfXVerificationStatus(UBILoanConstants.APPROVED);
                oForm.setFxUpdatedDatetime(originationForm.getFxUpdatedDatetime());
                oForm.settEVerificationStatus(UBILoanConstants.APPROVED);
                oForm.settEUpdatedDatetime(DateTimeUtil.getDateTime());
            } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                oForm.setbCVerificationStatus(UBILoanConstants.APPROVED);
                oForm.setbCUpdatedDatetime(originationForm.getbCUpdatedDatetime());
                oForm.setfXVerificationStatus(UBILoanConstants.APPROVED);
                oForm.setFxUpdatedDatetime(originationForm.getFxUpdatedDatetime());
                oForm.settEVerificationStatus(UBILoanConstants.APPROVED);
                oForm.settEUpdatedDatetime(originationForm.gettEUpdatedDatetime());
                oForm.setuHVerificationStatus(UBILoanConstants.PENDING);
                oForm.setuHUpdatedDatetime(DateTimeUtil.getDateTime());
//                UBIOriginationDataPushProcessor pushProcessor = new UBIOriginationDataPushProcessor();
//                if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
////                    reportsDao = new UBILoanReportsDao();
////                LoanOriginationForm applicationDetails = reportsDao.getApplicationDetails(Long.valueOf(applicationId));
//                    oForm.setTransType("RESUBMIT");
//                    boolean flag = pushProcessor.pushApplicationDetails(oForm);
//                    if (!flag) {
//                        logger.info(pushProcessor.getReason());
//                        finalResp = xmlGen.response(pushProcessor.getStatus(), pushProcessor.getReason());
//                        out.print(finalResp);
//                        return mapping.findForward("");
//                    }
//                }

            } else {
                logger.info("Invalid staff Designation");
                finalResp = xmlGen.response("S5", "Invalid staff Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }


            LoanPreacquisitionDao preLoanDao = new LoanPreacquisitionDao();
            boolean flag = preLoanDao.updatePreacquisitionData(oForm);


            logger.info("Loan Preacquisition data save flag:" + flag);

            if (!flag) {
                logger.info(preLoanDao.getReason());
                finalResp = xmlGen.response("S5", preLoanDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

//            Long applicationId = preLoanDao.getApplicationId();
//            logger.info("Loan Application ID:" + applicationId);
//            oForm.setApplicationId(applicationId);


            String bcRecom = oForm.getbCRecommendation();
            logger.info("BC recommendation:" + bcRecom);


            if (!bcRecom.equalsIgnoreCase("YES")) {
                logger.info("closing application with out Loan origination");
                finalResp = xmlGen.response("00", "Success");
                out.print(finalResp);
                return mapping.findForward("");
            }


            String savingAcInfo = oForm.getSavingACInfo();
            logger.info("Saving ac Info:" + savingAcInfo);


            if (savingAcInfo.equalsIgnoreCase("New")) {

                savingDao = new SavingAcProfileDao();
                savingDao.updateCusProfile(oForm);

//                oForm.setfXVerificationStatus(UBILoanOriginationConstants.PENDING);

                flag = savingDao.updateSavingACProfile(oForm);
                logger.info("Saving AC profile flag:" + flag);
                if (!flag) {
                    logger.info(savingDao.getReason());
                    finalResp = xmlGen.response("S5", savingDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

            }

            LoanOriginationDao originationDao = new LoanOriginationDao();
            flag = originationDao.updateOriginationData(oForm);
            logger.info("Saving origination data flag:" + flag);
            if (!flag) {
                logger.info(originationDao.getReason());
                finalResp = xmlGen.response("S5", originationDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }


            histDao = new LoanAppStatusHistoryDao();
            histDao.saveHistory(oForm.getApplicationId(), oForm.getApplicationStatus(), oForm.getLoginId(), null);


            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put(UBILoanOriginationConstants.APPLICATIONID, oForm.getApplicationId());
            map.put(UBILoanOriginationConstants.SUBKID, oForm.getSubkId());


            finalResp = xmlGen.response(map);
            out.print(finalResp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (histDao != null) {
                histDao.closeDBConnections();
            }

            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (savingDao != null) {
                savingDao.closeDBConnections();
            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }

    }

    public ActionForward checkApplicationEditOption(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## check Loan application resubmit option  #########  ");
        PrintWriter out = null;
        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        SavingAcProfileDao savingDao = null;
        LoanAppStatusHistoryDao histDao = null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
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



            String designation = oForm.getLoginDesignation();
            logger.info("Login Designation:" + designation);

            if (oForm.getLoginDesignation() == null || oForm.getLoginDesignation().equalsIgnoreCase("BC")) {
                designation = "BC";
                CSCProfileDao loginDao = new CSCProfileDao(oForm.getLoginId(), oForm.getPassword());
                if (!loginDao.isUserExist()) {
                    logger.info("User not found");
                    logger.info(loginDao.getReason());
                    finalResp = xmlGen.response("S5", loginDao.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            } else {
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(oForm.getLoginId(), oForm.getPassword())) {
                    logger.info(staffVal.getReason());
                    finalResp = xmlGen.response("S5", staffVal.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }

                hDao = new HibernateDAO();
                FieldStaffLoginForm staffObj = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.valueOf(oForm.getLoginId()));
                designation = staffObj.getDesignation();
                logger.info("Staff designation:" + designation);

            }

            Long applicationId = oForm.getApplicationId();


            LoanOriginationValidator orgValidator = new LoanOriginationValidator();
            if (!orgValidator.isValidApplicationtoResubmit(applicationId, designation)) {
                logger.info(orgValidator.getReason());
                finalResp = xmlGen.response("S5", orgValidator.getReason());
                out.print(finalResp);
                return mapping.findForward("");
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
            if (histDao != null) {
                histDao.closeDBConnections();
            }

            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (savingDao != null) {
                savingDao.closeDBConnections();
            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }


    }

    public ActionForward updateVerificationStatus(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## Loan verification status update #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String rootdirectory = rb.getString("rootdirectory");
//        try {
//            ResourceBundle rb = ResourceBundleObject.getInstance();
//            rootdirectory = rb.getString("UBI_Images_Directory");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        String applicationId = null;
        String verificationStatus = null;
        String remarks = null;
        String UH_Recommended_LoanAmount=null;
        String UH_Recommended_InstalmentAmount=null;
        String UH_Recommended_NoOfMonths=null;
        String holcRecommendedLoanAmount=null;
        String holcRecommendedInstalmentAmount=null;
        String holcRecommendedNoOfMonths=null;
        UBILoanReportsDao reportsDao = null;
        File pdfFilepath = null;
        File kycpdfFilepath = null;
        String applicanphotostringpath = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.info(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
//                oForm.init(map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                applicationId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID));
                verificationStatus = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.VERIFICATIONSSTATUS));
                remarks = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.REMARKS));
                if(designation!=null&&UBILoanConstants.UH.equalsIgnoreCase(designation)){
                    UH_Recommended_LoanAmount = Base64Coder.decodeString(map.get("UH_Recommended_LoanAmount"));
                    UH_Recommended_InstalmentAmount = Base64Coder.decodeString(map.get("UH_Recommended_InstalmentAmount"));
                    UH_Recommended_NoOfMonths = Base64Coder.decodeString(map.get("UH_Recommended_NoOfMonths"));
                }else if(designation!=null&&UBILoanConstants.HOLC.equalsIgnoreCase(designation)){
                    holcRecommendedLoanAmount = (String)map.get("HOLC_Recommended_LoanAmount")!="null"?Base64Coder.decodeString(map.get("HOLC_Recommended_LoanAmount")):"";
                    holcRecommendedInstalmentAmount = (String)map.get("HOLC_Recommended_InstalmentAmount")!=null?Base64Coder.decodeString(map.get("HOLC_Recommended_InstalmentAmount")):""; //Base64Coder.decodeString(map.get("HOLC_Recommended_InstalmentAmount"));
                    holcRecommendedNoOfMonths =(String)map.get("HOLC_Recommended_NoOfMonths")!=null?Base64Coder.decodeString(map.get("HOLC_Recommended_NoOfMonths")):""; //Base64Coder.decodeString(map.get("HOLC_Recommended_NoOfMonths"));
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

            if (loginId == null || password == null || designation == null || applicationId == null || verificationStatus == null || remarks == null) {
                finalResp = xmlGen.response("S5", "Parameter Missing");
                out.print(finalResp);
                return mapping.findForward("");
            }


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



            LoanOriginationValidator iValidator = new LoanOriginationValidator();
            if (!iValidator.isValidtoUpdateStatus(Long.valueOf(applicationId), designation)) {
                logger.info(iValidator.getReason());
                finalResp = xmlGen.response("S5", iValidator.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }

            UBILoanDao loanDao=new UBILoanDao();
            long procCode=0l;
            boolean holcStatus=false;
//            UBIOriginationDataPushProcessor pushProcessor = new UBIOriginationDataPushProcessor();
            UBILoanOriginationMultiPartDataPush multidatapushProcessor = new UBILoanOriginationMultiPartDataPush();
            if (designation.equalsIgnoreCase(UBILoanConstants.UH) && verificationStatus.equalsIgnoreCase(UBILoanConstants.APPROVED)) {
                reportsDao = new UBILoanReportsDao();
                PDFGeneration cmpltdPDFGeneration = new PDFGeneration();
                String hdVerificationStatus=reportsDao.getHdVerificationStatus(Long.parseLong(applicationId));
                if(!UBILoanConstants.APPROVED.equalsIgnoreCase(hdVerificationStatus)){
                    logger.info("HelpDesk verfication pending.Please contact to HelpDesk team  for ApplicationId="+applicationId);
                    finalResp = xmlGen.response("S5", "HelpDesk verfication pending.Please contact to HelpDesk team");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                hDao.updateUH_Recommendation(remarks,UH_Recommended_LoanAmount,UH_Recommended_InstalmentAmount,UH_Recommended_NoOfMonths,applicationId);
                LoanOriginationForm applicationDetails = reportsDao.getApplicationDetails(Long.valueOf(applicationId));
                System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAA  : "+applicationDetails.getEkyc_ApplicantPhoto());
                LoanOriginationForm communicationDetails = reportsDao.getCommunicationAddressDetails(Long.valueOf(applicationId));
                 String applicationid = String.valueOf(applicationDetails.getApplicationId());
                 String solid_code = applicationDetails.getSolID_CODE();
                FXAppraisalForm appraisalForm = reportsDao.getAppraisalApplicationDetailsById(applicationid);
                String appliphotopath = appraisalForm.getApplicantPhoto();
                System.out.println("appliphotopath........"+appliphotopath);
                String[] appliphotopatharray = appliphotopath.split("-");
                System.out.println("appliphotopath array........"+appliphotopatharray);
                String appliphotopathfilename = appliphotopatharray[2];
                applicanphotostringpath = rootdirectory + File.separator + solid_code + File.separator + appraisalForm.getApplicationId() + File.separator + appliphotopathfilename;
                procCode=applicationDetails.getProductCode();
                if(procCode==100){
                  String appraisalpdf = cmpltdPDFGeneration.GeneratePDFFile(appraisalForm, solid_code);
                  String guarantorpdf = cmpltdPDFGeneration.generateGuarantorPDF(appraisalForm, solid_code);
                  String kycdocpdf = cmpltdPDFGeneration.generateKYCDOCPDF(appraisalForm, solid_code);
                  pdfFilepath = new File(appraisalpdf);
                  kycpdfFilepath = new File(kycdocpdf);
                }else{
                  String pdfFontFile=request.getServletContext().getRealPath("/WEB-INF")+"/pdffonts/Wingdings Regular.ttf";
                  String appraisalpdf = cmpltdPDFGeneration.GenerateSamruddhiPlusPDFFile(appraisalForm, solid_code,pdfFontFile,applicationDetails,communicationDetails);
                  String guarantorpdf = cmpltdPDFGeneration.generateGuarantorPDF(appraisalForm, solid_code);
                  String kycdocpdf = cmpltdPDFGeneration.generateKYCDOCPDF(appraisalForm, solid_code);
                  pdfFilepath = new File(appraisalpdf);
                  kycpdfFilepath = new File(kycdocpdf);
                }
                if(procCode==100){
                    UnitODStatus oDStatus=loanDao.getUnitODStatus(applicationDetails.getSolID_CODE());
                    if(oDStatus!=null){
                        logger.info("oDStatus="+oDStatus.toString());
                        if(oDStatus.getOD()<=10){
                            applicationDetails.setTransType("SUBMIT");
                            applicationDetails.setUH_Recommended_LoanAmount(UH_Recommended_LoanAmount);
                            applicationDetails.setUH_Recommended_InstalmentAmount(UH_Recommended_InstalmentAmount);
                            applicationDetails.setUH_Recommended_NoOfMonths(UH_Recommended_NoOfMonths);
                            applicationDetails.setuHRemarks(remarks);
                            boolean flag = multidatapushProcessor.pushApplicationsDataFiles(applicationDetails, pdfFilepath, kycpdfFilepath, applicanphotostringpath);
//                       boolean flag = pushProcessor.pushApplicationDetails(applicationDetails);
                            if (!flag) {
                                logger.info(iValidator.getReason());
                                finalResp = xmlGen.response("S5", multidatapushProcessor.getReason());
                                out.print(finalResp);
                                return mapping.findForward("");
                            }
                          logger.info("Application ID:"+applicationId+" To BM Portel");
                        }else{
                            procCode=101;
                        }
                    }else{
                        logger.info("Theres is No ODStatus Percentage for SolId="+applicationDetails.getSolID_CODE());
                        finalResp = xmlGen.response("S5", "Theres is No ODStatus Percentage for SolId="+applicationDetails.getSolID_CODE());
                        out.print(finalResp);
                        return mapping.findForward("");
                    }
                }
            }

            if (designation.equalsIgnoreCase(UBILoanConstants.HOLC) && (verificationStatus.equalsIgnoreCase(UBILoanConstants.APPROVED) || verificationStatus.equalsIgnoreCase(UBILoanConstants.REJECTED) || verificationStatus.equalsIgnoreCase(UBILoanConstants.RETURNED))) {
                HolcApprovels  approvels=new HolcApprovels();
                approvels.setApplicationid(Long.valueOf(applicationId));
                approvels.setEmpid(Integer.parseInt(loginId));
                approvels.setApprovelStatus(verificationStatus);//UBILoanConstants.APPROVED
                approvels.setUpdateDateTime(DateTimeUtil.getDateTime());
                approvels.setRecommendedLoanAmount(holcRecommendedLoanAmount);
                approvels.setRecommendedInstalmentAmount(holcRecommendedInstalmentAmount);
                approvels.setRecommendedNoOfMonths(holcRecommendedNoOfMonths);
                approvels.setRemarks(remarks);
                loanDao.saveAndFlush(approvels);
                if (designation.equalsIgnoreCase(UBILoanConstants.HOLC) && verificationStatus.equalsIgnoreCase(UBILoanConstants.APPROVED)) {
                    List<HolcApprovels> approvelsList = loanDao.getHolcApprovels(Long.valueOf(applicationId));
                    List<Integer> empidsList = new ArrayList<Integer>();
                    if (approvelsList != null && !approvelsList.isEmpty()) {
                        logger.info("approvelsList size=" + approvelsList.size());
                        for (HolcApprovels approvel : approvelsList) {
                            empidsList.add(approvel.getEmpid());
                            logger.info("approvel=" + approvel.toString());
                        }
                    }
                    logger.info("empidsList size=" + empidsList);
                    List<HOLC_TransactionForm> holcProfiles = loanDao.getHolcProfiles(empidsList);
                    List<Integer> roleidsList = new ArrayList<Integer>();
                    if (holcProfiles != null && !holcProfiles.isEmpty()) {
                        for (HOLC_TransactionForm holctf : holcProfiles) {
                            roleidsList.add(holctf.getRole());
                        }
                    }
                    logger.info("roleidsList size=" + roleidsList);
                    int role1count = 0, role2count = 0;
                    if (roleidsList != null && !roleidsList.isEmpty()) {
                        for (int roleid : roleidsList) {
                            if (roleid == 1) {
                                role1count++;
                            } else if (roleid == 2) {
                                role2count++;
                            }
                        }
                    }
                    logger.info("role1count=" + role1count + ",role2count=" + role2count);
                    if (role1count >= 2) {
                        holcStatus = true;
                    } else if (role1count >= 1 && role2count >= 1) {
                        holcStatus = true;
                    }
                    if (holcStatus) {
                        reportsDao = new UBILoanReportsDao();
                        LoanOriginationForm applicationDetails = reportsDao.getApplicationDetails(Long.valueOf(applicationId));
                        String applicationid = String.valueOf(applicationDetails.getApplicationId());
                        String solid_code = applicationDetails.getSolID_CODE();
                        FXAppraisalForm appraisalForm = reportsDao.getAppraisalApplicationDetailsById(applicationid);
                        String appliphotopath = appraisalForm.getApplicantPhoto();
                        String[] appliphotopatharray = appliphotopath.split("-");
                        String appliphotopath1filename = appliphotopatharray[2];
                        String applicantphotopath = rootdirectory + File.separator + solid_code + File.separator + applicationid + File.separator + appliphotopath1filename;
                        String appraisalFilepath = rootdirectory + File.separator + solid_code + File.separator + applicationid + File.separator + "FxAppraisalPlus_" + applicationid + ".pdf";
                        String kycpdfFile = rootdirectory + File.separator + solid_code + File.separator + applicationid + File.separator + "KYC_" + applicationid + ".pdf";
                        File apparaisalpdf = new File(appraisalFilepath);
                        File kycdocfile = new File(kycpdfFile);
                        procCode = applicationDetails.getProductCode();

                        applicationDetails.setTransType("SUBMIT");
                        hDao = new HibernateDAO();
                        //FXAppraisalForm fXAppraisalForm=(FXAppraisalForm)hDao.loadObject(FXAppraisalForm.class, applicationId);
                        applicationDetails.setUH_Recommended_LoanAmount(holcRecommendedLoanAmount);
                        applicationDetails.setUH_Recommended_InstalmentAmount(holcRecommendedInstalmentAmount);
                        applicationDetails.setUH_Recommended_NoOfMonths(holcRecommendedNoOfMonths);
                        applicationDetails.setuHRemarks(remarks);
                        //                 applicationDetails.setuHVerificationStatus(UBILoanConstants.APPROVED);
                        //                 applicationDetails.setuHUpdatedDatetime(DateTimeUtil.getDateTime());
                        applicationDetails.setBankVerificationStatus(UBILoanConstants.PENDING);
//                    boolean flag = pushProcessor.pushApplicationDetails(applicationDetails);
                        boolean flag = multidatapushProcessor.pushApplicationsDataFiles(applicationDetails, apparaisalpdf, kycdocfile, applicantphotopath);
                        if (!flag) {
                            logger.info(iValidator.getReason());
                            finalResp = xmlGen.response("S5", multidatapushProcessor.getReason());
                            out.print(finalResp);
                            return mapping.findForward("");
                        }
                        logger.info("Application ID:" + applicationId + " To BM Portel");
                    }
                }
            }
            UBILoanUpdateDao updateDao = new UBILoanUpdateDao();
            if (!updateDao.updateVerificationStatus(holcStatus,procCode,Long.valueOf(applicationId), designation, verificationStatus, remarks)) {
                logger.info(updateDao.getReason());
                finalResp = xmlGen.response("S5", updateDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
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

    private String regCustomer(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response, LoanOriginationForm oForm) throws Exception {


        CustomerFPRegWithPINForm cusregForm = new CustomerFPRegWithPINForm();
        cusregForm.setBcoMobile(Base64Coder.encodeString(oForm.getLoginId()));
        cusregForm.setBcoPin(Base64Coder.encodeString(oForm.getPassword()));
        cusregForm.setCusMobileNo(Base64Coder.encodeString(oForm.getSubkId()));
        cusregForm.setCusPin(Base64Coder.encodeString(oForm.getAuth_PIN()));
        cusregForm.setCusName(Base64Coder.encodeString(oForm.getApplicantName()));
//        cusregForm.setFingerPrint((oForm.getFingerPrint()));
        cusregForm.setFingerPrint(Base64Coder.encodeString(Base64Coder.encodeString("")));
        cusregForm.setServiceType(Base64Coder.encodeString("110"));
        cusregForm.setRegFPFlag(Base64Coder.encodeString("NO"));
        cusregForm.setChannel(Base64Coder.encodeString("Web"));

//        CUSFPRegWithPinAction cusregAction = new CUSFPRegWithPinAction();
        UBICUSRegAction cusregAction = new UBICUSRegAction();
        cusregAction.execute(mapping, cusregForm, request, response);




        String regStatus = cusregForm.getReturncode();
        logger.info("Customer reg status:" + regStatus);
        String regReason = cusregForm.getReason();
        logger.info("Customer reg reason:" + regReason);


        if (regStatus != null && regStatus.equalsIgnoreCase("00")) {
            return "Success";
        } else {
            return regReason;
        }

    }

//    public FxAppraisal getAppraisalDetailsforPDF(FXAppraisalForm appraisalform){
//        FxAppraisal appraisal = new FxAppraisal();
//        appraisal.setApplicationId(appraisalform.getApplicationId());
//        appraisal.setApplicantName(appraisalform.getApplicantname());
//        
//        
//    }
}
