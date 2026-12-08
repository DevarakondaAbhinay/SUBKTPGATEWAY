/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.SBOnlineAccOpeningDao;
import com.subk.form.SBAccount;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.Constants;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.SBOnlineaccountopeningcustvalidation;
import com.subk.util.SBOnlineAcntOpeningSendServerRequest;
import com.subk.validator.SBOnlineAccountOpening_validation;
import com.subk.xml.SBAccountOpeningXMLGenerate;
import com.subk.xml.XMLParser;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.UnmarshalException;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Suresh
 */
public class SBAccountOpeningAPIAction extends DispatchAction {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";

    private Logger logger = Logger.getLogger(SBAccountOpeningAPIAction.class);

    public ActionForward saveACDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## SBAccountOpeningAPIAction saveACDetails  #########  ");
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";
        String terminalId = "";
        String branchId = "";
        PrintWriter out = null;
        String finalResp = "";
        String bcterminal = "";
        String bankcode = "";
        String customerIc = "F";
        String bco_bank = "";
        String uniquceserialno = "";
        int bco_id = 0;
        InputStream reponsestream = null;
        InputStream is = null;
        ResourceBundle rb = ResourceBundleObject.getInstance();
        String usrl = rb.getString("SB_Online_AccountOpening_Cbsdatapush"); 
        SBOnlineAcntOpeningSendServerRequest sendreq = new SBOnlineAcntOpeningSendServerRequest();
        SBAccountOpeningXMLGenerate xmlgenerate = new SBAccountOpeningXMLGenerate("SB_OnlineAcc_Dedup");
        SBAccount accountResponse = new SBAccount();
        SBAccount accountRequest = new SBAccount();
        out = response.getWriter();
        SBOnlineAccOpeningDao dAO = new SBOnlineAccOpeningDao();
        try {
            is = request.getInputStream();
            accountRequest = (SBAccount) new JAXBUtil().convertInputStreamToObject(is, SBAccount.class);
            System.out.println("##############accountRequest##############  " + accountRequest);
            accountRequest.decodeModel();
            bcoMobile = accountRequest.getBcoMobile();
            bcoPin = accountRequest.getBcoPin();
            channel = accountRequest.getChannel();
            authType = accountRequest.getAuthType();
        } catch (UnmarshalException um) {
            logger.info("Exception:" + um);
            um.printStackTrace();
            accountResponse.setStatus("S5");
            accountResponse.setReason("Request Xml not in Proper");
            out.print(new JAXBUtil().convertObjectToXml(accountResponse, SBAccount.class));
            logger.info("Response=" + new JAXBUtil().convertObjectToXml(accountResponse, SBAccount.class));
            return mapping.findForward("");
        } catch (IllegalArgumentException ia) {
            logger.info("Exception:" + ia);
            accountResponse.setStatus("S5");
            accountResponse.setReason("Some of the Data not in Base64");
            out.print(new JAXBUtil().convertObjectToXml(accountResponse, SBAccount.class));
            logger.info("Response=" + new JAXBUtil().convertObjectToXml(accountResponse, SBAccount.class));
            return mapping.findForward("");
        }
        serviceType = accountRequest.getServiceType();
        if (serviceType == null) {
            finalResp = xmlgenerate.response("S5", "Service Type is Missing");
            out.print(finalResp);
            return mapping.findForward("");
        } else if (serviceType.equalsIgnoreCase(Constants.SB_Online_AccountOpening_DataPush)) {            
            SBOnlineAccountOpening_validation validation = new SBOnlineAccountOpening_validation(accountRequest);
            if (!validation.isIsValid()) {
                String reason = validation.getReason();
                finalResp = xmlgenerate.response("S5", reason);
                out.print(finalResp);
                return mapping.findForward("");
        } else {
                terminalId = validation.getTerminalId();
                branchId = validation.getBranchId();
                bco_id = validation.getBcoId();
                bco_bank = validation.getServiceprovider();
                accountRequest.setTerminalID(terminalId);
                accountRequest.setBranchCode(branchId);
                System.out.println("terminalId API Action Class:::::::  " + terminalId);
                System.out.println("branchId API Action Class:::::::  " + branchId);
            }
        } else {
            logger.info("Invalid service type");
            finalResp = xmlgenerate.response("S5", "Invalid Service Type");
            out.print(finalResp);
            return mapping.findForward("");
        }
        String aadharno = accountRequest.getAadhaarNumber();
        String mobileno = accountRequest.getCustMobile();
        try {
            bcterminal = accountRequest.getTerminalID();
            bankcode = bcterminal.substring(2, 6);
            logger.info("accountRequest.getUserreferenceNumber() " + accountRequest.getUserreferenceNumber());
            uniquceserialno = String.valueOf(accountRequest.getUserreferenceNumber());
            System.out.println("uniquceserialno  " + uniquceserialno);
            customerIc += bcterminal + uniquceserialno.substring(uniquceserialno.length() - 5);
            accountRequest.setCustomerIc(customerIc);
            accountRequest.setBranchCode(bankcode);
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            LocalDateTime now = LocalDateTime.now();
            String datetime = dtf.format(now);
            accountRequest.setDate(datetime);
            System.out.println("BC Bank Code:   " + bankcode);
            System.out.println("Customer IC:   " + customerIc);
            dAO.UpdateSBAccountopeningObject(accountRequest);
            String usrRefNumber = dAO.getAccOpeningRefNumber(accountRequest.getUserreferenceNumber());
//            accountRequest.setUserreferenceNumber(usrRefNumber);
            logger.info("UseRefNumberforAccOpening:"+usrRefNumber);
//            AccountOpening_TransactionProcessor trasprcee = new SB_OnlineAccOpening_Transactionprocessor(accountRequest);
            String reqString = xmlgenerate.generateAccountOpeningDatareq(accountRequest,usrRefNumber);
            reponsestream = sendreq.callhttps(usrl, reqString);
            XMLParser parser = new XMLParser(reponsestream);
            HashMap respmap = parser.getMap();
             log.info("Respnse from Mapping Server......." + respmap);
            String status = (String) respmap.get("STATUS");
            if(status.equalsIgnoreCase("00")){
            String accuntstatus = (String) respmap.get("Accountopenstatus");
            String externalrefno = (String) respmap.get("Externalreferencenumber");
            String custID = (String) respmap.get("CustomerId");
            String acctno = (String) respmap.get("Accountnumber");
            accountRequest.setAccountnumber(acctno);
            accountRequest.setExternalreferencenumber(externalrefno);
            accountRequest.setAccountopenstatus(accuntstatus);
            accountRequest.setCustomerID(Long.valueOf(custID));
            }else{
                String responsereason = (String) respmap.get("REASON");
                accountRequest.setAccountopenstatus(responsereason);
            }
            accountRequest.setDedupCheck("Success");
            dAO.UpdateSBAccountopeningObject(accountRequest);
            String reason = (String) respmap.get("REASON");
            respmap.put("AgentID", bcoMobile);
            respmap.put("TerminalId", terminalId);
            respmap.put("BcoId", bco_id);
            respmap.put("serviceType", serviceType);
            respmap.put("SeviceProvider",bco_bank);
            finalResp = xmlgenerate.sendhashmapresponse(respmap);
            log.info("final response.........  " + finalResp);
            accountResponse.setStatus("00");
            accountResponse.setReason(SUCCESS);
        } catch (Exception e) {
            finalResp = xmlgenerate.response("S5", "Unable to process");
            e.printStackTrace();
            System.out.println("Exception Ocured###################" + e.getMessage());

        }
        //accountResponse=accountRequest;
        out.print(finalResp);
        return mapping.findForward("");
        //accountResponse.encodeModel();
//        out.print(new JAXBUtil().convertObjectToXml(accountResponse, SBAccount.class));
//        logger.info("Response=" + new JAXBUtil().convertObjectToXml(accountResponse, SBAccount.class));
    }

    public ActionForward SBOnlineAccNewDeDupCheck(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## SBAccountOpeningAPIAction SBNewDeDupCheck  #########  ");
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";
        String terminalId = "";
        String branchId = "";
        String aadharnumber = "";
        String status = "";
        String reason = "";
        InputStream reponsestream = null;
        ResourceBundle rb = ResourceBundleObject.getInstance();
        String usrl = rb.getString("SB_Online_AccountOpening_newDedup");
//                "https://localhost:6443/sbnewdedupReq/";
//                rb.getString("SB_Online_AccountOpening_newDedup");
        SBOnlineAccOpeningDao dAO = new SBOnlineAccOpeningDao();
        SBOnlineAcntOpeningSendServerRequest sendreq = new SBOnlineAcntOpeningSendServerRequest();
        PrintWriter out = null;
        String finalResp = "";
        SBAccount accountResponse = new SBAccount();
        SBAccountOpeningXMLGenerate xmlgenerate = new SBAccountOpeningXMLGenerate("SB_OnlineAcc_Dedup");
        out = response.getWriter();
        try {
            InputStream is = request.getInputStream();
            SBAccount accountRequest = (SBAccount) new JAXBUtil().convertInputStreamToObject(is, SBAccount.class);
            accountRequest.decodeModel();
            Long userrefno = dAO.saveOrUpdateObject(accountRequest);
            bcoMobile = accountRequest.getBcoMobile();
            bcoPin = accountRequest.getBcoPin();
            channel = accountRequest.getChannel();
            authType = accountRequest.getAuthType();
            serviceType = accountRequest.getServiceType();
            aadharnumber = accountRequest.getAadhaarNumber();
            if (serviceType == null || aadharnumber == null) {
                finalResp = xmlgenerate.response("S5", "Service Type or Aadhar Number is Missing");
                out.print(finalResp);
                return mapping.findForward("");
            } else if (serviceType.equalsIgnoreCase(Constants.SB_Online_AccountOpening_NewDeup)) {
                SBOnlineAccountOpening_validation validation = new SBOnlineAccountOpening_validation(accountRequest);
                if (!validation.isIsValid()) {
                    reason = validation.getReason();
                    finalResp = xmlgenerate.response("S5", reason);
                    out.print(finalResp);
                    return mapping.findForward("");
                } else {
                    terminalId = validation.getTerminalId();
                    branchId = validation.getBranchId();
                    accountRequest.setTerminalID(terminalId);
                    accountRequest.setBranchCode(branchId);
                    System.out.println("terminalId API Action Class:::::::  " + terminalId);
                    System.out.println("branchId API Action Class:::::::  " + branchId);
                }
            } else {
                logger.info("Invalid service type");
                finalResp = xmlgenerate.response("S5", "Invalid Service Type");
                out.print(finalResp);
                return mapping.findForward("");
            }

            String aadharno = accountRequest.getAadhaarNumber();
            String mobileno = accountRequest.getCustMobile();
            SBOnlineaccountopeningcustvalidation cusutvalid = new SBOnlineaccountopeningcustvalidation(aadharno, mobileno);
            System.out.println("is valid          " + cusutvalid.isIsValid());
            if (cusutvalid.isIsValid()) {
                System.out.println("###############if condition satisfied################");
                try {
                    accountRequest.setDedupCheck("Processing");
                    accountRequest.setAccountopenstatus("Processing");
//                    Long userrefno = dAO.saveOrUpdateObject(accountRequest);
                    accountRequest.setUserreferenceNumber(userrefno);
                    String reqString = xmlgenerate.generateNewDedupReq(accountRequest);
                    System.out.println("Generated Xml String:::::::::::   " + reqString);
                    reponsestream = sendreq.callhttps(usrl, reqString);
                    XMLParser parser = new XMLParser(reponsestream);
                    HashMap respmap = parser.getMap();
                    log.info("Deduplication Response From Mapping Server::  "+respmap);
                    status = (String) respmap.get("STATUS");
                    reason = (String) respmap.get("REASON");
                    HashMap map = new HashMap();
                    if (status.equals("00")) {
                        log.info("Success Response.......... ");
                        log.info("Deduplication Response From Mapping Server   reason::  "+reason);
                        log.info("Deduplication Response From Mapping Server   Status::  "+status);
                        accountRequest.setDedupCheck(reason);
                        try{
                        accountRequest.setDedupStatus(status);
                        }catch(Exception e){
                            e.printStackTrace();
                             log.info("Exception Occured While setting variable::::::  "+e.getMessage());
                        }
                        map.put("STATUS", "00");
                        map.put("REASON", "Success");
                        map.put("UserreferenceNumber", String.valueOf(accountRequest.getUserreferenceNumber()));
                        finalResp = xmlgenerate.sendhashmapresponse(map);
                    } else {
                        accountRequest.setDedupCheck(reason);
                        accountRequest.setDedupStatus(status);
                        map.put("STATUS", status);
                        map.put("REASON", reason);
                        map.put("UserreferenceNumber", String.valueOf(accountRequest.getUserreferenceNumber()));
                        finalResp = xmlgenerate.sendhashmapresponse(map);
                    }
                    dAO.UpdateSBAccountopeningObject(accountRequest);
                } catch (Exception e) {
                    e.printStackTrace();
                    System.out.println("Exception Ocured###################" + e.getMessage());
                }
                out.print(finalResp);
                return mapping.findForward("");
            } else {
                finalResp = xmlgenerate.response(cusutvalid.getStatus(), cusutvalid.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
        } catch (Exception e) {
            logger.info("err" + e.getMessage());
            e.printStackTrace();
            finalResp = xmlgenerate.response("S5", "Unable to process");
            return mapping.findForward("");
        }
    }

    public ActionForward SBStatewiseCodes(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## SB District input data #########  ");
        PrintWriter out = null;
        String finalResp = "";
        String searchValue = null;
        String searchValue1 = null;
        String searchParameter = null;
        SBAccountOpeningXMLGenerate xmlgenerate = new SBAccountOpeningXMLGenerate("SBAccountOpening");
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

                searchParameter = Base64Coder.decodeString(map.get("SearchParameter"));
                searchValue = Base64Coder.decodeString(map.get("SearchValue"));
                if (map.get("SearchValue1") != null) {
                    searchValue1 = Base64Coder.decodeString(map.get("SearchValue1"));
                }
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlgenerate.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("Search Parameter:" + searchParameter);
            logger.info("Search data:" + searchValue);

            SBOnlineAccOpeningDao dAO = new SBOnlineAccOpeningDao();
            String locationData = null;
            if (searchParameter == null) {
                logger.info("Invalid input search parameter");
                finalResp = xmlgenerate.response("S5", "Invalid input search parameter");
                out.print(finalResp);
                return mapping.findForward("");
            } else if (searchParameter.equalsIgnoreCase("DISTRICT")) {
                locationData = dAO.getSBLocationDistrictsByStateCode(searchValue);
            } else if (searchParameter.equalsIgnoreCase("SUBDISTRICT")) {
                locationData = dAO.getSBLocationSubdistrictsByDistrictCode(searchValue);
            } else if (searchParameter.equalsIgnoreCase("VILLAGE")) {
                locationData = dAO.getSBLocationVillageCodeBySubdistrictCode(searchValue);
            } else {
                logger.info("Invalid input search parameter");
                finalResp = xmlgenerate.response("S5", "Invalid input search parameter");
                out.print(finalResp);
                return mapping.findForward("");
            }
            if (locationData == null) {
                logger.info(dAO.getReason());
                finalResp = xmlgenerate.response("S5", dAO.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            HashMap map = new HashMap();
            map.put("STATUS", "00");
            map.put("REASON", "Success");
            map.put("Details", locationData);

            finalResp = xmlgenerate.sendhashmapresponse(map);
            out.print(finalResp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlgenerate.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
