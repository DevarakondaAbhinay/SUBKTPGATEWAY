package com.uniphore.common;

/**
 * @author Administrator
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
import javax.xml.parsers.*;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.w3c.dom.*;
import java.io.*;


public class ParseXMLString {
String parse ="";

String AccountNumber = "";
String CusomerID = "";
String NUID = "";
String Bank_custid = "";
String Customer_mobile = "";
String SC  = "";
String Sepe  = "!";
String Zero = "0";

String Customer_address="";
String Customer_name ="";


  /**
 * @param x
 * @param svid
 * @return
 */
/**
 * @param x
 * @param svid
 * @return
 */
synchronized public String getMapXMLParser(String mapParse,String flag) {
	 String xmlRecords = mapParse.trim();
	String xmlRecord = mapParse.trim();
	String SVIDS = flag;
	System.out.println("SVIDS :"+SVIDS);
	System.out.println("xmlRecord Parse:"+xmlRecord);
	//xmlRecords ="\"+URN+"\";
	//String xmlRecords = "\"a\"";
	 // remove whit space
	xmlRecords = xmlRecords.replaceAll("^\\s+", "");

	System.out.println("xML ResponseJAVA :"+xmlRecords);
	//System.out.println("xML qwe--------------- :"+qwe);

//CHECK_MOBILE_REGISTRATION=22)( To Check caller registration)
if(SVIDS=="1" ||SVIDS.equals("1") )

{
	System.out.println("Condition SVIDS"+SVIDS);
	try {
		DocumentBuilderFactory dbf =
			DocumentBuilderFactory.newInstance();
		System.out.println("dbf"+dbf);
		DocumentBuilder db = dbf.newDocumentBuilder();
		System.out.println("db"+db);
		InputSource is = new InputSource();
		System.out.println("is"+is);
		is.setCharacterStream(new StringReader(xmlRecords));
		
		Document doc = db.parse(is);
		System.out.println("doc"+doc);
		NodeList nodes = doc.getElementsByTagName("customer");
		System.out.println("nodes"+nodes);
		// iterate the employees
		for (int i = 0; i < nodes.getLength(); i++) {
		   Element element = (Element) nodes.item(i);
			
			NodeList LG = element.getElementsByTagName("AccountNumber");
			Element	line = (Element) LG.item(0);
			System.out.println("AccountNumber: " + getCharacterDataFromElement(line));
			AccountNumber = getCharacterDataFromElement(line);
					   
		   NodeList RS = element.getElementsByTagName("CusomerID");
			line = (Element) RS.item(0);
			System.out.println("CusomerID: " + getCharacterDataFromElement(line));
			CusomerID = getCharacterDataFromElement(line);

			
			 NodeList SID = element.getElementsByTagName("NUID");
			  line = (Element) SID.item(0);
			 System.out.println("NUID: " + getCharacterDataFromElement(line));
			 NUID = getCharacterDataFromElement(line);
		  
		  
			
					  
			NodeList TOUT = element.getElementsByTagName("Bank_custid");
			line = (Element) TOUT.item(0);
			System.out.println("Bank_custid: " + getCharacterDataFromElement(line));
			Bank_custid = getCharacterDataFromElement(line);
			
			NodeList UA = element.getElementsByTagName("Customer_mobile");
			line = (Element) UA.item(0);
			System.out.println("Customer_mobile: " + getCharacterDataFromElement(line));
			Customer_mobile = getCharacterDataFromElement(line);
			
			
			NodeList CM = element.getElementsByTagName("Customer_name");
			line = (Element) CM.item(0);
			System.out.println("Customer_name: " + getCharacterDataFromElement(line));
			Customer_name = getCharacterDataFromElement(line);
						
			NodeList CA = element.getElementsByTagName("Customer_address");
			line = (Element) CA.item(0);
			System.out.println("Customer_address: " + getCharacterDataFromElement(line));
			Customer_address = getCharacterDataFromElement(line);	
			//String Name0 =(element.getElementsByTagName("param").item(0).getAttributes().getNamedItem("name").getTextContent()).toString();
		   //String Value0 =(element.getElementsByTagName("param").item(0).getAttributes().getNamedItem("value").getTextContent()).toString();
		  // String Index0 =( element.getElementsByTagName("param").item(0).getAttributes().getNamedItem("index").getTextContent()).toString();
			parse = AccountNumber+Sepe+CusomerID+Sepe+NUID+Sepe+Bank_custid+Sepe+Customer_mobile+Sepe+Customer_name+Sepe+Customer_address;

			return parse;
		  
		  // parse = AccountNumber+Sepe+CusomerID+Sepe+NUID+Sepe+Bank_custid+Sepe+Customer_mobile+Sepe+Name0+Sepe+Value0+Sepe+Index0+Sepe;
		}//for
	}
	catch (Exception e) {
		e.printStackTrace();
		System.out.println(e);
		parse = "ERROR";
		return e.toString();
	}
}//if

//balace
//<bcbanking><ProcCode>312000</ProcCode><TransAmt>0</TransAmt><SysTracNum>100957</SysTracNum><TransTime>110303221828</TransTime><AIIC>0000000004</AIIC><ResCode>00</ResCode><MTI>210</MTI><Field54>0</Field54><Balance>120000</Balance><Field60>2010201020102010BASX</Field60></bcbanking>

else if(SVIDS=="2" ||SVIDS.equals("2") )

{
	System.out.println("Condition SVIDS"+SVIDS);
	try {
		DocumentBuilderFactory dbf =
			DocumentBuilderFactory.newInstance();
		System.out.println("dbf"+dbf);
		DocumentBuilder db = dbf.newDocumentBuilder();
		System.out.println("db"+db);
		InputSource is = new InputSource();
		System.out.println("is"+is);
		is.setCharacterStream(new StringReader(xmlRecords));
		
		Document doc = db.parse(is);
		System.out.println("doc"+doc);
		NodeList nodes = doc.getElementsByTagName("bcbanking");
		System.out.println("nodes"+nodes);
		// iterate the employees
		for (int i = 0; i < nodes.getLength(); i++) {
		   Element element = (Element) nodes.item(i);
			
			NodeList LG = element.getElementsByTagName("ProcCode");
			Element	line = (Element) LG.item(0);
			System.out.println("ProcCode: " + getCharacterDataFromElement(line));
			String ProcCode = getCharacterDataFromElement(line);
					   
		   NodeList RS = element.getElementsByTagName("TransAmt");
			line = (Element) RS.item(0);
			System.out.println("TransAmt: " + getCharacterDataFromElement(line));
			String TransAmt = getCharacterDataFromElement(line);

			
			 NodeList SID = element.getElementsByTagName("SysTracNum");
			  line = (Element) SID.item(0);
			 System.out.println("SysTracNum: " + getCharacterDataFromElement(line));
			 String SysTracNum = getCharacterDataFromElement(line);
		  
		  
			
					  
			NodeList TOUT = element.getElementsByTagName("TransTime");
			line = (Element) TOUT.item(0);
			System.out.println("TransTime: " + getCharacterDataFromElement(line));
			String TransTime = getCharacterDataFromElement(line);
			
			NodeList UA = element.getElementsByTagName("AIIC");
			line = (Element) UA.item(0);
			System.out.println("AIIC: " + getCharacterDataFromElement(line));
			String AIIC = getCharacterDataFromElement(line);
			
			
			NodeList CM = element.getElementsByTagName("ResCode");
			line = (Element) CM.item(0);
			System.out.println("ResCode: " + getCharacterDataFromElement(line));
			String ResCode = getCharacterDataFromElement(line);
						
			NodeList CA = element.getElementsByTagName("MTI");
			line = (Element) CA.item(0);
			System.out.println("MTI: " + getCharacterDataFromElement(line));
			String MTI = getCharacterDataFromElement(line);	
			
			NodeList CAf54 = element.getElementsByTagName("Field54");
			line = (Element) CAf54.item(0);
			System.out.println("Field54: " + getCharacterDataFromElement(line));
			String Field54 = getCharacterDataFromElement(line);
			
			NodeList CAbal = element.getElementsByTagName("Balance");
			line = (Element) CAbal.item(0);
			System.out.println("Balance: " + getCharacterDataFromElement(line));
			String Balance = getCharacterDataFromElement(line);
			String Field60=null;
			try
			{
			NodeList CAf60 = element.getElementsByTagName("Field60");
			line = (Element) CAf60.item(0);
			System.out.println("Field60: " + getCharacterDataFromElement(line));
		 Field60 = getCharacterDataFromElement(line);
			}
			
			catch(Exception e )
			{
				NodeList CAf60 = element.getElementsByTagName("field60");
				line = (Element) CAf60.item(0);
				System.out.println("Field60: " + getCharacterDataFromElement(line));
			 Field60 = getCharacterDataFromElement(line);
					
			}
		
			//String Name0 =(element.getElementsByTagName("param").item(0).getAttributes().getNamedItem("name").getTextContent()).toString();
		   //String Value0 =(element.getElementsByTagName("param").item(0).getAttributes().getNamedItem("value").getTextContent()).toString();
		  // String Index0 =( element.getElementsByTagName("param").item(0).getAttributes().getNamedItem("index").getTextContent()).toString();
			parse = ProcCode+Sepe+TransAmt+Sepe+SysTracNum+Sepe+TransTime+Sepe+AIIC+Sepe+ResCode+Sepe+MTI+Sepe+Field54+Sepe+Balance+Sepe+Field60;

			return parse;
		  
		  // parse = AccountNumber+Sepe+CusomerID+Sepe+NUID+Sepe+Bank_custid+Sepe+Customer_mobile+Sepe+Name0+Sepe+Value0+Sepe+Index0+Sepe;
		}//for
	}
	catch (Exception eB) {
		eB.printStackTrace();
		System.out.println(eB);
		parse = "ERROR";
		return eB.toString();
	}
}//if



return parse;
  }

