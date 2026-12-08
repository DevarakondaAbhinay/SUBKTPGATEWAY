package com.uniphore.action;

import com.subk.dao.CustomerProfileDao;
import com.subk.dao.CustomerRegistrationDao;
import com.subk.dao.HibernateDAO;
import com.subk.util.AxisAutoAccountMapping;
import com.subk.util.DateTimeUtil;
import com.subk.util.FingerPrint;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.CustomerFPRegForm;
import com.uniphore.forms.CustomerFPRegWithPINForm;
import com.uniphore.forms.Subscription_Form;
import com.uniphore.log.Log;
import com.uniphore.util.TripleDES;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;

public class CUSFPRegWithPinAction extends Action {

    public static Log log = new Log();
    Logger logger;

    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger = log.getLogger(CUSFPRegAction.class);
        MessageResources messageResources = getResources(request);
        this.logger.info("#######################CUS FP REG WITH PIN#######################");
        HttpSession s = null;

        CustomerFPRegWithPINForm loginForm = null;
        CustomerFPRegWithPINForm course = null;
        int Moblen = 0;
        int Pinlen = 0;
        String StaffDBPIN = null;
        String serviceType = null;
        String regFPFlag = null;
        String cusMobile = null;
        String bcoMobile = null;
        String cusID = null;
        String channel = null;

        int updateStatus = 0;
        String bcoID = "";
        String villageID = "";
        String solID = "";
        String solID_sno = "";
        String serviceProvider = null;

