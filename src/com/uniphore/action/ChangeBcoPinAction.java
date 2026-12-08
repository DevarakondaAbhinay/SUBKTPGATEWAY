package com.uniphore.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.TransactionDao;
import com.subk.validator.TransactionValidator;
import com.uniphore.util.*;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.HibernateException;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.dao.ConnectionManager;

public class ChangeBcoPinAction {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    Logger logger = log.getLogger(ChangeStaffPinAction.class);
    MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();

    public synchronized int changeBcoPin(HttpServletRequest request, String bcoMobile, String bcoPin, String newPin) throws HibernateException, Exception {

        logger.info("@@@@@@@@@@@@@@@@@@@@@@@@@@@@CHANGE BCO PIN - ACTION@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
        TransactionValidator tValidator = new TransactionValidator();
        try {


            //Validation 1 : Service Provider
            bcoMobile = mes.decoder(bcoMobile);
            bcoPin = mes.decoder(bcoPin);
            newPin = mes.decoder(newPin);
            String bcoName = "";
            String bcoOldPin = "";
            System.out.println("Trans type --> " + bcoMobile);
            System.out.println("newPin     --> " + newPin);

            if (bcoMobile == null || bcoMobile.equals("") || bcoPin == null || bcoPin.equals("") || newPin == null || newPin.equals("")) {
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
            //validate  Pin number
            if (bcoPin.length() != 4) {
                request.setAttribute("status", "Invalid_Pin");
                request.setAttribute("bcoMobile", bcoMobile);
                request.setAttribute("error", "Pin Should be 4 digit");
                logger.info("Resp : Invalid Invalid_Pin Number");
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
            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                request.setAttribute("status", "Invaild BCO");
                request.setAttribute("bcoMobile", bcoMobile);
                request.setAttribute("error", "Invaild BCO Pin");
                logger.info("Resp : Invaild BCO Pin");
                return 1;
            }

            /*      String getBcomobile = "select BCO_Name,Auth_PIN from BCO_Profile where BCO_MobileNo='" + bcoMobile + "'";
             logger.info(getBcomobile);
             ResultSet rs = st.executeQuery(getBcomobile);
             if (rs.next()) {
             bcoName = rs.getString("BCO_Name").toString();
             bcoOldPin = rs.getString("Auth_PIN").toString();
             logger.info("bcoName:" + bcoName);

             } else {
             request.setAttribute("status", "Invaild BCO");
             request.setAttribute("bcoMobile", bcoMobile);
             request.setAttribute("error", "Invaild BCO");
             logger.info("Resp : Invaild BCO");
             return 1;
             }

             String key = "THISISASAMPLETRIPLEDESKEY";
             TripleDES myEncryptor = null;
             try {
             myEncryptor = new TripleDES(key);
             } catch (Exception e) {
             e.printStackTrace();
             }
             String secretpin = null;
             secretpin = myEncryptor.encrypt(newPin);

             try {
             if (!myEncryptor.encrypt(bcoPin).equalsIgnoreCase(bcoOldPin)) {
             request.setAttribute("status", "Invaild BCO");
             request.setAttribute("bcoMobile", bcoMobile);
             request.setAttribute("error", "Invaild BCO Pin");
             logger.info("Resp : Invaild BCO Pin");
             return 1;
             }

             } catch (Exception e) {
             e.printStackTrace();
             }
             */
            //update SP Pin
//            String qry = "update  BCO_Profile set Auth_PIN='" + secretpin + "' where BCO_MobileNo='" + bcoMobile + "'";
//            logger.info(qry);
//            System.out.println("Query Rslt : " + qry);
//            st.executeUpdate(qry);


            BCOProfileDao profileDao = new BCOProfileDao();
            boolean rslt = profileDao.updateBcoPin(bcoMobile, newPin);
            if (!rslt) {
                request.setAttribute("status", "fail");
                request.setAttribute("error", "Unable to update pin");
                return 1;
            }



            request.setAttribute("bcoMobile", bcoMobile);
            request.setAttribute("bcoName", bcoName);
            request.setAttribute("status", "SUCCESS");
            logger.info("Resp :update success");
            //request.setAttribute("serviceProvider", res.substring(0, res.length()-1));
        } catch (Exception e) {
            request.setAttribute("status", "fail");
            request.setAttribute("error", "Improper Input");
            logger.info(e + "");
        }
        return 1;
    }
}
