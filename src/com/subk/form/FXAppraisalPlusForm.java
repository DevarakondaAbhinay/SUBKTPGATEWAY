/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import javax.xml.bind.annotation.XmlElement;

/**
 *
 * @author suresh
 */
public class FXAppraisalPlusForm {

     private String ApplicationIdPlus;
    //GENERAL INFORMATION
     private String NameOfTheAccount;
     private String GeneralConstitution;
     private String BookDebtOrganizationCode;
     private String OccupationActivityCode;
     private String SectorCode;
     private String FullAddressOfTheService;
     private String PhoneNumber;
     private String LandLine;
     private String DateOfRegistration;
    //Partner(1) Details
     private String Partner1Name;
     private String Partner1FatherOrHusbandName;
     private String Partner1DateOfBirth;
     private String Partner1ResidenceOwnedOrNot;
     private String Partner1PhoneNumber;
     private String Partner1Sex;
     private String Partner1PANNumber;
     private String Partner1FullAddress;
     private String Partner1NetWorth;
    //Partner(2) Details
     private String Partner2Name;
     private String Partner2FatherOrHusbandName;
     private String Partner2DateOfBirth;
     private String Partner2ResidenceOwnedOrNot;
     private String Partner2PhoneNumber;
     private String Partner2Sex;
     private String Partner2PANNumber;
     private String Partner2FullAddress;
     private String Partner2NetWorth;
    //Partner(3) Details
     private String Partner3Name;
     private String Partner3FatherOrHusbandName;
     private String Partner3DateOfBirth;
     private String Partner3ResidenceOwnedOrNot;
     private String Partner3PhoneNumber;
     private String Partner3Sex;
     private String Partner3PANNumber;
     private String Partner3FullAddress;
     private String Partner3NetWorth;
    //Licence Details
     private String TradeLicenseOrShopRegistrationNo;
     private String LicenceIssuingAuthority;
     private String LicenceValidityPeriod;
    //Reference Details
     private String ReferenceName1;
     private String ReferenceMobileNo1;
     private String ReferenceName2;
     private String ReferenceMobileNo2;
    //CREDIT INFORMATION & PROPOSED REQUIREMENT
    //Term Loan (TL) 
     private String TermLoanExistingLimit;
     private String TermLoanOutStandingBalanceOnDate;
     private String TermLoanSubLimitExisting;
     private String TermLoanSubLimitProposed;
     private String TermLoanRateOfInterestExisting;
     private String TermLoanRateOfInterestProposed;
     private String TermLoanPrimarySecurityExistingValue;
     private String TermLoanPrimarySecurityProposedValue;
    //Working Capital Term Loan 
     private String WorkingCapitalTermLoanExistingLimit;
     private String WorkingCapitalTermLoanOutStandingBalanceOnDate;
     private String WorkingCapitalTermLoanSubLimitExisting;
     private String WorkingCapitalTermLoanSubLimitProposed;
     private String WorkingCapitalTermLoanRateOfInterestExisting;
     private String WorkingCapitalTermLoanRateOfInterestProposed;
     private String WorkingCapitalTermLoanPrimarySecurityExistingValue;
     private String WorkingCapitalTermLoanPrimarySecurityProposedValue;
    //Total 
     private String TotalExistingLimit;
     private String TotalOutStandingBalanceOnDate;
     private String TotalSubLimitExisting;
     private String TotalSubLimitProposed;
     private String TotalRateOfInterestExisting;
     private String TotalRateOfInterestProposed;
     private String TotalPrimarySecurityExistingValue;
     private String TotalPrimarySecurityProposedValue;
    //COMPUTATION & ANALYSIS OF FINANCIAL DATA ITEMS: (IF BALANCE SHEET, ITR FORM ETC AVAILABLE)
    //Tangible Net Worth 
     private String TangibleNetWorthBenchmarkValues;
     private String TangibleNetWorthLastYear1;
     private String TangibleNetWorthLastYear2;
     private String TangibleNetWorthCurrentYear;
     private String TangibleNetWorthProjectedNextYear1;
     private String TangibleNetWorthProjectedNextYear2;
     private String TangibleNetWorthProjectedNextYear3;
    //Term Liabilities 
     private String TermLiabilitiesBenchmarkValues;
     private String TermLiabilitiesLastYear1;
     private String TermLiabilitiesLastYear2;
     private String TermLiabilitiesCurrentYear;
     private String TermLiabilitiesProjectedNextYear1;
     private String TermLiabilitiesProjectedNextYear2;
     private String TermLiabilitiesProjectedNextYear3;
    //Net Block 
     private String NetBlockBenchmarkValues;
     private String NetBlockLastYear1;
     private String NetBlockLastYear2;
     private String NetBlockCurrentYear;
     private String NetBlockProjectedNextYear1;
     private String NetBlockProjectedNextYear2;
     private String NetBlockProjectedNextYear3;
    //Non Current Asset 
     private String NonCurrentAssetBenchmarkValues;
     private String NonCurrentAssetLastYear1;
     private String NonCurrentAssetLastYear2;
     private String NonCurrentAssetCurrentYear;
     private String NonCurrentAssetProjectedNextYear1;
     private String NonCurrentAssetProjectedNextYear2;
     private String NonCurrentAssetProjectedNextYear3;
    //Current Asset 
     private String CurrentAssetBenchmarkValues;
     private String CurrentAssetLastYear1;
     private String CurrentAssetLastYear2;
     private String CurrentAssetCurrentYear;
     private String CurrentAssetProjectedNextYear1;
     private String CurrentAssetProjectedNextYear2;
     private String CurrentAssetProjectedNextYear3;
    //Current Liabilities 
     private String CurrentLiabilitiesBenchmarkValues;
     private String CurrentLiabilitiesLastYear1;
     private String CurrentLiabilitiesLastYear2;
     private String CurrentLiabilitiesCurrentYear;
     private String CurrentLiabilitiesProjectedNextYear1;
     private String CurrentLiabilitiesProjectedNextYear2;
     private String CurrentLiabilitiesProjectedNextYear3;
    //Net Working Capital 
     private String NetWorkingCapitalBenchmarkValues;
     private String NetWorkingCapitalLastYear1;
     private String NetWorkingCapitalLastYear2;
     private String NetWorkingCapitalCurrentYear;
     private String NetWorkingCapitalProjectedNextYear1;
     private String NetWorkingCapitalProjectedNextYear2;
     private String NetWorkingCapitalProjectedNextYear3;
    //Net Sales 
     private String NetSalesBenchmarkValues;
     private String NetSalesLastYear1;
     private String NetSalesLastYear2;
     private String NetSalesCurrentYear;
     private String NetSalesProjectedNextYear1;
     private String NetSalesProjectedNextYear2;
     private String NetSalesProjectedNextYear3;
    //Profit after Tax 
     private String ProfitAfterTaxBenchmarkValues;
     private String ProfitAfterTaxLastYear1;
     private String ProfitAfterTaxLastYear2;
     private String ProfitAfterTaxCurrentYear;
     private String ProfitAfterTaxProjectedNextYear1;
     private String ProfitAfterTaxProjectedNextYear2;
     private String ProfitAfterTaxProjectedNextYear3;
    //Cash Generation 
     private String CashGenerationBenchmarkValues;
     private String CashGenerationLastYear1;
     private String CashGenerationLastYear2;
     private String CashGenerationCurrentYear;
     private String CashGenerationProjectedNextYear1;
     private String CashGenerationProjectedNextYear2;
     private String CashGenerationProjectedNextYear3;
     //Total Outstanding Liabilities
     private String TotalOutstandingLiabilitiesLastYear1;
     private String TotalOutstandingLiabilitiesLastYear2;
     private String TotalOutstandingLiabilitiesCurrentYear;
     private String TotalOutstandingLiabilitiesProjectedNextYear1;
     private String TotalOutstandingLiabilitiesProjectedNextYear2;
     private String TotalOutstandingLiabilitiesProjectedNextYear3;
    //Current Ratio 
     private String CurrentRatioBenchmarkValues;
     private String CurrentRatioLastYear1;
     private String CurrentRatioLastYear2;
     private String CurrentRatioCurrentYear;
     private String CurrentRatioProjectedNextYear1;
     private String CurrentRatioProjectedNextYear2;
     private String CurrentRatioProjectedNextYear3;
    //TOL/TNW 
     private String TOLorTNW_BenchmarkValues;
     private String TOLorTNW_LastYear1;
     private String TOLorTNW_LastYear2;
     private String TOLorTNW_CurrentYear;
     private String TOLorTNW_ProjectedNextYear1;
     private String TOLorTNW_ProjectedNextYear2;
     private String TOLorTNW_ProjectedNextYear3;
    //Fixed Asset Coverage Ratio 
     private String FixedAssetCoverageRatioBenchmarkValues;
     private String FixedAssetCoverageRatioLastYear1;
     private String FixedAssetCoverageRatioLastYear2;
     private String FixedAssetCoverageRatioCurrentYear;
     private String FixedAssetCoverageRatioProjectedNextYear1;
     private String FixedAssetCoverageRatioProjectedNextYear2;
     private String FixedAssetCoverageRatioProjectedNextYear3;
    //Comment on Financial parameters 
     private String CommentOnFinancialParametersBenchmarkValues;
     private String CommentOnFinancialParametersLastYear1;
     private String CommentOnFinancialParametersLastYear2;
     private String CommentOnFinancialParametersCurrentYear;
     private String CommentOnFinancialParametersProjectedNextYear1;
     private String CommentOnFinancialParametersProjectedNextYear2;
     private String CommentOnFinancialParametersProjectedNextYear3;
    //TERM LOAN REQUIREMENT & MEANS OF FINANCE
    //Cost of Project  (Utilization of fund)
     private String CostOfLandAndBuilding;
     private String CostOfPlantAndMachinery;
     private String CostOfOtherFixedAssets;
     private String MarginMoneyOfWorkingCapital;
     private String ProvisionForContingencies;
     private String PreoperativeExpenses;
     private String TotalCostOfProject;
    //Means of Finance (Source of fund)
     private String PromotersCapital;
     private String PromotersTermLoan;
     private String TotalMeansOfFinance;
     private String RepaymentAverageDSCR;
     private String RepaymentPeriod;
    //Projected Details
     private String NetProfit_Projected_FY1;
     private String NetProfit_Projected_FY2;
     private String NetProfit_Projected_FY3;
     private String NetProfit_Projected_FY4;
     private String NetProfit_Projected_FY5;
     private String InterestOnTermLoan_Projected_FY1;
     private String InterestOnTermLoan_Projected_FY2;
     private String InterestOnTermLoan_Projected_FY3;
     private String InterestOnTermLoan_Projected_FY4;
     private String InterestOnTermLoan_Projected_FY5;
     private String DepreciationAndPreoperative_Projected_FY1;
     private String DepreciationAndPreoperative_Projected_FY2;
     private String DepreciationAndPreoperative_Projected_FY3;
     private String DepreciationAndPreoperative_Projected_FY4;
     private String DepreciationAndPreoperative_Projected_FY5;
     private String Total_A_Projected_FY1;
     private String Total_A_Projected_FY2;
     private String Total_A_Projected_FY3;
     private String Total_A_Projected_FY4;
     private String Total_A_Projected_FY5;
     private String PaymentTowardsPrincipal_Projected_FY1;
     private String PaymentTowardsPrincipal_Projected_FY2;
     private String PaymentTowardsPrincipal_Projected_FY3;
     private String PaymentTowardsPrincipal_Projected_FY4;
     private String PaymentTowardsPrincipal_Projected_FY5;
     private String PaymentTowardsInterest_Projected_FY1;
     private String PaymentTowardsInterest_Projected_FY2;
     private String PaymentTowardsInterest_Projected_FY3;
     private String PaymentTowardsInterest_Projected_FY4;
     private String PaymentTowardsInterest_Projected_FY5;
     private String Total_B_Projected_FY1;
     private String Total_B_Projected_FY2;
     private String Total_B_Projected_FY3;
     private String Total_B_Projected_FY4;
     private String Total_B_Projected_FY5;
     private String DSCR_Projected_FY1;
     private String DSCR_Projected_FY2;
     private String DSCR_Projected_FY3;
     private String DSCR_Projected_FY4;
     private String DSCR_Projected_FY5;
     private String AverageDSCR;
     private String RepaymentObligation;
    //DOCUMENTATION 
    //Promissory Note
     private String PromissoryNote_AmountCoveredDocument;
     private String PromissoryNote_DateOfExecution;
     private String PromissoryNote_ExecutedBy;
    //Term Loan Agreement 
     private String TermLoanAgreement_AmountCoveredDocument;
     private String TermLoanAgreement_DateOfExecution;
     private String TermLoanAgreement_ExecutedBy;
    //Hyp. of Plant & Machinery 
     private String HypOfPlantAndMachinery_AmountCoveredDocument;
     private String HypOfPlantAndMachinery_DateOfExecution;
     private String HypOfPlantAndMachinery_ExecutedBy;
    //Hyp of Stock & receivable 
     private String HypOfStockAndReceivable_AmountCoveredDocument;
     private String HypOfStockAndReceivable_DateOfExecution;
     private String HypOfStockAndReceivable_ExecutedBy;
    //Personal Guarantee 
     private String PersonalGuarantee_AmountCoveredDocument;
     private String PersonalGuarantee_DateOfExecution;
     private String PersonalGuarantee_ExecutedBy;
     private String PersonalGuarantee_ReasonsOfDeficiencyIfAny;
    //Insurance 
    //Stock
     private String Stock_WhetherWthBankClause;
     private String Stock_AmountCoveredByInsurance;
     private String Stock_ValidUpto;
     private String Stock_NameOfTheCompany;
    //Plant Machinery
     private String PlantMachinery_WhetherWthBankClause;
     private String PlantMachinery_AmountCoveredByInsurance;
     private String PlantMachinery_ValidUpto;
     private String PlantMachinery_NameOfTheCompany;
    //Others
     private String Others_WhetherWthBankClause;
     private String Others_AmountCoveredByInsurance;
     private String Others_ValidUpto;
     private String Others_NameOfTheCompany;
    //Value of Connection (in case of existing customer)
     private String LastYear_CreditRelationSince;
     private String LastYear_LastReviewOn;
     private String LastYear_InterestEarned;
     private String LastYear_CommissionEarned;
     private String LastYear_ServiceChargesAndOtherIncomeEarned;
     private String CurrentYear_CreditRelationSince;
     private String CurrentYear_LastReviewOn;
     private String CurrentYear_InterestEarned;
     private String CurrentYear_CommissionEarned;
     private String CurrentYear_ServiceChargesAndOtherIncomeEarned;
    //CHECK LIST: 
     private String ProofOfIdentity;
     private String ProofOfResidence;
     private String ProofOfCaste;//Proof of SC/ST/OBC/Minority.
     private String ProofOfIdentityOrAddressOfTheBusiness;
     private String FinancialInstitution;
     private String StatementOfBankAccounts;
     private String LastTwoYearsBalanceSheets;
     private String ProjectedBalanceSheets;
     private String SalesAchieved;
     private String ProjectReport;

    @XmlElement(name = "ApplicationIdPlus")
    public String getApplicationIdPlus() {
        return ApplicationIdPlus;
    }

    public void setApplicationIdPlus(String ApplicationIdPlus) {
        this.ApplicationIdPlus = ApplicationIdPlus;
    }

    @XmlElement(name = "NameOfTheAccount")
    public String getNameOfTheAccount() {
        return NameOfTheAccount;
    }

    public void setNameOfTheAccount(String NameOfTheAccount) {
        this.NameOfTheAccount = NameOfTheAccount;
    }

    @XmlElement(name = "GeneralConstitution")
    public String getGeneralConstitution() {
        return GeneralConstitution;
    }

    public void setGeneralConstitution(String GeneralConstitution) {
        this.GeneralConstitution = GeneralConstitution;
    }

    @XmlElement(name = "BookDebtOrganizationCode")
    public String getBookDebtOrganizationCode() {
        return BookDebtOrganizationCode;
    }

    public void setBookDebtOrganizationCode(String BookDebtOrganizationCode) {
        this.BookDebtOrganizationCode = BookDebtOrganizationCode;
    }

    @XmlElement(name = "OccupationActivityCode")
    public String getOccupationActivityCode() {
        return OccupationActivityCode;
    }

    public void setOccupationActivityCode(String OccupationActivityCode) {
        this.OccupationActivityCode = OccupationActivityCode;
    }

    @XmlElement(name = "SectorCode")
    public String getSectorCode() {
        return SectorCode;
    }

    public void setSectorCode(String SectorCode) {
        this.SectorCode = SectorCode;
    }

    @XmlElement(name = "FullAddressOfTheService")
    public String getFullAddressOfTheService() {
        return FullAddressOfTheService;
    }

    public void setFullAddressOfTheService(String FullAddressOfTheService) {
        this.FullAddressOfTheService = FullAddressOfTheService;
    }

    @XmlElement(name = "PhoneNumber")
    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(String PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }

    @XmlElement(name = "LandLine")
    public String getLandLine() {
        return LandLine;
    }

    public void setLandLine(String LandLine) {
        this.LandLine = LandLine;
    }

    @XmlElement(name = "DateOfRegistration")
    public String getDateOfRegistration() {
        return DateOfRegistration;
    }

    public void setDateOfRegistration(String DateOfRegistration) {
        this.DateOfRegistration = DateOfRegistration;
    }

    @XmlElement(name = "Partner1Name")
    public String getPartner1Name() {
        return Partner1Name;
    }

    public void setPartner1Name(String Partner1Name) {
        this.Partner1Name = Partner1Name;
    }

    @XmlElement(name = "Partner1FatherOrHusbandName")
    public String getPartner1FatherOrHusbandName() {
        return Partner1FatherOrHusbandName;
    }

    public void setPartner1FatherOrHusbandName(String Partner1FatherOrHusbandName) {
        this.Partner1FatherOrHusbandName = Partner1FatherOrHusbandName;
    }

    @XmlElement(name = "Partner1DateOfBirth")
    public String getPartner1DateOfBirth() {
        return Partner1DateOfBirth;
    }

    public void setPartner1DateOfBirth(String Partner1DateOfBirth) {
        this.Partner1DateOfBirth = Partner1DateOfBirth;
    }

    @XmlElement(name = "Partner1ResidenceOwnedOrNot")
    public String getPartner1ResidenceOwnedOrNot() {
        return Partner1ResidenceOwnedOrNot;
    }

    public void setPartner1ResidenceOwnedOrNot(String Partner1ResidenceOwnedOrNot) {
        this.Partner1ResidenceOwnedOrNot = Partner1ResidenceOwnedOrNot;
    }

    @XmlElement(name = "Partner1PhoneNumber")
    public String getPartner1PhoneNumber() {
        return Partner1PhoneNumber;
    }

    public void setPartner1PhoneNumber(String Partner1PhoneNumber) {
        this.Partner1PhoneNumber = Partner1PhoneNumber;
    }

    @XmlElement(name = "Partner1Sex")
    public String getPartner1Sex() {
        return Partner1Sex;
    }

    public void setPartner1Sex(String Partner1Sex) {
        this.Partner1Sex = Partner1Sex;
    }

    @XmlElement(name = "Partner1PANNumber")
    public String getPartner1PANNumber() {
        return Partner1PANNumber;
    }

    public void setPartner1PANNumber(String Partner1PANNumber) {
        this.Partner1PANNumber = Partner1PANNumber;
    }

    @XmlElement(name = "Partner1FullAddress")
    public String getPartner1FullAddress() {
        return Partner1FullAddress;
    }

    public void setPartner1FullAddress(String Partner1FullAddress) {
        this.Partner1FullAddress = Partner1FullAddress;
    }

    @XmlElement(name = "Partner1NetWorth")
    public String getPartner1NetWorth() {
        return Partner1NetWorth;
    }

    public void setPartner1NetWorth(String Partner1NetWorth) {
        this.Partner1NetWorth = Partner1NetWorth;
    }

    @XmlElement(name = "Partner2Name")
    public String getPartner2Name() {
        return Partner2Name;
    }

    public void setPartner2Name(String Partner2Name) {
        this.Partner2Name = Partner2Name;
    }

    @XmlElement(name = "Partner2FatherOrHusbandName")
    public String getPartner2FatherOrHusbandName() {
        return Partner2FatherOrHusbandName;
    }

    public void setPartner2FatherOrHusbandName(String Partner2FatherOrHusbandName) {
        this.Partner2FatherOrHusbandName = Partner2FatherOrHusbandName;
    }

    @XmlElement(name = "Partner2DateOfBirth")
    public String getPartner2DateOfBirth() {
        return Partner2DateOfBirth;
    }

    public void setPartner2DateOfBirth(String Partner2DateOfBirth) {
        this.Partner2DateOfBirth = Partner2DateOfBirth;
    }

    @XmlElement(name = "Partner2ResidenceOwnedOrNot")
    public String getPartner2ResidenceOwnedOrNot() {
        return Partner2ResidenceOwnedOrNot;
    }

    public void setPartner2ResidenceOwnedOrNot(String Partner2ResidenceOwnedOrNot) {
        this.Partner2ResidenceOwnedOrNot = Partner2ResidenceOwnedOrNot;
    }

    @XmlElement(name = "Partner2PhoneNumber")
    public String getPartner2PhoneNumber() {
        return Partner2PhoneNumber;
    }

    public void setPartner2PhoneNumber(String Partner2PhoneNumber) {
        this.Partner2PhoneNumber = Partner2PhoneNumber;
    }

    @XmlElement(name = "Partner2Sex")
    public String getPartner2Sex() {
        return Partner2Sex;
    }

    public void setPartner2Sex(String Partner2Sex) {
        this.Partner2Sex = Partner2Sex;
    }

    @XmlElement(name = "Partner2PANNumber")
    public String getPartner2PANNumber() {
        return Partner2PANNumber;
    }

    public void setPartner2PANNumber(String Partner2PANNumber) {
        this.Partner2PANNumber = Partner2PANNumber;
    }

    @XmlElement(name = "Partner2FullAddress")
    public String getPartner2FullAddress() {
        return Partner2FullAddress;
    }

    public void setPartner2FullAddress(String Partner2FullAddress) {
        this.Partner2FullAddress = Partner2FullAddress;
    }

    @XmlElement(name = "Partner2NetWorth")
    public String getPartner2NetWorth() {
        return Partner2NetWorth;
    }

    public void setPartner2NetWorth(String Partner2NetWorth) {
        this.Partner2NetWorth = Partner2NetWorth;
    }

    @XmlElement(name = "Partner3Name")
    public String getPartner3Name() {
        return Partner3Name;
    }

    public void setPartner3Name(String Partner3Name) {
        this.Partner3Name = Partner3Name;
    }

    @XmlElement(name = "Partner3FatherOrHusbandName")
    public String getPartner3FatherOrHusbandName() {
        return Partner3FatherOrHusbandName;
    }

    public void setPartner3FatherOrHusbandName(String Partner3FatherOrHusbandName) {
        this.Partner3FatherOrHusbandName = Partner3FatherOrHusbandName;
    }

    @XmlElement(name = "Partner3DateOfBirth")
    public String getPartner3DateOfBirth() {
        return Partner3DateOfBirth;
    }

    public void setPartner3DateOfBirth(String Partner3DateOfBirth) {
        this.Partner3DateOfBirth = Partner3DateOfBirth;
    }

    @XmlElement(name = "Partner3ResidenceOwnedOrNot")
    public String getPartner3ResidenceOwnedOrNot() {
        return Partner3ResidenceOwnedOrNot;
    }

    public void setPartner3ResidenceOwnedOrNot(String Partner3ResidenceOwnedOrNot) {
        this.Partner3ResidenceOwnedOrNot = Partner3ResidenceOwnedOrNot;
    }

    @XmlElement(name = "Partner3PhoneNumber")
    public String getPartner3PhoneNumber() {
        return Partner3PhoneNumber;
    }

    public void setPartner3PhoneNumber(String Partner3PhoneNumber) {
        this.Partner3PhoneNumber = Partner3PhoneNumber;
    }

    @XmlElement(name = "Partner3Sex")
    public String getPartner3Sex() {
        return Partner3Sex;
    }

    public void setPartner3Sex(String Partner3Sex) {
        this.Partner3Sex = Partner3Sex;
    }

    @XmlElement(name = "Partner3PANNumber")
    public String getPartner3PANNumber() {
        return Partner3PANNumber;
    }

    public void setPartner3PANNumber(String Partner3PANNumber) {
        this.Partner3PANNumber = Partner3PANNumber;
    }

    @XmlElement(name = "Partner3FullAddress")
    public String getPartner3FullAddress() {
        return Partner3FullAddress;
    }

