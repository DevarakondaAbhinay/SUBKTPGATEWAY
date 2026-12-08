/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.ubiekyc.network;

import com.subk.util.ParseInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author Suresh
 */
public class HttpRequestHandler {
    public Logger logger = Logger.getLogger(HttpRequestHandler.class);
    HashMap map = new HashMap();

    public String sendHttpRequest(String strUrl, String requestXML) {

        HttpURLConnection httpURLConnection = null;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            logger.info("url:"+strUrl);
//            logger.info("XML:"+requestXML);
            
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
            if (inputStream.available() > 0) {
                java.util.Scanner s = new java.util.Scanner(inputStream);
                s.useDelimiter("\\A");

                String streamString = s.hasNext() ? s.next() : "";
                return streamString;
            } else {
                return null;
            }
        } catch (Exception ex) {
            logger.error("Exception at HttpRequestHandler "+ex);
            return null;
        } finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e) {
                logger.error("Exception at HttpRequestHandler "+e);
            }
        }
    }
    public HashMap HttpRequestHandle(String strUrl, String requestXML) {

        
        
        HashMap ht = new HashMap();
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            logger.info("url:"+strUrl);
//            logger.info("XML:"+requestXML);
            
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
                logger.error("Exception at HttpRequestHandler "+e);
            }
        }
        return ht;
    }
    
    
    /**
     * 
     * 
     * 
     * @param strUrl
     * @param requestXML
     * @return completely parse including nodes, attributes and set in Hashmap
     */
    
    
    
    public HashMap httpRequestHandle2(String strUrl, String requestXML) {
        HashMap ht = new HashMap();
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            logger.info("url:"+strUrl);
            logger.info("XML:"+requestXML);
            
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
            if (inputStream.available() > 0) {
//                ht = domParser(inputStream);
                ht=new ParseInputStream().parseByDom2(inputStream);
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
                logger.error("Exception at HttpRequestHandler "+e);
            }
        }
        return ht;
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
    
    public HashMap httpRequestHandler(String urlmap,String Parameter){
        
           HashMap ht = new HashMap();
        logger.info("input;" + urlmap + Parameter);
        InputStream inputStream =null;
        try {

            String ResultResponse = "";

            String xmlData = Parameter;
//mappingURL
            xmlData = xmlData.replaceAll("^\\s+", "");
            URL url = new URL(urlmap);
            logger.info("Request urlData= " + url + xmlData);
            URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            conn.setDoInput(true);
            //conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(xmlData);
            wr.flush();
            wr.close();

            logger.info("Request Send Success");
            logger.info("waiting for response........");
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
                logger.error("Exception at HttpRequestHandler "+e);
            }
        }
        
        return ht;
        
    }
}
