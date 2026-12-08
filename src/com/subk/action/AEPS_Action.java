/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.encryption.AEPS_EncData;
import com.subk.encryption.Base64CoderForAES;
import com.subk.encryption.Encrypter2;
import com.subk.form.AEPS_TransactionForm;
import com.subk.form.CashlessCashback;
import com.subk.form.RBLLoanCollectionData;
import com.subk.sms.ISMS;
import com.subk.sms.SMS;
import com.subk.util.Axis_AEPS_TransactionProcessor;
import com.subk.util.Cashless_Transaction_Cashback_Algorithm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.FINO_AEPS_TransactionProcessor;
import com.subk.util.KB_AEPS_TransactionProcessor;
import com.subk.util.KB_AEPS_XML_TransactionProcessor;
import com.subk.util.Kotak_AEPS_TransactionProcessor;
import com.subk.util.Kotak_AEPS_XML_TransactionProcessor;
import com.subk.util.ParseInputStream;
import com.subk.util.RB_AEPS_TransactionProcessor;
import com.subk.util.RB_AEPS_XML_TransactionProcessor;
import com.subk.util.SB_AEPS_TransactionProcessor;
import com.subk.util.TransactionProcessor;
import com.subk.validator.AEPS_BalanceEnquiry_Validator;
import com.subk.validator.AEPS_CashDeposit_Validator;
import com.subk.validator.AEPS_CashWithdrawal_Validator;
import com.subk.validator.AEPS_FundTransfer_Validator;
import com.subk.validator.AEPS_RD_BalanceEnquiry_Validator;
import com.subk.validator.AEPS_RD_CashDeposit_Validator;
import com.subk.validator.AEPS_RD_CashWithdrawal_Validator;
import com.subk.validator.AEPS_RD_FundTransfer_Validator;
import com.subk.validator.AEPS_MerchantPaymentValidator;
import com.subk.validator.AEPS_Validator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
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
public class AEPS_Action extends org.apache.struts.action.Action {
        
    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
//    private Log log = new Log();
//    private Logger logger = log.getLogger(AEPS_Action.class);
    private Logger logger = Logger.getLogger(AEPS_Action.class);
    protected String reason;
    protected boolean isValid;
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
//        logger = log.getLogger(AEPS_Action.class);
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
        String biometricType = "";
        String hmac = "";
        String transDateTime = "";
        String posMode = null;
        String loanAccountNo = "";
        
        String custMobileNo = "";
        String pidData = "";
        String latitude = "";
        String longitude = "";
        String ipAddress = "";
        String imeiMac = "";
        String deviceNo = "";
        String custBankName = "";
        PrintWriter out = null;
        logger.info("####################### AEPS  Transaction #######################");

