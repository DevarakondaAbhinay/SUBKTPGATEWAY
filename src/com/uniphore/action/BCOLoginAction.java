package com.uniphore.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.encryption.Base64CoderForAES;
import com.subk.encryption.Encrypter2;
import com.subk.encryption.RSA_Algorithm;
import com.subk.form.AgentPasswordDetails;
import com.subk.util.DateTimeUtil;
import com.subk.validator.PasswordValidator;
import com.uniphore.base64Coder.Base64Coder;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;

import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Subscription_Form;
//import com.uniphore.forms.RegistrationForm;
//import com.uniphore.forms.Response;
import com.uniphore.util.*;


import com.uniphore.base64Coder.MasterEncoderDecoder;
import java.security.KeyPair;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

/**
 *
 * @author Thaneswaran KC
 *
 */
public class BCOLoginAction extends Action {

    //FormEntity fe=new FormEntity();
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String key = rb.getString("tripleDESKey");

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
//        Session session = null;
//        final String application_name = "SUBKDB";
        MessageResources messageResources = getResources(request);
        //logger.info(messageResources.getMessage("login.serviceType"));
        HttpSession s = null;
        TripleDES tres = new TripleDES(key);
        logger = log.getLogger(BCOLoginAction.class);
        //bcoAuth=new BcoAuth(application_name);

