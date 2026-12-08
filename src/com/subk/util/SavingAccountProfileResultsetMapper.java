/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.SavingACProfileForm;
import java.sql.ResultSet;

/**
 *
 * @author Ramakrishna
 */
public class SavingAccountProfileResultsetMapper {

    public boolean mapResultset(SavingACProfileForm form, ResultSet rs) throws Exception {
        try{
        form.setSubkId(rs.getString("SubKId"));
        form.setCust_Title_CODE(rs.getString("Cust_Title_CODE"));
        form.setCust_Type_CODE(rs.getString("Cust_Type_CODE"));
        form.setFatherHusbandGuardianName(rs.getString("FatherHusbandGuardianName"));
        form.setRelationType(rs.getString("RelationType"));
        form.setOccupation_CODE(rs.getString("Occupation_CODE"));
        form.setCommunity_CODE(rs.getString("Community_CODE"));
        form.setConstitution_CODE(rs.getString("Constitution_CODE"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 1="+e);
        }
        try{
        form.setCust_Status_CODE(rs.getString("Cust_Status_CODE"));
        form.setMarital_Status_CODE(rs.getString("Marital_Status_CODE"));
        form.setAddressType(rs.getString("AddressType"));
        form.setSolID_CODE(rs.getString("SolID_CODE"));
        form.setComm_City_CODE(rs.getString("Comm_City_CODE"));
        form.setComm_State_CODE(rs.getString("Comm_State_CODE"));
        form.setComm_Pincode(rs.getString("Comm_Pincode"));
        form.setPermanent_City_CODE(rs.getString("Permanent_City_CODE"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 2="+e);
        }
        try{
        form.setPermanent_State_CODE(rs.getString("Permanent_State_CODE"));
        form.setPermanent_Pincode(rs.getString("Permanent_Pincode"));
        form.setVillageCode(rs.getString("Village_CODE"));
        form.setAreaVillageCode(rs.getString("Area_Village_CODE"));
        form.setAreaBlockCode(rs.getString("Area_Block_CODE"));
        form.setAreaDistrictCode(rs.getString("Area_Dist_CODE"));
        form.setAreaStateCode(rs.getString("Area_State_CODE"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 3="+e);
        }
//form.setArea_Code(rs.getString("Area_Code"));
        try{
        form.setCaste_CODE(rs.getString("Caste_CODE"));
        form.setTelephoneNo(rs.getString("TelephoneNo"));
        form.setiDProof_CODE(rs.getString("IDProof_CODE"));
        form.setiDProofValue(rs.getString("IDProofValue"));
//form.setiDProofImage(rs.getString("IDProofImage"));
        form.setAddProof_CODE(rs.getString("AddProof_CODE"));
        form.setAddressProofValue(rs.getString("AddressProofValue"));
//form.setAddressProofImage(rs.getString("AddressProofImage"));
        form.setAnnualIncome_CODE(rs.getString("AnnualIncome_CODE"));
        form.setsRCofIncome_CODE(rs.getString("SRCofIncome_CODE"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 4="+e);
        }
    //    form.setNetworth_CODE(rs.getString("Networth_CODE")); //commented by Suresh
    //    form.setAnnualTurnover_CODE(rs.getString("AnnualTurnover_CODE")); //commented by Suresh
        try{
        form.setOperation_CODE(rs.getString("Operation_CODE"));
        form.setScheme_CODE(rs.getString("Scheme_CODE"));
        form.setgI_Subhead_CODE(rs.getString("GI_Subhead_CODE"));
        form.setIntroducer_Title_CODE(rs.getString("Introducer_Title_CODE"));
        form.setIntroducerName(rs.getString("IntroducerName"));
        form.setIntroducerCustomerId(rs.getString("IntroducerCustomerId"));
        form.setIntroducerAcNo(rs.getString("IntroducerAcNo"));
        form.setIntroducer_Status_CODE(rs.getString("Introducer_Status_CODE"));
        form.setIntroducerKnownYear(rs.getString("IntroducerKnownYear"));
        form.setNomineeName(rs.getString("NomineeName"));
        form.setNominee_FatherHusbandName(rs.getString("Nominee_FatherHusbandName"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 5="+e);
        }
//        form.setNominee_Relation_Type(rs.getString("Nominee_Relation_Type"));
        try{
        form.setNominee_Relation_CODE(rs.getString("Nominee_Relation_CODE"));
        form.setNominee_City_CODE(rs.getString("Nominee_City_CODE"));
        form.setNomineeDOB(rs.getString("NomineeDOB"));
        form.setNomineeAddress(rs.getString("NomineeAddress"));
        form.setNomineeAcType(rs.getString("NomineeAcType"));
        form.setNomineeAcNo(rs.getString("NomineeAcNo"));
        form.setNomineeAdditionalDetails(rs.getString("NomineeAdditionalDetails"));
        form.setNomineeAge(rs.getString("NomineeAge"));
        form.setNomineeNomineeName(rs.getString("NomineeNomineeName"));
        form.setNomineeNomineeAge(rs.getString("NomineeNomineeAge"));
        form.setNomineeNomineeAddress(rs.getString("NomineeNomineeAddress"));
        form.setpANGIRNo(rs.getString("PANGIRNo"));
        form.setEmailId(rs.getString("EmailId"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 6="+e);
        }
        try{
        form.setRequestforATM(rs.getString("RequestforATM"));
        form.setRequestforSMSAlert(rs.getString("RequestforSMSAlert"));
        form.setRequestforStatement(rs.getString("RequestforStatement"));
        form.setRequestforChequeBook(rs.getString("RequestforChequeBook"));
        form.setRequestforMobileBanking(rs.getString("RequestforMobileBanking"));
        form.setRequestforInternetBanking(rs.getString("RequestforInternetBanking"));
        form.setRequestforCreditCard(rs.getString("RequestforCreditCard"));
        form.setRequestforOtherAddon(rs.getString("RequestforOtherAddon"));
        form.setRequestedOtherAddonDetails(rs.getString("RequestedOtherAddonDetails"));
        form.setRequestforHousingLoan(rs.getString("RequestforHousingLoan"));
        form.setRequestforVehicleLoan(rs.getString("RequestforVehicleLoan"));
        form.setRequestforMutualFund(rs.getString("RequestforMutualFund"));
        form.setRequestforInsurance(rs.getString("RequestforInsurance"));
        form.setRequestforPension(rs.getString("RequestforPension"));
        form.setRequestforOtherproduct(rs.getString("RequestforOtherproduct"));
        form.setRequestedOtherProductDetails(rs.getString("RequestedOtherProductDetails"));
        form.setWitness1Name(rs.getString("Witness1Name"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 7="+e);
        }
        try{
        form.setWitness1Address(rs.getString("Witness1Address"));
        form.setWitness1Place(rs.getString("Witness1Place"));
        form.setWitness1TelNo(rs.getString("Witness1TelNo"));
        form.setWitness2Name(rs.getString("Witness2Name"));
        form.setWitness2Address(rs.getString("Witness2Address"));
        form.setWitness2Place(rs.getString("Witness2Place"));
        form.setWitness2TelNo(rs.getString("Witness2TelNo"));
        form.setApplicantName2(rs.getString("ApplicantName2"));
        form.setFatherHusbandGuardianName2(rs.getString("FatherHusbandGuardianName2"));
        form.setRelationType2(rs.getString("RelationType2"));
        form.setOccupation_CODE2(rs.getString("Occupation_CODE2"));
        form.setCommunity_CODE2(rs.getString("Community_CODE2"));
        form.setConstitution_CODE2(rs.getString("Constitution_CODE2"));
        form.setCust_Status_CODE2(rs.getString("Cust_Status_CODE2"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 8="+e);
        }
        try{
        form.setCo2(rs.getString("Co2"));
        form.sethNoName2(rs.getString("HNoName2"));
        form.setStreetNoName2(rs.getString("StreetNoName2"));
        form.setVillageCity2(rs.getString("VillageCity2"));
        form.setDistrict2(rs.getString("District2"));
        form.setState2(rs.getString("State2"));
        form.setPincode2(rs.getString("Pincode2"));
        form.setTelephoneNo2(rs.getString("TelephoneNo2"));
        form.setMobileNo2(rs.getString("MobileNo2"));
        form.setSex2(rs.getString("Sex2"));
        form.setdOB2(rs.getString("DOB2"));
//form.setIDProofType2(rs.getString("IDProofType2"));
//form.setIDProofImage2(rs.getString("IDProofImage2"));
        form.setAddressProofCode2(rs.getString("AddressProofType2"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 9="+e);
        }
//form.setAddressProofImage2(rs.getString("AddressProofImage2"));
        try{
        form.setPerm_HusbandFatherName(rs.getString("Permanent_HusbandFatherName"));
        form.setPerm_HusbandFatherRelationType(rs.getString("Permanent_HusbandFatherRelationType"));
        form.setPerm_HouseNoName(rs.getString("Permanent_HouseNoName"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 10="+e);
        }
        try{
        form.setPerm_StreetNoName(rs.getString("Permanent_StreetNoName"));
        form.setPerm_LandMark(rs.getString("Permanent_LandMark"));
        form.setPerm_District(rs.getString("Permanent_District"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 11="+e);
        }
        try{
        form.setPermTelephone(rs.getString("Permanent_Telephone"));
        form.setComm_HusbandFatherName(rs.getString("Comm_HusbandFatherName"));
        form.setComm_HusbandFatherRelationType(rs.getString("Comm_HusbandFatherRelationType"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 12="+e);
        }
        try{
        form.setComm_HouseNoName(rs.getString("Comm_HouseNoName"));
        form.setComm_StreetNoName(rs.getString("Comm_StreetNoName"));
        form.setComm_LandMark(rs.getString("Comm_LandMark"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 13="+e);
        }
        try{
        form.setComm_District(rs.getString("Comm_District"));
        form.setComm_Telephone(rs.getString("Comm_Telephone"));
        form.setPermSubDistrict(rs.getString("PermSubDistrict"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 14="+e);
        }
        try{
        form.setCommSubDistrict(rs.getString("CommSubDistrict"));
        form.setPermVillage(rs.getString("PermVillage"));
        form.setCommvillage(rs.getString("CommVillage"));
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("catch 15="+e);
        }
        System.out.println("SavingACProfileForm"+form);
        return true;
    }
}
