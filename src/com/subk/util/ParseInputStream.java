/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.io.InputStream;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author Ramakrishna
 */
public class ParseInputStream {

    public HashMap parseByDom(InputStream ins) throws Exception {
        System.out.println("inside parse by dom");
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        HashMap<String, String> ht = new HashMap();

        // System.out.println("inside parse by dom 1");
        //Using factory get an instance of document builder
        DocumentBuilder db = dbf.newDocumentBuilder();
        //parse using builder to get DOM representation of the XML file
        Document doc = db.parse(ins);
        Element element = doc.getDocumentElement();
        NodeList responseNodes = element.getChildNodes();
        //   System.out.println("inside parse by dom 2");
        for (int i = 0; i < responseNodes.getLength(); i++) {
            Node node = responseNodes.item(i);
            // System.out.println(node.getNodeName());
            if (node.getNodeType() == 1) {
                String nodename = node.getNodeName();
                String content = node.getTextContent();
                //   System.out.println(nodename + ":" + content);

                ht.put(nodename, content);
            }
        }

        System.out.println("parseByDom is finished");
        return ht;
    }

    public HashMap parseByDom2(InputStream ins) throws Exception {
        System.out.println("inside parse by dom");
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        HashMap<String, String> ht = new HashMap();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(ins);
        Element element = doc.getDocumentElement();
        NodeList responseNodes = element.getChildNodes();
        for (int i = 0; i < responseNodes.getLength(); i++) {
            Node node = responseNodes.item(i);
            NamedNodeMap attr = node.getAttributes();
            if (null != attr) {
                for (int a = 0; a < attr.getLength(); a++) {
                    Node p = attr.item(a);
                    String nodename = p.getNodeName();
                    String content = p.getNodeValue();
//                    System.out.println("1" + nodename + ":" + content);
                    ht.put(nodename, content);
//                    System.out.println("Attribute value:" + p.getNodeValue());
                }
            }
            if (node.getNodeType() == 1) {
                NodeList chNodes = node.getChildNodes();
                if (chNodes != null && chNodes.getLength() > 0) {
                    for (int j = 0; j < chNodes.getLength(); j++) {
                        NamedNodeMap attr2 = node.getAttributes();
                        if (null != attr2) {
                            for (int a = 0; a < attr2.getLength(); a++) {
                                Node p = attr2.item(a);
                                String nodename = p.getNodeName();
                                String content = p.getNodeValue();
                                System.out.println("2" + nodename + ":" + content);
                                ht.put(nodename, content);
                            }
                        }

                        Node chnode = chNodes.item(j);
                        if (chnode.getNodeType() == 1) {

                            NamedNodeMap attr3 = chnode.getAttributes();
                            if (null != attr3) {
                                for (int a = 0; a < attr3.getLength(); a++) {
                                    Node p = attr3.item(a);
                                    String nodename = p.getNodeName();
                                    String content = p.getNodeValue();
//                                    System.out.println("3" + nodename + ":" + content);
                                    ht.put(nodename, content);
                                }
                            }

                            String nodename = chnode.getNodeName();
                            String content = chnode.getTextContent();
//                            System.out.println("4" + nodename + ":" + content);
                            ht.put(nodename, content);
                        }else {
                            String nodename = node.getNodeName();
                            String content = node.getTextContent();
                            ht.put(nodename, content); 
                        }
                    }
                } else {
                    String nodename = node.getNodeName();
                    String content = node.getTextContent();
//                    System.out.println("5" + nodename + ":" + content);
                    ht.put(nodename, content);
                }


            }
        }

        System.out.println("parseByDom is finished");
        return ht;
    }
    }
