/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.subk.util.UBILoanOriginationConstants;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna
 */
public class SavingACProfileForm extends CustomerBasicProfileForm {

    private String cust_Title_CODE;
    private String cusTitleCodeDesc;
    private String cust_Type_CODE;
    private String custTypeCodeDesc;
    private String fatherHusbandGuardianName;
    private String relationType;
    private String occupation_CODE;
    private String occcupationCodeDesc;
    private String community_CODE;
    private String communityCodeDesc;
    private String constitution_CODE;
    private String constitutionCodeDesc;
    private String cust_Status_CODE;
    private String custStatusCodeDesc;
    private String marital_Status_CODE;
    private String maritalStatusCodeDesc;
    private String addressType;
    private String solID_CODE;
    private String comm_City_CODE;
    private String comm_State_CODE;
    private String comm_Pincode;
    private String comm_HusbandFatherName;
    private String comm_HusbandFatherRelationType;
    private String comm_HouseNoName;
    private String comm_StreetNoName;
    private String comm_LandMark;
    private String comm_District;
    private String comm_Telephone;
    private String permanent_City_CODE;
    private String permanent_State_CODE;
    private String permanent_Pincode;
    private String perm_HusbandFatherName;
    private String perm_HusbandFatherRelationType;
    private String perm_HouseNoName;
    private String perm_StreetNoName;
    private String perm_LandMark;
    private String perm_District;
    private String PermTelephone;
    private String caste_CODE;
    private String casteCodeDesc;
    private String telephoneNo;
    private String iDProof_CODE;
    private String iDProofValue;
    private byte[] iDProofImage;
    private String addProof_CODE;
    private String addressProofValue;
    private byte[] addressProofImage;
    private String annualIncome_CODE;
    private String sRCofIncome_CODE;
    //private String networth_CODE; //commented by Suresh
    //private String annualTurnover_CODE; //commented by Suresh
    private String operation_CODE;
    private String scheme_CODE;
    private String gI_Subhead_CODE;
    private String introducer_Title_CODE;
    private String introducerName;
    private String introducerCustomerId;
    private String introducerAcNo;
    private String introducerKnownYear;
    private String introducer_Status_CODE;
    private String nomineeName;
    private String nominee_FatherHusbandName;
//    private String nominee_Relation_Type;
    private String nominee_Relation_CODE;
    private String nominee_City_CODE;
    private String nomineeDOB;
    private String nomineeAddress;
    private String nomineeAcType;
    private String nomineeAcNo;
    private String nomineeAdditionalDetails;
    private String nomineeAge;
    private String nomineeNomineeName;
    private String nomineeNomineeAge;
    private String nomineeNomineeAddress;
    private String pANGIRNo;
    private String emailId;
    private String requestforATM;
    private String requestforSMSAlert;
    private String requestforStatement;
    private String requestforChequeBook;
    private String requestforMobileBanking;
    private String requestforInternetBanking;
    private String requestforCreditCard;
    private String requestforOtherAddon;
    private String requestedOtherAddonDetails;
    private String requestforHousingLoan;
    private String requestforVehicleLoan;
    private String requestforMutualFund;
    private String requestforInsurance;
    private String requestforPension;
    private String requestforOtherproduct;
    private String requestedOtherProductDetails;
    private String witness1Name;
    private String witness1Address;
    private String witness1Place;
    private String witness1TelNo;
    private String witness2Name;
    private String witness2Address;
    private String witness2Place;
    private String witness2TelNo;
    private String applicantName2;
    private String fatherHusbandGuardianName2;
    private String relationType2;
    private String occupation_CODE2;
    private String community_CODE2;
    private String constitution_CODE2;
    private String cust_Status_CODE2;
    private String co2;
    private String hNoName2;
    private String streetNoName2;
    private String villageCity2;
    private String district2;
    private String state2;
    private String pincode2;
    private String telephoneNo2;
    private String mobileNo2;
    private String sex2;
    private String dOB2;
    private String iDProofCode2;
    private byte[] iDProofImage2;
    private String addressProofCode2;
    private byte[] addressProofImage2;
    private String villageCode;
    private String areaVillageCode;
    private String areaBlockCode;
    private String areaDistrictCode;
    private String areaStateCode;
    private String permSubDistrict;
    private String commSubDistrict;
    private String permVillage;
    private String commvillage;
    
    private String ekyc_AuthCode;
    private String ekyc_createdDatetime;
    
    public String getComm_HusbandFatherName() {
        return comm_HusbandFatherName;
    }

    public String getIntroducerKnownYear() {
        return introducerKnownYear;
    }

    public void setIntroducerKnownYear(String introducerKnownYear) {
        this.introducerKnownYear = introducerKnownYear;
    }

    public void setComm_HusbandFatherName(String comm_HusbandFatherName) {
        this.comm_HusbandFatherName = comm_HusbandFatherName;
    }

    public String getComm_HusbandFatherRelationType() {
        return comm_HusbandFatherRelationType;
    }

    public void setComm_HusbandFatherRelationType(String comm_HusbandFatherRelationType) {
        this.comm_HusbandFatherRelationType = comm_HusbandFatherRelationType;
    }

    public String getComm_HouseNoName() {
        return comm_HouseNoName;
    }

    public void setComm_HouseNoName(String comm_HouseNoName) {
        this.comm_HouseNoName = comm_HouseNoName;
    }

    public String getComm_StreetNoName() {
        return comm_StreetNoName;
    }

    public void setComm_StreetNoName(String comm_StreetNoName) {
        this.comm_StreetNoName = comm_StreetNoName;
    }

    public String getComm_LandMark() {
        return comm_LandMark;
    }

    public void setComm_LandMark(String comm_LandMark) {
        this.comm_LandMark = comm_LandMark;
    }

