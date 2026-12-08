/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.TransactionDao;
import com.subk.encryption.AEPS_EncData;
import com.subk.encryption.Base64CoderForAES;
import com.subk.encryption.Encrypter2;
import com.subk.form.SHG_TransactionForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.util.SB_SHG_AadhaarAuthentication;
import com.subk.util.SB_SHG_TransactionProcessor;
import com.subk.util.TransactionProcessor;
import com.subk.validator.SHG_BalanceEnquiry_Validator;
import com.subk.validator.SHG_CashDeposit_Validator;
import com.subk.validator.SHG_CashWithdrawal_Validator;
import com.subk.validator.SHG_FundTransfer_Validator;
import com.subk.validator.SHG_Ministatement_Validator;
import com.subk.validator.SHG_Validator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Suresh
 */
public class SHG_Action extends org.apache.struts.action.Action{
    /* forward name="success" path="" */
    private static final String RESPONSE = "response";

    private Logger logger = Logger.getLogger(SHG_Action.class);
    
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
        String bcoMobile = "0";
        String bcoPin = "";
        String channel = "";
        String authType = "";
        String serviceType = "";
        String srcAadhaarNo = "0";
        String dstAadhaarNo = "0";

        String srcIINNo = "0";
        String dstIINNo = "0";

        String srcCustName = "";

        String transAmount = "0";
        String cusPin = "";
        String fingerPrint = "";
        String skey = "";
        String expDate = "";
        String hmac = "";
        String transDateTime = "";
        String posMode = null;
        
        String srcAadhaarNo1 = "0";
        String skey1 = "";
        String expDate1 = "";
        String hmac1 = "";
        String posMode1 = null;

        String fingerPrint1 = "";

        String dpId1="";
        String rdServiceId1="";
        String rdServiceVersion1="";
        String dc1="";
        String mi1="";
        String mc1="";
    
        String groupAccNo="0";
        