        AEPS_TransactionForm aepsForm = (AEPS_TransactionForm) form;
        try {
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
//                       byte[] requestInput=encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode("JTKW6QzqRIPiF4Zq2qSbI1UJ/2Q7p/tmxsizS5tA/QE="), data);

            byte[] requestInput=encrypter2.decryptUsingSessionKey(Base64CoderForAES.decode(loginForm.getEncryptedKey()), data);
            
            InputStream inputStream=new ByteArrayInputStream(requestInput); 
            //BCOProfileDao bDao = new BCOProfileDao();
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
                dstAadhaarNo = aepsForm.getDstAadhaarNo();
                transAmount = aepsForm.getTransAMT();
                cusPin = aepsForm.getSrcCUSPIN();
                skey = aepsForm.getSessionKey();
                fingerPrint = aepsForm.getFingerPrint();
                expDate = aepsForm.getPublicKeyExpDate();
                biometricType = aepsForm.getBiometricType();
                hmac = aepsForm.getHmac();
                transDateTime = aepsForm.getTransDatetime();
                srcIINNo = aepsForm.getSrcIINNo();
                dstIINNo = aepsForm.getDstIINNo();
                srcCustName = aepsForm.getCusName();
                posMode = aepsForm.getPosMode();
                loanAccountNo=aepsForm.getLoanAccountNo();
                custMobileNo = aepsForm.getCustMobile_NO();
                pidData = aepsForm.getPidData();
                latitude = aepsForm.getLatitude();
                longitude = aepsForm.getLongitude();
                ipAddress = aepsForm.getIpAddress();
                imeiMac = aepsForm.getImeiMac();
                deviceNo = aepsForm.getDeviceNo();
                custBankName=aepsForm.getCustBankName();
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
                logger.info("biometricType" + biometricType);
//                logger.info("hmac" + hmac);
                logger.info("transDateTime" + transDateTime);
//                System.out.println("fingerPrint:" + (fingerPrint));
                logger.info("srcCustName" + srcCustName);
                logger.info("posMode" + posMode);

                logger.info("DPID" + aepsForm.getDpId());
                logger.info("RDSID" + aepsForm.getRdServiceId());
                logger.info("RDSVER" + aepsForm.getRdServiceVersion());
                logger.info("DC" + aepsForm.getDc());
                logger.info("MI" + aepsForm.getMi());
                logger.info("MC" + aepsForm.getMc());
                logger.info("SRNO" + aepsForm.getSrno());
                logger.info("NMPOINTS" + aepsForm.getNmpoints());
                logger.info("QSCORE" + aepsForm.getQscore());
                logger.info("NETWORKCARRIER" + aepsForm.getNetworkcarrier());
                logger.info("NETWORKSTRENGTH" + aepsForm.getNetworkstrength());
                logger.info("OSVERSION" + aepsForm.getOsversion());
                logger.info("OSVERSIONTYPE" + aepsForm.getOsversiontype());
                logger.info("APPVERSION" + aepsForm.getAppversion());
                logger.info("loanAccountNo" + loanAccountNo);

                logger.info("custMobileNo" + custMobileNo);
                logger.info("pidData" + pidData);
                logger.info("latitude" + latitude);
                logger.info("longitude" + longitude);
                logger.info("ipAddress" + ipAddress);
                logger.info("imeiMac" + imeiMac);
                logger.info("deviceNo" + deviceNo);
                logger.info("custBankName" + custBankName);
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

            //To avoid null value validations
//            aepsForm.setSrcCUSMob("0");
//            aepsForm.setDstCUSMob("0");

//            if (bcoMobile == null || bcoPin == null || serviceType == null || srcAadhaarNo == null || srcIINNo == null
//                    || fingerPrint == null || skey == null || expDate == null || hmac == null || transDateTime == null || posMode == null) {
//                aepsForm.setStatus("S5");
//                aepsForm.setReason("Pass all input parameters");
//                return mapping.findForward(RESPONSE);
//            }

            if (srcAadhaarNo == null) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid Customer Aadhaar No.");
                return mapping.findForward(RESPONSE);
            }


            logger.info("Sessions in static:" + StaticClass.UIDMAP);
            if (StaticClass.UIDMAP.put(srcAadhaarNo, Thread.currentThread()) != null) {
                logger.info("Duplicate request");
                Thread.sleep(30000);
                aepsForm.setStatus("S5");
                aepsForm.setReason("Transaction is in process");
                StaticClass.UIDMAP.remove(srcAadhaarNo);
                return mapping.findForward(RESPONSE);
            }



