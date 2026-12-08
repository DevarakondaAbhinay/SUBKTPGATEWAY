/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.util.YES_Bank_Constants;
import com.subk.form.YES_Bank_Loan_Details;
import com.subk.form.YES_Bank_SHG_Group_Details;
import com.uniphore.base64Coder.Base64Coder;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/**
 *
 * @author Ramakrishna-IT
 */
public class YESBank_XMLReader extends DefaultHandler {

    
    private ArrayList<YES_Bank_Loan_Details> loanDetailsList;
    
    private YES_Bank_SHG_Group_Details shgDetails;
    private YES_Bank_Loan_Details loanDetails;

    public YES_Bank_SHG_Group_Details getShgGroupDetails() {
        return shgDetails;
    }
    
    boolean bBcoMobile=false;
    boolean bBcoPin=false;
    boolean bLsrID=false;
    boolean bShgNumber=false;
    boolean bLoanDetailsList=false;
    boolean bUnitCode=false;
    boolean bCompanyCode=false;
    boolean bRepayType=false;
    boolean bMainCode=false;
    boolean bTransID=false;
    boolean bDateTime=false;
    
    boolean bTotalAmount=false;
    boolean bLoanNumber=false;
    boolean bName=false;
    boolean bToBeCollectedAmount=false;
    boolean bCustomerMobile=false;
    boolean bMobileNoUpdate=false;
    
