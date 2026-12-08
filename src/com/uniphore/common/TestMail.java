package com.uniphore.common;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.ResourceBundle;
import com.uniphore.common.SendMail;

public class TestMail {
	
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
