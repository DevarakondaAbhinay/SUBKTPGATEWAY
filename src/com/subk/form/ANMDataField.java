/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author suresh
 */
@XmlRootElement(name="DATAFIELD")
public class ANMDataField {
    private String fieldId;
    private String fieldValue;
    private String fieldPopUpType;
    private String fieldPopUpValue;

    @XmlElement(name="FIELDID")
    public String getFieldId() {
        return fieldId;
    }

    public void setFieldId(String fieldId) {
        this.fieldId = fieldId;
    }

    @XmlElement(name="FIELDVALUE")
    public String getFieldValue() {
        return fieldValue;
    }

    public void setFieldValue(String fieldValue) {
        this.fieldValue = fieldValue;
    }

    @XmlElement(name="FIELDPOPUPTYPE")
    public String getFieldPopUpType() {
        return fieldPopUpType;
    }

    public void setFieldPopUpType(String fieldPopUpType) {
        this.fieldPopUpType = fieldPopUpType;
    }

    @XmlElement(name="FIELDPOPUPVALUE")
    public String getFieldPopUpValue() {
        return fieldPopUpValue;
    }

    public void setFieldPopUpValue(String fieldPopUpValue) {
        this.fieldPopUpValue = fieldPopUpValue;
    }
}