        logger.info("####################### SHG  Transaction #######################");
        SHG_TransactionForm shgForm = (SHG_TransactionForm) form;
        try{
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
            
    InputStream iStream = new ByteArrayInputStream(requestInput); 
    java.util.Scanner s = new java.util.Scanner(iStream);
        s.useDelimiter("\\A");

    String streamString = s.hasNext() ? s.next() : "";
    System.out.println("INPUT S="+streamString);
            
            InputStream inputStream=new ByteArrayInputStream(requestInput); 
            //BCOProfileDao bDao = new BCOProfileDao();
            try {
                HashMap map = new ParseInputStream().parseByDom(inputStream);
//                logger.info("Input Content:" + map);
                shgForm.initializeParameters(map);
                bcoMobile = shgForm.getBcoMobile();
                bcoPin = shgForm.getBcoPin();
                channel = shgForm.getChannel();
                authType = shgForm.getAuthType();
                serviceType = shgForm.getServiceType();
                shgForm.setTransType(serviceType);
                srcAadhaarNo = shgForm.getSrcAadhaarNo();
                dstAadhaarNo = shgForm.getDstAadhaarNo();
                transAmount = shgForm.getTransAMT();
                cusPin = shgForm.getSrcCUSPIN();
                skey = shgForm.getSessionKey();
                fingerPrint = shgForm.getFingerPrint();
                expDate = shgForm.getPublicKeyExpDate();
                hmac = shgForm.getHmac();
                transDateTime = shgForm.getTransDatetime();
                srcIINNo = shgForm.getSrcIINNo();
                dstIINNo = shgForm.getDstIINNo();
                srcCustName = shgForm.getCusName();
                posMode = shgForm.getPosMode();
                
                srcAadhaarNo1 = shgForm.getSrcAadhaarNo1();
                skey1 = shgForm.getSessionKey1();
                expDate1 = shgForm.getPublicKeyExpDate1();
                hmac1 = shgForm.getHmac1();
                posMode1 = shgForm.getPosMode1();

                fingerPrint1 = shgForm.getFingerPrint1();

                dpId1=shgForm.getDpId1();
                rdServiceId1=shgForm.getRdServiceId1();
                rdServiceVersion1=shgForm.getRdServiceVersion1();
                dc1=shgForm.getDc1();
                mi1=shgForm.getMi1();
                mc1=shgForm.getMc1();
    
                groupAccNo=shgForm.getGroupAccNo();

                logger.info("bcoMobile" + bcoMobile);
//                logger.info("bcoPin" + bcoPin);
                logger.info("channel" + channel);
                logger.info("authType" + authType);
                logger.info("serviceType" + serviceType);
                logger.debug("Src Aadhaar" + srcAadhaarNo);
                logger.debug("dst Aadhaar" + dstAadhaarNo);
                logger.info("Src IIN" + srcIINNo);
                logger.info("dst IIN" + dstIINNo);
                logger.info("transAmount" + transAmount);
//                logger.info("Cus PIN" + cusPin);
//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                logger.info("hmac" + hmac);
                logger.info("transDateTime" + transDateTime);
//                System.out.println("fingerPrint:" + (fingerPrint));
                logger.info("srcCustName" + srcCustName);
                logger.info("posMode" + posMode);

                logger.info("DPID=" + shgForm.getDpId());
                logger.info("RDSID=" + shgForm.getRdServiceId());
                logger.info("RDSVER=" + shgForm.getRdServiceVersion());
                logger.info("DC=" + shgForm.getDc());
                logger.info("MI=" + shgForm.getMi());
                logger.info("MC=" + shgForm.getMc());
                
                logger.debug("Src Aadhaar1" + srcAadhaarNo1);
                logger.info("skey1=" + skey1);
                logger.info("expDate1=" + expDate1);
                logger.info("hmac1=" + hmac1);
                logger.info("posMode1=" + posMode1);

                logger.info("fingerPrint1=" + fingerPrint1);

                logger.info("dpId1=" + dpId1);
                logger.info("rdServiceId1=" + rdServiceId1);
                logger.info("rdServiceVersion1=" + rdServiceVersion1);
                logger.info("dc1=" + dc1);
                logger.info("mi1=" + mi1);
                logger.info("mc1=" + mc1);
    
                logger.info("groupAccNo=" + groupAccNo);
                if (map.get("MOBILE_TYPE") != null) {
                    String build = Base64Coder.decodeString(map.get("MOBILE_TYPE").toString());
                    if (build != null && build.equalsIgnoreCase("Nokia")) {
                        AEPS_EncData encData = AEPS_EncData.getInstatnce();
                        encData.encData(shgForm);
                    }
                    skey = shgForm.getSessionKey();
                    fingerPrint = shgForm.getFingerPrint();
                    expDate = shgForm.getPublicKeyExpDate();
                    hmac = shgForm.getHmac();
//                    transDateTime=aepsForm.getTransDatetime();
                }


//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                logger.info("hmac" + hmac);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                e.printStackTrace();
                shgForm.setStatus("S5");
                shgForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }
            
            if (srcAadhaarNo == null||srcAadhaarNo1 == null) {
                shgForm.setStatus("S5");
                shgForm.setReason("Invalid Customer Aadhaar No.");
                return mapping.findForward(RESPONSE);
            }


            logger.info("Sessions in static:" + StaticClass.UIDMAP);
            if (StaticClass.UIDMAP.put(srcAadhaarNo, Thread.currentThread()) != null) {
                logger.info("Duplicate request");
                Thread.sleep(30000);
                shgForm.setStatus("S5");
                shgForm.setReason("Transaction is in process");
                StaticClass.UIDMAP.remove(srcAadhaarNo);
                return mapping.findForward(RESPONSE);
            }
            
            if (serviceType == null) {
                shgForm.setStatus("S5");
                shgForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            }else if (serviceType.equalsIgnoreCase(Constants.SHG_CASHDEPOSIT)) {
                logger.info("Cash Deposit");
                shgForm.setTransType("Cash Deposit");
                SHG_Validator validator = new SHG_CashDeposit_Validator(shgForm);
                if (!validator.isValid()) {
                    shgForm.setStatus("S5");
                    shgForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                shgForm.setFloatChecking(validator.getFloatChecking());
                shgForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+shgForm.getRdChecking());
            }else if (serviceType.equalsIgnoreCase(Constants.SHG_CASHWITHDRAWAL)) {
                logger.info("Cash Withdrawal");
                shgForm.setTransType("Cash Withdrawal");
                SHG_Validator validator = new SHG_CashWithdrawal_Validator(shgForm);
                if (!validator.isValid()) {
                    shgForm.setStatus("S5");
                    shgForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                shgForm.setFloatChecking(validator.getFloatChecking());
                shgForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+shgForm.getRdChecking());
            }else if (serviceType.equalsIgnoreCase(Constants.SHG_FUNDTRANSFER)) {
                logger.info("Fund transfer");
                shgForm.setTransType("Fund transfer");
                SHG_Validator validator = new SHG_FundTransfer_Validator(shgForm);
                if (!validator.isValid()) {
                    logger.info("Validations failed:" + validator.getReason());
                    shgForm.setStatus("S5");
                    shgForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                shgForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+shgForm.getRdChecking());
            } else if (serviceType.equalsIgnoreCase(Constants.SHG_BALANCEENQUIRY)) {
                logger.info("Balance Enquiry");
                shgForm.setTransType("Balance Enquiry");
                SHG_Validator validator = new SHG_BalanceEnquiry_Validator(shgForm);
                if (!validator.isValid()) {
                    shgForm.setStatus("S5");
                    shgForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                shgForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+shgForm.getRdChecking());
            }else if (serviceType.equalsIgnoreCase(Constants.SHG_MINISTATEMENT)) {
                logger.info("Ministatement");
                shgForm.setTransType("Ministatement");
                SHG_Validator validator = new SHG_Ministatement_Validator(shgForm);
                if (!validator.isValid()) {
                    shgForm.setStatus("S5");
                    shgForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                shgForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+shgForm.getRdChecking());
            }else {
                logger.info("Invalid service type");
                shgForm.setStatus("S5");
                shgForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }
            
            String bcoBank = new TransactionDao().getBCOBank(bcoMobile);

            TransactionProcessor transProcessor = null;
            if (bcoBank == null) {
                shgForm.setStatus("S5");
                shgForm.setReason("BCO is not mapped to any bank");
                return mapping.findForward(RESPONSE);
            }/* else if (bcoBank.equalsIgnoreCase("AXIS")) {
                logger.info("AXIS AEPS  Transaction ");
                transProcessor = new Axis_AEPS_TransactionProcessor(aepsForm);
            } */else if (bcoBank.equalsIgnoreCase("SB")) {
                logger.info("SB SHG  Transaction ");
                SB_SHG_AadhaarAuthentication aepsTransation = new SB_SHG_AadhaarAuthentication(shgForm);
                if (shgForm.getStatus() != null && shgForm.getStatus().equalsIgnoreCase("00")) {
                    shgForm.setSrcAadhaarNo(srcAadhaarNo1);
                    shgForm.setSessionKey(skey1);
                    shgForm.setPublicKeyExpDate(expDate1);
                    shgForm.setHmac(hmac1);
                    shgForm.setPosMode(posMode1);

                    shgForm.setFingerPrint(fingerPrint1);

                    shgForm.setDpId(dpId1);
                    shgForm.setRdServiceId(rdServiceId1);
                    shgForm.setRdServiceVersion(rdServiceVersion1);
                    shgForm.setDc(dc1);
                    shgForm.setMi(mi1);
                    shgForm.setMc(mc1);
                    transProcessor = new SB_SHG_TransactionProcessor(shgForm);
                }
                
            } /*else if (bcoBank.equalsIgnoreCase("KB")) {
                logger.info("KB AEPS  Transaction ");
                transProcessor = new KB_AEPS_TransactionProcessor(aepsForm);
            } else if (bcoBank.equalsIgnoreCase("RB")) {
                logger.info("RBL AEPS  Transaction ");
                transProcessor = new RB_AEPS_TransactionProcessor(aepsForm);
            }*/ else {
                shgForm.setStatus("S5");
                shgForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            }

            String respCode = shgForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            logger.info("err" + err.getLocalizedMessage());
            err.printStackTrace();
            shgForm.setStatus("S5");
            shgForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            try {
                logger.debug("Sessions in static before close:" + StaticClass.UIDMAP);
                StaticClass.UIDMAP.remove(srcAadhaarNo);
                logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }
            logger.info("Final Response Status:" + shgForm.getStatus());
            logger.info("Final Response Reason:" + shgForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
