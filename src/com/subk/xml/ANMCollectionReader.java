/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.ANMCollectionForm;
import com.subk.form.ANMDataField;
import com.subk.util.ANMConstants;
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
 * @author suresh
 */
public class ANMCollectionReader extends DefaultHandler{
    private ArrayList<ANMDataField> dataFields;
    private ANMCollectionForm collectionForm;
    private ANMDataField dataField;

    private ANMCollectionForm getCollectionsData() {

        return collectionForm;
    }
    boolean fsId = false;
    boolean fsPin = false;
    boolean categoryId = false;
    boolean fieldId = false;
    boolean fieldValue = false;
    boolean fieldPopUpType = false;
    boolean fieldPopUpValue = false;
    boolean bcoid=false;
    boolean Status = false;
    boolean Reason = false;
    boolean latidue=false;
    boolean longitude=false;
    boolean battery=false;
   

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        System.out.print("<"+qName+">");
        if (qName.equalsIgnoreCase(ANMConstants.TROOT)) {
            collectionForm = new ANMCollectionForm();
        } else if (qName.equalsIgnoreCase(ANMConstants.TFSID)) {
            fsId = true;
        } else if (qName.equalsIgnoreCase(ANMConstants.TFSPIN)) {
            fsPin = true;
        }else if (qName.equalsIgnoreCase(ANMConstants.TBCOID)) {
            bcoid = true;
        }  else if (qName.equalsIgnoreCase(ANMConstants.TFIELDID)) {
            fieldId = true;
        }else if (qName.equalsIgnoreCase(ANMConstants.TCATEGORYID)) {
            categoryId = true;
        } else if (qName.equalsIgnoreCase(ANMConstants.TFIELDVALUE)) {
            fieldValue = true;
        }else if (qName.equalsIgnoreCase(ANMConstants.TFIELDPOPUPTYPE)) {
            fieldPopUpType = true;
        }else if (qName.equalsIgnoreCase(ANMConstants.TFIELDPOPUPVALUE)) {
            fieldPopUpValue = true;
        }  else if (qName.equalsIgnoreCase(ANMConstants.LATITUDE)) {
            latidue = true;
        } else if (qName.equalsIgnoreCase(ANMConstants.LONGITUDE)) {
            longitude = true;
        }else if (qName.equalsIgnoreCase(ANMConstants.BATTERY)) {
            battery = true;
        } else if (qName.equalsIgnoreCase(ANMConstants.TDATAFIELD)) {

            dataField = new ANMDataField();

            if (dataFields == null) {
                dataFields = new ArrayList<ANMDataField>();
            }

        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
       System.out.println("</"+qName+">");
        if (qName.equalsIgnoreCase(ANMConstants.TROOT)) {
            collectionForm.setDataFields(dataFields);
        } else if (qName.equalsIgnoreCase(ANMConstants.TDATAFIELD)) {
            //add Customer object to list
            dataFields.add(dataField);
        } else if (qName.equalsIgnoreCase(ANMConstants.TFSID)) {
            fsId = false;
        } else if (qName.equalsIgnoreCase(ANMConstants.TFSPIN)) {
            fsPin = false;
        }else if (qName.equalsIgnoreCase(ANMConstants.TBCOID)) {
            bcoid = false;
        }  else if (qName.equalsIgnoreCase(ANMConstants.TCATEGORYID)) {
            categoryId = false;
        } else if (qName.equalsIgnoreCase(ANMConstants.TFIELDID)) {
            fieldId = false;
        } else if (qName.equalsIgnoreCase(ANMConstants.TFIELDVALUE)) {
            fieldValue = false;
        }else if (qName.equalsIgnoreCase(ANMConstants.TFIELDPOPUPTYPE)) {
            fieldPopUpType = false;
        }else if (qName.equalsIgnoreCase(ANMConstants.TFIELDPOPUPVALUE)) {
            fieldPopUpValue = false;
        }else if (qName.equalsIgnoreCase(ANMConstants.LATITUDE)) {
            latidue = false;
        }else if (qName.equalsIgnoreCase(ANMConstants.LONGITUDE)) {
            longitude = false;
        }else if (qName.equalsIgnoreCase(ANMConstants.BATTERY)) {
            battery = false;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        System.out.print(new String(ch, start, length));
     //   System.out.print(Base64Coder.decodeString(new String(ch, start, length)));
        try {
            if (fsId) {
                collectionForm.setFsId(Base64Coder.decodeString(new String(ch, start, length)));
                fsId = false;
            } else if (fsPin) {
                collectionForm.setFsPin(Base64Coder.decodeString(new String(ch, start, length)));
                fsPin = false;
            }else if (bcoid) {
                collectionForm.setBcoId(Base64Coder.decodeString(new String(ch, start, length)));
                fsPin = false;
            } else if (categoryId) {
                collectionForm.setCategoryId(Base64Coder.decodeString(new String(ch, start, length)));
                categoryId = false;
            } else if (fieldId) {
                dataField.setFieldId(Base64Coder.decodeString(new String(ch, start, length)));
                fieldId = false;
            } else if (fieldValue) {
                dataField.setFieldValue(Base64Coder.decodeString(new String(ch, start, length)));
                fieldValue = false;
            }else if (fieldPopUpType) {
                dataField.setFieldPopUpType(Base64Coder.decodeString(new String(ch, start, length)));
                fieldPopUpType = false;
            }else if (fieldPopUpValue) {
//                dataField.setFieldPopUpValue(Base64Coder.decodeString(new String(ch, start, length)));
                dataField.setFieldPopUpValue(new String(ch, start, length));
                System.out.print("dataField.getFieldPopUpValue()="+dataField.getFieldPopUpValue());
                fieldPopUpValue = false;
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

    public static ANMCollectionForm readInput(InputStream inputStream) throws Exception {
        SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
        SAXParser saxParser = saxParserFactory.newSAXParser();
        ANMCollectionReader handler = new ANMCollectionReader();
        saxParser.parse(inputStream, handler);
        ANMCollectionForm jlgGroupDetails = handler.getCollectionsData();
        return jlgGroupDetails;
    }
}
