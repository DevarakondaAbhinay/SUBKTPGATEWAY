/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.LoanPreacquisitionForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.LoanPreacquistionResultsetMapper;
import com.subk.util.MyException;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class LoanPreacquisitionDao extends TransactionDao {

    private Long applicationId = new Long(0);

    public Long getApplicationId() {
        return applicationId;
    }

    public LoanPreacquisitionDao() throws SQLException {
    }
    private Logger log = Logger.getLogger(LoanPreacquisitionDao.class);

    public boolean savePreacquisitionData(LoanPreacquisitionForm aForm) {

        try {

            //String query = "insert into Loanpreacquisition(ApplicantName,GroupName,GroupLeaderName,BCO_ID,BCO_NAME,Address,MobileNo,Occupation,IDProof,IDProofValue,AddressProof,AddressProofValue,CoverageUnderPMSBYorPMJJBY,ValidityPeriodPMSBYorPMJJBY,AnnualIncome,FamilyMembersOccupation,FamilyMembersYearlyIncome,FamilySustenance,MobileCharges,InternetCharges,TelevisionCharges,FuelCharges,ElectricityBill,StudyExpenses,MunicipalityTax,MiscellaneousExpenses,YearlySurplus,AvgWeeklySurplus,LoanAmount,IsFirstTimeLoanorTakeover,PresentFinancierforTakeoverLoan,ProposedRepaymentPeriodforTakeoverLoan,EquatedWeeklyInstalment,BCRemarks,BCRecommendation,BankOfficialRemarks,CreatedDatetime,Remakrs,TotalYearlyFamilyIncome,LoanACNomineeDetails,InsurancePremium,FamilyExpenditure,Gender) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"; //commented by SUresh
            String query = "insert into Loanpreacquisition(ApplicantName,GroupName,GroupLeaderName,BCO_ID,BCO_NAME,Address,MobileNo,Occupation,IDProof,IDProofValue,AddressProof,AddressProofValue,CoverageUnderPMSBYorPMJJBY,ValidityPeriodPMSBYorPMJJBY,AnnualIncome,FamilyMembersOccupation,FamilyMembersYearlyIncome,YearlySurplus,AvgWeeklySurplus,LoanAmount,IsFirstTimeLoanorTakeover,PresentFinancierforTakeoverLoan,ProposedRepaymentPeriodforTakeoverLoan,EquatedWeeklyInstalment,BCRemarks,BCRecommendation,BankOfficialRemarks,CreatedDatetime,Remakrs,TotalYearlyFamilyIncome,LoanACNomineeDetails,FamilyExpenditure,Gender,RunningSince,YearsOfExperience,Application_SourcedFrom,Photo,PostOffice,Auth_Code,Cibil,CibilId,SubkLoanPurpose) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"; //added by SUresh

            Connection connnection = getConnection1();
            PreparedStatement pstmt = connnection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);


            pstmt.setString(1, aForm.getApplicantName());
            pstmt.setString(2, aForm.getGroupName());
            pstmt.setString(3, aForm.getGroupLeaderName());
            pstmt.setString(4, aForm.getbCO_ID());
            pstmt.setString(5, aForm.getbCO_NAME());
            pstmt.setString(6, aForm.getAddress());
            pstmt.setString(7, aForm.getCus_MobileNo());
            pstmt.setString(8, aForm.getCustomer_Occupation());
            pstmt.setString(9, aForm.getiDProof());
            pstmt.setString(10, aForm.getiDProofValue());
            pstmt.setString(11, aForm.getAddressProof());
            pstmt.setString(12, aForm.getAddressProofValue());
            pstmt.setString(13, aForm.getCoverageUnderPMSBYorPMJJBY());
            pstmt.setString(14, aForm.getValidityPeriodPMSBYorPMJJBY());
            pstmt.setString(15, aForm.getAnnual_Income());
            pstmt.setString(16, aForm.getFamilyMembersOccupation());
            pstmt.setString(17, aForm.getFamilyMembersYearlyIncome());
            /*pstmt.setString(18, aForm.getFamilySustenance());
            pstmt.setString(19, aForm.getMobileCharges());
            pstmt.setString(20, aForm.getInternetCharges());
            pstmt.setString(21, aForm.getTelevisionCharges());
            pstmt.setString(22, aForm.getFuelCharges());
            pstmt.setString(23, aForm.getElectricityBill());
            pstmt.setString(24, aForm.getStudyExpenses());
            pstmt.setString(25, aForm.getMunicipalityTax());
            pstmt.setString(26, aForm.getMiscellaneousExpenses());*/ //commented by suresh
            pstmt.setString(18, aForm.getYearlySurplus());
            pstmt.setString(19, aForm.getAvgWeeklySurplus());
            pstmt.setString(20, aForm.getLoanAmount());
            pstmt.setString(21, aForm.getIsFirstTimeLoanorTakeover());
            pstmt.setString(22, aForm.getPresentFinancierforTakeoverLoan());
            pstmt.setString(23, aForm.getProposedRepaymentPeriodforTakeoverLoan());
            pstmt.setString(24, aForm.getEquatedWeeklyInstalment());
            pstmt.setString(25, aForm.getbCRemarks());
            pstmt.setString(26, aForm.getbCRecommendation());
            pstmt.setString(27, aForm.getBankOfficialRemarks());
            pstmt.setString(28, DateTimeUtil.getDateTime());
            pstmt.setString(29, aForm.getRemakrs());

            pstmt.setString(30, aForm.getTotalYearlyFamilyIncome());
            pstmt.setString(31, aForm.getLoanACNomineeDetails());
            //pstmt.setString(41, aForm.getInsurancePremium()); //commented by Suresh
            pstmt.setString(32, aForm.getFamilyExpenditure());
            pstmt.setString(33, aForm.getGender());
            pstmt.setString(34, aForm.getRunningSince()); // added by Suresh
            pstmt.setString(35, aForm.getYearsOfExperience()); //added by suresh
            pstmt.setString(36, aForm.getApplicationSourcedFrom()); //added by suresh
            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(aForm.getPhotoImage());
                pstmt.setBlob(37, blob);

            } catch (Exception e) {
                pstmt.setBlob(37, (Blob) null);
            }
            pstmt.setString(38, aForm.getPostOffice()); //added by Subash
            pstmt.setString(39, aForm.getAuthCode()); //added by Subash
            pstmt.setString(40, aForm.getCibilScore());
            pstmt.setString(41, aForm.getCibilId());
            pstmt.setString(42, aForm.getSubkLoanPurpose());
            log.info(query);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                return false;
            }
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs != null && rs.next()) {
                applicationId = rs.getLong(1);
            }


            return true;
        } catch (Exception e) {
            log.error("Ex in saveCenterIdentificationData():" + MyException.getExceptionLog(e));
            return false;
        }
    }

    public LoanPreacquisitionForm getLoanPreacquisition(Long applicationId) {

        PreparedStatement pst = null;
        Connection con = null;
        try {
            String query = "select ApplicationId,ApplicantName,GroupName,GroupLeaderName,CO,HNoName,StreetNoName,VillageCity,District,State,Pincode,TelephoneNo,MobileNo,Sex,DOB,Occupation,Age,Community,Education,AadhaarNo,PANNo,RationCardNo,FatherName,MotherName,HusbendName,BCO_ID,BCO_NAME,IdProof,AddressProof,CoverageUnderPMSBYorPMJJBY,ValidityPeriodPMSBYorPMJJBY,ApplicantYearlyIncome,FamilyMembersOccupation,FamilyMembersYearlyIncome,FamilySustenance,MobileCharges,InternetCharges,TelevisionCharges,FuelCharges,ElectricityBill,StudyExpenses,MunicipalityTax,MiscellaneousExpenses,YearlySurplus,AvgWeeklySurplus,LoanAmount,IsFirstTimeLoanorTakeover,PresentFinancierforTakeoverLoan,ProposedRepaymentPeriodforTakeoverLoan,EquatedWeeklyInstalment,BCRemarks,BankOfficialRemarks,CreatedDatetime,Remakrs,BCRecommendation  from SavingAccountProfile where ApplicationId=?";
            log.info(query);
            con = getConnection1();
            pst = con.prepareStatement(query);
            pst.setLong(1, applicationId);
            ResultSet rs = pst.executeQuery();
            LoanPreacquisitionForm form = null;
            if (rs.next()) {
                form = new LoanPreacquisitionForm();
                LoanPreacquistionResultsetMapper mapper = new LoanPreacquistionResultsetMapper();
                mapper.mapResultset(form, rs);


//                form.setApplicationId(rs.getLong("ApplicationId"));
//                form.setApplicantName(rs.getString("ApplicantName"));
//                form.setGroupName(rs.getString("GroupName"));
//                form.setGroupLeaderName(rs.getString("GroupLeaderName"));
//                form.setbCO_ID(rs.getString("BCO_ID"));
//                form.setbCO_NAME(rs.getString("BCO_NAME"));
//                form.setAddress(rs.getString("Address"));
//                form.setCus_MobileNo(rs.getString("MobileNo"));
//                form.setCustomer_Occupation(rs.getString("Occupation"));
//                form.setiDProof(rs.getString("IDProof"));
//                form.setiDProof(rs.getString("IDProof"));
//
//                form.setiDProofValue(rs.getString("IDProofValue"));
//                form.setAddressProof(rs.getString("AddressProof"));
//                form.setAddressProof(rs.getString("AddressProof"));
//                form.setAddressProofValue(rs.getString("AddressProofValue"));
//                form.setCoverageUnderPMSBYorPMJJBY(rs.getString("CoverageUnderPMSBYorPMJJBY"));
//                form.setValidityPeriodPMSBYorPMJJBY(rs.getString("ValidityPeriodPMSBYorPMJJBY"));
//                form.setAnnual_Income(rs.getString("AnnualIncome"));
//                form.setFamilyMembersOccupation(rs.getString("FamilyMembersOccupation"));
//                form.setFamilyMembersYearlyIncome(rs.getString("FamilyMembersYearlyIncome"));
//                form.setFamilySustenance(rs.getString("FamilySustenance"));
//                form.setMobileCharges(rs.getString("MobileCharges"));
//                form.setInternetCharges(rs.getString("InternetCharges"));
//                form.setTelevisionCharges(rs.getString("TelevisionCharges"));
//                form.setFuelCharges(rs.getString("FuelCharges"));
//                form.setElectricityBill(rs.getString("ElectricityBill"));
//                form.setStudyExpenses(rs.getString("StudyExpenses"));
//                form.setMunicipalityTax(rs.getString("MunicipalityTax"));
//                form.setMiscellaneousExpenses(rs.getString("MiscellaneousExpenses"));
//                form.setYearlySurplus(rs.getString("YearlySurplus"));
//                form.setAvgWeeklySurplus(rs.getString("AvgWeeklySurplus"));
//                form.setLoanAmount(rs.getString("LoanAmount"));
//                form.setIsFirstTimeLoanorTakeover(rs.getString("IsFirstTimeLoanorTakeover"));
//                form.setPresentFinancierforTakeoverLoan(rs.getString("PresentFinancierforTakeoverLoan"));
//                form.setProposedRepaymentPeriodforTakeoverLoan(rs.getString("ProposedRepaymentPeriodforTakeoverLoan"));
//                form.setEquatedWeeklyInstalment(rs.getString("EquatedWeeklyInstalment"));
//                form.setbCRemarks(rs.getString("BCRemarks"));
//                form.setbCRecommendation(rs.getString("BCRecommendation"));
//                form.setBankOfficialRemarks(rs.getString("BankOfficialRemarks"));
//                form.setCreatedDatetime(rs.getString("CreatedDatetime"));
//                form.setRemakrs(rs.getString("Remakrs"));



            }
            return form;
        } catch (Exception e) {
            log.error("Ex in getSavingACProfile():" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public boolean updatePreacquisitionData(LoanPreacquisitionForm aForm) {

        try {

            String query = "update Loanpreacquisition set ApplicantName=?,GroupName=?,GroupLeaderName=?,BCO_ID=?,BCO_NAME=?,Address=?,MobileNo=?,Occupation=?,IDProof=?,IDProofValue=?,AddressProof=?,AddressProofValue=?,CoverageUnderPMSBYorPMJJBY=?,ValidityPeriodPMSBYorPMJJBY=?,AnnualIncome=?,FamilyMembersOccupation=?,FamilyMembersYearlyIncome=?,FamilySustenance=?,MobileCharges=?,InternetCharges=?,TelevisionCharges=?,FuelCharges=?,ElectricityBill=?,StudyExpenses=?,MunicipalityTax=?,MiscellaneousExpenses=?,YearlySurplus=?,AvgWeeklySurplus=?,LoanAmount=?,IsFirstTimeLoanorTakeover=?,PresentFinancierforTakeoverLoan=?,ProposedRepaymentPeriodforTakeoverLoan=?,EquatedWeeklyInstalment=?,BCRemarks=?,BCRecommendation=?,BankOfficialRemarks=?,CreatedDatetime=?,Remakrs=?,TotalYearlyFamilyIncome=?,LoanACNomineeDetails=?,InsurancePremium=?,FamilyExpenditure=?,Gender=?,RunningSince=?,YearsOfExperience=?,Cibil=?,CibilId=?,SubkLoanPurpose=? where ApplicationId=?";

            Connection connnection = getConnection1();
            PreparedStatement pstmt = connnection.prepareStatement(query);

              pstmt.setString(1, aForm.getApplicantName());
            pstmt.setString(2, aForm.getGroupName());
            pstmt.setString(3, aForm.getGroupLeaderName());
            pstmt.setString(4, aForm.getbCO_ID());
            pstmt.setString(5, aForm.getbCO_NAME());
            pstmt.setString(6, aForm.getAddress());
            pstmt.setString(7, aForm.getCus_MobileNo());
            pstmt.setString(8, aForm.getCustomer_Occupation());
            pstmt.setString(9, aForm.getiDProof());
            pstmt.setString(10, aForm.getiDProofValue());
            pstmt.setString(11, aForm.getAddressProof());
            pstmt.setString(12, aForm.getAddressProofValue());
            pstmt.setString(13, aForm.getCoverageUnderPMSBYorPMJJBY());
            pstmt.setString(14, aForm.getValidityPeriodPMSBYorPMJJBY());
            pstmt.setString(15, aForm.getAnnual_Income());
            pstmt.setString(16, aForm.getFamilyMembersOccupation());
            pstmt.setString(17, aForm.getFamilyMembersYearlyIncome());
            pstmt.setString(18, ""); //commented by Suresh
            pstmt.setString(19, ""); //commented by Suresh
            pstmt.setString(20, ""); //commented by Suresh
            pstmt.setString(21, ""); //commented by Suresh
            pstmt.setString(22, ""); //commented by Suresh
            pstmt.setString(23, ""); //commented by Suresh
            pstmt.setString(24, ""); //commented by Suresh
            pstmt.setString(25, ""); //commented by Suresh
            pstmt.setString(26, ""); //commented by Suresh
            pstmt.setString(27, aForm.getYearlySurplus());
            pstmt.setString(28, aForm.getAvgWeeklySurplus());
            pstmt.setString(29, aForm.getLoanAmount());
            pstmt.setString(30, aForm.getIsFirstTimeLoanorTakeover());
            pstmt.setString(31, aForm.getPresentFinancierforTakeoverLoan());
            pstmt.setString(32, aForm.getProposedRepaymentPeriodforTakeoverLoan());
            pstmt.setString(33, aForm.getEquatedWeeklyInstalment());
            pstmt.setString(34, aForm.getbCRemarks());
            pstmt.setString(35, aForm.getbCRecommendation());
            pstmt.setString(36, aForm.getBankOfficialRemarks());
            pstmt.setString(37, DateTimeUtil.getDateTime());
            pstmt.setString(38, aForm.getRemakrs());

            pstmt.setString(39, aForm.getTotalYearlyFamilyIncome());
            pstmt.setString(40, aForm.getLoanACNomineeDetails());
            pstmt.setString(41, ""); //commented by Suresh
            pstmt.setString(42, aForm.getFamilyExpenditure());
            pstmt.setString(43, aForm.getGender());
            pstmt.setString(44, aForm.getRunningSince()); // added by Suresh
            pstmt.setString(45, aForm.getYearsOfExperience()); //added by suresh
            pstmt.setString(46, aForm.getCibilScore());
            pstmt.setString(47, aForm.getCibilId());
            pstmt.setString(48, aForm.getSubkLoanPurpose());
            pstmt.setLong(49, aForm.getApplicationId());


            log.info(query);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            log.error("Ex in saveCenterIdentificationData():" + MyException.getExceptionLog(e));
            return false;
        }
    }
}