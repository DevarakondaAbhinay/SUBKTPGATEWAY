/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.util;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author Bhaskar
 */
public class XMLParser {

    /**
     * 
     * @param ins
     * @return 
     */
    public HashMap parseByDom(InputStream ins) {
        HashMap hashMap = new HashMap();
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        try {
            //Using factory get an instance of document builder
            DocumentBuilder db = dbf.newDocumentBuilder();
            //parse using builder to get DOM representation of the XML file
            Document doc = db.parse(ins);
            Element element = doc.getDocumentElement();
            NodeList responseNodes = element.getChildNodes();
          
            for (int i = 0; i < responseNodes.getLength(); i++) {
                Node node = responseNodes.item(i);
                if (node.getNodeType() == 1) {
                    String nodename = node.getNodeName();
                  //  System.out.println(nodename);
                    String content = node.getTextContent();
                  //  System.out.println(content);
                    hashMap.put(nodename, content);
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Exception in Parsing the XML Data in XMLParser parseByDom method : " + exception);
            hashMap.put("STATUS", "300");
            hashMap.put("REASON", "Parsing Error : Improper Response From Server");
            System.out.println(hashMap);
            return hashMap;
        }
      //  System.out.println(hashMap);
        return hashMap;
    }

    /**
     * 
     * @param xml_hashMap
     * @return
     * @throws Exception 
     */
    public String xmlresp(HashMap xml_hashMap)  {
        StringBuilder stringbuilder = null;
        try {
            stringbuilder = new StringBuilder();
            stringbuilder.append("<SUBK_GATEWAY>\n");
            Set set = xml_hashMap.keySet();
            Iterator iterator = set.iterator();
            while (iterator.hasNext()) {
                String key = iterator.next().toString();
                stringbuilder.append("<").append(key).append(">").append(xml_hashMap.get(key)).append("</").append(key).append(">\n");
            }
            stringbuilder.append("</SUBK_GATEWAY>");
            //System.out.println("THE XML REPONSE :\n" + stringbuilder.toString());
        } catch (Exception exception) {
            System.out.println("Exception in xmlresp method of XMLParser : " + exception);
        }
        return stringbuilder.toString();
    }
    
    /**
     * 
     * @param xml_hashMap
     * @return
     * @throws Exception 
     */
    public String prepareXmlRequest(HashMap xml_hashMap,String rootTag) throws Exception {
        StringBuilder stringbuilder = null;
        try {
            stringbuilder = new StringBuilder();
            stringbuilder.append("<"+rootTag+">\n");
            Set set = xml_hashMap.keySet();
            Iterator iterator = set.iterator();
            while (iterator.hasNext()) {
                String key = iterator.next().toString();
                stringbuilder.append("<").append(key).append(">").append(xml_hashMap.get(key)).append("</").append(key).append(">\n");
            }
             stringbuilder.append("</"+rootTag+">");  
            //System.out.println("THE XML REPONSE :\n" + stringbuilder.toString());
        } catch (Exception exception) {
            System.out.println("Exception in xmlresp method of XMLParser : " + exception);
        }
        return stringbuilder.toString();
    }
    
}
