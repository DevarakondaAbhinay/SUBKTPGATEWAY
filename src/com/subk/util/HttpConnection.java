/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.action.Agent_LoanCollectionData_Action;
import org.apache.log4j.Logger;
import com.subk.core.APIResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;

/**
 *
 * @author suresh
 */
public class HttpConnection {
    private Logger logger = Logger.getLogger(HttpConnection.class);
    
    public APIResponse httpsPostRequest(String apiUrl, String signature, String transDatetime,String authCode,String partnerCode, String jsonString) {
		APIResponse response=new APIResponse();
		String output;
		try {
			DefaultHttpClient client = new DefaultHttpClient();
			HttpPost request = new HttpPost(apiUrl);
			request.addHeader("Accept", "application/json");
			// request.addHeader("contentType", "application/json");
			request.addHeader("Content-Type", "application/json");
			
			request.addHeader("signature", signature);
			request.addHeader("transDatetime", transDatetime);
			request.addHeader("authCode", authCode);
			request.addHeader("partnerCode", partnerCode);
			
			
//	        String code=username+":"+password;
//			String basicAuth = "Basic "
//					+ new String(Base64.getEncoder().encode((apiUsername + ":" + apiPassword).getBytes()));
//
//			request.addHeader("Authorization", basicAuth);

//	        StringBuffer buffer = createInventoryFile(fruugoSkuQty);
			logger.info("The request apiUrl is "+apiUrl);
			logger.info("The request string is "+jsonString);

			StringEntity entity = new StringEntity(jsonString.toString());
			request.setEntity(entity);
			HttpResponse httpResponse = client.execute(request);

			int status = httpResponse.getStatusLine().getStatusCode();
			String reason = httpResponse.getStatusLine().getReasonPhrase();
			response.setHttpstatuscode(status);
			response.setHttpsReason(reason);
			logger.info("The status is "+status);
			logger.info("The reason is "+reason);

			BufferedReader br = new BufferedReader(new InputStreamReader((httpResponse.getEntity().getContent())));

			while ((output = br.readLine()) != null) {
				logger.info("The response string is "+output);
				response.setResponseBody(output);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			logger.error("error:LocalizedMessage:"+e.getLocalizedMessage());
			logger.error("error:Message:"+e.getMessage());
			e.printStackTrace();
		}
		return response;
	}
    
        public APIResponse httpsPostRequest(String apiUrl,String jsonString,String authCode,String partnerCode) {
		APIResponse response=new APIResponse();
		String output;
		try {
			DefaultHttpClient client = new DefaultHttpClient();
			HttpPost request = new HttpPost(apiUrl);
			request.addHeader("Accept", "application/json");
			// request.addHeader("contentType", "application/json");
			request.addHeader("Content-Type", "application/json");
			
//			request.addHeader("signature", signature);
//			request.addHeader("transDatetime", transDatetime);
			request.addHeader("authCode", authCode);
			request.addHeader("partnerCode", partnerCode);
			
			
//	        String code=username+":"+password;
//			String basicAuth = "Basic "
//					+ new String(Base64.getEncoder().encode((apiUsername + ":" + apiPassword).getBytes()));
//
//			request.addHeader("Authorization", basicAuth);

//	        StringBuffer buffer = createInventoryFile(fruugoSkuQty);
			logger.info("The request apiUrl is "+apiUrl);
			logger.info("The request string is "+jsonString);

			StringEntity entity = new StringEntity(jsonString.toString());
			request.setEntity(entity);
			HttpResponse httpResponse = client.execute(request);

			int status = httpResponse.getStatusLine().getStatusCode();
			String reason = httpResponse.getStatusLine().getReasonPhrase();
			response.setHttpstatuscode(status);
			response.setHttpsReason(reason);
			logger.info("The status is "+status);
			logger.info("The reason is "+reason);

			BufferedReader br = new BufferedReader(new InputStreamReader((httpResponse.getEntity().getContent())));

			while ((output = br.readLine()) != null) {
				logger.info("The response string is "+output);
				response.setResponseBody(output);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			logger.error("error:LocalizedMessage:"+e.getLocalizedMessage());
			logger.error("error:Message:"+e.getMessage());
			e.printStackTrace();
		}
		return response;
	}
        
        public APIResponse httpsPostRequest(String apiUrl,String jsonString) {
		APIResponse response=new APIResponse();
		String output;
		try {
			DefaultHttpClient client = new DefaultHttpClient();
			HttpPost request = new HttpPost(apiUrl);
			request.addHeader("Accept", "application/json");
			// request.addHeader("contentType", "application/json");
			request.addHeader("Content-Type", "application/json");
			
//			request.addHeader("signature", signature);
//			request.addHeader("transDatetime", transDatetime);
//			request.addHeader("authCode", authCode);
//			request.addHeader("partnerCode", partnerCode);
			
			
//	        String code=username+":"+password;
//			String basicAuth = "Basic "
//					+ new String(Base64.getEncoder().encode((apiUsername + ":" + apiPassword).getBytes()));
//
//			request.addHeader("Authorization", basicAuth);

//	        StringBuffer buffer = createInventoryFile(fruugoSkuQty);
			logger.info("The request apiUrl is "+apiUrl);
			logger.info("The request string is "+jsonString);

			StringEntity entity = new StringEntity(jsonString.toString());
			request.setEntity(entity);
			HttpResponse httpResponse = client.execute(request);

			int status = httpResponse.getStatusLine().getStatusCode();
			String reason = httpResponse.getStatusLine().getReasonPhrase();
			response.setHttpstatuscode(status);
			response.setHttpsReason(reason);
			logger.info("The status is "+status);
			logger.info("The reason is "+reason);

			BufferedReader br = new BufferedReader(new InputStreamReader((httpResponse.getEntity().getContent())));

			while ((output = br.readLine()) != null) {
				logger.info("The response string is "+output);
				response.setResponseBody(output);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			logger.error("error:LocalizedMessage:"+e.getLocalizedMessage());
			logger.error("error:Message:"+e.getMessage());
			e.printStackTrace();
		}
		return response;
	}
}
