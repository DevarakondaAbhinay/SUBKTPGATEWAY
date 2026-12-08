package com.uniphore.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.CustomerRegistrationDao;
import com.subk.dao.CustomerProfileDao;
import com.subk.dao.HibernateDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import com.uniphore.forms.CustomerFPRegForm;

import java.util.List;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;

/**
 *
 * @author Thaneswaran KC
 *
 */
// I have used BCO login form in staff too...
public class CUSFPRegAction extends Action {
    //BcoAuth bcoAuth=null;
    //BcoAuth bcoAuth1=null;
    //FormEntity fe=new FormEntity();

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(CUSFPRegAction.class);
        MessageResources messageResources = getResources(request);
        logger.info("#######################CUS FP REG#######################");
        HttpSession s = null;

        CustomerFPRegForm loginForm = null;
        CustomerFPRegForm course = null;
        int Moblen = 0;
        int Pinlen = 0;
        String StaffDBPIN = null;
        String serviceType = null;
        String regFPFlag = null;
        String cusMobile = null;
        String channel = null;
        HibernateDAO hDao = new HibernateDAO();
        CustomerRegistrationDao cDao = new CustomerRegistrationDao();
        try {
            course = (CustomerFPRegForm) form;
            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
            loginForm = (CustomerFPRegForm) form;
            System.out.println("Inside" + loginForm.getServiceType());
            System.out.println("MOBILE" + loginForm.getCusMobileNo());
//            System.out.println("PIN" + loginForm.getCusPin());
            System.out.println("bank" + loginForm.getBankAssociated());
            if (loginForm.getServiceType() != null) {
                serviceType = mes.decoder(loginForm.getServiceType());
                loginForm.setServiceType(serviceType);
                System.out.println("Inside1" + loginForm.getServiceType());
            }
            if (loginForm.getCusMobileNo() != null) {
                cusMobile = mes.decoder(loginForm.getCusMobileNo());
                loginForm.setCusMobileNo(cusMobile);
                Moblen = cusMobile.length();
                System.out.println("cusMobile" + cusMobile);
            }
            if (loginForm.getRegFPFlag() != null) {
                regFPFlag = mes.decoder(loginForm.getRegFPFlag());
                loginForm.setRegFPFlag(regFPFlag);
                loginForm.getRegFPFlag();

            }
            if (loginForm.getChannel() != null) {
                channel = mes.decoder(loginForm.getChannel());
                loginForm.setBcoMobile(channel);
                System.out.println("Channel : " + channel);
            }


            if (!loginForm.getServiceType().equalsIgnoreCase("108")) {

                loginForm.setReturncode("10");
                loginForm.setReason(messageResources.getMessage("error.CFR.message10"));
                logger.info("Reason :" + "10");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message10"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
            if (Moblen != 10) {

                loginForm.setReturncode("03");
                loginForm.setReason(messageResources.getMessage("error.CFR.message03"));
                logger.info("Reason :" + "03");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message03"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");

            }


            String id = cusMobile;

            if (id.trim() == null || course.equals("") || course == null || course.equals(null)) {

                loginForm.setReturncode("07");
                loginForm.setReason(messageResources.getMessage("error.CFR.message07"));
                logger.info("Reason :" + "07");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            try {

                //	course  = (CFRForm)session.load(StaffLoginForm.class,id);
//                List status = hDao.createQuery("from CustomerFPRegForm cfr  where Cus_MobileNo='" + id + "'").list();
                List status = hDao.loadObjectsList(CustomerFPRegForm.class, "Cus_MobileNo", id);

                System.out.println(status.size());

                for (int i = 0; i < status.size(); i++) {
                    CustomerFPRegForm cusFPcourse = (CustomerFPRegForm) status.get(i);

                    loginForm.setBankAssociated(cusFPcourse.getBankAssociated());
                    loginForm.setCusName(cusFPcourse.getCusName());


                }



            } catch (Exception err) {
                System.out.println("ERROR :: " + err);


                loginForm.setReturncode("07");
                loginForm.setReason(messageResources.getMessage("error.CFR.message07"));
                logger.info("Reason :" + "07");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message07"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }



            if (course.getCusMobileNo() != null && Moblen == 10) {
                CustomerFPRegForm st = new CustomerFPRegForm();
                CustomerFPRegForm stcourse = new CustomerFPRegForm();
                stcourse = (CustomerFPRegForm) hDao.loadObject(CustomerFPRegForm.class, id);
                stcourse.setCusMobileNo(id);
                if (regFPFlag.equalsIgnoreCase("yes")) {
                    stcourse.setRegFPFlag("YES");
                } else {
                    stcourse.setRegFPFlag("NO");
                }

                hDao.updateAndFlush(stcourse);

                String qry = "";
                String cusID = "";
                String bcoID = "", bcoMobile = "";

                try {
                    /*             ResultSet rs2 = stt.executeQuery("select Customer_ID,BCO_ID from Cus_Profile where Cus_mobileNo='" + cusMobile + "'");
                     if (rs2.next()) {
                     cusID = rs2.getString(1);
                     bcoID = rs2.getString(2);
                     System.out.println("bcoID:" + bcoID);
                     System.out.println("CusID:" + cusID);
                     }
                     rs2 = stt.executeQuery("select BCO_MobileNo from Bco_Profile where BCO_ID='" + bcoID + "'");
                     if (rs2.next()) {
                     bcoMobile = rs2.getString(1);
                     System.out.println("bcoMobile:" + bcoMobile);
                     }
                     */
                    Customer_DetailsActionForm custDetailsForm = new CustomerProfileDao().getCustomerProfile(cusMobile);
                    if (custDetailsForm == null) {
                        cusID = String.valueOf(custDetailsForm.getCustomerID());
                        bcoID = String.valueOf(custDetailsForm.getBcoID());
                    }
                    BCOLoginForm bcoProfile = new BCOProfileDao().getBcoProfile(bcoID);
                    bcoMobile = bcoProfile.getBcoMobile();
                    cDao.insertCustStatusHist(cusID, cusMobile, "4", channel, bcoMobile);
//                    qry = "insert into CUST_STATUS_HIST(Customer_ID,Cus_MobileNo,Created_DateTime,Status_ID,Channel,Initiated_By) values(" + cusID + "," + cusMobile + ",convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''),'4','" + channel.toUpperCase() + "','" + bcoMobile + "')";
//                    logger.info(qry);
//                    stt.executeUpdate(qry);

                } catch (Exception e) {
                    logger.error(e + "");
                    System.out.println(e + "");
                }
                System.out.println("update Success");
                logger.info("update Success");
                loginForm.setReturncode("00");
                loginForm.setReason(messageResources.getMessage("error.CFR.message00"));
                logger.info("Reason :" + "00");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message00"));
                logger.info("*****************END*****************");
                return mapping.findForward("Success");
            } else {
                System.out.println("Login failed");
                loginForm.setReturncode("02");
                loginForm.setReason("Authentication Failed");
                logger.info("Reason :" + "02");
                logger.info("DESP :" + messageResources.getMessage("error.CFR.message02"));
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }
        } //try
        catch (Exception ex) {
            System.out.println("ERROR :: " + ex);
            loginForm.setReturncode("07");
            loginForm.setReason(messageResources.getMessage("error.CFR.message07"));
            logger.info("Reason :" + "07");
            logger.info("DESP :" + messageResources.getMessage("error.CFR.message07"));
            logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        } finally {

            hDao.closeDBConnections();
        }

    }
}
