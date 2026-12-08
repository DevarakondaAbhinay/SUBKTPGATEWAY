/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.util.YES_Bank_Constants;
import com.subk.form.YES_Bank_Loan_Details;
import com.subk.form.YES_Bank_SHG_Group_Details;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import java.io.StringWriter;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/**
 *
 * @author Ramakrishna-IT
 */
public class YESBank_XMLCreation {
  static  Log log=new Log();
  static  Logger logger;

   static{
       logger=log.getLogger(YESBank_XMLCreation.class);
   }

    public static String createXMLString(YES_Bank_SHG_Group_Details groupDetails) throws Exception{
        

        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder;
     
            dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.newDocument();
            //add elements to Document
            Element rootElement =
                    doc.createElementNS("http://www.journaldev.com/employee", YES_Bank_Constants.TRoot);
            //append root element to document
            doc.appendChild(rootElement);

            if (groupDetails.getShgNumber() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TshgNumber, groupDetails.getShgNumber()));
            }
            if (groupDetails.getLsrID() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TlsrID, groupDetails.getLsrID()));
            }
            if (groupDetails.getUnitCode() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TunitCode, groupDetails.getUnitCode()));
            }
            if (groupDetails.getCompanyCode() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TcompanyCode, groupDetails.getCompanyCode()));
            }
            if (groupDetails.getRepayType() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TrepayType, groupDetails.getRepayType()));
            }

            if (groupDetails.getMainCode() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TmainCode, groupDetails.getMainCode()));
            }
            if (groupDetails.getTransID() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TtransID, groupDetails.getTransID()));
            }
            if (groupDetails.getDateTime() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TdateTime, groupDetails.getDateTime()));
            }

             if (groupDetails.getStatus() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.Tstatus, groupDetails.getStatus()));
            }
              if (groupDetails.getReason() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.Treason, groupDetails.getReason()));
            }
            
              
               if (groupDetails.getTotalPaidAmout() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TtotalPaidAmout, groupDetails.getTotalPaidAmout()));
            }

                 
               if (groupDetails.getBcoID() != null) {
                rootElement.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TbcoId, groupDetails.getBcoID()));
            }
               
            //append first child element to root element
            ArrayList<YES_Bank_Loan_Details> loanDetailsList = groupDetails.getLoanDetailsList();
            if (loanDetailsList != null) {
                for (int i = 0; i < loanDetailsList.size(); i++) {
                    YES_Bank_Loan_Details loanDetails = loanDetailsList.get(i);
                    if (loanDetails != null) {
                        rootElement.appendChild(getCustomer(doc, loanDetails));
                    }
                }
            }
            StringWriter writer = new StringWriter();
            StreamResult result = new StreamResult(writer);
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMSource source = new DOMSource(doc);
            transformer.transform(source, result);
            System.out.println("XML IN String format is: \n" + writer.toString());
            System.out.println("DONE");
            return writer.toString();
            
        
    }

    private static Node getCustomer(Document doc, YES_Bank_Loan_Details loanDetails) {
        Element employee = doc.createElement(YES_Bank_Constants.Tcustomer);



        if (loanDetails.getCustomerName() != null) {
            employee.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TcustomerName, loanDetails.getCustomerName()));
        }

        if (loanDetails.getLoanNumber() != null) {
            employee.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TloanNumber, loanDetails.getLoanNumber()));
        }

        if (loanDetails.getPaidAmount() != null) {
            employee.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TpaidAmount, loanDetails.getPaidAmount()));
        }

        if (loanDetails.getCustomerMobile() != null) {
            employee.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TcustomerMobile, loanDetails.getCustomerMobile()));
        }
        
         if (loanDetails.getOutstandingAmount() != null) {
            employee.appendChild(getEmployeeElements(doc, YES_Bank_Constants.ToutstandingAmount, loanDetails.getOutstandingAmount()));
        }
         
          if (loanDetails.getToBeCollectedAmount() != null) {
            employee.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TtoBeCollectedAmount, loanDetails.getToBeCollectedAmount()));
        }
          
           if (loanDetails.getMobileNoUpdation() != null) {
            employee.appendChild(getEmployeeElements(doc, YES_Bank_Constants.TmobileNoUpdate, loanDetails.getMobileNoUpdation()));
        }
          
        return employee;
    }

    //utility method to create text node
    private static Node getEmployeeElements(Document doc, String name, String value) {
         
        Element node = doc.createElement(name);
        try{
            logger.info("Node:"+name+"  Value:"+value);
           value=(value==null)?"":value; 
        node.appendChild(doc.createTextNode(Base64Coder.encodeString(value)));
//            node.appendChild(doc.createTextNode((value)));
        }catch(Exception e){
        e.printStackTrace();
        }
        return node;
    }
}
