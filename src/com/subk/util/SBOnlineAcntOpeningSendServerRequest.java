/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import static com.uniphore.util.HttpRequestHandler.getElementValue;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.Security;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author abhilashd
 */
public class SBOnlineAcntOpeningSendServerRequest {
  private Logger log = Logger.getLogger(SBOnlineAcntOpeningSendServerRequest.class);
  private String reason;
    private String status;
    String serverRequest = null;
    HashMap map = new HashMap();
    String ResultResponse = "";

 public InputStream callhttps(String urlString, String xml) {
     InputStream is = null;
        try {
            log.info("Requesting URL:" + urlString);
            log.info("Request Data:   "+xml);
            System.setProperty("java.protocol.handler.pkgs", "javax.net.ssl");
            java.security.Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());
            TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                        return null;
                    }

                    public javax.net.ssl.X509KeyManager getX509KeyManager() {
                        return null;
                    }

                    public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                    }

                    public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                    }
                }};
            Security.setProperty("ssl.SocketFactory.provider", "org.ablogic.search.AllTrustSSLSocketFactory");
            SSLContext sc = SSLContext.getInstance("SSL");
            try {
                sc.init(null, trustAllCerts, new java.security.SecureRandom());
            } catch (KeyManagementException ex) {
                log.info("KeyManagementException " + ex);
            }
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            URL url = new URL(urlString);
            HostnameVerifier hv = new HostnameVerifier() {
                public boolean verify(String urlHostName, SSLSession session) {
                    log.info("Warning: URL Host: " + urlHostName + " vs. " + session.getPeerHost());
                    return true;
                }
            };
            HttpsURLConnection.setDefaultHostnameVerifier(hv);
            HttpsURLConnection conn = (javax.net.ssl.HttpsURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setRequestMethod("POST");
            conn.setUseCaches(false);
//            conn.setRequestProperty("Authorization:BASIC", "SVJJU1dpcmVMZXNzOmlyaXNAb3hpZ2VuMTMx");
            conn.setRequestProperty("Content-type", "application/xml");
            conn.connect();
            DataOutputStream postOut = new DataOutputStream(conn.getOutputStream());
            postOut.writeBytes(xml);
            postOut.flush();
            postOut.close();

            log.info("Request Send Success");
            log.info("waiting for response........");
            
            int responseCode = conn.getResponseCode();
            if (responseCode != HttpsURLConnection.HTTP_OK) {
                return null;
            }
             is = conn.getInputStream();
//            InputStreamReader isr = new InputStreamReader(is);
//            BufferedReader br = new BufferedReader(isr);
//            String line = br.readLine();
//            do {
//                ResultResponse = ResultResponse + line;
//                line = br.readLine();
//            } while (line != null);
        } catch (Exception ex) {
            ex.printStackTrace();
            log.info(ex.getMessage());
        }
        return is;
    }
}
