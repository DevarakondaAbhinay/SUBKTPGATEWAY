/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.util.BSFLConstants;
import com.uniphore.base64Coder.Base64Coder;
import java.io.InputStream;
import java.util.ArrayList;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/**
 *
 * @author subashkumar.s
 */
public class BSFL_XMLReader extends DefaultHandler{
    private ArrayList<BSFLJlgLoanDetails> loanDetailsList;
    
    private BSFLJlgGroupLoanDetails jlgGroupDetails;
    private BSFLJlgLoanDetails loanDetails;

    public BSFLJlgGroupLoanDetails getJlgGroupDetails() {
        return jlgGroupDetails;
    }
    
    boolean bcoMobile=false;
    boolean bcoPin=false;
    boolean LsrID=false;
    boolean LoanType=false;
    boolean JlgGroupNo=false;
    boolean LoanDetailsList=false;
    boolean Customer=false;
    boolean CustomerName = false;
    boolean LoanNumber=false;
    boolean osAmount = false;
    boolean odAmount = false;
    boolean odDays = false;
    boolean CollectedAmount=false;
    boolean tobecollrepaySchedule = false;
    boolean ToBeCollectedAmount = false;
    boolean CustomerMobile = false;
    boolean CustMobileUpdation = false;
    
    boolean Status=false;
    boolean Reason=false;

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
//        System.out.print("<"+qName+">");
        if (qName.equalsIgnoreCase(BSFLConstants.Root)) {
            jlgGroupDetails = new BSFLJlgGroupLoanDetails();
        }else if (qName.equalsIgnoreCase(BSFLConstants.LSR_ID)) {
            LsrID = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.BCOMOBILE)) {
            bcoMobile = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.BCOPIN)) {
            bcoPin = true;
        }else if(qName.equalsIgnoreCase(BSFLConstants.Customer)) {
            Customer = true;
            loanDetails = new BSFLJlgLoanDetails();
            if(loanDetailsList==null){
                loanDetailsList=new ArrayList<BSFLJlgLoanDetails>();
            }
        }else if (qName.equalsIgnoreCase(BSFLConstants.LoanType)) {
            LoanType = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.JlgGroupNumber)) {
            JlgGroupNo = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.customerName)) {
            CustomerName = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.LoanNumber)) {
            LoanNumber = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.paidAmount)) {
            CollectedAmount = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.customerMobile)) {
            CustomerMobile = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.customerMobileUpdation)) {
            CustMobileUpdation = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.toBeCollectedAmount)) {
            ToBeCollectedAmount = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.osAmount)) {
            osAmount = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.odAmount)) {
            odAmount = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.odDays)) {
            odDays = true;
        }else if (qName.equalsIgnoreCase(BSFLConstants.repaySchedule)) {
            tobecollrepaySchedule = true;
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
//       System.out.println("</"+qName+">");
        if(qName.equalsIgnoreCase(BSFLConstants.Root)) {
            //add Customer object to list
            jlgGroupDetails.setLoanDetailsList(loanDetailsList);
        }else if(qName.equalsIgnoreCase(BSFLConstants.Customer)) {
            //add Customer object to list
            loanDetailsList.add(loanDetails);
        }else if (qName.equalsIgnoreCase(BSFLConstants.LSR_ID)) {
            LsrID = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.BCOMOBILE)) {
            bcoMobile = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.BCOPIN)) {
            bcoPin = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.JlgGroupNumber)) {
            JlgGroupNo = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.customerName)) {
            CustomerName = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.LoanNumber)) {
            LoanNumber = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.paidAmount)) {
            CollectedAmount = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.customerMobile)) {
            CustomerMobile = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.customerMobileUpdation)) {
            CustMobileUpdation = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.toBeCollectedAmount)) {
            ToBeCollectedAmount = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.osAmount)) {
            osAmount = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.odAmount)) {
            odAmount = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.odDays)) {
            odDays = false;
        }else if (qName.equalsIgnoreCase(BSFLConstants.repaySchedule)) {
            tobecollrepaySchedule = false;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        System.out.print(Base64Coder.decodeString(new String(ch, start, length)));
        try{
            if (LsrID) {
                jlgGroupDetails.setLsrId(Base64Coder.decodeString(new String(ch, start, length)));
                LsrID = false;
            }else if (bcoMobile) {
                jlgGroupDetails.setBcoMobile(Base64Coder.decodeString(new String(ch, start, length)));
                bcoMobile = false;
            } else if (bcoPin) {
                jlgGroupDetails.setBcoPin(Base64Coder.decodeString(new String(ch, start, length)));
                bcoPin = false;
            }  else if(LoanType) {
                jlgGroupDetails.setJlgLoan(Base64Coder.decodeString(new String(ch, start, length)));
                LoanType = false;
            }else if (JlgGroupNo) {
                jlgGroupDetails.setJlgGroupNo(Base64Coder.decodeString(new String(ch, start, length)));
                JlgGroupNo = false;
            }else if (CustomerName) {
                loanDetails.setCustomerName(Base64Coder.decodeString(new String(ch, start, length)));
                CustomerName = false;
            }else if (LoanNumber) {
                loanDetails.setLoanNumber(Base64Coder.decodeString(new String(ch, start, length)));
                LoanNumber = false;
            }else if (CollectedAmount) {
                loanDetails.setCollectedAmount(Base64Coder.decodeString(new String(ch, start, length)));
                CollectedAmount = false;//TotCollectedAmount
            }else if (CustomerMobile) {
                loanDetails.setCustMobile(Base64Coder.decodeString(new String(ch, start, length)));
                CustomerMobile = false;
            }else if (CustMobileUpdation) {
                loanDetails.setCustMobUpdation(Base64Coder.decodeString(new String(ch, start, length)));
                CustMobileUpdation = false;
            }else if (ToBeCollectedAmount) {
                loanDetails.setTobecollAmount(Base64Coder.decodeString(new String(ch, start, length)));
                ToBeCollectedAmount = false;
            }else if (osAmount) {
                loanDetails.setOsAmount(Base64Coder.decodeString(new String(ch, start, length)));
                osAmount = false;
            }else if (odAmount) {
                loanDetails.setOdAmount(Base64Coder.decodeString(new String(ch, start, length)));
                odAmount = false;
            }else if (odDays) {
                loanDetails.setOdDays(Base64Coder.decodeString(new String(ch, start, length)));
                odDays = false;
            }else if (tobecollrepaySchedule) {
                loanDetails.setTobecollrepaySchedule(Base64Coder.decodeString(new String(ch, start, length)));
                tobecollrepaySchedule = false;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
     public static BSFLJlgGroupLoanDetails readInput(InputStream inputStream) throws Exception {
        SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
        SAXParser saxParser  = saxParserFactory.newSAXParser();
        BSFL_XMLReader handler = new BSFL_XMLReader();
        saxParser.parse(inputStream, handler);
        BSFLJlgGroupLoanDetails jlgGroupDetails = handler.getJlgGroupDetails();
        return jlgGroupDetails;
    }
}

