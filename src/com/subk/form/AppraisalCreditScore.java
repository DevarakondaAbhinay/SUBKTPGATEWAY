/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.HashMap;
import java.util.Map;
import org.apache.log4j.Logger;

/**
 *
 * @author Suresh
 */
public class AppraisalCreditScore {
    
    Logger logger = Logger.getLogger(AppraisalCreditScore.class);
    
    private int Age_Of_Barrower;
    private int YearsOfExperience;
    private int RunningSince;
    private String CreditBeureau_History;
    private String House_Ownership;
    private String Owned_Details;
    private int ResidingIn_CurrentHouse_Since;
    private String BankingTransactions;
    private String Latest_House_Electricity_Payment;
    private String Latest_Shop_Electricity_Payment;
    private String BusinessSector;
    private String BusinessPremise_Ownership;
    private int IfRented_Since_HowManyYears;
    private String BusinessLocation;
    private String Level_Of_Formalisation;
    private String Business_ManagedBy;
    private String LoanPurpose;
    private double DSCR;//Debt service coverage ratio 
    private int Total_Savings_Percentage;
    private int AVSI;//Alternate verifiable sources of income compared to installment
    
    //Scores fields
    private int Age_Of_Barrower_Score;
    private int YearsOfExperience_Score;
    private int RunningSince_Score;
    private int CreditBeureau_History_Score;
    private int House_Ownership_Score;
    private int BankingTransactions_Score;
    private int Latest_House_Electricity_Payment_Score;
    private int Latest_Shop_Electricity_Payment_Score;
    private int BusinessSector_Score;
    private int BusinessPremise_Ownership_Score;
    private int BusinessLocation_Score;
    private int Level_Of_Formalisation_Score;
    private int Business_ManagedBy_Score;
    private int LoanPurpose_Score;
    private int DSCR_Score;
    private int Total_Savings_Percentage_Score;
    private int AVSI_Score;
    
    private double Borrower_Weighted_Score;
    private double Business_Weighted_Score;
    private double Capacity_Weighted_Score;
    private double Capital_Weighted_Score;
    private double Total_Weighted_Score;
    private double Credit_Score;

    public int getAge_Of_Barrower() {
        return Age_Of_Barrower;
    }

    public void setAge_Of_Barrower(int Age_Of_Barrower) {
        this.Age_Of_Barrower = Age_Of_Barrower;
    }

    public int getYearsOfExperience() {
        return YearsOfExperience;
    }

    public void setYearsOfExperience(int YearsOfExperience) {
        this.YearsOfExperience = YearsOfExperience;
    }

    public int getRunningSince() {
        return RunningSince;
    }

    public void setRunningSince(int RunningSince) {
        this.RunningSince = RunningSince;
    }

    public String getCreditBeureau_History() {
        return CreditBeureau_History;
    }

    public void setCreditBeureau_History(String CreditBeureau_History) {
        this.CreditBeureau_History = CreditBeureau_History;
    }

    public String getHouse_Ownership() {
        return House_Ownership;
    }

    public void setHouse_Ownership(String House_Ownership) {
        this.House_Ownership = House_Ownership;
    }

    public String getOwned_Details() {
        return Owned_Details;
    }

    public void setOwned_Details(String Owned_Details) {
        this.Owned_Details = Owned_Details;
    }

    public int getResidingIn_CurrentHouse_Since() {
        return ResidingIn_CurrentHouse_Since;
    }

    public void setResidingIn_CurrentHouse_Since(int ResidingIn_CurrentHouse_Since) {
        this.ResidingIn_CurrentHouse_Since = ResidingIn_CurrentHouse_Since;
    }
    
    public String getBankingTransactions() {
        return BankingTransactions;
    }

    public void setBankingTransactions(String BankingTransactions) {
        this.BankingTransactions = BankingTransactions;
    }

    public String getLatest_House_Electricity_Payment() {
        return Latest_House_Electricity_Payment;
    }

    public void setLatest_House_Electricity_Payment(String Latest_House_Electricity_Payment) {
        this.Latest_House_Electricity_Payment = Latest_House_Electricity_Payment;
    }

