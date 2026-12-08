/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;


import com.uniphore.base64Coder.Base64Coder;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Suresh
 */
@XmlRootElement(name="Loan_Origination")
public class UBITempLoanOriginationResponse {
    private String designation;
    private String loginId;
    private String password;
    
    private String status;
    private String reason;
    
    private String productCode;
    private String tempApplicationNo;
    private String dbAction;
    private String applicationNo;
    private String groupId;
    private String groupName;
    private String custInfo;
    private String newCust;
    private String subkId;
    private String sbAccNo;
    private String custId;
    private String BcoMobile;
    private String BcoPin;
    private String savingACInfo;
    private String bcoId;
    private String bcoName;
    //step2
    private String custTitle;
    private String custTitleCode;
    private String appl1Name;
    private String cibilId;
    private String cibilScore;
    private String appl1Age;
    private String custTypeCode;
    private String familyExp;
    private String jlgGroupName;
    private String jlgLeader;
//    private String familySust;
//    private String appl1Careof;
//    private String mobileChrgs;
    private String permHouseNo;
//    private String internetChrgs;
    private String permStreetNo;
//    private String televChrgs;
    private String permLandMark;
//    private String fuelChrgs;
    private String permVillCity;
//    private String electrBill;
    private String permDistrict;
//    private String studyExp;
    private String permState;
    private String blockCode;
//    private String insurancePrem;
    private String permPinCode;
    private String applicantAddress;
    private String nomineeDetails;
    private String srcOfIncomeCode;
//    private String networthCode;
//    private String annualTurnoverCode;
    private String annualIncomeCode;
    private String maritalStatutCode;
    private String glSubheadCode;
    private String constitutionCode;
    private String casteCode;
    private String communityCode;
    private String schemeCode;
    private String introducerStatusCode;
    private String appl1Address;
//    private String panchTax;
    private String telephone;
//    private String miscExp;
    private String mobileNo;
//    private String totalyrlyfamExp;
    private String yrlySurplus;
    private String idProof;
    private String idProofImage;
    private String idProofImagePath;
    private String avgWeeklySurplus;
    private String addressProof;
    private String addressProofImage;
    private String addressProofImagePath;
    private String loanAmount;
    private String pmsbyPmjjbyCovrg;
    private String approachFor;
    private String pmsbyPmjjbyValidity;
    private String presentFinancer;
    private String appl1Occupation;
    private String repayPeriod;
    private String apprxyrlyApp1Income;
    private String weeklyInstalment;
    private String familyMembsOccupation;
    private String bankMitraRemarks;
//    private String yrlyOthFamilyMembIncome;
    private String bankManagRemarks;
//    private String totalYrlyFamilyIncome;
    private String SexofApplicant;
    private String intRate;
    //step3
    private String bcRecomendation;
    private String bcRemarks;
    //step4
    private String newSubkId;
    private String appl1Image;
    private String appl1ImagePath;
    private String permHusFathName;
    private String permRelType;
    private String permTelephone;
    private String commHusFathName;
    private String commRelationType;
    private String commHouseNo;
    private String commStreetNo;
    private String commLandMark;
    private String commVillCity;
    private String commDistrict;
    private String commState;
    private String commPinCode;
    private String commTelephone;
    private String areaVillageCode;
    private String areaBlockCode;
    private String areaDistCode;
    private String areaStateCode;
    private String fhgType;
    private String fhgName;
    private String operationMode;
    private String sex;
    private String panGirNo;
    private String dobDate;
    private String category;
    private String qualification;
    private String eStatement;
    private String houseLoan;
    private String chequeBook;
    private String vehicleLoan;
    private String mobileBanking;
    private String mutualFund;
    private String internetBanking;
    private String lifeInsurance;
    private String creditCard;
    private String pension;
    private String addOnOthers;
    private String addOnOthersDesc;
    private String crossSellOthers;
    private String crossSellOthersDesc;
    private String atmRequest;
    private String smsAlert;
    private String emailId;
    private String idProofType;
    private String addressProofType;
    private String runningSince;
    private String yearsofExp;
    //step5
    private String introducerTitle;
    private String introducerName;
    private String introducerCustId;
    private String introducerAccNo;
    private String introducerKnownYear;
    //step6
    private String nomineeAccNature;
    private String nomineeAge;
    private String nomineeAccNo;
    private String nomineeDob;
    private String nomineeAdDetails;
    private String nomineeGaurdianName;
    private String nomineeName;
    private String nomineeAddress;
    private String nomineeGuardianAge;
    private String nomineeRelation;
    private String nomineeGuardianAdd;
    private String minorNomiGuarTitle;
    private String minorNomiGuarName;
    private String minorNomiGuarAge;
    private String minorNomiGuarRelType;
    private String minorNomiGuarRelCode;
    private String nomineeCity;
    //step7
    private String witness1Name;
    private String witness2Name;
    private String witness1Add;
    private String witness2Add;
    private String witness1Place;
    private String witness2Place;
    private String witness1Telephone;
    private String witness2Telephone;
    //step8
    private String appl2Name;
    private String appl2Pincode;
    private String appl2FhgName;
    private String appl2Telephone;
    private String appl2Careof;
    private String appl2Mobile;
    private String appl2HouseNo;
    private String appl2Sex;
    private String appl2StreetNo;
    private String appl2Dob;
    private String appl2Landmark;
    private String appl2Occupation;
    private String appl2VillCity;
    private String appl2Category;
    private String appl2District;
    private String appl2IdProof;
    private String appl2State;
    private String appl2AddProof;
    //step-9
    private String rightThumb;
    private String rightIndex;
    private String rightMiddle;
    private String rightRing;
    private String rightSmall;
    private String leftThumb;
    private String leftIndex;
    private String leftMiddle;
    private String leftRing;
    private String leftSmall;
    private String custPin;
    private String confirmCustPin;
    //step10
    private String familyMemb1Name;
    private String familyMemb1Relation;
    private String familyMemb1Sex;
    private String familyMemb1Age;
    private String familyMemb1Occup;
    private String familyMemb1Qualification;
    private String familyMemb2Name;
    private String familyMemb2Relation;
    private String familyMemb2Sex;
    private String familyMemb2Age;
    private String familyMemb2Occup;
    private String familyMemb2Qualification;
    private String familyMemb3Name;
    private String familyMemb3Relation;
    private String familyMemb3Sex;
    private String familyMemb3Age;
    private String familyMemb3Occup;
    private String familyMemb3Qualification;
    private String liveStock;
    private String agrlImpl;
    private String activity;
    private String assetVehicle;
    private String loanReuired;
    private String assetAnyOther;
    private String loanAccNomineeName;
    private String loanSource;
    private String loanAccNomineeRelation;
    private String loanPurpose;
    private String subkLoanPurpose;
    private String loanAccNomineeAge;
    private String amountBorrowed;
    private String loanAmountDue;
    private String loanAccNomineeResident;
    private String subSectorCode;
    private String activityCode;
    private String isFPCaptured;
    private String loanschemeCODE;
    //step11
    private String collateralCode;
    private String collateralGroup;
    private String collateralClass;
    private String solIdCode;
    private String loanAmountSanctioned;
    private String noOfInstalments;
    private String interestRateSanctioned;
    private String instalmentAmount;
    private String industryTypeCode;
    private String Education;
    // newly added
    private String permSubDistrict;
    private String commSubDistrict;
    private String permVillage;
    private String commVillage;
    
    private String HouseLoc_Latitude;
    private String HouseLoc_Longitude;
    private String BusinessLoc_Latitude;
    private String BusinessLoc_Longitude;
    
    private String ekyc_AuthCode;
    private String ekyc_createdDatetime;
    private String ekyc_ApplicantPhoto;
    
