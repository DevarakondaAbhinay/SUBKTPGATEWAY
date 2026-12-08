package com.uniphore.action;

import com.subk.dao.HibernateDAO;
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

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.subk.dao.CheckInProcessDao;
import com.subk.util.FingerPrint;
import com.subk.validator.Arch2Validator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.BalTransactionForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Outdial_form;
import com.uniphore.forms.StartBalTransactionForm;
import com.uniphore.forms.Subscription_Form;
import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.forms.UCIDForm;
import com.uniphore.util.TripleDES;
import java.io.Serializable;
import java.util.HashMap;
import javax.servlet.RequestDispatcher;

/**
 *
 * @author Thaneswaran KC vb
 */
public class BalTransactionAction extends Action {
    // BcoAuth bcoAuth=null;
    // BcoAuth bcoAuth1=null;
    // BcoAuth bcoAuth2=null;
    // BcoAuth bcoAuth3=null;

    // FormEntity fe=new FormEntity();
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        long TransID = 0;

        String empID = null;

        String serviceType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobileNo = null;
        String staffMobile = null;
        String staffPin = null;
        String srcCUSMob = null;
        String srcCUSPIN = null;
        String transAMT = null;
        String channel = null;
        String bankAssociated;
        MessageResources messageResources = getResources(request);
        // logger.info(messageResources.getMessage("login.serviceType"));

        logger = log.getLogger(BalTransactionAction.class);


        logger.info("#######################Balance Enquery#######################");


        BCOLoginForm loginForm = null;
        BCOLoginForm course = null;

        BalTransactionForm balTransForm = null;
        BalTransactionForm balTranscourse = null;
        String BalRes = "5555";
        int Moblen = 0;
        int Pinlen = 0;
        int CusMoblen = 0;
        int cusPinlen = 0;

        // decrpty

        balTranscourse = (BalTransactionForm) form;

        // decrpt

        MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();

        if (balTranscourse.getServiceType() != null) {
            serviceType = mes.decoder(balTranscourse.getServiceType());
            balTranscourse.setServiceType(serviceType);
        }

        if (balTranscourse.getBcoMobile() != null) {
            bcoMobile = mes.decoder(balTranscourse.getBcoMobile());
            balTranscourse.setBcoMobile(bcoMobile);
            logger.info("bcoMobile :" + bcoMobile);
        }
        // logger.info("bcoMobile :"+bcoMobile);
        if (balTranscourse.getBcoPin() != null) {
            bcoPin = mes.decoder(balTranscourse.getBcoPin());
            balTranscourse.setBcoPin(bcoPin);
//            logger.info("bcoPin :" + bcoPin);
        }
        logger.info("balTranscourse.getCusMobileNo() :"
                + balTranscourse.getCusMobileNo());
        balTranscourse.setCusMobileNo(null);
        if (balTranscourse.getCusMobileNo() != null) {
            cusMobileNo = mes.decoder(balTranscourse.getCusMobileNo());
            balTranscourse.setCusMobileNo(cusMobileNo);
            logger.info("cusMobileNo :" + cusMobileNo);
        }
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

        if (balTranscourse.getChannel() != null) {
            channel = mes.decoder(balTranscourse.getChannel());
        }
        balTranscourse.setChannel(channel);
        logger.info("channel :" + channel);
        // String srcCUSMob = mes.decoder(transGeneralForm.getSrcCUSMob());

