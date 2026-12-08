/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.CustomerBasicProfileForm;
import java.sql.ResultSet;

/**
 *
 * @author Ramakrishna
 */
public class CusProfileResultsetMapper {

    public boolean mapResultset(CustomerBasicProfileForm form, ResultSet rs) throws Exception {





        form.setCustomer_ID(rs.getString("Customer_ID"));
        form.setCus_Name(rs.getString("Cus_Name"));
        form.setCus_Address(rs.getString("Cus_Address"));
        form.setSubkId(rs.getString("Cus_MobileNo"));
        form.setCustomer_Occupation(rs.getString("Cus_PrimOccup"));
//        form.setNREGS_Reg(rs.getString("NREGS_Reg"));
//        form.setTrans_Password(rs.getString("Trans_Password"));
        form.setAuth_PIN(rs.getString("Auth_PIN"));
//        form.setNUID(rs.getString("NUID"));
        form.setBank_Associated(rs.getString("Bank_Associated"));
        form.setCreated_DateTime(rs.getString("Created_DateTime"));
        form.setUpdated_DateTime(rs.getString("Updated_DateTime"));
//        form.setDummy_mobile(rs.getString("Dummy_mobile"));
//        form.setBalance(rs.getString("Balance"));
        form.setBcoID(Integer.valueOf(rs.getString("BCO_ID")));
        form.setStatus(rs.getString("Status"));
//        form.setStaff(rs.getString("Staff"));
        form.setState(rs.getString("State"));
        form.setDistrict(rs.getString("District"));
        form.setMandal(rs.getString("Mandal"));
        form.setVillage(rs.getString("Village"));
        form.setCity(rs.getString("City"));
        form.setPincode(rs.getString("Pincode"));
        form.setGender(rs.getString("Gender"));
        form.setdOB(rs.getString("Date_Of_Birth"));
        form.setMarital_Status(rs.getString("Marital_Status"));
        form.setEducation(rs.getString("Education"));
//        form.setBatch_Number(rs.getString("Batch_Number"));
//        form.setOperator(rs.getString("Operator"));
        form.setCustomer_Occupation(rs.getString("Customer_Occupation"));
//        form.setBusiness_Category(rs.getString("Business_Category"));
//        form.setAnnual_Income(rs.getString("Annual_Income"));
        form.setSource_Of_Funds(rs.getString("Source_Of_Funds"));
        form.setCustomer_Category(rs.getString("Customer_Category"));
//        form.setAnnual_Income(rs.getString("Expected_Annual_Income"));
//        form.setSocial_Community(rs.getString("Social_Community"));
//        form.setEthnic_Community(rs.getString("Ethnic_Community"));
        form.setResidential_Status(rs.getString("Residential_Status"));
//        form.setSignature_Type(rs.getString("Signature_Type"));
//        form.setPotential_Activity(rs.getString("Potential_Activity"));
        form.setRisk_Category(rs.getString("Risk_Category"));
        form.setAccount_No(rs.getString("Account_No"));
        form.setPurpose_Of_Opening_Account(rs.getString("Purpose_Of_Opening_Account"));
//        form.setAccountInstruction(rs.getString("AccountInstruction"));
        form.setAccountOperationType(rs.getString("AccountOperationType"));
        form.setSubk_status(rs.getString("Subk_status"));
        form.setAuth_Type(rs.getString("Auth_Type"));
        form.setIs_FP_Captured(rs.getString("Is_FP_Captured"));
        form.setCus_MobileNo(rs.getString("Contact_NO"));
//        form.setNational_ID(rs.getString("National_ID"));
//        form.setFlagCust_Type(rs.getString("FlagCust_Type"));
//        form.setTextCust_Prefix(rs.getString("TextCust_Prefix"));
        form.setCustcountry(rs.getString("Custcountry"));
        form.setCustomer_Community(rs.getString("Customer_Community"));
//        form.setCodProff_Category(rs.getString("CodProff_Category"));
        form.setAge(rs.getString("Age"));
//        form.setHUB_ID(rs.getString("HUB_ID"));
//        form.setEnabled_Products(rs.getString("Enabled_Products"));
//        form.setIs_EBTEnabled(rs.getString("Is_EBTEnabled"));
        form.setBankCustomerId(rs.getString("BankCustomerId"));
        form.setAccountOpenDate(rs.getString("AccountOpenDate"));







        return true;
    }
}
