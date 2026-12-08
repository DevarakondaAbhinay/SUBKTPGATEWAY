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
public class LoanOriginationForm extends LoanPreacquisitionForm implements Comparable<LoanOriginationForm>{

    private Long productCode;
    private String transType;
    private String loanAcNo;
    private String loanBranch;
    private String applicationStatus;
    private String savingAccountNo;
    private String loanPurpose;
    private String loanAmountRecommended;
    private String loanAmountSanctioned;
    private String instalmentAmount;
    private String noOfInstalments;
    private String liveStock;
    private String agrlImplements;
    private String vehicles;
    private String otherAssets;
    private String loanAvailedSource;
    private String loanAvailedPurpose;
    private String loanAvailedAmountBorrowed;
    private String loanAvailedAmountDue;
    private String f1Name;
    private String f1Relationship;
    private String f1Sex;
    private String f1Age;
    private String f1Occupation;
    private String f1Education;
    private String f2Name;
    private String f2Relationship;
    private String f2Sex;
    private String f2Age;
    private String f2Occupation;
    private String f2Education;
    private String f3Name;
    private String f3Relationship;
    private String f3Sex;
    private String f3Age;
    private String f3Occupation;
    private String f3Education;
    private String nomineeName2;
    private String nomineeRelationship2;
    private String nomineeAge2;
    private String nomineeAddress2;
    private String financialAssistanceSoughtforActivity;
    private String financialAssistanceSoughtforLoanRequired;
    private String bCVerificationStatus;
    private String bCUpdatedDatetime;
    private String fXVerificationStatus;
    private String fXRemarks;
    private String fxUpdatedDatetime;
    private String fXAppraisalVerificationStatus;
    private String fxAppraisalUpdatedDatetime;
    private String tEVerificationStatus;
    private String tERemarks;
    private String tEUpdatedDatetime;
    private String uHVerificationStatus;
    private String uHRemarks;
    private String uHUpdatedDatetime;
    private String HOLCVerificationStatus;
    private String HOLCUpdatedDatetime;
    private String bankVerificationStatus;
    private String bankRemarks;
    private String bankUpdatedDatetime;
    private String remarks;
    private String savingACInfo;
    private String finalStatusBy;
    private String finalRemarks;
    private String loanType;
    private String subsectorCode;
    private String activityCode;
    private String freeCode;
    private String collateralCode;
    private String collateralGroup;
    private String collateralClass;
    private String loan_scheme_CODE;
    private String interestRateSanctioned;
    private String industryTypeCode;
    private String GuarantorName;
    
    String UH_Recommended_LoanAmount;
    String UH_Recommended_InstalmentAmount;
    String UH_Recommended_NoOfMonths;
    
    
    private String HouseLoc_Latitude;
    private String HouseLoc_Longitude;
    private String BusinessLoc_Latitude;
    private String BusinessLoc_Longitude;
    
    private String cibilReportUpload;
    
    private String cmVerificationStatus;
    private String cmUpdatedDatetime;
    
    private String ekyc_ApplicantPhoto;

    
    public String getUH_Recommended_LoanAmount() {
        return UH_Recommended_LoanAmount;
    }

    public void setUH_Recommended_LoanAmount(String UH_Recommended_LoanAmount) {
        this.UH_Recommended_LoanAmount = UH_Recommended_LoanAmount;
    }

    public String getUH_Recommended_InstalmentAmount() {
        return UH_Recommended_InstalmentAmount;
    }

    public void setUH_Recommended_InstalmentAmount(String UH_Recommended_InstalmentAmount) {
        this.UH_Recommended_InstalmentAmount = UH_Recommended_InstalmentAmount;
    }

    public String getUH_Recommended_NoOfMonths() {
        return UH_Recommended_NoOfMonths;
    }

    public void setUH_Recommended_NoOfMonths(String UH_Recommended_NoOfMonths) {
        this.UH_Recommended_NoOfMonths = UH_Recommended_NoOfMonths;
    }

    public Long getProductCode() {
        return productCode;
    }

