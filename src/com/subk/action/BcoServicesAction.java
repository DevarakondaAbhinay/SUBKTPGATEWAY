/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.AadharAuthentication.AadharAuthValidator;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.BcoServicesDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.RUPAYDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AccessIPDetailsForm;
import com.subk.form.BcoServicesResponseForm;
import com.subk.form.BCOAlertMessage;
import com.subk.form.BCOAlertType;
import com.subk.util.BcoServices;
import com.subk.util.DateTimeUtil;
import com.subk.util.ParseInputStream;
import com.subk.util.ValidateLocationBCAgent;
import com.subk.validator.BcoFpValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.Vector;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna
 */
public class BcoServicesAction extends Action {

    Logger logger = new Log().getLogger(BcoServicesAction.class);
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String key = rb.getString("tripleDESKey");
    
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
        logger.info("############  CSC login ########");
        String bcoMobile = null;
        String aadharNo = null; // newly added
        String track2 = null;
        String uuid = null;
        String os = null;
        String bioData = null;
        
        String skey=null;
        String hmac=null;
        String expdate=null;
        String biometricType=null;
        String posmode=null;
        
        String dpId=null;
        String rdSid=null;
        String rdSver=null;
        String dc=null;
        String mi=null;
        String mc=null;
        String Latitude=null;
        String Longitude=null;
        String imei=null;
        String bcoBank=null;//new added
        long imeiNumber=0;
        String androidId=null;
        String deviceModel=null;
        String accessToken = null;
        Vector reqSerList = new Vector();