    public void setPartner3FullAddress(String Partner3FullAddress) {
        this.Partner3FullAddress = Partner3FullAddress;
    }

    @XmlElement(name = "Partner3NetWorth")
    public String getPartner3NetWorth() {
        return Partner3NetWorth;
    }

    public void setPartner3NetWorth(String Partner3NetWorth) {
        this.Partner3NetWorth = Partner3NetWorth;
    }

    @XmlElement(name = "TradeLicenseOrShopRegistrationNo")
    public String getTradeLicenseOrShopRegistrationNo() {
        return TradeLicenseOrShopRegistrationNo;
    }

    public void setTradeLicenseOrShopRegistrationNo(String TradeLicenseOrShopRegistrationNo) {
        this.TradeLicenseOrShopRegistrationNo = TradeLicenseOrShopRegistrationNo;
    }

    @XmlElement(name = "LicenceIssuingAuthority")
    public String getLicenceIssuingAuthority() {
        return LicenceIssuingAuthority;
    }

    public void setLicenceIssuingAuthority(String LicenceIssuingAuthority) {
        this.LicenceIssuingAuthority = LicenceIssuingAuthority;
    }

    @XmlElement(name = "LicenceValidityPeriod")
    public String getLicenceValidityPeriod() {
        return LicenceValidityPeriod;
    }

    public void setLicenceValidityPeriod(String LicenceValidityPeriod) {
        this.LicenceValidityPeriod = LicenceValidityPeriod;
    }

    @XmlElement(name = "ReferenceName1")
    public String getReferenceName1() {
        return ReferenceName1;
    }

    public void setReferenceName1(String ReferenceName1) {
        this.ReferenceName1 = ReferenceName1;
    }

    @XmlElement(name = "ReferenceMobileNo1")
    public String getReferenceMobileNo1() {
        return ReferenceMobileNo1;
    }

    public void setReferenceMobileNo1(String ReferenceMobileNo1) {
        this.ReferenceMobileNo1 = ReferenceMobileNo1;
    }

    @XmlElement(name = "ReferenceName2")
    public String getReferenceName2() {
        return ReferenceName2;
    }

    public void setReferenceName2(String ReferenceName2) {
        this.ReferenceName2 = ReferenceName2;
    }

    @XmlElement(name = "ReferenceMobileNo2")
    public String getReferenceMobileNo2() {
        return ReferenceMobileNo2;
    }

    public void setReferenceMobileNo2(String ReferenceMobileNo2) {
        this.ReferenceMobileNo2 = ReferenceMobileNo2;
    }

    @XmlElement(name = "TermLoanExistingLimit")
    public String getTermLoanExistingLimit() {
        return TermLoanExistingLimit;
    }

    public void setTermLoanExistingLimit(String TermLoanExistingLimit) {
        this.TermLoanExistingLimit = TermLoanExistingLimit;
    }

    @XmlElement(name = "TermLoanOutStandingBalanceOnDate")
    public String getTermLoanOutStandingBalanceOnDate() {
        return TermLoanOutStandingBalanceOnDate;
    }

    public void setTermLoanOutStandingBalanceOnDate(String TermLoanOutStandingBalanceOnDate) {
        this.TermLoanOutStandingBalanceOnDate = TermLoanOutStandingBalanceOnDate;
    }

    @XmlElement(name = "TermLoanSubLimitExisting")
    public String getTermLoanSubLimitExisting() {
        return TermLoanSubLimitExisting;
    }

    public void setTermLoanSubLimitExisting(String TermLoanSubLimitExisting) {
        this.TermLoanSubLimitExisting = TermLoanSubLimitExisting;
    }

    @XmlElement(name = "TermLoanSubLimitProposed")
    public String getTermLoanSubLimitProposed() {
        return TermLoanSubLimitProposed;
    }

    public void setTermLoanSubLimitProposed(String TermLoanSubLimitProposed) {
        this.TermLoanSubLimitProposed = TermLoanSubLimitProposed;
    }

    @XmlElement(name = "TermLoanRateOfInterestExisting")
    public String getTermLoanRateOfInterestExisting() {
        return TermLoanRateOfInterestExisting;
    }

    public void setTermLoanRateOfInterestExisting(String TermLoanRateOfInterestExisting) {
        this.TermLoanRateOfInterestExisting = TermLoanRateOfInterestExisting;
    }

    @XmlElement(name = "TermLoanRateOfInterestProposed")
    public String getTermLoanRateOfInterestProposed() {
        return TermLoanRateOfInterestProposed;
    }

    public void setTermLoanRateOfInterestProposed(String TermLoanRateOfInterestProposed) {
        this.TermLoanRateOfInterestProposed = TermLoanRateOfInterestProposed;
    }

    @XmlElement(name = "TermLoanPrimarySecurityExistingValue")
    public String getTermLoanPrimarySecurityExistingValue() {
        return TermLoanPrimarySecurityExistingValue;
    }

    public void setTermLoanPrimarySecurityExistingValue(String TermLoanPrimarySecurityExistingValue) {
        this.TermLoanPrimarySecurityExistingValue = TermLoanPrimarySecurityExistingValue;
    }

    @XmlElement(name = "TermLoanPrimarySecurityProposedValue")
    public String getTermLoanPrimarySecurityProposedValue() {
        return TermLoanPrimarySecurityProposedValue;
    }

    public void setTermLoanPrimarySecurityProposedValue(String TermLoanPrimarySecurityProposedValue) {
        this.TermLoanPrimarySecurityProposedValue = TermLoanPrimarySecurityProposedValue;
    }

    @XmlElement(name = "WorkingCapitalTermLoanExistingLimit")
    public String getWorkingCapitalTermLoanExistingLimit() {
        return WorkingCapitalTermLoanExistingLimit;
    }

    public void setWorkingCapitalTermLoanExistingLimit(String WorkingCapitalTermLoanExistingLimit) {
        this.WorkingCapitalTermLoanExistingLimit = WorkingCapitalTermLoanExistingLimit;
    }

    @XmlElement(name = "WorkingCapitalTermLoanOutStandingBalanceOnDate")
    public String getWorkingCapitalTermLoanOutStandingBalanceOnDate() {
        return WorkingCapitalTermLoanOutStandingBalanceOnDate;
    }

    public void setWorkingCapitalTermLoanOutStandingBalanceOnDate(String WorkingCapitalTermLoanOutStandingBalanceOnDate) {
        this.WorkingCapitalTermLoanOutStandingBalanceOnDate = WorkingCapitalTermLoanOutStandingBalanceOnDate;
    }

    @XmlElement(name = "WorkingCapitalTermLoanSubLimitExisting")
    public String getWorkingCapitalTermLoanSubLimitExisting() {
        return WorkingCapitalTermLoanSubLimitExisting;
    }

    public void setWorkingCapitalTermLoanSubLimitExisting(String WorkingCapitalTermLoanSubLimitExisting) {
        this.WorkingCapitalTermLoanSubLimitExisting = WorkingCapitalTermLoanSubLimitExisting;
    }

    @XmlElement(name = "WorkingCapitalTermLoanSubLimitProposed")
    public String getWorkingCapitalTermLoanSubLimitProposed() {
        return WorkingCapitalTermLoanSubLimitProposed;
    }

    public void setWorkingCapitalTermLoanSubLimitProposed(String WorkingCapitalTermLoanSubLimitProposed) {
        this.WorkingCapitalTermLoanSubLimitProposed = WorkingCapitalTermLoanSubLimitProposed;
    }

    @XmlElement(name = "WorkingCapitalTermLoanRateOfInterestExisting")
    public String getWorkingCapitalTermLoanRateOfInterestExisting() {
        return WorkingCapitalTermLoanRateOfInterestExisting;
    }

    public void setWorkingCapitalTermLoanRateOfInterestExisting(String WorkingCapitalTermLoanRateOfInterestExisting) {
        this.WorkingCapitalTermLoanRateOfInterestExisting = WorkingCapitalTermLoanRateOfInterestExisting;
    }

    @XmlElement(name = "WorkingCapitalTermLoanRateOfInterestProposed")
    public String getWorkingCapitalTermLoanRateOfInterestProposed() {
        return WorkingCapitalTermLoanRateOfInterestProposed;
    }

    public void setWorkingCapitalTermLoanRateOfInterestProposed(String WorkingCapitalTermLoanRateOfInterestProposed) {
        this.WorkingCapitalTermLoanRateOfInterestProposed = WorkingCapitalTermLoanRateOfInterestProposed;
    }

    @XmlElement(name = "WorkingCapitalTermLoanPrimarySecurityExistingValue")
    public String getWorkingCapitalTermLoanPrimarySecurityExistingValue() {
        return WorkingCapitalTermLoanPrimarySecurityExistingValue;
    }

    public void setWorkingCapitalTermLoanPrimarySecurityExistingValue(String WorkingCapitalTermLoanPrimarySecurityExistingValue) {
        this.WorkingCapitalTermLoanPrimarySecurityExistingValue = WorkingCapitalTermLoanPrimarySecurityExistingValue;
    }

    @XmlElement(name = "WorkingCapitalTermLoanPrimarySecurityProposedValue")
    public String getWorkingCapitalTermLoanPrimarySecurityProposedValue() {
        return WorkingCapitalTermLoanPrimarySecurityProposedValue;
    }

    public void setWorkingCapitalTermLoanPrimarySecurityProposedValue(String WorkingCapitalTermLoanPrimarySecurityProposedValue) {
        this.WorkingCapitalTermLoanPrimarySecurityProposedValue = WorkingCapitalTermLoanPrimarySecurityProposedValue;
    }

    @XmlElement(name = "TotalExistingLimit")
    public String getTotalExistingLimit() {
        return TotalExistingLimit;
    }

    public void setTotalExistingLimit(String TotalExistingLimit) {
        this.TotalExistingLimit = TotalExistingLimit;
    }

    @XmlElement(name = "TotalOutStandingBalanceOnDate")
    public String getTotalOutStandingBalanceOnDate() {
        return TotalOutStandingBalanceOnDate;
    }

    public void setTotalOutStandingBalanceOnDate(String TotalOutStandingBalanceOnDate) {
        this.TotalOutStandingBalanceOnDate = TotalOutStandingBalanceOnDate;
    }

    @XmlElement(name = "TotalSubLimitExisting")
    public String getTotalSubLimitExisting() {
        return TotalSubLimitExisting;
    }

    public void setTotalSubLimitExisting(String TotalSubLimitExisting) {
        this.TotalSubLimitExisting = TotalSubLimitExisting;
    }

    @XmlElement(name = "TotalSubLimitProposed")
    public String getTotalSubLimitProposed() {
        return TotalSubLimitProposed;
    }

    public void setTotalSubLimitProposed(String TotalSubLimitProposed) {
        this.TotalSubLimitProposed = TotalSubLimitProposed;
    }

    @XmlElement(name = "TotalRateOfInterestExisting")
    public String getTotalRateOfInterestExisting() {
        return TotalRateOfInterestExisting;
    }

    public void setTotalRateOfInterestExisting(String TotalRateOfInterestExisting) {
        this.TotalRateOfInterestExisting = TotalRateOfInterestExisting;
    }

    @XmlElement(name = "TotalRateOfInterestProposed")
    public String getTotalRateOfInterestProposed() {
        return TotalRateOfInterestProposed;
    }

    public void setTotalRateOfInterestProposed(String TotalRateOfInterestProposed) {
        this.TotalRateOfInterestProposed = TotalRateOfInterestProposed;
    }

    @XmlElement(name = "TotalPrimarySecurityExistingValue")
    public String getTotalPrimarySecurityExistingValue() {
        return TotalPrimarySecurityExistingValue;
    }

    public void setTotalPrimarySecurityExistingValue(String TotalPrimarySecurityExistingValue) {
        this.TotalPrimarySecurityExistingValue = TotalPrimarySecurityExistingValue;
    }

    @XmlElement(name = "TotalPrimarySecurityProposedValue")
    public String getTotalPrimarySecurityProposedValue() {
        return TotalPrimarySecurityProposedValue;
    }

    public void setTotalPrimarySecurityProposedValue(String TotalPrimarySecurityProposedValue) {
        this.TotalPrimarySecurityProposedValue = TotalPrimarySecurityProposedValue;
    }

    @XmlElement(name = "TangibleNetWorthBenchmarkValues")
    public String getTangibleNetWorthBenchmarkValues() {
        return TangibleNetWorthBenchmarkValues;
    }

    public void setTangibleNetWorthBenchmarkValues(String TangibleNetWorthBenchmarkValues) {
        this.TangibleNetWorthBenchmarkValues = TangibleNetWorthBenchmarkValues;
    }

    @XmlElement(name = "TangibleNetWorthLastYear1")
    public String getTangibleNetWorthLastYear1() {
        return TangibleNetWorthLastYear1;
    }

    public void setTangibleNetWorthLastYear1(String TangibleNetWorthLastYear1) {
        this.TangibleNetWorthLastYear1 = TangibleNetWorthLastYear1;
    }

    @XmlElement(name = "TangibleNetWorthLastYear2")
    public String getTangibleNetWorthLastYear2() {
        return TangibleNetWorthLastYear2;
    }

    public void setTangibleNetWorthLastYear2(String TangibleNetWorthLastYear2) {
        this.TangibleNetWorthLastYear2 = TangibleNetWorthLastYear2;
    }

    @XmlElement(name = "TangibleNetWorthCurrentYear")
    public String getTangibleNetWorthCurrentYear() {
        return TangibleNetWorthCurrentYear;
    }

    public void setTangibleNetWorthCurrentYear(String TangibleNetWorthCurrentYear) {
        this.TangibleNetWorthCurrentYear = TangibleNetWorthCurrentYear;
    }

    @XmlElement(name = "TangibleNetWorthProjectedNextYear1")
    public String getTangibleNetWorthProjectedNextYear1() {
        return TangibleNetWorthProjectedNextYear1;
    }

    public void setTangibleNetWorthProjectedNextYear1(String TangibleNetWorthProjectedNextYear1) {
        this.TangibleNetWorthProjectedNextYear1 = TangibleNetWorthProjectedNextYear1;
    }

    @XmlElement(name = "TangibleNetWorthProjectedNextYear2")
    public String getTangibleNetWorthProjectedNextYear2() {
        return TangibleNetWorthProjectedNextYear2;
    }

    public void setTangibleNetWorthProjectedNextYear2(String TangibleNetWorthProjectedNextYear2) {
        this.TangibleNetWorthProjectedNextYear2 = TangibleNetWorthProjectedNextYear2;
    }

    @XmlElement(name = "TangibleNetWorthProjectedNextYear3")
    public String getTangibleNetWorthProjectedNextYear3() {
        return TangibleNetWorthProjectedNextYear3;
    }

    public void setTangibleNetWorthProjectedNextYear3(String TangibleNetWorthProjectedNextYear3) {
        this.TangibleNetWorthProjectedNextYear3 = TangibleNetWorthProjectedNextYear3;
    }

    @XmlElement(name = "TermLiabilitiesBenchmarkValues")
    public String getTermLiabilitiesBenchmarkValues() {
        return TermLiabilitiesBenchmarkValues;
    }

    public void setTermLiabilitiesBenchmarkValues(String TermLiabilitiesBenchmarkValues) {
        this.TermLiabilitiesBenchmarkValues = TermLiabilitiesBenchmarkValues;
    }

    @XmlElement(name = "TermLiabilitiesLastYear1")
    public String getTermLiabilitiesLastYear1() {
        return TermLiabilitiesLastYear1;
    }

    public void setTermLiabilitiesLastYear1(String TermLiabilitiesLastYear1) {
        this.TermLiabilitiesLastYear1 = TermLiabilitiesLastYear1;
    }

    @XmlElement(name = "TermLiabilitiesLastYear2")
    public String getTermLiabilitiesLastYear2() {
        return TermLiabilitiesLastYear2;
    }

    public void setTermLiabilitiesLastYear2(String TermLiabilitiesLastYear2) {
        this.TermLiabilitiesLastYear2 = TermLiabilitiesLastYear2;
    }

    @XmlElement(name = "TermLiabilitiesCurrentYear")
    public String getTermLiabilitiesCurrentYear() {
        return TermLiabilitiesCurrentYear;
    }

    public void setTermLiabilitiesCurrentYear(String TermLiabilitiesCurrentYear) {
        this.TermLiabilitiesCurrentYear = TermLiabilitiesCurrentYear;
    }

    @XmlElement(name = "TermLiabilitiesProjectedNextYear1")
    public String getTermLiabilitiesProjectedNextYear1() {
        return TermLiabilitiesProjectedNextYear1;
    }

    public void setTermLiabilitiesProjectedNextYear1(String TermLiabilitiesProjectedNextYear1) {
        this.TermLiabilitiesProjectedNextYear1 = TermLiabilitiesProjectedNextYear1;
    }

    @XmlElement(name = "TermLiabilitiesProjectedNextYear2")
    public String getTermLiabilitiesProjectedNextYear2() {
        return TermLiabilitiesProjectedNextYear2;
    }

    public void setTermLiabilitiesProjectedNextYear2(String TermLiabilitiesProjectedNextYear2) {
        this.TermLiabilitiesProjectedNextYear2 = TermLiabilitiesProjectedNextYear2;
    }

    @XmlElement(name = "TermLiabilitiesProjectedNextYear3")
    public String getTermLiabilitiesProjectedNextYear3() {
        return TermLiabilitiesProjectedNextYear3;
    }

    public void setTermLiabilitiesProjectedNextYear3(String TermLiabilitiesProjectedNextYear3) {
        this.TermLiabilitiesProjectedNextYear3 = TermLiabilitiesProjectedNextYear3;
    }

    @XmlElement(name = "NetBlockBenchmarkValues")
    public String getNetBlockBenchmarkValues() {
        return NetBlockBenchmarkValues;
    }

    public void setNetBlockBenchmarkValues(String NetBlockBenchmarkValues) {
        this.NetBlockBenchmarkValues = NetBlockBenchmarkValues;
    }

    @XmlElement(name = "NetBlockLastYear1")
    public String getNetBlockLastYear1() {
        return NetBlockLastYear1;
    }

    public void setNetBlockLastYear1(String NetBlockLastYear1) {
        this.NetBlockLastYear1 = NetBlockLastYear1;
    }

    @XmlElement(name = "NetBlockLastYear2")
    public String getNetBlockLastYear2() {
        return NetBlockLastYear2;
    }

    public void setNetBlockLastYear2(String NetBlockLastYear2) {
        this.NetBlockLastYear2 = NetBlockLastYear2;
    }

    @XmlElement(name = "NetBlockCurrentYear")
    public String getNetBlockCurrentYear() {
        return NetBlockCurrentYear;
    }

    public void setNetBlockCurrentYear(String NetBlockCurrentYear) {
        this.NetBlockCurrentYear = NetBlockCurrentYear;
    }

    @XmlElement(name = "NetBlockProjectedNextYear1")
    public String getNetBlockProjectedNextYear1() {
        return NetBlockProjectedNextYear1;
    }

    public void setNetBlockProjectedNextYear1(String NetBlockProjectedNextYear1) {
        this.NetBlockProjectedNextYear1 = NetBlockProjectedNextYear1;
    }

    @XmlElement(name = "NetBlockProjectedNextYear2")
    public String getNetBlockProjectedNextYear2() {
        return NetBlockProjectedNextYear2;
    }

    public void setNetBlockProjectedNextYear2(String NetBlockProjectedNextYear2) {
        this.NetBlockProjectedNextYear2 = NetBlockProjectedNextYear2;
    }

    @XmlElement(name = "NetBlockProjectedNextYear3")
    public String getNetBlockProjectedNextYear3() {
        return NetBlockProjectedNextYear3;
    }

    public void setNetBlockProjectedNextYear3(String NetBlockProjectedNextYear3) {
        this.NetBlockProjectedNextYear3 = NetBlockProjectedNextYear3;
    }

    @XmlElement(name = "NonCurrentAssetBenchmarkValues")
    public String getNonCurrentAssetBenchmarkValues() {
        return NonCurrentAssetBenchmarkValues;
    }

    public void setNonCurrentAssetBenchmarkValues(String NonCurrentAssetBenchmarkValues) {
        this.NonCurrentAssetBenchmarkValues = NonCurrentAssetBenchmarkValues;
    }

    @XmlElement(name = "NonCurrentAssetLastYear1")
    public String getNonCurrentAssetLastYear1() {
        return NonCurrentAssetLastYear1;
    }

    public void setNonCurrentAssetLastYear1(String NonCurrentAssetLastYear1) {
        this.NonCurrentAssetLastYear1 = NonCurrentAssetLastYear1;
    }

    @XmlElement(name = "NonCurrentAssetLastYear2")
    public String getNonCurrentAssetLastYear2() {
        return NonCurrentAssetLastYear2;
    }

    public void setNonCurrentAssetLastYear2(String NonCurrentAssetLastYear2) {
        this.NonCurrentAssetLastYear2 = NonCurrentAssetLastYear2;
    }

    @XmlElement(name = "NonCurrentAssetCurrentYear")
    public String getNonCurrentAssetCurrentYear() {
        return NonCurrentAssetCurrentYear;
    }

    public void setNonCurrentAssetCurrentYear(String NonCurrentAssetCurrentYear) {
        this.NonCurrentAssetCurrentYear = NonCurrentAssetCurrentYear;
    }

    @XmlElement(name = "NonCurrentAssetProjectedNextYear1")
    public String getNonCurrentAssetProjectedNextYear1() {
        return NonCurrentAssetProjectedNextYear1;
    }

    public void setNonCurrentAssetProjectedNextYear1(String NonCurrentAssetProjectedNextYear1) {
        this.NonCurrentAssetProjectedNextYear1 = NonCurrentAssetProjectedNextYear1;
    }

    @XmlElement(name = "NonCurrentAssetProjectedNextYear2")
    public String getNonCurrentAssetProjectedNextYear2() {
        return NonCurrentAssetProjectedNextYear2;
    }

    public void setNonCurrentAssetProjectedNextYear2(String NonCurrentAssetProjectedNextYear2) {
        this.NonCurrentAssetProjectedNextYear2 = NonCurrentAssetProjectedNextYear2;
    }

    @XmlElement(name = "NonCurrentAssetProjectedNextYear3")
    public String getNonCurrentAssetProjectedNextYear3() {
        return NonCurrentAssetProjectedNextYear3;
    }

    public void setNonCurrentAssetProjectedNextYear3(String NonCurrentAssetProjectedNextYear3) {
        this.NonCurrentAssetProjectedNextYear3 = NonCurrentAssetProjectedNextYear3;
    }

    @XmlElement(name = "CurrentAssetBenchmarkValues")
    public String getCurrentAssetBenchmarkValues() {
        return CurrentAssetBenchmarkValues;
    }

    public void setCurrentAssetBenchmarkValues(String CurrentAssetBenchmarkValues) {
        this.CurrentAssetBenchmarkValues = CurrentAssetBenchmarkValues;
    }

    @XmlElement(name = "CurrentAssetLastYear1")
    public String getCurrentAssetLastYear1() {
        return CurrentAssetLastYear1;
    }

    public void setCurrentAssetLastYear1(String CurrentAssetLastYear1) {
        this.CurrentAssetLastYear1 = CurrentAssetLastYear1;
    }

    @XmlElement(name = "CurrentAssetLastYear2")
    public String getCurrentAssetLastYear2() {
        return CurrentAssetLastYear2;
    }

    public void setCurrentAssetLastYear2(String CurrentAssetLastYear2) {
        this.CurrentAssetLastYear2 = CurrentAssetLastYear2;
    }

    @XmlElement(name = "CurrentAssetCurrentYear")
    public String getCurrentAssetCurrentYear() {
        return CurrentAssetCurrentYear;
    }

    public void setCurrentAssetCurrentYear(String CurrentAssetCurrentYear) {
        this.CurrentAssetCurrentYear = CurrentAssetCurrentYear;
    }

    @XmlElement(name = "CurrentAssetProjectedNextYear1")
    public String getCurrentAssetProjectedNextYear1() {
        return CurrentAssetProjectedNextYear1;
    }

    public void setCurrentAssetProjectedNextYear1(String CurrentAssetProjectedNextYear1) {
        this.CurrentAssetProjectedNextYear1 = CurrentAssetProjectedNextYear1;
    }

    @XmlElement(name = "CurrentAssetProjectedNextYear2")
    public String getCurrentAssetProjectedNextYear2() {
        return CurrentAssetProjectedNextYear2;
    }

    public void setCurrentAssetProjectedNextYear2(String CurrentAssetProjectedNextYear2) {
        this.CurrentAssetProjectedNextYear2 = CurrentAssetProjectedNextYear2;
    }

