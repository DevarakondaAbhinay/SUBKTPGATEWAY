/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.AppraisalCreditScore;
import com.subk.form.FXAppraisalForm;
import com.subk.form.FXAppraisalPlusForm;
import com.subk.form.LoanAccountOpenstatus;
import com.subk.form.LoanOriginationForm;
import com.subk.form.SavingACProfileForm;
import com.subk.util.AccountopenstatusResultsetMapper;
import com.subk.util.CusProfileResultsetMapper;
import com.subk.util.LoanPreacquistionResultsetMapper;
import com.subk.util.LoanoriginationResultsetMapper;
import com.subk.util.MyException;
import com.subk.util.SavingAccountProfileResultsetMapper;
import com.subk.util.UBILoanConstants;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanReportsDao extends TransactionDao {

//    private final String COLUMNS = "p.ApplicationId,ApplicantName,GroupName,GroupLeaderName,BCO_ID,BCO_NAME,Address,MobileNo,Occupation,IDProof,IDProofValue,AddressProof,AddressProofValue,CoverageUnderPMSBYorPMJJBY,ValidityPeriodPMSBYorPMJJBY,AnnualIncome,FamilyMembersOccupation,FamilyMembersYearlyIncome,FamilySustenance,MobileCharges,InternetCharges,TelevisionCharges,FuelCharges,ElectricityBill,StudyExpenses,MunicipalityTax,MiscellaneousExpenses,YearlySurplus,AvgWeeklySurplus,LoanAmount,IsFirstTimeLoanorTakeover,PresentFinancierforTakeoverLoan,ProposedRepaymentPeriodforTakeoverLoan,EquatedWeeklyInstalment,o.BCRemarks,BCRecommendation,BankOfficialRemarks,CreatedDatetime,o.UpdatedDatetime,Remakrs,LoanAcNo,LoanBranch,ApplicationStatus,SavingAccountNo,BankCustomerId,SubkId,DOB,Age,Village,LoanPurpose,LoanAmountRecommended,LoanAmountSanctioned,InstalmentAmount,NoOfInstalments,LiveStock,AgrlImplements,Vehicles,OtherAssets,LoanAvailedSource,LoanAvailedPurpose,LoanAvailedAmountBorrowed,LoanAvailedAmountDue,F1Name,F1Relationship,F1Sex,F1Age,F1Occupation,F1Education,F2Name,F2Relationship,F2Sex,F2Age,F2Occupation,F2Education,F3Name,F3Relationship,F3Sex,F3Age,F3Occupation,F3Education,NomineeName,NomineeRelationship,NomineeAge,NomineeAddress,FinancialAssistanceSoughtforActivity,FinancialAssistanceSoughtforLoanRequired,BCVerificationStatus,BCUpdatedDatetime,FXVerificationStatus,FXRemarks,FxUpdatedDatetime,TEVerificationStatus,TERemarks,TEUpdatedDatetime,UHVerificationStatus,UHRemarks,UHUpdatedDatetime,BankVerificationStatus,BankRemarks,BankUpdatedDatetime,Remarks,LoanACNomineeDetails,TotalYearlyFamilyIncome,FamilyExpenditure,InsurancePremium";
//    private final String COLUMNS = "p.ApplicationId,ApplicantName,GroupName,GroupLeaderName,BCO_ID,BCO_NAME,Address,MobileNo,Occupation,IDProof,IDProofValue,AddressProof,AddressProofValue,CoverageUnderPMSBYorPMJJBY,ValidityPeriodPMSBYorPMJJBY,AnnualIncome,FamilyMembersOccupation,FamilyMembersYearlyIncome,FamilySustenance,MobileCharges,InternetCharges,TelevisionCharges,FuelCharges,ElectricityBill,StudyExpenses,MunicipalityTax,MiscellaneousExpenses,YearlySurplus,AvgWeeklySurplus,LoanAmount,IsFirstTimeLoanorTakeover,PresentFinancierforTakeoverLoan,ProposedRepaymentPeriodforTakeoverLoan,EquatedWeeklyInstalment,o.BCRemarks,BCRecommendation,BankOfficialRemarks,CreatedDatetime,Remakrs,GroupId,InsurancePremium,FamilyExpenditure,TotalYearlyFamilyIncome,LoanACNomineeDetails,Gender,LoanAcNo,LoanBranch,ApplicationStatus,SavingAccountNo,BankCustomerId,SubkId,DOB,Age,Village,LoanPurpose,LoanAmountRecommended,LoanAmountSanctioned,InstalmentAmount,NoOfInstalments,LiveStock,AgrlImplements,Vehicles,OtherAssets,LoanAvailedSource,LoanAvailedPurpose,LoanAvailedAmountBorrowed,LoanAvailedAmountDue,F1Name,F1Relationship,F1Sex,F1Age,F1Occupation,F1Education,F2Name,F2Relationship,F2Sex,F2Age,F2Occupation,F2Education,F3Name,F3Relationship,F3Sex,F3Age,F3Occupation,F3Education,NomineeName,NomineeRelationship,NomineeAge,NomineeAddress,FinancialAssistanceSoughtforActivity,FinancialAssistanceSoughtforLoanRequired,UpdatedDatetime,BCVerificationStatus,BCUpdatedDatetime,FXVerificationStatus,FXRemarks,FxUpdatedDatetime,TEVerificationStatus,TERemarks,TEUpdatedDatetime,UHVerificationStatus,UHRemarks,UHUpdatedDatetime,BankVerificationStatus,BankRemarks,BankUpdatedDatetime,Remarks,SubSector_CODE,Activity_CODE,Free_CODE,Collateral_Code,Collateral_Group,Collateral_Class,AccountOpenStatus,InterestRate,Scheme_CODE,Gender,Address,MobileNo,InterestRateSanctioned,SavingACInfo,SolID_CODE,IndustryType_CODE"; //commented by Suresh
    private final String COLUMNS = "p.ApplicationId,ApplicantName,Cibil,CibilId,SubkLoanPurpose,GroupName,GroupLeaderName,BCO_ID,BCO_NAME,Address,MobileNo,Occupation,IDProof,p.IDProofValue,AddressProof,p.AddressProofValue,CoverageUnderPMSBYorPMJJBY,ValidityPeriodPMSBYorPMJJBY,AnnualIncome,FamilyMembersOccupation,FamilyMembersYearlyIncome,YearlySurplus,AvgWeeklySurplus,LoanAmount,IsFirstTimeLoanorTakeover,PresentFinancierforTakeoverLoan,ProposedRepaymentPeriodforTakeoverLoan,EquatedWeeklyInstalment,RunningSince,YearsOfExperience,o.BCRemarks,BCRecommendation,BankOfficialRemarks,CreatedDatetime,Remakrs,GroupId,FamilyExpenditure,TotalYearlyFamilyIncome,LoanACNomineeDetails,Gender,LoanAcNo,LoanBranch,ApplicationStatus,SavingAccountNo,BankCustomerId,SubkId,DOB,Age,Village,o.LoanPurpose,LoanAmountRecommended,LoanAmountSanctioned,InstalmentAmount,NoOfInstalments,LiveStock,AgrlImplements,Vehicles,OtherAssets,LoanAvailedSource,LoanAvailedPurpose,LoanAvailedAmountBorrowed,LoanAvailedAmountDue,F1Name,F1Relationship,F1Sex,F1Age,F1Occupation,F1Education,F2Name,F2Relationship,F2Sex,F2Age,F2Occupation,F2Education,F3Name,F3Relationship,F3Sex,F3Age,F3Occupation,F3Education,NomineeName,NomineeRelationship,NomineeAge,NomineeAddress,FinancialAssistanceSoughtforActivity,FinancialAssistanceSoughtforLoanRequired,UpdatedDatetime,BCVerificationStatus,BCUpdatedDatetime,FXVerificationStatus,FXRemarks,FxUpdatedDatetime,TEVerificationStatus,TERemarks,TEUpdatedDatetime,UHVerificationStatus,UHRemarks,UHUpdatedDatetime,BankVerificationStatus,BankRemarks,BankUpdatedDatetime,Remarks,SubSector_CODE,Activity_CODE,Free_CODE,Collateral_Code,Collateral_Group,Collateral_Class,AccountOpenStatus,InterestRate,Scheme_CODE,Gender,Address,MobileNo,InterestRateSanctioned,SavingACInfo,SolID_CODE,IndustryType_CODE,FXAppraisalVerificationStatus,FxAppraisalUpdatedDatetime,product_code,HOLCVerificationStatus,HOLCUpdatedDatetime,o.HouseLoc_Latitude,o.HouseLoc_Longitude,o.BusinessLoc_Latitude,o.BusinessLoc_Longitude,o.Ekyc_ApplicantPhoto"; //added by Suresh
    private final String CREDITSCORE_COLUMNS = "o.Age, p.YearsOfExperience, p.RunningSince,f.CreditBeureau_History,f.House_Ownership,f.Owned_Details,f.ResidingIn_CurrentHouse_Since,f.BankingTransactions,f.Latest_House_Electricity_Payment,f.Latest_Shop_Electricity_Payment,f.BusinessSector,f.BusinessPremise_Ownership,f.IfRented_Since_HowManyYears,f.BusinessLocation,f.Level_Of_Formalisation,f.Business_ManagedBy,f.LoanPurpose,f.Monthly_Main_BusinessSales,f.Monthly_Other_BusinessSales1,f.Monthly_Other_BusinessSales2,f.Monthly_Household_Income,f.Monthly_InputCost_For_MainBusinessExpenditure,f.Monthly_InputCost_For_OtherBusinessExpenditure,f.Monthly_BusinessExpenditure_Salaries,f.Monthly_BusinessExpenditure_Rent,f.Monthly_BusinessExpenditure_Utilities,f.Monthly_BusinessExpenditure_Electricity,f.Monthly_BusinessExpenditure_Water,f.Monthly_BusinessExpenditure_Telephone,f.Monthly_BusinessExpenditure_Internet,f.Monthly_BusinessExpenditure_Cable,f.Monthly_BusinessExpenditure_Transportation,f.Monthly_BusinessExpenditure_ShopInsurance,f.Monthly_BusinessExpenditure_Tax,f.Monthly_BusinessExpenditure_Maintenance,f.Monthly_BusinessExpenditure_LoanRepayments,f.Monthly_BusinessExpenditure_OtherExpenses,f.Monthly_HouseholdExpenses_Goods,f.Monthly_HouseholdExpenses_Rent,f.Monthly_HouseholdExpenses_AvgMedicine,f.Monthly_HouseholdExpenses_Education,f.Monthly_HouseholdExpenses_Electricity,f.Monthly_HouseholdExpenses_Water,f.Monthly_HouseholdExpenses_Cable,f.Monthly_HouseholdExpenses_Communication,f.Monthly_HouseholdExpenses_Transportation,f.Monthly_HouseholdExpenses_HealthInsurance,f.Monthly_HouseholdExpenses_LifeInsurance,f.Monthly_HouseholdExpenses_AccidentInsurance,f.Monthly_HouseholdExpenses_Savings,f.Monthly_HouseholdExpenses_FinanSupportToRelatives,f.Monthly_HouseholdExpenses_LoanRepayments,f.Monthly_HouseholdExpenses_Other,f.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR,p.Equatedweeklyinstalment,f.FX_Recommended_LoanAmount,f.FX_Recommended_InstalmentAmount,f.AlternateIncome";//added by Suresh

    public int getPendingAtSuperiorApplicationsCount(List<String> bcoIds, String status, String designation) {
        int count = 0;
        logger.info("Bco list:" + bcoIds);
        String bcos = "(";

        String query = "select count(*)Count from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + status + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.BC)) {
            query += " and BCVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and FXVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
            query += " and TEVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
            query += " and UHVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
            query += " and BankVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else {
            reason = "Invalid staff designation";
            return -1;
        }
        logger.info(query);
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                count = rs.getInt("Count");
            }
        } catch (Exception e) {
            logger.error("error in get" + status + "Loans:" + MyException.getExceptionLog(e));
            reason = "Error: PendingAtSuperior LoansCount Unable To Process";
            return -1;
        }
        return count;
    }

    public List<LoanOriginationForm> getPendingAtSuperiorApplications(List<String> bcoIds, String designation) {

        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.BC)) {
            query += " and BCVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and FXVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
            query += " and TEVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
            query += " and UHVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
            query += " and BankVerificationStatus ='" + UBILoanConstants.APPROVED + "' ";
        } else {
            reason = "Invalid staff designation";
            return null;
        }

        logger.info(query);
        LoanOriginationForm originationForm = null;
        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);

                if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                    if (originationForm.gettEVerificationStatus() == null) {
                        originationForm.settEVerificationStatus(UBILoanConstants.PENDING);
                    }
                    /*else if (originationForm.getuHVerificationStatus() == null) {
                        originationForm.setuHVerificationStatus(UBILoanConstants.PENDING);
                    } else if (originationForm.getBankVerificationStatus() == null) {
                        originationForm.setBankVerificationStatus(UBILoanConstants.PENDING);
                    }*/
                } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                    if (originationForm.getuHVerificationStatus() == null) {
                        originationForm.setuHVerificationStatus(UBILoanConstants.PENDING);
                    }
                    /*else if (originationForm.getBankVerificationStatus() == null) {
                        originationForm.setBankVerificationStatus(UBILoanConstants.PENDING);
                    }*/
                } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                    if (originationForm.getBankVerificationStatus() == null) {
                        originationForm.setBankVerificationStatus(UBILoanConstants.PENDING);
                    }
                }

                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            logger.error("error in getInprocessLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public List<LoanOriginationForm> getPendingAtSubordinateApplications(List<String> bcoIds, String designation) {

        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.BC)) {
//            query += " and BCVerificationStatus ='" + UBILoanConstants.APPROVED + "' " ;
            reason = "Do not have permission to access this service";
            return null;
        } else if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
