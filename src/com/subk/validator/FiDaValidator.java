/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.FiDaMappedFields;

/**
 *
 * @author Ramakrishna
 */
public class FiDaValidator {

    public boolean isValidDataField(int fieldId, FiDaMappedFields fields[]) {

        boolean searchFlag = false;
        if (fields == null) {
            return false;
        }
        for (int i = 0; i < fields.length; i++) {
            FiDaMappedFields flds = fields[i];
            if (fieldId == Integer.valueOf(flds.getFieldId())) {
                searchFlag = true;
                break;
            }
        }
        return searchFlag;
    }
}