    @XmlElement(name = "CurrentAssetProjectedNextYear3")
    public String getCurrentAssetProjectedNextYear3() {
        return CurrentAssetProjectedNextYear3;
    }

    public void setCurrentAssetProjectedNextYear3(String CurrentAssetProjectedNextYear3) {
        this.CurrentAssetProjectedNextYear3 = CurrentAssetProjectedNextYear3;
    }

    @XmlElement(name = "CurrentLiabilitiesBenchmarkValues")
    public String getCurrentLiabilitiesBenchmarkValues() {
        return CurrentLiabilitiesBenchmarkValues;
    }

    public void setCurrentLiabilitiesBenchmarkValues(String CurrentLiabilitiesBenchmarkValues) {
        this.CurrentLiabilitiesBenchmarkValues = CurrentLiabilitiesBenchmarkValues;
    }

    @XmlElement(name = "CurrentLiabilitiesLastYear1")
    public String getCurrentLiabilitiesLastYear1() {
        return CurrentLiabilitiesLastYear1;
    }

    public void setCurrentLiabilitiesLastYear1(String CurrentLiabilitiesLastYear1) {
        this.CurrentLiabilitiesLastYear1 = CurrentLiabilitiesLastYear1;
    }

    @XmlElement(name = "CurrentLiabilitiesLastYear2")
    public String getCurrentLiabilitiesLastYear2() {
        return CurrentLiabilitiesLastYear2;
    }

    public void setCurrentLiabilitiesLastYear2(String CurrentLiabilitiesLastYear2) {
        this.CurrentLiabilitiesLastYear2 = CurrentLiabilitiesLastYear2;
    }

    @XmlElement(name = "CurrentLiabilitiesCurrentYear")
    public String getCurrentLiabilitiesCurrentYear() {
        return CurrentLiabilitiesCurrentYear;
    }

    public void setCurrentLiabilitiesCurrentYear(String CurrentLiabilitiesCurrentYear) {
        this.CurrentLiabilitiesCurrentYear = CurrentLiabilitiesCurrentYear;
    }

    @XmlElement(name = "CurrentLiabilitiesProjectedNextYear1")
    public String getCurrentLiabilitiesProjectedNextYear1() {
        return CurrentLiabilitiesProjectedNextYear1;
    }

    public void setCurrentLiabilitiesProjectedNextYear1(String CurrentLiabilitiesProjectedNextYear1) {
        this.CurrentLiabilitiesProjectedNextYear1 = CurrentLiabilitiesProjectedNextYear1;
    }

    @XmlElement(name = "CurrentLiabilitiesProjectedNextYear2")
    public String getCurrentLiabilitiesProjectedNextYear2() {
        return CurrentLiabilitiesProjectedNextYear2;
    }

    public void setCurrentLiabilitiesProjectedNextYear2(String CurrentLiabilitiesProjectedNextYear2) {
        this.CurrentLiabilitiesProjectedNextYear2 = CurrentLiabilitiesProjectedNextYear2;
    }

    @XmlElement(name = "CurrentLiabilitiesProjectedNextYear3")
    public String getCurrentLiabilitiesProjectedNextYear3() {
        return CurrentLiabilitiesProjectedNextYear3;
    }

    public void setCurrentLiabilitiesProjectedNextYear3(String CurrentLiabilitiesProjectedNextYear3) {
        this.CurrentLiabilitiesProjectedNextYear3 = CurrentLiabilitiesProjectedNextYear3;
    }

    @XmlElement(name = "NetWorkingCapitalBenchmarkValues")
    public String getNetWorkingCapitalBenchmarkValues() {
        return NetWorkingCapitalBenchmarkValues;
    }

    public void setNetWorkingCapitalBenchmarkValues(String NetWorkingCapitalBenchmarkValues) {
        this.NetWorkingCapitalBenchmarkValues = NetWorkingCapitalBenchmarkValues;
    }

    @XmlElement(name = "NetWorkingCapitalLastYear1")
    public String getNetWorkingCapitalLastYear1() {
        return NetWorkingCapitalLastYear1;
    }

    public void setNetWorkingCapitalLastYear1(String NetWorkingCapitalLastYear1) {
        this.NetWorkingCapitalLastYear1 = NetWorkingCapitalLastYear1;
    }

    @XmlElement(name = "NetWorkingCapitalLastYear2")
    public String getNetWorkingCapitalLastYear2() {
        return NetWorkingCapitalLastYear2;
    }

    public void setNetWorkingCapitalLastYear2(String NetWorkingCapitalLastYear2) {
        this.NetWorkingCapitalLastYear2 = NetWorkingCapitalLastYear2;
    }

    @XmlElement(name = "NetWorkingCapitalCurrentYear")
    public String getNetWorkingCapitalCurrentYear() {
        return NetWorkingCapitalCurrentYear;
    }

    public void setNetWorkingCapitalCurrentYear(String NetWorkingCapitalCurrentYear) {
        this.NetWorkingCapitalCurrentYear = NetWorkingCapitalCurrentYear;
    }

    @XmlElement(name = "NetWorkingCapitalProjectedNextYear1")
    public String getNetWorkingCapitalProjectedNextYear1() {
        return NetWorkingCapitalProjectedNextYear1;
    }

    public void setNetWorkingCapitalProjectedNextYear1(String NetWorkingCapitalProjectedNextYear1) {
        this.NetWorkingCapitalProjectedNextYear1 = NetWorkingCapitalProjectedNextYear1;
    }

    @XmlElement(name = "NetWorkingCapitalProjectedNextYear2")
    public String getNetWorkingCapitalProjectedNextYear2() {
        return NetWorkingCapitalProjectedNextYear2;
    }

    public void setNetWorkingCapitalProjectedNextYear2(String NetWorkingCapitalProjectedNextYear2) {
        this.NetWorkingCapitalProjectedNextYear2 = NetWorkingCapitalProjectedNextYear2;
    }

    @XmlElement(name = "NetWorkingCapitalProjectedNextYear3")
    public String getNetWorkingCapitalProjectedNextYear3() {
        return NetWorkingCapitalProjectedNextYear3;
    }

    public void setNetWorkingCapitalProjectedNextYear3(String NetWorkingCapitalProjectedNextYear3) {
        this.NetWorkingCapitalProjectedNextYear3 = NetWorkingCapitalProjectedNextYear3;
    }

    @XmlElement(name = "NetSalesBenchmarkValues")
    public String getNetSalesBenchmarkValues() {
        return NetSalesBenchmarkValues;
    }

    public void setNetSalesBenchmarkValues(String NetSalesBenchmarkValues) {
        this.NetSalesBenchmarkValues = NetSalesBenchmarkValues;
    }

    @XmlElement(name = "NetSalesLastYear1")
    public String getNetSalesLastYear1() {
        return NetSalesLastYear1;
    }

    public void setNetSalesLastYear1(String NetSalesLastYear1) {
        this.NetSalesLastYear1 = NetSalesLastYear1;
    }

    @XmlElement(name = "NetSalesLastYear2")
    public String getNetSalesLastYear2() {
        return NetSalesLastYear2;
    }

    public void setNetSalesLastYear2(String NetSalesLastYear2) {
        this.NetSalesLastYear2 = NetSalesLastYear2;
    }

    @XmlElement(name = "NetSalesCurrentYear")
    public String getNetSalesCurrentYear() {
        return NetSalesCurrentYear;
    }

    public void setNetSalesCurrentYear(String NetSalesCurrentYear) {
        this.NetSalesCurrentYear = NetSalesCurrentYear;
    }

    @XmlElement(name = "NetSalesProjectedNextYear1")
    public String getNetSalesProjectedNextYear1() {
        return NetSalesProjectedNextYear1;
    }

    public void setNetSalesProjectedNextYear1(String NetSalesProjectedNextYear1) {
        this.NetSalesProjectedNextYear1 = NetSalesProjectedNextYear1;
    }

    @XmlElement(name = "NetSalesProjectedNextYear2")
    public String getNetSalesProjectedNextYear2() {
        return NetSalesProjectedNextYear2;
    }

    public void setNetSalesProjectedNextYear2(String NetSalesProjectedNextYear2) {
        this.NetSalesProjectedNextYear2 = NetSalesProjectedNextYear2;
    }

    @XmlElement(name = "NetSalesProjectedNextYear3")
    public String getNetSalesProjectedNextYear3() {
        return NetSalesProjectedNextYear3;
    }

    public void setNetSalesProjectedNextYear3(String NetSalesProjectedNextYear3) {
        this.NetSalesProjectedNextYear3 = NetSalesProjectedNextYear3;
    }

    @XmlElement(name = "ProfitAfterTaxBenchmarkValues")
    public String getProfitAfterTaxBenchmarkValues() {
        return ProfitAfterTaxBenchmarkValues;
    }

    public void setProfitAfterTaxBenchmarkValues(String ProfitAfterTaxBenchmarkValues) {
        this.ProfitAfterTaxBenchmarkValues = ProfitAfterTaxBenchmarkValues;
    }

    @XmlElement(name = "ProfitAfterTaxLastYear1")
    public String getProfitAfterTaxLastYear1() {
        return ProfitAfterTaxLastYear1;
    }

    public void setProfitAfterTaxLastYear1(String ProfitAfterTaxLastYear1) {
        this.ProfitAfterTaxLastYear1 = ProfitAfterTaxLastYear1;
    }

    @XmlElement(name = "ProfitAfterTaxLastYear2")
    public String getProfitAfterTaxLastYear2() {
        return ProfitAfterTaxLastYear2;
    }

    public void setProfitAfterTaxLastYear2(String ProfitAfterTaxLastYear2) {
        this.ProfitAfterTaxLastYear2 = ProfitAfterTaxLastYear2;
    }

    @XmlElement(name = "ProfitAfterTaxCurrentYear")
    public String getProfitAfterTaxCurrentYear() {
        return ProfitAfterTaxCurrentYear;
    }

    public void setProfitAfterTaxCurrentYear(String ProfitAfterTaxCurrentYear) {
        this.ProfitAfterTaxCurrentYear = ProfitAfterTaxCurrentYear;
    }

    @XmlElement(name = "ProfitAfterTaxProjectedNextYear1")
    public String getProfitAfterTaxProjectedNextYear1() {
        return ProfitAfterTaxProjectedNextYear1;
    }

    public void setProfitAfterTaxProjectedNextYear1(String ProfitAfterTaxProjectedNextYear1) {
        this.ProfitAfterTaxProjectedNextYear1 = ProfitAfterTaxProjectedNextYear1;
    }

    @XmlElement(name = "ProfitAfterTaxProjectedNextYear2")
    public String getProfitAfterTaxProjectedNextYear2() {
        return ProfitAfterTaxProjectedNextYear2;
    }

    public void setProfitAfterTaxProjectedNextYear2(String ProfitAfterTaxProjectedNextYear2) {
        this.ProfitAfterTaxProjectedNextYear2 = ProfitAfterTaxProjectedNextYear2;
    }

    @XmlElement(name = "ProfitAfterTaxProjectedNextYear3")
    public String getProfitAfterTaxProjectedNextYear3() {
        return ProfitAfterTaxProjectedNextYear3;
    }

    public void setProfitAfterTaxProjectedNextYear3(String ProfitAfterTaxProjectedNextYear3) {
        this.ProfitAfterTaxProjectedNextYear3 = ProfitAfterTaxProjectedNextYear3;
    }

    @XmlElement(name = "CashGenerationBenchmarkValues")
    public String getCashGenerationBenchmarkValues() {
        return CashGenerationBenchmarkValues;
    }

    public void setCashGenerationBenchmarkValues(String CashGenerationBenchmarkValues) {
        this.CashGenerationBenchmarkValues = CashGenerationBenchmarkValues;
    }

    @XmlElement(name = "CashGenerationLastYear1")
    public String getCashGenerationLastYear1() {
        return CashGenerationLastYear1;
    }

    public void setCashGenerationLastYear1(String CashGenerationLastYear1) {
        this.CashGenerationLastYear1 = CashGenerationLastYear1;
    }

    @XmlElement(name = "CashGenerationLastYear2")
    public String getCashGenerationLastYear2() {
        return CashGenerationLastYear2;
    }

    public void setCashGenerationLastYear2(String CashGenerationLastYear2) {
        this.CashGenerationLastYear2 = CashGenerationLastYear2;
    }

    @XmlElement(name = "CashGenerationCurrentYear")
    public String getCashGenerationCurrentYear() {
        return CashGenerationCurrentYear;
    }

    public void setCashGenerationCurrentYear(String CashGenerationCurrentYear) {
        this.CashGenerationCurrentYear = CashGenerationCurrentYear;
    }

    @XmlElement(name = "CashGenerationProjectedNextYear1")
    public String getCashGenerationProjectedNextYear1() {
        return CashGenerationProjectedNextYear1;
    }

    public void setCashGenerationProjectedNextYear1(String CashGenerationProjectedNextYear1) {
        this.CashGenerationProjectedNextYear1 = CashGenerationProjectedNextYear1;
    }

    @XmlElement(name = "CashGenerationProjectedNextYear2")
    public String getCashGenerationProjectedNextYear2() {
        return CashGenerationProjectedNextYear2;
    }

    public void setCashGenerationProjectedNextYear2(String CashGenerationProjectedNextYear2) {
        this.CashGenerationProjectedNextYear2 = CashGenerationProjectedNextYear2;
    }

    @XmlElement(name = "CashGenerationProjectedNextYear3")
    public String getCashGenerationProjectedNextYear3() {
        return CashGenerationProjectedNextYear3;
    }

    public void setCashGenerationProjectedNextYear3(String CashGenerationProjectedNextYear3) {
        this.CashGenerationProjectedNextYear3 = CashGenerationProjectedNextYear3;
    }

    @XmlElement(name = "TotalOutstandingLiabilitiesLastYear1")
    public String getTotalOutstandingLiabilitiesLastYear1() {
        return TotalOutstandingLiabilitiesLastYear1;
    }

    public void setTotalOutstandingLiabilitiesLastYear1(String TotalOutstandingLiabilitiesLastYear1) {
        this.TotalOutstandingLiabilitiesLastYear1 = TotalOutstandingLiabilitiesLastYear1;
    }

    @XmlElement(name = "TotalOutstandingLiabilitiesLastYear2")
    public String getTotalOutstandingLiabilitiesLastYear2() {
        return TotalOutstandingLiabilitiesLastYear2;
    }

    public void setTotalOutstandingLiabilitiesLastYear2(String TotalOutstandingLiabilitiesLastYear2) {
        this.TotalOutstandingLiabilitiesLastYear2 = TotalOutstandingLiabilitiesLastYear2;
    }

    @XmlElement(name = "TotalOutstandingLiabilitiesCurrentYear")
    public String getTotalOutstandingLiabilitiesCurrentYear() {
        return TotalOutstandingLiabilitiesCurrentYear;
    }

    public void setTotalOutstandingLiabilitiesCurrentYear(String TotalOutstandingLiabilitiesCurrentYear) {
        this.TotalOutstandingLiabilitiesCurrentYear = TotalOutstandingLiabilitiesCurrentYear;
    }

    @XmlElement(name = "TotalOutstandingLiabilitiesProjectedNextYear1")
    public String getTotalOutstandingLiabilitiesProjectedNextYear1() {
        return TotalOutstandingLiabilitiesProjectedNextYear1;
    }

    public void setTotalOutstandingLiabilitiesProjectedNextYear1(String TotalOutstandingLiabilitiesProjectedNextYear1) {
        this.TotalOutstandingLiabilitiesProjectedNextYear1 = TotalOutstandingLiabilitiesProjectedNextYear1;
    }

    @XmlElement(name = "TotalOutstandingLiabilitiesProjectedNextYear2")
    public String getTotalOutstandingLiabilitiesProjectedNextYear2() {
        return TotalOutstandingLiabilitiesProjectedNextYear2;
    }

    public void setTotalOutstandingLiabilitiesProjectedNextYear2(String TotalOutstandingLiabilitiesProjectedNextYear2) {
        this.TotalOutstandingLiabilitiesProjectedNextYear2 = TotalOutstandingLiabilitiesProjectedNextYear2;
    }

    @XmlElement(name = "TotalOutstandingLiabilitiesProjectedNextYear3")
    public String getTotalOutstandingLiabilitiesProjectedNextYear3() {
        return TotalOutstandingLiabilitiesProjectedNextYear3;
    }

    public void setTotalOutstandingLiabilitiesProjectedNextYear3(String TotalOutstandingLiabilitiesProjectedNextYear3) {
        this.TotalOutstandingLiabilitiesProjectedNextYear3 = TotalOutstandingLiabilitiesProjectedNextYear3;
    }
    
    @XmlElement(name = "CurrentRatioBenchmarkValues")
    public String getCurrentRatioBenchmarkValues() {
        return CurrentRatioBenchmarkValues;
    }

    public void setCurrentRatioBenchmarkValues(String CurrentRatioBenchmarkValues) {
        this.CurrentRatioBenchmarkValues = CurrentRatioBenchmarkValues;
    }

    @XmlElement(name = "CurrentRatioLastYear1")
    public String getCurrentRatioLastYear1() {
        return CurrentRatioLastYear1;
    }

    public void setCurrentRatioLastYear1(String CurrentRatioLastYear1) {
        this.CurrentRatioLastYear1 = CurrentRatioLastYear1;
    }

    @XmlElement(name = "CurrentRatioLastYear2")
    public String getCurrentRatioLastYear2() {
        return CurrentRatioLastYear2;
    }

    public void setCurrentRatioLastYear2(String CurrentRatioLastYear2) {
        this.CurrentRatioLastYear2 = CurrentRatioLastYear2;
    }

    @XmlElement(name = "CurrentRatioCurrentYear")
    public String getCurrentRatioCurrentYear() {
        return CurrentRatioCurrentYear;
    }

    public void setCurrentRatioCurrentYear(String CurrentRatioCurrentYear) {
        this.CurrentRatioCurrentYear = CurrentRatioCurrentYear;
    }

    @XmlElement(name = "CurrentRatioProjectedNextYear1")
    public String getCurrentRatioProjectedNextYear1() {
        return CurrentRatioProjectedNextYear1;
    }

    public void setCurrentRatioProjectedNextYear1(String CurrentRatioProjectedNextYear1) {
        this.CurrentRatioProjectedNextYear1 = CurrentRatioProjectedNextYear1;
    }

    @XmlElement(name = "CurrentRatioProjectedNextYear2")
    public String getCurrentRatioProjectedNextYear2() {
        return CurrentRatioProjectedNextYear2;
    }

    public void setCurrentRatioProjectedNextYear2(String CurrentRatioProjectedNextYear2) {
        this.CurrentRatioProjectedNextYear2 = CurrentRatioProjectedNextYear2;
    }

    @XmlElement(name = "CurrentRatioProjectedNextYear3")
    public String getCurrentRatioProjectedNextYear3() {
        return CurrentRatioProjectedNextYear3;
    }

    public void setCurrentRatioProjectedNextYear3(String CurrentRatioProjectedNextYear3) {
        this.CurrentRatioProjectedNextYear3 = CurrentRatioProjectedNextYear3;
    }

    @XmlElement(name = "TOLorTNW_BenchmarkValues")
    public String getTOLorTNW_BenchmarkValues() {
        return TOLorTNW_BenchmarkValues;
    }

    public void setTOLorTNW_BenchmarkValues(String TOLorTNW_BenchmarkValues) {
        this.TOLorTNW_BenchmarkValues = TOLorTNW_BenchmarkValues;
    }

    @XmlElement(name = "TOLorTNW_LastYear1")
    public String getTOLorTNW_LastYear1() {
        return TOLorTNW_LastYear1;
    }

    public void setTOLorTNW_LastYear1(String TOLorTNW_LastYear1) {
        this.TOLorTNW_LastYear1 = TOLorTNW_LastYear1;
    }

    @XmlElement(name = "TOLorTNW_LastYear2")
    public String getTOLorTNW_LastYear2() {
        return TOLorTNW_LastYear2;
    }

    public void setTOLorTNW_LastYear2(String TOLorTNW_LastYear2) {
        this.TOLorTNW_LastYear2 = TOLorTNW_LastYear2;
    }

    @XmlElement(name = "TOLorTNW_CurrentYear")
    public String getTOLorTNW_CurrentYear() {
        return TOLorTNW_CurrentYear;
    }

    public void setTOLorTNW_CurrentYear(String TOLorTNW_CurrentYear) {
        this.TOLorTNW_CurrentYear = TOLorTNW_CurrentYear;
    }

    @XmlElement(name = "TOLorTNW_ProjectedNextYear1")
    public String getTOLorTNW_ProjectedNextYear1() {
        return TOLorTNW_ProjectedNextYear1;
    }

    public void setTOLorTNW_ProjectedNextYear1(String TOLorTNW_ProjectedNextYear1) {
        this.TOLorTNW_ProjectedNextYear1 = TOLorTNW_ProjectedNextYear1;
    }

    @XmlElement(name = "TOLorTNW_ProjectedNextYear2")
    public String getTOLorTNW_ProjectedNextYear2() {
        return TOLorTNW_ProjectedNextYear2;
    }

    public void setTOLorTNW_ProjectedNextYear2(String TOLorTNW_ProjectedNextYear2) {
        this.TOLorTNW_ProjectedNextYear2 = TOLorTNW_ProjectedNextYear2;
    }

    @XmlElement(name = "TOLorTNW_ProjectedNextYear3")
    public String getTOLorTNW_ProjectedNextYear3() {
        return TOLorTNW_ProjectedNextYear3;
    }

    public void setTOLorTNW_ProjectedNextYear3(String TOLorTNW_ProjectedNextYear3) {
        this.TOLorTNW_ProjectedNextYear3 = TOLorTNW_ProjectedNextYear3;
    }

    @XmlElement(name = "FixedAssetCoverageRatioBenchmarkValues")
    public String getFixedAssetCoverageRatioBenchmarkValues() {
        return FixedAssetCoverageRatioBenchmarkValues;
    }

    public void setFixedAssetCoverageRatioBenchmarkValues(String FixedAssetCoverageRatioBenchmarkValues) {
        this.FixedAssetCoverageRatioBenchmarkValues = FixedAssetCoverageRatioBenchmarkValues;
    }

    @XmlElement(name = "FixedAssetCoverageRatioLastYear1")
    public String getFixedAssetCoverageRatioLastYear1() {
        return FixedAssetCoverageRatioLastYear1;
    }

    public void setFixedAssetCoverageRatioLastYear1(String FixedAssetCoverageRatioLastYear1) {
        this.FixedAssetCoverageRatioLastYear1 = FixedAssetCoverageRatioLastYear1;
    }

    @XmlElement(name = "FixedAssetCoverageRatioLastYear2")
    public String getFixedAssetCoverageRatioLastYear2() {
        return FixedAssetCoverageRatioLastYear2;
    }

    public void setFixedAssetCoverageRatioLastYear2(String FixedAssetCoverageRatioLastYear2) {
        this.FixedAssetCoverageRatioLastYear2 = FixedAssetCoverageRatioLastYear2;
    }

    @XmlElement(name = "FixedAssetCoverageRatioCurrentYear")
    public String getFixedAssetCoverageRatioCurrentYear() {
        return FixedAssetCoverageRatioCurrentYear;
    }

    public void setFixedAssetCoverageRatioCurrentYear(String FixedAssetCoverageRatioCurrentYear) {
        this.FixedAssetCoverageRatioCurrentYear = FixedAssetCoverageRatioCurrentYear;
    }

    @XmlElement(name = "FixedAssetCoverageRatioProjectedNextYear1")
    public String getFixedAssetCoverageRatioProjectedNextYear1() {
        return FixedAssetCoverageRatioProjectedNextYear1;
    }

    public void setFixedAssetCoverageRatioProjectedNextYear1(String FixedAssetCoverageRatioProjectedNextYear1) {
        this.FixedAssetCoverageRatioProjectedNextYear1 = FixedAssetCoverageRatioProjectedNextYear1;
    }

    @XmlElement(name = "FixedAssetCoverageRatioProjectedNextYear2")
    public String getFixedAssetCoverageRatioProjectedNextYear2() {
        return FixedAssetCoverageRatioProjectedNextYear2;
    }

    public void setFixedAssetCoverageRatioProjectedNextYear2(String FixedAssetCoverageRatioProjectedNextYear2) {
        this.FixedAssetCoverageRatioProjectedNextYear2 = FixedAssetCoverageRatioProjectedNextYear2;
    }

    @XmlElement(name = "FixedAssetCoverageRatioProjectedNextYear3")
    public String getFixedAssetCoverageRatioProjectedNextYear3() {
        return FixedAssetCoverageRatioProjectedNextYear3;
    }

