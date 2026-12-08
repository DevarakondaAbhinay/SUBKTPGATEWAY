/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Suresh
 */
@XmlRootElement(name = "FX_Appraisal")
public class FXAppraisalForm {
    private String LoginId;
    private String Password;
    private String Designation;
    
    private String ApplicationDate;
    private String ApplicationId;
    private String productCode;
    //1:House and Documents Verification
    //1A:House verification
    private String No_of_Dependents;//No of Dependents
    private String No_of_Adults;//Adults
    private String No_of_Children;//Children
    private String isChildrenGoingToSchool;//Children going to school?
    private String Latest_House_Electricity_Payment;//Latest house electricity bill payment
    private String House_Ownership;//House Ownership
    private String Owned_Details;//If Owned
    private String ResidingIn_CurrentHouse_Since; //If rented Residing in current house since (Yrs)
    private String isClient_LivingIn_SameHouse_AsPer_LoanApplication;//Client living in same hose mentioned in Loan application?
    //1B:Documents verification-Client
    private String Original_Client_IdentityProof;//Original Identity  Proof
    private String Original_Client_AddressProof;//Original Address proof
    private String Original_Client_OwnershipProof;//Original ownership proof
    private String Original_Client_UtilityBillsProof;//Original; utility bills proof
    //1C:Documents verification-Guarantor
    private String Original_Guarantor_IdentityProof;//Original Identity  Proof
    private String Original_Guarantor_AddressProof;//Original Address proof
    private String HousePowerBillPhoto;
    private String ShopPowerBillPhoto;
    private String RentAgreementPhoto1;
    private String RentAgreementPhoto2;
    private String ShopLicencePhoto;
    
    //2:Reference Check
    //2A:House Location
    private String HouseLoc_Ref1_Name;//Name of Reference 1
    private String HouseLoc_Ref1_Occupation;//Occupation
    private String HouseLoc_Ref1_Relation;//Relation with applicant
    private String HouseLoc_Ref1_LengthOfTimeKnown;//Length of time known(How long have you known the applicant)
    private String HouseLoc_Ref1_Feedback;//Feedback about client
    private String HouseLoc_Ref2_Name;//Name of Reference 2
    private String HouseLoc_Ref2_Occupation;//Occupation
    private String HouseLoc_Ref2_Relation;//Relation with applicant
    private String HouseLoc_Ref2_LengthOfTimeKnown;//Length of time known(How long have you known the applicant)
    private String HouseLoc_Ref2_Feedback;//Feedback about client
    private String HouseLoc_Latitude;
    private String HouseLoc_Longitude;
    //2B:Business Location
    private String BusinessLoc_Ref1_Name;//Name of Reference 1
    private String BusinessLoc_Ref1_Occupation;//Occupation
    private String BusinessLoc_Ref1_Relation;//Relation with applicant
    private String BusinessLoc_Ref1_LengthOfTimeKnown;//Length of time known(How long have you known the applicant)
    private String BusinessLoc_Ref1_Feedback;//Feedback about client
    private String BusinessLoc_Ref2_Name;//Name of Reference 2
    private String BusinessLoc_Ref2_Occupation;//Occupation
    private String BusinessLoc_Ref2_Relation;//Relation with applicant
    private String BusinessLoc_Ref2_LengthOfTimeKnown;//Length of time known(How long have you known the applicant)
    private String BusinessLoc_Ref2_Feedback;//Feedback about client
    private String BusinessLoc_Latitude;
    private String BusinessLoc_Longitude;
    
    //2C:Suppliers
    private String Supplier1_Name;//Name of supplier 1
    private String Supplier1_MobileNo;//Mobile No
    private String Supplier1_FrequencyOfPurchasesPerYr;//Frequency of Purchases (per Year)
    private String Supplier1_ClientSinceKnow;//Know the client since (Yrs)
    private String Supplier1_AvgPurchase_EachTime;//Avg. purchase each time
    private String Supplier1_Feedback;//Feedback about client
    private String Supplier2_Name;//Name of supplier 2
    private String Supplier2_MobileNo;//Mobile No
    private String Supplier2_FrequencyOfPurchasesPerYr;//Frequency of Purchases (per Year)
    private String Supplier2_ClientSinceKnow;//Know the client since (Yrs)
    private String Supplier2_AvgPurchase_EachTime;//Avg. purchase each time
    private String Supplier2_Feedback;//Feedback about client
    
    //3:Employee/Worker Details
    //3A:Full time Employees/Workers
    private String No_Of_FullTime_FamilyMembers_AsEmp;//No. of Family members
    private String No_Of_FullTime_EmpOrWorkers;//No. of employees/Workers 
    /*private String Total_FullTime_EmpOrWorkers;//Total Full time employees/Workers */
    //3B:Part time Employees/Workers
    private String No_Of_PartTime_FamilyMembers_AsEmp;//No. of Family members
    private String No_Of_PartTime_EmpOrWorkers;//No. of employees/Workers 
    /*private String Total_PartTime_EmpOrWorkers;//Total Part time employees/Workers */
    
    //4:Non-Financial Information
    //4A:Business Non-Financial Information
    private String Business_Relocation_Risk;//Business relocation risk
    private String Business_ManagedBy;//Business Managed by
    private String isBorrower_having_valid_BusinessDocuments;//Does borrower having valid documents to run business
    private String Level_Of_Formalisation;//Level of formalisation
    private String Market_Reputation;//Market reputation of borrower
    private String Social_Reputation;//Social reputation of borrower
    private String Latest_Shop_Electricity_Payment;//Latest shop electricity bill payment
    private String Housekeeping_Of_BusinessPremises;//Housekeeping of business premises
    private String Business_PurchaseRecords;//Business records/ Book keeping (Purchase)
    private String Business_SalesRecords;//Business records/ Book keeping (Sales)
    private String Preferred_RepaymentMode;//Preferred repayment mode
    
    //5:Cash Flows
    //5A:Monthly business sales
    private String Monthly_Main_BusinessSales;//Main Business
    private String Monthly_Other_BusinessSales1;//Other business/family business
    private String Monthly_Other_BusinessSales2;//Other business/family business
    /*private String TotalMonthly_BusinessSales;//Total Monthly Business Sales */
    //5B:Monthly business expenditure
    private String Monthly_InputCost_For_MainBusinessExpenditure;//Purchase price of goods (Stock) for main business
    private String Monthly_InputCost_For_OtherBusinessExpenditure;//Purchase price of goods (Stock) for other business
    private String Monthly_BusinessExpenditure_Salaries;//Salaries/wages
    private String Monthly_BusinessExpenditure_Rent;//Rent
    private String Monthly_BusinessExpenditure_Utilities;//Utilities
    private String Monthly_BusinessExpenditure_Electricity;//Electricity
    private String Monthly_BusinessExpenditure_Water;//Water
    private String Monthly_BusinessExpenditure_Telephone;//Telephone/Mobile
    private String Monthly_BusinessExpenditure_Internet;//Internet
    private String Monthly_BusinessExpenditure_Cable;//Cable
    private String Monthly_BusinessExpenditure_Transportation;//Transportation for business activities
    private String Monthly_BusinessExpenditure_ShopInsurance;//Shop insurance
    private String Monthly_BusinessExpenditure_Tax;//Permits/License/Tax
    private String Monthly_BusinessExpenditure_Maintenance;//Maintenance/ Replacement
    private String Monthly_BusinessExpenditure_LoanRepayments;//Loan Repayments
    private String Monthly_BusinessExpenditure_OtherExpenses;//Other expenses
    //5C:Monthly household income
    private String Monthly_Household_Income;//Monthly household income,Auto sum(all business expenses)
    //5D:Monthly household expenses
    private String Monthly_HouseholdExpenses_Goods;//Food and household goods
    private String Monthly_HouseholdExpenses_Rent;//Rent
    private String Monthly_HouseholdExpenses_AvgMedicine;//Average Hospital/ Medicine
    private String Monthly_HouseholdExpenses_Education;//Education
    private String Monthly_HouseholdExpenses_Electricity;//Electricity
    private String Monthly_HouseholdExpenses_Water;//Water
    private String Monthly_HouseholdExpenses_Cable;//Cable
    private String Monthly_HouseholdExpenses_Communication;//Communication (Mobile and Internet)
    private String Monthly_HouseholdExpenses_Transportation;//Transportation for household travel
    private String Monthly_HouseholdExpenses_HealthInsurance;//Health insurance
    private String Monthly_HouseholdExpenses_LifeInsurance;//Life insurance
    private String Monthly_HouseholdExpenses_AccidentInsurance;//Personal accident insurance
    private String Monthly_HouseholdExpenses_Savings;//Savings (SHG/RD/Beesi/Chit funds/Others)
    private String Monthly_HouseholdExpenses_FinanSupportToRelatives;//Financial support to relatives
    private String Monthly_HouseholdExpenses_LoanRepayments;//Loan Repayments
    private String Monthly_HouseholdExpenses_Other;//Other expenses
    private String Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR;//Preferred EMI Mentioned by Customer to CSR
    
    //6:Recommendations
    //6A:Field Executive(FX)
    private String FX_Appraisal_Comments;//FX Comments
    private String FX_Recommended_LoanAmount;//Recommended loan amount
    private String FX_Recommended_InstalmentAmount;//Instalment amount
    private String FX_Recommended_NoOfMonths;//No of months
    //6B:Transaction Executive(TE)
    private String TE_Appraisal_Comments;//TE Comments
    private String TE_Recommended_LoanAmount;//Recommended loan amount
    private String TE_Recommended_InstalmentAmount;//Instalment amount
    private String TE_Recommended_NoOfMonths;//No of months
    //6C:Unit Head(UH)
    private String UH_Appraisal_Comments;//UH Comments
    private String UH_Recommended_LoanAmount;//Recommended loan amount
    private String UH_Recommended_InstalmentAmount;//Instalment amount
    private String UH_Recommended_NoOfMonths;//No of months
    //HOLC 
    private String HOLC_EmpName;
    private String HOLC_Recommended_LoanAmount;//Recommended loan amount
    private String HOLC_Recommended_InstalmentAmount;//Instalment amount
    private String HOLC_Recommended_NoOfMonths;//No of months
    private String HOLC_Remarks;
    
    //7:Cash-Flow Addendum
    //7A:Traders
    private String TypeOfBusiness;
    private String Traders;//Traders(Json Object contains array of Trader Object values)
    //7B:Manufacturing_Units
    private String Manufacturing_Units;//Manufacturing Units(Json Object contains array of Manufacturing Object values)
    //7C:MovableAssets
    private String MovableAssets;//Movable assets(Json Object contains array of MovableAssets Object values)
    private String RawMaterials;
    private String ImMovableAssets;
    //7D:Upload Pictures
    private String InsidePicture1;//Inside-Browse-1
    private String InsidePicture2;//Inside-Browse-2
    private String OutsidePicture1;//Outside Browse-1
    private String OutsidePicture2;//Outside Browse-2
    private String PurchaseBillPhoto1;
    private String PurchaseBillPhoto2;
    private String SalesBillPhoto1;
    private String SalesBillPhoto2;
    
    //8:Additional Information
    private String BusinessSector;//Business sector
    private String BusinessPremise_Ownership;//Business premise ownership
    private String IfRented_Since_HowManyYears;//If rented Since how many years
    private String BusinessLocation;//Business location
    private String LoanPurpose;//Loan Purpose
    private String AlternateIncome;//Alternate income from verifiable sources
    private String BankingTransactions;//Banking transactions 
    private String CreditBeureau_History;//Credit beureau history
    
    //9:Guarantor details
    //9A:Guarantor details
    private String TypeOfApplication;
    private String GroupId;
    private String GroupName;
    private String TypeOfGuarantor;
    private String GuarantorName;//Name of Guarantor 
    private String GuarantorPhoto;
    private String GuarantorIDProofType;
    private String GuarantorIDProofValue;
    private String GuarantorIDProofUpload;
    private String GuarantorAddressProofType;
    private String GuarantorAddressProofValue;
    private String GuarantorAddressProofUpload;
    private String GuarantorAadharBackUpload;
    private String GuarantorIncomeOrAssertValue;
    private String GuarantorIncomeOrAssertUpload;
    private String GuarantorProfessional;
    private String GuarantorContactNo;//Contact No. 
    private String GuarantorRelationshipWithApplicant;//Relationship of Guarantor with applicant 
    private String GuarantorIdCardUpload;
    private String GuarantorITRLastYear1Upload;
    private String GuarantorITRLastYear2Upload;
    private String GuarantorBankStatementUpload;
    private String GuarantorCibil;
    private String GuarantorCibilUpload;
    //9B:Current Address (Residence)
    private String GuarantorCurrentAddressHNo;//H. No
    private String GuarantorCurrentAddressFloor;//Floor
    private String GuarantorCurrentAddressStreet;//street
    private String GuarantorCurrentAddressLocality;//Locality
    private String GuarantorCurrentAddressLandmark;//Landmark
    private String GuarantorCurrentAddressPlace;//Place
    private String GuarantorCurrentAddressDist;//Dist
    private String GuarantorCurrentAddressPin;//Pin
    //9C:Business Address
    private String GuarantorBusinessAddressShopName;//Shop name
    private String GuarantorBusinessAddressHNo;//H. No
    private String GuarantorBusinessAddressFloor;//Floor
    private String GuarantorBusinessAddressStreet;//street
    private String GuarantorBusinessAddressLocality;//Locality
    private String GuarantorBusinessAddressLandmark;//Landmark
    private String GuarantorBusinessAddressPlace;//Place
    private String GuarantorBusinessAddressDist;//Dist
    private String GuarantorBusinessAddressPin;//Pin
    //9D:Permanent Address
    private String GuarantorPermanentAddressHNo;//H. No
    private String GuarantorPermanentAddressFloor;//Floor
    private String GuarantorPermanentAddressStreet;//street
    private String GuarantorPermanentAddressLocality;//Locality
    private String GuarantorPermanentAddressLandmark;//Landmark
    private String GuarantorPermanentAddressPlace;//Place
    private String GuarantorPermanentAddressDist;//Dist
    private String GuarantorPermanentAddressPin;//Pin
    
    private String Appraisal_SourcedFrom;
    private String submission;
    
    private String status;
    private String reason;
    private String Applicantname;
    private String ApplicantPhoto;
    private String HousePhoto;
    private String MobileNo;
    private String FX_Name;
    private String UH_Name;
    private String Monthly_InstalmentAmount;
    private String LoanAmount;
    private String No_Of_Instalments;
    private String Gender;
    private String IDProofType;
    private String IDProofValue;
    private String IDProofUpload;
    private String AddressProofType;
    private String AddressProofValue;
    private String AddressProofUpload;
    private String AnnualIncome;
    private String FamilyExpenditure;
    
    private double Total_Weighted_Score;
    private String Credit_Score;
    
    private String Applicant_ITRfy_1;
    private String Applicant_ITRfy_2;
    private String Applicant_ITRfy_3;
    
    private String Applicant_ITRfy_1upload;
    private String Applicant_ITRfy_2upload;
    private String Applicant_ITRfy_3upload;
    
    public enum SOURCED{
        WEB("WEB"),TAB("TAB");
        private String value;
        
        SOURCED(String value){
            this.value = value;
        }
        @Override
        public String toString() {
            return this.value;
        }
    }

    @XmlElement(name = "LoginId")
    public String getLoginId() {
        return LoginId;
    }

    public void setLoginId(String LoginId) {
        this.LoginId = LoginId;
    }

    @XmlElement(name = "Password")
    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    @XmlElement(name = "Designation")
    public String getDesignation() {
        return Designation;
    }

    public void setDesignation(String Designation) {
        this.Designation = Designation;
    }

    @XmlElement(name = "ApplicationDate")
    public String getApplicationDate() {
        return ApplicationDate;
    }

    public void setApplicationDate(String ApplicationDate) {
        this.ApplicationDate = ApplicationDate;
    }
    
    @XmlElement(name = "ApplicationId")
    public String getApplicationId() {
        return ApplicationId;
    }

    public void setApplicationId(String ApplicationId) {
        this.ApplicationId = ApplicationId;
    }

    @XmlElement(name = "ProductCode")
    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
    
    @XmlElement(name = "No_of_Dependents")
    public String getNo_of_Dependents() {
        return No_of_Dependents;
    }

    public void setNo_of_Dependents(String No_of_Dependents) {
        this.No_of_Dependents = No_of_Dependents;
    }

    @XmlElement(name = "No_of_Adults")
    public String getNo_of_Adults() {
        return No_of_Adults;
    }

    public void setNo_of_Adults(String No_of_Adults) {
        this.No_of_Adults = No_of_Adults;
    }

    @XmlElement(name = "No_of_Children")
    public String getNo_of_Children() {
        return No_of_Children;
    }

    public void setNo_of_Children(String No_of_Children) {
        this.No_of_Children = No_of_Children;
    }

    @XmlElement(name = "IsChildrenGoingToSchool")
    public String getIsChildrenGoingToSchool() {
        return isChildrenGoingToSchool;
    }

    public void setIsChildrenGoingToSchool(String isChildrenGoingToSchool) {
        this.isChildrenGoingToSchool = isChildrenGoingToSchool;
    }

    @XmlElement(name = "Latest_House_Electricity_Payment")
    public String getLatest_House_Electricity_Payment() {
        return Latest_House_Electricity_Payment;
    }

    public void setLatest_House_Electricity_Payment(String Latest_House_Electricity_Payment) {
        this.Latest_House_Electricity_Payment = Latest_House_Electricity_Payment;
    }

    @XmlElement(name = "House_Ownership")
    public String getHouse_Ownership() {
        return House_Ownership;
    }

    public void setHouse_Ownership(String House_Ownership) {
        this.House_Ownership = House_Ownership;
    }

    @XmlElement(name = "Owned_Details")
    public String getOwned_Details() {
        return Owned_Details;
    }

    public void setOwned_Details(String Owned_Details) {
        this.Owned_Details = Owned_Details;
    }

    @XmlElement(name = "ResidingIn_CurrentHouse_Since")
    public String getResidingIn_CurrentHouse_Since() {
        return ResidingIn_CurrentHouse_Since;
    }

    public void setResidingIn_CurrentHouse_Since(String ResidingIn_CurrentHouse_Since) {
        this.ResidingIn_CurrentHouse_Since = ResidingIn_CurrentHouse_Since;
    }

    @XmlElement(name = "IsClient_LivingIn_SameHouse_AsPer_LoanApplication")
    public String getIsClient_LivingIn_SameHouse_AsPer_LoanApplication() {
        return isClient_LivingIn_SameHouse_AsPer_LoanApplication;
    }

    public void setIsClient_LivingIn_SameHouse_AsPer_LoanApplication(String isClient_LivingIn_SameHouse_AsPer_LoanApplication) {
        this.isClient_LivingIn_SameHouse_AsPer_LoanApplication = isClient_LivingIn_SameHouse_AsPer_LoanApplication;
    }

    @XmlElement(name = "Original_Client_IdentityProof")
    public String getOriginal_Client_IdentityProof() {
        return Original_Client_IdentityProof;
    }

    public void setOriginal_Client_IdentityProof(String Original_Client_IdentityProof) {
        this.Original_Client_IdentityProof = Original_Client_IdentityProof;
    }

    @XmlElement(name = "Original_Client_AddressProof")
    public String getOriginal_Client_AddressProof() {
        return Original_Client_AddressProof;
    }

    public void setOriginal_Client_AddressProof(String Original_Client_AddressProof) {
        this.Original_Client_AddressProof = Original_Client_AddressProof;
    }

    @XmlElement(name = "Original_Client_OwnershipProof")
    public String getOriginal_Client_OwnershipProof() {
        return Original_Client_OwnershipProof;
    }

    public void setOriginal_Client_OwnershipProof(String Original_Client_OwnershipProof) {
        this.Original_Client_OwnershipProof = Original_Client_OwnershipProof;
    }

    @XmlElement(name = "Original_Client_UtilityBillsProof")
    public String getOriginal_Client_UtilityBillsProof() {
        return Original_Client_UtilityBillsProof;
    }

    public void setOriginal_Client_UtilityBillsProof(String Original_Client_UtilityBillsProof) {
        this.Original_Client_UtilityBillsProof = Original_Client_UtilityBillsProof;
    }

    @XmlElement(name = "Original_Guarantor_IdentityProof")
    public String getOriginal_Guarantor_IdentityProof() {
        return Original_Guarantor_IdentityProof;
    }

    public void setOriginal_Guarantor_IdentityProof(String Original_Guarantor_IdentityProof) {
        this.Original_Guarantor_IdentityProof = Original_Guarantor_IdentityProof;
    }

    @XmlElement(name = "Original_Guarantor_AddressProof")
    public String getOriginal_Guarantor_AddressProof() {
        return Original_Guarantor_AddressProof;
    }

    public void setOriginal_Guarantor_AddressProof(String Original_Guarantor_AddressProof) {
        this.Original_Guarantor_AddressProof = Original_Guarantor_AddressProof;
    }
    
    @XmlElement(name = "HousePowerBillPhoto")
    public String getHousePowerBillPhoto() {
        return HousePowerBillPhoto;
    }

    public void setHousePowerBillPhoto(String HousePowerBillPhoto) {
        this.HousePowerBillPhoto = HousePowerBillPhoto;
    }

    @XmlElement(name = "ShopPowerBillPhoto")
    public String getShopPowerBillPhoto() {
        return ShopPowerBillPhoto;
    }

    public void setShopPowerBillPhoto(String ShopPowerBillPhoto) {
        this.ShopPowerBillPhoto = ShopPowerBillPhoto;
    }

    @XmlElement(name = "RentAgreementPhoto1")
    public String getRentAgreementPhoto1() {
        return RentAgreementPhoto1;
    }

    public void setRentAgreementPhoto1(String RentAgreementPhoto1) {
        this.RentAgreementPhoto1 = RentAgreementPhoto1;
    }

    @XmlElement(name = "RentAgreementPhoto2")
    public String getRentAgreementPhoto2() {
        return RentAgreementPhoto2;
    }

    public void setRentAgreementPhoto2(String RentAgreementPhoto2) {
        this.RentAgreementPhoto2 = RentAgreementPhoto2;
    }

    @XmlElement(name = "ShopLicencePhoto")
    public String getShopLicencePhoto() {
        return ShopLicencePhoto;
    }

    public void setShopLicencePhoto(String ShopLicencePhoto) {
        this.ShopLicencePhoto = ShopLicencePhoto;
    }
    
    @XmlElement(name = "HouseLoc_Ref1_Name")
    public String getHouseLoc_Ref1_Name() {
        return HouseLoc_Ref1_Name;
    }

    public void setHouseLoc_Ref1_Name(String HouseLoc_Ref1_Name) {
        this.HouseLoc_Ref1_Name = HouseLoc_Ref1_Name;
    }

    @XmlElement(name = "HouseLoc_Ref1_Occupation")
    public String getHouseLoc_Ref1_Occupation() {
        return HouseLoc_Ref1_Occupation;
    }

    public void setHouseLoc_Ref1_Occupation(String HouseLoc_Ref1_Occupation) {
        this.HouseLoc_Ref1_Occupation = HouseLoc_Ref1_Occupation;
    }

    @XmlElement(name = "HouseLoc_Ref1_Relation")
    public String getHouseLoc_Ref1_Relation() {
        return HouseLoc_Ref1_Relation;
    }

    public void setHouseLoc_Ref1_Relation(String HouseLoc_Ref1_Relation) {
        this.HouseLoc_Ref1_Relation = HouseLoc_Ref1_Relation;
    }

    @XmlElement(name = "HouseLoc_Ref1_LengthOfTimeKnown")
    public String getHouseLoc_Ref1_LengthOfTimeKnown() {
        return HouseLoc_Ref1_LengthOfTimeKnown;
    }

    public void setHouseLoc_Ref1_LengthOfTimeKnown(String HouseLoc_Ref1_LengthOfTimeKnown) {
        this.HouseLoc_Ref1_LengthOfTimeKnown = HouseLoc_Ref1_LengthOfTimeKnown;
    }

    @XmlElement(name = "HouseLoc_Ref1_Feedback")
    public String getHouseLoc_Ref1_Feedback() {
        return HouseLoc_Ref1_Feedback;
    }

    public void setHouseLoc_Ref1_Feedback(String HouseLoc_Ref1_Feedback) {
        this.HouseLoc_Ref1_Feedback = HouseLoc_Ref1_Feedback;
    }

    @XmlElement(name = "HouseLoc_Ref2_Name")
    public String getHouseLoc_Ref2_Name() {
        return HouseLoc_Ref2_Name;
    }

    public void setHouseLoc_Ref2_Name(String HouseLoc_Ref2_Name) {
        this.HouseLoc_Ref2_Name = HouseLoc_Ref2_Name;
    }

    @XmlElement(name = "HouseLoc_Ref2_Occupation")
    public String getHouseLoc_Ref2_Occupation() {
        return HouseLoc_Ref2_Occupation;
    }

    public void setHouseLoc_Ref2_Occupation(String HouseLoc_Ref2_Occupation) {
        this.HouseLoc_Ref2_Occupation = HouseLoc_Ref2_Occupation;
    }

    @XmlElement(name = "HouseLoc_Ref2_Relation")
    public String getHouseLoc_Ref2_Relation() {
        return HouseLoc_Ref2_Relation;
    }

    public void setHouseLoc_Ref2_Relation(String HouseLoc_Ref2_Relation) {
        this.HouseLoc_Ref2_Relation = HouseLoc_Ref2_Relation;
    }

    @XmlElement(name = "HouseLoc_Ref2_LengthOfTimeKnown")
    public String getHouseLoc_Ref2_LengthOfTimeKnown() {
        return HouseLoc_Ref2_LengthOfTimeKnown;
    }

    public void setHouseLoc_Ref2_LengthOfTimeKnown(String HouseLoc_Ref2_LengthOfTimeKnown) {
        this.HouseLoc_Ref2_LengthOfTimeKnown = HouseLoc_Ref2_LengthOfTimeKnown;
    }

    @XmlElement(name = "HouseLoc_Ref2_Feedback")
    public String getHouseLoc_Ref2_Feedback() {
        return HouseLoc_Ref2_Feedback;
    }

    public void setHouseLoc_Ref2_Feedback(String HouseLoc_Ref2_Feedback) {
        this.HouseLoc_Ref2_Feedback = HouseLoc_Ref2_Feedback;
    }

    @XmlElement(name = "BusinessLoc_Ref1_Name")
    public String getBusinessLoc_Ref1_Name() {
        return BusinessLoc_Ref1_Name;
    }

    public void setBusinessLoc_Ref1_Name(String BusinessLoc_Ref1_Name) {
        this.BusinessLoc_Ref1_Name = BusinessLoc_Ref1_Name;
    }

    @XmlElement(name = "BusinessLoc_Ref1_Occupation")
    public String getBusinessLoc_Ref1_Occupation() {
        return BusinessLoc_Ref1_Occupation;
    }

    public void setBusinessLoc_Ref1_Occupation(String BusinessLoc_Ref1_Occupation) {
        this.BusinessLoc_Ref1_Occupation = BusinessLoc_Ref1_Occupation;
    }

    @XmlElement(name = "BusinessLoc_Ref1_Relation")
    public String getBusinessLoc_Ref1_Relation() {
        return BusinessLoc_Ref1_Relation;
    }

    public void setBusinessLoc_Ref1_Relation(String BusinessLoc_Ref1_Relation) {
        this.BusinessLoc_Ref1_Relation = BusinessLoc_Ref1_Relation;
    }

    @XmlElement(name = "BusinessLoc_Ref1_LengthOfTimeKnown")
    public String getBusinessLoc_Ref1_LengthOfTimeKnown() {
        return BusinessLoc_Ref1_LengthOfTimeKnown;
    }

    public void setBusinessLoc_Ref1_LengthOfTimeKnown(String BusinessLoc_Ref1_LengthOfTimeKnown) {
        this.BusinessLoc_Ref1_LengthOfTimeKnown = BusinessLoc_Ref1_LengthOfTimeKnown;
    }

    @XmlElement(name = "BusinessLoc_Ref1_Feedback")
    public String getBusinessLoc_Ref1_Feedback() {
        return BusinessLoc_Ref1_Feedback;
    }

    public void setBusinessLoc_Ref1_Feedback(String BusinessLoc_Ref1_Feedback) {
        this.BusinessLoc_Ref1_Feedback = BusinessLoc_Ref1_Feedback;
    }

    @XmlElement(name = "BusinessLoc_Ref2_Name")
    public String getBusinessLoc_Ref2_Name() {
        return BusinessLoc_Ref2_Name;
    }

    public void setBusinessLoc_Ref2_Name(String BusinessLoc_Ref2_Name) {
        this.BusinessLoc_Ref2_Name = BusinessLoc_Ref2_Name;
    }

    @XmlElement(name = "BusinessLoc_Ref2_Occupation")
    public String getBusinessLoc_Ref2_Occupation() {
        return BusinessLoc_Ref2_Occupation;
    }

    public void setBusinessLoc_Ref2_Occupation(String BusinessLoc_Ref2_Occupation) {
        this.BusinessLoc_Ref2_Occupation = BusinessLoc_Ref2_Occupation;
    }

    @XmlElement(name = "BusinessLoc_Ref2_Relation")
    public String getBusinessLoc_Ref2_Relation() {
        return BusinessLoc_Ref2_Relation;
    }

    public void setBusinessLoc_Ref2_Relation(String BusinessLoc_Ref2_Relation) {
        this.BusinessLoc_Ref2_Relation = BusinessLoc_Ref2_Relation;
    }

    @XmlElement(name = "BusinessLoc_Ref2_LengthOfTimeKnown")
    public String getBusinessLoc_Ref2_LengthOfTimeKnown() {
        return BusinessLoc_Ref2_LengthOfTimeKnown;
    }

    public void setBusinessLoc_Ref2_LengthOfTimeKnown(String BusinessLoc_Ref2_LengthOfTimeKnown) {
        this.BusinessLoc_Ref2_LengthOfTimeKnown = BusinessLoc_Ref2_LengthOfTimeKnown;
    }

    @XmlElement(name = "BusinessLoc_Ref2_Feedback")
    public String getBusinessLoc_Ref2_Feedback() {
        return BusinessLoc_Ref2_Feedback;
    }

    public void setBusinessLoc_Ref2_Feedback(String BusinessLoc_Ref2_Feedback) {
        this.BusinessLoc_Ref2_Feedback = BusinessLoc_Ref2_Feedback;
    }

    @XmlElement(name = "Supplier1_Name")
    public String getSupplier1_Name() {
        return Supplier1_Name;
    }

    public void setSupplier1_Name(String Supplier1_Name) {
        this.Supplier1_Name = Supplier1_Name;
    }

    @XmlElement(name = "Supplier1_MobileNo")
    public String getSupplier1_MobileNo() {
        return Supplier1_MobileNo;
    }

    public void setSupplier1_MobileNo(String Supplier1_MobileNo) {
        this.Supplier1_MobileNo = Supplier1_MobileNo;
    }

    @XmlElement(name = "Supplier1_FrequencyOfPurchasesPerYr")
    public String getSupplier1_FrequencyOfPurchasesPerYr() {
        return Supplier1_FrequencyOfPurchasesPerYr;
    }

    public void setSupplier1_FrequencyOfPurchasesPerYr(String Supplier1_FrequencyOfPurchasesPerYr) {
        this.Supplier1_FrequencyOfPurchasesPerYr = Supplier1_FrequencyOfPurchasesPerYr;
    }

    @XmlElement(name = "Supplier1_ClientSinceKnow")
    public String getSupplier1_ClientSinceKnow() {
        return Supplier1_ClientSinceKnow;
    }

    public void setSupplier1_ClientSinceKnow(String Supplier1_ClientSinceKnow) {
        this.Supplier1_ClientSinceKnow = Supplier1_ClientSinceKnow;
    }

    @XmlElement(name = "Supplier1_AvgPurchase_EachTime")
    public String getSupplier1_AvgPurchase_EachTime() {
        return Supplier1_AvgPurchase_EachTime;
    }

    public void setSupplier1_AvgPurchase_EachTime(String Supplier1_AvgPurchase_EachTime) {
        this.Supplier1_AvgPurchase_EachTime = Supplier1_AvgPurchase_EachTime;
    }

    @XmlElement(name = "Supplier1_Feedback")
    public String getSupplier1_Feedback() {
        return Supplier1_Feedback;
    }

    public void setSupplier1_Feedback(String Supplier1_Feedback) {
        this.Supplier1_Feedback = Supplier1_Feedback;
    }

    @XmlElement(name = "Supplier2_Name")
    public String getSupplier2_Name() {
        return Supplier2_Name;
    }

    public void setSupplier2_Name(String Supplier2_Name) {
        this.Supplier2_Name = Supplier2_Name;
    }

    @XmlElement(name = "Supplier2_MobileNo")
    public String getSupplier2_MobileNo() {
        return Supplier2_MobileNo;
    }

    public void setSupplier2_MobileNo(String Supplier2_MobileNo) {
        this.Supplier2_MobileNo = Supplier2_MobileNo;
    }

    @XmlElement(name = "Supplier2_FrequencyOfPurchasesPerYr")
    public String getSupplier2_FrequencyOfPurchasesPerYr() {
        return Supplier2_FrequencyOfPurchasesPerYr;
    }

    public void setSupplier2_FrequencyOfPurchasesPerYr(String Supplier2_FrequencyOfPurchasesPerYr) {
        this.Supplier2_FrequencyOfPurchasesPerYr = Supplier2_FrequencyOfPurchasesPerYr;
    }

    @XmlElement(name = "Supplier2_ClientSinceKnow")
    public String getSupplier2_ClientSinceKnow() {
        return Supplier2_ClientSinceKnow;
    }

    public void setSupplier2_ClientSinceKnow(String Supplier2_ClientSinceKnow) {
        this.Supplier2_ClientSinceKnow = Supplier2_ClientSinceKnow;
    }

    @XmlElement(name = "Supplier2_AvgPurchase_EachTime")
    public String getSupplier2_AvgPurchase_EachTime() {
        return Supplier2_AvgPurchase_EachTime;
    }

    public void setSupplier2_AvgPurchase_EachTime(String Supplier2_AvgPurchase_EachTime) {
        this.Supplier2_AvgPurchase_EachTime = Supplier2_AvgPurchase_EachTime;
    }

    @XmlElement(name = "Supplier2_Feedback")
    public String getSupplier2_Feedback() {
        return Supplier2_Feedback;
    }

    public void setSupplier2_Feedback(String Supplier2_Feedback) {
        this.Supplier2_Feedback = Supplier2_Feedback;
    }

    @XmlElement(name = "No_Of_FullTime_FamilyMembers_AsEmp")
    public String getNo_Of_FullTime_FamilyMembers_AsEmp() {
        return No_Of_FullTime_FamilyMembers_AsEmp;
    }

    public void setNo_Of_FullTime_FamilyMembers_AsEmp(String No_Of_FullTime_FamilyMembers_AsEmp) {
        this.No_Of_FullTime_FamilyMembers_AsEmp = No_Of_FullTime_FamilyMembers_AsEmp;
    }

    @XmlElement(name = "No_Of_FullTime_EmpOrWorkers")
    public String getNo_Of_FullTime_EmpOrWorkers() {
        return No_Of_FullTime_EmpOrWorkers;
    }

    public void setNo_Of_FullTime_EmpOrWorkers(String No_Of_FullTime_EmpOrWorkers) {
        this.No_Of_FullTime_EmpOrWorkers = No_Of_FullTime_EmpOrWorkers;
    }

    /*@XmlElement(name = "Total_FullTime_EmpOrWorkers")
    public String getTotal_FullTime_EmpOrWorkers() {
        return Total_FullTime_EmpOrWorkers;
    }

    public void setTotal_FullTime_EmpOrWorkers(String Total_FullTime_EmpOrWorkers) {
        this.Total_FullTime_EmpOrWorkers = Total_FullTime_EmpOrWorkers;
    }*/

    @XmlElement(name = "No_Of_PartTime_FamilyMembers_AsEmp")
    public String getNo_Of_PartTime_FamilyMembers_AsEmp() {
        return No_Of_PartTime_FamilyMembers_AsEmp;
    }

    public void setNo_Of_PartTime_FamilyMembers_AsEmp(String No_Of_PartTime_FamilyMembers_AsEmp) {
        this.No_Of_PartTime_FamilyMembers_AsEmp = No_Of_PartTime_FamilyMembers_AsEmp;
    }

    @XmlElement(name = "No_Of_PartTime_EmpOrWorkers")
    public String getNo_Of_PartTime_EmpOrWorkers() {
        return No_Of_PartTime_EmpOrWorkers;
    }

    public void setNo_Of_PartTime_EmpOrWorkers(String No_Of_PartTime_EmpOrWorkers) {
        this.No_Of_PartTime_EmpOrWorkers = No_Of_PartTime_EmpOrWorkers;
    }

    /*@XmlElement(name = "Total_PartTime_EmpOrWorkers")
    public String getTotal_PartTime_EmpOrWorkers() {
        return Total_PartTime_EmpOrWorkers;
    }

    public void setTotal_PartTime_EmpOrWorkers(String Total_PartTime_EmpOrWorkers) {
        this.Total_PartTime_EmpOrWorkers = Total_PartTime_EmpOrWorkers;
    }*/

    @XmlElement(name = "Business_Relocation_Risk")
    public String getBusiness_Relocation_Risk() {
        return Business_Relocation_Risk;
    }

    public void setBusiness_Relocation_Risk(String Business_Relocation_Risk) {
        this.Business_Relocation_Risk = Business_Relocation_Risk;
    }

    @XmlElement(name = "Business_ManagedBy")
    public String getBusiness_ManagedBy() {
        return Business_ManagedBy;
    }

    public void setBusiness_ManagedBy(String Business_ManagedBy) {
        this.Business_ManagedBy = Business_ManagedBy;
    }

    @XmlElement(name = "IsBorrower_having_valid_BusinessDocuments")
    public String getIsBorrower_having_valid_BusinessDocuments() {
        return isBorrower_having_valid_BusinessDocuments;
    }

    public void setIsBorrower_having_valid_BusinessDocuments(String isBorrower_having_valid_BusinessDocuments) {
        this.isBorrower_having_valid_BusinessDocuments = isBorrower_having_valid_BusinessDocuments;
    }

    @XmlElement(name = "Level_Of_Formalisation")
    public String getLevel_Of_Formalisation() {
        return Level_Of_Formalisation;
    }

    public void setLevel_Of_Formalisation(String Level_Of_Formalisation) {
        this.Level_Of_Formalisation = Level_Of_Formalisation;
    }

    @XmlElement(name = "Market_Reputation")
    public String getMarket_Reputation() {
        return Market_Reputation;
    }

    public void setMarket_Reputation(String Market_Reputation) {
        this.Market_Reputation = Market_Reputation;
    }

    @XmlElement(name = "Social_Reputation")
    public String getSocial_Reputation() {
        return Social_Reputation;
    }

    public void setSocial_Reputation(String Social_Reputation) {
        this.Social_Reputation = Social_Reputation;
    }

    @XmlElement(name = "Latest_Shop_Electricity_Payment")
    public String getLatest_Shop_Electricity_Payment() {
        return Latest_Shop_Electricity_Payment;
    }

    public void setLatest_Shop_Electricity_Payment(String Latest_Shop_Electricity_Payment) {
        this.Latest_Shop_Electricity_Payment = Latest_Shop_Electricity_Payment;
    }

    @XmlElement(name = "Housekeeping_Of_BusinessPremises")
    public String getHousekeeping_Of_BusinessPremises() {
        return Housekeeping_Of_BusinessPremises;
    }

    public void setHousekeeping_Of_BusinessPremises(String Housekeeping_Of_BusinessPremises) {
        this.Housekeeping_Of_BusinessPremises = Housekeeping_Of_BusinessPremises;
    }

    @XmlElement(name = "Business_PurchaseRecords")
    public String getBusiness_PurchaseRecords() {
        return Business_PurchaseRecords;
    }

    public void setBusiness_PurchaseRecords(String Business_PurchaseRecords) {
        this.Business_PurchaseRecords = Business_PurchaseRecords;
    }

    @XmlElement(name = "Business_SalesRecords")
    public String getBusiness_SalesRecords() {
        return Business_SalesRecords;
    }

    public void setBusiness_SalesRecords(String Business_SalesRecords) {
        this.Business_SalesRecords = Business_SalesRecords;
    }

    @XmlElement(name = "Preferred_RepaymentMode")
    public String getPreferred_RepaymentMode() {
        return Preferred_RepaymentMode;
    }

    public void setPreferred_RepaymentMode(String Preferred_RepaymentMode) {
        this.Preferred_RepaymentMode = Preferred_RepaymentMode;
    }

    @XmlElement(name = "Monthly_Main_BusinessSales")
    public String getMonthly_Main_BusinessSales() {
        return Monthly_Main_BusinessSales;
    }

    public void setMonthly_Main_BusinessSales(String Monthly_Main_BusinessSales) {
        this.Monthly_Main_BusinessSales = Monthly_Main_BusinessSales;
    }

    @XmlElement(name = "Monthly_Other_BusinessSales1")
    public String getMonthly_Other_BusinessSales1() {
        return Monthly_Other_BusinessSales1;
    }

    public void setMonthly_Other_BusinessSales1(String Monthly_Other_BusinessSales1) {
        this.Monthly_Other_BusinessSales1 = Monthly_Other_BusinessSales1;
    }
    
    @XmlElement(name = "Monthly_Other_BusinessSales2")
    public String getMonthly_Other_BusinessSales2() {
        return Monthly_Other_BusinessSales2;
    }

    public void setMonthly_Other_BusinessSales2(String Monthly_Other_BusinessSales2) {
        this.Monthly_Other_BusinessSales2 = Monthly_Other_BusinessSales2;
    }
    
    /*@XmlElement(name = "TotalMonthly_BusinessSales")
    public String getTotalMonthly_BusinessSales() {
        return TotalMonthly_BusinessSales;
    }

    public void setTotalMonthly_BusinessSales(String TotalMonthly_BusinessSales) {
        this.TotalMonthly_BusinessSales = TotalMonthly_BusinessSales;
    }*/

    @XmlElement(name = "Monthly_InputCost_For_MainBusinessExpenditure")
    public String getMonthly_InputCost_For_MainBusinessExpenditure() {
        return Monthly_InputCost_For_MainBusinessExpenditure;
    }

    public void setMonthly_InputCost_For_MainBusinessExpenditure(String Monthly_InputCost_For_MainBusinessExpenditure) {
        this.Monthly_InputCost_For_MainBusinessExpenditure = Monthly_InputCost_For_MainBusinessExpenditure;
    }

    @XmlElement(name = "Monthly_InputCost_For_OtherBusinessExpenditure")
    public String getMonthly_InputCost_For_OtherBusinessExpenditure() {
        return Monthly_InputCost_For_OtherBusinessExpenditure;
    }

    public void setMonthly_InputCost_For_OtherBusinessExpenditure(String Monthly_InputCost_For_OtherBusinessExpenditure) {
        this.Monthly_InputCost_For_OtherBusinessExpenditure = Monthly_InputCost_For_OtherBusinessExpenditure;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Salaries")
    public String getMonthly_BusinessExpenditure_Salaries() {
        return Monthly_BusinessExpenditure_Salaries;
    }

    public void setMonthly_BusinessExpenditure_Salaries(String Monthly_BusinessExpenditure_Salaries) {
        this.Monthly_BusinessExpenditure_Salaries = Monthly_BusinessExpenditure_Salaries;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Rent")
    public String getMonthly_BusinessExpenditure_Rent() {
        return Monthly_BusinessExpenditure_Rent;
    }

    public void setMonthly_BusinessExpenditure_Rent(String Monthly_BusinessExpenditure_Rent) {
        this.Monthly_BusinessExpenditure_Rent = Monthly_BusinessExpenditure_Rent;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Utilities")
    public String getMonthly_BusinessExpenditure_Utilities() {
        return Monthly_BusinessExpenditure_Utilities;
    }

    public void setMonthly_BusinessExpenditure_Utilities(String Monthly_BusinessExpenditure_Utilities) {
        this.Monthly_BusinessExpenditure_Utilities = Monthly_BusinessExpenditure_Utilities;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Electricity")
    public String getMonthly_BusinessExpenditure_Electricity() {
        return Monthly_BusinessExpenditure_Electricity;
    }

    public void setMonthly_BusinessExpenditure_Electricity(String Monthly_BusinessExpenditure_Electricity) {
        this.Monthly_BusinessExpenditure_Electricity = Monthly_BusinessExpenditure_Electricity;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Water")
    public String getMonthly_BusinessExpenditure_Water() {
        return Monthly_BusinessExpenditure_Water;
    }

    public void setMonthly_BusinessExpenditure_Water(String Monthly_BusinessExpenditure_Water) {
        this.Monthly_BusinessExpenditure_Water = Monthly_BusinessExpenditure_Water;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Telephone")
    public String getMonthly_BusinessExpenditure_Telephone() {
        return Monthly_BusinessExpenditure_Telephone;
    }

    public void setMonthly_BusinessExpenditure_Telephone(String Monthly_BusinessExpenditure_Telephone) {
        this.Monthly_BusinessExpenditure_Telephone = Monthly_BusinessExpenditure_Telephone;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Internet")
    public String getMonthly_BusinessExpenditure_Internet() {
        return Monthly_BusinessExpenditure_Internet;
    }

    public void setMonthly_BusinessExpenditure_Internet(String Monthly_BusinessExpenditure_Internet) {
        this.Monthly_BusinessExpenditure_Internet = Monthly_BusinessExpenditure_Internet;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Cable")
    public String getMonthly_BusinessExpenditure_Cable() {
        return Monthly_BusinessExpenditure_Cable;
    }

    public void setMonthly_BusinessExpenditure_Cable(String Monthly_BusinessExpenditure_Cable) {
        this.Monthly_BusinessExpenditure_Cable = Monthly_BusinessExpenditure_Cable;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Transportation")
    public String getMonthly_BusinessExpenditure_Transportation() {
        return Monthly_BusinessExpenditure_Transportation;
    }

    public void setMonthly_BusinessExpenditure_Transportation(String Monthly_BusinessExpenditure_Transportation) {
        this.Monthly_BusinessExpenditure_Transportation = Monthly_BusinessExpenditure_Transportation;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_ShopInsurance")
    public String getMonthly_BusinessExpenditure_ShopInsurance() {
        return Monthly_BusinessExpenditure_ShopInsurance;
    }

    public void setMonthly_BusinessExpenditure_ShopInsurance(String Monthly_BusinessExpenditure_ShopInsurance) {
        this.Monthly_BusinessExpenditure_ShopInsurance = Monthly_BusinessExpenditure_ShopInsurance;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Tax")
    public String getMonthly_BusinessExpenditure_Tax() {
        return Monthly_BusinessExpenditure_Tax;
    }

    public void setMonthly_BusinessExpenditure_Tax(String Monthly_BusinessExpenditure_Tax) {
        this.Monthly_BusinessExpenditure_Tax = Monthly_BusinessExpenditure_Tax;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_Maintenance")
    public String getMonthly_BusinessExpenditure_Maintenance() {
        return Monthly_BusinessExpenditure_Maintenance;
    }

    public void setMonthly_BusinessExpenditure_Maintenance(String Monthly_BusinessExpenditure_Maintenance) {
        this.Monthly_BusinessExpenditure_Maintenance = Monthly_BusinessExpenditure_Maintenance;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_LoanRepayments")
    public String getMonthly_BusinessExpenditure_LoanRepayments() {
        return Monthly_BusinessExpenditure_LoanRepayments;
    }

    public void setMonthly_BusinessExpenditure_LoanRepayments(String Monthly_BusinessExpenditure_LoanRepayments) {
        this.Monthly_BusinessExpenditure_LoanRepayments = Monthly_BusinessExpenditure_LoanRepayments;
    }

    @XmlElement(name = "Monthly_BusinessExpenditure_OtherExpenses")
    public String getMonthly_BusinessExpenditure_OtherExpenses() {
        return Monthly_BusinessExpenditure_OtherExpenses;
    }

    public void setMonthly_BusinessExpenditure_OtherExpenses(String Monthly_BusinessExpenditure_OtherExpenses) {
        this.Monthly_BusinessExpenditure_OtherExpenses = Monthly_BusinessExpenditure_OtherExpenses;
    }

    @XmlElement(name = "Monthly_Household_Income")
    public String getMonthly_Household_Income() {
        return Monthly_Household_Income;
    }

    public void setMonthly_Household_Income(String Monthly_Household_Income) {
        this.Monthly_Household_Income = Monthly_Household_Income;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Goods")
    public String getMonthly_HouseholdExpenses_Goods() {
        return Monthly_HouseholdExpenses_Goods;
    }

    public void setMonthly_HouseholdExpenses_Goods(String Monthly_HouseholdExpenses_Goods) {
        this.Monthly_HouseholdExpenses_Goods = Monthly_HouseholdExpenses_Goods;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Rent")
    public String getMonthly_HouseholdExpenses_Rent() {
        return Monthly_HouseholdExpenses_Rent;
    }

    public void setMonthly_HouseholdExpenses_Rent(String Monthly_HouseholdExpenses_Rent) {
        this.Monthly_HouseholdExpenses_Rent = Monthly_HouseholdExpenses_Rent;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_AvgMedicine")
    public String getMonthly_HouseholdExpenses_AvgMedicine() {
        return Monthly_HouseholdExpenses_AvgMedicine;
    }

    public void setMonthly_HouseholdExpenses_AvgMedicine(String Monthly_HouseholdExpenses_AvgMedicine) {
        this.Monthly_HouseholdExpenses_AvgMedicine = Monthly_HouseholdExpenses_AvgMedicine;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Education")
    public String getMonthly_HouseholdExpenses_Education() {
        return Monthly_HouseholdExpenses_Education;
    }

    public void setMonthly_HouseholdExpenses_Education(String Monthly_HouseholdExpenses_Education) {
        this.Monthly_HouseholdExpenses_Education = Monthly_HouseholdExpenses_Education;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Electricity")
    public String getMonthly_HouseholdExpenses_Electricity() {
        return Monthly_HouseholdExpenses_Electricity;
    }

    public void setMonthly_HouseholdExpenses_Electricity(String Monthly_HouseholdExpenses_Electricity) {
        this.Monthly_HouseholdExpenses_Electricity = Monthly_HouseholdExpenses_Electricity;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Water")
    public String getMonthly_HouseholdExpenses_Water() {
        return Monthly_HouseholdExpenses_Water;
    }

    public void setMonthly_HouseholdExpenses_Water(String Monthly_HouseholdExpenses_Water) {
        this.Monthly_HouseholdExpenses_Water = Monthly_HouseholdExpenses_Water;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Cable")
    public String getMonthly_HouseholdExpenses_Cable() {
        return Monthly_HouseholdExpenses_Cable;
    }

    public void setMonthly_HouseholdExpenses_Cable(String Monthly_HouseholdExpenses_Cable) {
        this.Monthly_HouseholdExpenses_Cable = Monthly_HouseholdExpenses_Cable;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Communication")
    public String getMonthly_HouseholdExpenses_Communication() {
        return Monthly_HouseholdExpenses_Communication;
    }

    public void setMonthly_HouseholdExpenses_Communication(String Monthly_HouseholdExpenses_Communication) {
        this.Monthly_HouseholdExpenses_Communication = Monthly_HouseholdExpenses_Communication;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Transportation")
    public String getMonthly_HouseholdExpenses_Transportation() {
        return Monthly_HouseholdExpenses_Transportation;
    }

    public void setMonthly_HouseholdExpenses_Transportation(String Monthly_HouseholdExpenses_Transportation) {
        this.Monthly_HouseholdExpenses_Transportation = Monthly_HouseholdExpenses_Transportation;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_HealthInsurance")
    public String getMonthly_HouseholdExpenses_HealthInsurance() {
        return Monthly_HouseholdExpenses_HealthInsurance;
    }

    public void setMonthly_HouseholdExpenses_HealthInsurance(String Monthly_HouseholdExpenses_HealthInsurance) {
        this.Monthly_HouseholdExpenses_HealthInsurance = Monthly_HouseholdExpenses_HealthInsurance;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_LifeInsurance")
    public String getMonthly_HouseholdExpenses_LifeInsurance() {
        return Monthly_HouseholdExpenses_LifeInsurance;
    }

    public void setMonthly_HouseholdExpenses_LifeInsurance(String Monthly_HouseholdExpenses_LifeInsurance) {
        this.Monthly_HouseholdExpenses_LifeInsurance = Monthly_HouseholdExpenses_LifeInsurance;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_AccidentInsurance")
    public String getMonthly_HouseholdExpenses_AccidentInsurance() {
        return Monthly_HouseholdExpenses_AccidentInsurance;
    }

    public void setMonthly_HouseholdExpenses_AccidentInsurance(String Monthly_HouseholdExpenses_AccidentInsurance) {
        this.Monthly_HouseholdExpenses_AccidentInsurance = Monthly_HouseholdExpenses_AccidentInsurance;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Savings")
    public String getMonthly_HouseholdExpenses_Savings() {
        return Monthly_HouseholdExpenses_Savings;
    }

    public void setMonthly_HouseholdExpenses_Savings(String Monthly_HouseholdExpenses_Savings) {
        this.Monthly_HouseholdExpenses_Savings = Monthly_HouseholdExpenses_Savings;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_FinanSupportToRelatives")
    public String getMonthly_HouseholdExpenses_FinanSupportToRelatives() {
        return Monthly_HouseholdExpenses_FinanSupportToRelatives;
    }

    public void setMonthly_HouseholdExpenses_FinanSupportToRelatives(String Monthly_HouseholdExpenses_FinanSupportToRelatives) {
        this.Monthly_HouseholdExpenses_FinanSupportToRelatives = Monthly_HouseholdExpenses_FinanSupportToRelatives;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_LoanRepayments")
    public String getMonthly_HouseholdExpenses_LoanRepayments() {
        return Monthly_HouseholdExpenses_LoanRepayments;
    }

    public void setMonthly_HouseholdExpenses_LoanRepayments(String Monthly_HouseholdExpenses_LoanRepayments) {
        this.Monthly_HouseholdExpenses_LoanRepayments = Monthly_HouseholdExpenses_LoanRepayments;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_Other")
    public String getMonthly_HouseholdExpenses_Other() {
        return Monthly_HouseholdExpenses_Other;
    }

    public void setMonthly_HouseholdExpenses_Other(String Monthly_HouseholdExpenses_Other) {
        this.Monthly_HouseholdExpenses_Other = Monthly_HouseholdExpenses_Other;
    }

    @XmlElement(name = "Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR")
    public String getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR() {
        return Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR;
    }

    public void setMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR(String Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR) {
        this.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR = Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR;
    }

    @XmlElement(name = "FX_Appraisal_Comments")
    public String getFX_Appraisal_Comments() {
        return FX_Appraisal_Comments;
    }

    public void setFX_Appraisal_Comments(String FX_Appraisal_Comments) {
        this.FX_Appraisal_Comments = FX_Appraisal_Comments;
    }

    @XmlElement(name = "FX_Recommended_LoanAmount")
    public String getFX_Recommended_LoanAmount() {
        return FX_Recommended_LoanAmount;
    }

    public void setFX_Recommended_LoanAmount(String FX_Recommended_LoanAmount) {
        this.FX_Recommended_LoanAmount = FX_Recommended_LoanAmount;
    }

    @XmlElement(name = "FX_Recommended_InstalmentAmount")
    public String getFX_Recommended_InstalmentAmount() {
        return FX_Recommended_InstalmentAmount;
    }

    public void setFX_Recommended_InstalmentAmount(String FX_Recommended_InstalmentAmount) {
        this.FX_Recommended_InstalmentAmount = FX_Recommended_InstalmentAmount;
    }

    @XmlElement(name = "FX_Recommended_NoOfMonths")
    public String getFX_Recommended_NoOfMonths() {
        return FX_Recommended_NoOfMonths;
    }

    public void setFX_Recommended_NoOfMonths(String FX_Recommended_NoOfMonths) {
        this.FX_Recommended_NoOfMonths = FX_Recommended_NoOfMonths;
    }

    @XmlElement(name = "TE_Appraisal_Comments")
    public String getTE_Appraisal_Comments() {
        return TE_Appraisal_Comments;
    }

    public void setTE_Appraisal_Comments(String TE_Appraisal_Comments) {
        this.TE_Appraisal_Comments = TE_Appraisal_Comments;
    }

    @XmlElement(name = "TE_Recommended_LoanAmount")
    public String getTE_Recommended_LoanAmount() {
        return TE_Recommended_LoanAmount;
    }

    public void setTE_Recommended_LoanAmount(String TE_Recommended_LoanAmount) {
        this.TE_Recommended_LoanAmount = TE_Recommended_LoanAmount;
    }

    @XmlElement(name = "TE_Recommended_InstalmentAmount")
    public String getTE_Recommended_InstalmentAmount() {
        return TE_Recommended_InstalmentAmount;
    }

    public void setTE_Recommended_InstalmentAmount(String TE_Recommended_InstalmentAmount) {
        this.TE_Recommended_InstalmentAmount = TE_Recommended_InstalmentAmount;
    }

    @XmlElement(name = "TE_Recommended_NoOfMonths")
    public String getTE_Recommended_NoOfMonths() {
        return TE_Recommended_NoOfMonths;
    }

    public void setTE_Recommended_NoOfMonths(String TE_Recommended_NoOfMonths) {
        this.TE_Recommended_NoOfMonths = TE_Recommended_NoOfMonths;
    }

    @XmlElement(name = "UH_Appraisal_Comments")
    public String getUH_Appraisal_Comments() {
        return UH_Appraisal_Comments;
    }

    public void setUH_Appraisal_Comments(String UH_Appraisal_Comments) {
        this.UH_Appraisal_Comments = UH_Appraisal_Comments;
    }

    @XmlElement(name = "UH_Recommended_LoanAmount")
    public String getUH_Recommended_LoanAmount() {
        return UH_Recommended_LoanAmount;
    }

    public void setUH_Recommended_LoanAmount(String UH_Recommended_LoanAmount) {
        this.UH_Recommended_LoanAmount = UH_Recommended_LoanAmount;
    }

    @XmlElement(name = "UH_Recommended_InstalmentAmount")
    public String getUH_Recommended_InstalmentAmount() {
        return UH_Recommended_InstalmentAmount;
    }

    public void setUH_Recommended_InstalmentAmount(String UH_Recommended_InstalmentAmount) {
        this.UH_Recommended_InstalmentAmount = UH_Recommended_InstalmentAmount;
    }

    @XmlElement(name = "UH_Recommended_NoOfMonths")
    public String getUH_Recommended_NoOfMonths() {
        return UH_Recommended_NoOfMonths;
    }

    public void setUH_Recommended_NoOfMonths(String UH_Recommended_NoOfMonths) {
        this.UH_Recommended_NoOfMonths = UH_Recommended_NoOfMonths;
    }

    @XmlElement(name = "HOLC_EmpName")
    public String getHOLC_EmpName() {
        return HOLC_EmpName;
    }

    public void setHOLC_EmpName(String HOLC_EmpName) {
        this.HOLC_EmpName = HOLC_EmpName;
    }
    
    @XmlElement(name = "HOLC_Recommended_LoanAmount")
    public String getHOLC_Recommended_LoanAmount() {
        return HOLC_Recommended_LoanAmount;
    }

    public void setHOLC_Recommended_LoanAmount(String HOLC_Recommended_LoanAmount) {
        this.HOLC_Recommended_LoanAmount = HOLC_Recommended_LoanAmount;
    }

    @XmlElement(name = "HOLC_Recommended_InstalmentAmount")
    public String getHOLC_Recommended_InstalmentAmount() {
        return HOLC_Recommended_InstalmentAmount;
    }

    public void setHOLC_Recommended_InstalmentAmount(String HOLC_Recommended_InstalmentAmount) {
        this.HOLC_Recommended_InstalmentAmount = HOLC_Recommended_InstalmentAmount;
    }

    @XmlElement(name = "HOLC_Recommended_NoOfMonths")
    public String getHOLC_Recommended_NoOfMonths() {
        return HOLC_Recommended_NoOfMonths;
    }

    public void setHOLC_Recommended_NoOfMonths(String HOLC_Recommended_NoOfMonths) {
        this.HOLC_Recommended_NoOfMonths = HOLC_Recommended_NoOfMonths;
    }

    @XmlElement(name = "HOLC_Remarks")
    public String getHOLC_Remarks() {
        return HOLC_Remarks;
    }

    public void setHOLC_Remarks(String HOLC_Remarks) {
        this.HOLC_Remarks = HOLC_Remarks;
    }
    
    
    @XmlElement(name = "TypeOfBusiness")
    public String getTypeOfBusiness() {
        return TypeOfBusiness;
    }

    public void setTypeOfBusiness(String TypeOfBusiness) {
        this.TypeOfBusiness = TypeOfBusiness;
    }
    
    @XmlElement(name = "Traders")
    public String getTraders() {
        return Traders;
    }

    public void setTraders(String Traders) {
        this.Traders = Traders;
    }

    @XmlElement(name = "Manufacturing_Units")
    public String getManufacturing_Units() {
        return Manufacturing_Units;
    }

    public void setManufacturing_Units(String Manufacturing_Units) {
        this.Manufacturing_Units = Manufacturing_Units;
    }

    @XmlElement(name = "MovableAssets")
    public String getMovableAssets() {
        return MovableAssets;
    }

    public void setMovableAssets(String MovableAssets) {
        this.MovableAssets = MovableAssets;
    }
    
    @XmlElement(name = "RawMaterials")
    public String getRawMaterials() {
        return RawMaterials;
    }

    public void setRawMaterials(String RawMaterials) {
        this.RawMaterials = RawMaterials;
    }

    @XmlElement(name = "ImMovableAssets")
    public String getImMovableAssets() {
        return ImMovableAssets;
    }

    public void setImMovableAssets(String ImMovableAssets) {
        this.ImMovableAssets = ImMovableAssets;
    }
    
    @XmlElement(name = "InsidePicture1")
    public String getInsidePicture1() {
        return InsidePicture1;
    }

    public void setInsidePicture1(String InsidePicture1) {
        this.InsidePicture1 = InsidePicture1;
    }

    @XmlElement(name = "InsidePicture2")
    public String getInsidePicture2() {
        return InsidePicture2;
    }

    public void setInsidePicture2(String InsidePicture2) {
        this.InsidePicture2 = InsidePicture2;
    }

    @XmlElement(name = "OutsidePicture1")
    public String getOutsidePicture1() {
        return OutsidePicture1;
    }

    public void setOutsidePicture1(String OutsidePicture1) {
        this.OutsidePicture1 = OutsidePicture1;
    }

    @XmlElement(name = "OutsidePicture2")
    public String getOutsidePicture2() {
        return OutsidePicture2;
    }

    public void setOutsidePicture2(String OutsidePicture2) {
        this.OutsidePicture2 = OutsidePicture2;
    }

    @XmlElement(name = "PurchaseBillPhoto1")
    public String getPurchaseBillPhoto1() {
        return PurchaseBillPhoto1;
    }

    public void setPurchaseBillPhoto1(String PurchaseBillPhoto1) {
        this.PurchaseBillPhoto1 = PurchaseBillPhoto1;
    }

    @XmlElement(name = "PurchaseBillPhoto2")
    public String getPurchaseBillPhoto2() {
        return PurchaseBillPhoto2;
    }

    public void setPurchaseBillPhoto2(String PurchaseBillPhoto2) {
        this.PurchaseBillPhoto2 = PurchaseBillPhoto2;
    }

    @XmlElement(name = "SalesBillPhoto1")
    public String getSalesBillPhoto1() {
        return SalesBillPhoto1;
    }

    public void setSalesBillPhoto1(String SalesBillPhoto1) {
        this.SalesBillPhoto1 = SalesBillPhoto1;
    }

    @XmlElement(name = "SalesBillPhoto2")
    public String getSalesBillPhoto2() {
        return SalesBillPhoto2;
    }

    public void setSalesBillPhoto2(String SalesBillPhoto2) {
        this.SalesBillPhoto2 = SalesBillPhoto2;
    }
    
    @XmlElement(name = "BusinessSector")
    public String getBusinessSector() {
        return BusinessSector;
    }

    public void setBusinessSector(String BusinessSector) {
        this.BusinessSector = BusinessSector;
    }

    @XmlElement(name = "BusinessPremise_Ownership")
    public String getBusinessPremise_Ownership() {
        return BusinessPremise_Ownership;
    }

    public void setBusinessPremise_Ownership(String BusinessPremise_Ownership) {
        this.BusinessPremise_Ownership = BusinessPremise_Ownership;
    }

    @XmlElement(name = "IfRented_Since_HowManyYears")
    public String getIfRented_Since_HowManyYears() {
        return IfRented_Since_HowManyYears;
    }

    public void setIfRented_Since_HowManyYears(String IfRented_Since_HowManyYears) {
        this.IfRented_Since_HowManyYears = IfRented_Since_HowManyYears;
    }

    @XmlElement(name = "BusinessLocation")
    public String getBusinessLocation() {
        return BusinessLocation;
    }

    public void setBusinessLocation(String BusinessLocation) {
        this.BusinessLocation = BusinessLocation;
    }

    @XmlElement(name = "LoanPurpose")
    public String getLoanPurpose() {
        return LoanPurpose;
    }

    public void setLoanPurpose(String LoanPurpose) {
        this.LoanPurpose = LoanPurpose;
    }

    @XmlElement(name = "AlternateIncome")
    public String getAlternateIncome() {
        return AlternateIncome;
    }

    public void setAlternateIncome(String AlternateIncome) {
        this.AlternateIncome = AlternateIncome;
    }

    @XmlElement(name = "BankingTransactions")
    public String getBankingTransactions() {
        return BankingTransactions;
    }

    public void setBankingTransactions(String BankingTransactions) {
        this.BankingTransactions = BankingTransactions;
    }

    @XmlElement(name = "CreditBeureau_History")
    public String getCreditBeureau_History() {
        return CreditBeureau_History;
    }

    public void setCreditBeureau_History(String CreditBeureau_History) {
        this.CreditBeureau_History = CreditBeureau_History;
    }
    
    @XmlElement(name = "TypeOfApplication")
    public String getTypeOfApplication() {
        return TypeOfApplication;
    }

    public void setTypeOfApplication(String TypeOfApplication) {
        this.TypeOfApplication = TypeOfApplication;
    }

    @XmlElement(name = "GroupId")
    public String getGroupId() {
        return GroupId;
    }

    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }
    
    @XmlElement(name = "GroupName")
    public String getGroupName() {
        return GroupName;
    }

    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    @XmlElement(name = "TypeOfGuarantor")
    public String getTypeOfGuarantor() {
        return TypeOfGuarantor;
    }

    public void setTypeOfGuarantor(String TypeOfGuarantor) {
        this.TypeOfGuarantor = TypeOfGuarantor;
    }
    
    @XmlElement(name = "GuarantorName")
    public String getGuarantorName() {
        return GuarantorName;
    }

    public void setGuarantorName(String GuarantorName) {
        this.GuarantorName = GuarantorName;
    }
    
    @XmlElement(name = "GuarantorPhoto")
    public String getGuarantorPhoto() {
        return GuarantorPhoto;
    }

    public void setGuarantorPhoto(String GuarantorPhoto) {
        this.GuarantorPhoto = GuarantorPhoto;
    }

    @XmlElement(name = "GuarantorIDProofType")
    public String getGuarantorIDProofType() {
        return GuarantorIDProofType;
    }

    public void setGuarantorIDProofType(String GuarantorIDProofType) {
        this.GuarantorIDProofType = GuarantorIDProofType;
    }

    @XmlElement(name = "GuarantorIDProofValue")
    public String getGuarantorIDProofValue() {
        return GuarantorIDProofValue;
    }

    public void setGuarantorIDProofValue(String GuarantorIDProofValue) {
        this.GuarantorIDProofValue = GuarantorIDProofValue;
    }

    @XmlElement(name = "GuarantorIDProofUpload")
    public String getGuarantorIDProofUpload() {
        return GuarantorIDProofUpload;
    }

    public void setGuarantorIDProofUpload(String GuarantorIDProofUpload) {
        this.GuarantorIDProofUpload = GuarantorIDProofUpload;
    }

    @XmlElement(name = "GuarantorAddressProofType")
    public String getGuarantorAddressProofType() {
        return GuarantorAddressProofType;
    }

    public void setGuarantorAddressProofType(String GuarantorAddressProofType) {
        this.GuarantorAddressProofType = GuarantorAddressProofType;
    }

    @XmlElement(name = "GuarantorAddressProofValue")
    public String getGuarantorAddressProofValue() {
        return GuarantorAddressProofValue;
    }

    public void setGuarantorAddressProofValue(String GuarantorAddressProofValue) {
        this.GuarantorAddressProofValue = GuarantorAddressProofValue;
    }

    @XmlElement(name = "GuarantorAddressProofUpload")
    public String getGuarantorAddressProofUpload() {
        return GuarantorAddressProofUpload;
    }

    public void setGuarantorAddressProofUpload(String GuarantorAddressProofUpload) {
        this.GuarantorAddressProofUpload = GuarantorAddressProofUpload;
    }

    @XmlElement(name = "GuarantorAadharBackUpload")
    public String getGuarantorAadharBackUpload() {
        return GuarantorAadharBackUpload;
    }

    public void setGuarantorAadharBackUpload(String GuarantorAadharBackUpload) {
        this.GuarantorAadharBackUpload = GuarantorAadharBackUpload;
    }
    
    @XmlElement(name = "GuarantorIncomeOrAssertValue")
    public String getGuarantorIncomeOrAssertValue() {
        return GuarantorIncomeOrAssertValue;
    }

    public void setGuarantorIncomeOrAssertValue(String GuarantorIncomeOrAssertValue) {
        this.GuarantorIncomeOrAssertValue = GuarantorIncomeOrAssertValue;
    }

    @XmlElement(name = "GuarantorIncomeOrAssertUpload")
    public String getGuarantorIncomeOrAssertUpload() {
        return GuarantorIncomeOrAssertUpload;
    }

    public void setGuarantorIncomeOrAssertUpload(String GuarantorIncomeOrAssertUpload) {
        this.GuarantorIncomeOrAssertUpload = GuarantorIncomeOrAssertUpload;
    }

    @XmlElement(name = "GuarantorProfessional")
    public String getGuarantorProfessional() {
        return GuarantorProfessional;
    }

    public void setGuarantorProfessional(String GuarantorProfessional) {
        this.GuarantorProfessional = GuarantorProfessional;
    }
    
    @XmlElement(name = "GuarantorContactNo")
    public String getGuarantorContactNo() {
        return GuarantorContactNo;
    }

    public void setGuarantorContactNo(String GuarantorContactNo) {
        this.GuarantorContactNo = GuarantorContactNo;
    }

    @XmlElement(name = "GuarantorRelationshipWithApplicant")
    public String getGuarantorRelationshipWithApplicant() {
        return GuarantorRelationshipWithApplicant;
    }

    public void setGuarantorRelationshipWithApplicant(String GuarantorRelationshipWithApplicant) {
        this.GuarantorRelationshipWithApplicant = GuarantorRelationshipWithApplicant;
    }

    @XmlElement(name = "GuarantorIdCardUpload")
    public String getGuarantorIdCardUpload() {
        return GuarantorIdCardUpload;
    }

    public void setGuarantorIdCardUpload(String GuarantorIdCardUpload) {
        this.GuarantorIdCardUpload = GuarantorIdCardUpload;
    }

    @XmlElement(name = "GuarantorITRLastYear1Upload")
    public String getGuarantorITRLastYear1Upload() {
        return GuarantorITRLastYear1Upload;
    }

    public void setGuarantorITRLastYear1Upload(String GuarantorITRLastYear1Upload) {
        this.GuarantorITRLastYear1Upload = GuarantorITRLastYear1Upload;
    }

    @XmlElement(name = "GuarantorITRLastYear2Upload")
    public String getGuarantorITRLastYear2Upload() {
        return GuarantorITRLastYear2Upload;
    }

    public void setGuarantorITRLastYear2Upload(String GuarantorITRLastYear2Upload) {
        this.GuarantorITRLastYear2Upload = GuarantorITRLastYear2Upload;
    }

    @XmlElement(name = "GuarantorBankStatementUpload")
    public String getGuarantorBankStatementUpload() {
        return GuarantorBankStatementUpload;
    }

    public void setGuarantorBankStatementUpload(String GuarantorBankStatementUpload) {
        this.GuarantorBankStatementUpload = GuarantorBankStatementUpload;
    }

    @XmlElement(name = "GuarantorCibil")
    public String getGuarantorCibil() {
        return GuarantorCibil;
    }

    public void setGuarantorCibil(String GuarantorCibil) {
        this.GuarantorCibil = GuarantorCibil;
    }

    @XmlElement(name = "GuarantorCibilUpload")
    public String getGuarantorCibilUpload() {
        return GuarantorCibilUpload;
    }

    public void setGuarantorCibilUpload(String GuarantorCibilUpload) {
        this.GuarantorCibilUpload = GuarantorCibilUpload;
    }
    
    @XmlElement(name = "GuarantorCurrentAddressHNo")
    public String getGuarantorCurrentAddressHNo() {
        return GuarantorCurrentAddressHNo;
    }

    public void setGuarantorCurrentAddressHNo(String GuarantorCurrentAddressHNo) {
        this.GuarantorCurrentAddressHNo = GuarantorCurrentAddressHNo;
    }

    @XmlElement(name = "GuarantorCurrentAddressFloor")
    public String getGuarantorCurrentAddressFloor() {
        return GuarantorCurrentAddressFloor;
    }

    public void setGuarantorCurrentAddressFloor(String GuarantorCurrentAddressFloor) {
        this.GuarantorCurrentAddressFloor = GuarantorCurrentAddressFloor;
    }

    @XmlElement(name = "GuarantorCurrentAddressStreet")
    public String getGuarantorCurrentAddressStreet() {
        return GuarantorCurrentAddressStreet;
    }

    public void setGuarantorCurrentAddressStreet(String GuarantorCurrentAddressStreet) {
        this.GuarantorCurrentAddressStreet = GuarantorCurrentAddressStreet;
    }

    @XmlElement(name = "GuarantorCurrentAddressLocality")
    public String getGuarantorCurrentAddressLocality() {
        return GuarantorCurrentAddressLocality;
    }

    public void setGuarantorCurrentAddressLocality(String GuarantorCurrentAddressLocality) {
        this.GuarantorCurrentAddressLocality = GuarantorCurrentAddressLocality;
    }

    @XmlElement(name = "GuarantorCurrentAddressLandmark")
    public String getGuarantorCurrentAddressLandmark() {
        return GuarantorCurrentAddressLandmark;
    }

    public void setGuarantorCurrentAddressLandmark(String GuarantorCurrentAddressLandmark) {
        this.GuarantorCurrentAddressLandmark = GuarantorCurrentAddressLandmark;
    }

    @XmlElement(name = "GuarantorCurrentAddressPlace")
    public String getGuarantorCurrentAddressPlace() {
        return GuarantorCurrentAddressPlace;
    }

    public void setGuarantorCurrentAddressPlace(String GuarantorCurrentAddressPlace) {
        this.GuarantorCurrentAddressPlace = GuarantorCurrentAddressPlace;
    }

    @XmlElement(name = "GuarantorCurrentAddressDist")
    public String getGuarantorCurrentAddressDist() {
        return GuarantorCurrentAddressDist;
    }

    public void setGuarantorCurrentAddressDist(String GuarantorCurrentAddressDist) {
        this.GuarantorCurrentAddressDist = GuarantorCurrentAddressDist;
    }

    @XmlElement(name = "GuarantorCurrentAddressPin")
    public String getGuarantorCurrentAddressPin() {
        return GuarantorCurrentAddressPin;
    }

    public void setGuarantorCurrentAddressPin(String GuarantorCurrentAddressPin) {
        this.GuarantorCurrentAddressPin = GuarantorCurrentAddressPin;
    }

    @XmlElement(name = "GuarantorBusinessAddressShopName")
    public String getGuarantorBusinessAddressShopName() {
        return GuarantorBusinessAddressShopName;
    }

    public void setGuarantorBusinessAddressShopName(String GuarantorBusinessAddressShopName) {
        this.GuarantorBusinessAddressShopName = GuarantorBusinessAddressShopName;
    }

    @XmlElement(name = "GuarantorBusinessAddressHNo")
    public String getGuarantorBusinessAddressHNo() {
        return GuarantorBusinessAddressHNo;
    }

    public void setGuarantorBusinessAddressHNo(String GuarantorBusinessAddressHNo) {
        this.GuarantorBusinessAddressHNo = GuarantorBusinessAddressHNo;
    }

    @XmlElement(name = "GuarantorBusinessAddressFloor")
    public String getGuarantorBusinessAddressFloor() {
        return GuarantorBusinessAddressFloor;
    }

    public void setGuarantorBusinessAddressFloor(String GuarantorBusinessAddressFloor) {
        this.GuarantorBusinessAddressFloor = GuarantorBusinessAddressFloor;
    }

    @XmlElement(name = "GuarantorBusinessAddressStreet")
    public String getGuarantorBusinessAddressStreet() {
        return GuarantorBusinessAddressStreet;
    }

    public void setGuarantorBusinessAddressStreet(String GuarantorBusinessAddressStreet) {
        this.GuarantorBusinessAddressStreet = GuarantorBusinessAddressStreet;
    }

    @XmlElement(name = "GuarantorBusinessAddressLocality")
    public String getGuarantorBusinessAddressLocality() {
        return GuarantorBusinessAddressLocality;
    }

    public void setGuarantorBusinessAddressLocality(String GuarantorBusinessAddressLocality) {
        this.GuarantorBusinessAddressLocality = GuarantorBusinessAddressLocality;
    }

    @XmlElement(name = "GuarantorBusinessAddressLandmark")
    public String getGuarantorBusinessAddressLandmark() {
        return GuarantorBusinessAddressLandmark;
    }

    public void setGuarantorBusinessAddressLandmark(String GuarantorBusinessAddressLandmark) {
        this.GuarantorBusinessAddressLandmark = GuarantorBusinessAddressLandmark;
    }

    @XmlElement(name = "GuarantorBusinessAddressPlace")
    public String getGuarantorBusinessAddressPlace() {
        return GuarantorBusinessAddressPlace;
    }

    public void setGuarantorBusinessAddressPlace(String GuarantorBusinessAddressPlace) {
        this.GuarantorBusinessAddressPlace = GuarantorBusinessAddressPlace;
    }

    @XmlElement(name = "GuarantorBusinessAddressDist")
    public String getGuarantorBusinessAddressDist() {
        return GuarantorBusinessAddressDist;
    }

    public void setGuarantorBusinessAddressDist(String GuarantorBusinessAddressDist) {
        this.GuarantorBusinessAddressDist = GuarantorBusinessAddressDist;
    }

    @XmlElement(name = "GuarantorBusinessAddressPin")
    public String getGuarantorBusinessAddressPin() {
        return GuarantorBusinessAddressPin;
    }

    public void setGuarantorBusinessAddressPin(String GuarantorBusinessAddressPin) {
        this.GuarantorBusinessAddressPin = GuarantorBusinessAddressPin;
    }

    @XmlElement(name = "GuarantorPermanentAddressHNo")
    public String getGuarantorPermanentAddressHNo() {
        return GuarantorPermanentAddressHNo;
    }

    public void setGuarantorPermanentAddressHNo(String GuarantorPermanentAddressHNo) {
        this.GuarantorPermanentAddressHNo = GuarantorPermanentAddressHNo;
    }

    @XmlElement(name = "GuarantorPermanentAddressFloor")
    public String getGuarantorPermanentAddressFloor() {
        return GuarantorPermanentAddressFloor;
    }

    public void setGuarantorPermanentAddressFloor(String GuarantorPermanentAddressFloor) {
        this.GuarantorPermanentAddressFloor = GuarantorPermanentAddressFloor;
    }

    @XmlElement(name = "GuarantorPermanentAddressStreet")
    public String getGuarantorPermanentAddressStreet() {
        return GuarantorPermanentAddressStreet;
    }

    public void setGuarantorPermanentAddressStreet(String GuarantorPermanentAddressStreet) {
        this.GuarantorPermanentAddressStreet = GuarantorPermanentAddressStreet;
    }

    @XmlElement(name = "GuarantorPermanentAddressLocality")
    public String getGuarantorPermanentAddressLocality() {
        return GuarantorPermanentAddressLocality;
    }

    public void setGuarantorPermanentAddressLocality(String GuarantorPermanentAddressLocality) {
        this.GuarantorPermanentAddressLocality = GuarantorPermanentAddressLocality;
    }

    @XmlElement(name = "GuarantorPermanentAddressLandmark")
    public String getGuarantorPermanentAddressLandmark() {
        return GuarantorPermanentAddressLandmark;
    }

    public void setGuarantorPermanentAddressLandmark(String GuarantorPermanentAddressLandmark) {
        this.GuarantorPermanentAddressLandmark = GuarantorPermanentAddressLandmark;
    }

    @XmlElement(name = "GuarantorPermanentAddressPlace")
    public String getGuarantorPermanentAddressPlace() {
        return GuarantorPermanentAddressPlace;
    }

    public void setGuarantorPermanentAddressPlace(String GuarantorPermanentAddressPlace) {
        this.GuarantorPermanentAddressPlace = GuarantorPermanentAddressPlace;
    }

    @XmlElement(name = "GuarantorPermanentAddressDist")
    public String getGuarantorPermanentAddressDist() {
        return GuarantorPermanentAddressDist;
    }

    public void setGuarantorPermanentAddressDist(String GuarantorPermanentAddressDist) {
        this.GuarantorPermanentAddressDist = GuarantorPermanentAddressDist;
    }

    @XmlElement(name = "GuarantorPermanentAddressPin")
    public String getGuarantorPermanentAddressPin() {
        return GuarantorPermanentAddressPin;
    }

    public void setGuarantorPermanentAddressPin(String GuarantorPermanentAddressPin) {
        this.GuarantorPermanentAddressPin = GuarantorPermanentAddressPin;
    }
    
    @XmlElement(name = "Appraisal_SourcedFrom")
    public String getAppraisal_SourcedFrom() {
        return Appraisal_SourcedFrom;
    }

    public void setAppraisal_SourcedFrom(String Appraisal_SourcedFrom) {
        this.Appraisal_SourcedFrom = Appraisal_SourcedFrom;
    }
    
    @XmlElement(name = "Submission")
    public String getSubmission() {
        return submission;
    }

    public void setSubmission(String submission) {
        this.submission = submission;
    }
    
    @XmlElement(name = "Status")
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @XmlElement(name = "Reason")
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    @XmlElement(name = "Applicant_Name")
    public String getApplicantname() {
        return Applicantname;
    }

    public void setApplicantname(String Applicantname) {
        this.Applicantname = Applicantname;
    }
    
    @XmlElement(name = "Applicant_Photo")
    public String getApplicantPhoto() {
        return ApplicantPhoto;
    }

    public void setApplicantPhoto(String ApplicantPhoto) {
        this.ApplicantPhoto = ApplicantPhoto;
    }
    
    @XmlElement(name = "HousePhoto")
    public String getHousePhoto() {
        return HousePhoto;
    }

    public void setHousePhoto(String HousePhoto) {
        this.HousePhoto = HousePhoto;
    }
    @XmlElement(name = "Mobile_No")
    public String getMobileNo() {
        return MobileNo;
    }

    public void setMobileNo(String MobileNo) {
        this.MobileNo = MobileNo;
    }

    @XmlElement(name = "FX_Name")
    public String getFX_Name() {
        return FX_Name;
    }

    public void setFX_Name(String FX_Name) {
        this.FX_Name = FX_Name;
    }

    @XmlElement(name = "UH_Name")
    public String getUH_Name() {
        return UH_Name;
    }

    public void setUH_Name(String UH_Name) {
        this.UH_Name = UH_Name;
    }

    @XmlElement(name = "Monthly_InstalmentAmount")
    public String getMonthly_InstalmentAmount() {
        return Monthly_InstalmentAmount;
    }

    public void setMonthly_InstalmentAmount(String Monthly_InstalmentAmount) {
        this.Monthly_InstalmentAmount = Monthly_InstalmentAmount;
    }

    @XmlElement(name = "LoanAmount")
    public String getLoanAmount() {
        return LoanAmount;
    }

    public void setLoanAmount(String LoanAmount) {
        this.LoanAmount = LoanAmount;
    }

    @XmlElement(name = "No_Of_Instalments")
    public String getNo_Of_Instalments() {
        return No_Of_Instalments;
    }

    public void setNo_Of_Instalments(String No_Of_Instalments) {
        this.No_Of_Instalments = No_Of_Instalments;
    }

    @XmlElement(name = "Gender")
    public String getGender() {
        return Gender;
    }

    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    @XmlElement(name = "IDProofType")
    public String getIDProofType() {
        return IDProofType;
    }

    public void setIDProofType(String IDProofType) {
        this.IDProofType = IDProofType;
    }

    @XmlElement(name = "IDProofValue")
    public String getIDProofValue() {
        return IDProofValue;
    }

    public void setIDProofValue(String IDProofValue) {
        this.IDProofValue = IDProofValue;
    }

    @XmlElement(name = "IDProofUpload")
    public String getIDProofUpload() {
        return IDProofUpload;
    }

    public void setIDProofUpload(String IDProofUpload) {
        this.IDProofUpload = IDProofUpload;
    }

    @XmlElement(name = "AddressProofType")
    public String getAddressProofType() {
        return AddressProofType;
    }

    public void setAddressProofType(String AddressProofType) {
        this.AddressProofType = AddressProofType;
    }

    @XmlElement(name = "AddressProofValue")
    public String getAddressProofValue() {
        return AddressProofValue;
    }

    public void setAddressProofValue(String AddressProofValue) {
        this.AddressProofValue = AddressProofValue;
    }

    @XmlElement(name = "AddressProofUpload")
    public String getAddressProofUpload() {
        return AddressProofUpload;
    }

    public void setAddressProofUpload(String AddressProofUpload) {
        this.AddressProofUpload = AddressProofUpload;
    }

    @XmlElement(name = "AnnualIncome")
    public String getAnnualIncome() {
        return AnnualIncome;
    }

    public void setAnnualIncome(String AnnualIncome) {
        this.AnnualIncome = AnnualIncome;
    }

    @XmlElement(name = "FamilyExpenditure")
    public String getFamilyExpenditure() {
        return FamilyExpenditure;
    }

    public void setFamilyExpenditure(String FamilyExpenditure) {
        this.FamilyExpenditure = FamilyExpenditure;
    }
    

    @XmlElement(name = "Total_Weighted_Score")
    public double getTotal_Weighted_Score() {
        return Total_Weighted_Score;
    }

    public void setTotal_Weighted_Score(double Total_Weighted_Score) {
        this.Total_Weighted_Score = Total_Weighted_Score;
    }

    @XmlElement(name = "Credit_Score")
    public String getCredit_Score() {
        return Credit_Score;
    }

    public void setCredit_Score(String Credit_Score) {
        this.Credit_Score = Credit_Score;
    }
    
    //FXAppraisal Plus tags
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
    
    @XmlElement(name = "HouseLoc_Latitude")
    public String getHouseLoc_Latitude() {
        return HouseLoc_Latitude;
    }

    public void setHouseLoc_Latitude(String HouseLoc_Latitude) {
        this.HouseLoc_Latitude = HouseLoc_Latitude;
    }
    @XmlElement(name = "HouseLoc_Longitude")
    public String getHouseLoc_Longitude() {
        return HouseLoc_Longitude;
    }

    public void setHouseLoc_Longitude(String HouseLoc_Longitude) {
        this.HouseLoc_Longitude = HouseLoc_Longitude;
    }
    @XmlElement(name = "BusinessLoc_Latitude")
    public String getBusinessLoc_Latitude() {
        return BusinessLoc_Latitude;
    }

    public void setBusinessLoc_Latitude(String BusinessLoc_Latitude) {
        this.BusinessLoc_Latitude = BusinessLoc_Latitude;
    }
    @XmlElement(name = "BusinessLoc_Longitude")
    public String getBusinessLoc_Longitude() {
        return BusinessLoc_Longitude;
    }

    public void setBusinessLoc_Longitude(String BusinessLoc_Longitude) {
        this.BusinessLoc_Longitude = BusinessLoc_Longitude;
    }
    @XmlElement(name = "Applicant_ITRfy_1")
    public String getApplicant_ITRfy_1() {
        return Applicant_ITRfy_1;
    }

    public void setApplicant_ITRfy_1(String Applicant_ITRfy_1) {
        this.Applicant_ITRfy_1 = Applicant_ITRfy_1;
    }
    @XmlElement(name = "Applicant_ITRfy_2")
    public String getApplicant_ITRfy_2() {
        return Applicant_ITRfy_2;
    }

    public void setApplicant_ITRfy_2(String Applicant_ITRfy_2) {
        this.Applicant_ITRfy_2 = Applicant_ITRfy_2;
    }
    @XmlElement(name = "Applicant_ITRfy_3")
    public String getApplicant_ITRfy_3() {
        return Applicant_ITRfy_3;
    }

    public void setApplicant_ITRfy_3(String Applicant_ITRfy_3) {
        this.Applicant_ITRfy_3 = Applicant_ITRfy_3;
    }
    @XmlElement(name = "Applicant_ITRfy_1upload")
    public String getApplicant_ITRfy_1upload() {
        return Applicant_ITRfy_1upload;
    }

    public void setApplicant_ITRfy_1upload(String Applicant_ITRfy_1upload) {
        this.Applicant_ITRfy_1upload = Applicant_ITRfy_1upload;
    }
    @XmlElement(name = "Applicant_ITRfy_2upload")
    public String getApplicant_ITRfy_2upload() {
        return Applicant_ITRfy_2upload;
    }

    public void setApplicant_ITRfy_2upload(String Applicant_ITRfy_2upload) {
        this.Applicant_ITRfy_2upload = Applicant_ITRfy_2upload;
    }
    @XmlElement(name = "Applicant_ITRfy_3upload")
    public String getApplicant_ITRfy_3upload() {
        return Applicant_ITRfy_3upload;
    }

    public void setApplicant_ITRfy_3upload(String Applicant_ITRfy_3upload) {
        this.Applicant_ITRfy_3upload = Applicant_ITRfy_3upload;
    }
    
    
    
    //Encode model object into Base64 format of individual fields
    public void encodeModel(){
        if(LoginId!=null)this.LoginId=Base64Coder.encodeString(this.LoginId);
        if(Password!=null)this.Password=Base64Coder.encodeString(this.Password);
        if(Designation!=null)this.Designation=Base64Coder.encodeString(this.Designation);
        
        if(ApplicationDate!=null)this.ApplicationDate=Base64Coder.encodeString(this.ApplicationDate);
        if(ApplicationId!=null)this.ApplicationId=Base64Coder.encodeString(this.ApplicationId);
        if(productCode!=null)this.productCode=Base64Coder.encodeString(this.productCode);
        //1:House and Documents Verification
        //1A:House verification
        if(No_of_Dependents!=null)this.No_of_Dependents=Base64Coder.encodeString(this.No_of_Dependents);
        if(No_of_Adults!=null)this.No_of_Adults=Base64Coder.encodeString(this.No_of_Adults);
        if(No_of_Children!=null)this.No_of_Children=Base64Coder.encodeString(this.No_of_Children);
        if(isChildrenGoingToSchool!=null)this.isChildrenGoingToSchool=Base64Coder.encodeString(this.isChildrenGoingToSchool);
        if(Latest_House_Electricity_Payment!=null)this.Latest_House_Electricity_Payment=Base64Coder.encodeString(this.Latest_House_Electricity_Payment);
        if(House_Ownership!=null)this.House_Ownership=Base64Coder.encodeString(this.House_Ownership);
        if(Owned_Details!=null)this.Owned_Details=Base64Coder.encodeString(this.Owned_Details);
        if(ResidingIn_CurrentHouse_Since!=null)this.ResidingIn_CurrentHouse_Since=Base64Coder.encodeString(this.ResidingIn_CurrentHouse_Since);
        if(isClient_LivingIn_SameHouse_AsPer_LoanApplication!=null)this.isClient_LivingIn_SameHouse_AsPer_LoanApplication=Base64Coder.encodeString(this.isClient_LivingIn_SameHouse_AsPer_LoanApplication);
        //1B:Documents verification-Client
        if(Original_Client_IdentityProof!=null)this.Original_Client_IdentityProof=Base64Coder.encodeString(this.Original_Client_IdentityProof);
        if(Original_Client_AddressProof!=null)this.Original_Client_AddressProof=Base64Coder.encodeString(this.Original_Client_AddressProof);
        if(Original_Client_OwnershipProof!=null)this.Original_Client_OwnershipProof=Base64Coder.encodeString(this.Original_Client_OwnershipProof);
        if(Original_Client_UtilityBillsProof!=null)this.Original_Client_UtilityBillsProof=Base64Coder.encodeString(this.Original_Client_UtilityBillsProof);
        //1C:Documents verification-Guarantor
        if(Original_Guarantor_IdentityProof!=null)this.Original_Guarantor_IdentityProof=Base64Coder.encodeString(this.Original_Guarantor_IdentityProof);
        if(Original_Guarantor_AddressProof!=null)this.Original_Guarantor_AddressProof=Base64Coder.encodeString(this.Original_Guarantor_AddressProof);
        if(HousePowerBillPhoto!=null)this.HousePowerBillPhoto=Base64Coder.encodeString(this.HousePowerBillPhoto);
        if(ShopPowerBillPhoto!=null)this.ShopPowerBillPhoto=Base64Coder.encodeString(this.ShopPowerBillPhoto);
        if(RentAgreementPhoto1!=null)this.RentAgreementPhoto1=Base64Coder.encodeString(this.RentAgreementPhoto1);
        if(RentAgreementPhoto2!=null)this.RentAgreementPhoto2=Base64Coder.encodeString(this.RentAgreementPhoto2);
        if(ShopLicencePhoto!=null)this.ShopLicencePhoto=Base64Coder.encodeString(this.ShopLicencePhoto);
        //2:Reference Check
        //2A:House Location
        if(HouseLoc_Ref1_Name!=null)this.HouseLoc_Ref1_Name=Base64Coder.encodeString(this.HouseLoc_Ref1_Name);
        if(HouseLoc_Ref1_Occupation!=null)this.HouseLoc_Ref1_Occupation=Base64Coder.encodeString(this.HouseLoc_Ref1_Occupation);
        if(HouseLoc_Ref1_Relation!=null)this.HouseLoc_Ref1_Relation=Base64Coder.encodeString(this.HouseLoc_Ref1_Relation);
        if(HouseLoc_Ref1_LengthOfTimeKnown!=null)this.HouseLoc_Ref1_LengthOfTimeKnown=Base64Coder.encodeString(this.HouseLoc_Ref1_LengthOfTimeKnown);
        if(HouseLoc_Ref1_Feedback!=null)this.HouseLoc_Ref1_Feedback=Base64Coder.encodeString(this.HouseLoc_Ref1_Feedback);
        if(HouseLoc_Ref2_Name!=null)this.HouseLoc_Ref2_Name=Base64Coder.encodeString(this.HouseLoc_Ref2_Name);
        if(HouseLoc_Ref2_Occupation!=null)this.HouseLoc_Ref2_Occupation=Base64Coder.encodeString(this.HouseLoc_Ref2_Occupation);
        if(HouseLoc_Ref2_Relation!=null)this.HouseLoc_Ref2_Relation=Base64Coder.encodeString(this.HouseLoc_Ref2_Relation);
        if(HouseLoc_Ref2_LengthOfTimeKnown!=null)this.HouseLoc_Ref2_LengthOfTimeKnown=Base64Coder.encodeString(this.HouseLoc_Ref2_LengthOfTimeKnown);
        if(HouseLoc_Ref2_Feedback!=null)this.HouseLoc_Ref2_Feedback=Base64Coder.encodeString(this.HouseLoc_Ref2_Feedback);
        if(HouseLoc_Latitude!=null)this.HouseLoc_Latitude=Base64Coder.encodeString(this.HouseLoc_Latitude);
        if(HouseLoc_Longitude!=null)this.HouseLoc_Longitude=Base64Coder.encodeString(this.HouseLoc_Longitude);
        //2B:Business Location
        if(BusinessLoc_Ref1_Name!=null)this.BusinessLoc_Ref1_Name=Base64Coder.encodeString(this.BusinessLoc_Ref1_Name);
        if(BusinessLoc_Ref1_Occupation!=null)this.BusinessLoc_Ref1_Occupation=Base64Coder.encodeString(this.BusinessLoc_Ref1_Occupation);
        if(BusinessLoc_Ref1_Relation!=null)this.BusinessLoc_Ref1_Relation=Base64Coder.encodeString(this.BusinessLoc_Ref1_Relation);
        if(BusinessLoc_Ref1_LengthOfTimeKnown!=null)this.BusinessLoc_Ref1_LengthOfTimeKnown=Base64Coder.encodeString(this.BusinessLoc_Ref1_LengthOfTimeKnown);
        if(BusinessLoc_Ref1_Feedback!=null)this.BusinessLoc_Ref1_Feedback=Base64Coder.encodeString(this.BusinessLoc_Ref1_Feedback);
        if(BusinessLoc_Ref2_Name!=null)this.BusinessLoc_Ref2_Name=Base64Coder.encodeString(this.BusinessLoc_Ref2_Name);
        if(BusinessLoc_Ref2_Occupation!=null)this.BusinessLoc_Ref2_Occupation=Base64Coder.encodeString(this.BusinessLoc_Ref2_Occupation);
        if(BusinessLoc_Ref2_Relation!=null)this.BusinessLoc_Ref2_Relation=Base64Coder.encodeString(this.BusinessLoc_Ref2_Relation);
        if(BusinessLoc_Ref2_LengthOfTimeKnown!=null)this.BusinessLoc_Ref2_LengthOfTimeKnown=Base64Coder.encodeString(this.BusinessLoc_Ref2_LengthOfTimeKnown);
        if(BusinessLoc_Ref2_Feedback!=null)this.BusinessLoc_Ref2_Feedback=Base64Coder.encodeString(this.BusinessLoc_Ref2_Feedback);
        if(BusinessLoc_Latitude!=null)this.BusinessLoc_Latitude=Base64Coder.encodeString(this.BusinessLoc_Latitude);
        if(BusinessLoc_Longitude!=null)this.BusinessLoc_Longitude=Base64Coder.encodeString(this.BusinessLoc_Longitude);
        //2C:Suppliers
        if(Supplier1_Name!=null)this.Supplier1_Name=Base64Coder.encodeString(this.Supplier1_Name);
        if(Supplier1_MobileNo!=null)this.Supplier1_MobileNo=Base64Coder.encodeString(this.Supplier1_MobileNo);
        if(Supplier1_FrequencyOfPurchasesPerYr!=null)this.Supplier1_FrequencyOfPurchasesPerYr=Base64Coder.encodeString(this.Supplier1_FrequencyOfPurchasesPerYr);
        if(Supplier1_ClientSinceKnow!=null)this.Supplier1_ClientSinceKnow=Base64Coder.encodeString(this.Supplier1_ClientSinceKnow);
        if(Supplier1_AvgPurchase_EachTime!=null)this.Supplier1_AvgPurchase_EachTime=Base64Coder.encodeString(this.Supplier1_AvgPurchase_EachTime);
        if(Supplier1_Feedback!=null)this.Supplier1_Feedback=Base64Coder.encodeString(this.Supplier1_Feedback);
        if(Supplier2_Name!=null)this.Supplier2_Name=Base64Coder.encodeString(this.Supplier2_Name);
        if(Supplier2_MobileNo!=null)this.Supplier2_MobileNo=Base64Coder.encodeString(this.Supplier2_MobileNo);
        if(Supplier2_FrequencyOfPurchasesPerYr!=null)this.Supplier2_FrequencyOfPurchasesPerYr=Base64Coder.encodeString(this.Supplier2_FrequencyOfPurchasesPerYr);
        if(Supplier2_ClientSinceKnow!=null)this.Supplier2_ClientSinceKnow=Base64Coder.encodeString(this.Supplier2_ClientSinceKnow);
        if(Supplier2_AvgPurchase_EachTime!=null)this.Supplier2_AvgPurchase_EachTime=Base64Coder.encodeString(this.Supplier2_AvgPurchase_EachTime);
        if(Supplier2_Feedback!=null)this.Supplier2_Feedback=Base64Coder.encodeString(this.Supplier2_Feedback);
        //3:Employee/Worker Details
        //3A:Full time Employees/Workers
        if(No_Of_FullTime_FamilyMembers_AsEmp!=null)this.No_Of_FullTime_FamilyMembers_AsEmp=Base64Coder.encodeString(this.No_Of_FullTime_FamilyMembers_AsEmp);
        if(No_Of_FullTime_EmpOrWorkers!=null)this.No_Of_FullTime_EmpOrWorkers=Base64Coder.encodeString(this.No_Of_FullTime_EmpOrWorkers);
        /*if(Total_FullTime_EmpOrWorkers!=null)this.Total_FullTime_EmpOrWorkers=Base64Coder.encodeString(this.Total_FullTime_EmpOrWorkers);*/
        //3B:Part time Employees/Workers
        if(No_Of_PartTime_FamilyMembers_AsEmp!=null)this.No_Of_PartTime_FamilyMembers_AsEmp=Base64Coder.encodeString(this.No_Of_PartTime_FamilyMembers_AsEmp);
        if(No_Of_PartTime_EmpOrWorkers!=null)this.No_Of_PartTime_EmpOrWorkers=Base64Coder.encodeString(this.No_Of_PartTime_EmpOrWorkers);
        /*if(Total_PartTime_EmpOrWorkers!=null)this.Total_PartTime_EmpOrWorkers=Base64Coder.encodeString(this.Total_PartTime_EmpOrWorkers);*/
        //4:Non-Financial Information
        //4A:Business Non-Financial Information
        if(Business_Relocation_Risk!=null)this.Business_Relocation_Risk=Base64Coder.encodeString(this.Business_Relocation_Risk);
        if(Business_ManagedBy!=null)this.Business_ManagedBy=Base64Coder.encodeString(this.Business_ManagedBy);
        if(isBorrower_having_valid_BusinessDocuments!=null)this.isBorrower_having_valid_BusinessDocuments=Base64Coder.encodeString(this.isBorrower_having_valid_BusinessDocuments);
        if(Level_Of_Formalisation!=null)this.Level_Of_Formalisation=Base64Coder.encodeString(this.Level_Of_Formalisation);
        if(Market_Reputation!=null)this.Market_Reputation=Base64Coder.encodeString(this.Market_Reputation);
        if(Social_Reputation!=null)this.Social_Reputation=Base64Coder.encodeString(this.Social_Reputation);
        if(Latest_Shop_Electricity_Payment!=null)this.Latest_Shop_Electricity_Payment=Base64Coder.encodeString(this.Latest_Shop_Electricity_Payment);
        if(Housekeeping_Of_BusinessPremises!=null)this.Housekeeping_Of_BusinessPremises=Base64Coder.encodeString(this.Housekeeping_Of_BusinessPremises);
        if(Business_PurchaseRecords!=null)this.Business_PurchaseRecords=Base64Coder.encodeString(this.Business_PurchaseRecords);
        if(Business_SalesRecords!=null)this.Business_SalesRecords=Base64Coder.encodeString(this.Business_SalesRecords);
        if(Preferred_RepaymentMode!=null)this.Preferred_RepaymentMode=Base64Coder.encodeString(this.Preferred_RepaymentMode);
        //5:Cash Flows
        //5A:Monthly business sales
        if(Monthly_Main_BusinessSales!=null)this.Monthly_Main_BusinessSales=Base64Coder.encodeString(this.Monthly_Main_BusinessSales);
        if(Monthly_Other_BusinessSales1!=null)this.Monthly_Other_BusinessSales1=Base64Coder.encodeString(this.Monthly_Other_BusinessSales1);
        if(Monthly_Other_BusinessSales2!=null)this.Monthly_Other_BusinessSales2=Base64Coder.encodeString(this.Monthly_Other_BusinessSales2);
        /*if(TotalMonthly_BusinessSales!=null)this.TotalMonthly_BusinessSales=Base64Coder.encodeString(this.TotalMonthly_BusinessSales);*/
        //5B:Monthly business expenditure
        if(Monthly_InputCost_For_MainBusinessExpenditure!=null)this.Monthly_InputCost_For_MainBusinessExpenditure=Base64Coder.encodeString(this.Monthly_InputCost_For_MainBusinessExpenditure);
        if(Monthly_InputCost_For_OtherBusinessExpenditure!=null)this.Monthly_InputCost_For_OtherBusinessExpenditure=Base64Coder.encodeString(this.Monthly_InputCost_For_OtherBusinessExpenditure);
        if(Monthly_BusinessExpenditure_Salaries!=null)this.Monthly_BusinessExpenditure_Salaries=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Salaries);
        if(Monthly_BusinessExpenditure_Rent!=null)this.Monthly_BusinessExpenditure_Rent=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Rent);
        if(Monthly_BusinessExpenditure_Utilities!=null)this.Monthly_BusinessExpenditure_Utilities=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Utilities);
        if(Monthly_BusinessExpenditure_Electricity!=null)this.Monthly_BusinessExpenditure_Electricity=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Electricity);
        if(Monthly_BusinessExpenditure_Water!=null)this.Monthly_BusinessExpenditure_Water=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Water);
        if(Monthly_BusinessExpenditure_Telephone!=null)this.Monthly_BusinessExpenditure_Telephone=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Telephone);
        if(Monthly_BusinessExpenditure_Internet!=null)this.Monthly_BusinessExpenditure_Internet=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Internet);
        if(Monthly_BusinessExpenditure_Cable!=null)this.Monthly_BusinessExpenditure_Cable=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Cable);
        if(Monthly_BusinessExpenditure_Transportation!=null)this.Monthly_BusinessExpenditure_Transportation=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Transportation);
        if(Monthly_BusinessExpenditure_ShopInsurance!=null)this.Monthly_BusinessExpenditure_ShopInsurance=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_ShopInsurance);
        if(Monthly_BusinessExpenditure_Tax!=null)this.Monthly_BusinessExpenditure_Tax=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Tax);
        if(Monthly_BusinessExpenditure_Maintenance!=null)this.Monthly_BusinessExpenditure_Maintenance=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_Maintenance);
        if(Monthly_BusinessExpenditure_LoanRepayments!=null)this.Monthly_BusinessExpenditure_LoanRepayments=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_LoanRepayments);
        if(Monthly_BusinessExpenditure_OtherExpenses!=null)this.Monthly_BusinessExpenditure_OtherExpenses=Base64Coder.encodeString(this.Monthly_BusinessExpenditure_OtherExpenses);
        //5C:Monthly household income
        if(Monthly_Household_Income!=null)this.Monthly_Household_Income=Base64Coder.encodeString(this.Monthly_Household_Income);
        //5D:Monthly household expenses
        if(Monthly_HouseholdExpenses_Goods!=null)this.Monthly_HouseholdExpenses_Goods=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Goods);
        if(Monthly_HouseholdExpenses_Rent!=null)this.Monthly_HouseholdExpenses_Rent=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Rent);
        if(Monthly_HouseholdExpenses_AvgMedicine!=null)this.Monthly_HouseholdExpenses_AvgMedicine=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_AvgMedicine);
        if(Monthly_HouseholdExpenses_Education!=null)this.Monthly_HouseholdExpenses_Education=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Education);
        if(Monthly_HouseholdExpenses_Electricity!=null)this.Monthly_HouseholdExpenses_Electricity=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Electricity);
        if(Monthly_HouseholdExpenses_Water!=null)this.Monthly_HouseholdExpenses_Water=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Water);
        if(Monthly_HouseholdExpenses_Cable!=null)this.Monthly_HouseholdExpenses_Cable=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Cable);
        if(Monthly_HouseholdExpenses_Communication!=null)this.Monthly_HouseholdExpenses_Communication=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Communication);
        if(Monthly_HouseholdExpenses_Transportation!=null)this.Monthly_HouseholdExpenses_Transportation=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Transportation);
        if(Monthly_HouseholdExpenses_HealthInsurance!=null)this.Monthly_HouseholdExpenses_HealthInsurance=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_HealthInsurance);
        if(Monthly_HouseholdExpenses_LifeInsurance!=null)this.Monthly_HouseholdExpenses_LifeInsurance=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_LifeInsurance);
        if(Monthly_HouseholdExpenses_AccidentInsurance!=null)this.Monthly_HouseholdExpenses_AccidentInsurance=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_AccidentInsurance);
        if(Monthly_HouseholdExpenses_Savings!=null)this.Monthly_HouseholdExpenses_Savings=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Savings);
        if(Monthly_HouseholdExpenses_FinanSupportToRelatives!=null)this.Monthly_HouseholdExpenses_FinanSupportToRelatives=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_FinanSupportToRelatives);
        if(Monthly_HouseholdExpenses_LoanRepayments!=null)this.Monthly_HouseholdExpenses_LoanRepayments=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_LoanRepayments);
        if(Monthly_HouseholdExpenses_Other!=null)this.Monthly_HouseholdExpenses_Other=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_Other);
        if(Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR!=null)this.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR=Base64Coder.encodeString(this.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR);
        //6:Recommendations
        //6A:Field Executive(FX)
        if(FX_Appraisal_Comments!=null)this.FX_Appraisal_Comments=Base64Coder.encodeString(this.FX_Appraisal_Comments);
        if(FX_Recommended_LoanAmount!=null)this.FX_Recommended_LoanAmount=Base64Coder.encodeString(this.FX_Recommended_LoanAmount);
        if(FX_Recommended_InstalmentAmount!=null)this.FX_Recommended_InstalmentAmount=Base64Coder.encodeString(this.FX_Recommended_InstalmentAmount);
        if(FX_Recommended_NoOfMonths!=null)this.FX_Recommended_NoOfMonths=Base64Coder.encodeString(this.FX_Recommended_NoOfMonths);
        //6B:Transaction Executive(TE)
        if(TE_Appraisal_Comments!=null)this.TE_Appraisal_Comments=Base64Coder.encodeString(this.TE_Appraisal_Comments);
        if(TE_Recommended_LoanAmount!=null)this.TE_Recommended_LoanAmount=Base64Coder.encodeString(this.TE_Recommended_LoanAmount);
        if(TE_Recommended_InstalmentAmount!=null)this.TE_Recommended_InstalmentAmount=Base64Coder.encodeString(this.TE_Recommended_InstalmentAmount);
        if(TE_Recommended_NoOfMonths!=null)this.TE_Recommended_NoOfMonths=Base64Coder.encodeString(this.TE_Recommended_NoOfMonths);
        //6C:Unit Head(UH)
        if(UH_Appraisal_Comments!=null)this.UH_Appraisal_Comments=Base64Coder.encodeString(this.UH_Appraisal_Comments);
        if(UH_Recommended_LoanAmount!=null)this.UH_Recommended_LoanAmount=Base64Coder.encodeString(this.UH_Recommended_LoanAmount);
        if(UH_Recommended_InstalmentAmount!=null)this.UH_Recommended_InstalmentAmount=Base64Coder.encodeString(this.UH_Recommended_InstalmentAmount);
        if(UH_Recommended_NoOfMonths!=null)this.UH_Recommended_NoOfMonths=Base64Coder.encodeString(this.UH_Recommended_NoOfMonths);

        //7:Cash-Flow Addendum
        //7A:Traders
        if(TypeOfBusiness!=null)this.TypeOfBusiness=Base64Coder.encodeString(this.TypeOfBusiness);
        if(Traders!=null)this.Traders=Base64Coder.encodeString(this.Traders);
        //7B:Manufacturing_Units
        if(Manufacturing_Units!=null)this.Manufacturing_Units=Base64Coder.encodeString(this.Manufacturing_Units);
        //7C:MovableAssets
        if(MovableAssets!=null)this.MovableAssets=Base64Coder.encodeString(this.MovableAssets);
        if(RawMaterials!=null)this.RawMaterials=Base64Coder.encodeString(this.RawMaterials);
        if(ImMovableAssets!=null)this.ImMovableAssets=Base64Coder.encodeString(this.ImMovableAssets);
        //7D:Upload Pictures
        if(InsidePicture1!=null)this.InsidePicture1=Base64Coder.encodeString(this.InsidePicture1);
        if(InsidePicture2!=null)this.InsidePicture2=Base64Coder.encodeString(this.InsidePicture2);
        if(OutsidePicture1!=null)this.OutsidePicture1=Base64Coder.encodeString(this.OutsidePicture1);
        if(OutsidePicture2!=null)this.OutsidePicture2=Base64Coder.encodeString(this.OutsidePicture2);
        if(PurchaseBillPhoto1!=null)this.PurchaseBillPhoto1=Base64Coder.encodeString(this.PurchaseBillPhoto1);
        if(PurchaseBillPhoto2!=null)this.PurchaseBillPhoto2=Base64Coder.encodeString(this.PurchaseBillPhoto2);
        if(SalesBillPhoto1!=null)this.SalesBillPhoto1=Base64Coder.encodeString(this.SalesBillPhoto1);
        if(SalesBillPhoto2!=null)this.SalesBillPhoto2=Base64Coder.encodeString(this.SalesBillPhoto2);

        //8:Additional Information
        if(BusinessSector!=null)this.BusinessSector=Base64Coder.encodeString(this.BusinessSector);
        if(BusinessPremise_Ownership!=null)this.BusinessPremise_Ownership=Base64Coder.encodeString(this.BusinessPremise_Ownership);
        if(IfRented_Since_HowManyYears!=null)this.IfRented_Since_HowManyYears=Base64Coder.encodeString(this.IfRented_Since_HowManyYears);
        if(BusinessLocation!=null)this.BusinessLocation=Base64Coder.encodeString(this.BusinessLocation);
        if(LoanPurpose!=null)this.LoanPurpose=Base64Coder.encodeString(this.LoanPurpose);
        if(AlternateIncome!=null)this.AlternateIncome=Base64Coder.encodeString(this.AlternateIncome);
        if(BankingTransactions!=null)this.BankingTransactions=Base64Coder.encodeString(this.BankingTransactions);
        if(CreditBeureau_History!=null)this.CreditBeureau_History=Base64Coder.encodeString(this.CreditBeureau_History);
        
        //9:Guarantor details
        //9A:Guarantor details
        if(TypeOfApplication!=null)this.TypeOfApplication=Base64Coder.encodeString(this.TypeOfApplication);
        if(GroupName!=null)this.GroupName=Base64Coder.encodeString(this.GroupName);
        if(TypeOfGuarantor!=null)this.TypeOfGuarantor=Base64Coder.encodeString(this.TypeOfGuarantor);
        if(GuarantorName!=null)this.GuarantorName=Base64Coder.encodeString(this.GuarantorName);
        if(GuarantorPhoto!=null)this.GuarantorPhoto=Base64Coder.encodeString(this.GuarantorPhoto);
        if(GuarantorIDProofType!=null)this.GuarantorIDProofType=Base64Coder.encodeString(this.GuarantorIDProofType);
        if(GuarantorIDProofValue!=null)this.GuarantorIDProofValue=Base64Coder.encodeString(this.GuarantorIDProofValue);
        if(GuarantorIDProofUpload!=null)this.GuarantorIDProofUpload=Base64Coder.encodeString(this.GuarantorIDProofUpload);
        if(GuarantorAddressProofType!=null)this.GuarantorAddressProofType=Base64Coder.encodeString(this.GuarantorAddressProofType);
        if(GuarantorAddressProofValue!=null)this.GuarantorAddressProofValue=Base64Coder.encodeString(this.GuarantorAddressProofValue);
        if(GuarantorAddressProofUpload!=null)this.GuarantorAddressProofUpload=Base64Coder.encodeString(this.GuarantorAddressProofUpload);
        if(GuarantorAadharBackUpload!=null)this.GuarantorAadharBackUpload=Base64Coder.encodeString(this.GuarantorAadharBackUpload);
        if(GuarantorIncomeOrAssertValue!=null)this.GuarantorIncomeOrAssertValue=Base64Coder.encodeString(this.GuarantorIncomeOrAssertValue);
        if(GuarantorIncomeOrAssertUpload!=null)this.GuarantorIncomeOrAssertUpload=Base64Coder.encodeString(this.GuarantorIncomeOrAssertUpload);
        if(GuarantorProfessional!=null)this.GuarantorProfessional=Base64Coder.encodeString(this.GuarantorProfessional);
        if(GuarantorContactNo!=null)this.GuarantorContactNo=Base64Coder.encodeString(this.GuarantorContactNo); 
        if(GuarantorRelationshipWithApplicant!=null)this.GuarantorRelationshipWithApplicant=Base64Coder.encodeString(this.GuarantorRelationshipWithApplicant);
        if(GuarantorIdCardUpload!=null)this.GuarantorIdCardUpload=Base64Coder.encodeString(this.GuarantorIdCardUpload);
        if(GuarantorITRLastYear1Upload!=null)this.GuarantorITRLastYear1Upload=Base64Coder.encodeString(this.GuarantorITRLastYear1Upload);
        if(GuarantorITRLastYear2Upload!=null)this.GuarantorITRLastYear2Upload=Base64Coder.encodeString(this.GuarantorITRLastYear2Upload);
        if(GuarantorBankStatementUpload!=null)this.GuarantorBankStatementUpload=Base64Coder.encodeString(this.GuarantorBankStatementUpload);
        if(GuarantorCibil!=null)this.GuarantorCibil=Base64Coder.encodeString(this.GuarantorCibil);
        if(GuarantorCibilUpload!=null)this.GuarantorCibilUpload=Base64Coder.encodeString(this.GuarantorCibilUpload);
        //9B:Current Address (Residence)
        if(GuarantorCurrentAddressHNo!=null)this.GuarantorCurrentAddressHNo=Base64Coder.encodeString(this.GuarantorCurrentAddressHNo);
        if(GuarantorCurrentAddressFloor!=null)this.GuarantorCurrentAddressFloor=Base64Coder.encodeString(this.GuarantorCurrentAddressFloor);
        if(GuarantorCurrentAddressStreet!=null)this.GuarantorCurrentAddressStreet=Base64Coder.encodeString(this.GuarantorCurrentAddressStreet);
        if(GuarantorCurrentAddressLocality!=null)this.GuarantorCurrentAddressLocality=Base64Coder.encodeString(this.GuarantorCurrentAddressLocality);
        if(GuarantorCurrentAddressLandmark!=null)this.GuarantorCurrentAddressLandmark=Base64Coder.encodeString(this.GuarantorCurrentAddressLandmark);
        if(GuarantorCurrentAddressPlace!=null)this.GuarantorCurrentAddressPlace=Base64Coder.encodeString(this.GuarantorCurrentAddressPlace);
        if(GuarantorCurrentAddressDist!=null)this.GuarantorCurrentAddressDist=Base64Coder.encodeString(this.GuarantorCurrentAddressDist);
        if(GuarantorCurrentAddressPin!=null)this.GuarantorCurrentAddressPin=Base64Coder.encodeString(this.GuarantorCurrentAddressPin);
        //9C:Business Address
        if(GuarantorBusinessAddressShopName!=null)this.GuarantorBusinessAddressShopName=Base64Coder.encodeString(this.GuarantorBusinessAddressShopName);
        if(GuarantorBusinessAddressHNo!=null)this.GuarantorBusinessAddressHNo=Base64Coder.encodeString(this.GuarantorBusinessAddressHNo);
        if(GuarantorBusinessAddressFloor!=null)this.GuarantorBusinessAddressFloor=Base64Coder.encodeString(this.GuarantorBusinessAddressFloor);
        if(GuarantorBusinessAddressStreet!=null)this.GuarantorBusinessAddressStreet=Base64Coder.encodeString(this.GuarantorBusinessAddressStreet);
        if(GuarantorBusinessAddressLocality!=null)this.GuarantorBusinessAddressLocality=Base64Coder.encodeString(this.GuarantorBusinessAddressLocality);
        if(GuarantorBusinessAddressLandmark!=null)this.GuarantorBusinessAddressLandmark=Base64Coder.encodeString(this.GuarantorBusinessAddressLandmark);
        if(GuarantorBusinessAddressPlace!=null)this.GuarantorBusinessAddressPlace=Base64Coder.encodeString(this.GuarantorBusinessAddressPlace);
        if(GuarantorBusinessAddressDist!=null)this.GuarantorBusinessAddressDist=Base64Coder.encodeString(this.GuarantorBusinessAddressDist);
        if(GuarantorBusinessAddressPin!=null)this.GuarantorBusinessAddressPin=Base64Coder.encodeString(this.GuarantorBusinessAddressPin);
        //9D:Permanent Address
        if(GuarantorPermanentAddressHNo!=null)this.GuarantorPermanentAddressHNo=Base64Coder.encodeString(this.GuarantorPermanentAddressHNo);
        if(GuarantorPermanentAddressFloor!=null)this.GuarantorPermanentAddressFloor=Base64Coder.encodeString(this.GuarantorPermanentAddressFloor);
        if(GuarantorPermanentAddressStreet!=null)this.GuarantorPermanentAddressStreet=Base64Coder.encodeString(this.GuarantorPermanentAddressStreet);
        if(GuarantorPermanentAddressLocality!=null)this.GuarantorPermanentAddressLocality=Base64Coder.encodeString(this.GuarantorPermanentAddressLocality);
        if(GuarantorPermanentAddressLandmark!=null)this.GuarantorPermanentAddressLandmark=Base64Coder.encodeString(this.GuarantorPermanentAddressLandmark);
        if(GuarantorPermanentAddressPlace!=null)this.GuarantorPermanentAddressPlace=Base64Coder.encodeString(this.GuarantorPermanentAddressPlace);
        if(GuarantorPermanentAddressDist!=null)this.GuarantorPermanentAddressDist=Base64Coder.encodeString(this.GuarantorPermanentAddressDist);
        if(GuarantorPermanentAddressPin!=null)this.GuarantorPermanentAddressPin=Base64Coder.encodeString(this.GuarantorPermanentAddressPin);
        
        if(Appraisal_SourcedFrom!=null)this.Appraisal_SourcedFrom=Base64Coder.encodeString(this.Appraisal_SourcedFrom);
        if(submission!=null)this.submission=Base64Coder.encodeString(this.submission);
        if(status!=null)this.status=Base64Coder.encodeString(this.status);
        if(reason!=null)this.reason=Base64Coder.encodeString(this.reason);
        if(Applicantname!=null)this.Applicantname=Base64Coder.encodeString(this.Applicantname);
        if(ApplicantPhoto!=null)this.ApplicantPhoto=Base64Coder.encodeString(this.ApplicantPhoto);
        if(HousePhoto!=null)this.HousePhoto=Base64Coder.encodeString(this.HousePhoto);
        if(MobileNo!=null)this.MobileNo=Base64Coder.encodeString(this.MobileNo);
        if(FX_Name!=null)this.FX_Name=Base64Coder.encodeString(this.FX_Name);
        if(UH_Name!=null)this.UH_Name=Base64Coder.encodeString(this.UH_Name);
        if(Monthly_InstalmentAmount!=null)this.Monthly_InstalmentAmount=Base64Coder.encodeString(this.Monthly_InstalmentAmount);
        if(LoanAmount!=null)this.LoanAmount=Base64Coder.encodeString(this.LoanAmount);
        if(No_Of_Instalments!=null)this.No_Of_Instalments=Base64Coder.encodeString(this.No_Of_Instalments);
        if(Gender!=null)this.Gender=Base64Coder.encodeString(this.Gender);
        if(IDProofType!=null)this.IDProofType=Base64Coder.encodeString(this.IDProofType);
        if(IDProofValue!=null)this.IDProofValue=Base64Coder.encodeString(this.IDProofValue);
        if(IDProofUpload!=null)this.IDProofUpload=Base64Coder.encodeString(this.IDProofUpload);
        if(AddressProofType!=null)this.AddressProofType=Base64Coder.encodeString(this.AddressProofType);
        if(AddressProofValue!=null)this.AddressProofValue=Base64Coder.encodeString(this.AddressProofValue);
        if(AddressProofUpload!=null)this.AddressProofUpload=Base64Coder.encodeString(this.AddressProofUpload);
        if(AnnualIncome!=null)this.AnnualIncome=Base64Coder.encodeString(this.AnnualIncome);
        if(FamilyExpenditure!=null)this.FamilyExpenditure=Base64Coder.encodeString(this.FamilyExpenditure);
        if(Applicant_ITRfy_1!=null)this.Applicant_ITRfy_1=Base64Coder.encodeString(this.Applicant_ITRfy_1);
        if(Applicant_ITRfy_2!=null)this.Applicant_ITRfy_2=Base64Coder.encodeString(this.Applicant_ITRfy_2);
        if(Applicant_ITRfy_3!=null)this.Applicant_ITRfy_3=Base64Coder.encodeString(this.Applicant_ITRfy_3);
        if(Applicant_ITRfy_1upload!=null)this.Applicant_ITRfy_1upload=Base64Coder.encodeString(this.Applicant_ITRfy_1upload);
        if(Applicant_ITRfy_2upload!=null)this.Applicant_ITRfy_2upload=Base64Coder.encodeString(this.Applicant_ITRfy_2upload);
        if(Applicant_ITRfy_3upload!=null)this.Applicant_ITRfy_3upload=Base64Coder.encodeString(this.Applicant_ITRfy_3upload);
    }
    
    
    //Decode model object from Base64 format of individual fields
    public void decodeModel(){
        if(LoginId!=null)this.LoginId=Base64Coder.decodeString(this.LoginId);
        if(Password!=null)this.Password=Base64Coder.decodeString(this.Password);
        if(Designation!=null)this.Designation=Base64Coder.decodeString(this.Designation);
        
        if(ApplicationDate!=null)this.ApplicationDate=Base64Coder.decodeString(this.ApplicationDate);
        if(ApplicationId!=null)this.ApplicationId=Base64Coder.decodeString(this.ApplicationId);
        if(productCode!=null)this.productCode=Base64Coder.decodeString(this.productCode);
        //1:House and Documents Verification
        //1A:House verification
        if(No_of_Dependents!=null)this.No_of_Dependents=Base64Coder.decodeString(this.No_of_Dependents);
        if(No_of_Adults!=null)this.No_of_Adults=Base64Coder.decodeString(this.No_of_Adults);
        if(No_of_Children!=null)this.No_of_Children=Base64Coder.decodeString(this.No_of_Children);
        if(isChildrenGoingToSchool!=null)this.isChildrenGoingToSchool=Base64Coder.decodeString(this.isChildrenGoingToSchool);
        if(Latest_House_Electricity_Payment!=null)this.Latest_House_Electricity_Payment=Base64Coder.decodeString(this.Latest_House_Electricity_Payment);
        if(House_Ownership!=null)this.House_Ownership=Base64Coder.decodeString(this.House_Ownership);
        if(Owned_Details!=null)this.Owned_Details=Base64Coder.decodeString(this.Owned_Details);
        if(ResidingIn_CurrentHouse_Since!=null)this.ResidingIn_CurrentHouse_Since=Base64Coder.decodeString(this.ResidingIn_CurrentHouse_Since);
        if(isClient_LivingIn_SameHouse_AsPer_LoanApplication!=null)this.isClient_LivingIn_SameHouse_AsPer_LoanApplication=Base64Coder.decodeString(this.isClient_LivingIn_SameHouse_AsPer_LoanApplication);
        //1B:Documents verification-Client
        if(Original_Client_IdentityProof!=null)this.Original_Client_IdentityProof=Base64Coder.decodeString(this.Original_Client_IdentityProof);
        if(Original_Client_AddressProof!=null)this.Original_Client_AddressProof=Base64Coder.decodeString(this.Original_Client_AddressProof);
        if(Original_Client_OwnershipProof!=null)this.Original_Client_OwnershipProof=Base64Coder.decodeString(this.Original_Client_OwnershipProof);
        if(Original_Client_UtilityBillsProof!=null)this.Original_Client_UtilityBillsProof=Base64Coder.decodeString(this.Original_Client_UtilityBillsProof);
        //1C:Documents verification-Guarantor
        if(Original_Guarantor_IdentityProof!=null)this.Original_Guarantor_IdentityProof=Base64Coder.decodeString(this.Original_Guarantor_IdentityProof);
        if(Original_Guarantor_AddressProof!=null)this.Original_Guarantor_AddressProof=Base64Coder.decodeString(this.Original_Guarantor_AddressProof);
        if(HousePowerBillPhoto!=null)this.HousePowerBillPhoto=Base64Coder.decodeString(this.HousePowerBillPhoto);
        if(ShopPowerBillPhoto!=null)this.ShopPowerBillPhoto=Base64Coder.decodeString(this.ShopPowerBillPhoto);
        if(RentAgreementPhoto1!=null)this.RentAgreementPhoto1=Base64Coder.decodeString(this.RentAgreementPhoto1);
        if(RentAgreementPhoto2!=null)this.RentAgreementPhoto2=Base64Coder.decodeString(this.RentAgreementPhoto2);
        if(ShopLicencePhoto!=null)this.ShopLicencePhoto=Base64Coder.decodeString(this.ShopLicencePhoto);
        //2:Reference Check
        //2A:House Location
        if(HouseLoc_Ref1_Name!=null)this.HouseLoc_Ref1_Name=Base64Coder.decodeString(this.HouseLoc_Ref1_Name);
        if(HouseLoc_Ref1_Occupation!=null)this.HouseLoc_Ref1_Occupation=Base64Coder.decodeString(this.HouseLoc_Ref1_Occupation);
        if(HouseLoc_Ref1_Relation!=null)this.HouseLoc_Ref1_Relation=Base64Coder.decodeString(this.HouseLoc_Ref1_Relation);
        if(HouseLoc_Ref1_LengthOfTimeKnown!=null)this.HouseLoc_Ref1_LengthOfTimeKnown=Base64Coder.decodeString(this.HouseLoc_Ref1_LengthOfTimeKnown);
        if(HouseLoc_Ref1_Feedback!=null)this.HouseLoc_Ref1_Feedback=Base64Coder.decodeString(this.HouseLoc_Ref1_Feedback);
        if(HouseLoc_Ref2_Name!=null)this.HouseLoc_Ref2_Name=Base64Coder.decodeString(this.HouseLoc_Ref2_Name);
        if(HouseLoc_Ref2_Occupation!=null)this.HouseLoc_Ref2_Occupation=Base64Coder.decodeString(this.HouseLoc_Ref2_Occupation);
        if(HouseLoc_Ref2_Relation!=null)this.HouseLoc_Ref2_Relation=Base64Coder.decodeString(this.HouseLoc_Ref2_Relation);
        if(HouseLoc_Ref2_LengthOfTimeKnown!=null)this.HouseLoc_Ref2_LengthOfTimeKnown=Base64Coder.decodeString(this.HouseLoc_Ref2_LengthOfTimeKnown);
        if(HouseLoc_Ref2_Feedback!=null)this.HouseLoc_Ref2_Feedback=Base64Coder.decodeString(this.HouseLoc_Ref2_Feedback);
        if(HouseLoc_Latitude!=null)this.HouseLoc_Latitude=Base64Coder.decodeString(this.HouseLoc_Latitude);
        if(HouseLoc_Longitude!=null)this.HouseLoc_Longitude=Base64Coder.decodeString(this.HouseLoc_Longitude);
        //2B:Business Location
        if(BusinessLoc_Ref1_Name!=null)this.BusinessLoc_Ref1_Name=Base64Coder.decodeString(this.BusinessLoc_Ref1_Name);
        if(BusinessLoc_Ref1_Occupation!=null)this.BusinessLoc_Ref1_Occupation=Base64Coder.decodeString(this.BusinessLoc_Ref1_Occupation);
        if(BusinessLoc_Ref1_Relation!=null)this.BusinessLoc_Ref1_Relation=Base64Coder.decodeString(this.BusinessLoc_Ref1_Relation);
        if(BusinessLoc_Ref1_LengthOfTimeKnown!=null)this.BusinessLoc_Ref1_LengthOfTimeKnown=Base64Coder.decodeString(this.BusinessLoc_Ref1_LengthOfTimeKnown);
        if(BusinessLoc_Ref1_Feedback!=null)this.BusinessLoc_Ref1_Feedback=Base64Coder.decodeString(this.BusinessLoc_Ref1_Feedback);
        if(BusinessLoc_Ref2_Name!=null)this.BusinessLoc_Ref2_Name=Base64Coder.decodeString(this.BusinessLoc_Ref2_Name);
        if(BusinessLoc_Ref2_Occupation!=null)this.BusinessLoc_Ref2_Occupation=Base64Coder.decodeString(this.BusinessLoc_Ref2_Occupation);
        if(BusinessLoc_Ref2_Relation!=null)this.BusinessLoc_Ref2_Relation=Base64Coder.decodeString(this.BusinessLoc_Ref2_Relation);
        if(BusinessLoc_Ref2_LengthOfTimeKnown!=null)this.BusinessLoc_Ref2_LengthOfTimeKnown=Base64Coder.decodeString(this.BusinessLoc_Ref2_LengthOfTimeKnown);
        if(BusinessLoc_Ref2_Feedback!=null)this.BusinessLoc_Ref2_Feedback=Base64Coder.decodeString(this.BusinessLoc_Ref2_Feedback);
        if(BusinessLoc_Latitude!=null)this.BusinessLoc_Latitude=Base64Coder.decodeString(this.BusinessLoc_Latitude);
        if(BusinessLoc_Longitude!=null)this.BusinessLoc_Longitude=Base64Coder.decodeString(this.BusinessLoc_Longitude);
        //2C:Suppliers
        if(Supplier1_Name!=null)this.Supplier1_Name=Base64Coder.decodeString(this.Supplier1_Name);
        if(Supplier1_MobileNo!=null)this.Supplier1_MobileNo=Base64Coder.decodeString(this.Supplier1_MobileNo);
        if(Supplier1_FrequencyOfPurchasesPerYr!=null)this.Supplier1_FrequencyOfPurchasesPerYr=Base64Coder.decodeString(this.Supplier1_FrequencyOfPurchasesPerYr);
        if(Supplier1_ClientSinceKnow!=null)this.Supplier1_ClientSinceKnow=Base64Coder.decodeString(this.Supplier1_ClientSinceKnow);
        if(Supplier1_AvgPurchase_EachTime!=null)this.Supplier1_AvgPurchase_EachTime=Base64Coder.decodeString(this.Supplier1_AvgPurchase_EachTime);
        if(Supplier1_Feedback!=null)this.Supplier1_Feedback=Base64Coder.decodeString(this.Supplier1_Feedback);
        if(Supplier2_Name!=null)this.Supplier2_Name=Base64Coder.decodeString(this.Supplier2_Name);
        if(Supplier2_MobileNo!=null)this.Supplier2_MobileNo=Base64Coder.decodeString(this.Supplier2_MobileNo);
        if(Supplier2_FrequencyOfPurchasesPerYr!=null)this.Supplier2_FrequencyOfPurchasesPerYr=Base64Coder.decodeString(this.Supplier2_FrequencyOfPurchasesPerYr);
        if(Supplier2_ClientSinceKnow!=null)this.Supplier2_ClientSinceKnow=Base64Coder.decodeString(this.Supplier2_ClientSinceKnow);
        if(Supplier2_AvgPurchase_EachTime!=null)this.Supplier2_AvgPurchase_EachTime=Base64Coder.decodeString(this.Supplier2_AvgPurchase_EachTime);
        if(Supplier2_Feedback!=null)this.Supplier2_Feedback=Base64Coder.decodeString(this.Supplier2_Feedback);
        //3:Employee/Worker Details
        //3A:Full time Employees/Workers
        if(No_Of_FullTime_FamilyMembers_AsEmp!=null)this.No_Of_FullTime_FamilyMembers_AsEmp=Base64Coder.decodeString(this.No_Of_FullTime_FamilyMembers_AsEmp);
        if(No_Of_FullTime_EmpOrWorkers!=null)this.No_Of_FullTime_EmpOrWorkers=Base64Coder.decodeString(this.No_Of_FullTime_EmpOrWorkers);
        /*if(Total_FullTime_EmpOrWorkers!=null)this.Total_FullTime_EmpOrWorkers=Base64Coder.decodeString(this.Total_FullTime_EmpOrWorkers);*/
        //3B:Part time Employees/Workers
        if(No_Of_PartTime_FamilyMembers_AsEmp!=null)this.No_Of_PartTime_FamilyMembers_AsEmp=Base64Coder.decodeString(this.No_Of_PartTime_FamilyMembers_AsEmp);
        if(No_Of_PartTime_EmpOrWorkers!=null)this.No_Of_PartTime_EmpOrWorkers=Base64Coder.decodeString(this.No_Of_PartTime_EmpOrWorkers);
        /*if(Total_PartTime_EmpOrWorkers!=null)this.Total_PartTime_EmpOrWorkers=Base64Coder.decodeString(this.Total_PartTime_EmpOrWorkers);*/
        //4:Non-Financial Information
        //4A:Business Non-Financial Information
        if(Business_Relocation_Risk!=null)this.Business_Relocation_Risk=Base64Coder.decodeString(this.Business_Relocation_Risk);
        if(Business_ManagedBy!=null)this.Business_ManagedBy=Base64Coder.decodeString(this.Business_ManagedBy);
        if(isBorrower_having_valid_BusinessDocuments!=null)this.isBorrower_having_valid_BusinessDocuments=Base64Coder.decodeString(this.isBorrower_having_valid_BusinessDocuments);
        if(Level_Of_Formalisation!=null)this.Level_Of_Formalisation=Base64Coder.decodeString(this.Level_Of_Formalisation);
        if(Market_Reputation!=null)this.Market_Reputation=Base64Coder.decodeString(this.Market_Reputation);
        if(Social_Reputation!=null)this.Social_Reputation=Base64Coder.decodeString(this.Social_Reputation);
        if(Latest_Shop_Electricity_Payment!=null)this.Latest_Shop_Electricity_Payment=Base64Coder.decodeString(this.Latest_Shop_Electricity_Payment);
        if(Housekeeping_Of_BusinessPremises!=null)this.Housekeeping_Of_BusinessPremises=Base64Coder.decodeString(this.Housekeeping_Of_BusinessPremises);
        if(Business_PurchaseRecords!=null)this.Business_PurchaseRecords=Base64Coder.decodeString(this.Business_PurchaseRecords);
        if(Business_SalesRecords!=null)this.Business_SalesRecords=Base64Coder.decodeString(this.Business_SalesRecords);
        if(Preferred_RepaymentMode!=null)this.Preferred_RepaymentMode=Base64Coder.decodeString(this.Preferred_RepaymentMode);
        //5:Cash Flows
        //5A:Monthly business sales
        if(Monthly_Main_BusinessSales!=null)this.Monthly_Main_BusinessSales=Base64Coder.decodeString(this.Monthly_Main_BusinessSales);
        if(Monthly_Other_BusinessSales1!=null)this.Monthly_Other_BusinessSales1=Base64Coder.decodeString(this.Monthly_Other_BusinessSales1);
        if(Monthly_Other_BusinessSales2!=null)this.Monthly_Other_BusinessSales2=Base64Coder.decodeString(this.Monthly_Other_BusinessSales2);
        /*if(TotalMonthly_BusinessSales!=null)this.TotalMonthly_BusinessSales=Base64Coder.decodeString(this.TotalMonthly_BusinessSales);*/
        //5B:Monthly business expenditure
        if(Monthly_InputCost_For_MainBusinessExpenditure!=null)this.Monthly_InputCost_For_MainBusinessExpenditure=Base64Coder.decodeString(this.Monthly_InputCost_For_MainBusinessExpenditure);
        if(Monthly_InputCost_For_OtherBusinessExpenditure!=null)this.Monthly_InputCost_For_OtherBusinessExpenditure=Base64Coder.decodeString(this.Monthly_InputCost_For_OtherBusinessExpenditure);
        if(Monthly_BusinessExpenditure_Salaries!=null)this.Monthly_BusinessExpenditure_Salaries=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Salaries);
        if(Monthly_BusinessExpenditure_Rent!=null)this.Monthly_BusinessExpenditure_Rent=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Rent);
        if(Monthly_BusinessExpenditure_Utilities!=null)this.Monthly_BusinessExpenditure_Utilities=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Utilities);
        if(Monthly_BusinessExpenditure_Electricity!=null)this.Monthly_BusinessExpenditure_Electricity=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Electricity);
        if(Monthly_BusinessExpenditure_Water!=null)this.Monthly_BusinessExpenditure_Water=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Water);
        if(Monthly_BusinessExpenditure_Telephone!=null)this.Monthly_BusinessExpenditure_Telephone=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Telephone);
        if(Monthly_BusinessExpenditure_Internet!=null)this.Monthly_BusinessExpenditure_Internet=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Internet);
        if(Monthly_BusinessExpenditure_Cable!=null)this.Monthly_BusinessExpenditure_Cable=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Cable);
        if(Monthly_BusinessExpenditure_Transportation!=null)this.Monthly_BusinessExpenditure_Transportation=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Transportation);
        if(Monthly_BusinessExpenditure_ShopInsurance!=null)this.Monthly_BusinessExpenditure_ShopInsurance=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_ShopInsurance);
        if(Monthly_BusinessExpenditure_Tax!=null)this.Monthly_BusinessExpenditure_Tax=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Tax);
        if(Monthly_BusinessExpenditure_Maintenance!=null)this.Monthly_BusinessExpenditure_Maintenance=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Maintenance);
        if(Monthly_BusinessExpenditure_LoanRepayments!=null)this.Monthly_BusinessExpenditure_LoanRepayments=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_LoanRepayments);
        if(Monthly_BusinessExpenditure_OtherExpenses!=null)this.Monthly_BusinessExpenditure_OtherExpenses=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_OtherExpenses);
        //5C:Monthly household income
        if(Monthly_Household_Income!=null)this.Monthly_Household_Income=Base64Coder.decodeString(this.Monthly_Household_Income);
        //5D:Monthly household expenses
        if(Monthly_HouseholdExpenses_Goods!=null)this.Monthly_HouseholdExpenses_Goods=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Goods);
        if(Monthly_HouseholdExpenses_Rent!=null)this.Monthly_HouseholdExpenses_Rent=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Rent);
        if(Monthly_HouseholdExpenses_AvgMedicine!=null)this.Monthly_HouseholdExpenses_AvgMedicine=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_AvgMedicine);
        if(Monthly_HouseholdExpenses_Education!=null)this.Monthly_HouseholdExpenses_Education=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Education);
        if(Monthly_HouseholdExpenses_Electricity!=null)this.Monthly_HouseholdExpenses_Electricity=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Electricity);
        if(Monthly_HouseholdExpenses_Water!=null)this.Monthly_HouseholdExpenses_Water=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Water);
        if(Monthly_HouseholdExpenses_Cable!=null)this.Monthly_HouseholdExpenses_Cable=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Cable);
        if(Monthly_HouseholdExpenses_Communication!=null)this.Monthly_HouseholdExpenses_Communication=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Communication);
        if(Monthly_HouseholdExpenses_Transportation!=null)this.Monthly_HouseholdExpenses_Transportation=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Transportation);
        if(Monthly_HouseholdExpenses_HealthInsurance!=null)this.Monthly_HouseholdExpenses_HealthInsurance=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_HealthInsurance);
        if(Monthly_HouseholdExpenses_LifeInsurance!=null)this.Monthly_HouseholdExpenses_LifeInsurance=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_LifeInsurance);
        if(Monthly_HouseholdExpenses_AccidentInsurance!=null)this.Monthly_HouseholdExpenses_AccidentInsurance=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_AccidentInsurance);
        if(Monthly_HouseholdExpenses_Savings!=null)this.Monthly_HouseholdExpenses_Savings=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Savings);
        if(Monthly_HouseholdExpenses_FinanSupportToRelatives!=null)this.Monthly_HouseholdExpenses_FinanSupportToRelatives=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_FinanSupportToRelatives);
        if(Monthly_HouseholdExpenses_LoanRepayments!=null)this.Monthly_HouseholdExpenses_LoanRepayments=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_LoanRepayments);
        if(Monthly_HouseholdExpenses_Other!=null)this.Monthly_HouseholdExpenses_Other=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Other);
        if(Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR!=null)this.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR);
        //6:Recommendations
        //6A:Field Executive(FX)
        if(FX_Appraisal_Comments!=null)this.FX_Appraisal_Comments=Base64Coder.decodeString(this.FX_Appraisal_Comments);
        if(FX_Recommended_LoanAmount!=null)this.FX_Recommended_LoanAmount=Base64Coder.decodeString(this.FX_Recommended_LoanAmount);
        if(FX_Recommended_InstalmentAmount!=null)this.FX_Recommended_InstalmentAmount=Base64Coder.decodeString(this.FX_Recommended_InstalmentAmount);
        if(FX_Recommended_NoOfMonths!=null)this.FX_Recommended_NoOfMonths=Base64Coder.decodeString(this.FX_Recommended_NoOfMonths);
        //6B:Transaction Executive(TE)
        if(TE_Appraisal_Comments!=null)this.TE_Appraisal_Comments=Base64Coder.decodeString(this.TE_Appraisal_Comments);
        if(TE_Recommended_LoanAmount!=null)this.TE_Recommended_LoanAmount=Base64Coder.decodeString(this.TE_Recommended_LoanAmount);
        if(TE_Recommended_InstalmentAmount!=null)this.TE_Recommended_InstalmentAmount=Base64Coder.decodeString(this.TE_Recommended_InstalmentAmount);
        if(TE_Recommended_NoOfMonths!=null)this.TE_Recommended_NoOfMonths=Base64Coder.decodeString(this.TE_Recommended_NoOfMonths);
        //6C:Unit Head(UH)
        if(UH_Appraisal_Comments!=null)this.UH_Appraisal_Comments=Base64Coder.decodeString(this.UH_Appraisal_Comments);
        if(UH_Recommended_LoanAmount!=null)this.UH_Recommended_LoanAmount=Base64Coder.decodeString(this.UH_Recommended_LoanAmount);
        if(UH_Recommended_InstalmentAmount!=null)this.UH_Recommended_InstalmentAmount=Base64Coder.decodeString(this.UH_Recommended_InstalmentAmount);
        if(UH_Recommended_NoOfMonths!=null)this.UH_Recommended_NoOfMonths=Base64Coder.decodeString(this.UH_Recommended_NoOfMonths);

        //7:Cash-Flow Addendum
        //7A:Traders
        if(TypeOfBusiness!=null)this.TypeOfBusiness=Base64Coder.decodeString(this.TypeOfBusiness);
        if(Traders!=null)this.Traders=Base64Coder.decodeString(this.Traders);
        //7B:Manufacturing_Units
        if(Manufacturing_Units!=null)this.Manufacturing_Units=Base64Coder.decodeString(this.Manufacturing_Units);
        //7C:MovableAssets
        if(MovableAssets!=null)this.MovableAssets=Base64Coder.decodeString(this.MovableAssets);
        if(RawMaterials!=null)this.RawMaterials=Base64Coder.decodeString(this.RawMaterials);
        if(ImMovableAssets!=null)this.ImMovableAssets=Base64Coder.decodeString(this.ImMovableAssets);
        //7D:Upload Pictures
        if(InsidePicture1!=null)this.InsidePicture1=Base64Coder.decodeString(this.InsidePicture1);
        if(InsidePicture2!=null)this.InsidePicture2=Base64Coder.decodeString(this.InsidePicture2);
        if(OutsidePicture1!=null)this.OutsidePicture1=Base64Coder.decodeString(this.OutsidePicture1);
        if(OutsidePicture2!=null)this.OutsidePicture2=Base64Coder.decodeString(this.OutsidePicture2);
        if(PurchaseBillPhoto1!=null)this.PurchaseBillPhoto1=Base64Coder.decodeString(this.PurchaseBillPhoto1);
        if(PurchaseBillPhoto2!=null)this.PurchaseBillPhoto2=Base64Coder.decodeString(this.PurchaseBillPhoto2);
        if(SalesBillPhoto1!=null)this.SalesBillPhoto1=Base64Coder.decodeString(this.SalesBillPhoto1);
        if(SalesBillPhoto2!=null)this.SalesBillPhoto2=Base64Coder.decodeString(this.SalesBillPhoto2);

        //8:Additional Information
        if(BusinessSector!=null)this.BusinessSector=Base64Coder.decodeString(this.BusinessSector);
        if(BusinessPremise_Ownership!=null)this.BusinessPremise_Ownership=Base64Coder.decodeString(this.BusinessPremise_Ownership);
        if(IfRented_Since_HowManyYears!=null)this.IfRented_Since_HowManyYears=Base64Coder.decodeString(this.IfRented_Since_HowManyYears);
        if(BusinessLocation!=null)this.BusinessLocation=Base64Coder.decodeString(this.BusinessLocation);
        if(LoanPurpose!=null)this.LoanPurpose=Base64Coder.decodeString(this.LoanPurpose);
        if(AlternateIncome!=null)this.AlternateIncome=Base64Coder.decodeString(this.AlternateIncome);
        if(BankingTransactions!=null)this.BankingTransactions=Base64Coder.decodeString(this.BankingTransactions);
        if(CreditBeureau_History!=null)this.CreditBeureau_History=Base64Coder.decodeString(this.CreditBeureau_History);
        
        //9:Guarantor details
        //9A:Guarantor details
        if(TypeOfApplication!=null)this.TypeOfApplication=Base64Coder.decodeString(this.TypeOfApplication);
        if(GroupName!=null)this.GroupName=Base64Coder.decodeString(this.GroupName);
        if(TypeOfGuarantor!=null)this.TypeOfGuarantor=Base64Coder.decodeString(this.TypeOfGuarantor);
        if(GuarantorName!=null)this.GuarantorName=Base64Coder.decodeString(this.GuarantorName);
        if(GuarantorPhoto!=null)this.GuarantorPhoto=Base64Coder.decodeString(this.GuarantorPhoto);
        if(GuarantorIDProofType!=null)this.GuarantorIDProofType=Base64Coder.decodeString(this.GuarantorIDProofType);
        if(GuarantorIDProofValue!=null)this.GuarantorIDProofValue=Base64Coder.decodeString(this.GuarantorIDProofValue);
        if(GuarantorIDProofUpload!=null)this.GuarantorIDProofUpload=Base64Coder.decodeString(this.GuarantorIDProofUpload);
        if(GuarantorAddressProofType!=null)this.GuarantorAddressProofType=Base64Coder.decodeString(this.GuarantorAddressProofType);
        if(GuarantorAddressProofValue!=null)this.GuarantorAddressProofValue=Base64Coder.decodeString(this.GuarantorAddressProofValue);
        if(GuarantorAddressProofUpload!=null)this.GuarantorAddressProofUpload=Base64Coder.decodeString(this.GuarantorAddressProofUpload);
        if(GuarantorAadharBackUpload!=null)this.GuarantorAadharBackUpload=Base64Coder.decodeString(this.GuarantorAadharBackUpload);        
        if(GuarantorIncomeOrAssertValue!=null)this.GuarantorIncomeOrAssertValue=Base64Coder.decodeString(this.GuarantorIncomeOrAssertValue);
        if(GuarantorIncomeOrAssertUpload!=null)this.GuarantorIncomeOrAssertUpload=Base64Coder.decodeString(this.GuarantorIncomeOrAssertUpload);
        if(GuarantorProfessional!=null)this.GuarantorProfessional=Base64Coder.decodeString(this.GuarantorProfessional);
        if(GuarantorContactNo!=null)this.GuarantorContactNo=Base64Coder.decodeString(this.GuarantorContactNo); 
        if(GuarantorRelationshipWithApplicant!=null)this.GuarantorRelationshipWithApplicant=Base64Coder.decodeString(this.GuarantorRelationshipWithApplicant);
        if(GuarantorIdCardUpload!=null)this.GuarantorIdCardUpload=Base64Coder.decodeString(this.GuarantorIdCardUpload);
        if(GuarantorITRLastYear1Upload!=null)this.GuarantorITRLastYear1Upload=Base64Coder.decodeString(this.GuarantorITRLastYear1Upload);
        if(GuarantorITRLastYear2Upload!=null)this.GuarantorITRLastYear2Upload=Base64Coder.decodeString(this.GuarantorITRLastYear2Upload);
        if(GuarantorBankStatementUpload!=null)this.GuarantorBankStatementUpload=Base64Coder.decodeString(this.GuarantorBankStatementUpload);
        if(GuarantorCibil!=null)this.GuarantorCibil=Base64Coder.decodeString(this.GuarantorCibil);
        if(GuarantorCibilUpload!=null)this.GuarantorCibilUpload=Base64Coder.decodeString(this.GuarantorCibilUpload);
        //9B:Current Address (Residence)
        if(GuarantorCurrentAddressHNo!=null)this.GuarantorCurrentAddressHNo=Base64Coder.decodeString(this.GuarantorCurrentAddressHNo);
        if(GuarantorCurrentAddressFloor!=null)this.GuarantorCurrentAddressFloor=Base64Coder.decodeString(this.GuarantorCurrentAddressFloor);
        if(GuarantorCurrentAddressStreet!=null)this.GuarantorCurrentAddressStreet=Base64Coder.decodeString(this.GuarantorCurrentAddressStreet);
        if(GuarantorCurrentAddressLocality!=null)this.GuarantorCurrentAddressLocality=Base64Coder.decodeString(this.GuarantorCurrentAddressLocality);
        if(GuarantorCurrentAddressLandmark!=null)this.GuarantorCurrentAddressLandmark=Base64Coder.decodeString(this.GuarantorCurrentAddressLandmark);
        if(GuarantorCurrentAddressPlace!=null)this.GuarantorCurrentAddressPlace=Base64Coder.decodeString(this.GuarantorCurrentAddressPlace);
        if(GuarantorCurrentAddressDist!=null)this.GuarantorCurrentAddressDist=Base64Coder.decodeString(this.GuarantorCurrentAddressDist);
        if(GuarantorCurrentAddressPin!=null)this.GuarantorCurrentAddressPin=Base64Coder.decodeString(this.GuarantorCurrentAddressPin);
        //9C:Business Address
        if(GuarantorBusinessAddressShopName!=null)this.GuarantorBusinessAddressShopName=Base64Coder.decodeString(this.GuarantorBusinessAddressShopName);
        if(GuarantorBusinessAddressHNo!=null)this.GuarantorBusinessAddressHNo=Base64Coder.decodeString(this.GuarantorBusinessAddressHNo);
        if(GuarantorBusinessAddressFloor!=null)this.GuarantorBusinessAddressFloor=Base64Coder.decodeString(this.GuarantorBusinessAddressFloor);
        if(GuarantorBusinessAddressStreet!=null)this.GuarantorBusinessAddressStreet=Base64Coder.decodeString(this.GuarantorBusinessAddressStreet);
        if(GuarantorBusinessAddressLocality!=null)this.GuarantorBusinessAddressLocality=Base64Coder.decodeString(this.GuarantorBusinessAddressLocality);
        if(GuarantorBusinessAddressLandmark!=null)this.GuarantorBusinessAddressLandmark=Base64Coder.decodeString(this.GuarantorBusinessAddressLandmark);
        if(GuarantorBusinessAddressPlace!=null)this.GuarantorBusinessAddressPlace=Base64Coder.decodeString(this.GuarantorBusinessAddressPlace);
        if(GuarantorBusinessAddressDist!=null)this.GuarantorBusinessAddressDist=Base64Coder.decodeString(this.GuarantorBusinessAddressDist);
        if(GuarantorBusinessAddressPin!=null)this.GuarantorBusinessAddressPin=Base64Coder.decodeString(this.GuarantorBusinessAddressPin);
        //9D:Permanent Address
        if(GuarantorPermanentAddressHNo!=null)this.GuarantorPermanentAddressHNo=Base64Coder.decodeString(this.GuarantorPermanentAddressHNo);
        if(GuarantorPermanentAddressFloor!=null)this.GuarantorPermanentAddressFloor=Base64Coder.decodeString(this.GuarantorPermanentAddressFloor);
        if(GuarantorPermanentAddressStreet!=null)this.GuarantorPermanentAddressStreet=Base64Coder.decodeString(this.GuarantorPermanentAddressStreet);
        if(GuarantorPermanentAddressLocality!=null)this.GuarantorPermanentAddressLocality=Base64Coder.decodeString(this.GuarantorPermanentAddressLocality);
        if(GuarantorPermanentAddressLandmark!=null)this.GuarantorPermanentAddressLandmark=Base64Coder.decodeString(this.GuarantorPermanentAddressLandmark);
        if(GuarantorPermanentAddressPlace!=null)this.GuarantorPermanentAddressPlace=Base64Coder.decodeString(this.GuarantorPermanentAddressPlace);
        if(GuarantorPermanentAddressDist!=null)this.GuarantorPermanentAddressDist=Base64Coder.decodeString(this.GuarantorPermanentAddressDist);
        if(GuarantorPermanentAddressPin!=null)this.GuarantorPermanentAddressPin=Base64Coder.decodeString(this.GuarantorPermanentAddressPin);
        
        if(Appraisal_SourcedFrom!=null)this.Appraisal_SourcedFrom=Base64Coder.decodeString(this.Appraisal_SourcedFrom);
        if(submission!=null)this.submission=Base64Coder.decodeString(this.submission);
        if(status!=null)this.status=Base64Coder.decodeString(this.status);
        if(reason!=null)this.reason=Base64Coder.decodeString(this.reason);
        if(Applicantname!=null)this.Applicantname=Base64Coder.decodeString(this.Applicantname);
        if(ApplicantPhoto!=null)this.ApplicantPhoto=Base64Coder.decodeString(this.ApplicantPhoto);
        if(HousePhoto!=null)this.HousePhoto=Base64Coder.decodeString(this.HousePhoto);
        if(MobileNo!=null)this.MobileNo=Base64Coder.decodeString(this.MobileNo);
        if(FX_Name!=null)this.FX_Name=Base64Coder.decodeString(this.FX_Name);
        if(UH_Name!=null)this.UH_Name=Base64Coder.decodeString(this.UH_Name);
        if(Monthly_InstalmentAmount!=null)this.Monthly_InstalmentAmount=Base64Coder.decodeString(this.Monthly_InstalmentAmount);
        if(LoanAmount!=null)this.LoanAmount=Base64Coder.decodeString(this.LoanAmount);
        if(No_Of_Instalments!=null)this.No_Of_Instalments=Base64Coder.decodeString(this.No_Of_Instalments);
        if(Gender!=null)this.Gender=Base64Coder.decodeString(this.Gender);
        if(IDProofType!=null)this.IDProofType=Base64Coder.decodeString(this.IDProofType);
        if(IDProofValue!=null)this.IDProofValue=Base64Coder.decodeString(this.IDProofValue);
        if(IDProofUpload!=null)this.IDProofUpload=Base64Coder.decodeString(this.IDProofUpload);
        if(AddressProofType!=null)this.AddressProofType=Base64Coder.decodeString(this.AddressProofType);
        if(AddressProofValue!=null)this.AddressProofValue=Base64Coder.decodeString(this.AddressProofValue);
        if(AddressProofUpload!=null)this.AddressProofUpload=Base64Coder.decodeString(this.AddressProofUpload);
        if(AnnualIncome!=null)this.AnnualIncome=Base64Coder.decodeString(this.AnnualIncome);
        if(FamilyExpenditure!=null)this.FamilyExpenditure=Base64Coder.decodeString(this.FamilyExpenditure);
        if(Applicant_ITRfy_1!=null)this.Applicant_ITRfy_1=Base64Coder.decodeString(this.Applicant_ITRfy_1);
        if(Applicant_ITRfy_2!=null)this.Applicant_ITRfy_2=Base64Coder.decodeString(this.Applicant_ITRfy_2);
        if(Applicant_ITRfy_3!=null)this.Applicant_ITRfy_3=Base64Coder.decodeString(this.Applicant_ITRfy_3);
        if(Applicant_ITRfy_1upload!=null)this.Applicant_ITRfy_1upload=Base64Coder.decodeString(this.Applicant_ITRfy_1upload);
        if(Applicant_ITRfy_2upload!=null)this.Applicant_ITRfy_2upload=Base64Coder.decodeString(this.Applicant_ITRfy_2upload);
        if(Applicant_ITRfy_3upload!=null)this.Applicant_ITRfy_3upload=Base64Coder.decodeString(this.Applicant_ITRfy_3upload);
    }
    
    //checkNullInData And Decode model object from Base64 format of individual fields
    public FXAppraisalForm checkNullInDataAndDecodeModel(){
        //create empty Object and assigned not null values(in Data) to object
	FXAppraisalForm form=new FXAppraisalForm();
        
        if(LoginId!=null&&!LoginId.equalsIgnoreCase("null"))form.LoginId=Base64Coder.decodeString(this.LoginId);
        if(Password!=null&&!Password.equalsIgnoreCase("null"))form.Password=Base64Coder.decodeString(this.Password);
        if(Designation!=null&&!Designation.equalsIgnoreCase("null"))form.Designation=Base64Coder.decodeString(this.Designation);
        
        if(ApplicationDate!=null&&!ApplicationDate.equalsIgnoreCase("null"))form.ApplicationDate=Base64Coder.decodeString(this.ApplicationDate);
        if(ApplicationId!=null&&!ApplicationId.equalsIgnoreCase("null"))form.ApplicationId=Base64Coder.decodeString(this.ApplicationId);
        if(productCode!=null&&!productCode.equalsIgnoreCase("null"))form.productCode=Base64Coder.decodeString(this.productCode);
        //1:House and Documents Verification
        //1A:House verification
        if(No_of_Dependents!=null&&!No_of_Dependents.equalsIgnoreCase("null"))form.No_of_Dependents=Base64Coder.decodeString(this.No_of_Dependents);
        if(No_of_Adults!=null&&!No_of_Adults.equalsIgnoreCase("null"))form.No_of_Adults=Base64Coder.decodeString(this.No_of_Adults);
        if(No_of_Children!=null&&!No_of_Children.equalsIgnoreCase("null"))form.No_of_Children=Base64Coder.decodeString(this.No_of_Children);
        if(isChildrenGoingToSchool!=null&&!isChildrenGoingToSchool.equalsIgnoreCase("null"))form.isChildrenGoingToSchool=Base64Coder.decodeString(this.isChildrenGoingToSchool);
        if(Latest_House_Electricity_Payment!=null&&!Latest_House_Electricity_Payment.equalsIgnoreCase("null"))form.Latest_House_Electricity_Payment=Base64Coder.decodeString(this.Latest_House_Electricity_Payment);
        if(House_Ownership!=null&&!House_Ownership.equalsIgnoreCase("null"))form.House_Ownership=Base64Coder.decodeString(this.House_Ownership);
        if(Owned_Details!=null&&!Owned_Details.equalsIgnoreCase("null"))form.Owned_Details=Base64Coder.decodeString(this.Owned_Details);
        if(ResidingIn_CurrentHouse_Since!=null&&!ResidingIn_CurrentHouse_Since.equalsIgnoreCase("null"))form.ResidingIn_CurrentHouse_Since=Base64Coder.decodeString(this.ResidingIn_CurrentHouse_Since);
        if(isClient_LivingIn_SameHouse_AsPer_LoanApplication!=null&&!isClient_LivingIn_SameHouse_AsPer_LoanApplication.equalsIgnoreCase("null"))form.isClient_LivingIn_SameHouse_AsPer_LoanApplication=Base64Coder.decodeString(this.isClient_LivingIn_SameHouse_AsPer_LoanApplication);
        //1B:Documents verification-Client
        if(Original_Client_IdentityProof!=null&&!Original_Client_IdentityProof.equalsIgnoreCase("null"))form.Original_Client_IdentityProof=Base64Coder.decodeString(this.Original_Client_IdentityProof);
        if(Original_Client_AddressProof!=null&&!Original_Client_AddressProof.equalsIgnoreCase("null"))form.Original_Client_AddressProof=Base64Coder.decodeString(this.Original_Client_AddressProof);
        if(Original_Client_OwnershipProof!=null&&!Original_Client_OwnershipProof.equalsIgnoreCase("null"))form.Original_Client_OwnershipProof=Base64Coder.decodeString(this.Original_Client_OwnershipProof);
        if(Original_Client_UtilityBillsProof!=null&&!Original_Client_UtilityBillsProof.equalsIgnoreCase("null"))form.Original_Client_UtilityBillsProof=Base64Coder.decodeString(this.Original_Client_UtilityBillsProof);
        //1C:Documents verification-Guarantor
        if(Original_Guarantor_IdentityProof!=null&&!Original_Guarantor_IdentityProof.equalsIgnoreCase("null"))form.Original_Guarantor_IdentityProof=Base64Coder.decodeString(this.Original_Guarantor_IdentityProof);
        if(Original_Guarantor_AddressProof!=null&&!Original_Guarantor_AddressProof.equalsIgnoreCase("null"))form.Original_Guarantor_AddressProof=Base64Coder.decodeString(this.Original_Guarantor_AddressProof);
        if(HousePowerBillPhoto!=null&&!HousePowerBillPhoto.equalsIgnoreCase("null"))form.HousePowerBillPhoto=Base64Coder.decodeString(this.HousePowerBillPhoto);
        if(ShopPowerBillPhoto!=null&&!ShopPowerBillPhoto.equalsIgnoreCase("null"))form.ShopPowerBillPhoto=Base64Coder.decodeString(this.ShopPowerBillPhoto);
        if(RentAgreementPhoto1!=null&&!RentAgreementPhoto1.equalsIgnoreCase("null"))form.RentAgreementPhoto1=Base64Coder.decodeString(this.RentAgreementPhoto1);
        if(RentAgreementPhoto2!=null&&!RentAgreementPhoto2.equalsIgnoreCase("null"))form.RentAgreementPhoto2=Base64Coder.decodeString(this.RentAgreementPhoto2);
        if(ShopLicencePhoto!=null&&!ShopLicencePhoto.equalsIgnoreCase("null"))form.ShopLicencePhoto=Base64Coder.decodeString(this.ShopLicencePhoto);
        //2:Reference Check
        //2A:House Location
        if(HouseLoc_Ref1_Name!=null&&!HouseLoc_Ref1_Name.equalsIgnoreCase("null"))form.HouseLoc_Ref1_Name=Base64Coder.decodeString(this.HouseLoc_Ref1_Name);
        if(HouseLoc_Ref1_Occupation!=null&&!HouseLoc_Ref1_Occupation.equalsIgnoreCase("null"))form.HouseLoc_Ref1_Occupation=Base64Coder.decodeString(this.HouseLoc_Ref1_Occupation);
        if(HouseLoc_Ref1_Relation!=null&&!HouseLoc_Ref1_Relation.equalsIgnoreCase("null"))form.HouseLoc_Ref1_Relation=Base64Coder.decodeString(this.HouseLoc_Ref1_Relation);
        if(HouseLoc_Ref1_LengthOfTimeKnown!=null&&!HouseLoc_Ref1_LengthOfTimeKnown.equalsIgnoreCase("null"))form.HouseLoc_Ref1_LengthOfTimeKnown=Base64Coder.decodeString(this.HouseLoc_Ref1_LengthOfTimeKnown);
        if(HouseLoc_Ref1_Feedback!=null&&!HouseLoc_Ref1_Feedback.equalsIgnoreCase("null"))form.HouseLoc_Ref1_Feedback=Base64Coder.decodeString(this.HouseLoc_Ref1_Feedback);
        if(HouseLoc_Ref2_Name!=null&&!HouseLoc_Ref2_Name.equalsIgnoreCase("null"))form.HouseLoc_Ref2_Name=Base64Coder.decodeString(this.HouseLoc_Ref2_Name);
        if(HouseLoc_Ref2_Occupation!=null&&!HouseLoc_Ref2_Occupation.equalsIgnoreCase("null"))form.HouseLoc_Ref2_Occupation=Base64Coder.decodeString(this.HouseLoc_Ref2_Occupation);
        if(HouseLoc_Ref2_Relation!=null&&!HouseLoc_Ref2_Relation.equalsIgnoreCase("null"))form.HouseLoc_Ref2_Relation=Base64Coder.decodeString(this.HouseLoc_Ref2_Relation);
        if(HouseLoc_Ref2_LengthOfTimeKnown!=null&&!HouseLoc_Ref2_LengthOfTimeKnown.equalsIgnoreCase("null"))form.HouseLoc_Ref2_LengthOfTimeKnown=Base64Coder.decodeString(this.HouseLoc_Ref2_LengthOfTimeKnown);
        if(HouseLoc_Ref2_Feedback!=null&&!HouseLoc_Ref2_Feedback.equalsIgnoreCase("null"))form.HouseLoc_Ref2_Feedback=Base64Coder.decodeString(this.HouseLoc_Ref2_Feedback);
        if(HouseLoc_Latitude!=null&&!HouseLoc_Latitude.equalsIgnoreCase("null"))form.HouseLoc_Latitude=Base64Coder.decodeString(this.HouseLoc_Latitude);
        if(HouseLoc_Longitude!=null&&!HouseLoc_Longitude.equalsIgnoreCase("null"))form.HouseLoc_Longitude=Base64Coder.decodeString(this.HouseLoc_Longitude);
        //2B:Business Location
        if(BusinessLoc_Ref1_Name!=null&&!BusinessLoc_Ref1_Name.equalsIgnoreCase("null"))form.BusinessLoc_Ref1_Name=Base64Coder.decodeString(this.BusinessLoc_Ref1_Name);
        if(BusinessLoc_Ref1_Occupation!=null&&!BusinessLoc_Ref1_Occupation.equalsIgnoreCase("null"))form.BusinessLoc_Ref1_Occupation=Base64Coder.decodeString(this.BusinessLoc_Ref1_Occupation);
        if(BusinessLoc_Ref1_Relation!=null&&!BusinessLoc_Ref1_Relation.equalsIgnoreCase("null"))form.BusinessLoc_Ref1_Relation=Base64Coder.decodeString(this.BusinessLoc_Ref1_Relation);
        if(BusinessLoc_Ref1_LengthOfTimeKnown!=null&&!BusinessLoc_Ref1_LengthOfTimeKnown.equalsIgnoreCase("null"))form.BusinessLoc_Ref1_LengthOfTimeKnown=Base64Coder.decodeString(this.BusinessLoc_Ref1_LengthOfTimeKnown);
        if(BusinessLoc_Ref1_Feedback!=null&&!BusinessLoc_Ref1_Feedback.equalsIgnoreCase("null"))form.BusinessLoc_Ref1_Feedback=Base64Coder.decodeString(this.BusinessLoc_Ref1_Feedback);
        if(BusinessLoc_Ref2_Name!=null&&!BusinessLoc_Ref2_Name.equalsIgnoreCase("null"))form.BusinessLoc_Ref2_Name=Base64Coder.decodeString(this.BusinessLoc_Ref2_Name);
        if(BusinessLoc_Ref2_Occupation!=null&&!BusinessLoc_Ref2_Occupation.equalsIgnoreCase("null"))form.BusinessLoc_Ref2_Occupation=Base64Coder.decodeString(this.BusinessLoc_Ref2_Occupation);
        if(BusinessLoc_Ref2_Relation!=null&&!BusinessLoc_Ref2_Relation.equalsIgnoreCase("null"))form.BusinessLoc_Ref2_Relation=Base64Coder.decodeString(this.BusinessLoc_Ref2_Relation);
        if(BusinessLoc_Ref2_LengthOfTimeKnown!=null&&!BusinessLoc_Ref2_LengthOfTimeKnown.equalsIgnoreCase("null"))form.BusinessLoc_Ref2_LengthOfTimeKnown=Base64Coder.decodeString(this.BusinessLoc_Ref2_LengthOfTimeKnown);
        if(BusinessLoc_Ref2_Feedback!=null&&!BusinessLoc_Ref2_Feedback.equalsIgnoreCase("null"))form.BusinessLoc_Ref2_Feedback=Base64Coder.decodeString(this.BusinessLoc_Ref2_Feedback);
        if(BusinessLoc_Latitude!=null&&!BusinessLoc_Latitude.equalsIgnoreCase("null"))form.BusinessLoc_Latitude=Base64Coder.decodeString(this.BusinessLoc_Latitude);
        if(BusinessLoc_Longitude!=null&&!BusinessLoc_Longitude.equalsIgnoreCase("null"))form.BusinessLoc_Longitude=Base64Coder.decodeString(this.BusinessLoc_Longitude);
        //2C:Suppliers
        if(Supplier1_Name!=null&&!Supplier1_Name.equalsIgnoreCase("null"))form.Supplier1_Name=Base64Coder.decodeString(this.Supplier1_Name);
        if(Supplier1_MobileNo!=null&&!Supplier1_MobileNo.equalsIgnoreCase("null"))form.Supplier1_MobileNo=Base64Coder.decodeString(this.Supplier1_MobileNo);
        if(Supplier1_FrequencyOfPurchasesPerYr!=null&&!Supplier1_FrequencyOfPurchasesPerYr.equalsIgnoreCase("null"))form.Supplier1_FrequencyOfPurchasesPerYr=Base64Coder.decodeString(this.Supplier1_FrequencyOfPurchasesPerYr);
        if(Supplier1_ClientSinceKnow!=null&&!Supplier1_ClientSinceKnow.equalsIgnoreCase("null"))form.Supplier1_ClientSinceKnow=Base64Coder.decodeString(this.Supplier1_ClientSinceKnow);
        if(Supplier1_AvgPurchase_EachTime!=null&&!Supplier1_AvgPurchase_EachTime.equalsIgnoreCase("null"))form.Supplier1_AvgPurchase_EachTime=Base64Coder.decodeString(this.Supplier1_AvgPurchase_EachTime);
        if(Supplier1_Feedback!=null&&!Supplier1_Feedback.equalsIgnoreCase("null"))form.Supplier1_Feedback=Base64Coder.decodeString(this.Supplier1_Feedback);
        if(Supplier2_Name!=null&&!Supplier2_Name.equalsIgnoreCase("null"))form.Supplier2_Name=Base64Coder.decodeString(this.Supplier2_Name);
        if(Supplier2_MobileNo!=null&&!Supplier2_MobileNo.equalsIgnoreCase("null"))form.Supplier2_MobileNo=Base64Coder.decodeString(this.Supplier2_MobileNo);
        if(Supplier2_FrequencyOfPurchasesPerYr!=null&&!Supplier2_FrequencyOfPurchasesPerYr.equalsIgnoreCase("null"))form.Supplier2_FrequencyOfPurchasesPerYr=Base64Coder.decodeString(this.Supplier2_FrequencyOfPurchasesPerYr);
        if(Supplier2_ClientSinceKnow!=null&&!Supplier2_ClientSinceKnow.equalsIgnoreCase("null"))form.Supplier2_ClientSinceKnow=Base64Coder.decodeString(this.Supplier2_ClientSinceKnow);
        if(Supplier2_AvgPurchase_EachTime!=null&&!Supplier2_AvgPurchase_EachTime.equalsIgnoreCase("null"))form.Supplier2_AvgPurchase_EachTime=Base64Coder.decodeString(this.Supplier2_AvgPurchase_EachTime);
        if(Supplier2_Feedback!=null&&!Supplier2_Feedback.equalsIgnoreCase("null"))form.Supplier2_Feedback=Base64Coder.decodeString(this.Supplier2_Feedback);
        //3:Employee/Worker Details
        //3A:Full time Employees/Workers
        if(No_Of_FullTime_FamilyMembers_AsEmp!=null&&!No_Of_FullTime_FamilyMembers_AsEmp.equalsIgnoreCase("null"))form.No_Of_FullTime_FamilyMembers_AsEmp=Base64Coder.decodeString(this.No_Of_FullTime_FamilyMembers_AsEmp);
        if(No_Of_FullTime_EmpOrWorkers!=null&&!No_Of_FullTime_EmpOrWorkers.equalsIgnoreCase("null"))form.No_Of_FullTime_EmpOrWorkers=Base64Coder.decodeString(this.No_Of_FullTime_EmpOrWorkers);
        /*if(Total_FullTime_EmpOrWorkers!=null&&!.equalsIgnoreCase("null"))form.Total_FullTime_EmpOrWorkers=Base64Coder.decodeString(this.Total_FullTime_EmpOrWorkers);*/
        //3B:Part time Employees/Workers
        if(No_Of_PartTime_FamilyMembers_AsEmp!=null&&!No_Of_PartTime_FamilyMembers_AsEmp.equalsIgnoreCase("null"))form.No_Of_PartTime_FamilyMembers_AsEmp=Base64Coder.decodeString(this.No_Of_PartTime_FamilyMembers_AsEmp);
        if(No_Of_PartTime_EmpOrWorkers!=null&&!No_Of_PartTime_EmpOrWorkers.equalsIgnoreCase("null"))form.No_Of_PartTime_EmpOrWorkers=Base64Coder.decodeString(this.No_Of_PartTime_EmpOrWorkers);
        /*if(Total_PartTime_EmpOrWorkers!=null&&!.equalsIgnoreCase("null"))form.Total_PartTime_EmpOrWorkers=Base64Coder.decodeString(this.Total_PartTime_EmpOrWorkers);*/
        //4:Non-Financial Information
        //4A:Business Non-Financial Information
        if(Business_Relocation_Risk!=null&&!Business_Relocation_Risk.equalsIgnoreCase("null"))form.Business_Relocation_Risk=Base64Coder.decodeString(this.Business_Relocation_Risk);
        if(Business_ManagedBy!=null&&!Business_ManagedBy.equalsIgnoreCase("null"))form.Business_ManagedBy=Base64Coder.decodeString(this.Business_ManagedBy);
        if(isBorrower_having_valid_BusinessDocuments!=null&&!isBorrower_having_valid_BusinessDocuments.equalsIgnoreCase("null"))form.isBorrower_having_valid_BusinessDocuments=Base64Coder.decodeString(this.isBorrower_having_valid_BusinessDocuments);
        if(Level_Of_Formalisation!=null&&!Level_Of_Formalisation.equalsIgnoreCase("null"))form.Level_Of_Formalisation=Base64Coder.decodeString(this.Level_Of_Formalisation);
        if(Market_Reputation!=null&&!Market_Reputation.equalsIgnoreCase("null"))form.Market_Reputation=Base64Coder.decodeString(this.Market_Reputation);
        if(Social_Reputation!=null&&!Social_Reputation.equalsIgnoreCase("null"))form.Social_Reputation=Base64Coder.decodeString(this.Social_Reputation);
        if(Latest_Shop_Electricity_Payment!=null&&!Latest_Shop_Electricity_Payment.equalsIgnoreCase("null"))form.Latest_Shop_Electricity_Payment=Base64Coder.decodeString(this.Latest_Shop_Electricity_Payment);
        if(Housekeeping_Of_BusinessPremises!=null&&!Housekeeping_Of_BusinessPremises.equalsIgnoreCase("null"))form.Housekeeping_Of_BusinessPremises=Base64Coder.decodeString(this.Housekeeping_Of_BusinessPremises);
        if(Business_PurchaseRecords!=null&&!Business_PurchaseRecords.equalsIgnoreCase("null"))form.Business_PurchaseRecords=Base64Coder.decodeString(this.Business_PurchaseRecords);
        if(Business_SalesRecords!=null&&!Business_SalesRecords.equalsIgnoreCase("null"))form.Business_SalesRecords=Base64Coder.decodeString(this.Business_SalesRecords);
        if(Preferred_RepaymentMode!=null&&!Preferred_RepaymentMode.equalsIgnoreCase("null"))form.Preferred_RepaymentMode=Base64Coder.decodeString(this.Preferred_RepaymentMode);
        //5:Cash Flows
        //5A:Monthly business sales
        if(Monthly_Main_BusinessSales!=null&&!Monthly_Main_BusinessSales.equalsIgnoreCase("null"))form.Monthly_Main_BusinessSales=Base64Coder.decodeString(this.Monthly_Main_BusinessSales);
        if(Monthly_Other_BusinessSales1!=null&&!Monthly_Other_BusinessSales1.equalsIgnoreCase("null"))form.Monthly_Other_BusinessSales1=Base64Coder.decodeString(this.Monthly_Other_BusinessSales1);
        if(Monthly_Other_BusinessSales2!=null&&!Monthly_Other_BusinessSales2.equalsIgnoreCase("null"))form.Monthly_Other_BusinessSales2=Base64Coder.decodeString(this.Monthly_Other_BusinessSales2);
        /*if(TotalMonthly_BusinessSales!=null&&!.equalsIgnoreCase("null"))form.TotalMonthly_BusinessSales=Base64Coder.decodeString(this.TotalMonthly_BusinessSales);*/
        //5B:Monthly business expenditure
        if(Monthly_InputCost_For_MainBusinessExpenditure!=null&&!Monthly_InputCost_For_MainBusinessExpenditure.equalsIgnoreCase("null"))form.Monthly_InputCost_For_MainBusinessExpenditure=Base64Coder.decodeString(this.Monthly_InputCost_For_MainBusinessExpenditure);
        if(Monthly_InputCost_For_OtherBusinessExpenditure!=null&&!Monthly_InputCost_For_OtherBusinessExpenditure.equalsIgnoreCase("null"))form.Monthly_InputCost_For_OtherBusinessExpenditure=Base64Coder.decodeString(this.Monthly_InputCost_For_OtherBusinessExpenditure);
        if(Monthly_BusinessExpenditure_Salaries!=null&&!Monthly_BusinessExpenditure_Salaries.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Salaries=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Salaries);
        if(Monthly_BusinessExpenditure_Rent!=null&&!Monthly_BusinessExpenditure_Rent.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Rent=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Rent);
        if(Monthly_BusinessExpenditure_Utilities!=null&&!Monthly_BusinessExpenditure_Utilities.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Utilities=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Utilities);
        if(Monthly_BusinessExpenditure_Electricity!=null&&!Monthly_BusinessExpenditure_Electricity.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Electricity=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Electricity);
        if(Monthly_BusinessExpenditure_Water!=null&&!Monthly_BusinessExpenditure_Water.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Water=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Water);
        if(Monthly_BusinessExpenditure_Telephone!=null&&!Monthly_BusinessExpenditure_Telephone.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Telephone=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Telephone);
        if(Monthly_BusinessExpenditure_Internet!=null&&!Monthly_BusinessExpenditure_Internet.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Internet=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Internet);
        if(Monthly_BusinessExpenditure_Cable!=null&&!Monthly_BusinessExpenditure_Cable.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Cable=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Cable);
        if(Monthly_BusinessExpenditure_Transportation!=null&&!Monthly_BusinessExpenditure_Transportation.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Transportation=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Transportation);
        if(Monthly_BusinessExpenditure_ShopInsurance!=null&&!Monthly_BusinessExpenditure_ShopInsurance.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_ShopInsurance=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_ShopInsurance);
        if(Monthly_BusinessExpenditure_Tax!=null&&!Monthly_BusinessExpenditure_Tax.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Tax=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Tax);
        if(Monthly_BusinessExpenditure_Maintenance!=null&&!Monthly_BusinessExpenditure_Maintenance.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_Maintenance=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_Maintenance);
        if(Monthly_BusinessExpenditure_LoanRepayments!=null&&!Monthly_BusinessExpenditure_LoanRepayments.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_LoanRepayments=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_LoanRepayments);
        if(Monthly_BusinessExpenditure_OtherExpenses!=null&&!Monthly_BusinessExpenditure_OtherExpenses.equalsIgnoreCase("null"))form.Monthly_BusinessExpenditure_OtherExpenses=Base64Coder.decodeString(this.Monthly_BusinessExpenditure_OtherExpenses);
        //5C:Monthly household income
        if(Monthly_Household_Income!=null&&!Monthly_Household_Income.equalsIgnoreCase("null"))form.Monthly_Household_Income=Base64Coder.decodeString(this.Monthly_Household_Income);
        //5D:Monthly household expenses
        if(Monthly_HouseholdExpenses_Goods!=null&&!Monthly_HouseholdExpenses_Goods.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Goods=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Goods);
        if(Monthly_HouseholdExpenses_Rent!=null&&!Monthly_HouseholdExpenses_Rent.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Rent=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Rent);
        if(Monthly_HouseholdExpenses_AvgMedicine!=null&&!Monthly_HouseholdExpenses_AvgMedicine.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_AvgMedicine=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_AvgMedicine);
        if(Monthly_HouseholdExpenses_Education!=null&&!Monthly_HouseholdExpenses_Education.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Education=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Education);
        if(Monthly_HouseholdExpenses_Electricity!=null&&!Monthly_HouseholdExpenses_Electricity.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Electricity=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Electricity);
        if(Monthly_HouseholdExpenses_Water!=null&&!Monthly_HouseholdExpenses_Water.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Water=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Water);
        if(Monthly_HouseholdExpenses_Cable!=null&&!Monthly_HouseholdExpenses_Cable.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Cable=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Cable);
        if(Monthly_HouseholdExpenses_Communication!=null&&!Monthly_HouseholdExpenses_Communication.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Communication=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Communication);
        if(Monthly_HouseholdExpenses_Transportation!=null&&!Monthly_HouseholdExpenses_Transportation.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Transportation=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Transportation);
        if(Monthly_HouseholdExpenses_HealthInsurance!=null&&!Monthly_HouseholdExpenses_HealthInsurance.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_HealthInsurance=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_HealthInsurance);
        if(Monthly_HouseholdExpenses_LifeInsurance!=null&&!Monthly_HouseholdExpenses_LifeInsurance.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_LifeInsurance=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_LifeInsurance);
        if(Monthly_HouseholdExpenses_AccidentInsurance!=null&&!Monthly_HouseholdExpenses_AccidentInsurance.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_AccidentInsurance=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_AccidentInsurance);
        if(Monthly_HouseholdExpenses_Savings!=null&&!Monthly_HouseholdExpenses_Savings.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Savings=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Savings);
        if(Monthly_HouseholdExpenses_FinanSupportToRelatives!=null&&!Monthly_HouseholdExpenses_FinanSupportToRelatives.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_FinanSupportToRelatives=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_FinanSupportToRelatives);
        if(Monthly_HouseholdExpenses_LoanRepayments!=null&&!Monthly_HouseholdExpenses_LoanRepayments.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_LoanRepayments=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_LoanRepayments);
        if(Monthly_HouseholdExpenses_Other!=null&&!Monthly_HouseholdExpenses_Other.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_Other=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_Other);
        if(Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR!=null&&!Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR.equalsIgnoreCase("null"))form.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR=Base64Coder.decodeString(this.Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR);
        //6:Recommendations
        //6A:Field Executive(FX)
        if(FX_Appraisal_Comments!=null&&!FX_Appraisal_Comments.equalsIgnoreCase("null"))form.FX_Appraisal_Comments=Base64Coder.decodeString(this.FX_Appraisal_Comments);
        if(FX_Recommended_LoanAmount!=null&&!FX_Recommended_LoanAmount.equalsIgnoreCase("null"))form.FX_Recommended_LoanAmount=Base64Coder.decodeString(this.FX_Recommended_LoanAmount);
        if(FX_Recommended_InstalmentAmount!=null&&!FX_Recommended_InstalmentAmount.equalsIgnoreCase("null"))form.FX_Recommended_InstalmentAmount=Base64Coder.decodeString(this.FX_Recommended_InstalmentAmount);
        if(FX_Recommended_NoOfMonths!=null&&!FX_Recommended_NoOfMonths.equalsIgnoreCase("null"))form.FX_Recommended_NoOfMonths=Base64Coder.decodeString(this.FX_Recommended_NoOfMonths);
        //6B:Transaction Executive(TE)
        if(TE_Appraisal_Comments!=null&&!TE_Appraisal_Comments.equalsIgnoreCase("null"))form.TE_Appraisal_Comments=Base64Coder.decodeString(this.TE_Appraisal_Comments);
        if(TE_Recommended_LoanAmount!=null&&!TE_Recommended_LoanAmount.equalsIgnoreCase("null"))form.TE_Recommended_LoanAmount=Base64Coder.decodeString(this.TE_Recommended_LoanAmount);
        if(TE_Recommended_InstalmentAmount!=null&&!TE_Recommended_InstalmentAmount.equalsIgnoreCase("null"))form.TE_Recommended_InstalmentAmount=Base64Coder.decodeString(this.TE_Recommended_InstalmentAmount);
        if(TE_Recommended_NoOfMonths!=null&&!TE_Recommended_NoOfMonths.equalsIgnoreCase("null"))form.TE_Recommended_NoOfMonths=Base64Coder.decodeString(this.TE_Recommended_NoOfMonths);
        //6C:Unit Head(UH)
        if(UH_Appraisal_Comments!=null&&!UH_Appraisal_Comments.equalsIgnoreCase("null"))form.UH_Appraisal_Comments=Base64Coder.decodeString(this.UH_Appraisal_Comments);
        if(UH_Recommended_LoanAmount!=null&&!UH_Recommended_LoanAmount.equalsIgnoreCase("null"))form.UH_Recommended_LoanAmount=Base64Coder.decodeString(this.UH_Recommended_LoanAmount);
        if(UH_Recommended_InstalmentAmount!=null&&!UH_Recommended_InstalmentAmount.equalsIgnoreCase("null"))form.UH_Recommended_InstalmentAmount=Base64Coder.decodeString(this.UH_Recommended_InstalmentAmount);
        if(UH_Recommended_NoOfMonths!=null&&!UH_Recommended_NoOfMonths.equalsIgnoreCase("null"))form.UH_Recommended_NoOfMonths=Base64Coder.decodeString(this.UH_Recommended_NoOfMonths);

        //7:Cash-Flow Addendum
        //7A:Traders
        if(TypeOfBusiness!=null&&!TypeOfBusiness.equalsIgnoreCase("null"))form.TypeOfBusiness=Base64Coder.decodeString(this.TypeOfBusiness);
        if(Traders!=null&&!Traders.equalsIgnoreCase("null"))form.Traders=Base64Coder.decodeString(this.Traders);
        //7B:Manufacturing_Units
        if(Manufacturing_Units!=null&&!Manufacturing_Units.equalsIgnoreCase("null"))form.Manufacturing_Units=Base64Coder.decodeString(this.Manufacturing_Units);
        //7C:MovableAssets
        if(MovableAssets!=null&&!MovableAssets.equalsIgnoreCase("null"))form.MovableAssets=Base64Coder.decodeString(this.MovableAssets);
        if(RawMaterials!=null&&!RawMaterials.equalsIgnoreCase("null"))form.RawMaterials=Base64Coder.decodeString(this.RawMaterials);
        if(ImMovableAssets!=null&&!ImMovableAssets.equalsIgnoreCase("null"))form.ImMovableAssets=Base64Coder.decodeString(this.ImMovableAssets);
        //7D:Upload Pictures
        if(InsidePicture1!=null&&!InsidePicture1.equalsIgnoreCase("null"))form.InsidePicture1=Base64Coder.decodeString(this.InsidePicture1);
        if(InsidePicture2!=null&&!InsidePicture2.equalsIgnoreCase("null"))form.InsidePicture2=Base64Coder.decodeString(this.InsidePicture2);
        if(OutsidePicture1!=null&&!OutsidePicture1.equalsIgnoreCase("null"))form.OutsidePicture1=Base64Coder.decodeString(this.OutsidePicture1);
        if(OutsidePicture2!=null&&!OutsidePicture2.equalsIgnoreCase("null"))form.OutsidePicture2=Base64Coder.decodeString(this.OutsidePicture2);
        if(PurchaseBillPhoto1!=null&&!PurchaseBillPhoto1.equalsIgnoreCase("null"))form.PurchaseBillPhoto1=Base64Coder.decodeString(this.PurchaseBillPhoto1);
        if(PurchaseBillPhoto2!=null&&!PurchaseBillPhoto2.equalsIgnoreCase("null"))form.PurchaseBillPhoto2=Base64Coder.decodeString(this.PurchaseBillPhoto2);
        if(SalesBillPhoto1!=null&&!SalesBillPhoto1.equalsIgnoreCase("null"))form.SalesBillPhoto1=Base64Coder.decodeString(this.SalesBillPhoto1);
        if(SalesBillPhoto2!=null&&!SalesBillPhoto2.equalsIgnoreCase("null"))form.SalesBillPhoto2=Base64Coder.decodeString(this.SalesBillPhoto2);

        //8:Additional Information
        if(BusinessSector!=null&&!BusinessSector.equalsIgnoreCase("null"))form.BusinessSector=Base64Coder.decodeString(this.BusinessSector);
        if(BusinessPremise_Ownership!=null&&!BusinessPremise_Ownership.equalsIgnoreCase("null"))form.BusinessPremise_Ownership=Base64Coder.decodeString(this.BusinessPremise_Ownership);
        if(IfRented_Since_HowManyYears!=null&&!IfRented_Since_HowManyYears.equalsIgnoreCase("null"))form.IfRented_Since_HowManyYears=Base64Coder.decodeString(this.IfRented_Since_HowManyYears);
        if(BusinessLocation!=null&&!BusinessLocation.equalsIgnoreCase("null"))form.BusinessLocation=Base64Coder.decodeString(this.BusinessLocation);
        if(LoanPurpose!=null&&!LoanPurpose.equalsIgnoreCase("null"))form.LoanPurpose=Base64Coder.decodeString(this.LoanPurpose);
        if(AlternateIncome!=null&&!AlternateIncome.equalsIgnoreCase("null"))form.AlternateIncome=Base64Coder.decodeString(this.AlternateIncome);
        if(BankingTransactions!=null&&!BankingTransactions.equalsIgnoreCase("null"))form.BankingTransactions=Base64Coder.decodeString(this.BankingTransactions);
        if(CreditBeureau_History!=null&&!CreditBeureau_History.equalsIgnoreCase("null"))form.CreditBeureau_History=Base64Coder.decodeString(this.CreditBeureau_History);
        
        //9:Guarantor details
        //9A:Guarantor details
        if(TypeOfApplication!=null&&!TypeOfApplication.equalsIgnoreCase("null"))form.TypeOfApplication=Base64Coder.decodeString(this.TypeOfApplication);
        if(GroupName!=null&&!GroupName.equalsIgnoreCase("null"))form.GroupName=Base64Coder.decodeString(this.GroupName);
        if(TypeOfGuarantor!=null&&!TypeOfGuarantor.equalsIgnoreCase("null"))form.TypeOfGuarantor=Base64Coder.decodeString(this.TypeOfGuarantor);
        if(GuarantorName!=null&&!GuarantorName.equalsIgnoreCase("null"))form.GuarantorName=Base64Coder.decodeString(this.GuarantorName);
        if(GuarantorPhoto!=null&&!GuarantorPhoto.equalsIgnoreCase("null"))form.GuarantorPhoto=Base64Coder.decodeString(this.GuarantorPhoto);
        if(GuarantorIDProofType!=null&&!GuarantorIDProofType.equalsIgnoreCase("null"))form.GuarantorIDProofType=Base64Coder.decodeString(this.GuarantorIDProofType);
        if(GuarantorIDProofValue!=null&&!GuarantorIDProofValue.equalsIgnoreCase("null"))form.GuarantorIDProofValue=Base64Coder.decodeString(this.GuarantorIDProofValue);
        if(GuarantorIDProofUpload!=null&&!GuarantorIDProofUpload.equalsIgnoreCase("null"))form.GuarantorIDProofUpload=Base64Coder.decodeString(this.GuarantorIDProofUpload);
        if(GuarantorAddressProofType!=null&&!GuarantorAddressProofType.equalsIgnoreCase("null"))form.GuarantorAddressProofType=Base64Coder.decodeString(this.GuarantorAddressProofType);
        if(GuarantorAddressProofValue!=null&&!GuarantorAddressProofValue.equalsIgnoreCase("null"))form.GuarantorAddressProofValue=Base64Coder.decodeString(this.GuarantorAddressProofValue);
        if(GuarantorAddressProofUpload!=null&&!GuarantorAddressProofUpload.equalsIgnoreCase("null"))form.GuarantorAddressProofUpload=Base64Coder.decodeString(this.GuarantorAddressProofUpload);
        if(GuarantorAadharBackUpload!=null&&!GuarantorAadharBackUpload.equalsIgnoreCase("null"))form.GuarantorAadharBackUpload=Base64Coder.decodeString(this.GuarantorAadharBackUpload);
        if(GuarantorIncomeOrAssertValue!=null&&!GuarantorIncomeOrAssertValue.equalsIgnoreCase("null"))form.GuarantorIncomeOrAssertValue=Base64Coder.decodeString(this.GuarantorIncomeOrAssertValue);
        if(GuarantorIncomeOrAssertUpload!=null&&!GuarantorIncomeOrAssertUpload.equalsIgnoreCase("null"))form.GuarantorIncomeOrAssertUpload=Base64Coder.decodeString(this.GuarantorIncomeOrAssertUpload);
        if(GuarantorProfessional!=null&&!GuarantorProfessional.equalsIgnoreCase("null"))form.GuarantorProfessional=Base64Coder.decodeString(this.GuarantorProfessional);
        if(GuarantorContactNo!=null&&!GuarantorContactNo.equalsIgnoreCase("null"))form.GuarantorContactNo=Base64Coder.decodeString(this.GuarantorContactNo); 
        if(GuarantorRelationshipWithApplicant!=null&&!GuarantorRelationshipWithApplicant.equalsIgnoreCase("null"))form.GuarantorRelationshipWithApplicant=Base64Coder.decodeString(this.GuarantorRelationshipWithApplicant);
        if(GuarantorIdCardUpload!=null&&!GuarantorIdCardUpload.equalsIgnoreCase("null"))form.GuarantorIdCardUpload=Base64Coder.decodeString(this.GuarantorIdCardUpload);
        if(GuarantorITRLastYear1Upload!=null&&!GuarantorITRLastYear1Upload.equalsIgnoreCase("null"))form.GuarantorITRLastYear1Upload=Base64Coder.decodeString(this.GuarantorITRLastYear1Upload);
        if(GuarantorITRLastYear2Upload!=null&&!GuarantorITRLastYear2Upload.equalsIgnoreCase("null"))form.GuarantorITRLastYear2Upload=Base64Coder.decodeString(this.GuarantorITRLastYear2Upload);
        if(GuarantorBankStatementUpload!=null&&!GuarantorBankStatementUpload.equalsIgnoreCase("null"))form.GuarantorBankStatementUpload=Base64Coder.decodeString(this.GuarantorBankStatementUpload);
        if(GuarantorCibil!=null&&!GuarantorCibil.equalsIgnoreCase("null"))form.GuarantorCibil=Base64Coder.decodeString(this.GuarantorCibil);
        if(GuarantorCibilUpload!=null&&!GuarantorCibilUpload.equalsIgnoreCase("null"))form.GuarantorCibilUpload=Base64Coder.decodeString(this.GuarantorCibilUpload);
        //9B:Current Address (Residence)
        if(GuarantorCurrentAddressHNo!=null&&!GuarantorCurrentAddressHNo.equalsIgnoreCase("null"))form.GuarantorCurrentAddressHNo=Base64Coder.decodeString(this.GuarantorCurrentAddressHNo);
        if(GuarantorCurrentAddressFloor!=null&&!GuarantorCurrentAddressFloor.equalsIgnoreCase("null"))form.GuarantorCurrentAddressFloor=Base64Coder.decodeString(this.GuarantorCurrentAddressFloor);
        if(GuarantorCurrentAddressStreet!=null&&!GuarantorCurrentAddressStreet.equalsIgnoreCase("null"))form.GuarantorCurrentAddressStreet=Base64Coder.decodeString(this.GuarantorCurrentAddressStreet);
        if(GuarantorCurrentAddressLocality!=null&&!GuarantorCurrentAddressLocality.equalsIgnoreCase("null"))form.GuarantorCurrentAddressLocality=Base64Coder.decodeString(this.GuarantorCurrentAddressLocality);
        if(GuarantorCurrentAddressLandmark!=null&&!GuarantorCurrentAddressLandmark.equalsIgnoreCase("null"))form.GuarantorCurrentAddressLandmark=Base64Coder.decodeString(this.GuarantorCurrentAddressLandmark);
        if(GuarantorCurrentAddressPlace!=null&&!GuarantorCurrentAddressPlace.equalsIgnoreCase("null"))form.GuarantorCurrentAddressPlace=Base64Coder.decodeString(this.GuarantorCurrentAddressPlace);
        if(GuarantorCurrentAddressDist!=null&&!GuarantorCurrentAddressDist.equalsIgnoreCase("null"))form.GuarantorCurrentAddressDist=Base64Coder.decodeString(this.GuarantorCurrentAddressDist);
        if(GuarantorCurrentAddressPin!=null&&!GuarantorCurrentAddressPin.equalsIgnoreCase("null"))form.GuarantorCurrentAddressPin=Base64Coder.decodeString(this.GuarantorCurrentAddressPin);
        //9C:Business Address
        if(GuarantorBusinessAddressShopName!=null&&!GuarantorBusinessAddressShopName.equalsIgnoreCase("null"))form.GuarantorBusinessAddressShopName=Base64Coder.decodeString(this.GuarantorBusinessAddressShopName);
        if(GuarantorBusinessAddressHNo!=null&&!GuarantorBusinessAddressHNo.equalsIgnoreCase("null"))form.GuarantorBusinessAddressHNo=Base64Coder.decodeString(this.GuarantorBusinessAddressHNo);
        if(GuarantorBusinessAddressFloor!=null&&!GuarantorBusinessAddressFloor.equalsIgnoreCase("null"))form.GuarantorBusinessAddressFloor=Base64Coder.decodeString(this.GuarantorBusinessAddressFloor);
        if(GuarantorBusinessAddressStreet!=null&&!GuarantorBusinessAddressStreet.equalsIgnoreCase("null"))form.GuarantorBusinessAddressStreet=Base64Coder.decodeString(this.GuarantorBusinessAddressStreet);
        if(GuarantorBusinessAddressLocality!=null&&!GuarantorBusinessAddressLocality.equalsIgnoreCase("null"))form.GuarantorBusinessAddressLocality=Base64Coder.decodeString(this.GuarantorBusinessAddressLocality);
        if(GuarantorBusinessAddressLandmark!=null&&!GuarantorBusinessAddressLandmark.equalsIgnoreCase("null"))form.GuarantorBusinessAddressLandmark=Base64Coder.decodeString(this.GuarantorBusinessAddressLandmark);
        if(GuarantorBusinessAddressPlace!=null&&!GuarantorBusinessAddressPlace.equalsIgnoreCase("null"))form.GuarantorBusinessAddressPlace=Base64Coder.decodeString(this.GuarantorBusinessAddressPlace);
        if(GuarantorBusinessAddressDist!=null&&!GuarantorBusinessAddressDist.equalsIgnoreCase("null"))form.GuarantorBusinessAddressDist=Base64Coder.decodeString(this.GuarantorBusinessAddressDist);
        if(GuarantorBusinessAddressPin!=null&&!GuarantorBusinessAddressPin.equalsIgnoreCase("null"))form.GuarantorBusinessAddressPin=Base64Coder.decodeString(this.GuarantorBusinessAddressPin);
        //9D:Permanent Address
        if(GuarantorPermanentAddressHNo!=null&&!GuarantorPermanentAddressHNo.equalsIgnoreCase("null"))form.GuarantorPermanentAddressHNo=Base64Coder.decodeString(this.GuarantorPermanentAddressHNo);
        if(GuarantorPermanentAddressFloor!=null&&!GuarantorPermanentAddressFloor.equalsIgnoreCase("null"))form.GuarantorPermanentAddressFloor=Base64Coder.decodeString(this.GuarantorPermanentAddressFloor);
        if(GuarantorPermanentAddressStreet!=null&&!GuarantorPermanentAddressStreet.equalsIgnoreCase("null"))form.GuarantorPermanentAddressStreet=Base64Coder.decodeString(this.GuarantorPermanentAddressStreet);
        if(GuarantorPermanentAddressLocality!=null&&!GuarantorPermanentAddressLocality.equalsIgnoreCase("null"))form.GuarantorPermanentAddressLocality=Base64Coder.decodeString(this.GuarantorPermanentAddressLocality);
        if(GuarantorPermanentAddressLandmark!=null&&!GuarantorPermanentAddressLandmark.equalsIgnoreCase("null"))form.GuarantorPermanentAddressLandmark=Base64Coder.decodeString(this.GuarantorPermanentAddressLandmark);
        if(GuarantorPermanentAddressPlace!=null&&!GuarantorPermanentAddressPlace.equalsIgnoreCase("null"))form.GuarantorPermanentAddressPlace=Base64Coder.decodeString(this.GuarantorPermanentAddressPlace);
        if(GuarantorPermanentAddressDist!=null&&!GuarantorPermanentAddressDist.equalsIgnoreCase("null"))form.GuarantorPermanentAddressDist=Base64Coder.decodeString(this.GuarantorPermanentAddressDist);
        if(GuarantorPermanentAddressPin!=null&&!GuarantorPermanentAddressPin.equalsIgnoreCase("null"))form.GuarantorPermanentAddressPin=Base64Coder.decodeString(this.GuarantorPermanentAddressPin);
        
        if(Appraisal_SourcedFrom!=null&&!Appraisal_SourcedFrom.equalsIgnoreCase("null"))form.Appraisal_SourcedFrom=Base64Coder.decodeString(this.Appraisal_SourcedFrom);
        if(submission!=null&&!submission.equalsIgnoreCase("null"))form.submission=Base64Coder.decodeString(this.submission);
        if(status!=null&&!status.equalsIgnoreCase("null"))form.status=Base64Coder.decodeString(this.status);
        if(reason!=null&&!reason.equalsIgnoreCase("null"))form.reason=Base64Coder.decodeString(this.reason);
        if(Applicantname!=null&&!Applicantname.equalsIgnoreCase("null"))form.Applicantname=Base64Coder.decodeString(this.Applicantname);
        if(ApplicantPhoto!=null&&!ApplicantPhoto.equalsIgnoreCase("null"))form.ApplicantPhoto=Base64Coder.decodeString(this.ApplicantPhoto);
        if(HousePhoto!=null&&!HousePhoto.equalsIgnoreCase("null"))form.HousePhoto=Base64Coder.decodeString(this.HousePhoto);
        if(MobileNo!=null&&!MobileNo.equalsIgnoreCase("null"))form.MobileNo=Base64Coder.decodeString(this.MobileNo);
        if(FX_Name!=null&&!FX_Name.equalsIgnoreCase("null"))form.FX_Name=Base64Coder.decodeString(this.FX_Name);
        if(UH_Name!=null&&!UH_Name.equalsIgnoreCase("null"))form.UH_Name=Base64Coder.decodeString(this.UH_Name);
        if(Monthly_InstalmentAmount!=null&&!Monthly_InstalmentAmount.equalsIgnoreCase("null"))form.Monthly_InstalmentAmount=Base64Coder.decodeString(this.Monthly_InstalmentAmount);
        if(LoanAmount!=null&&!LoanAmount.equalsIgnoreCase("null"))form.LoanAmount=Base64Coder.decodeString(this.LoanAmount);
        if(No_Of_Instalments!=null&&!No_Of_Instalments.equalsIgnoreCase("null"))form.No_Of_Instalments=Base64Coder.decodeString(this.No_Of_Instalments);
        if(Gender!=null&&!Gender.equalsIgnoreCase("null"))form.Gender=Base64Coder.decodeString(this.Gender);
        if(IDProofType!=null&&!IDProofType.equalsIgnoreCase("null"))form.IDProofType=Base64Coder.decodeString(this.IDProofType);
        if(IDProofValue!=null&&!IDProofValue.equalsIgnoreCase("null"))form.IDProofValue=Base64Coder.decodeString(this.IDProofValue);
        if(IDProofUpload!=null&&!IDProofUpload.equalsIgnoreCase("null"))form.IDProofUpload=Base64Coder.decodeString(this.IDProofUpload);
        if(AddressProofType!=null&&!AddressProofType.equalsIgnoreCase("null"))form.AddressProofType=Base64Coder.decodeString(this.AddressProofType);
        if(AddressProofValue!=null&&!AddressProofValue.equalsIgnoreCase("null"))form.AddressProofValue=Base64Coder.decodeString(this.AddressProofValue);
        if(AddressProofUpload!=null&&!AddressProofUpload.equalsIgnoreCase("null"))form.AddressProofUpload=Base64Coder.decodeString(this.AddressProofUpload);
        if(AnnualIncome!=null&&!AnnualIncome.equalsIgnoreCase("null"))form.AnnualIncome=Base64Coder.decodeString(this.AnnualIncome);
        if(FamilyExpenditure!=null&&!FamilyExpenditure.equalsIgnoreCase("null"))form.FamilyExpenditure=Base64Coder.decodeString(this.FamilyExpenditure);
        
        ////////
        if(ApplicationIdPlus!=null&&!ApplicationIdPlus.equalsIgnoreCase("null"))form.ApplicationIdPlus=Base64Coder.decodeString(this.ApplicationIdPlus);
        if(NameOfTheAccount!=null&&!NameOfTheAccount.equalsIgnoreCase("null"))form.NameOfTheAccount=Base64Coder.decodeString(this.NameOfTheAccount);
        if(GeneralConstitution !=null&&!GeneralConstitution .equalsIgnoreCase("null"))form.GeneralConstitution =Base64Coder.decodeString(this.GeneralConstitution );
        if(BookDebtOrganizationCode!=null&&!BookDebtOrganizationCode.equalsIgnoreCase("null"))form.BookDebtOrganizationCode=Base64Coder.decodeString(this.BookDebtOrganizationCode);
        if(OccupationActivityCode!=null&&!OccupationActivityCode.equalsIgnoreCase("null"))form.OccupationActivityCode=Base64Coder.decodeString(this.OccupationActivityCode);
        if(SectorCode!=null&&!SectorCode.equalsIgnoreCase("null"))form.SectorCode=Base64Coder.decodeString(this.SectorCode);
        if(FullAddressOfTheService!=null&&!FullAddressOfTheService.equalsIgnoreCase("null"))form.FullAddressOfTheService=Base64Coder.decodeString(this.FullAddressOfTheService);
        if(PhoneNumber!=null&&!PhoneNumber.equalsIgnoreCase("null"))form.PhoneNumber=Base64Coder.decodeString(this.PhoneNumber);
        if(LandLine!=null&&!LandLine.equalsIgnoreCase("null"))form.LandLine=Base64Coder.decodeString(this.LandLine);
        if(DateOfRegistration!=null&&!DateOfRegistration.equalsIgnoreCase("null"))form.DateOfRegistration=Base64Coder.decodeString(this.DateOfRegistration);
        if(Partner1Name!=null&&!Partner1Name.equalsIgnoreCase("null"))form.Partner1Name=Base64Coder.decodeString(this.Partner1Name);
        if(Partner1FatherOrHusbandName!=null&&!Partner1FatherOrHusbandName.equalsIgnoreCase("null"))form.Partner1FatherOrHusbandName=Base64Coder.decodeString(this.Partner1FatherOrHusbandName);
        if(Partner1DateOfBirth!=null&&!Partner1DateOfBirth.equalsIgnoreCase("null"))form.Partner1DateOfBirth=Base64Coder.decodeString(this.Partner1DateOfBirth);
        if(Partner1ResidenceOwnedOrNot!=null&&!Partner1ResidenceOwnedOrNot.equalsIgnoreCase("null"))form.Partner1ResidenceOwnedOrNot=Base64Coder.decodeString(this.Partner1ResidenceOwnedOrNot);
        if(Partner1PhoneNumber!=null&&!Partner1PhoneNumber.equalsIgnoreCase("null"))form.Partner1PhoneNumber=Base64Coder.decodeString(this.Partner1PhoneNumber);
        if(Partner1Sex!=null&&!Partner1Sex.equalsIgnoreCase("null"))form.Partner1Sex=Base64Coder.decodeString(this.Partner1Sex);
        if(Partner1PANNumber!=null&&!Partner1PANNumber.equalsIgnoreCase("null"))form.Partner1PANNumber=Base64Coder.decodeString(this.Partner1PANNumber);
        if(Partner1FullAddress!=null&&!Partner1FullAddress.equalsIgnoreCase("null"))form.Partner1FullAddress=Base64Coder.decodeString(this.Partner1FullAddress);
        if(Partner1NetWorth!=null&&!Partner1NetWorth.equalsIgnoreCase("null"))form.Partner1NetWorth=Base64Coder.decodeString(this.Partner1NetWorth);
        if(Partner2Name!=null&&!Partner2Name.equalsIgnoreCase("null"))form.Partner2Name=Base64Coder.decodeString(this.Partner2Name);
        if(Partner2FatherOrHusbandName!=null&&!Partner2FatherOrHusbandName.equalsIgnoreCase("null"))form.Partner2FatherOrHusbandName=Base64Coder.decodeString(this.Partner2FatherOrHusbandName);
        if(Partner2DateOfBirth!=null&&!Partner2DateOfBirth.equalsIgnoreCase("null"))form.Partner2DateOfBirth=Base64Coder.decodeString(this.Partner2DateOfBirth);
        if(Partner2ResidenceOwnedOrNot!=null&&!Partner2ResidenceOwnedOrNot.equalsIgnoreCase("null"))form.Partner2ResidenceOwnedOrNot=Base64Coder.decodeString(this.Partner2ResidenceOwnedOrNot);
        if(Partner2PhoneNumber!=null&&!Partner2PhoneNumber.equalsIgnoreCase("null"))form.Partner2PhoneNumber=Base64Coder.decodeString(this.Partner2PhoneNumber);
        if(Partner2Sex!=null&&!Partner2Sex.equalsIgnoreCase("null"))form.Partner2Sex=Base64Coder.decodeString(this.Partner2Sex);
        if(Partner2PANNumber!=null&&!Partner2PANNumber.equalsIgnoreCase("null"))form.Partner2PANNumber=Base64Coder.decodeString(this.Partner2PANNumber);
        if(Partner2FullAddress!=null&&!Partner2FullAddress.equalsIgnoreCase("null"))form.Partner2FullAddress=Base64Coder.decodeString(this.Partner2FullAddress);
        if(Partner2NetWorth!=null&&!Partner2NetWorth.equalsIgnoreCase("null"))form.Partner2NetWorth=Base64Coder.decodeString(this.Partner2NetWorth);
        if(Partner3Name!=null&&!Partner3Name.equalsIgnoreCase("null"))form.Partner3Name=Base64Coder.decodeString(this.Partner3Name);
        if(Partner3FatherOrHusbandName!=null&&!Partner3FatherOrHusbandName.equalsIgnoreCase("null"))form.Partner3FatherOrHusbandName=Base64Coder.decodeString(this.Partner3FatherOrHusbandName);
        if(Partner3DateOfBirth!=null&&!Partner3DateOfBirth.equalsIgnoreCase("null"))form.Partner3DateOfBirth=Base64Coder.decodeString(this.Partner3DateOfBirth);
        if(Partner3ResidenceOwnedOrNot!=null&&!Partner3ResidenceOwnedOrNot.equalsIgnoreCase("null"))form.Partner3ResidenceOwnedOrNot=Base64Coder.decodeString(this.Partner3ResidenceOwnedOrNot);
        if(Partner3PhoneNumber!=null&&!Partner3PhoneNumber.equalsIgnoreCase("null"))form.Partner3PhoneNumber=Base64Coder.decodeString(this.Partner3PhoneNumber);
        if(Partner3Sex!=null&&!Partner3Sex.equalsIgnoreCase("null"))form.Partner3Sex=Base64Coder.decodeString(this.Partner3Sex);
        if(Partner3PANNumber!=null&&!Partner3PANNumber.equalsIgnoreCase("null"))form.Partner3PANNumber=Base64Coder.decodeString(this.Partner3PANNumber);
        if(Partner3FullAddress!=null&&!Partner3FullAddress.equalsIgnoreCase("null"))form.Partner3FullAddress=Base64Coder.decodeString(this.Partner3FullAddress);
        if(Partner3NetWorth!=null&&!Partner3NetWorth.equalsIgnoreCase("null"))form.Partner3NetWorth=Base64Coder.decodeString(this.Partner3NetWorth);
        if(TradeLicenseOrShopRegistrationNo!=null&&!TradeLicenseOrShopRegistrationNo.equalsIgnoreCase("null"))form.TradeLicenseOrShopRegistrationNo=Base64Coder.decodeString(this.TradeLicenseOrShopRegistrationNo);
        if(LicenceIssuingAuthority!=null&&!LicenceIssuingAuthority.equalsIgnoreCase("null"))form.LicenceIssuingAuthority=Base64Coder.decodeString(this.LicenceIssuingAuthority);
        if(LicenceValidityPeriod!=null&&!LicenceValidityPeriod.equalsIgnoreCase("null"))form.LicenceValidityPeriod=Base64Coder.decodeString(this.LicenceValidityPeriod);
        if(ReferenceName1!=null&&!ReferenceName1.equalsIgnoreCase("null"))form.ReferenceName1=Base64Coder.decodeString(this.ReferenceName1);
        if(ReferenceMobileNo1!=null&&!ReferenceMobileNo1.equalsIgnoreCase("null"))form.ReferenceMobileNo1=Base64Coder.decodeString(this.ReferenceMobileNo1);
        if(ReferenceName2!=null&&!ReferenceName2.equalsIgnoreCase("null"))form.ReferenceName2=Base64Coder.decodeString(this.ReferenceName2);
        if(ReferenceMobileNo2!=null&&!ReferenceMobileNo2.equalsIgnoreCase("null"))form.ReferenceMobileNo2=Base64Coder.decodeString(this.ReferenceMobileNo2);
        if(TermLoanExistingLimit!=null&&!TermLoanExistingLimit.equalsIgnoreCase("null"))form.TermLoanExistingLimit=Base64Coder.decodeString(this.TermLoanExistingLimit);
        if(TermLoanOutStandingBalanceOnDate!=null&&!TermLoanOutStandingBalanceOnDate.equalsIgnoreCase("null"))form.TermLoanOutStandingBalanceOnDate=Base64Coder.decodeString(this.TermLoanOutStandingBalanceOnDate);
        if(TermLoanSubLimitExisting!=null&&!TermLoanSubLimitExisting.equalsIgnoreCase("null"))form.TermLoanSubLimitExisting=Base64Coder.decodeString(this.TermLoanSubLimitExisting);
        if(TermLoanSubLimitProposed!=null&&!TermLoanSubLimitProposed.equalsIgnoreCase("null"))form.TermLoanSubLimitProposed=Base64Coder.decodeString(this.TermLoanSubLimitProposed);
        if(TermLoanRateOfInterestExisting!=null&&!TermLoanRateOfInterestExisting.equalsIgnoreCase("null"))form.TermLoanRateOfInterestExisting=Base64Coder.decodeString(this.TermLoanRateOfInterestExisting);
        if(TermLoanRateOfInterestProposed !=null&&!TermLoanRateOfInterestProposed .equalsIgnoreCase("null"))form.TermLoanRateOfInterestProposed =Base64Coder.decodeString(this.TermLoanRateOfInterestProposed );
        if(TermLoanPrimarySecurityExistingValue!=null&&!TermLoanPrimarySecurityExistingValue.equalsIgnoreCase("null"))form.TermLoanPrimarySecurityExistingValue=Base64Coder.decodeString(this.TermLoanPrimarySecurityExistingValue);
        if(TermLoanPrimarySecurityProposedValue!=null&&!TermLoanPrimarySecurityProposedValue.equalsIgnoreCase("null"))form.TermLoanPrimarySecurityProposedValue=Base64Coder.decodeString(this.TermLoanPrimarySecurityProposedValue);
        if(WorkingCapitalTermLoanExistingLimit!=null&&!WorkingCapitalTermLoanExistingLimit.equalsIgnoreCase("null"))form.WorkingCapitalTermLoanExistingLimit=Base64Coder.decodeString(this.WorkingCapitalTermLoanExistingLimit);
        if(WorkingCapitalTermLoanOutStandingBalanceOnDate!=null&&!WorkingCapitalTermLoanOutStandingBalanceOnDate.equalsIgnoreCase("null"))form.WorkingCapitalTermLoanOutStandingBalanceOnDate=Base64Coder.decodeString(this.WorkingCapitalTermLoanOutStandingBalanceOnDate);
        if(WorkingCapitalTermLoanSubLimitExisting!=null&&!WorkingCapitalTermLoanSubLimitExisting.equalsIgnoreCase("null"))form.WorkingCapitalTermLoanSubLimitExisting=Base64Coder.decodeString(this.WorkingCapitalTermLoanSubLimitExisting);
        if(WorkingCapitalTermLoanSubLimitProposed!=null&&!WorkingCapitalTermLoanSubLimitProposed.equalsIgnoreCase("null"))form.WorkingCapitalTermLoanSubLimitProposed=Base64Coder.decodeString(this.WorkingCapitalTermLoanSubLimitProposed);
        if(WorkingCapitalTermLoanRateOfInterestExisting!=null&&!WorkingCapitalTermLoanRateOfInterestExisting.equalsIgnoreCase("null"))form.WorkingCapitalTermLoanRateOfInterestExisting=Base64Coder.decodeString(this.WorkingCapitalTermLoanRateOfInterestExisting);
        if(WorkingCapitalTermLoanRateOfInterestProposed !=null&&!WorkingCapitalTermLoanRateOfInterestProposed .equalsIgnoreCase("null"))form.WorkingCapitalTermLoanRateOfInterestProposed =Base64Coder.decodeString(this.WorkingCapitalTermLoanRateOfInterestProposed );
        if(WorkingCapitalTermLoanPrimarySecurityExistingValue!=null&&!WorkingCapitalTermLoanPrimarySecurityExistingValue.equalsIgnoreCase("null"))form.WorkingCapitalTermLoanPrimarySecurityExistingValue=Base64Coder.decodeString(this.WorkingCapitalTermLoanPrimarySecurityExistingValue);
        if(WorkingCapitalTermLoanPrimarySecurityProposedValue!=null&&!WorkingCapitalTermLoanPrimarySecurityProposedValue.equalsIgnoreCase("null"))form.WorkingCapitalTermLoanPrimarySecurityProposedValue=Base64Coder.decodeString(this.WorkingCapitalTermLoanPrimarySecurityProposedValue);
        if(TotalExistingLimit!=null&&!TotalExistingLimit.equalsIgnoreCase("null"))form.TotalExistingLimit=Base64Coder.decodeString(this.TotalExistingLimit);
        if(TotalOutStandingBalanceOnDate!=null&&!TotalOutStandingBalanceOnDate.equalsIgnoreCase("null"))form.TotalOutStandingBalanceOnDate=Base64Coder.decodeString(this.TotalOutStandingBalanceOnDate);
        if(TotalSubLimitExisting!=null&&!TotalSubLimitExisting.equalsIgnoreCase("null"))form.TotalSubLimitExisting=Base64Coder.decodeString(this.TotalSubLimitExisting);
        if(TotalSubLimitProposed!=null&&!TotalSubLimitProposed.equalsIgnoreCase("null"))form.TotalSubLimitProposed=Base64Coder.decodeString(this.TotalSubLimitProposed);
        if(TotalRateOfInterestExisting!=null&&!TotalRateOfInterestExisting.equalsIgnoreCase("null"))form.TotalRateOfInterestExisting=Base64Coder.decodeString(this.TotalRateOfInterestExisting);
        if(TotalRateOfInterestProposed !=null&&!TotalRateOfInterestProposed .equalsIgnoreCase("null"))form.TotalRateOfInterestProposed =Base64Coder.decodeString(this.TotalRateOfInterestProposed );
        if(TotalPrimarySecurityExistingValue!=null&&!TotalPrimarySecurityExistingValue.equalsIgnoreCase("null"))form.TotalPrimarySecurityExistingValue=Base64Coder.decodeString(this.TotalPrimarySecurityExistingValue);
        if(TotalPrimarySecurityProposedValue!=null&&!TotalPrimarySecurityProposedValue.equalsIgnoreCase("null"))form.TotalPrimarySecurityProposedValue=Base64Coder.decodeString(this.TotalPrimarySecurityProposedValue);
        if(TangibleNetWorthBenchmarkValues!=null&&!TangibleNetWorthBenchmarkValues.equalsIgnoreCase("null"))form.TangibleNetWorthBenchmarkValues=Base64Coder.decodeString(this.TangibleNetWorthBenchmarkValues);
        if(TangibleNetWorthLastYear1!=null&&!TangibleNetWorthLastYear1.equalsIgnoreCase("null"))form.TangibleNetWorthLastYear1=Base64Coder.decodeString(this.TangibleNetWorthLastYear1);
        if(TangibleNetWorthLastYear2!=null&&!TangibleNetWorthLastYear2.equalsIgnoreCase("null"))form.TangibleNetWorthLastYear2=Base64Coder.decodeString(this.TangibleNetWorthLastYear2);
        if(TangibleNetWorthCurrentYear!=null&&!TangibleNetWorthCurrentYear.equalsIgnoreCase("null"))form.TangibleNetWorthCurrentYear=Base64Coder.decodeString(this.TangibleNetWorthCurrentYear);
        if(TangibleNetWorthProjectedNextYear1!=null&&!TangibleNetWorthProjectedNextYear1.equalsIgnoreCase("null"))form.TangibleNetWorthProjectedNextYear1=Base64Coder.decodeString(this.TangibleNetWorthProjectedNextYear1);
        if(TangibleNetWorthProjectedNextYear2!=null&&!TangibleNetWorthProjectedNextYear2.equalsIgnoreCase("null"))form.TangibleNetWorthProjectedNextYear2=Base64Coder.decodeString(this.TangibleNetWorthProjectedNextYear2);
        if(TangibleNetWorthProjectedNextYear3!=null&&!TangibleNetWorthProjectedNextYear3.equalsIgnoreCase("null"))form.TangibleNetWorthProjectedNextYear3=Base64Coder.decodeString(this.TangibleNetWorthProjectedNextYear3);
        if(TermLiabilitiesBenchmarkValues!=null&&!TermLiabilitiesBenchmarkValues.equalsIgnoreCase("null"))form.TermLiabilitiesBenchmarkValues=Base64Coder.decodeString(this.TermLiabilitiesBenchmarkValues);
        if(TermLiabilitiesLastYear1!=null&&!TermLiabilitiesLastYear1.equalsIgnoreCase("null"))form.TermLiabilitiesLastYear1=Base64Coder.decodeString(this.TermLiabilitiesLastYear1);
        if(TermLiabilitiesLastYear2!=null&&!TermLiabilitiesLastYear2.equalsIgnoreCase("null"))form.TermLiabilitiesLastYear2=Base64Coder.decodeString(this.TermLiabilitiesLastYear2);
        if(TermLiabilitiesCurrentYear!=null&&!TermLiabilitiesCurrentYear.equalsIgnoreCase("null"))form.TermLiabilitiesCurrentYear=Base64Coder.decodeString(this.TermLiabilitiesCurrentYear);
        if(TermLiabilitiesProjectedNextYear1!=null&&!TermLiabilitiesProjectedNextYear1.equalsIgnoreCase("null"))form.TermLiabilitiesProjectedNextYear1=Base64Coder.decodeString(this.TermLiabilitiesProjectedNextYear1);
        if(TermLiabilitiesProjectedNextYear2!=null&&!TermLiabilitiesProjectedNextYear2.equalsIgnoreCase("null"))form.TermLiabilitiesProjectedNextYear2=Base64Coder.decodeString(this.TermLiabilitiesProjectedNextYear2);
        if(TermLiabilitiesProjectedNextYear3!=null&&!TermLiabilitiesProjectedNextYear3.equalsIgnoreCase("null"))form.TermLiabilitiesProjectedNextYear3=Base64Coder.decodeString(this.TermLiabilitiesProjectedNextYear3);
        if(NetBlockBenchmarkValues!=null&&!NetBlockBenchmarkValues.equalsIgnoreCase("null"))form.NetBlockBenchmarkValues=Base64Coder.decodeString(this.NetBlockBenchmarkValues);
        if(NetBlockLastYear1!=null&&!NetBlockLastYear1.equalsIgnoreCase("null"))form.NetBlockLastYear1=Base64Coder.decodeString(this.NetBlockLastYear1);
        if(NetBlockLastYear2!=null&&!NetBlockLastYear2.equalsIgnoreCase("null"))form.NetBlockLastYear2=Base64Coder.decodeString(this.NetBlockLastYear2);
        if(NetBlockCurrentYear!=null&&!NetBlockCurrentYear.equalsIgnoreCase("null"))form.NetBlockCurrentYear=Base64Coder.decodeString(this.NetBlockCurrentYear);
        if(NetBlockProjectedNextYear1!=null&&!NetBlockProjectedNextYear1.equalsIgnoreCase("null"))form.NetBlockProjectedNextYear1=Base64Coder.decodeString(this.NetBlockProjectedNextYear1);
        if(NetBlockProjectedNextYear2!=null&&!NetBlockProjectedNextYear2.equalsIgnoreCase("null"))form.NetBlockProjectedNextYear2=Base64Coder.decodeString(this.NetBlockProjectedNextYear2);
        if(NetBlockProjectedNextYear3!=null&&!NetBlockProjectedNextYear3.equalsIgnoreCase("null"))form.NetBlockProjectedNextYear3=Base64Coder.decodeString(this.NetBlockProjectedNextYear3);
        if(NonCurrentAssetBenchmarkValues!=null&&!NonCurrentAssetBenchmarkValues.equalsIgnoreCase("null"))form.NonCurrentAssetBenchmarkValues=Base64Coder.decodeString(this.NonCurrentAssetBenchmarkValues);
        if(NonCurrentAssetLastYear1!=null&&!NonCurrentAssetLastYear1.equalsIgnoreCase("null"))form.NonCurrentAssetLastYear1=Base64Coder.decodeString(this.NonCurrentAssetLastYear1);
        if(NonCurrentAssetLastYear2!=null&&!NonCurrentAssetLastYear2.equalsIgnoreCase("null"))form.NonCurrentAssetLastYear2=Base64Coder.decodeString(this.NonCurrentAssetLastYear2);
        if(NonCurrentAssetCurrentYear!=null&&!NonCurrentAssetCurrentYear.equalsIgnoreCase("null"))form.NonCurrentAssetCurrentYear=Base64Coder.decodeString(this.NonCurrentAssetCurrentYear);
        if(NonCurrentAssetProjectedNextYear1!=null&&!NonCurrentAssetProjectedNextYear1.equalsIgnoreCase("null"))form.NonCurrentAssetProjectedNextYear1=Base64Coder.decodeString(this.NonCurrentAssetProjectedNextYear1);
        if(NonCurrentAssetProjectedNextYear2!=null&&!NonCurrentAssetProjectedNextYear2.equalsIgnoreCase("null"))form.NonCurrentAssetProjectedNextYear2=Base64Coder.decodeString(this.NonCurrentAssetProjectedNextYear2);
        if(NonCurrentAssetProjectedNextYear3!=null&&!NonCurrentAssetProjectedNextYear3.equalsIgnoreCase("null"))form.NonCurrentAssetProjectedNextYear3=Base64Coder.decodeString(this.NonCurrentAssetProjectedNextYear3);
        if(CurrentAssetBenchmarkValues!=null&&!CurrentAssetBenchmarkValues.equalsIgnoreCase("null"))form.CurrentAssetBenchmarkValues=Base64Coder.decodeString(this.CurrentAssetBenchmarkValues);
        if(CurrentAssetLastYear1!=null&&!CurrentAssetLastYear1.equalsIgnoreCase("null"))form.CurrentAssetLastYear1=Base64Coder.decodeString(this.CurrentAssetLastYear1);
        if(CurrentAssetLastYear2!=null&&!CurrentAssetLastYear2.equalsIgnoreCase("null"))form.CurrentAssetLastYear2=Base64Coder.decodeString(this.CurrentAssetLastYear2);
        if(CurrentAssetCurrentYear!=null&&!CurrentAssetCurrentYear.equalsIgnoreCase("null"))form.CurrentAssetCurrentYear=Base64Coder.decodeString(this.CurrentAssetCurrentYear);
        if(CurrentAssetProjectedNextYear1!=null&&!CurrentAssetProjectedNextYear1.equalsIgnoreCase("null"))form.CurrentAssetProjectedNextYear1=Base64Coder.decodeString(this.CurrentAssetProjectedNextYear1);
        if(CurrentAssetProjectedNextYear2!=null&&!CurrentAssetProjectedNextYear2.equalsIgnoreCase("null"))form.CurrentAssetProjectedNextYear2=Base64Coder.decodeString(this.CurrentAssetProjectedNextYear2);
        if(CurrentAssetProjectedNextYear3!=null&&!CurrentAssetProjectedNextYear3.equalsIgnoreCase("null"))form.CurrentAssetProjectedNextYear3=Base64Coder.decodeString(this.CurrentAssetProjectedNextYear3);
        if(CurrentLiabilitiesBenchmarkValues!=null&&!CurrentLiabilitiesBenchmarkValues.equalsIgnoreCase("null"))form.CurrentLiabilitiesBenchmarkValues=Base64Coder.decodeString(this.CurrentLiabilitiesBenchmarkValues);
        if(CurrentLiabilitiesLastYear1!=null&&!CurrentLiabilitiesLastYear1.equalsIgnoreCase("null"))form.CurrentLiabilitiesLastYear1=Base64Coder.decodeString(this.CurrentLiabilitiesLastYear1);
        if(CurrentLiabilitiesLastYear2!=null&&!CurrentLiabilitiesLastYear2.equalsIgnoreCase("null"))form.CurrentLiabilitiesLastYear2=Base64Coder.decodeString(this.CurrentLiabilitiesLastYear2);
        if(CurrentLiabilitiesCurrentYear!=null&&!CurrentLiabilitiesCurrentYear.equalsIgnoreCase("null"))form.CurrentLiabilitiesCurrentYear=Base64Coder.decodeString(this.CurrentLiabilitiesCurrentYear);
        if(CurrentLiabilitiesProjectedNextYear1!=null&&!CurrentLiabilitiesProjectedNextYear1.equalsIgnoreCase("null"))form.CurrentLiabilitiesProjectedNextYear1=Base64Coder.decodeString(this.CurrentLiabilitiesProjectedNextYear1);
        if(CurrentLiabilitiesProjectedNextYear2!=null&&!CurrentLiabilitiesProjectedNextYear2.equalsIgnoreCase("null"))form.CurrentLiabilitiesProjectedNextYear2=Base64Coder.decodeString(this.CurrentLiabilitiesProjectedNextYear2);
        if(CurrentLiabilitiesProjectedNextYear3!=null&&!CurrentLiabilitiesProjectedNextYear3.equalsIgnoreCase("null"))form.CurrentLiabilitiesProjectedNextYear3=Base64Coder.decodeString(this.CurrentLiabilitiesProjectedNextYear3);
        if(NetWorkingCapitalBenchmarkValues!=null&&!NetWorkingCapitalBenchmarkValues.equalsIgnoreCase("null"))form.NetWorkingCapitalBenchmarkValues=Base64Coder.decodeString(this.NetWorkingCapitalBenchmarkValues);
        if(NetWorkingCapitalLastYear1!=null&&!NetWorkingCapitalLastYear1.equalsIgnoreCase("null"))form.NetWorkingCapitalLastYear1=Base64Coder.decodeString(this.NetWorkingCapitalLastYear1);
        if(NetWorkingCapitalLastYear2!=null&&!NetWorkingCapitalLastYear2.equalsIgnoreCase("null"))form.NetWorkingCapitalLastYear2=Base64Coder.decodeString(this.NetWorkingCapitalLastYear2);
        if(NetWorkingCapitalCurrentYear!=null&&!NetWorkingCapitalCurrentYear.equalsIgnoreCase("null"))form.NetWorkingCapitalCurrentYear=Base64Coder.decodeString(this.NetWorkingCapitalCurrentYear);
        if(NetWorkingCapitalProjectedNextYear1!=null&&!NetWorkingCapitalProjectedNextYear1.equalsIgnoreCase("null"))form.NetWorkingCapitalProjectedNextYear1=Base64Coder.decodeString(this.NetWorkingCapitalProjectedNextYear1);
        if(NetWorkingCapitalProjectedNextYear2!=null&&!NetWorkingCapitalProjectedNextYear2.equalsIgnoreCase("null"))form.NetWorkingCapitalProjectedNextYear2=Base64Coder.decodeString(this.NetWorkingCapitalProjectedNextYear2);
        if(NetWorkingCapitalProjectedNextYear3!=null&&!NetWorkingCapitalProjectedNextYear3.equalsIgnoreCase("null"))form.NetWorkingCapitalProjectedNextYear3=Base64Coder.decodeString(this.NetWorkingCapitalProjectedNextYear3);
        if(NetSalesBenchmarkValues!=null&&!NetSalesBenchmarkValues.equalsIgnoreCase("null"))form.NetSalesBenchmarkValues=Base64Coder.decodeString(this.NetSalesBenchmarkValues);
        if(NetSalesLastYear1!=null&&!NetSalesLastYear1.equalsIgnoreCase("null"))form.NetSalesLastYear1=Base64Coder.decodeString(this.NetSalesLastYear1);
        if(NetSalesLastYear2!=null&&!NetSalesLastYear2.equalsIgnoreCase("null"))form.NetSalesLastYear2=Base64Coder.decodeString(this.NetSalesLastYear2);
        if(NetSalesCurrentYear!=null&&!NetSalesCurrentYear.equalsIgnoreCase("null"))form.NetSalesCurrentYear=Base64Coder.decodeString(this.NetSalesCurrentYear);
        if(NetSalesProjectedNextYear1!=null&&!NetSalesProjectedNextYear1.equalsIgnoreCase("null"))form.NetSalesProjectedNextYear1=Base64Coder.decodeString(this.NetSalesProjectedNextYear1);
        if(NetSalesProjectedNextYear2!=null&&!NetSalesProjectedNextYear2.equalsIgnoreCase("null"))form.NetSalesProjectedNextYear2=Base64Coder.decodeString(this.NetSalesProjectedNextYear2);
        if(NetSalesProjectedNextYear3!=null&&!NetSalesProjectedNextYear3.equalsIgnoreCase("null"))form.NetSalesProjectedNextYear3=Base64Coder.decodeString(this.NetSalesProjectedNextYear3);
        if(ProfitAfterTaxBenchmarkValues!=null&&!ProfitAfterTaxBenchmarkValues.equalsIgnoreCase("null"))form.ProfitAfterTaxBenchmarkValues=Base64Coder.decodeString(this.ProfitAfterTaxBenchmarkValues);
        if(ProfitAfterTaxLastYear1!=null&&!ProfitAfterTaxLastYear1.equalsIgnoreCase("null"))form.ProfitAfterTaxLastYear1=Base64Coder.decodeString(this.ProfitAfterTaxLastYear1);
        if(ProfitAfterTaxLastYear2!=null&&!ProfitAfterTaxLastYear2.equalsIgnoreCase("null"))form.ProfitAfterTaxLastYear2=Base64Coder.decodeString(this.ProfitAfterTaxLastYear2);
        if(ProfitAfterTaxCurrentYear!=null&&!ProfitAfterTaxCurrentYear.equalsIgnoreCase("null"))form.ProfitAfterTaxCurrentYear=Base64Coder.decodeString(this.ProfitAfterTaxCurrentYear);
        if(ProfitAfterTaxProjectedNextYear1!=null&&!ProfitAfterTaxProjectedNextYear1.equalsIgnoreCase("null"))form.ProfitAfterTaxProjectedNextYear1=Base64Coder.decodeString(this.ProfitAfterTaxProjectedNextYear1);
        if(ProfitAfterTaxProjectedNextYear2!=null&&!ProfitAfterTaxProjectedNextYear2.equalsIgnoreCase("null"))form.ProfitAfterTaxProjectedNextYear2=Base64Coder.decodeString(this.ProfitAfterTaxProjectedNextYear2);
        if(ProfitAfterTaxProjectedNextYear3!=null&&!ProfitAfterTaxProjectedNextYear3.equalsIgnoreCase("null"))form.ProfitAfterTaxProjectedNextYear3=Base64Coder.decodeString(this.ProfitAfterTaxProjectedNextYear3);
        if(CashGenerationBenchmarkValues!=null&&!CashGenerationBenchmarkValues.equalsIgnoreCase("null"))form.CashGenerationBenchmarkValues=Base64Coder.decodeString(this.CashGenerationBenchmarkValues);
        if(CashGenerationLastYear1!=null&&!CashGenerationLastYear1.equalsIgnoreCase("null"))form.CashGenerationLastYear1=Base64Coder.decodeString(this.CashGenerationLastYear1);
        if(CashGenerationLastYear2!=null&&!CashGenerationLastYear2.equalsIgnoreCase("null"))form.CashGenerationLastYear2=Base64Coder.decodeString(this.CashGenerationLastYear2);
        if(CashGenerationCurrentYear!=null&&!CashGenerationCurrentYear.equalsIgnoreCase("null"))form.CashGenerationCurrentYear=Base64Coder.decodeString(this.CashGenerationCurrentYear);
        if(CashGenerationProjectedNextYear1!=null&&!CashGenerationProjectedNextYear1.equalsIgnoreCase("null"))form.CashGenerationProjectedNextYear1=Base64Coder.decodeString(this.CashGenerationProjectedNextYear1);
        if(CashGenerationProjectedNextYear2!=null&&!CashGenerationProjectedNextYear2.equalsIgnoreCase("null"))form.CashGenerationProjectedNextYear2=Base64Coder.decodeString(this.CashGenerationProjectedNextYear2);
        if(CashGenerationProjectedNextYear3!=null&&!CashGenerationProjectedNextYear3.equalsIgnoreCase("null"))form.CashGenerationProjectedNextYear3=Base64Coder.decodeString(this.CashGenerationProjectedNextYear3);
        if(TotalOutstandingLiabilitiesLastYear1!=null&&!TotalOutstandingLiabilitiesLastYear1.equalsIgnoreCase("null"))form.TotalOutstandingLiabilitiesLastYear1=Base64Coder.decodeString(this.TotalOutstandingLiabilitiesLastYear1);
        if(TotalOutstandingLiabilitiesLastYear2!=null&&!TotalOutstandingLiabilitiesLastYear2.equalsIgnoreCase("null"))form.TotalOutstandingLiabilitiesLastYear2=Base64Coder.decodeString(this.TotalOutstandingLiabilitiesLastYear2);
        if(TotalOutstandingLiabilitiesCurrentYear!=null&&!TotalOutstandingLiabilitiesCurrentYear.equalsIgnoreCase("null"))form.TotalOutstandingLiabilitiesCurrentYear=Base64Coder.decodeString(this.TotalOutstandingLiabilitiesCurrentYear);
        if(TotalOutstandingLiabilitiesProjectedNextYear1!=null&&!TotalOutstandingLiabilitiesProjectedNextYear1.equalsIgnoreCase("null"))form.TotalOutstandingLiabilitiesProjectedNextYear1=Base64Coder.decodeString(this.TotalOutstandingLiabilitiesProjectedNextYear1);
        if(TotalOutstandingLiabilitiesProjectedNextYear2!=null&&!TotalOutstandingLiabilitiesProjectedNextYear2.equalsIgnoreCase("null"))form.TotalOutstandingLiabilitiesProjectedNextYear2=Base64Coder.decodeString(this.TotalOutstandingLiabilitiesProjectedNextYear2);
        if(TotalOutstandingLiabilitiesProjectedNextYear3!=null&&!TotalOutstandingLiabilitiesProjectedNextYear3.equalsIgnoreCase("null"))form.TotalOutstandingLiabilitiesProjectedNextYear3=Base64Coder.decodeString(this.TotalOutstandingLiabilitiesProjectedNextYear3);
        if(CurrentRatioBenchmarkValues!=null&&!CurrentRatioBenchmarkValues.equalsIgnoreCase("null"))form.CurrentRatioBenchmarkValues=Base64Coder.decodeString(this.CurrentRatioBenchmarkValues);
        if(CurrentRatioLastYear1!=null&&!CurrentRatioLastYear1.equalsIgnoreCase("null"))form.CurrentRatioLastYear1=Base64Coder.decodeString(this.CurrentRatioLastYear1);
        if(CurrentRatioLastYear2!=null&&!CurrentRatioLastYear2.equalsIgnoreCase("null"))form.CurrentRatioLastYear2=Base64Coder.decodeString(this.CurrentRatioLastYear2);
        if(CurrentRatioCurrentYear!=null&&!CurrentRatioCurrentYear.equalsIgnoreCase("null"))form.CurrentRatioCurrentYear=Base64Coder.decodeString(this.CurrentRatioCurrentYear);
        if(CurrentRatioProjectedNextYear1!=null&&!CurrentRatioProjectedNextYear1.equalsIgnoreCase("null"))form.CurrentRatioProjectedNextYear1=Base64Coder.decodeString(this.CurrentRatioProjectedNextYear1);
        if(CurrentRatioProjectedNextYear2!=null&&!CurrentRatioProjectedNextYear2.equalsIgnoreCase("null"))form.CurrentRatioProjectedNextYear2=Base64Coder.decodeString(this.CurrentRatioProjectedNextYear2);
        if(CurrentRatioProjectedNextYear3!=null&&!CurrentRatioProjectedNextYear3.equalsIgnoreCase("null"))form.CurrentRatioProjectedNextYear3=Base64Coder.decodeString(this.CurrentRatioProjectedNextYear3);
        if(TOLorTNW_BenchmarkValues!=null&&!TOLorTNW_BenchmarkValues.equalsIgnoreCase("null"))form.TOLorTNW_BenchmarkValues=Base64Coder.decodeString(this.TOLorTNW_BenchmarkValues);
        if(TOLorTNW_LastYear1!=null&&!TOLorTNW_LastYear1.equalsIgnoreCase("null"))form.TOLorTNW_LastYear1=Base64Coder.decodeString(this.TOLorTNW_LastYear1);
        if(TOLorTNW_LastYear2!=null&&!TOLorTNW_LastYear2.equalsIgnoreCase("null"))form.TOLorTNW_LastYear2=Base64Coder.decodeString(this.TOLorTNW_LastYear2);
        if(TOLorTNW_CurrentYear!=null&&!TOLorTNW_CurrentYear.equalsIgnoreCase("null"))form.TOLorTNW_CurrentYear=Base64Coder.decodeString(this.TOLorTNW_CurrentYear);
        if(TOLorTNW_ProjectedNextYear1!=null&&!TOLorTNW_ProjectedNextYear1.equalsIgnoreCase("null"))form.TOLorTNW_ProjectedNextYear1=Base64Coder.decodeString(this.TOLorTNW_ProjectedNextYear1);
        if(TOLorTNW_ProjectedNextYear2!=null&&!TOLorTNW_ProjectedNextYear2.equalsIgnoreCase("null"))form.TOLorTNW_ProjectedNextYear2=Base64Coder.decodeString(this.TOLorTNW_ProjectedNextYear2);
        if(TOLorTNW_ProjectedNextYear3!=null&&!TOLorTNW_ProjectedNextYear3.equalsIgnoreCase("null"))form.TOLorTNW_ProjectedNextYear3=Base64Coder.decodeString(this.TOLorTNW_ProjectedNextYear3);
        if(FixedAssetCoverageRatioBenchmarkValues!=null&&!FixedAssetCoverageRatioBenchmarkValues.equalsIgnoreCase("null"))form.FixedAssetCoverageRatioBenchmarkValues=Base64Coder.decodeString(this.FixedAssetCoverageRatioBenchmarkValues);
        if(FixedAssetCoverageRatioLastYear1!=null&&!FixedAssetCoverageRatioLastYear1.equalsIgnoreCase("null"))form.FixedAssetCoverageRatioLastYear1=Base64Coder.decodeString(this.FixedAssetCoverageRatioLastYear1);
        if(FixedAssetCoverageRatioLastYear2!=null&&!FixedAssetCoverageRatioLastYear2.equalsIgnoreCase("null"))form.FixedAssetCoverageRatioLastYear2=Base64Coder.decodeString(this.FixedAssetCoverageRatioLastYear2);
        if(FixedAssetCoverageRatioCurrentYear!=null&&!FixedAssetCoverageRatioCurrentYear.equalsIgnoreCase("null"))form.FixedAssetCoverageRatioCurrentYear=Base64Coder.decodeString(this.FixedAssetCoverageRatioCurrentYear);
        if(FixedAssetCoverageRatioProjectedNextYear1!=null&&!FixedAssetCoverageRatioProjectedNextYear1.equalsIgnoreCase("null"))form.FixedAssetCoverageRatioProjectedNextYear1=Base64Coder.decodeString(this.FixedAssetCoverageRatioProjectedNextYear1);
        if(FixedAssetCoverageRatioProjectedNextYear2!=null&&!FixedAssetCoverageRatioProjectedNextYear2.equalsIgnoreCase("null"))form.FixedAssetCoverageRatioProjectedNextYear2=Base64Coder.decodeString(this.FixedAssetCoverageRatioProjectedNextYear2);
        if(FixedAssetCoverageRatioProjectedNextYear3!=null&&!FixedAssetCoverageRatioProjectedNextYear3.equalsIgnoreCase("null"))form.FixedAssetCoverageRatioProjectedNextYear3=Base64Coder.decodeString(this.FixedAssetCoverageRatioProjectedNextYear3);
        if(CommentOnFinancialParametersBenchmarkValues!=null&&!CommentOnFinancialParametersBenchmarkValues.equalsIgnoreCase("null"))form.CommentOnFinancialParametersBenchmarkValues=Base64Coder.decodeString(this.CommentOnFinancialParametersBenchmarkValues);
        if(CommentOnFinancialParametersLastYear1!=null&&!CommentOnFinancialParametersLastYear1.equalsIgnoreCase("null"))form.CommentOnFinancialParametersLastYear1=Base64Coder.decodeString(this.CommentOnFinancialParametersLastYear1);
        if(CommentOnFinancialParametersLastYear2!=null&&!CommentOnFinancialParametersLastYear2.equalsIgnoreCase("null"))form.CommentOnFinancialParametersLastYear2=Base64Coder.decodeString(this.CommentOnFinancialParametersLastYear2);
        if(CommentOnFinancialParametersCurrentYear!=null&&!CommentOnFinancialParametersCurrentYear.equalsIgnoreCase("null"))form.CommentOnFinancialParametersCurrentYear=Base64Coder.decodeString(this.CommentOnFinancialParametersCurrentYear);
        if(CommentOnFinancialParametersProjectedNextYear1!=null&&!CommentOnFinancialParametersProjectedNextYear1.equalsIgnoreCase("null"))form.CommentOnFinancialParametersProjectedNextYear1=Base64Coder.decodeString(this.CommentOnFinancialParametersProjectedNextYear1);
        if(CommentOnFinancialParametersProjectedNextYear2!=null&&!CommentOnFinancialParametersProjectedNextYear2.equalsIgnoreCase("null"))form.CommentOnFinancialParametersProjectedNextYear2=Base64Coder.decodeString(this.CommentOnFinancialParametersProjectedNextYear2);
        if(CommentOnFinancialParametersProjectedNextYear3!=null&&!CommentOnFinancialParametersProjectedNextYear3.equalsIgnoreCase("null"))form.CommentOnFinancialParametersProjectedNextYear3=Base64Coder.decodeString(this.CommentOnFinancialParametersProjectedNextYear3);
        if(CostOfLandAndBuilding!=null&&!CostOfLandAndBuilding.equalsIgnoreCase("null"))form.CostOfLandAndBuilding=Base64Coder.decodeString(this.CostOfLandAndBuilding);
        if(CostOfPlantAndMachinery!=null&&!CostOfPlantAndMachinery.equalsIgnoreCase("null"))form.CostOfPlantAndMachinery=Base64Coder.decodeString(this.CostOfPlantAndMachinery);
        if(CostOfOtherFixedAssets!=null&&!CostOfOtherFixedAssets.equalsIgnoreCase("null"))form.CostOfOtherFixedAssets=Base64Coder.decodeString(this.CostOfOtherFixedAssets);
        if(MarginMoneyOfWorkingCapital!=null&&!MarginMoneyOfWorkingCapital.equalsIgnoreCase("null"))form.MarginMoneyOfWorkingCapital=Base64Coder.decodeString(this.MarginMoneyOfWorkingCapital);
        if(ProvisionForContingencies!=null&&!ProvisionForContingencies.equalsIgnoreCase("null"))form.ProvisionForContingencies=Base64Coder.decodeString(this.ProvisionForContingencies);
        if(PreoperativeExpenses!=null&&!PreoperativeExpenses.equalsIgnoreCase("null"))form.PreoperativeExpenses=Base64Coder.decodeString(this.PreoperativeExpenses);
        if(TotalCostOfProject!=null&&!TotalCostOfProject.equalsIgnoreCase("null"))form.TotalCostOfProject=Base64Coder.decodeString(this.TotalCostOfProject);
        if(PromotersCapital!=null&&!PromotersCapital.equalsIgnoreCase("null"))form.PromotersCapital=Base64Coder.decodeString(this.PromotersCapital);
        if(PromotersTermLoan!=null&&!PromotersTermLoan.equalsIgnoreCase("null"))form.PromotersTermLoan=Base64Coder.decodeString(this.PromotersTermLoan);
        if(TotalMeansOfFinance!=null&&!TotalMeansOfFinance.equalsIgnoreCase("null"))form.TotalMeansOfFinance=Base64Coder.decodeString(this.TotalMeansOfFinance);
        if(RepaymentAverageDSCR!=null&&!RepaymentAverageDSCR.equalsIgnoreCase("null"))form.RepaymentAverageDSCR=Base64Coder.decodeString(this.RepaymentAverageDSCR);
        if(RepaymentPeriod!=null&&!RepaymentPeriod.equalsIgnoreCase("null"))form.RepaymentPeriod=Base64Coder.decodeString(this.RepaymentPeriod);
        if(NetProfit_Projected_FY1!=null&&!NetProfit_Projected_FY1.equalsIgnoreCase("null"))form.NetProfit_Projected_FY1=Base64Coder.decodeString(this.NetProfit_Projected_FY1);
        if(NetProfit_Projected_FY2!=null&&!NetProfit_Projected_FY2.equalsIgnoreCase("null"))form.NetProfit_Projected_FY2=Base64Coder.decodeString(this.NetProfit_Projected_FY2);
        if(NetProfit_Projected_FY3!=null&&!NetProfit_Projected_FY3.equalsIgnoreCase("null"))form.NetProfit_Projected_FY3=Base64Coder.decodeString(this.NetProfit_Projected_FY3);
        if(NetProfit_Projected_FY4!=null&&!NetProfit_Projected_FY4.equalsIgnoreCase("null"))form.NetProfit_Projected_FY4=Base64Coder.decodeString(this.NetProfit_Projected_FY4);
        if(NetProfit_Projected_FY5!=null&&!NetProfit_Projected_FY5.equalsIgnoreCase("null"))form.NetProfit_Projected_FY5=Base64Coder.decodeString(this.NetProfit_Projected_FY5);
        if(InterestOnTermLoan_Projected_FY1!=null&&!InterestOnTermLoan_Projected_FY1.equalsIgnoreCase("null"))form.InterestOnTermLoan_Projected_FY1=Base64Coder.decodeString(this.InterestOnTermLoan_Projected_FY1);
        if(InterestOnTermLoan_Projected_FY2!=null&&!InterestOnTermLoan_Projected_FY2.equalsIgnoreCase("null"))form.InterestOnTermLoan_Projected_FY2=Base64Coder.decodeString(this.InterestOnTermLoan_Projected_FY2);
        if(InterestOnTermLoan_Projected_FY3!=null&&!InterestOnTermLoan_Projected_FY3.equalsIgnoreCase("null"))form.InterestOnTermLoan_Projected_FY3=Base64Coder.decodeString(this.InterestOnTermLoan_Projected_FY3);
        if(InterestOnTermLoan_Projected_FY4!=null&&!InterestOnTermLoan_Projected_FY4.equalsIgnoreCase("null"))form.InterestOnTermLoan_Projected_FY4=Base64Coder.decodeString(this.InterestOnTermLoan_Projected_FY4);
        if(InterestOnTermLoan_Projected_FY5!=null&&!InterestOnTermLoan_Projected_FY5.equalsIgnoreCase("null"))form.InterestOnTermLoan_Projected_FY5=Base64Coder.decodeString(this.InterestOnTermLoan_Projected_FY5);
        if(DepreciationAndPreoperative_Projected_FY1!=null&&!DepreciationAndPreoperative_Projected_FY1.equalsIgnoreCase("null"))form.DepreciationAndPreoperative_Projected_FY1=Base64Coder.decodeString(this.DepreciationAndPreoperative_Projected_FY1);
        if(DepreciationAndPreoperative_Projected_FY2!=null&&!DepreciationAndPreoperative_Projected_FY2.equalsIgnoreCase("null"))form.DepreciationAndPreoperative_Projected_FY2=Base64Coder.decodeString(this.DepreciationAndPreoperative_Projected_FY2);
        if(DepreciationAndPreoperative_Projected_FY3!=null&&!DepreciationAndPreoperative_Projected_FY3.equalsIgnoreCase("null"))form.DepreciationAndPreoperative_Projected_FY3=Base64Coder.decodeString(this.DepreciationAndPreoperative_Projected_FY3);
        if(DepreciationAndPreoperative_Projected_FY4!=null&&!DepreciationAndPreoperative_Projected_FY4.equalsIgnoreCase("null"))form.DepreciationAndPreoperative_Projected_FY4=Base64Coder.decodeString(this.DepreciationAndPreoperative_Projected_FY4);
        if(DepreciationAndPreoperative_Projected_FY5!=null&&!DepreciationAndPreoperative_Projected_FY5.equalsIgnoreCase("null"))form.DepreciationAndPreoperative_Projected_FY5=Base64Coder.decodeString(this.DepreciationAndPreoperative_Projected_FY5);
        if(Total_A_Projected_FY1!=null&&!Total_A_Projected_FY1.equalsIgnoreCase("null"))form.Total_A_Projected_FY1=Base64Coder.decodeString(this.Total_A_Projected_FY1);
        if(Total_A_Projected_FY2!=null&&!Total_A_Projected_FY2.equalsIgnoreCase("null"))form.Total_A_Projected_FY2=Base64Coder.decodeString(this.Total_A_Projected_FY2);
        if(Total_A_Projected_FY3!=null&&!Total_A_Projected_FY3.equalsIgnoreCase("null"))form.Total_A_Projected_FY3=Base64Coder.decodeString(this.Total_A_Projected_FY3);
        if(Total_A_Projected_FY4!=null&&!Total_A_Projected_FY4.equalsIgnoreCase("null"))form.Total_A_Projected_FY4=Base64Coder.decodeString(this.Total_A_Projected_FY4);
        if(Total_A_Projected_FY5!=null&&!Total_A_Projected_FY5.equalsIgnoreCase("null"))form.Total_A_Projected_FY5=Base64Coder.decodeString(this.Total_A_Projected_FY5);
        if(PaymentTowardsPrincipal_Projected_FY1!=null&&!PaymentTowardsPrincipal_Projected_FY1.equalsIgnoreCase("null"))form.PaymentTowardsPrincipal_Projected_FY1=Base64Coder.decodeString(this.PaymentTowardsPrincipal_Projected_FY1);
        if(PaymentTowardsPrincipal_Projected_FY2!=null&&!PaymentTowardsPrincipal_Projected_FY2.equalsIgnoreCase("null"))form.PaymentTowardsPrincipal_Projected_FY2=Base64Coder.decodeString(this.PaymentTowardsPrincipal_Projected_FY2);
        if(PaymentTowardsPrincipal_Projected_FY3!=null&&!PaymentTowardsPrincipal_Projected_FY3.equalsIgnoreCase("null"))form.PaymentTowardsPrincipal_Projected_FY3=Base64Coder.decodeString(this.PaymentTowardsPrincipal_Projected_FY3);
        if(PaymentTowardsPrincipal_Projected_FY4!=null&&!PaymentTowardsPrincipal_Projected_FY4.equalsIgnoreCase("null"))form.PaymentTowardsPrincipal_Projected_FY4=Base64Coder.decodeString(this.PaymentTowardsPrincipal_Projected_FY4);
        if(PaymentTowardsPrincipal_Projected_FY5!=null&&!PaymentTowardsPrincipal_Projected_FY5.equalsIgnoreCase("null"))form.PaymentTowardsPrincipal_Projected_FY5=Base64Coder.decodeString(this.PaymentTowardsPrincipal_Projected_FY5);
        if(PaymentTowardsInterest_Projected_FY1!=null&&!PaymentTowardsInterest_Projected_FY1.equalsIgnoreCase("null"))form.PaymentTowardsInterest_Projected_FY1=Base64Coder.decodeString(this.PaymentTowardsInterest_Projected_FY1);
        if(PaymentTowardsInterest_Projected_FY2!=null&&!PaymentTowardsInterest_Projected_FY2.equalsIgnoreCase("null"))form.PaymentTowardsInterest_Projected_FY2=Base64Coder.decodeString(this.PaymentTowardsInterest_Projected_FY2);
        if(PaymentTowardsInterest_Projected_FY3!=null&&!PaymentTowardsInterest_Projected_FY3.equalsIgnoreCase("null"))form.PaymentTowardsInterest_Projected_FY3=Base64Coder.decodeString(this.PaymentTowardsInterest_Projected_FY3);
        if(PaymentTowardsInterest_Projected_FY4!=null&&!PaymentTowardsInterest_Projected_FY4.equalsIgnoreCase("null"))form.PaymentTowardsInterest_Projected_FY4=Base64Coder.decodeString(this.PaymentTowardsInterest_Projected_FY4);
        if(PaymentTowardsInterest_Projected_FY5!=null&&!PaymentTowardsInterest_Projected_FY5.equalsIgnoreCase("null"))form.PaymentTowardsInterest_Projected_FY5=Base64Coder.decodeString(this.PaymentTowardsInterest_Projected_FY5);
        if(Total_B_Projected_FY1!=null&&!Total_B_Projected_FY1.equalsIgnoreCase("null"))form.Total_B_Projected_FY1=Base64Coder.decodeString(this.Total_B_Projected_FY1);
        if(Total_B_Projected_FY2!=null&&!Total_B_Projected_FY2.equalsIgnoreCase("null"))form.Total_B_Projected_FY2=Base64Coder.decodeString(this.Total_B_Projected_FY2);
        if(Total_B_Projected_FY3!=null&&!Total_B_Projected_FY3.equalsIgnoreCase("null"))form.Total_B_Projected_FY3=Base64Coder.decodeString(this.Total_B_Projected_FY3);
        if(Total_B_Projected_FY4!=null&&!Total_B_Projected_FY4.equalsIgnoreCase("null"))form.Total_B_Projected_FY4=Base64Coder.decodeString(this.Total_B_Projected_FY4);
        if(Total_B_Projected_FY5!=null&&!Total_B_Projected_FY5.equalsIgnoreCase("null"))form.Total_B_Projected_FY5=Base64Coder.decodeString(this.Total_B_Projected_FY5);
        if(DSCR_Projected_FY1!=null&&!DSCR_Projected_FY1.equalsIgnoreCase("null"))form.DSCR_Projected_FY1=Base64Coder.decodeString(this.DSCR_Projected_FY1);
        if(DSCR_Projected_FY2!=null&&!DSCR_Projected_FY2.equalsIgnoreCase("null"))form.DSCR_Projected_FY2=Base64Coder.decodeString(this.DSCR_Projected_FY2);
        if(DSCR_Projected_FY3!=null&&!DSCR_Projected_FY3.equalsIgnoreCase("null"))form.DSCR_Projected_FY3=Base64Coder.decodeString(this.DSCR_Projected_FY3);
        if(DSCR_Projected_FY4!=null&&!DSCR_Projected_FY4.equalsIgnoreCase("null"))form.DSCR_Projected_FY4=Base64Coder.decodeString(this.DSCR_Projected_FY4);
        if(DSCR_Projected_FY5!=null&&!DSCR_Projected_FY5.equalsIgnoreCase("null"))form.DSCR_Projected_FY5=Base64Coder.decodeString(this.DSCR_Projected_FY5);
        if(AverageDSCR!=null&&!AverageDSCR.equalsIgnoreCase("null"))form.AverageDSCR=Base64Coder.decodeString(this.AverageDSCR);
        if(RepaymentObligation!=null&&!RepaymentObligation.equalsIgnoreCase("null"))form.RepaymentObligation=Base64Coder.decodeString(this.RepaymentObligation);
        if(PromissoryNote_AmountCoveredDocument !=null&&!PromissoryNote_AmountCoveredDocument .equalsIgnoreCase("null"))form.PromissoryNote_AmountCoveredDocument =Base64Coder.decodeString(this.PromissoryNote_AmountCoveredDocument );
        if(PromissoryNote_DateOfExecution !=null&&!PromissoryNote_DateOfExecution .equalsIgnoreCase("null"))form.PromissoryNote_DateOfExecution =Base64Coder.decodeString(this.PromissoryNote_DateOfExecution );
        if(PromissoryNote_ExecutedBy !=null&&!PromissoryNote_ExecutedBy .equalsIgnoreCase("null"))form.PromissoryNote_ExecutedBy =Base64Coder.decodeString(this.PromissoryNote_ExecutedBy );
        if(TermLoanAgreement_AmountCoveredDocument !=null&&!TermLoanAgreement_AmountCoveredDocument .equalsIgnoreCase("null"))form.TermLoanAgreement_AmountCoveredDocument =Base64Coder.decodeString(this.TermLoanAgreement_AmountCoveredDocument );
        if(TermLoanAgreement_DateOfExecution !=null&&!TermLoanAgreement_DateOfExecution .equalsIgnoreCase("null"))form.TermLoanAgreement_DateOfExecution =Base64Coder.decodeString(this.TermLoanAgreement_DateOfExecution );
        if(TermLoanAgreement_ExecutedBy!=null&&!TermLoanAgreement_ExecutedBy.equalsIgnoreCase("null"))form.TermLoanAgreement_ExecutedBy=Base64Coder.decodeString(this.TermLoanAgreement_ExecutedBy);
        if(HypOfPlantAndMachinery_AmountCoveredDocument !=null&&!HypOfPlantAndMachinery_AmountCoveredDocument .equalsIgnoreCase("null"))form.HypOfPlantAndMachinery_AmountCoveredDocument =Base64Coder.decodeString(this.HypOfPlantAndMachinery_AmountCoveredDocument );
        if(HypOfPlantAndMachinery_DateOfExecution !=null&&!HypOfPlantAndMachinery_DateOfExecution .equalsIgnoreCase("null"))form.HypOfPlantAndMachinery_DateOfExecution =Base64Coder.decodeString(this.HypOfPlantAndMachinery_DateOfExecution );
        if(HypOfPlantAndMachinery_ExecutedBy!=null&&!HypOfPlantAndMachinery_ExecutedBy.equalsIgnoreCase("null"))form.HypOfPlantAndMachinery_ExecutedBy=Base64Coder.decodeString(this.HypOfPlantAndMachinery_ExecutedBy);
        if(HypOfStockAndReceivable_AmountCoveredDocument !=null&&!HypOfStockAndReceivable_AmountCoveredDocument .equalsIgnoreCase("null"))form.HypOfStockAndReceivable_AmountCoveredDocument =Base64Coder.decodeString(this.HypOfStockAndReceivable_AmountCoveredDocument );
        if(HypOfStockAndReceivable_DateOfExecution !=null&&!HypOfStockAndReceivable_DateOfExecution .equalsIgnoreCase("null"))form.HypOfStockAndReceivable_DateOfExecution =Base64Coder.decodeString(this.HypOfStockAndReceivable_DateOfExecution );
        if(HypOfStockAndReceivable_ExecutedBy!=null&&!HypOfStockAndReceivable_ExecutedBy.equalsIgnoreCase("null"))form.HypOfStockAndReceivable_ExecutedBy=Base64Coder.decodeString(this.HypOfStockAndReceivable_ExecutedBy);
        if(PersonalGuarantee_AmountCoveredDocument !=null&&!PersonalGuarantee_AmountCoveredDocument .equalsIgnoreCase("null"))form.PersonalGuarantee_AmountCoveredDocument =Base64Coder.decodeString(this.PersonalGuarantee_AmountCoveredDocument );
        if(PersonalGuarantee_DateOfExecution !=null&&!PersonalGuarantee_DateOfExecution .equalsIgnoreCase("null"))form.PersonalGuarantee_DateOfExecution =Base64Coder.decodeString(this.PersonalGuarantee_DateOfExecution );
        if(PersonalGuarantee_ExecutedBy!=null&&!PersonalGuarantee_ExecutedBy.equalsIgnoreCase("null"))form.PersonalGuarantee_ExecutedBy=Base64Coder.decodeString(this.PersonalGuarantee_ExecutedBy);
        if(PersonalGuarantee_ReasonsOfDeficiencyIfAny !=null&&!PersonalGuarantee_ReasonsOfDeficiencyIfAny .equalsIgnoreCase("null"))form.PersonalGuarantee_ReasonsOfDeficiencyIfAny =Base64Coder.decodeString(this.PersonalGuarantee_ReasonsOfDeficiencyIfAny );
        if(Stock_WhetherWthBankClause!=null&&!Stock_WhetherWthBankClause.equalsIgnoreCase("null"))form.Stock_WhetherWthBankClause=Base64Coder.decodeString(this.Stock_WhetherWthBankClause);
        if(Stock_AmountCoveredByInsurance!=null&&!Stock_AmountCoveredByInsurance.equalsIgnoreCase("null"))form.Stock_AmountCoveredByInsurance=Base64Coder.decodeString(this.Stock_AmountCoveredByInsurance);
        if(Stock_ValidUpto!=null&&!Stock_ValidUpto.equalsIgnoreCase("null"))form.Stock_ValidUpto=Base64Coder.decodeString(this.Stock_ValidUpto);
        if(Stock_NameOfTheCompany!=null&&!Stock_NameOfTheCompany.equalsIgnoreCase("null"))form.Stock_NameOfTheCompany=Base64Coder.decodeString(this.Stock_NameOfTheCompany);
        if(PlantMachinery_WhetherWthBankClause!=null&&!PlantMachinery_WhetherWthBankClause.equalsIgnoreCase("null"))form.PlantMachinery_WhetherWthBankClause=Base64Coder.decodeString(this.PlantMachinery_WhetherWthBankClause);
        if(PlantMachinery_AmountCoveredByInsurance!=null&&!PlantMachinery_AmountCoveredByInsurance.equalsIgnoreCase("null"))form.PlantMachinery_AmountCoveredByInsurance=Base64Coder.decodeString(this.PlantMachinery_AmountCoveredByInsurance);
        if(PlantMachinery_ValidUpto!=null&&!PlantMachinery_ValidUpto.equalsIgnoreCase("null"))form.PlantMachinery_ValidUpto=Base64Coder.decodeString(this.PlantMachinery_ValidUpto);
        if(PlantMachinery_NameOfTheCompany!=null&&!PlantMachinery_NameOfTheCompany.equalsIgnoreCase("null"))form.PlantMachinery_NameOfTheCompany=Base64Coder.decodeString(this.PlantMachinery_NameOfTheCompany);
        if(Others_WhetherWthBankClause!=null&&!Others_WhetherWthBankClause.equalsIgnoreCase("null"))form.Others_WhetherWthBankClause=Base64Coder.decodeString(this.Others_WhetherWthBankClause);
        if(Others_AmountCoveredByInsurance!=null&&!Others_AmountCoveredByInsurance.equalsIgnoreCase("null"))form.Others_AmountCoveredByInsurance=Base64Coder.decodeString(this.Others_AmountCoveredByInsurance);
        if(Others_ValidUpto!=null&&!Others_ValidUpto.equalsIgnoreCase("null"))form.Others_ValidUpto=Base64Coder.decodeString(this.Others_ValidUpto);
        if(Others_NameOfTheCompany!=null&&!Others_NameOfTheCompany.equalsIgnoreCase("null"))form.Others_NameOfTheCompany=Base64Coder.decodeString(this.Others_NameOfTheCompany);
        if(LastYear_CreditRelationSince!=null&&!LastYear_CreditRelationSince.equalsIgnoreCase("null"))form.LastYear_CreditRelationSince=Base64Coder.decodeString(this.LastYear_CreditRelationSince);
        if(LastYear_LastReviewOn!=null&&!LastYear_LastReviewOn.equalsIgnoreCase("null"))form.LastYear_LastReviewOn=Base64Coder.decodeString(this.LastYear_LastReviewOn);
        if(LastYear_InterestEarned!=null&&!LastYear_InterestEarned.equalsIgnoreCase("null"))form.LastYear_InterestEarned=Base64Coder.decodeString(this.LastYear_InterestEarned);
        if(LastYear_CommissionEarned!=null&&!LastYear_CommissionEarned.equalsIgnoreCase("null"))form.LastYear_CommissionEarned=Base64Coder.decodeString(this.LastYear_CommissionEarned);
        if(LastYear_ServiceChargesAndOtherIncomeEarned !=null&&!LastYear_ServiceChargesAndOtherIncomeEarned .equalsIgnoreCase("null"))form.LastYear_ServiceChargesAndOtherIncomeEarned =Base64Coder.decodeString(this.LastYear_ServiceChargesAndOtherIncomeEarned );
        if(CurrentYear_CreditRelationSince!=null&&!CurrentYear_CreditRelationSince.equalsIgnoreCase("null"))form.CurrentYear_CreditRelationSince=Base64Coder.decodeString(this.CurrentYear_CreditRelationSince);
        if(CurrentYear_LastReviewOn!=null&&!CurrentYear_LastReviewOn.equalsIgnoreCase("null"))form.CurrentYear_LastReviewOn=Base64Coder.decodeString(this.CurrentYear_LastReviewOn);
        if(CurrentYear_InterestEarned!=null&&!CurrentYear_InterestEarned.equalsIgnoreCase("null"))form.CurrentYear_InterestEarned=Base64Coder.decodeString(this.CurrentYear_InterestEarned);
        if(CurrentYear_CommissionEarned!=null&&!CurrentYear_CommissionEarned.equalsIgnoreCase("null"))form.CurrentYear_CommissionEarned=Base64Coder.decodeString(this.CurrentYear_CommissionEarned);
        if(CurrentYear_ServiceChargesAndOtherIncomeEarned!=null&&!CurrentYear_ServiceChargesAndOtherIncomeEarned.equalsIgnoreCase("null"))form.CurrentYear_ServiceChargesAndOtherIncomeEarned=Base64Coder.decodeString(this.CurrentYear_ServiceChargesAndOtherIncomeEarned);
        if(ProofOfIdentity!=null&&!ProofOfIdentity.equalsIgnoreCase("null"))form.ProofOfIdentity=Base64Coder.decodeString(this.ProofOfIdentity);
        if(ProofOfResidence!=null&&!ProofOfResidence.equalsIgnoreCase("null"))form.ProofOfResidence=Base64Coder.decodeString(this.ProofOfResidence);
        if(ProofOfCaste!=null&&!ProofOfCaste.equalsIgnoreCase("null"))form.ProofOfCaste=Base64Coder.decodeString(this.ProofOfCaste);
        if(ProofOfIdentityOrAddressOfTheBusiness!=null&&!ProofOfIdentityOrAddressOfTheBusiness.equalsIgnoreCase("null"))form.ProofOfIdentityOrAddressOfTheBusiness=Base64Coder.decodeString(this.ProofOfIdentityOrAddressOfTheBusiness);
        if(FinancialInstitution!=null&&!FinancialInstitution.equalsIgnoreCase("null"))form.FinancialInstitution=Base64Coder.decodeString(this.FinancialInstitution);
        if(StatementOfBankAccounts!=null&&!StatementOfBankAccounts.equalsIgnoreCase("null"))form.StatementOfBankAccounts=Base64Coder.decodeString(this.StatementOfBankAccounts);
        if(LastTwoYearsBalanceSheets !=null&&!LastTwoYearsBalanceSheets .equalsIgnoreCase("null"))form.LastTwoYearsBalanceSheets =Base64Coder.decodeString(this.LastTwoYearsBalanceSheets );
        if(ProjectedBalanceSheets!=null&&!ProjectedBalanceSheets.equalsIgnoreCase("null"))form.ProjectedBalanceSheets=Base64Coder.decodeString(this.ProjectedBalanceSheets);
        if(SalesAchieved!=null&&!SalesAchieved.equalsIgnoreCase("null"))form.SalesAchieved=Base64Coder.decodeString(this.SalesAchieved);
        if(ProjectReport!=null&&!ProjectReport.equalsIgnoreCase("null"))form.ProjectReport=Base64Coder.decodeString(this.ProjectReport);
        if(Applicant_ITRfy_1!=null&&!Applicant_ITRfy_1.equalsIgnoreCase("null"))form.Applicant_ITRfy_1=Base64Coder.decodeString(this.Applicant_ITRfy_1);
        if(Applicant_ITRfy_2!=null&&!Applicant_ITRfy_2.equalsIgnoreCase("null"))form.Applicant_ITRfy_2=Base64Coder.decodeString(this.Applicant_ITRfy_2);
        if(Applicant_ITRfy_3!=null&&!Applicant_ITRfy_3.equalsIgnoreCase("null"))form.Applicant_ITRfy_3=Base64Coder.decodeString(this.Applicant_ITRfy_3);
        if(Applicant_ITRfy_1upload!=null&&!Applicant_ITRfy_1upload.equalsIgnoreCase("null"))form.Applicant_ITRfy_1upload=Base64Coder.decodeString(this.Applicant_ITRfy_1upload);
        if(Applicant_ITRfy_2upload!=null&&!Applicant_ITRfy_2upload.equalsIgnoreCase("null"))form.Applicant_ITRfy_2upload=Base64Coder.decodeString(this.Applicant_ITRfy_2upload);
        if(Applicant_ITRfy_3upload!=null&&!Applicant_ITRfy_3upload.equalsIgnoreCase("null"))form.Applicant_ITRfy_3upload=Base64Coder.decodeString(this.Applicant_ITRfy_3upload);
        return form;
    } 
    
    public void setImageParameters(HashMap hm) {
        if (hm.get("HousePowerBillPhoto") != null) {HousePowerBillPhoto = hm.get("HousePowerBillPhoto").toString();}
        if (hm.get("ShopPowerBillPhoto") != null) {ShopPowerBillPhoto = hm.get("ShopPowerBillPhoto").toString();}
        if (hm.get("RentAgreementPhoto1") != null) {RentAgreementPhoto1 = hm.get("RentAgreementPhoto1").toString();}
        if (hm.get("RentAgreementPhoto2") != null) {RentAgreementPhoto2 = hm.get("RentAgreementPhoto2").toString();}
        if (hm.get("ShopLicencePhoto") != null) {ShopLicencePhoto = hm.get("ShopLicencePhoto").toString();}

        if (hm.get("InsidePicture1") != null) {InsidePicture1 = hm.get("InsidePicture1").toString();}
        if (hm.get("InsidePicture2") != null) {InsidePicture2 = hm.get("InsidePicture2").toString();}
        if (hm.get("OutsidePicture1") != null) {OutsidePicture1 = hm.get("OutsidePicture1").toString();}
        if (hm.get("OutsidePicture2") != null) {OutsidePicture2 = hm.get("OutsidePicture2").toString();}
        if (hm.get("PurchaseBillPhoto1") != null) {PurchaseBillPhoto1 = hm.get("PurchaseBillPhoto1").toString();}
        if (hm.get("PurchaseBillPhoto2") != null) {PurchaseBillPhoto2 = hm.get("PurchaseBillPhoto2").toString();}
        if (hm.get("SalesBillPhoto1") != null) {SalesBillPhoto1 = hm.get("SalesBillPhoto1").toString();}
        if (hm.get("SalesBillPhoto2") != null) {SalesBillPhoto2 = hm.get("SalesBillPhoto2").toString();}
        
        if (hm.get("GuarantorPhoto") != null) {GuarantorPhoto = hm.get("GuarantorPhoto").toString();}
        if (hm.get("GuarantorIDProofUpload") != null) {GuarantorIDProofUpload = hm.get("GuarantorIDProofUpload").toString();}
        if (hm.get("GuarantorAddressProofUpload") != null) {GuarantorAddressProofUpload = hm.get("GuarantorAddressProofUpload").toString();}
        if (hm.get("GuarantorAadharBackUpload") != null) {GuarantorAadharBackUpload = hm.get("GuarantorAadharBackUpload").toString();}
        if (hm.get("GuarantorIncomeOrAssertUpload") != null) {GuarantorIncomeOrAssertUpload = hm.get("GuarantorIncomeOrAssertUpload").toString();}
        if (hm.get("GuarantorIdCardUpload") != null) {GuarantorIdCardUpload = hm.get("GuarantorIdCardUpload").toString();}
        if (hm.get("GuarantorITRLastYear1Upload") != null) {GuarantorITRLastYear1Upload = hm.get("GuarantorITRLastYear1Upload").toString();}
        if (hm.get("GuarantorITRLastYear2Upload") != null) {GuarantorITRLastYear2Upload = hm.get("GuarantorITRLastYear2Upload").toString();}
        if (hm.get("GuarantorBankStatementUpload") != null) {GuarantorBankStatementUpload = hm.get("GuarantorBankStatementUpload").toString();}
        if (hm.get("GuarantorCibilUpload") != null) {GuarantorCibilUpload = hm.get("GuarantorCibilUpload").toString();}

        if (hm.get("Applicant_Photo") != null) {ApplicantPhoto = hm.get("Applicant_Photo").toString();}
        if (hm.get("HousePhoto") != null) {HousePhoto = hm.get("HousePhoto").toString();}
        if (hm.get("IDProofUpload") != null) {IDProofUpload = hm.get("IDProofUpload").toString();}
        if (hm.get("AddressProofUpload") != null) {AddressProofUpload = hm.get("AddressProofUpload").toString();}
        
        if (hm.get("Applicant_ITRfy_1upload") != null) {Applicant_ITRfy_1upload = hm.get("Applicant_ITRfy_1upload").toString();}
        if (hm.get("Applicant_ITRfy_2upload") != null) {Applicant_ITRfy_2upload = hm.get("Applicant_ITRfy_2upload").toString();}
        if (hm.get("Applicant_ITRfy_3upload") != null) {Applicant_ITRfy_3upload = hm.get("Applicant_ITRfy_3upload").toString();}
        

    }

    @Override
    public String toString() {
        return "FXAppraisalForm{" + "LoginId=" + LoginId + ", Password=" + Password + ", Designation=" + Designation + ", ApplicationDate=" + ApplicationDate + ", ApplicationId=" + ApplicationId + ", productCode=" + productCode + ", No_of_Dependents=" + No_of_Dependents + ", No_of_Adults=" + No_of_Adults + ", No_of_Children=" + No_of_Children + ", isChildrenGoingToSchool=" + isChildrenGoingToSchool + ", Latest_House_Electricity_Payment=" + Latest_House_Electricity_Payment + ", House_Ownership=" + House_Ownership + ", Owned_Details=" + Owned_Details + ", ResidingIn_CurrentHouse_Since=" + ResidingIn_CurrentHouse_Since + ", isClient_LivingIn_SameHouse_AsPer_LoanApplication=" + isClient_LivingIn_SameHouse_AsPer_LoanApplication + ", Original_Client_IdentityProof=" + Original_Client_IdentityProof + ", Original_Client_AddressProof=" + Original_Client_AddressProof + ", Original_Client_OwnershipProof=" + Original_Client_OwnershipProof + ", Original_Client_UtilityBillsProof=" + Original_Client_UtilityBillsProof + ", Original_Guarantor_IdentityProof=" + Original_Guarantor_IdentityProof + ", Original_Guarantor_AddressProof=" + Original_Guarantor_AddressProof + ", HousePowerBillPhoto=" + HousePowerBillPhoto + ", ShopPowerBillPhoto=" + ShopPowerBillPhoto + ", RentAgreementPhoto1=" + RentAgreementPhoto1 + ", RentAgreementPhoto2=" + RentAgreementPhoto2 + ", ShopLicencePhoto=" + ShopLicencePhoto + ", HouseLoc_Ref1_Name=" + HouseLoc_Ref1_Name + ", HouseLoc_Ref1_Occupation=" + HouseLoc_Ref1_Occupation + ", HouseLoc_Ref1_Relation=" + HouseLoc_Ref1_Relation + ", HouseLoc_Ref1_LengthOfTimeKnown=" + HouseLoc_Ref1_LengthOfTimeKnown + ", HouseLoc_Ref1_Feedback=" + HouseLoc_Ref1_Feedback + ", HouseLoc_Ref2_Name=" + HouseLoc_Ref2_Name + ", HouseLoc_Ref2_Occupation=" + HouseLoc_Ref2_Occupation + ", HouseLoc_Ref2_Relation=" + HouseLoc_Ref2_Relation + ", HouseLoc_Ref2_LengthOfTimeKnown=" + HouseLoc_Ref2_LengthOfTimeKnown + ", HouseLoc_Ref2_Feedback=" + HouseLoc_Ref2_Feedback + ", HouseLoc_Latitude=" + HouseLoc_Latitude + ", HouseLoc_Longitude=" + HouseLoc_Longitude + ", BusinessLoc_Ref1_Name=" + BusinessLoc_Ref1_Name + ", BusinessLoc_Ref1_Occupation=" + BusinessLoc_Ref1_Occupation + ", BusinessLoc_Ref1_Relation=" + BusinessLoc_Ref1_Relation + ", BusinessLoc_Ref1_LengthOfTimeKnown=" + BusinessLoc_Ref1_LengthOfTimeKnown + ", BusinessLoc_Ref1_Feedback=" + BusinessLoc_Ref1_Feedback + ", BusinessLoc_Ref2_Name=" + BusinessLoc_Ref2_Name + ", BusinessLoc_Ref2_Occupation=" + BusinessLoc_Ref2_Occupation + ", BusinessLoc_Ref2_Relation=" + BusinessLoc_Ref2_Relation + ", BusinessLoc_Ref2_LengthOfTimeKnown=" + BusinessLoc_Ref2_LengthOfTimeKnown + ", BusinessLoc_Ref2_Feedback=" + BusinessLoc_Ref2_Feedback + ", BusinessLoc_Latitude=" + BusinessLoc_Latitude + ", BusinessLoc_Longitude=" + BusinessLoc_Longitude + ", Supplier1_Name=" + Supplier1_Name + ", Supplier1_MobileNo=" + Supplier1_MobileNo + ", Supplier1_FrequencyOfPurchasesPerYr=" + Supplier1_FrequencyOfPurchasesPerYr + ", Supplier1_ClientSinceKnow=" + Supplier1_ClientSinceKnow + ", Supplier1_AvgPurchase_EachTime=" + Supplier1_AvgPurchase_EachTime + ", Supplier1_Feedback=" + Supplier1_Feedback + ", Supplier2_Name=" + Supplier2_Name + ", Supplier2_MobileNo=" + Supplier2_MobileNo + ", Supplier2_FrequencyOfPurchasesPerYr=" + Supplier2_FrequencyOfPurchasesPerYr + ", Supplier2_ClientSinceKnow=" + Supplier2_ClientSinceKnow + ", Supplier2_AvgPurchase_EachTime=" + Supplier2_AvgPurchase_EachTime + ", Supplier2_Feedback=" + Supplier2_Feedback + ", No_Of_FullTime_FamilyMembers_AsEmp=" + No_Of_FullTime_FamilyMembers_AsEmp + ", No_Of_FullTime_EmpOrWorkers=" + No_Of_FullTime_EmpOrWorkers + ", No_Of_PartTime_FamilyMembers_AsEmp=" + No_Of_PartTime_FamilyMembers_AsEmp + ", No_Of_PartTime_EmpOrWorkers=" + No_Of_PartTime_EmpOrWorkers + ", Business_Relocation_Risk=" + Business_Relocation_Risk + ", Business_ManagedBy=" + Business_ManagedBy + ", isBorrower_having_valid_BusinessDocuments=" + isBorrower_having_valid_BusinessDocuments + ", Level_Of_Formalisation=" + Level_Of_Formalisation + ", Market_Reputation=" + Market_Reputation + ", Social_Reputation=" + Social_Reputation + ", Latest_Shop_Electricity_Payment=" + Latest_Shop_Electricity_Payment + ", Housekeeping_Of_BusinessPremises=" + Housekeeping_Of_BusinessPremises + ", Business_PurchaseRecords=" + Business_PurchaseRecords + ", Business_SalesRecords=" + Business_SalesRecords + ", Preferred_RepaymentMode=" + Preferred_RepaymentMode + ", Monthly_Main_BusinessSales=" + Monthly_Main_BusinessSales + ", Monthly_Other_BusinessSales1=" + Monthly_Other_BusinessSales1 + ", Monthly_Other_BusinessSales2=" + Monthly_Other_BusinessSales2 + ", Monthly_InputCost_For_MainBusinessExpenditure=" + Monthly_InputCost_For_MainBusinessExpenditure + ", Monthly_InputCost_For_OtherBusinessExpenditure=" + Monthly_InputCost_For_OtherBusinessExpenditure + ", Monthly_BusinessExpenditure_Salaries=" + Monthly_BusinessExpenditure_Salaries + ", Monthly_BusinessExpenditure_Rent=" + Monthly_BusinessExpenditure_Rent + ", Monthly_BusinessExpenditure_Utilities=" + Monthly_BusinessExpenditure_Utilities + ", Monthly_BusinessExpenditure_Electricity=" + Monthly_BusinessExpenditure_Electricity + ", Monthly_BusinessExpenditure_Water=" + Monthly_BusinessExpenditure_Water + ", Monthly_BusinessExpenditure_Telephone=" + Monthly_BusinessExpenditure_Telephone + ", Monthly_BusinessExpenditure_Internet=" + Monthly_BusinessExpenditure_Internet + ", Monthly_BusinessExpenditure_Cable=" + Monthly_BusinessExpenditure_Cable + ", Monthly_BusinessExpenditure_Transportation=" + Monthly_BusinessExpenditure_Transportation + ", Monthly_BusinessExpenditure_ShopInsurance=" + Monthly_BusinessExpenditure_ShopInsurance + ", Monthly_BusinessExpenditure_Tax=" + Monthly_BusinessExpenditure_Tax + ", Monthly_BusinessExpenditure_Maintenance=" + Monthly_BusinessExpenditure_Maintenance + ", Monthly_BusinessExpenditure_LoanRepayments=" + Monthly_BusinessExpenditure_LoanRepayments + ", Monthly_BusinessExpenditure_OtherExpenses=" + Monthly_BusinessExpenditure_OtherExpenses + ", Monthly_Household_Income=" + Monthly_Household_Income + ", Monthly_HouseholdExpenses_Goods=" + Monthly_HouseholdExpenses_Goods + ", Monthly_HouseholdExpenses_Rent=" + Monthly_HouseholdExpenses_Rent + ", Monthly_HouseholdExpenses_AvgMedicine=" + Monthly_HouseholdExpenses_AvgMedicine + ", Monthly_HouseholdExpenses_Education=" + Monthly_HouseholdExpenses_Education + ", Monthly_HouseholdExpenses_Electricity=" + Monthly_HouseholdExpenses_Electricity + ", Monthly_HouseholdExpenses_Water=" + Monthly_HouseholdExpenses_Water + ", Monthly_HouseholdExpenses_Cable=" + Monthly_HouseholdExpenses_Cable + ", Monthly_HouseholdExpenses_Communication=" + Monthly_HouseholdExpenses_Communication + ", Monthly_HouseholdExpenses_Transportation=" + Monthly_HouseholdExpenses_Transportation + ", Monthly_HouseholdExpenses_HealthInsurance=" + Monthly_HouseholdExpenses_HealthInsurance + ", Monthly_HouseholdExpenses_LifeInsurance=" + Monthly_HouseholdExpenses_LifeInsurance + ", Monthly_HouseholdExpenses_AccidentInsurance=" + Monthly_HouseholdExpenses_AccidentInsurance + ", Monthly_HouseholdExpenses_Savings=" + Monthly_HouseholdExpenses_Savings + ", Monthly_HouseholdExpenses_FinanSupportToRelatives=" + Monthly_HouseholdExpenses_FinanSupportToRelatives + ", Monthly_HouseholdExpenses_LoanRepayments=" + Monthly_HouseholdExpenses_LoanRepayments + ", Monthly_HouseholdExpenses_Other=" + Monthly_HouseholdExpenses_Other + ", Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR=" + Monthly_HouseholdExpenses_PreferredEMIByCustomerToCSR + ", FX_Appraisal_Comments=" + FX_Appraisal_Comments + ", FX_Recommended_LoanAmount=" + FX_Recommended_LoanAmount + ", FX_Recommended_InstalmentAmount=" + FX_Recommended_InstalmentAmount + ", FX_Recommended_NoOfMonths=" + FX_Recommended_NoOfMonths + ", TE_Appraisal_Comments=" + TE_Appraisal_Comments + ", TE_Recommended_LoanAmount=" + TE_Recommended_LoanAmount + ", TE_Recommended_InstalmentAmount=" + TE_Recommended_InstalmentAmount + ", TE_Recommended_NoOfMonths=" + TE_Recommended_NoOfMonths + ", UH_Appraisal_Comments=" + UH_Appraisal_Comments + ", UH_Recommended_LoanAmount=" + UH_Recommended_LoanAmount + ", UH_Recommended_InstalmentAmount=" + UH_Recommended_InstalmentAmount + ", UH_Recommended_NoOfMonths=" + UH_Recommended_NoOfMonths + ", HOLC_EmpName=" + HOLC_EmpName + ", HOLC_Recommended_LoanAmount=" + HOLC_Recommended_LoanAmount + ", HOLC_Recommended_InstalmentAmount=" + HOLC_Recommended_InstalmentAmount + ", HOLC_Recommended_NoOfMonths=" + HOLC_Recommended_NoOfMonths + ", HOLC_Remarks=" + HOLC_Remarks + ", TypeOfBusiness=" + TypeOfBusiness + ", Traders=" + Traders + ", Manufacturing_Units=" + Manufacturing_Units + ", MovableAssets=" + MovableAssets + ", RawMaterials=" + RawMaterials + ", ImMovableAssets=" + ImMovableAssets + ", InsidePicture1=" + InsidePicture1 + ", InsidePicture2=" + InsidePicture2 + ", OutsidePicture1=" + OutsidePicture1 + ", OutsidePicture2=" + OutsidePicture2 + ", PurchaseBillPhoto1=" + PurchaseBillPhoto1 + ", PurchaseBillPhoto2=" + PurchaseBillPhoto2 + ", SalesBillPhoto1=" + SalesBillPhoto1 + ", SalesBillPhoto2=" + SalesBillPhoto2 + ", BusinessSector=" + BusinessSector + ", BusinessPremise_Ownership=" + BusinessPremise_Ownership + ", IfRented_Since_HowManyYears=" + IfRented_Since_HowManyYears + ", BusinessLocation=" + BusinessLocation + ", LoanPurpose=" + LoanPurpose + ", AlternateIncome=" + AlternateIncome + ", BankingTransactions=" + BankingTransactions + ", CreditBeureau_History=" + CreditBeureau_History + ", TypeOfApplication=" + TypeOfApplication + ", GroupId=" + GroupId + ", GroupName=" + GroupName + ", TypeOfGuarantor=" + TypeOfGuarantor + ", GuarantorName=" + GuarantorName + ", GuarantorPhoto=" + GuarantorPhoto + ", GuarantorIDProofType=" + GuarantorIDProofType + ", GuarantorIDProofValue=" + GuarantorIDProofValue + ", GuarantorIDProofUpload=" + GuarantorIDProofUpload + ", GuarantorAddressProofType=" + GuarantorAddressProofType + ", GuarantorAddressProofValue=" + GuarantorAddressProofValue + ", GuarantorAddressProofUpload=" + GuarantorAddressProofUpload + ", GuarantorAadharBackUpload=" + GuarantorAadharBackUpload + ", GuarantorIncomeOrAssertValue=" + GuarantorIncomeOrAssertValue + ", GuarantorIncomeOrAssertUpload=" + GuarantorIncomeOrAssertUpload + ", GuarantorProfessional=" + GuarantorProfessional + ", GuarantorContactNo=" + GuarantorContactNo + ", GuarantorRelationshipWithApplicant=" + GuarantorRelationshipWithApplicant + ", GuarantorIdCardUpload=" + GuarantorIdCardUpload + ", GuarantorITRLastYear1Upload=" + GuarantorITRLastYear1Upload + ", GuarantorITRLastYear2Upload=" + GuarantorITRLastYear2Upload + ", GuarantorBankStatementUpload=" + GuarantorBankStatementUpload + ", GuarantorCibil=" + GuarantorCibil + ", GuarantorCibilUpload=" + GuarantorCibilUpload + ", GuarantorCurrentAddressHNo=" + GuarantorCurrentAddressHNo + ", GuarantorCurrentAddressFloor=" + GuarantorCurrentAddressFloor + ", GuarantorCurrentAddressStreet=" + GuarantorCurrentAddressStreet + ", GuarantorCurrentAddressLocality=" + GuarantorCurrentAddressLocality + ", GuarantorCurrentAddressLandmark=" + GuarantorCurrentAddressLandmark + ", GuarantorCurrentAddressPlace=" + GuarantorCurrentAddressPlace + ", GuarantorCurrentAddressDist=" + GuarantorCurrentAddressDist + ", GuarantorCurrentAddressPin=" + GuarantorCurrentAddressPin + ", GuarantorBusinessAddressShopName=" + GuarantorBusinessAddressShopName + ", GuarantorBusinessAddressHNo=" + GuarantorBusinessAddressHNo + ", GuarantorBusinessAddressFloor=" + GuarantorBusinessAddressFloor + ", GuarantorBusinessAddressStreet=" + GuarantorBusinessAddressStreet + ", GuarantorBusinessAddressLocality=" + GuarantorBusinessAddressLocality + ", GuarantorBusinessAddressLandmark=" + GuarantorBusinessAddressLandmark + ", GuarantorBusinessAddressPlace=" + GuarantorBusinessAddressPlace + ", GuarantorBusinessAddressDist=" + GuarantorBusinessAddressDist + ", GuarantorBusinessAddressPin=" + GuarantorBusinessAddressPin + ", GuarantorPermanentAddressHNo=" + GuarantorPermanentAddressHNo + ", GuarantorPermanentAddressFloor=" + GuarantorPermanentAddressFloor + ", GuarantorPermanentAddressStreet=" + GuarantorPermanentAddressStreet + ", GuarantorPermanentAddressLocality=" + GuarantorPermanentAddressLocality + ", GuarantorPermanentAddressLandmark=" + GuarantorPermanentAddressLandmark + ", GuarantorPermanentAddressPlace=" + GuarantorPermanentAddressPlace + ", GuarantorPermanentAddressDist=" + GuarantorPermanentAddressDist + ", GuarantorPermanentAddressPin=" + GuarantorPermanentAddressPin + ", Appraisal_SourcedFrom=" + Appraisal_SourcedFrom + ", submission=" + submission + ", status=" + status + ", reason=" + reason + ", Applicantname=" + Applicantname + ", ApplicantPhoto=" + ApplicantPhoto + ", HousePhoto=" + HousePhoto + ", MobileNo=" + MobileNo + ", FX_Name=" + FX_Name + ", UH_Name=" + UH_Name + ", Monthly_InstalmentAmount=" + Monthly_InstalmentAmount + ", LoanAmount=" + LoanAmount + ", No_Of_Instalments=" + No_Of_Instalments + ", Gender=" + Gender + ", IDProofType=" + IDProofType + ", IDProofValue=" + IDProofValue + ", IDProofUpload=" + IDProofUpload + ", AddressProofType=" + AddressProofType + ", AddressProofValue=" + AddressProofValue + ", AddressProofUpload=" + AddressProofUpload + ", AnnualIncome=" + AnnualIncome + ", FamilyExpenditure=" + FamilyExpenditure + ", Total_Weighted_Score=" + Total_Weighted_Score + ", Credit_Score=" + Credit_Score + ", Applicant_ITRfy_1=" + Applicant_ITRfy_1 + ", Applicant_ITRfy_2=" + Applicant_ITRfy_2 + ", Applicant_ITRfy_3=" + Applicant_ITRfy_3 + ", Applicant_ITRfy_1upload=" + Applicant_ITRfy_1upload + ", Applicant_ITRfy_2upload=" + Applicant_ITRfy_2upload + ", Applicant_ITRfy_3upload=" + Applicant_ITRfy_3upload + ", ApplicationIdPlus=" + ApplicationIdPlus + ", NameOfTheAccount=" + NameOfTheAccount + ", GeneralConstitution=" + GeneralConstitution + ", BookDebtOrganizationCode=" + BookDebtOrganizationCode + ", OccupationActivityCode=" + OccupationActivityCode + ", SectorCode=" + SectorCode + ", FullAddressOfTheService=" + FullAddressOfTheService + ", PhoneNumber=" + PhoneNumber + ", LandLine=" + LandLine + ", DateOfRegistration=" + DateOfRegistration + ", Partner1Name=" + Partner1Name + ", Partner1FatherOrHusbandName=" + Partner1FatherOrHusbandName + ", Partner1DateOfBirth=" + Partner1DateOfBirth + ", Partner1ResidenceOwnedOrNot=" + Partner1ResidenceOwnedOrNot + ", Partner1PhoneNumber=" + Partner1PhoneNumber + ", Partner1Sex=" + Partner1Sex + ", Partner1PANNumber=" + Partner1PANNumber + ", Partner1FullAddress=" + Partner1FullAddress + ", Partner1NetWorth=" + Partner1NetWorth + ", Partner2Name=" + Partner2Name + ", Partner2FatherOrHusbandName=" + Partner2FatherOrHusbandName + ", Partner2DateOfBirth=" + Partner2DateOfBirth + ", Partner2ResidenceOwnedOrNot=" + Partner2ResidenceOwnedOrNot + ", Partner2PhoneNumber=" + Partner2PhoneNumber + ", Partner2Sex=" + Partner2Sex + ", Partner2PANNumber=" + Partner2PANNumber + ", Partner2FullAddress=" + Partner2FullAddress + ", Partner2NetWorth=" + Partner2NetWorth + ", Partner3Name=" + Partner3Name + ", Partner3FatherOrHusbandName=" + Partner3FatherOrHusbandName + ", Partner3DateOfBirth=" + Partner3DateOfBirth + ", Partner3ResidenceOwnedOrNot=" + Partner3ResidenceOwnedOrNot + ", Partner3PhoneNumber=" + Partner3PhoneNumber + ", Partner3Sex=" + Partner3Sex + ", Partner3PANNumber=" + Partner3PANNumber + ", Partner3FullAddress=" + Partner3FullAddress + ", Partner3NetWorth=" + Partner3NetWorth + ", TradeLicenseOrShopRegistrationNo=" + TradeLicenseOrShopRegistrationNo + ", LicenceIssuingAuthority=" + LicenceIssuingAuthority + ", LicenceValidityPeriod=" + LicenceValidityPeriod + ", ReferenceName1=" + ReferenceName1 + ", ReferenceMobileNo1=" + ReferenceMobileNo1 + ", ReferenceName2=" + ReferenceName2 + ", ReferenceMobileNo2=" + ReferenceMobileNo2 + ", TermLoanExistingLimit=" + TermLoanExistingLimit + ", TermLoanOutStandingBalanceOnDate=" + TermLoanOutStandingBalanceOnDate + ", TermLoanSubLimitExisting=" + TermLoanSubLimitExisting + ", TermLoanSubLimitProposed=" + TermLoanSubLimitProposed + ", TermLoanRateOfInterestExisting=" + TermLoanRateOfInterestExisting + ", TermLoanRateOfInterestProposed=" + TermLoanRateOfInterestProposed + ", TermLoanPrimarySecurityExistingValue=" + TermLoanPrimarySecurityExistingValue + ", TermLoanPrimarySecurityProposedValue=" + TermLoanPrimarySecurityProposedValue + ", WorkingCapitalTermLoanExistingLimit=" + WorkingCapitalTermLoanExistingLimit + ", WorkingCapitalTermLoanOutStandingBalanceOnDate=" + WorkingCapitalTermLoanOutStandingBalanceOnDate + ", WorkingCapitalTermLoanSubLimitExisting=" + WorkingCapitalTermLoanSubLimitExisting + ", WorkingCapitalTermLoanSubLimitProposed=" + WorkingCapitalTermLoanSubLimitProposed + ", WorkingCapitalTermLoanRateOfInterestExisting=" + WorkingCapitalTermLoanRateOfInterestExisting + ", WorkingCapitalTermLoanRateOfInterestProposed=" + WorkingCapitalTermLoanRateOfInterestProposed + ", WorkingCapitalTermLoanPrimarySecurityExistingValue=" + WorkingCapitalTermLoanPrimarySecurityExistingValue + ", WorkingCapitalTermLoanPrimarySecurityProposedValue=" + WorkingCapitalTermLoanPrimarySecurityProposedValue + ", TotalExistingLimit=" + TotalExistingLimit + ", TotalOutStandingBalanceOnDate=" + TotalOutStandingBalanceOnDate + ", TotalSubLimitExisting=" + TotalSubLimitExisting + ", TotalSubLimitProposed=" + TotalSubLimitProposed + ", TotalRateOfInterestExisting=" + TotalRateOfInterestExisting + ", TotalRateOfInterestProposed=" + TotalRateOfInterestProposed + ", TotalPrimarySecurityExistingValue=" + TotalPrimarySecurityExistingValue + ", TotalPrimarySecurityProposedValue=" + TotalPrimarySecurityProposedValue + ", TangibleNetWorthBenchmarkValues=" + TangibleNetWorthBenchmarkValues + ", TangibleNetWorthLastYear1=" + TangibleNetWorthLastYear1 + ", TangibleNetWorthLastYear2=" + TangibleNetWorthLastYear2 + ", TangibleNetWorthCurrentYear=" + TangibleNetWorthCurrentYear + ", TangibleNetWorthProjectedNextYear1=" + TangibleNetWorthProjectedNextYear1 + ", TangibleNetWorthProjectedNextYear2=" + TangibleNetWorthProjectedNextYear2 + ", TangibleNetWorthProjectedNextYear3=" + TangibleNetWorthProjectedNextYear3 + ", TermLiabilitiesBenchmarkValues=" + TermLiabilitiesBenchmarkValues + ", TermLiabilitiesLastYear1=" + TermLiabilitiesLastYear1 + ", TermLiabilitiesLastYear2=" + TermLiabilitiesLastYear2 + ", TermLiabilitiesCurrentYear=" + TermLiabilitiesCurrentYear + ", TermLiabilitiesProjectedNextYear1=" + TermLiabilitiesProjectedNextYear1 + ", TermLiabilitiesProjectedNextYear2=" + TermLiabilitiesProjectedNextYear2 + ", TermLiabilitiesProjectedNextYear3=" + TermLiabilitiesProjectedNextYear3 + ", NetBlockBenchmarkValues=" + NetBlockBenchmarkValues + ", NetBlockLastYear1=" + NetBlockLastYear1 + ", NetBlockLastYear2=" + NetBlockLastYear2 + ", NetBlockCurrentYear=" + NetBlockCurrentYear + ", NetBlockProjectedNextYear1=" + NetBlockProjectedNextYear1 + ", NetBlockProjectedNextYear2=" + NetBlockProjectedNextYear2 + ", NetBlockProjectedNextYear3=" + NetBlockProjectedNextYear3 + ", NonCurrentAssetBenchmarkValues=" + NonCurrentAssetBenchmarkValues + ", NonCurrentAssetLastYear1=" + NonCurrentAssetLastYear1 + ", NonCurrentAssetLastYear2=" + NonCurrentAssetLastYear2 + ", NonCurrentAssetCurrentYear=" + NonCurrentAssetCurrentYear + ", NonCurrentAssetProjectedNextYear1=" + NonCurrentAssetProjectedNextYear1 + ", NonCurrentAssetProjectedNextYear2=" + NonCurrentAssetProjectedNextYear2 + ", NonCurrentAssetProjectedNextYear3=" + NonCurrentAssetProjectedNextYear3 + ", CurrentAssetBenchmarkValues=" + CurrentAssetBenchmarkValues + ", CurrentAssetLastYear1=" + CurrentAssetLastYear1 + ", CurrentAssetLastYear2=" + CurrentAssetLastYear2 + ", CurrentAssetCurrentYear=" + CurrentAssetCurrentYear + ", CurrentAssetProjectedNextYear1=" + CurrentAssetProjectedNextYear1 + ", CurrentAssetProjectedNextYear2=" + CurrentAssetProjectedNextYear2 + ", CurrentAssetProjectedNextYear3=" + CurrentAssetProjectedNextYear3 + ", CurrentLiabilitiesBenchmarkValues=" + CurrentLiabilitiesBenchmarkValues + ", CurrentLiabilitiesLastYear1=" + CurrentLiabilitiesLastYear1 + ", CurrentLiabilitiesLastYear2=" + CurrentLiabilitiesLastYear2 + ", CurrentLiabilitiesCurrentYear=" + CurrentLiabilitiesCurrentYear + ", CurrentLiabilitiesProjectedNextYear1=" + CurrentLiabilitiesProjectedNextYear1 + ", CurrentLiabilitiesProjectedNextYear2=" + CurrentLiabilitiesProjectedNextYear2 + ", CurrentLiabilitiesProjectedNextYear3=" + CurrentLiabilitiesProjectedNextYear3 + ", NetWorkingCapitalBenchmarkValues=" + NetWorkingCapitalBenchmarkValues + ", NetWorkingCapitalLastYear1=" + NetWorkingCapitalLastYear1 + ", NetWorkingCapitalLastYear2=" + NetWorkingCapitalLastYear2 + ", NetWorkingCapitalCurrentYear=" + NetWorkingCapitalCurrentYear + ", NetWorkingCapitalProjectedNextYear1=" + NetWorkingCapitalProjectedNextYear1 + ", NetWorkingCapitalProjectedNextYear2=" + NetWorkingCapitalProjectedNextYear2 + ", NetWorkingCapitalProjectedNextYear3=" + NetWorkingCapitalProjectedNextYear3 + ", NetSalesBenchmarkValues=" + NetSalesBenchmarkValues + ", NetSalesLastYear1=" + NetSalesLastYear1 + ", NetSalesLastYear2=" + NetSalesLastYear2 + ", NetSalesCurrentYear=" + NetSalesCurrentYear + ", NetSalesProjectedNextYear1=" + NetSalesProjectedNextYear1 + ", NetSalesProjectedNextYear2=" + NetSalesProjectedNextYear2 + ", NetSalesProjectedNextYear3=" + NetSalesProjectedNextYear3 + ", ProfitAfterTaxBenchmarkValues=" + ProfitAfterTaxBenchmarkValues + ", ProfitAfterTaxLastYear1=" + ProfitAfterTaxLastYear1 + ", ProfitAfterTaxLastYear2=" + ProfitAfterTaxLastYear2 + ", ProfitAfterTaxCurrentYear=" + ProfitAfterTaxCurrentYear + ", ProfitAfterTaxProjectedNextYear1=" + ProfitAfterTaxProjectedNextYear1 + ", ProfitAfterTaxProjectedNextYear2=" + ProfitAfterTaxProjectedNextYear2 + ", ProfitAfterTaxProjectedNextYear3=" + ProfitAfterTaxProjectedNextYear3 + ", CashGenerationBenchmarkValues=" + CashGenerationBenchmarkValues + ", CashGenerationLastYear1=" + CashGenerationLastYear1 + ", CashGenerationLastYear2=" + CashGenerationLastYear2 + ", CashGenerationCurrentYear=" + CashGenerationCurrentYear + ", CashGenerationProjectedNextYear1=" + CashGenerationProjectedNextYear1 + ", CashGenerationProjectedNextYear2=" + CashGenerationProjectedNextYear2 + ", CashGenerationProjectedNextYear3=" + CashGenerationProjectedNextYear3 + ", TotalOutstandingLiabilitiesLastYear1=" + TotalOutstandingLiabilitiesLastYear1 + ", TotalOutstandingLiabilitiesLastYear2=" + TotalOutstandingLiabilitiesLastYear2 + ", TotalOutstandingLiabilitiesCurrentYear=" + TotalOutstandingLiabilitiesCurrentYear + ", TotalOutstandingLiabilitiesProjectedNextYear1=" + TotalOutstandingLiabilitiesProjectedNextYear1 + ", TotalOutstandingLiabilitiesProjectedNextYear2=" + TotalOutstandingLiabilitiesProjectedNextYear2 + ", TotalOutstandingLiabilitiesProjectedNextYear3=" + TotalOutstandingLiabilitiesProjectedNextYear3 + ", CurrentRatioBenchmarkValues=" + CurrentRatioBenchmarkValues + ", CurrentRatioLastYear1=" + CurrentRatioLastYear1 + ", CurrentRatioLastYear2=" + CurrentRatioLastYear2 + ", CurrentRatioCurrentYear=" + CurrentRatioCurrentYear + ", CurrentRatioProjectedNextYear1=" + CurrentRatioProjectedNextYear1 + ", CurrentRatioProjectedNextYear2=" + CurrentRatioProjectedNextYear2 + ", CurrentRatioProjectedNextYear3=" + CurrentRatioProjectedNextYear3 + ", TOLorTNW_BenchmarkValues=" + TOLorTNW_BenchmarkValues + ", TOLorTNW_LastYear1=" + TOLorTNW_LastYear1 + ", TOLorTNW_LastYear2=" + TOLorTNW_LastYear2 + ", TOLorTNW_CurrentYear=" + TOLorTNW_CurrentYear + ", TOLorTNW_ProjectedNextYear1=" + TOLorTNW_ProjectedNextYear1 + ", TOLorTNW_ProjectedNextYear2=" + TOLorTNW_ProjectedNextYear2 + ", TOLorTNW_ProjectedNextYear3=" + TOLorTNW_ProjectedNextYear3 + ", FixedAssetCoverageRatioBenchmarkValues=" + FixedAssetCoverageRatioBenchmarkValues + ", FixedAssetCoverageRatioLastYear1=" + FixedAssetCoverageRatioLastYear1 + ", FixedAssetCoverageRatioLastYear2=" + FixedAssetCoverageRatioLastYear2 + ", FixedAssetCoverageRatioCurrentYear=" + FixedAssetCoverageRatioCurrentYear + ", FixedAssetCoverageRatioProjectedNextYear1=" + FixedAssetCoverageRatioProjectedNextYear1 + ", FixedAssetCoverageRatioProjectedNextYear2=" + FixedAssetCoverageRatioProjectedNextYear2 + ", FixedAssetCoverageRatioProjectedNextYear3=" + FixedAssetCoverageRatioProjectedNextYear3 + ", CommentOnFinancialParametersBenchmarkValues=" + CommentOnFinancialParametersBenchmarkValues + ", CommentOnFinancialParametersLastYear1=" + CommentOnFinancialParametersLastYear1 + ", CommentOnFinancialParametersLastYear2=" + CommentOnFinancialParametersLastYear2 + ", CommentOnFinancialParametersCurrentYear=" + CommentOnFinancialParametersCurrentYear + ", CommentOnFinancialParametersProjectedNextYear1=" + CommentOnFinancialParametersProjectedNextYear1 + ", CommentOnFinancialParametersProjectedNextYear2=" + CommentOnFinancialParametersProjectedNextYear2 + ", CommentOnFinancialParametersProjectedNextYear3=" + CommentOnFinancialParametersProjectedNextYear3 + ", CostOfLandAndBuilding=" + CostOfLandAndBuilding + ", CostOfPlantAndMachinery=" + CostOfPlantAndMachinery + ", CostOfOtherFixedAssets=" + CostOfOtherFixedAssets + ", MarginMoneyOfWorkingCapital=" + MarginMoneyOfWorkingCapital + ", ProvisionForContingencies=" + ProvisionForContingencies + ", PreoperativeExpenses=" + PreoperativeExpenses + ", TotalCostOfProject=" + TotalCostOfProject + ", PromotersCapital=" + PromotersCapital + ", PromotersTermLoan=" + PromotersTermLoan + ", TotalMeansOfFinance=" + TotalMeansOfFinance + ", RepaymentAverageDSCR=" + RepaymentAverageDSCR + ", RepaymentPeriod=" + RepaymentPeriod + ", NetProfit_Projected_FY1=" + NetProfit_Projected_FY1 + ", NetProfit_Projected_FY2=" + NetProfit_Projected_FY2 + ", NetProfit_Projected_FY3=" + NetProfit_Projected_FY3 + ", NetProfit_Projected_FY4=" + NetProfit_Projected_FY4 + ", NetProfit_Projected_FY5=" + NetProfit_Projected_FY5 + ", InterestOnTermLoan_Projected_FY1=" + InterestOnTermLoan_Projected_FY1 + ", InterestOnTermLoan_Projected_FY2=" + InterestOnTermLoan_Projected_FY2 + ", InterestOnTermLoan_Projected_FY3=" + InterestOnTermLoan_Projected_FY3 + ", InterestOnTermLoan_Projected_FY4=" + InterestOnTermLoan_Projected_FY4 + ", InterestOnTermLoan_Projected_FY5=" + InterestOnTermLoan_Projected_FY5 + ", DepreciationAndPreoperative_Projected_FY1=" + DepreciationAndPreoperative_Projected_FY1 + ", DepreciationAndPreoperative_Projected_FY2=" + DepreciationAndPreoperative_Projected_FY2 + ", DepreciationAndPreoperative_Projected_FY3=" + DepreciationAndPreoperative_Projected_FY3 + ", DepreciationAndPreoperative_Projected_FY4=" + DepreciationAndPreoperative_Projected_FY4 + ", DepreciationAndPreoperative_Projected_FY5=" + DepreciationAndPreoperative_Projected_FY5 + ", Total_A_Projected_FY1=" + Total_A_Projected_FY1 + ", Total_A_Projected_FY2=" + Total_A_Projected_FY2 + ", Total_A_Projected_FY3=" + Total_A_Projected_FY3 + ", Total_A_Projected_FY4=" + Total_A_Projected_FY4 + ", Total_A_Projected_FY5=" + Total_A_Projected_FY5 + ", PaymentTowardsPrincipal_Projected_FY1=" + PaymentTowardsPrincipal_Projected_FY1 + ", PaymentTowardsPrincipal_Projected_FY2=" + PaymentTowardsPrincipal_Projected_FY2 + ", PaymentTowardsPrincipal_Projected_FY3=" + PaymentTowardsPrincipal_Projected_FY3 + ", PaymentTowardsPrincipal_Projected_FY4=" + PaymentTowardsPrincipal_Projected_FY4 + ", PaymentTowardsPrincipal_Projected_FY5=" + PaymentTowardsPrincipal_Projected_FY5 + ", PaymentTowardsInterest_Projected_FY1=" + PaymentTowardsInterest_Projected_FY1 + ", PaymentTowardsInterest_Projected_FY2=" + PaymentTowardsInterest_Projected_FY2 + ", PaymentTowardsInterest_Projected_FY3=" + PaymentTowardsInterest_Projected_FY3 + ", PaymentTowardsInterest_Projected_FY4=" + PaymentTowardsInterest_Projected_FY4 + ", PaymentTowardsInterest_Projected_FY5=" + PaymentTowardsInterest_Projected_FY5 + ", Total_B_Projected_FY1=" + Total_B_Projected_FY1 + ", Total_B_Projected_FY2=" + Total_B_Projected_FY2 + ", Total_B_Projected_FY3=" + Total_B_Projected_FY3 + ", Total_B_Projected_FY4=" + Total_B_Projected_FY4 + ", Total_B_Projected_FY5=" + Total_B_Projected_FY5 + ", DSCR_Projected_FY1=" + DSCR_Projected_FY1 + ", DSCR_Projected_FY2=" + DSCR_Projected_FY2 + ", DSCR_Projected_FY3=" + DSCR_Projected_FY3 + ", DSCR_Projected_FY4=" + DSCR_Projected_FY4 + ", DSCR_Projected_FY5=" + DSCR_Projected_FY5 + ", AverageDSCR=" + AverageDSCR + ", RepaymentObligation=" + RepaymentObligation + ", PromissoryNote_AmountCoveredDocument=" + PromissoryNote_AmountCoveredDocument + ", PromissoryNote_DateOfExecution=" + PromissoryNote_DateOfExecution + ", PromissoryNote_ExecutedBy=" + PromissoryNote_ExecutedBy + ", TermLoanAgreement_AmountCoveredDocument=" + TermLoanAgreement_AmountCoveredDocument + ", TermLoanAgreement_DateOfExecution=" + TermLoanAgreement_DateOfExecution + ", TermLoanAgreement_ExecutedBy=" + TermLoanAgreement_ExecutedBy + ", HypOfPlantAndMachinery_AmountCoveredDocument=" + HypOfPlantAndMachinery_AmountCoveredDocument + ", HypOfPlantAndMachinery_DateOfExecution=" + HypOfPlantAndMachinery_DateOfExecution + ", HypOfPlantAndMachinery_ExecutedBy=" + HypOfPlantAndMachinery_ExecutedBy + ", HypOfStockAndReceivable_AmountCoveredDocument=" + HypOfStockAndReceivable_AmountCoveredDocument + ", HypOfStockAndReceivable_DateOfExecution=" + HypOfStockAndReceivable_DateOfExecution + ", HypOfStockAndReceivable_ExecutedBy=" + HypOfStockAndReceivable_ExecutedBy + ", PersonalGuarantee_AmountCoveredDocument=" + PersonalGuarantee_AmountCoveredDocument + ", PersonalGuarantee_DateOfExecution=" + PersonalGuarantee_DateOfExecution + ", PersonalGuarantee_ExecutedBy=" + PersonalGuarantee_ExecutedBy + ", PersonalGuarantee_ReasonsOfDeficiencyIfAny=" + PersonalGuarantee_ReasonsOfDeficiencyIfAny + ", Stock_WhetherWthBankClause=" + Stock_WhetherWthBankClause + ", Stock_AmountCoveredByInsurance=" + Stock_AmountCoveredByInsurance + ", Stock_ValidUpto=" + Stock_ValidUpto + ", Stock_NameOfTheCompany=" + Stock_NameOfTheCompany + ", PlantMachinery_WhetherWthBankClause=" + PlantMachinery_WhetherWthBankClause + ", PlantMachinery_AmountCoveredByInsurance=" + PlantMachinery_AmountCoveredByInsurance + ", PlantMachinery_ValidUpto=" + PlantMachinery_ValidUpto + ", PlantMachinery_NameOfTheCompany=" + PlantMachinery_NameOfTheCompany + ", Others_WhetherWthBankClause=" + Others_WhetherWthBankClause + ", Others_AmountCoveredByInsurance=" + Others_AmountCoveredByInsurance + ", Others_ValidUpto=" + Others_ValidUpto + ", Others_NameOfTheCompany=" + Others_NameOfTheCompany + ", LastYear_CreditRelationSince=" + LastYear_CreditRelationSince + ", LastYear_LastReviewOn=" + LastYear_LastReviewOn + ", LastYear_InterestEarned=" + LastYear_InterestEarned + ", LastYear_CommissionEarned=" + LastYear_CommissionEarned + ", LastYear_ServiceChargesAndOtherIncomeEarned=" + LastYear_ServiceChargesAndOtherIncomeEarned + ", CurrentYear_CreditRelationSince=" + CurrentYear_CreditRelationSince + ", CurrentYear_LastReviewOn=" + CurrentYear_LastReviewOn + ", CurrentYear_InterestEarned=" + CurrentYear_InterestEarned + ", CurrentYear_CommissionEarned=" + CurrentYear_CommissionEarned + ", CurrentYear_ServiceChargesAndOtherIncomeEarned=" + CurrentYear_ServiceChargesAndOtherIncomeEarned + ", ProofOfIdentity=" + ProofOfIdentity + ", ProofOfResidence=" + ProofOfResidence + ", ProofOfCaste=" + ProofOfCaste + ", ProofOfIdentityOrAddressOfTheBusiness=" + ProofOfIdentityOrAddressOfTheBusiness + ", FinancialInstitution=" + FinancialInstitution + ", StatementOfBankAccounts=" + StatementOfBankAccounts + ", LastTwoYearsBalanceSheets=" + LastTwoYearsBalanceSheets + ", ProjectedBalanceSheets=" + ProjectedBalanceSheets + ", SalesAchieved=" + SalesAchieved + ", ProjectReport=" + ProjectReport + '}';
    }

    
    
}
