/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.ArrayList;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="TP_GATEWAY")
public class ANMCollectionForm {
    
    private String categoryId;
    private String fsId;
    private String fsPin;
    private ArrayList<ANMDataField> dataFields;
    private String bcoId;
    private String latitude;
    private String longitude;
    private String battery;

    @XmlElement(name="LATITUDE")
    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    @XmlElement(name="LONGITUDE")
    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    @XmlElement(name="BATTERY")
    public String getBattery() {
        return battery;
    }

    public void setBattery(String battery) {
        this.battery = battery;
    }
    
    @XmlElement(name="BCO_ID")
    public String getBcoId() {
        return bcoId;
    }

    public void setBcoId(String bcoId) {
        this.bcoId = bcoId;
    }

    @XmlElement(name="CATEGORYID")
    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    @XmlElement(name="FS_ID")
    public String getFsId() {
        return fsId;
    }

    public void setFsId(String fsId) {
        this.fsId = fsId;
    }

    @XmlElement(name="FS_PIN")
    public String getFsPin() {
        return fsPin;
    }

    public void setFsPin(String fsPin) {
        this.fsPin = fsPin;
    }

    @XmlElement(name="DATAFIELD")
    public ArrayList<ANMDataField> getDataFields() {
        return dataFields;
    }

    public void setDataFields(ArrayList<ANMDataField> dataFields) {
        this.dataFields = dataFields;
    }
    
    public ANMCollectionForm decodeModel(){
        ANMCollectionForm collectionForm=new ANMCollectionForm();
        
        collectionForm.setCategoryId(Base64Coder.decodeString(this.categoryId));
        collectionForm.setFsId(Base64Coder.decodeString(this.fsId));
        collectionForm.setFsPin(Base64Coder.decodeString(this.fsPin));
        
        ArrayList<ANMDataField> dataFields=new ArrayList<ANMDataField>();
        for(ANMDataField dataField:this.dataFields){
            ANMDataField dataField1=new ANMDataField();
            
            dataField1.setFieldId(Base64Coder.decodeString(dataField.getFieldId()));
            if(!dataField.getFieldValue().trim().equalsIgnoreCase("")){
                String[] fieldValueArr=dataField.getFieldValue().split("\\|");
                if(fieldValueArr.length>1)
                    dataField1.setFieldValue(Base64Coder.decodeString(fieldValueArr[0])+"|"+Base64Coder.decodeString(fieldValueArr[1]));
                else
                    dataField1.setFieldValue(Base64Coder.decodeString(dataField.getFieldValue()));
            }
            if(dataField.getFieldPopUpType()!=null)
            dataField1.setFieldPopUpType(Base64Coder.decodeString(dataField.getFieldPopUpType()));
            if(dataField.getFieldPopUpValue()!=null){
                if("IMAGETEXT".equalsIgnoreCase(dataField1.getFieldPopUpType())){
                    String[] popUpValueArr=dataField.getFieldPopUpValue().split("\\|");
                    dataField1.setFieldPopUpValue(Base64Coder.decodeString(popUpValueArr[0])+"|"+Base64Coder.decodeString(popUpValueArr[1]));
                }
                else
                    dataField1.setFieldPopUpValue(Base64Coder.decodeString(dataField.getFieldPopUpValue()));
            }
            
            
            dataFields.add(dataField1);
        }

        collectionForm.setDataFields(dataFields);
        collectionForm.setBcoId(Base64Coder.decodeString(this.bcoId));
        collectionForm.setLatitude(Base64Coder.decodeString(this.latitude));
        collectionForm.setLongitude(Base64Coder.decodeString(this.longitude));
        collectionForm.setBattery(Base64Coder.decodeString(this.battery));
        
        return collectionForm;
    }
}