    public void setProductCode(Long productCode) {
        this.productCode = productCode;
    }
    
    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getLoan_scheme_CODE() {
        return loan_scheme_CODE;
    }

    public String getIndustryTypeCode() {
        return industryTypeCode;
    }

    public void setIndustryTypeCode(String industryTypeCode) {
        this.industryTypeCode = industryTypeCode;
    }

    public String getGuarantorName() {
        return GuarantorName;
    }

    public void setGuarantorName(String GuarantorName) {
        this.GuarantorName = GuarantorName;
    }
    
    public String getInterestRateSanctioned() {
        return interestRateSanctioned;
    }

    public void setInterestRateSanctioned(String interestRateSanctioned) {
        this.interestRateSanctioned = interestRateSanctioned;
    }

    public void setLoan_scheme_CODE(String loan_scheme_CODE) {
        this.loan_scheme_CODE = loan_scheme_CODE;
    }

    public String getSubsectorCode() {
        return subsectorCode;
    }

    public String getCollateralCode() {
        return collateralCode;
    }

    public void setCollateralCode(String collateralCode) {
        this.collateralCode = collateralCode;
    }

    public String getCollateralGroup() {
        return collateralGroup;
    }

    public void setCollateralGroup(String collateralGroup) {
        this.collateralGroup = collateralGroup;
    }

    public String getCollateralClass() {
        return collateralClass;
    }

    public void setCollateralClass(String collateralClass) {
        this.collateralClass = collateralClass;
    }

    public String getFreeCode() {
        return freeCode;
    }

    public void setFreeCode(String freeCode) {
        this.freeCode = freeCode;
    }

    public void setSubsectorCode(String subsectorCode) {
        this.subsectorCode = subsectorCode;
    }

    public String getActivityCode() {
        return activityCode;
    }

