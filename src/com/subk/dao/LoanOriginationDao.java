/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.LoanOriginationForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.LoanoriginationResultsetMapper;
import com.subk.util.MyException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class LoanOriginationDao extends TransactionDao {

    public LoanOriginationDao() throws SQLException {
    }
    private Logger log = Logger.getLogger(LoanOriginationDao.class);

    public boolean insertOriginationData(LoanOriginationForm oForm) {

        try {

            String query = "insert into LoanOrigination(ApplicationId,LoanAcNo,LoanBranch,ApplicationStatus,SavingAccountNo,BankCustomerId,SubkId,DOB,Age,Village,LoanPurpose,LoanAmountRecommended,LoanAmountSanctioned,InstalmentAmount,NoOfInstalments,LiveStock,AgrlImplements,Vehicles,OtherAssets,LoanAvailedSource,LoanAvailedPurpose,LoanAvailedAmountBorrowed,LoanAvailedAmountDue,F1Name,F1Relationship,F1Sex,F1Age,F1Occupation,F1Education,F2Name,F2Relationship,F2Sex,F2Age,F2Occupation,F2Education,F3Name,F3Relationship,F3Sex,F3Age,F3Occupation,F3Education,NomineeName,NomineeRelationship,NomineeAge,NomineeAddress,FinancialAssistanceSoughtforActivity,FinancialAssistanceSoughtforLoanRequired,BCVerificationStatus,BCRemarks,BCUpdatedDatetime,FXVerificationStatus,FXRemarks,FxUpdatedDatetime,TEVerificationStatus,TERemarks,TEUpdatedDatetime,UHVerificationStatus,UHRemarks,UHUpdatedDatetime,BankVerificationStatus,BankRemarks,BankUpdatedDatetime,Remarks,SubSector_CODE,Activity_CODE,Free_CODE,Collateral_Code,Collateral_Group,Collateral_Class,Scheme_CODE,InterestRate,SavingACInfo,SolID_CODE,IndustryType_CODE,product_code,HouseLoc_Latitude,HouseLoc_Longitude,BusinessLoc_Latitude,BusinessLoc_Longitude,Ekyc_ApplicantPhoto) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            Connection connnection = getConnection1();
            PreparedStatement pstmt = connnection.prepareStatement(query);


            pstmt.setLong(1, oForm.getApplicationId());
            pstmt.setString(2, oForm.getLoanAcNo());
            pstmt.setString(3, oForm.getLoanBranch());
            pstmt.setString(4, oForm.getApplicationStatus());
            pstmt.setString(5, oForm.getSavingAccountNo());
            pstmt.setString(6, oForm.getBankCustomerId());
            pstmt.setString(7, oForm.getSubkId());
            pstmt.setString(8, oForm.getdOB());
            pstmt.setString(9, oForm.getAge());
            pstmt.setString(10, oForm.getVillage());
            pstmt.setString(11, oForm.getLoanPurpose());
            pstmt.setString(12, oForm.getLoanAmountRecommended());
            pstmt.setString(13, oForm.getLoanAmountSanctioned());
            pstmt.setString(14, oForm.getInstalmentAmount());
            pstmt.setString(15, oForm.getNoOfInstalments());
            pstmt.setString(16, oForm.getLiveStock());
            pstmt.setString(17, oForm.getAgrlImplements());
            pstmt.setString(18, oForm.getVehicles());
            pstmt.setString(19, oForm.getOtherAssets());
            pstmt.setString(20, oForm.getLoanAvailedSource());
            pstmt.setString(21, oForm.getLoanAvailedPurpose());
            pstmt.setString(22, oForm.getLoanAvailedAmountBorrowed());
            pstmt.setString(23, oForm.getLoanAvailedAmountDue());
            pstmt.setString(24, oForm.getF1Name());
            pstmt.setString(25, oForm.getF1Relationship());
            pstmt.setString(26, oForm.getF1Sex());
            pstmt.setString(27, oForm.getF1Age());
            pstmt.setString(28, oForm.getF1Occupation());
            pstmt.setString(29, oForm.getF1Education());
            pstmt.setString(30, oForm.getF2Name());
            pstmt.setString(31, oForm.getF2Relationship());
            pstmt.setString(32, oForm.getF2Sex());
            pstmt.setString(33, oForm.getF2Age());
            pstmt.setString(34, oForm.getF2Occupation());
            pstmt.setString(35, oForm.getF2Education());
            pstmt.setString(36, oForm.getF3Name());
            pstmt.setString(37, oForm.getF3Relationship());
            pstmt.setString(38, oForm.getF3Sex());
            pstmt.setString(39, oForm.getF3Age());
            pstmt.setString(40, oForm.getF3Occupation());
            pstmt.setString(41, oForm.getF3Education());
            pstmt.setString(42, oForm.getNomineeName2());
            pstmt.setString(43, oForm.getNomineeRelationship2());
            pstmt.setString(44, oForm.getNomineeAge2());
            pstmt.setString(45, oForm.getNomineeAddress2());
            pstmt.setString(46, oForm.getFinancialAssistanceSoughtforActivity());
            pstmt.setString(47, oForm.getFinancialAssistanceSoughtforLoanRequired());
//            pstmt.setString(48, DateTimeUtil.getDateTime());
//            pstmt.setString(49, null);
            pstmt.setString(48, oForm.getbCVerificationStatus());
            pstmt.setString(49, oForm.getbCRemarks());
            pstmt.setString(50, DateTimeUtil.getDateTime());
            pstmt.setString(51, null);
            pstmt.setString(52, null);
            pstmt.setString(53, null);
            pstmt.setString(54, null);
            pstmt.setString(55, null);
            pstmt.setString(56, null);
            pstmt.setString(57, null);
            pstmt.setString(58, null);
            pstmt.setString(59, null);
            pstmt.setString(60, null);
            pstmt.setString(61, null);
            pstmt.setString(62, null);
            pstmt.setString(63, oForm.getRemarks());
            pstmt.setString(64, oForm.getSubsectorCode());
            pstmt.setString(65, oForm.getActivityCode());
            pstmt.setString(66, oForm.getFreeCode());
            pstmt.setString(67, oForm.getCollateralCode());
            pstmt.setString(68, oForm.getCollateralGroup());
            pstmt.setString(69, oForm.getCollateralClass());
            pstmt.setString(70, oForm.getLoan_scheme_CODE());
            pstmt.setString(71, oForm.getInterestRate());
            pstmt.setString(72, oForm.getSavingACInfo());
            pstmt.setString(73, oForm.getSolID_CODE());
            pstmt.setString(74, oForm.getIndustryTypeCode());
            pstmt.setLong(75, oForm.getProductCode());
            pstmt.setString(76, oForm.getHouseLoc_Latitude());
            pstmt.setString(77, oForm.getHouseLoc_Longitude());
            pstmt.setString(78, oForm.getBusinessLoc_Latitude());
            pstmt.setString(79, oForm.getBusinessLoc_Longitude());
            pstmt.setString(80, oForm.getEkyc_ApplicantPhoto());

            log.info(query);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                return false;
            }


            return true;
        } catch (Exception e) {
            log.error("Ex in saveOriginationData():" + MyException.getExceptionLog(e));
            return false;
        }
    }

    public boolean updateOriginationData(LoanOriginationForm oForm) {

        try {

            String query = "update LoanOrigination set  LoanAcNo=?,LoanBranch=?,ApplicationStatus=?,SavingAccountNo=?,BankCustomerId=?,SubkId=?,DOB=?,Age=?,Village=?,LoanPurpose=?,LoanAmountRecommended=?,LoanAmountSanctioned=?,InstalmentAmount=?,NoOfInstalments=?,LiveStock=?,AgrlImplements=?,Vehicles=?,OtherAssets=?,LoanAvailedSource=?,LoanAvailedPurpose=?,LoanAvailedAmountBorrowed=?,LoanAvailedAmountDue=?,F1Name=?,F1Relationship=?,F1Sex=?,F1Age=?,F1Occupation=?,F1Education=?,F2Name=?,F2Relationship=?,F2Sex=?,F2Age=?,F2Occupation=?,F2Education=?,F3Name=?,F3Relationship=?,F3Sex=?,F3Age=?,F3Occupation=?,F3Education=?,NomineeName=?,NomineeRelationship=?,NomineeAge=?,NomineeAddress=?,FinancialAssistanceSoughtforActivity=?,FinancialAssistanceSoughtforLoanRequired=?,BCVerificationStatus=?,BCRemarks=?,BCUpdatedDatetime=?,FXVerificationStatus=?,FXRemarks=?,FxUpdatedDatetime=?,TEVerificationStatus=?,TERemarks=?,TEUpdatedDatetime=?,UHVerificationStatus=?,UHRemarks=?,UHUpdatedDatetime=?,BankVerificationStatus=?,BankRemarks=?,BankUpdatedDatetime=?,Remarks=?,SubSector_CODE=?,Activity_CODE=?,Free_CODE=?,Collateral_Code=?,Collateral_Group=?,Collateral_Class=?,Scheme_CODE=?,InterestRate=?,SavingACInfo=?,SolID_CODE=?,IndustryType_CODE=?,product_code=?,HouseLoc_Latitude=?,HouseLoc_Longitude=?,BusinessLoc_Latitude=?,BusinessLoc_Longitude=? where ApplicationId=?";

            Connection connnection = getConnection1();
            PreparedStatement pstmt = connnection.prepareStatement(query);

            pstmt.setString(1, oForm.getLoanAcNo());
            pstmt.setString(2, oForm.getLoanBranch());
            pstmt.setString(3, oForm.getApplicationStatus());
            pstmt.setString(4, oForm.getSavingAccountNo());
            pstmt.setString(5, oForm.getBankCustomerId());
            pstmt.setString(6, oForm.getSubkId());
            pstmt.setString(7, oForm.getdOB());
            pstmt.setString(8, oForm.getAge());
            pstmt.setString(9, oForm.getVillage());
            pstmt.setString(10, oForm.getLoanPurpose());
            pstmt.setString(11, oForm.getLoanAmountRecommended());
            pstmt.setString(12, oForm.getLoanAmountSanctioned());
            pstmt.setString(13, oForm.getInstalmentAmount());
            pstmt.setString(14, oForm.getNoOfInstalments());
            pstmt.setString(15, oForm.getLiveStock());
            pstmt.setString(16, oForm.getAgrlImplements());
            pstmt.setString(17, oForm.getVehicles());
            pstmt.setString(18, oForm.getOtherAssets());
            pstmt.setString(19, oForm.getLoanAvailedSource());
            pstmt.setString(20, oForm.getLoanAvailedPurpose());
            pstmt.setString(21, oForm.getLoanAvailedAmountBorrowed());
            pstmt.setString(22, oForm.getLoanAvailedAmountDue());
            pstmt.setString(23, oForm.getF1Name());
            pstmt.setString(24, oForm.getF1Relationship());
            pstmt.setString(25, oForm.getF1Sex());
            pstmt.setString(26, oForm.getF1Age());
            pstmt.setString(27, oForm.getF1Occupation());
            pstmt.setString(28, oForm.getF1Education());
            pstmt.setString(29, oForm.getF2Name());
            pstmt.setString(30, oForm.getF2Relationship());
            pstmt.setString(31, oForm.getF2Sex());
            pstmt.setString(32, oForm.getF2Age());
            pstmt.setString(33, oForm.getF2Occupation());
            pstmt.setString(34, oForm.getF2Education());
            pstmt.setString(35, oForm.getF3Name());
            pstmt.setString(36, oForm.getF3Relationship());
            pstmt.setString(37, oForm.getF3Sex());
            pstmt.setString(38, oForm.getF3Age());
            pstmt.setString(39, oForm.getF3Occupation());
            pstmt.setString(40, oForm.getF3Education());
            pstmt.setString(41, oForm.getNomineeName());
            pstmt.setString(42, oForm.getNomineeRelationship2());
            pstmt.setString(43, oForm.getNomineeAge());
            pstmt.setString(44, oForm.getNomineeAddress());
            pstmt.setString(45, oForm.getFinancialAssistanceSoughtforActivity());
            pstmt.setString(46, oForm.getFinancialAssistanceSoughtforLoanRequired());
            pstmt.setString(47, oForm.getbCVerificationStatus());
            pstmt.setString(48, oForm.getbCRemarks());
            pstmt.setString(49, oForm.getbCUpdatedDatetime());
            pstmt.setString(50, oForm.getfXVerificationStatus());
            pstmt.setString(51, oForm.getfXRemarks());
            pstmt.setString(52, oForm.getFxUpdatedDatetime());
            pstmt.setString(53, oForm.gettEVerificationStatus());
            pstmt.setString(54, oForm.gettERemarks());
            pstmt.setString(55, oForm.gettEUpdatedDatetime());
            pstmt.setString(56, oForm.getuHVerificationStatus());
            pstmt.setString(57, oForm.getuHRemarks());
            pstmt.setString(58, oForm.getuHUpdatedDatetime());
            pstmt.setString(59, oForm.getBankVerificationStatus());
            pstmt.setString(60, oForm.getBankRemarks());
            pstmt.setString(61, oForm.getBankUpdatedDatetime());
            pstmt.setString(62, oForm.getRemarks());
            pstmt.setString(63, oForm.getSubsectorCode());
            pstmt.setString(64, oForm.getActivityCode());
            pstmt.setString(65, oForm.getFreeCode());
            pstmt.setString(66, oForm.getCollateralCode());
            pstmt.setString(67, oForm.getCollateralGroup());
            pstmt.setString(68, oForm.getCollateralClass());
            pstmt.setString(69, oForm.getLoan_scheme_CODE());
            pstmt.setString(70, oForm.getInterestRate());
            pstmt.setString(71, oForm.getSavingACInfo());
            pstmt.setString(72, oForm.getSolID_CODE());
            pstmt.setString(73, oForm.getIndustryTypeCode());
            pstmt.setLong(74, oForm.getProductCode());
            pstmt.setString(75,oForm.getHouseLoc_Latitude());
            pstmt.setString(76,oForm.getHouseLoc_Longitude());
            pstmt.setString(77,oForm.getBusinessLoc_Latitude());
            pstmt.setString(78,oForm.getBusinessLoc_Longitude());
            pstmt.setLong(79, oForm.getApplicationId());
            log.info(query);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            log.error("Ex in saveOriginationData():" + MyException.getExceptionLog(e));
            return false;
        }
    }

    public LoanOriginationForm getLoanOriginationData(Long applicationId) {

        PreparedStatement pst = null;
        Connection con = null;
        try {
            String query = "select *  from LoanOrigination where ApplicationId=?";
            log.info(query);
            con = getConnection1();
            pst = con.prepareStatement(query);
            pst.setLong(1, applicationId);
            ResultSet rs = pst.executeQuery();
            LoanOriginationForm form = null;
            if (rs.next()) {
                LoanoriginationResultsetMapper mapper = new LoanoriginationResultsetMapper();
                form = new LoanOriginationForm();
                mapper.mapResultset(form, rs);
                return form;
            } else {
                reason = "Application Id not found";
                return null;
            }
        } catch (Exception e) {
            log.error("Ex in getSavingACProfile():" + MyException.getExceptionLog(e));
            return null;
        }

    }
    
    public LoanOriginationForm isBankCustIdExists(String bankcustId) {

        PreparedStatement pst = null;
        Connection con = null;
        try {
            String query = "select ApplicationId,SavingAccountNo,BankCustomerId,AccountOpenStatus from LoanOrigination where BankCustomerId=?";
            log.info(query);
            con = getConnection1();
            pst = con.prepareStatement(query);
            pst.setString(1, bankcustId);
            ResultSet rs = pst.executeQuery();
            LoanOriginationForm form =  new LoanOriginationForm();
            if (rs.next()) {
                form.setApplicationId(rs.getLong("ApplicationId"));
                form.setSavingAccountNo(rs.getString("SavingAccountNo"));
                form.setBankCustomerId(rs.getString("BankCustomerId"));
                form.setAccountOperationType(rs.getString("AccountOpenStatus"));
                return form;
            } else {
                reason = "Application Id not found";
                return null;
            }
        } catch (Exception e) {
            log.error("Ex in getSavingACProfile():" + MyException.getExceptionLog(e));
            return null;
        }

    }
}