    public void setFixedAssetCoverageRatioProjectedNextYear3(String FixedAssetCoverageRatioProjectedNextYear3) {
        this.FixedAssetCoverageRatioProjectedNextYear3 = FixedAssetCoverageRatioProjectedNextYear3;
    }

    @XmlElement(name = "CommentOnFinancialParametersBenchmarkValues")
    public String getCommentOnFinancialParametersBenchmarkValues() {
        return CommentOnFinancialParametersBenchmarkValues;
    }

    public void setCommentOnFinancialParametersBenchmarkValues(String CommentOnFinancialParametersBenchmarkValues) {
        this.CommentOnFinancialParametersBenchmarkValues = CommentOnFinancialParametersBenchmarkValues;
    }

    @XmlElement(name = "CommentOnFinancialParametersLastYear1")
    public String getCommentOnFinancialParametersLastYear1() {
        return CommentOnFinancialParametersLastYear1;
    }

    public void setCommentOnFinancialParametersLastYear1(String CommentOnFinancialParametersLastYear1) {
        this.CommentOnFinancialParametersLastYear1 = CommentOnFinancialParametersLastYear1;
    }

    @XmlElement(name = "CommentOnFinancialParametersLastYear2")
    public String getCommentOnFinancialParametersLastYear2() {
        return CommentOnFinancialParametersLastYear2;
    }

    public void setCommentOnFinancialParametersLastYear2(String CommentOnFinancialParametersLastYear2) {
        this.CommentOnFinancialParametersLastYear2 = CommentOnFinancialParametersLastYear2;
    }

    @XmlElement(name = "CommentOnFinancialParametersCurrentYear")
    public String getCommentOnFinancialParametersCurrentYear() {
        return CommentOnFinancialParametersCurrentYear;
    }

    public void setCommentOnFinancialParametersCurrentYear(String CommentOnFinancialParametersCurrentYear) {
        this.CommentOnFinancialParametersCurrentYear = CommentOnFinancialParametersCurrentYear;
    }

    @XmlElement(name = "CommentOnFinancialParametersProjectedNextYear1")
    public String getCommentOnFinancialParametersProjectedNextYear1() {
        return CommentOnFinancialParametersProjectedNextYear1;
    }

    public void setCommentOnFinancialParametersProjectedNextYear1(String CommentOnFinancialParametersProjectedNextYear1) {
        this.CommentOnFinancialParametersProjectedNextYear1 = CommentOnFinancialParametersProjectedNextYear1;
    }

    @XmlElement(name = "CommentOnFinancialParametersProjectedNextYear2")
    public String getCommentOnFinancialParametersProjectedNextYear2() {
        return CommentOnFinancialParametersProjectedNextYear2;
    }

    public void setCommentOnFinancialParametersProjectedNextYear2(String CommentOnFinancialParametersProjectedNextYear2) {
        this.CommentOnFinancialParametersProjectedNextYear2 = CommentOnFinancialParametersProjectedNextYear2;
    }

    @XmlElement(name = "CommentOnFinancialParametersProjectedNextYear3")
    public String getCommentOnFinancialParametersProjectedNextYear3() {
        return CommentOnFinancialParametersProjectedNextYear3;
    }

    public void setCommentOnFinancialParametersProjectedNextYear3(String CommentOnFinancialParametersProjectedNextYear3) {
        this.CommentOnFinancialParametersProjectedNextYear3 = CommentOnFinancialParametersProjectedNextYear3;
    }

    @XmlElement(name = "CostOfLandAndBuilding")
    public String getCostOfLandAndBuilding() {
        return CostOfLandAndBuilding;
    }

    public void setCostOfLandAndBuilding(String CostOfLandAndBuilding) {
        this.CostOfLandAndBuilding = CostOfLandAndBuilding;
    }

    @XmlElement(name = "CostOfPlantAndMachinery")
    public String getCostOfPlantAndMachinery() {
        return CostOfPlantAndMachinery;
    }

    public void setCostOfPlantAndMachinery(String CostOfPlantAndMachinery) {
        this.CostOfPlantAndMachinery = CostOfPlantAndMachinery;
    }

    @XmlElement(name = "CostOfOtherFixedAssets")
    public String getCostOfOtherFixedAssets() {
        return CostOfOtherFixedAssets;
    }

    public void setCostOfOtherFixedAssets(String CostOfOtherFixedAssets) {
        this.CostOfOtherFixedAssets = CostOfOtherFixedAssets;
    }

    @XmlElement(name = "MarginMoneyOfWorkingCapital")
    public String getMarginMoneyOfWorkingCapital() {
        return MarginMoneyOfWorkingCapital;
    }

    public void setMarginMoneyOfWorkingCapital(String MarginMoneyOfWorkingCapital) {
        this.MarginMoneyOfWorkingCapital = MarginMoneyOfWorkingCapital;
    }

    @XmlElement(name = "ProvisionForContingencies")
    public String getProvisionForContingencies() {
        return ProvisionForContingencies;
    }

    public void setProvisionForContingencies(String ProvisionForContingencies) {
        this.ProvisionForContingencies = ProvisionForContingencies;
    }

    @XmlElement(name = "PreoperativeExpenses")
    public String getPreoperativeExpenses() {
        return PreoperativeExpenses;
    }

    public void setPreoperativeExpenses(String PreoperativeExpenses) {
        this.PreoperativeExpenses = PreoperativeExpenses;
    }

    @XmlElement(name = "TotalCostOfProject")
    public String getTotalCostOfProject() {
        return TotalCostOfProject;
    }

    public void setTotalCostOfProject(String TotalCostOfProject) {
        this.TotalCostOfProject = TotalCostOfProject;
    }

    @XmlElement(name = "PromotersCapital")
    public String getPromotersCapital() {
        return PromotersCapital;
    }

    public void setPromotersCapital(String PromotersCapital) {
        this.PromotersCapital = PromotersCapital;
    }

    @XmlElement(name = "PromotersTermLoan")
    public String getPromotersTermLoan() {
        return PromotersTermLoan;
    }

    public void setPromotersTermLoan(String PromotersTermLoan) {
        this.PromotersTermLoan = PromotersTermLoan;
    }

    @XmlElement(name = "TotalMeansOfFinance")
    public String getTotalMeansOfFinance() {
        return TotalMeansOfFinance;
    }

    public void setTotalMeansOfFinance(String TotalMeansOfFinance) {
        this.TotalMeansOfFinance = TotalMeansOfFinance;
    }

    @XmlElement(name = "RepaymentAverageDSCR")
    public String getRepaymentAverageDSCR() {
        return RepaymentAverageDSCR;
    }

    public void setRepaymentAverageDSCR(String RepaymentAverageDSCR) {
        this.RepaymentAverageDSCR = RepaymentAverageDSCR;
    }

    @XmlElement(name = "RepaymentPeriod")
    public String getRepaymentPeriod() {
        return RepaymentPeriod;
    }

    public void setRepaymentPeriod(String RepaymentPeriod) {
        this.RepaymentPeriod = RepaymentPeriod;
    }

    @XmlElement(name = "NetProfit_Projected_FY1")
    public String getNetProfit_Projected_FY1() {
        return NetProfit_Projected_FY1;
    }

    public void setNetProfit_Projected_FY1(String NetProfit_Projected_FY1) {
        this.NetProfit_Projected_FY1 = NetProfit_Projected_FY1;
    }

    @XmlElement(name = "NetProfit_Projected_FY2")
    public String getNetProfit_Projected_FY2() {
        return NetProfit_Projected_FY2;
    }

    public void setNetProfit_Projected_FY2(String NetProfit_Projected_FY2) {
        this.NetProfit_Projected_FY2 = NetProfit_Projected_FY2;
    }

    @XmlElement(name = "NetProfit_Projected_FY3")
    public String getNetProfit_Projected_FY3() {
        return NetProfit_Projected_FY3;
    }

    public void setNetProfit_Projected_FY3(String NetProfit_Projected_FY3) {
        this.NetProfit_Projected_FY3 = NetProfit_Projected_FY3;
    }

    @XmlElement(name = "NetProfit_Projected_FY4")
    public String getNetProfit_Projected_FY4() {
        return NetProfit_Projected_FY4;
    }

    public void setNetProfit_Projected_FY4(String NetProfit_Projected_FY4) {
        this.NetProfit_Projected_FY4 = NetProfit_Projected_FY4;
    }

    @XmlElement(name = "NetProfit_Projected_FY5")
    public String getNetProfit_Projected_FY5() {
        return NetProfit_Projected_FY5;
    }

    public void setNetProfit_Projected_FY5(String NetProfit_Projected_FY5) {
        this.NetProfit_Projected_FY5 = NetProfit_Projected_FY5;
    }

    @XmlElement(name = "InterestOnTermLoan_Projected_FY1")
    public String getInterestOnTermLoan_Projected_FY1() {
        return InterestOnTermLoan_Projected_FY1;
    }

    public void setInterestOnTermLoan_Projected_FY1(String InterestOnTermLoan_Projected_FY1) {
        this.InterestOnTermLoan_Projected_FY1 = InterestOnTermLoan_Projected_FY1;
    }

    @XmlElement(name = "InterestOnTermLoan_Projected_FY2")
    public String getInterestOnTermLoan_Projected_FY2() {
        return InterestOnTermLoan_Projected_FY2;
    }

    public void setInterestOnTermLoan_Projected_FY2(String InterestOnTermLoan_Projected_FY2) {
        this.InterestOnTermLoan_Projected_FY2 = InterestOnTermLoan_Projected_FY2;
    }

    @XmlElement(name = "InterestOnTermLoan_Projected_FY3")
    public String getInterestOnTermLoan_Projected_FY3() {
        return InterestOnTermLoan_Projected_FY3;
    }

    public void setInterestOnTermLoan_Projected_FY3(String InterestOnTermLoan_Projected_FY3) {
        this.InterestOnTermLoan_Projected_FY3 = InterestOnTermLoan_Projected_FY3;
    }

    @XmlElement(name = "InterestOnTermLoan_Projected_FY4")
    public String getInterestOnTermLoan_Projected_FY4() {
        return InterestOnTermLoan_Projected_FY4;
    }

    public void setInterestOnTermLoan_Projected_FY4(String InterestOnTermLoan_Projected_FY4) {
        this.InterestOnTermLoan_Projected_FY4 = InterestOnTermLoan_Projected_FY4;
    }

    @XmlElement(name = "InterestOnTermLoan_Projected_FY5")
    public String getInterestOnTermLoan_Projected_FY5() {
        return InterestOnTermLoan_Projected_FY5;
    }

    public void setInterestOnTermLoan_Projected_FY5(String InterestOnTermLoan_Projected_FY5) {
        this.InterestOnTermLoan_Projected_FY5 = InterestOnTermLoan_Projected_FY5;
    }

    @XmlElement(name = "DepreciationAndPreoperative_Projected_FY1")
    public String getDepreciationAndPreoperative_Projected_FY1() {
        return DepreciationAndPreoperative_Projected_FY1;
    }

    public void setDepreciationAndPreoperative_Projected_FY1(String DepreciationAndPreoperative_Projected_FY1) {
        this.DepreciationAndPreoperative_Projected_FY1 = DepreciationAndPreoperative_Projected_FY1;
    }

    @XmlElement(name = "DepreciationAndPreoperative_Projected_FY2")
    public String getDepreciationAndPreoperative_Projected_FY2() {
        return DepreciationAndPreoperative_Projected_FY2;
    }

    public void setDepreciationAndPreoperative_Projected_FY2(String DepreciationAndPreoperative_Projected_FY2) {
        this.DepreciationAndPreoperative_Projected_FY2 = DepreciationAndPreoperative_Projected_FY2;
    }

    @XmlElement(name = "DepreciationAndPreoperative_Projected_FY3")
    public String getDepreciationAndPreoperative_Projected_FY3() {
        return DepreciationAndPreoperative_Projected_FY3;
    }

    public void setDepreciationAndPreoperative_Projected_FY3(String DepreciationAndPreoperative_Projected_FY3) {
        this.DepreciationAndPreoperative_Projected_FY3 = DepreciationAndPreoperative_Projected_FY3;
    }

    @XmlElement(name = "DepreciationAndPreoperative_Projected_FY4")
    public String getDepreciationAndPreoperative_Projected_FY4() {
        return DepreciationAndPreoperative_Projected_FY4;
    }

    public void setDepreciationAndPreoperative_Projected_FY4(String DepreciationAndPreoperative_Projected_FY4) {
        this.DepreciationAndPreoperative_Projected_FY4 = DepreciationAndPreoperative_Projected_FY4;
    }

    @XmlElement(name = "DepreciationAndPreoperative_Projected_FY5")
    public String getDepreciationAndPreoperative_Projected_FY5() {
        return DepreciationAndPreoperative_Projected_FY5;
    }

    public void setDepreciationAndPreoperative_Projected_FY5(String DepreciationAndPreoperative_Projected_FY5) {
        this.DepreciationAndPreoperative_Projected_FY5 = DepreciationAndPreoperative_Projected_FY5;
    }


    @XmlElement(name = "Total_A_Projected_FY1")
    public String getTotal_A_Projected_FY1() {
        return Total_A_Projected_FY1;
    }

    public void setTotal_A_Projected_FY1(String Total_A_Projected_FY1) {
        this.Total_A_Projected_FY1 = Total_A_Projected_FY1;
    }

    @XmlElement(name = "Total_A_Projected_FY2")
    public String getTotal_A_Projected_FY2() {
        return Total_A_Projected_FY2;
    }

    public void setTotal_A_Projected_FY2(String Total_A_Projected_FY2) {
        this.Total_A_Projected_FY2 = Total_A_Projected_FY2;
    }

    @XmlElement(name = "Total_A_Projected_FY3")
    public String getTotal_A_Projected_FY3() {
        return Total_A_Projected_FY3;
    }

    public void setTotal_A_Projected_FY3(String Total_A_Projected_FY3) {
        this.Total_A_Projected_FY3 = Total_A_Projected_FY3;
    }

    @XmlElement(name = "Total_A_Projected_FY4")
    public String getTotal_A_Projected_FY4() {
        return Total_A_Projected_FY4;
    }

    public void setTotal_A_Projected_FY4(String Total_A_Projected_FY4) {
        this.Total_A_Projected_FY4 = Total_A_Projected_FY4;
    }

    @XmlElement(name = "Total_A_Projected_FY5")
    public String getTotal_A_Projected_FY5() {
        return Total_A_Projected_FY5;
    }

    public void setTotal_A_Projected_FY5(String Total_A_Projected_FY5) {
        this.Total_A_Projected_FY5 = Total_A_Projected_FY5;
    }
    
    @XmlElement(name = "PaymentTowardsPrincipal_Projected_FY1")
    public String getPaymentTowardsPrincipal_Projected_FY1() {
        return PaymentTowardsPrincipal_Projected_FY1;
    }

    public void setPaymentTowardsPrincipal_Projected_FY1(String PaymentTowardsPrincipal_Projected_FY1) {
        this.PaymentTowardsPrincipal_Projected_FY1 = PaymentTowardsPrincipal_Projected_FY1;
    }

    @XmlElement(name = "PaymentTowardsPrincipal_Projected_FY2")
    public String getPaymentTowardsPrincipal_Projected_FY2() {
        return PaymentTowardsPrincipal_Projected_FY2;
    }

    public void setPaymentTowardsPrincipal_Projected_FY2(String PaymentTowardsPrincipal_Projected_FY2) {
        this.PaymentTowardsPrincipal_Projected_FY2 = PaymentTowardsPrincipal_Projected_FY2;
    }

    @XmlElement(name = "PaymentTowardsPrincipal_Projected_FY3")
    public String getPaymentTowardsPrincipal_Projected_FY3() {
        return PaymentTowardsPrincipal_Projected_FY3;
    }

    public void setPaymentTowardsPrincipal_Projected_FY3(String PaymentTowardsPrincipal_Projected_FY3) {
        this.PaymentTowardsPrincipal_Projected_FY3 = PaymentTowardsPrincipal_Projected_FY3;
    }

    @XmlElement(name = "PaymentTowardsPrincipal_Projected_FY4")
    public String getPaymentTowardsPrincipal_Projected_FY4() {
        return PaymentTowardsPrincipal_Projected_FY4;
    }

    public void setPaymentTowardsPrincipal_Projected_FY4(String PaymentTowardsPrincipal_Projected_FY4) {
        this.PaymentTowardsPrincipal_Projected_FY4 = PaymentTowardsPrincipal_Projected_FY4;
    }

    @XmlElement(name = "PaymentTowardsPrincipal_Projected_FY5")
    public String getPaymentTowardsPrincipal_Projected_FY5() {
        return PaymentTowardsPrincipal_Projected_FY5;
    }

    public void setPaymentTowardsPrincipal_Projected_FY5(String PaymentTowardsPrincipal_Projected_FY5) {
        this.PaymentTowardsPrincipal_Projected_FY5 = PaymentTowardsPrincipal_Projected_FY5;
    }

    @XmlElement(name = "PaymentTowardsInterest_Projected_FY1")
    public String getPaymentTowardsInterest_Projected_FY1() {
        return PaymentTowardsInterest_Projected_FY1;
    }

    public void setPaymentTowardsInterest_Projected_FY1(String PaymentTowardsInterest_Projected_FY1) {
        this.PaymentTowardsInterest_Projected_FY1 = PaymentTowardsInterest_Projected_FY1;
    }

    @XmlElement(name = "PaymentTowardsInterest_Projected_FY2")
    public String getPaymentTowardsInterest_Projected_FY2() {
        return PaymentTowardsInterest_Projected_FY2;
    }

    public void setPaymentTowardsInterest_Projected_FY2(String PaymentTowardsInterest_Projected_FY2) {
        this.PaymentTowardsInterest_Projected_FY2 = PaymentTowardsInterest_Projected_FY2;
    }

    @XmlElement(name = "PaymentTowardsInterest_Projected_FY3")
    public String getPaymentTowardsInterest_Projected_FY3() {
        return PaymentTowardsInterest_Projected_FY3;
    }

    public void setPaymentTowardsInterest_Projected_FY3(String PaymentTowardsInterest_Projected_FY3) {
        this.PaymentTowardsInterest_Projected_FY3 = PaymentTowardsInterest_Projected_FY3;
    }

    @XmlElement(name = "PaymentTowardsInterest_Projected_FY4")
    public String getPaymentTowardsInterest_Projected_FY4() {
        return PaymentTowardsInterest_Projected_FY4;
    }

    public void setPaymentTowardsInterest_Projected_FY4(String PaymentTowardsInterest_Projected_FY4) {
        this.PaymentTowardsInterest_Projected_FY4 = PaymentTowardsInterest_Projected_FY4;
    }

    @XmlElement(name = "PaymentTowardsInterest_Projected_FY5")
    public String getPaymentTowardsInterest_Projected_FY5() {
        return PaymentTowardsInterest_Projected_FY5;
    }

    public void setPaymentTowardsInterest_Projected_FY5(String PaymentTowardsInterest_Projected_FY5) {
        this.PaymentTowardsInterest_Projected_FY5 = PaymentTowardsInterest_Projected_FY5;
    }

    @XmlElement(name = "Total_B_Projected_FY1")
    public String getTotal_B_Projected_FY1() {
        return Total_B_Projected_FY1;
    }

    public void setTotal_B_Projected_FY1(String Total_B_Projected_FY1) {
        this.Total_B_Projected_FY1 = Total_B_Projected_FY1;
    }

    @XmlElement(name = "Total_B_Projected_FY2")
    public String getTotal_B_Projected_FY2() {
        return Total_B_Projected_FY2;
    }

    public void setTotal_B_Projected_FY2(String Total_B_Projected_FY2) {
        this.Total_B_Projected_FY2 = Total_B_Projected_FY2;
    }

    @XmlElement(name = "Total_B_Projected_FY3")
    public String getTotal_B_Projected_FY3() {
        return Total_B_Projected_FY3;
    }

    public void setTotal_B_Projected_FY3(String Total_B_Projected_FY3) {
        this.Total_B_Projected_FY3 = Total_B_Projected_FY3;
    }

    @XmlElement(name = "Total_B_Projected_FY4")
    public String getTotal_B_Projected_FY4() {
        return Total_B_Projected_FY4;
    }

    public void setTotal_B_Projected_FY4(String Total_B_Projected_FY4) {
        this.Total_B_Projected_FY4 = Total_B_Projected_FY4;
    }

    @XmlElement(name = "Total_B_Projected_FY5")
    public String getTotal_B_Projected_FY5() {
        return Total_B_Projected_FY5;
    }

    public void setTotal_B_Projected_FY5(String Total_B_Projected_FY5) {
        this.Total_B_Projected_FY5 = Total_B_Projected_FY5;
    }

    @XmlElement(name = "DSCR_Projected_FY1")
    public String getDSCR_Projected_FY1() {
        return DSCR_Projected_FY1;
    }

    public void setDSCR_Projected_FY1(String DSCR_Projected_FY1) {
        this.DSCR_Projected_FY1 = DSCR_Projected_FY1;
    }

    @XmlElement(name = "DSCR_Projected_FY2")
    public String getDSCR_Projected_FY2() {
        return DSCR_Projected_FY2;
    }

    public void setDSCR_Projected_FY2(String DSCR_Projected_FY2) {
        this.DSCR_Projected_FY2 = DSCR_Projected_FY2;
    }

    @XmlElement(name = "DSCR_Projected_FY3")
    public String getDSCR_Projected_FY3() {
        return DSCR_Projected_FY3;
    }

    public void setDSCR_Projected_FY3(String DSCR_Projected_FY3) {
        this.DSCR_Projected_FY3 = DSCR_Projected_FY3;
    }

    @XmlElement(name = "DSCR_Projected_FY4")
    public String getDSCR_Projected_FY4() {
        return DSCR_Projected_FY4;
    }

    public void setDSCR_Projected_FY4(String DSCR_Projected_FY4) {
        this.DSCR_Projected_FY4 = DSCR_Projected_FY4;
    }

    @XmlElement(name = "DSCR_Projected_FY5")
    public String getDSCR_Projected_FY5() {
        return DSCR_Projected_FY5;
    }

    public void setDSCR_Projected_FY5(String DSCR_Projected_FY5) {
        this.DSCR_Projected_FY5 = DSCR_Projected_FY5;
    }
    
    @XmlElement(name = "AverageDSCR")
    public String getAverageDSCR() {
        return AverageDSCR;
    }

    public void setAverageDSCR(String AverageDSCR) {
        this.AverageDSCR = AverageDSCR;
    }

    @XmlElement(name = "RepaymentObligation")
    public String getRepaymentObligation() {
        return RepaymentObligation;
    }

    public void setRepaymentObligation(String RepaymentObligation) {
        this.RepaymentObligation = RepaymentObligation;
    }

    @XmlElement(name = "PromissoryNote_AmountCoveredDocument")
    public String getPromissoryNote_AmountCoveredDocument() {
        return PromissoryNote_AmountCoveredDocument;
    }

    public void setPromissoryNote_AmountCoveredDocument(String PromissoryNote_AmountCoveredDocument) {
        this.PromissoryNote_AmountCoveredDocument = PromissoryNote_AmountCoveredDocument;
    }

    @XmlElement(name = "PromissoryNote_DateOfExecution")
    public String getPromissoryNote_DateOfExecution() {
        return PromissoryNote_DateOfExecution;
    }

    public void setPromissoryNote_DateOfExecution(String PromissoryNote_DateOfExecution) {
        this.PromissoryNote_DateOfExecution = PromissoryNote_DateOfExecution;
    }

    @XmlElement(name = "PromissoryNote_ExecutedBy")
    public String getPromissoryNote_ExecutedBy() {
        return PromissoryNote_ExecutedBy;
    }

    public void setPromissoryNote_ExecutedBy(String PromissoryNote_ExecutedBy) {
        this.PromissoryNote_ExecutedBy = PromissoryNote_ExecutedBy;
    }

    @XmlElement(name = "TermLoanAgreement_AmountCoveredDocument")
    public String getTermLoanAgreement_AmountCoveredDocument() {
        return TermLoanAgreement_AmountCoveredDocument;
    }

    public void setTermLoanAgreement_AmountCoveredDocument(String TermLoanAgreement_AmountCoveredDocument) {
        this.TermLoanAgreement_AmountCoveredDocument = TermLoanAgreement_AmountCoveredDocument;
    }

    @XmlElement(name = "TermLoanAgreement_DateOfExecution")
    public String getTermLoanAgreement_DateOfExecution() {
        return TermLoanAgreement_DateOfExecution;
    }

    public void setTermLoanAgreement_DateOfExecution(String TermLoanAgreement_DateOfExecution) {
        this.TermLoanAgreement_DateOfExecution = TermLoanAgreement_DateOfExecution;
    }