    public void setActivityCode(String activityCode) {
        this.activityCode = activityCode;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getFinalStatusBy() {
        return finalStatusBy;
    }

    public void setFinalStatusBy(String finalStatusBy) {
        this.finalStatusBy = finalStatusBy;
    }

    public String getFinalRemarks() {
        return finalRemarks;
    }

    public void setFinalRemarks(String finalRemarks) {
        this.finalRemarks = finalRemarks;
    }

    public String getLoanBranch() {
        return loanBranch;
    }

    public void setLoanBranch(String loanBranch) {
        this.loanBranch = loanBranch;
    }

    public String getLoanPurpose() {
        return loanPurpose;
    }

    public void setLoanPurpose(String loanPurpose) {
        this.loanPurpose = loanPurpose;
    }

    public String getLoanAmountRecommended() {
        return loanAmountRecommended;
    }

    public void setLoanAmountRecommended(String loanAmountRecommended) {
        this.loanAmountRecommended = loanAmountRecommended;
    }

    public String getLoanAmountSanctioned() {
        return loanAmountSanctioned;
    }

    public void setLoanAmountSanctioned(String loanAmountSanctioned) {
        this.loanAmountSanctioned = loanAmountSanctioned;
    }

    public String getInstalmentAmount() {
        return instalmentAmount;
    }

    public void setInstalmentAmount(String instalmentAmount) {
        this.instalmentAmount = instalmentAmount;
    }

    public String getNoOfInstalments() {
        return noOfInstalments;
    }

    public void setNoOfInstalments(String noOfInstalments) {
        this.noOfInstalments = noOfInstalments;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public String getSavingACInfo() {
        return savingACInfo;
    }

    public void setSavingACInfo(String savingACInfo) {
        this.savingACInfo = savingACInfo;
    }

    public String getNomineeName2() {
        return nomineeName2;
    }

    public void setNomineeName2(String nomineeName2) {
        this.nomineeName2 = nomineeName2;
    }

    public String getNomineeRelationship2() {
        return nomineeRelationship2;
    }

    public void setNomineeRelationship2(String nomineeRelationship2) {
        this.nomineeRelationship2 = nomineeRelationship2;
    }

    public String getNomineeAge2() {
        return nomineeAge2;
    }

    public void setNomineeAge2(String nomineeAge2) {
        this.nomineeAge2 = nomineeAge2;
    }

    public String getNomineeAddress2() {
        return nomineeAddress2;
    }

    public void setNomineeAddress2(String nomineeAddress2) {
        this.nomineeAddress2 = nomineeAddress2;
    }

    public String getLoanAcNo() {
        return loanAcNo;
    }

    public void setLoanAcNo(String loanAcNo) {
        this.loanAcNo = loanAcNo;
    }

    public String getSavingAccountNo() {
        return savingAccountNo;
    }

    public void setSavingAccountNo(String savingAccountNo) {
        this.savingAccountNo = savingAccountNo;
    }

    public String getLiveStock() {
        return liveStock;
    }

    public void setLiveStock(String liveStock) {
        this.liveStock = liveStock;
    }

    public String getAgrlImplements() {
        return agrlImplements;
    }

    public void setAgrlImplements(String agrlImplements) {
        this.agrlImplements = agrlImplements;
    }

    public String getVehicles() {
        return vehicles;
    }

    public void setVehicles(String vehicles) {
        this.vehicles = vehicles;
    }

    public String getOtherAssets() {
        return otherAssets;
    }

    public void setOtherAssets(String otherAssets) {
        this.otherAssets = otherAssets;
    }

    public String getLoanAvailedSource() {
        return loanAvailedSource;
    }

    public void setLoanAvailedSource(String loanAvailedSource) {
        this.loanAvailedSource = loanAvailedSource;
    }

    public String getLoanAvailedPurpose() {
        return loanAvailedPurpose;
    }

    public void setLoanAvailedPurpose(String loanAvailedPurpose) {
        this.loanAvailedPurpose = loanAvailedPurpose;
    }

    public String getLoanAvailedAmountBorrowed() {
        return loanAvailedAmountBorrowed;
    }

    public void setLoanAvailedAmountBorrowed(String loanAvailedAmountBorrowed) {
        this.loanAvailedAmountBorrowed = loanAvailedAmountBorrowed;
    }

    public String getLoanAvailedAmountDue() {
        return loanAvailedAmountDue;
    }

    public void setLoanAvailedAmountDue(String loanAvailedAmountDue) {
        this.loanAvailedAmountDue = loanAvailedAmountDue;
    }

    public String getF1Name() {
        return f1Name;
    }

    public void setF1Name(String f1Name) {
        this.f1Name = f1Name;
    }

    public String getF1Relationship() {
        return f1Relationship;
    }

    public void setF1Relationship(String f1Relationship) {
        this.f1Relationship = f1Relationship;
    }

    public String getF1Sex() {
        return f1Sex;
    }

    public void setF1Sex(String f1Sex) {
        this.f1Sex = f1Sex;
    }

    public String getF1Age() {
        return f1Age;
    }

    public void setF1Age(String f1Age) {
        this.f1Age = f1Age;
    }

    public String getF1Occupation() {
        return f1Occupation;
    }

    public void setF1Occupation(String f1Occupation) {
        this.f1Occupation = f1Occupation;
    }

    public String getF1Education() {
        return f1Education;
    }

    public void setF1Education(String f1Education) {
        this.f1Education = f1Education;
    }

    public String getF2Name() {
        return f2Name;
    }

    public void setF2Name(String f2Name) {
        this.f2Name = f2Name;
    }

    public String getF2Relationship() {
        return f2Relationship;
    }

    public void setF2Relationship(String f2Relationship) {
        this.f2Relationship = f2Relationship;
    }

    public String getF2Sex() {
        return f2Sex;
    }

    public void setF2Sex(String f2Sex) {
        this.f2Sex = f2Sex;
    }

    public String getF2Age() {
        return f2Age;
    }

    public void setF2Age(String f2Age) {
        this.f2Age = f2Age;
    }

    public String getF2Occupation() {
        return f2Occupation;
    }

    public void setF2Occupation(String f2Occupation) {
        this.f2Occupation = f2Occupation;
    }

    public String getF2Education() {
        return f2Education;
    }

    public void setF2Education(String f2Education) {
        this.f2Education = f2Education;
    }

    public String getF3Name() {
        return f3Name;
    }

    public void setF3Name(String f3Name) {
        this.f3Name = f3Name;
    }

    public String getF3Relationship() {
        return f3Relationship;
    }

    public void setF3Relationship(String f3Relationship) {
        this.f3Relationship = f3Relationship;
    }

    public String getF3Sex() {
        return f3Sex;
    }

    public void setF3Sex(String f3Sex) {
        this.f3Sex = f3Sex;
    }

    public String getF3Age() {
        return f3Age;
    }

    public void setF3Age(String f3Age) {
        this.f3Age = f3Age;
    }

    public String getF3Occupation() {
        return f3Occupation;
    }

    public void setF3Occupation(String f3Occupation) {
        this.f3Occupation = f3Occupation;
    }

    public String getF3Education() {
        return f3Education;
    }

    public void setF3Education(String f3Education) {
        this.f3Education = f3Education;
    }

    public String getFinancialAssistanceSoughtforActivity() {
        return financialAssistanceSoughtforActivity;
    }

    public void setFinancialAssistanceSoughtforActivity(String financialAssistanceSoughtforActivity) {
        this.financialAssistanceSoughtforActivity = financialAssistanceSoughtforActivity;
    }

    public String getFinancialAssistanceSoughtforLoanRequired() {
        return financialAssistanceSoughtforLoanRequired;
    }

    public void setFinancialAssistanceSoughtforLoanRequired(String financialAssistanceSoughtforLoanRequired) {
        this.financialAssistanceSoughtforLoanRequired = financialAssistanceSoughtforLoanRequired;
    }

    public String getbCVerificationStatus() {
        return bCVerificationStatus;
    }

    public void setbCVerificationStatus(String bCVerificationStatus) {
        this.bCVerificationStatus = bCVerificationStatus;
    }

    public String getbCUpdatedDatetime() {
        return bCUpdatedDatetime;
    }

    public void setbCUpdatedDatetime(String bCUpdatedDatetime) {
        this.bCUpdatedDatetime = bCUpdatedDatetime;
    }

    public String getfXVerificationStatus() {
        return fXVerificationStatus;
    }

    public void setfXVerificationStatus(String fXVerificationStatus) {
        this.fXVerificationStatus = fXVerificationStatus;
    }

    public String getfXRemarks() {
        return fXRemarks;
    }

    public void setfXRemarks(String fXRemarks) {
        this.fXRemarks = fXRemarks;
    }

    public String getFxUpdatedDatetime() {
        return fxUpdatedDatetime;
    }

    public void setFxUpdatedDatetime(String fxUpdatedDatetime) {
        this.fxUpdatedDatetime = fxUpdatedDatetime;
    }

    public String getfXAppraisalVerificationStatus() {
        return fXAppraisalVerificationStatus;
    }

    public void setfXAppraisalVerificationStatus(String fXAppraisalVerificationStatus) {
        this.fXAppraisalVerificationStatus = fXAppraisalVerificationStatus;
    }

    public String getFxAppraisalUpdatedDatetime() {
        return fxAppraisalUpdatedDatetime;
    }

    public void setFxAppraisalUpdatedDatetime(String fxAppraisalUpdatedDatetime) {
        this.fxAppraisalUpdatedDatetime = fxAppraisalUpdatedDatetime;
    }
    
    public String gettEVerificationStatus() {
        return tEVerificationStatus;
    }

    public void settEVerificationStatus(String tEVerificationStatus) {
        this.tEVerificationStatus = tEVerificationStatus;
    }

    public String gettERemarks() {
        return tERemarks;
    }

    public void settERemarks(String tERemarks) {
        this.tERemarks = tERemarks;
    }

    public String gettEUpdatedDatetime() {
        return tEUpdatedDatetime;
    }

    public void settEUpdatedDatetime(String tEUpdatedDatetime) {
        this.tEUpdatedDatetime = tEUpdatedDatetime;
    }

    public String getuHVerificationStatus() {
        return uHVerificationStatus;
    }

    public void setuHVerificationStatus(String uHVerificationStatus) {
        this.uHVerificationStatus = uHVerificationStatus;
    }

    public String getuHRemarks() {
        return uHRemarks;
    }

    public void setuHRemarks(String uHRemarks) {
        this.uHRemarks = uHRemarks;
    }

    public String getuHUpdatedDatetime() {
        return uHUpdatedDatetime;
    }

    public void setuHUpdatedDatetime(String uHUpdatedDatetime) {
        this.uHUpdatedDatetime = uHUpdatedDatetime;
    }

    public String getHOLCVerificationStatus() {
        return HOLCVerificationStatus;
    }

    public void setHOLCVerificationStatus(String HOLCVerificationStatus) {
        this.HOLCVerificationStatus = HOLCVerificationStatus;
    }

    public String getHOLCUpdatedDatetime() {
        return HOLCUpdatedDatetime;
    }

    public void setHOLCUpdatedDatetime(String HOLCUpdatedDatetime) {
        this.HOLCUpdatedDatetime = HOLCUpdatedDatetime;
    }
    
    public String getBankVerificationStatus() {
        return bankVerificationStatus;
    }

    public void setBankVerificationStatus(String bankVerificationStatus) {
        this.bankVerificationStatus = bankVerificationStatus;
    }

    public String getBankRemarks() {
        return bankRemarks;
    }

    public void setBankRemarks(String bankRemarks) {
        this.bankRemarks = bankRemarks;
    }

    public String getBankUpdatedDatetime() {
        return bankUpdatedDatetime;
    }

    public void setBankUpdatedDatetime(String bankUpdatedDatetime) {
        this.bankUpdatedDatetime = bankUpdatedDatetime;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getHouseLoc_Latitude() {
        return HouseLoc_Latitude;
    }

    public void setHouseLoc_Latitude(String HouseLoc_Latitude) {
        this.HouseLoc_Latitude = HouseLoc_Latitude;
    }

    public String getHouseLoc_Longitude() {
        return HouseLoc_Longitude;
    }

    public void setHouseLoc_Longitude(String HouseLoc_Longitude) {
        this.HouseLoc_Longitude = HouseLoc_Longitude;
    }

    public String getBusinessLoc_Latitude() {
        return BusinessLoc_Latitude;
    }

    public void setBusinessLoc_Latitude(String BusinessLoc_Latitude) {
        this.BusinessLoc_Latitude = BusinessLoc_Latitude;
    }

    public String getBusinessLoc_Longitude() {
        return BusinessLoc_Longitude;
    }

    public void setBusinessLoc_Longitude(String BusinessLoc_Longitude) {
        this.BusinessLoc_Longitude = BusinessLoc_Longitude;
    }

    public String getCibilReportUpload() {
        return cibilReportUpload;
    }

    public void setCibilReportUpload(String cibilReportUpload) {
        this.cibilReportUpload = cibilReportUpload;
    }

    public String getCmVerificationStatus() {
        return cmVerificationStatus;
    }

    public void setCmVerificationStatus(String cmVerificationStatus) {
        this.cmVerificationStatus = cmVerificationStatus;
    }

    public String getCmUpdatedDatetime() {
        return cmUpdatedDatetime;
    }

    public void setCmUpdatedDatetime(String cmUpdatedDatetime) {
        this.cmUpdatedDatetime = cmUpdatedDatetime;
    }

    public String getEkyc_ApplicantPhoto() {
        return ekyc_ApplicantPhoto;
    }

    public void setEkyc_ApplicantPhoto(String ekyc_ApplicantPhoto) {
        this.ekyc_ApplicantPhoto = ekyc_ApplicantPhoto;
    }
    
    
    
    @Override
    public boolean init(HashMap<String, String> map) {
        if (!super.init(map)) {
            return false;
        }

        String temp = null;

        
        if ((temp = map.get(UBILoanOriginationConstants.PRODUCTCODE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                productCode = Long.valueOf(Base64Coder.decodeString(temp));
            }
        } else {
            System.out.println("*********************");
        }
        if ((temp = map.get(UBILoanOriginationConstants.APPLICATIONID)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                applicationId = Long.valueOf(Base64Coder.decodeString(temp));
            }
        } else {
            System.out.println("*********************");
        }


        if ((temp = map.get(UBILoanOriginationConstants.SAVINGACCOUNTNO)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                savingAccountNo = Base64Coder.decodeString(temp);
            }
        }


        if ((temp = map.get(UBILoanOriginationConstants.BANKCUSTOMERID)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                bankCustomerId = Base64Coder.decodeString(temp);
            }
        }


        if ((temp = map.get(UBILoanOriginationConstants.SAVINGACINFO)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                savingACInfo = Base64Coder.decodeString(temp);
            }
        }




        if ((temp = map.get(UBILoanOriginationConstants.SUBKID)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                subkId = Base64Coder.decodeString(temp);
            }
        }

        if ((temp = map.get(UBILoanOriginationConstants.SAVINGACINFO)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                savingACInfo = Base64Coder.decodeString(temp);
            }
        }



        if ((temp = map.get(UBILoanOriginationConstants.LOANACNO)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                loanAcNo = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.LIVESTOCK)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                liveStock = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.AGRLIMPLEMENTS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                agrlImplements = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.VEHICLES)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                vehicles = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.OTHERASSETS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                otherAssets = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.LOANAVAILEDSOURCE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                loanAvailedSource = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.LOANAVAILEDPURPOSE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                loanAvailedPurpose = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.LOANAVAILEDAMOUNTBORROWED)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                loanAvailedAmountBorrowed = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.LOANAVAILEDAMOUNTDUE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                loanAvailedAmountDue = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F1NAME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f1Name = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F1RELATIONSHIP)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f1Relationship = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F1SEX)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f1Sex = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F1AGE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f1Age = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F1OCCUPATION)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f1Occupation = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F1EDUCATION)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f1Education = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F2NAME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f2Name = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F2RELATIONSHIP)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f2Relationship = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F2SEX)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f2Sex = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F2AGE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f2Age = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F2OCCUPATION)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f2Occupation = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F2EDUCATION)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f2Education = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F3NAME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f3Name = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F3RELATIONSHIP)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f3Relationship = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F3SEX)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f3Sex = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F3AGE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f3Age = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F3OCCUPATION)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f3Occupation = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.F3EDUCATION)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                f3Education = Base64Coder.decodeString(temp);
            }
        }

        if ((temp = map.get(UBILoanOriginationConstants.FINANCIALASSISTANCESOUGHTFORACTIVITY)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                financialAssistanceSoughtforActivity = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.FINANCIALASSISTANCESOUGHTFORLOANREQUIRED)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                financialAssistanceSoughtforLoanRequired = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.BCREMARKS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                bCRemarks = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.FXVERIFICATIONSTATUS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                fXVerificationStatus = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.FXREMARKS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                fXRemarks = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.FXUPDATEDDATETIME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                fxUpdatedDatetime = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.FXAPPRAISALVERIFICATIONSTATUS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                fXAppraisalVerificationStatus = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.FXAPPRAISALUPDATEDDATETIME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                fxAppraisalUpdatedDatetime = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.TEVERIFICATIONSTATUS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                tEVerificationStatus = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.TEREMARKS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                tERemarks = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.TEUPDATEDDATETIME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                tEUpdatedDatetime = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.UHVERIFICATIONSTATUS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                uHVerificationStatus = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.UHREMARKS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                uHRemarks = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.UHUPDATEDDATETIME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                uHUpdatedDatetime = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.HOLCVERIFICATIONSTATUS)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                HOLCVerificationStatus = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.HOLCUPDATEDDATETIME)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                HOLCUpdatedDatetime = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.BANKVERIFICATIONSTATUS)) != null && !temp.equalsIgnoreCase("null")) {
            bankVerificationStatus = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.BANKREMARKS)) != null && !temp.equalsIgnoreCase("null")) {
            bankRemarks = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.BANKUPDATEDDATETIME)) != null && !temp.equalsIgnoreCase("null")) {
            bankUpdatedDatetime = Base64Coder.decodeString(temp);
        }


        if ((temp = map.get(UBILoanOriginationConstants.NOMINEENAME2)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeName2 = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEADDRESS2)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeAddress2 = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.NOMINEEAGE2)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeAge2 = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.NOMINEERELATIONSHIP2)) != null && !temp.equalsIgnoreCase("null")) {
            nomineeRelationship2 = Base64Coder.decodeString(temp);
        }


        if ((temp = map.get(UBILoanOriginationConstants.LOANTYPE)) != null && !temp.equalsIgnoreCase("null")) {
            loanType = Base64Coder.decodeString(temp);
        }



        if ((temp = map.get(UBILoanOriginationConstants.SUB_SECTOR_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            subsectorCode = Base64Coder.decodeString(temp);
        }



        if ((temp = map.get(UBILoanOriginationConstants.ACTIVITY_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            activityCode = Base64Coder.decodeString(temp);
        }




        if ((temp = map.get(UBILoanOriginationConstants.COLLATERAL_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            collateralCode = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.COLLATERAL_GROUP)) != null && !temp.equalsIgnoreCase("null")) {
            collateralGroup = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.COLLATERAL_CLASS)) != null && !temp.equalsIgnoreCase("null")) {
            collateralClass = Base64Coder.decodeString(temp);
        }


        if ((temp = map.get(UBILoanOriginationConstants.LOAN_SCHEME_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            loan_scheme_CODE = Base64Coder.decodeString(temp);
        }

        if ((temp = map.get(UBILoanOriginationConstants.INDUSTRYTYPE_CODE)) != null && !temp.equalsIgnoreCase("null")) {
            industryTypeCode = Base64Coder.decodeString(temp);
        }

         if ((temp = map.get(UBILoanOriginationConstants.HOUSELOCLATITUDE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                HouseLoc_Latitude = Base64Coder.decodeString(temp);
            }
        }
        
        if ((temp = map.get(UBILoanOriginationConstants.HOUSELOCLONGITUDE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                HouseLoc_Longitude = Base64Coder.decodeString(temp);
            }
        }
        
        if ((temp = map.get(UBILoanOriginationConstants.BUSINESSLOCLATITUDE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                BusinessLoc_Latitude = Base64Coder.decodeString(temp);
            }
        }
        
        if ((temp = map.get(UBILoanOriginationConstants.BUSINESSLOCLONGITUDE)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                BusinessLoc_Longitude = Base64Coder.decodeString(temp);
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.Ekyc_ApplicantPhoto)) != null) {
            if (!temp.equalsIgnoreCase("null")) {
                ekyc_ApplicantPhoto = Base64Coder.decodeString(temp);
            }
        } 

        return true;
    }

    @Override
    public String toString() {
        return "LoanOriginationForm{" + "productCode=" + productCode + ", transType=" + transType + ", loanAcNo=" + loanAcNo + ", loanBranch=" + loanBranch + ", applicationStatus=" + applicationStatus + ", savingAccountNo=" + savingAccountNo + ", loanPurpose=" + loanPurpose + ", loanAmountRecommended=" + loanAmountRecommended + ", loanAmountSanctioned=" + loanAmountSanctioned + ", instalmentAmount=" + instalmentAmount + ", noOfInstalments=" + noOfInstalments + ", liveStock=" + liveStock + ", agrlImplements=" + agrlImplements + ", vehicles=" + vehicles + ", otherAssets=" + otherAssets + ", loanAvailedSource=" + loanAvailedSource + ", loanAvailedPurpose=" + loanAvailedPurpose + ", loanAvailedAmountBorrowed=" + loanAvailedAmountBorrowed + ", loanAvailedAmountDue=" + loanAvailedAmountDue + ", f1Name=" + f1Name + ", f1Relationship=" + f1Relationship + ", f1Sex=" + f1Sex + ", f1Age=" + f1Age + ", f1Occupation=" + f1Occupation + ", f1Education=" + f1Education + ", f2Name=" + f2Name + ", f2Relationship=" + f2Relationship + ", f2Sex=" + f2Sex + ", f2Age=" + f2Age + ", f2Occupation=" + f2Occupation + ", f2Education=" + f2Education + ", f3Name=" + f3Name + ", f3Relationship=" + f3Relationship + ", f3Sex=" + f3Sex + ", f3Age=" + f3Age + ", f3Occupation=" + f3Occupation + ", f3Education=" + f3Education + ", nomineeName2=" + nomineeName2 + ", nomineeRelationship2=" + nomineeRelationship2 + ", nomineeAge2=" + nomineeAge2 + ", nomineeAddress2=" + nomineeAddress2 + ", financialAssistanceSoughtforActivity=" + financialAssistanceSoughtforActivity + ", financialAssistanceSoughtforLoanRequired=" + financialAssistanceSoughtforLoanRequired + ", bCVerificationStatus=" + bCVerificationStatus + ", bCUpdatedDatetime=" + bCUpdatedDatetime + ", fXVerificationStatus=" + fXVerificationStatus + ", fXRemarks=" + fXRemarks + ", fxUpdatedDatetime=" + fxUpdatedDatetime + ", fXAppraisalVerificationStatus=" + fXAppraisalVerificationStatus + ", fxAppraisalUpdatedDatetime=" + fxAppraisalUpdatedDatetime + ", tEVerificationStatus=" + tEVerificationStatus + ", tERemarks=" + tERemarks + ", tEUpdatedDatetime=" + tEUpdatedDatetime + ", uHVerificationStatus=" + uHVerificationStatus + ", uHRemarks=" + uHRemarks + ", uHUpdatedDatetime=" + uHUpdatedDatetime + ", HOLCVerificationStatus=" + HOLCVerificationStatus + ", HOLCUpdatedDatetime=" + HOLCUpdatedDatetime + ", bankVerificationStatus=" + bankVerificationStatus + ", bankRemarks=" + bankRemarks + ", bankUpdatedDatetime=" + bankUpdatedDatetime + ", remarks=" + remarks + ", savingACInfo=" + savingACInfo + ", finalStatusBy=" + finalStatusBy + ", finalRemarks=" + finalRemarks + ", loanType=" + loanType + ", subsectorCode=" + subsectorCode + ", activityCode=" + activityCode + ", freeCode=" + freeCode + ", collateralCode=" + collateralCode + ", collateralGroup=" + collateralGroup + ", collateralClass=" + collateralClass + ", loan_scheme_CODE=" + loan_scheme_CODE + ", interestRateSanctioned=" + interestRateSanctioned + ", industryTypeCode=" + industryTypeCode + ", GuarantorName=" + GuarantorName + ", UH_Recommended_LoanAmount=" + UH_Recommended_LoanAmount + ", UH_Recommended_InstalmentAmount=" + UH_Recommended_InstalmentAmount + ", UH_Recommended_NoOfMonths=" + UH_Recommended_NoOfMonths + ", HouseLoc_Latitude=" + HouseLoc_Latitude + ", HouseLoc_Longitude=" + HouseLoc_Longitude + ", BusinessLoc_Latitude=" + BusinessLoc_Latitude + ", BusinessLoc_Longitude=" + BusinessLoc_Longitude + ", cibilReportUpload=" + cibilReportUpload + ", cmVerificationStatus=" + cmVerificationStatus + ", cmUpdatedDatetime=" + cmUpdatedDatetime + ", ekyc_ApplicantPhoto=" + ekyc_ApplicantPhoto + '}';
    }

    @Override
    public int compareTo(LoanOriginationForm o) {
            //return o.getApplicationId().compareTo(this.getApplicationId());
            return this.getApplicationId().compareTo(o.getApplicationId());
    }

    
    
}
