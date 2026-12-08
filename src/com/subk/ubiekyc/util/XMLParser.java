package com.subk.ubiekyc.util;

import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 *
 * @author subashkumar.s
 */
public class XMLParser {
    public HashMap<String,String> parseXmlData(String xmlData){
        HashMap<String,String> map = new HashMap<String,String>();
        DocumentBuilderFactory factory = null;
        DocumentBuilder builder = null;
        Document document = null;
        
        try {
            factory = DocumentBuilderFactory.newInstance();
            builder = factory.newDocumentBuilder();
            //Build Document
            InputSource is = new InputSource();
            System.out.println("is" + is);
            is.setCharacterStream(new StringReader(xmlData));
            document = builder.parse(is);
            //Normalize the XML Structure; It's just too important !!
            document.getDocumentElement().normalize();
            //Here comes the root node
            Element root = document.getDocumentElement();
            System.out.println("Root Element: " + root.getNodeName());
            
            NodeList children = root.getChildNodes();
            for (int i = 0; i < children.getLength(); i++) {
                Node node = children.item(i);
                NodeList nList = document.getElementsByTagName(node.getNodeName());
                visitChildNodes(map,nList);
            }
        } catch (ParserConfigurationException pce) {
            pce.printStackTrace();
            return null;
        } catch (SAXException sAXEx) {
            sAXEx.printStackTrace();
            return null;
        } catch (IOException iOEx) {
            iOEx.printStackTrace();
            return null;
        }
         
        return map;
    }
    //This function is called recursively
    private void visitChildNodes(HashMap<String,String> map,NodeList nList) {
        for (int temp = 0; temp < nList.getLength(); temp++) {
            Node node = nList.item(temp);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
//                System.out.println("Node Name = " + node.getNodeName() + "; Value = " + node.getTextContent());
                if(!node.getNodeName().equals("Resp") && !node.getNodeName().equals("DeviceInfo") && !node.getNodeName().equals("Additional_Info"))
                    map.put(node.getNodeName(), node.getTextContent());
                //Check all attributes
                if (node.hasAttributes()) {
                    // get attributes names and values
                    NamedNodeMap nodeMap = node.getAttributes();
                    for (int i = 0; i < nodeMap.getLength(); i++) {
                        Node tempNode = nodeMap.item(i);
//                        System.out.println("Attr name : " + tempNode.getNodeName() + "; Value = " + tempNode.getNodeValue());
                        if(!tempNode.getNodeName().equals("errCode") && !tempNode.getNodeName().equals("errInfo"))
                        map.put(tempNode.getNodeName(), tempNode.getNodeValue());
                    }
                    if (node.hasChildNodes()) {
                        //We got more childs; Let's visit them as well
                        visitChildNodes(map,node.getChildNodes());
                    }
                }
            }
        }
    }
}