synchronized public static String getCharacterDataFromElement(Element e) {
	Node child = e.getFirstChild();
	if (child instanceof CharacterData) {
	   CharacterData cd = (CharacterData) child;
	   return cd.getData();
	}
	return "?";
  }
  
  public static void main(String args[])
  {
	  ParseXMLString ps = new ParseXMLString();
	 // String XML = "<SUBK_GATEWAY><CUSMOBILE>1111003861</CUSMOBILE><CUSNAME>THIMMAKKA</CUSNAME ><AUTHTYPE>VB</AUTHTYPE><DUMMY>Yes </DUMMY><BANK>SB</BANK><STATUS>15</STATUS><REASON>Customer is InActive</REASON></SUBK_GATEWAY>";
	  String XML ="<bcbanking><ProcCode>512000</ProcCode><TransAmt>0</TransAmt><SysTracNum>2000029</SysTracNum><TransTime>20110525172218</TransTime><AIIC>0000000004</AIIC><ResCode>00</ResCode><MTI>STPA218A</MTI><Field54>0</Field54><Balance>0000000000000000&amp;001+10+110503000000|002+30+110503000000|002+20+110503000000|001+50+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+100+110503000000|002+30+110503000000|002+20+110503000000|001+50+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+100+110503000000|</Balance><Field60>2011201120112011BASX</Field60></bcbanking>";
	  String Parese = ps.getMapXMLParser(XML,"2");
	  System.out.println("Parese :"+Parese);
  }
}