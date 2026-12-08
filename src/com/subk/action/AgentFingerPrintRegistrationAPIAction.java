/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.google.gson.Gson;
import com.subk.biometric.BiometricAPIService;
import com.subk.biometric.BiometricAPIServiceImpl;
import com.subk.biometric.BiometricRegistrationRequest;
import com.subk.biometric.BiometricRegistrationResponse;
import com.subk.core.APIResponse;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.AgentPasswordChangeHistory;
import com.subk.form.AgentPasswordDetails;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.UBILoanOriginationConstants;
import com.subk.validator.PasswordValidator;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.common.UniphoreSUBK;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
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
 * @author suresh
 */
public class AgentFingerPrintRegistrationAPIAction extends DispatchAction{
    private static final String SUCCESS = "success";
    
    private Logger logger = Logger.getLogger(AgentFingerPrintRegistrationAPIAction.class);

    public ActionForward registration(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger.info(" ########## AgentFingerPrintRegistrationAPIAction method:registration #########  ");
        PrintWriter out = null;
//        LoanOriginationForm oForm = new LoanOriginationForm();
        String finalResp = "";
        XMLGenerate xmlGen = new XMLGenerate("TP_GATEWAY");
        String User = null;
        String pass = null;
        String auth = null;
        
        String urlPassword = null;
        String urlUserName = null;
        String urlAuthKey = null;
        String bcoMobile = null;
        String bcoPin = null;
        
        String rightThumb= null;
        String rightIndex= null;
        String rightMiddle= null;
        String rightRing= null;
        String rightLittle= null;

        String leftThumb= null;
        String leftIndex= null;
        String leftMiddle= null;
        String leftRing= null;
        String leftLittle= null;
        
        String bcoID = "";
        String villageID = "";
        String solID = "";
        String solID_sno = "";
        String serviceProvider = null;
        
        HibernateDAO hDao = null;
        BCOProfileDao profileDao = null;
        try{
            out = response.getWriter();
            try {
                InetAddress LocalIp = InetAddress.getLocalHost();
                request.getHeader("x-forwarded-for");
                String ClientAddr = request.getRemoteAddr();
                String ClientHost = request.getRemoteHost();
                //  System.out.println("IP:"+thisIp.getHostAddress());
                logger.info("LocalIp :" + LocalIp);
                logger.info("ClientAddr :" + ClientAddr);
                logger.info("ClientHost :" + ClientHost);

                //thread


                logger.info("Thread ID :" + Thread.currentThread().getId());
                logger.info("Thread Name :" + Thread.currentThread().getName());


            } catch (Exception IPe) {
                logger.info("IP error :" + IPe);
            }
            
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
//                oForm.init(map);
                if (map.get("USER_ID") != null) {
                    urlUserName = Base64Coder.decodeString(map.get("USER_ID"));
                }
                if (map.get("PASSWORD") != null) {
                    urlPassword = Base64Coder.decodeString(map.get("PASSWORD"));
                }
                if (map.get("AUTH_KEY") != null) {
                    urlAuthKey = Base64Coder.decodeString(map.get("AUTH_KEY"));
                }
                if (map.get("BCO_MOBILE") != null) {
                    bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE"));
                }
                if (map.get("BCO_PIN") != null) {
                    bcoPin = Base64Coder.decodeString(map.get("BCO_PIN"));
                }

                if (map.get("RIGHT_THUMB") != null) {
                    rightThumb = Base64Coder.decodeString(map.get("RIGHT_THUMB"));
                }
                if (map.get("RIGHT_INDEX") != null) {
                    rightIndex = Base64Coder.decodeString(map.get("RIGHT_INDEX"));
                }
                if (map.get("RIGHT_MIDDLE") != null) {
                    rightMiddle = Base64Coder.decodeString(map.get("RIGHT_MIDDLE"));
                }
                if (map.get("RIGHT_RING") != null) {
                    rightRing = Base64Coder.decodeString(map.get("RIGHT_RING"));
                }
                if (map.get("RIGHT_LITTLE") != null) {
                    rightLittle = Base64Coder.decodeString(map.get("RIGHT_LITTLE"));
                }

                if (map.get("LEFT_THUMB") != null) {
                    leftThumb = Base64Coder.decodeString(map.get("LEFT_THUMB"));
                }
                if (map.get("LEFT_INDEX") != null) {
                    leftIndex = Base64Coder.decodeString(map.get("LEFT_INDEX"));
                }
                if (map.get("LEFT_MIDDLE") != null) {
                    leftMiddle = Base64Coder.decodeString(map.get("LEFT_MIDDLE"));
                }
                if (map.get("LEFT_RING") != null) {
                    leftRing = Base64Coder.decodeString(map.get("LEFT_RING"));
                }
                if (map.get("LEFT_LITTLE") != null) {
                    leftLittle = Base64Coder.decodeString(map.get("LEFT_LITTLE"));
                }
                
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGen.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            logger.info("bcoMobile:" + bcoMobile);
            
            if (urlUserName == null||urlUserName.equals("") || urlPassword == null|| urlPassword.equals("") || urlAuthKey == null|| urlAuthKey.equals("")) {
                finalResp = xmlGen.response("S5", "Parameter Missing");
                out.print(finalResp);
                return mapping.findForward("");
            }
            
            UniphoreSUBK us = new UniphoreSUBK();
                User = us.getUsername();
                pass = us.getPassword();
                auth = us.getMSG();
            
            if (!urlUserName.equals(User) || !urlPassword.equals(pass) || !urlAuthKey.equals(auth)) {
                    logger.info("urlUserName" + urlUserName);
                    logger.info("User" + User);
//                    logger.info("urlPassword" + urlPassword);
                    logger.info("pass" + pass);
//                    logger.info("urlAuthKey" + urlAuthKey);
                    logger.info("auth" + auth);
                    logger.info("UID && PID && AID");
                    finalResp = xmlGen.response("S5", "Invalid UID && PID && AID");
                    out.print(finalResp);
                    return mapping.findForward("");

            }
            
            BCOLoginForm bcoDetails;
            try {
                hDao=new HibernateDAO();
                bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
                bcoID = bcoDetails.getBcoID() + "";
                serviceProvider = bcoDetails.getBcoBank();
                this.logger.info("bco serviceProvider " + serviceProvider);

                villageID = bcoDetails.getVillageID();
                solID = bcoDetails.getBranchID();
                solID_sno = bcoDetails.getBranchID_sno();

                this.logger.info("VillageID:" + villageID);
                this.logger.info("SolID:" + solID);
                this.logger.info("SolID_sno:" + solID_sno);

                boolean isFPCaptured = bcoDetails.isIsFPCaptured();
                if (isFPCaptured) {
                    finalResp = xmlGen.response("S01", "Customer FP already registered");
                    out.print(finalResp);
                    return mapping.findForward("");
                }                
                
            } catch (Exception e) {
                this.logger.error("Ex:" + e.getMessage());
                logger.info("*****************END*****************");
                finalResp = xmlGen.response("S09", "Invalid BCO Mobile Number");
                out.print(finalResp);
                return mapping.findForward("");
            }
            
            BiometricRegistrationRequest registrationRequest = new BiometricRegistrationRequest();

            registrationRequest.setBcoID(bcoID);

            registrationRequest.setRightThumb(rightThumb);
            registrationRequest.setRightIndex(rightIndex);
            registrationRequest.setRightMiddle(rightMiddle);
            registrationRequest.setRightRing(rightRing);
            registrationRequest.setRightLittle(rightLittle);

            registrationRequest.setLeftThumb(leftThumb);
            registrationRequest.setLeftIndex(leftIndex);
            registrationRequest.setLeftMiddle(leftMiddle);
            registrationRequest.setLeftRing(leftRing);
            registrationRequest.setLeftLittle(leftLittle);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            String biometricUrl = rb.getString("BiometricApiUrl");
            if (biometricUrl == null) {
                finalResp = xmlGen.response("S5", "BiometricApiUrl is not defined");
                out.print(finalResp);
                return mapping.findForward("");
            }

            String biometricRequest = new Gson().toJson(registrationRequest);
            biometricUrl+="/doAgentFingerPrintRegistration";
            logger.info("biometricUrl:" + biometricUrl);
            logger.info("Biometric Request:" + biometricRequest);
            BiometricAPIService biometricAPIService = new BiometricAPIServiceImpl();
            APIResponse apiResponse = biometricAPIService.doAgentFingerPrintRegistration(biometricRequest, biometricUrl);
            String biometricResponse = apiResponse.getResponseBody();
            logger.info("Biometric Response:" + biometricResponse);
 
            BiometricRegistrationResponse registrationResponse = new Gson().fromJson(biometricResponse, BiometricRegistrationResponse.class);
            
            profileDao = new BCOProfileDao();
            if("00".equalsIgnoreCase(registrationResponse.getStatus())){
                boolean rslt = profileDao.updateIsFPCaptured(true, Integer.parseInt(bcoID));
                if (!rslt) {
                    finalResp = xmlGen.response("S5", "Unable to update BCOProfile IsFPCaptured");
                    out.print(finalResp);
                    return mapping.findForward("");
                }
                finalResp = xmlGen.response("00", "Success");
            }
            else
                finalResp = xmlGen.response(registrationResponse.getStatus(), registrationResponse.getReason());
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
            finalResp = xmlGen.response("S5", "Unable to process request");
            out.print(finalResp);
            return mapping.findForward("");
        } finally {
            if(profileDao!=null)
                profileDao.closeDBConnections();
            if(hDao!=null)
                hDao.closeDBConnections();
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
    }
}
