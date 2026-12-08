package com.subk.xml;

import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/**
 *
 * @author subash
 */
public class CsrTrackingParser {

    public static Tracker parseInputStream(InputStream inputStream) {
        Tracker tracker = null;
        TrackingData trackData =  null;
        ArrayList<TrackingData> dataList = new ArrayList<TrackingData>();
        try {
            DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
            InputSource is = new InputSource();
//            is.setCharacterStream(new StringReader(xmlData));
            is.setCharacterStream(new InputStreamReader(inputStream));

            Document doc = docBuilder.parse(is);

            // normalize text representation
            doc.getDocumentElement().normalize();

            NodeList tpList = doc.getElementsByTagName("TP_GATEWAY");
            for (int s = 0; s < tpList.getLength(); s++) {
                Node firstWordNode = tpList.item(s);
                if (firstWordNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element rootElement = (Element) firstWordNode;
                    tracker = new Tracker();
                    //-------
                    NodeList firstWordList = rootElement.getElementsByTagName("CSCMOBILE");
                    Element firstWDElement = (Element) firstWordList.item(0);

                    NodeList textWDList = firstWDElement.getChildNodes();
                    tracker.setCscMobile(((Node) textWDList.item(0)).getNodeValue().trim());

                    NodeList secondWordList = rootElement.getElementsByTagName("PASSWORD");
                    Element secondWDElement = (Element) secondWordList.item(0);

                    NodeList textWDList2 = secondWDElement.getChildNodes();
                    tracker.setPassword(((Node) textWDList2.item(0)).getNodeValue().trim());
                    //-------

                    NodeList subRootList = rootElement.getElementsByTagName("TRACKING_DATA");

                    for (int i = 0; i < subRootList.getLength(); i++) {
                        Node firstFLNode = subRootList.item(i);
                        if (firstFLNode.getNodeType() == Node.ELEMENT_NODE) {
                            Element firstWdElement = (Element) firstWordNode;
                            trackData = new TrackingData();
                            //-------
                            NodeList latitudeList = firstWdElement.getElementsByTagName("LATITUDE");
                            Element latitudeElement = (Element) latitudeList.item(i);
                            NodeList textLatitudeList = latitudeElement.getChildNodes();
                            trackData.setLatitude(((Node) textLatitudeList.item(0)).getNodeValue().trim());
                            //-------
                            NodeList longitudeList = rootElement.getElementsByTagName("LONGITUDE");
                            Element longitudeElement = (Element) longitudeList.item(i);
                            NodeList textLongitudeList = longitudeElement.getChildNodes();
                            trackData.setLongitude(((Node) textLongitudeList.item(0)).getNodeValue().trim());
                            //-------
                            NodeList batteryList = rootElement.getElementsByTagName("BATTERY");
                            Element batteryElement = (Element) batteryList.item(i);
                            NodeList textBatterList = batteryElement.getChildNodes();
                            trackData.setBattery(((Node) textBatterList.item(0)).getNodeValue().trim());
                            dataList.add(trackData);
                            //-------
                            NodeList datetimeList = rootElement.getElementsByTagName("DATE_TIME");
                            Element datetimeElement = (Element) datetimeList.item(i);
                            NodeList textDatetimeList = datetimeElement.getChildNodes();
                            trackData.setDateTime(((Node) textDatetimeList.item(0)).getNodeValue().trim());
                            dataList.add(trackData);
                        }
                    }
                    tracker.setDataList(dataList);
                    System.out.println(tracker.toString());

                }//end of if clause

            }//end of for loop with s var

        } catch (SAXParseException err) {
            System.out.println("** Parsing error" + ", line "
                    + err.getLineNumber() + ", uri " + err.getSystemId());
            System.out.println(" " + err.getMessage());

        } catch (SAXException e) {
            Exception x = e.getException();
            ((x == null) ? e : x).printStackTrace();

        } catch (Throwable t) {
            t.printStackTrace();
        }
        return tracker;
    }

}