//            query += " and (FXVerificationStatus is null or FXVerificationStatus ='" + UBILoanConstants.PENDING + "' )";
            reason = "Do not have permission to access this service";
            return null;
        } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
            query += " and (FXVerificationStatus is null or FXVerificationStatus!='" + UBILoanConstants.APPROVED + "' )  and TEVerificationStatus is null ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
            query += " and (FXVerificationStatus is null or FXVerificationStatus!='" + UBILoanConstants.APPROVED + "' or  TEVerificationStatus is null or TEVerificationStatus!='" + UBILoanConstants.APPROVED + "')  and  UHVerificationStatus is null ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
            reason = "Do not have permission access this service";
            return null;
        } else {
            reason = "Invalid staff designation";
            return null;
        }

        logger.info(query);
        LoanOriginationForm originationForm = null;
        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);

                if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                    if (originationForm.getfXVerificationStatus() == null) {
                        originationForm.setfXVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                    if (originationForm.getfXVerificationStatus() == null) {
                        originationForm.setfXVerificationStatus(UBILoanConstants.PENDING);
                    } else if (originationForm.gettEVerificationStatus() == null) {
                        originationForm.settEVerificationStatus(UBILoanConstants.PENDING);
                    }
                }

                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }
            return list;
        } catch (Exception e) {
            logger.error("error in getInprocessLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public int getPendingForReviewApplicationsCount(List<String> bcoIds, String status, String designation) {
        int count = 0;

        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select count(*)Count from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + status + "' ";
        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.BC)) {
            query += " and BCVerificationStatus ='" + UBILoanConstants.PENDING + "' ";
//            reason = "Do not have permission access this service";
//            return null;
        } else if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and BCVerificationStatus ='" + UBILoanConstants.APPROVED + "' and  (FXVerificationStatus is null or FXVerificationStatus ='" + UBILoanConstants.PENDING + "')";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
            query += " and FXAppraisalVerificationStatus ='" + UBILoanConstants.APPROVED + "'  and  (TEVerificationStatus is null or TEVerificationStatus ='" + UBILoanConstants.PENDING + "') ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
            query += " and TEVerificationStatus ='" + UBILoanConstants.APPROVED + "' and (UHVerificationStatus is null or UHVerificationStatus ='" + UBILoanConstants.PENDING + "')  ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
            query += " and UHVerificationStatus ='" + UBILoanConstants.APPROVED + "' and ( BankVerificationStatus is null or BankVerificationStatus ='" + UBILoanConstants.PENDING + "' )";
        } else {
            reason = "Invalid staff designation";
            return -1;
        }

        logger.info(query);
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                count = rs.getInt("Count");
            }
        } catch (Exception e) {
            logger.error("error in get" + status + "Loans:" + MyException.getExceptionLog(e));
            reason = "Error: PENDING LoansCount Unable To Process";
            return -1;
        }
        return count;
    }

    public List<LoanOriginationForm> getPendingForReviewApplications(List<String> bcoIds, String designation) {

        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.BC)) {
            query += " and BCVerificationStatus ='" + UBILoanConstants.PENDING + "' ";
//            reason = "Do not have permission access this service";
//            return null;
        } else if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and BCVerificationStatus ='" + UBILoanConstants.APPROVED + "' and  (FXVerificationStatus is null or FXVerificationStatus ='" + UBILoanConstants.PENDING + "')";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
            query += " and FXAppraisalVerificationStatus ='" + UBILoanConstants.APPROVED + "'  and  (TEVerificationStatus is null or TEVerificationStatus ='" + UBILoanConstants.PENDING + "') ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
            query += " and TEVerificationStatus ='" + UBILoanConstants.APPROVED + "' and (UHVerificationStatus is null or UHVerificationStatus ='" + UBILoanConstants.PENDING + "')  ";
        } else if (designation.equalsIgnoreCase(UBILoanConstants.BM)) {
            query += " and UHVerificationStatus ='" + UBILoanConstants.APPROVED + "' and ( BankVerificationStatus is null or BankVerificationStatus ='" + UBILoanConstants.PENDING + "' )";
        } else {
            reason = "Invalid staff designation";
            return null;
        }
        query += " order by 1 desc";
        logger.info("Pending For Review:::::  "+query);
        LoanOriginationForm originationForm = null;
        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                    if (originationForm.getfXVerificationStatus() == null) {
                        originationForm.setfXVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                    if (originationForm.gettEVerificationStatus() == null) {
                        originationForm.settEVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                    if (originationForm.getuHVerificationStatus() == null) {
                        originationForm.setuHVerificationStatus(UBILoanConstants.PENDING);
                    }
                }

                list.add(originationForm);
                System.out.println("List::::::::::::::  "+list);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            logger.error("error in getInprocessLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public HashMap<String, String> getSubDistrictAndVillageBySubkIds(List<String> subkIds) {

        logger.info("SubkIds list:" + subkIds);
        String query = "";
        String bcos = "(";

        query = "select SubKId,CommSubDistrict,CommVillage from SavingAccountProfile";

        if (subkIds != null && subkIds.size() > 0) {
            for (int i = 0; i < subkIds.size(); i++) {
                bcos += subkIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " where SubKId in " + bcos;
        }

        logger.info(query);
        try {
            ResultSet rs = executeQuery(query);
            HashMap<String, String> map = new HashMap<String, String>();
            while (rs.next()) {
                map.put(rs.getString("SubKId"), rs.getString("CommSubDistrict") + rs.getString("CommVillage"));
            }
            if (map.isEmpty()) {
                reason = "No data found";
            }

            return map;
        } catch (Exception e) {
            logger.error("error in getSubDistrictAndVillageBySubkIds:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public List<LoanOriginationForm> getPendingForAppraisalApplications(List<String> bcoIds, String designation) {

        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ","; 
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and FXVerificationStatus ='" + UBILoanConstants.APPROVED + "' and  (FXAppraisalVerificationStatus is null or FXAppraisalVerificationStatus ='" + UBILoanConstants.PENDING + "')";
        } else {
            reason = "Invalid staff designation";
            return null;
        }

        logger.info(query);
        LoanOriginationForm originationForm = null;
        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                System.out.println("Abhiiiiiiiiiiii Preacquisition    "+preMapper);
                if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                    if (originationForm.getfXVerificationStatus() == null) {
                        originationForm.setfXVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                    if (originationForm.gettEVerificationStatus() == null) {
                        originationForm.settEVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                    if (originationForm.getuHVerificationStatus() == null) {
                        originationForm.setuHVerificationStatus(UBILoanConstants.PENDING);
                    }
                }

                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            logger.error("error in getInprocessLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public HashMap<String, String> getGroupDetailsByGroupId(String GroupId) {

        String query = "";

        query = "select * from UBIGroupProfile where GroupId='" + GroupId + "'";

        logger.info(query);
        HashMap<String, String> map = new HashMap<String, String>();
        try {
            ResultSet rs = executeQuery(query);
            while (rs.next()) {
                map.put("GroupName", rs.getString("GroupName"));
                map.put("CreatedDatetime", rs.getString("CreatedDatetime"));
            }
            if (map.isEmpty()) {
                reason = "No data found";
            }

            return map;
        } catch (Exception e) {
            logger.error("error in getGroupDetailsByGroupId:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public List<LoanOriginationForm> getGroupOfApplicationsByGroupId(List<String> bcoIds, String designation, String GroupId) {

        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' and GroupId='" + GroupId + "'";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and FXVerificationStatus ='" + UBILoanConstants.APPROVED + "' and  (FXAppraisalVerificationStatus is null or FXAppraisalVerificationStatus ='" + UBILoanConstants.PENDING + "')";
        } else {
            reason = "Invalid staff designation";
            return null;
        }

        logger.info(query);
        LoanOriginationForm originationForm = null;
        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                    if (originationForm.getfXVerificationStatus() == null) {
                        originationForm.setfXVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                    if (originationForm.gettEVerificationStatus() == null) {
                        originationForm.settEVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                    if (originationForm.getuHVerificationStatus() == null) {
                        originationForm.setuHVerificationStatus(UBILoanConstants.PENDING);
                    }
                }

                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            logger.error("error in getInprocessLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public int getPendingForAppraisalApplicationsCount(List<String> bcoIds, String designation) {
        int count = 0;
        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select count(*)Count from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and FXVerificationStatus ='" + UBILoanConstants.APPROVED + "' and  (FXAppraisalVerificationStatus is null or FXAppraisalVerificationStatus ='" + UBILoanConstants.PENDING + "')";
        } else {
            reason = "Invalid staff designation";
            return -1;
        }

        logger.info(query);
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                count = rs.getInt("Count");
            }

            return count;
        } catch (Exception e) {
            reason = "error in PendingForAppraisalApplicationsCount:";
            logger.error("error in getPendingForAppraisalApplicationsCount:" + MyException.getExceptionLog(e));
            return -1;
        }

    }

    public List<LoanOriginationForm> getCompletedAppraisalApplications(List<String> bcoIds, String designation) {

        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select " + COLUMNS + ",GuarantorName from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId join FX_Appraisal l on  p.ApplicationId=l.ApplicationId";
//where ApplicationStatus='" + UBILoanConstants.PROCESS + "'

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.FX) || designation.equalsIgnoreCase(UBILoanConstants.TE) || designation.equalsIgnoreCase(UBILoanConstants.UH)) {
            query += " and FXVerificationStatus ='" + UBILoanConstants.APPROVED + "' and  (FXAppraisalVerificationStatus ='" + UBILoanConstants.APPROVED + "') and p.applicationid in (select applicationid from fx_appraisal)";
        } else {
            reason = "Invalid staff designation";
            return null;
        }

        logger.info(query);
        LoanOriginationForm originationForm = null;
        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                originationForm.setGuarantorName(rs.getString("GuarantorName"));
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
                    if (originationForm.getfXVerificationStatus() == null) {
                        originationForm.setfXVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.TE)) {
                    if (originationForm.gettEVerificationStatus() == null) {
                        originationForm.settEVerificationStatus(UBILoanConstants.PENDING);
                    }
                } else if (designation.equalsIgnoreCase(UBILoanConstants.UH)) {
                    if (originationForm.getuHVerificationStatus() == null) {
                        originationForm.setuHVerificationStatus(UBILoanConstants.PENDING);
                    }
                }

                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            logger.error("error in getInprocessLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public int getCompletedAppraisalApplicationsCount(List<String> bcoIds, String designation) {
        int count = 0;
        logger.info("Bco list:" + bcoIds);
        String query = "";
        String bcos = "(";

        query = "select count(*)Count from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }

        if (designation.equalsIgnoreCase(UBILoanConstants.FX)) {
            query += " and FXVerificationStatus ='" + UBILoanConstants.APPROVED + "' and  (FXAppraisalVerificationStatus ='" + UBILoanConstants.APPROVED + "') and p.applicationid in (select applicationid from fx_appraisal)";
        } else {
            reason = "Invalid staff designation";
            return -1;
        }

        logger.info(query);
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                count = rs.getInt("Count");
            }

            return count;
        } catch (Exception e) {
            reason = "error in CompletedAppraisalApplicationsCount:";
            logger.error("error in getCompletedAppraisalApplicationsCount:" + MyException.getExceptionLog(e));
            return -1;
        }

    }

    public Map getAppraisalApplicationDetails(String applicationId) {
        logger.info("Getting AppraisalApplication details:" + applicationId);
        HashMap<String, String> map = new HashMap<String, String>();
        String query = "select * from FX where ApplicationID='" + applicationId + "'";
        try {
            ResultSet rs = executeQuery(query);

            if (rs.next()) {
                map.put("Date", rs.getString("Date"));
                map.put("Status", rs.getString("Status"));
                map.put("ProductCode", rs.getString("product_code"));
                map.put("Applicationid", rs.getString("Applicationid"));
                map.put("Applicantname", rs.getString("Applicantname"));
                map.put("MobileNo", rs.getString("MobileNo"));
                map.put("FX_Name", rs.getString("FX_Name"));
                map.put("UH_Name", rs.getString("UH_Name"));
                map.put("InstalmentAmount", rs.getString("InstalmentAmount"));
                map.put("LoanAmount", rs.getString("loanamount"));
                map.put("No_Of_Instalments", rs.getString("No_Of_Instalments"));
                map.put("Gender", rs.getString("Gender"));
                map.put("IDProofValue", rs.getString("IDProofValue"));
                map.put("AddressProofValue", rs.getString("AddressProofValue"));
                map.put("IDProofType", rs.getString("IDProof_Code"));
                map.put("AddressProofType", rs.getString("AddProof_code"));
                map.put("AnnualIncome", rs.getString("AnnualIncome"));
                map.put("FamilyExpenditure", rs.getString("FamilyExpenditure"));
                map.put("GroupId", rs.getString("GroupId"));
                map.put("GroupName", rs.getString("GroupName"));
                map.put("GroupLeaderName", rs.getString("GroupLeaderName"));
                return map;
            } else {
                reason = "Application details not found";
                return null;
            }
        } catch (Exception e) {
            logger.error("error in getAppraisalApplicationDetails:" + MyException.getExceptionLog(e));
            return null;
        }
    }

    public FXAppraisalForm getAppraisalApplicationDetailsById(String applicationId) {
        try {
            HashMap<String, String> fxData = (HashMap<String, String>) getAppraisalApplicationDetails(applicationId);
            if (fxData == null || fxData.isEmpty()) {
                logger.info(getReason());
                return null;
            }
            logger.info(fxData);
            HibernateDAO hDao = new HibernateDAO();
            FXAppraisalForm FxFormresponse = new FXAppraisalForm();
            List listOfForms = hDao.loadObjectsList(FXAppraisalForm.class, "ApplicationId", applicationId);
            if (!listOfForms.isEmpty()) {
                FxFormresponse = (FXAppraisalForm) listOfForms.get(listOfForms.size() - 1);
            }
            FXAppraisalPlusForm FxPlusFormresponse = new FXAppraisalPlusForm();
            List listOfPlusForms = hDao.loadObjectsList(FXAppraisalPlusForm.class, "ApplicationIdPlus", applicationId);
            if (!listOfPlusForms.isEmpty()) {
                FxPlusFormresponse = (FXAppraisalPlusForm) listOfPlusForms.get(listOfPlusForms.size() - 1);
            }
            FxPlusFormresponse.setFxAppraisalFormData(FxFormresponse);
            FxFormresponse.setApplicationDate(fxData.get("Date"));
            FxFormresponse.setApplicationId(applicationId);
            FxFormresponse.setApplicantname(fxData.get("Applicantname"));
            FxFormresponse.setMobileNo(fxData.get("MobileNo"));
            FxFormresponse.setFX_Name(fxData.get("FX_Name"));
            FxFormresponse.setUH_Name(fxData.get("UH_Name"));
            FxFormresponse.setMonthly_InstalmentAmount(fxData.get("InstalmentAmount"));
            FxFormresponse.setLoanAmount(fxData.get("LoanAmount"));
            FxFormresponse.setNo_Of_Instalments(fxData.get("No_Of_Instalments"));
            FxFormresponse.setGender(fxData.get("Gender"));
            FxFormresponse.setIDProofValue(fxData.get("IDProofValue"));
            FxFormresponse.setAddressProofValue(fxData.get("AddressProofValue"));
            FxFormresponse.setIDProofType(fxData.get("IDProofType"));
            FxFormresponse.setAddressProofType(fxData.get("AddressProofType"));
            FxFormresponse.setAnnualIncome(fxData.get("AnnualIncome"));
            FxFormresponse.setFamilyExpenditure(fxData.get("FamilyExpenditure"));
            FxFormresponse.setProductCode(fxData.get("ProductCode"));
            return FxFormresponse;
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));

            return null;
        } finally {

        }
    }

    public AppraisalCreditScore getCreditScoreForAppraisalApplication(String applicationId) {

        logger.info("Getting CreditScore AppraisalApplication details:" + applicationId);

        String query = "select " + CREDITSCORE_COLUMNS + " FROM LoanOrigination o INNER JOIN LoanPreacquisition p on o.ApplicationId = p.ApplicationId INNER JOIN FX_Appraisal f on p.ApplicationId = f.ApplicationId where o.ApplicationId='" + applicationId + "' ";

        logger.info(query);
        AppraisalCreditScore score = null;
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                score = new AppraisalCreditScore();

                score.setAge_Of_Barrower(rs.getInt("Age"));
                if (rs.getString("YearsOfExperience") != null && !"".equalsIgnoreCase(rs.getString("YearsOfExperience"))) {
                    score.setYearsOfExperience(Integer.parseInt(rs.getString("YearsOfExperience")));
                }
                if (rs.getString("RunningSince") != null && !"".equalsIgnoreCase(rs.getString("RunningSince"))) {
                    score.setRunningSince(Integer.parseInt(rs.getString("RunningSince")));
                }
                score.setCreditBeureau_History(rs.getString("CreditBeureau_History"));
                score.setHouse_Ownership(rs.getString("House_Ownership"));
                score.setOwned_Details(rs.getString("Owned_Details"));
                if (rs.getString("ResidingIn_CurrentHouse_Since") != null && !"".equalsIgnoreCase(rs.getString("ResidingIn_CurrentHouse_Since"))) {
                    score.setResidingIn_CurrentHouse_Since(Integer.parseInt(rs.getString("ResidingIn_CurrentHouse_Since")));
                }
                score.setBankingTransactions(rs.getString("BankingTransactions"));
                score.setLatest_House_Electricity_Payment(rs.getString("Latest_House_Electricity_Payment"));
                score.setLatest_Shop_Electricity_Payment(rs.getString("Latest_Shop_Electricity_Payment"));
                score.setBusinessSector(rs.getString("BusinessSector"));
                score.setBusinessPremise_Ownership(rs.getString("BusinessPremise_Ownership"));
                if (rs.getString("IfRented_Since_HowManyYears") != null && !"".equalsIgnoreCase(rs.getString("IfRented_Since_HowManyYears"))) {
                    score.setIfRented_Since_HowManyYears(Integer.parseInt(rs.getString("IfRented_Since_HowManyYears")));
                }
                score.setBusinessLocation(rs.getString("BusinessLocation"));
                score.setLevel_Of_Formalisation(rs.getString("Level_Of_Formalisation"));
                score.setBusiness_ManagedBy(rs.getString("Business_ManagedBy"));
                score.setLoanPurpose(rs.getString("LoanPurpose"));

                int X = 0;
                if (rs.getString("Monthly_Main_BusinessSales") != null && !"".equalsIgnoreCase(rs.getString("Monthly_Main_BusinessSales"))) {
                    X += (Integer.parseInt(rs.getString("Monthly_Main_BusinessSales")));
                }
                if (rs.getString("Monthly_Other_BusinessSales1") != null && !"".equalsIgnoreCase(rs.getString("Monthly_Other_BusinessSales1"))) {
                    X += (Integer.parseInt(rs.getString("Monthly_Other_BusinessSales1")));
                }
                if (rs.getString("Monthly_Other_BusinessSales2") != null && !"".equalsIgnoreCase(rs.getString("Monthly_Other_BusinessSales2"))) {
                    X += (Integer.parseInt(rs.getString("Monthly_Other_BusinessSales2")));
                }
                if (rs.getString("Monthly_Household_Income") != null && !"".equalsIgnoreCase(rs.getString("Monthly_Household_Income"))) {
                    X += (Integer.parseInt(rs.getString("Monthly_Household_Income")));
                }
                logger.info("X=(A+C) value=" + X);

                int B = 0;
                if (rs.getString("Monthly_InputCost_For_MainBusinessExpenditure") != null && !"".equalsIgnoreCase(rs.getString("Monthly_InputCost_For_MainBusinessExpenditure"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_InputCost_For_MainBusinessExpenditure")));
                }
                if (rs.getString("Monthly_InputCost_For_OtherBusinessExpenditure") != null && !"".equalsIgnoreCase(rs.getString("Monthly_InputCost_For_OtherBusinessExpenditure"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_InputCost_For_OtherBusinessExpenditure")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Salaries") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Salaries"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Salaries")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Rent") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Rent"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Rent")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Utilities") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Utilities"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Utilities")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Electricity") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Electricity"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Electricity")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Water") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Water"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Water")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Telephone") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Telephone"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Telephone")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Internet") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Internet"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Internet")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Cable") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Cable"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Cable")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Transportation") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Transportation"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Transportation")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_ShopInsurance") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_ShopInsurance"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_ShopInsurance")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Tax") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Tax"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Tax")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_Maintenance") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_Maintenance"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_Maintenance")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_LoanRepayments") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_LoanRepayments"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_LoanRepayments")));
                }
                if (rs.getString("Monthly_BusinessExpenditure_OtherExpenses") != null && !"".equalsIgnoreCase(rs.getString("Monthly_BusinessExpenditure_OtherExpenses"))) {
                    B += (Integer.parseInt(rs.getString("Monthly_BusinessExpenditure_OtherExpenses")));
                }
                logger.info("B=" + B);

                int D = 0;
                if (rs.getString("Monthly_HouseholdExpenses_Goods") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Goods"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Goods")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Rent") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Rent"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Rent")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_AvgMedicine") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_AvgMedicine"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_AvgMedicine")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Education") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Education"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Education")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Electricity") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Electricity"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Electricity")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Water") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Water"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Water")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Cable") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Cable"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Cable")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Communication") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Communication"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Communication")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Transportation") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Transportation"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Transportation")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_HealthInsurance") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_HealthInsurance"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_HealthInsurance")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_LifeInsurance") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_LifeInsurance"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_LifeInsurance")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_AccidentInsurance") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_AccidentInsurance"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_AccidentInsurance")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Savings") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Savings"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Savings")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_FinanSupportToRelatives") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_FinanSupportToRelatives"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_FinanSupportToRelatives")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_LoanRepayments") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_LoanRepayments"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_LoanRepayments")));
                }
                if (rs.getString("Monthly_HouseholdExpenses_Other") != null && !"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_Other"))) {
                    D += (Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_Other")));
                }
//                if(rs.getString("Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR")!=null&&!"".equalsIgnoreCase(rs.getString("Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR")))
//                    D+=(Integer.parseInt(rs.getString("Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR")));
                logger.info("D=" + D);

                int S = X - (B + D);
                /*if(S<=0){
                    reason = "Total Monthly Income is less As Compared to Expenses";
                    return null;
                }*/
                if (S <= 0) {
                    S = 0;
                }
                int I = 0;
                if (rs.getString("Equatedweeklyinstalment") != null && !"".equalsIgnoreCase(rs.getString("Equatedweeklyinstalment"))) {
                    I += (Integer.parseInt(rs.getString("Equatedweeklyinstalment")));
                }
                /*if(I<=0){
                    reason = "Monthly Loan Installment Amount Should not be Zero";
                    return null;
                }*/
                if (I <= 0) {
                    score.setDSCR(0);
                } else {
                    score.setDSCR(S / I);
                }
                int FX_Recommended_LoanAmount = 0;
                if (rs.getString("FX_Recommended_LoanAmount") != null && !"".equalsIgnoreCase(rs.getString("FX_Recommended_LoanAmount"))) {
                    FX_Recommended_LoanAmount += (Integer.parseInt(rs.getString("FX_Recommended_LoanAmount")));
                }
                /*if(FX_Recommended_LoanAmount<=0){
                    reason = "FX Recommended LoanAmount Should not be Zero";
                    return null;
                }*/
                if (FX_Recommended_LoanAmount <= 0) {
                    score.setTotal_Savings_Percentage(0);
                } else {
                    score.setTotal_Savings_Percentage(D / FX_Recommended_LoanAmount);
                }
                int FX_Recommended_InstalmentAmount = 0;
                if (rs.getString("FX_Recommended_InstalmentAmount") != null && !"".equalsIgnoreCase(rs.getString("FX_Recommended_InstalmentAmount"))) {
                    FX_Recommended_InstalmentAmount += (Integer.parseInt(rs.getString("FX_Recommended_InstalmentAmount")));
                }
                /*if(FX_Recommended_InstalmentAmount<=0){
                    reason = "FX Recommended InstalmentAmount Should not be Zero";
                    return null;
                }*/
                int AlternateIncome = 0;
                if (rs.getString("AlternateIncome") != null && !"".equalsIgnoreCase(rs.getString("AlternateIncome"))) {
                    AlternateIncome += (Integer.parseInt(rs.getString("AlternateIncome")));
                }
                if (FX_Recommended_InstalmentAmount <= 0) {
                    score.setAVSI(0);
                } else {
                    score.setAVSI(AlternateIncome / FX_Recommended_InstalmentAmount);
                }

            } else {
                reason = "CreditScore details not found";
            }
            return score;
        } catch (Exception e) {
            logger.error("error in getCreditScore Details:" + MyException.getExceptionLog(e));
            reason = "CreditScore details not found";
            return null;
        }
    }