        String result = null;
        PrintWriter out = null;
        BcoServicesResponseForm responseForm = new BcoServicesResponseForm();
        TransactionDao tDao = null;
        BCOProfileDao bDao = null;
        RUPAYDao rupayDao = null;
        HibernateDAO hDao = null;
        ValidateLocationBCAgent validateLoc = new ValidateLocationBCAgent() ;
        long allowedRange = 0;
        try{
             ResourceBundle rb = ResourceBundleObject.getInstance(); 
             allowedRange = Long.parseLong(rb.getString("ALLOWED_RANGE"));
        }catch(Exception ex){
            ex.printStackTrace();
        }
        try {

            out = response.getWriter();
            try {
                if (request.getAttribute("REDIRECT") != null) {
                    bcoMobile = (String) request.getAttribute("BCOMOBILE");
                    logger.info("bcoMobile:" + bcoMobile);
                    uuid = (String) request.getAttribute("UUID");
                    logger.info("uuid:" + uuid);
                    os = (String) request.getAttribute("OS");
                    logger.info("Operating System OS:" + os);
                    bioData = (String) request.getAttribute("BIO_DATA");
                    logger.info("bioData:"+bioData);
                    skey=(String) request.getAttribute("SKEY");
                    hmac=(String) request.getAttribute("HMAC");
                    expdate=(String) request.getAttribute("EXPDATE");
                    biometricType=(String) request.getAttribute("BIOMETRIC_TYPE");
                    posmode=(String) request.getAttribute("POS_MODE");
                    
                    dpId=(String) request.getAttribute("DPID");
                    logger.info("DpId: "+dpId);
                    logger.info("biometricType: "+biometricType);
                    rdSid=(String) request.getAttribute("RDSID");
                    rdSver=(String) request.getAttribute("RDSVER");
                    dc=(String) request.getAttribute("DC");
                    mi=(String) request.getAttribute("MI");
                    mc=(String) request.getAttribute("MC");
                    Latitude=(String) request.getAttribute("Latitude");
                    Longitude=(String) request.getAttribute("Longitude");
                    imei=(String) request.getAttribute("IMEI");
                    track2 = (String) request.getAttribute("TRACK2");
                    logger.info("track2 from apk :"+(String) request.getAttribute("TRACK2"));
                    if(imei!=null)
                        imeiNumber=Long.parseLong(imei);
                    androidId=(String) request.getAttribute("AndroidId");
                    deviceModel=(String) request.getAttribute("DeviceModel");
                    accessToken = (String) request.getAttribute("accessToken");
                    reqSerList = (Vector) request.getAttribute("REQ_SERV");
                    logger.info("Request service:" + reqSerList);
                } else {

                    HashMap<String, String> map = new ParseInputStream().parseByDom(request.getInputStream());
                    bcoMobile = map.get("BCOMOBILE");
                    logger.info("bcoMobile:" + bcoMobile);

                   
                    if (uuid != null) {
                         uuid = map.get("UUID");
                    }
                    logger.info("uuid:" + uuid);
                    if(os != null){
                        os = map.get("OS");
                    }
                   
                    logger.info("Operating System OS:" + os);
                    bioData = map.get("BIO_DATA");
                    logger.info("bioData:"+bioData);
                    skey=map.get("SKEY");
                    hmac=map.get("HMAC");
                    if(expdate!=null && !expdate.equals(""))
                        expdate=map.get("EXPDATE");
                    if(biometricType!=null && !biometricType.equals(""))
                        biometricType=map.get("BIOMETRIC_TYPE");
                    if(posmode!=null && !posmode.equals(""))
                        posmode=map.get("POS_MODE");
                    
                    if(dpId!=null && !dpId.equals(""))
                        dpId=map.get("DPID");
                    
                    logger.info("biometricType: "+biometricType);
                    logger.info("DpId: "+dpId);
                    if(rdSid!=null && !rdSid.equals(""))
                        rdSid=map.get("RDSID");
                    if(rdSver!=null && !rdSver.equals(""))
                        rdSver=map.get("RDSVER");
                    if(dc!=null && !dc.equals(""))
                        dc=map.get("DC");
                    if(mi!=null && !mi.equals(""))
                        mi=map.get("MI");
                    if(mc!=null && !mc.equals(""))
                        mc=map.get("MC");
                    if(Latitude!=null && !Latitude.equals(""))
                        Latitude=map.get("Latitude");
                    if(Longitude!=null && !Longitude.equals(""))
                        Longitude=map.get("Longitude");
                    if(imei!=null && !imei.equals("")){
                        imei=map.get("IMEI");
                        if(imei!=null)
                            imeiNumber=Long.parseLong(imei);
                    }
                    logger.info("trackValue from APk :"+map.get("TRACK2"));
                    if(track2 != null || !track2.equals("")){
                        track2 = map.get("TRACK2");
                    }
                    if(androidId!=null && !androidId.equals(""))
                        androidId=map.get("AndroidId");
                    if(deviceModel!=null && !deviceModel.equals(""))
                        deviceModel=map.get("DeviceModel");
                    accessToken = (String) request.getAttribute("accessToken");
                    String services = map.get("SERVICES");
                    logger.info("services:" + services);
                    String[] s = services.split("#");
                    for (int i = 0; i < s.length; i++) {
                        String[] splitted = s[i].split("!");
                        for (int j = 1; j < splitted.length; j++) {
                            reqSerList.addElement(splitted[j]);
                        }
                    }
                    logger.info("Request service:" + reqSerList);
                }
                logger.info("Latitude: "+Latitude);
            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Exception while decoding input data:" + e.getMessage());
                responseForm.setStatus("S5");
                responseForm.setReason("Invalid input Data");
                result = formResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }

            BcoServices bcoServObj = new BcoServices();
            String bcoValidation = bcoServObj.checkBcoUUID(bcoMobile, uuid);

            boolean isBiometricLogin = false;
            if (bcoValidation.equalsIgnoreCase("SUCCESS")) {
                try {
                    tDao = new TransactionDao();
                    int bcoId = tDao.getBcoId(bcoMobile);
                    bDao = new BCOProfileDao();
                    aadharNo = bDao.getBcAadhaarNo(bcoId);
                    if (bDao.isBioAuthEnabled(bcoId)) {
                        isBiometricLogin = true;
                        if (bioData == null || bioData.equalsIgnoreCase("null")
                           ||skey == null || skey.equalsIgnoreCase("null")
                           ||hmac == null || hmac.equalsIgnoreCase("null")
                           ||expdate == null || expdate.equalsIgnoreCase("null")
                           ||biometricType == null || biometricType.equalsIgnoreCase("null")
                           ||posmode == null || posmode.equalsIgnoreCase("null")
                           ||dpId == null || dpId.equalsIgnoreCase("null")
                           ||rdSid == null || rdSid.equalsIgnoreCase("null")
                           ||rdSver == null || rdSver.equalsIgnoreCase("null")
                           ||dc == null || dc.equalsIgnoreCase("null")
                           ||mi == null || mi.equalsIgnoreCase("null")
                           ||mc == null || mc.equalsIgnoreCase("null")) {
                            logger.info("BC FP data missing");
                            responseForm.setStatus("S5");
                            responseForm.setReason("BC Fp missing");
                            result = formResponse(responseForm);
                            out.print(result);
                            return mapping.findForward("");



                        } else {
                            BcoFpValidator bcoFpValidator= new BcoFpValidator();
                            
                            ////////////////////// aadhar Authentication /////////////////////////////
//                            bcoBank = tDao.getBCOBank(bcoMobile);
//                            if("RB".equalsIgnoreCase(bcoBank) || "ING".equalsIgnoreCase(bcoBank)){
//                                try{
//                                    AadharAuthValidator adhaarAuth = new AadharAuthValidator();
//                                    String reason = adhaarAuth.doAadhaarAuthention(bcoMobile,bioData, mc, mi, dpId, dc, rdSver, rdSid, expdate, skey, hmac, bcoBank,bcoId,aadharNo);
//                                    if(!("SUCCESS".equalsIgnoreCase(reason))){
//                                        responseForm.setStatus("S5");
//                                        responseForm.setReason(reason);
//                                        result = formResponse(responseForm);
//                                        out.print(result);
//                                        return mapping.findForward("");
//                                    }
//                                }catch(Exception ex){
//                                    logger.error("Ex while checking bco services:" + ex.getMessage());
//                                    ex.printStackTrace();
//                                    responseForm.setStatus("S5");
//                                    responseForm.setReason("Unable to Authenticate bc finger print.");
//                                    result = formResponse(responseForm);
//                                    out.print(result);
//                                    return mapping.findForward("");
//                                }
//                             
//                            }
                            
                            
                            
                            
                            /////////////////////////////////////////////////////////
                            String fpVerification = bcoFpValidator.isValidFP(bcoMobile, bioData,skey,hmac,expdate,biometricType,posmode,dpId,rdSid,rdSver,dc,mi,mc,Latitude,Longitude,track2);
                            if (!fpVerification.equalsIgnoreCase("SUCCESS")) {

                                logger.info("Veficication failed:"+fpVerification);
                                responseForm.setStatus("S5");
                                if(bcoFpValidator.getStatus()!=null){
                                    responseForm.setStatus(bcoFpValidator.getStatus());
                                }
                                responseForm.setReason(fpVerification);
                                result = formResponse(responseForm);
                                out.print(result);
                                return mapping.findForward("");


                            }
//                            else {
//                                logger.info("FP verification success");
//                                responseForm.setStatus("00");
//                                responseForm.setReason("SUCCESS");
//                                result = formResponse(responseForm);
//                                out.print(result);
//                                return mapping.findForward("");
//                            }


                        }
                    }
//                    else {
//                        responseForm.setStatus("00");
//                        responseForm.setReason("SUCCESS");
//                        result = formResponse(responseForm);
//                        out.print(result);
//                        return mapping.findForward("");
//                    }

                } catch (Exception e) {

                    logger.error("Ex while checking bco services:" + e.getMessage());
                    e.printStackTrace();
                    responseForm.setStatus("S5");
                    responseForm.setReason("Unable to veify bc finger print");
                    result = formResponse(responseForm);
                    out.print(result);
                    return mapping.findForward("");



                }


                //get bank ID
                String bankAssociated = tDao.getBCOBank(bcoMobile);
                String bank_id = tDao.getBankId(bankAssociated);
                // System.out.println("Retrieved Bank ID: " + bank_id);
                
                if("RB".equalsIgnoreCase(bankAssociated)){
                    String originLat = null;
                    String originLon = null;
                    String latNlon = tDao.getOriginLocationOfAgent(bcoMobile);
                    if(latNlon != null){
                        String[] cordinates = latNlon.split("#");
                        originLat = cordinates[0];
                        originLon = cordinates[1];
                    }


                    // Validate Latitude and Longitude of BC Agent

                    if(originLat == null || originLon == null || Latitude == null || Longitude == null || "null".equals(originLat) || "null".equals(originLon) 
                            || "null".equals(Latitude) || "null".equals(Longitude) || "".equals(Latitude) || "".equals(Longitude) || "".equals(originLat) || "".equals(originLon)){
                            responseForm.setStatus("S5");
                            responseForm.setReason("Unable to Proceed.. Location is not detected");
                            try{
                                boolean isLocationSaved = tDao.saveLatNLoncord(bcoMobile, originLat, originLon, Latitude, Longitude, "Location is not detected");
                            }catch(Exception e){
                                logger.error("Exception while save loginLocationAudit:" + e.getMessage());
                            }

                            result = formResponse(responseForm);
                            out.print(result);
                            return mapping.findForward("");
                    }else{
                        boolean isValidLoc = validateLoc.validateArea(originLat,originLon, Latitude, Longitude,allowedRange);
                        if(!isValidLoc){
                            responseForm.setStatus("S5");
                            responseForm.setReason("Unable to Proceed.. Out of "+allowedRange+" KMs Range");
                             try{
                                boolean isLocationSaved = tDao.saveLatNLoncord(bcoMobile, originLat, originLon, Latitude, Longitude, "Out of "+allowedRange+"KMs Range");
                            }catch(Exception e){
                                logger.error("Exception while save loginLocationAudit:" + e.getMessage());
                            }
                            result = formResponse(responseForm);
                            out.print(result);
                            return mapping.findForward("");
                        }
                        try{
                                boolean isLocationSaved = tDao.saveLatNLoncord(bcoMobile, originLat, originLon, Latitude, Longitude, "Success");
                            }catch(Exception e){
                                logger.error("Exception while save loginLocationAudit:" + e.getMessage());
                            }
                    }
                }
                
                
                
                //get version
                BcoServicesDao bcoSerDao = new BcoServicesDao();
                String version = bcoSerDao.getBuildVersion();
                // System.out.println("before checking version length: " + Version);
                if (version.length() == 1) {
                    version = "0" + version;
                }
                // System.out.println("Version: " + Version);

                //add Services binary
//                addBinary();
                AccessIPDetailsForm[] bcoMappedSer = bcoServObj.getBcoMappedServicesDetails(reqSerList, bcoMobile,os);
                String binary = bcoServObj.getBinary(reqSerList, bcoMappedSer);
                binary = version + binary;
                responseForm.setOtaServices(binary);

                //add default IP
//                addDefaultIP();
                responseForm.setDefaultIp(bcoServObj.getDefaultIP());

                //add IP configurations for available services
//                addIPConfig();
                responseForm.setAccessIPs(bcoMappedSer);


                //add FISwitch banks
//                addFI_Switch_Banks();

                //add upgrade tag
//                addUpgrade();
                responseForm.setUpgradeURL(bcoSerDao.getUpgradeBuildPath());

                //add servicedown details
//                addserviceDownDetails(bank_id);
                List downList = bcoSerDao.getserviceDownDetails(bank_id);

                if (downList != null) {
                    HashMap[] downSers = new HashMap[downList.size()];
                    for (int i = 0; i < downList.size(); i++) {
                        HashMap map = new HashMap();
                        HashMap downMap = (HashMap) downList.get(i);
                        map.put(downMap.get("Service_Ref"), downMap.get("Reason"));
                        System.out.println("map added:" + map);
                        downSers[i] = map;
                    }
                    responseForm.setServiceDownDetails(downSers);
                }

                
                //Code to save login request in DB
                try {
                    String bcoId = String.valueOf(tDao.getBcoId(bcoMobile));
                    new BcoServicesDao().updateAgentLastLogin(Integer.valueOf(bcoId));
                    boolean rslt = false;
                    if (isBiometricLogin) {
                        rslt = new BcoServicesDao().saveLoginDetails(Integer.valueOf(bcoId), os, "Biometric",Latitude,Longitude,imeiNumber,androidId,deviceModel);
                    } else {
                        rslt = new BcoServicesDao().saveLoginDetails(Integer.valueOf(bcoId), os, "Normal",Latitude,Longitude,imeiNumber,androidId,deviceModel);
                    }

                    logger.info("Audit details save status:" + rslt);
                } catch (Exception e) {
                    logger.error("Exception while save loginAudit:" + e.getMessage());
                }

            } else {

                logger.info("Bco validation failed:" + bcoValidation);
                responseForm.setStatus("S5");
                responseForm.setReason(bcoValidation);
                result = formResponse(responseForm);
                out.print(result);
                return mapping.findForward("");
            }

            rupayDao = new RUPAYDao();
            String macId = rupayDao.getPEDMACId(bcoMobile);
//            String macId = bDao.getPEDMACId(bcoMobile);
            logger.info("Mac ID:" + macId);
            responseForm.setDeviceMACId(macId);
            //Message Realated Code Added By Suresh
            hDao=new HibernateDAO();
            int bcoId=tDao.getBcoId(bcoMobile);
            Map<String,String> typesMap=new HashMap<String, String>();
            List<String> listMessageTypes=new ArrayList<String>();
            Set<String> messageTypes = new HashSet<String>();
            List<BCOAlertMessage> finalMessages=new ArrayList<BCOAlertMessage>();
            
            List<BCOAlertMessage> alertMessages=(List<BCOAlertMessage>)hDao.getBcoAlertMessages(BCOAlertMessage.class,bcoId);
            for(BCOAlertMessage alertMessage:alertMessages){
                
               logger.info("bcoID="+alertMessage.getBcoID()+",Message="+alertMessage.getMessage()); 
               //do logic of alert display
               if(alertMessage.getExpiryDate()==null||DateGTELCurrDate(alertMessage.getExpiryDate())){
                   logger.info("ExpiryDate pass");
                   if(alertMessage.getMaxSendCount()==-1||alertMessage.getMessageSentCount()<alertMessage.getMaxSendCount()){
                       logger.info("MaxSendCount pass");
                           if("true".equalsIgnoreCase(alertMessage.getSendOnceInADay())){
                               if(alertMessage.getLastSentDate()==null){
                                    messageTypes.add(alertMessage.getMessageType());
                                    finalMessages.add(alertMessage);
                               }else if(!DateELCurrDate(alertMessage.getLastSentDate())){
                                    messageTypes.add(alertMessage.getMessageType());
                                    finalMessages.add(alertMessage);
                               }
                           }else if("false".equalsIgnoreCase(alertMessage.getSendOnceInADay())){
                               logger.info("false");
                               messageTypes.add(alertMessage.getMessageType());
                               finalMessages.add(alertMessage);
                           }                    
                   }
               }
               //do logic of alert display
            }
            listMessageTypes.addAll(messageTypes);
            logger.info("messageTypes size="+listMessageTypes.size());
            if(listMessageTypes.size()>0){
                List<BCOAlertType> alertTypes=(List<BCOAlertType>)hDao.getBcoAlertTypes(BCOAlertType.class,listMessageTypes);
                for(BCOAlertType alertType:alertTypes){
                    typesMap.put(alertType.getId(), alertType.getType()+"|"+alertType.getCategory()+"|"+alertType.getPositiveButton()+"|"+alertType.getNegativeButton()+"|"+alertType.getNegativeButtonDesc());
                }
            }
            
            for(BCOAlertMessage finalMessage:finalMessages){
                hDao.updateMessageSentCount(BCOAlertMessage.class, finalMessage.getMessageSentCount()+1, convertDateToString(new Date()), finalMessage.getMessageId());
            }
            responseForm.setTypesMap(typesMap);
            responseForm.setAlertMessages(finalMessages);
            
            responseForm.setServerDatetime(DateTimeUtil.getDateTime());
            responseForm.setAccessToken(accessToken);
            responseForm.setStatus("00");
            responseForm.setReason("SUCCESS");
            result = formResponse(responseForm);
            out.print(result);

            return mapping.findForward("");


        } catch (Exception e) {
            logger.error("Ex in execute():" + e.getMessage());
            responseForm.setStatus("S5");
            responseForm.setReason("Unable to process request");
            result = formResponse(responseForm);
            out.print(result);
            return mapping.findForward("");

        } finally {
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            if (bDao != null) {
                bDao.closeDBConnections();
            }
            if (rupayDao != null) {
                rupayDao.closeDBConnections();
            }
            logger.info("-------- END  ---------");
        }
    }

    public String formResponse(BcoServicesResponseForm servicesForm) {
        String resp = "";
        resp += "<SubK-OTA>";
        resp += "<STATUS>" + servicesForm.getStatus() + "</STATUS>";
        resp += "<REASON>" + servicesForm.getReason() + "</REASON>";
        resp += "<ACCESS_TOKEN>" + servicesForm.getAccessToken() + "</ACCESS_TOKEN>";
        resp += "<SERVERDATETIME>" + servicesForm.getServerDatetime() + "</SERVERDATETIME>";
        resp += "<PED_MAC>" + servicesForm.getDeviceMACId() + "</PED_MAC>";

        resp += "<BCOVALIDATION STATUS=\"" + servicesForm.getStatus() + "\"/>";
        resp += "<OTAServices>" + servicesForm.getOtaServices() + "</OTAServices>";
        resp += "<DefaultAccessIP DefaultIP=\"" + servicesForm.getDefaultIp() + "\"/>";

        AccessIPDetailsForm[] detailsForm = servicesForm.getAccessIPs();
        if (detailsForm != null) {
            for (int i = 0; i < detailsForm.length; i++) {
                AccessIPDetailsForm ipDetails = detailsForm[i];
                resp += "<AccessIP FP_IP=\"" + "" + "\" Mis_IP=\"" + "" + "\" ServRef=\"" + "" + "\" Trans_IP=\"" + "" + "\"/>";
            }
        }
        
        if(servicesForm.getAlertMessages()!=null){
            for(BCOAlertMessage alertMessage:servicesForm.getAlertMessages()){
                String[] alertType=servicesForm.getTypesMap().get(alertMessage.getMessageType()).split("\\|");
                Map<String, String> typesMap=servicesForm.getTypesMap();
                resp +="<AlertMessage MSG_ID=\""+alertMessage.getMessageId()+"\" MSG_TYPE=\""+alertType[0]+"\" MSG_TITLE=\""+alertType[1]+"\" MSG_POS_BTN=\""+alertType[2]+"\" MSG_NEG_BTN=\""+alertType[3]+"\" MSG_NEG_BTN_DESC=\""+alertType[4]+"\" MSG_BODY=\""+alertMessage.getMessage()+ "\"/>";//"" =""  ="" />
            }
        }

        HashMap downSers[] = servicesForm.getServiceDownDetails();
        if (downSers != null) {
            for (int i = 0; i < downSers.length; i++) {
                HashMap downSer = downSers[i];
                Set set = downSer.entrySet();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    Map.Entry me = (Map.Entry) it.next();
                    resp += "<ServiceDown>";
                    resp += "<Id>" + me.getKey() + "</Id><Message>" + me.getValue() + "</Message>";
                    resp += "</ServiceDown>";
                } 
            }
        }
        resp += "<Upgrade Url=\"" + "" + "\"/>";
        resp += "</SubK-OTA>";
        System.out.println("Final Response:" + resp);
        return resp;
    }
    public boolean DateGTELCurrDate(String date)throws ParseException{
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        SimpleDateFormat sdf_eql = new SimpleDateFormat("yyyyMMdd");
        
         Date d = sdf.parse(date);
         if(d.after(new Date()))
            return true;
         
         String d_eql=date.substring(0, 8);
           String cd=sdf_eql.format(new Date());
         if(d_eql.equalsIgnoreCase(cd))
            return true;
         
        return false;
    }
    public boolean DateELCurrDate(String date)throws ParseException{
        SimpleDateFormat sdf_eql = new SimpleDateFormat("yyyyMMdd");
           String d_eql=date.substring(0, 8);
           String cd=sdf_eql.format(new Date());
         if(d_eql.equalsIgnoreCase(cd))
            return true; 
        return false;
    }
    public String convertDateToString(Date d){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return sdf.format(d);
    }
}
