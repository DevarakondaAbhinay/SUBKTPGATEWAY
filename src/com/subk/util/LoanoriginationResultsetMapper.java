/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.LoanOriginationForm;
import java.sql.ResultSet;

/**
 *
 * @author Ramakrishna
 */
public class LoanoriginationResultsetMapper {

    public boolean mapResultset(LoanOriginationForm form, ResultSet rs) throws Exception {


        form.setProductCode(rs.getLong("product_code"));
        form.setApplicationId(rs.getLong("ApplicationId"));
        form.setLoanAcNo(rs.getString("LoanAcNo"));
        form.setLoanBranch(rs.getString("LoanBranch"));
        form.setApplicationStatus(rs.getString("ApplicationStatus"));
        form.setSavingAccountNo(rs.getString("SavingAccountNo"));
        form.setBankCustomerId(rs.getString("BankCustomerId"));
        form.setSubkId(rs.getString("SubkId"));
        form.setdOB(rs.getString("DOB"));
        form.setAge(rs.getString("Age"));
        form.setVillage(rs.getString("Village"));
        form.setLoanPurpose(rs.getString("LoanPurpose"));
        form.setLoanAmountRecommended(rs.getString("LoanAmountRecommended"));
        form.setLoanAmountSanctioned(rs.getString("LoanAmountSanctioned"));
        form.setInstalmentAmount(rs.getString("InstalmentAmount"));
        form.setNoOfInstalments(rs.getString("NoOfInstalments"));
        form.setLiveStock(rs.getString("LiveStock"));
        form.setAgrlImplements(rs.getString("AgrlImplements"));
        form.setVehicles(rs.getString("Vehicles"));
        form.setOtherAssets(rs.getString("OtherAssets"));
        form.setLoanAvailedSource(rs.getString("LoanAvailedSource"));
        form.setLoanAvailedPurpose(rs.getString("LoanAvailedPurpose"));
        form.setLoanAvailedAmountBorrowed(rs.getString("LoanAvailedAmountBorrowed"));
        form.setLoanAvailedAmountDue(rs.getString("LoanAvailedAmountDue"));
        form.setF1Name(rs.getString("F1Name"));
        form.setF1Relationship(rs.getString("F1Relationship"));
        form.setF1Sex(rs.getString("F1Sex"));
        form.setF1Age(rs.getString("F1Age"));
        form.setF1Occupation(rs.getString("F1Occupation"));
        form.setF1Education(rs.getString("F1Education"));
        form.setF2Name(rs.getString("F2Name"));
        form.setF2Relationship(rs.getString("F2Relationship"));
        form.setF2Sex(rs.getString("F2Sex"));
        form.setF2Age(rs.getString("F2Age"));
        form.setF2Occupation(rs.getString("F2Occupation"));
        form.setF2Education(rs.getString("F2Education"));
        form.setF3Name(rs.getString("F3Name"));
        form.setF3Relationship(rs.getString("F3Relationship"));
        form.setF3Sex(rs.getString("F3Sex"));
        form.setF3Age(rs.getString("F3Age"));
        form.setF3Occupation(rs.getString("F3Occupation"));
        form.setF3Education(rs.getString("F3Education"));
        form.setNomineeName2(rs.getString("NomineeName"));
        form.setNomineeRelationship2(rs.getString("NomineeRelationship"));
        form.setNomineeAge2(rs.getString("NomineeAge"));
        form.setNomineeAddress2(rs.getString("NomineeAddress"));
        form.setFinancialAssistanceSoughtforActivity(rs.getString("FinancialAssistanceSoughtforActivity"));
        form.setFinancialAssistanceSoughtforLoanRequired(rs.getString("FinancialAssistanceSoughtforLoanRequired"));
//        form.setCreatedDatetime(rs.getString("CreatedDatetime"));
        form.setUpdatedDatetime(rs.getString("UpdatedDatetime"));
        form.setbCVerificationStatus(rs.getString("BCVerificationStatus"));
        form.setbCRemarks(rs.getString("BCRemarks"));
        form.setbCUpdatedDatetime(rs.getString("BCUpdatedDatetime"));
        form.setfXVerificationStatus(rs.getString("FXVerificationStatus"));
        form.setfXRemarks(rs.getString("FXRemarks"));
        form.setFxUpdatedDatetime(rs.getString("FxUpdatedDatetime"));
        form.setfXAppraisalVerificationStatus(rs.getString("FXAppraisalVerificationStatus"));
        form.setFxAppraisalUpdatedDatetime(rs.getString("FxAppraisalUpdatedDatetime"));
        form.settEVerificationStatus(rs.getString("TEVerificationStatus"));
        form.settERemarks(rs.getString("TERemarks"));
        form.settEUpdatedDatetime(rs.getString("TEUpdatedDatetime"));
        form.setuHVerificationStatus(rs.getString("UHVerificationStatus"));
        form.setuHRemarks(rs.getString("UHRemarks"));
        form.setuHUpdatedDatetime(rs.getString("UHUpdatedDatetime"));
        form.setHOLCVerificationStatus(rs.getString("HOLCVerificationStatus"));
        form.setHOLCUpdatedDatetime(rs.getString("HOLCUpdatedDatetime"));
        form.setBankVerificationStatus(rs.getString("BankVerificationStatus"));
        form.setBankRemarks(rs.getString("BankRemarks"));
        form.setBankUpdatedDatetime(rs.getString("BankUpdatedDatetime"));
        form.setRemarks(rs.getString("Remarks"));
        form.setInterestRate(rs.getString("InterestRate"));

        form.setSubsectorCode(rs.getString("SubSector_CODE"));
        form.setActivityCode(rs.getString("Activity_CODE"));
        form.setFreeCode(rs.getString("Free_CODE"));
        form.setCollateralCode(rs.getString("Collateral_Code"));
        form.setCollateralGroup(rs.getString("Collateral_Group"));
        form.setCollateralClass(rs.getString("Collateral_Class"));


        form.setInterestRateSanctioned(rs.getString("InterestRateSanctioned"));
        form.setSavingACInfo(rs.getString("SavingACInfo"));
        form.setSolID_CODE(rs.getString("SolID_CODE"));

        form.setIndustryTypeCode(rs.getString("IndustryType_CODE"));
        
        form.setHouseLoc_Latitude(rs.getString("HouseLoc_Latitude"));
        form.setHouseLoc_Longitude(rs.getString("HouseLoc_Longitude"));
        form.setBusinessLoc_Latitude(rs.getString("BusinessLoc_Latitude"));
        form.setBusinessLoc_Longitude(rs.getString("BusinessLoc_Longitude"));
        form.setEkyc_ApplicantPhoto(rs.getString("Ekyc_ApplicantPhoto"));
        
        return true;
    }
}
