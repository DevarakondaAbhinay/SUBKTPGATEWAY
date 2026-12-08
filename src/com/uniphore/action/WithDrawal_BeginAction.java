package com.uniphore.action;

import com.subk.action.Arch2WithDrawalAction;
import com.subk.action.EBT_Action;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.subk.util.FingerPrint;
import com.subk.validator.EbtValidator;
import com.subk.validator.TransactionValidator;
import java.text.SimpleDateFormat;
import com.uniphore.forms.ErrorUCIDFormTrans;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.subk.validator.Arch2Validator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Subscription_Form;
import com.uniphore.forms.WithDrawalForm;
import com.uniphore.forms.Outdial_form;

import com.uniphore.forms.TransactionDetailsForm;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.struts.util.MessageResources;

public class WithDrawal_BeginAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    public static final String FAIL_RESPONSE = "TRANSACTION_FAILED";
    // private String customer_name;

    // public LinkedList data=new LinkedList();
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        boolean isThere;
        String AccountNumber = "";
        String CusomerID = "";
        String NUID = "";
        String Bank_custid = "";
        String Customer_mobile = "";
        long TransID = 0;
        String customer_name = "";
        String serviceProvider;
        SimpleDateFormat formatter;
        SimpleDateFormat formatter1;
        String Customer_address = "";

        int transAmtI;
        float currentFloat, allowFloat, depAmount;
        float depositAmount;

        //String authType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String destinationCusMobile = null;
        //   String isDummy = null;
        String serviceType = null;
        String sourceCusMobile = null;
        String transAmount = null;
        String sourceCusPIN = null;
        int BCOID;
        // prizemoney, serviceChkFlag added for lottery
        int prizeMoney = 0;
        boolean serviceChkFlag = false;

        String pin = null;
        BCOLoginForm bco;
        String empID = null;
        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();

        try {

            logger = log.getLogger(WithDrawal_BeginAction.class);
            logger.info("#######################CASH WITHDRAWLS#######################");
            String source;
            TransactionDetailsForm transactionForm = new TransactionDetailsForm();
            Outdial_form outdailForm = new Outdial_form();
            java.util.Date today = new java.util.Date();
            formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            WithDrawalForm withDrawalForm = (WithDrawalForm) form;
            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            if (withDrawalForm.getServiceType() != null) {
                serviceType = mes.decoder(withDrawalForm.getServiceType());
                withDrawalForm.setServiceType(serviceType);
                logger.info("ServiceType:" + serviceType);
            }
            if (withDrawalForm.getBcoMobile() != null) {
                bcoMobile = mes.decoder(withDrawalForm.getBcoMobile());
                withDrawalForm.setBcoMobile(bcoMobile);
                logger.info("bcoMobile :" + bcoMobile);
            }
            logger.info("bcoMobile :" + bcoMobile);
            if (withDrawalForm.getBcoPin() != null) {
                bcoPin = mes.decoder(withDrawalForm.getBcoPin());
                withDrawalForm.setBcoPin(bcoPin);
//                logger.info("bcoPin :" + bcoPin);
            }
            if (withDrawalForm.getSrcCUSMob() != null) {
                sourceCusMobile = mes.decoder(withDrawalForm.getSrcCUSMob());
                withDrawalForm.setSrcCUSMob(sourceCusMobile);
                logger.info("srcCUSMob :" + sourceCusMobile);
            }
            String srcCUSPIN = null;
            if (withDrawalForm.getSrcCUSPIN() != null) {
                srcCUSPIN = mes.decoder(withDrawalForm.getSrcCUSPIN());
            }
            withDrawalForm.setSrcCUSPIN(srcCUSPIN);
//            logger.info("srcCUSPIN :" + srcCUSPIN);
            if (withDrawalForm.getDstCUSMob() != null) {
                destinationCusMobile = mes.decoder(withDrawalForm.getDstCUSMob());
            }
            withDrawalForm.setDstCUSMob(destinationCusMobile);
            logger.info("dstCUSMob :" + destinationCusMobile);
            withDrawalForm.setAuthType("FP");
            withDrawalForm.setIsDummy("Y");
            if (withDrawalForm.getTransAMT() != null) {
                transAmount = mes.decoder(withDrawalForm.getTransAMT());
            }
            withDrawalForm.setTransAMT(transAmount);
            if (withDrawalForm.getChannel() != null) {
                channel = mes.decoder(withDrawalForm.getChannel());
            }
            withDrawalForm.setChannel(channel);
            logger.info("channel :" + channel);
            bcoMobile = withDrawalForm.getBcoMobile();
            bcoPin = withDrawalForm.getBcoPin();
            channel = withDrawalForm.getChannel();
            destinationCusMobile = withDrawalForm.getDstCUSMob();
            serviceType = withDrawalForm.getServiceType();
            sourceCusMobile = withDrawalForm.getSrcCUSMob();
            transAmount = withDrawalForm.getTransAMT();
            sourceCusPIN = withDrawalForm.getSrcCUSPIN();
            transAmtI = Integer.valueOf(transAmount);
            int bcoMobileLength = bcoMobile.length();
            int sourceCusMobileLength = sourceCusMobile.length();
            int sourceCusPINLength = sourceCusPIN.length();
            int bcoPinLength = bcoPin.length();


            logger.info("bcoMobile" + bcoMobile);
//            logger.info("bcoPin" + bcoPin);
            logger.info("channel" + channel);
            logger.info("destinationCusMobile" + destinationCusMobile);
            logger.info("serviceType" + serviceType);
            logger.info("sourceCusMobile" + sourceCusMobile);
            logger.info("transAmount" + transAmount);
//            logger.info("sourceCusPIN" + sourceCusPIN);



            try {
                bco = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
                BCOID = bco.getBcoID();
                empID = bco.getEmpID();
                serviceProvider = bco.getBcoBank();
            } catch (Exception e) {
                logger.info("invalid_bcoMobile RECORDS:" + e.getMessage());
                return mapping.findForward("invalid_bcoMobile");
            }

            TransactionValidator tValidator = new TransactionValidator();
            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason(tValidator.getReason());
                return mapping.findForward(FAIL_RESPONSE);
            }




            if (Arch2Validator.isArch2Bank(serviceProvider)) {
                Arch2WithDrawalAction nda = new Arch2WithDrawalAction();
                return nda.execute(mapping, form, request, response);
            }




            //Code to check EBT service
            try {
                EbtValidator ebtValidator = new EbtValidator();
                if (ebtValidator.isEbtEnabledCustomer(sourceCusMobile) && ebtValidator.isCustomerHaveEbtAmt(sourceCusMobile)) {
                    EBT_Action ebtAction = new EBT_Action();
                    ActionForward forward = ebtAction.execute(mapping, form, request, response);
                    logger.info("EBT response forward:" + forward);
                    return forward;
                }
            } catch (Exception e) {
                logger.error("Ex while checking EBT:" + e.getMessage());
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason("Unable to check EBT");
                return mapping.findForward(FAIL_RESPONSE);
            }

            depositAmount = Float.parseFloat(transAmount);



            final String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            Customer_DetailsActionForm cdaf = new Customer_DetailsActionForm();
            String bankAssociated;
            String dummy;
            int customer_id;
            String cpin;
            try {
                cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, sourceCusMobile);
                customer_name = cdaf.getCusName();
                cpin = cdaf.getCusPin();
                bankAssociated = cdaf.getBankAssociated();
                dummy = cdaf.getDummy();
                customer_id = cdaf.getCustomerID();

            } catch (Exception e) {
                logger.info("invalid_customer");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_customer");
            }

            if (!tValidator.isValidCustomerProfile(sourceCusMobile, sourceCusPIN)) {
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason(tValidator.getReason());
                return mapping.findForward(FAIL_RESPONSE);
            }

            if (!tValidator.isValidCustomerMapping(sourceCusMobile, bcoMobile)) {
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason(tValidator.getReason());
                return mapping.findForward(FAIL_RESPONSE);
            }

            if (!tValidator.isBcoHaveValidFloat(BCOID, depositAmount, Constants.INC_FLOAT_FLAG)) {
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason(tValidator.getReason());
                return mapping.findForward(FAIL_RESPONSE);
            }
            //Code to check whether this service is up or down. By Ramakrishna
            if (!tValidator.isServiceUp(serviceType, serviceProvider)) {
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason(tValidator.getReason());
                return mapping.findForward(FAIL_RESPONSE);
            }