    public String getComm_District() {
        return comm_District;
    }

    public void setComm_District(String comm_District) {
        this.comm_District = comm_District;
    }

    public String getComm_Telephone() {
        return comm_Telephone;
    }

    public void setComm_Telephone(String comm_Telephone) {
        this.comm_Telephone = comm_Telephone;
    }

    public String getPerm_HusbandFatherName() {
        return perm_HusbandFatherName;
    }

    public void setPerm_HusbandFatherName(String perm_HusbandFatherName) {
        this.perm_HusbandFatherName = perm_HusbandFatherName;
    }

    public String getPerm_HusbandFatherRelationType() {
        return perm_HusbandFatherRelationType;
    }

    public void setPerm_HusbandFatherRelationType(String perm_HusbandFatherRelationType) {
        this.perm_HusbandFatherRelationType = perm_HusbandFatherRelationType;
    }

    public String getPerm_HouseNoName() {
        return perm_HouseNoName;
    }

    public void setPerm_HouseNoName(String perm_HouseNoName) {
        this.perm_HouseNoName = perm_HouseNoName;
    }

    public String getPerm_StreetNoName() {
        return perm_StreetNoName;
    }

    public void setPerm_StreetNoName(String perm_StreetNoName) {
        this.perm_StreetNoName = perm_StreetNoName;
    }

    public String getPerm_LandMark() {
        return perm_LandMark;
    }

    public void setPerm_LandMark(String perm_LandMark) {
        this.perm_LandMark = perm_LandMark;
    }

    public String getPerm_District() {
        return perm_District;
    }

    public void setPerm_District(String perm_District) {
        this.perm_District = perm_District;
    }

    public String getPermTelephone() {
        return PermTelephone;
    }

    public void setPermTelephone(String PermTelephone) {
        this.PermTelephone = PermTelephone;
    }

    public String getCusTitleCodeDesc() {
        return cusTitleCodeDesc;
    }

    public void setCusTitleCodeDesc(String cusTitleCodeDesc) {
        this.cusTitleCodeDesc = cusTitleCodeDesc;
    }

    public String getCustTypeCodeDesc() {
        return custTypeCodeDesc;
    }

    public void setCustTypeCodeDesc(String custTypeCodeDesc) {
        this.custTypeCodeDesc = custTypeCodeDesc;
    }

    public String getOcccupationCodeDesc() {
        return occcupationCodeDesc;
    }

    public void setOcccupationCodeDesc(String occcupationCodeDesc) {
        this.occcupationCodeDesc = occcupationCodeDesc;
    }

    public String getCommunityCodeDesc() {
        return communityCodeDesc;
    }

    public void setCommunityCodeDesc(String communityCodeDesc) {
        this.communityCodeDesc = communityCodeDesc;
    }

    public String getConstitutionCodeDesc() {
        return constitutionCodeDesc;
    }

    public void setConstitutionCodeDesc(String constitutionCodeDesc) {
        this.constitutionCodeDesc = constitutionCodeDesc;
    }

    public String getCustStatusCodeDesc() {
        return custStatusCodeDesc;
    }

    public void setCustStatusCodeDesc(String custStatusCodeDesc) {
        this.custStatusCodeDesc = custStatusCodeDesc;
    }

    public String getMaritalStatusCodeDesc() {
        return maritalStatusCodeDesc;
    }

    public void setMaritalStatusCodeDesc(String maritalStatusCodeDesc) {
        this.maritalStatusCodeDesc = maritalStatusCodeDesc;
    }

    public String getCasteCodeDesc() {
        return casteCodeDesc;
    }

    public void setCasteCodeDesc(String casteCodeDesc) {
        this.casteCodeDesc = casteCodeDesc;
    }

    public String getVillageCode() {
        return villageCode;
    }

    public void setVillageCode(String villageCode) {
        this.villageCode = villageCode;
    }

    public String getAreaVillageCode() {
        return areaVillageCode;
    }

    public void setAreaVillageCode(String areaVillageCode) {
        this.areaVillageCode = areaVillageCode;
    }

    public String getAreaBlockCode() {
        return areaBlockCode;
    }

    public void setAreaBlockCode(String areaBlockCode) {
        this.areaBlockCode = areaBlockCode;
    }

    public String getAreaDistrictCode() {
        return areaDistrictCode;
    }

    public void setAreaDistrictCode(String areaDistrictCode) {
        this.areaDistrictCode = areaDistrictCode;
    }

    public String getAreaStateCode() {
        return areaStateCode;
    }

    public void setAreaStateCode(String areaStateCode) {
        this.areaStateCode = areaStateCode;
    }

    public String getCust_Title_CODE() {
        return cust_Title_CODE;
    }

    public void setCust_Title_CODE(String cust_Title_CODE) {
        this.cust_Title_CODE = cust_Title_CODE;
    }

    public String getCust_Type_CODE() {
        return cust_Type_CODE;
    }

    public void setCust_Type_CODE(String cust_Type_CODE) {
        this.cust_Type_CODE = cust_Type_CODE;
    }

    public String getFatherHusbandGuardianName() {
        return fatherHusbandGuardianName;
    }

    public void setFatherHusbandGuardianName(String fatherHusbandGuardianName) {
        this.fatherHusbandGuardianName = fatherHusbandGuardianName;
    }

    public String getRelationType() {
        return relationType;
    }

    public void setRelationType(String relationType) {
        this.relationType = relationType;
    }

    public String getOccupation_CODE() {
        return occupation_CODE;
    }

    public void setOccupation_CODE(String occupation_CODE) {
        this.occupation_CODE = occupation_CODE;
    }

    public String getCommunity_CODE() {
        return community_CODE;
    }