    public String getLatest_Shop_Electricity_Payment() {
        return Latest_Shop_Electricity_Payment;
    }

    public void setLatest_Shop_Electricity_Payment(String Latest_Shop_Electricity_Payment) {
        this.Latest_Shop_Electricity_Payment = Latest_Shop_Electricity_Payment;
    }

    public String getBusinessSector() {
        return BusinessSector;
    }

    public void setBusinessSector(String BusinessSector) {
        this.BusinessSector = BusinessSector;
    }

    public String getBusinessPremise_Ownership() {
        return BusinessPremise_Ownership;
    }

    public void setBusinessPremise_Ownership(String BusinessPremise_Ownership) {
        this.BusinessPremise_Ownership = BusinessPremise_Ownership;
    }

    public int getIfRented_Since_HowManyYears() {
        return IfRented_Since_HowManyYears;
    }

    public void setIfRented_Since_HowManyYears(int IfRented_Since_HowManyYears) {
        this.IfRented_Since_HowManyYears = IfRented_Since_HowManyYears;
    }
    
    public String getBusinessLocation() {
        return BusinessLocation;
    }

    public void setBusinessLocation(String BusinessLocation) {
        this.BusinessLocation = BusinessLocation;
    }

    public String getLevel_Of_Formalisation() {
        return Level_Of_Formalisation;
    }

    public void setLevel_Of_Formalisation(String Level_Of_Formalisation) {
        this.Level_Of_Formalisation = Level_Of_Formalisation;
    }

    public String getBusiness_ManagedBy() {
        return Business_ManagedBy;
    }

    public void setBusiness_ManagedBy(String Business_ManagedBy) {
        this.Business_ManagedBy = Business_ManagedBy;
    }

    public String getLoanPurpose() {
        return LoanPurpose;
    }

    public void setLoanPurpose(String LoanPurpose) {
        this.LoanPurpose = LoanPurpose;
    }

    public double getDSCR() {
        return DSCR;
    }

    public void setDSCR(double DSCR) {
        this.DSCR = DSCR;
    }

    public int getTotal_Savings_Percentage() {
        return Total_Savings_Percentage;
    }

    public void setTotal_Savings_Percentage(int Total_Savings_Percentage) {
        this.Total_Savings_Percentage = Total_Savings_Percentage;
    }

    public int getAVSI() {
        return AVSI;
    }

    public void setAVSI(int AVSI) {
        this.AVSI = AVSI;
    }

    public int getAge_Of_Barrower_Score() {
        return Age_Of_Barrower_Score;
    }

    public void setAge_Of_Barrower_Score(int Age_Of_Barrower_Score) {
        this.Age_Of_Barrower_Score = Age_Of_Barrower_Score;
    }

    public int getYearsOfExperience_Score() {
        return YearsOfExperience_Score;
    }

    public void setYearsOfExperience_Score(int YearsOfExperience_Score) {
        this.YearsOfExperience_Score = YearsOfExperience_Score;
    }

    public int getRunningSince_Score() {
        return RunningSince_Score;
    }

    public void setRunningSince_Score(int RunningSince_Score) {
        this.RunningSince_Score = RunningSince_Score;
    }

    public int getCreditBeureau_History_Score() {
        return CreditBeureau_History_Score;
    }

    public void setCreditBeureau_History_Score(int CreditBeureau_History_Score) {
        this.CreditBeureau_History_Score = CreditBeureau_History_Score;
    }

    public int getHouse_Ownership_Score() {
        return House_Ownership_Score;
    }

    public void setHouse_Ownership_Score(int House_Ownership_Score) {
        this.House_Ownership_Score = House_Ownership_Score;
    }

    public int getBankingTransactions_Score() {
        return BankingTransactions_Score;
    }

    public void setBankingTransactions_Score(int BankingTransactions_Score) {
        this.BankingTransactions_Score = BankingTransactions_Score;
    }

    public int getLatest_House_Electricity_Payment_Score() {
        return Latest_House_Electricity_Payment_Score;
    }