        HibernateDAO hDao = new HibernateDAO();
        try {

            // balTransForm = (BalTransactionForm) form;
            balTransForm = (BalTransactionForm) form;
            StartBalTransactionForm stBalForm = new StartBalTransactionForm();
            Subscription_Form sf = new Subscription_Form();
            UCIDForm uf = new UCIDForm();
            Moblen = balTransForm.getBcoMobile().length();
            Pinlen = balTransForm.getBcoPin().length();
            CusMoblen = balTransForm.getSrcCUSMob().length();
            cusPinlen = balTransForm.getSrcCUSPIN().length();
            //
            logger.info("Input Received to WEB service-Balance");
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
                    //   || balTransForm.getAuthType().equals("")
                    || balTransForm.getChannel().equals("")) {
                balTransForm.setBcoBank(balTransForm.getBcoBank());
                balTransForm.setBcoDistrict(balTransForm.getBcoDistrict());
                balTransForm.setBcoID(balTransForm.getBcoID());
                balTransForm.setBcoLocation(balTransForm.getBcoLocation());
                balTransForm.setBcoName(balTransForm.getBcoName());
                balTransForm.setBcoState(balTransForm.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("18");
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message18"));
                // logger.info(balTransForm.setBcoReason("18");
                logger.info("Parameter missing");
                logger.info("Reason :" + "18");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message18"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
            if (!balTransForm.getServiceType().equalsIgnoreCase("005")) {
                balTransForm.setBcoBank(balTranscourse.getBcoBank());
                balTransForm.setBcoDistrict(balTranscourse.getBcoDistrict());
                balTransForm.setBcoID(balTranscourse.getBcoID());
                balTransForm.setBcoLocation(balTranscourse.getBcoLocation());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoState(balTranscourse.getBcoState());
                balTransForm.setBcoName(balTranscourse.getBcoName());
                balTransForm.setBcoReason("10");
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message10"));
                logger.info("Invalid service type");
                logger.info("Reason :" + "10");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message10"));
                logger.info("*****************END*****************");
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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message03"));
                logger.info("BCO Mobile number should be 10 digit");
                logger.info("Reason :" + "03");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message03"));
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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message04"));

                logger.info("BCO PIN should be 4 digit");
                logger.info("Reason :" + "04");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message04"));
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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message03c"));
                logger.info("CUS Mobile number should be 10 digit");
                logger.info("Reason :" + "03");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message03"));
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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message04c"));
                logger.info(" CUS PIN should be 4 digit");
                logger.info("Reason :" + "04");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message04"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }



            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;

            myEncryptor = new TripleDES(key);

            String secretpin = null;
            secretpin = myEncryptor.encrypt(balTransForm.getBcoPin());
            // logger.info(secretpin);
//            logger.info(" BCO Input PIN :" + balTransForm.getBcoPin());
//            logger.info(" BCO Convert Input PIN :" + secretpin);

            String id = balTranscourse.getBcoMobile();
            logger.info(" id :" + id);
            logger.info("ID" + id);

            course = new BCOLoginForm();
            // loginForm = (BCOLoginForm) form;
            try {

                course = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, id);
                empID = course.getEmpID();

            } catch (Exception err) {
                balTransForm.setBcoReason("07");
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.mini.message07"));

                logger.info(" error :" + err);
                logger.info("Reason :" + "07");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");

            }

//            if ("CLAB".equalsIgnoreCase(course.getBcoBank())) {
//                String para = "serviceType=" + serviceType + "&" + "bcoMobile=" + bcoMobile + "&" + "bcoPin=" + bcoPin + "&" + "srcCUSMob=" + srcCUSMob + "&" + "srcCUSPIN=" + srcCUSPIN + "&" + "dstCUSMob=" + "0" + "&" + "authType=" + "FP" + "&" + "transAMT=" + transAMT + "&" + "channel=" + channel + " &fingerPrint=" + balTranscourse.getFingerPrint();
//                RequestDispatcher rd = request.getRequestDispatcher("/ClabBalance.do?" + para + "");
//                rd.forward(request, response);
//                return mapping.findForward("");
//            }

            if (Arch2Validator.isArch2Bank(course.getBcoBank())) {
                String para = "serviceType=" + serviceType + "&" + "bcoMobile=" + bcoMobile + "&" + "bcoPin=" + bcoPin + "&" + "srcCUSMob=" + srcCUSMob + "&" + "srcCUSPIN=" + srcCUSPIN + "&" + "dstCUSMob=" + "0" + "&" + "authType=" + "FP" + "&" + "transAMT=" + transAMT + "&" + "channel=" + channel + " &fingerPrint=" + balTranscourse.getFingerPrint();
                RequestDispatcher rd = request.getRequestDispatcher("/Arch2Balance.do?" + para + "");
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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message07"));
                logger.info("No customer/BCO record found");
                logger.info("Reason :" + "07");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
            // else
            // {

            // check bugs
            logger.info("course.getBcoStatus()" + course.getBcoStatus());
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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message14"));
                logger.info("BCO is InActive");
                logger.info("Reason :" + "14");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message14"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }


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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message00"));
                // logger.info("*****************END*****************");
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
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message02"));
                logger.info("BCO Authentication Failed");
                logger.info("Reason :" + "02");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message02"));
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
                // thaneswaran

                cuscourse = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class,
                        balTransForm.getSrcCUSMob());
                bankAssociated = cuscourse.getBankAssociated();
                logger.info(" balTransForm.getSrcCUSMob() :"
                        + balTransForm.getSrcCUSMob());
            } catch (Exception errCus) {
                logger.error("ERROR :: " + errCus);

                balTransForm.setBcoReason("07");
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message07"));
                logger.info("Reason :" + "07");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");

            }

            TransactionValidator validations = new TransactionValidator();

            if (!validations.isValidBcoProfile(id, balTransForm.getBcoPin())) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward("Invalid");
            }