            if (serviceType == null) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHDEPOSIT)) {
                logger.info("Cash Deposit");
                aepsForm.setTransType("Cash Deposit");
                AEPS_Validator validator = new AEPS_CashDeposit_Validator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                aepsForm.setFloatChecking(validator.getFloatChecking());
            }else if (serviceType.equalsIgnoreCase(Constants.AEPS_CASHWITHDRAWAL)) {
                logger.info("Cash Withdrawal");
                aepsForm.setTransType("Cash Withdrawal");
                AEPS_Validator validator = new AEPS_CashWithdrawal_Validator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                aepsForm.setFloatChecking(validator.getFloatChecking());
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_FUNDTRANSFER)) {
                logger.info("Fund transfer");
                aepsForm.setTransType("Fund transfer");
                AEPS_Validator validator = new AEPS_FundTransfer_Validator(aepsForm);
                if (!validator.isValid()) {
                    logger.info("Validations failed:" + validator.getReason());
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_BALANCEENQUIRY)) {
                logger.info("Balance Enquiry");
                aepsForm.setTransType("Balance Enquiry");
                AEPS_Validator validator = new AEPS_BalanceEnquiry_Validator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            }else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHDEPOSIT)) {
                logger.info("Cash Deposit");
                aepsForm.setTransType("Cash Deposit");
                String bcoBankTemp = new TransactionDao().getBCOBank(bcoMobile);
                if (bcoBankTemp.equalsIgnoreCase("SB")) {
                    if(!"607580".equalsIgnoreCase(srcIINNo)){
                        logger.info("OFFUS Deposit Temporarly Unavailable");
                        aepsForm.setStatus("S5");
                        aepsForm.setReason("OFFUS Deposit Temporarly Unavailable");
                        return mapping.findForward(RESPONSE);
                    }
                }
//                if (bcoBankTemp.equalsIgnoreCase("RB") || bcoBankTemp.equalsIgnoreCase("SKO")) {
//                    if(!"607393".equalsIgnoreCase(srcIINNo)){
//                        logger.info("OFFUS Deposit Service Unavailable");
//                        aepsForm.setStatus("S5");
//                        aepsForm.setReason("OFFUS Deposit Service Unavailable");
//                        return mapping.findForward(RESPONSE);
//                    }
//                }
                AEPS_Validator validator = new AEPS_RD_CashDeposit_Validator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                aepsForm.setFloatChecking(validator.getFloatChecking());
                aepsForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+aepsForm.getRdChecking());
            }else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_CASHWITHDRAWAL) || serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_CASHWITHDRAWAL)) {
                logger.info("Cash Withdrawal");
                aepsForm.setTransType("Cash Withdrawal");
                AEPS_Validator validator = new AEPS_RD_CashWithdrawal_Validator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                aepsForm.setFloatChecking(validator.getFloatChecking());
                aepsForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+aepsForm.getRdChecking());
            }else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FUNDTRANSFER)) {
                logger.info("Fund transfer");
                aepsForm.setTransType("Fund transfer");
                AEPS_Validator validator = new AEPS_RD_FundTransfer_Validator(aepsForm);
                if (!validator.isValid()) {
                    logger.info("Validations failed:" + validator.getReason());
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                aepsForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+aepsForm.getRdChecking());
            } else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_BALANCEENQUIRY) || serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_BALANCE_ENQUIRY)) {
                logger.info("Balance Enquiry");
                aepsForm.setTransType("Balance Enquiry");
                AEPS_Validator validator = new AEPS_RD_BalanceEnquiry_Validator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
                aepsForm.setRdChecking(validator.getRdChecking());
                logger.info("RdChecking="+aepsForm.getRdChecking());
            }else if (serviceType.equalsIgnoreCase(Constants.AEPS_MERCHANT_PAYMENT) ) {
                logger.info("Merchant Payment");
                aepsForm.setTransType("Merchant Payment");
                AEPS_Validator validator = new AEPS_MerchantPaymentValidator(aepsForm);
                if (!validator.isValid()) {
                    aepsForm.setStatus("S5");
                    aepsForm.setReason(validator.getReason());
                    return mapping.findForward(RESPONSE);
                }
            }else {
                logger.info("Invalid service type");
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }

            String bcoBank = new TransactionDao().getBCOBank(bcoMobile);

            TransactionProcessor transProcessor = null;
            if (bcoBank == null) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("BCO is not mapped to any bank");
                return mapping.findForward(RESPONSE);
            } else if (bcoBank.equalsIgnoreCase("AXIS")) {
                logger.info("AXIS AEPS  Transaction ");
                transProcessor = new Axis_AEPS_TransactionProcessor(aepsForm);
            } else if (bcoBank.equalsIgnoreCase("SB")) {
                logger.info("SB AEPS  Transaction ");
                transProcessor = new SB_AEPS_TransactionProcessor(aepsForm);
            } else if (bcoBank.equalsIgnoreCase("KB")) {
                logger.info("KB AEPS  Transaction ");
//                transProcessor = new KB_AEPS_TransactionProcessor(aepsForm);
                transProcessor = new KB_AEPS_XML_TransactionProcessor(aepsForm);
            } else if (bcoBank.equalsIgnoreCase("RB")) {
                logger.info("RBL AEPS  Transaction ");
//                transProcessor = new RB_AEPS_TransactionProcessor(aepsForm);
                transProcessor = new RB_AEPS_XML_TransactionProcessor(aepsForm);
            }else if (bcoBank.equalsIgnoreCase("SKO")) {
                if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_CASHWITHDRAWAL)) {
                    if (!isValidCustMobile_No(aepsForm.getCustMobile_NO()) || !isValidPidData(aepsForm.getPidData()) || !isValidLatitude(aepsForm.getLatitude()) || !isValidLongitude(aepsForm.getLongitude()) || !isValidIpAddress(aepsForm.getIpAddress()) || !isValidImeiMac(aepsForm.getImeiMac()) || !isValidDeviceNo(aepsForm.getDeviceNo()) || !isValidAmount(aepsForm.getTransAMT())) {
                        aepsForm.setStatus("S5");
                        aepsForm.setReason(reason);
                        return mapping.findForward(RESPONSE);
                    } else {
                        logger.info("FINO AEPS  Transaction");
                        transProcessor = new FINO_AEPS_TransactionProcessor(aepsForm);
                    }
                }else if (serviceType.equalsIgnoreCase(Constants.AEPS_RD_FINO_BALANCE_ENQUIRY)) {
                    if (!isValidCustMobile_No(aepsForm.getCustMobile_NO()) || !isValidPidData(aepsForm.getPidData()) || !isValidLatitude(aepsForm.getLatitude()) || !isValidLongitude(aepsForm.getLongitude()) || !isValidIpAddress(aepsForm.getIpAddress()) || !isValidImeiMac(aepsForm.getImeiMac()) || !isValidDeviceNo(aepsForm.getDeviceNo())) {
                        aepsForm.setStatus("S5");
                        aepsForm.setReason(reason);
                        return mapping.findForward(RESPONSE);
                    } else {
                        logger.info("FINO AEPS  Transaction");
                        transProcessor = new FINO_AEPS_TransactionProcessor(aepsForm);
                    }
                } else {
                    logger.info("RBL AEPS  Transaction ");
//                    transProcessor = new RB_AEPS_TransactionProcessor(aepsForm);
                      transProcessor = new RB_AEPS_XML_TransactionProcessor(aepsForm);
                }
            }
