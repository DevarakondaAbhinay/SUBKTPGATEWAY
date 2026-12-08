/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.sms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author suresh
 */
public class SMS implements ISMS{
    static Logger log = Logger.getLogger(SMS.class.getName());
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("sperryUser");
    private final String password = rb.getString("sperryPassword");
    
    public String sendCashbackSms(String mobile, String message){
        InputStream inputStream = null;
        String receivedMessage = null;
        URL url = null;
        try {
            url = new URL("http://sms.sperrysms.in/WebServiceSMS.aspx?User="+username+"&passwd="+password+"&mobilenumber=" + mobile + "&message="+URLEncoder.encode(message, "UTF-8")+"&sid=BXSubK&mtype=N");
//            String url1="http://sms.sperrysms.in/WebServiceSMS.aspx?User=BASIXSUBK&passwd=232425&mobilenumber=" + mobile + "&message="+URLEncoder.encode(message, "UTF-8")+"&sid=BXSubK&mtype=OL";
//            System.out.println(url1);
//            url = new URL(url1);
            
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
            int responseCode = httpURLConnection.getResponseCode();
            inputStream = httpURLConnection.getInputStream();
            if (inputStream.available() > 0) {
                BufferedReader br = null;
                StringBuilder sb = new StringBuilder();

                String line;
                try {
                    br = new BufferedReader(new InputStreamReader(inputStream));
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                } catch (IOException e) {
                    //Logger log = Logger.getLogger(SmsDAO.class.getName());
                    //log("Exception in BufferedReader: " + e.getMessage());
                    e.printStackTrace();
                }
//                System.out.println(sb);
                receivedMessage = sb.toString();
                log.info(receivedMessage);
                if (receivedMessage.equals("Messages Sent Successfully")) {
                    //log("For mobile " + bcoMobile + " an SMS has been sent successfully.");
                    System.out.println("For mobile " + mobile + " an SMS has been sent successfully.");
                } else {
                    //log("For mobile " + bcoMobile + " SMS not sent. Reason: " + sb);
                    log.info("For mobile " + mobile + " SMS not sent. Reason: " + sb);
                }
            } else {
                //log("No response from server....");
                log.info("No response from server....");
            }
        } catch (Exception ex) {
            //log("Exception: " + ex.getMessage());
            log.info(ex);
            System.out.println("Exception: " + ex.getMessage());
        } finally {
            try {
                inputStream.close();
            } catch (Exception e) {
            }
        }
        return receivedMessage;
    }
    
    public static void main(String[] args) {
        System.out.println("स्वागत".matches("[\\pL\\pM]+"));
        String s="स्वागत";
        System.out.println(s);
        String mobile="9666369796",message="५० / - रुपयांचे कॅशबॅक जिंकल्याबद्दल अभिनंदन. आपण एक किंवा दोन कार्य दिवसात आपल्या बँक खात्यात पैसे भरण्याची अपेक्षा करू शकता." ;
  
//        System.out.println(new SMS().sendCashbackSms("8886609111", "hi"));
        System.out.println(new SMS().sendCashbackSms("9666369796", "hi"));
    }
    
    public String sendCashbackSms1(String mobile, String message){
        InputStream inputStream = null;
        String receivedMessage = null;
        URL url = null;
        try {
            url = new URL("http://sms.sperrysms.in/WebServiceSMS.aspx?User="+username+"&passwd="+password+"&mobilenumber=" + mobile + "&message="+URLEncoder.encode(message, "UTF-8")+"&sid=BXSubK&mtype=LNG");
//            String url1="http://sms.sperrysms.in/WebServiceSMS.aspx?User=BASIXSUBK&passwd=232425&mobilenumber=" + mobile + "&message="+URLEncoder.encode(message, "UTF-8")+"&sid=BXSubK&mtype=OL";
//            System.out.println(url1);
//            url = new URL(url1);
            
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
            int responseCode = httpURLConnection.getResponseCode();
            inputStream = httpURLConnection.getInputStream();
            if (inputStream.available() > 0) {
                BufferedReader br = null;
                StringBuilder sb = new StringBuilder();

                String line;
                try {
                    br = new BufferedReader(new InputStreamReader(inputStream));
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                } catch (IOException e) {
                    //Logger log = Logger.getLogger(SmsDAO.class.getName());
                    //log("Exception in BufferedReader: " + e.getMessage());
                    e.printStackTrace();
                }
//                System.out.println(sb);
                receivedMessage = sb.toString();
                log.info(receivedMessage);
                if (receivedMessage.equals("Messages Sent Successfully")) {
                    //log("For mobile " + bcoMobile + " an SMS has been sent successfully.");
                    System.out.println("For mobile " + mobile + " an SMS has been sent successfully.");
                } else {
                    //log("For mobile " + bcoMobile + " SMS not sent. Reason: " + sb);
                    log.info("For mobile " + mobile + " SMS not sent. Reason: " + sb);
                }
            } else {
                //log("No response from server....");
                log.info("No response from server....");
            }
        } catch (Exception ex) {
            //log("Exception: " + ex.getMessage());
            log.info(ex);
            System.out.println("Exception: " + ex.getMessage());
        } finally {
            try {
                inputStream.close();
            } catch (Exception e) {
            }
        }
        return receivedMessage;
    }
}