    public void setLatest_House_Electricity_Payment_Score(int Latest_House_Electricity_Payment_Score) {
        this.Latest_House_Electricity_Payment_Score = Latest_House_Electricity_Payment_Score;
    }

    public int getLatest_Shop_Electricity_Payment_Score() {
        return Latest_Shop_Electricity_Payment_Score;
    }

    public void setLatest_Shop_Electricity_Payment_Score(int Latest_Shop_Electricity_Payment_Score) {
        this.Latest_Shop_Electricity_Payment_Score = Latest_Shop_Electricity_Payment_Score;
    }

    public int getBusinessSector_Score() {
        return BusinessSector_Score;
    }

    public void setBusinessSector_Score(int BusinessSector_Score) {
        this.BusinessSector_Score = BusinessSector_Score;
    }

    public int getBusinessPremise_Ownership_Score() {
        return BusinessPremise_Ownership_Score;
    }

    public void setBusinessPremise_Ownership_Score(int BusinessPremise_Ownership_Score) {
        this.BusinessPremise_Ownership_Score = BusinessPremise_Ownership_Score;
    }

    public int getBusinessLocation_Score() {
        return BusinessLocation_Score;
    }

    public void setBusinessLocation_Score(int BusinessLocation_Score) {
        this.BusinessLocation_Score = BusinessLocation_Score;
    }

    public int getLevel_Of_Formalisation_Score() {
        return Level_Of_Formalisation_Score;
    }

    public void setLevel_Of_Formalisation_Score(int Level_Of_Formalisation_Score) {
        this.Level_Of_Formalisation_Score = Level_Of_Formalisation_Score;
    }

    public int getBusiness_ManagedBy_Score() {
        return Business_ManagedBy_Score;
    }

    public void setBusiness_ManagedBy_Score(int Business_ManagedBy_Score) {
        this.Business_ManagedBy_Score = Business_ManagedBy_Score;
    }

    public int getLoanPurpose_Score() {
        return LoanPurpose_Score;
    }

    public void setLoanPurpose_Score(int LoanPurpose_Score) {
        this.LoanPurpose_Score = LoanPurpose_Score;
    }

    public int getDSCR_Score() {
        return DSCR_Score;
    }

    public void setDSCR_Score(int DSCR_Score) {
        this.DSCR_Score = DSCR_Score;
    }

    public int getTotal_Savings_Percentage_Score() {
        return Total_Savings_Percentage_Score;
    }

    public void setTotal_Savings_Percentage_Score(int Total_Savings_Percentage_Score) {
        this.Total_Savings_Percentage_Score = Total_Savings_Percentage_Score;
    }

    public int getAVSI_Score() {
        return AVSI_Score;
    }

    public void setAVSI_Score(int AVSI_Score) {
        this.AVSI_Score = AVSI_Score;
    }

    public double getTotal_Weighted_Score() {
        return Total_Weighted_Score;
    }

    public void setTotal_Weighted_Score(double Total_Weighted_Score) {
        this.Total_Weighted_Score = Total_Weighted_Score;
    }

    public double getCredit_Score() {
        return Credit_Score;
    }

    public void setCredit_Score(double Credit_Score) {
        this.Credit_Score = Credit_Score;
    }
    
    

