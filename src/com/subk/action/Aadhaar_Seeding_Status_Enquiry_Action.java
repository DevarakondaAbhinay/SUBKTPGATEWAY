/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.dao.AadhaarSeedingDao;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.TransactionDao;
import com.subk.encryption.AEPS_EncData;
import com.subk.form.Aadhaar_SeedingForm;
import com.subk.json.EKYC;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.util.SB_AEPS_AadhaarSeeding_Status_Enquiry_TransactionProcessor;
import com.subk.util.SB_AEPS_AadheerSeeding_TransactionProcessor;
import com.subk.util.SB_Aadhaar_Seeding_Status_Enquiry_eKYC_TransactionProcessor;
import com.subk.util.TransactionProcessor;
import com.subk.validator.AEPS_AadhaarSeeding_Validator;
import com.subk.validator.AEPS_Validator;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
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
 * @author Karthik
 */
public class Aadhaar_Seeding_Status_Enquiry_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
//    private Log log = new Log();
//    private Logger logger = log.getLogger(AEPS_Action.class);
    private Logger logger = Logger.getLogger(Aadhaar_Seeding_Status_Enquiry_Action.class);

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
        String bcoMobile = null;
        String bcoPin = null;
        String serviceType = null;
        String custAadhaarNo = null;
        String custName = null;
        String custAccountNo = null;
        String custBankID = null;

        String fingerPrint = null;
        String skey = null;
        String expDate = null;
        String hmac = null;
        String transDateTime = null;
        String posMode = null;
        PrintWriter out = null;

        logger.info("####################### Aadhaar Seeding Status Enquiry Bio #######################");

        Aadhaar_SeedingForm aepsForm = (Aadhaar_SeedingForm) form;
        TransactionDao tDao = null;
        try {
            out = response.getWriter();
            try {
                HashMap map = new ParseInputStream().parseByDom(request.getInputStream());
//                logger.info("Input Content:" + map);
                aepsForm.initializeParameters(map);
                bcoMobile = aepsForm.getBcoMobile();
                bcoPin = aepsForm.getBcoPin();
                serviceType = aepsForm.getServiceType();
                custAadhaarNo = aepsForm.getSrcAadhaarNo();
                custName = aepsForm.getCusName();
                custAccountNo = aepsForm.getAccount_No();
                custBankID = aepsForm.getCustBankId();

                skey = aepsForm.getSessionKey();
                fingerPrint = aepsForm.getFingerPrint();
                logger.info("fingerPrint" + fingerPrint);
                expDate = aepsForm.getPublicKeyExpDate();
                hmac = aepsForm.getHmac();
                transDateTime = aepsForm.getTransDatetime();
                posMode = aepsForm.getPosMode();

                logger.info("bcoMobile" + bcoMobile);
//                System.out.println("bcoPin" + bcoPin);
                logger.info("serviceType" + serviceType);
                logger.debug("custAadhaarNo" + custAadhaarNo);
                logger.info("custAadhaarNo" + custAadhaarNo);
                logger.info("custName" + custName);
                logger.info("custAccountNo" + custAccountNo);
                logger.info("custBankID" + custBankID);

//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                logger.info("hmac" + hmac);
                logger.info("transDateTime" + transDateTime);
//                System.out.println("fingerPrint:" + (fingerPrint));
                logger.info("posMode" + posMode);
                logger.info("mobileTye" + map.get("MOBILE_TYPE"));

//                if (map.get("MOBILE_TYPE") != null) {
//                    String build = Base64Coder.decodeString(map.get("MOBILE_TYPE").toString());
//                    if (build != null && build.equalsIgnoreCase("Nokia")) {
//                        AEPS_EncData encData = AEPS_EncData.getInstatnce();
//                        encData.encData(aepsForm);
//                    }
//                    skey = aepsForm.getSessionKey();
//                    fingerPrint = aepsForm.getFingerPrint();
//                    logger.info("fingerPrint" + fingerPrint);
//                    expDate = aepsForm.getPublicKeyExpDate();
//                    hmac = aepsForm.getHmac();
////                    transDateTime=aepsForm.getTransDatetime();
//                }
//                logger.info("skey" + skey);
                logger.info("expDate" + expDate);
//                logger.info("hmac" + hmac);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                aepsForm.setStatus("S5");
                aepsForm.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE);
            }

            if (bcoMobile == null || bcoMobile.equalsIgnoreCase("") || bcoPin == null || bcoPin.equalsIgnoreCase("") || serviceType == null || serviceType.equalsIgnoreCase("") || custAadhaarNo == null || custAadhaarNo.equalsIgnoreCase("")) {
                logger.info("********" + "abc" + "************");
                aepsForm.setStatus("S5");
                aepsForm.setReason("Pass all input parameters");
                return mapping.findForward(RESPONSE);
            }

            if (skey == null || skey.equalsIgnoreCase("") || hmac == null || hmac.equalsIgnoreCase("") || fingerPrint == null || fingerPrint.isEmpty() || fingerPrint.equalsIgnoreCase("") || expDate == null || expDate.equalsIgnoreCase("")) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Finger print data missing");
                return mapping.findForward(RESPONSE);
            }

            try {
                logger.info("Sessions in static:" + StaticClass.UIDMAP);
                if (StaticClass.UIDMAP.put(custAadhaarNo, aepsForm) != null) {
                    logger.info("Duplicate request");
                    Thread.sleep(30000);
                    aepsForm.setStatus("S5");
                    aepsForm.setReason("Transaction is in process");
                    StaticClass.UIDMAP.remove(custAadhaarNo);
                    return mapping.findForward(RESPONSE);
                }
            } catch (Exception e) {
                logger.equals("Exception while checking static table:" + e.getMessage());
            }

            if (serviceType == null) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Service Type Missing");
                return mapping.findForward(RESPONSE);
            } else if (!serviceType.equalsIgnoreCase(Constants.AADHAAR_SEEDING_STATUS_ENQUIRY)) {
                logger.info("Invalid service type");
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid Service Type");
                return mapping.findForward(RESPONSE);
            }

            TransactionValidator validator = new TransactionValidator();
            if (!validator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info("BCO authentiction failed");
                aepsForm.setStatus("S5");
                aepsForm.setReason(validator.getReason());
                return mapping.findForward(RESPONSE);
            }

            AEPS_Validator aepsValidator = new AEPS_AadhaarSeeding_Validator(aepsForm);

            if (!aepsValidator.isValidRequestDateTime(transDateTime)) {
                aepsForm.setStatus("S1");
                aepsForm.setReason(aepsValidator.getReason());
                return mapping.findForward(RESPONSE);
            }