    public void setCommunity_CODE(String community_CODE) {
        this.community_CODE = community_CODE;
    }

    public String getConstitution_CODE() {
        return constitution_CODE;
    }

    public void setConstitution_CODE(String constitution_CODE) {
        this.constitution_CODE = constitution_CODE;
    }

    public String getCust_Status_CODE() {
        return cust_Status_CODE;
    }

    public void setCust_Status_CODE(String cust_Status_CODE) {
        this.cust_Status_CODE = cust_Status_CODE;
    }

    public String getMarital_Status_CODE() {
        return marital_Status_CODE;
    }

    public void setMarital_Status_CODE(String marital_Status_CODE) {
        this.marital_Status_CODE = marital_Status_CODE;
    }

    public String getAddressType() {
        return addressType;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }

    public String getSolID_CODE() {
        return solID_CODE;
    }

    public void setSolID_CODE(String solID_CODE) {
        this.solID_CODE = solID_CODE;
    }

    public String getComm_City_CODE() {
        return comm_City_CODE;
    }

    public void setComm_City_CODE(String comm_City_CODE) {
        this.comm_City_CODE = comm_City_CODE;
    }

    public String getComm_State_CODE() {
        return comm_State_CODE;
    }

    public void setComm_State_CODE(String comm_State_CODE) {
        this.comm_State_CODE = comm_State_CODE;
    }

    public String getComm_Pincode() {
        return comm_Pincode;
    }

    public void setComm_Pincode(String comm_Pincode) {
        this.comm_Pincode = comm_Pincode;
    }

    public String getPermanent_City_CODE() {
        return permanent_City_CODE;
    }

    public void setPermanent_City_CODE(String permanent_City_CODE) {
        this.permanent_City_CODE = permanent_City_CODE;
    }

    public String getPermanent_State_CODE() {
        return permanent_State_CODE;
    }

    public void setPermanent_State_CODE(String permanent_State_CODE) {
        this.permanent_State_CODE = permanent_State_CODE;
    }

    public String getPermanent_Pincode() {
        return permanent_Pincode;
    }

    public void setPermanent_Pincode(String permanent_Pincode) {
        this.permanent_Pincode = permanent_Pincode;
    }

    public String getCaste_CODE() {
        return caste_CODE;
    }

    public void setCaste_CODE(String caste_CODE) {
        this.caste_CODE = caste_CODE;
    }

    public String getTelephoneNo() {
        return telephoneNo;
    }

    public void setTelephoneNo(String telephoneNo) {
        this.telephoneNo = telephoneNo;
    }

    public String getiDProofValue() {
        return iDProofValue;
    }

    public void setiDProofValue(String iDProofValue) {
        this.iDProofValue = iDProofValue;
    }

    public byte[] getiDProofImage() {
        return iDProofImage;
    }

    public void setiDProofImage(byte[] iDProofImage) {
        this.iDProofImage = iDProofImage;
    }

    public String getAddressProofValue() {
        return addressProofValue;
    }

    public void setAddressProofValue(String addressProofValue) {
        this.addressProofValue = addressProofValue;
    }

    public byte[] getAddressProofImage() {
        return addressProofImage;
    }

    public void setAddressProofImage(byte[] addressProofImage) {
        this.addressProofImage = addressProofImage;
    }

    public String getAnnualIncome_CODE() {
        return annualIncome_CODE;
    }

    public void setAnnualIncome_CODE(String annualIncome_CODE) {
        this.annualIncome_CODE = annualIncome_CODE;
    }

    public String getsRCofIncome_CODE() {
        return sRCofIncome_CODE;
    }

    public void setsRCofIncome_CODE(String sRCofIncome_CODE) {
        this.sRCofIncome_CODE = sRCofIncome_CODE;
    }

    /*public String getNetworth_CODE() {
        return networth_CODE;
    }

    public void setNetworth_CODE(String networth_CODE) {
        this.networth_CODE = networth_CODE;
    }

    public String getAnnualTurnover_CODE() {
        return annualTurnover_CODE;
    }

    public void setAnnualTurnover_CODE(String annualTurnover_CODE) {
        this.annualTurnover_CODE = annualTurnover_CODE;
    }*/ //commented by Suresh

    public String getOperation_CODE() {
        return operation_CODE;
    }

    public void setOperation_CODE(String operation_CODE) {
        this.operation_CODE = operation_CODE;
    }

    public String getScheme_CODE() {
        return scheme_CODE;
    }

    public void setScheme_CODE(String scheme_CODE) {
        this.scheme_CODE = scheme_CODE;
    }

    public String getgI_Subhead_CODE() {
        return gI_Subhead_CODE;
    }

    public void setgI_Subhead_CODE(String gI_Subhead_CODE) {
        this.gI_Subhead_CODE = gI_Subhead_CODE;
    }

    public String getIntroducer_Title_CODE() {
        return introducer_Title_CODE;
    }

    public void setIntroducer_Title_CODE(String introducer_Title_CODE) {
        this.introducer_Title_CODE = introducer_Title_CODE;
    }

    public String getIntroducerName() {
        return introducerName;
    }

    public void setIntroducerName(String introducerName) {
        this.introducerName = introducerName;
    }

    public String getIntroducerCustomerId() {
        return introducerCustomerId;
    }

    public void setIntroducerCustomerId(String introducerCustomerId) {
        this.introducerCustomerId = introducerCustomerId;
    }

    public String getIntroducerAcNo() {
        return introducerAcNo;
    }

    public void setIntroducerAcNo(String introducerAcNo) {
        this.introducerAcNo = introducerAcNo;
    }

    public String getIntroducer_Status_CODE() {
        return introducer_Status_CODE;
    }

