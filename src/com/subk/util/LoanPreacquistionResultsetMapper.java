/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.LoanPreacquisitionForm;
import java.sql.ResultSet;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class LoanPreacquistionResultsetMapper {
    Logger logger = Logger.getLogger(LoanPreacquistionResultsetMapper.class);
    public boolean mapResultset(LoanPreacquisitionForm form, ResultSet rs) throws Exception {

        form.setApplicationId(rs.getLong("ApplicationId"));
        form.setApplicantName(rs.getString("ApplicantName"));
        form.setCibilScore(rs.getString("Cibil"));
        form.setCibilId(rs.getString("CibilId"));
        form.setSubkLoanPurpose(rs.getString("SubkLoanPurpose"));
        form.setGroupName(rs.getString("GroupName"));
        form.setGroupLeaderName(rs.getString("GroupLeaderName"));
        form.setbCO_ID(rs.getString("BCO_ID"));
        form.setbCO_NAME(rs.getString("BCO_NAME"));
        form.setCus_Address(rs.getString("Address"));
        form.setCus_MobileNo(rs.getString("MobileNo"));
        form.setCustomer_Occupation(rs.getString("Occupation"));
        form.setiDProof(rs.getString("IDProof"));
        form.setiDProofValue(rs.getString("IDProofValue"));
        form.setAddressProof(rs.getString("AddressProof"));
        form.setAddressProofValue(rs.getString("AddressProofValue"));
        form.setCoverageUnderPMSBYorPMJJBY(rs.getString("CoverageUnderPMSBYorPMJJBY"));
        form.setValidityPeriodPMSBYorPMJJBY(rs.getString("ValidityPeriodPMSBYorPMJJBY"));
        form.setAnnual_Income(rs.getString("AnnualIncome"));
        form.setFamilyMembersOccupation(rs.getString("FamilyMembersOccupation"));
        form.setFamilyMembersYearlyIncome(rs.getString("FamilyMembersYearlyIncome"));
        /*form.setFamilySustenance(rs.getString("FamilySustenance"));
        form.setMobileCharges(rs.getString("MobileCharges"));
        form.setInternetCharges(rs.getString("InternetCharges"));
        form.setTelevisionCharges(rs.getString("TelevisionCharges"));
        form.setFuelCharges(rs.getString("FuelCharges"));
        form.setElectricityBill(rs.getString("ElectricityBill"));
        form.setStudyExpenses(rs.getString("StudyExpenses"));
        form.setMunicipalityTax(rs.getString("MunicipalityTax"));
        form.setMiscellaneousExpenses(rs.getString("MiscellaneousExpenses"));*/ // commented by Suresh
        form.setRunningSince(rs.getString("RunningSince")); //added by Suresh
        form.setYearsOfExperience(rs.getString("YearsOfExperience")); //added by Suresh
        form.setYearlySurplus(rs.getString("YearlySurplus"));
        form.setAvgWeeklySurplus(rs.getString("AvgWeeklySurplus"));
        form.setLoanAmount(rs.getString("LoanAmount"));
        form.setIsFirstTimeLoanorTakeover(rs.getString("IsFirstTimeLoanorTakeover"));
        form.setPresentFinancierforTakeoverLoan(rs.getString("PresentFinancierforTakeoverLoan"));
        form.setProposedRepaymentPeriodforTakeoverLoan(rs.getString("ProposedRepaymentPeriodforTakeoverLoan"));
        form.setEquatedWeeklyInstalment(rs.getString("EquatedWeeklyInstalment"));
        form.setbCRemarks(rs.getString("BCRemarks"));
        form.setbCRecommendation(rs.getString("BCRecommendation"));
        form.setBankOfficialRemarks(rs.getString("BankOfficialRemarks"));
        form.setCreatedDatetime(rs.getString("CreatedDatetime"));
        form.setUpdatedDatetime(rs.getString("UpdatedDatetime"));
        form.setRemakrs(rs.getString("Remakrs"));
        form.setLoanACNomineeDetails(rs.getString("LoanACNomineeDetails"));
        form.setTotalYearlyFamilyIncome(rs.getString("TotalYearlyFamilyIncome"));
        form.setFamilyExpenditure(rs.getString("FamilyExpenditure"));
        //form.setInsurancePremium(rs.getString("InsurancePremium")); //Commented by suresh
        form.setGender(rs.getString("Gender"));
//        form.setCus_Address(rs.getString("Address"));
//        form.setCus_MobileNo(rs.getString("MobileNo"));
        
        logger.info("RS2 Address:" + form.getCus_Address());
        logger.info("RS2 MobileNo:" + form.getCus_MobileNo());
        logger.info("RS2 Gender:" + form.getGender());


        return true;
    }
}