//            else if (bcoBank.equalsIgnoreCase("FINO")) {
//                if (!isValidCustMobile_No(aepsForm.getCustMobile_NO()) || !isValidPidData(aepsForm.getPidData()) || !isValidLatitude(aepsForm.getLatitude()) || !isValidLongitude(aepsForm.getLongitude()) || !isValidIpAddress(aepsForm.getIpAddress()) || !isValidImeiMac(aepsForm.getImeiMac()) || !isValidDeviceNo(aepsForm.getDeviceNo())) {
//                    aepsForm.setStatus("S5");
//                    aepsForm.setReason(reason);
//                    return mapping.findForward(RESPONSE);
//                } else {
//                    logger.info("FINO AEPS  Transaction");
//                    transProcessor = new FINO_AEPS_TransactionProcessor(aepsForm);
//                }
//            }
//            else if (bcoBank.equalsIgnoreCase("ING")) {
//                logger.info("ING AEPS  Transaction ");
//                transProcessor = new Kotak_AEPS_TransactionProcessor(aepsForm);
//            }
            else if (bcoBank.equalsIgnoreCase("ING")) {
                logger.info("ING AEPS  Transaction ");
//                transProcessor = new Kotak_AEPS_TransactionProcessor(aepsForm);
                  transProcessor = new Kotak_AEPS_XML_TransactionProcessor(aepsForm);
            }
            else {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            }
            if (bcoBank.equalsIgnoreCase("SKO")){
                if(loanAccountNo!=null&&!("".equalsIgnoreCase(loanAccountNo))&&"00".equalsIgnoreCase(aepsForm.getStatus())){
                    Cashless_Transaction_Cashback_Algorithm algorithm=new Cashless_Transaction_Cashback_Algorithm();
                    aepsForm.setCashbackAmount(algorithm.getCashbackAmount(aepsForm.getTransId(), loanAccountNo));
                }
            }
            String respCode = aepsForm.getStatus();
            logger.info("Response Code:" + respCode);
            return mapping.findForward(RESPONSE);
        }//try
        catch (Exception err) {
            logger.info("err" + err.getMessage());
            logger.info("err" + err.getLocalizedMessage());
            aepsForm.setStatus("S5");
            aepsForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            try {
                logger.debug("Sessions in static before close:" + StaticClass.UIDMAP);
                StaticClass.UIDMAP.remove(srcAadhaarNo);
                logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }
            logger.info("Final Response Status:" + aepsForm.getStatus());
            logger.info("Final Response Reason:" + aepsForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
       public boolean isValidCustMobile_No(String custMobileNo) {
//        logger.info("fp:" + fp);
        if (custMobileNo == null || custMobileNo.length() < 10) {
            reason = "Invalid Customer Mobile No";
            return false;
        }
        return true;
    }

    public boolean isValidPidData(String pidData) {
//        logger.info("fp:" + fp);
        if (pidData == null) {
            reason = "Invalid Customer FingerPrintData";
            return false;
        }
        return true;
    }

    public boolean isValidLatitude(String latitude) {
//        logger.info("fp:" + fp);
        if (latitude == null) {
            reason = "Invalid Customer Latitude";
            return false;
        }
        return true;
    }

    public boolean isValidLongitude(String longitude) {
//        logger.info("fp:" + fp);
        if (longitude == null) {
            reason = "Invalid Customer Longitude";
            return false;
        }
        return true;
    }

    public boolean isValidIpAddress(String ipAddress) {
//        logger.info("fp:" + fp);
        if (ipAddress == null) {
            reason = "Invalid Customer IpAddress";
            return false;
        }
        return true;
    }

    public boolean isValidImeiMac(String imeiMac) {
//        logger.info("fp:" + fp);
        if (imeiMac == null) {
            reason = "Invalid Customer IMEI_MAC";
            return false;
        }
        return true;
    }

    public boolean isValidDeviceNo(String deviceNo) {
//        logger.info("fp:" + fp);
        if (deviceNo == null) {
            reason = "Invalid Customer DeviceNo";
            return false;
        }
        return true;
    }

    private boolean isValidAmount(String transAMT) {
          this.logger.info("validateAmount:" + transAMT);
        try {
            if (transAMT == null) {
                this.logger.info("Amount"+transAMT);
                reason = "Invalid Amount";
                return false;
            }
            int amt = Integer.valueOf(transAMT).intValue();
            this.logger.info("Amount"+amt);
            if (amt > 0) {
               this.logger.info("Amount"+amt);
                return true;
            }
            reason = "Invalid Amount";
            return false;
        } catch (Exception e) {
            this.logger.error(e.getMessage());
            this.reason = "Invalid Amount";
        }
        return false;
    }
}
