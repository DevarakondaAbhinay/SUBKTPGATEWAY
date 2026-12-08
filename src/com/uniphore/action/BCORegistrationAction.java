package com.uniphore.action;

import com.subk.dao.HibernateDAO;
import com.subk.util.DateTimeUtil;
import com.uniphore.util.*;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.HibernateException;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Subscription_Form;

public class BCORegistrationAction {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    Logger logger = log.getLogger(ChangeStaffPinAction.class);
    MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();

    public synchronized int registration(HttpServletRequest request, String bcoMobile, String newPin, String staffMobile) throws HibernateException, Exception {

        logger.info("@@@@@@@@@@@@@@@@@@@@@@@@@@@@ BCO REGISTRATION  - ACTION@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
        HibernateDAO hDao = new HibernateDAO();
        try {


            //Validation 1 : Service Provider
            // bcoMobile = mes.decoder(bcoMobile);
            newPin = mes.decoder(newPin);

            String bcoName = "";
            System.out.println("bcoMobile --> " + bcoMobile);
            System.out.println("newPin     --> " + newPin);

            if (bcoMobile == null || bcoMobile.equals("") || newPin == null || newPin.equals("")) {
                request.setAttribute("status", "Inputfail");
                request.setAttribute("error", "Pass all param");
                logger.info("Resp : Pass all param");
                return 1;
            }

            //validate staff mobile number
            if (bcoMobile.length() != 10) {
                request.setAttribute("status", "Invalid_mobilenos");
                request.setAttribute("bcoMobile", bcoMobile);
                request.setAttribute("error", "Mobile Number Should be 10 digit");
                logger.info("Resp : Invalid mobile Number");
                return 1;

            }

            //validate New Pin number
            if (newPin.length() != 4) {
                request.setAttribute("status", "Invalid_Pin");
                request.setAttribute("bcoMobile", bcoMobile);
                request.setAttribute("error", "New Pin Should be 4 digit");
                logger.info("Resp : Invalid Invalid_Pin Number");
                return 1;

            }


            /*     con = ConnectionManager.getHibernateSession("SUBKDB").connection();
             st = con.createStatement();
             String getBcomobile = "select BCO_Name from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
             logger.info(getBcomobile);
             ResultSet rs = st.executeQuery(getBcomobile);
             TransactionDao tDao = new TransactionDao();
             tDao.getBCOName(bcoMobile);
             */

            BCOLoginForm profile = (BCOLoginForm) hDao.loadObjectsList(BCOLoginForm.class, "bcoMobile", bcoMobile);
            if (profile == null) {
                request.setAttribute("status", "Invaild BCO");
                request.setAttribute("bcoMobile", bcoMobile);
                request.setAttribute("error", "Invaild BCO");
                logger.info("Resp : Invaild BCO");
                return 1;
            } else {
                bcoName = profile.getBcoName();
                logger.info("bcoName:" + bcoName);
            }


            /*   if (rs.next()) {
             bcoName = rs.getString(1).toString();
             logger.info("bcoName:" + bcoName);
             } else {
             request.setAttribute("status", "Invaild BCO");
             request.setAttribute("bcoMobile", bcoMobile);
             request.setAttribute("error", "Invaild BCO");
             logger.info("Resp : Invaild BCO");
             return 1;
             }
             */

            String key = "THISISASAMPLETRIPLEDESKEY";
            TripleDES myEncryptor = null;
            try {
                myEncryptor = new TripleDES(key);
            } catch (Exception e) {
                // TODO Auto-generated catch block
                logger.error("Ex:" + e.getMessage());
            }
            String secretpin = null;
            secretpin = myEncryptor.encrypt(newPin);






            BCOLoginForm bcoProfile = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
            bcoProfile.setBcoPin(secretpin);
            bcoProfile.setBcoStatus("Active");
            hDao.saveAndFlush(bcoProfile);











            /*        String qry = "UPDATE BCO_Profile set Is_FPEnabled='Yes',Auth_PIN='" + secretpin + "',Status='Active' where BCO_MobileNo='" + bcoMobile + "'";
             logger.info(qry);
             System.out.println("Query bco Update : " + qry);
             st.executeUpdate(qry);
             */


            request.setAttribute("bcoMobile", bcoMobile);
            request.setAttribute("bcoName", bcoName);
            request.setAttribute("status", "SUCCESS");
            logger.info("Resp :update success");


            Subscription_Form subscription = (Subscription_Form) hDao.loadObject(Subscription_Form.class, bcoMobile);
            if (subscription == null) {
                subscription = new Subscription_Form();
                subscription.setMobilemNumber(bcoMobile);
                subscription.setIsReg(1);
                subscription.setReEnrollAccess('0');
                subscription.setPinscrReg(1);
                subscription.setOptscrLang("01");
                subscription.setRegisteredBy(staffMobile);
                subscription.setRegisteredDatetime(DateTimeUtil.getDateTime());
                hDao.saveOrUpdateObject(subscription);

            } else {
                subscription = new Subscription_Form();
//                subscription.setMobilemNumber(bcoMobile);
//                subscription.setIsReg(1);
                subscription.setReEnrollAccess('1');
                subscription.setPinscrReg(1);
                subscription.setOptscrLang("01");
                subscription.setRegisteredBy(staffMobile);
                subscription.setRegisteredDatetime(DateTimeUtil.getDateTime());
                hDao.saveAndFlush(subscription);
            }


            /*       String getsubscriptionBcomobile = "select MobileNumber from Subscription where MobileNumber='" + bcoMobile + "'";
             rs = st.executeQuery(getsubscriptionBcomobile);
             System.out.println("getsubscriptionBcomobile query" + getsubscriptionBcomobile);
             if (rs.next()) {
             logger.info("Subscription : " + bcoMobile + " already exists.");
             System.out.println("update Subscription set ReEnroll_Access=1,PinReg=1,Opt_Lang='01',RegisteredBY='" + staffMobile + "',RegisteredDateTime=convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':','') where MobileNumber='" + bcoMobile + "'");
             st.executeUpdate("update Subscription set ReEnroll_Access=1,PinReg=1,Opt_Lang='01',RegisteredBY='" + staffMobile + "',RegisteredDateTime=convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':','') where MobileNumber='" + bcoMobile + "'");
             //smt.executeUpdate("insert into Subscription(MobileNumber,IsReg,PinReg,Opt_Lang,RegisteredBY,RegisteredDateTime) values('"+cusMobile+"',0,1,'01','"+bcoMobile+"',getDate())");
             //smt.executeUpdate("insert into Subscription(MobileNumber,IsReg,PinReg,Opt_Lang,RegisteredBY,RegisteredDateTime) values('"+cusMobile+"',0,1,'01','"+bcoMobile+"',convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''))");
             //change 29112011

             } else {
             logger.info("insert into Subscription(MobileNumber,ReEnroll_Access,PinReg,Opt_Lang,RegisteredBY,RegisteredDateTime) values('" + bcoMobile + "'1,,1,'01','" + staffMobile + "',convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''))");
             System.out.println("insert into Subscription(MobileNumber,IsReg,ReEnroll_Access,PinReg,Opt_Lang,RegisteredBY,RegisteredDateTime) values('" + bcoMobile + "',1,0,1,'01','" + staffMobile + "',convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''))");
             st.executeUpdate("insert into Subscription(MobileNumber,IsReg,ReEnroll_Access,PinReg,Opt_Lang,RegisteredBY,RegisteredDateTime) values('" + bcoMobile + "',1,0,1,'01','" + staffMobile + "',convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''))");
             }
             */

        } catch (Exception e) {
            request.setAttribute("status", "fail");
            request.setAttribute("error", "Improper Input");
            logger.info(e + "");
        } finally {
            hDao.closeDBConnections();

        }

        return 1;
    }
}
