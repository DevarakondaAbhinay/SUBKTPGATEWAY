package com.subk.ubiekyc.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;


public class HttpRequest {
	 public String sendRequest(String requestJSON) {
	        System.out.println("requestXML : " + requestJSON);
	        HttpURLConnection httpURLConnection = null;
	        InputStream inputStream = null;
	        OutputStream outputStream = null;
//                String urlString = EKYCProperties.getInstance().getURL();
                String urlString = "https://fiuat.unitedbank.co.in/EkycApi/api/Ekyc";
	        try {
	            URL url = new URL(urlString);
	            httpURLConnection = (HttpURLConnection) url.openConnection();
	            httpURLConnection.setDoOutput(true);
	            httpURLConnection.setDoInput(true);
	            httpURLConnection.setRequestMethod("POST");
	            httpURLConnection.setUseCaches(false);
	            httpURLConnection.setRequestProperty("Content-type", "application/JSON");
                    httpURLConnection.setRequestProperty("Authorization", "Basic VUJJZWt5YzpHYUV0S3kxYUN0Mmk=");
	            outputStream = httpURLConnection.getOutputStream();
	            outputStream.write(requestJSON.getBytes());
	            httpURLConnection.connect();
	            inputStream = httpURLConnection.getInputStream();
	            if (inputStream.available() > 0) {
//	                ht = domParser(inputStream);
	            	System.out.println("input stream : "+inputStream);
	            	BufferedReader br = null;
	        	StringBuilder sb = new StringBuilder();
	       		String line;
	       		try {
	                    br = new BufferedReader(new InputStreamReader(inputStream));
	                    while ((line = br.readLine()) != null) {
	        		sb.append(line);
	                    }
	       		} catch (IOException e) {
	                    e.printStackTrace();
                            return "{\"respCode\":\"S06\", \"respDesc\":\"Unknown error\"}";
	        	} 
	            	System.out.println("sb : "+sb);
                        return sb.toString();
	            } else {
	                System.out.println("No response from server....");
	                return "{\"respCode\":\"UNI9999\", \"respDesc\":\"No response from server\"}";
	            }
	        } catch (Exception ex) {
                    ex.printStackTrace();
	            return "{\"respCode\":\"S06\", \"respDesc\":\"Unknown error\"}";
	        } finally {
	            try {
	                if (inputStream != null) {
	                    inputStream.close();
	                }
	                if (inputStream != null) {
	                    inputStream.close();
	                }
	            } catch (Exception e) {
	            }
	        }
	    }
}