    public void setIntroducer_Status_CODE(String introducer_Status_CODE) {
        this.introducer_Status_CODE = introducer_Status_CODE;
    }

    public String getNomineeName() {
        return nomineeName;
    }

    public void setNomineeName(String nomineeName) {
        this.nomineeName = nomineeName;
    }

    public String getNominee_FatherHusbandName() {
        return nominee_FatherHusbandName;
    }

    public void setNominee_FatherHusbandName(String nominee_FatherHusbandName) {
        this.nominee_FatherHusbandName = nominee_FatherHusbandName;
    }

//    public String getNominee_Relation_Type() {
//        return nominee_Relation_Type;
//    }
//
//    public void setNominee_Relation_Type(String nominee_Relation_Type) {
//        this.nominee_Relation_Type = nominee_Relation_Type;
//    }
    public String getNominee_Relation_CODE() {
        return nominee_Relation_CODE;
    }

    public void setNominee_Relation_CODE(String nominee_Relation_CODE) {
        this.nominee_Relation_CODE = nominee_Relation_CODE;
    }

    public String getNominee_City_CODE() {
        return nominee_City_CODE;
    }

    public void setNominee_City_CODE(String nominee_City_CODE) {
        this.nominee_City_CODE = nominee_City_CODE;
    }

    public String getNomineeDOB() {
        return nomineeDOB;
    }

    public void setNomineeDOB(String nomineeDOB) {
        this.nomineeDOB = nomineeDOB;
    }

    public String getNomineeAddress() {
        return nomineeAddress;
    }

    public void setNomineeAddress(String nomineeAddress) {
        this.nomineeAddress = nomineeAddress;
    }

    public String getNomineeAcType() {
        return nomineeAcType;
    }

    public void setNomineeAcType(String nomineeAcType) {
        this.nomineeAcType = nomineeAcType;
    }

    public String getNomineeAcNo() {
        return nomineeAcNo;
    }

    public void setNomineeAcNo(String nomineeAcNo) {
        this.nomineeAcNo = nomineeAcNo;
    }

    public String getNomineeAdditionalDetails() {
        return nomineeAdditionalDetails;
    }

    public void setNomineeAdditionalDetails(String nomineeAdditionalDetails) {
        this.nomineeAdditionalDetails = nomineeAdditionalDetails;
    }

    public String getNomineeAge() {
        return nomineeAge;
    }

    public void setNomineeAge(String nomineeAge) {
        this.nomineeAge = nomineeAge;
    }

    public String getNomineeNomineeName() {
        return nomineeNomineeName;
    }

    public void setNomineeNomineeName(String nomineeNomineeName) {
        this.nomineeNomineeName = nomineeNomineeName;
    }

    public String getNomineeNomineeAge() {
        return nomineeNomineeAge;
    }

    public void setNomineeNomineeAge(String nomineeNomineeAge) {
        this.nomineeNomineeAge = nomineeNomineeAge;
    }

    public String getNomineeNomineeAddress() {
        return nomineeNomineeAddress;
    }

    public void setNomineeNomineeAddress(String nomineeNomineeAddress) {
        this.nomineeNomineeAddress = nomineeNomineeAddress;
    }

    public String getpANGIRNo() {
        return pANGIRNo;
    }