    public void calculateCreditScores(){
        double d=0.0d;
        //I:Borrower Category
        //1:Age_Of_Barrower
        if(Age_Of_Barrower>25&&Age_Of_Barrower<=40){
            Age_Of_Barrower_Score=5;
            d=(Age_Of_Barrower_Score*3)/100d;
        }
        else if(Age_Of_Barrower>40&&Age_Of_Barrower<=50){
            Age_Of_Barrower_Score=4;
            d=(Age_Of_Barrower_Score*3)/100d;
        }
        else if(Age_Of_Barrower>18&&Age_Of_Barrower<=25){
            Age_Of_Barrower_Score=1;
            d=(Age_Of_Barrower_Score*3)/100d;
        }
        else if(Age_Of_Barrower>50&&Age_Of_Barrower<=55){
            Age_Of_Barrower_Score=2;
            d=(Age_Of_Barrower_Score*3)/100d;
        }
        else if(Age_Of_Barrower>55){
            Age_Of_Barrower_Score=1;
            d=(Age_Of_Barrower_Score*3)/100d;
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        //2:YearsOfExperience
        d=0.0d;
        if(YearsOfExperience>5){
            YearsOfExperience_Score=5;
            d=(YearsOfExperience_Score*1.5)/100d;
        }
        else if(YearsOfExperience>3&&YearsOfExperience<=5){
            YearsOfExperience_Score=4;
            d=(YearsOfExperience_Score*1.5)/100d;
        }
        else if(YearsOfExperience>2&&YearsOfExperience<=3){
            YearsOfExperience_Score=3;
            d=(YearsOfExperience_Score*1.5)/100d;
        }
        else if(YearsOfExperience<2){
            YearsOfExperience_Score=0;
            d=(YearsOfExperience_Score*1.5)/100d;
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        //3:RunningSince
        d=0.0d;
        if(RunningSince>5){
            RunningSince_Score=5;
            d=(RunningSince_Score*1.5)/100d;
        }
        else if(RunningSince>3&&RunningSince<=5){
            RunningSince_Score=4;
            d=(RunningSince_Score*1.5)/100d;
        }
        else if(RunningSince>2&&RunningSince<=3){
            RunningSince_Score=3;
            d=(RunningSince_Score*1.5)/100d;
        }
        else if(RunningSince<2){
            RunningSince_Score=0;
            d=(RunningSince_Score*1.5)/100d;
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        //4:CreditBeureau_History
        d=0.0d;
        if("twoloanDelayed".equalsIgnoreCase(CreditBeureau_History)){
            CreditBeureau_History_Score=5;
            d=(CreditBeureau_History_Score*15)/100d;
        }
        else if("oneloanDelayed".equalsIgnoreCase(CreditBeureau_History)){
            CreditBeureau_History_Score=5;
            d=(CreditBeureau_History_Score*15)/100d;
        }
        else if("onlyOneDelayed".equalsIgnoreCase(CreditBeureau_History)){
            CreditBeureau_History_Score=4;
            d=(CreditBeureau_History_Score*15)/100d;
        }
        else if("onlytwoDelayed".equalsIgnoreCase(CreditBeureau_History)){
            CreditBeureau_History_Score=2;
            d=(CreditBeureau_History_Score*15)/100d;
        }
        else if("noRecord".equalsIgnoreCase(CreditBeureau_History)){
            CreditBeureau_History_Score=2;
            d=(CreditBeureau_History_Score*15)/100d;
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        //5:House_Ownership
        d=0.0d;
        if("Own".equalsIgnoreCase(House_Ownership)){
            if("Self".equalsIgnoreCase(Owned_Details)||"Spouse".equalsIgnoreCase(Owned_Details)){
                House_Ownership_Score=5;
                d=(House_Ownership_Score*3)/100d;
            }
            else if("Children".equalsIgnoreCase(Owned_Details)||"Parents".equalsIgnoreCase(Owned_Details)||"grandparents".equalsIgnoreCase(Owned_Details)){
                House_Ownership_Score=4;
                d=(House_Ownership_Score*3)/100d;
            }
            
        }
        else if("Rented".equalsIgnoreCase(House_Ownership)){
            if(ResidingIn_CurrentHouse_Since>=5){
                House_Ownership_Score=3;
                d=(House_Ownership_Score*3)/100d;
            }
            else if(ResidingIn_CurrentHouse_Since>=2&&ResidingIn_CurrentHouse_Since<5){
                House_Ownership_Score=2;
                d=(House_Ownership_Score*3)/100d;
            }
            else if(ResidingIn_CurrentHouse_Since>=1&&ResidingIn_CurrentHouse_Since<2){
                House_Ownership_Score=1;
                d=(House_Ownership_Score*3)/100d;
            }
            else if(ResidingIn_CurrentHouse_Since<1){
                House_Ownership_Score=0;
                d=(House_Ownership_Score*3)/100d;
            }
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        //6:BankingTransactions
        d=0.0d;
        if("regular".equalsIgnoreCase(BankingTransactions)){
            BankingTransactions_Score=5;
            d=(BankingTransactions_Score*3)/100d;
        }
        else if("Irregular1".equalsIgnoreCase(BankingTransactions)){
            BankingTransactions_Score=4;
            d=(BankingTransactions_Score*3)/100d;
        }
        else if("Irregular2".equalsIgnoreCase(BankingTransactions)){
            BankingTransactions_Score=3;
            d=(BankingTransactions_Score*3)/100d;
        }
        else if("Irregular3".equalsIgnoreCase(BankingTransactions)){
            BankingTransactions_Score=2;
            d=(BankingTransactions_Score*3)/100d;
        }
        else if("Dormat".equalsIgnoreCase(BankingTransactions)||"noBankAccount".equalsIgnoreCase(BankingTransactions)){
            BankingTransactions_Score=1;
            d=(BankingTransactions_Score*3)/100d;
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        //7:Latest_House_Electricity_Payment
        d=0.0d;
        if("Paidontime".equalsIgnoreCase(Latest_House_Electricity_Payment)){
            Latest_House_Electricity_Payment_Score=5;
            d=(Latest_House_Electricity_Payment_Score*1.5)/100d;
        }
        else if("Paidlastmonthbill".equalsIgnoreCase(Latest_House_Electricity_Payment)){
            Latest_House_Electricity_Payment_Score=4;
            d=(Latest_House_Electricity_Payment_Score*1.5)/100d;
        }
        else if("Datanotavailable".equalsIgnoreCase(Latest_House_Electricity_Payment)){
            Latest_House_Electricity_Payment_Score=2;
            d=(Latest_House_Electricity_Payment_Score*1.5)/100d;
        }
        else if("Notpaidontimegant".equalsIgnoreCase(Latest_House_Electricity_Payment)){
            Latest_House_Electricity_Payment_Score=0;
            d=(Latest_House_Electricity_Payment_Score*1.5)/100d;
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        //8:Latest_Shop_Electricity_Payment
        d=0.0d;
        if("Paidontime".equalsIgnoreCase(Latest_Shop_Electricity_Payment)){
            Latest_Shop_Electricity_Payment_Score=5;
            d=(Latest_Shop_Electricity_Payment_Score*1.5)/100d;
        }
        else if("Paidlastmonthbill".equalsIgnoreCase(Latest_Shop_Electricity_Payment)){
            Latest_Shop_Electricity_Payment_Score=4;
            d=(Latest_Shop_Electricity_Payment_Score*1.5)/100d;
        }
        else if("Datanotavailable".equalsIgnoreCase(Latest_Shop_Electricity_Payment)){
            Latest_Shop_Electricity_Payment_Score=2;
            d=(Latest_Shop_Electricity_Payment_Score*1.5)/100d;
        }
        else if("Notpaidontimegant".equalsIgnoreCase(Latest_Shop_Electricity_Payment)){
            Latest_Shop_Electricity_Payment_Score=0;
            d=(Latest_Shop_Electricity_Payment_Score*1.5)/100d;
        }
        Borrower_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        Total_Weighted_Score+=Borrower_Weighted_Score;
        logger.info("Borrower_Weighted_Score="+Borrower_Weighted_Score);
        logger.info("Total_Weighted_Score="+Total_Weighted_Score);
        if(Borrower_Weighted_Score==0)
            return;
        //II:Business Category
        //9:BusinessSector
        d=0.0d;
        if("Wholesale".equalsIgnoreCase(BusinessSector)){
            BusinessSector_Score=5;
            d=(BusinessSector_Score*4)/100d;
        }
        else if("Retail".equalsIgnoreCase(BusinessSector)){
            BusinessSector_Score=4;
            d=(BusinessSector_Score*4)/100d;
        }
        else if("Services".equalsIgnoreCase(BusinessSector)){
            BusinessSector_Score=4;
            d=(BusinessSector_Score*4)/100d;
        }
        else if("Manufacturing".equalsIgnoreCase(BusinessSector)){
            BusinessSector_Score=3;
            d=(BusinessSector_Score*4)/100d;
        }
        else if("Other".equalsIgnoreCase(BusinessSector)){
            BusinessSector_Score=3;
            d=(BusinessSector_Score*4)/100d;
        }
        Business_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Business_Weighted_Score="+Business_Weighted_Score);
        //10:BusinessPremise_Ownership
        d=0.0d;
        if("Owned".equalsIgnoreCase(BusinessPremise_Ownership)){
            BusinessPremise_Ownership_Score=5;
            d=(BusinessPremise_Ownership_Score*6)/100d;
        }
        else if("Rented".equalsIgnoreCase(BusinessPremise_Ownership)){
            if(IfRented_Since_HowManyYears>=5){
                House_Ownership_Score=4;
                d=(House_Ownership_Score*3)/100d;
            }
            else if(IfRented_Since_HowManyYears>=3&&IfRented_Since_HowManyYears<5){
                House_Ownership_Score=3;
                d=(House_Ownership_Score*3)/100d;
            }
            else if(IfRented_Since_HowManyYears>=2&&IfRented_Since_HowManyYears<5){
                House_Ownership_Score=2;
                d=(House_Ownership_Score*3)/100d;
            }
            else if(IfRented_Since_HowManyYears<2){
                House_Ownership_Score=1;
                d=(House_Ownership_Score*3)/100d;
            }
        }
        Business_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Business_Weighted_Score="+Business_Weighted_Score);
        //11:BusinessLocation
        d=0.0d;
        if("coreBussiness".equalsIgnoreCase(BusinessLocation)){
            BusinessLocation_Score=5;
            d=(BusinessLocation_Score*2)/100d;
        }
        else if("majorMarket".equalsIgnoreCase(BusinessLocation)){
            BusinessLocation_Score=4;
            d=(BusinessLocation_Score*2)/100d;
        }
        else if("smallMarket".equalsIgnoreCase(BusinessLocation)){
            BusinessLocation_Score=3;
            d=(BusinessLocation_Score*2)/100d;
        }
        else if("largePublic".equalsIgnoreCase(BusinessLocation)){
            BusinessLocation_Score=2;
            d=(BusinessLocation_Score*2)/100d;
        }
        else if("servingHundreds".equalsIgnoreCase(BusinessLocation)){
            BusinessLocation_Score=1;
            d=(BusinessLocation_Score*2)/100d;
        }
        else if("streetServing".equalsIgnoreCase(BusinessLocation)){
            BusinessLocation_Score=0;
            d=(BusinessLocation_Score*2)/100d;
        }
        Business_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Business_Weighted_Score="+Business_Weighted_Score);
        //12:Level_Of_Formalisation
        d=0.0d;
        if("Registered1".equalsIgnoreCase(Level_Of_Formalisation)){
            Level_Of_Formalisation_Score=5;
            d=(Level_Of_Formalisation_Score*2)/100d;
        }
        else if("Registered2".equalsIgnoreCase(Level_Of_Formalisation)){
            Level_Of_Formalisation_Score=4;
            d=(Level_Of_Formalisation_Score*2)/100d;
        }
        else if("Registered3".equalsIgnoreCase(Level_Of_Formalisation)){
            Level_Of_Formalisation_Score=3;
            d=(Level_Of_Formalisation_Score*2)/100d;
        }
        else if("Registered4".equalsIgnoreCase(Level_Of_Formalisation)){
            Level_Of_Formalisation_Score=2;
            d=(Level_Of_Formalisation_Score*2)/100d;
        }
        else if("Registered5".equalsIgnoreCase(Level_Of_Formalisation)){
            Level_Of_Formalisation_Score=2;
            d=(Level_Of_Formalisation_Score*2)/100d;
        }
        else if("Registered6".equalsIgnoreCase(Level_Of_Formalisation)){
            Level_Of_Formalisation_Score=1;
            d=(Level_Of_Formalisation_Score*2)/100d;
        }
        Business_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Business_Weighted_Score="+Business_Weighted_Score);
        //13:Business_ManagedBy
        d=0.0d;
        if("family".equalsIgnoreCase(Business_ManagedBy)){
            Business_ManagedBy_Score=5;
            d=(Business_ManagedBy_Score*4)/100d;
        }
        else if("self".equalsIgnoreCase(Business_ManagedBy)){
            Business_ManagedBy_Score=4;
            d=(Business_ManagedBy_Score*4)/100d;
        }
        else if("employees".equalsIgnoreCase(Business_ManagedBy)){
            Business_ManagedBy_Score=2;
            d=(Business_ManagedBy_Score*4)/100d;
        }
        else if("others".equalsIgnoreCase(Business_ManagedBy)){
            Business_ManagedBy_Score=0;
            d=(Business_ManagedBy_Score*4)/100d;
        }
        Business_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Business_Weighted_Score="+Business_Weighted_Score);
        //14:LoanPurpose
        d=0.0d;
        if("fixedAssets".equalsIgnoreCase(LoanPurpose)){
            LoanPurpose_Score=5;
            d=(LoanPurpose_Score*2)/100d;
        }
        else if("currentAssets".equalsIgnoreCase(LoanPurpose)){
            LoanPurpose_Score=4;
            d=(LoanPurpose_Score*2)/100d;
        }
        else if("renovationofBussiness".equalsIgnoreCase(LoanPurpose)){
            LoanPurpose_Score=3;
            d=(LoanPurpose_Score*2)/100d;
        }
        else if("BusinessSameLocation".equalsIgnoreCase(LoanPurpose)){
            LoanPurpose_Score=2;
            d=(LoanPurpose_Score*2)/100d;
        }
        else if("BusinessDifferentLocation".equalsIgnoreCase(LoanPurpose)){
            LoanPurpose_Score=0;
            d=(LoanPurpose_Score*2)/100d;
        }
        Business_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        Total_Weighted_Score+=Business_Weighted_Score;
        logger.info("Business_Weighted_Score="+Business_Weighted_Score);
        logger.info("Total_Weighted_Score="+Total_Weighted_Score);
        if(Business_Weighted_Score==0)
            return;
        //III:Capacity Category
        //15:DSCR
        d=0.0d;
        if(DSCR>=4){
            DSCR_Score=5;
            d=(DSCR_Score*26)/100d;
        }
        else if(DSCR>=3.49&&DSCR<=3.99){
            DSCR_Score=4;
            d=(DSCR_Score*26)/100d;
        }
        else if(DSCR>=3.0&&DSCR<3.49){
            DSCR_Score=3;
            d=(DSCR_Score*26)/100d;
        }
        else if(DSCR>=2.49&&DSCR<=2.99){
            DSCR_Score=2;
            d=(DSCR_Score*26)/100d;
        }
        else if(DSCR>=2&&DSCR<2.49){
            DSCR_Score=1;
            d=(DSCR_Score*26)/100d;
        }
        Capacity_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        logger.debug("Capacity_Weighted_Score="+Capacity_Weighted_Score);
        //16:Total_Savings_Percentage
        d=0.0d;
        if(Total_Savings_Percentage>75){
            Total_Savings_Percentage_Score=5;
            d=(Total_Savings_Percentage_Score*14)/100d;
        }
        else if(Total_Savings_Percentage>50&&Total_Savings_Percentage<=75){
            Total_Savings_Percentage_Score=4;
            d=(Total_Savings_Percentage_Score*14)/100d;
        }
        else if(Total_Savings_Percentage>25&&Total_Savings_Percentage<=50){
            Total_Savings_Percentage_Score=3;
            d=(Total_Savings_Percentage_Score*14)/100d;
        }
        else if(Total_Savings_Percentage>=1&&Total_Savings_Percentage<=25){
            Total_Savings_Percentage_Score=2;
            d=(Total_Savings_Percentage_Score*14)/100d;
        }
        else if(Total_Savings_Percentage<1){
            Total_Savings_Percentage_Score=1;
            d=(Total_Savings_Percentage_Score*14)/100d;
        }
        Capacity_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        Total_Weighted_Score+=Capacity_Weighted_Score;
        logger.info("Capacity_Weighted_Score="+Capacity_Weighted_Score);
        logger.info("Total_Weighted_Score="+Total_Weighted_Score);
        if(Capacity_Weighted_Score==0)
            return;
        //IV:Capital Category
        //17:AVSI
        d=0.0d;
        if(AVSI>=100){
            AVSI_Score=5;
            d=(AVSI_Score*10)/100d;
        }
        else if(AVSI>=75&&AVSI<=99){
            AVSI_Score=4;
            d=(AVSI_Score*10)/100d;
        }
        else if(AVSI>=50&&AVSI<=74){
            AVSI_Score=3;
            d=(AVSI_Score*10)/100d;
        }
        else if(AVSI>=25&&AVSI<=49){
            AVSI_Score=2;
            d=(AVSI_Score*10)/100d;
        }
        else if(AVSI<25){
            AVSI_Score=1;
            d=(AVSI_Score*10)/100d;
        }
        Capital_Weighted_Score+=Math.round(d * 100.0) / 100.0;
        Total_Weighted_Score+=Capital_Weighted_Score;
        logger.info("Capital_Weighted_Score="+Capital_Weighted_Score);
        logger.info("Total_Weighted_Score="+Total_Weighted_Score);
        if(Capital_Weighted_Score==0)
            return;
        Credit_Score=(Total_Weighted_Score*1000)/5;
        Total_Weighted_Score=Math.round(Total_Weighted_Score * 100.0) / 100.0;
        Credit_Score=Math.round(Credit_Score * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "AppraisalCreditScore{" + "Age_Of_Barrower=" + Age_Of_Barrower + ", YearsOfExperience=" + YearsOfExperience + ", RunningSince=" + RunningSince + ", CreditBeureau_History=" + CreditBeureau_History + ", House_Ownership=" + House_Ownership + ", Owned_Details=" + Owned_Details + ", ResidingIn_CurrentHouse_Since=" + ResidingIn_CurrentHouse_Since + ", BankingTransactions=" + BankingTransactions + ", Latest_House_Electricity_Payment=" + Latest_House_Electricity_Payment + ", Latest_Shop_Electricity_Payment=" + Latest_Shop_Electricity_Payment + ", BusinessSector=" + BusinessSector + ", BusinessPremise_Ownership=" + BusinessPremise_Ownership + ", IfRented_Since_HowManyYears=" + IfRented_Since_HowManyYears + ", BusinessLocation=" + BusinessLocation + ", Level_Of_Formalisation=" + Level_Of_Formalisation + ", Business_ManagedBy=" + Business_ManagedBy + ", LoanPurpose=" + LoanPurpose + ", DSCR=" + DSCR + ", Total_Savings_Percentage=" + Total_Savings_Percentage + ", AVSI=" + AVSI + ", Age_Of_Barrower_Score=" + Age_Of_Barrower_Score + ", YearsOfExperience_Score=" + YearsOfExperience_Score + ", RunningSince_Score=" + RunningSince_Score + ", CreditBeureau_History_Score=" + CreditBeureau_History_Score + ", House_Ownership_Score=" + House_Ownership_Score + ", BankingTransactions_Score=" + BankingTransactions_Score + ", Latest_House_Electricity_Payment_Score=" + Latest_House_Electricity_Payment_Score + ", Latest_Shop_Electricity_Payment_Score=" + Latest_Shop_Electricity_Payment_Score + ", BusinessSector_Score=" + BusinessSector_Score + ", BusinessPremise_Ownership_Score=" + BusinessPremise_Ownership_Score + ", BusinessLocation_Score=" + BusinessLocation_Score + ", Level_Of_Formalisation_Score=" + Level_Of_Formalisation_Score + ", Business_ManagedBy_Score=" + Business_ManagedBy_Score + ", LoanPurpose_Score=" + LoanPurpose_Score + ", DSCR_Score=" + DSCR_Score + ", Total_Savings_Percentage_Score=" + Total_Savings_Percentage_Score + ", AVSI_Score=" + AVSI_Score + ", Total_Weighted_Score=" + Total_Weighted_Score + ", Credit_Score=" + Credit_Score + '}';
    }

    
    
    
    
}
