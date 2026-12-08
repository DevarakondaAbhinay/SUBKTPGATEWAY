/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class EKOHttpRequestHandler {

    private Logger logger = Logger.getLogger(EKOHttpRequestHandler.class);

    public String sendGet(String url, HashMap<String, String> headers) throws Exception {

        logger.info("url:" + url);
        logger.info("Header params:" + headers);
        HttpClient client = new DefaultHttpClient();
        HttpGet request = new HttpGet(url);
        if (headers != null) {
            Set<String> set = headers.keySet();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String key = it.next();
                String value = headers.get(key);
//               logger.info(key + "=" + value);
                request.setHeader(key, value);
            }
        }
        HttpResponse response = client.execute(request);
        logger.info("Response Code : " + response.getStatusLine().getStatusCode());
//        return response.getEntity().getContent();
        InputStreamReader is=new InputStreamReader(response.getEntity().getContent());
        
        BufferedReader rd = new BufferedReader(is);
        StringBuffer result = new StringBuffer();
        String line = "";
        while ((line = rd.readLine()) != null) {
            result.append(line);
        }
        logger.info("Response:" + result.toString());
        return result.toString();
//        return is;
    }

    // HTTP POST request
    public String sendPost(String url, HashMap<String, String> headerParams, HashMap<String, String> bodyParams) throws Exception {

//		String url = "https://staging.eko.co.in:25004/ekoapi/v1/customers/mobile_number:9490772802/otp";

        logger.info("url:" + url);
        logger.info("Header params:" + headerParams);
        logger.info("Body params:" + bodyParams);
        HttpClient client = new DefaultHttpClient();
        HttpPost post = new HttpPost(url);
//        post.setHeader("developer_key", "becbbce45f79c6f5109f848acd540567");
        if (headerParams != null) {
            Set<String> set = headerParams.keySet();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String key = it.next();
                String value = headerParams.get(key);
//               logger.info(key + "=" + value);
                post.setHeader(key, value);
            }
        }
        List<NameValuePair> urlParameters = new ArrayList<NameValuePair>();

//        urlParameters.add(new BasicNameValuePair("initiator_id", "6730133001"));
        if (bodyParams != null) {
            Set<String> set = bodyParams.keySet();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String key = it.next();
                String value = bodyParams.get(key);
                urlParameters.add(new BasicNameValuePair(key, value));
            }
        }

        post.setEntity(new UrlEncodedFormEntity(urlParameters));

        HttpResponse response = client.execute(post);
//        System.out.println("Response Code : " + response.getStatusLine().getStatusCode());

        BufferedReader rd = new BufferedReader(
                new InputStreamReader(response.getEntity().getContent()));

        StringBuffer result = new StringBuffer();
        String line = "";
        while ((line = rd.readLine()) != null) {
            result.append(line);
        }
        return result.toString();

    }

    // HTTP PUT request
    public String sendPut(String url, HashMap<String, String> headerParams, HashMap<String, String> bodyParams) throws Exception {

        logger.info("url:" + url);
        logger.info("Header params:" + headerParams);
        logger.info("Body params:" + bodyParams);

        HttpClient client = new DefaultHttpClient();
        HttpPut put = new HttpPut(url);

//        put.setHeader("developer_key", "becbbce45f79c6f5109f848acd540567");
        if (headerParams != null) {
            Set<String> set = headerParams.keySet();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String key = it.next();
                String value = headerParams.get(key);
//               logger.info(key + "=" + value);
                put.setHeader(key, value);
            }
        }
        List<NameValuePair> urlParameters = new ArrayList<NameValuePair>();
//        urlParameters.add(new BasicNameValuePair("initiator_id", "6730133001"));
        if (bodyParams != null) {
            Set<String> set = bodyParams.keySet();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String key = it.next();
                String value = bodyParams.get(key);
                urlParameters.add(new BasicNameValuePair(key, value));
            }
        }
        put.setEntity(new UrlEncodedFormEntity(urlParameters));
        HttpResponse response = client.execute(put);
        logger.info("Response Code:" + response.getStatusLine().getStatusCode());

        BufferedReader rd = new BufferedReader(
                new InputStreamReader(response.getEntity().getContent()));

        StringBuffer result = new StringBuffer();
        String line = "";
        while ((line = rd.readLine()) != null) {
            result.append(line);
        }

        return result.toString();

    }
}