    @XmlElement(name = "TermLoanAgreement_ExecutedBy")
    public String getTermLoanAgreement_ExecutedBy() {
        return TermLoanAgreement_ExecutedBy;
    }

    public void setTermLoanAgreement_ExecutedBy(String TermLoanAgreement_ExecutedBy) {
        this.TermLoanAgreement_ExecutedBy = TermLoanAgreement_ExecutedBy;
    }

    @XmlElement(name = "HypOfPlantAndMachinery_AmountCoveredDocument")
    public String getHypOfPlantAndMachinery_AmountCoveredDocument() {
        return HypOfPlantAndMachinery_AmountCoveredDocument;
    }

    public void setHypOfPlantAndMachinery_AmountCoveredDocument(String HypOfPlantAndMachinery_AmountCoveredDocument) {
        this.HypOfPlantAndMachinery_AmountCoveredDocument = HypOfPlantAndMachinery_AmountCoveredDocument;
    }

    @XmlElement(name = "HypOfPlantAndMachinery_DateOfExecution")
    public String getHypOfPlantAndMachinery_DateOfExecution() {
        return HypOfPlantAndMachinery_DateOfExecution;
    }

    public void setHypOfPlantAndMachinery_DateOfExecution(String HypOfPlantAndMachinery_DateOfExecution) {
        this.HypOfPlantAndMachinery_DateOfExecution = HypOfPlantAndMachinery_DateOfExecution;
    }

    @XmlElement(name = "HypOfPlantAndMachinery_ExecutedBy")
    public String getHypOfPlantAndMachinery_ExecutedBy() {
        return HypOfPlantAndMachinery_ExecutedBy;
    }

    public void setHypOfPlantAndMachinery_ExecutedBy(String HypOfPlantAndMachinery_ExecutedBy) {
        this.HypOfPlantAndMachinery_ExecutedBy = HypOfPlantAndMachinery_ExecutedBy;
    }

    @XmlElement(name = "HypOfStockAndReceivable_AmountCoveredDocument")
    public String getHypOfStockAndReceivable_AmountCoveredDocument() {
        return HypOfStockAndReceivable_AmountCoveredDocument;
    }

    public void setHypOfStockAndReceivable_AmountCoveredDocument(String HypOfStockAndReceivable_AmountCoveredDocument) {
        this.HypOfStockAndReceivable_AmountCoveredDocument = HypOfStockAndReceivable_AmountCoveredDocument;
    }

    @XmlElement(name = "HypOfStockAndReceivable_DateOfExecution")
    public String getHypOfStockAndReceivable_DateOfExecution() {
        return HypOfStockAndReceivable_DateOfExecution;
    }

    public void setHypOfStockAndReceivable_DateOfExecution(String HypOfStockAndReceivable_DateOfExecution) {
        this.HypOfStockAndReceivable_DateOfExecution = HypOfStockAndReceivable_DateOfExecution;
    }

    @XmlElement(name = "HypOfStockAndReceivable_ExecutedBy")
    public String getHypOfStockAndReceivable_ExecutedBy() {
        return HypOfStockAndReceivable_ExecutedBy;
    }

    public void setHypOfStockAndReceivable_ExecutedBy(String HypOfStockAndReceivable_ExecutedBy) {
        this.HypOfStockAndReceivable_ExecutedBy = HypOfStockAndReceivable_ExecutedBy;
    }

    @XmlElement(name = "PersonalGuarantee_AmountCoveredDocument")
    public String getPersonalGuarantee_AmountCoveredDocument() {
        return PersonalGuarantee_AmountCoveredDocument;
    }

    public void setPersonalGuarantee_AmountCoveredDocument(String PersonalGuarantee_AmountCoveredDocument) {
        this.PersonalGuarantee_AmountCoveredDocument = PersonalGuarantee_AmountCoveredDocument;
    }

    @XmlElement(name = "PersonalGuarantee_DateOfExecution")
    public String getPersonalGuarantee_DateOfExecution() {
        return PersonalGuarantee_DateOfExecution;
    }

    public void setPersonalGuarantee_DateOfExecution(String PersonalGuarantee_DateOfExecution) {
        this.PersonalGuarantee_DateOfExecution = PersonalGuarantee_DateOfExecution;
    }

    @XmlElement(name = "PersonalGuarantee_ExecutedBy")
    public String getPersonalGuarantee_ExecutedBy() {
        return PersonalGuarantee_ExecutedBy;
    }

    public void setPersonalGuarantee_ExecutedBy(String PersonalGuarantee_ExecutedBy) {
        this.PersonalGuarantee_ExecutedBy = PersonalGuarantee_ExecutedBy;
    }

    @XmlElement(name = "PersonalGuarantee_ReasonsOfDeficiencyIfAny")
    public String getPersonalGuarantee_ReasonsOfDeficiencyIfAny() {
        return PersonalGuarantee_ReasonsOfDeficiencyIfAny;
    }

    public void setPersonalGuarantee_ReasonsOfDeficiencyIfAny(String PersonalGuarantee_ReasonsOfDeficiencyIfAny) {
        this.PersonalGuarantee_ReasonsOfDeficiencyIfAny = PersonalGuarantee_ReasonsOfDeficiencyIfAny;
    }

    @XmlElement(name = "Stock_WhetherWthBankClause")
    public String getStock_WhetherWthBankClause() {
        return Stock_WhetherWthBankClause;
    }

    public void setStock_WhetherWthBankClause(String Stock_WhetherWthBankClause) {
        this.Stock_WhetherWthBankClause = Stock_WhetherWthBankClause;
    }

    @XmlElement(name = "Stock_AmountCoveredByInsurance")
    public String getStock_AmountCoveredByInsurance() {
        return Stock_AmountCoveredByInsurance;
    }

    public void setStock_AmountCoveredByInsurance(String Stock_AmountCoveredByInsurance) {
        this.Stock_AmountCoveredByInsurance = Stock_AmountCoveredByInsurance;
    }

    @XmlElement(name = "Stock_ValidUpto")
    public String getStock_ValidUpto() {
        return Stock_ValidUpto;
    }

    public void setStock_ValidUpto(String Stock_ValidUpto) {
        this.Stock_ValidUpto = Stock_ValidUpto;
    }

    @XmlElement(name = "Stock_NameOfTheCompany")
    public String getStock_NameOfTheCompany() {
        return Stock_NameOfTheCompany;
    }

    public void setStock_NameOfTheCompany(String Stock_NameOfTheCompany) {
        this.Stock_NameOfTheCompany = Stock_NameOfTheCompany;
    }

    @XmlElement(name = "PlantMachinery_WhetherWthBankClause")
    public String getPlantMachinery_WhetherWthBankClause() {
        return PlantMachinery_WhetherWthBankClause;
    }

    public void setPlantMachinery_WhetherWthBankClause(String PlantMachinery_WhetherWthBankClause) {
        this.PlantMachinery_WhetherWthBankClause = PlantMachinery_WhetherWthBankClause;
    }

    @XmlElement(name = "PlantMachinery_AmountCoveredByInsurance")
    public String getPlantMachinery_AmountCoveredByInsurance() {
        return PlantMachinery_AmountCoveredByInsurance;
    }

    public void setPlantMachinery_AmountCoveredByInsurance(String PlantMachinery_AmountCoveredByInsurance) {
        this.PlantMachinery_AmountCoveredByInsurance = PlantMachinery_AmountCoveredByInsurance;
    }

    @XmlElement(name = "PlantMachinery_ValidUpto")
    public String getPlantMachinery_ValidUpto() {
        return PlantMachinery_ValidUpto;
    }

    public void setPlantMachinery_ValidUpto(String PlantMachinery_ValidUpto) {
        this.PlantMachinery_ValidUpto = PlantMachinery_ValidUpto;
    }

    @XmlElement(name = "PlantMachinery_NameOfTheCompany")
    public String getPlantMachinery_NameOfTheCompany() {
        return PlantMachinery_NameOfTheCompany;
    }

    public void setPlantMachinery_NameOfTheCompany(String PlantMachinery_NameOfTheCompany) {
        this.PlantMachinery_NameOfTheCompany = PlantMachinery_NameOfTheCompany;
    }

    @XmlElement(name = "Others_WhetherWthBankClause")
    public String getOthers_WhetherWthBankClause() {
        return Others_WhetherWthBankClause;
    }

    public void setOthers_WhetherWthBankClause(String Others_WhetherWthBankClause) {
        this.Others_WhetherWthBankClause = Others_WhetherWthBankClause;
    }

    @XmlElement(name = "Others_AmountCoveredByInsurance")
    public String getOthers_AmountCoveredByInsurance() {
        return Others_AmountCoveredByInsurance;
    }

    public void setOthers_AmountCoveredByInsurance(String Others_AmountCoveredByInsurance) {
        this.Others_AmountCoveredByInsurance = Others_AmountCoveredByInsurance;
    }

    @XmlElement(name = "Others_ValidUpto")
    public String getOthers_ValidUpto() {
        return Others_ValidUpto;
    }

    public void setOthers_ValidUpto(String Others_ValidUpto) {
        this.Others_ValidUpto = Others_ValidUpto;
    }

    @XmlElement(name = "Others_NameOfTheCompany")
    public String getOthers_NameOfTheCompany() {
        return Others_NameOfTheCompany;
    }

    public void setOthers_NameOfTheCompany(String Others_NameOfTheCompany) {
        this.Others_NameOfTheCompany = Others_NameOfTheCompany;
    }

    @XmlElement(name = "LastYear_CreditRelationSince")
    public String getLastYear_CreditRelationSince() {
        return LastYear_CreditRelationSince;
    }

    public void setLastYear_CreditRelationSince(String LastYear_CreditRelationSince) {
        this.LastYear_CreditRelationSince = LastYear_CreditRelationSince;
    }

    @XmlElement(name = "LastYear_LastReviewOn")
    public String getLastYear_LastReviewOn() {
        return LastYear_LastReviewOn;
    }

    public void setLastYear_LastReviewOn(String LastYear_LastReviewOn) {
        this.LastYear_LastReviewOn = LastYear_LastReviewOn;
    }

    @XmlElement(name = "LastYear_InterestEarned")
    public String getLastYear_InterestEarned() {
        return LastYear_InterestEarned;
    }

    public void setLastYear_InterestEarned(String LastYear_InterestEarned) {
        this.LastYear_InterestEarned = LastYear_InterestEarned;
    }

    @XmlElement(name = "LastYear_CommissionEarned")
    public String getLastYear_CommissionEarned() {
        return LastYear_CommissionEarned;
    }

    public void setLastYear_CommissionEarned(String LastYear_CommissionEarned) {
        this.LastYear_CommissionEarned = LastYear_CommissionEarned;
    }

    @XmlElement(name = "LastYear_ServiceChargesAndOtherIncomeEarned")
    public String getLastYear_ServiceChargesAndOtherIncomeEarned() {
        return LastYear_ServiceChargesAndOtherIncomeEarned;
    }

    public void setLastYear_ServiceChargesAndOtherIncomeEarned(String LastYear_ServiceChargesAndOtherIncomeEarned) {
        this.LastYear_ServiceChargesAndOtherIncomeEarned = LastYear_ServiceChargesAndOtherIncomeEarned;
    }

    @XmlElement(name = "CurrentYear_CreditRelationSince")
    public String getCurrentYear_CreditRelationSince() {
        return CurrentYear_CreditRelationSince;
    }

    public void setCurrentYear_CreditRelationSince(String CurrentYear_CreditRelationSince) {
        this.CurrentYear_CreditRelationSince = CurrentYear_CreditRelationSince;
    }

    @XmlElement(name = "CurrentYear_LastReviewOn")
    public String getCurrentYear_LastReviewOn() {
        return CurrentYear_LastReviewOn;
    }

    public void setCurrentYear_LastReviewOn(String CurrentYear_LastReviewOn) {
        this.CurrentYear_LastReviewOn = CurrentYear_LastReviewOn;
    }

    @XmlElement(name = "CurrentYear_InterestEarned")
    public String getCurrentYear_InterestEarned() {
        return CurrentYear_InterestEarned;
    }

    public void setCurrentYear_InterestEarned(String CurrentYear_InterestEarned) {
        this.CurrentYear_InterestEarned = CurrentYear_InterestEarned;
    }

    @XmlElement(name = "CurrentYear_CommissionEarned")
    public String getCurrentYear_CommissionEarned() {
        return CurrentYear_CommissionEarned;
    }

    public void setCurrentYear_CommissionEarned(String CurrentYear_CommissionEarned) {
        this.CurrentYear_CommissionEarned = CurrentYear_CommissionEarned;
    }

    @XmlElement(name = "CurrentYear_ServiceChargesAndOtherIncomeEarned")
    public String getCurrentYear_ServiceChargesAndOtherIncomeEarned() {
        return CurrentYear_ServiceChargesAndOtherIncomeEarned;
    }

    public void setCurrentYear_ServiceChargesAndOtherIncomeEarned(String CurrentYear_ServiceChargesAndOtherIncomeEarned) {
        this.CurrentYear_ServiceChargesAndOtherIncomeEarned = CurrentYear_ServiceChargesAndOtherIncomeEarned;
    }

    @XmlElement(name = "ProofOfIdentity")
    public String getProofOfIdentity() {
        return ProofOfIdentity;
    }

    public void setProofOfIdentity(String ProofOfIdentity) {
        this.ProofOfIdentity = ProofOfIdentity;
    }

    @XmlElement(name = "ProofOfResidence")
    public String getProofOfResidence() {
        return ProofOfResidence;
    }

    public void setProofOfResidence(String ProofOfResidence) {
        this.ProofOfResidence = ProofOfResidence;
    }

    @XmlElement(name = "ProofOfCaste")
    public String getProofOfCaste() {
        return ProofOfCaste;
    }

    public void setProofOfCaste(String ProofOfCaste) {
        this.ProofOfCaste = ProofOfCaste;
    }

    @XmlElement(name = "ProofOfIdentityOrAddressOfTheBusiness")
    public String getProofOfIdentityOrAddressOfTheBusiness() {
        return ProofOfIdentityOrAddressOfTheBusiness;
    }

    public void setProofOfIdentityOrAddressOfTheBusiness(String ProofOfIdentityOrAddressOfTheBusiness) {
        this.ProofOfIdentityOrAddressOfTheBusiness = ProofOfIdentityOrAddressOfTheBusiness;
    }

    @XmlElement(name = "FinancialInstitution")
    public String getFinancialInstitution() {
        return FinancialInstitution;
    }

    public void setFinancialInstitution(String FinancialInstitution) {
        this.FinancialInstitution = FinancialInstitution;
    }

    @XmlElement(name = "StatementOfBankAccounts")
    public String getStatementOfBankAccounts() {
        return StatementOfBankAccounts;
    }

    public void setStatementOfBankAccounts(String StatementOfBankAccounts) {
        this.StatementOfBankAccounts = StatementOfBankAccounts;
    }

    @XmlElement(name = "LastTwoYearsBalanceSheets")
    public String getLastTwoYearsBalanceSheets() {
        return LastTwoYearsBalanceSheets;
    }

    public void setLastTwoYearsBalanceSheets(String LastTwoYearsBalanceSheets) {
        this.LastTwoYearsBalanceSheets = LastTwoYearsBalanceSheets;
    }

    @XmlElement(name = "ProjectedBalanceSheets")
    public String getProjectedBalanceSheets() {
        return ProjectedBalanceSheets;
    }

    public void setProjectedBalanceSheets(String ProjectedBalanceSheets) {
        this.ProjectedBalanceSheets = ProjectedBalanceSheets;
    }

    @XmlElement(name = "SalesAchieved")
    public String getSalesAchieved() {
        return SalesAchieved;
    }

    public void setSalesAchieved(String SalesAchieved) {
        this.SalesAchieved = SalesAchieved;
    }

    @XmlElement(name = "ProjectReport")
    public String getProjectReport() {
        return ProjectReport;
    }

    public void setProjectReport(String ProjectReport) {
        this.ProjectReport = ProjectReport;
    }

