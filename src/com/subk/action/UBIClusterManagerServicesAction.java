/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.OperationsDao;
import com.subk.dao.UBICreditBureauDao;
import com.subk.dao.UBIHelpDeskDao;
import com.subk.form.CreditBureauData;
import com.subk.form.LoanOrigination;
import com.subk.form.ClusterManagerHistory;
import com.subk.form.UBIHelpdeskApplicationResponse;
import com.subk.form.UBIOPCIBILResponse;
import com.subk.form.UBIOPPendingForReviewResponse;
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
 * @author abhilashd
 */
public class UBIClusterManagerServicesAction extends DispatchAction{
     private Logger logger = Logger.getLogger(UBIClusterManagerServicesAction.class);
    public ActionForward getCMPendingForCIBILClearenceCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getCMPendingForCIBILClearenceCount  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            Set<String> csrFXSet=cbDao.getCSRAndFXSetByCmId(Integer.parseInt(loginId));
            logger.info("CSR FX Set="+csrFXSet);
            int ApplicationsCount=cbDao.getPendingForCIBILClearenceCount(csrFXSet);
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
    
   public ActionForward getCMPendingForCIBILClearence(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getCMPendingForCIBILClearence  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            Set<String> csrList=bureauDao.getCSRAndFXSetByCmId(Integer.parseInt(loginId));
            logger.info("CSR List="+csrList);
            List<CreditBureauData> list=bureauDao.getPendingForCIBILClearence(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage),csrList);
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
   public ActionForward submitCreditBureauApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction submitCreditBureauApplication  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        Long cbId=0l;
        String cmRemarks=null;
        String verificationStatus = null;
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
                cmRemarks=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CMREMARKS));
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)){
                cbData.setCmVerificationStatus(UBILoanConstants.APPROVED);
                cbData.setCbStatus(UBILoanConstants.APPROVED);
            }else if(UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus)){
                cbData.setCmVerificationStatus(UBILoanConstants.REJECTED);
                cbData.setCbStatus(UBILoanConstants.REJECTED);
            }
            cbData.setCmUpdatedDatetime(DateTimeUtil.getDateTime());
            cbData.setCmRemarks(cmRemarks);
            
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
    public ActionForward getCMCIBILApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getCMCIBILApplicationsCount  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            int ApplicationsCount=0;
            Set<String> csrFXSet=cbDao.getCSRAndFXSetByCmId(Integer.parseInt(loginId));
            logger.info("CSR FX Set="+csrFXSet);
            if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)||UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus))
                ApplicationsCount=cbDao.getCMCIBIApplicationsCount(verificationStatus,csrFXSet);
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
    public ActionForward getCMCIBILApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getCMCIBILApplications  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        String verificationStatus = null;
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
                verificationStatus = Base64Coder.decodeString(map.get(UBILoanOriginationConstants.VERIFICATIONSSTATUS));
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            List<CreditBureauData> list=new ArrayList<CreditBureauData>();
            Set<String> csrFXSet=bureauDao.getCSRAndFXSetByCmId(Integer.parseInt(loginId));
            logger.info("CSR FX Set="+csrFXSet);
            if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)||UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus))
                list=bureauDao.getCMCIBILApplications(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage),verificationStatus,csrFXSet);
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
    
    public ActionForward getPendingForMobileNoUpdationCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getPendingForMobileNoUpdationCount  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
    public ActionForward getPendingForMobileNoUpdation(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getPendingForMobileNoUpdation  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
    public ActionForward getPendingForCallDataReviewCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getPendingForCallDataReviewCount  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
    public ActionForward getPendingForCallDataReview(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getPendingForCallDataReview  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
    public ActionForward submitHelpdeskApplication(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction submitHelpdeskApplication  #########  ");
        PrintWriter out = null;
        String loginId = null;
        String password = null;
        String designation = null;
        Long applicationId=0l;
        String cmRemarks=null;
        String callStatus=null;
        String cusMobileNo=null;
        String verificationStatus = null;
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
                cmRemarks=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CMREMARKS));
                callStatus=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CALLSTATUS));
                if("NO".equalsIgnoreCase(callStatus))
                    cusMobileNo=Base64Coder.decodeString(map.get(UBILoanOriginationConstants.CUS_MOBILENO));
                else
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            ClusterManagerHistory history=new ClusterManagerHistory();
                history.setUserId(loginId);
                history.setApplicationId(applicationId);
                history.setDateTime(DateTimeUtil.getDateTime());
                history.setPhoneNo(cusMobileNo);
                history.setRemarks(cmRemarks);
            UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            helpDeskDao.saveAndFlush(history);
            if("NO".equalsIgnoreCase(callStatus)){
                helpDeskDao.updateCMVerificationStatusAndMobileNoFlag(UBILoanConstants.APPROVED, applicationId);
                helpDeskDao.updateCusMobileNo(cusMobileNo, applicationId);
            }else{
                if(UBILoanConstants.APPROVED.equalsIgnoreCase(verificationStatus)){
                    helpDeskDao.updateCMVerificationStatusAndHdVerificationStatus(UBILoanConstants.APPROVED, applicationId);

                 }
                 else if(UBILoanConstants.REJECTED.equalsIgnoreCase(verificationStatus)){
                    helpDeskDao.updateCMVerificationStatusAndHdVerificationStatus(UBILoanConstants.REJECTED, applicationId);
                 }
                
            }
            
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
    
    public ActionForward getRejectedApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getRejectedApplicationsCount  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
        logger.info(" ########## UBIClusterManagerServicesAction getRejectedApplications  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
    public ActionForward getCompletedApplicationsCount(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getCompletedApplicationsCount  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            int ApplicationsCount=helpDeskDao.getCompletedApplicationsCount();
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
    public ActionForward getCompletedApplications(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## UBIClusterManagerServicesAction getCompletedApplications  #########  ");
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
            if(UBILoanConstants.CM.equalsIgnoreCase(designation)){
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
            List<LoanOrigination> list=helpDeskDao.getCompletedApplications(Integer.parseInt(currentRecord),Integer.parseInt(entriesPerPage));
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
