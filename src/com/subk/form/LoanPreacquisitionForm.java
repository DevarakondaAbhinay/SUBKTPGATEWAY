package com.subk.form;

import com.subk.util.UBILoanOriginationConstants;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Ramakrishna
 */
public class LoanPreacquisitionForm extends SavingACProfileForm {

    protected Long applicationId;
    protected String applicantName;
    protected String cibilId;
    protected String cibilScore;
    protected String subkLoanPurpose;
    protected String groupName;
    protected String groupLeaderName;
    protected String bCO_ID;
    protected String bCO_NAME;
    protected String address;
//    protected String mobileNo;
    protected String iDProof;
    protected String addressProof;
    protected String coverageUnderPMSBYorPMJJBY;
    protected String validityPeriodPMSBYorPMJJBY;
//    protected String annualIncome;
//    protected String applicantYearlyIncome;
    protected String familyMembersOccupation;
    protected String familyMembersYearlyIncome;
    protected String totalYearlyFamilyIncome;
    //protected String familySustenance; //commented by Suresh
    //protected String mobileCharges; //commented by Suresh
    //protected String internetCharges; //commented by Suresh
    //protected String televisionCharges; //commented by Suresh
    //protected String fuelCharges; //commented by Suresh
    //protected String electricityBill; //commented by Suresh
    //protected String studyExpenses; //commented by Suresh
    //protected String municipalityTax; //commented by Suresh
    //protected String miscellaneousExpenses; //commented by Suresh
    protected String runningSince; //added by Suresh
    protected String yearsOfExperience; //added by Suresh
    protected String applicationSourcedFrom; //added by Suresh,Doc: its used for storing the Source from Web/Tab
    protected String yearlySurplus;
    protected String avgWeeklySurplus;
    protected String loanAmount;
    protected String isFirstTimeLoanorTakeover;
    protected String presentFinancierforTakeoverLoan;
    protected String proposedRepaymentPeriodforTakeoverLoan;
    protected String equatedWeeklyInstalment;
    protected String bCRemarks;
    protected String bCRecommendation;
    protected String bankOfficialRemarks;
    protected String createdDatetime;
    protected String updatedDatetime;
    protected String remakrs;
    protected String familyYearlyIncome;
    //protected String insurancePremium; //commented by Suresh
    protected String familyExpenditure;
    protected String loanACNomineeDetails;
    private String interestRate;
    private byte[] photoImage;
    private String authCode;
    private String postOffice;

    public String getLoanACNomineeDetails() {
        return loanACNomineeDetails;
    }

    public void setLoanACNomineeDetails(String loanACNomineeDetails) {
        this.loanACNomineeDetails = loanACNomineeDetails;
    }

    public String getTotalYearlyFamilyIncome() {
        return totalYearlyFamilyIncome;
    }

    public void setTotalYearlyFamilyIncome(String totalYearlyFamilyIncome) {
        this.totalYearlyFamilyIncome = totalYearlyFamilyIncome;
    }

    public String getiDProof() {
        return iDProof;
    }

    public String getFamilyYearlyIncome() {
        return familyYearlyIncome;
    }

    public void setFamilyYearlyIncome(String familyYearlyIncome) {
        this.familyYearlyIncome = familyYearlyIncome;
    }

    /*public String getInsurancePremium() {
        return insurancePremium;
    }

    public void setInsurancePremium(String insurancePremium) {
        this.insurancePremium = insurancePremium;
    }*/ //commented by Suresh

    public String getFamilyExpenditure() {
        return familyExpenditure;
    }

    public void setFamilyExpenditure(String familyExpenditure) {
        this.familyExpenditure = familyExpenditure;
    }

    public void setiDProof(String iDProof) {
        this.iDProof = iDProof;
    }

    public String getbCO_ID() {
        return bCO_ID;
    }

