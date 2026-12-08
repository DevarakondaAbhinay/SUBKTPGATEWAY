/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.FiDaCollectionForm;
import com.subk.form.FiDaDataField;
import com.subk.form.FiDaMappedFields;
import com.subk.util.DateTimeUtil;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class FieldDataCollectionDao extends TransactionDao {

    public FiDaMappedFields[] getMappedDataFields(String fsId) {
        FiDaMappedFields fields[] = null;
        try {
            
            String date=DateTimeUtil.getDateTime().substring(0,8);
            String query = "select sm.FsId FsId,sm.CategoryId CategoryId,df.FieldId FieldId,FieldName,FieldType,DefaultValue,InputType,IsMandatory,MaxLength from FiDa_Staff_Category_Mapping sm join  FiDa_Category_DataField_Mapping cm on sm.CategoryId=cm.CategoryId join FiDa_DataFields df on cm.FieldId=df.FieldId where sm.FsId="+fsId+" and StartDate<='"+date+"' and EndDate>='"+date+"'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            fields = new FiDaMappedFields[list.size()];
            FiDaMappedFields dField = null;
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                dField = new FiDaMappedFields();
                dField.setFsId(fsId);
               
                  dField.setCategoryId(new BigDecimal((Integer)map.get("CategoryId")).toString());
                  
                dField.setFieldId(new BigDecimal((Integer)map.get("FieldId")).toString());
                
                dField.setFieldName((String) map.get("FieldName"));
                dField.setFieldType((String) map.get("FieldType"));
                dField.setDefaultValue((String) map.get("DefaultValue"));
                dField.setInputType((String) map.get("InputType"));
                dField.setIsMandatory((String) map.get("IsMandatory"));
                dField.setMaxLength((String) map.get("MaxLength"));
                
                
                fields[i] = dField;
            }
            return fields;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean saveDataCollections(FiDaCollectionForm fiDaCollection) {
        Connection con = null;
        PreparedStatement pstmt = null;
        int bcId = 0;
        try {
            String query = "Insert into FiDa_Collection(FsId,CategoryId,DateTime,DataFieldId,DataFieldValue,BcoId) values (?,?,?,?,?,?)";

            con = getConnection1();

            String dateTime = DateTimeUtil.getDateTime();
            String fsId = fiDaCollection.getFsId();
            Integer categoryId = fiDaCollection.getCategoryId();
            if (fiDaCollection.getBcoId() != null) {
                bcId = fiDaCollection.getBcoId();
            }

            ArrayList<FiDaDataField> dataFields = fiDaCollection.getDataFields();
            if (dataFields.isEmpty()) {
                reason = "No dada found";
                return false;
            }

            for (int i = 0; i < dataFields.size(); i++) {
                FiDaDataField field = dataFields.get(i);

                Integer fieldId = field.getFieldId();
                String fieldData = field.getFieldValue();

                pstmt = con.prepareStatement(query);
                pstmt.setString(1, fsId);
                pstmt.setInt(2, categoryId);
                pstmt.setString(3, dateTime);
                pstmt.setInt(4, fieldId);
                pstmt.setString(5, fieldData);
                pstmt.setInt(6, bcId);
                int reslt = pstmt.executeUpdate();
                logger.info(reslt);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            reason = "Unable to insert data";
            return false;
        }
    }
}
