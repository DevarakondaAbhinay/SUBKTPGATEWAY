/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.net.URLConnection;
import java.net.URL;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.Properties;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna
 */
public class Gateway {
    Properties prop = new Properties();
    String gatewayURL = "";
    public static com.uniphore.log.Log logg = new com.uniphore.log.Log();
    org.apache.log4j.Logger log;
    public Gateway() {
        try {
            log = logg.getLogger(Gateway.class);
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources.uniphoreResource");
            gatewayURL = rb.getString("sms-gateway-url");
            log.info("Gateway URL=" + gatewayURL);
        } catch (Exception e) {
            log.error(e.toString());
        }
    }

    public Gateway(String url) {
        try {
            log = logg.getLogger(Gateway.class);
            gatewayURL = url;
            log.info("Gateway URL=" + gatewayURL);
        } catch (Exception e) {
            log.error(e.toString());
        }
    }
    
    public synchronized boolean sendSMS(String mobileNumber, String message) {
        try {
            message = URLEncoder.encode(message.toString(), "UTF-8");
            gatewayURL = gatewayURL.replace("????", "0");
            gatewayURL = gatewayURL.replace("???", message);
            gatewayURL = gatewayURL.replace("??", mobileNumber);
            URL url = new URL(gatewayURL);
            log.info("Gateway URL=" + gatewayURL);
            URLConnection con = url.openConnection();
            InputStream in = con.getInputStream();
            int ch;
            String response = "";
            while ((ch = in.read()) != -1) {
                response += (char) ch;
            }
             log.info("Gateway Response=" + response);
            if(response.equalsIgnoreCase(Constants.SUCCESS_SMS_RESP)){
                return true;
                
            }else{
                return false;
            }
            
            
           
        } catch (Exception e) {
            log.info(e.getMessage());
          return false;  
        }
    }

    public static void main(String[] args) {
        System.out.println("aaa");
        try {
            Gateway sms = new Gateway();
            String s = "Hi. Ramakrishna.\n";
            s = URLEncoder.encode(s.toString(), "UTF-8");
            sms.sendSMS("8008503054", s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