    public void setbCO_ID(String bCO_ID) {
        this.bCO_ID = bCO_ID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getCibilId() {
        return cibilId;
    }

    public void setCibilId(String cibilId) {
        this.cibilId = cibilId;
    }
    
    public String getCibilScore() {
        return cibilScore;
    }

    public void setCibilScore(String cibilScore) {
        this.cibilScore = cibilScore;
    }

    public String getSubkLoanPurpose() {
        return subkLoanPurpose;
    }

    public void setSubkLoanPurpose(String subkLoanPurpose) {
        this.subkLoanPurpose = subkLoanPurpose;
    }
    
    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getGroupLeaderName() {
        return groupLeaderName;
    }

    public void setGroupLeaderName(String groupLeaderName) {
        this.groupLeaderName = groupLeaderName;
    }

//    public String getMobileNo() {
//        return mobileNo;
//    }
//
//    public void setMobileNo(String mobileNo) {
//        this.mobileNo = mobileNo;
//    }
    public String getbCO_NAME() {
        return bCO_NAME;
    }

    public void setbCO_NAME(String bCO_NAME) {
        this.bCO_NAME = bCO_NAME;
    }

    public String getCoverageUnderPMSBYorPMJJBY() {
        return coverageUnderPMSBYorPMJJBY;
    }

    public void setCoverageUnderPMSBYorPMJJBY(String coverageUnderPMSBYorPMJJBY) {
        this.coverageUnderPMSBYorPMJJBY = coverageUnderPMSBYorPMJJBY;
    }

    public String getValidityPeriodPMSBYorPMJJBY() {
        return validityPeriodPMSBYorPMJJBY;
    }

    public void setValidityPeriodPMSBYorPMJJBY(String validityPeriodPMSBYorPMJJBY) {
        this.validityPeriodPMSBYorPMJJBY = validityPeriodPMSBYorPMJJBY;
    }

    public String getFamilyMembersOccupation() {
        return familyMembersOccupation;
    }

    public void setFamilyMembersOccupation(String familyMembersOccupation) {
        this.familyMembersOccupation = familyMembersOccupation;
    }

    public String getFamilyMembersYearlyIncome() {
        return familyMembersYearlyIncome;
    }

    public void setFamilyMembersYearlyIncome(String familyMembersYearlyIncome) {
        this.familyMembersYearlyIncome = familyMembersYearlyIncome;
    }

    /*public String getFamilySustenance() {
        return familySustenance;
    }

    public void setFamilySustenance(String familySustenance) {
        this.familySustenance = familySustenance;
    }

    public String getMobileCharges() {
        return mobileCharges;
    }

    public void setMobileCharges(String mobileCharges) {
        this.mobileCharges = mobileCharges;
    }

    public String getInternetCharges() {
        return internetCharges;
    }

    public void setInternetCharges(String internetCharges) {
        this.internetCharges = internetCharges;
    }

    public String getTelevisionCharges() {
        return televisionCharges;
    }

    public void setTelevisionCharges(String televisionCharges) {
        this.televisionCharges = televisionCharges;
    }

    public String getFuelCharges() {
        return fuelCharges;
    }

    public void setFuelCharges(String fuelCharges) {
        this.fuelCharges = fuelCharges;
    }

    public String getElectricityBill() {
        return electricityBill;
    }

    public void setElectricityBill(String electricityBill) {
        this.electricityBill = electricityBill;
    }

    public String getStudyExpenses() {
        return studyExpenses;
    }

    public void setStudyExpenses(String studyExpenses) {
        this.studyExpenses = studyExpenses;
    }

    public String getMunicipalityTax() {
        return municipalityTax;
    }

    public void setMunicipalityTax(String municipalityTax) {
        this.municipalityTax = municipalityTax;
    }

    public String getMiscellaneousExpenses() {
        return miscellaneousExpenses;
    }

    public void setMiscellaneousExpenses(String miscellaneousExpenses) {
        this.miscellaneousExpenses = miscellaneousExpenses;
    }*/ //commented by Suresh
    
    public String getRunningSince() {
        return runningSince;
    }

    public void setRunningSince(String runningSince) {
        this.runningSince = runningSince;
    }

    public String getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(String yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getApplicationSourcedFrom() {
        return applicationSourcedFrom;
    }

    public void setApplicationSourcedFrom(String applicationSourcedFrom) {
        this.applicationSourcedFrom = applicationSourcedFrom;
    }
    
    public String getYearlySurplus() {
        return yearlySurplus;
    }

    public void setYearlySurplus(String yearlySurplus) {
        this.yearlySurplus = yearlySurplus;
    }

    public String getAvgWeeklySurplus() {
        return avgWeeklySurplus;
    }

    public void setAvgWeeklySurplus(String avgWeeklySurplus) {
        this.avgWeeklySurplus = avgWeeklySurplus;
    }

    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getIsFirstTimeLoanorTakeover() {
        return isFirstTimeLoanorTakeover;
    }

    public void setIsFirstTimeLoanorTakeover(String isFirstTimeLoanorTakeover) {
        this.isFirstTimeLoanorTakeover = isFirstTimeLoanorTakeover;
    }

    public String getPresentFinancierforTakeoverLoan() {
        return presentFinancierforTakeoverLoan;
    }

    public void setPresentFinancierforTakeoverLoan(String presentFinancierforTakeoverLoan) {
        this.presentFinancierforTakeoverLoan = presentFinancierforTakeoverLoan;
    }

    public String getProposedRepaymentPeriodforTakeoverLoan() {
        return proposedRepaymentPeriodforTakeoverLoan;
    }

    public void setProposedRepaymentPeriodforTakeoverLoan(String proposedRepaymentPeriodforTakeoverLoan) {
        this.proposedRepaymentPeriodforTakeoverLoan = proposedRepaymentPeriodforTakeoverLoan;
    }

    public String getEquatedWeeklyInstalment() {
        return equatedWeeklyInstalment;
    }

    public void setEquatedWeeklyInstalment(String equatedWeeklyInstalment) {
        this.equatedWeeklyInstalment = equatedWeeklyInstalment;
    }

    public String getbCRemarks() {
        return bCRemarks;
    }

    public void setbCRemarks(String bCRemarks) {
        this.bCRemarks = bCRemarks;
    }

    public String getBankOfficialRemarks() {
        return bankOfficialRemarks;
    }

    public void setBankOfficialRemarks(String bankOfficialRemarks) {
        this.bankOfficialRemarks = bankOfficialRemarks;
    }

    public String getCreatedDatetime() {
        return createdDatetime;
    }

    public void setCreatedDatetime(String createdDatetime) {
        this.createdDatetime = createdDatetime;
    }

    public String getUpdatedDatetime() {
        return updatedDatetime;
    }

    public void setUpdatedDatetime(String updatedDatetime) {
        this.updatedDatetime = updatedDatetime;
    }

    public String getRemakrs() {
        return remakrs;
    }

    public void setRemakrs(String remakrs) {
        this.remakrs = remakrs;
    }

    public String getbCRecommendation() {
        return bCRecommendation;
    }

    public void setbCRecommendation(String bCRecommendation) {
        this.bCRecommendation = bCRecommendation;
    }

    public String getAddressProof() {
        return addressProof;
    }

    public void setAddressProof(String addressProof) {
        this.addressProof = addressProof;
    }
    public String getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public boolean init(HashMap<String, String> map) {
        if (!super.init(map)) {
            return false;
        }

        String temp = null;


        if ((temp = map.get(UBILoanOriginationConstants.APPLICATIONID)) != null && !temp.equalsIgnoreCase("null")) {
            try {
                applicationId = Long.valueOf(Base64Coder.decodeString(temp));
            } catch (Exception e) {
            }

        }
        if ((temp = map.get(UBILoanOriginationConstants.APPLICANTNAME)) != null && !temp.equalsIgnoreCase("null")) {
            applicantName = Base64Coder.decodeString(temp);
            cus_Name = (Base64Coder.decodeString(temp));
        }
        if ((temp = map.get(UBILoanOriginationConstants.CIBILID)) != null && !temp.equalsIgnoreCase("null")) {
            cibilId = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.CIBILSCORE)) != null && !temp.equalsIgnoreCase("null")) {
            cibilScore = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.SUBKLOANPURPOSE)) != null && !temp.equalsIgnoreCase("null")) {
            subkLoanPurpose = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.GROUPNAME)) != null && !temp.equalsIgnoreCase("null")) {
            groupName = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.GROUPLEADERNAME)) != null && !temp.equalsIgnoreCase("null")) {
            groupLeaderName = Base64Coder.decodeString(temp);
        }