    boolean bPaidAmount=false;
    boolean bOutstandingAmount=false;
    boolean bStatus=false;
    boolean bReason=false;

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        System.out.println("Start Tag:"+qName);
        if (qName.equalsIgnoreCase(YES_Bank_Constants.TRoot)) {
            shgDetails = new YES_Bank_SHG_Group_Details();
        }else if (qName.equalsIgnoreCase(YES_Bank_Constants.Tcustomer)) {
            //bDateTime = true;
            loanDetails = new YES_Bank_Loan_Details();
            if(loanDetailsList==null){
                loanDetailsList=new ArrayList<YES_Bank_Loan_Details>();
            }
        }else if (qName.equalsIgnoreCase(YES_Bank_Constants.TbcoMobile)) {
            bBcoMobile = true;
        }else if (qName.equalsIgnoreCase(YES_Bank_Constants.TbcoPin)) {
            bBcoPin = true;
        }else if (qName.equalsIgnoreCase(YES_Bank_Constants.TshgNumber)) {
            bShgNumber = true;
        }  else if (qName.equalsIgnoreCase(YES_Bank_Constants.TlsrID)) {
            bLsrID = true;
        }else if (qName.equalsIgnoreCase(YES_Bank_Constants.TtotalPaidAmout)) {
            bTotalAmount = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TunitCode)) {
            bUnitCode = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TcompanyCode)) {
            bCompanyCode = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TrepayType)) {
            bRepayType = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TmainCode)) {
            bMainCode = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TtransID)) {
            bTransID = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TdateTime)) {
            bDateTime = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TloanNumber)) {
            bLoanNumber = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TcustomerName)) {
            bName = true;
        }  else if (qName.equalsIgnoreCase(YES_Bank_Constants.TtoBeCollectedAmount)) {
            bToBeCollectedAmount = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TpaidAmount)) {
            bPaidAmount = true;
        }else if (qName.equalsIgnoreCase(YES_Bank_Constants.ToutstandingAmount)) {
            bOutstandingAmount = true;
        }  else if (qName.equalsIgnoreCase(YES_Bank_Constants.TcustomerMobile)) {
            bCustomerMobile = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.TmobileNoUpdate)) {
            bMobileNoUpdate = true;
        }  else if (qName.equalsIgnoreCase(YES_Bank_Constants.Tstatus)) {
            bStatus = true;
        } else if (qName.equalsIgnoreCase(YES_Bank_Constants.Treason)) {
            bReason = true;
        } 
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        
       System.out.println("End Tag:"+qName);
        
        if (qName.equalsIgnoreCase(YES_Bank_Constants.TRoot)) {
            //add Employee object to list
            shgDetails.setLoanDetailsList(loanDetailsList);
        }else   if (qName.equalsIgnoreCase(YES_Bank_Constants.Tcustomer)) {
            //add Employee object to list
            loanDetailsList.add(loanDetails);
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        System.out.println("data:"+Base64Coder.decodeString(new String(ch, start, length)));
        
        try{
         if (bBcoMobile) {
            shgDetails.setBcoMobile(Base64Coder.decodeString(new String(ch, start, length)));
            bBcoMobile = false;
        }else if (bBcoPin) {
            shgDetails.setBcoPin(Base64Coder.decodeString(new String(ch, start, length)));
            bBcoPin = false;
        } else if (bLsrID) {
            shgDetails.setLsrID(Base64Coder.decodeString(new String(ch, start, length)));
            bLsrID = false;
        } else if (bShgNumber) {
            shgDetails.setShgNumber(Base64Coder.decodeString(new String(ch, start, length)));
            bShgNumber = false;
        }else if (bTotalAmount) {
            shgDetails.setTotalPaidAmout(Base64Coder.decodeString(new String(ch, start, length)));
            bTotalAmount = false;
        }else if (bUnitCode) {
            shgDetails.setUnitCode(Base64Coder.decodeString(new String(ch, start, length)));
            bUnitCode = false;
        } else if (bCompanyCode) {
            shgDetails.setCompanyCode(Base64Coder.decodeString(new String(ch, start, length)));
            bCompanyCode = false;
        } else if (bRepayType) {
            shgDetails.setRepayType(Base64Coder.decodeString(new String(ch, start, length)));
            bRepayType = false;
        } else if (bMainCode) {
            shgDetails.setMainCode(Base64Coder.decodeString(new String(ch, start, length)));
            bMainCode = false;
        } else if (bTransID) {
            shgDetails.setTransID(Base64Coder.decodeString(new String(ch, start, length)));
            bTransID = false;
        } else if (bDateTime) {
            shgDetails.setDateTime(Base64Coder.decodeString(new String(ch, start, length)));
            bDateTime = false;
        } else if (bLoanNumber) {
            loanDetails.setLoanNumber(Base64Coder.decodeString(new String(ch, start, length)));
            bLoanNumber = false;
        } else if (bName) {
            loanDetails.setCustomerName(Base64Coder.decodeString(new String(ch, start, length)));
            bName = false;
        }else if (bToBeCollectedAmount) {
            loanDetails.setToBeCollectedAmount(Base64Coder.decodeString(new String(ch, start, length)));
            bToBeCollectedAmount = false;
        }else if (bPaidAmount) {
            loanDetails.setPaidAmount(Base64Coder.decodeString(new String(ch, start, length)));
            bPaidAmount = false;
        }else if (bOutstandingAmount) {
            loanDetails.setOutstandingAmount(Base64Coder.decodeString(new String(ch, start, length)));
            bOutstandingAmount = false;
        } else if (bCustomerMobile) {
            loanDetails.setCustomerMobile(Base64Coder.decodeString(new String(ch, start, length)));
            bCustomerMobile = false;
        }else if (bMobileNoUpdate) {
            loanDetails.setMobileNoUpdation(Base64Coder.decodeString(new String(ch, start, length)));
            bMobileNoUpdate = false;
        }else if (bStatus) {
            shgDetails.setStatus(Base64Coder.decodeString(new String(ch, start, length)));
            bStatus = false;
        } else if (bReason) {
            shgDetails.setReason(Base64Coder.decodeString(new String(ch, start, length)));
            bReason = false;
        }
         
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    
     public static YES_Bank_SHG_Group_Details readInput(InputStream inputStream) throws Exception {
        SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
       SAXParser saxParser  = saxParserFactory.newSAXParser();
        YESBank_XMLReader handler = new YESBank_XMLReader();
        saxParser.parse(inputStream, handler);
        YES_Bank_SHG_Group_Details shgGroupDetails = handler.getShgGroupDetails();
        return shgGroupDetails;
    }
}
