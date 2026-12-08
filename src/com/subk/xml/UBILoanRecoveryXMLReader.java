/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.form.UBILoanRecoveryForm;
import com.subk.form.UBILoanRecoveryTxnForm;
import com.subk.util.BSFLConstants;
import com.subk.util.UBILoanRecoveryConstants;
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
public class UBILoanRecoveryXMLReader extends DefaultHandler {

    private ArrayList<UBILoanRecoveryForm> loanDataList;
    private UBILoanRecoveryTxnForm transForm;
    private UBILoanRecoveryForm loanForm;

    public UBILoanRecoveryTxnForm getLoanTransForm() {
        return transForm;
    }
    boolean bcoMobile = false;
    boolean bcoPin = false;
    boolean channel = false;
    boolean totalTransAmount = false;
    boolean recoveryId = false;
    boolean loanRefNo = false;
    boolean transAmount = false;
    boolean root = false;

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        System.out.print("<" + qName + ">");
        if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.ROOT)) {
            transForm = new UBILoanRecoveryTxnForm();
            root = true;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.BCOMOBILE)) {
            bcoMobile = true;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.BCOPIN)) {
            bcoPin = true;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.CHANNEL)) {
            channel = true;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.TOTALTRANSAMOUNT)) {
            totalTransAmount = true;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.RECOVERYID)) {
            recoveryId = true;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.SUB_ROOT)) {
            loanForm = new UBILoanRecoveryForm();
            if (loanDataList == null) {
                loanDataList = new ArrayList<UBILoanRecoveryForm>();
            }
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.LOANREFNO)) {
            loanRefNo = true;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.TRANSAMOUNT)) {
            transAmount = true;
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        System.out.println("</" + qName + ">");
        if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.ROOT)) {
            transForm.setLoanRecoveryTxnList(loanDataList);
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.BCOMOBILE)) {
            bcoMobile = false;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.BCOPIN)) {
            bcoPin = false;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.CHANNEL)) {
            channel = false;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.TOTALTRANSAMOUNT)) {
            totalTransAmount = false;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.RECOVERYID)) {
            recoveryId = false;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.LOANREFNO)) {
            loanRefNo = false;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.TRANSAMOUNT)) {
            transAmount = false;
        } else if (qName.equalsIgnoreCase(UBILoanRecoveryConstants.SUB_ROOT)) {
            loanDataList.add(loanForm);
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        System.out.print(Base64Coder.decodeString(new String(ch, start, length)));
        try {
            if (bcoMobile) {
                transForm.setBcoMobile(Base64Coder.decodeString(new String(ch, start, length)));
                bcoMobile = false;
            } else if (bcoPin) {
                transForm.setBcoPin(Base64Coder.decodeString(new String(ch, start, length)));
                bcoPin = false;
            } else if (channel) {
                transForm.setChannel(Base64Coder.decodeString(new String(ch, start, length)));
                channel = false;
            } else if (totalTransAmount) {
                transForm.setTotalTransAmount(Base64Coder.decodeString(new String(ch, start, length)));
                totalTransAmount = false;
            } else if (recoveryId) {
                transForm.setRecoveryId(Base64Coder.decodeString(new String(ch, start, length)));
                recoveryId = false;
            } else if (loanRefNo) {
                loanForm.setLoanRefNo(Base64Coder.decodeString(new String(ch, start, length)));
                loanRefNo = false;
            } else if (transAmount) {
                loanForm.setTransAmount(Base64Coder.decodeString(new String(ch, start, length)));
                transAmount = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static UBILoanRecoveryTxnForm readInput(InputStream inputStream) throws Exception {
        SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
        SAXParser saxParser = saxParserFactory.newSAXParser();
        UBILoanRecoveryXMLReader handler = new UBILoanRecoveryXMLReader();
        saxParser.parse(inputStream, handler);
        UBILoanRecoveryTxnForm transForm = handler.getLoanTransForm();
        return transForm;
    }
}
