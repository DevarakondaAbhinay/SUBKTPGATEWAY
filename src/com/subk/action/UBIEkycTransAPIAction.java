/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.dao.CSCProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.UBITempLoanOriginationDAO;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.UBITempLoanOrigination;
import com.subk.jaxb.JAXBUtil;
import com.subk.ubiekyc.core.BankMap;
import com.subk.ubiekyc.core.ResponseCodes;
import com.subk.ubiekyc.model.EkycResponse;
import com.subk.ubiekyc.model.Ekyc_Request;
import com.subk.ubiekyc.services.EkycService;
import com.subk.ubiekyc.services.EkycServiceImpl;
import com.subk.ubiekyc.util.XMLParser;
import com.subk.util.ParseInputStream;
import com.subk.validator.FieldStaffValidator;
import com.subk.xml.XMLGenerate;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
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
public class UBIEkycTransAPIAction extends DispatchAction{
    
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(UBILoanOriginationAPIAction.class);
    
    public ActionForward Ekyc(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info("####################### UBI EKYC Transaction Start#######################");
        HashMap<String, String> ekycMap = null;
        HashMap<String,String> ekycReqmap = null;
        EkycService ekycService = new EkycServiceImpl();
        XMLParser xmlParser = new XMLParser();
        Ekyc_Request ekyc_req = new Ekyc_Request();
        EkycResponse ekycResponse = new EkycResponse();
        SimpleDateFormat sdf = new SimpleDateFormat("MMddHHmmss");
        SimpleDateFormat sdf2 = new SimpleDateFormat("YYYYMMddHHmmss");
        String transDateTime = null;
        String transDate = null;
        String transTime = null;
        String terminalid = null;
        String bcoMobileNo = null;
        String iCount = "";
        String iType = "";
        String pCount = "";
        String pType = "";
        String qScore = "60";
        String finalResp = "";
        PrintWriter out = response.getWriter();
        Gson g = new Gson();
        
        try {
            log.info("REQUEST:" + request);
            log.info("VendorCode: " + ekycService.getVendorCode());
            transDateTime = sdf.format(new Date());
            transDate = transDateTime.substring(0, 4);
            transTime = transDateTime.substring(4);
            log.info("transDateTime: " + transDateTime);
            log.info("transDate: " + transDate);
            log.info("transTime: " + transTime);

//            ekycMap = xmlParser.parseXmlData(request);
            InputStream is = request.getInputStream();
            ekycMap = new ParseInputStream().parseByDom(is);
//            UBITempLoanOrigination loan=(UBITempLoanOrigination)new JAXBUtil().convertInputStreamToObject(is, UBITempLoanOrigination.class);
            System.out.println("Ekyc From Mobile Map:::::::::::::::::: "+ekycMap);
            if (ekycMap != null) {
                bcoMobileNo = ekycMap.get("BCO_MobileNo");
                log.info("BCO_MobileNo: "+bcoMobileNo);
                String aadhar = ekycMap.get("AadharNumber");
                log.debug("AadhaarNumber: "+aadhar);
                log.info("AadhaarNumber: "+aadhar.substring(0, 4)+"xxxx"+aadhar.substring(8));
                log.info("fCount: "+ekycMap.get("fCount"));
                log.info("fType: "+ekycMap.get("fType"));
                String bankAssociated = ekycService.getBankAssociated(bcoMobileNo);
                log.info("Bank Associated: " + bankAssociated);
                if (bankAssociated == null || "null".equals(bankAssociated)) {
                    ekycResponse.setResponseCode(ResponseCodes.BANK_ASSOCIATED_ERROR.getErrorCode());
                    ekycResponse.setResponseMsg(ResponseCodes.BANK_ASSOCIATED_ERROR.getReason());
                    //finalResp=g.toJson(ekycResponse);
                    finalResp=new JAXBUtil().convertObjectToXml(ekycResponse, EkycResponse.class);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                String bankCode = (String) BankMap.bankColMap.get(bankAssociated);
                log.info("bankCode: " + bankCode);
                if (bankCode == null || "null".equals(bankCode)) {
                    ekycResponse.setResponseCode(ResponseCodes.BANK_ASSOCIATED_ERROR.getErrorCode());
                    ekycResponse.setResponseMsg(ResponseCodes.BANK_ASSOCIATED_ERROR.getReason());
                    //finalResp=g.toJson(ekycResponse);
                    finalResp=new JAXBUtil().convertObjectToXml(ekycResponse, EkycResponse.class);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                terminalid = ekycService.getTerminalId(bcoMobileNo);
                log.info("Terminal ID : " + terminalid);
                if (terminalid == null || "null".equals(terminalid)) {
                    ekycResponse.setResponseCode(ResponseCodes.TERMINALID_NOTMAPPED.getErrorCode());
                    ekycResponse.setResponseMsg(ResponseCodes.TERMINALID_NOTMAPPED.getReason());
                    //finalResp=g.toJson(ekycResponse);
                    finalResp=new JAXBUtil().convertObjectToXml(ekycResponse, EkycResponse.class);
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                int stan = ekycService.getStan(bankCode);
                log.info("STAN: " + stan);
                String rrn = ekycService.generateRRN(stan);
                log.info("Generated RRN: " + rrn);
                ekycMap.put("TerminalID", terminalid);
                ekycMap.put("STAN", String.valueOf(stan));
                ekycMap.put("RRN", rrn);
                ekycMap.put("transDate", transDate);
                ekycMap.put("transTime", transTime);
                ekyc_req = ekycService.getrequestMap(ekycMap);
                
            }
            log.info("JSON Map: " + g.toJson(ekyc_req));
            Long req_id = ekycService.saveOrupdateReq_Resp(ekyc_req);
            System.out.println("long value::::::::::::::  "+req_id);
//            String ekycResponseInString = ekycService.sendServerRequest(g.toJson(ekyc_req));
            String ekycResponseInString = "{\"Name\":\"Abhilash Devarakonda\",\"Gender\":\"M\",\"DOB\":\"04-08-1993\",\"PhoneNumber\":\"NA\",\"FatherName\":\" Sukhadev\",\"District\":\"Mahabubnagar\",\"SubDistrict\":\"Narayanpet\",\"Street\":\"Dhool pet\",\"House\":\"4-3-45/1\",\"Location\":\"Narayanpet\",\"LandMark\":\"NA\",\"PostalCode\":\"509210\",\"PostOffice\":\"Narayanpet\",\"State\":\"Telangana\",\"Country\":\"India\",\"Photo\":\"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\",\"code\":\"2337bc03231640d187626952d6844db2\",\"ResponseCode\":\"00\",\"ResponseMsg\":\"Approved\"}";
//             System.out.println("#########Response From Server: "+ekycResponse);
            ekycResponse = g.fromJson(ekycResponseInString, EkycResponse.class) ;
            ekycResponse.setTransDatetime(sdf2.format(new Date()));
            ekycResponse.setRequest_Id(req_id);
            Long res_id = ekycService.saveOrupdateReq_Resp(ekycResponse);
            System.out.println("Ekyc Date time:::   "+ekycResponse.getTransDatetime());
            log.info("Code: "+ekycResponse.getCode());
            log.info("ResponseCode: "+ekycResponse.getResponseCode());
            log.info("ResponseMsg: "+ekycResponse.getResponseMsg());
            

        } catch (Exception e) {
            log.error("ERROR: ", e);
            
        }
        log.info("####################### UBI EKYC Transaction End#######################");
        //finalResp=g.toJson(ekycResponse);
        finalResp=new JAXBUtil().convertObjectToXml(ekycResponse, EkycResponse.class);
        
        out.print(finalResp);
        return mapping.findForward("");
    }
}