//            DBHelper db = new DBHelper();
//            String bcoId = db.getBCO_Id(bcoMobile);
            tDao = new TransactionDao();
            String bcoId = String.valueOf(tDao.getBcoId(bcoMobile));

//            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
//            String dateTime = sdf.format(new Date());
//            aepsForm.setTransDatetime(dateTime);
            BCOTerminalDetailsDao terminalDao = new BCOTerminalDetailsDao();
            if (!terminalDao.loadTerminalDetails(Integer.valueOf(bcoId))) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Terminal details not mapped to BCO");
                return mapping.findForward(RESPONSE);

            }
            String terminalId = terminalDao.getTerminalId();
            logger.info("terminalId:" + terminalId);
            aepsForm.setTerminalId(terminalId);
            String terminalLoc = terminalDao.getTerminalLocation();
            logger.info("terminalLoc:" + terminalLoc);
            aepsForm.setTerminalLoc(terminalLoc);
//            String agentID = terminalDao.getAgentId();
//            logger.info("agentID:" + agentID);

            String stateId = terminalDao.getStateId();
            logger.info("stateId:" + stateId);
            aepsForm.setBcoState(stateId);
            String bcName = terminalDao.getBcName();
            logger.info("bcName:" + bcName);
            aepsForm.setBcoName(bcName);
            String bcoPinCode = terminalDao.getPincode();
            logger.info("bcoPinCode:" + bcoPinCode);
            aepsForm.setBcoPincode(bcoPinCode);

//            String bcoBank = new DBHelper().getBcoBank(bcoMobile);
            String bcoBank = tDao.getBCOBank(bcoMobile);

            TransactionProcessor transProcessor = null;
            if (bcoBank != null && bcoBank.equalsIgnoreCase("SB")) {
                logger.info("SB AEPS  Transaction ");
                transProcessor = new SB_AEPS_AadhaarSeeding_Status_Enquiry_TransactionProcessor(aepsForm);
            } else {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Invalid BCO bank");
                return mapping.findForward(RESPONSE);
            }

            String subkStatus = aepsForm.getSubk_status();

            logger.info("subkStatus:" + subkStatus);

            if (subkStatus == null || !subkStatus.equalsIgnoreCase("Success")) {
                String respCode = aepsForm.getStatus();
                logger.info("Response Code:" + respCode);
                return mapping.findForward(RESPONSE);
            }

            String ekycRrnNo = transProcessor.remarks;
            EKYC eKyc = new EKYC();
            String rrn=transProcessor.rrn;
            String communicationId = "SYB" + transProcessor.rrn;
            
            AadhaarSeedingDao dao = new AadhaarSeedingDao();
            boolean rslt = dao.saveSeedingStatusEnquiryDetails(custAadhaarNo, terminalId, communicationId,rrn);
//            boolean rslt = dao.saveSeedingDetails(bcoId, custAadhaarNo, custAccountNo, custBankID, custName, aepsForm.getTransDatetime(), ekycRrnNo);
            logger.info("DB updation status:" + rslt);
            if (!rslt) {
                aepsForm.setStatus("S5");
                aepsForm.setReason("Unable to store");
                return mapping.findForward(RESPONSE);
            }

//            aepsForm.setStatus("00");
//            aepsForm.setReason("Success");
//            return mapping.findForward(RESPONSE);
//            logger.info("Final Resp:" + aepsForm.getDesp());
            out.print(aepsForm.getDesp());
            return mapping.findForward("");

        } catch (Exception err) {
            logger.info("err" + err.getMessage());
            aepsForm.setStatus("S5");
            aepsForm.setReason("Unable to process");
            return mapping.findForward(RESPONSE);
        } finally {
            logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
            StaticClass.UIDMAP.remove(custAadhaarNo);
            logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            logger.info("Final Response Status:" + aepsForm.getStatus());
            logger.info("Final Response Reason:" + aepsForm.getReason());
            logger.info("*****************FINALLY -END*****************");

        }
    }
}