    public void setpANGIRNo(String pANGIRNo) {
        this.pANGIRNo = pANGIRNo;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getRequestforATM() {
        return requestforATM;
    }

    public void setRequestforATM(String requestforATM) {
        this.requestforATM = requestforATM;
    }

    public String getRequestforSMSAlert() {
        return requestforSMSAlert;
    }

    public void setRequestforSMSAlert(String requestforSMSAlert) {
        this.requestforSMSAlert = requestforSMSAlert;
    }

    public String getRequestforStatement() {
        return requestforStatement;
    }

    public void setRequestforStatement(String requestforStatement) {
        this.requestforStatement = requestforStatement;
    }

    public String getRequestforChequeBook() {
        return requestforChequeBook;
    }

    public void setRequestforChequeBook(String requestforChequeBook) {
        this.requestforChequeBook = requestforChequeBook;
    }

    public String getRequestforMobileBanking() {
        return requestforMobileBanking;
    }

    public void setRequestforMobileBanking(String requestforMobileBanking) {
        this.requestforMobileBanking = requestforMobileBanking;
    }

    public String getRequestforInternetBanking() {
        return requestforInternetBanking;
    }

    public void setRequestforInternetBanking(String requestforInternetBanking) {
        this.requestforInternetBanking = requestforInternetBanking;
    }

    public String getRequestforCreditCard() {
        return requestforCreditCard;
    }

    public void setRequestforCreditCard(String requestforCreditCard) {
        this.requestforCreditCard = requestforCreditCard;
    }

    public String getRequestforOtherAddon() {
        return requestforOtherAddon;
    }

    public void setRequestforOtherAddon(String requestforOtherAddon) {
        this.requestforOtherAddon = requestforOtherAddon;
    }

    public String getRequestedOtherAddonDetails() {
        return requestedOtherAddonDetails;
    }

    public void setRequestedOtherAddonDetails(String requestedOtherAddonDetails) {
        this.requestedOtherAddonDetails = requestedOtherAddonDetails;
    }

    public String getRequestforHousingLoan() {
        return requestforHousingLoan;
    }

    public void setRequestforHousingLoan(String requestforHousingLoan) {
        this.requestforHousingLoan = requestforHousingLoan;
    }

    public String getRequestforVehicleLoan() {
        return requestforVehicleLoan;
    }

    public void setRequestforVehicleLoan(String requestforVehicleLoan) {
        this.requestforVehicleLoan = requestforVehicleLoan;
    }

    public String getRequestforMutualFund() {
        return requestforMutualFund;
    }

    public void setRequestforMutualFund(String requestforMutualFund) {
        this.requestforMutualFund = requestforMutualFund;
    }

    public String getRequestforInsurance() {
        return requestforInsurance;
    }

    public void setRequestforInsurance(String requestforInsurance) {
        this.requestforInsurance = requestforInsurance;
    }

    public String getRequestforPension() {
        return requestforPension;
    }

    public void setRequestforPension(String requestforPension) {
        this.requestforPension = requestforPension;
    }

    public String getRequestforOtherproduct() {
        return requestforOtherproduct;
    }

    public void setRequestforOtherproduct(String requestforOtherproduct) {
        this.requestforOtherproduct = requestforOtherproduct;
    }

    public String getRequestedOtherProductDetails() {
        return requestedOtherProductDetails;
    }

    public void setRequestedOtherProductDetails(String requestedOtherProductDetails) {
        this.requestedOtherProductDetails = requestedOtherProductDetails;
    }

    public String getWitness1Name() {
        return witness1Name;
    }

    public void setWitness1Name(String witness1Name) {
        this.witness1Name = witness1Name;
    }

    public String getWitness1Address() {
        return witness1Address;
    }

    public void setWitness1Address(String witness1Address) {
        this.witness1Address = witness1Address;
    }

    public String getWitness1Place() {
        return witness1Place;
    }

    public void setWitness1Place(String witness1Place) {
        this.witness1Place = witness1Place;
    }

    public String getWitness1TelNo() {
        return witness1TelNo;
    }

    public void setWitness1TelNo(String witness1TelNo) {
        this.witness1TelNo = witness1TelNo;
    }

    public String getWitness2Name() {
        return witness2Name;
    }

    public void setWitness2Name(String witness2Name) {
        this.witness2Name = witness2Name;
    }

    public String getWitness2Address() {
        return witness2Address;
    }

    public void setWitness2Address(String witness2Address) {
        this.witness2Address = witness2Address;
    }

    public String getWitness2Place() {
        return witness2Place;
    }

    public void setWitness2Place(String witness2Place) {
        this.witness2Place = witness2Place;
    }

    public String getWitness2TelNo() {
        return witness2TelNo;
    }

    public void setWitness2TelNo(String witness2TelNo) {
        this.witness2TelNo = witness2TelNo;
    }

    public String getApplicantName2() {
        return applicantName2;
    }

    public void setApplicantName2(String applicantName2) {
        this.applicantName2 = applicantName2;
    }

    public String getFatherHusbandGuardianName2() {
        return fatherHusbandGuardianName2;
    }

    public void setFatherHusbandGuardianName2(String fatherHusbandGuardianName2) {
        this.fatherHusbandGuardianName2 = fatherHusbandGuardianName2;
    }

    public String getRelationType2() {
        return relationType2;
    }

    public void setRelationType2(String relationType2) {
        this.relationType2 = relationType2;
    }

    public String getOccupation_CODE2() {
        return occupation_CODE2;
    }

    public void setOccupation_CODE2(String occupation_CODE2) {
        this.occupation_CODE2 = occupation_CODE2;
    }

    public String getCommunity_CODE2() {
        return community_CODE2;
    }

    public void setCommunity_CODE2(String community_CODE2) {
        this.community_CODE2 = community_CODE2;
    }

    public String getConstitution_CODE2() {
        return constitution_CODE2;
    }

    public void setConstitution_CODE2(String constitution_CODE2) {
        this.constitution_CODE2 = constitution_CODE2;
    }

    public String getCust_Status_CODE2() {
        return cust_Status_CODE2;
    }

    public void setCust_Status_CODE2(String cust_Status_CODE2) {
        this.cust_Status_CODE2 = cust_Status_CODE2;
    }

    public String getCo2() {
        return co2;
    }

    public void setCo2(String co2) {
        this.co2 = co2;
    }

    public String gethNoName2() {
        return hNoName2;
    }

    public void sethNoName2(String hNoName2) {
        this.hNoName2 = hNoName2;
    }

    public String getStreetNoName2() {
        return streetNoName2;
    }

    public void setStreetNoName2(String streetNoName2) {
        this.streetNoName2 = streetNoName2;
    }

    public String getVillageCity2() {
        return villageCity2;
    }

    public void setVillageCity2(String villageCity2) {
        this.villageCity2 = villageCity2;
    }

    public String getDistrict2() {
        return district2;
    }

    public void setDistrict2(String district2) {
        this.district2 = district2;
    }

    public String getState2() {
        return state2;
    }

    public void setState2(String state2) {
        this.state2 = state2;
    }

    public String getPincode2() {
        return pincode2;
    }

    public void setPincode2(String pincode2) {
        this.pincode2 = pincode2;
    }

    public String getTelephoneNo2() {
        return telephoneNo2;
    }

    public void setTelephoneNo2(String telephoneNo2) {
        this.telephoneNo2 = telephoneNo2;
    }

    public String getMobileNo2() {
        return mobileNo2;
    }

    public void setMobileNo2(String mobileNo2) {
        this.mobileNo2 = mobileNo2;
    }

    public String getSex2() {
        return sex2;
    }

    public void setSex2(String sex2) {
        this.sex2 = sex2;
    }

    public String getdOB2() {
        return dOB2;
    }

    public void setdOB2(String dOB2) {
        this.dOB2 = dOB2;
    }

    public byte[] getiDProofImage2() {
        return iDProofImage2;
    }

    public void setiDProofImage2(byte[] iDProofImage2) {
        this.iDProofImage2 = iDProofImage2;
    }

    public String getiDProofCode2() {
        return iDProofCode2;
    }

    public void setiDProofCode2(String iDProofCode2) {
        this.iDProofCode2 = iDProofCode2;
    }

    public String getAddressProofCode2() {
        return addressProofCode2;
    }

    public void setAddressProofCode2(String addressProofCode2) {
        this.addressProofCode2 = addressProofCode2;
    }

    public byte[] getAddressProofImage2() {
        return addressProofImage2;
    }

    public void setAddressProofImage2(byte[] addressProofImage2) {
        this.addressProofImage2 = addressProofImage2;
    }

    public String getiDProof_CODE() {
        return iDProof_CODE;
    }

    public void setiDProof_CODE(String iDProof_CODE) {
        this.iDProof_CODE = iDProof_CODE;
    }

    public String getAddProof_CODE() {
        return addProof_CODE;
    }

    public void setAddProof_CODE(String addProof_CODE) {
        this.addProof_CODE = addProof_CODE;
    }

    @Override
    public boolean init(HashMap<String, String> map) {
        if (!super.init(map)) {
            return false;
        }


        String temp = null;
        if ((temp = map.get(UBILoanOriginationConstants.CUST_TITLE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            cust_Title_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CUST_TYPE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            cust_Type_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.FATHERHUSBANDGUARDIANNAME)) != null && !temp.equalsIgnoreCase("null")) {
            fatherHusbandGuardianName = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.RELATIONTYPE)) != null && !temp.equalsIgnoreCase("null")) {
            relationType = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.OCCUPATION_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            occupation_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.COMMUNITY_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            community_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CONSTITUTION_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            constitution_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CUST_STATUS_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            cust_Status_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.MARITAL_STATUS_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            marital_Status_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ADDRESSTYPE)) != null && !temp.equalsIgnoreCase("null")) {
            addressType = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.SOLID_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            solID_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_CITY_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            comm_City_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_STATE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            comm_State_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_PINCODE)) != null && !temp.equalsIgnoreCase("null")) {
            comm_Pincode = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PERMANENT_CITY_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            permanent_City_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PERMANENT_STATE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            permanent_State_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PERMANENT_PINCODE)) != null && !temp.equalsIgnoreCase("null")) {
            permanent_Pincode = Base64Coder.decodeString(temp);
            pincode = (Base64Coder.decodeString(temp));
        }
        if ((temp = map.get(UBILoanOriginationConstants.CASTE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            caste_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.TELEPHONENO)) != null && !temp.equalsIgnoreCase("null")) {
            telephoneNo = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.IDPROOF_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            iDProof_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.IDPROOFVALUE)) != null && !temp.equalsIgnoreCase("null")) {
            iDProofValue = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.IDPROOFIMAGE)) != null && !temp.equalsIgnoreCase("null")) {
            try {
                iDProofImage = (temp).getBytes();
            } catch (Exception e) {
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.ADDPROOF_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            addProof_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ADDRESSPROOFVALUE)) != null && !temp.equalsIgnoreCase("null")) {
            addressProofValue = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ADDRESSPROOFIMAGE)) != null && !temp.equalsIgnoreCase("null")) {
            try {
                addressProofImage = (temp).getBytes();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.ANNUALINCOME_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            annualIncome_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.SRCOFINCOME_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            sRCofIncome_CODE = Base64Coder.decodeString(temp);
        }
        /*if ((temp = map.get(UBILoanOriginationConstants.NETWORTH_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            networth_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ANNUALTURNOVER_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            annualTurnover_CODE = Base64Coder.decodeString(temp);
        }*/ //commeneted by suresh
        if ((temp = map.get(UBILoanOriginationConstants.OPERATION_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            operation_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.SCHEME_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            scheme_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.GI_SUBHEAD_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            gI_Subhead_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.INTRODUCER_TITLE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            introducer_Title_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.INTRODUCERNAME)) != null && !temp.equalsIgnoreCase("null")) {
            introducerName = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.INTRODUCERCUSTOMERID)) != null && !temp.equalsIgnoreCase("null")) {
            introducerCustomerId = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.INTRODUCERACNO)) != null && !temp.equalsIgnoreCase("null")) {
            introducerAcNo = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.INTRODUCERKNOWNYEAR)) != null && !temp.equalsIgnoreCase("null")) {
            introducerKnownYear = Base64Coder.decodeString(temp);
        }


        if ((temp = map.get(UBILoanOriginationConstants.INTRODUCER_STATUS_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            introducer_Status_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEENAME)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeName = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEE_FATHERHUSBANDNAME)) != null && !temp.equalsIgnoreCase("null")) {
            nominee_FatherHusbandName = Base64Coder.decodeString(temp);
        }
