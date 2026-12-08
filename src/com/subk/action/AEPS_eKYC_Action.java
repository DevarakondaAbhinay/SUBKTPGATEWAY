/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.TransactionDao;
import com.subk.encryption.AEPS_EncData;
import com.subk.encryption.Base64CoderForAES;
import com.subk.encryption.Encrypter2;
import com.subk.form.AEPS_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.util.SB_AEPS_eKYC_TransactionProcessor;
import com.subk.util.TransactionProcessor;
import com.subk.validator.AEPS_EKYC_Validator;
import com.subk.validator.AEPS_Validator;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.log.Log;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna-IT
 */
public class AEPS_eKYC_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    private Log log = new Log();
    private Logger logger = log.getLogger(AEPS_eKYC_Action.class);

    /**
     * This is the action called from the Struts framework.
     *
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @throws java.lang.Exception
     * @return
     */
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        logger = log.getLogger(AEPS_eKYC_Action.class);
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String authType = null;
        String serviceType = null;
        String srcAadhaarNo = null;
        String srcIINNo = null;
        String srcAccNo = null;
        String fingerPrint = null;
        String skey = null;
        String expDate = null;
        String hmac = null;
        String transDateTime = null;
        PrintWriter out = null;
        String posMode = null;

        logger.info("#######################  AEPS eKYC Transaction #######################");

        AEPS_TransactionForm aepsForm = (AEPS_TransactionForm) form;
        try {
            out = response.getWriter();
             //AEPS Decryption Related code to be here
            byte[] data = null;
            HashMap encryptedMap = new ParseInputStream().parseByDom(request.getInputStream());
            //logger.info("Encrypted Input Content:" + encryptedMap);
            if (encryptedMap.get("BCO_MOBILE") != null) {
                bcoMobile=Base64CoderForAES.decodeString(encryptedMap.get("BCO_MOBILE").toString());
            }
            if (encryptedMap.get("DATA") != null) {
                data=Base64CoderForAES.decode(encryptedMap.get("DATA").toString());
            }
            BCOProfileDao bDao = new BCOProfileDao();
            BCOLoginForm loginForm=bDao.getBcoProfile(bcoMobile);
            //String requestInput=RSA_Algorithm.decrypt(data, loginForm.getRsaPrivateKey().getBytes());
            Encrypter2 encrypter2=new Encrypter2();
           
            byte[] requestInput=encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
            
            InputStream inputStream=new ByteArrayInputStream(requestInput); 
            try {
                HashMap map = new ParseInputStream().parseByDom(inputStream);
//                logger.info("Input Content:" + map);
                aepsForm.initializeParameters(map);
                bcoMobile = aepsForm.getBcoMobile();
                bcoPin = aepsForm.getBcoPin();
                channel = aepsForm.getChannel();
                authType = aepsForm.getAuthType();
                serviceType = aepsForm.getServiceType();
                aepsForm.setTransType(serviceType);
                srcAadhaarNo = aepsForm.getSrcAadhaarNo();
                skey = aepsForm.getSessionKey();
                fingerPrint = aepsForm.getFingerPrint();
                expDate = aepsForm.getPublicKeyExpDate();
                hmac = aepsForm.getHmac();
                transDateTime = aepsForm.getTransDatetime();
                srcIINNo = aepsForm.getSrcIINNo();
                srcAccNo = aepsForm.getAccount_No();
                posMode = aepsForm.getPosMode();

                logger.info("bcoMobile" + bcoMobile);
//                logger.info("bcoPin" + bcoPin);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.debug("Src Aadhaar" + srcAadhaarNo);
                logger.info("Src IIN" + srcIINNo);
                logger.info("srcAccNo" + srcAccNo);
//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                logger.info("hmac" + hmac);
                logger.info("transDateTime" + transDateTime);
//                System.out.println("fingerPrint:" + (fingerPrint));
                logger.info("posMode" + posMode);
                
                //Added for eKYC 2.1
                logger.info("DPID" + aepsForm.getDpId());
                logger.info("RDSID" + aepsForm.getRdServiceId());
                logger.info("RDSVER" + aepsForm.getRdServiceVersion());
                logger.info("DC" + aepsForm.getDc());
                logger.info("MI" + aepsForm.getMi());
                logger.info("MC" + aepsForm.getMc());

                if (map.get("MOBILE_TYPE") != null) {
                    String build = Base64Coder.decodeString(map.get("MOBILE_TYPE").toString());
                    if (build != null && build.equalsIgnoreCase("Nokia")) {
                        AEPS_EncData encData = AEPS_EncData.getInstatnce();
                        encData.encData(aepsForm);
                    }
                    skey = aepsForm.getSessionKey();
                    fingerPrint = aepsForm.getFingerPrint();
                    expDate = aepsForm.getPublicKeyExpDate();
                    hmac = aepsForm.getHmac();
//                    transDateTime=aepsForm.getTransDatetime();
                }


//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                logger.info("hmac" + hmac);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                aepsForm.setStatus("S5");
                aepsForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }

//            if (bcoMobile == null || bcoPin == null || serviceType == null || srcAadhaarNo == null || fingerPrint == null || skey == null || expDate == null || hmac == null || transDateTime == null || posMode == null) {
//                aepsForm.setStatus("S5");
//                aepsForm.setReason("Pass all input parameters");
//                return mapping.findForward(RESPONSE);
//            }


            TransactionValidator validator = new TransactionValidator();
            if (!validator.isValidBcoProfile(bcoMobile, bcoPin)) {
                aepsForm.setStatus("S1");
                aepsForm.setReason(validator.getReason());
                return mapping.findForward(RESPONSE);
            }

            AEPS_Validator aepsValidator = new AEPS_EKYC_Validator(aepsForm);

//            if (!aepsValidator.isValidRequestDateTime(transDateTime)) {
//                aepsForm.setStatus("S1");
//                aepsForm.setReason(validator.getReason());
//                return mapping.findForward(RESPONSE);
//            }

             if (!aepsValidator.isValid()) {
                aepsForm.setStatus("S1");
                aepsForm.setReason(aepsValidator.getReason());
                return mapping.findForward(RESPONSE);
            }

            if (serviceType == null) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_eKYC)) {
                aepsForm.setTransType("eKYC");
            } else {
                logger.info("Invalid service type");
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }

            String bcoBank = new TransactionDao().getBCOBank(bcoMobile);
            TransactionProcessor transProcessor = null;
            if (bcoBank != null && bcoBank.equalsIgnoreCase("SB")) {
                logger.info("SB AEPS  Transaction ");
                transProcessor = new SB_AEPS_eKYC_TransactionProcessor(aepsForm);
            } else {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            }

            String subkStatus = aepsForm.getSubk_status();

            logger.info("subkStatus:" + subkStatus);

            if (subkStatus != null && subkStatus.equalsIgnoreCase("Success")) {
//                logger.info("Final Resp:" + aepsForm.getDesp());
                out.print(aepsForm.getDesp());
                return mapping.findForward("");
            }


            String respCode = aepsForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            aepsForm.setStatus("S5");
            aepsForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            logger.info("Final Response Status:" + aepsForm.getStatus());
            logger.info("Final Response Reason:" + aepsForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
