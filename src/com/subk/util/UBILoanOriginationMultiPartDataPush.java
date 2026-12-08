/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.LoanOriginationForm;
import com.subk.xml.UBILoanOriginationXMLGenerate;
import static com.uniphore.util.HttpRequestHandler.getElementValue;
import com.uniphore.util.ResourceBundleObject;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.KeyManagementException;
import java.security.Security;
import java.util.HashMap;
import java.util.ResourceBundle;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.commons.io.IOUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.content.InputStreamBody;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author abhilash.d
 */
public class UBILoanOriginationMultiPartDataPush {

    private Logger logger = Logger.getLogger(UBILoanOriginationMultiPartDataPush.class);
    private static final ResourceBundle rb = ResourceBundle.getBundle("systempath");
    private String reason;
    private String status;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    String serverRequest = null;
    HashMap map = new HashMap();

    public boolean pushApplicationsDataFiles(LoanOriginationForm applicationDetails, File pdfFilepath, File kycpdffilepath, String applicantphoto) throws Exception {
        logger.info("**************************pushApplicationsDataFiles************************");
        HashMap ht = new HashMap();
//        ResourceBundle rb = ResourceBundleObject.getInstance();

        UBILoanOriginationXMLGenerate xml = new UBILoanOriginationXMLGenerate("LoanOrigination");
        applicationDetails.setuHVerificationStatus(UBILoanConstants.APPROVED);
        applicationDetails.setuHUpdatedDatetime(DateTimeUtil.getDateTime());
        applicationDetails.setBankVerificationStatus(UBILoanConstants.PENDING);
        serverRequest = xml.request(applicationDetails);
        String serverUrl = rb.getString("UBILoanOrigination_IP");
        String serverUrl1 = null;
//        try {
//            ResourceBundle rb = ResourceBundleObject.getInstance();
//            serverUrl1 = rb.getString("UBILoanOrigination_IP");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        if (serverUrl == null) {
//            status = "S5";
//            reason = "FIGUrl is not defined";
//            return false;
//        }
        serverUrl = "https://" + serverUrl + UBILoanConstants.UBI_PUSH_APP_DETAILS_MULTIPART_URL;
        logger.info("String url#############################:  " + serverUrl);
        File applicantphotofile = new File(applicantphoto);
        try {
//            HttpClient httpclient = new DefaultHttpClient();
//            HttpPost httppost = new HttpPost(serverUrl);
            URL url = new URL(serverUrl);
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
                logger.info("KeyManagementException " + ex);
            }
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            HostnameVerifier hv = new HostnameVerifier() {
                public boolean verify(String urlHostName, SSLSession session) {
                    logger.info("Warning: URL Host: " + urlHostName + " vs. " + session.getPeerHost());
                    return true;
                }
            };
            HttpsURLConnection.setDefaultHostnameVerifier(hv);
            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
            conn.setReadTimeout(10000);
            conn.setConnectTimeout(15000);
            conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            conn.setDoInput(true);
            conn.setDoOutput(true);

            conn.setRequestProperty("Connection", "Keep-Alive");
            FileInputStream pdffileInputstream = new FileInputStream(pdfFilepath.getAbsoluteFile());
            byte[] pdfdata = IOUtils.toByteArray(pdffileInputstream);
            InputStreamBody pdfcontentbody = new InputStreamBody(new ByteArrayInputStream(pdfdata), "FXAppraisal");
            //
            FileInputStream kycpdffileInputstream = new FileInputStream(kycpdffilepath.getAbsoluteFile());
            byte[] kycpdfdata = IOUtils.toByteArray(kycpdffileInputstream);
            InputStreamBody kycpdfcontentbody = new InputStreamBody(new ByteArrayInputStream(kycpdfdata), "ApplicantKYCDoc");
            
            InputStreamBody Applicationcontentbody = new InputStreamBody(new ByteArrayInputStream(serverRequest.getBytes(Charset.forName("UTF-8"))), "xmlfile");

            FileInputStream applphotofileInputstream = new FileInputStream(applicantphotofile.getAbsoluteFile());
            byte[] applphotodata = IOUtils.toByteArray(applphotofileInputstream);
            InputStreamBody applphotocontentbody = new InputStreamBody(new ByteArrayInputStream(applphotodata), "ApplicantPhoto");

            MultipartEntity reqEntity = new MultipartEntity();
            reqEntity.addPart("FXAppraisal", pdfcontentbody);
            reqEntity.addPart("xmlfile", Applicationcontentbody);
            reqEntity.addPart("ApplicantKYCDoc", kycpdfcontentbody);
            reqEntity.addPart("ApplicantPhoto", applphotocontentbody);
            conn.addRequestProperty("Content-length", reqEntity.getContentLength() + "");
            conn.addRequestProperty(reqEntity.getContentType().getName(), reqEntity.getContentType().getValue());
            OutputStream os = conn.getOutputStream();
            reqEntity.writeTo(conn.getOutputStream());
            os.close();
            conn.connect();

            if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
              InputStream xmlfileresponseInputstream =  conn.getInputStream();
                if (xmlfileresponseInputstream.available() > 0) {
                    ht = domParser(xmlfileresponseInputstream);
                } else {
                    ht.put("STATUS", "01");
                    ht.put("REASON", "No Response");
                }
                status = (String) ht.get("STATUS");
                logger.info("Status:" + status);
                reason = (String) ht.get("REASON");
                logger.info("Reason:" + reason);
                if (status != null && status.equalsIgnoreCase("00")) {
                    return true;
                } else {
                    return false;
                }
            } else {
                    return false;
            }

//            httppost.setEntity(reqEntity);
//            HttpResponse response = httpclient.execute(httppost);
//            HttpEntity entity = response.getEntity();
//            String responseEntity = EntityUtils.toString(entity);
//            InputStream xmlfileresponseInputstream = new ByteArrayInputStream(responseEntity.getBytes(Charset.forName("UTF-8")));
//            int statuscode = response.getStatusLine().getStatusCode();
//            System.out.println("Status Code:::::::::::  " + statuscode);
//            if (statuscode == 200) {
//                if (xmlfileresponseInputstream.available() > 0) {
//                    ht = domParser(xmlfileresponseInputstream);
//                } else {
//                    ht.put("STATUS", "01");
//                    ht.put("REASON", "No Response");
//                }
//                status = (String) ht.get("STATUS");
//                logger.info("Status:" + status);
//                reason = (String) ht.get("REASON");
//                logger.info("Reason:" + reason);
//                if (status != null && status.equalsIgnoreCase("00")) {
//                    return true;
//                } else {
//                    return false;
//                }
//            } else {
//                return false;
//            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Ex:" + MyException.getExceptionLog(e));
            e.printStackTrace();
            status = "S5";
            logger.info("**************************pushApplicationsDataFiles************************");
            return false;
        }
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
            System.out.println("Exception in Parsing the XML Data in XMLParser parseByDom method : " + e);
            hashMap.put("STATUS", "300");
            hashMap.put("REASON", "Parsing Error : Improper Response From Server");
        }
        return hashMap;

    }

    public HashMap retrieveValue(Node node, int index) {

        try {
            String nodeName = node.getNodeName();
            String nodeValue = getElementValue(node);
            StringBuffer buffer = new StringBuffer();
            for (int i = 0; i < 1; i++) {
                buffer.append(" ");
            }
            System.out.println("NodeName: " + nodeName + ", NodeValue: " + nodeValue);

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
            System.out.println("Exception in Parsing the XML Data in XMLParser parseByDom method : " + e);
            map.put("STATUS", "300");
            map.put("REASON", "Parsing Error : Improper Response From Server");
        }
        return map;
    }
}