//    public List<LoanOriginationForm> getInprocessLoans(List<String> bcoIds) {
//
//        logger.info("Bco list:" + bcoIds);
//        String query = "";
//        String bcos = "(";
//        if (bcoIds != null && bcoIds.size() > 0) {
//            for (int i = 0; i < bcoIds.size(); i++) {
//                bcos += bcoIds.get(i) + ",";
//            }
//            bcos = bcos.substring(0, bcos.length() - 1) + ")";
//
//            query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' and BCO_ID in " + bcos;
//        } else {
//            query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.PROCESS + "' ";
//        }
//        logger.info(query);
//        LoanOriginationForm originationForm = null;
//        try {
//            ResultSet rs = executeQuery(query);
//            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
//            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
//            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
//            while (rs.next()) {
//                originationForm = new LoanOriginationForm();
//                mapper.mapResultset(originationForm, rs);
//                preMapper.mapResultset(originationForm, rs);
//                list.add(originationForm);
//            }
//            return list;
//        } catch (Exception e) {
//            logger.error("error in getInprocessLoans:" + MyException.getExceptionLog(e));
//            return null;
//        }
//
//    }

    public int getLoansCount(List<String> bcoIds, String status) {
        int count = 0;
        logger.info("Bco list:" + bcoIds);
        String bcos = "(";

        String query = "select count(*)Count from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + status + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }
        logger.info(query);
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                count = rs.getInt("Count");
            }
        } catch (Exception e) {
            logger.error("error in get" + status + "Loans:" + MyException.getExceptionLog(e));
            reason = "Error: " + status + " LoansCount Unable To Process";
            return -1;
        }
        return count;
    }

    public List<LoanOriginationForm> getApprovedLoans(List<String> bcoIds) {

        logger.info("Bco list:" + bcoIds);
        String bcos = "(";

        String query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.APPROVED + "' ";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        }
            query +=" order by 1 desc";
        logger.info(query);
        LoanOriginationForm originationForm = null;

        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            logger.error("error in getApprovedLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public List<LoanOriginationForm> getRejectedLoans(List<String> bcoIds) {

        logger.info("Bco list:" + bcoIds);

        String bcos = "(";
        String query = "select " + COLUMNS + ",o.cmVerificationStatus,o.cmUpdatedDatetime from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.REJECTED + "' ";
        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";

            query += " and BCO_ID in " + bcos;
        } else {
        }
        query += " order by 1 desc";
        logger.info(query);
        LoanOriginationForm originationForm = null;

        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                originationForm.setCmVerificationStatus(rs.getString("cmVerificationStatus"));
                originationForm.setCmUpdatedDatetime(rs.getString("cmUpdatedDatetime"));
                 if (originationForm.getCmVerificationStatus()!=null && originationForm.getCmVerificationStatus().equalsIgnoreCase(UBILoanConstants.REJECTED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.CM);
                    originationForm.setFinalRemarks("Rejected");
                }else  if (originationForm.getfXVerificationStatus().equalsIgnoreCase(UBILoanConstants.REJECTED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.FX);
                    originationForm.setFinalRemarks(originationForm.getfXRemarks());
                } else if ((originationForm.getfXAppraisalVerificationStatus() != null) && UBILoanConstants.REJECTED.equalsIgnoreCase(originationForm.getfXAppraisalVerificationStatus())) {
                    originationForm.setFinalStatusBy(UBILoanConstants.FX);
                    originationForm.setFinalRemarks(originationForm.getfXRemarks());
                } else if (originationForm.gettEVerificationStatus().equalsIgnoreCase(UBILoanConstants.REJECTED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.TE);
                    originationForm.setFinalRemarks(originationForm.gettERemarks());
                } else if (originationForm.getuHVerificationStatus().equalsIgnoreCase(UBILoanConstants.REJECTED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.UH);
                    originationForm.setFinalRemarks(originationForm.getuHRemarks());
                } else if (originationForm.getBankVerificationStatus().equalsIgnoreCase(UBILoanConstants.REJECTED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.BM);
                    originationForm.setFinalRemarks(originationForm.getBankRemarks());
                } 
                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("error in getRejectedLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public List<LoanOriginationForm> getReturnedLoans(List<String> bcoIds) {

        logger.info("Bco list:" + bcoIds);

        String query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where ApplicationStatus='" + UBILoanConstants.RETURNED + "' ";
        String bcos = "(";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and BCO_ID in " + bcos;
        } else {
        }
        query += " order by 1 desc";
        logger.info(query);
        LoanOriginationForm originationForm = null;

        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            ArrayList<LoanOriginationForm> list = new ArrayList<LoanOriginationForm>();
            while (rs.next()) {
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                if (originationForm.getfXVerificationStatus().equalsIgnoreCase(UBILoanConstants.RETURNED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.FX);
                    originationForm.setFinalRemarks(originationForm.getfXRemarks());
                } else if (originationForm.gettEVerificationStatus().equalsIgnoreCase(UBILoanConstants.RETURNED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.TE);
                    originationForm.setFinalRemarks(originationForm.gettERemarks());
                } else if (originationForm.getuHVerificationStatus().equalsIgnoreCase(UBILoanConstants.RETURNED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.UH);
                    originationForm.setFinalRemarks(originationForm.getuHRemarks());
                }else if (originationForm.getHOLCVerificationStatus().equalsIgnoreCase(UBILoanConstants.RETURNED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.HOLC);
                    originationForm.setFinalRemarks(originationForm.getHOLCVerificationStatus());
                } else if (originationForm.getBankVerificationStatus().equalsIgnoreCase(UBILoanConstants.RETURNED)) {
                    originationForm.setFinalStatusBy(UBILoanConstants.BM);
                    originationForm.setFinalRemarks(originationForm.getBankRemarks());
                }
                list.add(originationForm);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }

            return list;
        } catch (Exception e) {
            logger.error("error in getReturnedLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public LoanOriginationForm getApplicationDetails(long applicationId) {

        logger.info("Getting loan details:" + applicationId);

        String query = "select " + COLUMNS + " from LoanPreacquisition p join LoanOrigination o on  p.ApplicationId=o.ApplicationId where p.ApplicationId='" + applicationId + "' ";

        logger.info(query);
        LoanOriginationForm originationForm = null;
        HibernateDAO hDao = null;
        BCOProfileDao bcoProfileDao = null;
        try {
            ResultSet rs = executeQuery(query);
            LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
            LoanPreacquistionResultsetMapper preMapper = new LoanPreacquistionResultsetMapper();
            String subkId = null;
            boolean flag = false;
            if (rs.next()) {
                String HouseLoc_Latitude = rs.getString("HouseLoc_Latitude");
                String HouseLoc_Longitude = rs.getString("HouseLoc_Longitude");
                String BusinessLoc_Latitude = rs.getString("BusinessLoc_Latitude");
                String BusinessLoc_Longitude = rs.getString("BusinessLoc_Longitude");
                String address = rs.getString("Address");
                String mobile = rs.getString("MobileNo");
                String gender = rs.getString("Gender");
                originationForm = new LoanOriginationForm();
                mapper.mapResultset(originationForm, rs);
                preMapper.mapResultset(originationForm, rs);
                subkId = originationForm.getSubkId();
                logger.info("Customer subk Id:" + subkId);
                if (subkId != null) {
                    flag = getSubKIdDetails(originationForm, subkId);
                }
                logger.info("SubkId details get flag:" + flag);

                bcoProfileDao = new BCOProfileDao();
                String branchId = bcoProfileDao.getBranchId(originationForm.getBcoID());
                logger.info("SolId:" + branchId);
                originationForm.setSolID_CODE(branchId);
                originationForm.setGender(gender);
                originationForm.setCus_Address(address);
                originationForm.setCus_MobileNo(mobile);
                originationForm.setHouseLoc_Latitude(HouseLoc_Latitude);
                originationForm.setHouseLoc_Longitude(HouseLoc_Longitude);
                originationForm.setBusinessLoc_Latitude(BusinessLoc_Latitude);
                originationForm.setBusinessLoc_Longitude(BusinessLoc_Longitude);
                System.out.println("Ekyc_ApplicantPhoto::::::::   "+originationForm.getEkyc_ApplicantPhoto());
            } else {
                reason = "Application details not found";
            }
            logger.info("Finall Address:" + originationForm.getCus_Address());
            logger.info("Finall MobileNo:" + originationForm.getCus_MobileNo());
            logger.info("Finall Gender:" + originationForm.getGender());
            return originationForm;
        } catch (Exception e) {
            logger.error("error in getLoanDetails:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public LoanOriginationForm getCommunicationAddressDetails(long applicationId) {

        logger.info("Getting CommunicationAddress details:" + applicationId);

        String query = "select SubkId from LoanOrigination where ApplicationId='" + applicationId + "' ";

        logger.info(query);
        LoanOriginationForm originationForm = null;
        HibernateDAO hDao = null;
        BCOProfileDao bcoProfileDao = null;
        try {
            ResultSet rs = executeQuery(query);
            String subkId = null;

            if (rs.next()) {
                subkId = rs.getString("SubkId");
                originationForm = new LoanOriginationForm();
                originationForm.setSubkId(subkId);
                logger.info("Customer subk Id:" + subkId);
                if (subkId != null) {
                    query = "select * from Cus_Profile c join SavingAccountProfile s  on c.Cus_MobileNo=s.SubKId where SubKId='" + subkId + "' ";
                    logger.info(query);
                    rs = executeQuery(query);
                    if (rs.next()) {
                        originationForm.setComm_HouseNoName(rs.getString("Comm_HouseNoName"));
                        originationForm.setComm_StreetNoName(rs.getString("Comm_StreetNoName"));
                        originationForm.setComm_LandMark(rs.getString("Comm_LandMark"));
                        originationForm.setComm_State_CODE(rs.getString("Comm_State_CODE"));
                        originationForm.setComm_District(rs.getString("Comm_District"));
                        originationForm.setCommSubDistrict(rs.getString("CommSubDistrict"));
                        originationForm.setCommvillage(rs.getString("CommVillage"));
                        originationForm.setComm_City_CODE(rs.getString("Comm_City_CODE"));
                        originationForm.setComm_Telephone(rs.getString("Comm_Telephone"));
                        originationForm.setComm_Pincode(rs.getString("Comm_Pincode"));
                        originationForm.setpANGIRNo(rs.getString("PANGIRNo"));
                        originationForm.setFatherHusbandGuardianName(rs.getString("FatherHusbandGuardianName"));
                        //permanent Address
                        originationForm.setPerm_HouseNoName(rs.getString("Permanent_HouseNoName"));
                        originationForm.setPerm_StreetNoName(rs.getString("Permanent_StreetNoName"));
                        originationForm.setPerm_LandMark(rs.getString("Permanent_LandMark"));
                        originationForm.setPermanent_State_CODE(rs.getString("Permanent_State_CODE"));
                        originationForm.setPerm_District(rs.getString("Permanent_District"));
                        originationForm.setPermSubDistrict(rs.getString("permSubDistrict"));
                        originationForm.setPermVillage(rs.getString("Permvillage"));
                        originationForm.setPermanent_City_CODE(rs.getString("Permanent_City_CODE"));
                        originationForm.setPermanent_Pincode(rs.getString("Permanent_Pincode"));
                        originationForm.setPermTelephone(rs.getString("Permanent_Telephone"));
                        return originationForm;
                    } else {
                        reason = "SavingAccountProfile not found";
                        return null;
                    }
                }
            } else {
                reason = "Application details not found";
            }
            return originationForm;
        } catch (Exception e) {
            logger.error("error in getCommunicationAddressDetails:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public boolean getSubKIdDetails(SavingACProfileForm form, String subkId) {

        logger.info("Getting SubKid details:" + subkId);
        String query = "select * from Cus_Profile c join SavingAccountProfile s  on c.Cus_MobileNo=s.SubKId where SubKId='" + subkId + "' ";
        logger.info(query);
        try {
            ResultSet rs = executeQuery(query);
            CusProfileResultsetMapper cusMapper = new CusProfileResultsetMapper();
            SavingAccountProfileResultsetMapper savingMapper = new SavingAccountProfileResultsetMapper();
            if (rs.next()) {

                cusMapper.mapResultset(form, rs);
                savingMapper.mapResultset(form, rs);
                return true;
            } else {
                reason = "SubkId not found";
                return false;
            }

        } catch (Exception e) {
            logger.error("error in getSubKIdDetails:" + MyException.getExceptionLog(e));
            e.printStackTrace();
            reason = "Unable to get details";
            return false;
        }

    }

    public List<LoanAccountOpenstatus> getApplicantsAccountStatus(List<String> bcoIds) {

        logger.info("Bco list:" + bcoIds);
        String bcos = "(";

        String query = "select l.Applicationid,p.ApplicantName, isnull(convert(varchar(20),Convert(Date, Convert(varchar,left(l.uhupdateddatetime,8)),105)),0)as UHUpdateddatetime ,isnull(convert(varchar(20),Convert(Date, Convert(varchar,left(l.Bankupdateddatetime,8)),105)),0) as Bankupdateddatetime,isNull(l.savingAccountNo,'-') as Savingaccountno,isNull(s.AccountOpenDate,'-')as SavingAccountOpenDate,isNull(s.AccountOpenStatus,'Pending') as SavingAccountOpenStatus,isNull(s.Remarks,'-')SavingRemarks,isNUll(l.LoanAcno,'Pending')as LoanAcNo,isNUll(l.AccountOpenDate,'-') as LoanAccountOpenDate,isNull(l.AccountOpenStatus,'Pending')as LoanAccountOpenStatus,isNull(l.Remarks,'-') as LoanRemarks\n"
                + "from loanorigination l join LoanPreacquisition p  on p.ApplicationId=l.ApplicationId join SavingAccountprofile s on l.subkid=s.subkid where\n"
                + "l.ApplicationStatus='Approved'";

        if (bcoIds != null && bcoIds.size() > 0) {
            for (int i = 0; i < bcoIds.size(); i++) {
                bcos += bcoIds.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
            query += " and p.BCO_ID in " + bcos;
        }

        logger.info(query);
        //  LoanOriginationForm originationForm = null;
        LoanAccountOpenstatus accopendata = null;

        try {
            ResultSet rs = executeQuery(query);

            AccountopenstatusResultsetMapper mapper = new AccountopenstatusResultsetMapper();
            ArrayList<LoanAccountOpenstatus> list = new ArrayList<LoanAccountOpenstatus>();
            while (rs.next()) {
                accopendata = new LoanAccountOpenstatus();
                mapper.mapResultset(accopendata, rs);
                list.add(accopendata);
            }
            if (list.isEmpty()) {
                reason = "No data found";
            }
            logger.info(list);
            return list;
        } catch (Exception e) {
            logger.error("error in getApprovedLoans:" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public String getHdVerificationStatus(long applicationId) {
        String bcoId = null;
        try {
            String query = "select hdVerificationStatus  from LoanOrigination where ApplicationId='" + applicationId + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (String) map.get("hdVerificationStatus");
                return bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }

    public String getBranchNamebySolid(String solid_code) {
        logger.info("Getting solid_Code:" + solid_code);
        String branchname = "";
        String query = "select EmpName from Field_staff where EmpID='" + solid_code + "'";
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                branchname = rs.getString("EmpName");
            }
        } catch (Exception e) {
            logger.error("error in getBranchNamebySolid:" + MyException.getExceptionLog(e));
        }
        return branchname;
    }
    
    public String getSubKId(String applicationId) {
        logger.info("Getting ApplicationId:" + applicationId);
        String SubkId = "";
        String query = "select SubkId from Loanorigination where ApplicationId='" + applicationId + "'";
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                SubkId = rs.getString("SubkId");
            }
        } catch (Exception e) {
            logger.error("error in getSubKId:" + MyException.getExceptionLog(e));
        }
        return SubkId;
    }
    
    public String getClusterManagerName(String applicationId) {
        logger.info("Getting ApplicationId:" + applicationId);
        String clusterName = "";
        String query = "select CMName from (select applicationid,solid_code,cmid from (select applicationid,solid_code from LoanOrigination where applicationid="+applicationId+")a left OUTER JOIN (select unitid,cmid from unitmapping_cibil)b on a.solid_code=b.unitid)a left outer JOIN(select empid,empname as CMName from Field_Staff)b on a.cmid=b.empid";
        try {
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                clusterName = rs.getString("CMName");
            }
        } catch (Exception e) {
            logger.error("error in getClusterManagerName:" + MyException.getExceptionLog(e));
        }
        return clusterName;
    }
}