//        if ((temp = map.get(UBILoanOriginationConstants.CUS_MOBILENO)) != null && !temp.equalsIgnoreCase("null")) {
//            mobileNo = Base64Coder.decodeString(temp);
//        }

        if ((temp = map.get(UBILoanOriginationConstants.CUS_ADDRESS)) != null && !temp.equalsIgnoreCase("null")) {
            address = Base64Coder.decodeString(temp);

        }






        if ((temp = map.get(UBILoanOriginationConstants.BCO_NAME)) != null && !temp.equalsIgnoreCase("null")) {
            bCO_NAME = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.IDPROOF)) != null && !temp.equalsIgnoreCase("null")) {
            iDProof = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ADDRESSPROOF)) != null && !temp.equalsIgnoreCase("null")) {
            addressProof = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.COVERAGEUNDERPMSBYORPMJJBY)) != null && !temp.equalsIgnoreCase("null")) {
            coverageUnderPMSBYorPMJJBY = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.VALIDITYPERIODPMSBYORPMJJBY)) != null && !temp.equalsIgnoreCase("null")) {
            validityPeriodPMSBYorPMJJBY = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.APPLICANTYEARLYINCOME)) != null && !temp.equalsIgnoreCase("null")) {
            annual_Income = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.FAMILYMEMBERSOCCUPATION)) != null && !temp.equalsIgnoreCase("null")) {
            familyMembersOccupation = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.FAMILYMEMBERSYEARLYINCOME)) != null && !temp.equalsIgnoreCase("null")) {
            familyMembersYearlyIncome = Base64Coder.decodeString(temp);
        }
        /*if ((temp = map.get(UBILoanOriginationConstants.FAMILYSUSTENANCE)) != null && !temp.equalsIgnoreCase("null")) {
            familySustenance = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.MOBILECHARGES)) != null && !temp.equalsIgnoreCase("null")) {
            mobileCharges = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.INTERNETCHARGES)) != null && !temp.equalsIgnoreCase("null")) {
            internetCharges = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.TELEVISIONCHARGES)) != null && !temp.equalsIgnoreCase("null")) {
            televisionCharges = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.FUELCHARGES)) != null && !temp.equalsIgnoreCase("null")) {
            fuelCharges = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ELECTRICITYBILL)) != null && !temp.equalsIgnoreCase("null")) {
            electricityBill = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.STUDYEXPENSES)) != null && !temp.equalsIgnoreCase("null")) {
            studyExpenses = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.MUNICIPALITYTAX)) != null && !temp.equalsIgnoreCase("null")) {
            municipalityTax = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.MISCELLANEOUSEXPENSES)) != null && !temp.equalsIgnoreCase("null")) {
            miscellaneousExpenses = Base64Coder.decodeString(temp);
        }*/ //commented by Suresh
        if ((temp = map.get(UBILoanOriginationConstants.RUNNINGSINCE)) != null && !temp.equalsIgnoreCase("null")) {
            runningSince = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.YEARSOFEXPERIENCE)) != null && !temp.equalsIgnoreCase("null")) {
            yearsOfExperience = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.APPLICATION_SOURCEDFROM)) != null && !temp.equalsIgnoreCase("null")) {
            applicationSourcedFrom = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.YEARLYSURPLUS)) != null && !temp.equalsIgnoreCase("null")) {
            yearlySurplus = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.AVGWEEKLYSURPLUS)) != null && !temp.equalsIgnoreCase("null")) {
            avgWeeklySurplus = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.LOANAMOUNT)) != null && !temp.equalsIgnoreCase("null")) {
            loanAmount = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.ISFIRSTTIMELOANORTAKEOVER)) != null && !temp.equalsIgnoreCase("null")) {
            isFirstTimeLoanorTakeover = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PRESENTFINANCIERFORTAKEOVERLOAN)) != null && !temp.equalsIgnoreCase("null")) {
            presentFinancierforTakeoverLoan = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PROPOSEDREPAYMENTPERIODFORTAKEOVERLOAN)) != null && !temp.equalsIgnoreCase("null")) {
            proposedRepaymentPeriodforTakeoverLoan = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.EQUATEDWEEKLYINSTALMENT)) != null && !temp.equalsIgnoreCase("null")) {
            equatedWeeklyInstalment = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.BCREMARKS)) != null && !temp.equalsIgnoreCase("null")) {
            bCRemarks = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.BANKOFFICIALREMARKS)) != null && !temp.equalsIgnoreCase("null")) {
            bankOfficialRemarks = Base64Coder.decodeString(temp);
        }
