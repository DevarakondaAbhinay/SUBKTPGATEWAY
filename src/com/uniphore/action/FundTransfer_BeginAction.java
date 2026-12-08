package com.uniphore.action;

import com.subk.action.Arch2FundTransferAction;
import com.subk.dao.HibernateDAO;
import com.subk.util.FingerPrint;
import com.subk.validator.TransactionValidator;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.subk.validator.Arch2Validator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.FundTransferForm;
import com.uniphore.forms.Subscription_Form;
import com.uniphore.forms.UCIDForm;
import com.uniphore.forms.Outdial_form;

import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.gateway.BcoAuth;
import com.uniphore.util.TripleDES;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.struts.util.MessageResources;

public class FundTransfer_BeginAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    // public LinkedList data=new LinkedList();
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {

        String AccountNumber = "";
        String CusomerID = "";
        String NUID = "";
        String Bank_custid = "";
        String Customer_mobile = "";
//changes done by chenna uccid control
        long TransID = 0;
        // Context context;
        // DataSource ds_subk;
        // DataSource ds_biometic;
        String BcoContact;
        BcoAuth bcoAuth;
        BcoAuth bcoAuth2 = null;
        String serviceProvider;
        SimpleDateFormat formatter;
        SimpleDateFormat formatter1;
        String Customer_address = "";
        String Customer_name = "";

        int transAmtI;
        float currentFloat, allowFloat, depAmount;
        float depositAmount;

        boolean isThere;
        // String authType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String destinationCusMobile = null;
        //  String isDummy = null;
        String serviceType = null;
        String sourceCusMobile = null;
        String transAmount = null;
        String sourceCusPIN = null;
        int BCOID;
        String pin = null;
        BCOLoginForm bco = null;
        String customer_name = null;
        String empID = null;
        HibernateDAO hDao = new HibernateDAO();
        try {
            logger = log.getLogger(this);
            logger.info("#######################ACC TO ACC#######################");
            String source;
            MessageResources messageResources = getResources(request);
            TransactionDetailsForm transactionForm = new TransactionDetailsForm();
            Outdial_form outdailForm = new Outdial_form();
            // ucid
            java.util.Date today = new java.util.Date();
            formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");

            FundTransferForm fundTransferForm = (FundTransferForm) form;

            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
            // logger.info("service encr-->"+mes.encoder(serviceType));
            // logger.info("service decr-->>"+mes.decoder(MasterEncoderDecoder.encoder(serviceType)));
            if (fundTransferForm.getServiceType() != null) {
                serviceType = mes.decoder(fundTransferForm.getServiceType());
                fundTransferForm.setServiceType(serviceType);
            }

            // logger.info("urlAuthKey :"+urlAuthKey);
            if (fundTransferForm.getBcoMobile() != null) {
                bcoMobile = mes.decoder(fundTransferForm.getBcoMobile());
                fundTransferForm.setBcoMobile(bcoMobile);
                logger.info("bcoMobile :" + bcoMobile);
            }
            logger.info("bcoMobile :" + bcoMobile);
            if (fundTransferForm.getBcoPin() != null) {
                bcoPin = mes.decoder(fundTransferForm.getBcoPin());
                fundTransferForm.setBcoPin(bcoPin);
//                logger.info("bcoPin :" + bcoPin);
            }
            // logger.info("bcoPin :"+bcoPin);
            // if(fundTransferForm.getCusMobileNo() !=null)
            // cusMobileNo = mes.decoder(fundTransferForm.getCusMobileNo());
            // fundTransferForm.setCusMobileNo(cusMobileNo);
            // logger.info("cusMobileNo :"+cusMobileNo);
            // // logger.info("cusMobileNo :"+cusMobileNo);
            // logger.info("staffPin :"+staffPin);
            if (fundTransferForm.getSrcCUSMob() != null) {
                sourceCusMobile = mes.decoder(fundTransferForm.getSrcCUSMob());
            }
            fundTransferForm.setSrcCUSMob(sourceCusMobile);
            logger.info("srcCUSMob :" + sourceCusMobile);
            String srcCUSPIN = null;
            // logger.info("srcCUSMob :"+srcCUSMob);
            // ""channel="+fundTransferForm.getChannel()+"";
            if (fundTransferForm.getSrcCUSPIN() != null) {
                srcCUSPIN = mes.decoder(fundTransferForm.getSrcCUSPIN());
            }
            fundTransferForm.setSrcCUSPIN(srcCUSPIN);
//            logger.info("srcCUSPIN :" + srcCUSPIN);
            if (fundTransferForm.getDstCUSMob() != null) {
                destinationCusMobile = mes.decoder(fundTransferForm.getDstCUSMob());
            }
            fundTransferForm.setDstCUSMob(destinationCusMobile);
            logger.info("dstCUSMob :" + destinationCusMobile);

            transAmount = mes.decoder(fundTransferForm.getTransAMT());
            fundTransferForm.setTransAMT(transAmount);
            if (fundTransferForm.getChannel() != null) {
                channel = mes.decoder(fundTransferForm.getChannel());
            }
            fundTransferForm.setChannel(channel);
            logger.info("channel :" + channel);
            // String srcCUSMob = mes.decoder(transGeneralForm.getSrcCUSMob());

            // authType = fundTransferForm.getAuthType();
            bcoMobile = fundTransferForm.getBcoMobile();
            bcoPin = fundTransferForm.getBcoPin();
            channel = fundTransferForm.getChannel();
            destinationCusMobile = fundTransferForm.getDstCUSMob();
            //   isDummy = fundTransferForm.getIsDummy();
            serviceType = fundTransferForm.getServiceType();
            sourceCusMobile = fundTransferForm.getSrcCUSMob();
            // transAmount=mes.decoder(fundTransferForm.getTransAMT());
            transAmount = fundTransferForm.getTransAMT();
            sourceCusPIN = fundTransferForm.getSrcCUSPIN();
            transAmtI = Integer.valueOf(transAmount);

            int bcoMobileLength = bcoMobile.length();
            int sourceCusMobileLength = sourceCusMobile.length();
            int sourceCusPINLength = sourceCusPIN.length();
            int bcoPinLength = bcoPin.length();
            logger.info("BCO Mobile " + bcoMobile + "bcoMobileLength"
                    + bcoMobileLength);
            // logger.info("customer mobile =>"+Customer_mobile);

            if (!channel.equalsIgnoreCase("IVR")) {
                if (!channel.equalsIgnoreCase("WEb")) {
                    if (!channel.equalsIgnoreCase("GPRS")) {
                        logger.info("invalid_TransAmt10");
                        logger.info("*****************END*****************");
                        return mapping.findForward("invalid_Channel");
                    }
                }
            }

            if (sourceCusMobile.equalsIgnoreCase(destinationCusMobile)) {
                logger.info("invalid_SrcDestSame");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_SrcDestSame");
            }

            if (bcoMobileLength != 10) {
                logger.info("BCO invalid_bcoMobileno LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoMobileno");
            }
            if (sourceCusMobileLength != 10) {
                logger.info("invalid_sourceCusMobile LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_sourceCusMobile");
            }
            if (destinationCusMobile.length() != 10) {
                logger.info("invalid_DSTCusMobile LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_sourceCusMobile");
            }
            if (sourceCusPINLength != 4) {
                logger.info("invalid_sourceCusPIN LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_sourceCusPIN");
            }
            if (bcoPinLength != 4) {
                logger.info("invalid_bcoPin LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoPin");
            }

            try {

                bco = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
                serviceProvider = bco.getBcoBank();
                empID = bco.getEmpID();

                BCOID = bco.getBcoID();
                pin = bco.getBcoPin();
                // bank name

                String status = bco.getBcoStatus();
                if (status.equalsIgnoreCase("inactive")) {
                    logger.info("invalid_BCO_inactive");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_BCO_inactive");
                }

            } catch (Exception e) {
                logger.info("invalid_bcoMobile");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoMobile");
            }




            if (Arch2Validator.isArch2Bank(serviceProvider)) {
                Arch2FundTransferAction nda = new Arch2FundTransferAction();
                return nda.execute(mapping, form, request, response);
            }



            Customer_DetailsActionForm cdaf = new Customer_DetailsActionForm();
            cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, sourceCusMobile);
            BcoContact = cdaf.getContactNO();
            customer_name = cdaf.getCusName();

            TransactionValidator validations = new TransactionValidator();

            if (!validations.isValidCustomerMapping(sourceCusMobile, bcoMobile)) {
                fundTransferForm.setStatus("S5");
                fundTransferForm.setReason(validations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }

            if (!validations.isValidCustomerProfile(sourceCusMobile, sourceCusPIN)) {
                fundTransferForm.setStatus("S5");
                fundTransferForm.setReason(validations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }


            // check for pool subk

            // check SRC IS BCO----

            String setBCO = null;
            // logger.info("BcoContact" + BcoContact);
            logger.info("sourceCusMobile ID" + bcoMobile);
            bcoMobile = bcoMobile.trim();
            // BcoContact =BcoContact.trim();
            try {
                BcoContact = BcoContact.trim();
                if (BcoContact.equals(bcoMobile)) {
                    setBCO = "Checktrue";
                    // sessionvpp.setAttribute("setBCO",setBCO);
                    logger.info("sourceCusMobile Is BCO allow BCSA");
                } else {
                    setBCO = "Checkfalse";
                    // sessionvpp.setAttribute("setBCO",setBCO);
                }
            } catch (Exception qwer) {
                setBCO = "Checkfalse";
                // sessionvpp.setAttribute("setBCO",setBCO);
            }
            //sessionvpp.setAttribute("setBCO", setBCO);
            request.setAttribute("setBCO", setBCO);
            logger.info("setBCO" + setBCO);

            BCOFloatForm BcoFloat = new BCOFloatForm();

            depositAmount = Float.parseFloat(transAmount);
            logger.info("BCO ID" + BCOID);
//            logger.info("Pin" + pin);
            String perdayBco = null;
            String maxtxionBco = null;
            System.out.println("setbco" + setBCO);
            if (setBCO.equals("Checktrue")) {
                // BCOFloatForm BcoFloat=new BCOFloatForm();
                try {

                    BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(BCOID));
                    currentFloat = BcoFloat.getCurrentFloatAmount();
                    //sessionvpp.setAttribute("currentFloat", currentFloat);
                    request.setAttribute("currentFloat", currentFloat);
                    logger.info("currentFloat" + currentFloat);

                    allowFloat = BcoFloat.getAllowedFloat();
                    //sessionvpp.setAttribute("allowFloat", allowFloat);
                    request.setAttribute("allowFloat", allowFloat);
                    logger.info("allowFloat" + allowFloat);

                    depAmount = BcoFloat.getDepositAmount();
                    //sessionvpp.setAttribute("depAmount", depAmount);
                    request.setAttribute("depAmount", depAmount);
                    logger.info("depAmount" + depAmount);
                    // if(depositAmount>allowFloat)
                    // return mapping.findForward("invalid_FloatAmount");

                    logger.info(allowFloat + "" + depAmount + "" + currentFloat);

                    

                } catch (Exception e) {
                    logger.info("invalid_bcoMobile not in BCO float table");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_bcoMobile");
                }
            }// if setBCO
            else {
                BcoFloat = (BCOFloatForm) hDao.loadObject(
                        BCOFloatForm.class, Long.valueOf(BCOID));
                perdayBco = BcoFloat.getPerDay();
                //sessionvpp.setAttribute("perdayBco", perdayBco);
                request.setAttribute("perdayBco", perdayBco);
                logger.info("perdayBco" + perdayBco);

                maxtxionBco = BcoFloat.getMaxtxion();
                //sessionvpp.setAttribute("maxtxionBco", maxtxionBco);
                request.setAttribute("maxtxionBco", maxtxionBco);
                logger.info("maxtxionBco" + maxtxionBco);

                System.out.println("perdayBco *" + perdayBco);
                System.out.println("maxtxionBco *" + maxtxionBco);
                logger.info("Source is not a BCO");
            }

            logger.info("bcoMobile" + bcoMobile);
//            logger.info("bcoPin" + bcoPin);
            logger.info("channel" + channel);
            logger.info("destinationCusMobile" + destinationCusMobile);
            // logger.info("isDummy" + isDummy);

            logger.info("serviceType" + serviceType);
            logger.info("sourceCusMobile" + sourceCusMobile);
            logger.info("transAmount" + transAmount);
//            logger.info("sourceCusPIN" + sourceCusPIN);

            if (pin == null || pin.equalsIgnoreCase(null)) {
                logger.info("BCO invalid_auth");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_auth");
            }
            if (!pin.equalsIgnoreCase(Encrypte(bcoPin))) {
                logger.info("BCO invalid_auth");
                // logger.info("=================invalid_auth==========");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_auth");

            }

            final String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            final String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            ;


            Subscription_Form subf = new Subscription_Form();

            try {

                fundTransferForm.setBcoMobile(bcoMobile);
                fundTransferForm.setBcoID(String.valueOf(BCOID));

                fundTransferForm.setDstCUSMob(sourceCusMobile);

                fundTransferForm.setTransType("FundTransfer");

                fundTransferForm.setBank(serviceProvider);

            } catch (Exception e) {
                logger.info(" invalid_customer ");
                logger.info(" iException " + e);
                // logger.info("=================invalid_customer==========");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_customer");
            }

            // ///////////////////////

            try {
                // cdaf=(Customer_DetailsActionForm)
                // session_subk.load(Customer_DetailsActionForm.class,sourceCusMobile);
                // customer_name=cdaf.getCusName();
                Customer_DetailsActionForm cdaf1 = new Customer_DetailsActionForm();
                cdaf1 = (Customer_DetailsActionForm) hDao.loadObject(
                        Customer_DetailsActionForm.class, destinationCusMobile);

                String dummy1 = cdaf1.getDummy();
                // customer_name=cdaf.getCusName();
                String status1 = cdaf1.getStatus();
                String bankAssociated1 = cdaf1.getBankAssociated();
                // customer_id1=cdaf1.getCustomerID();
                logger.info("status =>" + status1);
                logger.info("bankAssociated1 =>" + bankAssociated1);
                logger.info("serviceProvider =>" + serviceProvider);

                if (!bankAssociated1.equalsIgnoreCase(serviceProvider)) {
                    logger.info(" invalid_customer_Bank ");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_customer_Bank");
                }

                if (status1.equalsIgnoreCase("inactive")) {
                    logger.info(" invalid_customer_inactive ");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_customer_inactive");
                }







                fundTransferForm.setBcoMobile(bcoMobile);
                fundTransferForm.setBcoID(String.valueOf(BCOID));

                fundTransferForm.setDstCUSMob(sourceCusMobile);

                fundTransferForm.setTransType("FundTransfer");

                fundTransferForm.setBank(serviceProvider);

                //sessionvpp.setAttribute("ucid", unique);
                request.setAttribute("ucid", unique);
                logger.info("unique" + unique);

                //sessionvpp.setAttribute("serviceProvider", serviceProvider);
                request.setAttribute("serviceProvider", serviceProvider);
                logger.info("serviceProvider" + serviceProvider);

                //sessionvpp.setAttribute("sourceCusMobile", sourceCusMobile);
                request.setAttribute("sourceCusMobile", sourceCusMobile);
                logger.info("sourceCusMobile" + sourceCusMobile);

                //sessionvpp.setAttribute("bcoMobile", bcoMobile);
                request.setAttribute("bcoMobile", bcoMobile);
                logger.info("bcoMobile" + bcoMobile);

                //sessionvpp.setAttribute("bcoID", BCOID);
                request.setAttribute("bcoID", BCOID);
                logger.info("BCOID" + BCOID);

                //sessionvpp.setAttribute("trans", transAmount);
                request.setAttribute("trans", transAmount);
                logger.info("transAmount" + transAmount);

                //sessionvpp.setAttribute("customer_name", customer_name);
                request.setAttribute("customer_name", customer_name);
                logger.info("customer_name" + customer_name);

                //sessionvpp.setAttribute("pin", pin);
                request.setAttribute("pin", pin);
//                logger.info("pin" + pin);


                //    sessionvpp.setAttribute("authType", "FP");
                request.setAttribute("authType", "FP");

                //sessionvpp.setAttribute("transactionDatetime",transactionDatetime);
                request.setAttribute("transactionDatetime", transactionDatetime);
                logger.info("transactionDatetime" + transactionDatetime);

                //sessionvpp.setAttribute("destinationCusMobile", destinationCusMobile);
                request.setAttribute("destinationCusMobile", destinationCusMobile);
                logger.info("destinationCusMobile" + destinationCusMobile);

                //sessionvpp.setAttribute("channel", channel);
                request.setAttribute("channel", channel);
                logger.info("channel" + channel);

                //sessionvpp.setAttribute("serviceType", serviceType);
                request.setAttribute("serviceType", serviceType);
                logger.info("serviceType" + serviceType);

            } catch (Exception e) {

                logger.info("invalid_customer");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_customer");
            }


            TransactionValidator tValidator = new TransactionValidator();

            if (!tValidator.isServiceUp(serviceType, serviceProvider)) {
                String reason = tValidator.getReason();
                fundTransferForm.setReason(reason);
                logger.info("Service_Down:" + reason);
                logger.info("*****************END*****************");
                return mapping.findForward("Service_Down");
            }


            FingerPrint fpObj = new FingerPrint(logger);
            if (!"RB".equalsIgnoreCase(serviceProvider)) {
                if (!validations.isValidFP(sourceCusMobile, Base64Coder.decodeString(fundTransferForm.getFingerPrint()))) {
                    fundTransferForm.setStatus("S5");
                    fundTransferForm.setReason(validations.getReason());
                    logger.info(validations.getReason());
                    logger.info("*****************END*****************");
                    return mapping.findForward("fp_mismatch");
                }
            } else {
                //RB fp validation request
                String rbFP_Server_Url = messageResources.getMessage("RB_BIOMETRIC_URL");
                HashMap isValidHM = fpObj.sendFPtoRB(rbFP_Server_Url, sourceCusMobile, fundTransferForm.getFingerPrint(), "3");
                String responseCode = isValidHM.get("STATUS").toString();
                String reason = isValidHM.get("REASON").toString();
                if (!responseCode.equalsIgnoreCase("00")) {
                    fundTransferForm.setStatus(responseCode);
                    fundTransferForm.setReason(reason);
                    logger.info(reason);
                    logger.info("*****************END*****************");
                    return mapping.findForward("fp_mismatch");
                }
            }



            if (!validations.isCustomerTxnWithinTxnLimits(serviceProvider, sourceCusMobile, transAmtI, serviceType)) {
                String reason = validations.getReason();
                logger.info("Transaction reached Transaction limits:" + reason);
                fundTransferForm.setStatus("S5");
                fundTransferForm.setReason(reason);
                return mapping.findForward("TRANSACTION_FAILED");
            }



            if (!validations.isTxnHaveproperTimegap(sourceCusMobile, BCOID)) {
                String reason = validations.getReason();
                logger.info("Inprocess check:" + reason);
                fundTransferForm.setStatus("S5");
                fundTransferForm.setReason(reason);
                return mapping.findForward("TRANSACTION_FAILED");
            }


            // Insert Transaction

            transactionForm.setBcoID(BCOID);
            transactionForm.setUcid(Long.valueOf(unique));

            // money as integer it become to change to money datatype
            transactionForm.setTransAMT(Integer.valueOf(transAmount));

            transactionForm.setTransDateTime(transactionDatetime);
            transactionForm.setCapDateTime(transactionDatetime);
            transactionForm.setTransType("003");
            transactionForm.setTransStatus("InProcess");
            // transactionForm.setTransStatus("FAIL");
            // transactionForm.setCusMob(destinationCusMobile);//sourceCusMobile
            transactionForm.setCusMob(sourceCusMobile);
            transactionForm.setBcoBank(serviceProvider);
            transactionForm.setChannel(channel);
            transactionForm.setEmpID(empID);
            //  transactionForm.setAuthType(authType);
            transactionForm.setAuthType("FP");
            // transactionForm.setProcessStatus(0);
            // transactionForm.setStan(1);

            Serializable id = hDao.saveAndFlush(transactionForm);
            //  Serializable id = session_subk.getIdentifier(transactionForm);
            Long trans = (Long) id;
            TransID = trans.longValue();
            System.out.println("TransID _----------" + TransID);
            System.out.println("id _----------" + id);

            // session_subk.close();
            // connection.close();
            // set session

            // /////////////////////
            long TransIDtransdetails = 0;
            try {
                UCIDForm ufcourse = new UCIDForm();

//                List studentResult = session_subk.createQuery("from UCIDForm uf where UCID=" + unique + "").list();

                List studentResult = hDao.loadObjectsList("from UCIDForm uf where UCID=" + unique + "");

                logger.info(studentResult.size() + "" + studentResult.get(0));

                for (int i = 0; i < studentResult.size(); i++) {
                    UCIDForm OB = (UCIDForm) studentResult.get(i);

                    TransIDtransdetails = OB.getTransID();
                    // stan = OB.getStan();

                }
            } catch (Exception errtransID) {
                logger.info("Invalid");
                logger.info("*****************END*****************");
                return mapping.findForward("Invalid");
            }
            System.out.println("uccid trans id " + TransIDtransdetails);
            System.out.println("scope trans id " + TransID);
            logger.info("uccid trans id " + TransIDtransdetails);
            logger.info("scope trans id " + TransID);
            // set session

            //sessionvpp.setAttribute("ucid", unique);
            request.setAttribute("ucid", unique);
            logger.info("unique" + unique);

            //sessionvpp.setAttribute("serviceProvider", serviceProvider);
            request.setAttribute("serviceProvider", serviceProvider);
            logger.info("serviceProvider" + serviceProvider);

            //sessionvpp.setAttribute("sourceCusMobile", sourceCusMobile);
            request.setAttribute("sourceCusMobile", sourceCusMobile);
            logger.info("sourceCusMobile" + sourceCusMobile);

            //sessionvpp.setAttribute("bcoMobile", bcoMobile);
            request.setAttribute("bcoMobile", bcoMobile);
            logger.info("bcoMobile" + bcoMobile);

            //sessionvpp.setAttribute("bcoID", BCOID);
            request.setAttribute("bcoID", BCOID);
            logger.info("BCOID" + BCOID);

            //sessionvpp.setAttribute("trans", transAmount);
            request.setAttribute("trans", transAmount);
            logger.info("transAmount" + transAmount);

            //sessionvpp.setAttribute("customer_name", customer_name);
            request.setAttribute("customer_name", customer_name);
            logger.info("customer_name" + customer_name);

            //sessionvpp.setAttribute("pin", pin);
            request.setAttribute("pin", pin);
//            logger.info("pin" + pin);


            //  sessionvpp.setAttribute("authType", "FP");
            request.setAttribute("authType", "FP");

            //sessionvpp.setAttribute("transactionDatetime", transactionDatetime);
            request.setAttribute("transactionDatetime", transactionDatetime);
            logger.info("transactionDatetime" + transactionDatetime);
            //sessionvpp.setAttribute("destinationCusMobile",destinationCusMobile);
            request.setAttribute("destinationCusMobile", destinationCusMobile);
            logger.info("destinationCusMobile" + destinationCusMobile);

            //sessionvpp.setAttribute("channel", channel);
            request.setAttribute("channel", channel);
            logger.info(" channel" + channel);

            //sessionvpp.setAttribute("serviceType", serviceType);
            request.setAttribute("serviceType", serviceType);
            logger.info("serviceType" + serviceType);


            try {
                isThere = true;
                //sessionvpp.setAttribute("TransIDtransdetails",TransID);
                request.setAttribute("TransIDtransdetails", TransID);
                logger.info("TransID" + TransID);
                logger.info("redirect_FP");
                logger.info("*****************END*****************");
                return mapping.findForward("redirect_FP");
                //}
            } catch (Exception e) {
                // TODO: handle exception
            }

        } catch (Exception e) {
            // TODO: handle exception
            logger.info("invalid_customer" + e);
            logger.info("*****************END*****************");
            return mapping.findForward("invalid_customer");
        } finally {
            hDao.closeDBConnections();
        }

        logger.info("*****************END*****************");
        return mapping.findForward("invalid_Authtype");

    }

    synchronized public String Encrypte(String bcoPin) {
        String BCOpin = null;
        String key = "THISISASAMPLETRIPLEDESKEY";
        try {
            TripleDES myEncryptor = new TripleDES(key);
            BCOpin = myEncryptor.encrypt(bcoPin);
//            logger.info(BCOpin);

        } catch (Exception e) {
            // TODO Auto-generated catch block
            // session_subk.close();
        }

        return BCOpin;
    }
}