    @Override
    public String toString() {
        return "FXAppraisalPlusForm{" + "ApplicationIdPlus=" + ApplicationIdPlus + ", NameOfTheAccount=" + NameOfTheAccount + ", GeneralConstitution=" + GeneralConstitution + ", BookDebtOrganizationCode=" + BookDebtOrganizationCode + ", OccupationActivityCode=" + OccupationActivityCode + ", SectorCode=" + SectorCode + ", FullAddressOfTheService=" + FullAddressOfTheService + ", PhoneNumber=" + PhoneNumber + ", LandLine=" + LandLine + ", DateOfRegistration=" + DateOfRegistration + ", Partner1Name=" + Partner1Name + ", Partner1FatherOrHusbandName=" + Partner1FatherOrHusbandName + ", Partner1DateOfBirth=" + Partner1DateOfBirth + ", Partner1ResidenceOwnedOrNot=" + Partner1ResidenceOwnedOrNot + ", Partner1PhoneNumber=" + Partner1PhoneNumber + ", Partner1Sex=" + Partner1Sex + ", Partner1PANNumber=" + Partner1PANNumber + ", Partner1FullAddress=" + Partner1FullAddress + ", Partner1NetWorth=" + Partner1NetWorth + ", Partner2Name=" + Partner2Name + ", Partner2FatherOrHusbandName=" + Partner2FatherOrHusbandName + ", Partner2DateOfBirth=" + Partner2DateOfBirth + ", Partner2ResidenceOwnedOrNot=" + Partner2ResidenceOwnedOrNot + ", Partner2PhoneNumber=" + Partner2PhoneNumber + ", Partner2Sex=" + Partner2Sex + ", Partner2PANNumber=" + Partner2PANNumber + ", Partner2FullAddress=" + Partner2FullAddress + ", Partner2NetWorth=" + Partner2NetWorth + ", Partner3Name=" + Partner3Name + ", Partner3FatherOrHusbandName=" + Partner3FatherOrHusbandName + ", Partner3DateOfBirth=" + Partner3DateOfBirth + ", Partner3ResidenceOwnedOrNot=" + Partner3ResidenceOwnedOrNot + ", Partner3PhoneNumber=" + Partner3PhoneNumber + ", Partner3Sex=" + Partner3Sex + ", Partner3PANNumber=" + Partner3PANNumber + ", Partner3FullAddress=" + Partner3FullAddress + ", Partner3NetWorth=" + Partner3NetWorth + ", TradeLicenseOrShopRegistrationNo=" + TradeLicenseOrShopRegistrationNo + ", LicenceIssuingAuthority=" + LicenceIssuingAuthority + ", LicenceValidityPeriod=" + LicenceValidityPeriod + ", ReferenceName1=" + ReferenceName1 + ", ReferenceMobileNo1=" + ReferenceMobileNo1 + ", ReferenceName2=" + ReferenceName2 + ", ReferenceMobileNo2=" + ReferenceMobileNo2 + ", TermLoanExistingLimit=" + TermLoanExistingLimit + ", TermLoanOutStandingBalanceOnDate=" + TermLoanOutStandingBalanceOnDate + ", TermLoanSubLimitExisting=" + TermLoanSubLimitExisting + ", TermLoanSubLimitProposed=" + TermLoanSubLimitProposed + ", TermLoanRateOfInterestExisting=" + TermLoanRateOfInterestExisting + ", TermLoanRateOfInterestProposed=" + TermLoanRateOfInterestProposed + ", TermLoanPrimarySecurityExistingValue=" + TermLoanPrimarySecurityExistingValue + ", TermLoanPrimarySecurityProposedValue=" + TermLoanPrimarySecurityProposedValue + ", WorkingCapitalTermLoanExistingLimit=" + WorkingCapitalTermLoanExistingLimit + ", WorkingCapitalTermLoanOutStandingBalanceOnDate=" + WorkingCapitalTermLoanOutStandingBalanceOnDate + ", WorkingCapitalTermLoanSubLimitExisting=" + WorkingCapitalTermLoanSubLimitExisting + ", WorkingCapitalTermLoanSubLimitProposed=" + WorkingCapitalTermLoanSubLimitProposed + ", WorkingCapitalTermLoanRateOfInterestExisting=" + WorkingCapitalTermLoanRateOfInterestExisting + ", WorkingCapitalTermLoanRateOfInterestProposed=" + WorkingCapitalTermLoanRateOfInterestProposed + ", WorkingCapitalTermLoanPrimarySecurityExistingValue=" + WorkingCapitalTermLoanPrimarySecurityExistingValue + ", WorkingCapitalTermLoanPrimarySecurityProposedValue=" + WorkingCapitalTermLoanPrimarySecurityProposedValue + ", TotalExistingLimit=" + TotalExistingLimit + ", TotalOutStandingBalanceOnDate=" + TotalOutStandingBalanceOnDate + ", TotalSubLimitExisting=" + TotalSubLimitExisting + ", TotalSubLimitProposed=" + TotalSubLimitProposed + ", TotalRateOfInterestExisting=" + TotalRateOfInterestExisting + ", TotalRateOfInterestProposed=" + TotalRateOfInterestProposed + ", TotalPrimarySecurityExistingValue=" + TotalPrimarySecurityExistingValue + ", TotalPrimarySecurityProposedValue=" + TotalPrimarySecurityProposedValue + ", TangibleNetWorthBenchmarkValues=" + TangibleNetWorthBenchmarkValues + ", TangibleNetWorthLastYear1=" + TangibleNetWorthLastYear1 + ", TangibleNetWorthLastYear2=" + TangibleNetWorthLastYear2 + ", TangibleNetWorthCurrentYear=" + TangibleNetWorthCurrentYear + ", TangibleNetWorthProjectedNextYear1=" + TangibleNetWorthProjectedNextYear1 + ", TangibleNetWorthProjectedNextYear2=" + TangibleNetWorthProjectedNextYear2 + ", TangibleNetWorthProjectedNextYear3=" + TangibleNetWorthProjectedNextYear3 + ", TermLiabilitiesBenchmarkValues=" + TermLiabilitiesBenchmarkValues + ", TermLiabilitiesLastYear1=" + TermLiabilitiesLastYear1 + ", TermLiabilitiesLastYear2=" + TermLiabilitiesLastYear2 + ", TermLiabilitiesCurrentYear=" + TermLiabilitiesCurrentYear + ", TermLiabilitiesProjectedNextYear1=" + TermLiabilitiesProjectedNextYear1 + ", TermLiabilitiesProjectedNextYear2=" + TermLiabilitiesProjectedNextYear2 + ", TermLiabilitiesProjectedNextYear3=" + TermLiabilitiesProjectedNextYear3 + ", NetBlockBenchmarkValues=" + NetBlockBenchmarkValues + ", NetBlockLastYear1=" + NetBlockLastYear1 + ", NetBlockLastYear2=" + NetBlockLastYear2 + ", NetBlockCurrentYear=" + NetBlockCurrentYear + ", NetBlockProjectedNextYear1=" + NetBlockProjectedNextYear1 + ", NetBlockProjectedNextYear2=" + NetBlockProjectedNextYear2 + ", NetBlockProjectedNextYear3=" + NetBlockProjectedNextYear3 + ", NonCurrentAssetBenchmarkValues=" + NonCurrentAssetBenchmarkValues + ", NonCurrentAssetLastYear1=" + NonCurrentAssetLastYear1 + ", NonCurrentAssetLastYear2=" + NonCurrentAssetLastYear2 + ", NonCurrentAssetCurrentYear=" + NonCurrentAssetCurrentYear + ", NonCurrentAssetProjectedNextYear1=" + NonCurrentAssetProjectedNextYear1 + ", NonCurrentAssetProjectedNextYear2=" + NonCurrentAssetProjectedNextYear2 + ", NonCurrentAssetProjectedNextYear3=" + NonCurrentAssetProjectedNextYear3 + ", CurrentAssetBenchmarkValues=" + CurrentAssetBenchmarkValues + ", CurrentAssetLastYear1=" + CurrentAssetLastYear1 + ", CurrentAssetLastYear2=" + CurrentAssetLastYear2 + ", CurrentAssetCurrentYear=" + CurrentAssetCurrentYear + ", CurrentAssetProjectedNextYear1=" + CurrentAssetProjectedNextYear1 + ", CurrentAssetProjectedNextYear2=" + CurrentAssetProjectedNextYear2 + ", CurrentAssetProjectedNextYear3=" + CurrentAssetProjectedNextYear3 + ", CurrentLiabilitiesBenchmarkValues=" + CurrentLiabilitiesBenchmarkValues + ", CurrentLiabilitiesLastYear1=" + CurrentLiabilitiesLastYear1 + ", CurrentLiabilitiesLastYear2=" + CurrentLiabilitiesLastYear2 + ", CurrentLiabilitiesCurrentYear=" + CurrentLiabilitiesCurrentYear + ", CurrentLiabilitiesProjectedNextYear1=" + CurrentLiabilitiesProjectedNextYear1 + ", CurrentLiabilitiesProjectedNextYear2=" + CurrentLiabilitiesProjectedNextYear2 + ", CurrentLiabilitiesProjectedNextYear3=" + CurrentLiabilitiesProjectedNextYear3 + ", NetWorkingCapitalBenchmarkValues=" + NetWorkingCapitalBenchmarkValues + ", NetWorkingCapitalLastYear1=" + NetWorkingCapitalLastYear1 + ", NetWorkingCapitalLastYear2=" + NetWorkingCapitalLastYear2 + ", NetWorkingCapitalCurrentYear=" + NetWorkingCapitalCurrentYear + ", NetWorkingCapitalProjectedNextYear1=" + NetWorkingCapitalProjectedNextYear1 + ", NetWorkingCapitalProjectedNextYear2=" + NetWorkingCapitalProjectedNextYear2 + ", NetWorkingCapitalProjectedNextYear3=" + NetWorkingCapitalProjectedNextYear3 + ", NetSalesBenchmarkValues=" + NetSalesBenchmarkValues + ", NetSalesLastYear1=" + NetSalesLastYear1 + ", NetSalesLastYear2=" + NetSalesLastYear2 + ", NetSalesCurrentYear=" + NetSalesCurrentYear + ", NetSalesProjectedNextYear1=" + NetSalesProjectedNextYear1 + ", NetSalesProjectedNextYear2=" + NetSalesProjectedNextYear2 + ", NetSalesProjectedNextYear3=" + NetSalesProjectedNextYear3 + ", ProfitAfterTaxBenchmarkValues=" + ProfitAfterTaxBenchmarkValues + ", ProfitAfterTaxLastYear1=" + ProfitAfterTaxLastYear1 + ", ProfitAfterTaxLastYear2=" + ProfitAfterTaxLastYear2 + ", ProfitAfterTaxCurrentYear=" + ProfitAfterTaxCurrentYear + ", ProfitAfterTaxProjectedNextYear1=" + ProfitAfterTaxProjectedNextYear1 + ", ProfitAfterTaxProjectedNextYear2=" + ProfitAfterTaxProjectedNextYear2 + ", ProfitAfterTaxProjectedNextYear3=" + ProfitAfterTaxProjectedNextYear3 + ", CashGenerationBenchmarkValues=" + CashGenerationBenchmarkValues + ", CashGenerationLastYear1=" + CashGenerationLastYear1 + ", CashGenerationLastYear2=" + CashGenerationLastYear2 + ", CashGenerationCurrentYear=" + CashGenerationCurrentYear + ", CashGenerationProjectedNextYear1=" + CashGenerationProjectedNextYear1 + ", CashGenerationProjectedNextYear2=" + CashGenerationProjectedNextYear2 + ", CashGenerationProjectedNextYear3=" + CashGenerationProjectedNextYear3 + ", TotalOutstandingLiabilitiesLastYear1=" + TotalOutstandingLiabilitiesLastYear1 + ", TotalOutstandingLiabilitiesLastYear2=" + TotalOutstandingLiabilitiesLastYear2 + ", TotalOutstandingLiabilitiesCurrentYear=" + TotalOutstandingLiabilitiesCurrentYear + ", TotalOutstandingLiabilitiesProjectedNextYear1=" + TotalOutstandingLiabilitiesProjectedNextYear1 + ", TotalOutstandingLiabilitiesProjectedNextYear2=" + TotalOutstandingLiabilitiesProjectedNextYear2 + ", TotalOutstandingLiabilitiesProjectedNextYear3=" + TotalOutstandingLiabilitiesProjectedNextYear3 + ", CurrentRatioBenchmarkValues=" + CurrentRatioBenchmarkValues + ", CurrentRatioLastYear1=" + CurrentRatioLastYear1 + ", CurrentRatioLastYear2=" + CurrentRatioLastYear2 + ", CurrentRatioCurrentYear=" + CurrentRatioCurrentYear + ", CurrentRatioProjectedNextYear1=" + CurrentRatioProjectedNextYear1 + ", CurrentRatioProjectedNextYear2=" + CurrentRatioProjectedNextYear2 + ", CurrentRatioProjectedNextYear3=" + CurrentRatioProjectedNextYear3 + ", TOLorTNW_BenchmarkValues=" + TOLorTNW_BenchmarkValues + ", TOLorTNW_LastYear1=" + TOLorTNW_LastYear1 + ", TOLorTNW_LastYear2=" + TOLorTNW_LastYear2 + ", TOLorTNW_CurrentYear=" + TOLorTNW_CurrentYear + ", TOLorTNW_ProjectedNextYear1=" + TOLorTNW_ProjectedNextYear1 + ", TOLorTNW_ProjectedNextYear2=" + TOLorTNW_ProjectedNextYear2 + ", TOLorTNW_ProjectedNextYear3=" + TOLorTNW_ProjectedNextYear3 + ", FixedAssetCoverageRatioBenchmarkValues=" + FixedAssetCoverageRatioBenchmarkValues + ", FixedAssetCoverageRatioLastYear1=" + FixedAssetCoverageRatioLastYear1 + ", FixedAssetCoverageRatioLastYear2=" + FixedAssetCoverageRatioLastYear2 + ", FixedAssetCoverageRatioCurrentYear=" + FixedAssetCoverageRatioCurrentYear + ", FixedAssetCoverageRatioProjectedNextYear1=" + FixedAssetCoverageRatioProjectedNextYear1 + ", FixedAssetCoverageRatioProjectedNextYear2=" + FixedAssetCoverageRatioProjectedNextYear2 + ", FixedAssetCoverageRatioProjectedNextYear3=" + FixedAssetCoverageRatioProjectedNextYear3 + ", CommentOnFinancialParametersBenchmarkValues=" + CommentOnFinancialParametersBenchmarkValues + ", CommentOnFinancialParametersLastYear1=" + CommentOnFinancialParametersLastYear1 + ", CommentOnFinancialParametersLastYear2=" + CommentOnFinancialParametersLastYear2 + ", CommentOnFinancialParametersCurrentYear=" + CommentOnFinancialParametersCurrentYear + ", CommentOnFinancialParametersProjectedNextYear1=" + CommentOnFinancialParametersProjectedNextYear1 + ", CommentOnFinancialParametersProjectedNextYear2=" + CommentOnFinancialParametersProjectedNextYear2 + ", CommentOnFinancialParametersProjectedNextYear3=" + CommentOnFinancialParametersProjectedNextYear3 + ", CostOfLandAndBuilding=" + CostOfLandAndBuilding + ", CostOfPlantAndMachinery=" + CostOfPlantAndMachinery + ", CostOfOtherFixedAssets=" + CostOfOtherFixedAssets + ", MarginMoneyOfWorkingCapital=" + MarginMoneyOfWorkingCapital + ", ProvisionForContingencies=" + ProvisionForContingencies + ", PreoperativeExpenses=" + PreoperativeExpenses + ", TotalCostOfProject=" + TotalCostOfProject + ", PromotersCapital=" + PromotersCapital + ", PromotersTermLoan=" + PromotersTermLoan + ", TotalMeansOfFinance=" + TotalMeansOfFinance + ", RepaymentAverageDSCR=" + RepaymentAverageDSCR + ", RepaymentPeriod=" + RepaymentPeriod + ", NetProfit_Projected_FY1=" + NetProfit_Projected_FY1 + ", NetProfit_Projected_FY2=" + NetProfit_Projected_FY2 + ", NetProfit_Projected_FY3=" + NetProfit_Projected_FY3 + ", NetProfit_Projected_FY4=" + NetProfit_Projected_FY4 + ", NetProfit_Projected_FY5=" + NetProfit_Projected_FY5 + ", InterestOnTermLoan_Projected_FY1=" + InterestOnTermLoan_Projected_FY1 + ", InterestOnTermLoan_Projected_FY2=" + InterestOnTermLoan_Projected_FY2 + ", InterestOnTermLoan_Projected_FY3=" + InterestOnTermLoan_Projected_FY3 + ", InterestOnTermLoan_Projected_FY4=" + InterestOnTermLoan_Projected_FY4 + ", InterestOnTermLoan_Projected_FY5=" + InterestOnTermLoan_Projected_FY5 + ", DepreciationAndPreoperative_Projected_FY1=" + DepreciationAndPreoperative_Projected_FY1 + ", DepreciationAndPreoperative_Projected_FY2=" + DepreciationAndPreoperative_Projected_FY2 + ", DepreciationAndPreoperative_Projected_FY3=" + DepreciationAndPreoperative_Projected_FY3 + ", DepreciationAndPreoperative_Projected_FY4=" + DepreciationAndPreoperative_Projected_FY4 + ", DepreciationAndPreoperative_Projected_FY5=" + DepreciationAndPreoperative_Projected_FY5 + ", Total_A_Projected_FY1=" + Total_A_Projected_FY1 + ", Total_A_Projected_FY2=" + Total_A_Projected_FY2 + ", Total_A_Projected_FY3=" + Total_A_Projected_FY3 + ", Total_A_Projected_FY4=" + Total_A_Projected_FY4 + ", Total_A_Projected_FY5=" + Total_A_Projected_FY5 + ", PaymentTowardsPrincipal_Projected_FY1=" + PaymentTowardsPrincipal_Projected_FY1 + ", PaymentTowardsPrincipal_Projected_FY2=" + PaymentTowardsPrincipal_Projected_FY2 + ", PaymentTowardsPrincipal_Projected_FY3=" + PaymentTowardsPrincipal_Projected_FY3 + ", PaymentTowardsPrincipal_Projected_FY4=" + PaymentTowardsPrincipal_Projected_FY4 + ", PaymentTowardsPrincipal_Projected_FY5=" + PaymentTowardsPrincipal_Projected_FY5 + ", PaymentTowardsInterest_Projected_FY1=" + PaymentTowardsInterest_Projected_FY1 + ", PaymentTowardsInterest_Projected_FY2=" + PaymentTowardsInterest_Projected_FY2 + ", PaymentTowardsInterest_Projected_FY3=" + PaymentTowardsInterest_Projected_FY3 + ", PaymentTowardsInterest_Projected_FY4=" + PaymentTowardsInterest_Projected_FY4 + ", PaymentTowardsInterest_Projected_FY5=" + PaymentTowardsInterest_Projected_FY5 + ", Total_B_Projected_FY1=" + Total_B_Projected_FY1 + ", Total_B_Projected_FY2=" + Total_B_Projected_FY2 + ", Total_B_Projected_FY3=" + Total_B_Projected_FY3 + ", Total_B_Projected_FY4=" + Total_B_Projected_FY4 + ", Total_B_Projected_FY5=" + Total_B_Projected_FY5 + ", DSCR_Projected_FY1=" + DSCR_Projected_FY1 + ", DSCR_Projected_FY2=" + DSCR_Projected_FY2 + ", DSCR_Projected_FY3=" + DSCR_Projected_FY3 + ", DSCR_Projected_FY4=" + DSCR_Projected_FY4 + ", DSCR_Projected_FY5=" + DSCR_Projected_FY5 + ", AverageDSCR=" + AverageDSCR + ", RepaymentObligation=" + RepaymentObligation + ", PromissoryNote_AmountCoveredDocument=" + PromissoryNote_AmountCoveredDocument + ", PromissoryNote_DateOfExecution=" + PromissoryNote_DateOfExecution + ", PromissoryNote_ExecutedBy=" + PromissoryNote_ExecutedBy + ", TermLoanAgreement_AmountCoveredDocument=" + TermLoanAgreement_AmountCoveredDocument + ", TermLoanAgreement_DateOfExecution=" + TermLoanAgreement_DateOfExecution + ", TermLoanAgreement_ExecutedBy=" + TermLoanAgreement_ExecutedBy + ", HypOfPlantAndMachinery_AmountCoveredDocument=" + HypOfPlantAndMachinery_AmountCoveredDocument + ", HypOfPlantAndMachinery_DateOfExecution=" + HypOfPlantAndMachinery_DateOfExecution + ", HypOfPlantAndMachinery_ExecutedBy=" + HypOfPlantAndMachinery_ExecutedBy + ", HypOfStockAndReceivable_AmountCoveredDocument=" + HypOfStockAndReceivable_AmountCoveredDocument + ", HypOfStockAndReceivable_DateOfExecution=" + HypOfStockAndReceivable_DateOfExecution + ", HypOfStockAndReceivable_ExecutedBy=" + HypOfStockAndReceivable_ExecutedBy + ", PersonalGuarantee_AmountCoveredDocument=" + PersonalGuarantee_AmountCoveredDocument + ", PersonalGuarantee_DateOfExecution=" + PersonalGuarantee_DateOfExecution + ", PersonalGuarantee_ExecutedBy=" + PersonalGuarantee_ExecutedBy + ", PersonalGuarantee_ReasonsOfDeficiencyIfAny=" + PersonalGuarantee_ReasonsOfDeficiencyIfAny + ", Stock_WhetherWthBankClause=" + Stock_WhetherWthBankClause + ", Stock_AmountCoveredByInsurance=" + Stock_AmountCoveredByInsurance + ", Stock_ValidUpto=" + Stock_ValidUpto + ", Stock_NameOfTheCompany=" + Stock_NameOfTheCompany + ", PlantMachinery_WhetherWthBankClause=" + PlantMachinery_WhetherWthBankClause + ", PlantMachinery_AmountCoveredByInsurance=" + PlantMachinery_AmountCoveredByInsurance + ", PlantMachinery_ValidUpto=" + PlantMachinery_ValidUpto + ", PlantMachinery_NameOfTheCompany=" + PlantMachinery_NameOfTheCompany + ", Others_WhetherWthBankClause=" + Others_WhetherWthBankClause + ", Others_AmountCoveredByInsurance=" + Others_AmountCoveredByInsurance + ", Others_ValidUpto=" + Others_ValidUpto + ", Others_NameOfTheCompany=" + Others_NameOfTheCompany + ", LastYear_CreditRelationSince=" + LastYear_CreditRelationSince + ", LastYear_LastReviewOn=" + LastYear_LastReviewOn + ", LastYear_InterestEarned=" + LastYear_InterestEarned + ", LastYear_CommissionEarned=" + LastYear_CommissionEarned + ", LastYear_ServiceChargesAndOtherIncomeEarned=" + LastYear_ServiceChargesAndOtherIncomeEarned + ", CurrentYear_CreditRelationSince=" + CurrentYear_CreditRelationSince + ", CurrentYear_LastReviewOn=" + CurrentYear_LastReviewOn + ", CurrentYear_InterestEarned=" + CurrentYear_InterestEarned + ", CurrentYear_CommissionEarned=" + CurrentYear_CommissionEarned + ", CurrentYear_ServiceChargesAndOtherIncomeEarned=" + CurrentYear_ServiceChargesAndOtherIncomeEarned + ", ProofOfIdentity=" + ProofOfIdentity + ", ProofOfResidence=" + ProofOfResidence + ", ProofOfCaste=" + ProofOfCaste + ", ProofOfIdentityOrAddressOfTheBusiness=" + ProofOfIdentityOrAddressOfTheBusiness + ", FinancialInstitution=" + FinancialInstitution + ", StatementOfBankAccounts=" + StatementOfBankAccounts + ", LastTwoYearsBalanceSheets=" + LastTwoYearsBalanceSheets + ", ProjectedBalanceSheets=" + ProjectedBalanceSheets + ", SalesAchieved=" + SalesAchieved + ", ProjectReport=" + ProjectReport + '}';
    }