    @XmlElement(name="Designation")
    public String getDesignation() {
        if(designation!=null)
        return (designation);
        else
          return null;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @XmlElement(name="LoginId")
    public String getLoginId() {
         if(loginId!=null)
        return (loginId);
         else
          return null;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    @XmlElement(name="Password")
    public String getPassword() {
         if(password!=null)
        return (password);
         else
          return null;
    }

    public void setPassword(String password) {
        this.password = password;
    }  

    @XmlElement(name="Status")
    public String getStatus() {
        if(status!=null)
            return (status);
        else
          return null;  
    }

    public void setStatus(String status) {
        this.status=setData(this.status,status);
    }

    @XmlElement(name="Reason")
    public String getReason() {
        if(reason!=null)
            return (reason);
        else
          return null;
    }

    public void setReason(String reason) {
        this.reason=setData(this.reason,reason);
    }

    @XmlElement(name="")
    public String getLoanAmountSanctioned() {
        if(loanAmountSanctioned!=null)
            return (loanAmountSanctioned);
        else
          return null;
       
    }

    public void setLoanAmountSanctioned(String loanAmountSanctioned) {
         this.loanAmountSanctioned=setData(this.loanAmountSanctioned,loanAmountSanctioned);
    }
    
    @XmlElement(name="")
    public String getNoOfInstalments() {
        if(noOfInstalments!=null)
            return (noOfInstalments);
        else
          return null;
        
    }

    public void setNoOfInstalments(String noOfInstalments) {
        this.noOfInstalments=setData(this.noOfInstalments,noOfInstalments);
    }

    @XmlElement(name="")
    public String getInterestRateSanctioned() {
        if(interestRateSanctioned!=null)
            return (interestRateSanctioned);
        else
          return null;
       
    }

    public void setInterestRateSanctioned(String interestRateSanctioned) {
        this.interestRateSanctioned=setData(this.interestRateSanctioned,interestRateSanctioned);
    }

    @XmlElement(name="")
    public String getInstalmentAmount() {
        if(instalmentAmount!=null)
            return (instalmentAmount);
        else
          return null;
       
    }

    public void setInstalmentAmount(String instalmentAmount) {
        this.instalmentAmount=setData(this.instalmentAmount,instalmentAmount);
    }

    @XmlElement(name="ProductCode")
    public String getProductCode() {
        if(this.productCode!=null){
            //System.out.println("In Model get Temp ID="+tempApplicationNo);
            return (this.productCode);
        }else
        {
          return null;
        }
    }

    public void setProductCode(String productCode) {
        this.productCode=setData(this.productCode,productCode);
    }
    
    @XmlElement(name="TempApplicationId")
    public String getTempApplicationNo() {
        if(this.tempApplicationNo!=null){
            //System.out.println("In Model get Temp ID="+tempApplicationNo);
            return (this.tempApplicationNo);
        }else
        {
          return null;
        }
        
    }

    public void setTempApplicationNo(String tempApplicationNo) {
        this.tempApplicationNo=setData(this.tempApplicationNo,tempApplicationNo);
    }
    
    /**
     * @return the dbAction
     */
    @XmlElement(name="DB_ACTION")
    public String getDbAction() {
        if(dbAction!=null)
            return (dbAction);
        else
          return null;
        
    }

    /**
     * @return the applicationNo
     */
    @XmlElement(name="ApplicationId")
    public String getApplicationNo() {
        if(applicationNo!=null)
            return (applicationNo);
        else
          return null;
       
    }

    /**
     * @return the groupId
     */
    @XmlElement(name="")
    public String getGroupId() {
        if(groupId!=null)
            return (groupId);
        else
          return null;
        
    }

    /**
     * @return the groupName
     */
    @XmlElement(name="")
    public String getGroupName() {
        if(groupName!=null)
            return (groupName);
        else
          return null;
        
    }

    /**
     * @return the custInfo
     */
    @XmlElement(name="")
    public String getCustInfo() {
        if(custInfo!=null)
            return (custInfo);
        else
          return null;
        
    }

    /**
     * @return the newCust
     */
    @XmlElement(name="")
    public String getNewCust() {
        if(newCust!=null)
            return (newCust);
        else
          return null;
       
    }

    /**
     * @return the subkId
     */
    @XmlElement(name="SubKId")
    public String getSubkId() {
        if(subkId!=null)
            return (subkId);
        else
          return null;
       
    }

    /**
     * @return the sbAccNo
     */
    @XmlElement(name="Saving_AccNo")
    public String getSbAccNo() {
        if(sbAccNo!=null)
            return (sbAccNo);
        else
          return null;
        
    }

    /**
     * @return the custId
     */
    @XmlElement(name="Customer_ID")
    public String getCustId() {
        if(custId!=null)
            return (custId);
        else
          return null;
        
    }

    /**
     * @return the BcoMobile
     */
    @XmlElement(name="BCO_MobileNo")
    public String getBcoMobile() {
        if(BcoMobile!=null)
            return (BcoMobile);
        else
          return null;
       
    }

    /**
     * @return the BcoPin
     */
    @XmlElement(name="")
    public String getBcoPin() {
        if(BcoPin!=null)
            return (BcoPin);
        else
          return null;
        
    }

    /**
     * @return the savingACInfo
     */
    @XmlElement(name="SavingACInfo")
    public String getSavingACInfo() {
        if(savingACInfo!=null)
            return (savingACInfo);
        else
          return null;
        
    }

    /**
     * @return the bcoId
     */
    @XmlElement(name="")
    public String getBcoId() {
        if(bcoId!=null)
            return (bcoId);
        else
          return null;
        
    }

    /**
     * @return the bcoName
     */
    @XmlElement(name="")
    public String getBcoName() {
        if(bcoName!=null)
            return (bcoName);
        else
          return null;
        
    }

    /**
     * @return the custTitle
     */
    @XmlElement(name="")
    public String getCustTitle() {
        if(custTitle!=null)
            return (custTitle);
        else
          return null;
        
    }

    /**
     * @return the custTitleCode
     */
    @XmlElement(name="Cust_Title_CODE")
    public String getCustTitleCode() {
        if(custTitleCode!=null)
            return (custTitleCode);
        else
          return null;
       
    }

    /**
     * @return the appl1Name
     */
    @XmlElement(name="ApplicantName")
    public String getAppl1Name() {
        if(appl1Name!=null)
            return (appl1Name);
        else
          return null;
        
    }
    
    @XmlElement(name="CibilId")
     public String getCibilId() {
        return cibilId;
    }

    public void setCibilId(String cibilId) {
        this.cibilId = cibilId;
    }
    
    @XmlElement(name="CibilScore")
    public String getCibilScore() {
        return cibilScore;
    }

    public void setCibilScore(String cibilScore) {
        this.cibilScore = cibilScore;
    }
    
    /**
     * @return the custTypeCode
     */
    @XmlElement(name="Cust_Type_CODE")
    public String getCustTypeCode() {
        if(custTypeCode!=null)
            return (custTypeCode);
        else
          return null;
       
    }

    /**
     * @return the familyExp
     */
    @XmlElement(name="FamilyExpenditure")
    public String getFamilyExp() {
        if(familyExp!=null)
            return (familyExp);
        else
          return null;
       
    }

    /**
     * @return the jlgGroupName
     */
    @XmlElement(name="")
    public String getJlgGroupName() {
        if(jlgGroupName!=null)
            return (jlgGroupName);
        else
          return null;
       
    }

    /**
     * @return the jlgLeader
     */
    @XmlElement(name="GroupLeaderName")
    public String getJlgLeader() {
        if(jlgLeader!=null)
            return (jlgLeader);
        else
          return null;
       
    }

    /**
     * @return the familySust
     */
//    public String getFamilySust() {
//        return familySust;
//    }

    /**
     * @return the appl1Careof
     */
//    public String getAppl1Careof() {
//        return appl1Careof;
//    }
    /**
     * @return the mobileChrgs
     */
//    public String getMobileChrgs() {
//        return mobileChrgs;
//    }

    /**
     * @return the permHouseNo
     */
    @XmlElement(name="PermHouseNoName")
    public String getPermHouseNo() {
        if(permHouseNo!=null)
            return (permHouseNo);
        else
          return null;
        
    }

    /**
     * @return the internetChrgs
     */
//    public String getInternetChrgs() {
//        return internetChrgs;
//    }

    /**
     * @return the permStreetNo
     */
    @XmlElement(name="PermStreetNoName")
    public String getPermStreetNo() {
        if(permStreetNo!=null)
            return (permStreetNo);
        else
          return null;
       
    }

    /**
     * @return the televChrgs
     */
//    public String getTelevChrgs() {
//        return televChrgs;
//    }

    /**
     * @return the permLandMark
     */
    @XmlElement(name="PermLandMark")
    public String getPermLandMark() {
        if(permLandMark!=null)
            return (permLandMark);
        else
          return null;
       
    }

    /**
     * @return the fuelChrgs
     */
//    public String getFuelChrgs() {
//        return fuelChrgs;
//    }

    /**
     * @return the permVillCity
     */
    @XmlElement(name="Permanent_City_CODE")
    public String getPermVillCity() {
        if(permVillCity!=null)
            return (permVillCity);
        else
          return null;
       
    }

    /**
     * @return the electrBill
     */
//    public String getElectrBill() {
//        return electrBill;
//    }

    /**
     * @return the permDistrict
     */
    @XmlElement(name="PermDistrict")
    public String getPermDistrict() {
        if(permDistrict!=null)
            return (permDistrict);
        else
          return null;
       
    }

    /**
     * @return the studyExp
     */
//    public String getStudyExp() {
//        return studyExp;
//    }

    /**
     * @return the permState
     */
    @XmlElement(name="Permanent_State_CODE")
    public String getPermState() {
        if(permState!=null)
            return (permState);
        else
          return null;
        
    }

    /**
     * @return the blockCode
     */
    @XmlElement(name="")
    public String getBlockCode() {
        if(blockCode!=null)
            return (blockCode);
        else
          return null;
        
    }

    /**
     * @return the insurancePrem
     */
//    public String getInsurancePrem() {
//        return insurancePrem;
//    }

    /**
     * @return the permPinCode
     */
    @XmlElement(name="Permanent_Pincode")
    public String getPermPinCode() {
        if(permPinCode!=null)
            return (permPinCode);
        else
          return null;
       
    }

    /**
     * @return the applicantAddress
     */
    @XmlElement(name="")
    public String getApplicantAddress() {
        if(applicantAddress!=null)
            return (applicantAddress);
        else
          return null;
        
    }

    /**
     * @return the nomineeDetails
     */
    @XmlElement(name="LoanACNomineeDetails")
    public String getNomineeDetails() {
        if(nomineeDetails!=null)
            return (nomineeDetails);
        else
          return null;
        
    }

    /**
     * @return the srcOfIncomeCode
     */
    @XmlElement(name="SRCofIncome_CODE")
    public String getSrcOfIncomeCode() {
        if(srcOfIncomeCode!=null)
            return (srcOfIncomeCode);
        else
          return null;
        
    }

    /**
     * @return the networthCode
     */
//    public String getNetworthCode() {
//        return networthCode;
//    }

    /**
     * @return the annualTurnoverCode
     */
//    public String getAnnualTurnoverCode() {
//        return annualTurnoverCode;
//    }

    /**
     * @return the maritalStatutCode
     */
    @XmlElement(name="Marital_Status_CODE")
    public String getMaritalStatutCode() {
        if(maritalStatutCode!=null)
            return (maritalStatutCode);
        else
          return null;
      
    }

    /**
     * @return the glSubheadCode
     */
    @XmlElement(name="GL_Subhead_CODE")
    public String getGlSubheadCode() {
        if(glSubheadCode!=null)
            return (glSubheadCode);
        else
          return null;
        
    }

    /**
     * @return the constitutionCode
     */
    @XmlElement(name="Constitution_CODE")
    public String getConstitutionCode() {
        if(constitutionCode!=null)
            return (constitutionCode);
        else
          return null;
        
    }

    /**
     * @return the casteCode
     */
    @XmlElement(name="Caste_CODE")
    public String getCasteCode() {
        if(casteCode!=null)
            return (casteCode);
        else
          return null;
        
    }

    /**
     * @return the communityCode
     */
    @XmlElement(name="Community_CODE")
    public String getCommunityCode() {
        if(communityCode!=null)
            return (communityCode);
        else
          return null;
       
    }

    /**
     * @return the schemeCode
     */
    @XmlElement(name="Scheme_CODE")
    public String getSchemeCode() {
        if(schemeCode!=null)
            return (schemeCode);
        else
          return null;
        
    }

    /**
     * @return the introducerStatusCode
     */
    @XmlElement(name="Introducer_Status_CODE")
    public String getIntroducerStatusCode() {
        if(introducerStatusCode!=null)
            return (introducerStatusCode);
        else
          return null;
        
    }

    /**
     * @return the appl1Address
     */
    @XmlElement(name="Cus_Address")
    public String getAppl1Address() {
        if(appl1Address!=null)
            return (appl1Address);
        else
          return null;
       
    }

    /**
     * @return the panchTax
     */
//    public String getPanchTax() {
//        return panchTax;
//    }

    /**
     * @return the telephone
     */
    @XmlElement(name="")
    public String getTelephone() {
        if(telephone!=null)
            return (telephone);
        else
          return null;
       
    }

    /**
     * @return the miscExp
     */
//    public String getMiscExp() {
//        return miscExp;
//    }

    /**
     * @return the mobileNo
     */
    @XmlElement(name="Cus_MobileNo")
    public String getMobileNo() {
        if(mobileNo!=null)
            return (mobileNo);
        else
          return null;
        
    }

    /**
     * @return the totalyrlyfamExp
     */
//    public String getTotalyrlyfamExp() {
//        return totalyrlyfamExp;
//    }

    /**
     * @return the yrlySurplus
     */
    @XmlElement(name="YearlySurplus")
    public String getYrlySurplus() {
        if(yrlySurplus!=null)
            return (yrlySurplus);
        else
          return null;
        
    }

    /**
     * @return the idProof
     */
    @XmlElement(name="IDProofValue")
    public String getIdProof() {
        if(idProof!=null)
            return (idProof);
        else
          return null;
       
    }

    /**
     * @return the idProofImage
     */
    @XmlElement(name="IDProofImage")
    public String getIdProofImage() {
        if(idProofImage!=null)
            return (idProofImage);
        else
          return null;
        
    }

    /**
     * @return the avgWeeklySurplus
     */
    @XmlElement(name="AvgWeeklySurplus")
    public String getAvgWeeklySurplus() {
        if(avgWeeklySurplus!=null)
            return (avgWeeklySurplus);
        else
          return null;
       
    }

    /**
     * @return the addressProof
     */
    @XmlElement(name="AddressProofValue")
    public String getAddressProof() {
        if(addressProof!=null)
            return (addressProof);
        else
          return null;
       
    }

    /**
     * @return the addressProofImage
     */
    @XmlElement(name="AddressProofImage")
    public String getAddressProofImage() {
        if(addressProofImage!=null)
            return (addressProofImage);
        else
          return null;
       
    }

    /**
     * @return the loanAmount
     */
    @XmlElement(name="LoanAmountApplied")
    public String getLoanAmount() {
        if(loanAmount!=null)
            return (loanAmount);
        else
          return null;
       
    }

    /**
     * @return the pmsbyPmjjbyCovrg
     */
    @XmlElement(name="CoverageUnderPMSBYorPMJJBY")
    public String getPmsbyPmjjbyCovrg() {
        if(pmsbyPmjjbyCovrg!=null)
            return (pmsbyPmjjbyCovrg);
        else
          return null;
        
    }

    /**
     * @return the approachFor
     */
    @XmlElement(name="IsFirstTimeLoanorTakeover")
    public String getApproachFor() {
        if(approachFor!=null)
            return (approachFor);
        else
          return null;
       
    }

    /**
     * @return the pmsbyPmjjbyValidity
     */
    @XmlElement(name="ValidityPeriodPMSBYorPMJJBY")
    public String getPmsbyPmjjbyValidity() {
        if(pmsbyPmjjbyValidity!=null)
            return (pmsbyPmjjbyValidity);
        else
          return null;
       
    }

    /**
     * @return the presentFinancer
     */
    @XmlElement(name="PresentFinancierforTakeoverLoan")
    public String getPresentFinancer() {
        if(presentFinancer!=null)
            return (presentFinancer);
        else
          return null;
       
    }

    /**
     * @return the appl1Occupation
     */
    @XmlElement(name="Occupation_CODE")
    public String getAppl1Occupation() {
        if(appl1Occupation!=null)
            return (appl1Occupation);
        else
          return null;
        
    }

    /**
     * @return the repayPeriod
     */
    @XmlElement(name="ProposedRepaymentPeriodforTakeoverLoan")
    public String getRepayPeriod() {
        if(repayPeriod!=null)
            return (repayPeriod);
        else
          return null;
        
    }

    /**
     * @return the apprxyrlyApp1Income
     */
    @XmlElement(name="ApplicantYearlyIncome")
    public String getApprxyrlyApp1Income() {
        if(apprxyrlyApp1Income!=null)
            return (apprxyrlyApp1Income);
        else
          return null;
       
    }

    /**
     * @return the weeklyInstalment
     */
    @XmlElement(name="EquatedWeeklyInstalment")
    public String getWeeklyInstalment() {
        if(weeklyInstalment!=null)
            return (weeklyInstalment);
        else
          return null;
       
    }

    /**
     * @return the familyMembsOccupation
     */
    @XmlElement(name="FamilyMembersOccupation")
    public String getFamilyMembsOccupation() {
        if(familyMembsOccupation!=null)
            return (familyMembsOccupation);
        else
          return null;
       
    }

    /**
     * @return the bankMitraRemarks
     */
    @XmlElement(name="")
    public String getBankMitraRemarks() {
        if(bankMitraRemarks!=null)
            return (bankMitraRemarks);
        else
          return null;
      
    }

    /**
     * @return the yrlyOthFamilyMembIncome
     */
//    public String getYrlyOthFamilyMembIncome() {
//        return yrlyOthFamilyMembIncome;
//    }

    /**
     * @return the bankManagRemarks
     */
    @XmlElement(name="")
    public String getBankManagRemarks() {
        if(bankManagRemarks!=null)
            return (bankManagRemarks);
        else
          return null;
       
    }

    /**
     * @return the totalYrlyFamilyIncome
     */
//    public String getTotalYrlyFamilyIncome() {
//        return totalYrlyFamilyIncome;
//    }

    /**
     * @return the bcRecomendation
     */
    @XmlElement(name="BCRecommendation")
    public String getBcRecomendation() {
        if(bcRecomendation!=null)
            return (bcRecomendation);
        else
          return null;
        
    }

    /**
     * @return the bcRemarks
     */
    @XmlElement(name="BCRemarks")
    public String getBcRemarks() {
        if(bcRemarks!=null)
            return (bcRemarks);
        else
          return null;
      
    }

    /**
     * @return the newSubkId
     */
    @XmlElement(name="SubKId")
    public String getNewSubkId() {
        if(newSubkId!=null)
            return (newSubkId);
        else
          return null;
       
    }

    /**
     * @return the appl1Image
     */
    @XmlElement(name="ApplicantImage")
    public String getAppl1Image() {
        if(appl1Image!=null)
            return (appl1Image);
        else
          return null;
       
    }

    /**
     * @return the permHusFathName
     */
    @XmlElement(name="PermHusbandFatherName")
    public String getPermHusFathName() {
        if(permHusFathName!=null)
            return (permHusFathName);
        else
          return null;
        
    }

    /**
     * @return the permRelType
     */
    @XmlElement(name="PermHusbandFatherRelationType")
    public String getPermRelType() {
        if(permRelType!=null)
            return (permRelType);
        else
          return null;
       
    }

    /**
     * @return the permTelephone
     */
    @XmlElement(name="PermTelephone")
    public String getPermTelephone() {
        if(permTelephone!=null)
            return (permTelephone);
        else
          return null;
       
    }

    /**
     * @return the commHusFathName
     */
    @XmlElement(name="CommHusbandFatherName")
    public String getCommHusFathName() {
        if(commHusFathName!=null)
            return (commHusFathName);
        else
          return null;
        
    }

    /**
     * @return the commRelationType
     */
    @XmlElement(name="CommHusbandFatherRelationType")
    public String getCommRelationType() {
        if(commRelationType!=null)
            return (commRelationType);
        else
          return null;
        
    }

    /**
     * @return the commHouseNo
     */
    @XmlElement(name="CommHouseNoName")
    public String getCommHouseNo() {
        if(commHouseNo!=null)
            return (commHouseNo);
        else
          return null;
        
    }

    /**
     * @return the commStreetNo
     */
    @XmlElement(name="CommStreetNoName")
    public String getCommStreetNo() {
        if(commStreetNo!=null)
            return (commStreetNo);
        else
          return null;
       
    }

    /**
     * @return the commLandMark
     */
    @XmlElement(name="CommLandMark")
    public String getCommLandMark() {
        if(commLandMark!=null)
            return (commLandMark);
        else
          return null;
        
    }

    /**
     * @return the commVillCity
     */
    @XmlElement(name="Comm_City_CODE")
    public String getCommVillCity() {
        if(commVillCity!=null)
            return (commVillCity);
        else
          return null;
        
    }

    /**
     * @return the commDistrict
     */
    @XmlElement(name="CommDistrict")
    public String getCommDistrict() {
        if(commDistrict!=null)
            return (commDistrict);
        else
          return null;
       
    }

    /**
     * @return the commState
     */
    @XmlElement(name="Comm_State_CODE")
    public String getCommState() {
        if(commState!=null)
            return (commState);
        else
          return null;
       
    }

    /**
     * @return the commPinCode
     */
    @XmlElement(name="Comm_Pincode")
    public String getCommPinCode() {
        if(commPinCode!=null)
            return (commPinCode);
        else
          return null;
       
    }

    /**
     * @return the commTelephone
     */
    @XmlElement(name="CommTelephone")
    public String getCommTelephone() {
        if(commTelephone!=null)
            return (commTelephone);
        else
          return null;
        
    }

    /**
     * @return the areaVillageCode
     */
    @XmlElement(name="Area_Village_CODE")
    public String getAreaVillageCode() {
        if(areaVillageCode!=null)
            return (areaVillageCode);
        else
          return null;
        
    }

    /**
     * @return the areaBlockCode
     */
    @XmlElement(name="Area_Block_CODE")
    public String getAreaBlockCode() {
        if(areaBlockCode!=null)
            return (areaBlockCode);
        else
          return null;
        
    }

    /**
     * @return the areaDistCode
     */
    @XmlElement(name="Area_Dist_CODE")
    public String getAreaDistCode() {
        if(areaDistCode!=null)
            return (areaDistCode);
        else
          return null;
        
    }

    /**
     * @return the areaStateCode
     */
    @XmlElement(name="Area_State_CODE")
    public String getAreaStateCode() {
        if(areaStateCode!=null)
            return (areaStateCode);
        else
          return null;
       
    }

    /**
     * @return the fhgType
     */
    @XmlElement(name="Relation_CODE")
    public String getFhgType() {
        if(fhgType!=null)
            return (fhgType);
        else
          return null;
       
    }

    /**
     * @return the fhgName
     */
    @XmlElement(name="FatherHusbandGuardianName")
    public String getFhgName() {
        if(fhgName!=null)
            return (fhgName);
        else
          return null;
       
    }

    /**
     * @return the operationMode
     */
    @XmlElement(name="Operation_CODE")
    public String getOperationMode() {
        if(operationMode!=null)
            return (operationMode);
        else
          return null;
        
    }

    /**
     * @return the sex
     */
    @XmlElement(name="Gender")
    public String getSex() {
        if(sex!=null)
            return (sex);
        else
          return null;
        
    }

    /**
     * @return the panGirNo
     */
    @XmlElement(name="PANGIRNo")
    public String getPanGirNo() {
        if(panGirNo!=null)
            return (panGirNo);
        else
          return null;
       
    }

    /**
     * @return the dobDate
     */
    @XmlElement(name="DOB")
    public String getDobDate() {
        if(dobDate!=null)
            return (dobDate);
        else
          return null;
       
    }

    /**
     * @return the annualIncome
     */
    @XmlElement(name="")
    public String getAnnualIncomeCode() {
        if(annualIncomeCode!=null)
            return (annualIncomeCode);
        else
          return null;
       
    }

    /**
     * @return the category
     */
    @XmlElement(name="Customer_Category")
    public String getCategory() {
        if(category!=null)
            return (category);
        else
          return null;
       
    }

    /**
     * @return the qualification
     */
    @XmlElement(name="")
    public String getQualification() {
        if(qualification!=null)
            return (qualification);
        else
          return null;
       
    }

    /**
     * @return the eStatement
     */
    @XmlElement(name="RequestforStatement")
    public String geteStatement() {
        if(eStatement!=null)
            return (eStatement);
        else
          return null;
         
    }

    /**
     * @return the houseLoan
     */
    @XmlElement(name="RequestforHousingLoan")
    public String getHouseLoan() {
        if(houseLoan!=null)
            return (houseLoan);
        else
          return null;
       
    }

    /**
     * @return the chequeBook
     */
    @XmlElement(name="RequestforChequeBook")
    public String getChequeBook() {
        if(chequeBook!=null)
            return (chequeBook);
        else
          return null;
        
    }

    /**
     * @return the vehicleLoan
     */
    @XmlElement(name="RequestforVehicleLoan")
    public String getVehicleLoan() {
        if(vehicleLoan!=null)
            return (vehicleLoan);
        else
          return null;
        
    }

    /**
     * @return the mobileBanking
     */
    @XmlElement(name="RequestforMobileBanking")
    public String getMobileBanking() {
        if(mobileBanking!=null)
            return (mobileBanking);
        else
          return null;
       
    }

    /**
     * @return the mutualFund
     */
    @XmlElement(name="RequestforMutualFund")
    public String getMutualFund() {
        if(mutualFund!=null)
            return (mutualFund);
        else
          return null;
       
    }

    /**
     * @return the internetBanking
     */
    @XmlElement(name="RequestforInternetBanking")
    public String getInternetBanking() {
        if(internetBanking!=null)
            return (internetBanking);
        else
          return null;
       
    }

    /**
     * @return the lifeInsurance
     */
    @XmlElement(name="RequestforInsurance")
    public String getLifeInsurance() {
        if(lifeInsurance!=null)
            return (lifeInsurance);
        else
          return null;
        
    }

    /**
     * @return the creditCard
     */
    @XmlElement(name="RequestforCreditCard")
    public String getCreditCard() {
        if(creditCard!=null)
            return (creditCard);
        else
          return null;
        
    }

    /**
     * @return the pension
     */
    @XmlElement(name="RequestforPension")
    public String getPension() {
        if(pension!=null)
            return (pension);
        else
          return null;
        
    }

    /**
     * @return the addOnOthers
     */
    @XmlElement(name="RequestforOtherAddon")
    public String getAddOnOthers() {
        if(addOnOthers!=null)
            return (addOnOthers);
        else
          return null;
       
    }

    /**
     * @return the crossSellOthers
     */
    @XmlElement(name="RequestforOtherproduct")
    public String getCrossSellOthers() {
        if(crossSellOthers!=null)
            return (crossSellOthers);
        else
          return null;
       
    }

    /**
     * @return the atmRequest
     */
    @XmlElement(name="RequestforATM")
    public String getAtmRequest() {
        if(atmRequest!=null)
            return (atmRequest);
        else
          return null;
       
    }

    /**
     * @return the smsAlert
     */
    @XmlElement(name="RequestforSMSAlert")
    public String getSmsAlert() {
        if(smsAlert!=null)
            return (smsAlert);
        else
          return null;
        
    }

    /**
     * @return the emailId
     */
    @XmlElement(name="EmailId")
    public String getEmailId() {
        if(emailId!=null)
            return (emailId);
        else
          return null;
        
    }

    /**
     * @return the idProofType
     */
    @XmlElement(name="IDProof_CODE")
    public String getIdProofType() {
        if(idProofType!=null)
            return (idProofType);
        else
          return null;
       
    }

    /**
     * @return the addressProofType
     */
    @XmlElement(name="AddProof_CODE")
    public String getAddressProofType() {
        if(addressProofType!=null)
            return (addressProofType);
        else
          return null;
      
    }

    /**
     * @return the introducerTitle
     */
    @XmlElement(name="Introducer_Title_CODE")
    public String getIntroducerTitle() {
        if(introducerTitle!=null)
            return (introducerTitle);
        else
          return null;
       
    }

    /**
     * @return the introducerName
     */
    @XmlElement(name="IntroducerName")
    public String getIntroducerName() {
        if(introducerName!=null)
            return (introducerName);
        else
          return null;
      
    }

    /**
     * @return the introducerCustId
     */
    @XmlElement(name="IntroducerCustomerId")
    public String getIntroducerCustId() {
        if(introducerCustId!=null)
            return (introducerCustId);
        else
          return null;
       
    }

    /**
     * @return the introducerAccNo
     */
    @XmlElement(name="IntroducerAcNo")
    public String getIntroducerAccNo() {
        if(introducerAccNo!=null)
            return (introducerAccNo);
        else
          return null;
        
    }

    /**
     * @return the introducerKnownYear
     */
    @XmlElement(name="IntroducerKnownYear")
    public String getIntroducerKnownYear() {
        if(introducerKnownYear!=null)
            return (introducerKnownYear);
        else
          return null;
        
    }

    /**
     * @return the nomineeAccNature
     */
    @XmlElement(name="NomineeAcType")
    public String getNomineeAccNature() {
        if(nomineeAccNature!=null)
            return (nomineeAccNature);
        else
          return null;
        
    }

    /**
     * @return the nomineeAge
     */
    @XmlElement(name="NomineeAge")
    public String getNomineeAge() {
        if(nomineeAge!=null)
            return (nomineeAge);
        else
          return null;
         
    }

    /**
     * @return the nomineeAccNo
     */
    @XmlElement(name="NomineeAcNo")
    public String getNomineeAccNo() {
        if(nomineeAccNo!=null)
            return (nomineeAccNo);
        else
          return null;
        
    }

    /**
     * @return the nomineeDob
     */
    @XmlElement(name="NomineeDOB")
    public String getNomineeDob() {
        if(nomineeDob!=null)
            return (nomineeDob);
        else
          return null;
        
    }

    /**
     * @return the nomineeAdDetails
     */
    @XmlElement(name="NomineeAdditionalDetails")
    public String getNomineeAdDetails() {
        if(nomineeAdDetails!=null)
            return (nomineeAdDetails);
        else
          return null;
        
    }

    /**
     * @return the nomineeGaurdianName
     */
    @XmlElement(name="")
    public String getNomineeGaurdianName() {
        if(nomineeGaurdianName!=null)
            return (nomineeGaurdianName);
        else
          return null;
         
    }

    /**
     * @return the nomineeName
     */
    @XmlElement(name="NomineeName")
    public String getNomineeName() {
        if(nomineeName!=null)
            return (nomineeName);
        else
          return null;
        
    }

    /**
     * @return the nomineeAddress
     */
    @XmlElement(name="NomineeAddress")
    public String getNomineeAddress() {
        if(nomineeAddress!=null)
            return (nomineeAddress);
        else
          return null;
        
    }

    /**
     * @return the nomineeGuardianAge
     */
    @XmlElement(name="")
    public String getNomineeGuardianAge() {
        if(nomineeGuardianAge!=null)
            return (nomineeGuardianAge);
        else
          return null;
        
    }

    /**
     * @return the nomineeRelation
     */
    @XmlElement(name="Nominee_Relation_CODE")
    public String getNomineeRelation() {
        if(nomineeRelation!=null)
            return (nomineeRelation);
        else
          return null;
       
    }

    /**
     * @return the nomineeGuardianAdd
     */
    @XmlElement(name="NomineeNomineeAddress")
    public String getNomineeGuardianAdd() {
        if(nomineeGuardianAdd!=null)
            return (nomineeGuardianAdd);
        else
          return null;
       
    }

    /**
     * @return the minorNomiGuarTitle
     */
    @XmlElement(name="NomineeNomineeTitle")
    public String getMinorNomiGuarTitle() {
        if(minorNomiGuarTitle!=null)
            return (minorNomiGuarTitle);
        else
          return null;
        
    }

    /**
     * @return the minorNomiGuarName
     */
    @XmlElement(name="NomineeNomineeName")
    public String getMinorNomiGuarName() {
        if(minorNomiGuarName!=null)
            return (minorNomiGuarName);
        else
          return null;
       
    }

    /**
     * @return the minorNomiGuarAge
     */
    @XmlElement(name="NomineeNomineeAge")
    public String getMinorNomiGuarAge() {
        if(minorNomiGuarAge!=null)
            return (minorNomiGuarAge);
        else
          return null;
        
    }

    /**
     * @return the minorNomiGuarRelType
     */
    @XmlElement(name="")
    public String getMinorNomiGuarRelType() {
        if(minorNomiGuarRelType!=null)
            return (minorNomiGuarRelType);
        else
          return null;
        
    }

    /**
     * @return the minorNomiGuarRelCode
     */
    @XmlElement(name="")
    public String getMinorNomiGuarRelCode() {
        if(minorNomiGuarRelCode!=null)
            return (minorNomiGuarRelCode);
        else
          return null;
       
    }

    /**
     * @return the witness1Name
     */
    @XmlElement(name="Witness1Name")
    public String getWitness1Name() {
        if(witness1Name!=null)
            return (witness1Name);
        else
          return null;
        
    }

    /**
     * @return the witness2Name
     */
    @XmlElement(name="Witness2Name")
    public String getWitness2Name() {
        if(witness2Name!=null)
            return (witness2Name);
        else
          return null;
        
    }

    /**
     * @return the witness1Add
     */
    @XmlElement(name="Witness1Address")
    public String getWitness1Add() {
        if(witness1Add!=null)
            return (witness1Add);
        else
          return null;
        
    }

    /**
     * @return the witness2Add
     */
    @XmlElement(name="Witness2Address")
    public String getWitness2Add() {
        if(witness2Add!=null)
            return (witness2Add);
        else
          return null;
        
    }

    /**
     * @return the witness1Place
     */
    @XmlElement(name="Witness1Place")
    public String getWitness1Place() {
        if(witness1Place!=null)
            return (witness1Place);
        else
          return null;
        
    }

    /**
     * @return the witness2Place
     */
    @XmlElement(name="Witness2Place")
    public String getWitness2Place() {
        if(witness2Place!=null)
            return (witness2Place);
        else
          return null;
         
    }

    /**
     * @return the witness1Telephone
     */
    @XmlElement(name="Witness1TelNo")
    public String getWitness1Telephone() {
        if(witness1Telephone!=null)
            return (witness1Telephone);
        else
          return null;
        
    }

    /**
     * @return the witness2Telephone
     */
    @XmlElement(name="Witness2TelNo")
    public String getWitness2Telephone() {
        if(witness2Telephone!=null)
            return (witness2Telephone);
        else
          return null;
        
    }

    /**
     * @return the appl2Name
     */
    @XmlElement(name="ApplicantName2")
    public String getAppl2Name() {
        if(appl2Name!=null)
            return (appl2Name);
        else
          return null;
         
    }

    /**
     * @return the appl2Pincode
     */
    @XmlElement(name="Pincode2")
    public String getAppl2Pincode() {
        if(appl2Pincode!=null)
            return (appl2Pincode);
        else
          return null;
       
    }

    /**
     * @return the appl2FhgName
     */
    @XmlElement(name="FatherHusbandGuardianName2")
    public String getAppl2FhgName() {
        if(appl2FhgName!=null)
            return (appl2FhgName);
        else
          return null;
        
    }

    /**
     * @return the appl2Telephone
     */
    @XmlElement(name="TelephoneNo2")
    public String getAppl2Telephone() {
        if(appl2Telephone!=null)
            return (appl2Telephone);
        else
          return null;
        
    }

    /**
     * @return the appl2Careof
     */
    @XmlElement(name="Co2")
    public String getAppl2Careof() {
        if(appl2Careof!=null)
            return (appl2Careof);
        else
          return null;
         
    }

    /**
     * @return the appl2Mobile
     */
    @XmlElement(name="MobileNo2")
    public String getAppl2Mobile() {
        if(appl2Mobile!=null)
            return (appl2Mobile);
        else
          return null;
       
    }

    /**
     * @return the appl2HouseNo
     */
    @XmlElement(name="HNoName2")
    public String getAppl2HouseNo() {
        if(appl2HouseNo!=null)
            return (appl2HouseNo);
        else
          return null;
        
    }

    /**
     * @return the appl2Sex
     */
    @XmlElement(name="Sex2")
    public String getAppl2Sex() {
        if(appl2Sex!=null)
            return (appl2Sex);
        else
          return null;
        
    }

    /**
     * @return the appl2StreetNo
     */
    @XmlElement(name="StreetNoName2")
    public String getAppl2StreetNo() {
        if(appl2StreetNo!=null)
            return (appl2StreetNo);
        else
          return null;
        
    }

    /**
     * @return the appl2Dob
     */
    @XmlElement(name="DOB2")
    public String getAppl2Dob() {
        if(appl2Dob!=null)
            return (appl2Dob);
        else
          return null;
        
    }

    /**
     * @return the appl2Landmark
     */
    @XmlElement(name="LandMark2")
    public String getAppl2Landmark() {
        if(appl2Landmark!=null)
            return (appl2Landmark);
        else
          return null;
        
    }

    /**
     * @return the appl2Occupation
     */
    @XmlElement(name="Occupation_CODE2")
    public String getAppl2Occupation() {
        if(appl2Occupation!=null)
            return (appl2Occupation);
        else
          return null;
        
    }

    /**
     * @return the appl2VillCity
     */
    @XmlElement(name="VillageCity2")
    public String getAppl2VillCity() {
        if(appl2VillCity!=null)
            return (appl2VillCity);
        else
          return null;
        
    }

    /**
     * @return the appl2Category
     */
    @XmlElement(name="Customer_Category2")
    public String getAppl2Category() {
        if(appl2Category!=null)
            return (appl2Category);
        else
          return null;
        
    }

    /**
     * @return the appl2District
     */
    @XmlElement(name="District2")
    public String getAppl2District() {
        if(appl2District!=null)
            return (appl2District);
        else
          return null;
         
    }

    /**
     * @return the appl2IdProof
     */
    @XmlElement(name="IDProofType2")
    public String getAppl2IdProof() {
        if(appl2IdProof!=null)
            return (appl2IdProof);
        else
          return null;
        
    }

    /**
     * @return the appl2State
     */
    @XmlElement(name="State2")
    public String getAppl2State() {
        if(appl2State!=null)
            return (appl2State);
        else
          return null;
        
    }

    /**
     * @return the appl2AddProof
     */
    @XmlElement(name="AddressProofType2")
    public String getAppl2AddProof() {
        if(appl2AddProof!=null)
            return (appl2AddProof);
        else
          return null;
         
    }

    /**
     * @return the rightThumb
     */
    @XmlElement(name="RIGHT_THUMB")
    public String getRightThumb() {
        if(rightThumb!=null)
            return (rightThumb);
        else
          return null;
        
    }

    /**
     * @return the rightIndex
     */
    @XmlElement(name="RIGHT_INDEX")
    public String getRightIndex() {
        if(rightIndex!=null)
            return (rightIndex);
        else
          return null;
         
    }

    /**
     * @return the rightMiddle
     */
    @XmlElement(name="RIGHT_MIDDLE")
    public String getRightMiddle() {
        if(rightMiddle!=null)
            return (rightMiddle);
        else
          return null;
         
    }

    /**
     * @return the rightRing
     */
    @XmlElement(name="RIGHT_RING")
    public String getRightRing() {
        if(rightRing!=null)
            return (rightRing);
        else
          return null;
        
    }

    /**
     * @return the rightSmall
     */
    @XmlElement(name="RIGHT_LITTLE")
    public String getRightSmall() {
        if(rightSmall!=null)
            return (rightSmall);
        else
          return null;
        
    }

    /**
     * @return the leftThumb
     */
    @XmlElement(name="LEFT_THUMB")
    public String getLeftThumb() {
        if(leftThumb!=null)
            return (leftThumb);
        else
          return null;
        
    }

    /**
     * @return the leftIndex
     */
    @XmlElement(name="LEFT_INDEX")
    public String getLeftIndex() {
        if(leftIndex!=null)
            return (leftIndex);
        else
          return null;
        
    }

    /**
     * @return the leftMiddle
     */
    @XmlElement(name="LEFT_MIDDLE")
    public String getLeftMiddle() {
        if(leftMiddle!=null)
            return (leftMiddle);
        else
          return null;
        
    }

    /**
     * @return the leftRing
     */
    @XmlElement(name="LEFT_RING")
    public String getLeftRing() {
        if(leftRing!=null)
            return (leftRing);
        else
          return null;
        
    }

    /**
     * @return the leftSmall
     */
    @XmlElement(name="LEFT_LITTLE")
    public String getLeftSmall() {
        if(leftSmall!=null)
            return (leftSmall);
        else
          return null;
         
    }

    /**
     * @return the custPin
     */
    @XmlElement(name="Cust_Pin")
    public String getCustPin() {
        if(custPin!=null)
            return (custPin);
        else
          return null;
        
    }

    /**
     * @return the confirmCustPin
     */
    @XmlElement(name="Comfirm_Cust_Pin")
    public String getConfirmCustPin() {
        if(confirmCustPin!=null)
            return (confirmCustPin);
        else
          return null;
        
    }

    /**
     * @return the familyMemb1Name
     */
    @XmlElement(name="F1Name")
    public String getFamilyMemb1Name() {
        if(familyMemb1Name!=null)
            return (familyMemb1Name);
        else
          return null;
        
    }

    /**
     * @return the familyMemb1Relation
     */
    @XmlElement(name="F1Relationship")
    public String getFamilyMemb1Relation() {
        if(familyMemb1Relation!=null)
            return (familyMemb1Relation);
        else
          return null;
         
    }

    /**
     * @return the familyMemb1Sex
     */
    @XmlElement(name="F1Sex")
    public String getFamilyMemb1Sex() {
        if(familyMemb1Sex!=null)
            return (familyMemb1Sex);
        else
          return null;
        
    }

    /**
     * @return the familyMemb1Age
     */
    @XmlElement(name="F1Age")
    public String getFamilyMemb1Age() {
        if(familyMemb1Age!=null)
            return (familyMemb1Age);
        else
          return null;
        
    }

    /**
     * @return the familyMemb1Occup
     */
    @XmlElement(name="F1Occupation")
    public String getFamilyMemb1Occup() {
        if(familyMemb1Occup!=null)
            return (familyMemb1Occup);
        else
          return null;
        
    }

    /**
     * @return the familyMemb1Qualification
     */
    @XmlElement(name="F1Education")
    public String getFamilyMemb1Qualification() {
        if(familyMemb1Qualification!=null)
            return (familyMemb1Qualification);
        else
          return null;
         
    }

    /**
     * @return the familyMemb2Name
     */
    @XmlElement(name="F2Name")
    public String getFamilyMemb2Name() {
        if(familyMemb2Name!=null)
            return (familyMemb2Name);
        else
          return null;
        
    }

    /**
     * @return the familyMemb2Relation
     */
    @XmlElement(name="F2Relationship")
    public String getFamilyMemb2Relation() {
        if(familyMemb2Relation!=null)
            return (familyMemb2Relation);
        else
          return null;
        
    }

    /**
     * @return the familyMemb2Sex
     */
    @XmlElement(name="F2Sex")
    public String getFamilyMemb2Sex() {
        if(familyMemb2Sex!=null)
            return (familyMemb2Sex);
        else
          return null;
         
    }

    /**
     * @return the familyMemb2Age
     */
    @XmlElement(name="F2Age")
    public String getFamilyMemb2Age() {
        if(familyMemb2Age!=null)
            return (familyMemb2Age);
        else
          return null;
        
    }

    /**
     * @return the familyMemb2Occup
     */
    @XmlElement(name="F2Occupation")
    public String getFamilyMemb2Occup() {
        if(familyMemb2Occup!=null)
            return (familyMemb2Occup);
        else
          return null;
        
    }

    /**
     * @return the familyMemb2Qualification
     */
    @XmlElement(name="F2Education")
    public String getFamilyMemb2Qualification() {
        if(familyMemb2Qualification!=null)
            return (familyMemb2Qualification);
        else
          return null;
         
    }

    /**
     * @return the familyMemb3Name
     */
    @XmlElement(name="F3Name")
    public String getFamilyMemb3Name() {
        if(familyMemb3Name!=null)
            return (familyMemb3Name);
        else
          return null;
         
    }

    /**
     * @return the familyMemb3Relation
     */
    @XmlElement(name="F3Relationship")
    public String getFamilyMemb3Relation() {
        if(familyMemb3Relation!=null)
            return (familyMemb3Relation);
        else
          return null;
         
    }

    /**
     * @return the familyMemb3Sex
     */
    @XmlElement(name="F3Sex")
    public String getFamilyMemb3Sex() {
        if(familyMemb3Sex!=null)
            return (familyMemb3Sex);
        else
          return null;
    }

    /**
     * @return the familyMemb3Age
     */
    @XmlElement(name="F3Age")
    public String getFamilyMemb3Age() {
        if(familyMemb3Age!=null)
            return (familyMemb3Age);
        else
          return null;
    }

    /**
     * @return the familyMemb3Occup
     */
    @XmlElement(name="F3Occupation")
    public String getFamilyMemb3Occup() {
        if(familyMemb3Occup!=null)
            return (familyMemb3Occup);
        else
          return null;
    }

    /**
     * @return the familyMemb3Qualification
     */
    @XmlElement(name="F3Education")
    public String getFamilyMemb3Qualification() {
        if(familyMemb3Qualification!=null)
            return (familyMemb3Qualification);
        else
          return null;
    }

    /**
     * @return the loanAmountDue
     */
    @XmlElement(name="LoanAvailedAmountDue")
    public String getLoanAmountDue() {
        if(loanAmountDue!=null)
            return (loanAmountDue);
        else
          return null;
    }

    /**
     * @return the liveStock
     */
    @XmlElement(name="LiveStock")
    public String getLiveStock() {
        if(liveStock!=null)
            return (liveStock);
        else
          return null;
    }

    /**
     * @return the agrlImpl
     */
    @XmlElement(name="AgrlImplements")
    public String getAgrlImpl() {
        if(agrlImpl!=null)
            return (agrlImpl);
        else
          return null;
    }

    /**
     * @return the activity
     */
    @XmlElement(name="FinancialAssistanceSoughtforActivity")
    public String getActivity() {
        //System.out.println("activity="+activity);
        if(activity!=null)
            return (activity);
        else
          return null;
    }

    /**
     * @return the assetVehicle
     */
    @XmlElement(name="Vehicles")
    public String getAssetVehicle() {
        if(assetVehicle!=null)
            return (assetVehicle);
        else
          return null;
    }

    /**
     * @return the loanReuired
     */
    
     // Chanakya
    
    
    @XmlElement(name="FinancialAssistanceSoughtforLoanRequired")
    public String getLoanReuired() {
		if(loanReuired!=null)
        return (loanReuired);
	else
		return null;
    }

    /**
     * @return the assetAnyOther
     */
    @XmlElement(name="OtherAssets")
    public String getAssetAnyOther() {
		if(assetAnyOther!=null)
        return (assetAnyOther);
	else
		return null;
    }

    /**
     * @return the loanAccNomineeName
     */
    @XmlElement(name="NomineeName2")
    public String getLoanAccNomineeName() {
		if(loanAccNomineeName!=null)
        return (loanAccNomineeName);
		else
		return null;
    }

    /**
     * @return the loanSource
     */
    @XmlElement(name="LoanAvailedSource")
    public String getLoanSource() {
		if(loanSource!=null)
        return (loanSource);
		else
		return null;
    }

    /**
     * @return the loanAccNomineeRelation
     */
    @XmlElement(name="NomineeRelationship2")
    public String getLoanAccNomineeRelation() {
		if(loanAccNomineeRelation!=null)
        return (loanAccNomineeRelation);
		else
		return null;
       }

    /**
     * @return the loanPurpose
     */
    @XmlElement(name="LoanAvailedPurpose")
    public String getLoanPurpose() {
		if(loanPurpose!=null)
        return (loanPurpose);
		else
		return null;
	    }

    @XmlElement(name="SubkLoanPurpose")
    public String getSubkLoanPurpose() {
        if(subkLoanPurpose!=null)
            return (subkLoanPurpose);
        else
            return null;
    }
    
    /**
     * @return the loanAccNomineeAge
     */
    @XmlElement(name="NomineeAge2")
    public String getLoanAccNomineeAge() {
		if(loanAccNomineeAge!=null)
        return (loanAccNomineeAge);
		else
		return null;
            }

    /**
     * @return the amountBorrowed
     */
    @XmlElement(name="LoanAvailedAmountBorrowed")
    public String getAmountBorrowed() {
			if(amountBorrowed!=null)
        return (amountBorrowed);
		else
		return null;
    }

    /**
     * @return the loanAccNomineeResident
     */
    @XmlElement(name="NomineeAddress2")
    public String getLoanAccNomineeResident() {
		if(loanAccNomineeResident!=null)
        return (loanAccNomineeResident);
		else
		return null;
    }

    /**
     * @return the isFPCaptured
     */
    @XmlElement(name="")
    public String getIsFPCaptured() {
		if(isFPCaptured!=null)
        return (isFPCaptured);
		else
		return null;
        
    }

    /**
     * @param dbAction the dbAction to set
     */
    public void setDbAction(String dbAction) {
        this.dbAction=setData(this.dbAction,dbAction);
    }

    /**
     * @param applicationNo the applicationNo to set
     */
    public void setApplicationNo(String applicationNo) {
        this.applicationNo=setData(this.applicationNo,applicationNo);
    }

    /**
     * @param groupId the groupId to set
     */
    public void setGroupId(String groupId) {
        this.groupId=setData(this.groupId,groupId);
    }

    /**
     * @param groupName the groupName to set
     */
    public void setGroupName(String groupName) {
        this.groupName=setData(this.groupName,groupName);
    }

    /**
     * @param custInfo the custInfo to set
     */
    public void setCustInfo(String custInfo) {
       this.custInfo=setData(this.custInfo,custInfo);
    }

    /**
     * @param newCust the newCust to set
     */
    public void setNewCust(String newCust) {
       this.newCust=setData(this.newCust,newCust);
    }

    /**
     * @param subkId the subkId to set
     */
    public void setSubkId(String subkId) {
        this.subkId=setData(this.subkId,subkId);
    }

    /**
     * @param sbAccNo the sbAccNo to set
     */
    public void setSbAccNo(String sbAccNo) {
        this.sbAccNo=setData(this.sbAccNo,sbAccNo);
    }

    /**
     * @param custId the custId to set
     */
    public void setCustId(String custId) {
       this.custId=setData(this.custId,custId);
    }

    /**
     * @param BcoMobile the BcoMobile to set
     */
    public void setBcoMobile(String BcoMobile) {
        this.BcoMobile=setData(this.BcoMobile,BcoMobile);
    }

    /**
     * @param BcoPin the BcoPin to set
     */
    public void setBcoPin(String BcoPin) {
        this.BcoPin=setData(this.BcoPin,BcoPin);
    }

    /**
     * @param savingACInfo the savingACInfo to set
     */
    public void setSavingACInfo(String savingACInfo) {
        this.savingACInfo=setData(this.savingACInfo,savingACInfo);
    }

    /**
     * @param bcoId the bcoId to set
     */
    public void setBcoId(String bcoId) {
       this.bcoId=setData(this.bcoId,bcoId);
    }

    /**
     * @param bcoName the bcoName to set
     */
    public void setBcoName(String bcoName) {
       this.bcoName=setData(this.bcoName,bcoName);
    }

    /**
     * @param custTitle the custTitle to set
     */
    public void setCustTitle(String custTitle) {
        this.custTitle=setData(this.custTitle,custTitle);
    }

    /**
     * @param custTitleCode the custTitleCode to set
     */
    public void setCustTitleCode(String custTitleCode) {
        this.custTitleCode=setData(this.custTitleCode,custTitleCode);
    }

    /**
     * @param appl1Name the appl1Name to set
     */
    public void setAppl1Name(String appl1Name) {
       this.appl1Name=setData(this.appl1Name,appl1Name);
    }

    /**
     * @param custTypeCode the custTypeCode to set
     */
    public void setCustTypeCode(String custTypeCode) {
        this.custTypeCode=setData(this.custTypeCode,custTypeCode);
    }

    /**
     * @param familyExp the familyExp to set
     */
    public void setFamilyExp(String familyExp) {
        this.familyExp=setData(this.familyExp,familyExp);
    }

    /**
     * @param jlgGroupName the jlgGroupName to set
     */
    public void setJlgGroupName(String jlgGroupName) {
      this.jlgGroupName=setData(this.jlgGroupName,jlgGroupName);
    }

    /**
     * @param jlgLeader the jlgLeader to set
     */
    public void setJlgLeader(String jlgLeader) {
        this.jlgLeader=setData(this.jlgLeader,jlgLeader);
    }

    /**
     * @param familySust the familySust to set
     */
//    public void setFamilySust(String familySust) {
//        this.familySust = familySust;
//    }

    /**
     * @param appl1Careof the appl1Careof to set
     */
//    public void setAppl1Careof(String appl1Careof) {
//        this.appl1Careof = appl1Careof;
//    }
    /**
     * @param mobileChrgs the mobileChrgs to set
     */
//    public void setMobileChrgs(String mobileChrgs) {
//        this.mobileChrgs = mobileChrgs;
//    }

    /**
     * @param permHouseNo the permHouseNo to set
     */
    public void setPermHouseNo(String permHouseNo) {
       this.permHouseNo=setData(this.permHouseNo,permHouseNo);
    }

    /**
     * @param internetChrgs the internetChrgs to set
     */
//    public void setInternetChrgs(String internetChrgs) {
//        this.internetChrgs = internetChrgs;
//    }

    /**
     * @param permStreetNo the permStreetNo to set
     */
    public void setPermStreetNo(String permStreetNo) {
        this.permStreetNo=setData(this.permStreetNo,permStreetNo);
    }

    /**
     * @param televChrgs the televChrgs to set
     */
//    public void setTelevChrgs(String televChrgs) {
//        this.televChrgs = televChrgs;
//    }

    /**
     * @param permLandMark the permLandMark to set
     */
    public void setPermLandMark(String permLandMark) {
        this.permLandMark=setData(this.permLandMark,permLandMark);
    }

    /**
     * @param fuelChrgs the fuelChrgs to set
//     */
//    public void setFuelChrgs(String fuelChrgs) {
//        this.fuelChrgs = fuelChrgs;
//    }

    /**
     * @param permVillCity the permVillCity to set
     */
    public void setPermVillCity(String permVillCity) {
        this.permVillCity=setData(this.permVillCity,permVillCity);
    }

    /**
     * @param electrBill the electrBill to set
     */
//    public void setElectrBill(String electrBill) {
//        this.electrBill = electrBill;
//    }

    /**
     * @param permDistrict the permDistrict to set
     */
    public void setPermDistrict(String permDistrict) {
       this.permDistrict=setData(this.permDistrict,permDistrict);
    }

    /**
     * @param studyExp the studyExp to set
     */
//    public void setStudyExp(String studyExp) {
//        this.studyExp = studyExp;
//    }

    /**
     * @param permState the permState to set
     */
    public void setPermState(String permState) {
      this.permState=setData(this.permState,permState);
    }

    /**
     * @param blockCode the blockCode to set
     */
    public void setBlockCode(String blockCode) {
        this.blockCode=setData(this.blockCode,blockCode);
    }

    /**
     * @param insurancePrem the insurancePrem to set
     */
//    public void setInsurancePrem(String insurancePrem) {
//        this.insurancePrem = insurancePrem;
//    }

    /**
     * @param permPinCode the permPinCode to set
     */
    public void setPermPinCode(String permPinCode) {
        this.permPinCode=setData(this.permPinCode,permPinCode);
    }

    /**
     * @param applicantAddress the applicantAddress to set
     */
    public void setApplicantAddress(String applicantAddress) {
        this.applicantAddress=setData(this.applicantAddress,applicantAddress);
    }

    /**
     * @param nomineeDetails the nomineeDetails to set
     */
    public void setNomineeDetails(String nomineeDetails) {
      this.nomineeDetails=setData(this.nomineeDetails,nomineeDetails);
    }

    /**
     * @param srcOfIncomeCode the srcOfIncomeCode to set
     */
    public void setSrcOfIncomeCode(String srcOfIncomeCode) {
       this.srcOfIncomeCode=setData(this.srcOfIncomeCode,srcOfIncomeCode);
    }

    /**
     * @param networthCode the networthCode to set
     */
//    public void setNetworthCode(String networthCode) {
//        this.networthCode = networthCode;
//    }

    /**
     * @param annualTurnoverCode the annualTurnoverCode to set
     */
//    public void setAnnualTurnoverCode(String annualTurnoverCode) {
//        this.annualTurnoverCode = annualTurnoverCode;
//    }

    /**
     * @param maritalStatutCode the maritalStatutCode to set
     */
    public void setMaritalStatutCode(String maritalStatutCode) {
        this.maritalStatutCode=setData(this.maritalStatutCode,maritalStatutCode);
    }

    /**
     * @param glSubheadCode the glSubheadCode to set
     */
    public void setGlSubheadCode(String glSubheadCode) {
        this.glSubheadCode=setData(this.glSubheadCode,glSubheadCode);
    }

    /**
     * @param constitutionCode the constitutionCode to set
     */
    public void setConstitutionCode(String constitutionCode) {
        this.constitutionCode=setData(this.constitutionCode,constitutionCode);
    }

    /**
     * @param casteCode the casteCode to set
     */
    public void setCasteCode(String casteCode) {
        this.casteCode=setData(this.casteCode,casteCode);
    }

    /**
     * @param communityCode the communityCode to set
     */
    public void setCommunityCode(String communityCode) {
        this.communityCode=setData(this.communityCode,communityCode);
    }

    /**
     * @param schemeCode the schemeCode to set
     */
    public void setSchemeCode(String schemeCode) {
        this.schemeCode=setData(this.schemeCode,schemeCode);
    }

    /**
     * @param introducerStatusCode the introducerStatusCode to set
     */
    public void setIntroducerStatusCode(String introducerStatusCode) {
        this.introducerStatusCode=setData(this.introducerStatusCode,introducerStatusCode);
    }

    /**
     * @param appl1Address the appl1Address to set
     */
    public void setAppl1Address(String appl1Address) {
       this.appl1Address=setData(this.appl1Address,appl1Address);
    }

    /**
     * @param panchTax the panchTax to set
     */
//    public void setPanchTax(String panchTax) {
//        this.panchTax = panchTax;
//    }

    /**
     * @param telephone the telephone to set
     */
    public void setTelephone(String telephone) {
        this.telephone=setData(this.telephone,telephone);
    }

    /**
     * @param miscExp the miscExp to set
     */
//    public void setMiscExp(String miscExp) {
//        this.miscExp = miscExp;
//    }

    /**
     * @param mobileNo the mobileNo to set
     */
    public void setMobileNo(String mobileNo) {
       this.mobileNo=setData(this.mobileNo,mobileNo);
    }

    /**
     * @param totalyrlyfamExp the totalyrlyfamExp to set
     */
//    public void setTotalyrlyfamExp(String totalyrlyfamExp) {
//        this.totalyrlyfamExp = totalyrlyfamExp;
//    }

    /**
     * @param yrlySurplus the yrlySurplus to set
     */
    public void setYrlySurplus(String yrlySurplus) {
          this.yrlySurplus=setData(this.yrlySurplus,yrlySurplus);
    }

    /**
     * @param idProof the idProof to set
     */
    public void setIdProof(String idProof) {
       this.idProof=setData(this.idProof,idProof);
    }

    /**
     * @param idProofImage the idProofImage to set
     */
    public void setIdProofImage(String idProofImage) {
        this.idProofImage=setData(this.idProofImage,idProofImage);
    }

    /**
     * @param avgWeeklySurplus the avgWeeklySurplus to set
     */
    public void setAvgWeeklySurplus(String avgWeeklySurplus) {
       this.avgWeeklySurplus=setData(this.avgWeeklySurplus,avgWeeklySurplus);
    }

    /**
     * @param addressProof the addressProof to set
     */
    public void setAddressProof(String addressProof) {
        this.addressProof=setData(this.addressProof,addressProof);
    }

    /**
     * @param addressProofImage the addressProofImage to set
     */
    public void setAddressProofImage(String addressProofImage) {
        this.addressProofImage=setData(this.addressProofImage,addressProofImage);
    }

    /**
     * @param loanAmount the loanAmount to set
     */
    public void setLoanAmount(String loanAmount) {
        this.loanAmount=setData(this.loanAmount,loanAmount);
    }

    /**
     * @param pmsbyPmjjbyCovrg the pmsbyPmjjbyCovrg to set
     */
    public void setPmsbyPmjjbyCovrg(String pmsbyPmjjbyCovrg) {
       this.pmsbyPmjjbyCovrg=setData(this.pmsbyPmjjbyCovrg,pmsbyPmjjbyCovrg);
    }

    /**
     * @param approachFor the approachFor to set
     */
    public void setApproachFor(String approachFor) {
        this.approachFor=setData(this.approachFor,approachFor);
    }

    /**
     * @param pmsbyPmjjbyValidity the pmsbyPmjjbyValidity to set
     */
    public void setPmsbyPmjjbyValidity(String pmsbyPmjjbyValidity) {
         this.pmsbyPmjjbyValidity=setData(this.pmsbyPmjjbyValidity,pmsbyPmjjbyValidity);
    }

    /**
     * @param presentFinancer the presentFinancer to set
     */
    public void setPresentFinancer(String presentFinancer) {
         this.presentFinancer=setData(this.presentFinancer,presentFinancer);
    }

    /**
     * @param appl1Occupation the appl1Occupation to set
     */
    public void setAppl1Occupation(String appl1Occupation) {
         this.appl1Occupation=setData(this.appl1Occupation,appl1Occupation);
    }

    /**
     * @param repayPeriod the repayPeriod to set
     */
    public void setRepayPeriod(String repayPeriod) {
         this.repayPeriod=setData(this.repayPeriod,repayPeriod);
    }

    /**
     * @param apprxyrlyApp1Income the apprxyrlyApp1Income to set
     */
    public void setApprxyrlyApp1Income(String apprxyrlyApp1Income) {
        this.apprxyrlyApp1Income=setData(this.apprxyrlyApp1Income,apprxyrlyApp1Income);
    }

    /**
     * @param weeklyInstalment the weeklyInstalment to set
     */
    public void setWeeklyInstalment(String weeklyInstalment) {
         this.weeklyInstalment=setData(this.weeklyInstalment,weeklyInstalment);
    }

    /**
     * @param familyMembsOccupation the familyMembsOccupation to set
     */
    public void setFamilyMembsOccupation(String familyMembsOccupation) {
         this.familyMembsOccupation=setData(this.familyMembsOccupation,familyMembsOccupation);
    }

    /**
     * @param bankMitraRemarks the bankMitraRemarks to set
     */
    public void setBankMitraRemarks(String bankMitraRemarks) {
         this.bankMitraRemarks=setData(this.bankMitraRemarks,bankMitraRemarks);
    }

    /**
     * @param yrlyOthFamilyMembIncome the yrlyOthFamilyMembIncome to set
     */
//    public void setYrlyOthFamilyMembIncome(String yrlyOthFamilyMembIncome) {
//        this.yrlyOthFamilyMembIncome = yrlyOthFamilyMembIncome;
//    }

    /**
     * @param bankManagRemarks the bankManagRemarks to set
     */
    public void setBankManagRemarks(String bankManagRemarks) {
        this.bankManagRemarks=setData(this.bankManagRemarks,bankManagRemarks);
    }

    /**
     * @param totalYrlyFamilyIncome the totalYrlyFamilyIncome to set
     */
//    public void setTotalYrlyFamilyIncome(String totalYrlyFamilyIncome) {
//        this.totalYrlyFamilyIncome = totalYrlyFamilyIncome;
//    }

    /**
     * @param bcRecomendation the bcRecomendation to set
     */
    public void setBcRecomendation(String bcRecomendation) {
        this.bcRecomendation=setData(this.bcRecomendation,bcRecomendation);
    }

    /**
     * @param bcRemarks the bcRemarks to set
     */
    public void setBcRemarks(String bcRemarks) {
            this.bcRemarks=setData(this.bcRemarks,bcRemarks);
    }

    /**
     * @param newSubkId the newSubkId to set
     */
    public void setNewSubkId(String newSubkId) {
        this.newSubkId=setData(this.newSubkId,newSubkId);
    }

    /**
     * @param appl1Image the appl1Image to set
     */
    public void setAppl1Image(String appl1Image) {
     this.appl1Image=setData(this.appl1Image,appl1Image);
    }

    /**
     * @param permHusFathName the permHusFathName to set
     */
    public void setPermHusFathName(String permHusFathName) {
       this.permHusFathName=setData(this.permHusFathName,permHusFathName);
    }

    /**
     * @param permRelType the permRelType to set
     */
    public void setPermRelType(String permRelType) {
        this.permRelType=setData(this.permRelType,permRelType);
    }

    /**
     * @param permTelephone the permTelephone to set
     */
    public void setPermTelephone(String permTelephone) {
       this.permTelephone=setData(this.permTelephone,permTelephone);
    }

    /**
     * @param commHusFathName the commHusFathName to set
     */
    public void setCommHusFathName(String commHusFathName) {
        this.commHusFathName=setData(this.commHusFathName,commHusFathName);
    }

    /**
     * @param commRelationType the commRelationType to set
     */
    public void setCommRelationType(String commRelationType) {
       this.commRelationType=setData(this.commRelationType,commRelationType);
    }

    /**
     * @param commHouseNo the commHouseNo to set
     */
    public void setCommHouseNo(String commHouseNo) {
        this.commHouseNo=setData(this.commHouseNo,commHouseNo);
    }

    /**
     * @param commStreetNo the commStreetNo to set
     */
    public void setCommStreetNo(String commStreetNo) {
       this.commStreetNo=setData(this.commStreetNo,commStreetNo);
    }

    /**
     * @param commLandMark the commLandMark to set
     */
    public void setCommLandMark(String commLandMark) {
         this.commLandMark=setData(this.commLandMark,commLandMark);
    }

    /**
     * @param commVillCity the commVillCity to set
     */
    public void setCommVillCity(String commVillCity) {
        this.commVillCity=setData(this.commVillCity,commVillCity);
    }

    /**
     * @param commDistrict the commDistrict to set
     */
    public void setCommDistrict(String commDistrict) {
         this.commDistrict=setData(this.commDistrict,commDistrict);
    }

    /**
     * @param commState the commState to set
     */
    public void setCommState(String commState) {
        this.commState=setData(this.commState,commState);
    }

    /**
     * @param commPinCode the commPinCode to set
     */
    public void setCommPinCode(String commPinCode) {
       this.commPinCode=setData(this.commPinCode,commPinCode);
    }

    /**
     * @param commTelephone the commTelephone to set
     */
    public void setCommTelephone(String commTelephone) {
        this.commTelephone=setData(this.commTelephone,commTelephone);
    }

    /**
     * @param areaVillageCode the areaVillageCode to set
     */
    public void setAreaVillageCode(String areaVillageCode) {
        this.areaVillageCode=setData(this.areaVillageCode,areaVillageCode);
    }

    /**
     * @param areaBlockCode the areaBlockCode to set
     */
    public void setAreaBlockCode(String areaBlockCode) {
         this.areaBlockCode=setData(this.areaBlockCode,areaBlockCode);
    }

    /**
     * @param areaDistCode the areaDistCode to set
     */
    public void setAreaDistCode(String areaDistCode) {
        this.areaDistCode=setData(this.areaDistCode,areaDistCode);
    }

    /**
     * @param areaStateCode the areaStateCode to set
     */
    public void setAreaStateCode(String areaStateCode) {
        this.areaStateCode=setData(this.areaStateCode,areaStateCode);
    }

    /**
     * @param fhgType the fhgType to set
     */
    public void setFhgType(String fhgType) {
         this.fhgType=setData(this.fhgType,fhgType);
    }

    /**
     * @param fhgName the fhgName to set
     */
    public void setFhgName(String fhgName) {
        this.fhgName=setData(this.fhgName,fhgName);
    }

    /**
     * @param operationMode the operationMode to set
     */
    public void setOperationMode(String operationMode) {
       this.operationMode=setData(this.operationMode,operationMode);
    }

    /**
     * @param sex the sex to set
     */
    public void setSex(String sex) {
       this.sex=setData(this.sex,sex);
    }

    /**
     * @param panGirNo the panGirNo to set
     */
    public void setPanGirNo(String panGirNo) {
        this.panGirNo=setData(this.panGirNo,panGirNo);
    }

    /**
     * @param dobDate the dobDate to set
     */
    public void setDobDate(String dobDate) {
       this.dobDate=setData(this.dobDate,dobDate);
    }

    /**
     * @param annualIncome the annualIncome to set
     */
    public void setAnnualIncomeCode(String annualIncome) {
       this.annualIncomeCode=setData(this.annualIncomeCode,annualIncome);
    }

    /**
     * @param category the category to set
     */
    public void setCategory(String category) {
       this.category=setData(this.category,category);
    }

    /**
     * @param qualification the qualification to set
     */
    public void setQualification(String qualification) {
        this.qualification=setData(this.qualification,qualification);
    }

    /**
     * @param eStatement the eStatement to set
     */
    public void seteStatement(String eStatement) {
        this.eStatement=setData(this.eStatement,eStatement);
    }

    /**
     * @param houseLoan the houseLoan to set
     */
    public void setHouseLoan(String houseLoan) {
      this.houseLoan=setData(this.houseLoan,houseLoan);
    }

    /**
     * @param chequeBook the chequeBook to set
     */
    public void setChequeBook(String chequeBook) {
        this.chequeBook=setData(this.chequeBook,chequeBook);
    }

    /**
     * @param vehicleLoan the vehicleLoan to set
     */
    public void setVehicleLoan(String vehicleLoan) {
       this.vehicleLoan=setData(this.vehicleLoan,vehicleLoan);
    }

    /**
     * @param mobileBanking the mobileBanking to set
     */
    public void setMobileBanking(String mobileBanking) {
       this.mobileBanking=setData(this.mobileBanking,mobileBanking);
    }

    /**
     * @param mutualFund the mutualFund to set
     */
    public void setMutualFund(String mutualFund) {
       this.mutualFund=setData(this.mutualFund,mutualFund);
    }

    /**
     * @param internetBanking the internetBanking to set
     */
    public void setInternetBanking(String internetBanking) {
       this.internetBanking=setData(this.internetBanking,internetBanking);
    }

    /**
     * @param lifeInsurance the lifeInsurance to set
     */
    public void setLifeInsurance(String lifeInsurance) {
        this.lifeInsurance=setData(this.lifeInsurance,lifeInsurance);
    }

    /**
     * @param creditCard the creditCard to set
     */
    public void setCreditCard(String creditCard) {
        this.creditCard=setData(this.creditCard,creditCard);
    }

    /**
     * @param pension the pension to set
     */
    public void setPension(String pension) {
       this.pension=setData(this.pension,pension);
    }

    /**
     * @param addOnOthers the addOnOthers to set
     */
    public void setAddOnOthers(String addOnOthers) {
       this.addOnOthers=setData(this.addOnOthers,addOnOthers);
    }

    /**
     * @param crossSellOthers the crossSellOthers to set
     */
    public void setCrossSellOthers(String crossSellOthers) {
        this.crossSellOthers=setData(this.crossSellOthers,crossSellOthers);
    }

    /**
     * @param atmRequest the atmRequest to set
     */
    public void setAtmRequest(String atmRequest) {
        this.atmRequest=setData(this.atmRequest,atmRequest);
    }

    /**
     * @param smsAlert the smsAlert to set
     */
    public void setSmsAlert(String smsAlert) {
       this.smsAlert=setData(this.smsAlert,smsAlert);
    }

    /**
     * @param emailId the emailId to set
     */
    public void setEmailId(String emailId) {
       this.emailId=setData(this.emailId,emailId);
    }

    /**
     * @param idProofType the idProofType to set
     */
    public void setIdProofType(String idProofType) {
       this.idProofType=setData(this.idProofType,idProofType);
    }

    /**
     * @param addressProofType the addressProofType to set
     */
    public void setAddressProofType(String addressProofType) {
        this.addressProofType=setData(this.addressProofType,addressProofType);
    }

    /**
     * @param introducerTitle the introducerTitle to set
     */
    public void setIntroducerTitle(String introducerTitle) {
        this.introducerTitle=setData(this.introducerTitle,introducerTitle);
    }

    /**
     * @param introducerName the introducerName to set
     */
    public void setIntroducerName(String introducerName) {
       this.introducerName=setData(this.introducerName,introducerName);
    }

    /**
     * @param introducerCustId the introducerCustId to set
     */
    public void setIntroducerCustId(String introducerCustId) {
       this.introducerCustId=setData(this.introducerCustId,introducerCustId);
    }

    /**
     * @param introducerAccNo the introducerAccNo to set
     */
    public void setIntroducerAccNo(String introducerAccNo) {
       this.introducerAccNo=setData(this.introducerAccNo,introducerAccNo);
    }

    /**
     * @param introducerKnownYear the introducerKnownYear to set
     */
    public void setIntroducerKnownYear(String introducerKnownYear) {
      this.introducerKnownYear=setData(this.introducerKnownYear,introducerKnownYear);
    }

    /**
     * @param nomineeAccNature the nomineeAccNature to set
     */
    public void setNomineeAccNature(String nomineeAccNature) {
       this.nomineeAccNature=setData(this.nomineeAccNature,nomineeAccNature);
    }

    /**
     * @param nomineeAge the nomineeAge to set
     */
    public void setNomineeAge(String nomineeAge) {
       this.nomineeAge=setData(this.nomineeAge,nomineeAge);
    }

    /**
     * @param nomineeAccNo the nomineeAccNo to set
     */
    public void setNomineeAccNo(String nomineeAccNo) {
       this.nomineeAccNo=setData(this.nomineeAccNo,nomineeAccNo);
    }

    /**
     * @param nomineeDob the nomineeDob to set
     */
    public void setNomineeDob(String nomineeDob) {
        this.nomineeDob=setData(this.nomineeDob,nomineeDob);
    }

    /**
     * @param nomineeAdDetails the nomineeAdDetails to set
     */
    public void setNomineeAdDetails(String nomineeAdDetails) {
        this.nomineeAdDetails=setData(this.nomineeAdDetails,nomineeAdDetails);
    }

    /**
     * @param nomineeGaurdianName the nomineeGaurdianName to set
     */
    public void setNomineeGaurdianName(String nomineeGaurdianName) {
       this.nomineeGaurdianName=setData(this.nomineeGaurdianName,nomineeGaurdianName);
    }

    /**
     * @param nomineeName the nomineeName to set
     */
    public void setNomineeName(String nomineeName) {
       this.nomineeName=setData(this.nomineeName,nomineeName);
    }

    /**
     * @param nomineeAddress the nomineeAddress to set
     */
    public void setNomineeAddress(String nomineeAddress) {
       this.nomineeAddress=setData(this.nomineeAddress,nomineeAddress);
    }

    /**
     * @param nomineeGuardianAge the nomineeGuardianAge to set
     */
    public void setNomineeGuardianAge(String nomineeGuardianAge) {
        this.nomineeGuardianAge=setData(this.nomineeGuardianAge,nomineeGuardianAge);
    }

    /**
     * @param nomineeRelation the nomineeRelation to set
     */
    public void setNomineeRelation(String nomineeRelation) {
       this.nomineeRelation=setData(this.nomineeRelation,nomineeRelation);
    }

    /**
     * @param nomineeGuardianAdd the nomineeGuardianAdd to set
     */
    public void setNomineeGuardianAdd(String nomineeGuardianAdd) {
        this.nomineeGuardianAdd=setData(this.nomineeGuardianAdd,nomineeGuardianAdd);
    }

    /**
     * @param minorNomiGuarTitle the minorNomiGuarTitle to set
     */
    public void setMinorNomiGuarTitle(String minorNomiGuarTitle) {
       this.minorNomiGuarTitle=setData(this.minorNomiGuarTitle,minorNomiGuarTitle);
    }

    /**
     * @param minorNomiGuarName the minorNomiGuarName to set
     */
    public void setMinorNomiGuarName(String minorNomiGuarName) {
       this.minorNomiGuarName=setData(this.minorNomiGuarName,minorNomiGuarName);
    }

    /**
     * @param minorNomiGuarAge the minorNomiGuarAge to set
     */
    public void setMinorNomiGuarAge(String minorNomiGuarAge) {
       this.minorNomiGuarAge=setData(this.minorNomiGuarAge,minorNomiGuarAge);
    }

    /**
     * @param minorNomiGuarRelType the minorNomiGuarRelType to set
     */
    public void setMinorNomiGuarRelType(String minorNomiGuarRelType) {
       this.minorNomiGuarRelType=setData(this.minorNomiGuarRelType,minorNomiGuarRelType);
    }

    /**
     * @param minorNomiGuarRelCode the minorNomiGuarRelCode to set
     */
    public void setMinorNomiGuarRelCode(String minorNomiGuarRelCode) {
       this.minorNomiGuarRelCode=setData(this.minorNomiGuarRelCode,minorNomiGuarRelCode);
    }

    /**
     * @param witness1Name the witness1Name to set
     */
    public void setWitness1Name(String witness1Name) {
      this.witness1Name=setData(this.witness1Name,witness1Name);
    }

    /**
     * @param witness2Name the witness2Name to set
     */
    public void setWitness2Name(String witness2Name) {
        this.witness2Name=setData(this.witness2Name,witness2Name);
    }

    /**
     * @param witness1Add the witness1Add to set
     */
    public void setWitness1Add(String witness1Add) {
       this.witness1Add=setData(this.witness1Add,witness1Add);
    }

    /**
     * @param witness2Add the witness2Add to set
     */
    public void setWitness2Add(String witness2Add) {
       this.witness2Add=setData(this.witness2Add,witness2Add);
    }

    /**
     * @param witness1Place the witness1Place to set
     */
    public void setWitness1Place(String witness1Place) {
      this.witness1Place=setData(this.witness1Place,witness1Place);
    }

    /**
     * @param witness2Place the witness2Place to set
     */
    public void setWitness2Place(String witness2Place) {
       this.witness2Place=setData(this.witness2Place,witness2Place);
    }

    /**
     * @param witness1Telephone the witness1Telephone to set
     */
    public void setWitness1Telephone(String witness1Telephone) {
      this.witness1Telephone=setData(this.witness1Telephone,witness1Telephone);
    }

    /**
     * @param witness2Telephone the witness2Telephone to set
     */
    public void setWitness2Telephone(String witness2Telephone) {
       this.witness2Telephone=setData(this.witness2Telephone,witness2Telephone);
    }

    /**
     * @param appl2Name the appl2Name to set
     */
    public void setAppl2Name(String appl2Name) {
       this.appl2Name=setData(this.appl2Name,appl2Name);
    }

    /**
     * @param appl2Pincode the appl2Pincode to set
     */
    public void setAppl2Pincode(String appl2Pincode) {
       this.appl2Pincode=setData(this.appl2Pincode,appl2Pincode);
    }

    /**
     * @param appl2FhgName the appl2FhgName to set
     */
    public void setAppl2FhgName(String appl2FhgName) {
      this.appl2FhgName=setData(this.appl2FhgName,appl2FhgName);
    }

    /**
     * @param appl2Telephone the appl2Telephone to set
     */
    public void setAppl2Telephone(String appl2Telephone) {
       this.appl2Telephone=setData(this.appl2Telephone,appl2Telephone);
    }

    /**
     * @param appl2Careof the appl2Careof to set
     */
    public void setAppl2Careof(String appl2Careof) {
       this.appl2Careof=setData(this.appl2Careof,appl2Careof);
    }

    /**
     * @param appl2Mobile the appl2Mobile to set
     */
    public void setAppl2Mobile(String appl2Mobile) {
       this.appl2Mobile=setData(this.appl2Mobile,appl2Mobile);
    }

    /**
     * @param appl2HouseNo the appl2HouseNo to set
     */
    public void setAppl2HouseNo(String appl2HouseNo) {
       this.appl2HouseNo=setData(this.appl2HouseNo,appl2HouseNo);
    }

    /**
     * @param appl2Sex the appl2Sex to set
     */
    public void setAppl2Sex(String appl2Sex) {
       this.appl2Sex=setData(this.appl2Sex,appl2Sex);
    }

    /**
     * @param appl2StreetNo the appl2StreetNo to set
     */
    public void setAppl2StreetNo(String appl2StreetNo) {
        this.appl2StreetNo=setData(this.appl2StreetNo,appl2StreetNo);
    }

    /**
     * @param appl2Dob the appl2Dob to set
     */
    public void setAppl2Dob(String appl2Dob) {
        this.appl2Dob=setData(this.appl2Dob,appl2Dob);
    }

    /**
     * @param appl2Landmark the appl2Landmark to set
     */
    public void setAppl2Landmark(String appl2Landmark) {
        this.appl2Landmark=setData(this.appl2Landmark,appl2Landmark);
    }

    /**
     * @param appl2Occupation the appl2Occupation to set
     */
    public void setAppl2Occupation(String appl2Occupation) {
      this.appl2Occupation=setData(this.appl2Occupation,appl2Occupation);
    }

    /**
     * @param appl2VillCity the appl2VillCity to set
     */
    public void setAppl2VillCity(String appl2VillCity) {
        this.appl2VillCity=setData(this.appl2VillCity,appl2VillCity);
    }

    /**
     * @param appl2Category the appl2Category to set
     */
    public void setAppl2Category(String appl2Category) {
      this.appl2Category=setData(this.appl2Category,appl2Category);
    }

    /**
     * @param appl2District the appl2District to set
     */
    public void setAppl2District(String appl2District) {
       this.appl2District=setData(this.appl2District,appl2District);
    }

    /**
     * @param appl2IdProof the appl2IdProof to set
     */
    public void setAppl2IdProof(String appl2IdProof) {
       this.appl2IdProof=setData(this.appl2IdProof,appl2IdProof);
    }

    /**
     * @param appl2State the appl2State to set
     */
    public void setAppl2State(String appl2State) {
       this.appl2State=setData(this.appl2State,appl2State);
    }

    /**
     * @param appl2AddProof the appl2AddProof to set
     */
    public void setAppl2AddProof(String appl2AddProof) {
       this.appl2AddProof=setData(this.appl2AddProof,appl2AddProof);
    }

    /**
     * @param rightThumb the rightThumb to set
     */
    public void setRightThumb(String rightThumb) {
       this.rightThumb=setData(this.rightThumb,rightThumb);
    }

    /**
     * @param rightIndex the rightIndex to set
     */
    public void setRightIndex(String rightIndex) {
       this.rightIndex=setData(this.rightIndex,rightIndex);
    }

    /**
     * @param rightMiddle the rightMiddle to set
     */
    public void setRightMiddle(String rightMiddle) {
      this.rightMiddle=setData(this.rightMiddle,rightMiddle);
    }

    /**
     * @param rightRing the rightRing to set
     */
    public void setRightRing(String rightRing) {
       this.rightRing=setData(this.rightRing,rightRing);
    }

    /**
     * @param rightSmall the rightSmall to set
     */
    public void setRightSmall(String rightSmall) {
       this.rightSmall=setData(this.rightSmall,rightSmall);
    }

    /**
     * @param leftThumb the leftThumb to set
     */
    public void setLeftThumb(String leftThumb) {
       this.leftThumb=setData(this.leftThumb,leftThumb);
    }

    /**
     * @param leftIndex the leftIndex to set
     */
    public void setLeftIndex(String leftIndex) {
       this.leftIndex=setData(this.leftIndex,leftIndex);
    }

    /**
     * @param leftMiddle the leftMiddle to set
     */
    public void setLeftMiddle(String leftMiddle) {
       this.leftMiddle=setData(this.leftMiddle,leftMiddle);
    }

    /**
     * @param leftRing the leftRing to set
     */
    public void setLeftRing(String leftRing) {
      this.leftRing=setData(this.leftRing,leftRing);
    }

    /**
     * @param leftSmall the leftSmall to set
     */
    public void setLeftSmall(String leftSmall) {
       this.leftSmall=setData(this.leftSmall,leftSmall);
    }

    /**
     * @param custPin the custPin to set
     */
    public void setCustPin(String custPin) {
       this.custPin=setData(this.custPin,custPin);
    }

    /**
     * @param confirmCustPin the confirmCustPin to set
     */
    public void setConfirmCustPin(String confirmCustPin) {
       this.confirmCustPin=setData(this.confirmCustPin,confirmCustPin);
    }

    /**
     * @param familyMemb1Name the familyMemb1Name to set
     */
    public void setFamilyMemb1Name(String familyMemb1Name) {
       this.familyMemb1Name=setData(this.familyMemb1Name,familyMemb1Name);
    }

    /**
     * @param familyMemb1Relation the familyMemb1Relation to set
     */
    public void setFamilyMemb1Relation(String familyMemb1Relation) {
        this.familyMemb1Relation=setData(this.familyMemb1Relation,familyMemb1Relation);
    }

    /**
     * @param familyMemb1Sex the familyMemb1Sex to set
     */
    public void setFamilyMemb1Sex(String familyMemb1Sex) {
       this.familyMemb1Sex=setData(this.familyMemb1Sex,familyMemb1Sex);
    }

    /**
     * @param familyMemb1Age the familyMemb1Age to set
     */
    public void setFamilyMemb1Age(String familyMemb1Age) {
       this.familyMemb1Age=setData(this.familyMemb1Age,familyMemb1Age);
    }

    /**
     * @param familyMemb1Occup the familyMemb1Occup to set
     */
    public void setFamilyMemb1Occup(String familyMemb1Occup) {
       this.familyMemb1Occup=setData(this.familyMemb1Occup,familyMemb1Occup);
    }

    /**
     * @param familyMemb1Qualification the familyMemb1Qualification to set
     */
    public void setFamilyMemb1Qualification(String familyMemb1Qualification) {
       this.familyMemb1Qualification=setData(this.familyMemb1Qualification,familyMemb1Qualification);
    }

    /**
     * @param familyMemb2Name the familyMemb2Name to set
     */
    public void setFamilyMemb2Name(String familyMemb2Name) {
       this.familyMemb2Name=setData(this.familyMemb2Name,familyMemb2Name);
    }

    /**
     * @param familyMemb2Relation the familyMemb2Relation to set
     */
    public void setFamilyMemb2Relation(String familyMemb2Relation) {
         this.familyMemb2Relation=setData(this.familyMemb2Relation,familyMemb2Relation);
    }

    /**
     * @param familyMemb2Sex the familyMemb2Sex to set
     */
    public void setFamilyMemb2Sex(String familyMemb2Sex) {
        this.familyMemb2Sex=setData(this.familyMemb2Sex,familyMemb2Sex);
    }

    /**
     * @param familyMemb2Age the familyMemb2Age to set
     */
    public void setFamilyMemb2Age(String familyMemb2Age) {
       this.familyMemb2Age=setData(this.familyMemb2Age,familyMemb2Age);
    }

    /**
     * @param familyMemb2Occup the familyMemb2Occup to set
     */
    public void setFamilyMemb2Occup(String familyMemb2Occup) {
        this.familyMemb2Occup=setData(this.familyMemb2Occup,familyMemb2Occup);
    }

    /**
     * @param familyMemb2Qualification the familyMemb2Qualification to set
     */
    public void setFamilyMemb2Qualification(String familyMemb2Qualification) {
        this.familyMemb2Qualification=setData(this.familyMemb2Qualification,familyMemb2Qualification);
    }

    /**
     * @param familyMemb3Name the familyMemb3Name to set
     */
    public void setFamilyMemb3Name(String familyMemb3Name) {
       this.familyMemb3Name=setData(this.familyMemb3Name,familyMemb3Name);
    }

    /**
     * @param familyMemb3Relation the familyMemb3Relation to set
     */
    public void setFamilyMemb3Relation(String familyMemb3Relation) {
       this.familyMemb3Relation=setData(this.familyMemb3Relation,familyMemb3Relation);
    }

    /**
     * @param familyMemb3Sex the familyMemb3Sex to set
     */
    public void setFamilyMemb3Sex(String familyMemb3Sex) {
       this.familyMemb3Sex=setData(this.familyMemb3Sex,familyMemb3Sex);
    }

    /**
     * @param familyMemb3Age the familyMemb3Age to set
     */
    public void setFamilyMemb3Age(String familyMemb3Age) {
        this.familyMemb3Age=setData(this.familyMemb3Age,familyMemb3Age);
    }

    /**
     * @param familyMemb3Occup the familyMemb3Occup to set
     */
    public void setFamilyMemb3Occup(String familyMemb3Occup) {
        this.familyMemb3Occup=setData(this.familyMemb3Occup,familyMemb3Occup);
    }

    /**
     * @param familyMemb3Qualification the familyMemb3Qualification to set
     */
    public void setFamilyMemb3Qualification(String familyMemb3Qualification) {
       this.familyMemb3Qualification=setData(this.familyMemb3Qualification,familyMemb3Qualification);
    }

    /**
     * @param loanAmountDue the loanAmountDue to set
     */
    public void setLoanAmountDue(String loanAmountDue) {
       this.loanAmountDue=setData(this.loanAmountDue,loanAmountDue);
    }

    /**
     * @param liveStock the liveStock to set
     */
    public void setLiveStock(String liveStock) {
       this.liveStock=setData(this.liveStock,liveStock);
    }

    /**
     * @param agrlImpl the agrlImpl to set
     */
    public void setAgrlImpl(String agrlImpl) {
        this.agrlImpl=setData(this.agrlImpl,agrlImpl);
    }

    /**
     * @param activity the activity to set
     */
    public void setActivity(String activity) {
         this.activity=setData(this.activity,activity);
        
    }

    /**
     * @param assetVehicle the assetVehicle to set
     */
    public void setAssetVehicle(String assetVehicle) {
       this.assetVehicle=setData(this.assetVehicle,assetVehicle);
    }

    /**
     * @param loanReuired the loanReuired to set
     */
    public void setLoanReuired(String loanReuired) {
        this.loanReuired=setData(this.loanReuired,loanReuired);
    }

    /**
     * @param assetAnyOther the assetAnyOther to set
     */
    public void setAssetAnyOther(String assetAnyOther) {
        this.assetAnyOther=setData(this.assetAnyOther,assetAnyOther);
    }

    /**
     * @param loanAccNomineeName the loanAccNomineeName to set
     */
    public void setLoanAccNomineeName(String loanAccNomineeName) {
       this.loanAccNomineeName=setData(this.loanAccNomineeName,loanAccNomineeName);
    }

    /**
     * @param loanSource the loanSource to set
     */
    public void setLoanSource(String loanSource) {
        this.loanSource=setData(this.loanSource,loanSource);
    }

    /**
     * @param loanAccNomineeRelation the loanAccNomineeRelation to set
     */
    public void setLoanAccNomineeRelation(String loanAccNomineeRelation) {
       this.loanAccNomineeRelation=setData(this.loanAccNomineeRelation,loanAccNomineeRelation);
    }

    /**
     * @param loanPurpose the loanPurpose to set
     */
    public void setLoanPurpose(String loanPurpose) {
         this.loanPurpose=setData(this.loanPurpose,loanPurpose);
    }

    public void setSubkLoanPurpose(String subkLoanPurpose) {
        this.subkLoanPurpose=setData(this.subkLoanPurpose,subkLoanPurpose);
    }
    
    /**
     * @param loanAccNomineeAge the loanAccNomineeAge to set
     */
    public void setLoanAccNomineeAge(String loanAccNomineeAge) {
       this.loanAccNomineeAge=setData(this.loanAccNomineeAge,loanAccNomineeAge);
    }

    /**
     * @param amountBorrowed the amountBorrowed to set
     */
    public void setAmountBorrowed(String amountBorrowed) {
        this.amountBorrowed=setData(this.amountBorrowed,amountBorrowed);
    }

    /**
     * @param loanAccNomineeResident the loanAccNomineeResident to set
     */
    public void setLoanAccNomineeResident(String loanAccNomineeResident) {
       this.loanAccNomineeResident=setData(this.loanAccNomineeResident,loanAccNomineeResident);
    }

    /**
     * @param isFPCaptured the isFPCaptured to set
     */
    public void setIsFPCaptured(String isFPCaptured) {
        this.isFPCaptured=setData(this.isFPCaptured,isFPCaptured);
    }

    /**
     * @return the addOnOthersDesc
     */
    @XmlElement(name="RequestedOtherAddonDetails")
    public String getAddOnOthersDesc() {
		if(addOnOthersDesc!=null)
        return (addOnOthersDesc);
		else
		return null;
	    }

    /**
     * @param addOnOthersDesc the addOnOthersDesc to set
     */
    public void setAddOnOthersDesc(String addOnOthersDesc) {
        this.addOnOthersDesc=setData(this.addOnOthersDesc,addOnOthersDesc);
    }

    /**
     * @return the crossSellOthersDesc
     */
    @XmlElement(name="RequestedOtherProductDetails")
    public String getCrossSellOthersDesc() {
		if(crossSellOthersDesc!=null)
        return (crossSellOthersDesc);
		else
		return null;
    }

    /**
     * @param crossSellOthersDesc the crossSellOthersDesc to set
     */
    public void setCrossSellOthersDesc(String crossSellOthersDesc) {
         this.crossSellOthersDesc=setData(this.crossSellOthersDesc,crossSellOthersDesc);
    }

    /**
     * @return the appl1Age
     */
    @XmlElement(name="Applicant_Age")
    public String getAppl1Age() {
		if(appl1Age!=null)
        return (appl1Age);
		else
		return null;
	    }

    /**
     * @param appl1Age the appl1Age to set
     */
    public void setAppl1Age(String appl1Age) {
      this.appl1Age=setData(this.appl1Age,appl1Age);
    }

    /**
     * @return the subSectorCode
     */
    @XmlElement(name="Sub_Sector_CODE")
    public String getSubSectorCode() {
			if(subSectorCode!=null)
        return (subSectorCode);
		else
		return null;
    }

    /**
     * @param subSectorCode the subSectorCode to set
     */
    public void setSubSectorCode(String subSectorCode) {
       this.subSectorCode=setData(this.subSectorCode,subSectorCode);
    }

    /**
     * @return the activityCode
     */
    @XmlElement(name="Activity_CODE")
    public String getActivityCode() {
		if(activityCode!=null)
        return (activityCode);
		else
		return null;
    }

    /**
     * @param activityCode the activityCode to set
     */
    public void setActivityCode(String activityCode) {
        this.activityCode=setData(this.activityCode,activityCode);
    }

    /**
     * @return the collateralCode
     */
    @XmlElement(name="Collateral_Code")
    public String getCollateralCode() {
		if(collateralCode!=null)
        return (collateralCode);
		else
		return null;
    }

    /**
     * @param collateralCode the collateralCode to set
     */
    public void setCollateralCode(String collateralCode) {
         this.collateralCode=setData(this.collateralCode,collateralCode);
    }

    /**
     * @return the collateralGroup
     */
    @XmlElement(name="Collateral_Group")
    public String getCollateralGroup() {
		if(collateralGroup!=null)
        return (collateralGroup);
		else
		return null;
    }

    /**
     * @param collateralGroup the collateralGroup to set
     */
    public void setCollateralGroup(String collateralGroup) {
        this.collateralGroup=setData(this.collateralGroup,collateralGroup);
    }

    /**
     * @return the collateralClass
     */
    @XmlElement(name="Collateral_Class")
    public String getCollateralClass() {
		if(collateralClass!=null)
        return (collateralClass);
		else
		return null;
}

    /**
     * @param collateralClass the collateralClass to set
     */
    public void setCollateralClass(String collateralClass) {
      this.collateralClass=setData(this.collateralClass,collateralClass);
    }

    /**
     * @return the idProofImagePath
     */
    @XmlElement(name="")
    public String getIdProofImagePath() {
		if(idProofImagePath!=null)
        return (idProofImagePath);
		else
		return null;
}

    /**
     * @param idProofImagePath the idProofImagePath to set
     */
    public void setIdProofImagePath(String idProofImagePath) {
        this.idProofImagePath=setData(this.idProofImagePath,idProofImagePath);
    }

    /**
     * @return the addressProofImagePath
     */
    @XmlElement(name="")
    public String getAddressProofImagePath() {
		if(addressProofImagePath!=null)
        return (addressProofImagePath);
		else
		return null;
    }

    /**
     * @param addressProofImagePath the addressProofImagePath to set
     */
    public void setAddressProofImagePath(String addressProofImagePath) {
        this.addressProofImagePath=setData(this.addressProofImagePath,addressProofImagePath);
    }

    /**
     * @return the appl1ImagePath
     */
    @XmlElement(name="")
    public String getAppl1ImagePath() {
		if(appl1ImagePath!=null)
        return (appl1ImagePath);
		else
		return null;
		   }

    /**
     * @param appl1ImagePath the appl1ImagePath to set
     */
    public void setAppl1ImagePath(String appl1ImagePath) {
        this.appl1ImagePath=setData(this.appl1ImagePath,appl1ImagePath);
    }

    /**
     * @return the nomineeCity
     */
    @XmlElement(name="Nominee_City_CODE")
    public String getNomineeCity() {
			if(nomineeCity!=null)
        return (nomineeCity);
		else
		return null;
		    }

    /**
     * @param nomineeCity the nomineeCity to set
     */
    public void setNomineeCity(String nomineeCity) {
        this.nomineeCity=setData(this.nomineeCity,nomineeCity);
    }

    /**
     * @return the loanschemeCODE
     */
    @XmlElement(name="Loan_Scheme_CODE")
    public String getLoanschemeCODE() {
		if(loanschemeCODE!=null)
        return (loanschemeCODE);
		else
		return null;
      
    }

    /**
     * @param loanschemeCODE the loanschemeCODE to set
     */
    public void setLoanschemeCODE(String loanschemeCODE) {
       this.loanschemeCODE=setData(this.loanschemeCODE,loanschemeCODE);
    }

    /**
     * @return the solIdCode
     */
    @XmlElement(name="SolID_CODE")
    public String getSolIdCode() {
		if(solIdCode!=null)
        return (solIdCode);
		else
		return null;
    }

    /**
     * @param solIdCode the solIdCode to set
     */
    public void setSolIdCode(String solIdCode) {
       this.solIdCode=setData(this.solIdCode,solIdCode);
    }

    /**
     * @return the SexofApplicant
     */
    @XmlElement(name="SexofApplicant")
    public String getSexofApplicant() {
		if(SexofApplicant!=null)
        return (SexofApplicant);
		else
		return null;
		    }

    /**
     * @param SexofApplicant the SexofApplicant to set
     */
    public void setSexofApplicant(String SexofApplicant) {
        this.SexofApplicant=setData(this.SexofApplicant,SexofApplicant);
    }

    /**
     * @return the intRate
     */
    @XmlElement(name="InterestRate")
    public String getIntRate() {
			if(intRate!=null)
        return (intRate);
		else
		return null;
    }

    /**
     * @param intRate the intRate to set
     */
    public void setIntRate(String intRate) {
        this.intRate=setData(this.intRate,intRate);
    }

    /**
     * @return the industryTypeCode
     */
    @XmlElement(name="IndustryType_CODE")
    public String getIndustryTypeCode() {
		if(industryTypeCode!=null)
        return (industryTypeCode);
		else
		return null;
	}

    /**
     * @param industryTypeCode the industryTypeCode to set
     */
    public void setIndustryTypeCode(String industryTypeCode) {
        this.industryTypeCode=setData(this.industryTypeCode,industryTypeCode);
    }

    /**
     * @return the Education
     */
    @XmlElement(name="Education")
    public String getEducation() {
		if(Education!=null)
        return (Education);
		else
		return null;
    }

    /**
     * @param Education the Education to set
     */
    public void setEducation(String Education) {
        this.Education=setData(this.Education,Education);
    }

    @XmlElement(name="PermSubDistrict")
    public String getPermSubDistrict() {
			if(permSubDistrict!=null)
        return (permSubDistrict);
		else
		return null;
    }

    public void setPermSubDistrict(String permSubDistrict) {
       this.permSubDistrict=setData(this.permSubDistrict,permSubDistrict);
    }
    @XmlElement(name="CommSubDistrict")
    public String getCommSubDistrict() {
			if(commSubDistrict!=null)
        return (commSubDistrict);
		else
		return null;
}

    public void setCommSubDistrict(String commSubDistrict) {
       this.commSubDistrict=setData(this.commSubDistrict,commSubDistrict);
    }

    @XmlElement(name="PermVillage")//@XmlElement(name="Permanent_Village_CODE")
    public String getPermVillage() {
			if(permVillage!=null)
        return (permVillage);
		else
		return null;
	    }

    public void setPermVillage(String permVillage) {
         this.permVillage=setData(this.permVillage,permVillage);
    }

    @XmlElement(name="CommVillage")//@XmlElement(name="Comm_Village_CODE")
    public String getCommVillage() {
			if(commVillage!=null)
        return (commVillage);
		else
		return null;
    }

    public void setCommVillage(String commVillage) {
        this.commVillage=setData(this.commVillage,commVillage);
    }
    @XmlElement(name="HouseLoc_Latitude")
    public String getHouseLoc_Latitude() {
        if(this.HouseLoc_Latitude!=null){
            return (HouseLoc_Latitude);
        }else
        {
          return null;
        }
    }

    public void setHouseLoc_Latitude(String HouseLoc_Latitude) {
        this.HouseLoc_Latitude=setData(this.HouseLoc_Latitude,HouseLoc_Latitude);
    }

    @XmlElement(name="HouseLoc_Longitude")
    public String getHouseLoc_Longitude() {
        if(this.HouseLoc_Longitude!=null){
            return (HouseLoc_Longitude);
        }else
        {
          return null;
        }
    }

    public void setHouseLoc_Longitude(String HouseLoc_Longitude) {
        this.HouseLoc_Longitude=setData(this.HouseLoc_Longitude,HouseLoc_Longitude);
    }

    @XmlElement(name="BusinessLoc_Latitude")
    public String getBusinessLoc_Latitude() {
        if(this.BusinessLoc_Latitude!=null){
            return (BusinessLoc_Latitude);
        }else
        {
          return null;
        }
    }

    public void setBusinessLoc_Latitude(String BusinessLoc_Latitude) {
        this.BusinessLoc_Latitude=setData(this.BusinessLoc_Latitude,BusinessLoc_Latitude);
    }

    @XmlElement(name="BusinessLoc_Longitude")
    public String getBusinessLoc_Longitude() {
        if(this.BusinessLoc_Longitude!=null){
            return (BusinessLoc_Longitude);
        }else
        {
          return null;
        }
    }

    public void setBusinessLoc_Longitude(String BusinessLoc_Longitude) {
        this.BusinessLoc_Longitude=setData(this.BusinessLoc_Longitude,BusinessLoc_Longitude);
    }
    @XmlElement(name = "Ekyc_AuthCode")
    public String getEkyc_AuthCode() {
        return ekyc_AuthCode;
    }

    public void setEkyc_AuthCode(String ekyc_AuthCode) {
        this.ekyc_AuthCode = ekyc_AuthCode;
    }
    
    @XmlElement(name = "Ekyc_createdDatetime")
    public String getEkyc_createdDatetime() {
        return ekyc_createdDatetime;
    }

    public void setEkyc_createdDatetime(String ekyc_createdDatetime) {
        this.ekyc_createdDatetime = ekyc_createdDatetime;
    }
    
    @XmlElement(name = "Ekyc_ApplicantPhoto")
    public String getEkyc_ApplicantPhoto() {
        return ekyc_ApplicantPhoto;
    }

    public void setEkyc_ApplicantPhoto(String ekyc_ApplicantPhoto) {
        this.ekyc_ApplicantPhoto = ekyc_ApplicantPhoto;
    }
    
    
    
    /**
     * @return the runningSince
     */
    @XmlElement(name="RUNNING_SINCE")
    public String getRunningSince() {
		if(runningSince!=null)
        return (runningSince);
		else
		return null;
    }

    /**
     * @param runningSince the runningSince to set
     */
    public void setRunningSince(String runningSince) {
        this.runningSince=setData(this.runningSince,runningSince);
    }

    /**
     * @return the yearsofExp
     */
    @XmlElement(name="YEARS_OF_EXPERIENCE")
    public String getYearsofExp() {
		if(yearsofExp!=null)
        return (yearsofExp);
		else
		return null;
    }

    /**
     * @param yearsofExp the yearsofExp to set
     */
    public void setYearsofExp(String yearsofExp) {
        this.yearsofExp=setData(this.yearsofExp,yearsofExp);
    }
    
    
    private String setData(String reference,String value)
    {///////////////////////////

        try {
        if((null!=value &&!("null").equalsIgnoreCase(value)))
        {
            reference=value;
            //System.out.println("DATA " +reference);
          
            
        }
        else
        {
            reference=null;
              //System.out.println("DATA " +reference);
               
        }
        }
        
        catch(Exception e)
        {
            e.printStackTrace();
            
        }
          return reference;
    }
}
