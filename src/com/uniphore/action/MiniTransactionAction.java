package com.uniphore.action;

import com.subk.dao.HibernateDAO;
import com.subk.util.FingerPrint;
import com.subk.validator.TransactionValidator;
import java.text.SimpleDateFormat;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.MiniTransactionForm;
import com.uniphore.forms.Outdial_form;
import com.uniphore.forms.Subscription_Form;
import com.uniphore.forms.TransactionDetailsForm;
//import com.uniphore.forms.RegistrationForm;
//import com.uniphore.forms.Response;
import com.uniphore.util.*;



import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.subk.dao.CheckInProcessDao;
import com.subk.validator.Arch2Validator;
import com.uniphore.base64Coder.Base64Coder;
import java.io.Serializable;
import java.util.HashMap;
import javax.servlet.RequestDispatcher;

/**
 *
 * @author Thaneswaran KC
 *
 */
public class MiniTransactionAction extends Action {
    // BcoAuth bcoAuth=null;
    // BcoAuth bcoAuth1=null;
    // BcoAuth bcoAuth2=null;

    // FormEntity fe=new FormEntity();
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        String bankName = null;
        String stanBanKID = null;
        String custransMobile = null;
        long TransIDtransdetails = 0;
        long transBcoID = 0;
        // long stan=0;
        String empID = null;

//changes done by chenna uccid control
        long TransID = 0;
        boolean isThere;

        logger = log.getLogger(MiniTransactionAction.class);
        MessageResources messageResources = getResources(request);
        logger.info(messageResources.getMessage("login.serviceType"));
        logger.info("#######################MINI Statement#######################");
        logger = log.getLogger(MiniTransactionAction.class);


        BCOLoginForm loginForm = null;
        BCOLoginForm course = null;

        MiniTransactionForm balTransForm = null;
        MiniTransactionForm balTranscourse = null;
        String BalRes = "0000";
        int Moblen = 0;
        int Pinlen = 0;
        int CusMoblen = 0;
        int cusPinlen = 0;
        String serviceType = null;
        String urlPassword = null;
        String urlUserName = null;
        String urlAuthKey = null;
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobileNo = null;
        String staffMobile = null;
        String staffPin = null;
        String srcCUSMob = null;
        String srcCUSPIN = null;
        String dstCUSMob = null;
        //   String authType = null;
        // String isDummy = null;
        String transAMT = null;
        String channel = null;
        balTranscourse = (MiniTransactionForm) form;
        // balTransForm = (BalTransactionForm) form;
        balTransForm = (MiniTransactionForm) form;
        Subscription_Form sf = new Subscription_Form();
        serviceType = balTransForm.getServiceType();
        logger.info("serviceType :" + serviceType);
        // decrpt

        MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
        // logger.info("service encr-->"+mes.encoder(serviceType));
        // logger.info("service decr-->>"+mes.decoder(MasterEncoderDecoder.encoder(serviceType)));
        if (balTransForm.getServiceType() != null) {
            serviceType = mes.decoder(balTranscourse.getServiceType());
            balTranscourse.setServiceType(serviceType);
            logger.info("serviceType :" + serviceType);
        }

