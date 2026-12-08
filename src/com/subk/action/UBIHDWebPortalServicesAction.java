/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.core.HelpDeskRemarksSingleton;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBIHelpDeskDao;
import com.subk.dao.UBILoanReportsDao;
import com.subk.form.HelpDeskCallData;
import com.subk.form.HelpDeskHistory;
import com.subk.form.HelpDeskRemarks;
import com.subk.form.LoanOrigination;
import com.subk.form.UBIHDPendingForCallingResponse;
import com.subk.form.UBIHelpdeskApplicationRequest;
import com.subk.form.UBIHelpdeskApplicationResponse;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
public class UBIHDWebPortalServicesAction extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBIHDWebPortalServicesAction.class);
    
    public ActionForward getPendingForCallingCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getPendingForCallingCount  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            int ApplicationsCount=helpDeskDao.getPendingCallsCount();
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
    public ActionForward getPendingForCalling(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getPendingForCalling  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            List<LoanOrigination> list=helpDeskDao.getPendingCalls(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            Set<Integer> fieldStaffSet=new HashSet<Integer>();
            if(list!=null)
            for(LoanOrigination l:list){
                if(l.getPickedByHelpDeskId()!=null)
                fieldStaffSet.add(Integer.parseInt(l.getPickedByHelpDeskId()));
            }
            HashMap fieldStaffList=helpDeskDao.getFieldStaffNamesByIds(fieldStaffSet);
            HashMap csrDetailsList=helpDeskDao.getCsrDetailsByApplicationIds(list);
            UBIHDPendingForCallingResponse callingResponse=new UBIHDPendingForCallingResponse();
            callingResponse.setStatus("00");
            callingResponse.setReason("Success");
            callingResponse.setHelpdeskApplications(helpDeskDao.getApplications(list,fieldStaffList,csrDetailsList));
            finalResp = new JAXBUtil().convertObjectToXml(callingResponse, UBIHDPendingForCallingResponse.class);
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
    public ActionForward getCallCompletedApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getCallCompletedApplicationsCount  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            int ApplicationsCount=helpDeskDao.getCallCompletedApplicationsCount();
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
    public ActionForward getCallCompletedApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getCallCompletedApplications  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            List<LoanOrigination> list=helpDeskDao.getCallCompletedApplications(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            Set<Integer> fieldStaffSet=new HashSet<Integer>();
            if(list!=null)
            for(LoanOrigination l:list){
                if(l.getPickedByHelpDeskId()!=null)
                fieldStaffSet.add(Integer.parseInt(l.getPickedByHelpDeskId()));
            }
            HashMap fieldStaffList=helpDeskDao.getFieldStaffNamesByIds(fieldStaffSet);
            HashMap csrDetailsList=helpDeskDao.getCsrDetailsByApplicationIds(list);
            
            UBIHDPendingForCallingResponse callingResponse=new UBIHDPendingForCallingResponse();
            callingResponse.setStatus("00");
            callingResponse.setReason("Success");
            callingResponse.setHelpdeskApplications(helpDeskDao.getApplications(list,fieldStaffList,csrDetailsList));
            finalResp = new JAXBUtil().convertObjectToXml(callingResponse, UBIHDPendingForCallingResponse.class);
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
    public ActionForward getRejectedApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getRejectedApplicationsCount  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            int ApplicationsCount=helpDeskDao.getRejectedApplicationsCount();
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
    public ActionForward getRejectedApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getRejectedApplications  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            List<LoanOrigination> list=helpDeskDao.getRejectedApplications(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            Set<Integer> fieldStaffSet=new HashSet<Integer>();
            if(list!=null)
            for(LoanOrigination l:list){
                if(l.getPickedByHelpDeskId()!=null)
                fieldStaffSet.add(Integer.parseInt(l.getPickedByHelpDeskId()));
            }
            HashMap fieldStaffList=helpDeskDao.getFieldStaffNamesByIds(fieldStaffSet);
            HashMap csrDetailsList=helpDeskDao.getCsrDetailsByApplicationIds(list);
            
            UBIHDPendingForCallingResponse callingResponse=new UBIHDPendingForCallingResponse();
            callingResponse.setStatus("00");
            callingResponse.setReason("Success");
            callingResponse.setHelpdeskApplications(helpDeskDao.getApplications(list,fieldStaffList,csrDetailsList));
            finalResp = new JAXBUtil().convertObjectToXml(callingResponse, UBIHDPendingForCallingResponse.class);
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
    public ActionForward setPickFlag(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction setPickFlag  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        Long applicationId=0l;
        String PickFlag=null;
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
                applicationId=Long.parseLong(Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID)));
                PickFlag=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.PICKFLAG));
                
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            if("Pick".equalsIgnoreCase(PickFlag))
               helpDeskDao.setPickFlag(loginId,applicationId);
            else
               helpDeskDao.setPickFlag(null,applicationId);
            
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
    public ActionForward getHelpdeskApplicationById(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getHelpdeskApplicationById  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        Long applicationId=0l;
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
                applicationId=Long.parseLong(Base64Coder.decodeString(map.get(UBILoanOriginationConstants.APPLICATIONID)));
          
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)||UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            LoanOrigination loanOrigination=helpDeskDao.getPendingApplicationById(applicationId);
            String shopeName = helpDeskDao.getApplicantShopeName(applicationId);
            UBILoanReportsDao reportsDao = new UBILoanReportsDao();
            String clusterManagerName = reportsDao.getClusterManagerName(String.valueOf(applicationId));
            System.out.println("ClusterManager Name::::::::::::::   "+clusterManagerName);
            System.out.println("Shope Name::::::::::::::   "+shopeName);
            helpDeskDao.getBusinessAddressAndCsrDetailsByApplicationId(loanOrigination);
            UBIHelpdeskApplicationResponse helpdeskApplicationResponse=new UBIHelpdeskApplicationResponse();
            if(clusterManagerName!=null&&!clusterManagerName.equals("")&&!clusterManagerName.equals("null")){
                helpdeskApplicationResponse.setClusterManager(clusterManagerName);
            }
            helpdeskApplicationResponse.setStatus("00");
            helpdeskApplicationResponse.setReason("Success");
            helpdeskApplicationResponse.setHelpdeskApplication(helpDeskDao.getApplication(loanOrigination,shopeName));
            helpdeskApplicationResponse.setRemarksList((List<HelpDeskRemarks>)HelpDeskRemarksSingleton.getHelpDeskRemarksList());
            List<HelpDeskHistory> oldHistories=helpDeskDao.getHelpDeskHistory(applicationId);
            List<HelpDeskHistory> newHistories=new ArrayList<>();
            if(oldHistories!=null)
            for(HelpDeskHistory history:oldHistories){
                history.setRemarks((String)HelpDeskRemarksSingleton.getRemarksMap().get((Integer)history.getRemarksId()));
                newHistories.add(history);
            }
            if("True".equalsIgnoreCase(loanOrigination.getMobileNoUpdationFlag()))
                helpdeskApplicationResponse.setCallStatus("No");
            else if("True".equalsIgnoreCase(loanOrigination.getCallDataReviewFlag())){
                helpdeskApplicationResponse.setCallStatus("Yes");
                helpdeskApplicationResponse.setCallData(helpDeskDao.getHelpDeskCallDataById(applicationId));
            }
            helpdeskApplicationResponse.setHelpDeskHistories(newHistories);
            helpdeskApplicationResponse.setOperationsHistories(helpDeskDao.getOperationsHistory(applicationId));
           
            finalResp = new JAXBUtil().convertObjectToXml(helpdeskApplicationResponse, UBIHelpdeskApplicationResponse.class);
            logger.info("Response:"+finalResp);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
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
    public ActionForward submitHelpdeskApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction submitHelpdeskApplication  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        Long applicationId=0l;
        String hdRemarksId=null;
        String cusMobileNo=null;
        String callStatus=null;
        String finalResp = "";
        HibernateDAO hDao = null;
        XMLGenerate xmlGen = new XMLGenerate("LoanOrigination");
        UBIHelpdeskApplicationRequest applicationRequest=new UBIHelpdeskApplicationRequest();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                applicationRequest=(UBIHelpdeskApplicationRequest)new JAXBUtil().convertInputStreamToObject(is, UBIHelpdeskApplicationRequest.class);
//                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
//                logger.debug("map:" + map);
                loginId=Base64Coder.decodeString(applicationRequest.getLoginId());
                password=Base64Coder.decodeString(applicationRequest.getPassword());
                designation = Base64Coder.decodeString(applicationRequest.getDesignation());
                applicationId=Long.parseLong(Base64Coder.decodeString(applicationRequest.getApplicationId()));
                callStatus=Base64Coder.decodeString(applicationRequest.getCallStatus());
                if("No".equalsIgnoreCase(callStatus))
                    hdRemarksId=Base64Coder.decodeString(applicationRequest.getHdRemarksId());
                cusMobileNo=Base64Coder.decodeString(applicationRequest.getCusMobileNo());
                logger.info("applicationId:" + applicationId);
                
//                Iterator<String> it = map.keySet().iterator();
//                String key = null;
//                while (it.hasNext()) {
//                    key = it.next();
//                    try {
//                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
//                    } catch (Exception e) {
//                    }
//                }
                
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(out);
                return mapping.findForward("");
            }
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            String status="Success";
            if("No".equalsIgnoreCase(callStatus)){
                HelpDeskHistory history=new HelpDeskHistory();
                    history.setUserId(loginId);
                    history.setApplicationId(applicationId);
                    history.setDateTime(DateTimeUtil.getDateTime());
                    history.setPhoneNo(cusMobileNo);
                    history.setRemarksId(Integer.parseInt(hdRemarksId));
 
                helpDeskDao.saveAndFlush(history);
                if(UBILoanConstants.HD.equalsIgnoreCase((String)HelpDeskRemarksSingleton.getForwardedMap().get(Integer.parseInt(hdRemarksId)))){
                   logger.info("HelpDesh Approved");
                   status="HelpDesh Approved Successfully";
                   helpDeskDao.setPickFlag(null, applicationId);
                }
                else{
                   logger.info("Application Moved to Cluster Manager");
                   status="Application Moved to Cluster Manager";
                   helpDeskDao.updateCmVerificationStatusAndMobileNoFlag(UBILoanConstants.PENDING, applicationId);
                }
            }else{
                if(applicationRequest.getCallData()!=null){
                    HelpDeskCallData callData=applicationRequest.getCallData();
                    callData.setApplicationId(applicationId);
                    helpDeskDao.saveOrUpdateObject(callData);
                    int basicDetailsFailCount=0;
                    if(callData.getApplicantNameRadio().equalsIgnoreCase("NO"))
                        basicDetailsFailCount++;
                    else if(callData.getApplicantVillNameRadio().equalsIgnoreCase("NO"))
                        basicDetailsFailCount++;
                    else if(callData.getApplicantShopNameRadio().equalsIgnoreCase("NO"))
                        basicDetailsFailCount++;
                    else if(callData.getApplicantActivityRadio().equalsIgnoreCase("NO"))
                        basicDetailsFailCount++;
                    
                    if(basicDetailsFailCount>0||callData.getHaveMoneyGivenToAnyone().equalsIgnoreCase("YES")){
                        logger.info("Application Moved to Cluster Manager");
                        status="Application Moved to Cluster Manager";
                        helpDeskDao.updateCmVerificationStatusAndCallDataFlag(UBILoanConstants.PENDING, applicationId);
                    }
                    else{
                        logger.info("HelpDesh Approved");
                        status="HelpDesh Approved Successfully";
                        helpDeskDao.updateHdVerificationStatusAndCallDataFlag(UBILoanConstants.APPROVED, applicationId);
                    }
                }
                
            }
            
            HashMap map = new HashMap();
            map.put("Status", "00");
            map.put("Reason", status);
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
    public ActionForward getPendingForMobileNoUpdationAtCMCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getPendingForMobileNoUpdationAtCMCount  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            int ApplicationsCount=helpDeskDao.getPendingForMobileNoUpdationCount();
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
    public ActionForward getPendingForMobileNoUpdationAtCM(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getPendingForMobileNoUpdationAtCM  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            List<LoanOrigination> list=helpDeskDao.getPendingForMobileNoUpdation(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            Set<Integer> fieldStaffSet=new HashSet<Integer>();
            if(list!=null)
            for(LoanOrigination l:list){
                if(l.getPickedByHelpDeskId()!=null)
                fieldStaffSet.add(Integer.parseInt(l.getPickedByHelpDeskId()));
            }
            HashMap fieldStaffList=helpDeskDao.getFieldStaffNamesByIds(fieldStaffSet);
            HashMap csrDetailsList=helpDeskDao.getCsrDetailsByApplicationIds(list);
            
            UBIHelpdeskApplicationResponse reviewResponse=new UBIHelpdeskApplicationResponse();
            reviewResponse.setStatus("00");
            reviewResponse.setReason("Success");
            reviewResponse.setHelpdeskApplications(helpDeskDao.getApplications(list,fieldStaffList,csrDetailsList));
            finalResp = new JAXBUtil().convertObjectToXml(reviewResponse, UBIHelpdeskApplicationResponse.class);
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
    public ActionForward getPendingForCallDataReviewAtCMCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getPendingForCallDataReviewAtCMCount  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            int ApplicationsCount=helpDeskDao.getPendingForCallDataReviewCount();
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
    public ActionForward getPendingForCallDataReviewAtCM(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIHDWebPortalServicesAction getPendingForCallDataReviewAtCM  #########  ");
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
            if(UBILoanConstants.HD.equalsIgnoreCase(designation)){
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
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            List<LoanOrigination> list=helpDeskDao.getPendingForCallDataReview(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
            logger.info("list.size()="+list.size());
            Set<Integer> fieldStaffSet=new HashSet<Integer>();
            if(list!=null)
            for(LoanOrigination l:list){
                if(l.getPickedByHelpDeskId()!=null)
                fieldStaffSet.add(Integer.parseInt(l.getPickedByHelpDeskId()));
            }
            HashMap fieldStaffList=helpDeskDao.getFieldStaffNamesByIds(fieldStaffSet);
            HashMap csrDetailsList=helpDeskDao.getCsrDetailsByApplicationIds(list);
            
            UBIHelpdeskApplicationResponse reviewResponse=new UBIHelpdeskApplicationResponse();
            reviewResponse.setStatus("00");
            reviewResponse.setReason("Success");
            reviewResponse.setHelpdeskApplications(helpDeskDao.getApplications(list,fieldStaffList,csrDetailsList));
            finalResp = new JAXBUtil().convertObjectToXml(reviewResponse, UBIHelpdeskApplicationResponse.class);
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