    public void setFxAppraisalPlusFormData(FXAppraisalForm appraisalForm){
        
        this.ApplicationIdPlus=appraisalForm.getApplicationId();
        this.NameOfTheAccount=appraisalForm.getNameOfTheAccount();
        this.GeneralConstitution =appraisalForm.getGeneralConstitution ();
        this.BookDebtOrganizationCode=appraisalForm.getBookDebtOrganizationCode();
        this.OccupationActivityCode=appraisalForm.getOccupationActivityCode();
        this.SectorCode=appraisalForm.getSectorCode();
        this.FullAddressOfTheService=appraisalForm.getFullAddressOfTheService();
        this.PhoneNumber=appraisalForm.getPhoneNumber();
        this.LandLine=appraisalForm.getLandLine();
        this.DateOfRegistration=appraisalForm.getDateOfRegistration();
        this.Partner1Name=appraisalForm.getPartner1Name();
        this.Partner1FatherOrHusbandName=appraisalForm.getPartner1FatherOrHusbandName();
        this.Partner1DateOfBirth=appraisalForm.getPartner1DateOfBirth();
        this.Partner1ResidenceOwnedOrNot=appraisalForm.getPartner1ResidenceOwnedOrNot();
        this.Partner1PhoneNumber=appraisalForm.getPartner1PhoneNumber();
        this.Partner1Sex=appraisalForm.getPartner1Sex();
        this.Partner1PANNumber=appraisalForm.getPartner1PANNumber();
        this.Partner1FullAddress=appraisalForm.getPartner1FullAddress();
        this.Partner1NetWorth=appraisalForm.getPartner1NetWorth();
        this.Partner2Name=appraisalForm.getPartner2Name();
        this.Partner2FatherOrHusbandName=appraisalForm.getPartner2FatherOrHusbandName();
        this.Partner2DateOfBirth=appraisalForm.getPartner2DateOfBirth();
        this.Partner2ResidenceOwnedOrNot=appraisalForm.getPartner2ResidenceOwnedOrNot();
        this.Partner2PhoneNumber=appraisalForm.getPartner2PhoneNumber();
        this.Partner2Sex=appraisalForm.getPartner2Sex();
        this.Partner2PANNumber=appraisalForm.getPartner2PANNumber();
        this.Partner2FullAddress=appraisalForm.getPartner2FullAddress();
        this.Partner2NetWorth=appraisalForm.getPartner2NetWorth();
        this.Partner3Name=appraisalForm.getPartner3Name();
        this.Partner3FatherOrHusbandName=appraisalForm.getPartner3FatherOrHusbandName();
        this.Partner3DateOfBirth=appraisalForm.getPartner3DateOfBirth();
        this.Partner3ResidenceOwnedOrNot=appraisalForm.getPartner3ResidenceOwnedOrNot();
        this.Partner3PhoneNumber=appraisalForm.getPartner3PhoneNumber();
        this.Partner3Sex=appraisalForm.getPartner3Sex();
        this.Partner3PANNumber=appraisalForm.getPartner3PANNumber();
        this.Partner3FullAddress=appraisalForm.getPartner3FullAddress();
        this.Partner3NetWorth=appraisalForm.getPartner3NetWorth();
        this.TradeLicenseOrShopRegistrationNo=appraisalForm.getTradeLicenseOrShopRegistrationNo();
        this.LicenceIssuingAuthority=appraisalForm.getLicenceIssuingAuthority();
        this.LicenceValidityPeriod=appraisalForm.getLicenceValidityPeriod();
        this.ReferenceName1=appraisalForm.getReferenceName1();
        this.ReferenceMobileNo1=appraisalForm.getReferenceMobileNo1();
        this.ReferenceName2=appraisalForm.getReferenceName2();
        this.ReferenceMobileNo2=appraisalForm.getReferenceMobileNo2();
        this.TermLoanExistingLimit=appraisalForm.getTermLoanExistingLimit();
        this.TermLoanOutStandingBalanceOnDate=appraisalForm.getTermLoanOutStandingBalanceOnDate();
        this.TermLoanSubLimitExisting=appraisalForm.getTermLoanSubLimitExisting();
        this.TermLoanSubLimitProposed=appraisalForm.getTermLoanSubLimitProposed();
        this.TermLoanRateOfInterestExisting=appraisalForm.getTermLoanRateOfInterestExisting();
        this.TermLoanRateOfInterestProposed =appraisalForm.getTermLoanRateOfInterestProposed ();
        this.TermLoanPrimarySecurityExistingValue=appraisalForm.getTermLoanPrimarySecurityExistingValue();
        this.TermLoanPrimarySecurityProposedValue=appraisalForm.getTermLoanPrimarySecurityProposedValue();
        this.WorkingCapitalTermLoanExistingLimit=appraisalForm.getWorkingCapitalTermLoanExistingLimit();
        this.WorkingCapitalTermLoanOutStandingBalanceOnDate=appraisalForm.getWorkingCapitalTermLoanOutStandingBalanceOnDate();
        this.WorkingCapitalTermLoanSubLimitExisting=appraisalForm.getWorkingCapitalTermLoanSubLimitExisting();
        this.WorkingCapitalTermLoanSubLimitProposed=appraisalForm.getWorkingCapitalTermLoanSubLimitProposed();
        this.WorkingCapitalTermLoanRateOfInterestExisting=appraisalForm.getWorkingCapitalTermLoanRateOfInterestExisting();
        this.WorkingCapitalTermLoanRateOfInterestProposed =appraisalForm.getWorkingCapitalTermLoanRateOfInterestProposed ();
        this.WorkingCapitalTermLoanPrimarySecurityExistingValue=appraisalForm.getWorkingCapitalTermLoanPrimarySecurityExistingValue();
        this.WorkingCapitalTermLoanPrimarySecurityProposedValue=appraisalForm.getWorkingCapitalTermLoanPrimarySecurityProposedValue();
        this.TotalExistingLimit=appraisalForm.getTotalExistingLimit();
        this.TotalOutStandingBalanceOnDate=appraisalForm.getTotalOutStandingBalanceOnDate();
        this.TotalSubLimitExisting=appraisalForm.getTotalSubLimitExisting();
        this.TotalSubLimitProposed=appraisalForm.getTotalSubLimitProposed();
        this.TotalRateOfInterestExisting=appraisalForm.getTotalRateOfInterestExisting();
        this.TotalRateOfInterestProposed =appraisalForm.getTotalRateOfInterestProposed ();
        this.TotalPrimarySecurityExistingValue=appraisalForm.getTotalPrimarySecurityExistingValue();
        this.TotalPrimarySecurityProposedValue=appraisalForm.getTotalPrimarySecurityProposedValue();
        this.TangibleNetWorthBenchmarkValues=appraisalForm.getTangibleNetWorthBenchmarkValues();
        this.TangibleNetWorthLastYear1=appraisalForm.getTangibleNetWorthLastYear1();
        this.TangibleNetWorthLastYear2=appraisalForm.getTangibleNetWorthLastYear2();
        this.TangibleNetWorthCurrentYear=appraisalForm.getTangibleNetWorthCurrentYear();
        this.TangibleNetWorthProjectedNextYear1=appraisalForm.getTangibleNetWorthProjectedNextYear1();
        this.TangibleNetWorthProjectedNextYear2=appraisalForm.getTangibleNetWorthProjectedNextYear2();
        this.TangibleNetWorthProjectedNextYear3=appraisalForm.getTangibleNetWorthProjectedNextYear3();
        this.TermLiabilitiesBenchmarkValues=appraisalForm.getTermLiabilitiesBenchmarkValues();
        this.TermLiabilitiesLastYear1=appraisalForm.getTermLiabilitiesLastYear1();
        this.TermLiabilitiesLastYear2=appraisalForm.getTermLiabilitiesLastYear2();
        this.TermLiabilitiesCurrentYear=appraisalForm.getTermLiabilitiesCurrentYear();
        this.TermLiabilitiesProjectedNextYear1=appraisalForm.getTermLiabilitiesProjectedNextYear1();
        this.TermLiabilitiesProjectedNextYear2=appraisalForm.getTermLiabilitiesProjectedNextYear2();
        this.TermLiabilitiesProjectedNextYear3=appraisalForm.getTermLiabilitiesProjectedNextYear3();
        this.NetBlockBenchmarkValues=appraisalForm.getNetBlockBenchmarkValues();
        this.NetBlockLastYear1=appraisalForm.getNetBlockLastYear1();
        this.NetBlockLastYear2=appraisalForm.getNetBlockLastYear2();
        this.NetBlockCurrentYear=appraisalForm.getNetBlockCurrentYear();
        this.NetBlockProjectedNextYear1=appraisalForm.getNetBlockProjectedNextYear1();
        this.NetBlockProjectedNextYear2=appraisalForm.getNetBlockProjectedNextYear2();
        this.NetBlockProjectedNextYear3=appraisalForm.getNetBlockProjectedNextYear3();
        this.NonCurrentAssetBenchmarkValues=appraisalForm.getNonCurrentAssetBenchmarkValues();
        this.NonCurrentAssetLastYear1=appraisalForm.getNonCurrentAssetLastYear1();
        this.NonCurrentAssetLastYear2=appraisalForm.getNonCurrentAssetLastYear2();
        this.NonCurrentAssetCurrentYear=appraisalForm.getNonCurrentAssetCurrentYear();
        this.NonCurrentAssetProjectedNextYear1=appraisalForm.getNonCurrentAssetProjectedNextYear1();
        this.NonCurrentAssetProjectedNextYear2=appraisalForm.getNonCurrentAssetProjectedNextYear2();
        this.NonCurrentAssetProjectedNextYear3=appraisalForm.getNonCurrentAssetProjectedNextYear3();
        this.CurrentAssetBenchmarkValues=appraisalForm.getCurrentAssetBenchmarkValues();
        this.CurrentAssetLastYear1=appraisalForm.getCurrentAssetLastYear1();
        this.CurrentAssetLastYear2=appraisalForm.getCurrentAssetLastYear2();
        this.CurrentAssetCurrentYear=appraisalForm.getCurrentAssetCurrentYear();
        this.CurrentAssetProjectedNextYear1=appraisalForm.getCurrentAssetProjectedNextYear1();
        this.CurrentAssetProjectedNextYear2=appraisalForm.getCurrentAssetProjectedNextYear2();
        this.CurrentAssetProjectedNextYear3=appraisalForm.getCurrentAssetProjectedNextYear3();
        this.CurrentLiabilitiesBenchmarkValues=appraisalForm.getCurrentLiabilitiesBenchmarkValues();
        this.CurrentLiabilitiesLastYear1=appraisalForm.getCurrentLiabilitiesLastYear1();
        this.CurrentLiabilitiesLastYear2=appraisalForm.getCurrentLiabilitiesLastYear2();
        this.CurrentLiabilitiesCurrentYear=appraisalForm.getCurrentLiabilitiesCurrentYear();
        this.CurrentLiabilitiesProjectedNextYear1=appraisalForm.getCurrentLiabilitiesProjectedNextYear1();
        this.CurrentLiabilitiesProjectedNextYear2=appraisalForm.getCurrentLiabilitiesProjectedNextYear2();
        this.CurrentLiabilitiesProjectedNextYear3=appraisalForm.getCurrentLiabilitiesProjectedNextYear3();
        this.NetWorkingCapitalBenchmarkValues=appraisalForm.getNetWorkingCapitalBenchmarkValues();
        this.NetWorkingCapitalLastYear1=appraisalForm.getNetWorkingCapitalLastYear1();
        this.NetWorkingCapitalLastYear2=appraisalForm.getNetWorkingCapitalLastYear2();
        this.NetWorkingCapitalCurrentYear=appraisalForm.getNetWorkingCapitalCurrentYear();
        this.NetWorkingCapitalProjectedNextYear1=appraisalForm.getNetWorkingCapitalProjectedNextYear1();
        this.NetWorkingCapitalProjectedNextYear2=appraisalForm.getNetWorkingCapitalProjectedNextYear2();
        this.NetWorkingCapitalProjectedNextYear3=appraisalForm.getNetWorkingCapitalProjectedNextYear3();
        this.NetSalesBenchmarkValues=appraisalForm.getNetSalesBenchmarkValues();
        this.NetSalesLastYear1=appraisalForm.getNetSalesLastYear1();
        this.NetSalesLastYear2=appraisalForm.getNetSalesLastYear2();
        this.NetSalesCurrentYear=appraisalForm.getNetSalesCurrentYear();
        this.NetSalesProjectedNextYear1=appraisalForm.getNetSalesProjectedNextYear1();
        this.NetSalesProjectedNextYear2=appraisalForm.getNetSalesProjectedNextYear2();
        this.NetSalesProjectedNextYear3=appraisalForm.getNetSalesProjectedNextYear3();
        this.ProfitAfterTaxBenchmarkValues=appraisalForm.getProfitAfterTaxBenchmarkValues();
        this.ProfitAfterTaxLastYear1=appraisalForm.getProfitAfterTaxLastYear1();
        this.ProfitAfterTaxLastYear2=appraisalForm.getProfitAfterTaxLastYear2();
        this.ProfitAfterTaxCurrentYear=appraisalForm.getProfitAfterTaxCurrentYear();
        this.ProfitAfterTaxProjectedNextYear1=appraisalForm.getProfitAfterTaxProjectedNextYear1();
        this.ProfitAfterTaxProjectedNextYear2=appraisalForm.getProfitAfterTaxProjectedNextYear2();
        this.ProfitAfterTaxProjectedNextYear3=appraisalForm.getProfitAfterTaxProjectedNextYear3();
        this.CashGenerationBenchmarkValues=appraisalForm.getCashGenerationBenchmarkValues();
        this.CashGenerationLastYear1=appraisalForm.getCashGenerationLastYear1();
        this.CashGenerationLastYear2=appraisalForm.getCashGenerationLastYear2();
        this.CashGenerationCurrentYear=appraisalForm.getCashGenerationCurrentYear();
        this.CashGenerationProjectedNextYear1=appraisalForm.getCashGenerationProjectedNextYear1();
        this.CashGenerationProjectedNextYear2=appraisalForm.getCashGenerationProjectedNextYear2();
        this.CashGenerationProjectedNextYear3=appraisalForm.getCashGenerationProjectedNextYear3();
        this.TotalOutstandingLiabilitiesLastYear1=appraisalForm.getTotalOutstandingLiabilitiesLastYear1();
        this.TotalOutstandingLiabilitiesLastYear2=appraisalForm.getTotalOutstandingLiabilitiesLastYear2();
        this.TotalOutstandingLiabilitiesCurrentYear=appraisalForm.getTotalOutstandingLiabilitiesCurrentYear();
        this.TotalOutstandingLiabilitiesProjectedNextYear1=appraisalForm.getTotalOutstandingLiabilitiesProjectedNextYear1();
        this.TotalOutstandingLiabilitiesProjectedNextYear2=appraisalForm.getTotalOutstandingLiabilitiesProjectedNextYear2();
        this.TotalOutstandingLiabilitiesProjectedNextYear3=appraisalForm.getTotalOutstandingLiabilitiesProjectedNextYear3();
        this.CurrentRatioBenchmarkValues=appraisalForm.getCurrentRatioBenchmarkValues();
        this.CurrentRatioLastYear1=appraisalForm.getCurrentRatioLastYear1();
        this.CurrentRatioLastYear2=appraisalForm.getCurrentRatioLastYear2();
        this.CurrentRatioCurrentYear=appraisalForm.getCurrentRatioCurrentYear();
        this.CurrentRatioProjectedNextYear1=appraisalForm.getCurrentRatioProjectedNextYear1();
        this.CurrentRatioProjectedNextYear2=appraisalForm.getCurrentRatioProjectedNextYear2();
        this.CurrentRatioProjectedNextYear3=appraisalForm.getCurrentRatioProjectedNextYear3();
        this.TOLorTNW_BenchmarkValues=appraisalForm.getTOLorTNW_BenchmarkValues();
        this.TOLorTNW_LastYear1=appraisalForm.getTOLorTNW_LastYear1();
        this.TOLorTNW_LastYear2=appraisalForm.getTOLorTNW_LastYear2();
        this.TOLorTNW_CurrentYear=appraisalForm.getTOLorTNW_CurrentYear();
        this.TOLorTNW_ProjectedNextYear1=appraisalForm.getTOLorTNW_ProjectedNextYear1();
        this.TOLorTNW_ProjectedNextYear2=appraisalForm.getTOLorTNW_ProjectedNextYear2();
        this.TOLorTNW_ProjectedNextYear3=appraisalForm.getTOLorTNW_ProjectedNextYear3();
        this.FixedAssetCoverageRatioBenchmarkValues=appraisalForm.getFixedAssetCoverageRatioBenchmarkValues();
        this.FixedAssetCoverageRatioLastYear1=appraisalForm.getFixedAssetCoverageRatioLastYear1();
        this.FixedAssetCoverageRatioLastYear2=appraisalForm.getFixedAssetCoverageRatioLastYear2();
        this.FixedAssetCoverageRatioCurrentYear=appraisalForm.getFixedAssetCoverageRatioCurrentYear();
        this.FixedAssetCoverageRatioProjectedNextYear1=appraisalForm.getFixedAssetCoverageRatioProjectedNextYear1();
        this.FixedAssetCoverageRatioProjectedNextYear2=appraisalForm.getFixedAssetCoverageRatioProjectedNextYear2();
        this.FixedAssetCoverageRatioProjectedNextYear3=appraisalForm.getFixedAssetCoverageRatioProjectedNextYear3();
        this.CommentOnFinancialParametersBenchmarkValues=appraisalForm.getCommentOnFinancialParametersBenchmarkValues();
        this.CommentOnFinancialParametersLastYear1=appraisalForm.getCommentOnFinancialParametersLastYear1();
        this.CommentOnFinancialParametersLastYear2=appraisalForm.getCommentOnFinancialParametersLastYear2();
        this.CommentOnFinancialParametersCurrentYear=appraisalForm.getCommentOnFinancialParametersCurrentYear();
        this.CommentOnFinancialParametersProjectedNextYear1=appraisalForm.getCommentOnFinancialParametersProjectedNextYear1();
        this.CommentOnFinancialParametersProjectedNextYear2=appraisalForm.getCommentOnFinancialParametersProjectedNextYear2();
        this.CommentOnFinancialParametersProjectedNextYear3=appraisalForm.getCommentOnFinancialParametersProjectedNextYear3();
        this.CostOfLandAndBuilding=appraisalForm.getCostOfLandAndBuilding();
        this.CostOfPlantAndMachinery=appraisalForm.getCostOfPlantAndMachinery();
        this.CostOfOtherFixedAssets=appraisalForm.getCostOfOtherFixedAssets();
        this.MarginMoneyOfWorkingCapital=appraisalForm.getMarginMoneyOfWorkingCapital();
        this.ProvisionForContingencies=appraisalForm.getProvisionForContingencies();
        this.PreoperativeExpenses=appraisalForm.getPreoperativeExpenses();
        this.TotalCostOfProject=appraisalForm.getTotalCostOfProject();
        this.PromotersCapital=appraisalForm.getPromotersCapital();
        this.PromotersTermLoan=appraisalForm.getPromotersTermLoan();
        this.TotalMeansOfFinance=appraisalForm.getTotalMeansOfFinance();
        this.RepaymentAverageDSCR=appraisalForm.getRepaymentAverageDSCR();
        this.RepaymentPeriod=appraisalForm.getRepaymentPeriod();
        this.NetProfit_Projected_FY1=appraisalForm.getNetProfit_Projected_FY1();
        this.NetProfit_Projected_FY2=appraisalForm.getNetProfit_Projected_FY2();
        this.NetProfit_Projected_FY3=appraisalForm.getNetProfit_Projected_FY3();
        this.NetProfit_Projected_FY4=appraisalForm.getNetProfit_Projected_FY4();
        this.NetProfit_Projected_FY5=appraisalForm.getNetProfit_Projected_FY5();
        this.InterestOnTermLoan_Projected_FY1=appraisalForm.getInterestOnTermLoan_Projected_FY1();
        this.InterestOnTermLoan_Projected_FY2=appraisalForm.getInterestOnTermLoan_Projected_FY2();
        this.InterestOnTermLoan_Projected_FY3=appraisalForm.getInterestOnTermLoan_Projected_FY3();
        this.InterestOnTermLoan_Projected_FY4=appraisalForm.getInterestOnTermLoan_Projected_FY4();
        this.InterestOnTermLoan_Projected_FY5=appraisalForm.getInterestOnTermLoan_Projected_FY5();
        this.DepreciationAndPreoperative_Projected_FY1=appraisalForm.getDepreciationAndPreoperative_Projected_FY1();
        this.DepreciationAndPreoperative_Projected_FY2=appraisalForm.getDepreciationAndPreoperative_Projected_FY2();
        this.DepreciationAndPreoperative_Projected_FY3=appraisalForm.getDepreciationAndPreoperative_Projected_FY3();
        this.DepreciationAndPreoperative_Projected_FY4=appraisalForm.getDepreciationAndPreoperative_Projected_FY4();
        this.DepreciationAndPreoperative_Projected_FY5=appraisalForm.getDepreciationAndPreoperative_Projected_FY5();
        this.Total_A_Projected_FY1=appraisalForm.getTotal_A_Projected_FY1();
        this.Total_A_Projected_FY2=appraisalForm.getTotal_A_Projected_FY2();
        this.Total_A_Projected_FY3=appraisalForm.getTotal_A_Projected_FY3();
        this.Total_A_Projected_FY4=appraisalForm.getTotal_A_Projected_FY4();
        this.Total_A_Projected_FY5=appraisalForm.getTotal_A_Projected_FY5();
        this.PaymentTowardsPrincipal_Projected_FY1=appraisalForm.getPaymentTowardsPrincipal_Projected_FY1();
        this.PaymentTowardsPrincipal_Projected_FY2=appraisalForm.getPaymentTowardsPrincipal_Projected_FY2();
        this.PaymentTowardsPrincipal_Projected_FY3=appraisalForm.getPaymentTowardsPrincipal_Projected_FY3();
        this.PaymentTowardsPrincipal_Projected_FY4=appraisalForm.getPaymentTowardsPrincipal_Projected_FY4();
        this.PaymentTowardsPrincipal_Projected_FY5=appraisalForm.getPaymentTowardsPrincipal_Projected_FY5();
        this.PaymentTowardsInterest_Projected_FY1=appraisalForm.getPaymentTowardsInterest_Projected_FY1();
        this.PaymentTowardsInterest_Projected_FY2=appraisalForm.getPaymentTowardsInterest_Projected_FY2();
        this.PaymentTowardsInterest_Projected_FY3=appraisalForm.getPaymentTowardsInterest_Projected_FY3();
        this.PaymentTowardsInterest_Projected_FY4=appraisalForm.getPaymentTowardsInterest_Projected_FY4();
        this.PaymentTowardsInterest_Projected_FY5=appraisalForm.getPaymentTowardsInterest_Projected_FY5();
        this.Total_B_Projected_FY1=appraisalForm.getTotal_B_Projected_FY1();
        this.Total_B_Projected_FY2=appraisalForm.getTotal_B_Projected_FY2();
        this.Total_B_Projected_FY3=appraisalForm.getTotal_B_Projected_FY3();
        this.Total_B_Projected_FY4=appraisalForm.getTotal_B_Projected_FY4();
        this.Total_B_Projected_FY5=appraisalForm.getTotal_B_Projected_FY5();
        this.DSCR_Projected_FY1=appraisalForm.getDSCR_Projected_FY1();
        this.DSCR_Projected_FY2=appraisalForm.getDSCR_Projected_FY2();
        this.DSCR_Projected_FY3=appraisalForm.getDSCR_Projected_FY3();
        this.DSCR_Projected_FY4=appraisalForm.getDSCR_Projected_FY4();
        this.DSCR_Projected_FY5=appraisalForm.getDSCR_Projected_FY5();
        this.AverageDSCR=appraisalForm.getAverageDSCR();
        this.RepaymentObligation=appraisalForm.getRepaymentObligation();
        this.PromissoryNote_AmountCoveredDocument =appraisalForm.getPromissoryNote_AmountCoveredDocument ();
        this.PromissoryNote_DateOfExecution =appraisalForm.getPromissoryNote_DateOfExecution ();
        this.PromissoryNote_ExecutedBy =appraisalForm.getPromissoryNote_ExecutedBy ();
        this.TermLoanAgreement_AmountCoveredDocument =appraisalForm.getTermLoanAgreement_AmountCoveredDocument ();
        this.TermLoanAgreement_DateOfExecution =appraisalForm.getTermLoanAgreement_DateOfExecution ();
        this.TermLoanAgreement_ExecutedBy=appraisalForm.getTermLoanAgreement_ExecutedBy();
        this.HypOfPlantAndMachinery_AmountCoveredDocument =appraisalForm.getHypOfPlantAndMachinery_AmountCoveredDocument ();
        this.HypOfPlantAndMachinery_DateOfExecution =appraisalForm.getHypOfPlantAndMachinery_DateOfExecution ();
        this.HypOfPlantAndMachinery_ExecutedBy=appraisalForm.getHypOfPlantAndMachinery_ExecutedBy();
        this.HypOfStockAndReceivable_AmountCoveredDocument =appraisalForm.getHypOfStockAndReceivable_AmountCoveredDocument ();
        this.HypOfStockAndReceivable_DateOfExecution =appraisalForm.getHypOfStockAndReceivable_DateOfExecution ();
        this.HypOfStockAndReceivable_ExecutedBy=appraisalForm.getHypOfStockAndReceivable_ExecutedBy();
        this.PersonalGuarantee_AmountCoveredDocument =appraisalForm.getPersonalGuarantee_AmountCoveredDocument ();
        this.PersonalGuarantee_DateOfExecution =appraisalForm.getPersonalGuarantee_DateOfExecution ();
        this.PersonalGuarantee_ExecutedBy=appraisalForm.getPersonalGuarantee_ExecutedBy();
        this.PersonalGuarantee_ReasonsOfDeficiencyIfAny =appraisalForm.getPersonalGuarantee_ReasonsOfDeficiencyIfAny ();
        this.Stock_WhetherWthBankClause=appraisalForm.getStock_WhetherWthBankClause();
        this.Stock_AmountCoveredByInsurance=appraisalForm.getStock_AmountCoveredByInsurance();
        this.Stock_ValidUpto=appraisalForm.getStock_ValidUpto();
        this.Stock_NameOfTheCompany=appraisalForm.getStock_NameOfTheCompany();
        this.PlantMachinery_WhetherWthBankClause=appraisalForm.getPlantMachinery_WhetherWthBankClause();
        this.PlantMachinery_AmountCoveredByInsurance=appraisalForm.getPlantMachinery_AmountCoveredByInsurance();
        this.PlantMachinery_ValidUpto=appraisalForm.getPlantMachinery_ValidUpto();
        this.PlantMachinery_NameOfTheCompany=appraisalForm.getPlantMachinery_NameOfTheCompany();
        this.Others_WhetherWthBankClause=appraisalForm.getOthers_WhetherWthBankClause();
        this.Others_AmountCoveredByInsurance=appraisalForm.getOthers_AmountCoveredByInsurance();
        this.Others_ValidUpto=appraisalForm.getOthers_ValidUpto();
        this.Others_NameOfTheCompany=appraisalForm.getOthers_NameOfTheCompany();
        this.LastYear_CreditRelationSince=appraisalForm.getLastYear_CreditRelationSince();
        this.LastYear_LastReviewOn=appraisalForm.getLastYear_LastReviewOn();
        this.LastYear_InterestEarned=appraisalForm.getLastYear_InterestEarned();
        this.LastYear_CommissionEarned=appraisalForm.getLastYear_CommissionEarned();
        this.LastYear_ServiceChargesAndOtherIncomeEarned =appraisalForm.getLastYear_ServiceChargesAndOtherIncomeEarned ();
        this.CurrentYear_CreditRelationSince=appraisalForm.getCurrentYear_CreditRelationSince();
        this.CurrentYear_LastReviewOn=appraisalForm.getCurrentYear_LastReviewOn();
        this.CurrentYear_InterestEarned=appraisalForm.getCurrentYear_InterestEarned();
        this.CurrentYear_CommissionEarned=appraisalForm.getCurrentYear_CommissionEarned();
        this.CurrentYear_ServiceChargesAndOtherIncomeEarned=appraisalForm.getCurrentYear_ServiceChargesAndOtherIncomeEarned();
        this.ProofOfIdentity=appraisalForm.getProofOfIdentity();
        this.ProofOfResidence=appraisalForm.getProofOfResidence();
        this.ProofOfCaste=appraisalForm.getProofOfCaste();
        this.ProofOfIdentityOrAddressOfTheBusiness=appraisalForm.getProofOfIdentityOrAddressOfTheBusiness();
        this.FinancialInstitution=appraisalForm.getFinancialInstitution();
        this.StatementOfBankAccounts=appraisalForm.getStatementOfBankAccounts();
        this.LastTwoYearsBalanceSheets =appraisalForm.getLastTwoYearsBalanceSheets ();
        this.ProjectedBalanceSheets=appraisalForm.getProjectedBalanceSheets();
        this.SalesAchieved=appraisalForm.getSalesAchieved();
        this.ProjectReport=appraisalForm.getProjectReport();

    }