//        if ((temp = map.get(UBILoanOriginationConstants.NOMINEE_RELATION_CODE)) != null) {
//            nominee_Relation_Type =Base64Coder.decodeString(temp);
//        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEE_RELATION_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            nominee_Relation_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEE_CITY_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            nominee_City_CODE = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEDOB)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeDOB = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEADDRESS)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeAddress = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEACTYPE)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeAcType = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEACNO)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeAcNo = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEADDITIONALDETAILS)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeAdditionalDetails = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEAGE)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeAge = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEENOMINEENAME)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeNomineeName = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEENOMINEEAGE)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeNomineeAge = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEENOMINEEADDRESS)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeNomineeAddress = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PANGIRNO)) != null && !temp.equalsIgnoreCase("null")) {
            pANGIRNo = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.EMAILID)) != null && !temp.equalsIgnoreCase("null")) {
            emailId = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORATM)) != null && !temp.equalsIgnoreCase("null")) {
            requestforATM = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORSMSALERT)) != null && !temp.equalsIgnoreCase("null")) {
            requestforSMSAlert = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORSTATEMENT)) != null && !temp.equalsIgnoreCase("null")) {
            requestforStatement = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORCHEQUEBOOK)) != null && !temp.equalsIgnoreCase("null")) {
            requestforChequeBook = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORMOBILEBANKING)) != null && !temp.equalsIgnoreCase("null")) {
            requestforMobileBanking = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORINTERNETBANKING)) != null && !temp.equalsIgnoreCase("null")) {
            requestforInternetBanking = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORCREDITCARD)) != null && !temp.equalsIgnoreCase("null")) {
            requestforCreditCard = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFOROTHERADDON)) != null && !temp.equalsIgnoreCase("null")) {
            requestforOtherAddon = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTEDOTHERADDONDETAILS)) != null && !temp.equalsIgnoreCase("null")) {
            requestedOtherAddonDetails = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORHOUSINGLOAN)) != null && !temp.equalsIgnoreCase("null")) {
            requestforHousingLoan = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORVEHICLELOAN)) != null && !temp.equalsIgnoreCase("null")) {
            requestforVehicleLoan = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORMUTUALFUND)) != null && !temp.equalsIgnoreCase("null")) {
            requestforMutualFund = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORINSURANCE)) != null && !temp.equalsIgnoreCase("null")) {
            requestforInsurance = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFORPENSION)) != null && !temp.equalsIgnoreCase("null")) {
            requestforPension = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTFOROTHERPRODUCT)) != null && !temp.equalsIgnoreCase("null")) {
            requestforOtherproduct = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.REQUESTEDOTHERPRODUCTDETAILS)) != null && !temp.equalsIgnoreCase("null")) {
            requestedOtherProductDetails = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS1NAME)) != null && !temp.equalsIgnoreCase("null")) {
            witness1Name = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS1ADDRESS)) != null && !temp.equalsIgnoreCase("null")) {
            witness1Address = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS1PLACE)) != null && !temp.equalsIgnoreCase("null")) {
            witness1Place = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS1TELNO)) != null && !temp.equalsIgnoreCase("null")) {
            witness1TelNo = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS2NAME)) != null && !temp.equalsIgnoreCase("null")) {
            witness2Name = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS2ADDRESS)) != null && !temp.equalsIgnoreCase("null")) {
            witness2Address = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS2PLACE)) != null && !temp.equalsIgnoreCase("null")) {
            witness2Place = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.WITNESS2TELNO)) != null && !temp.equalsIgnoreCase("null")) {
            witness2TelNo = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.APPLICANTNAME2)) != null && !temp.equalsIgnoreCase("null")) {
            applicantName2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.FATHERHUSBANDGUARDIANNAME2)) != null && !temp.equalsIgnoreCase("null")) {
            fatherHusbandGuardianName2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.RELATIONTYPE2)) != null && !temp.equalsIgnoreCase("null")) {
            relationType2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.OCCUPATION_CODE2)) != null && !temp.equalsIgnoreCase("null")) {
            occupation_CODE2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.COMMUNITY_CODE2)) != null && !temp.equalsIgnoreCase("null")) {
            community_CODE2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CONSTITUTION_CODE2)) != null && !temp.equalsIgnoreCase("null")) {
            constitution_CODE2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CUST_STATUS_CODE2)) != null && !temp.equalsIgnoreCase("null")) {
            cust_Status_CODE2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CO2)) != null && !temp.equalsIgnoreCase("null")) {
            co2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.HNONAME2)) != null && !temp.equalsIgnoreCase("null")) {
            hNoName2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.STREETNONAME2)) != null && !temp.equalsIgnoreCase("null")) {
            streetNoName2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.VILLAGECITY2)) != null && !temp.equalsIgnoreCase("null")) {
            villageCity2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.DISTRICT2)) != null && !temp.equalsIgnoreCase("null")) {
            district2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.STATE2)) != null && !temp.equalsIgnoreCase("null")) {
            state2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PINCODE2)) != null && !temp.equalsIgnoreCase("null")) {
            pincode2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.TELEPHONENO2)) != null && !temp.equalsIgnoreCase("null")) {
            telephoneNo2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.MOBILENO2)) != null && !temp.equalsIgnoreCase("null")) {
            mobileNo2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.SEX2)) != null && !temp.equalsIgnoreCase("null")) {
            sex2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.DOB2)) != null && !temp.equalsIgnoreCase("null")) {
            dOB2 = Base64Coder.decodeString(temp);
        }