        logger.info("#######################Enter BCO Login#######################");
        logger.info(request);
        //Connection conn=bcoAuth.conn;
        //logger.info(" conn Success ::"+bcoAuth.conn);
        //logger.info(" session ::"+bcoAuth.session);
//        session = ConnectionManager.getHibernateSession(application_name);

//        logger.info(" session ::" + session);
        HttpSession session = request.getSession();
        System.out.println(session.getId());    
        BCOLoginForm loginForm = null;
        BCOLoginForm course = null;
        BCOLoginForm bcoFloat = null;
        int Moblen = 0;
        String serviceType = null;
        String bcoMobile = null;
        String bcoPin = null;
        HibernateDAO hDao=new HibernateDAO();
        String sysMacID = null;
        try {
            course = (BCOLoginForm) form;
            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
            //course =  new BCOLoginForm();
            //loginForm = new BCOLoginForm();
            loginForm = (BCOLoginForm) form;
            logger.info("Inside" + loginForm.getServiceType());
            if (loginForm.getServiceType() != null) {
                serviceType = tres.decrypt(loginForm.getServiceType());
                loginForm.setServiceType(serviceType);
                logger.info("serviceType" + loginForm.getServiceType());
            }
            if (loginForm.getBcoMobile() != null) {
                bcoMobile = tres.decrypt(loginForm.getBcoMobile());
                loginForm.setBcoMobile(bcoMobile);
                logger.info("bcoMobile" + bcoMobile);
            }
            if (loginForm.getBcoPin() != null) {
                bcoPin = tres.decrypt(loginForm.getBcoPin());
                loginForm.setBcoPin(bcoPin);
//                logger.info("bcoPin" + bcoPin);
            }
            PasswordValidator passwordValidator=new PasswordValidator();
            if(!passwordValidator.isValidPassword(bcoPin)){
                loginForm.setBcoBank(course.getBcoBank());
                loginForm.setBcoDistrict(course.getBcoDistrict());
                loginForm.setBcoID(course.getBcoID());
                loginForm.setBcoLocation(course.getBcoLocation());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoState(course.getBcoState());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoReason("17");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message17"));
                logger.info("Reason :" + "17");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message17"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            
            sysMacID=loginForm.getSysMacID();
            Moblen = bcoMobile.length();
            Subscription_Form sf = new Subscription_Form();
            if (!loginForm.getServiceType().equalsIgnoreCase("105")) {
                loginForm.setBcoBank(course.getBcoBank());
                loginForm.setBcoDistrict(course.getBcoDistrict());
                loginForm.setBcoID(course.getBcoID());
                loginForm.setBcoLocation(course.getBcoLocation());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoState(course.getBcoState());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoReason("10");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message10"));
                logger.info("Reason :" + "10");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message10"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            if (Moblen != 10) {
                loginForm.setBcoBank(course.getBcoBank());
                loginForm.setBcoDistrict(course.getBcoDistrict());
                loginForm.setBcoID(course.getBcoID());
                loginForm.setBcoLocation(course.getBcoLocation());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoState(course.getBcoState());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoReason("03");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message03"));
                logger.info("Reason :" + "03");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message03"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }


            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;

            myEncryptor = new TripleDES(key);

            String secretpin = null;
            secretpin = myEncryptor.encrypt(loginForm.getBcoPin());
            //logger.info(secretpin);
//            logger.info(" Input PIN :" + loginForm.getBcoPin());
//            logger.info(" Convert Input PIN :" + secretpin);
//            logger.info(" Convert Input PIN :" + secretpin);
//            logger.info(" Input PIN :" + loginForm.getBcoPin());

            String id = course.getBcoMobile();

            if (id.trim() == null || course.equals("") || course == null || course.equals(null)) {
                loginForm.setBcoBank(course.getBcoBank());
                loginForm.setBcoDistrict(course.getBcoDistrict());
                loginForm.setBcoID(course.getBcoID());
                loginForm.setBcoLocation(course.getBcoLocation());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoState(course.getBcoState());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoReason("07");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message07"));
                logger.info("Reason :" + "07");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            try {
                course = (BCOLoginForm)hDao.loadObject(BCOLoginForm.class, id);
            } catch (Exception err) {
                logger.info("ERROR :: " + err);

                //loginForm.setBcoBank(course.getBcoBank());
                //loginForm.setBcoDistrict(course.getBcoDistrict());
                //loginForm.setBcoID(course.getBcoID());
                //loginForm.setBcoLocation(course.getBcoLocation());
                //loginForm.setBcoName(course.getBcoName());
                //loginForm.setBcoState(course.getBcoState());
                //loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoReason("DB01");
                //sreni
                //loginForm.setBcoDesp("Application is in Maintanace!!!Please Try after aometime!!!");
               loginForm.setBcoDesp(messageResources.getMessage("error.dbconnection.message01"));
                logger.info("Reason :" + "DB01");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }


            //	else
            //{

            //here checkig whether the Agent(SKO/BCO) having Password Policy or not
            List passwordDetailsList=hDao.loadObjectsList(AgentPasswordDetails.class, "agentId", course.getBcoID());
            if(passwordDetailsList.isEmpty()){
                loginForm.setBcoReason("15");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message15"));
                logger.info("Reason :" + "15");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message15"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            //here checking whether the Agent (SKO/BCO) having Password Status is Active or not
            AgentPasswordDetails agentPasswordDetails=(AgentPasswordDetails)passwordDetailsList.get(0);
            if(agentPasswordDetails.getPasswordStatus().equalsIgnoreCase("InActive")){
                loginForm.setBcoReason("16");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message16"));
                logger.info("Reason :" + "16");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message16"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            
            if (!course.getBcoPin().equals(secretpin)) {
                //here the code changes related to checking and change Passsword Status to InActive when Failed Login attempts reached max failed attempts
                if(agentPasswordDetails.getFailedLoginAttempts()>=2){
                   agentPasswordDetails.setPasswordStatus("InActive"); 
                }else{
                   agentPasswordDetails.setFailedLoginAttempts(agentPasswordDetails.getFailedLoginAttempts()+1);
                }
                hDao.saveOrUpdateObject(agentPasswordDetails);
                
                logger.info("Login failed");
//                logger.info("course.getBcoPin()" + course.getBcoPin());
//                logger.info("secretpin" + secretpin);
//                loginForm.setBcoBank(course.getBcoBank());
//                loginForm.setBcoDistrict(course.getBcoDistrict());
//                loginForm.setBcoID(course.getBcoID());
//                loginForm.setBcoLocation(course.getBcoLocation());
//                loginForm.setBcoName(course.getBcoName());
//                loginForm.setBcoState(course.getBcoState());
//                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoReason("02");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message02"));
                logger.info("Reason :" + "02");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message02"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");

            }

            if (course.getBcoStatus().equalsIgnoreCase("InActive") || course.getBcoStatus().equalsIgnoreCase("") || course.getBcoStatus() == null) {
                loginForm.setBcoBank(course.getBcoBank());
                loginForm.setBcoDistrict(course.getBcoDistrict());
                loginForm.setBcoID(course.getBcoID());
                loginForm.setBcoLocation(course.getBcoLocation());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoState(course.getBcoState());
                loginForm.setBcoName(course.getBcoName());
                
                if(course.getSubkStatus() != null || !("null".equalsIgnoreCase(course.getSubkStatus()))){
                    loginForm.setBcoReason("14");
                    loginForm.setBcoDesp("Agent is "+course.getSubkStatus());
                    logger.info("Reason :" + "14");
                    logger.info("DESP :" + "Agent is "+course.getSubkStatus());
                }else{
                   loginForm.setBcoReason("14");
                   loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message14")); 
                   logger.info("Reason :" + "14");
                   logger.info("DESP :" + messageResources.getMessage("error.bcologin.message14"));
                }
                
                
                
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

//            logger.info("course.getBcoPin()" + course.getBcoPin());
//            logger.info("secretpin" + secretpin);

            if (course.getBcoMobile() != null && Moblen == 10  && course.getBcoStatus().equalsIgnoreCase("Active")) {
                              
                logger.info("Login Success");
                //here the code changes related to Fail Login Attempts count to 0 when Login Succes Attempt becoz of for next checking the consecutive Fail Attempts
                agentPasswordDetails.setFailedLoginAttempts(0);
                hDao.saveOrUpdateObject(agentPasswordDetails);
                
                loginForm.setBcoBank(course.getBcoBank());
                loginForm.setBcoDistrict(course.getBcoDistrict());
                loginForm.setBcoID(course.getBcoID());
                loginForm.setBcoLocation(course.getBcoLocation());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setBcoState(course.getBcoState());
                loginForm.setBcoName(course.getBcoName());
                loginForm.setFsAuthRequired(course.getFsAuthRequired());
                loginForm.setBcoMandal(course.getBcoMandal());
                loginForm.setPincode(course.getPincode());
                loginForm.setAgentLastLogin(course.getAgentLastLogin());
                loginForm.setIsFirstTimeLogin(course.isIsFirstTimeLogin());
                loginForm.setIsAggrementAccepted(course.isIsAggrementAccepted());
                loginForm.setIsFPCaptured(course.isIsFPCaptured());
                loginForm.setImeiNumber(course.getImeiNumber());
                loginForm.setAndroidId(course.getAndroidId());
                loginForm.setValidateIMEIandAndroidId(course.isValidateIMEIandAndroidId());
                loginForm.setIsOneTimeFeePaid(course.isIsOneTimeFeePaid());
                if(course.getAadhaarNo()!=null)
                loginForm.setAadhaarNo("XXXXXXXX"+course.getAadhaarNo().substring(course.getAadhaarNo().length()-4, course.getAadhaarNo().length()));
                //here the code changes related to checking the except first login , for all remaining cases to calculating the AuthPin Expiry Near Days
                if(!loginForm.isIsFirstTimeLogin()){
                    long diffDays=DateTimeUtil.differenceDaysBetweenTwodates(new Date(), agentPasswordDetails.getUpdatedDatetime());
                    logger.info("diffDays="+diffDays);
                    long authPinExpiryNearByDays=agentPasswordDetails.getExpiryDays()-diffDays;
                    if(authPinExpiryNearByDays>=0)
                    loginForm.setAuthPinExpiryNearByDays(authPinExpiryNearByDays);
                }
                
                if(course.isIsVaccinationCompleted()){
                    loginForm.setIsVaccinationCompleted(course.isIsVaccinationCompleted());
                }else{
                    if(course.getVaccinationDatetime()!=null){
                        long diffDays=DateTimeUtil.differenceDaysBetweenTwodates(new Date(), course.getVaccinationDatetime());
                        logger.info("Vaccination diffDays="+diffDays);
                        if(diffDays>=10)
                            loginForm.setIsVaccinationCompleted(false);
                        else
                            loginForm.setIsVaccinationCompleted(true);
                    }else
                        loginForm.setIsVaccinationCompleted(false);
                }
                //get the BCO cuurent float.

                BCOFloatForm BcoFloat = new BCOFloatForm();


                logger.info("BCO ID" + course.getBcoID());


                try {
                    BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(course.getBcoID()));
                    //BcoFloat=(BCOFloatForm) session_subk.load(BCOFloatForm.class,BCOID);

                    float currentFloat = BcoFloat.getCurrentFloatAmount();
                    logger.info("BCO ID currentFloat" + currentFloat);
                    loginForm.setCurrentFloat(currentFloat);
                    float allowedFloat = BcoFloat.getAllowedFloat();
                    logger.info("BCO ID allowedFloat"+allowedFloat);
                    if(allowedFloat<=0){
                        loginForm.setFloatStatus("Inactive");
                    }else{
                        
                        loginForm.setFloatStatus("Active");
                    }
                } catch (Exception floaterr) {
                    loginForm.setCurrentFloat(000);
                    logger.info("floaterr" + floaterr);
                }


                BCOProfileDao bDao = new BCOProfileDao();
                if (bDao.isBioAuthEnabled(course.getBcoID())) {
                    loginForm.setFpAuthication("YES");
                }
                logger.info("SYSTEMMACID:"+sysMacID);
                bDao.updateSystemMacId(sysMacID,course.getBcoID());
                /*KeyPair keyPair=RSA_Algorithm.getKeyPair();
                if(keyPair!=null)
                {
                    byte[] kPublic=RSA_Algorithm.getPublicKeyInBytes(keyPair);
                    byte[] kPrivate=RSA_Algorithm.getPrivateKeyInBytes(keyPair);
                    if(!bDao.updateAEPS_RSA_Keys(new String(Base64Coder.encode(kPublic)), new String(Base64Coder.encode(kPrivate)),course.getBcoID()))
                        logger.info("AEPS RSA Keys not yet updated");
                    else
                        logger.info("AEPS RSA Keys  updated"); 
                    loginForm.setRsaPublicKey(new String(Base64Coder.encode(kPublic)));
                } */
                
                //AEPS encryption Related code to be here
                Encrypter2 e=new Encrypter2();
                //Session Key generation
                byte[] sessionKey=e.generateSessionKey();
                
                if(!bDao.updateAEPSEncryptorKey(new String(Base64CoderForAES.encode(sessionKey)), course.getBcoID()))
                  logger.info("AEPSEncryptorKey not yet updated");
                else
                   logger.info("AEPSEncryptorKey  updated"); 
                //Session Key encrypt with BCO PIN,here BCOPIN is key & randomkey is data
                StringBuilder sb=new StringBuilder();
                sb.append(bcoPin);sb.append(bcoPin);sb.append(bcoPin);sb.append(bcoPin);
                byte[] AEPSEncryptedKey=e.encryptUsingSessionKey(sb.toString().getBytes(), sessionKey);
            
                loginForm.setEncryptedKey(new String(Base64CoderForAES.encode(AEPSEncryptedKey)));
                loginForm.setAndroidId(session.getId());
                session.setAttribute("accessToken", session.getId());
                ///////
                loginForm.setBcoReason("00");
                loginForm.setBcoDesp(messageResources.getMessage("error.bcologin.message00"));
                //  System.out.println("chenna "+request.getAttribute("channelForRes").toString());
                logger.info("Reason :" + "00");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message00"));
                logger.info("*****************END*****************");
                response.addHeader("sessionId",session.getId());
                return mapping.findForward("Success");
            } else {
                logger.info("Login failed");
//                loginForm.setBcoBank(course.getBcoBank());
//                loginForm.setBcoDistrict(course.getBcoDistrict());
//                loginForm.setBcoID(course.getBcoID());
//                loginForm.setBcoLocation(course.getBcoLocation());
//                loginForm.setBcoName(course.getBcoName());
//                loginForm.setBcoState(course.getBcoState());
//                loginForm.setBcoName(course.getBcoName());
//                loginForm.setFsAuthRequired(course.getFsAuthRequired());
                loginForm.setBcoReason("02");
                loginForm.setBcoDesp("Invalid username or password");
                logger.info("Reason :" + "02");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message02"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }


        } //try
        catch (Exception ex) {
            //ExceptionManager.handleDAOException(this.getClass(), ex);

            logger.info("ERROR :: " + ex);

            loginForm.setBcoReason("DB02");
            loginForm.setBcoDesp(messageResources.getMessage("error.dbconnection.message02"));
            logger.info("Reason :" + "07");
            logger.info("DESP :" + messageResources.getMessage(ex.getMessage()));
            logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        } finally {
          hDao.closeDBConnections();

        }

    }
}