    public void setFxAppraisalFormData(FXAppraisalForm appraisalForm){
        appraisalForm.setApplicationIdPlus(this.ApplicationIdPlus);
        appraisalForm.setNameOfTheAccount(this.NameOfTheAccount);
        appraisalForm.setGeneralConstitution (this.GeneralConstitution );
        appraisalForm.setBookDebtOrganizationCode(this.BookDebtOrganizationCode);
        appraisalForm.setOccupationActivityCode(this.OccupationActivityCode);
        appraisalForm.setSectorCode(this.SectorCode);
        appraisalForm.setFullAddressOfTheService(this.FullAddressOfTheService);
        appraisalForm.setPhoneNumber(this.PhoneNumber);
        appraisalForm.setLandLine(this.LandLine);
        appraisalForm.setDateOfRegistration(this.DateOfRegistration);
        appraisalForm.setPartner1Name(this.Partner1Name);
        appraisalForm.setPartner1FatherOrHusbandName(this.Partner1FatherOrHusbandName);
        appraisalForm.setPartner1DateOfBirth(this.Partner1DateOfBirth);
        appraisalForm.setPartner1ResidenceOwnedOrNot(this.Partner1ResidenceOwnedOrNot);
        appraisalForm.setPartner1PhoneNumber(this.Partner1PhoneNumber);
        appraisalForm.setPartner1Sex(this.Partner1Sex);
        appraisalForm.setPartner1PANNumber(this.Partner1PANNumber);
        appraisalForm.setPartner1FullAddress(this.Partner1FullAddress);
        appraisalForm.setPartner1NetWorth(this.Partner1NetWorth);
        appraisalForm.setPartner2Name(this.Partner2Name);
        appraisalForm.setPartner2FatherOrHusbandName(this.Partner2FatherOrHusbandName);
        appraisalForm.setPartner2DateOfBirth(this.Partner2DateOfBirth);
        appraisalForm.setPartner2ResidenceOwnedOrNot(this.Partner2ResidenceOwnedOrNot);
        appraisalForm.setPartner2PhoneNumber(this.Partner2PhoneNumber);
        appraisalForm.setPartner2Sex(this.Partner2Sex);
        appraisalForm.setPartner2PANNumber(this.Partner2PANNumber);
        appraisalForm.setPartner2FullAddress(this.Partner2FullAddress);
        appraisalForm.setPartner2NetWorth(this.Partner2NetWorth);
        appraisalForm.setPartner3Name(this.Partner3Name);
        appraisalForm.setPartner3FatherOrHusbandName(this.Partner3FatherOrHusbandName);
        appraisalForm.setPartner3DateOfBirth(this.Partner3DateOfBirth);
        appraisalForm.setPartner3ResidenceOwnedOrNot(this.Partner3ResidenceOwnedOrNot);
        appraisalForm.setPartner3PhoneNumber(this.Partner3PhoneNumber);
        appraisalForm.setPartner3Sex(this.Partner3Sex);
        appraisalForm.setPartner3PANNumber(this.Partner3PANNumber);
        appraisalForm.setPartner3FullAddress(this.Partner3FullAddress);
        appraisalForm.setPartner3NetWorth(this.Partner3NetWorth);
        appraisalForm.setTradeLicenseOrShopRegistrationNo(this.TradeLicenseOrShopRegistrationNo);
        appraisalForm.setLicenceIssuingAuthority(this.LicenceIssuingAuthority);
        appraisalForm.setLicenceValidityPeriod(this.LicenceValidityPeriod);
        appraisalForm.setReferenceName1(this.ReferenceName1);
        appraisalForm.setReferenceMobileNo1(this.ReferenceMobileNo1);
        appraisalForm.setReferenceName2(this.ReferenceName2);
        appraisalForm.setReferenceMobileNo2(this.ReferenceMobileNo2);
        appraisalForm.setTermLoanExistingLimit(this.TermLoanExistingLimit);
        appraisalForm.setTermLoanOutStandingBalanceOnDate(this.TermLoanOutStandingBalanceOnDate);
        appraisalForm.setTermLoanSubLimitExisting(this.TermLoanSubLimitExisting);
        appraisalForm.setTermLoanSubLimitProposed(this.TermLoanSubLimitProposed);
        appraisalForm.setTermLoanRateOfInterestExisting(this.TermLoanRateOfInterestExisting);
        appraisalForm.setTermLoanRateOfInterestProposed (this.TermLoanRateOfInterestProposed );
        appraisalForm.setTermLoanPrimarySecurityExistingValue(this.TermLoanPrimarySecurityExistingValue);
        appraisalForm.setTermLoanPrimarySecurityProposedValue(this.TermLoanPrimarySecurityProposedValue);
        appraisalForm.setWorkingCapitalTermLoanExistingLimit(this.WorkingCapitalTermLoanExistingLimit);
        appraisalForm.setWorkingCapitalTermLoanOutStandingBalanceOnDate(this.WorkingCapitalTermLoanOutStandingBalanceOnDate);
        appraisalForm.setWorkingCapitalTermLoanSubLimitExisting(this.WorkingCapitalTermLoanSubLimitExisting);
        appraisalForm.setWorkingCapitalTermLoanSubLimitProposed(this.WorkingCapitalTermLoanSubLimitProposed);
        appraisalForm.setWorkingCapitalTermLoanRateOfInterestExisting(this.WorkingCapitalTermLoanRateOfInterestExisting);
        appraisalForm.setWorkingCapitalTermLoanRateOfInterestProposed (this.WorkingCapitalTermLoanRateOfInterestProposed );
        appraisalForm.setWorkingCapitalTermLoanPrimarySecurityExistingValue(this.WorkingCapitalTermLoanPrimarySecurityExistingValue);
        appraisalForm.setWorkingCapitalTermLoanPrimarySecurityProposedValue(this.WorkingCapitalTermLoanPrimarySecurityProposedValue);
        appraisalForm.setTotalExistingLimit(this.TotalExistingLimit);
        appraisalForm.setTotalOutStandingBalanceOnDate(this.TotalOutStandingBalanceOnDate);
        appraisalForm.setTotalSubLimitExisting(this.TotalSubLimitExisting);
        appraisalForm.setTotalSubLimitProposed(this.TotalSubLimitProposed);
        appraisalForm.setTotalRateOfInterestExisting(this.TotalRateOfInterestExisting);
        appraisalForm.setTotalRateOfInterestProposed (this.TotalRateOfInterestProposed );
        appraisalForm.setTotalPrimarySecurityExistingValue(this.TotalPrimarySecurityExistingValue);
        appraisalForm.setTotalPrimarySecurityProposedValue(this.TotalPrimarySecurityProposedValue);
        appraisalForm.setTangibleNetWorthBenchmarkValues(this.TangibleNetWorthBenchmarkValues);
        appraisalForm.setTangibleNetWorthLastYear1(this.TangibleNetWorthLastYear1);
        appraisalForm.setTangibleNetWorthLastYear2(this.TangibleNetWorthLastYear2);
        appraisalForm.setTangibleNetWorthCurrentYear(this.TangibleNetWorthCurrentYear);
        appraisalForm.setTangibleNetWorthProjectedNextYear1(this.TangibleNetWorthProjectedNextYear1);
        appraisalForm.setTangibleNetWorthProjectedNextYear2(this.TangibleNetWorthProjectedNextYear2);
        appraisalForm.setTangibleNetWorthProjectedNextYear3(this.TangibleNetWorthProjectedNextYear3);
        appraisalForm.setTermLiabilitiesBenchmarkValues(this.TermLiabilitiesBenchmarkValues);
        appraisalForm.setTermLiabilitiesLastYear1(this.TermLiabilitiesLastYear1);
        appraisalForm.setTermLiabilitiesLastYear2(this.TermLiabilitiesLastYear2);
        appraisalForm.setTermLiabilitiesCurrentYear(this.TermLiabilitiesCurrentYear);
        appraisalForm.setTermLiabilitiesProjectedNextYear1(this.TermLiabilitiesProjectedNextYear1);
        appraisalForm.setTermLiabilitiesProjectedNextYear2(this.TermLiabilitiesProjectedNextYear2);
        appraisalForm.setTermLiabilitiesProjectedNextYear3(this.TermLiabilitiesProjectedNextYear3);
        appraisalForm.setNetBlockBenchmarkValues(this.NetBlockBenchmarkValues);
        appraisalForm.setNetBlockLastYear1(this.NetBlockLastYear1);
        appraisalForm.setNetBlockLastYear2(this.NetBlockLastYear2);
        appraisalForm.setNetBlockCurrentYear(this.NetBlockCurrentYear);
        appraisalForm.setNetBlockProjectedNextYear1(this.NetBlockProjectedNextYear1);
        appraisalForm.setNetBlockProjectedNextYear2(this.NetBlockProjectedNextYear2);
        appraisalForm.setNetBlockProjectedNextYear3(this.NetBlockProjectedNextYear3);
        appraisalForm.setNonCurrentAssetBenchmarkValues(this.NonCurrentAssetBenchmarkValues);
        appraisalForm.setNonCurrentAssetLastYear1(this.NonCurrentAssetLastYear1);
        appraisalForm.setNonCurrentAssetLastYear2(this.NonCurrentAssetLastYear2);
        appraisalForm.setNonCurrentAssetCurrentYear(this.NonCurrentAssetCurrentYear);
        appraisalForm.setNonCurrentAssetProjectedNextYear1(this.NonCurrentAssetProjectedNextYear1);
        appraisalForm.setNonCurrentAssetProjectedNextYear2(this.NonCurrentAssetProjectedNextYear2);
        appraisalForm.setNonCurrentAssetProjectedNextYear3(this.NonCurrentAssetProjectedNextYear3);
        appraisalForm.setCurrentAssetBenchmarkValues(this.CurrentAssetBenchmarkValues);
        appraisalForm.setCurrentAssetLastYear1(this.CurrentAssetLastYear1);
        appraisalForm.setCurrentAssetLastYear2(this.CurrentAssetLastYear2);
        appraisalForm.setCurrentAssetCurrentYear(this.CurrentAssetCurrentYear);
        appraisalForm.setCurrentAssetProjectedNextYear1(this.CurrentAssetProjectedNextYear1);
        appraisalForm.setCurrentAssetProjectedNextYear2(this.CurrentAssetProjectedNextYear2);
        appraisalForm.setCurrentAssetProjectedNextYear3(this.CurrentAssetProjectedNextYear3);
        appraisalForm.setCurrentLiabilitiesBenchmarkValues(this.CurrentLiabilitiesBenchmarkValues);
        appraisalForm.setCurrentLiabilitiesLastYear1(this.CurrentLiabilitiesLastYear1);
        appraisalForm.setCurrentLiabilitiesLastYear2(this.CurrentLiabilitiesLastYear2);
        appraisalForm.setCurrentLiabilitiesCurrentYear(this.CurrentLiabilitiesCurrentYear);
        appraisalForm.setCurrentLiabilitiesProjectedNextYear1(this.CurrentLiabilitiesProjectedNextYear1);
        appraisalForm.setCurrentLiabilitiesProjectedNextYear2(this.CurrentLiabilitiesProjectedNextYear2);
        appraisalForm.setCurrentLiabilitiesProjectedNextYear3(this.CurrentLiabilitiesProjectedNextYear3);
        appraisalForm.setNetWorkingCapitalBenchmarkValues(this.NetWorkingCapitalBenchmarkValues);
        appraisalForm.setNetWorkingCapitalLastYear1(this.NetWorkingCapitalLastYear1);
        appraisalForm.setNetWorkingCapitalLastYear2(this.NetWorkingCapitalLastYear2);
        appraisalForm.setNetWorkingCapitalCurrentYear(this.NetWorkingCapitalCurrentYear);
        appraisalForm.setNetWorkingCapitalProjectedNextYear1(this.NetWorkingCapitalProjectedNextYear1);
        appraisalForm.setNetWorkingCapitalProjectedNextYear2(this.NetWorkingCapitalProjectedNextYear2);
        appraisalForm.setNetWorkingCapitalProjectedNextYear3(this.NetWorkingCapitalProjectedNextYear3);
        appraisalForm.setNetSalesBenchmarkValues(this.NetSalesBenchmarkValues);
        appraisalForm.setNetSalesLastYear1(this.NetSalesLastYear1);
        appraisalForm.setNetSalesLastYear2(this.NetSalesLastYear2);
        appraisalForm.setNetSalesCurrentYear(this.NetSalesCurrentYear);
        appraisalForm.setNetSalesProjectedNextYear1(this.NetSalesProjectedNextYear1);
        appraisalForm.setNetSalesProjectedNextYear2(this.NetSalesProjectedNextYear2);
        appraisalForm.setNetSalesProjectedNextYear3(this.NetSalesProjectedNextYear3);
        appraisalForm.setProfitAfterTaxBenchmarkValues(this.ProfitAfterTaxBenchmarkValues);
        appraisalForm.setProfitAfterTaxLastYear1(this.ProfitAfterTaxLastYear1);
        appraisalForm.setProfitAfterTaxLastYear2(this.ProfitAfterTaxLastYear2);
        appraisalForm.setProfitAfterTaxCurrentYear(this.ProfitAfterTaxCurrentYear);
        appraisalForm.setProfitAfterTaxProjectedNextYear1(this.ProfitAfterTaxProjectedNextYear1);
        appraisalForm.setProfitAfterTaxProjectedNextYear2(this.ProfitAfterTaxProjectedNextYear2);
        appraisalForm.setProfitAfterTaxProjectedNextYear3(this.ProfitAfterTaxProjectedNextYear3);
        appraisalForm.setCashGenerationBenchmarkValues(this.CashGenerationBenchmarkValues);
        appraisalForm.setCashGenerationLastYear1(this.CashGenerationLastYear1);
        appraisalForm.setCashGenerationLastYear2(this.CashGenerationLastYear2);
        appraisalForm.setCashGenerationCurrentYear(this.CashGenerationCurrentYear);
        appraisalForm.setCashGenerationProjectedNextYear1(this.CashGenerationProjectedNextYear1);
        appraisalForm.setCashGenerationProjectedNextYear2(this.CashGenerationProjectedNextYear2);
        appraisalForm.setCashGenerationProjectedNextYear3(this.CashGenerationProjectedNextYear3);
        appraisalForm.setTotalOutstandingLiabilitiesLastYear1(this.TotalOutstandingLiabilitiesLastYear1);
        appraisalForm.setTotalOutstandingLiabilitiesLastYear2(this.TotalOutstandingLiabilitiesLastYear2);
        appraisalForm.setTotalOutstandingLiabilitiesCurrentYear(this.TotalOutstandingLiabilitiesCurrentYear);
        appraisalForm.setTotalOutstandingLiabilitiesProjectedNextYear1(this.TotalOutstandingLiabilitiesProjectedNextYear1);
        appraisalForm.setTotalOutstandingLiabilitiesProjectedNextYear2(this.TotalOutstandingLiabilitiesProjectedNextYear2);
        appraisalForm.setTotalOutstandingLiabilitiesProjectedNextYear3(this.TotalOutstandingLiabilitiesProjectedNextYear3);
        appraisalForm.setCurrentRatioBenchmarkValues(this.CurrentRatioBenchmarkValues);
        appraisalForm.setCurrentRatioLastYear1(this.CurrentRatioLastYear1);
        appraisalForm.setCurrentRatioLastYear2(this.CurrentRatioLastYear2);
        appraisalForm.setCurrentRatioCurrentYear(this.CurrentRatioCurrentYear);
        appraisalForm.setCurrentRatioProjectedNextYear1(this.CurrentRatioProjectedNextYear1);
        appraisalForm.setCurrentRatioProjectedNextYear2(this.CurrentRatioProjectedNextYear2);
        appraisalForm.setCurrentRatioProjectedNextYear3(this.CurrentRatioProjectedNextYear3);
        appraisalForm.setTOLorTNW_BenchmarkValues(this.TOLorTNW_BenchmarkValues);
        appraisalForm.setTOLorTNW_LastYear1(this.TOLorTNW_LastYear1);
        appraisalForm.setTOLorTNW_LastYear2(this.TOLorTNW_LastYear2);
        appraisalForm.setTOLorTNW_CurrentYear(this.TOLorTNW_CurrentYear);
        appraisalForm.setTOLorTNW_ProjectedNextYear1(this.TOLorTNW_ProjectedNextYear1);
        appraisalForm.setTOLorTNW_ProjectedNextYear2(this.TOLorTNW_ProjectedNextYear2);
        appraisalForm.setTOLorTNW_ProjectedNextYear3(this.TOLorTNW_ProjectedNextYear3);
        appraisalForm.setFixedAssetCoverageRatioBenchmarkValues(this.FixedAssetCoverageRatioBenchmarkValues);
        appraisalForm.setFixedAssetCoverageRatioLastYear1(this.FixedAssetCoverageRatioLastYear1);
        appraisalForm.setFixedAssetCoverageRatioLastYear2(this.FixedAssetCoverageRatioLastYear2);
        appraisalForm.setFixedAssetCoverageRatioCurrentYear(this.FixedAssetCoverageRatioCurrentYear);
        appraisalForm.setFixedAssetCoverageRatioProjectedNextYear1(this.FixedAssetCoverageRatioProjectedNextYear1);
        appraisalForm.setFixedAssetCoverageRatioProjectedNextYear2(this.FixedAssetCoverageRatioProjectedNextYear2);
        appraisalForm.setFixedAssetCoverageRatioProjectedNextYear3(this.FixedAssetCoverageRatioProjectedNextYear3);
        appraisalForm.setCommentOnFinancialParametersBenchmarkValues(this.CommentOnFinancialParametersBenchmarkValues);
        appraisalForm.setCommentOnFinancialParametersLastYear1(this.CommentOnFinancialParametersLastYear1);
        appraisalForm.setCommentOnFinancialParametersLastYear2(this.CommentOnFinancialParametersLastYear2);
        appraisalForm.setCommentOnFinancialParametersCurrentYear(this.CommentOnFinancialParametersCurrentYear);
        appraisalForm.setCommentOnFinancialParametersProjectedNextYear1(this.CommentOnFinancialParametersProjectedNextYear1);
        appraisalForm.setCommentOnFinancialParametersProjectedNextYear2(this.CommentOnFinancialParametersProjectedNextYear2);
        appraisalForm.setCommentOnFinancialParametersProjectedNextYear3(this.CommentOnFinancialParametersProjectedNextYear3);
        appraisalForm.setCostOfLandAndBuilding(this.CostOfLandAndBuilding);
        appraisalForm.setCostOfPlantAndMachinery(this.CostOfPlantAndMachinery);
        appraisalForm.setCostOfOtherFixedAssets(this.CostOfOtherFixedAssets);
        appraisalForm.setMarginMoneyOfWorkingCapital(this.MarginMoneyOfWorkingCapital);
        appraisalForm.setProvisionForContingencies(this.ProvisionForContingencies);
        appraisalForm.setPreoperativeExpenses(this.PreoperativeExpenses);
        appraisalForm.setTotalCostOfProject(this.TotalCostOfProject);
        appraisalForm.setPromotersCapital(this.PromotersCapital);
        appraisalForm.setPromotersTermLoan(this.PromotersTermLoan);
        appraisalForm.setTotalMeansOfFinance(this.TotalMeansOfFinance);
        appraisalForm.setRepaymentAverageDSCR(this.RepaymentAverageDSCR);
        appraisalForm.setRepaymentPeriod(this.RepaymentPeriod);
        appraisalForm.setNetProfit_Projected_FY1(this.NetProfit_Projected_FY1);
        appraisalForm.setNetProfit_Projected_FY2(this.NetProfit_Projected_FY2);
        appraisalForm.setNetProfit_Projected_FY3(this.NetProfit_Projected_FY3);
        appraisalForm.setNetProfit_Projected_FY4(this.NetProfit_Projected_FY4);
        appraisalForm.setNetProfit_Projected_FY5(this.NetProfit_Projected_FY5);
        appraisalForm.setInterestOnTermLoan_Projected_FY1(this.InterestOnTermLoan_Projected_FY1);
        appraisalForm.setInterestOnTermLoan_Projected_FY2(this.InterestOnTermLoan_Projected_FY2);
        appraisalForm.setInterestOnTermLoan_Projected_FY3(this.InterestOnTermLoan_Projected_FY3);
        appraisalForm.setInterestOnTermLoan_Projected_FY4(this.InterestOnTermLoan_Projected_FY4);
        appraisalForm.setInterestOnTermLoan_Projected_FY5(this.InterestOnTermLoan_Projected_FY5);
        appraisalForm.setDepreciationAndPreoperative_Projected_FY1(this.DepreciationAndPreoperative_Projected_FY1);
        appraisalForm.setDepreciationAndPreoperative_Projected_FY2(this.DepreciationAndPreoperative_Projected_FY2);
        appraisalForm.setDepreciationAndPreoperative_Projected_FY3(this.DepreciationAndPreoperative_Projected_FY3);
        appraisalForm.setDepreciationAndPreoperative_Projected_FY4(this.DepreciationAndPreoperative_Projected_FY4);
        appraisalForm.setDepreciationAndPreoperative_Projected_FY5(this.DepreciationAndPreoperative_Projected_FY5);
        appraisalForm.setTotal_A_Projected_FY1(this.Total_A_Projected_FY1);
        appraisalForm.setTotal_A_Projected_FY2(this.Total_A_Projected_FY2);
        appraisalForm.setTotal_A_Projected_FY3(this.Total_A_Projected_FY3);
        appraisalForm.setTotal_A_Projected_FY4(this.Total_A_Projected_FY4);
        appraisalForm.setTotal_A_Projected_FY5(this.Total_A_Projected_FY5);
        appraisalForm.setPaymentTowardsPrincipal_Projected_FY1(this.PaymentTowardsPrincipal_Projected_FY1);
        appraisalForm.setPaymentTowardsPrincipal_Projected_FY2(this.PaymentTowardsPrincipal_Projected_FY2);
        appraisalForm.setPaymentTowardsPrincipal_Projected_FY3(this.PaymentTowardsPrincipal_Projected_FY3);
        appraisalForm.setPaymentTowardsPrincipal_Projected_FY4(this.PaymentTowardsPrincipal_Projected_FY4);
        appraisalForm.setPaymentTowardsPrincipal_Projected_FY5(this.PaymentTowardsPrincipal_Projected_FY5);
        appraisalForm.setPaymentTowardsInterest_Projected_FY1(this.PaymentTowardsInterest_Projected_FY1);
        appraisalForm.setPaymentTowardsInterest_Projected_FY2(this.PaymentTowardsInterest_Projected_FY2);
        appraisalForm.setPaymentTowardsInterest_Projected_FY3(this.PaymentTowardsInterest_Projected_FY3);
        appraisalForm.setPaymentTowardsInterest_Projected_FY4(this.PaymentTowardsInterest_Projected_FY4);
        appraisalForm.setPaymentTowardsInterest_Projected_FY5(this.PaymentTowardsInterest_Projected_FY5);
        appraisalForm.setTotal_B_Projected_FY1(this.Total_B_Projected_FY1);
        appraisalForm.setTotal_B_Projected_FY2(this.Total_B_Projected_FY2);
        appraisalForm.setTotal_B_Projected_FY3(this.Total_B_Projected_FY3);
        appraisalForm.setTotal_B_Projected_FY4(this.Total_B_Projected_FY4);
        appraisalForm.setTotal_B_Projected_FY5(this.Total_B_Projected_FY5);
        appraisalForm.setDSCR_Projected_FY1(this.DSCR_Projected_FY1);
        appraisalForm.setDSCR_Projected_FY2(this.DSCR_Projected_FY2);
        appraisalForm.setDSCR_Projected_FY3(this.DSCR_Projected_FY3);
        appraisalForm.setDSCR_Projected_FY4(this.DSCR_Projected_FY4);
        appraisalForm.setDSCR_Projected_FY5(this.DSCR_Projected_FY5);
        appraisalForm.setAverageDSCR(this.AverageDSCR);
        appraisalForm.setRepaymentObligation(this.RepaymentObligation);
        appraisalForm.setPromissoryNote_AmountCoveredDocument (this.PromissoryNote_AmountCoveredDocument );
        appraisalForm.setPromissoryNote_DateOfExecution (this.PromissoryNote_DateOfExecution );
        appraisalForm.setPromissoryNote_ExecutedBy (this.PromissoryNote_ExecutedBy );
        appraisalForm.setTermLoanAgreement_AmountCoveredDocument (this.TermLoanAgreement_AmountCoveredDocument );
        appraisalForm.setTermLoanAgreement_DateOfExecution (this.TermLoanAgreement_DateOfExecution );
        appraisalForm.setTermLoanAgreement_ExecutedBy(this.TermLoanAgreement_ExecutedBy);
        appraisalForm.setHypOfPlantAndMachinery_AmountCoveredDocument (this.HypOfPlantAndMachinery_AmountCoveredDocument );
        appraisalForm.setHypOfPlantAndMachinery_DateOfExecution (this.HypOfPlantAndMachinery_DateOfExecution );
        appraisalForm.setHypOfPlantAndMachinery_ExecutedBy(this.HypOfPlantAndMachinery_ExecutedBy);
        appraisalForm.setHypOfStockAndReceivable_AmountCoveredDocument (this.HypOfStockAndReceivable_AmountCoveredDocument );
        appraisalForm.setHypOfStockAndReceivable_DateOfExecution (this.HypOfStockAndReceivable_DateOfExecution );
        appraisalForm.setHypOfStockAndReceivable_ExecutedBy(this.HypOfStockAndReceivable_ExecutedBy);
        appraisalForm.setPersonalGuarantee_AmountCoveredDocument (this.PersonalGuarantee_AmountCoveredDocument );
        appraisalForm.setPersonalGuarantee_DateOfExecution (this.PersonalGuarantee_DateOfExecution );
        appraisalForm.setPersonalGuarantee_ExecutedBy(this.PersonalGuarantee_ExecutedBy);
        appraisalForm.setPersonalGuarantee_ReasonsOfDeficiencyIfAny (this.PersonalGuarantee_ReasonsOfDeficiencyIfAny );
        appraisalForm.setStock_WhetherWthBankClause(this.Stock_WhetherWthBankClause);
        appraisalForm.setStock_AmountCoveredByInsurance(this.Stock_AmountCoveredByInsurance);
        appraisalForm.setStock_ValidUpto(this.Stock_ValidUpto);
        appraisalForm.setStock_NameOfTheCompany(this.Stock_NameOfTheCompany);
        appraisalForm.setPlantMachinery_WhetherWthBankClause(this.PlantMachinery_WhetherWthBankClause);
        appraisalForm.setPlantMachinery_AmountCoveredByInsurance(this.PlantMachinery_AmountCoveredByInsurance);
        appraisalForm.setPlantMachinery_ValidUpto(this.PlantMachinery_ValidUpto);
        appraisalForm.setPlantMachinery_NameOfTheCompany(this.PlantMachinery_NameOfTheCompany);
        appraisalForm.setOthers_WhetherWthBankClause(this.Others_WhetherWthBankClause);
        appraisalForm.setOthers_AmountCoveredByInsurance(this.Others_AmountCoveredByInsurance);
        appraisalForm.setOthers_ValidUpto(this.Others_ValidUpto);
        appraisalForm.setOthers_NameOfTheCompany(this.Others_NameOfTheCompany);
        appraisalForm.setLastYear_CreditRelationSince(this.LastYear_CreditRelationSince);
        appraisalForm.setLastYear_LastReviewOn(this.LastYear_LastReviewOn);
        appraisalForm.setLastYear_InterestEarned(this.LastYear_InterestEarned);
        appraisalForm.setLastYear_CommissionEarned(this.LastYear_CommissionEarned);
        appraisalForm.setLastYear_ServiceChargesAndOtherIncomeEarned (this.LastYear_ServiceChargesAndOtherIncomeEarned );
        appraisalForm.setCurrentYear_CreditRelationSince(this.CurrentYear_CreditRelationSince);
        appraisalForm.setCurrentYear_LastReviewOn(this.CurrentYear_LastReviewOn);
        appraisalForm.setCurrentYear_InterestEarned(this.CurrentYear_InterestEarned);
        appraisalForm.setCurrentYear_CommissionEarned(this.CurrentYear_CommissionEarned);
        appraisalForm.setCurrentYear_ServiceChargesAndOtherIncomeEarned(this.CurrentYear_ServiceChargesAndOtherIncomeEarned);
        appraisalForm.setProofOfIdentity(this.ProofOfIdentity);
        appraisalForm.setProofOfResidence(this.ProofOfResidence);
        appraisalForm.setProofOfCaste(this.ProofOfCaste);
        appraisalForm.setProofOfIdentityOrAddressOfTheBusiness(this.ProofOfIdentityOrAddressOfTheBusiness);
        appraisalForm.setFinancialInstitution(this.FinancialInstitution);
        appraisalForm.setStatementOfBankAccounts(this.StatementOfBankAccounts);
        appraisalForm.setLastTwoYearsBalanceSheets (this.LastTwoYearsBalanceSheets );
        appraisalForm.setProjectedBalanceSheets(this.ProjectedBalanceSheets);
        appraisalForm.setSalesAchieved(this.SalesAchieved);
        appraisalForm.setProjectReport(this.ProjectReport);

    }
    
}