        logger.info("urlAuthKey :" + urlAuthKey);
        if (balTranscourse.getBcoMobile() != null) {
            bcoMobile = mes.decoder(balTranscourse.getBcoMobile());
            balTranscourse.setBcoMobile(bcoMobile);
            logger.info("bcoMobile :" + bcoMobile);
        }
        logger.info("bcoMobile :" + bcoMobile);
        if (balTranscourse.getBcoPin() != null) {
            bcoPin = mes.decoder(balTranscourse.getBcoPin());
            balTranscourse.setBcoPin(bcoPin);
//            logger.info("bcoPin :" + bcoPin);
        }
        // logger.info("bcoPin :"+bcoPin);
        balTranscourse.setCusMobileNo(null);
        if (balTranscourse.getCusMobileNo() != null) {
            cusMobileNo = mes.decoder(balTranscourse.getCusMobileNo());
        }
        balTranscourse.setCusMobileNo(cusMobileNo);
        logger.info("cusMobileNo :" + cusMobileNo);
        // logger.info("cusMobileNo :"+cusMobileNo);
        // logger.info("staffPin :"+staffPin);
        if (balTranscourse.getSrcCUSMob() != null) {
            srcCUSMob = mes.decoder(balTranscourse.getSrcCUSMob());
        }
        balTranscourse.setSrcCUSMob(srcCUSMob);
        logger.info("srcCUSMob :" + srcCUSMob);
        // logger.info("srcCUSMob :"+srcCUSMob);
        // ""channel="+balTranscourse.getChannel()+"";
        if (balTranscourse.getSrcCUSPIN() != null) {
            srcCUSPIN = mes.decoder(balTranscourse.getSrcCUSPIN());
        }
        balTranscourse.setSrcCUSPIN(srcCUSPIN);
//        logger.info("srcCUSPIN :" + srcCUSPIN);
        if (balTranscourse.getDstCUSMob() != null) {
            dstCUSMob = mes.decoder(balTranscourse.getDstCUSMob());
        }
        balTranscourse.setDstCUSMob(dstCUSMob);
        logger.info("dstCUSMob :" + dstCUSMob);
        /*
         if (balTranscourse.getAuthType() != null) {
         authType = mes.decoder(balTranscourse.getAuthType());
         }
         balTranscourse.setAuthType(authType);
         logger.info("authType :" + authType);
         */
        /*    if (balTranscourse.getIsDummy() != null) {
         isDummy = mes.decoder(balTranscourse.getIsDummy());
         }
         balTranscourse.setIsDummy(isDummy);
         logger.info("isDummy :" + isDummy);
         */
        if (balTranscourse.getChannel() != null) {
            channel = mes.decoder(balTranscourse.getChannel());
        }
        balTranscourse.setChannel(channel);
        logger.info("channel :" + channel);
        HibernateDAO hDao = new HibernateDAO();
        try {

            Moblen = balTransForm.getBcoMobile().length();
            Pinlen = balTransForm.getBcoPin().length();
            CusMoblen = balTransForm.getSrcCUSMob().length();
            cusPinlen = balTransForm.getSrcCUSPIN().length();
            logger.info("Input Receieved to WEB Service for Mini Statement");
            logger.info("ServiceType()" + balTransForm.getServiceType());
            logger.info("getBcoMobile()" + balTransForm.getBcoMobile());
//            logger.info("getBcoPin()" + balTransForm.getBcoPin());
            logger.info("getSrcCUSMob()" + balTransForm.getSrcCUSMob());
//            logger.info("getSrcCUSPIN()" + balTransForm.getSrcCUSPIN());
            logger.info("getAuthType()" + balTransForm.getAuthType());
            logger.info("getDstCUSMob()" + balTransForm.getDstCUSMob());
            logger.info("getTransAMT()" + balTransForm.getTransAMT());
            logger.info("getChannel()" + balTransForm.getChannel());
            if (balTransForm.getServiceType().equals("")
                    || balTransForm.getBcoMobile().equals("")
                    || balTransForm.getBcoPin().equals("")
                    || balTransForm.getSrcCUSMob().equals("")
                    || balTransForm.getSrcCUSPIN().equals("")
                    //  || balTransForm.getAuthType().equals("")
                    || balTransForm.getChannel().equals("")) {
                balTransForm.setBcoBank(balTransForm.getBcoBank());
                balTransForm.setBcoDistrict(balTransForm.getBcoDistrict());
                balTransForm.setBcoID(balTransForm.getBcoID());
                balTransForm.setBcoLocation(balTransForm.getBcoLocation());
                balTransForm.setBcoName(balTransForm.getBcoName());
                balTransForm.setBcoState(balTransForm.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("18");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message18"));
                logger.info("Parameter missing");
                logger.info("Reason :" + "18");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message18"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
            if (!balTransForm.getServiceType().equalsIgnoreCase("008")) {
                balTransForm.setBcoBank(balTranscourse.getBcoBank());
                balTransForm.setBcoDistrict(balTranscourse.getBcoDistrict());
                balTransForm.setBcoID(balTranscourse.getBcoID());
                balTransForm.setBcoLocation(balTranscourse.getBcoLocation());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoState(balTranscourse.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("10");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message10"));
                logger.info("Reason :" + "10");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message10"));
                logger.info("*****************END*****************");
                logger.info("Invalid service type");
                return mapping.findForward("Invalid");
            }
            if (Moblen != 10) {
                balTransForm.setBcoBank(balTranscourse.getBcoBank());
                balTransForm.setBcoDistrict(balTranscourse.getBcoDistrict());
                balTransForm.setBcoID(balTranscourse.getBcoID());
                balTransForm.setBcoLocation(balTranscourse.getBcoLocation());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoState(balTranscourse.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("03");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message03"));
                logger.info("BCO Mobile number should be 10 digit");
                logger.info("Reason :" + "03");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message03"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
            if (Pinlen != 4) {
                balTransForm.setBcoBank(balTranscourse.getBcoBank());
                balTransForm.setBcoDistrict(balTranscourse.getBcoDistrict());
                balTransForm.setBcoID(balTranscourse.getBcoID());
                balTransForm.setBcoLocation(balTranscourse.getBcoLocation());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoState(balTranscourse.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("04");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message04"));
                logger.info(" BCOPIN should be 4 digit");
                logger.info("Reason :" + "04");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message04"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
            if (CusMoblen != 10) {
                balTransForm.setBcoBank(balTranscourse.getBcoBank());
                balTransForm.setBcoDistrict(balTranscourse.getBcoDistrict());
                balTransForm.setBcoID(balTranscourse.getBcoID());
                balTransForm.setBcoLocation(balTranscourse.getBcoLocation());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoState(balTranscourse.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("03");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message03c"));
                logger.info(" CUS Mobile number should be 10 digit");
                logger.info("Reason :" + "03");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message30c"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
            if (cusPinlen != 4) {
                balTransForm.setBcoBank(balTranscourse.getBcoBank());
                balTransForm.setBcoDistrict(balTranscourse.getBcoDistrict());
                balTransForm.setBcoID(balTranscourse.getBcoID());
                balTransForm.setBcoLocation(balTranscourse.getBcoLocation());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoState(balTranscourse.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("04");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message04c"));
                logger.info(" CUS PIN should be 4 digit");
                logger.info("Reason :" + "04c");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message04c"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
          
            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;

            myEncryptor = new TripleDES(key);

            String secretpin = null;
            secretpin = myEncryptor.encrypt(balTransForm.getBcoPin());
            String id = balTranscourse.getBcoMobile();

            course = new BCOLoginForm();
            // loginForm = (BCOLoginForm) form;
            try {
                course = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, id);
                empID = course.getEmpID();
              
            } catch (Exception errcus) {
                logger.info("ERROR :: " + errcus);

                balTransForm.setBcoReason("07");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message07"));
                logger.info("Reason :" + "07");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }



//            if ("CLAB".equalsIgnoreCase(course.getBcoBank())) {
//                String para = "serviceType=" + serviceType + "&" + "bcoMobile=" + bcoMobile + "&" + "bcoPin=" + bcoPin + "&" + "srcCUSMob=" + srcCUSMob + "&" + "srcCUSPIN=" + srcCUSPIN + "&" + "dstCUSMob=" + "0" + "&" + "authType=" + "FP" + "&" + "transAMT=" + transAMT + "&" + "channel=" + channel + " &fingerPrint=" + balTranscourse.getFingerPrint();
//                RequestDispatcher rd = request.getRequestDispatcher("/ClabMini.do?" + para + "");
//                rd.forward(request, response);
//                return mapping.findForward("");
//            }
            
            
             if (Arch2Validator.isArch2Bank(course.getBcoBank())) {
                String para = "serviceType=" + serviceType + "&" + "bcoMobile=" + bcoMobile + "&" + "bcoPin=" + bcoPin + "&" + "srcCUSMob=" + srcCUSMob + "&" + "srcCUSPIN=" + srcCUSPIN + "&" + "dstCUSMob=" + "0" + "&" + "authType=" + "FP" + "&" + "transAMT=" + transAMT + "&" + "channel=" + channel + " &fingerPrint=" + balTranscourse.getFingerPrint();
                RequestDispatcher rd = request.getRequestDispatcher("/Arch2Mini.do?" + para + "");
                rd.forward(request, response);
                return mapping.findForward("");
            }



            if (id.trim() == null || course.equals("") || course == null
                    || course.equals(null)) {
                balTransForm.setBcoBank(course.getBcoBank());
                balTransForm.setBcoDistrict(course.getBcoDistrict());
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoLocation(course.getBcoLocation());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoState(course.getBcoState());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoReason("07");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message07"));
                logger.info("No customer/BCO record found");
                logger.info("Reason :" + "07");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }

            if (course.getBcoStatus().equalsIgnoreCase("InActive")
                    || course.getBcoStatus().equalsIgnoreCase("")
                    || course.getBcoStatus() == null) {
                balTransForm.setBcoBank(course.getBcoBank());
                balTransForm.setBcoDistrict(course.getBcoDistrict());
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoLocation(course.getBcoLocation());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoState(course.getBcoState());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoReason("14");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message14"));
                logger.info("BCO is InActive");
                logger.info("Reason :" + "14");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message14"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }

            /*
             * //check bco VPP if
             * (course.getBcoStatus().equalsIgnoreCase("Active") &&
             * balTranscourse.getAuthType().equalsIgnoreCase("VB")) {
             * balTransForm.setBcoBank(course.getBcoBank());
             * balTransForm.setBcoDistrict(course.getBcoDistrict());
             * balTransForm.setBcoID(course.getBcoID());
             * balTransForm.setBcoLocation(course.getBcoLocation());
             * balTransForm.setBcoName(course.getBcoName());
             * balTransForm.setBcoState(course.getBcoState());
             * balTransForm.setBcoName(course.getBcoName());
             * 
             * try { session = ConnectionManager.getCheckHBSession(session,
             * application_name); sf = (Subscription_Form) session.load(
             * Subscription_Form.class, balTransForm.getBcoMobile());
             * 
             * if (sf.getIsReg() != 1) { balTransForm.setBcoReason("17");
             * balTransForm.setBcoDesp(messageResources
             * .getMessage("error.mini.message17"));
             * logger.info("BCO Vpp dont done-check Subscription table"); return
             * mapping.findForward("Invalid"); }
             * 
             * } catch (Exception errsf) { balTransForm.setBcoReason("17");
             * balTransForm.setBcoDesp(messageResources
             * .getMessage("error.mini.message17"));
             * logger.info("BCO Vpp dont done-check Subscription table");
             * logger.info("Reason :" + "17"); logger.info("DESP :" +
             * messageResources .getMessage("error.mini.message17"));
             * logger.info("*****************END*****************"); return
             * mapping.findForward("Invalid");
             * 
             * }
             * 
             * 
             * }
             */

            if (course.getBcoMobile() != null && Moblen >= 10 && Pinlen >= 4
                    && course.getBcoStatus().equalsIgnoreCase("Active")
                    && course.getBcoPin().equals(secretpin)) {
                balTransForm.setBcoBank(course.getBcoBank());
                balTransForm.setBcoDistrict(course.getBcoDistrict());
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoLocation(course.getBcoLocation());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoState(course.getBcoState());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoReason("00");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message00"));
                logger.info("EMPTY");

            } else {
                balTransForm.setBcoBank(course.getBcoBank());
                balTransForm.setBcoDistrict(course.getBcoDistrict());
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoLocation(course.getBcoLocation());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoState(course.getBcoState());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoReason("02");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message02"));
                logger.info("BCO Authentication Failed");
                logger.info("Reason :" + "02");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message02"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }

            // cus validatuion

            String Cussecretpin = null;
            Cussecretpin = myEncryptor.encrypt(balTransForm.getSrcCUSPIN());
            // logger.info(secretpin);
//            logger.info(" cus Input PIN :" + balTransForm.getSrcCUSPIN());
//            logger.info(" cus Convert Input PIN :" + Cussecretpin);
            String idCusMob1 = balTransForm.getSrcCUSMob();
            Customer_DetailsActionForm cuscourse = new Customer_DetailsActionForm();
            try {

                cuscourse = (Customer_DetailsActionForm) hDao.loadObject(
                        Customer_DetailsActionForm.class,
                        balTransForm.getSrcCUSMob());
            } catch (Exception e) {
                logger.info("ERROR :: " + e);

                balTransForm.setBcoReason("07");
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message07"));
                logger.info("Reason :" + "07");
                logger.info("DESP :"
                        + messageResources.getMessage("error.mini.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");

            }
            TransactionValidator validations = new TransactionValidator();
            HashMap cusValidationHM = validations.validateCustomerProfile(balTransForm.getSrcCUSMob(), bcoMobile);
            logger.info("Validation response of customer profile:" + cusValidationHM);
            String cusVStatus = String.valueOf(cusValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(cusVStatus)) {
                balTransForm.setBcoReason(cusVStatus);
                balTransForm.setBcoDesp(String.valueOf(cusValidationHM.get("REASON")));
                return mapping.findForward("Invalid");
            }



            if (!validations.isTransAllowed(balTransForm.getSrcCUSMob(), serviceType)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward("Invalid");
            }


            /*        if (!cuscourse.getBankAssociated().equalsIgnoreCase(
             balTransForm.getBcoBank())) {
             logger.info("Invalid Bankergergrtghrthrth");
             balTransForm.setBcoBank(course.getBcoBank());
             balTransForm.setBcoDistrict(course.getBcoDistrict());
             balTransForm.setBcoID(course.getBcoID());
             balTransForm.setBcoLocation(course.getBcoLocation());
             balTransForm.setBcoName(course.getBcoName());
             balTransForm.setBcoState(course.getBcoState());
             balTransForm.setBcoName(course.getBcoName());
             balTransForm.setBcoReason("13");
             balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message13"));
             logger.info("Invalid Bank");
             logger.info("Reason :" + "13");
             logger.info("DESP :"
             + messageResources.getMessage("error.mini.message13"));
             logger.info("*****************END*****************");
             return mapping.findForward("Invalid");

             }
         
             if (cuscourse.getStatus().equalsIgnoreCase("InActive")
             || cuscourse.getStatus().equalsIgnoreCase("")
             || cuscourse.getStatus() == null) {
             balTransForm.setBcoBank(cuscourse.getBankAssociated());

             balTransForm.setBcoReason("15");
             balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message15"));
             logger.info("CUS is InActive");
             logger.info("Reason :" + "15");
             logger.info("DESP :"
             + messageResources.getMessage("error.mini.message15"));
             logger.info("*****************END*****************");
             return mapping.findForward("Invalid");
             }

            
            
            
            
            
            
             //Check  whether that customer's FP is registered or not. By Ramakrishna
             if ("NO".equalsIgnoreCase(cuscourse.getIsFPCaptured())) {
             balTranscourse.setBcoReason("S1");
             balTranscourse.setBcoDesp("Customer FP is not registered");
             logger.info("invalid_customer_FPnotRegistered");
             logger.info("*****************END*****************");
             return mapping.findForward("invalid_customer_notRegisteredFP");
             }

             */


            //Code to check whether this service is up or down. By Ramakrishna
    /*        try {
             Statement stmt = con.createStatement();
             String transactionDatetime = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
             String checkServiceDown = "select *from servicedown_details where service_ref='" + serviceType + "' and from_date<='" + transactionDatetime + "' and to_date>='" + transactionDatetime + "' and Bank_Name='" + course.getBcoBank() + "'";
             logger.info("Query to check service:" + checkServiceDown);
             ResultSet downDetails_RS = stmt.executeQuery(checkServiceDown);
             while (downDetails_RS.next()) {
             String reason = downDetails_RS.getString("Reason");
             balTranscourse.setBcoReason("S1");
             balTranscourse.setBcoDesp(reason);
             logger.info("Service_Down:" + reason);
             logger.info("*****************END*****************");
             return mapping.findForward("Service_Down");
             }
             } catch (Exception e) {
             e.printStackTrace();
             logger.error("Unable to get service down details:" + e.getMessage());
             }
             */
            if (!validations.isServiceUp(serviceType, course.getBcoBank())) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                logger.info("Service_Down:" + validations.getReason());
                return mapping.findForward("Service_Down");
            }








            //Code to validate Customer FP. Ramakrishna
            //START
            FingerPrint fpObj = new FingerPrint(logger);
            if (!"RB".equalsIgnoreCase(cuscourse.getBankAssociated())) {

                if (!validations.isValidFP(srcCUSMob, Base64Coder.decodeString(balTranscourse.getFingerPrint()))) {
                    balTranscourse.setBcoReason("S5");
                    balTranscourse.setBcoDesp(validations.getReason());
                    logger.info(validations.getReason());
                    logger.info("*****************END*****************");
                    return mapping.findForward("fp_mismatch");
                }

            } else {
                //RB fp validation request
                String rbFP_Server_Url = messageResources.getMessage("RB_BIOMETRIC_URL");
                HashMap isValidHM = fpObj.sendFPtoRB(rbFP_Server_Url, srcCUSMob, balTranscourse.getFingerPrint(), "3");
                String responseCode = isValidHM.get("STATUS").toString();
                String reason = isValidHM.get("REASON").toString();
                if (!responseCode.equalsIgnoreCase("00")) {
                    balTranscourse.setBcoReason(responseCode);
                    balTranscourse.setBcoDesp(reason);
                    logger.info(reason);
                    logger.info("*****************END*****************");
                    return mapping.findForward("fp_mismatch");
                }

            }














            /*
             * // customer VPP check if
             * (cuscourse.getStatus().equalsIgnoreCase("Active") &&
             * balTranscourse.getAuthType().equalsIgnoreCase("VB")) {
             * balTransForm.setBcoBank(cuscourse.getBankAssociated()); try {
             * session = ConnectionManager.getCheckHBSession(session,
             * application_name); sf = (Subscription_Form) session
             * .load(Subscription_Form.class, cuscourse.getCusMobileNo());
             * 
             * if (sf.getIsReg() != 1) {
             * 
             * balTransForm.setBcoReason("17");
             * balTransForm.setBcoDesp(messageResources
             * .getMessage("error.mini.message17"));
             * logger.info("CUS Vpp dont done-check Subscription table");
             * logger.info("Reason :" + "17"); logger.info("DESP :" +
             * messageResources .getMessage("error.mini.message17"));
             * logger.info("*****************END*****************"); return
             * mapping.findForward("Invalid");
             * 
             * }
             * 
             * } catch (Exception errsf) { balTransForm.setBcoReason("17");
             * balTransForm.setBcoDesp(messageResources
             * .getMessage("error.mini.message17"));
             * logger.info("BCO Vpp dont done-check Subscription table");
             * logger.info("Reason :" + "17"); logger.info("DESP :" +
             * messageResources .getMessage("error.mini.message17"));
             * logger.info("*****************END*****************"); return
             * mapping.findForward("Invalid");
             * 
             * }
             * 
             * }
             */

            if (!cuscourse.getCusPin().equals(Cussecretpin)) {
                balTransForm.setBcoReason("S5");
                balTransForm.setBcoDesp("Invalid cusotmer Pin");
                logger.info("Invalid Customer PIN");
                logger.info("Reason :" + "10");
                logger.info("DESP :Invalid cusotmer Pin");
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }

            if (cuscourse.getCusMobileNo() != null && Moblen >= 10
                    && Pinlen >= 4
                    && cuscourse.getStatus().equalsIgnoreCase("Active")
                    && cuscourse.getCusPin().equals(Cussecretpin)) {
                balTransForm.setBcoBank(cuscourse.getBankAssociated());
                balTransForm.setBcoDistrict(course.getBcoDistrict());
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoLocation(course.getBcoLocation());
                balTransForm.setCusName(cuscourse.getCusName());

                // bcoAuth=new BcoAuth(application_name_bio);
                // create session
                // session = bcoAuth.getSession(application_name_bio);
                // Session sessionNvs ;
                // sessionNvs = bcoAuth.getSession(application_name_bio);
                // NVRBioMetric_Actionform nvrbio=new NVRBioMetric_Actionform();
                SimpleDateFormat formatter;
                java.util.Date today = new java.util.Date();
                formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");

                final String unique = formatter.format(new java.sql.Timestamp(
                        today.getTime()));
                logger.info(unique);
                balTransForm.setUcid(unique);
                // TransDatetime

                SimpleDateFormat transDatetime;
                java.util.Date today1 = new java.util.Date();
                transDatetime = new SimpleDateFormat("yyyyMMddHHmmss");

                final String uniquedateTime = transDatetime.format(new java.sql.Timestamp(today.getTime()));
                // logger.info(uniquedateTime);
                // logger.info(" unique :"+unique);
                logger.info("unique" + unique);
                String dateTime = uniquedateTime;
                String MMDDhhmmss = dateTime.substring(4, 14);
                String MMDD = MMDDhhmmss.substring(0, 4);
                String hhmmss = MMDDhhmmss.substring(4, 10);

                balTransForm.setTransType("008");
                balTransForm.setBcoState(course.getBcoState());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoReason("00");

                BalRes = "00";
                // check for inprocess

                String delayInprocess = messageResources.getMessage("check.delayInproces.message");
                logger.info("delayInprocess" + delayInprocess);
                long delayLong = Long.parseLong(delayInprocess);// In seconds
                CheckInProcessDao cp = new CheckInProcessDao();
                String inprocesThread = messageResources.getMessage("check.delayInproces.Thread");
                boolean TransCheck = cp.check(cuscourse.getCusMobileNo(),
                        delayLong, course.getBcoID(), inprocesThread);

                logger.info("TransCheck for In process" + TransCheck);
                if (TransCheck) {
                    balTransForm.setBcoReason("33");
                    balTransForm.setBcoDesp(messageResources.getMessage("check.delayInproces.message33"));
                    logger.info("Previous transaction is in progress .. Please try after sometime");
                    logger.info("Reason :" + "17");
                    logger.info("DESP :"
                            + messageResources.getMessage("check.delayInproces.message33"));
                    logger.info("*****************END*****************");
                    return mapping.findForward("Invalid");
                }
                // inprocess check end
                TransactionDetailsForm transdetailsForm = new TransactionDetailsForm();
                transdetailsForm.setTransType("008");// string
                transdetailsForm.setBcoID(course.getBcoID());// int
                logger.info(course.getBcoID());
                transdetailsForm.setTransAMT(balTransForm.getTransAMT());// int
                logger.info(balTransForm.getTransAMT());
                transdetailsForm.setTransDateTime(uniquedateTime);// string
                logger.info(uniquedateTime);
                transdetailsForm.setCapDateTime(uniquedateTime);// string
                logger.info(uniquedateTime);
                transdetailsForm.setTransStatus("InProcess");// string
                transdetailsForm.setEmpID(empID);
                // transdetailsForm.setTransStatus("FAIL");//string
                // logger.info(course.getBcoID());
                long uniqueint = Long.parseLong(unique);
                logger.info(uniqueint);
                transdetailsForm.setUcid(uniqueint);// int
                transdetailsForm.setBcoBank(course.getBcoBank());
                // logger.info(unique);
                // transdetailsForm.setBcoBank(course.getBcoBank());//string
                // logger.info(course.getBcoBank());
                transdetailsForm.setCusMob(cuscourse.getCusMobileNo());
                // logger.info(cuscourse.getCusMobileNo());
                transdetailsForm.setChannel(balTranscourse.getChannel());// string
                // transdetailsForm.setAuthType(authType);
                transdetailsForm.setAuthType("FP");
                // logger.info(balTranscourse.getChannel());
                // transdetailsForm.setProcessStatus(0);//int
                // //logger.info(course.getBcoID());
                //
                // logger.info(course.getBcoID());
                // transdetailsForm;
                // session1.save(transdetailsForm);
                // session1.flush();


                Serializable id1 = hDao.saveAndFlush(transdetailsForm);
                //  Serializable id = session_subk.getIdentifier(transactionForm);
                Long trans = (Long) id1;
                TransID = trans.longValue();
                System.out.println("TransID _----------" + TransID);
                System.out.println("id1 _----------" + id1);

                logger.info("Transaction details inserted");
                // /thanes outdail
                Outdial_form outdailForm = new Outdial_form();
                /*
                 * if(cuscourse.getDummy()==null) {
                 * balTransForm.setBcoReason("28");
                 * balTransForm.setBcoDesp(messageResources
                 * .getMessage("error.mini.message28"));
                 * logger.info("Reason :"+"28");
                 * logger.info("DESP :"+messageResources
                 * .getMessage("error.mini.message28"));
                 * logger.info("*****************END*****************");
                 * //logger.info("*****************END*****************");
                 * return mapping.findForward("Invalid");
                 * 
                 * }
                 */
                try {
                    /*  if (balTranscourse.getAuthType().equalsIgnoreCase("VB")) {
                     if (cuscourse.getDummy().trim().equalsIgnoreCase("no")
                     || cuscourse.getDummy().trim().equalsIgnoreCase("NO")) {
                     // outdailForm.setCallToMobilenumber(balTransForm.getSrcCUSMob());
                     outdailForm.setCallToMobilenumber(balTransForm.getSrcCUSMob());
                     outdailForm.setToMobilenumber(balTransForm.getBcoMobile());

                     logger.info("DUMMY "
                     + cuscourse.getDummy().equalsIgnoreCase(
                     "NO"));
                     logger.info("DUMMY in DB no "
                     + cuscourse.getDummy());
                          
                     } else {
                     logger.info("DUMMY in DB " + cuscourse.getDummy());
                     // outdailForm.setCallToMobilenumber(balTransForm.getSrcCUSMob());
                     // outdailForm.setToMobilenumber(balTransForm.getBcoMobile());
                     outdailForm.setCallToMobilenumber(balTransForm.getSrcCUSMob());
                     outdailForm.setToMobilenumber(balTransForm.getBcoMobile());

                          
                     }

                     }*/
                    // else {

                    if (cuscourse.getDummy().equalsIgnoreCase("NO")) {
                        outdailForm.setCallToMobilenumber(balTransForm.getSrcCUSMob());
                        logger.info("DUMMY "
                                + cuscourse.getDummy().equalsIgnoreCase(
                                "NO"));
                        logger.info("DUMMY in DB no "
                                + cuscourse.getDummy());
                        // return mapping.findForward("Invalid");

                    } else {
                        logger.info("DUMMY in DB " + cuscourse.getDummy());
                        outdailForm.setCallToMobilenumber(balTransForm.getSrcCUSMob());

                    }

                    // }
                } catch (Exception isdummy) {
                    cuscourse.setDummy("yes");
                    logger.info("DUMMY ERROR" + isdummy);
                }

                // request.setAttribute("ucid", "1212");
                HttpSession sessionvpp = request.getSession(true);
                sessionvpp.setAttribute("ucid", unique);
                // sessionvpp.setAttribute("authtype", balTransForm.getAuthType());
                sessionvpp.setAttribute("authtype", "FP");

                // response.sendRedirect("http://localhost:8081/SUBKTPGATEWAY/RefreshVPP.jsp?outDialUCID="+unique+"");
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoMobile(balTransForm.getBcoMobile());
                balTransForm.setTranID(uniquedateTime);
                balTransForm.setCusMobileNo(cuscourse.getCusMobileNo());
                balTransForm.setCusName(cuscourse.getCusName());
                balTransForm.setTransAMT(0);
                balTransForm.setTransType("008");
                balTransForm.setBcoBank(course.getBcoBank());
                balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message00"));
                balTransForm.setTransDateTime(uniquedateTime);

                // return mapping.findForward("refreshMiniVpp");
                // outdial tey
                try {
                    isThere = true;
                    /*  if (balTranscourse.getAuthType().equalsIgnoreCase("VB")) {
                      
                     try {
                     UCIDForm ufcourse = new UCIDForm();
                     session = ConnectionManager.getCheckHBSession(
                     session, application_name);
                     List studentResult = session.createQuery(
                     "from UCIDForm uf where UCID=" + unique
                     + "").list();
                     logger.info(studentResult.size() + ""
                     + studentResult.get(0));

                     for (int i = 0; i < studentResult.size(); i++) {
                     UCIDForm OB = (UCIDForm) studentResult.get(i);

                     TransIDtransdetails = OB.getTransID();
                     // stan = OB.getStan();

                     }
                     } catch (Exception errtransID) {
                     logger.info("*****************END*****************");
                     return mapping.findForward("Invalid");
                     }
                     System.out.println("uccid trans id "+TransIDtransdetails);
                     System.out.println("scope trans id "+TransID);
                     logger.info("uccid trans id "+TransIDtransdetails);
                     logger.info("scope trans id "+TransID);
                        
                        
                     // get language in scri table
                     // changes done by  chenna reddy on 09/03/2012 as per document.
                     if (!channel.equalsIgnoreCase("IVR")) {

                     outdailForm.setBcoPin(bcoPin);
                     outdailForm.setGetDummy(cuscourse.getDummy());

                     outdailForm.setUcid(Long.valueOf(unique));
                     outdailForm.setIsLocked(0);
                     outdailForm.setRetry(0);
                     outdailForm.setService("000");
                     outdailForm.setBcoMobileNumber(balTransForm.getBcoMobile());
                     outdailForm.setAmount(Integer.valueOf(balTransForm.getTransAMT()));
                     outdailForm.setAuthStatus(3);
                     // outdailForm.setTransOutID(TransIDtransdetails);
                     // outdailForm.setStanOutID(stan);
                     outdailForm.setOptOutLang(sf.getOptscrLang());
                     session = ConnectionManager.getCheckHBSession(session,
                     application_name);
                     session.save(outdailForm);
                     session.flush();
                     logger.info("INSERTed in outdials");
                     int a = 3;
                     Outdial_form odf = new Outdial_form();
                     while (isThere) {
                     // Thread.sleep(10000);

                     int threadsleep = Integer.parseInt(messageResources.getMessage("error.ThreadSleep.message"));
                     // Thread.sleep(10000);
                     Thread.sleep(threadsleep);
                     // bcoAuth2=new BcoAuth(application_name);
                     // Connection conn4=bcoAuth2.conn;
                     // Session sessionOUT =
                     // bcoAuth2.getSession(application_name);
                     Session sessionOUT = ConnectionManager.getHibernateSession(application_name);
                     // List outDail =
                     // sessionNvs.createQuery("from NVRBioMetric_Actionform biometicform where unique_id ='"+unique+"' and retCode is  not null and  vScore is not null and Trans_type='z'").list();
                     logger.info("unique" + unique);
                     // List outDail =
                     // session.createQuery("from Outdial_form odf where UCID ='"+unique+"' and Auth_Status <> 3 ").list();
                     List outDail = sessionOUT.createQuery(
                     "from Outdial_form odf where UCID ='"
                     + unique + "'  ").list();
                     // List outDail =
                     // session.createQuery("from Outdial_form odf where UCID ='"+unique+"'  ").list();
                     // Iterator it=outDail.iterator();WHERE (UCID =
                     // 20110410083643125) AND (Auth_Status = 3)
                     sessionOUT.flush();
                     logger.info("outDail" + outDail);
                     logger.info("outDail size" + outDail.size());
                     Outdial_form OB = null;
                     if (outDail != null) {
                     for (int i = 0; i < outDail.size(); i++) {
                     OB = (Outdial_form) outDail.get(i);
                     logger.info("mobile number"
                     + OB.getBcoMobileNumber());
                     logger.info("AMT" + OB.getAmount());
                     logger.info("Call to"
                     + OB.getCallToMobilenumber());
                     logger.info("ucid" + OB.getUcid());
                     logger.info("ucid" + OB.getUcid());
                     OB.setAuthStatus(OB.getAuthStatus());
                     logger.info("Auth Status"
                     + OB.getAuthStatus());

                     }

                     if (OB.getAuthStatus() == 2) {
                     logger.info("VPP Success");
                     isThere = false;
                     if (sessionOUT != null) {
                     ConnectionManager.closeHibernateSession(sessionOUT);
                     }
                     // sessionOUT.close();
                     sessionOUT = null;
                     logger.info("VPP SUCCESS");
                     return mapping.findForward("VB");
                     } else if (OB.getAuthStatus() == 1) {
                     logger.info("VPP Failed");
                     isThere = false;
                     if (sessionOUT != null) {
                     ConnectionManager.closeHibernateSession(sessionOUT);
                     }
                     String transID = String.valueOf(TransID);

                     balTransForm.setTranID(transID);
                     transdetailsForm.setTransStatus("FAIL");// string
                     session.save(transdetailsForm);
                     session.flush();
                     logger.info("VPP FAILED");
                     logger.info("*****************END*****************");
                     return mapping.findForward("MiniVBFailed");
                     } // check isLock
                     else {
                     logger.info("else VPP failed");

                     isThere = true;
                     sessionOUT.close();
                     sessionOUT = null;
                     // return mapping.findForward("VBFailed");
                     }

                     }// if
                     else {
                     isThere = true;
                     }
                     }// main while
                     } else {

                     logger.info("Channel is IVR");
                     isThere = false;
                     return mapping.findForward("VB");

                     }

                     }
                     */
                    //else {
                    return mapping.findForward("FP");
                    //  }

                } // out dial try
                catch (Exception e) {
                }
            }

            return mapping.findForward("Invalid");

        } // try
        catch (Exception ex) {
            // ExceptionManager.handleDAOException(this.getClass(), ex);

            logger.info("ERROR :: " + ex);
            logger.info("ERROR :" + ex);
            balTransForm.setBcoReason("07");
            balTransForm.setBcoDesp(messageResources.getMessage("error.mini.message07"));
            // return mapping.findForward("Invalid");
            logger.info("Reason :" + "07");
            logger.info("DESP :"
                    + messageResources.getMessage("error.mini.message07"));
            logger.info("*****************END*****************");
            return mapping.findForward("Invalid");

            // return mapping.findForward("Fail");
        } // catch
        finally {
            hDao.closeDBConnections();
        }

    }
}
