/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.mail;

import com.uniphore.log.Log;
import java.io.File;
import java.util.Date;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import org.apache.log4j.Logger;

/**
 *
 * @author Muali
 */
public class Mail {

    private Message emailMessage;
    private Session emailSession;
    private MimeBodyPart messageBodyPart;
    private MimeMultipart multipart;
    Logger logger = new Log().getLogger(Mail.class);

    public void prepareMail(String mailHost, String smtpHost, String mailsTo, String mailsCC, String mailFrom, String subject, String body) {
        try {
            Properties properties = new Properties();
            properties.put(mailHost, smtpHost);
            properties = System.getProperties();
            properties.setProperty(mailHost, smtpHost);
            properties.put("mail.smtp.auth", "true");
            properties.put("mail.smtp.starttls.enable", "true");
            properties.put("mail.transport.protocol", "smtp");
            properties.put("mail.smtp.socketFactory.port", 587);
            properties.put("mail.smtp.socketFactory.fallback", Boolean.valueOf(false));
            emailSession = Session.getDefaultInstance(properties);
            emailSession.setDebug(false);
            emailMessage = new MimeMessage(emailSession);
            String[] mails = mailsTo.split(";");
            for (String to : mails) {
                emailMessage.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            }
            mails = mailsCC.split(";");
            for (String cc : mails) {
                emailMessage.addRecipient(Message.RecipientType.CC, new InternetAddress(cc));
            }
            emailMessage.setFrom(new InternetAddress(mailFrom));
            logger.info("mailFrom:" + mailFrom);
            emailMessage.setSubject(subject);
            logger.info("subject:" + subject);
            emailMessage.setSentDate(new Date());
            emailSession.setDebug(true);
            messageBodyPart = new MimeBodyPart();
            messageBodyPart.setContent(body, "text/html; charset=utf-8");
            multipart = new MimeMultipart("related");
            messageBodyPart.setDisposition(MimeBodyPart.INLINE);
            multipart.addBodyPart(messageBodyPart);
            emailMessage.setContent(multipart);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }

    }

    public void addAttachment(String filePath, String fileName) {
        try {
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);
            messageBodyPart = new MimeBodyPart();
            DataSource source = new FileDataSource(filePath);
            messageBodyPart.setDataHandler(new DataHandler(source));
            messageBodyPart.setFileName(fileName);
            multipart.addBodyPart(messageBodyPart);
            emailMessage.setContent(multipart);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
    }

    public void addInlineImages(File[] files) {
        try {
            if (files == null) {
                return;
            }
            int i = 1;
            for (File f : files) {
//             messageBodyPart = new MimeBodyPart();
//             messageBodyPart.setDisposition(MimeBodyPart.INLINE);
//             String body= "<img src=\"cid:image"+i+"\">";
//            messageBodyPart.setContent(body, "text/html");
//            multipart.addBodyPart(messageBodyPart);

                messageBodyPart = new MimeBodyPart();
                messageBodyPart.setDisposition(MimeBodyPart.INLINE);
//            File f = new File("C:\\Users\\Subk\\Desktop\\99999951\\abc.jpg");
                DataSource fds = new FileDataSource(f.getAbsolutePath());
                messageBodyPart.setDataHandler(new DataHandler(fds));
                messageBodyPart.setHeader("Content-ID", "<image" + i + ">");
                messageBodyPart.setFileName(f.getName());
                multipart.addBodyPart(messageBodyPart);
                i++;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
    }

    public void sendMail(String host, String mailFrom, String password) {
        try {
            Transport t = emailSession.getTransport("smtp");
            t.connect(host, mailFrom, password);
            t.sendMessage(emailMessage, emailMessage.getAllRecipients());
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
    }
}
