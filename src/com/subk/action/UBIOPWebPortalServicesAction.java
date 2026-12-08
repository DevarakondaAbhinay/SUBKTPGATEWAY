/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.OperationsDao;
import com.subk.dao.UBICreditBureauDao;
import com.subk.form.CreditBureauData;
import com.subk.form.LoanOrigination;
import com.subk.form.ClusterManagerHistory;
import com.subk.form.UBIOPCIBILResponse;
import com.subk.form.UBIOPPendingForReviewResponse;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanConstants;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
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
 * @author suresh
 */
public class UBIOPWebPortalServicesAction extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBIOPWebPortalServicesAction.class);
    
//    public ActionForward getPendingForReviewCount(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBIOPWebPortalServicesAction getPendingForReviewCount  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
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
//            }else {
//                logger.info("Invalid staff Designation");
//                finalResp = xmlGen.response("S5", "Invalid staff Designation");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//            OperationsDao operationsDao=new OperationsDao();
//            int ApplicationsCount=operationsDao.getPendingForReviewCount();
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
//    public ActionForward getPendingForReview(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBIOPWebPortalServicesAction getPendingForReview  #########  ");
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
//            }else {
//                logger.info("Invalid staff Designation");
//                finalResp = xmlGen.response("S5", "Invalid staff Designation");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//            OperationsDao operationsDao=new OperationsDao();
//            List<LoanOrigination> list=operationsDao.getPendingForReview(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
//            logger.info("list.size()="+list.size());
//            
//            UBIOPPendingForReviewResponse reviewResponse=new UBIOPPendingForReviewResponse();
//            reviewResponse.setStatus("00");
//            reviewResponse.setReason("Success");
//            reviewResponse.setOperationskApplications(operationsDao.getApplications(list));
//            finalResp = new JAXBUtil().convertObjectToXml(reviewResponse, UBIOPPendingForReviewResponse.class);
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
    public ActionForward getPendingForCIBILVerificationCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIOPWebPortalServicesAction getPendingForCIBILVerificationCount  #########  ");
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
            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.response("S5", staffVal.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                }
            }else {
                logger.info("Invalid staff Designation");
                finalResp = xmlGen.response("S5", "Invalid staff Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBICreditBureauDao bureauDao=new UBICreditBureauDao();
            int ApplicationsCount=bureauDao.getPendingForCIBILVerificationCount();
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
    public ActionForward getPendingForCIBILVerification(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIOPWebPortalServicesAction getPendingForCIBILVerification  #########  ");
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
            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.response("S5", staffVal.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                }
            }else {
                logger.info("Invalid staff Designation");
                finalResp = xmlGen.response("S5", "Invalid staff Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }
            UBICreditBureauDao bureauDao=new UBICreditBureauDao();
            List<CreditBureauData> list=bureauDao.getPendingForCIBILVerification(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            
            UBIOPCIBILResponse cibilResponse=new UBIOPCIBILResponse();
            cibilResponse.setStatus("00");
            cibilResponse.setReason("Success");
            cibilResponse.setBureauApplications(bureauDao.getApplications(list));
            finalResp = new JAXBUtil().convertObjectToXml(cibilResponse, UBIOPCIBILResponse.class);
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
    public ActionForward getReviewedApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIOPWebPortalServicesAction getReviewedApplicationsCount  #########  ");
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
            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.response("S5", staffVal.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                }
            }else {
                logger.info("Invalid staff Designation");
                finalResp = xmlGen.response("S5", "Invalid staff Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }
            OperationsDao operationsDao=new OperationsDao();
            int ApplicationsCount=operationsDao.getReviewedApplicationsCount();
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
    public ActionForward getReviewedApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIOPWebPortalServicesAction getReviewedApplications  #########  ");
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
            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.response("S5", staffVal.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                }
            }else {
                logger.info("Invalid staff Designation");
                finalResp = xmlGen.response("S5", "Invalid staff Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }
            OperationsDao operationsDao=new OperationsDao();
            List<LoanOrigination> list=operationsDao.getReviewedApplications(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            
            UBIOPPendingForReviewResponse reviewResponse=new UBIOPPendingForReviewResponse();
            reviewResponse.setStatus("00");
            reviewResponse.setReason("Success");
            reviewResponse.setOperationskApplications(operationsDao.getApplications(list));
            finalResp = new JAXBUtil().convertObjectToXml(reviewResponse, UBIOPPendingForReviewResponse.class);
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
//    public ActionForward submitOperationsApplication(ActionMapping mapping, ActionForm form,
//            HttpServletRequest request, HttpServletResponse response)
//            throws Exception {
//        logger.info(" ########## UBIOPWebPortalServicesAction submitOperationsApplication  #########  ");
//        PrintWriter out = null;
//        String loginId = null;
//        String password = null;
//        String designation = null;
//        Long applicationId=0l;
//        String opRemarks=null;
//        String cusMobileNo=null;
//        String verificationStatus = null;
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
//                applicationId=Long.parseLong(Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID)));
//                opRemarks=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.OPREMARKS));
//                cusMobileNo=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CUS_MOBILENO));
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
//            }else {
//                logger.info("Invalid staff Designation");
//                finalResp = xmlGen.response("S5", "Invalid staff Designation");
//                out.print(finalResp);
//                return mapping.findForward("");
//            }
//            OperationsHistory history=new OperationsHistory();
//                history.setUserId(loginId);
//                history.setApplicationId(applicationId);
//                history.setDateTime(DateTimeUtil.getDateTime());
//                history.setPhoneNo(cusMobileNo);
//                history.setRemarks(opRemarks);
//            OperationsDao operationsDao=new OperationsDao();
//            operationsDao.saveAndFlush(history);
//            if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)){
//               operationsDao.updateOPVerificationStatus(UBILoanConstants.APPROVED, applicationId);
//               operationsDao.updateCusMobileNo(cusMobileNo, applicationId);
//            }
//            else if(UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus)){
//               operationsDao.updateOPVerificationStatus(UBILoanConstants.REJECTED, applicationId);
//            }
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
    public ActionForward submitCreditBureauApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIOPWebPortalServicesAction submitCreditBureauApplication  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        Long cbId=0l;
        String opRemarks=null;
        String finalResp = "";
        HibernateDAO hDao = null;
        UBICreditBureauDao cbDao=null;
        CreditBureauData cbData=null;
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
                cbId=Long.parseLong(Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CIBILID)));
                opRemarks=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.OPREMARKS));
                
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
            if(UBILoanConstants.OP.equalsIgnoreCase(designation)){
                FieldStaffValidator staffVal = new FieldStaffValidator();
                if (!staffVal.validateFieldStaffProfile(loginId, password)) {
                        logger.info(staffVal.getReason());
                        finalResp = xmlGen.response("S5", staffVal.getReason());
                        out.print(finalResp);
                        return mapping.findForward("");
                }
            }else {
                logger.info("Invalid staff Designation");
                finalResp = xmlGen.response("S5", "Invalid staff Designation");
                out.print(finalResp);
                return mapping.findForward("");
            }
            cbDao=new UBICreditBureauDao();
            cbData=(CreditBureauData)cbDao.loadObject(CreditBureauData.class, cbId);
            if (cbData==null) {
                logger.info("No CB data for CBID="+cbId);
                finalResp = xmlGen.response("S5", "No CB data for CBID="+cbId);
                out.print(finalResp);
                return mapping.findForward("");

            }
            cbData.setOpVerificationStatus(UBILoanConstants.APPROVED);
            cbData.setOpUpdatedDatetime(DateTimeUtil.getDateTime());
            cbData.setOpRemarks(opRemarks);
            cbData.setHolcVerificationStatus(UBILoanConstants.PENDING);
            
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
