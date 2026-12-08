/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.FiDaCollectionForm;
import com.subk.form.FiDaDataField;
import com.subk.util.FiDaConstants;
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
 * @author Ramakrishna
 */
public class FiDaCollectionReader extends DefaultHandler {

    private ArrayList<FiDaDataField> dataFields;
    private FiDaCollectionForm collectionForm;
    private FiDaDataField dataField;

    private FiDaCollectionForm getCollectionsData() {

        return collectionForm;
    }
    boolean fsId = false;
    boolean fsPin = false;
    boolean categoryId = false;
    boolean fieldId = false;
    boolean fieldValue = false;
    boolean bcoid=false;
    boolean Status = false;
    boolean Reason = false;
    boolean latidue=false;
    boolean longitude=false;
    boolean battery=false;
   

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        System.out.print("<"+qName+">");
        if (qName.equalsIgnoreCase(FiDaConstants.TROOT)) {
            collectionForm = new FiDaCollectionForm();
        } else if (qName.equalsIgnoreCase(FiDaConstants.TFSID)) {
            fsId = true;
        } else if (qName.equalsIgnoreCase(FiDaConstants.TFSPIN)) {
            fsPin = true;
        }else if (qName.equalsIgnoreCase(FiDaConstants.TBCOID)) {
            bcoid = true;
        }  else if (qName.equalsIgnoreCase(FiDaConstants.TFIELDID)) {
            fieldId = true;
        }else if (qName.equalsIgnoreCase(FiDaConstants.TCATEGORYID)) {
            categoryId = true;
        } else if (qName.equalsIgnoreCase(FiDaConstants.TFIELDVALUE)) {
            fieldValue = true;
        }  else if (qName.equalsIgnoreCase(FiDaConstants.LATITUDE)) {
            latidue = true;
        } else if (qName.equalsIgnoreCase(FiDaConstants.LONGITUDE)) {
            longitude = true;
        }else if (qName.equalsIgnoreCase(FiDaConstants.BATTERY)) {
            battery = true;
        } else if (qName.equalsIgnoreCase(FiDaConstants.TDATAFIELD)) {

            dataField = new FiDaDataField();

            if (dataFields == null) {
                dataFields = new ArrayList<FiDaDataField>();
            }

        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
       System.out.println("</"+qName+">");
        if (qName.equalsIgnoreCase(FiDaConstants.TROOT)) {
            collectionForm.setDataFields(dataFields);
        } else if (qName.equalsIgnoreCase(FiDaConstants.TDATAFIELD)) {
            //add Customer object to list
            dataFields.add(dataField);
        } else if (qName.equalsIgnoreCase(FiDaConstants.TFSID)) {
            fsId = false;
        } else if (qName.equalsIgnoreCase(FiDaConstants.TFSPIN)) {
            fsPin = false;
        }else if (qName.equalsIgnoreCase(FiDaConstants.TBCOID)) {
            bcoid = false;
        }  else if (qName.equalsIgnoreCase(FiDaConstants.TCATEGORYID)) {
            categoryId = false;
        } else if (qName.equalsIgnoreCase(FiDaConstants.TFIELDID)) {
            fieldId = false;
        } else if (qName.equalsIgnoreCase(FiDaConstants.TFIELDVALUE)) {
            fieldValue = false;
        }else if (qName.equalsIgnoreCase(FiDaConstants.LATITUDE)) {
            latidue = false;
        }else if (qName.equalsIgnoreCase(FiDaConstants.LONGITUDE)) {
            longitude = false;
        }else if (qName.equalsIgnoreCase(FiDaConstants.BATTERY)) {
            battery = false;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        System.out.print(Base64Coder.decodeString(new String(ch, start, length)));
        try {
            if (fsId) {
                collectionForm.setFsId(Base64Coder.decodeString(new String(ch, start, length)));
                fsId = false;
            } else if (fsPin) {
                collectionForm.setFsPin(Base64Coder.decodeString(new String(ch, start, length)));
                fsPin = false;
            }else if (bcoid) {
                collectionForm.setBcoId(Integer.valueOf(Base64Coder.decodeString(new String(ch, start, length))));
                fsPin = false;
            } else if (categoryId) {
                collectionForm.setCategoryId(Integer.valueOf(Base64Coder.decodeString(new String(ch, start, length))));
                categoryId = false;
            } else if (fieldId) {
                dataField.setFieldId(Integer.valueOf(Base64Coder.decodeString(new String(ch, start, length))));
                fieldId = false;
            } else if (fieldValue) {
                dataField.setFieldValue(Base64Coder.decodeString(new String(ch, start, length)));
                fieldValue = false;
            }else if (latidue) {
                collectionForm.setLatitude(Base64Coder.decodeString(new String(ch, start, length)));
                latidue = false;
            }else if (longitude) {
                collectionForm.setLongitude(Base64Coder.decodeString(new String(ch, start, length)));
                longitude = false;
            }else if (battery) {
                collectionForm.setBattery(Base64Coder.decodeString(new String(ch, start, length)));
                battery = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static FiDaCollectionForm readInput(InputStream inputStream) throws Exception {
        SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
        SAXParser saxParser = saxParserFactory.newSAXParser();
        FiDaCollectionReader handler = new FiDaCollectionReader();
        saxParser.parse(inputStream, handler);
        FiDaCollectionForm jlgGroupDetails = handler.getCollectionsData();
        return jlgGroupDetails;
    }
}
