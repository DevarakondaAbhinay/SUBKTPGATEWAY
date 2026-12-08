package com.subk.ubiekyc.network;


import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.Security;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Administrator
 */
public class HttpsRequest {
     public String callhttps(String urlString,String jsonData) {
         String ResultResponse="";
        try {
            System.out.println("Requesting URL:" + urlString);
            System.setProperty("java.protocol.handler.pkgs", "javax.net.ssl");
            java.security.Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());
            TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    @Override
                    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                        return null;
                    }

                    public javax.net.ssl.X509KeyManager getX509KeyManager() {
                        return null;
                    }

                    @Override
                    public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                    }

                    @Override
                    public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                    }
                }};
            Security.setProperty("ssl.SocketFactory.provider", "org.ablogic.search.AllTrustSSLSocketFactory");
            SSLContext sc = SSLContext.getInstance("SSL");
            try {
                sc.init(null, trustAllCerts, new java.security.SecureRandom());
            } catch (KeyManagementException ex) {
                System.out.println("KeyManagementException " + ex);
            }
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            URL url = new URL(urlString);
            HostnameVerifier hv = new HostnameVerifier() {
                @Override
                public boolean verify(String urlHostName, SSLSession session) {
                    System.out.println("Warning: URL Host: " + urlHostName + " vs. " + session.getPeerHost());
                    return true;
                }
            };
            HttpsURLConnection.setDefaultHostnameVerifier(hv);
            HttpsURLConnection conn = (javax.net.ssl.HttpsURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            conn.setRequestProperty("Authorization", "Basic VUJJZWt5YzpHYUV0S3kxYUN0Mmk=");
            conn.setRequestProperty("Content-type", "application/JSON");
            
            OutputStream os = conn.getOutputStream();
            os.write(jsonData.getBytes());
            
            System.out.println("Request Send Success");
            System.out.println("waiting for response........");
            conn.connect();
            InputStream is = conn.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);
            String line = br.readLine();
            do {
                ResultResponse = ResultResponse + line;
                line = br.readLine();
            } while (line != null);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return ResultResponse;
    }
}
