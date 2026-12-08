/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.google.gson.Gson;
import com.subk.dao.HibernateDAO;
import com.subk.dao.SB_NPA_Dao;
import com.subk.form.NPALoanCollection;
import com.subk.form.NPALoanCollectionResponse;
import com.subk.form.NonPerformanceAssetsForm;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.validator.NPA_CollectionHistory_Validator;
import com.subk.validator.NPA_LoanCollection_Validator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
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
public class SB_NPA_Action extends DispatchAction{
     /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(SB_NPA_Action.class);
    
    public ActionForward loanCollection(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## SB_NPA_Action loanCollection  #########  ");
        PrintWriter out = null;
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";
        String finalResp = "";
        String cusAccountNo = "0";
        SB_NPA_Dao hDao=null;
        NPALoanCollectionResponse collectionResponse=new NPALoanCollectionResponse();
        NonPerformanceAssetsForm assetsForm=new NonPerformanceAssetsForm();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
//                java.util.Scanner s = new java.util.Scanner(is);
//        s.useDelimiter("\\A");
//
//    String streamString = s.hasNext() ? s.next() : "";
//    logger.info("INPUT S="+streamString);
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);
                System.out.println("map:" + map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                assetsForm.initializeParameters(map);
                serviceType=assetsForm.getServiceType();
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                collectionResponse.setStatus("S5");
                collectionResponse.setReason("Unable to parse request");
                finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            try {
                logger.info("Sessions in static:" + StaticClass.UIDMAP);
                if (StaticClass.UIDMAP.put(assetsForm.getAccount_No(), assetsForm) != null) {
                    logger.info("Duplicate request");
                    Thread.sleep(30000);
                    StaticClass.UIDMAP.remove(assetsForm.getAccount_No());
                    collectionResponse.setStatus("S5");
                    collectionResponse.setReason("Transaction is in process");
                    finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                    out.print(out);
                    return mapping.findForward("");
                }
            } catch (Exception e) {
                logger.equals("Exception while checking static table:" + e.getMessage());
            }
            NPA_LoanCollection_Validator validator=null;
            if (serviceType == null) {
                collectionResponse.setStatus("S5");
                collectionResponse.setReason("Service Type Missing");
                finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            } else if (serviceType.equalsIgnoreCase(Constants.SB_NPA_LOANCOLLECTION)) {
                logger.info("SB NPA Loan Collection");
                assetsForm.setTransType("NPA Collection");
                 validator = new NPA_LoanCollection_Validator(assetsForm);
                if (!validator.isValid()) {
                    collectionResponse.setStatus("S5");
                    collectionResponse.setReason(validator.getReason());
                    finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            }else {
                logger.info("Invalid service type");
                collectionResponse.setStatus("S5");
                collectionResponse.setReason("Invalid Service Type");
                finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            hDao=new SB_NPA_Dao();
            
            NPALoanCollection loanCollection=new NPALoanCollection();
            loanCollection.setAccount_No(assetsForm.getAccount_No());
            loanCollection.setNpaType(assetsForm.getNpaType());
            loanCollection.setAmount(assetsForm.getAmount());
            loanCollection.setBcoId(String.valueOf(validator.getBcoId()));
            int incentiveAmount=(Integer.parseInt(assetsForm.getAmount())/100)*hDao.getIncentivePercentageByNPA_Type_Id(Integer.parseInt(assetsForm.getNpaType()));
            loanCollection.setIncentiveAmount(String.valueOf(incentiveAmount));
            loanCollection.setCollectionDate(assetsForm.getCollectionDate());
            loanCollection.setSubmittedDate(DateTimeUtil.getDateTime());
            if(!assetsForm.getTransactionId().equalsIgnoreCase("false"))
                loanCollection.setTransactionId(Long.parseLong(assetsForm.getTransactionId()));
            hDao.saveOrUpdateObject(loanCollection);
            
            collectionResponse.setStatus("00");
            collectionResponse.setReason("Success");
            collectionResponse.setTransactionId(assetsForm.getTransactionId());
            finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            collectionResponse.setStatus("S5");
            collectionResponse.setReason("Unable to process request");
            finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if (hDao != null) {
                hDao.closeDBConnections();
            }
//
//            if (hDao != null) {
//                hDao.closeDBConnections();
//            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }
            try {
                logger.debug("Sessions in static before close:" + StaticClass.UIDMAP);
                StaticClass.UIDMAP.remove(assetsForm.getAccount_No());
                logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
    
    public ActionForward collectionHistory(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## SB_NPA_Action collectionHistory  #########  ");
        PrintWriter out = null;
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";
        String finalResp = "";
        String cusAccountNo = "0";
        SB_NPA_Dao hDao=null;
        NPALoanCollectionResponse collectionResponse=new NPALoanCollectionResponse();
        NonPerformanceAssetsForm assetsForm=new NonPerformanceAssetsForm();
        try{
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
//                java.util.Scanner s = new java.util.Scanner(is);
//        s.useDelimiter("\\A");
//
//    String streamString = s.hasNext() ? s.next() : "";
//    logger.info("INPUT S="+streamString);
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.info("map:" + map);
                System.out.println("map:" + map);
                Iterator<String> it = map.keySet().iterator();
                String key = null;
                while (it.hasNext()) {
                    key = it.next();
                    try {
                        logger.debug(key + ":" + Base64Coder.decodeString(map.get(key)));
                    } catch (Exception e) {
                    }
                }
                assetsForm.initializeParameters(map);
                serviceType=assetsForm.getServiceType();
            } catch (Exception e) {
                e.printStackTrace();
                //logger.error("Error:" + MyException.getExceptionLog(e));
                collectionResponse.setStatus("S5");
                collectionResponse.setReason("Unable to parse request");
                finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
//            try {
//                logger.info("Sessions in static:" + StaticClass.UIDMAP);
//                if (StaticClass.UIDMAP.put(cusAccountNo, assetsForm) != null) {
//                    logger.info("Duplicate request");
//                    Thread.sleep(30000);
//                    StaticClass.UIDMAP.remove(cusAccountNo);
//                    collectionResponse.setStatus("S5");
//                    collectionResponse.setReason("Transaction is in process");
//                    finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
//                    out.print(out);
//                    return mapping.findForward("");
//                }
//            } catch (Exception e) {
//                logger.equals("Exception while checking static table:" + e.getMessage());
//            }
            NPA_CollectionHistory_Validator validator=null;
            if (serviceType == null) {
                collectionResponse.setStatus("S5");
                collectionResponse.setReason("Service Type Missing");
                finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            } else if (serviceType.equalsIgnoreCase(Constants.SB_NPA_COLLECTIONHISTORY)) {
                logger.info("SB NPA Collection History");
                assetsForm.setTransType("NPA Collection History");
                validator = new NPA_CollectionHistory_Validator(assetsForm);
                if (!validator.isValid()) {
                    collectionResponse.setStatus("S5");
                    collectionResponse.setReason(validator.getReason());
                    finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            }else {
                logger.info("Invalid service type");
                collectionResponse.setStatus("S5");
                collectionResponse.setReason("Invalid Service Type");
                finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
                out.print(finalResp);
                return mapping.findForward("");
            }
            hDao=new SB_NPA_Dao();
            
            List<NPALoanCollection> collections=hDao.getNPALoanCollections(String.valueOf(validator.getBcoId()),assetsForm.getFromDate(), assetsForm.getToDate());
            
            collectionResponse.setStatus("00");
            collectionResponse.setReason("Success");
            collectionResponse.setCollections(collections);
            finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            collectionResponse.setStatus("S5");
            collectionResponse.setReason("Unable to process request");
            finalResp = new JAXBUtil().convertObjectToXml(collectionResponse, NPALoanCollectionResponse.class);
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
//            if (histDao != null) {
//                histDao.closeDBConnections();
//            }
//
            if (hDao != null) {
                hDao.closeDBConnections();
            }
//            if (savingDao != null) {
//                savingDao.closeDBConnections();
//            }

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
