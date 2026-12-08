package com.uniphore.common;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import javax.mail.*;

import javax.mail.internet.*;

import java.util.*;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;

public class SendMail
{

    FileInputStream fin;
    Properties prop=new Properties();

    public String mail_from="",mail_pwd="";

    public String host="";
   // Log log = new Log("Axis_Bank_Daily_Report");

    public SendMail()
    {
        try
        {
          
           
            ResourceBundle rb1;
	    	 rb1 = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
	    	 mail_from = rb1.getString("mail-from");
	    	 mail_pwd=rb1.getString("mail-pwd"); 
         // cc = rb1.getString("mail-cc");
          host=rb1.getString("host");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    synchronized  public boolean sendMail(String to, String[] cc,String subject, String content)
    {

        boolean sent = true;
        //
        
        
        String mail_to="",cc1="";

       
        //String BCO_ID="";
       // String Trans_AMT="";
        //String Current_Float="";

       
 
        
        
        
        //

        try
        {

            //java.security.Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());

         Properties props = new Properties();
         props.put("mail.smtp.host",host);
      //   props.put("mail.smtp.port","587");
         props.put("mail.smtp.debug", "true");
         props.put("mail.smtp.auth","true");
         if(host.contains("gmail"))
         props.put ("mail.smtp.starttls.enable","true");
         props.put("mail.transport.protocol", "smtp");
         props.put("mail.smtp.socketFactory.port","587");
         props.put("mail.smtp.socketFactory.fallback", false);


        Authenticator auth = new SMTPAuthenticator();

        Session session = Session.getInstance(props,auth);
        session.setDebug(true);

            MimeMessage msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(mail_from));

            InternetAddress[] toAddress = {new InternetAddress(to)};
            msg.setRecipients(Message.RecipientType.TO, toAddress);

            InternetAddress[] ccAddress=new InternetAddress[cc.length];
            for(int i=0;i<cc.length;i++)
            {
                ccAddress[i]=new InternetAddress(cc[i]);
            }
            msg.setRecipients(Message.RecipientType.CC, ccAddress);

            msg.setSubject(subject);

            // create and fill the first message part
            MimeBodyPart mbp1 = new MimeBodyPart();
            mbp1.setText(content);

            // create the second message part
          //  MimeBodyPart mbp2 = new MimeBodyPart();
           // MimeBodyPart mbp3 = new MimeBodyPart();

          
            // create the Multipart and add its parts to it
            Multipart mp = new MimeMultipart();
            mp.addBodyPart(mbp1);
           // mp.addBodyPart(mbp2);
           // mp.addBodyPart(mbp3);

            // add the Multipart to the message
            msg.setContent(mp);

            // set the Date: header
            msg.setSentDate(new Date());

            // send the message
            Transport.send(msg);

            System.out.println("Mail Sent");
        //    log.info("Mail Sent");

        }

        catch (Exception e)

        {

            sent = false;

            System.out.println(e.getMessage());
          //  log.error(e.toString());

        }

        return sent;

    }


    private class SMTPAuthenticator extends javax.mail.Authenticator
    {
        @Override

        public PasswordAuthentication getPasswordAuthentication() {


        return new PasswordAuthentication(mail_from,mail_pwd);

        }

    }

  public static void main(String args[])
  {
	  try
	    {
	      String mail_from="",mail_pwd="";

	      String host="";
	     ResourceBundle rbmail;
	     rbmail = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
  	String  mail_to = rbmail.getString("mail-to");
  	
    String cc1 = rbmail.getString("mail-cc");
	     
    String[] mail_cc=cc1.split(",");
      for(int i=0;i<mail_cc.length;i++)
          System.out.println("CC="+mail_cc[i]);

       Calendar cal = Calendar.getInstance();
       SimpleDateFormat df=new SimpleDateFormat("ddMMyyyy");
       String endDate=df.format(cal.getTime());

      String subject=" BCSA Transcation Float Alert"+endDate+"";
     // logger.info("Mail subject"+subject);  
      //String content="Dear Sir,\n\tThe attachment to this mail carries the \"Subk Daily Transaction Report\" of "+bankName+" on "+endDate+". For any queries on the report attached, please send an email to vijay@uniphore.com.\n\nThanks and Regards,\nUniphore Team";
     String  content="Dear Sir,\n\n\tBCSA with ID  has credited Rs.into Sub-K pool account.\n\tThe BCSA float is now increased to  RS.\n\n\n\n\tThank you\n\tSub-K";
     //logger.info("Mail content"+content);  
     SendMail mail=new SendMail();
     mail.sendMail(mail_to,mail_cc,subject,content);
     //logger.info("Mail SEND");  
	    }
	    catch(Exception mailerr)
	    {// logger.info("Mail ERROR"+mailerr);  
	    }
  }

}
