/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.CustomerBasicProfileForm;
import com.subk.form.SavingACProfileForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.SavingAccountProfileResultsetMapper;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class SavingAcProfileDao extends TransactionDao {

    public SavingAcProfileDao() throws SQLException {
    }
    private Logger log = Logger.getLogger(SavingAcProfileDao.class);

    public boolean insertSavingACProfile(SavingACProfileForm sForm) {

        try {
            sForm.setAddressType("P");
            String query = "insert into SavingAccountProfile(SubKId,Cust_Title_CODE,Cust_Type_CODE,FatherHusbandGuardianName,RelationType,Occupation_CODE,Community_CODE,Constitution_CODE,Cust_Status_CODE,Marital_Status_CODE,AddressType,SolID_CODE,Comm_City_CODE,Comm_State_CODE,Comm_Pincode,Permanent_City_CODE,Permanent_State_CODE,Permanent_Pincode,Village_CODE,Area_Village_CODE,Area_Block_CODE,Area_Dist_CODE,Area_State_CODE,Area_Code,Caste_CODE,TelephoneNo,IDProof_CODE,IDProofValue,IDProofImage,AddProof_CODE,AddressProofValue,AddressProofImage,AnnualIncome_CODE,SRCofIncome_CODE,Networth_CODE,AnnualTurnover_CODE,Operation_CODE,Scheme_CODE,GI_Subhead_CODE,Introducer_Title_CODE,IntroducerName,IntroducerCustomerId,IntroducerAcNo,Introducer_Status_CODE,NomineeName,Nominee_FatherHusbandName,Nominee_Relation_CODE,Nominee_City_CODE,NomineeDOB,NomineeAddress,NomineeAcType,NomineeAcNo,NomineeAdditionalDetails,NomineeAge,NomineeNomineeName,NomineeNomineeAge,NomineeNomineeAddress,PANGIRNo,EmailId,RequestforATM,RequestforSMSAlert,RequestforStatement,RequestforChequeBook,RequestforMobileBanking,RequestforInternetBanking,RequestforCreditCard,RequestforOtherAddon,RequestedOtherAddonDetails,RequestforHousingLoan,RequestforVehicleLoan,RequestforMutualFund,RequestforInsurance,RequestforPension,RequestforOtherproduct,RequestedOtherProductDetails,Witness1Name,Witness1Address,Witness1Place,Witness1TelNo,Witness2Name,Witness2Address,Witness2Place,Witness2TelNo,ApplicantName2,FatherHusbandGuardianName2,RelationType2,Occupation_CODE2,Community_CODE2,Constitution_CODE2,Cust_Status_CODE2,Co2,HNoName2,StreetNoName2,VillageCity2,District2,State2,Pincode2,TelephoneNo2,MobileNo2,Sex2,DOB2,IDProofType2,IDProofImage2,AddressProofType2,AddressProofImage2,Permanent_HusbandFatherName,Permanent_HusbandFatherRelationType,Permanent_HouseNoName,Permanent_StreetNoName,Permanent_LandMark,Permanent_District,Permanent_Telephone,Comm_HusbandFatherName,Comm_HusbandFatherRelationType,Comm_HouseNoName,Comm_StreetNoName,Comm_LandMark,Comm_District,Comm_Telephone,IntroducerKnownYear,PermSubDistrict,CommSubDistrict,PermVillage,CommVillage,"
                    + "Ekyc_AuthCode,Ekyc_createdDatetime) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            Connection connnection = getConnection1();
            PreparedStatement pstmt = connnection.prepareStatement(query);



            pstmt.setString(1, sForm.getSubkId());
            pstmt.setString(2, sForm.getCust_Title_CODE());
            pstmt.setString(3, sForm.getCust_Type_CODE());
            pstmt.setString(4, sForm.getFatherHusbandGuardianName());
            pstmt.setString(5, sForm.getRelationType());
            pstmt.setString(6, sForm.getOccupation_CODE());
            pstmt.setString(7, sForm.getCommunity_CODE());
            pstmt.setString(8, sForm.getConstitution_CODE());
            pstmt.setString(9, sForm.getCust_Status_CODE());
            pstmt.setString(10, sForm.getMarital_Status_CODE());
            pstmt.setString(11, sForm.getAddressType());
            pstmt.setString(12, sForm.getSolID_CODE());
            pstmt.setString(13, sForm.getComm_City_CODE());
            pstmt.setString(14, sForm.getComm_State_CODE());
            pstmt.setString(15, sForm.getComm_Pincode());
            pstmt.setString(16, sForm.getPermanent_City_CODE());
            pstmt.setString(17, sForm.getPermanent_State_CODE());
            pstmt.setString(18, sForm.getPermanent_Pincode());
            pstmt.setString(19, sForm.getVillageCode());
            pstmt.setString(20, sForm.getAreaVillageCode());
            pstmt.setString(21, sForm.getAreaBlockCode());
            pstmt.setString(22, sForm.getAreaDistrictCode());
            pstmt.setString(23, sForm.getAreaStateCode());
            pstmt.setString(24, null);
            pstmt.setString(25, sForm.getCaste_CODE());
            pstmt.setString(26, sForm.getPermTelephone());
            pstmt.setString(27, sForm.getiDProof_CODE());
            pstmt.setString(28, sForm.getiDProofValue());

            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getiDProofImage());
                pstmt.setBlob(29, blob);

            } catch (Exception e) {
                pstmt.setBlob(29, (Blob) null);
            }


            pstmt.setString(30, sForm.getAddProof_CODE());
            pstmt.setString(31, sForm.getAddressProofValue());


            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getAddressProofImage());
                pstmt.setBlob(32, blob);

            } catch (Exception e) {
                pstmt.setBlob(32, (Blob) null);
            }


            pstmt.setString(33, sForm.getAnnualIncome_CODE());
            pstmt.setString(34, sForm.getsRCofIncome_CODE());
            pstmt.setString(35, ""); //commented by Suresh
            pstmt.setString(36, ""); //Commented by Suresh
            pstmt.setString(37, sForm.getOperation_CODE());
            pstmt.setString(38, sForm.getScheme_CODE());
            pstmt.setString(39, sForm.getgI_Subhead_CODE());
            pstmt.setString(40, sForm.getIntroducer_Title_CODE());
            pstmt.setString(41, sForm.getIntroducerName());
            pstmt.setString(42, sForm.getIntroducerCustomerId());
            pstmt.setString(43, sForm.getIntroducerAcNo());
            pstmt.setString(44, sForm.getIntroducer_Status_CODE());
            pstmt.setString(45, sForm.getNomineeName());
            pstmt.setString(46, sForm.getNominee_FatherHusbandName());
            pstmt.setString(47, sForm.getNominee_Relation_CODE());
            pstmt.setString(48, sForm.getNominee_City_CODE());
            pstmt.setString(49, sForm.getNomineeDOB());
            pstmt.setString(50, sForm.getNomineeAddress());
            pstmt.setString(51, sForm.getNomineeAcType());
            pstmt.setString(52, sForm.getNomineeAcNo());
            pstmt.setString(53, sForm.getNomineeAdditionalDetails());
            pstmt.setString(54, sForm.getNomineeAge());
            pstmt.setString(55, sForm.getNomineeNomineeName());
            pstmt.setString(56, sForm.getNomineeNomineeAge());
            pstmt.setString(57, sForm.getNomineeNomineeAddress());
            pstmt.setString(58, sForm.getpANGIRNo());
            pstmt.setString(59, sForm.getEmailId());
            pstmt.setString(60, sForm.getRequestforATM());
            pstmt.setString(61, sForm.getRequestforSMSAlert());
            pstmt.setString(62, sForm.getRequestforStatement());
            pstmt.setString(63, sForm.getRequestforChequeBook());
            pstmt.setString(64, sForm.getRequestforMobileBanking());
            pstmt.setString(65, sForm.getRequestforInternetBanking());
            pstmt.setString(66, sForm.getRequestforCreditCard());
            pstmt.setString(67, sForm.getRequestforOtherAddon());
            pstmt.setString(68, sForm.getRequestedOtherAddonDetails());
            pstmt.setString(69, sForm.getRequestforHousingLoan());
            pstmt.setString(70, sForm.getRequestforVehicleLoan());
            pstmt.setString(71, sForm.getRequestforMutualFund());
            pstmt.setString(72, sForm.getRequestforInsurance());
            pstmt.setString(73, sForm.getRequestforPension());
            pstmt.setString(74, sForm.getRequestforOtherproduct());
            pstmt.setString(75, sForm.getRequestedOtherProductDetails());
            pstmt.setString(76, sForm.getWitness1Name());
            pstmt.setString(77, sForm.getWitness1Address());
            pstmt.setString(78, sForm.getWitness1Place());
            pstmt.setString(79, sForm.getWitness1TelNo());
            pstmt.setString(80, sForm.getWitness2Name());
            pstmt.setString(81, sForm.getWitness2Address());
            pstmt.setString(82, sForm.getWitness2Place());
            pstmt.setString(83, sForm.getWitness2TelNo());
            pstmt.setString(84, sForm.getApplicantName2());
            pstmt.setString(85, sForm.getFatherHusbandGuardianName2());
            pstmt.setString(86, sForm.getRelationType2());
            pstmt.setString(87, sForm.getOccupation_CODE2());
            pstmt.setString(88, sForm.getCommunity_CODE2());
            pstmt.setString(89, sForm.getConstitution_CODE2());
            pstmt.setString(90, sForm.getCust_Status_CODE2());
            pstmt.setString(91, sForm.getCo2());
            pstmt.setString(92, sForm.gethNoName2());
            pstmt.setString(93, sForm.getStreetNoName2());
            pstmt.setString(94, sForm.getVillageCity2());
            pstmt.setString(95, sForm.getDistrict2());
            pstmt.setString(96, sForm.getState2());
            pstmt.setString(97, sForm.getPincode2());
            pstmt.setString(98, sForm.getTelephoneNo2());
            pstmt.setString(99, sForm.getMobileNo2());
            pstmt.setString(100, sForm.getSex2());
            pstmt.setString(101, sForm.getdOB2());
            pstmt.setString(102, sForm.getiDProofCode2());

            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getiDProofImage2());
                pstmt.setBlob(103, blob);

            } catch (Exception e) {
                pstmt.setBlob(103, (Blob) null);
            }


            pstmt.setString(104, sForm.getAddressProofCode2());

            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getAddressProofImage2());
                pstmt.setBlob(105, blob);
            } catch (Exception e) {
                pstmt.setBlob(105, (Blob) null);
            }


            pstmt.setString(106, sForm.getPerm_HusbandFatherName());
            pstmt.setString(107, sForm.getPerm_HusbandFatherRelationType());
            pstmt.setString(108, sForm.getPerm_HouseNoName());
            pstmt.setString(109, sForm.getPerm_StreetNoName());
            pstmt.setString(110, sForm.getPerm_LandMark());
            pstmt.setString(111, sForm.getPerm_District());
            pstmt.setString(112, sForm.getPermTelephone());
            pstmt.setString(113, sForm.getComm_HusbandFatherName());
            pstmt.setString(114, sForm.getComm_HusbandFatherRelationType());
            pstmt.setString(115, sForm.getComm_HouseNoName());
            pstmt.setString(116, sForm.getComm_StreetNoName());
            pstmt.setString(117, sForm.getComm_LandMark());
            pstmt.setString(118, sForm.getComm_District());
            pstmt.setString(119, sForm.getComm_Telephone());
            pstmt.setString(120, sForm.getIntroducerKnownYear());
            pstmt.setString(121, sForm.getPermSubDistrict());
            pstmt.setString(122, sForm.getCommSubDistrict());
            pstmt.setString(123, sForm.getPermVillage());
            pstmt.setString(124, sForm.getCommvillage());
            pstmt.setString(125, sForm.getEkyc_AuthCode());
            pstmt.setString(126, sForm.getEkyc_createdDatetime());


            log.info(query);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            log.error("Ex in saveCenterIdentificationData():" + MyException.getExceptionLog(e));
            reason = "Unable to save customer saving account details";
            return false;
        }
    }

    public SavingACProfileForm getSavingACProfile(String subkId) {

        Connection con = null;
        PreparedStatement pst = null;

        try {
            String query = "select *  from SavingAccountProfile where SubKId=?";
            log.info(query);
            con = getConnection1();
            pst = con.prepareStatement(query);
            pst.setString(1, subkId);
            ResultSet rs = pst.executeQuery();
            SavingACProfileForm form = null;
            SavingAccountProfileResultsetMapper mapper = new SavingAccountProfileResultsetMapper();
            if (rs.next()) {
                form = new SavingACProfileForm();
                mapper.mapResultset(form, rs);
            }
            return form;
        } catch (Exception e) {
            log.error("Ex in getSavingACProfile():" + MyException.getExceptionLog(e));
            return null;
        }

    }

    public boolean updateSavingACProfile(SavingACProfileForm sForm) {

        try {


            String query = "update  SavingAccountProfile set Cust_Title_CODE=?,Cust_Type_CODE=?,FatherHusbandGuardianName=?,RelationType=?,Occupation_CODE=?,Community_CODE=?,Constitution_CODE=?,Cust_Status_CODE=?,Marital_Status_CODE=?,AddressType=?,SolID_CODE=?,Comm_City_CODE=?,Comm_State_CODE=?,Comm_Pincode=?,Permanent_City_CODE=?,Permanent_State_CODE=?,Permanent_Pincode=?,Village_CODE=?,Area_Village_CODE=?,Area_Block_CODE=?,Area_Dist_CODE=?,Area_State_CODE=?,Area_Code=?,Caste_CODE=?,TelephoneNo=?,IDProof_CODE=?,IDProofValue=?,IDProofImage=?,AddProof_CODE=?,AddressProofValue=?,AddressProofImage=?,AnnualIncome_CODE=?,SRCofIncome_CODE=?,Networth_CODE=?,AnnualTurnover_CODE=?,Operation_CODE=?,Scheme_CODE=?,GI_Subhead_CODE=?,Introducer_Title_CODE=?,IntroducerName=?,IntroducerCustomerId=?,IntroducerAcNo=?,Introducer_Status_CODE=?,NomineeName=?,Nominee_FatherHusbandName=?,Nominee_Relation_CODE=?,Nominee_City_CODE=?,NomineeDOB=?,NomineeAddress=?,NomineeAcType=?,NomineeAcNo=?,NomineeAdditionalDetails=?,NomineeAge=?,NomineeNomineeName=?,NomineeNomineeAge=?,NomineeNomineeAddress=?,PANGIRNo=?,EmailId=?,RequestforATM=?,RequestforSMSAlert=?,RequestforStatement=?,RequestforChequeBook=?,RequestforMobileBanking=?,RequestforInternetBanking=?,RequestforCreditCard=?,RequestforOtherAddon=?,RequestedOtherAddonDetails=?,RequestforHousingLoan=?,RequestforVehicleLoan=?,RequestforMutualFund=?,RequestforInsurance=?,RequestforPension=?,RequestforOtherproduct=?,RequestedOtherProductDetails=?,Witness1Name=?,Witness1Address=?,Witness1Place=?,Witness1TelNo=?,Witness2Name=?,Witness2Address=?,Witness2Place=?,Witness2TelNo=?,ApplicantName2=?,FatherHusbandGuardianName2=?,RelationType2=?,Occupation_CODE2=?,Community_CODE2=?,Constitution_CODE2=?,Cust_Status_CODE2=?,Co2=?,HNoName2=?,StreetNoName2=?,VillageCity2=?,District2=?,State2=?,Pincode2=?,TelephoneNo2=?,MobileNo2=?,Sex2=?,DOB2=?,IDProofType2=?,IDProofImage2=?,AddressProofType2=?,AddressProofImage2=?,Permanent_HusbandFatherName=?,Permanent_HusbandFatherRelationType=?,Permanent_HouseNoName=?,Permanent_StreetNoName=?,Permanent_LandMark=?,Permanent_District=?,Permanent_Telephone=?,Comm_HusbandFatherName=?,Comm_HusbandFatherRelationType=?,Comm_HouseNoName=?,Comm_StreetNoName=?,Comm_LandMark=?,Comm_District=?,Comm_Telephone=?,IntroducerKnownYear=?,PermSubDistrict=?,CommSubDistrict=?,PermVillage=?,CommVillage=? where SubKId=?";

            Connection connnection = getConnection1();
            PreparedStatement pstmt = connnection.prepareStatement(query);

            
            pstmt.setString(1, sForm.getCust_Title_CODE());
            pstmt.setString(2, sForm.getCust_Type_CODE());
            pstmt.setString(3, sForm.getFatherHusbandGuardianName());
            pstmt.setString(4, sForm.getRelationType());
            pstmt.setString(5, sForm.getOccupation_CODE());
            pstmt.setString(6, sForm.getCommunity_CODE());
            pstmt.setString(7, sForm.getConstitution_CODE());
            pstmt.setString(8, sForm.getCust_Status_CODE());
            pstmt.setString(9, sForm.getMarital_Status_CODE());
            pstmt.setString(10, sForm.getAddressType());
            pstmt.setString(11, sForm.getSolID_CODE());
            pstmt.setString(12, sForm.getComm_City_CODE());
            pstmt.setString(13, sForm.getComm_State_CODE());
            pstmt.setString(14, sForm.getComm_Pincode());
            pstmt.setString(15, sForm.getPermanent_City_CODE());
            pstmt.setString(16, sForm.getPermanent_State_CODE());
            pstmt.setString(17, sForm.getPermanent_Pincode());
            pstmt.setString(18, sForm.getVillageCode());
            pstmt.setString(19, sForm.getAreaVillageCode());
            pstmt.setString(20, sForm.getAreaBlockCode());
            pstmt.setString(21, sForm.getAreaDistrictCode());
            pstmt.setString(22, sForm.getAreaStateCode());
            pstmt.setString(23, null);
            pstmt.setString(24, sForm.getCaste_CODE());
            pstmt.setString(25, sForm.getPermTelephone());
            pstmt.setString(26, sForm.getiDProof_CODE());
            pstmt.setString(27, sForm.getiDProofValue());
            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getiDProofImage());
                pstmt.setBlob(28, blob);

            } catch (Exception e) {
                pstmt.setBlob(28, (Blob) null);
            }










            pstmt.setString(29, sForm.getAddProof_CODE());
            pstmt.setString(30, sForm.getAddressProofValue());


            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getAddressProofImage());
                pstmt.setBlob(31, blob);

            } catch (Exception e) {
                pstmt.setBlob(31, (Blob) null);
            }




            pstmt.setString(32, sForm.getAnnualIncome_CODE());
            pstmt.setString(33, sForm.getsRCofIncome_CODE());
            pstmt.setString(34, ""); // commented by Suresh
            pstmt.setString(35, ""); // commented by Suresh
            pstmt.setString(36, sForm.getOperation_CODE());
            pstmt.setString(37, sForm.getScheme_CODE());
            pstmt.setString(38, sForm.getgI_Subhead_CODE());
            pstmt.setString(39, sForm.getIntroducer_Title_CODE());
            pstmt.setString(40, sForm.getIntroducerName());
            pstmt.setString(41, sForm.getIntroducerCustomerId());
            pstmt.setString(42, sForm.getIntroducerAcNo());
            pstmt.setString(43, sForm.getIntroducer_Status_CODE());
            pstmt.setString(44, sForm.getNomineeName());
            pstmt.setString(45, sForm.getNominee_FatherHusbandName());
            pstmt.setString(46, sForm.getNominee_Relation_CODE());
            pstmt.setString(47, sForm.getNominee_City_CODE());
            pstmt.setString(48, sForm.getNomineeDOB());
            pstmt.setString(49, sForm.getNomineeAddress());
            pstmt.setString(50, sForm.getNomineeAcType());
            pstmt.setString(51, sForm.getNomineeAcNo());
            pstmt.setString(52, sForm.getNomineeAdditionalDetails());
            pstmt.setString(53, sForm.getNomineeAge());
            pstmt.setString(54, sForm.getNomineeNomineeName());
            pstmt.setString(55, sForm.getNomineeNomineeAge());
            pstmt.setString(56, sForm.getNomineeNomineeAddress());
            pstmt.setString(57, sForm.getpANGIRNo());
            pstmt.setString(58, sForm.getEmailId());
            pstmt.setString(59, sForm.getRequestforATM());
            pstmt.setString(60, sForm.getRequestforSMSAlert());
            pstmt.setString(61, sForm.getRequestforStatement());
            pstmt.setString(62, sForm.getRequestforChequeBook());
            pstmt.setString(63, sForm.getRequestforMobileBanking());
            pstmt.setString(64, sForm.getRequestforInternetBanking());
            pstmt.setString(65, sForm.getRequestforCreditCard());
            pstmt.setString(66, sForm.getRequestforOtherAddon());
            pstmt.setString(67, sForm.getRequestedOtherAddonDetails());
            pstmt.setString(68, sForm.getRequestforHousingLoan());
            pstmt.setString(69, sForm.getRequestforVehicleLoan());
            pstmt.setString(70, sForm.getRequestforMutualFund());
            pstmt.setString(71, sForm.getRequestforInsurance());
            pstmt.setString(72, sForm.getRequestforPension());
            pstmt.setString(73, sForm.getRequestforOtherproduct());
            pstmt.setString(74, sForm.getRequestedOtherProductDetails());
            pstmt.setString(75, sForm.getWitness1Name());
            pstmt.setString(76, sForm.getWitness1Address());
            pstmt.setString(77, sForm.getWitness1Place());
            pstmt.setString(78, sForm.getWitness1TelNo());
            pstmt.setString(79, sForm.getWitness2Name());
            pstmt.setString(80, sForm.getWitness2Address());
            pstmt.setString(81, sForm.getWitness2Place());
            pstmt.setString(82, sForm.getWitness2TelNo());
            pstmt.setString(83, sForm.getApplicantName2());
            pstmt.setString(84, sForm.getFatherHusbandGuardianName2());
            pstmt.setString(85, sForm.getRelationType2());
            pstmt.setString(86, sForm.getOccupation_CODE2());
            pstmt.setString(87, sForm.getCommunity_CODE2());
            pstmt.setString(88, sForm.getConstitution_CODE2());
            pstmt.setString(89, sForm.getCust_Status_CODE2());
            pstmt.setString(90, sForm.getCo2());
            pstmt.setString(91, sForm.gethNoName2());
            pstmt.setString(92, sForm.getStreetNoName2());
            pstmt.setString(93, sForm.getVillageCity2());
            pstmt.setString(94, sForm.getDistrict2());
            pstmt.setString(95, sForm.getState2());
            pstmt.setString(96, sForm.getPincode2());
            pstmt.setString(97, sForm.getTelephoneNo2());
            pstmt.setString(98, sForm.getMobileNo2());
            pstmt.setString(99, sForm.getSex2());
            pstmt.setString(100, sForm.getdOB2());
            pstmt.setString(101, sForm.getiDProofCode2());
            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getiDProofImage2());
                pstmt.setBlob(102, blob);

            } catch (Exception e) {
                pstmt.setBlob(102, (Blob) null);
            }

            pstmt.setString(103, sForm.getAddressProofCode2());

            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(sForm.getAddressProofImage2());
                pstmt.setBlob(104, blob);
            } catch (Exception e) {
                pstmt.setBlob(104, (Blob) null);
            }

            pstmt.setString(105, sForm.getPerm_HusbandFatherName());
            pstmt.setString(106, sForm.getPerm_HusbandFatherRelationType());
            pstmt.setString(107, sForm.getPerm_HouseNoName());
            pstmt.setString(108, sForm.getPerm_StreetNoName());
            pstmt.setString(109, sForm.getPerm_LandMark());
            pstmt.setString(110, sForm.getPerm_District());
            pstmt.setString(111, sForm.getPermTelephone());
            pstmt.setString(112, sForm.getComm_HusbandFatherName());
            pstmt.setString(113, sForm.getComm_HusbandFatherRelationType());
            pstmt.setString(114, sForm.getComm_HouseNoName());
            pstmt.setString(115, sForm.getComm_StreetNoName());
            pstmt.setString(116, sForm.getComm_LandMark());
            pstmt.setString(117, sForm.getComm_District());
            pstmt.setString(118, sForm.getComm_Telephone());
            pstmt.setString(119, sForm.getIntroducerKnownYear());
            pstmt.setString(120, sForm.getPermSubDistrict());
            pstmt.setString(121, sForm.getCommSubDistrict());
            pstmt.setString(122, sForm.getPermVillage());
            pstmt.setString(123, sForm.getCommvillage());
