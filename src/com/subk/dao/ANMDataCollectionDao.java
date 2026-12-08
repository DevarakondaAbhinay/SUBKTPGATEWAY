/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.ANMCollectionForm;
import com.subk.form.ANMDataField;
import com.subk.form.ANMDistricts;
import com.subk.form.ANMMappedFields;
import com.subk.form.ANMStates;
import com.subk.form.ANMFetchAgentData;
import com.subk.util.DateTimeUtil;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author suresh
 */
public class ANMDataCollectionDao extends TransactionDao {

    public ANMMappedFields[] getMappedDataFields(String fsId) {
        ANMMappedFields fields[] = null;
        try {

            String date = DateTimeUtil.getDateTime().substring(0, 8);
            String query = "select sm.FsId FsId,sm.CategoryId CategoryId,df.FieldId FieldId,FieldName,FieldType,DefaultValue,DefaultValuePopup,DefaultValuePopupType,FieldDependency,InputType,IsMandatory,MaxLength from ANM_Staff_Category_Mapping sm join  ANM_Category_DataField_Mapping cm on sm.CategoryId=cm.CategoryId join ANM_DataFields df on cm.FieldId=df.FieldId where sm.FsId=" + fsId + " and StartDate<='" + date + "' and EndDate>='" + date + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            fields = new ANMMappedFields[list.size()];
            ANMMappedFields dField = null;
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                dField = new ANMMappedFields();
                dField.setFsId(fsId);

                dField.setCategoryId(new BigDecimal((Integer) map.get("CategoryId")).toString());

                dField.setFieldId(new BigDecimal((Integer) map.get("FieldId")).toString());

                dField.setFieldName((String) map.get("FieldName"));
                dField.setFieldType((String) map.get("FieldType"));
                dField.setDefaultValue((String) map.get("DefaultValue"));
                dField.setDefaultValuePopup((String) map.get("DefaultValuePopup"));
                dField.setDefaultValuePopupType((String) map.get("DefaultValuePopupType"));
                dField.setFieldDependency((String) map.get("FieldDependency"));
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

    public boolean saveDataCollections(ANMCollectionForm anmCollection) {
        Connection con = null;
        PreparedStatement pstmt = null;
        long bcId = 0l;
        try {
            String query = "Insert into ANM_DataCollection(FsId,CategoryId,DateTime,DataFieldId,DataFieldValue,BcoId,DataFieldPopUpType,DataFieldPopUpValue) values (?,?,?,?,?,?,?,?)";

            con = getConnection1();

            String dateTime = DateTimeUtil.getDateTime();
            String fsId = anmCollection.getFsId();
            Integer categoryId = Integer.parseInt(anmCollection.getCategoryId());
            if (anmCollection.getBcoId() != null) {
                bcId = Integer.parseInt(anmCollection.getBcoId());
            }

            ArrayList<ANMDataField> dataFields = anmCollection.getDataFields();
            if (dataFields.isEmpty()) {
                reason = "No dada found";
                return false;
            }

            for (int i = 0; i < dataFields.size(); i++) {
                ANMDataField field = dataFields.get(i);

                Integer fieldId = Integer.parseInt(field.getFieldId());
                String fieldData = field.getFieldValue();
                String fieldDataPopUpType = field.getFieldPopUpType();
                String fieldDataPopUpValue = field.getFieldPopUpValue();
                logger.info("fieldDataPopUpValue=" + fieldDataPopUpValue);
                pstmt = con.prepareStatement(query);
                System.out.println("fsId=" + Integer.parseInt(fsId));
                pstmt.setInt(1, Integer.parseInt(fsId));
                pstmt.setString(2, String.valueOf(categoryId));
                pstmt.setString(3, dateTime);
                pstmt.setString(4, String.valueOf(fieldId));
                pstmt.setString(5, fieldData);
                pstmt.setString(6, String.valueOf(bcId));
                pstmt.setString(7, fieldDataPopUpType);
                pstmt.setString(8, fieldDataPopUpValue);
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

    public ANMStates[] getANMStates() {
        ANMStates states[] = null;
        try {

            String query = "select * from ANM_States";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            states = new ANMStates[list.size()];
            ANMStates state = null;
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                state = new ANMStates();

                state.setId((Integer) map.get("ID"));
                state.setName((String) map.get("NAME"));

                states[i] = state;
            }
            return states;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ANMDistricts[] getANMDistricts() {
        ANMDistricts districts[] = null;
        try {

            String query = "select * from ANM_Districts";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            districts = new ANMDistricts[list.size()];
            ANMDistricts district = null;
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                district = new ANMDistricts();

                district.setStateId((Integer) map.get("State_id"));
                district.setName((String) map.get("NAME"));

                districts[i] = district;
            }
            return districts;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean saveANMCustomerFeedBack(Long bcoId, int staffId, String name, String location, Long phoneNumber, String whatsAppAvailable, Long whatsAppNumber, String dateTime, String Q1, String Q2, String Q3, String Q4, String Q5, String Q6, String Q7, String Q8) {
        logger.info("********" + bcoId + "','" + staffId + "','" + name + "','" + location + "','" + phoneNumber
                + "','" + whatsAppAvailable + "','" + whatsAppNumber + "','" + Q1 + "','" + Q2 + "','" + Q3
                + "','" + Q4 + "','" + Q5 + "','" + Q6 + "','" + Q7 + "','" + Q8 + "','" + dateTime);
        Connection con = null;
        PreparedStatement pstmt = null;
        long bcId = 0l;

        try {
            String query = "Insert into Customer_Questionaire_DataCollection(Staff_ID,BCO_ID,Cust_name,Location,Phone_number,Whatsapp_Available,Whatsapp_number,Created_datetime,Q1,Q2,Q3,Q4,Q5,Q6,Q7,Q8) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            con = getConnection1();

            pstmt = con.prepareStatement(query);
            pstmt.setInt(1, staffId);
            pstmt.setLong(2, bcoId);
            pstmt.setString(3, String.valueOf(name));
            pstmt.setString(4, location);
            pstmt.setLong(5, phoneNumber);
            pstmt.setString(6, whatsAppAvailable);
            pstmt.setLong(7, whatsAppNumber);
            pstmt.setString(8, dateTime);
            pstmt.setString(9, Q1);
            pstmt.setString(10, Q2);
            pstmt.setString(11, Q3);
            pstmt.setString(12, Q4);
            pstmt.setString(13, Q5);
            pstmt.setString(14, Q6);
            pstmt.setString(15, Q7);
            pstmt.setString(16, Q8);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            reason = "Unable to insert data";
            return false;
        }
    }

    //fetch agent details
    public ANMFetchAgentData fetchAgentDetails(Long agentId1) {
        ANMFetchAgentData aNMFetchAgentData = new ANMFetchAgentData();
        try {

            String query = "SELECT BCO_Name,BCO_MobileNo,Pincode,BCO_ID  FROM BCO_Profile WHERE BCO_ID=" + agentId1;
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            aNMFetchAgentData.setAgentName((String) map.get("BCO_Name"));
            aNMFetchAgentData.setPhoneNumber((String) map.get("BCO_MobileNo"));
            aNMFetchAgentData.setPincode((String) map.get("Pincode"));
            aNMFetchAgentData.setAgentId((Long) map.get("BCO_ID"));
            return aNMFetchAgentData;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean saveANMQuestionsCustomerFeedBack(String staffId,String Q1, String Q2, String Q3, String Q4, String Q5, String Q6, String Q7, String Q8, String Q9, String Q10, String Q11, String Q12, String Q13, String Q14, String Q15, String createdDateTime) {
        Connection con = null;
        PreparedStatement pstmt = null;
        try {
            java.util.Date utilDate = new java.util.Date();

            java.sql.Timestamp sqlTS = new java.sql.Timestamp(utilDate.getTime());
            String query = "Insert into Customer_Questionaire_DataCollection_New(Staff_ID,Q1,Q2,Q3,Q4,Q5,Q6,Q7,Q8,Q9,Q10,Q11,Q12,Q13,Q14,Q15,Created_datetime) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            con = getConnection1();

            pstmt = con.prepareStatement(query);
            pstmt.setString(1, staffId);
            pstmt.setString(2, Q1);
            pstmt.setString(3, Q2);
            pstmt.setString(4, Q3);
            pstmt.setString(5, Q4);
            pstmt.setString(6, Q5);
            pstmt.setString(7, Q6);
            pstmt.setString(8, Q7);
            pstmt.setString(9, Q8);
            pstmt.setString(10, Q9);
            pstmt.setString(11, Q10);
            pstmt.setString(12, Q11);
            pstmt.setString(13, Q12);
            pstmt.setString(14, Q13);
            pstmt.setString(15, Q14);
            pstmt.setString(16, Q15);
           pstmt.setTimestamp(17, sqlTS);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            reason = "Unable to insert data";
            return false;
        }
    }

}
