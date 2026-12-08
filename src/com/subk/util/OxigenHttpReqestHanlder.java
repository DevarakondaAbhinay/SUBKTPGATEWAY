/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.OxigenWalletIntegrationForm;
import com.uniphore.common.ParseXMLString;
import com.uniphore.util.ResourceBundleObject;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;
import org.bouncycastle.util.encoders.Base64;

/**
 *
 * @author Ramakrishna
 */
public class OxigenHttpReqestHanlder {

    private Logger logger = Logger.getLogger(OxigenHttpReqestHanlder.class);

    public OxigenWalletIntegrationForm postRequest(String strUrl, String reqFields) throws Exception {

        HttpURLConnection httpURLConnection = null;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        logger.info("url:" + strUrl);
        logger.info("Request fields::" + reqFields);
        ResourceBundle rb = ResourceBundleObject.getInstance();
        String name = rb.getString("OxigenWallet_Username");
        String password = rb.getString("OxigenWallet_Password");
        if (name == null || password == null) {
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Oxigen username and password are not configured");
            return oxiForm;
        }
        String authString = name + ":" + password;
        byte[] authEncBytes = Base64.encode(authString.getBytes());
        String authStringEnc = new String(authEncBytes);

        URL url = new URL(strUrl);
        httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestProperty("Authorization", "Basic " + authStringEnc);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestProperty("Content-type", "application/x-www-form-urlencoded");
        outputStream = httpURLConnection.getOutputStream();
        outputStream.write(reqFields.getBytes());
        httpURLConnection.connect();
        inputStream = httpURLConnection.getInputStream();
        BufferedReader in = new BufferedReader(
                new InputStreamReader(inputStream));
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        String resp = response.toString();
        logger.info(resp);
        if (resp != null) {
            resp = resp.replace("\"", "");
        }
        HashMap<String, String> map = new ParseInputStream().parseByDom(new ByteArrayInputStream(resp.getBytes()));
        logger.info(map);
        if (map.get("ResponseCode").equalsIgnoreCase("0") || map.get("ResponseCode").equalsIgnoreCase("00")) {
            oxiForm.setResponseCode("00");
        } else {
            oxiForm.setResponseCode(map.get("ResponseCode"));
        }
        oxiForm.setResponseMessage(map.get("ResponseMessage"));
        oxiForm.setOxigenTransId(map.get("TransactionNumber"));
        oxiForm.setReferenceId(map.get("ReferenceId"));
        oxiForm.setBenificiaryAccountName(map.get("BenificiaryAccountName"));
        oxiForm.setBalance(map.get("Balance"));
        return oxiForm;
    }

    public OxigenWalletIntegrationForm sendGET(String urlRequest) throws Exception {

        OxigenWalletIntegrationForm oxiForm = new OxigenWalletIntegrationForm();
        ResourceBundle rb = ResourceBundleObject.getInstance();
        String name = rb.getString("OxigenWallet_Username");
        String password = rb.getString("OxigenWallet_Password");
        if (name == null || password == null) {
            oxiForm.setResponseCode("S5");
            oxiForm.setResponseMessage("Oxigen username and password are not configured");
            return oxiForm;
        }
        String authString = name + ":" + password;
        byte[] authEncBytes = Base64.encode(authString.getBytes());
        String authStringEnc = new String(authEncBytes);
        logger.info("URL:" + urlRequest);
        URL url = new URL(urlRequest);
        URLConnection urlConnection = url.openConnection();
        urlConnection.setRequestProperty("Authorization", "Basic " + authStringEnc);
        InputStream is = urlConnection.getInputStream();
        InputStreamReader isr = new InputStreamReader(is);
        int numCharsRead;
        char[] charArray = new char[1024];
        StringBuffer sb = new StringBuffer();
        while ((numCharsRead = isr.read(charArray)) > 0) {
            sb.append(charArray, 0, numCharsRead);
        }
        String resp = sb.toString();
        logger.info("Response:" + resp);


        logger.info(resp);
        if (resp != null) {
            resp = resp.replace("\"", "");
        }
        
        HashMap<String, String> map = new ParseInputStream().parseByDom(new ByteArrayInputStream(resp.getBytes()));
        logger.info(map);
        if (map.get("ResponseCode").equalsIgnoreCase("0") || map.get("ResponseCode").equalsIgnoreCase("00")) {
            oxiForm.setResponseCode("00");
        } else {
            oxiForm.setResponseCode(map.get("ResponseCode"));
        }
        oxiForm.setResponseMessage(map.get("ResponseMessage"));
        oxiForm.setOxigenTransId(map.get("TransactionNumber"));
        oxiForm.setReferenceId(map.get("ReferenceId"));
        oxiForm.setBenificiaryAccountName(map.get("BenificiaryAccountName"));
        oxiForm.setBalance(map.get("Balance"));
        return oxiForm;


    }
}
