/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.FS_TransactionDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBIHOLoanApplicationDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.form.LoanAccountOpenstatus;
import com.subk.form.LoanOrigination;
import com.subk.form.LoanOriginationForm;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author abhilash.d
 */
public class UBIHOLoanOriginationWebAction extends DispatchAction {

    public static final String SUCCESS = "success";

    private Logger logger = Logger.getLogger(UBIHOLoanOriginationWebAction.class);

    public ActionForward getOPerationsPendingforReviewCount(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
        logger.info("##### Pending application for Operation #############");
        PrintWriter out = null;
        String finalResp = "";
        String loginId = null;
        String password = null;
        String designation = null;
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                System.out.println("Login id: " +loginId);
                System.out.println("Login id: " +password);
                System.out.println("Login id: " +designation);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBIHOLoanApplicationDao reportsDao = new UBIHOLoanApplicationDao();
            int applCount = reportsDao.getOperationsPendingApplicationsCount();
            logger.info("Operations pending applicatios count:" + applCount);
            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put("ApplicationsCount", applCount);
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
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }

    public ActionForward getOPerationsPendingforReviewApplications(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
        logger.info("##### Pending application for Operation #############");
        PrintWriter out = null;
        String finalResp = "";
        String loginId = null;
        String password = null;
        String designation = null;
        String paginationData[] = new String[2];
        HibernateDAO hDao = null;
        String currentRecord = "";
        String entriesPerPage = "";
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                System.out.println("map:" + map);
                loginId = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINID));
                password = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PASSWORD));
                designation = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.LOGINDESIGNATION));
                paginationData = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PAGINATIONDATA)).split(",");
                currentRecord = paginationData[0];
                entriesPerPage = paginationData[1];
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
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            logger.info("LoginId:" + loginId);
            logger.info("Designation:" + designation);
            FieldStaffValidator staffVal = new FieldStaffValidator();
            if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                logger.info(staffVal.getReason());
                finalResp = xmlGen.response("S5", staffVal.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBIHOLoanApplicationDao reportsDao = new UBIHOLoanApplicationDao();
            List<LoanOrigination> respdata = reportsDao.getOperationsPendingApplications(Integer.parseInt(currentRecord), Integer.parseInt(entriesPerPage));
            logger.info("list.size()=" + respdata.size());
            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", "Success");
            map.put("ApplicationsData", respdata);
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
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