//            pstmt.setString(124, sForm.getEkyc_AuthCode());
//            pstmt.setString(125, sForm.getEkyc_createdDatetime());
            pstmt.setString(124,sForm.getSubkId());
            log.info(query);
            int rst = pstmt.executeUpdate();
            if (rst == 0) {
                reason = "Saving profile is not saved";
                return false;
            }

            return true;
        } catch (Exception e) {
            log.error("Ex in saveCenterIdentificationData():" + MyException.getExceptionLog(e));
            return false;
        }
    }

    public boolean updateCusProfile(CustomerBasicProfileForm profile) {

        try {

            profile = (SavingACProfileForm) profile;
            //Modified by Murali, added single codes to customer mobileno
            String query = "update  Cus_Profile set Cus_Name=?,Cus_Address=?,Cus_PrimOccup=?,Updated_DateTime=?,State=?,District=?,Mandal=?,Village=?,City=?,Pincode=?,Gender=?,Date_Of_Birth=?,Marital_Status=?,Education=?,Customer_Occupation=?,Annual_Income=?,Source_Of_Funds=?,Purpose_Of_Opening_Account=?,Contact_NO=?,Customer_Community=?,Age=?,Customer_Category=? where Cus_MobileNo=?";
            Connection connnection = getConnection1();
            PreparedStatement pstmt = connnection.prepareStatement(query);

            pstmt.setString(1, profile.getCus_Name());
            pstmt.setString(2, profile.getCus_Address());
            pstmt.setString(3, profile.getCustomer_Occupation());
            pstmt.setString(4, DateTimeUtil.getDateTime());
            pstmt.setString(5, profile.getState());
            pstmt.setString(6, profile.getDistrict());
            pstmt.setString(7, profile.getMandal());
            pstmt.setString(8, profile.getVillage());
            pstmt.setString(9, profile.getCity());
            pstmt.setString(10, profile.getPincode());
            pstmt.setString(11, profile.getGender());
            pstmt.setString(12, profile.getdOB());
            pstmt.setString(13, profile.getMarital_Status());
            pstmt.setString(14, profile.getEducation());
            pstmt.setString(15, profile.getCustomer_Occupation());
            pstmt.setString(16, profile.getAnnual_Income());
            pstmt.setString(17, profile.getSource_Of_Funds());
            pstmt.setString(18, profile.getPurpose_Of_Opening_Account());
            pstmt.setString(19, profile.getCus_MobileNo());
            pstmt.setString(20, profile.getCustomer_Community());
            pstmt.setString(21, profile.getAge());
            pstmt.setString(22, profile.getCustomer_Category());
            pstmt.setString(23, profile.getSubkId());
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