/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.uniphore.util.HttpRequestHandler;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import javax.net.ssl.HttpsURLConnection;

/**
 *
 * @author Ramakrishna-IT
 */
public class HttpRequestHandler2 {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger = log.getLogger(HttpRequestHandler.class);

    public InputStream HttpRequestHandle(String strUrl, String requestXML) throws Exception {



        HashMap ht = new HashMap();
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream = null;
        OutputStream outputStream = null;

        logger.info("url:" + strUrl);
        logger.info("XML:" + requestXML);

        URL url = new URL(strUrl);
        httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestProperty("Content-type", "application/xml");
        outputStream = httpURLConnection.getOutputStream();
        outputStream.write(requestXML.getBytes());
        httpURLConnection.connect();
        inputStream = httpURLConnection.getInputStream();
//            try {
//                if (inputStream != null) {
//                    inputStream.close();
//                }
//                if (inputStream != null) {
//                    inputStream.close();
//                }
//            } catch (Exception e) {
//               
//            }
        return inputStream;

    }

    // HTTP GET request
    public String sendGet(String url) throws Exception {

//        String url = "http://www.google.com/search?q=mkyong";
        logger.info("url:" + url);
        URL obj = new URL(url);
        HttpsURLConnection con = (HttpsURLConnection) obj.openConnection();

        // optional default is GET
        con.setRequestMethod("GET");

        //add request header
        con.setRequestProperty("User-Agent", "Mozilla/5.0");

        int responseCode = con.getResponseCode();
        System.out.println("\nSending 'GET' request to URL : " + url);
        System.out.println("Response Code : " + responseCode);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        //print result
        System.out.println(response.toString());
        return response.toString();

    }
    // HTTP GET request

    public String sendHttpGet(String urlparams) throws Exception {
//        String url = "http://www.google.com/search?q=mkyong";
        logger.info("url:" + urlparams);
        URL obj = new URL(urlparams);
        URLConnection con = obj.openConnection();


        //add request header
        con.setRequestProperty("User-Agent", "Mozilla/5.0");
        con.setDoOutput(true);
        con.setDoInput(true);
        con.setUseCaches(false);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        //print result
        logger.info("Response:"+response.toString());
        return response.toString();

    }

    public String sendGet(String urlReq, String reqData, String authkey) throws Exception {
        String resultResponse = "";
        try {
            URL url = new URL(urlReq);
            URLConnection conn = url.openConnection();
            conn.setRequestProperty("Authorization:BASIC", authkey);
            reqData = reqData.replaceAll("^\\s+", "");
            logger.info("Request data: " + reqData);
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setUseCaches(false);
            OutputStream out = conn.getOutputStream();
//            System.out.println("Auth  : "+ conn.getRequestProperty("Authorization:BASIC"));
            if (out == null) {
                logger.info("Connection Error");
            } else {
                out.write(reqData.getBytes());
                out.flush();
                out.close();
                System.out.println("Write Successfully.");
            }

            InputStream content = (InputStream) conn.getInputStream();
            BufferedReader in = new BufferedReader(new InputStreamReader(content));
            String line = in.readLine();
            do {
                resultResponse = resultResponse + line;
                line = in.readLine();
            } while (line != null);// do
            logger.info("Response : " + resultResponse);
            return resultResponse;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }


    }
}