        HibernateDAO hDao = new HibernateDAO();
        TransactionValidator tValidator = new TransactionValidator();
        try {
            course = (CustomerFPRegWithPINForm) form;
            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();

            loginForm = (CustomerFPRegWithPINForm) form;

            System.out.println("Inside" + loginForm.getServiceType());
            System.out.println("CUS Name : " + loginForm.getCusName());

            if (loginForm.getServiceType() != null) {
                serviceType = MasterEncoderDecoder.decoder(loginForm.getServiceType());
                loginForm.setServiceType(serviceType);
                System.out.println("Inside1" + loginForm.getServiceType());
            }
            if (loginForm.getCusMobileNo() != null) {
                cusMobile = MasterEncoderDecoder.decoder(loginForm.getCusMobileNo());
                loginForm.setCusMobileNo(cusMobile);
                Moblen = cusMobile.length();
                System.out.println("cusMobile" + cusMobile);
            }
            if (loginForm.getBcoMobile() != null) {
                bcoMobile = MasterEncoderDecoder.decoder(loginForm.getBcoMobile());
                loginForm.setBcoMobile(bcoMobile);
                System.out.println("bcoMobile" + bcoMobile);
            }

            if (loginForm.getChannel() != null) {
                channel = MasterEncoderDecoder.decoder(loginForm.getChannel());
                loginForm.setBcoMobile(channel);
                System.out.println("Channel : " + channel);
            }
            if (loginForm.getRegFPFlag() != null) {
                regFPFlag = MasterEncoderDecoder.decoder(loginForm.getRegFPFlag());
                loginForm.setRegFPFlag(regFPFlag);
                loginForm.getRegFPFlag();
            }
            ActionForward localActionForward1;
            if (!loginForm.getServiceType().equalsIgnoreCase("110")) {
                loginForm.setReturncode("10");
                loginForm.setReason(messageResources.getMessage("error.CFR.message10"));
                this.logger.info("Reason :10");
                this.logger.info("DESP :" + messageResources.getMessage("error.CFR.message10"));
                this.logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            if (Moblen != 10) {
                loginForm.setReturncode("03");
                loginForm.setReason(messageResources.getMessage("error.CFR.message03"));
                this.logger.info("Reason :03");
                this.logger.info("DESP :" + messageResources.getMessage("error.CFR.message03"));
                this.logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            if (MasterEncoderDecoder.decoder(loginForm.getCusPin()).length() != 4) {
                loginForm.setReturncode("04");
                loginForm.setReason(messageResources.getMessage("error.CFR.message04"));
                this.logger.info("Reason :04");
                this.logger.info("DESP :" + messageResources.getMessage("error.CFR.message04"));
                this.logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            String id = cusMobile;

            if ((((String) id).trim() == null) || (course.equals("")) || (course == null) || (course.equals(null))) {
                loginForm.setReturncode("07");
                loginForm.setReason(messageResources.getMessage("error.CFR.message07"));
                this.logger.info("Reason :07");
                this.logger.info("DESP :" + messageResources.getMessage("error.CFR.message07"));
                this.logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            String transactionDatetime = DateTimeUtil.getDateTime();
            course.setTransDateTime(transactionDatetime);
            System.out.println("Trace2");
            BCOLoginForm bcoDetails;
            try {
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
            } catch (Exception e) {
                this.logger.error("Ex:" + e.getMessage());
                loginForm.setReturncode("09");
                loginForm.setReason(messageResources.getMessage("error.CFR.message09"));
                this.logger.info("Reason :09");
                this.logger.info("DESP :" + messageResources.getMessage("error.CFR.message09"));
                this.logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            System.out.println("Trace3");
            List status = null;
            ActionForward localActionForward4;
            try {
                status = hDao.loadObjectsList(CustomerFPRegForm.class, "Cus_MobileNo", (Serializable) id);

                this.logger.info("from CustomerFPRegForm cfr  where Cus_MobileNo='" + (String) id + "'");
                this.logger.info(Integer.valueOf(status.size()));

                if (status.size() > 0) {
                    CustomerFPRegForm cusFPcourse = (CustomerFPRegForm) status.get(0);
                    loginForm.setBankAssociated(cusFPcourse.getBankAssociated());
                    loginForm.setCusName(cusFPcourse.getCusName());
                    String isFPCaptured = cusFPcourse.getRegFPFlag();
                    if ((!"RB".equalsIgnoreCase(cusFPcourse.getBankAssociated())) && ("YES".equalsIgnoreCase(isFPCaptured))) {
                        course.setReturncode("S1");
                        course.setReason("Customer FP already registered");
                        this.logger.info("Customer regisration failed:Already registered");
                        this.logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }

                    if (Integer.valueOf(bcoID).intValue() != cusFPcourse.getBcoID()) {
                        course.setReturncode("S2");
                        course.setReason("Customer is not mapped to BC");
                        this.logger.info("Customer is not mapped to BC");
                        this.logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }
                    if (!serviceProvider.equalsIgnoreCase(cusFPcourse.getBankAssociated())) {
                        course.setReturncode("S2");
                        course.setReason("Customer and BC are not mapped to same bank");
                        this.logger.info("Customer and BC are not mapped to same bank");
                        this.logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }
                }
            } catch (Exception err) {
                this.logger.error("Ex:" + ((Exception) err).getMessage());
                this.logger.info("Customer Mobile Number not in cus_profile table.");
            }

            try {
                if ((status.isEmpty()) && ("No".equalsIgnoreCase(regFPFlag))) {
                    course.setReturncode("S1");
                    course.setReason("Customer details are not found.");
                    this.logger.info("Customer details are not found.");
                    this.logger.info("*****************END*****************");
                    return mapping.findForward("Fail");
                }
            } catch (Exception e) {
                this.logger.info("Exception " + e);
            }

            if (!"RB".equalsIgnoreCase(serviceProvider)) {
                try {
                    String fp_Through_TP = messageResources.getMessage("FP_TP");
                    String fp_Server_Url = messageResources.getMessage("BIOMETRIC_SERVICE_URL");
                    if ((fp_Through_TP != null) && (fp_Through_TP.equalsIgnoreCase("1"))) {
                        if (course.getFingerPrint() == null) {
                            course.setReason("Missed CustomerFP");
                            this.logger.info("Missed CustomerFP");
                            this.logger.info("*****************END*****************");
                            return mapping.findForward("missed_CustomerFP");
                        }
                        FingerPrint fpObj = new FingerPrint(this.logger);

                        HashMap regStatusHM = fpObj.fpRegisration(fp_Server_Url, bcoID, (String) id, course.getFingerPrint(), villageID);
                        String responseCode = regStatusHM.get("STATUS").toString();
                        if (!responseCode.equalsIgnoreCase("00")) {
                            String reason = regStatusHM.get("REASON").toString();
                            course.setReturncode(responseCode);
                            course.setReason(reason);
                            this.logger.info("Customer regisration failed:" + reason);
                            this.logger.info("*****************END*****************");
                            return mapping.findForward("Fail");
                        }
                    }
                } catch (Exception e) {
                    String fp_Server_Url;
                    this.logger.error("Exception while verifying FP:" + e.getMessage());
                    course.setReturncode("S5");
                    course.setReason("Unable Update FP");
                    this.logger.info("Unable Update FP");
                    this.logger.info("*****************END*****************");
                    return mapping.findForward("Fail");
                }

            }

            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;
            try {
                myEncryptor = new TripleDES(key);
            } catch (Exception e) {
            }
            String secretpin = null;
            secretpin = myEncryptor.encrypt(MasterEncoderDecoder.decoder(loginForm.getCusPin()));
            Subscription_Form subscription;
            if ((course.getCusMobileNo() != null) && (Moblen == 10)) {
                if (!status.isEmpty()) {
                    this.logger.info("BCO Mobile Number : " + bcoMobile);
                    this.logger.info("Customer Mobile Number : " + cusMobile);
                    this.logger.info("PIN : " + course.getCusPin());
                    updateStatus = 5;

                    CustomerProfileDao cDao = new CustomerProfileDao();
                    boolean rslt = cDao.updateCusRegStatus(cusMobile, Integer.valueOf(bcoID).intValue(), "YES", secretpin, bcoDetails.getHubID());
                    this.logger.info("Customer profile update:" + rslt);
                } else {
                    this.logger.info("New Customer");

                    updateStatus = 4;

                    CustomerRegistrationDao cDao = new CustomerRegistrationDao();
                    boolean rslt = cDao.insertCusProfile(cusMobile, secretpin, Integer.valueOf(bcoID).intValue(), bcoDetails.getHubID(), serviceProvider);
                    this.logger.info("customer insertion status:" + rslt);
                }

                subscription = new Subscription_Form();

                status = hDao.loadObjectsList(Subscription_Form.class, "mobilemNumber", course.getCusMobileNo());
                this.logger.info("SSSize : " + status.size());
                if (status.size() == 0) {
                    this.logger.info("Inserting in Subscription table");

                    CustomerRegistrationDao cDao = new CustomerRegistrationDao();
                    boolean rslt = cDao.insertSubscription(cusMobile, bcoMobile);
                    this.logger.info("Subscription insertion status:" + rslt);
                } else {
                    this.logger.info("Update in Subscription table");
                    subscription.setMobilemNumber(cusMobile);
                    subscription.setReEnrollAccess('1');
                    subscription.setPinscrReg(1);
                    subscription.setOptscrLang("01");
                    subscription.setRegisteredBy(bcoMobile);
                    subscription.setRegisteredDatetime(DateTimeUtil.getDateTime());
                    hDao.mergeAndFlush(subscription);
                }

                String qry = "";
                try {
                    CustomerRegistrationDao regDao = new CustomerRegistrationDao();
                    cusID = regDao.getCustomerID(cusMobile);
                    regDao.insertCustStatusHist(cusID, cusMobile, String.valueOf(updateStatus), channel, bcoMobile);
                } catch (Exception e) {
                    this.logger.error("Ex:" + e.getMessage());
                }
                AxisAutoAccountMapping autoAcMap;
                if ((serviceProvider.equalsIgnoreCase("AXIS")) && ("YES".equalsIgnoreCase(regFPFlag))) {
                    if (("".equalsIgnoreCase(solID)) || (solID == null)) {
                        loginForm.setReturncode("S1");
                        loginForm.setReason("Branch ID is not set to BC.Please contact customercare");
                        this.logger.info("Reason :Branch ID is not set to BC.Please contact customercare");

                        this.logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }

                    if (("".equalsIgnoreCase(solID_sno)) || (solID_sno == null)) {
                        loginForm.setReturncode("S1");
                        loginForm.setReason("Branch ID Serial Number is not set to BC.Plz contact customercare");
                        this.logger.info("Reason :Branch ID Serial Number is not set to BC.Plz contact customercare");

                        this.logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }

                    autoAcMap = new AxisAutoAccountMapping();
                    HashMap map = (HashMap) autoAcMap.mapAccountNumber(bcoID, cusMobile, solID, solID_sno);
                    String resultCode = map.get("STATUS").toString();
                    String bankCustID;
                    if (resultCode.equalsIgnoreCase("00")) {
                        String accNo = map.get("AC_NO").toString();
                        bankCustID = map.get("BANK_CUST_ID").toString();

                        this.logger.info("Axis Account mapping is done successfully");
                        loginForm.setReturncode("00");
                        loginForm.setReason("SUCCESS");
                        loginForm.setAccNo(accNo);
                        loginForm.setBankCustID(bankCustID);

                        this.logger.info("*****************END*****************");
                        return mapping.findForward("Success");
                    }

                    String error = messageResources.getMessage("error.CFR.message10");
                    loginForm.setReturncode("S1");
                    loginForm.setReason(error);
                    this.logger.info("Reason :" + error);
                    this.logger.info("*****************END*****************");
                    return mapping.findForward("Fail");
                }

                this.logger.info("Registration Success");
                loginForm.setReturncode("00");
                loginForm.setReason("SUCCESS");
                this.logger.info("Reason :00");

                this.logger.info("*****************END*****************");
                return mapping.findForward("Success");
            }

            System.out.println("Login failed");

            loginForm.setReturncode("02");
            loginForm.setReason("Authentication Failed");
            this.logger.info("Reason :02");
            this.logger.info("RESP :" + messageResources.getMessage("error.CFR.message02"));
            this.logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        } catch (Exception ex) {
            Object id;
            System.out.println("ERROR :: " + ex.getMessage());

            loginForm.setReturncode("07");
            loginForm.setReason(messageResources.getMessage("error.CFR.message07"));
            this.logger.info("Reason :07");
            this.logger.info("DESP :" + messageResources.getMessage("error.CFR.message07"));
            this.logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        } finally {
            hDao.closeDBConnections();
        }
    }
}