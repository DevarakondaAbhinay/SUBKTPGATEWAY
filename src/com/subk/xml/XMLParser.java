/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;


//import com.subk.util.StreamUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;


import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

/**
 *
 * @author Murali
 */
public class XMLParser {
protected org.apache.log4j.Logger log = org.apache.log4j.Logger.getLogger(XMLParser.class);
    private final InputStream is;

    public XMLParser(InputStream is) {
        log.info("Parser has been initilized.");
        this.is = is;
//        System.out.println(StreamUtil.getString(is));
    }

    public HashMap<String, String> getMap() throws SAXException, ParserConfigurationException, IOException {
       System.out.println("inside parse by dom");
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        HashMap ht = new HashMap();
       
            // System.out.println("inside parse by dom 1");
            //Using factory get an instance of document builder
            DocumentBuilder db = dbf.newDocumentBuilder();
            //parse using builder to get DOM representation of the XML file
            Document doc = db.parse(is);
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
       
        System.out.println("parseByDom is finished"+ht);
        return ht;
    }
}