//        if ((temp=map.get(UBILoanOriginationConstants.iD)) != null) {
//            iDProofCode2 Base64Coder.decodeString(temp);
//        }
        if ((temp = map.get(UBILoanOriginationConstants.AREA_BLOCK_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            areaBlockCode = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.AREA_DIST_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            areaDistrictCode = Base64Coder.decodeString(temp);
        }





        if ((temp = map.get(UBILoanOriginationConstants.AREA_STATE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            areaStateCode = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.IDPROOFIMAGE2)) != null && !temp.equalsIgnoreCase("null")) {

            try {
                iDProofImage2 = Base64Coder.decodeString(temp).getBytes();
            } catch (Exception e) {
            }
        }
//        if ((temp=map.get(UBILoanOriginationConstants.addressProofCode2)) != null) {
//            addressProofCode2 Base64Coder.decodeString(temp);
//        }
        if ((temp = map.get(UBILoanOriginationConstants.ADDRESSPROOFIMAGE2)) != null && !temp.equalsIgnoreCase("null")) {
            try {
                addressProofImage2 = Base64Coder.decodeString(temp).getBytes();
            } catch (Exception e) {
            }

        }


        if ((temp = map.get(UBILoanOriginationConstants.VILLAGE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            villageCode = Base64Coder.decodeString(temp);

        }

        if ((temp = map.get(UBILoanOriginationConstants.PERM_HUSBANDFATHERNAME)) != null && !temp.equalsIgnoreCase("null")) {
            perm_HusbandFatherName = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.PERM_HUSBANDFATHERRELATIONTYPE)) != null && !temp.equalsIgnoreCase("null")) {
            perm_HusbandFatherRelationType = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.PERM_HOUSENONAME)) != null && !temp.equalsIgnoreCase("null")) {
            perm_HouseNoName = Base64Coder.decodeString(temp);

        }

        if ((temp = map.get(UBILoanOriginationConstants.PERM_STREETNONAME)) != null && !temp.equalsIgnoreCase("null")) {
            perm_StreetNoName = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.PERM_HOUSENONAME)) != null && !temp.equalsIgnoreCase("null")) {
            perm_HouseNoName = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.PERM_HOUSENONAME)) != null && !temp.equalsIgnoreCase("null")) {
            perm_HouseNoName = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.PERM_HOUSENONAME)) != null && !temp.equalsIgnoreCase("null")) {
            perm_HouseNoName = Base64Coder.decodeString(temp);

        }


        if ((temp = map.get(UBILoanOriginationConstants.PERM_LANDMARK)) != null && !temp.equalsIgnoreCase("null")) {
            perm_LandMark = Base64Coder.decodeString(temp);

        }


        if ((temp = map.get(UBILoanOriginationConstants.PERM_DISTRICT)) != null && !temp.equalsIgnoreCase("null")) {
            perm_District = Base64Coder.decodeString(temp);

        }


        if ((temp = map.get(UBILoanOriginationConstants.PERM_TELEPHONE)) != null && !temp.equalsIgnoreCase("null")) {
            PermTelephone = Base64Coder.decodeString(temp);

        }


        if ((temp = map.get(UBILoanOriginationConstants.COMM_HUSBANDFATHERNAME)) != null && !temp.equalsIgnoreCase("null")) {
            comm_HusbandFatherName = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_HUSBANDFATHERRELATIONTYPE)) != null && !temp.equalsIgnoreCase("null")) {
            comm_HusbandFatherRelationType = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_HOUSENONAME)) != null && !temp.equalsIgnoreCase("null")) {
            comm_HouseNoName = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_STREETNONAME)) != null && !temp.equalsIgnoreCase("null")) {
            comm_StreetNoName = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_LANDMARK)) != null && !temp.equalsIgnoreCase("null")) {
            comm_LandMark = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.COMM_DISTRICT)) != null && !temp.equalsIgnoreCase("null")) {
            comm_District = Base64Coder.decodeString(temp);

        }


        if ((temp = map.get(UBILoanOriginationConstants.COMM_TELEPHONE)) != null && !temp.equalsIgnoreCase("null")) {
            comm_Telephone = Base64Coder.decodeString(temp);

        }

        if ((temp = map.get(UBILoanOriginationConstants.AREA_VILLAGE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            areaVillageCode = Base64Coder.decodeString(temp);

        }
        
        if ((temp = map.get(UBILoanOriginationConstants.PERM_SUBDISTRICT)) != null && !temp.equalsIgnoreCase("null")) {
            permSubDistrict = Base64Coder.decodeString(temp);

        }
        
        if ((temp = map.get(UBILoanOriginationConstants.COMM_SUBDISTRICT)) != null && !temp.equalsIgnoreCase("null")) {
            commSubDistrict = Base64Coder.decodeString(temp);

        }
         if ((temp = map.get(UBILoanOriginationConstants.PERM_VILLAGE)) != null && !temp.equalsIgnoreCase("null")) {
            permVillage = Base64Coder.decodeString(temp);

        }
        
        if ((temp = map.get(UBILoanOriginationConstants.COMM_VILLAGE)) != null && !temp.equalsIgnoreCase("null")) {
            commvillage = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.Ekyc_AuthCode)) != null && !temp.equalsIgnoreCase("null")) {
            ekyc_AuthCode = Base64Coder.decodeString(temp);

        }
        if ((temp = map.get(UBILoanOriginationConstants.Ekyc_createdDatetime)) != null && !temp.equalsIgnoreCase("null")) {
            ekyc_createdDatetime = Base64Coder.decodeString(temp);

        }




        return true;
    }

    /**
     * @return the permSubDistrict
     */
    public String getPermSubDistrict() {
        return permSubDistrict;
    }

    /**
     * @param permSubDistrict the permSubDistrict to set
     */
    public void setPermSubDistrict(String permSubDistrict) {
        this.permSubDistrict = permSubDistrict;
    }

    /**
     * @return the commSubDistrict
     */
    public String getCommSubDistrict() {
        return commSubDistrict;
    }

    /**
     * @param commSubDistrict the commSubDistrict to set
     */
    public void setCommSubDistrict(String commSubDistrict) {
        this.commSubDistrict = commSubDistrict;
    }

    /**
     * @return the permVillage
     */
    public String getPermVillage() {
        return permVillage;
    }

    /**
     * @param permVillage the permVillage to set
     */
    public void setPermVillage(String permVillage) {
        this.permVillage = permVillage;
    }

    /**
     * @return the commvillage
     */
    public String getCommvillage() {
        return commvillage;
    }

    /**
     * @param commvillage the commvillage to set
     */
    public void setCommvillage(String commvillage) {
        this.commvillage = commvillage;
    }

    public String getEkyc_AuthCode() {
        return ekyc_AuthCode;
    }

    public void setEkyc_AuthCode(String ekyc_AuthCode) {
        this.ekyc_AuthCode = ekyc_AuthCode;
    }

    public String getEkyc_createdDatetime() {
        return ekyc_createdDatetime;
    }

    public void setEkyc_createdDatetime(String ekyc_createdDatetime) {
        this.ekyc_createdDatetime = ekyc_createdDatetime;
    }
    
    
}