//            if (!tValidator.isValidFP(sourceCusMobile, Base64Coder.decodeString(withDrawalForm.getFingerPrint()))) {
//                withDrawalForm.setReason("S5");
//                withDrawalForm.setReason(tValidator.getReason());
//                logger.info(tValidator.getReason());
//                logger.info("*****************END*****************");
//                return mapping.findForward("fp_mismatch");
//            }


            MessageResources messageResources = getResources(request);

            FingerPrint fpObj = new FingerPrint(logger);
            if (!"RB".equalsIgnoreCase(serviceProvider)) {
                if (!tValidator.isValidFP(sourceCusMobile, Base64Coder.decodeString(withDrawalForm.getFingerPrint()))) {
                    withDrawalForm.setReason("S5");
                    withDrawalForm.setReason(tValidator.getReason());
                    logger.info(tValidator.getReason());
                    logger.info("*****************END*****************");
                    return mapping.findForward("fp_mismatch");
                }
            } else {
                //RB fp validation request
                String rbFP_Server_Url = messageResources.getMessage("RB_BIOMETRIC_URL");
                HashMap isValidHM = fpObj.sendFPtoRB(rbFP_Server_Url, sourceCusMobile, withDrawalForm.getFingerPrint(), "3");
                String responseCode = isValidHM.get("STATUS").toString();
                String reason = isValidHM.get("REASON").toString();
                if (!responseCode.equalsIgnoreCase("00")) {
                    withDrawalForm.setReason(responseCode);
                    withDrawalForm.setReason(reason);
                    logger.info(reason);
                    logger.info("*****************END*****************");
                    return mapping.findForward("fp_mismatch");
                }
            }

            Subscription_Form subf = new Subscription_Form();
            try {
                withDrawalForm.setBcoMobile(bcoMobile);
                withDrawalForm.setBcoID(String.valueOf(BCOID));
                withDrawalForm.setDstCUSMob(sourceCusMobile);
                withDrawalForm.setTransType("WithDrawal");
                withDrawalForm.setBank(serviceProvider);
            } catch (Exception e) {
                logger.info("invalid_customer");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_customer");
            }

            if (!tValidator.isCustomerTxnWithinTxnLimits(serviceProvider, sourceCusMobile, transAmtI, serviceType)) {
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason(tValidator.getReason());
                return mapping.findForward(FAIL_RESPONSE);
            }
            transactionForm.setBcoID(BCOID);
            transactionForm.setUcid(Long.valueOf(unique));
            transactionForm.setEmpID(empID);



            if (!tValidator.isTxnHaveproperTimegap(sourceCusMobile, BCOID)) {
                logger.info("inProcess_Check");
                withDrawalForm.setStatus("S5");
                withDrawalForm.setReason(tValidator.getReason());
                return mapping.findForward(FAIL_RESPONSE);
            }



            transactionForm.setTransAMT(Integer.valueOf(transAmount));

            transactionForm.setTransDateTime(transactionDatetime);
            transactionForm.setCapDateTime(transactionDatetime);
            transactionForm.setTransType("002");
            transactionForm.setTransStatus("InProcess");
            // transactionForm.setTransStatus("FAIL");
            transactionForm.setCusMob(sourceCusMobile);
            transactionForm.setBcoBank(serviceProvider);
            transactionForm.setChannel(channel);
            transactionForm.setAuthType("FP");
            Serializable id = hDao.saveAndFlush(transactionForm);
            Long trans = (Long) id;
            TransID = trans.longValue();


            request.setAttribute("TransIDtransdetails", TransID);
            logger.info("TransIDtransdetails" + TransID);

            request.setAttribute("ucid", unique);
            logger.info("ucid" + unique);

            request.setAttribute("serviceProvider", serviceProvider);
            logger.info("serviceProvider" + serviceProvider);

            request.setAttribute("sourceCusMobile", sourceCusMobile);
            logger.info("sourceCusMobile" + sourceCusMobile);

            request.setAttribute("bcoMobile", bcoMobile);
            logger.info("bcoMobile" + bcoMobile);


            request.setAttribute("bcoID", BCOID);
            logger.info("bcoID" + BCOID);


            request.setAttribute("trans", transAmount);
            logger.info("trans" + transAmount);


            request.setAttribute("customer_name", customer_name);
            logger.info("customer_name" + customer_name);

            request.setAttribute("pin", pin);
