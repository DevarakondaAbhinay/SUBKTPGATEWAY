package com.subk.util;

import com.uniphore.util.HttpRequestHandler;
import static com.uniphore.util.HttpRequestHandler.log;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.net.URLConnection;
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

public class HttpsConnection {

    String ResultResponse = "";
    String propFile = "com.uniphore.resources/Config";
    //CommonMethods cm = new CommonMethods();
     HashMap map = new HashMap();
    public Logger log = Logger.getLogger(HttpsConnection.class);

    public HashMap httpsRequestHandler(String urlmap, String Parameter) {

        HashMap ht = new HashMap();

        log.info("input;" + urlmap + Parameter);
        InputStream inputStream = null;
        try {
            log.info("Requesting URL:" + urlmap);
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
            URL url = new URL(urlmap);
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
            conn.setRequestProperty("Content-type", "application/x-www-form-urlencoded");


            String ResultResponse = "";

            String xmlData = Parameter;
//mappingURL
            xmlData = xmlData.replaceAll("^\\s+", "");
            log.info("Request urlData= " + url + xmlData);

            //conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(xmlData);
            wr.flush();
            wr.close();

            log.info("Request Send Success");
            log.info("waiting for response........");
            conn.connect();

            inputStream = conn.getInputStream();

            if (inputStream.available() > 0) {
                ht = domParser(inputStream);
            } else {
                ht.put("STATUS", "01");
                ht.put("REASON", "No Response");
            }
        } catch (Exception ex) {

            ht.put("STATUS", "01");
            ht.put("REASON", ex.toString());
        } finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e) {
               log.info("Exception at HttpRequestHandler " + e);
            }
        }

        return ht;

    }

    public String callhttps(String urlString) {
        try {
            System.out.println("Requesting URL:" + urlString);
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
                System.out.println("KeyManagementException " + ex);
            }
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            URL url = new URL(urlString);
            HostnameVerifier hv = new HostnameVerifier() {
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
            conn.setRequestProperty("Authorization:BASIC", "SVJJU1dpcmVMZXNzOmlyaXNAb3hpZ2VuMTMx");
            conn.setRequestProperty("Content-type", "application/x-www-form-urlencoded");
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
public HashMap domParser(InputStream iStream) {
        HashMap hashMap = new HashMap();
        try {

            DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
            Document doc = docBuilder.parse(iStream);
            Node root = doc.getDocumentElement();
            hashMap = retrieveValue(root, 0);
        } catch (Exception e) {
            log.info("Exception in Parsing the XML Data in XMLParser parseByDom method : " + e);
            hashMap.put("STATUS", "300");
            hashMap.put("REASON", "Parsing Error : Improper Response From Server");
        }
        return hashMap;

    }
    public final static String getElementValue(Node elem) {
        Node node;
        if (elem != null) {
            if (elem.hasChildNodes()) {
                for (node = elem.getFirstChild(); node != null; node = node.getNextSibling()) {
                    if (node.getNodeType() == Node.TEXT_NODE) {
                        return node.getNodeValue();
                    }
                }
            }
        }
        return "";
    }

    public HashMap retrieveValue(Node node, int index) {

        try {
            String nodeName = node.getNodeName();
            String nodeValue = getElementValue(node);
            StringBuffer buffer = new StringBuffer();
            for (int i = 0; i < 1; i++) {
                buffer.append(" ");
            }
            log.info("NodeName: " + nodeName + ", NodeValue: " + nodeValue);

            if (nodeValue == null || nodeValue.equals("")) {
                nodeValue = "";

            }
            map.put(nodeName, nodeValue);


            NodeList children = node.getChildNodes();
            for (int i = 0; i < children.getLength(); i++) {
                Node child = children.item(i);
                if (child.getNodeType() == Node.ELEMENT_NODE) {
                    retrieveValue(child, index + 2);
                }
            }
        } catch (Exception e) {
            log.info("Exception in Parsing the XML Data in XMLParser parseByDom method : " + e);
            map.put("STATUS", "300");
            map.put("REASON", "Parsing Error : Improper Response From Server");
        }
        return map;
    }
    public String callhttps(String urlString, String xml) {
        try {
            System.out.println("Requesting URL:" + urlString);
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
                System.out.println("KeyManagementException " + ex);
            }
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            URL url = new URL(urlString);
            HostnameVerifier hv = new HostnameVerifier() {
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
            conn.setRequestProperty("Authorization:BASIC", "SVJJU1dpcmVMZXNzOmlyaXNAb3hpZ2VuMTMx");
            conn.setRequestProperty("Content-type", "application/x-www-form-urlencoded");
            log.info("Request Send Success");
            log.info("waiting for response........");
            conn.connect();

            DataOutputStream postOut = new DataOutputStream(conn.getOutputStream());
            postOut.writeBytes(xml);
            postOut.flush();
            postOut.close();

            int responseCode = conn.getResponseCode();
            if (responseCode != HttpsURLConnection.HTTP_OK) {
                return null;
            }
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

    public String sendHttpsPost(String url, String urlParameters) throws Exception {

//        String url = "https://selfsolve.apple.com/wcResults.do";
        URL obj = new URL(url);
        HttpsURLConnection con = (HttpsURLConnection) obj.openConnection();

        //add reuqest header
        con.setRequestMethod("POST");
        con.setRequestProperty("User-Agent", "Mozilla/5.0");
        con.setRequestProperty("Accept-Language", "en-US,en;q=0.5");

//        String urlParameters = "sn=C02G8416DRJM&cn=&locale=&caller=&num=12345";

        // Send post request
        con.setDoOutput(true);
        DataOutputStream wr = new DataOutputStream(con.getOutputStream());
        wr.writeBytes(urlParameters);
        wr.flush();
        wr.close();

        int responseCode = con.getResponseCode();
        System.out.println("\nSending 'POST' request to URL : " + url);
        System.out.println("Post parameters : " + urlParameters);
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
}
