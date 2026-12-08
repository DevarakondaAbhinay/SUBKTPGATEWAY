package com.subk.util;

import com.subk.dao.SmsDao;
import com.uniphore.log.Log;
import java.util.Properties;
import org.apache.log4j.Logger;

public class SMS
{
  static int count = 0;
  Properties prop = new Properties();
  String gatewayStatus = "";
  public static Log logg = new Log();
  Logger log = logg.getLogger(SMS.class);


 public synchronized boolean sendSMS(String receiverMobile, String message)
  {
    try
    {
      try
      {
        Gateway localGateway = new Gateway();
        localGateway.sendSMS(receiverMobile, message);
        log.info("SMS sent to Customer:" + message);
      }
      catch (Exception localException1)
      {
        localException1.printStackTrace();
        log.error("Exception while sending sms:" + localException1.getMessage());
      }
      
        SmsDao dao=new SmsDao();
     return   dao.saveSMS("0", receiverMobile, 0, 1, message, 123, 0, 1);
    }
    catch (Exception localException2)
    {
     log.info("Msg Stored Error=" + localException2);
    }
    return false;
  }
 

  

  public static void main(String[] paramArrayOfString)
  {
    SMS localSMS = new SMS();
    localSMS.sendSMS("8008503054", "HI>>>>>> Ramakrishna");
  }
}