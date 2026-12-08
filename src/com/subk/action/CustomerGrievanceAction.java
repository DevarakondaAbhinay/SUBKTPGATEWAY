/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.ANMDataCollectionDao;
import com.subk.dao.CustomerGrievanceDao;
import com.subk.dao.TransactionDao;
import com.subk.form.ANMMappedFields;
import static com.subk.util.PDFGeneration.rb;
import com.subk.util.ParseInputStream;
import com.subk.validator.FieldStaffValidator;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Properties;
import java.util.ResourceBundle;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author suresh
 */
public class CustomerGrievanceAction extends DispatchAction{
    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;

    public ActionForward getGrievanceTypes(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(CustomerGrievanceAction.class);
        logger.info("##############--getGrievanceTypes --##############");
        String status = "";
        String reason = "";
        String bcoMobile = "0";
        String bcoPin = "";
        PrintWriter out = null;
        String result = "";
        TransactionValidator transactionValidator = null;
        CustomerGrievanceDao grievanceDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                bcoMobile = (String) hm.get("BCO_MOBILE");
                bcoPin = (String) hm.get("BCO_PIN");
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                bcoPin = Base64Coder.decodeString(bcoPin);
                logger.info("bcoMobile:" + bcoMobile);
                System.out.println("bcoPin:" + bcoPin);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                status = "S5";
                reason = transactionValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            grievanceDao = new CustomerGrievanceDao();
            String types = grievanceDao.getGrievanceTypes();
            if (types == null) {
                status = "S5";
                reason = "GrievanceType Master Data not found";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            result = formData(types);
            out.println(result);
            return mapping.findForward("");

        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (grievanceDao != null) {
                grievanceDao.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }

    public ActionForward submitGrievanceCollection(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(CustomerGrievanceAction.class);
        logger.info("##############--Grievance Collection --##############");
        String status = "";
        String reason = "";
        String bcoMobile = "0";
        String bcoPin = "";
        String grievanceType = "";
        String grievanceRemarks = "";
        PrintWriter out = null;
        String result = "";
        TransactionValidator transactionValidator = null;
        CustomerGrievanceDao grievanceDao = null;
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");

        java.util.Date today = new java.util.Date();

        String submissionDateTime = formatter1.format(new java.sql.Timestamp(today.getTime()));
        logger.info("The submission datetime is " + submissionDateTime);

        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                bcoMobile = (String) hm.get("BCO_MOBILE");
                bcoPin = (String) hm.get("BCO_PIN");
                grievanceType = (String) hm.get("GRIEVANCE_TYPE");
                grievanceRemarks = (String) hm.get("GRIEVANCE_REMARKS");
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                bcoPin = Base64Coder.decodeString(bcoPin);
                grievanceType = Base64Coder.decodeString(grievanceType);
                grievanceRemarks = Base64Coder.decodeString(grievanceRemarks);
                logger.info("bcoMobile:" + bcoMobile);
                logger.info("grievanceType:" + grievanceType);
                System.out.println("bcoPin:" + bcoPin);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                status = "S5";
                reason = transactionValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            grievanceDao = new CustomerGrievanceDao();
            int bcoId = grievanceDao.getBcoId(bcoMobile);
            logger.info("bcoId:" + bcoId);
            
//            String emailId = grievanceDao.getEmailId(grievanceType);
//            logger.info("The email id is " + emailId);
            boolean statusFlag = grievanceDao.saveGrievanceCollections(bcoId, grievanceType, grievanceRemarks,submissionDateTime);
//            sendEmail(bcoId, emailId, grievanceType, grievanceRemarks);
            if (!statusFlag) {
                status = "S5";
                reason = grievanceDao.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            status = "00";
            reason = "Success";
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (grievanceDao != null) {
                grievanceDao.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }

    private void sendEmail(int bcoId, String emailId, String grievanceType, String grievanceRemarks) throws Exception {

        logger.info("Into send Email method");
        // Recipient's email ID needs to be mentioned.

        ResourceBundle rb = ResourceBundleObject.getInstance();
        final String mailfrom = rb.getString("mail-from");
        final String mailfrompwd = rb.getString("mail-from-password");
        String mailhost = rb.getString("mail-host");
        String mailport = rb.getString("mail-port");
        String to = emailId;
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", mailhost);
        props.put("mail.smtp.port", mailport);

        // Get the Session object.
        Session session = Session.getInstance(props,
                new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(mailfrom, mailfrompwd);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(mailfrom));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(to));
            message.setSubject("Issue escalated from BCID: " + bcoId);
            message.setContent(grievanceRemarks, "text/html");

//	   message.setContent(
//              "<h1>This is actual message embedded in HTML tags</h1>",
//             "text/html");
            // Send message
            Transport.send(message);

            System.out.println("Sent message successfully....");

        } catch (MessagingException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private String formResponse(String status, String reason) {
        String resp = "";
        resp += "<TP_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</TP_GATEWAY>";
        return resp;
    }

    private String formData(String grievanceTypes) {

        String result = "";
        result = "<TP_GATEWAY>";
        result += "<TYPES>" + grievanceTypes + "</TYPES>";
        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "</TP_GATEWAY>";

        return result;
    }
}
