/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.util.Hashtable;

/**
 *
 * @author Suresh
 */
public class UBILoanAppraisalExceptions extends Exception{
   public static Hashtable<String,String> stepMessages=null;
   public static Hashtable<String,AppraisalException> errorMessages=null;
     static 
     {
         System.out.println("UBILoanAppraisalExceptions Static block loaded");
         stepMessages= new Hashtable<String,String>();
         errorMessages= new Hashtable<String,AppraisalException>();
         
         stepMessages.put("STEP1", "HOUSE VERIFICATION :");
         stepMessages.put("STEP2", "ORIGINAL SEEN AND VERIFIED :");
         stepMessages.put("STEP3", "REFERENCE CHECK AT HOUSE LOCATION :");
         stepMessages.put("STEP4", "REFERENCE CHECK AT BUSINESS LOCATION :");
         stepMessages.put("STEP5", "REFERENCE CHECK WITH SUPPLIERS :");
         stepMessages.put("STEP6", "EMPLOYEE/ WORKER DETAILS :");
         stepMessages.put("STEP7", "NON FINANCIAL INFORMATION OF BUSINESS :");
         stepMessages.put("STEP8", "MONTHLY BUSINESS SALES & EXPENDITURE:");
         stepMessages.put("STEP9", "MONTHLY HOUSEHOLD INCOME & EXPENSES :");
         stepMessages.put("STEP10", "SUMMARY OF CASHFLOWS  :");
         stepMessages.put("STEP11", "Cash-flow Addendum :");
         stepMessages.put("STEP12", "Additional Information :");
         stepMessages.put("STEP13", "Guarantor details :");
         stepMessages.put("STEP14", "Recommendations :");
         stepMessages.put("STEP15", "GeneralInformation :");
         stepMessages.put("STEP16", "CreditInformation :");
         stepMessages.put("STEP17", "ComputationAndAnalysis :");
         stepMessages.put("STEP18", "TearmLoan :");
         stepMessages.put("STEP19", "Documentation :");
         stepMessages.put("STEP20", "Insurance :");
         stepMessages.put("STEP21", "ValueofConnection :");
         //errorMessages.put("Err",new AppraisalException());
         //Step1 Validations Error Codes with Inputs
         errorMessages.put("E001",new AppraisalException("No of Dependents", 2));
         errorMessages.put("E002",new AppraisalException("No of Adults", 2));
         errorMessages.put("E003",new AppraisalException("No of Children", 2));
         errorMessages.put("E004",new AppraisalException("ChildrenGoingToSchool", 3));
         errorMessages.put("E005",new AppraisalException("Latest house electricity bill payment",20));
         errorMessages.put("E006",new AppraisalException("House Ownership",20));
         errorMessages.put("E007",new AppraisalException("Owned_Details",20));
         errorMessages.put("E008",new AppraisalException("ResidingIn_CurrentHouse_Since",2));
         errorMessages.put("E009",new AppraisalException("Client living in same hose",3));
         
         //Step2 Validations Error Codes with Inputs
         errorMessages.put("E010",new AppraisalException("Client Original Identity  Proof",3));
         errorMessages.put("E011",new AppraisalException("Client Original Address proof",3));
         errorMessages.put("E012",new AppraisalException("Client Original ownership proof",3));
         errorMessages.put("E013",new AppraisalException("Client Original utility bills proof",3));
         errorMessages.put("E014",new AppraisalException("Guarantor Original Identity  Proof",3));
         errorMessages.put("E015",new AppraisalException("Guarantor Original Address proof",3));
         
         //Step3&4 Validations Error Codes with Inputs
         errorMessages.put("E016",new AppraisalException("Name of Reference 1",100));
         errorMessages.put("E017",new AppraisalException("Occupation",20));
         errorMessages.put("E018",new AppraisalException("Relation with applicant",20));
         errorMessages.put("E019",new AppraisalException("Length of time known",2));
         errorMessages.put("E020",new AppraisalException("Feedback about client",500));
         errorMessages.put("E021",new AppraisalException("Name of Reference 2",100));
         
         
         //Step5 Validations Error Codes with Inputs
         errorMessages.put("E022",new AppraisalException("Name of supplier 1",100));
         errorMessages.put("E023",new AppraisalException("Mobile No",10));
         errorMessages.put("E024",new AppraisalException("Frequency of Purchases",50));
         errorMessages.put("E025",new AppraisalException("Know the client since",2));
         errorMessages.put("E026",new AppraisalException("Avg. purchase each time",7));
         errorMessages.put("E027",new AppraisalException("Name of supplier 2",100));
         
         //Step6 Validations Error Codes with Inputs
         errorMessages.put("E028",new AppraisalException("FullTime No. of Family members",2));
         errorMessages.put("E029",new AppraisalException("FullTime No. of employees/Workers",2));
         errorMessages.put("E030",new AppraisalException("PartTime No. of Family members",2));
         errorMessages.put("E031",new AppraisalException("PartTime No. of employees/Workers",2));
        
         //Step7 Validations Error Codes with Inputs
         errorMessages.put("E032",new AppraisalException("Business relocation risk",20));
         errorMessages.put("E033",new AppraisalException("Business Managed by",30));
         errorMessages.put("E034",new AppraisalException("Does borrower having valid documents",3));
         errorMessages.put("E035",new AppraisalException("Level of formalisation",100));
         errorMessages.put("E036",new AppraisalException("Market reputation of borrower",10));
         errorMessages.put("E037",new AppraisalException("Social reputation of borrower",10));
         errorMessages.put("E038",new AppraisalException("Latest shop electricity bill payment",20));
         errorMessages.put("E039",new AppraisalException("Housekeeping of business premises",10));
         errorMessages.put("E040",new AppraisalException("Business records/ Book keeping (Purchase)",50));
         errorMessages.put("E041",new AppraisalException("Business records/ Book keeping (Sales)",50));
         errorMessages.put("E042",new AppraisalException("Preferred repayment mode",3));
         //Step8 Validations Error Codes with Inputs
         errorMessages.put("E043",new AppraisalException("Main Business",7));
         errorMessages.put("E044",new AppraisalException("Other Business 1",7));
         errorMessages.put("E045",new AppraisalException("Other Business 2",7));
         errorMessages.put("E046",new AppraisalException("MainBusiness Expenditure",7));
         errorMessages.put("E047",new AppraisalException("OtherBusiness Expenditure",7));
         errorMessages.put("E048",new AppraisalException("Salaries/wages",7));
         errorMessages.put("E049",new AppraisalException("Rent",6));
         errorMessages.put("E050",new AppraisalException("Utilities",5));
         errorMessages.put("E051",new AppraisalException("Electricity",5));
         errorMessages.put("E052",new AppraisalException("Water",5));
         errorMessages.put("E053",new AppraisalException("Telephone/Mobile",5));
         errorMessages.put("E054",new AppraisalException("Internet",5));
         errorMessages.put("E055",new AppraisalException("Cable",5));
         errorMessages.put("E056",new AppraisalException("Transportation for business activities",5));
         errorMessages.put("E057",new AppraisalException("Shop insurance",5));
         errorMessages.put("E058",new AppraisalException("Permits/License/Tax",5));
         errorMessages.put("E059",new AppraisalException("Maintenance/ Replacement",5));
         errorMessages.put("E060",new AppraisalException("Loan Repayments",6));
         errorMessages.put("E061",new AppraisalException("Other expenses",6));
         //Step9 Validations Error Codes with Inputs
         errorMessages.put("E062",new AppraisalException("Monthly household income",7));
         errorMessages.put("E063",new AppraisalException("Food and household goods",5));
         errorMessages.put("E064",new AppraisalException("Average Hospital/ Medicine",5));
         errorMessages.put("E065",new AppraisalException("Education",5));
         errorMessages.put("E066",new AppraisalException("Communication (Mobile and Internet)",5));
         errorMessages.put("E067",new AppraisalException("Transportation for household travel",5));
         errorMessages.put("E068",new AppraisalException("Health insurance",5));
         errorMessages.put("E069",new AppraisalException("Life insurance",5));
         errorMessages.put("E070",new AppraisalException("Personal accident insurance",5));
         errorMessages.put("E071",new AppraisalException("Compulsory Savings",5));
         errorMessages.put("E072",new AppraisalException("Financial support to relatives",7));
         //Step10 Validations Error Codes with Inputs
         errorMessages.put("E073",new AppraisalException("Preferred EMI Mentioned by Customer to CSR",5));
         //Step11 Validations Error Codes with Inputs
         //Step12 Validations Error Codes with Inputs
         errorMessages.put("E074",new AppraisalException("Business sector",15));
         errorMessages.put("E075",new AppraisalException("Business premise ownership",10));
         errorMessages.put("E076",new AppraisalException("If rented Since how many years",2));
         errorMessages.put("E077",new AppraisalException("Business location",15));
         errorMessages.put("E078",new AppraisalException("Loan Purpose",25));
         errorMessages.put("E079",new AppraisalException("Alternate income from verifiable sources",7));
         errorMessages.put("E080",new AppraisalException("Banking transactions",15));
         errorMessages.put("E081",new AppraisalException("Credit beureau history",15));
         //Step13 Validations Error Codes with Inputs
         errorMessages.put("E086",new AppraisalException("Name of Guarantor",100));
         errorMessages.put("E087",new AppraisalException("Contact No",10));
         errorMessages.put("E088",new AppraisalException("Relationship of Guarantor",20));
         errorMessages.put("E089",new AppraisalException("H. No",10));
         errorMessages.put("E090",new AppraisalException("Floor",10));
         errorMessages.put("E091",new AppraisalException("Street",50));
         errorMessages.put("E092",new AppraisalException("Locality",50));
         errorMessages.put("E093",new AppraisalException("Landmark",50));
         errorMessages.put("E094",new AppraisalException("Place",25));
         errorMessages.put("E095",new AppraisalException("Dist",25));
         errorMessages.put("E096",new AppraisalException("Pin",6));
         errorMessages.put("E097",new AppraisalException("Shop name",100));
         //Step14 Validations Error Codes with Inputs
         errorMessages.put("E082",new AppraisalException("FX Comments",500));
         errorMessages.put("E083",new AppraisalException("Recommended loan amount",7));
         errorMessages.put("E084",new AppraisalException("Instalment amount",5));
         errorMessages.put("E085",new AppraisalException("No of months",3));
         
            errorMessages.put("E098",new AppraisalException("NameOfTheAccount",50));
            errorMessages.put("E099",new AppraisalException("GeneralConstitution",20));
            errorMessages.put("E100",new AppraisalException("BookDebtOrganizationCode",30));
            errorMessages.put("E101",new AppraisalException("OccupationActivityCode",30));
            errorMessages.put("E102",new AppraisalException("SectorCode",30));
            errorMessages.put("E103",new AppraisalException("FullAddressOfTheService",200));
            errorMessages.put("E104",new AppraisalException("PhoneNumber",10));
            errorMessages.put("E105",new AppraisalException("LandLine",11));
            errorMessages.put("E106",new AppraisalException("DateOfRegistration",20));
            errorMessages.put("E107",new AppraisalException("Partner1Name",50));
            errorMessages.put("E108",new AppraisalException("Partner1FatherOrHusbandName",50));
            errorMessages.put("E109",new AppraisalException("Partner1DateOfBirth",20));
            errorMessages.put("E110",new AppraisalException("Partner1ResidenceOwnedOrNot",100));
            errorMessages.put("E111",new AppraisalException("Partner1PhoneNumber",11));
            errorMessages.put("E112",new AppraisalException("Partner1Sex",6));
            errorMessages.put("E113",new AppraisalException("Partner1PANNumber",10));
            errorMessages.put("E114",new AppraisalException("Partner1FullAddress",200));
            errorMessages.put("E115",new AppraisalException("Partner1NetWorth",10));
            errorMessages.put("E116",new AppraisalException("Partner2Name",50));
            errorMessages.put("E117",new AppraisalException("Partner2FatherOrHusbandName",50));
            errorMessages.put("E118",new AppraisalException("Partner2DateOfBirth",20));
            errorMessages.put("E119",new AppraisalException("Partner2ResidenceOwnedOrNot",100));
            errorMessages.put("E120",new AppraisalException("Partner2PhoneNumber",11));
            errorMessages.put("E121",new AppraisalException("Partner2Sex",6));
            errorMessages.put("E122",new AppraisalException("Partner2PANNumber",10));
            errorMessages.put("E123",new AppraisalException("Partner2FullAddress",200));
            errorMessages.put("E124",new AppraisalException("Partner2NetWorth",10));
            errorMessages.put("E125",new AppraisalException("Partner3Name",50));
            errorMessages.put("E126",new AppraisalException("Partner3FatherOrHusbandName",50));
            errorMessages.put("E127",new AppraisalException("Partner3DateOfBirth",20));
            errorMessages.put("E128",new AppraisalException("Partner3ResidenceOwnedOrNot",100));
            errorMessages.put("E129",new AppraisalException("Partner3PhoneNumber",11));
            errorMessages.put("E130",new AppraisalException("Partner3Sex",6));
            errorMessages.put("E131",new AppraisalException("Partner3PANNumber",10));
            errorMessages.put("E132",new AppraisalException("Partner3FullAddress",200));
            errorMessages.put("E133",new AppraisalException("Partner3NetWorth",10));
            errorMessages.put("E134",new AppraisalException("TradeLicenseOrShopRegistrationNo",15));
            errorMessages.put("E135",new AppraisalException("LicenceIssuingAuthority",50));
            errorMessages.put("E136",new AppraisalException("LicenceValidityPeriod",10));
            errorMessages.put("E137",new AppraisalException("ReferenceName1",30));
            errorMessages.put("E138",new AppraisalException("ReferenceMobileNo1",11));
            errorMessages.put("E139",new AppraisalException("ReferenceName2",30));
            errorMessages.put("E140",new AppraisalException("ReferenceMobileNo2",11));
            errorMessages.put("E141",new AppraisalException("TermLoanExistingLimit",7));
            errorMessages.put("E142",new AppraisalException("TermLoanOutStandingBalanceOnDate",7));
            errorMessages.put("E143",new AppraisalException("TermLoanSubLimitExisting",7));
            errorMessages.put("E144",new AppraisalException("TermLoanSubLimitProposed",7));
            errorMessages.put("E145",new AppraisalException("TermLoanRateOfInterestExisting",7));
            errorMessages.put("E146",new AppraisalException("TermLoanRateOfInterestProposed ",7));
            errorMessages.put("E147",new AppraisalException("TermLoanPrimarySecurityExistingValue",7));
            errorMessages.put("E148",new AppraisalException("TermLoanPrimarySecurityProposedValue",7));
            errorMessages.put("E149",new AppraisalException("WorkingCapitalTermLoanExistingLimit",7));
            errorMessages.put("E150",new AppraisalException("WorkingCapitalTermLoanOutStandingBalanceOnDate",7));
            errorMessages.put("E151",new AppraisalException("WorkingCapitalTermLoanSubLimitExisting",7));
            errorMessages.put("E152",new AppraisalException("WorkingCapitalTermLoanSubLimitProposed",7));
            errorMessages.put("E153",new AppraisalException("WorkingCapitalTermLoanRateOfInterestExisting",7));
            errorMessages.put("E154",new AppraisalException("WorkingCapitalTermLoanRateOfInterestProposed ",7));
            errorMessages.put("E155",new AppraisalException("WorkingCapitalTermLoanPrimarySecurityExistingValue",7));
            errorMessages.put("E156",new AppraisalException("WorkingCapitalTermLoanPrimarySecurityProposedValue",7));
            errorMessages.put("E157",new AppraisalException("TotalExistingLimit",10));
            errorMessages.put("E158",new AppraisalException("TotalOutStandingBalanceOnDate",10));
            errorMessages.put("E159",new AppraisalException("TotalSubLimitExisting",10));
            errorMessages.put("E160",new AppraisalException("TotalSubLimitProposed",10));
            errorMessages.put("E161",new AppraisalException("TotalRateOfInterestExisting",10));
            errorMessages.put("E162",new AppraisalException("TotalRateOfInterestProposed ",10));
            errorMessages.put("E163",new AppraisalException("TotalPrimarySecurityExistingValue",10));
            errorMessages.put("E164",new AppraisalException("TotalPrimarySecurityProposedValue",10));
            errorMessages.put("E165",new AppraisalException("TangibleNetWorthBenchmarkValues",8));
            errorMessages.put("E166",new AppraisalException("TangibleNetWorthLastYear1",8));
            errorMessages.put("E167",new AppraisalException("TangibleNetWorthLastYear2",8));
            errorMessages.put("E168",new AppraisalException("TangibleNetWorthCurrentYear",8));
            errorMessages.put("E169",new AppraisalException("TangibleNetWorthProjectedNextYear1",8));
            errorMessages.put("E170",new AppraisalException("TangibleNetWorthProjectedNextYear2",8));
            errorMessages.put("E171",new AppraisalException("TangibleNetWorthProjectedNextYear3",8));
            errorMessages.put("E172",new AppraisalException("TermLiabilitiesBenchmarkValues",8));
            errorMessages.put("E173",new AppraisalException("TermLiabilitiesLastYear1",8));
            errorMessages.put("E174",new AppraisalException("TermLiabilitiesLastYear2",8));
            errorMessages.put("E175",new AppraisalException("TermLiabilitiesCurrentYear",8));
            errorMessages.put("E176",new AppraisalException("TermLiabilitiesProjectedNextYear1",8));
            errorMessages.put("E177",new AppraisalException("TermLiabilitiesProjectedNextYear2",8));
            errorMessages.put("E178",new AppraisalException("TermLiabilitiesProjectedNextYear3",8));
            errorMessages.put("E179",new AppraisalException("NetBlockBenchmarkValues",8));
            errorMessages.put("E180",new AppraisalException("NetBlockLastYear1",8));
            errorMessages.put("E181",new AppraisalException("NetBlockLastYear2",8));
            errorMessages.put("E182",new AppraisalException("NetBlockCurrentYear",8));
            errorMessages.put("E183",new AppraisalException("NetBlockProjectedNextYear1",8));
            errorMessages.put("E184",new AppraisalException("NetBlockProjectedNextYear2",8));
            errorMessages.put("E185",new AppraisalException("NetBlockProjectedNextYear3",8));
            errorMessages.put("E186",new AppraisalException("NonCurrentAssetBenchmarkValues",8));
            errorMessages.put("E187",new AppraisalException("NonCurrentAssetLastYear1",8));
            errorMessages.put("E188",new AppraisalException("NonCurrentAssetLastYear2",8));
            errorMessages.put("E189",new AppraisalException("NonCurrentAssetCurrentYear",8));
            errorMessages.put("E190",new AppraisalException("NonCurrentAssetProjectedNextYear1",8));
            errorMessages.put("E191",new AppraisalException("NonCurrentAssetProjectedNextYear2",8));
            errorMessages.put("E192",new AppraisalException("NonCurrentAssetProjectedNextYear3",8));
            errorMessages.put("E193",new AppraisalException("CurrentAssetBenchmarkValues",8));
            errorMessages.put("E194",new AppraisalException("CurrentAssetLastYear1",8));
            errorMessages.put("E195",new AppraisalException("CurrentAssetLastYear2",8));
            errorMessages.put("E196",new AppraisalException("CurrentAssetCurrentYear",8));
            errorMessages.put("E197",new AppraisalException("CurrentAssetProjectedNextYear1",8));
            errorMessages.put("E198",new AppraisalException("CurrentAssetProjectedNextYear2",8));
            errorMessages.put("E199",new AppraisalException("CurrentAssetProjectedNextYear3",8));
            errorMessages.put("E200",new AppraisalException("CurrentLiabilitiesBenchmarkValues",8));
            errorMessages.put("E201",new AppraisalException("CurrentLiabilitiesLastYear1",8));
            errorMessages.put("E202",new AppraisalException("CurrentLiabilitiesLastYear2",8));
            errorMessages.put("E203",new AppraisalException("CurrentLiabilitiesCurrentYear",8));
            errorMessages.put("E204",new AppraisalException("CurrentLiabilitiesProjectedNextYear1",8));
            errorMessages.put("E205",new AppraisalException("CurrentLiabilitiesProjectedNextYear2",8));
            errorMessages.put("E206",new AppraisalException("CurrentLiabilitiesProjectedNextYear3",8));
            errorMessages.put("E207",new AppraisalException("NetWorkingCapitalBenchmarkValues",8));
            errorMessages.put("E208",new AppraisalException("NetWorkingCapitalLastYear1",8));
            errorMessages.put("E209",new AppraisalException("NetWorkingCapitalLastYear2",8));
            errorMessages.put("E210",new AppraisalException("NetWorkingCapitalCurrentYear",8));
            errorMessages.put("E211",new AppraisalException("NetWorkingCapitalProjectedNextYear1",8));
            errorMessages.put("E212",new AppraisalException("NetWorkingCapitalProjectedNextYear2",8));
            errorMessages.put("E213",new AppraisalException("NetWorkingCapitalProjectedNextYear3",8));
            errorMessages.put("E214",new AppraisalException("NetSalesBenchmarkValues",8));
            errorMessages.put("E215",new AppraisalException("NetSalesLastYear1",8));
            errorMessages.put("E216",new AppraisalException("NetSalesLastYear2",8));
            errorMessages.put("E217",new AppraisalException("NetSalesCurrentYear",8));
            errorMessages.put("E218",new AppraisalException("NetSalesProjectedNextYear1",8));
            errorMessages.put("E219",new AppraisalException("NetSalesProjectedNextYear2",8));
            errorMessages.put("E220",new AppraisalException("NetSalesProjectedNextYear3",8));
            errorMessages.put("E221",new AppraisalException("ProfitAfterTaxBenchmarkValues",8));
            errorMessages.put("E222",new AppraisalException("ProfitAfterTaxLastYear1",8));
            errorMessages.put("E223",new AppraisalException("ProfitAfterTaxLastYear2",8));
            errorMessages.put("E224",new AppraisalException("ProfitAfterTaxCurrentYear",8));
            errorMessages.put("E225",new AppraisalException("ProfitAfterTaxProjectedNextYear1",8));
            errorMessages.put("E226",new AppraisalException("ProfitAfterTaxProjectedNextYear2",8));
            errorMessages.put("E227",new AppraisalException("ProfitAfterTaxProjectedNextYear3",8));
            errorMessages.put("E228",new AppraisalException("CashGenerationBenchmarkValues",8));
            errorMessages.put("E229",new AppraisalException("CashGenerationLastYear1",8));
            errorMessages.put("E230",new AppraisalException("CashGenerationLastYear2",8));
            errorMessages.put("E231",new AppraisalException("CashGenerationCurrentYear",8));
            errorMessages.put("E232",new AppraisalException("CashGenerationProjectedNextYear1",8));
            errorMessages.put("E233",new AppraisalException("CashGenerationProjectedNextYear2",8));
            errorMessages.put("E234",new AppraisalException("CashGenerationProjectedNextYear3",8));
            errorMessages.put("E235",new AppraisalException("CurrentRatioBenchmarkValues",11));
            errorMessages.put("E236",new AppraisalException("CurrentRatioLastYear1",11));
            errorMessages.put("E237",new AppraisalException("CurrentRatioLastYear2",11));
            errorMessages.put("E238",new AppraisalException("CurrentRatioCurrentYear",11));
            errorMessages.put("E239",new AppraisalException("CurrentRatioProjectedNextYear1",11));
            errorMessages.put("E240",new AppraisalException("CurrentRatioProjectedNextYear2",11));
            errorMessages.put("E241",new AppraisalException("CurrentRatioProjectedNextYear3",11));
            errorMessages.put("E242",new AppraisalException("TOLorTNW_BenchmarkValues",11));
            errorMessages.put("E243",new AppraisalException("TOLorTNW_LastYear1",11));
            errorMessages.put("E244",new AppraisalException("TOLorTNW_LastYear2",11));
            errorMessages.put("E245",new AppraisalException("TOLorTNW_CurrentYear",11));
            errorMessages.put("E246",new AppraisalException("TOLorTNW_ProjectedNextYear1",11));
            errorMessages.put("E247",new AppraisalException("TOLorTNW_ProjectedNextYear2",11));
            errorMessages.put("E248",new AppraisalException("TOLorTNW_ProjectedNextYear3",11));
            errorMessages.put("E249",new AppraisalException("FixedAssetCoverageRatioBenchmarkValues",11));
            errorMessages.put("E250",new AppraisalException("FixedAssetCoverageRatioLastYear1",11));
            errorMessages.put("E251",new AppraisalException("FixedAssetCoverageRatioLastYear2",11));
            errorMessages.put("E252",new AppraisalException("FixedAssetCoverageRatioCurrentYear",11));
            errorMessages.put("E253",new AppraisalException("FixedAssetCoverageRatioProjectedNextYear1",11));
            errorMessages.put("E254",new AppraisalException("FixedAssetCoverageRatioProjectedNextYear2",11));
            errorMessages.put("E255",new AppraisalException("FixedAssetCoverageRatioProjectedNextYear3",11));
            errorMessages.put("E256",new AppraisalException("CommentOnFinancialParametersBenchmarkValues",8));
            errorMessages.put("E257",new AppraisalException("CommentOnFinancialParametersLastYear1",8));
            errorMessages.put("E258",new AppraisalException("CommentOnFinancialParametersLastYear2",8));
            errorMessages.put("E259",new AppraisalException("CommentOnFinancialParametersCurrentYear",8));
            errorMessages.put("E260",new AppraisalException("CommentOnFinancialParametersProjectedNextYear1",8));
            errorMessages.put("E261",new AppraisalException("CommentOnFinancialParametersProjectedNextYear2",8));
            errorMessages.put("E262",new AppraisalException("CommentOnFinancialParametersProjectedNextYear3",8));
            errorMessages.put("E263",new AppraisalException("CostOfLandAndBuilding",8));
            errorMessages.put("E264",new AppraisalException("CostOfPlantAndMachinery",8));
            errorMessages.put("E265",new AppraisalException("CostOfOtherFixedAssets",8));
            errorMessages.put("E266",new AppraisalException("MarginMoneyOfWorkingCapital",8));
            errorMessages.put("E267",new AppraisalException("ProvisionForContingencies",8));
            errorMessages.put("E268",new AppraisalException("PreoperativeExpenses",8));
            errorMessages.put("E269",new AppraisalException("TotalCostOfProject",15));
            errorMessages.put("E270",new AppraisalException("PromotersCapital",8));
            errorMessages.put("E271",new AppraisalException("PromotersTermLoan",8));
            errorMessages.put("E272",new AppraisalException("TotalMeansOfFinance",15));
            errorMessages.put("E273",new AppraisalException("RepaymentAverageDSCR",8));
            errorMessages.put("E274",new AppraisalException("RepaymentPeriod",8));
            errorMessages.put("E275",new AppraisalException("NetProfit_Projected_FY1",8));
            errorMessages.put("E276",new AppraisalException("NetProfit_Projected_FY2",8));
            errorMessages.put("E277",new AppraisalException("NetProfit_Projected_FY3",8));
            errorMessages.put("E278",new AppraisalException("NetProfit_Projected_FY4",8));
            errorMessages.put("E279",new AppraisalException("NetProfit_Projected_FY5",8));
            errorMessages.put("E280",new AppraisalException("InterestOnTermLoan_Projected_FY1",8));
            errorMessages.put("E281",new AppraisalException("InterestOnTermLoan_Projected_FY2",8));
            errorMessages.put("E282",new AppraisalException("InterestOnTermLoan_Projected_FY3",8));
            errorMessages.put("E283",new AppraisalException("InterestOnTermLoan_Projected_FY4",8));
            errorMessages.put("E284",new AppraisalException("InterestOnTermLoan_Projected_FY5",8));
            errorMessages.put("E285",new AppraisalException("DepreciationAndPreoperative_Projected_FY1",8));
            errorMessages.put("E286",new AppraisalException("DepreciationAndPreoperative_Projected_FY2",8));
            errorMessages.put("E287",new AppraisalException("DepreciationAndPreoperative_Projected_FY3",8));
            errorMessages.put("E288",new AppraisalException("DepreciationAndPreoperative_Projected_FY4",8));
            errorMessages.put("E289",new AppraisalException("DepreciationAndPreoperative_Projected_FY5",8));
            errorMessages.put("E290",new AppraisalException("Total_A_Projected_FY1",15));
            errorMessages.put("E291",new AppraisalException("Total_A_Projected_FY2",15));
            errorMessages.put("E292",new AppraisalException("Total_A_Projected_FY3",15));
            errorMessages.put("E293",new AppraisalException("Total_A_Projected_FY4",15));
            errorMessages.put("E294",new AppraisalException("Total_A_Projected_FY5",15));
            errorMessages.put("E295",new AppraisalException("PaymentTowardsPrincipal_Projected_FY1",8));
            errorMessages.put("E296",new AppraisalException("PaymentTowardsPrincipal_Projected_FY2",8));
            errorMessages.put("E297",new AppraisalException("PaymentTowardsPrincipal_Projected_FY3",8));
            errorMessages.put("E298",new AppraisalException("PaymentTowardsPrincipal_Projected_FY4",8));
            errorMessages.put("E299",new AppraisalException("PaymentTowardsPrincipal_Projected_FY5",8));
            errorMessages.put("E300",new AppraisalException("PaymentTowardsInterest_Projected_FY1",8));
            errorMessages.put("E301",new AppraisalException("PaymentTowardsInterest_Projected_FY2",8));
            errorMessages.put("E302",new AppraisalException("PaymentTowardsInterest_Projected_FY3",8));
            errorMessages.put("E303",new AppraisalException("PaymentTowardsInterest_Projected_FY4",8));
            errorMessages.put("E304",new AppraisalException("PaymentTowardsInterest_Projected_FY5",8));
            errorMessages.put("E305",new AppraisalException("Total_B_Projected_FY1",15));
            errorMessages.put("E306",new AppraisalException("Total_B_Projected_FY2",15));
            errorMessages.put("E307",new AppraisalException("Total_B_Projected_FY3",15));
            errorMessages.put("E308",new AppraisalException("Total_B_Projected_FY4",15));
            errorMessages.put("E309",new AppraisalException("Total_B_Projected_FY5",15));
            errorMessages.put("E310",new AppraisalException("DSCR_Projected_FY1",10));
            errorMessages.put("E311",new AppraisalException("AverageDSCR",10));
            errorMessages.put("E312",new AppraisalException("RepaymentObligation",100));
            errorMessages.put("E313",new AppraisalException("PromissoryNote_AmountCoveredDocument ",7));
            errorMessages.put("E314",new AppraisalException("PromissoryNote_DateOfExecution ",20));
            errorMessages.put("E315",new AppraisalException("PromissoryNote_ExecutedBy ",100));
            errorMessages.put("E316",new AppraisalException("TermLoanAgreement_AmountCoveredDocument ",7));
            errorMessages.put("E317",new AppraisalException("TermLoanAgreement_DateOfExecution ",20));
            errorMessages.put("E318",new AppraisalException("TermLoanAgreement_ExecutedBy",100));
            errorMessages.put("E319",new AppraisalException("HypOfPlantAndMachinery_AmountCoveredDocument ",7));
            errorMessages.put("E320",new AppraisalException("HypOfPlantAndMachinery_DateOfExecution ",20));
            errorMessages.put("E321",new AppraisalException("HypOfPlantAndMachinery_ExecutedBy",100));
            errorMessages.put("E322",new AppraisalException("HypOfStockAndReceivable_AmountCoveredDocument ",7));
            errorMessages.put("E323",new AppraisalException("HypOfStockAndReceivable_DateOfExecution ",20));
            errorMessages.put("E324",new AppraisalException("HypOfStockAndReceivable_ExecutedBy",100));
            errorMessages.put("E325",new AppraisalException("PersonalGuarantee_AmountCoveredDocument ",7));
            errorMessages.put("E326",new AppraisalException("PersonalGuarantee_DateOfExecution ",20));
            errorMessages.put("E327",new AppraisalException("PersonalGuarantee_ExecutedBy",100));
            errorMessages.put("E328",new AppraisalException("PersonalGuarantee_ReasonsOfDeficiencyIfAny ",100));
            errorMessages.put("E329",new AppraisalException("Stock_WhetherWthBankClause",10));
            errorMessages.put("E330",new AppraisalException("Stock_AmountCoveredByInsurance",10));
            errorMessages.put("E331",new AppraisalException("Stock_ValidUpto",20));
            errorMessages.put("E332",new AppraisalException("Stock_NameOfTheCompany",100));
            errorMessages.put("E333",new AppraisalException("PlantMachinery_WhetherWthBankClause",10));
            errorMessages.put("E334",new AppraisalException("PlantMachinery_AmountCoveredByInsurance",10));
            errorMessages.put("E335",new AppraisalException("PlantMachinery_ValidUpto",20));
            errorMessages.put("E336",new AppraisalException("PlantMachinery_NameOfTheCompany",100));
            errorMessages.put("E337",new AppraisalException("Others_WhetherWthBankClause",10));
            errorMessages.put("E338",new AppraisalException("Others_AmountCoveredByInsurance",10));
            errorMessages.put("E339",new AppraisalException("Others_ValidUpto",20));
            errorMessages.put("E340",new AppraisalException("Others_NameOfTheCompany",100));
            errorMessages.put("E341",new AppraisalException("LastYear_CreditRelationSince",50));
            errorMessages.put("E342",new AppraisalException("LastYear_LastReviewOn",50));
            errorMessages.put("E343",new AppraisalException("LastYear_InterestEarned",50));
            errorMessages.put("E344",new AppraisalException("LastYear_CommissionEarned",50));
            errorMessages.put("E345",new AppraisalException("LastYear_ServiceChargesAndOtherIncomeEarned ",50));
            errorMessages.put("E346",new AppraisalException("CurrentYear_CreditRelationSince",50));
            errorMessages.put("E347",new AppraisalException("CurrentYear_LastReviewOn",50));
            errorMessages.put("E348",new AppraisalException("CurrentYear_InterestEarned",50));
            errorMessages.put("E349",new AppraisalException("CurrentYear_CommissionEarned",50));
            errorMessages.put("E350",new AppraisalException("CurrentYear_ServiceChargesAndOtherIncomeEarned",50));
            errorMessages.put("E351",new AppraisalException("ProofOfIdentity",4));
            errorMessages.put("E352",new AppraisalException("ProofOfResidence",4));
            errorMessages.put("E353",new AppraisalException("ProofOfCaste",4));
            errorMessages.put("E354",new AppraisalException("ProofOfIdentityOrAddressOfTheBusiness",4));
            errorMessages.put("E355",new AppraisalException("FinancialInstitution",4));
            errorMessages.put("E356",new AppraisalException("StatementOfBankAccounts",4));
            errorMessages.put("E357",new AppraisalException("LastTwoYearsBalanceSheets ",4));
            errorMessages.put("E358",new AppraisalException("ProjectedBalanceSheets",4));
            errorMessages.put("E359",new AppraisalException("SalesAchieved",4));
            errorMessages.put("E360",new AppraisalException("ProjectReport",4));
            errorMessages.put("E361",new AppraisalException("DSCR_Projected_FY2",10));
            errorMessages.put("E362",new AppraisalException("DSCR_Projected_FY3",10));
            errorMessages.put("E363",new AppraisalException("DSCR_Projected_FY4",10));
            errorMessages.put("E364",new AppraisalException("DSCR_Projected_FY5",10));

     }
     public UBILoanAppraisalExceptions(String stepCode,String errCode,int foundLength){  
         // throw new UBILoanAppraisalExceptions("E001",new Throwable(UBILoanAppraisalExceptions.errorMessages.get("STEP1")));
         this(stepMessages.get(stepCode)+"Invalid Length, Field: "+errorMessages.get(errCode).getMessage()+", Actual: "+errorMessages.get(errCode).getLimit()+", Found:"+foundLength,new Throwable(errCode));
     } 
     public UBILoanAppraisalExceptions(String message,Throwable details){  
        super(message,details);  
     } 
     
   public static class AppraisalException{
       String message;
       int limit;

        public AppraisalException(String message, int limit) {
            this.message = message;
            this.limit = limit;
        }
       
        public String getMessage() {
            return message;
        }

        public int getLimit() {
            return limit;
        }
       
   }
}