            if (!validations.isValidCustomerProfile(balTransForm.getSrcCUSMob(), srcCUSPIN)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward("Invalid");
            }

            if (!validations.isValidCustomerMapping(balTransForm.getSrcCUSMob(), bcoMobile)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward("Invalid");
            }


            if (!validations.isTransAllowed(balTransForm.getSrcCUSMob(), serviceType)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward("Invalid");
            }



            if (!validations.isServiceUp(serviceType, course.getBcoBank())) {
                balTranscourse.setBcoReason("S1");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward("Service_Down");

            }



            FingerPrint fpObj = new FingerPrint(logger);
            if (!"RB".equalsIgnoreCase(bankAssociated)) {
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

         



            if (cuscourse.getCusMobileNo() != null && Moblen >= 10
                    && Pinlen >= 4
                    && cuscourse.getStatus().equalsIgnoreCase("Active")
                    && cuscourse.getCusPin().equals(Cussecretpin)) {
                logger.info("input ok");
                balTransForm.setBcoBank(cuscourse.getBankAssociated());
                balTransForm.setBcoDistrict(course.getBcoDistrict());
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoLocation(course.getBcoLocation());
                balTransForm.setCusName(cuscourse.getCusName());

                // bcoAuth=new BcoAuth(application_name_bio);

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

                final String uniquedateTime = transDatetime
                        .format(new java.sql.Timestamp(today.getTime()));
                logger.info(uniquedateTime);
                logger.info(" unique :" + unique);

                String dateTime = uniquedateTime;
                String MMDDhhmmss = dateTime.substring(4, 14);
                String MMDD = MMDDhhmmss.substring(0, 4);
                String hhmmss = MMDDhhmmss.substring(4, 10);

                // nvrbio.setUniqueid(unique);
                // nvrbio.setUniqueid(unique);
                // nvrbio.setBiouserID(cuscourse.getCusMobileNo());
                // nvrbio.setBioTransType("Z");
                // sessionNvs.save(nvrbio);
                // sessionNvs.flush();
                balTransForm.setTransType("005");
                balTransForm.setBcoState(course.getBcoState());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoReason("00");

                BalRes = "00";

                // check for inprocess

                String delayInprocess = messageResources
                        .getMessage("check.delayInproces.message");
                logger.info("delayInprocess" + delayInprocess);
                long delayLong = Long.parseLong(delayInprocess);// In seconds
                CheckInProcessDao cp = new CheckInProcessDao();
                String inprocesThread = messageResources
                        .getMessage("check.delayInproces.Thread");
                boolean TransCheck = cp.check(cuscourse.getCusMobileNo(),
                        delayLong, course.getBcoID(), inprocesThread);
                logger.info("TransCheck for In process" + TransCheck);
                if (TransCheck) {
                    balTransForm.setBcoReason("33");
                    balTransForm.setBcoDesp(messageResources
                            .getMessage("check.delayInproces.message33"));
                    logger.info("Previous transaction is in progress .. Please try after sometime");
                    logger.info("Reason :" + "17");
                    logger.info("DESP :"
                            + messageResources
                            .getMessage("check.delayInproces.message33"));
                    logger.info("*****************END*****************");
                    return mapping.findForward("Invalid");
                }
                // inprocess check end

                TransactionDetailsForm transdetailsForm = new TransactionDetailsForm();
                transdetailsForm.setTransType("005");// string
                transdetailsForm.setBcoID(course.getBcoID());// int
                logger.info(course.getBcoID());
                transdetailsForm.setTransAMT(balTransForm.getTransAMT());// int
                logger.info(balTransForm.getTransAMT());
                transdetailsForm.setTransDateTime(uniquedateTime);// string
                logger.info(uniquedateTime);
                transdetailsForm.setCapDateTime(uniquedateTime);// string
                logger.info(uniquedateTime);
                transdetailsForm.setTransStatus("InProcess");// string
                // transdetailsForm.setTransStatus("FAIL");//string
                logger.info("005-SEND-Outdial-wait-Trans Request");
                // logger.info(course.getBcoID());
                long uniqueint = Long.parseLong(unique);
                logger.info(uniqueint);
                transdetailsForm.setUcid(uniqueint);// int
                transdetailsForm.setBcoBank(course.getBcoBank());
                // logger.info(unique);
                // transdetailsForm.setBcoBank(course.getBcoBank());//string
                logger.info(course.getBcoBank());
                transdetailsForm.setCusMob(cuscourse.getCusMobileNo());
                logger.info(cuscourse.getCusMobileNo());
                transdetailsForm.setChannel(balTranscourse.getChannel());// string
                // logger.info(balTranscourse.getChannel());
                // transdetailsForm.setProcessStatus(0);//int
                logger.info("BCO ID" + course.getBcoID());
                //  transdetailsForm.setAuthType(authType);
                transdetailsForm.setAuthType("FP");
                transdetailsForm.setEmpID(empID);



                Serializable id1 = hDao.saveAndFlush(transdetailsForm);
                //  Serializable id = session_subk.getIdentifier(transactionForm);
                Long trans = (Long) id1;
                TransID = trans.longValue();
                logger.info("TransID _----------" + TransID);
                System.out.println("id1 _----------" + id1);

                logger.info("Transaction details inserted");
                // /thanes outdail
                // logger.info("Tcuscourse.getDummy()"+cuscourse.getDummy());
                Outdial_form outdailForm = new Outdial_form();

                try {
                    if (cuscourse.getDummy().equalsIgnoreCase("NO")) {
                        outdailForm.setCallToMobilenumber(balTransForm
                                .getBcoMobile());

                        logger.info("DUMMY "
                                + cuscourse.getDummy().equalsIgnoreCase(
                                "NO"));
                        logger.info("DUMMY in DB no "
                                + cuscourse.getDummy());
                        // return mapping.findForward("Invalid");

                    } else {
                        logger.info("DUMMY in DB " + cuscourse.getDummy());
                        outdailForm.setCallToMobilenumber(balTransForm
                                .getBcoMobile());

                    }
                }// try
                catch (Exception iddummyerr) {
                    cuscourse.setDummy("YES");
                    logger.info("DUMMY error " + iddummyerr);
                }
                HttpSession sessionvpp = request.getSession(true);
                sessionvpp.setAttribute("ucid", unique);
                //sessionvpp.setAttribute("authtype",balTranscourse.getAuthType());
                sessionvpp.setAttribute("authtype", "FP");
                //  sessionvpp.setAttribute("serviceType",serviceType);
                // response.sendRedirect("http://localhost:8081/SUBKTPGATEWAY/RefreshVPP.jsp?outDialUCID="+unique+"");
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoMobile(balTransForm.getBcoMobile());
                balTransForm.setTranID(uniquedateTime);
                balTransForm.setCusMobileNo(cuscourse.getCusMobileNo());
                balTransForm.setCusName(cuscourse.getCusName());
                balTransForm.setTransAMT(0);
                balTransForm.setTransType("005");
                balTransForm.setBcoBank(course.getBcoBank());
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message00"));
                balTransForm.setTransDateTime(uniquedateTime);
                // logger.info("Send to refresh");
                // outdial
                try {
                    return mapping.findForward("FP");
                } // outdails try
                catch (Exception e) {
                    balTransForm.setBcoReason("111");
                    balTransForm.setBcoDesp(messageResources
                            .getMessage("error.balance.message111"));
                    logger.info("eeeeeee" + e);
                    e.printStackTrace();
                    logger.info("ERROR" + e);
                    logger.info("Reason :" + "111");
                    logger.info("DESP :"
                            + messageResources
                            .getMessage("error.balance.message111"));
                    logger.info("*****************END*****************");
                    return mapping.findForward("Invalid");
                    // TODO: handle exception
                }

            } else {
                balTransForm.setBcoBank(course.getBcoBank());
                balTransForm.setBcoDistrict(course.getBcoDistrict());
                balTransForm.setBcoID(course.getBcoID());
                balTransForm.setBcoLocation(course.getBcoLocation());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoState(course.getBcoState());
                balTransForm.setBcoName(course.getBcoName());
                balTransForm.setBcoReason("02");
                balTransForm.setBcoDesp(messageResources
                        .getMessage("error.balance.message02c"));
                logger.info("CUS Authentication Failed");
                logger.info("Reason :" + "02");
                logger.info("DESP :"
                        + messageResources
                        .getMessage("error.balance.message02c"));
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }

        } // try
        catch (Exception ex) {

            logger.error("ERROR :: " + ex);
            ex.printStackTrace();

            balTransForm.setBcoReason("07");
            balTransForm.setBcoDesp(messageResources
                    .getMessage("error.balance.message07"));
            logger.info("Reason :" + "07");
            logger.info("DESP :"
                    + messageResources.getMessage("error.balance.message07"));
            logger.info("*****************END*****************");
            return mapping.findForward("Invalid");

        } // catch
        finally {
            hDao.closeDBConnections();
            logger.info("Final Status:" + balTranscourse.getBcoStatus());
            logger.info("Final Reason:" + balTranscourse.getBcoReason());
            logger.info("*****************END*****************");

        }// finally

    }
}