//            logger.info("pin" + pin);


            //sessionvpp.setAttribute("authType", authType);
            request.setAttribute("authType", "FP");
            logger.info("authType" + "FP");


            request.setAttribute("transactionDatetime", transactionDatetime);
            logger.info("transactionDatetime" + transactionDatetime);

            request.setAttribute("destinationCusMobile", destinationCusMobile);
            logger.info("destinationCusMobile" + destinationCusMobile);

            request.setAttribute("channel", channel);
            logger.info("channel" + channel);
            // values are setted for lucky draw to send to WithDrawalAction
            request.setAttribute("serviceChkFlag", serviceChkFlag);
            logger.info("serviceChkFlag" + serviceChkFlag);


            request.setAttribute("prizeMoney", prizeMoney);
            logger.info("prizeMoney" + prizeMoney);

            request.setAttribute("serviceType", serviceType);
            logger.info("serviceType" + serviceType);

            logger.info("channel set " + channel);
            try {
                isThere = true;

                return mapping.findForward("redirect_FP");


            } catch (Exception e) {
                logger.info("ERROR :" + e);
                logger.info("*****************END*****************");
            }

        } catch (Exception e) {
            logger.info("ERROR :" + e);
            logger.info("*****************END*****************");
        } finally {
            tDao.closeDBConnections();
            hDao.closeDBConnections();

            logger.info("*****************FINALLY -END*****************");
        }

        return mapping.findForward("invalid_Authtype");

    }
}
