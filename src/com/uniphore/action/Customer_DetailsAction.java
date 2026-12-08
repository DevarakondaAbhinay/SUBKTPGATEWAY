package com.uniphore.action;

import com.subk.dao.RecurringDepositDao;
import com.subk.validator.Validations;
import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.common.ResultLogs;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Subscription_Form;
import com.uniphore.log.Log;
import com.uniphore.dao.ConnectionManager;
import com.uniphore.util.TripleDES;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.Session;

public class Customer_DetailsAction extends Action {

    public static Log log = new Log();
    Logger logger;

    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger = log.getLogger(this);
        BCOLoginForm bco = new BCOLoginForm();

        String application_name = "SUBKDB";
        String status = null;
        String service = null;
        String authType = null;
        int cusbcoId = 0;
        String cusName = null;
        String bankAssociated = null;
        String mobileNo = null;
        String returncode = null;
        String reason = null;
        String dummy = null;
        Session session = null;

        ResultLogs rl = new ResultLogs();

        this.logger.info("======New Request=========");
        Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) form;
        cdaf.setVpp_happened("NO");
        cdaf.setFp_happened("NO");
        try {
            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;

            myEncryptor = new TripleDES(key);
            String secretpin = null;

            Customer_DetailsActionForm course = (Customer_DetailsActionForm) form;

            session = ConnectionManager.getHibernateSession("SUBKDB");
            this.logger.info(" session ::" + session);
            String id = null;

            String bcomobile = null;

            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
            if (course.getServiceType() != null) {
                service = MasterEncoderDecoder.decoder(course.getServiceType());
                course.setServiceType(service);
            }

            if (course.getBcoMobile() != null) {
                bcomobile = MasterEncoderDecoder.decoder(course.getBcoMobile());
                course.setBcoMobile(bcomobile);
                System.out.println("bcoMobile :" + bcomobile);
            }
            System.out.println("bcoMobile :" + bcomobile);
            if (course.getBcoPin() != null) {
                String pin = MasterEncoderDecoder.decoder(course.getBcoPin());
                course.setBcoPin(pin);
                System.out.println("bcoPin :" + pin);
            }
            if (course.getCusMobileNo() != null) {
                id = MasterEncoderDecoder.decoder(course.getCusMobileNo());
            }
            course.setCusMobileNo(id);
            System.out.println("srcCUSMob :" + id);
            String srcCUSPIN = null;
            if (course.getCusPin() != null) {
                srcCUSPIN = MasterEncoderDecoder.decoder(course.getCusPin());
            }
            course.setCusPin(srcCUSPIN);
            System.out.println("srcCUSPIN :" + srcCUSPIN);

            id = course.getCusMobileNo();
            String pin = course.getBcoPin();
            secretpin = myEncryptor.encrypt(pin);

            bcomobile = course.getBcoMobile();
            service = course.getServiceType();
            ActionForward localActionForward1;
            if (id.length() != 10) {
                returncode = "03";
                reason = "Mobile number should be 10 digit";
                cdaf.setReason(reason);
                cdaf.setReturncode(returncode);
                rl.outputLogs(returncode, reason);
                return mapping.findForward("invalid_number");
            }
//            if (pin.length() != 4) {
//                returncode = "04";
//                reason = "Pin should be 4 digit";
//                cdaf.setReason(reason);
//                cdaf.setReturncode(returncode);
//                rl.outputLogs(returncode, reason);
//                return mapping.findForward("invalid_pin");
//            }

            course = (Customer_DetailsActionForm) session.load(Customer_DetailsActionForm.class, id);
            mobileNo = course.getCusMobileNo();
            status = course.getStatus();
            authType = course.getAuthType();
            String isFPCaptured = course.getIsFPCaptured();
            bankAssociated = course.getBankAssociated();
            cusName = course.getCusName();

            dummy = course.getDummy();
            cusbcoId = course.getBcoID();
            String enabledProducts = course.getEnabledProducts();

            cdaf.setCusMobileNo(mobileNo);
            cdaf.setStatus(status);
            cdaf.setBankAssociated(bankAssociated);
            cdaf.setCusName(cusName);
            cdaf.setAuthType(authType);
            cdaf.setDummy(dummy);

            if ((enabledProducts == null) || (enabledProducts.trim().equalsIgnoreCase("")) || (enabledProducts.equalsIgnoreCase("null"))) {
                this.logger.info(" EnabledProducts  :" + enabledProducts);
                enabledProducts = "01|";
            }
            cdaf.setEnabledProducts(enabledProducts);

            boolean isRDEnabled = false;
            String[] prodcuts = enabledProducts.split("\\|");
            this.logger.info("ProdArray:" + prodcuts);

            for (int i = 0; i < prodcuts.length; i++) {
                this.logger.info("Prod:" + prodcuts[i]);
                if (prodcuts[i].equalsIgnoreCase("02")) {
                    isRDEnabled = true;
                    break;
                }
            }

            if (isRDEnabled) {
                RecurringDepositDao rdDao = new RecurringDepositDao();
                if (rdDao.readRDDetails(mobileNo)) {
                    this.logger.info("RD Term Type:" + rdDao.getTermType());
                    this.logger.info("RD Term Amount:" + rdDao.getTermAmt());
                    Float amtF = Float.valueOf(Float.parseFloat(rdDao.getTermAmt()));
                    int amt = Math.round(amtF.floatValue());
                    cdaf.setRdTermType(rdDao.getTermType());
                    cdaf.setRdTermAmt(String.valueOf(amt));
                    this.logger.info("Amount:" + amt);
                }

            }

            this.logger.info(" +++++++++++++Service+++++++++++++++");
            this.logger.info(" Service          :" + service);

            this.logger.info(" +++++++++++++Customer Details+++++++++++++++");
            this.logger.info(" Customer id       :" + course.getCustomerID());
            this.logger.info(" Customer Auth type:" + authType);
            this.logger.info(" Customer name     :" + cusName);
            this.logger.info(" Customer Bank     :" + bankAssociated);
            this.logger.info(" customer status   :" + status);
            this.logger.info(" Dummy mobile      :" + dummy);
            this.logger.info(" EnabledProducts      :" + enabledProducts);

            this.logger.info(" +++++++++++++BCO Details+++++++++++++++");
            this.logger.info(" Bco Mobile            :" + bcomobile);
            this.logger.info(" Bco     :" + status);
            this.logger.info(" customer status       :" + status);

            this.logger.info(" +++++++++++++Retrun status+++++++++++++++");
            String cusVStatus;
            if ("CLAB".equalsIgnoreCase(bankAssociated)) {
                Validations validations = new Validations();
                HashMap cusValidationHM = validations.validateCustomerProfile(id, bcomobile);
                this.logger.info("Validation response of cus_profile:" + cusValidationHM);
                cusVStatus = String.valueOf(cusValidationHM.get("STATUS"));
                ActionForward localActionForward2;
                if (!"00".equalsIgnoreCase(cusVStatus)) {
                    cdaf.setReturncode(cusVStatus);
                    cdaf.setReason(cusValidationHM.get("REASON").toString());
                    return mapping.findForward("invalid_number");
                }

                cdaf.setReturncode("00");
                cdaf.setReason("SUCCESS");
                return mapping.findForward("valid");
            }

            bco = (BCOLoginForm) session.load(BCOLoginForm.class, bcomobile);
            String pin1 = bco.getBcoPin();
            int bcoid = bco.getBcoID();

            this.logger.info(" bco id *******" + bcoid);
            this.logger.info(" cusbcoId *******" + cusbcoId);
            System.out.println(" bco id *******" + bcoid);
            System.out.println(" cusbcoId *******" + cusbcoId);
            if (!bco.getBcoBank().equalsIgnoreCase("SB") && !bco.getBcoBank().equalsIgnoreCase("Axis")) {
                if (bcoid != cusbcoId) {
                    returncode = "16";
                    reason = "Customer is not associated with BCO";
                    cdaf.setReason(reason);
                    cdaf.setReturncode(returncode);
                    this.logger.info("invalid_customer_to_bco");
                    this.logger.info("*****************END*****************");
                    return mapping.findForward("invalid_customer_to_bco");
                }
            }
            if (!pin.trim().equalsIgnoreCase(myEncryptor.decrypt(pin1.trim()))) {
                returncode = "09";
                reason = "Invalid BCO PIN";
                cdaf.setReason(reason);
                cdaf.setReturncode(returncode);
                rl.outputLogs(returncode, reason);
                return mapping.findForward("invalid_subscription");
            }

            String serviceProvider = bco.getBcoBank();
            status = bco.getBcoStatus();
            if (!status.equalsIgnoreCase("active")) {
                returncode = "14";
                reason = "BCO InActive";
                cdaf.setReason(reason);
                cdaf.setReturncode(returncode);
                this.logger.info(" reason " + reason);
                rl.outputLogs(returncode, reason);
                return mapping.findForward("invalid_subscription");
            }

            if ((!authType.equalsIgnoreCase("VB")) && (!authType.equalsIgnoreCase("Fp"))) {
                returncode = "06";
                reason = "Invalid Auth type";
                cdaf.setReason(reason);
                cdaf.setReturncode(returncode);
                this.logger.info(" reason " + reason);
                rl.outputLogs(returncode, reason);

                return mapping.findForward("invalid_subscription");
            }

            if (isFPCaptured.equalsIgnoreCase("yes")) {
                cdaf.setFp_happened("YES");
            } else {
                cdaf.setFp_happened("NO");
            }

            try {
                Subscription_Form sf1 = (Subscription_Form) session.load(Subscription_Form.class, id);
                if (sf1.getIsReg() == 0) {
                    cdaf.setVpp_happened("NO");
                } else {
                    cdaf.setVpp_happened("YES");
                }
            } catch (Exception e) {
                cdaf.setVpp_happened("NO");
            }

            if (!course.getStatus().equalsIgnoreCase("active")) {
                cdaf.setReason("Customer Inactive");
                cdaf.setReturncode("10");
                rl.outputLogs(returncode, reason);
                return mapping.findForward("invalid_subscription");
            }

            returncode = "00";
            reason = "success";
            cdaf.setReason(reason);
            cdaf.setReturncode(returncode);
            this.logger.info(" reason " + reason);
            rl.outputLogs(returncode, reason);
            return mapping.findForward("valid");
        } catch (Exception ex) {
            TripleDES myEncryptor;
            System.out.print("ERROR" + ex);
            returncode = "07";
            reason = "No customer found";
            cdaf.setReason(reason);
            cdaf.setReturncode(returncode);
            this.logger.info(" reason " + reason);
            rl.outputLogs(returncode, reason);
            return mapping.findForward("invalid_notexist");
        } finally {
            try {
                if (session != null) {
                    ConnectionManager.closeHibernateSession(session);
                }
            } catch (Exception e) {
                this.logger.info(e);
            }
        }
    }
}