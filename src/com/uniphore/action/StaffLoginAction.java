package com.uniphore.action;

//import javax.resource.spi.ConnectionManager;
import com.subk.dao.HibernateDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.uniphore.dao.ConnectionManager;
import org.hibernate.Session;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import com.uniphore.forms.StaffLoginForm;
import com.uniphore.forms.Subscription_Form;
//import com.uniphore.forms.RegistrationForm;
//import com.uniphore.forms.Response;
import com.uniphore.gateway.BcoAuth;
import com.uniphore.util.*;

import java.util.List;

import com.uniphore.base64Coder.MasterEncoderDecoder;

/**
 *
 * @author Thaneswaran KC
 *
 */
// I have used BCO login form in staff too...
public class StaffLoginAction extends Action {

    BcoAuth bcoAuth = null;
    FormEntity fe = new FormEntity();
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(StaffLoginAction.class);
        MessageResources messageResources = getResources(request);
        logger.info("#######################Staff Login#######################");
        HttpSession s = null;

        StaffLoginForm loginForm = null;
        StaffLoginForm course = null;
        int Moblen = 0;
        int Pinlen = 0;
        String StaffDBPIN = null;
        String serviceType = null;
        String bcoMobile = null;
        String bcoPin = null;
        try {
            course = (StaffLoginForm) form;
            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
            //course =  new BCOLoginForm();
            //loginForm = new BCOLoginForm();
            loginForm = (StaffLoginForm) form;
            System.out.println("Inside" + loginForm.getServiceType());
            System.out.println("MOBILE" + loginForm.getStaffMobile());
//            System.out.println("PIN" + loginForm.getStaffPin());
            if (loginForm.getServiceType() != null) {
                serviceType = mes.decoder(loginForm.getServiceType());
                loginForm.setServiceType(serviceType);
                System.out.println("Inside1" + loginForm.getServiceType());
            }
            if (loginForm.getStaffMobile() != null) {
                bcoMobile = mes.decoder(loginForm.getStaffMobile());
                loginForm.setStaffMobile(bcoMobile);
                Moblen = bcoMobile.length();
            }
            if (loginForm.getStaffPin() != null) {
                bcoPin = mes.decoder(loginForm.getStaffPin());
                loginForm.setStaffPin(bcoPin);
                Pinlen = bcoPin.length();
            }


            Subscription_Form sf = new Subscription_Form();
            loginForm.setStaffBank(course.getStaffBank());
            loginForm.setStaffDistrict(course.getStaffDistrict());
            loginForm.setStaffID(course.getStaffID());
            loginForm.setStaffName(course.getStaffName());

            if (!loginForm.getServiceType().equalsIgnoreCase("107")) {

                loginForm.setStaffReason("10");
                loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message10"));
                logger.info("Reason :" + "10");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message10"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            if (Moblen != 10) {

                loginForm.setStaffReason("03");
                loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message03"));
                logger.info("Reason :" + "03");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message03"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }


            if (Pinlen != 4) {

                loginForm.setStaffReason("04");
                loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message04"));
                logger.info("Reason :" + "04");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message04"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
//			String key = "THISISASAMPLETRIPLEDESKEY";
//	        TripleDES myEncryptor=null;
//			
//				myEncryptor = new TripleDES(key);
//			
            String secretpin = null;
            //secretpin= myEncryptor.encrypt(loginForm.getBcoPin());
            secretpin = loginForm.getStaffPin();
//	      
//	      System.out.println(" Input PIN :"+loginForm.getBcoPin());
//	      System.out.println(" Convert Input PIN :"+secretpin);



            String id = course.getStaffMobile();

            if (id.trim() == null || course.equals("") || course == null || course.equals(null)) {

                loginForm.setStaffReason("31");
                loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message31"));
                logger.info("Reason :" + "31");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message31"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            try {

                //	course  = (StaffLoginForm)session.load(StaffLoginForm.class,id);

                List status = new HibernateDAO().loadObjectsList("from StaffLoginForm slf  where mobile='" + id + "'");


                System.out.println(status.size());
                StaffLoginForm staffcourse = null;
                for (int i = 0; i < status.size(); i++) {
                    staffcourse = (StaffLoginForm) status.get(i);

                    loginForm.setStaffBank(staffcourse.getStaffBank());
                    loginForm.setStaffPin(staffcourse.getStaffPin());
                    StaffDBPIN = staffcourse.getStaffPin();
                    loginForm.setStaffAccess(staffcourse.getStaffAccess());
                    loginForm.setStaffName(staffcourse.getStaffName());
                    loginForm.setStaffID(staffcourse.getStaffID());



                }
                System.out.println("staffBank" + staffcourse.getStaffBank());
                System.out.println("" + staffcourse.getStaffPin());
                //	System.out.println(""+staffcourse.getStaffPin());
                System.out.println("staffAccess" + staffcourse.getStaffAccess());
                System.out.println("staffName" + staffcourse.getStaffName());
                System.out.println("staffID" + staffcourse.getStaffID());


            } catch (Exception err) {
                System.out.println("ERROR :: " + err);


                loginForm.setStaffReason("31");
                loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message31"));
                logger.info("Reason :" + "31");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message31"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            if (!StaffDBPIN.equals(secretpin)) {
                System.out.println("Login failed");
                System.out.println("course.getBcoPin()" + course.getStaffPin());
                System.out.println("secretpin" + secretpin);

                loginForm.setStaffReason("02");
                loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message02"));
                logger.info("Reason :" + "02");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message02"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");

            }


            System.out.println("course.getstaffPin()" + course.getStaffPin());
            System.out.println("Staff secretpin" + secretpin);

            if (course.getStaffMobile() != null && Moblen == 10 && Pinlen == 4) {
                System.out.println("Login Success");


                loginForm.setStaffReason("00");
                loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message00"));
                logger.info("Reason :" + "00");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message00"));
                logger.info("*****************END*****************");
                return mapping.findForward("Success");
            } else {
                System.out.println("Login failed");

                loginForm.setStaffReason("02");
                loginForm.setStaffDesp("Authentication Failed");
                logger.info("Reason :" + "02");
                logger.info("DESP :" + messageResources.getMessage("error.bcologin.message02"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }


        } //try
        catch (Exception ex) {
            //ExceptionManager.handleDAOException(this.getClass(), ex);

            System.out.println("ERROR :: " + ex);

            loginForm.setStaffReason("31");
            loginForm.setStaffDesp(messageResources.getMessage("error.bcologin.message31"));
            logger.info("Reason :" + "31");
            logger.info("DESP :" + messageResources.getMessage("error.bcologin.message31"));
            logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        }

    }
}
