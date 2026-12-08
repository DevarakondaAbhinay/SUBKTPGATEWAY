
package com.subk.action;

import com.subk.dao.CSCProfileDao;
import com.subk.util.ParseInputStream;
import com.subk.xml.CsrTrackingParser;
import com.subk.xml.Tracker;
import com.uniphore.base64Coder.Base64Coder;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author subash
 */
public class CscTrackingAPIAction extends Action{
    private Logger log = Logger.getLogger(UBILoanOriginationAPIAction.class);
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {//latitudeLongitude
        log.info(" ########## CscTrackingAPIAction Start  #########  ");
        
        String cscMobile = null;
        String password = null;
        String result = null;
        PrintWriter out = null;
        Tracker tracker = null;
        CSCProfileDao loginDao = null;
        
        try {
            out = response.getWriter();
            tracker = CsrTrackingParser.parseInputStream(request.getInputStream());
            log.info("tracking Data: "+tracker.toString());
            try {
                cscMobile = tracker.getCscMobile();
                cscMobile = Base64Coder.decodeString(cscMobile);
                log.info("CSC Mobile:" + cscMobile);
                password = tracker.getPassword();
                System.out.println("Password:" + password);
                password = Base64Coder.decodeString(password);

            } catch (Exception e) {
                log.error("Exception while decoding input data:" + e.getMessage());
                result = formResponse("S5", "Invalid input Data");
                out.print(result);
                return mapping.findForward("");
            }

            if (cscMobile == null || password == null) {
                log.info("Paramer missing");
                result = formResponse("S5", "Paramer missing");
                out.print(result);
                return mapping.findForward("");
            }

            loginDao = new CSCProfileDao(cscMobile, password);
            if (!loginDao.isUserExist()) {
                log.info("User not found");
                result = formResponse("S5", "Invalid CSC");
                out.print(result);
                return mapping.findForward("");
            }

            if (!loginDao.isActive()) {
                log.info("User not found");
                result = formResponse("S5", "User not found");
                out.print(result);
                return mapping.findForward("");
            }
            
            long cscId = loginDao.getBcoId(cscMobile);
            log.info("CSC Id:"+ cscId);
            
            boolean saveFlag = false;//loginDao.saveTrackingData((int)cscId, tracker.getDataList());
            
            String cscName = loginDao.getBCOName(cscMobile);
            log.info("CSC Name:"+cscName);
            int timeInterval = 0;//loginDao.getBcoTimeInterval(cscMobile);
            log.info("Tracking Time Interval:"+timeInterval);
            
            
            if(saveFlag)
                result = formResponse("00", "SUCCESS", (int)cscId, cscName, timeInterval);
            else
                result = formResponse("01",loginDao.getReason() , (int)cscId, cscName, timeInterval);
            out.print(result);

            loginDao.closeDBConnections();

            return mapping.findForward("");


        } catch (Exception e) {
            log.error("Ex in execute():" + e.getMessage());
            result = formResponse("S5", "Unable to process request");
            out.print(result);
            return mapping.findForward("");

        } finally {
            loginDao.closeDBConnections();
            log.info("################ CscTrackingAPIAction END ################");
        }
    }
    
//    @Override
//    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {//latitudeLongitude
//        log.info(" ########## CscTrackingAPIAction Start  #########  ");
//        
//        String cscMobile = null;
//        String password = null;
//        String latitude = null;
//        String longitude = null;
//        String battery = null;
//        String result = null;
//        PrintWriter out = null;
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
//        String dateTime = sdf.format(new Date());
//        try {
//
//            out = response.getWriter();
//            try {
//                HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
//                cscMobile = map.get("CSCMOBILE");
//                cscMobile = Base64Coder.decodeString(cscMobile);
//                log.info("CSC Mobile:" + cscMobile);
//                password = map.get("PASSWORD");
//                System.out.println("Password:" + password);
//                password = Base64Coder.decodeString(password);
//                
//                latitude = map.get("LATITUDE");
//                latitude = Base64Coder.decodeString(latitude);
//                log.info("Latitude:" + latitude);
//                longitude = map.get("LONGITUDE");
//                longitude = Base64Coder.decodeString(longitude);
//                log.info("Longitude:" + longitude);
//                battery = map.get("BATTERY");
//                battery = Base64Coder.decodeString(battery);
//                log.info("Battery:" + battery);
//
//            } catch (Exception e) {
//                log.error("Exception while decoding input data:" + e.getMessage());
//                result = formResponse("S5", "Invalid input Data");
//                out.print(result);
//                return mapping.findForward("");
//            }
//
//            if (cscMobile == null || password == null) {
//                log.info("Paramer missing");
//                result = formResponse("S5", "Paramer missing");
//                out.print(result);
//                return mapping.findForward("");
//            }
//
//            CSCProfileDao loginDao = new CSCProfileDao(cscMobile, password);
//            if (!loginDao.isUserExist()) {
//                log.info("User not found");
//                result = formResponse("S5", "Invalid CSC");
//                out.print(result);
//                return mapping.findForward("");
//            }
//
//            if (!loginDao.isActive()) {
//                log.info("User not found");
//                result = formResponse("S5", "User not found");
//                out.print(result);
//                return mapping.findForward("");
//            }
//            
//            long cscId = loginDao.getBcoId(cscMobile);
//            log.info("CSC Id:"+ cscId);
//            
//            boolean saveFlag = loginDao.saveTrackingData((int)cscId, latitude, longitude, Integer.parseInt(battery), dateTime);
//            
//            String cscName = loginDao.getBCOName(cscMobile);
//            log.info("CSC Name:"+cscName);
//            int timeInterval = loginDao.getBcoTimeInterval(cscMobile);
//            log.info("Tracking Time Interval:"+timeInterval);
//            
//            
//            if(saveFlag)
//                result = formResponse("00", "SUCCESS", (int)cscId, cscName, timeInterval);
//            else
//                result = formResponse("01", "FAILURE", (int)cscId, cscName, timeInterval);
//            out.print(result);
//
//            loginDao.closeDBConnections();
//
//            return mapping.findForward("");
//
//
//        } catch (Exception e) {
//            log.error("Ex in execute():" + e.getMessage());
//            result = formResponse("S5", "Unable to process request");
//            out.print(result);
//            return mapping.findForward("");
//
//        } finally {
//            log.info("################ CscTrackingAPIAction END ################");
//        }
//    }
    
    public String formResponse(String status, String reason) {
        String resp = "";
        resp += "<SUBK>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</SUBK>";
        log.info("Final Response:" + resp);
        return resp;
    }

    public String formResponse(String status, String reason, int cscId, String cscName, float cFloat,int timeInterval) {
        String resp = "";
        resp += "<SUBK>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<CSCID>" + cscId + "</CSCID>";
        resp += "<CSCNAME>" + cscName + "</CSCNAME>";
        resp += "<CURRENTFLOAT>" + cFloat + "</CURRENTFLOAT>";
        resp += "<TIMEINTERVAL>" + timeInterval + "</TIMEINTERVAL>";
        resp += "</SUBK>";
        log.info("Final Response:" + resp);
        return resp;
    }
    public String formResponse(String status, String reason, int cscId, String cscName, int timeInterval) {
        String resp = "";
        resp += "<SUBK>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<CSCID>" + cscId + "</CSCID>";
        resp += "<CSCNAME>" + cscName + "</CSCNAME>";
        resp += "<TIMEINTERVAL>" + timeInterval + "</TIMEINTERVAL>";
        resp += "</SUBK>";
        log.info("Final Response:" + resp);
        return resp;
    }
    
}
