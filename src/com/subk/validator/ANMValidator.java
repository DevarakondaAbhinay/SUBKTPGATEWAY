/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.ANMMappedFields;

/**
 *
 * @author suresh
 */
public class ANMValidator {
    public boolean isValidDataField(int fieldId, ANMMappedFields fields[]) {

        boolean searchFlag = false;
        if (fields == null) {
            return false;
        }
        for (int i = 0; i < fields.length; i++) {
            ANMMappedFields flds = fields[i];
            if (fieldId == Integer.valueOf(flds.getFieldId())) {
                searchFlag = true;
                break;
            }
        }
        return searchFlag;
    }
}
