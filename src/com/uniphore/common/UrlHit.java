package com.uniphore.common;

import com.subk.util.ParseInputStream;
import java.io.*;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;
import org.apache.log4j.Logger;

public class UrlHit {

    /**
     * Run this Java program to send an SMS message to a cell phone and print
     * out the result
     */
//    public static void main(String[] args) {
//    	
//    	UrlHit ht=new UrlHit();
//    	ht.hitMappingServer("http://10.7.139.17:8080/SubK_DEMO/subk.jsp?","flag=1&mobilenumber=9923569442&acctype=1&bid=002");
//
//    }
//    
    public Logger logger = Logger.getLogger(UrlHit.class);
    synchronized public String hitMappingServer(String urlmap, String Parameter) {
        String line = "";
//        System.out.println("input;" + urlmap + Parameter);
        try {
            String ResultResponse = "";
            String xmlData = Parameter;
//mappingURL
            xmlData = xmlData.replaceAll("^\\s+", "");
            URL url = new URL(urlmap);
//            System.out.println("Request xmlData= " + url + xmlData);
            URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            conn.setDoInput(true);
            //conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(xmlData);
            wr.flush();
            wr.close();

            System.out.println("Request Send Success");
            System.out.println("waiting for response........");
            conn.connect();

            InputStream is = conn.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);



            line = br.readLine();
            do {

//                System.out.println(line);
                ResultResponse = ResultResponse + line;
                line = br.readLine();
            } while (line != null);//do
//            System.out.println("xml response........" + ResultResponse);
            if (ResultResponse.length() == 0) {
                return "101";
            } else if (ResultResponse.equalsIgnoreCase("")) {
                return "101";
            } else if (ResultResponse.equalsIgnoreCase(null)) {
                return "101";
            } else {
                return ResultResponse;
            }

        }//try
        catch (Exception ex) {
            ex.printStackTrace();
            return "101";
        }

        //return line;
    }

    public HashMap hitServer(String urlmap, String Parameter) {
        String line = "";
        HashMap fieldHM = new HashMap();
//        System.out.println("input;" + urlmap + Parameter);
        try {
            String ResultResponse = "";
            String xmlData = Parameter;
            xmlData = xmlData.replaceAll("^\\s+", "");
            URL url = new URL(urlmap);
//            System.out.println("Request xmlData= " + url + xmlData);
            URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            conn.setDoInput(true);
            //conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(xmlData);
            wr.flush();
            wr.close();
            System.out.println("Request Send Success");
            System.out.println("waiting for response........");
            conn.connect();
            InputStream is = conn.getInputStream();
            ParseInputStream pis = new ParseInputStream();
            //   HashMap map= pis.parseByDom(is);
            fieldHM = pis.parseByDom(is);
        } catch (Exception e) {
        }

        return fieldHM;

    }
    public InputStream hitHttpJSONData(String urlString, String jsonDataString) throws Exception {
         logger.info("url:" + urlString);
         logger.debug("request Json:" + jsonDataString);
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setDoInput(true);
        conn.setRequestMethod("POST");
        conn.setUseCaches(false);
        conn.setRequestProperty("Content-Type", "application/json; utf-8");
        conn.setRequestProperty("Accept", "application/json");
        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonDataString.getBytes("utf-8");
            os.write(input, 0, input.length);
        }
        conn.connect();
        InputStream is = conn.getInputStream();
         logger.info("Request sent...");
        //String res = StreamUtil.getString(is);
        //log.info(res);
        return is;
    }
    
        public InputStream hitHttpGETData(String urlString) throws Exception {
         logger.info("url:" + urlString);
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setDoInput(true);
        conn.setRequestMethod("GET");
        conn.setUseCaches(false);
//        conn.setRequestProperty("Content-Type", "application/json; utf-8");
//        conn.setRequestProperty("Accept", "application/json");
//        try (OutputStream os = conn.getOutputStream()) {
//            byte[] input = jsonDataString.getBytes("utf-8");
//            os.write(input, 0, input.length);
//        }
        conn.connect();
        InputStream is = conn.getInputStream();
         logger.info("Request sent...");
        //String res = StreamUtil.getString(is);
        //log.info(res);
        return is;
    }
}
