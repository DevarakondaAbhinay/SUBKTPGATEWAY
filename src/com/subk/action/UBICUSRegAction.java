package com.subk.action;

import com.uniphore.action.*;
import com.subk.dao.CustomerRegistrationDao;
import com.subk.dao.HibernateDAO;
import com.subk.util.DateTimeUtil;
import com.subk.util.FingerPrint;
import com.subk.validator.TransactionValidator;

//import javax.resource.spi.ConnectionManager;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.CustomerFPRegWithPINForm;
import com.uniphore.forms.Subscription_Form;
//import com.uniphore.forms.RegistrationForm;
//import com.uniphore.forms.Response;
import com.uniphore.util.*;

import java.util.List;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import java.util.HashMap;

/**
 *
 * @author Thaneswaran KC
 *
 */
// I have used BCO login form in staff too...
public class UBICUSRegAction extends Action {
    //BcoAuth bcoAuth=null;
    //BcoAuth bcoAuth1=null;
    //FormEntity fe=new FormEntity();

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger = log.getLogger(CUSFPRegAction.class);
        MessageResources messageResources = getResources(request);
        logger.info("#######################CUS FP REG WITH PIN#######################");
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
                logger.info("Reason :10");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message10"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            if (Moblen != 10) {
                loginForm.setReturncode("03");
                loginForm.setReason(messageResources.getMessage("error.CFR.message03"));
                logger.info("Reason :03");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message03"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            if (MasterEncoderDecoder.decoder(loginForm.getCusPin()).length() != 4) {
                loginForm.setReturncode("04");
                loginForm.setReason(messageResources.getMessage("error.CFR.message04"));
                logger.info("Reason :04");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message04"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            String id = cusMobile;

            if ((((String) id).trim() == null) || (course.equals("")) || (course == null) || (course.equals(null))) {
                loginForm.setReturncode("07");
                loginForm.setReason(messageResources.getMessage("error.CFR.message07"));
                logger.info("Reason :07");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message07"));
                logger.info("*****************END*****************");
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
                logger.info("bco serviceProvider " + serviceProvider);

                villageID = bcoDetails.getVillageID();
                solID = bcoDetails.getBranchID();
                solID_sno = bcoDetails.getBranchID_sno();

                logger.info("VillageID:" + villageID);
                logger.info("SolID:" + solID);
                logger.info("SolID_sno:" + solID_sno);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                loginForm.setReturncode("09");
                loginForm.setReason(messageResources.getMessage("error.CFR.message09"));
                logger.info("Reason :09");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message09"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            System.out.println("Trace3");
            List status = null;
            ActionForward localActionForward4;




            if ("YES".equalsIgnoreCase(regFPFlag)) {
                try {
                    String fp_Through_TP = messageResources.getMessage("FP_TP");
                    String fp_Server_Url = messageResources.getMessage("BIOMETRIC_SERVICE_URL");
                    if ((fp_Through_TP != null) && (fp_Through_TP.equalsIgnoreCase("1"))) {
                        if (course.getFingerPrint() == null) {
                            course.setReason("Missed CustomerFP");
                            logger.info("Missed CustomerFP");
                            logger.info("*****************END*****************");
                            return mapping.findForward("missed_CustomerFP");
                        }
                        FingerPrint fpObj = new FingerPrint(this.logger);

                        HashMap regStatusHM = fpObj.fpRegisration(fp_Server_Url, bcoID, (String) id, course.getFingerPrint(), villageID);
                        String responseCode = regStatusHM.get("STATUS").toString();
                        if (!responseCode.equalsIgnoreCase("00")) {
                            String reason = regStatusHM.get("REASON").toString();
                            course.setReturncode(responseCode);
                            course.setReason(reason);
                            logger.info("Customer regisration failed:" + reason);
                            logger.info("*****************END*****************");
                            return mapping.findForward("Fail");
                        }
                    }
                } catch (Exception e) {
                    String fp_Server_Url;
                    logger.error("Exception while verifying FP:" + e.getMessage());
                    course.setReturncode("S5");
                    course.setReason("Unable Update FP");
                    logger.info("Unable Update FP");
                    logger.info("*****************END*****************");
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
//                if (!status.isEmpty()) {
//                    logger.info("BCO Mobile Number : " + bcoMobile);
//                    logger.info("Customer Mobile Number : " + cusMobile);
//                    logger.info("PIN : " + course.getCusPin());
//                    updateStatus = 5;
//
//                    CustomerProfileDao cDao = new CustomerProfileDao();
//                    boolean rslt = cDao.updateCusRegStatus(cusMobile, Integer.valueOf(bcoID).intValue(), "YES", secretpin, bcoDetails.getHubID());
//                    logger.info("Customer profile update:" + rslt);
//                } else {
                    logger.info("New Customer");

                    updateStatus = 4;

                    try{
                    CustomerRegistrationDao cDao = new CustomerRegistrationDao();
                    boolean rslt = cDao.insertCusProfile(cusMobile, secretpin, Integer.valueOf(bcoID).intValue(), bcoDetails.getHubID(), serviceProvider);
                    logger.info("customer insertion status:" + rslt);
//                }
                    }catch(Exception e){
                        logger.error("Ex:"+e.getMessage());
                    }
                subscription = new Subscription_Form();

                status = hDao.loadObjectsList(Subscription_Form.class, "mobilemNumber", course.getCusMobileNo());
                logger.info("SSSize : " + status.size());
              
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
                    logger.error("Ex:" + e.getMessage());
                }


                logger.info("Registration Success");
                loginForm.setReturncode("00");
                loginForm.setReason("SUCCESS");
                logger.info("Reason :00");

                logger.info("*****************END*****************");
                return mapping.findForward("Success");
            }

            System.out.println("Login failed");

            loginForm.setReturncode("02");
            loginForm.setReason("Authentication Failed");
            logger.info("Reason :02");
            logger.info("RESP :" + messageResources.getMessage("error.CFR.message02"));
            logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        } catch (Exception ex) {
            Object id;
            System.out.println("ERROR :: " + ex.getMessage());

            loginForm.setReturncode("07");
            loginForm.setReason(messageResources.getMessage("error.CFR.message07"));
            logger.info("Reason :07");
            logger.info("DESP :" + messageResources.getMessage("error.CFR.message07"));
            logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        } finally {
            hDao.closeDBConnections();
        }
    }
}