//        if ((temp = map.get(UBILoanOriginationConstants.APPLICATIONSTATUS)) != null) {
//            applicationStatus = Base64Coder.decodeString(temp);
//        }
        if ((temp = map.get(UBILoanOriginationConstants.CREATEDDATETIME)) != null && !temp.equalsIgnoreCase("null")) {
            createdDatetime = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.UPDATEDDATETIME)) != null && !temp.equalsIgnoreCase("null")) {
            updatedDatetime = Base64Coder.decodeString(temp);
        }
//        if ((temp = map.get(UBILoanOriginationConstants.REMAKRS)) != null) {
//            remakrs = Base64Coder.decodeString(temp);
//        }
        if ((temp = map.get(UBILoanOriginationConstants.BCRECOMMENDATION)) != null && !temp.equalsIgnoreCase("null")) {
            bCRecommendation = Base64Coder.decodeString(temp);
        }


        if ((temp = map.get(UBILoanOriginationConstants.TOTALYEARLYFAMILYINCOME)) != null && !temp.equalsIgnoreCase("null")) {
            totalYearlyFamilyIncome = Base64Coder.decodeString(temp);
        }


        /*if ((temp = map.get(UBILoanOriginationConstants.INSURANCEPREMIUM)) != null && !temp.equalsIgnoreCase("null")) {
            insurancePremium = Base64Coder.decodeString(temp);
        }*/ //commented by Suresh

        if ((temp = map.get(UBILoanOriginationConstants.FAMILYEXPENDITURE)) != null && !temp.equalsIgnoreCase("null")) {
            familyExpenditure = Base64Coder.decodeString(temp);
        }


        if ((temp = map.get(UBILoanOriginationConstants.LOANACNOMINEEDETAILS)) != null && !temp.equalsIgnoreCase("null")) {
            loanACNomineeDetails = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.INTERESTRATE)) != null && !temp.equalsIgnoreCase("null")) {
            interestRate = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.PHOTO)) != null && !temp.equalsIgnoreCase("null")) {
            try {
                setPhotoImage((temp).getBytes());

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if ((temp = map.get(UBILoanOriginationConstants.AUTHCODE)) != null && !temp.equalsIgnoreCase("null")) {
            authCode = Base64Coder.decodeString(temp);
        }
        if ((temp = map.get(UBILoanOriginationConstants.POSTOFFICE)) != null && !temp.equalsIgnoreCase("null")) {
            postOffice = Base64Coder.decodeString(temp);
        }

        return true;
    }

    

    /**
     * @return the authCode
     */
    public String getAuthCode() {
        return authCode;
    }

    /**
     * @param authCode the authCode to set
     */
    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }

    /**
     * @return the postOffice
     */
    public String getPostOffice() {
        return postOffice;
    }

    /**
     * @param postOffice the postOffice to set
     */
    public void setPostOffice(String postOffice) {
        this.postOffice = postOffice;
    }

    /**
     * @return the photoImage
     */
    public byte[] getPhotoImage() {
        return photoImage;
    }

    /**
     * @param photoImage the photoImage to set
     */
    public void setPhotoImage(byte[] photoImage) {
        this.photoImage = photoImage;
    }

    
}
