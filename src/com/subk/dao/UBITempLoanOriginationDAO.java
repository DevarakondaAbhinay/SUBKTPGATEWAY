/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.UBITempLoanOrigination;
import com.subk.form.UBITempLoanOriginationResponse;
import com.uniphore.log.Log;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.Logger;

/**
 *
 * @author Suresh
 */
public class UBITempLoanOriginationDAO {
    
    private Log log = new Log();
    protected Logger logger;
    private Connection con = null;
    private PreparedStatement pst = null;
    protected ResultSet rest;
    
    private String reason;
    
    public UBITempLoanOriginationDAO() throws SQLException{
        logger = log.getLogger(UBITempLoanOriginationDAO.class);
        con = UBITempConnectionPool.getInstance().getConnection();
    }
    public static void main(String args[]) throws Exception{
        UBITempLoanOriginationDAO dao = new UBITempLoanOriginationDAO();
    }
    
    public long saveOriginationData(UBITempLoanOrigination loanForm) {
        long result=0l;
        try {
            //String query = "insert into LoanOrigination(Mobile_No,ActivityCode)values (?,?)";
            String query = "insert into LoanOrigination(ApplicationId,BcVerificationStatus,BcUpdatedDatetime,FxVerificationStatus,FxRemarks,FxUpdatedDatetime,TeVerificationStatus,TeRemarks,TeUpdatedDatetime,UhVerificationStatus,UhRemarks,UhUpdatedDatetime,BankVerificationStatus,BankRemarks,BankUpdatedDatetime,DbAction,ApplicationNo,GroupId,GroupName,CustInfo,NewCust,SubkId,SbAccNo,CustId,BcoMobile,BcoPin,SavingACInfo,BcoId,BcoName,CustTitle,CustTitleCode,Appl1Name,CustTypeCode,FamilyExp,JlgGroupName,JlgLeader,FamilySust,Appl1Careof,MobileChrgs,PermHouseNo,InternetChrgs,PermStreetNo,TelevChrgs,PermLandMark,FuelChrgs,PermVillCity,ElectrBill,PermDistrict,StudyExp,PermState,BlockCode,InsurancePrem,PermPinCode,ApplicantAddress,NomineeDetails,SrcOfIncomeCode,NetworthCode,AnnualTurnoverCode,MaritalStatutCode,GlSubheadCode,ConstitutionCode,CasteCode,CommunityCode,SchemeCode,IntroducerStatusCode,Appl1Address,PanchTax,Telephone,MiscExp,MobileNo,TotalyrlyfamExp,YrlySurplus,IdProof,IdProofImage,AvgWeeklySurplus,AddressProof,AddressProofImage,LoanAmount,PmsbyPmjjbyCovrg,ApproachFor,PmsbyPmjjbyValidity,PresentFinancer,Appl1Occupation,RepayPeriod,ApprxyrlyApp1Income,WeeklyInstalment,FamilyMembsOccupation,BankMitraRemarks,YrlyOthFamilyMembIncome,BankManagRemarks,TotalYrlyFamilyIncome,BcRecomendation,BcRemarks,NewSubkId,Appl1Image,PermHusFathName,PermRelType,PermTelephone,CommHusFathName,CommRelationType,CommHouseNo,CommStreetNo,CommLandMark,CommVillCity,CommDistrict,CommState,CommPinCode,CommTelephone,AreaVillageCode,AreaBlockCode,AreaDistCode,AreaStateCode,FhgType,FhgName,OperationMode,Sex,PanGirNo,DobDate,AnnualTurnover,Category,Qualification,EStatement,HouseLoan,ChequeBook,VehicleLoan,MobileBanking,MutualFund,InternetBanking,LifeInsurance,CreditCard,Pension,AddOnOthers,CrossSellOthers,AtmRequest,SmsAlert,EmailId,IdProofType,AddressProofType,IntroducerTitle,IntroducerName,IntroducerCustId,IntroducerAccNo,IntroducerKnownYear,NomineeAccNature,NomineeAge,NomineeAccNo,NomineeDob,NomineeAdDetails,NomineeGaurdianName,NomineeName,NomineeAddress,NomineeGuardianAge,NomineeRelation,NomineeGuardianAdd,MinorNomiGuarTitle,MinorNomiGuarName,MinorNomiGuarAge,MinorNomiGuarRelType,MinorNomiGuarRelCode,NomineeCity,Witness1Name,Witness2Name,Witness1Add,Witness2Add,Witness1Place,Witness2Place,Witness1Telephone,Witness2Telephone,Appl2Name,Appl2Pincode,Appl2FhgName,Appl2Telephone,Appl2Careof,Appl2Mobile,Appl2HouseNo,Appl2Sex,Appl2StreetNo,Appl2Dob,Appl2Landmark,Appl2Occupation,Appl2VillCity,Appl2Category,Appl2District,Appl2IdProof,Appl2State,Appl2AddProof,RightThumb,RightIndex,RightMiddle,RightRing,RightSmall,LeftThumb,LeftIndex,LeftMiddle,LeftRing,LeftSmall,CustPin,ConfirmCustPin,FamilyMemb1Name,FamilyMemb1Relation,FamilyMemb1Sex,FamilyMemb1Age,FamilyMemb1Occup,FamilyMemb1Qualification,FamilyMemb2Name,FamilyMemb2Relation,FamilyMemb2Sex,FamilyMemb2Age,FamilyMemb2Occup,FamilyMemb2Qualification,FamilyMemb3Name,FamilyMemb3Relation,FamilyMemb3Sex,FamilyMemb3Age,FamilyMemb3Occup,FamilyMemb3Qualification,LoanAmountDue,LiveStock,AgrlImpl,Activity,AssetVehicle,LoanReuired,AssetAnyOther,LoanAccNomineeName,LoanSource,LoanAccNomineeRelation,LoanPurpose,LoanAccNomineeAge,AmountBorrowed,LoanAccNomineeResident,IsFPCaptured,SolId,RunningSince,YearsOfExperience,Gender,InstallmentAmt,SubSectorCode,ActivityCode,IndustryTypeCode,TempAppLastUpdate,TempStatus,Education,PermSubDistrict,CommSubDistrict,PermVillage,CommVillage,Photo,PostOffice,Auth_code,Cibil,product_code,CibilId,SubkLoanPurpose,HouseLoc_Latitude,HouseLoc_Longitude,BusinessLoc_Latitude,BusinessLoc_Longitude,Ekyc_AuthCode,Ekyc_createdDatetime,Ekyc_ApplicantPhoto)"
                    + "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            pst = con.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);

            /*pst.setString(1, loanForm.getMobileNo());
            pst.setString(2, loanForm.getAppl1Name());*/
            
            pst.setString(1, ""); //commented by Suresh on 21-03-17
            pst.setString(2, ""); //commented by Suresh on 21-03-17
            pst.setString(3, ""); //commented by Suresh on 21-03-17
            pst.setString(4, "");//commented by Suresh on 21-03-17
            pst.setString(5, "");//commented by Suresh on 21-03-17
            pst.setString(6, "");//commented by Suresh on 21-03-17
            pst.setString(7, "");//commented by Suresh on 21-03-17
            pst.setString(8, "");//commented by Suresh on 21-03-17
            pst.setString(9, "");//commented by Suresh on 21-03-17
            pst.setString(10, "");//commented by Suresh on 21-03-17
            pst.setString(11, "");//commented by Suresh on 21-03-17
            pst.setString(12, "");//commented by Suresh on 21-03-17
            pst.setString(13, "");//commented by Suresh on 21-03-17
            pst.setString(14, "");//commented by Suresh on 21-03-17
            pst.setString(15, "");//commented by Suresh on 21-03-17
            pst.setString(16, loanForm.getDbAction());
            pst.setString(17, loanForm.getApplicationNo());
            pst.setString(18, loanForm.getGroupId());
            pst.setString(19, loanForm.getGroupName());
            pst.setString(20, loanForm.getCustInfo());
            pst.setString(21, loanForm.getNewCust());
            pst.setString(22, loanForm.getSubkId());
            pst.setString(23, loanForm.getSbAccNo());
            pst.setString(24, loanForm.getCustId());
            pst.setString(25, loanForm.getBcoMobile());
            pst.setString(26, loanForm.getBcoPin());
            pst.setString(27, loanForm.getSavingACInfo());
            pst.setString(28, loanForm.getBcoId());
            pst.setString(29, loanForm.getBcoName());
            pst.setString(30, loanForm.getCustTitle());
            pst.setString(31, loanForm.getCustTitleCode());
            pst.setString(32, loanForm.getAppl1Name());
            pst.setString(33, loanForm.getCustTypeCode());
            pst.setString(34, loanForm.getFamilyExp());
            pst.setString(35, loanForm.getJlgGroupName());
            pst.setString(36, loanForm.getJlgLeader());
            pst.setString(37, "");
            pst.setString(38, "");//commented by Suresh on 21-03-17
            pst.setString(39, "");
            pst.setString(40, loanForm.getPermHouseNo());
            pst.setString(41, "");
            pst.setString(42, loanForm.getPermStreetNo());
            pst.setString(43, "");
            pst.setString(44, loanForm.getPermLandMark());
            pst.setString(45, "");
            pst.setString(46, loanForm.getPermVillCity());
            pst.setString(47, "");
            pst.setString(48, loanForm.getPermDistrict());
            pst.setString(49, "");
            pst.setString(50, loanForm.getPermState());
            pst.setString(51, loanForm.getBlockCode());
            pst.setString(52, "");
            pst.setString(53, loanForm.getPermPinCode());
            pst.setString(54, loanForm.getApplicantAddress());
            pst.setString(55, loanForm.getNomineeDetails());
            pst.setString(56, loanForm.getSrcOfIncomeCode());
            pst.setString(57, "");
            pst.setString(58, "");
            pst.setString(59, loanForm.getMaritalStatutCode());
            pst.setString(60, loanForm.getGlSubheadCode());
            pst.setString(61, loanForm.getConstitutionCode());
            pst.setString(62, loanForm.getCasteCode());
            pst.setString(63, loanForm.getCommunityCode());
            pst.setString(64, loanForm.getSchemeCode());
            pst.setString(65, loanForm.getIntroducerStatusCode());
            pst.setString(66, loanForm.getAppl1Address());
            pst.setString(67, "");
            pst.setString(68, loanForm.getTelephone());
            pst.setString(69, "");
            pst.setString(70, loanForm.getMobileNo());
            pst.setString(71, "");
            pst.setString(72, loanForm.getYrlySurplus());
            pst.setString(73, loanForm.getIdProof());
            pst.setString(74, loanForm.getIdProofImage());
            pst.setString(75, "");
            
            pst.setString(76, loanForm.getAddressProof());
            pst.setString(77, loanForm.getAddressProofImage());
            pst.setString(78, loanForm.getLoanAmount());
            pst.setString(79, loanForm.getPmsbyPmjjbyCovrg());
            pst.setString(80, loanForm.getApproachFor());
            pst.setString(81, loanForm.getPmsbyPmjjbyValidity());
            pst.setString(82, loanForm.getPresentFinancer());
            pst.setString(83, loanForm.getAppl1Occupation());
            pst.setString(84, loanForm.getRepayPeriod());
            pst.setString(85, loanForm.getApprxyrlyApp1Income());
            pst.setString(86, loanForm.getWeeklyInstalment());
            pst.setString(87, loanForm.getFamilyMembsOccupation());
            pst.setString(88, loanForm.getBankMitraRemarks());
            pst.setString(89, "");//commented by Suresh on 21-03-17
            pst.setString(90, loanForm.getBankManagRemarks());
            pst.setString(91, "");//commented by Suresh on 21-03-17
            pst.setString(92, loanForm.getBcRecomendation());
            pst.setString(93, loanForm.getBcRemarks());
            pst.setString(94, loanForm.getNewSubkId());
            pst.setString(95, loanForm.getAppl1Image());
            pst.setString(96, loanForm.getPermHusFathName());
            pst.setString(97, loanForm.getPermRelType());
            pst.setString(98, loanForm.getPermTelephone());
            pst.setString(99, loanForm.getCommHusFathName());
            pst.setString(100, loanForm.getCommRelationType());
            pst.setString(101, loanForm.getCommHouseNo());
            pst.setString(102, loanForm.getCommStreetNo());
            pst.setString(103, loanForm.getCommLandMark());
            pst.setString(104, loanForm.getCommVillCity());
            pst.setString(105, loanForm.getCommDistrict());
            pst.setString(106, loanForm.getCommState());
            pst.setString(107, loanForm.getCommPinCode());
            pst.setString(108, loanForm.getCommTelephone());
            pst.setString(109, loanForm.getAreaVillageCode());
            pst.setString(110, loanForm.getAreaBlockCode());
            pst.setString(111, loanForm.getAreaDistCode());
            pst.setString(112, loanForm.getAreaStateCode());
            pst.setString(113, loanForm.getFhgType());
            pst.setString(114, loanForm.getFhgName());
            pst.setString(115, loanForm.getOperationMode());
            pst.setString(116, loanForm.getSex());
            pst.setString(117, loanForm.getPanGirNo());
            pst.setString(118, loanForm.getDobDate());
            pst.setString(119, "");//commented by Suresh on 21-03-17
            pst.setString(120, loanForm.getCategory());
            pst.setString(121, loanForm.getQualification());
            pst.setString(122, loanForm.geteStatement());
            pst.setString(123, loanForm.getHouseLoan());
            pst.setString(124, loanForm.getChequeBook());
            pst.setString(125, loanForm.getVehicleLoan());
            pst.setString(126, loanForm.getMobileBanking());
            pst.setString(127, loanForm.getMutualFund());
            pst.setString(128, loanForm.getInternetBanking());
            pst.setString(129, loanForm.getLifeInsurance());
            pst.setString(130, loanForm.getCreditCard());
            pst.setString(131, loanForm.getPension());
            pst.setString(132, loanForm.getAddOnOthers());
            pst.setString(133, loanForm.getCrossSellOthers());
            pst.setString(134, loanForm.getAtmRequest());
            pst.setString(135, loanForm.getSmsAlert());
            pst.setString(136, loanForm.getEmailId());
            pst.setString(137, loanForm.getIdProofType());
            pst.setString(138, loanForm.getAddressProofType());
            pst.setString(139, loanForm.getIntroducerTitle());
            pst.setString(140, loanForm.getIntroducerName());
            pst.setString(141, loanForm.getIntroducerCustId());
            pst.setString(142, loanForm.getIntroducerAccNo());
            pst.setString(143, loanForm.getIntroducerKnownYear());
            pst.setString(144, loanForm.getNomineeAccNature());
            pst.setString(145, loanForm.getNomineeAge());
            pst.setString(146, loanForm.getNomineeAccNo());
            pst.setString(147, loanForm.getNomineeDob());
            pst.setString(148, loanForm.getNomineeAdDetails());
            pst.setString(149, loanForm.getNomineeGaurdianName());
            pst.setString(150, loanForm.getNomineeName());
            pst.setString(151, loanForm.getNomineeAddress());
            pst.setString(152, loanForm.getNomineeGuardianAge());
            pst.setString(153, loanForm.getNomineeRelation());
            pst.setString(154, loanForm.getNomineeGuardianAdd());
            pst.setString(155, loanForm.getMinorNomiGuarTitle());
            pst.setString(156, loanForm.getMinorNomiGuarName());
            pst.setString(157, loanForm.getMinorNomiGuarAge());
            pst.setString(158, loanForm.getMinorNomiGuarRelType());
            pst.setString(159, loanForm.getMinorNomiGuarRelCode());
            pst.setString(160, loanForm.getNomineeCity());
            pst.setString(161, loanForm.getWitness1Name());
            pst.setString(162, loanForm.getWitness2Name());
            pst.setString(163, loanForm.getWitness1Add());
            pst.setString(164, loanForm.getWitness2Add());
            pst.setString(165, loanForm.getWitness1Place());
            pst.setString(166, loanForm.getWitness2Place());
            pst.setString(167, loanForm.getWitness1Telephone());
            pst.setString(168, loanForm.getWitness2Telephone());
            pst.setString(169, loanForm.getAppl2Name());
            pst.setString(170, loanForm.getAppl2Pincode());
            pst.setString(171, loanForm.getAppl2FhgName());
            pst.setString(172, loanForm.getAppl2Telephone());
            pst.setString(173, loanForm.getAppl2Careof());
            pst.setString(174, loanForm.getAppl2Mobile());
            pst.setString(175, loanForm.getAppl2HouseNo());
            pst.setString(176, loanForm.getAppl2Sex());
            pst.setString(177, loanForm.getAppl2StreetNo());
            pst.setString(178, loanForm.getAppl2Dob());
            pst.setString(179, loanForm.getAppl2Landmark());
            pst.setString(180, loanForm.getAppl2Occupation());
            pst.setString(181, loanForm.getAppl2VillCity());
            pst.setString(182, loanForm.getAppl2Category());
            pst.setString(183, loanForm.getAppl2District());
            pst.setString(184, loanForm.getAppl2IdProof());
            pst.setString(185, loanForm.getAppl2State());
            pst.setString(186, loanForm.getAppl2AddProof());
            pst.setString(187, loanForm.getRightThumb());
            pst.setString(188, loanForm.getRightIndex());
            pst.setString(189, loanForm.getRightMiddle());
            pst.setString(190, loanForm.getRightRing());
            pst.setString(191, loanForm.getRightSmall());
            pst.setString(192, loanForm.getLeftThumb());
            pst.setString(193, loanForm.getLeftIndex());
            pst.setString(194, loanForm.getLeftMiddle());
            pst.setString(195, loanForm.getLeftRing());
            pst.setString(196, loanForm.getLeftSmall());
            pst.setString(197, loanForm.getCustPin());
            pst.setString(198, loanForm.getConfirmCustPin());
            pst.setString(199, loanForm.getFamilyMemb1Name());
            pst.setString(200, loanForm.getFamilyMemb1Relation());
            pst.setString(201, loanForm.getFamilyMemb1Sex());
            pst.setString(202, loanForm.getFamilyMemb1Age());
            pst.setString(203, loanForm.getFamilyMemb1Occup());
            pst.setString(204, loanForm.getFamilyMemb1Qualification());
            pst.setString(205, loanForm.getFamilyMemb2Name());
            pst.setString(206, loanForm.getFamilyMemb2Relation());
            pst.setString(207, loanForm.getFamilyMemb2Sex());
            pst.setString(208, loanForm.getFamilyMemb2Age());
            pst.setString(209, loanForm.getFamilyMemb2Occup());
            pst.setString(210, loanForm.getFamilyMemb2Qualification());
            pst.setString(211, loanForm.getFamilyMemb3Name());
            pst.setString(212, loanForm.getFamilyMemb3Relation());
            pst.setString(213, loanForm.getFamilyMemb3Sex());
            pst.setString(214, loanForm.getFamilyMemb3Age());
            pst.setString(215, loanForm.getFamilyMemb3Occup());
            pst.setString(216, loanForm.getFamilyMemb3Qualification());
            pst.setString(217, loanForm.getLoanAmountDue());
            pst.setString(218, loanForm.getLiveStock());
            pst.setString(219, loanForm.getAgrlImpl());
            pst.setString(220, loanForm.getActivity());
            pst.setString(221, loanForm.getAssetVehicle());
            pst.setString(222, loanForm.getLoanReuired());
            pst.setString(223, loanForm.getAssetAnyOther());
            pst.setString(224, loanForm.getLoanAccNomineeName());
            pst.setString(225, loanForm.getLoanSource());
            pst.setString(226, loanForm.getLoanAccNomineeRelation());
            pst.setString(227, loanForm.getLoanPurpose());
            pst.setString(228, loanForm.getLoanAccNomineeAge());
            pst.setString(229, loanForm.getAmountBorrowed());
            pst.setString(230, loanForm.getLoanAccNomineeResident());
            pst.setString(231, loanForm.getIsFPCaptured());
            pst.setString(232, "");//commented by Suresh on 21-03-17
            pst.setString(233, loanForm.getYearsofExp());
            pst.setString(234, loanForm.getRunningSince());
            pst.setString(235, loanForm.getSexofApplicant());
            pst.setString(236, loanForm.getIntRate());
            pst.setString(237, loanForm.getSubSectorCode());
            pst.setString(238, loanForm.getActivityCode());
            pst.setString(239, loanForm.getIndustryTypeCode());
            SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh:mm aaa");
            pst.setString(240, sdf.format(new Date()));
            pst.setString(241, "Partial");
            pst.setString(242, loanForm.getEducation());
            pst.setString(243,loanForm.getPermSubDistrict());
            pst.setString(244,loanForm.getCommSubDistrict());
            pst.setString(245,loanForm.getPermVillage());
            pst.setString(246,loanForm.getCommVillage());
            System.out.println("loanForm.getPhotoImage(): "+loanForm.getPhotoImage());
            try {
                Blob blob = new javax.sql.rowset.serial.SerialBlob(loanForm.getPhotoImage().getBytes());
                pst.setBlob(247, blob);
                System.out.println("blob: "+blob);
            } catch (Exception e) {
                pst.setBlob(247, (Blob) null);
            }
            System.out.println("loanForm.getPostOffice(): "+loanForm.getPostOffice());
            System.out.println("loanForm.getAuthCode(): "+loanForm.getAuthCode());
            pst.setString(248,loanForm.getPostOffice());
            pst.setString(249,loanForm.getAuthCode());
            pst.setInt(250,Integer.parseInt(loanForm.getCibilScore()));
            pst.setString(251,loanForm.getProductCode());
            pst.setString(252,loanForm.getCibilId());
            pst.setString(253,loanForm.getSubkLoanPurpose());
            pst.setString(254,loanForm.getHouseLoc_Latitude());
            pst.setString(255,loanForm.getHouseLoc_Longitude());
            pst.setString(256,loanForm.getBusinessLoc_Latitude());
            pst.setString(257,loanForm.getBusinessLoc_Longitude());
            pst.setString(258,loanForm.getEkyc_AuthCode());
            pst.setString(259,loanForm.getEkyc_createdDatetime());
            pst.setString(260,loanForm.getEkyc_ApplicantPhoto());
              logger.info("query data:"+pst);
            int updCount = pst.executeUpdate();
            ResultSet rs=pst.getGeneratedKeys();
            
		if(rs.next()){
			System.out.println("result="+rs.getLong(1));
                        result=rs.getLong(1);
                }
                else{
			System.out.println("no result ");
                        logger.info("Application not Saved");
                }
//            if (updCount > 0) {
//                return true;
//            } else {
//                log.info("Application not Saved");
//                return false;
//            }
            return result;
        } catch (SQLException ex) {
            logger.error("ERROR: ", ex);
            reason = ex.getMessage();
            ex.printStackTrace();
            return result;
        }catch (Exception ex) {
            logger.error("ERROR: ", ex);
            reason = ex.getMessage();
            ex.printStackTrace();
            return result;
        }
    }
    
    public boolean updateOriginationData(UBITempLoanOrigination loanForm) {
        System.out.println("Abhiiiiii   "+loanForm.toString());
        try {
            String query = "update LoanOrigination set BcVerificationStatus=?,BcUpdatedDatetime=?,FxVerificationStatus=?,FxRemarks=?,FxUpdatedDatetime=?,TeVerificationStatus=?,TeRemarks=?,TeUpdatedDatetime=?,UhVerificationStatus=?,UhRemarks=?,UhUpdatedDatetime=?,BankVerificationStatus=?,BankRemarks=?,BankUpdatedDatetime=?,DbAction=?,ApplicationNo=?,GroupId=?,GroupName=?,CustInfo=?,NewCust=?,SubkId=?,SbAccNo=?,CustId=?,BcoMobile=?,BcoPin=?,SavingACInfo=?,BcoId=?,BcoName=?,CustTitle=?,CustTitleCode=?,Appl1Name=?,CustTypeCode=?,FamilyExp=?,JlgGroupName=?,JlgLeader=?,FamilySust=?,Appl1Careof=?,MobileChrgs=?,PermHouseNo=?,InternetChrgs=?,PermStreetNo=?,TelevChrgs=?,PermLandMark=?,FuelChrgs=?,PermVillCity=?,ElectrBill=?,PermDistrict=?,StudyExp=?,PermState=?,BlockCode=?,InsurancePrem=?,PermPinCode=?,ApplicantAddress=?,NomineeDetails=?,SrcOfIncomeCode=?,NetworthCode=?,AnnualTurnoverCode=?,MaritalStatutCode=?,GlSubheadCode=?,ConstitutionCode=?,CasteCode=?,CommunityCode=?,SchemeCode=?,IntroducerStatusCode=?,Appl1Address=?,PanchTax=?,Telephone=?,MiscExp=?,MobileNo=?,TotalyrlyfamExp=?,YrlySurplus=?,IdProof=?,IdProofImage=?,AvgWeeklySurplus=?,AddressProof=?,AddressProofImage=?,LoanAmount=?,PmsbyPmjjbyCovrg=?,ApproachFor=?,PmsbyPmjjbyValidity=?,PresentFinancer=?,Appl1Occupation=?,RepayPeriod=?,ApprxyrlyApp1Income=?,WeeklyInstalment=?,FamilyMembsOccupation=?,BankMitraRemarks=?,YrlyOthFamilyMembIncome=?,BankManagRemarks=?,TotalYrlyFamilyIncome=?,BcRecomendation=?,BcRemarks=?,NewSubkId=?,Appl1Image=?,PermHusFathName=?,PermRelType=?,PermTelephone=?,CommHusFathName=?,CommRelationType=?,CommHouseNo=?,CommStreetNo=?,CommLandMark=?,CommVillCity=?,CommDistrict=?,CommState=?,CommPinCode=?,CommTelephone=?,AreaVillageCode=?,AreaBlockCode=?,AreaDistCode=?,AreaStateCode=?,FhgType=?,FhgName=?,OperationMode=?,Sex=?,PanGirNo=?,DobDate=?,AnnualTurnover=?,Category=?,Qualification=?,eStatement=?,HouseLoan=?,ChequeBook=?,VehicleLoan=?,MobileBanking=?,MutualFund=?,InternetBanking=?,LifeInsurance=?,CreditCard=?,Pension=?,AddOnOthers=?,CrossSellOthers=?,AtmRequest=?,SmsAlert=?,EmailId=?,IdProofType=?,AddressProofType=?,IntroducerTitle=?,IntroducerName=?,IntroducerCustId=?,IntroducerAccNo=?,IntroducerKnownYear=?,NomineeAccNature=?,NomineeAge=?,NomineeAccNo=?,NomineeDob=?,NomineeAdDetails=?,NomineeGaurdianName=?,NomineeName=?,NomineeAddress=?,NomineeGuardianAge=?,NomineeRelation=?,NomineeGuardianAdd=?,MinorNomiGuarTitle=?,MinorNomiGuarName=?,MinorNomiGuarAge=?,MinorNomiGuarRelType=?,MinorNomiGuarRelCode=?,NomineeCity=?,Witness1Name=?,Witness2Name=?,Witness1Add=?,Witness2Add=?,Witness1Place=?,Witness2Place=?,Witness1Telephone=?,Witness2Telephone=?,Appl2Name=?,Appl2Pincode=?,Appl2FhgName=?,Appl2Telephone=?,Appl2Careof=?,Appl2Mobile=?,Appl2HouseNo=?,Appl2Sex=?,Appl2StreetNo=?,Appl2Dob=?,Appl2Landmark=?,Appl2Occupation=?,Appl2VillCity=?,Appl2Category=?,Appl2District=?,Appl2IdProof=?,Appl2State=?,Appl2AddProof=?,RightThumb=?,RightIndex=?,RightMiddle=?,RightRing=?,RightSmall=?,LeftThumb=?,LeftIndex=?,LeftMiddle=?,LeftRing=?,LeftSmall=?,CustPin=?,ConfirmCustPin=?,FamilyMemb1Name=?,FamilyMemb1Relation=?,FamilyMemb1Sex=?,FamilyMemb1Age=?,FamilyMemb1Occup=?,FamilyMemb1Qualification=?,FamilyMemb2Name=?,FamilyMemb2Relation=?,FamilyMemb2Sex=?,FamilyMemb2Age=?,FamilyMemb2Occup=?,FamilyMemb2Qualification=?,FamilyMemb3Name=?,FamilyMemb3Relation=?,FamilyMemb3Sex=?,FamilyMemb3Age=?,FamilyMemb3Occup=?,FamilyMemb3Qualification=?,LoanAmountDue=?,LiveStock=?,AgrlImpl=?,Activity=?,AssetVehicle=?,LoanReuired=?,AssetAnyOther=?,LoanAccNomineeName=?,LoanSource=?,LoanAccNomineeRelation=?,LoanPurpose=?,LoanAccNomineeAge=?,AmountBorrowed=?,LoanAccNomineeResident=?,IsFPCaptured=?,SolId=?,RunningSince=?,YearsOfExperience=?,Gender=?,InstallmentAmt=?,SubSectorCode=?,ActivityCode=?,IndustryTypeCode=?,TempAppLastUpdate=?,Education=?,PermSubDistrict=?,CommSubDistrict=?,PermVillage=?,CommVillage=?,Cibil=?,product_code=?,CibilId=?,SubkLoanPurpose=?,HouseLoc_Latitude=?,HouseLoc_Longitude=?,BusinessLoc_Latitude=?,BusinessLoc_Longitude=?,"
                    + "Ekyc_AuthCode=?,Ekyc_createdDatetime=?,Ekyc_ApplicantPhoto=?  where TempApplicationId=?";
               
            pst = con.prepareStatement(query);
                
            pst.setString(1, "");//commented by Suresh on 22-03-17
            pst.setString(2, "");//commented by Suresh on 22-03-17
            pst.setString(3, "");//commented by Suresh on 22-03-17
            pst.setString(4, "");//commented by Suresh on 22-03-17
            pst.setString(5, "");//commented by Suresh on 22-03-17
            pst.setString(6, "");//commented by Suresh on 22-03-17
            pst.setString(7, "");//commented by Suresh on 22-03-17
            pst.setString(8, "");//commented by Suresh on 22-03-17
            pst.setString(9, "");//commented by Suresh on 22-03-17
            pst.setString(10, "");//commented by Suresh on 22-03-17
            pst.setString(11, "");//commented by Suresh on 22-03-17
            pst.setString(12, "");//commented by Suresh on 22-03-17
            pst.setString(13, "");//commented by Suresh on 22-03-17
            pst.setString(14, "");//commented by Suresh on 22-03-17
            pst.setString(15, loanForm.getDbAction());
            pst.setString(16, loanForm.getApplicationNo());
            pst.setString(17, loanForm.getGroupId());
            pst.setString(18, loanForm.getGroupName());
            pst.setString(19, loanForm.getCustInfo());
            pst.setString(20, loanForm.getNewCust());
            pst.setString(21, loanForm.getSubkId());
            pst.setString(22, loanForm.getSbAccNo());
            pst.setString(23, loanForm.getCustId());
            pst.setString(24, loanForm.getBcoMobile());
            pst.setString(25, loanForm.getBcoPin());
            pst.setString(26, loanForm.getSavingACInfo());
            pst.setString(27, loanForm.getBcoId());
            pst.setString(28, loanForm.getBcoName());
            pst.setString(29, loanForm.getCustTitle());
            pst.setString(30, loanForm.getCustTitleCode());
            pst.setString(31, loanForm.getAppl1Name());
            pst.setString(32, loanForm.getCustTypeCode());
            pst.setString(33, loanForm.getFamilyExp());
            pst.setString(34, loanForm.getJlgGroupName());
            pst.setString(35, loanForm.getJlgLeader());
            pst.setString(36, "");
            pst.setString(37, "");//commented by Suresh on 22-03-17
            pst.setString(38, "");
            pst.setString(39, loanForm.getPermHouseNo());
            pst.setString(40, "");
            pst.setString(41, loanForm.getPermStreetNo());
            pst.setString(42, "");
            pst.setString(43, loanForm.getPermLandMark());
            pst.setString(44, "");
            pst.setString(45, loanForm.getPermVillCity());
            pst.setString(46, "");
            pst.setString(47, loanForm.getPermDistrict());
            pst.setString(48, "");
            pst.setString(49, loanForm.getPermState());
            pst.setString(50, loanForm.getBlockCode());
            pst.setString(51, "");
            pst.setString(52, loanForm.getPermPinCode());
            pst.setString(53, loanForm.getApplicantAddress());
            pst.setString(54, loanForm.getNomineeDetails());
            pst.setString(55, loanForm.getSrcOfIncomeCode());
            pst.setString(56, "");
            pst.setString(57, "");
            pst.setString(58, loanForm.getMaritalStatutCode());
            pst.setString(59, loanForm.getGlSubheadCode());
            pst.setString(60, loanForm.getConstitutionCode());
            pst.setString(61, loanForm.getCasteCode());
            pst.setString(62, loanForm.getCommunityCode());
            pst.setString(63, loanForm.getSchemeCode());
            pst.setString(64, loanForm.getIntroducerStatusCode());
            pst.setString(65, loanForm.getAppl1Address());
            pst.setString(66, "");
            pst.setString(67, loanForm.getTelephone());
            pst.setString(68, "");
            pst.setString(69, loanForm.getMobileNo());
            pst.setString(70, "");
            pst.setString(71, loanForm.getYrlySurplus());
            pst.setString(72, loanForm.getIdProof());
            pst.setString(73, loanForm.getIdProofImage());
            pst.setString(74, "");
            pst.setString(75, loanForm.getAddressProof());
            pst.setString(76, loanForm.getAddressProofImage());
            pst.setString(77, loanForm.getLoanAmount());
            pst.setString(78, loanForm.getPmsbyPmjjbyCovrg());
            pst.setString(79, loanForm.getApproachFor());
            pst.setString(80, loanForm.getPmsbyPmjjbyValidity());
            pst.setString(81, loanForm.getPresentFinancer());
            pst.setString(82, loanForm.getAppl1Occupation());
            pst.setString(83, loanForm.getRepayPeriod());
            pst.setString(84, loanForm.getApprxyrlyApp1Income());
            pst.setString(85, loanForm.getWeeklyInstalment());
            pst.setString(86, loanForm.getFamilyMembsOccupation());
            pst.setString(87, loanForm.getBankMitraRemarks());
            pst.setString(88, "");//commented by Suresh on 22-03-17
            pst.setString(89, loanForm.getBankManagRemarks());
            pst.setString(90, "");//commented by Suresh on 22-03-17
            pst.setString(91, loanForm.getBcRecomendation());
            pst.setString(92, loanForm.getBcRemarks());
            pst.setString(93, loanForm.getNewSubkId());
            pst.setString(94, loanForm.getAppl1Image());
            pst.setString(95, loanForm.getPermHusFathName());
            pst.setString(96, loanForm.getPermRelType());
            pst.setString(97, loanForm.getPermTelephone());
            pst.setString(98, loanForm.getCommHusFathName());
            pst.setString(99, loanForm.getCommRelationType());
            pst.setString(100, loanForm.getCommHouseNo());
            pst.setString(101, loanForm.getCommStreetNo());
            pst.setString(102, loanForm.getCommLandMark());
            pst.setString(103, loanForm.getCommVillCity());
            pst.setString(104, loanForm.getCommDistrict());
            pst.setString(105, loanForm.getCommState());
            pst.setString(106, loanForm.getCommPinCode());
            pst.setString(107, loanForm.getCommTelephone());
            pst.setString(108, loanForm.getAreaVillageCode());
            pst.setString(109, loanForm.getAreaBlockCode());
            pst.setString(110, loanForm.getAreaDistCode());
            pst.setString(111, loanForm.getAreaStateCode());
            pst.setString(112, loanForm.getFhgType());
            pst.setString(113, loanForm.getFhgName());
            pst.setString(114, loanForm.getOperationMode());
            pst.setString(115, loanForm.getSex());
            pst.setString(116, loanForm.getPanGirNo());
            pst.setString(117, loanForm.getDobDate());
            pst.setString(118, "");//commented by Suresh on 22-03-17
            pst.setString(119, loanForm.getCategory());
            pst.setString(120, loanForm.getQualification());
            pst.setString(121, loanForm.geteStatement());
            pst.setString(122, loanForm.getHouseLoan());
            pst.setString(123, loanForm.getChequeBook());
            pst.setString(124, loanForm.getVehicleLoan());
            pst.setString(125, loanForm.getMobileBanking());
            pst.setString(126, loanForm.getMutualFund());
            pst.setString(127, loanForm.getInternetBanking());
            pst.setString(128, loanForm.getLifeInsurance());
            pst.setString(129, loanForm.getCreditCard());
            pst.setString(130, loanForm.getPension());
            pst.setString(131, loanForm.getAddOnOthers());
            pst.setString(132, loanForm.getCrossSellOthers());
            pst.setString(133, loanForm.getAtmRequest());
            pst.setString(134, loanForm.getSmsAlert());
            pst.setString(135, loanForm.getEmailId());
            pst.setString(136, loanForm.getIdProofType());
            pst.setString(137, loanForm.getAddressProofType());
            pst.setString(138, loanForm.getIntroducerTitle());
            pst.setString(139, loanForm.getIntroducerName());
            pst.setString(140, loanForm.getIntroducerCustId());
            pst.setString(141, loanForm.getIntroducerAccNo());
            pst.setString(142, loanForm.getIntroducerKnownYear());
            pst.setString(143, loanForm.getNomineeAccNature());
            pst.setString(144, loanForm.getNomineeAge());
            pst.setString(145, loanForm.getNomineeAccNo());
            pst.setString(146, loanForm.getNomineeDob());
            pst.setString(147, loanForm.getNomineeAdDetails());
            pst.setString(148, loanForm.getNomineeGaurdianName());
            pst.setString(149, loanForm.getNomineeName());
            pst.setString(150, loanForm.getNomineeAddress());
            pst.setString(151, loanForm.getNomineeGuardianAge());
            pst.setString(152, loanForm.getNomineeRelation());
            pst.setString(153, loanForm.getNomineeGuardianAdd());
            pst.setString(154, loanForm.getMinorNomiGuarTitle());
            pst.setString(155, loanForm.getMinorNomiGuarName());
            pst.setString(156, loanForm.getMinorNomiGuarAge());
            pst.setString(157, loanForm.getMinorNomiGuarRelType());
            pst.setString(158, loanForm.getMinorNomiGuarRelCode());
            pst.setString(159, loanForm.getNomineeCity());
            pst.setString(160, loanForm.getWitness1Name());
            pst.setString(161, loanForm.getWitness2Name());
            pst.setString(162, loanForm.getWitness1Add());
            pst.setString(163, loanForm.getWitness2Add());
            pst.setString(164, loanForm.getWitness1Place());
            pst.setString(165, loanForm.getWitness2Place());
            pst.setString(166, loanForm.getWitness1Telephone());
            pst.setString(167, loanForm.getWitness2Telephone());
            pst.setString(168, loanForm.getAppl2Name());
            pst.setString(169, loanForm.getAppl2Pincode());
            pst.setString(170, loanForm.getAppl2FhgName());
            pst.setString(171, loanForm.getAppl2Telephone());
            pst.setString(172, loanForm.getAppl2Careof());
            pst.setString(173, loanForm.getAppl2Mobile());
            pst.setString(174, loanForm.getAppl2HouseNo());
            pst.setString(175, loanForm.getAppl2Sex());
            pst.setString(176, loanForm.getAppl2StreetNo());
            pst.setString(177, loanForm.getAppl2Dob());
            pst.setString(178, loanForm.getAppl2Landmark());
            pst.setString(179, loanForm.getAppl2Occupation());
            pst.setString(180, loanForm.getAppl2VillCity());
            pst.setString(181, loanForm.getAppl2Category());
            pst.setString(182, loanForm.getAppl2District());
            pst.setString(183, loanForm.getAppl2IdProof());
            pst.setString(184, loanForm.getAppl2State());
            pst.setString(185, loanForm.getAppl2AddProof());
            pst.setString(186, loanForm.getRightThumb());
            pst.setString(187, loanForm.getRightIndex());
            pst.setString(188, loanForm.getRightMiddle());
            pst.setString(189, loanForm.getRightRing());
            pst.setString(190, loanForm.getRightSmall());
            pst.setString(191, loanForm.getLeftThumb());
            pst.setString(192, loanForm.getLeftIndex());
            pst.setString(193, loanForm.getLeftMiddle());
            pst.setString(194, loanForm.getLeftRing());
            pst.setString(195, loanForm.getLeftSmall());
            pst.setString(196, loanForm.getCustPin());
            pst.setString(197, loanForm.getConfirmCustPin());
            pst.setString(198, loanForm.getFamilyMemb1Name());
            pst.setString(199, loanForm.getFamilyMemb1Relation());
            pst.setString(200, loanForm.getFamilyMemb1Sex());
            pst.setString(201, loanForm.getFamilyMemb1Age());
            pst.setString(202, loanForm.getFamilyMemb1Occup());
            pst.setString(203, loanForm.getFamilyMemb1Qualification());
            pst.setString(204, loanForm.getFamilyMemb2Name());
            pst.setString(205, loanForm.getFamilyMemb2Relation());
            pst.setString(206, loanForm.getFamilyMemb2Sex());
            pst.setString(207, loanForm.getFamilyMemb2Age());
            pst.setString(208, loanForm.getFamilyMemb2Occup());
            pst.setString(209, loanForm.getFamilyMemb2Qualification());
            pst.setString(210, loanForm.getFamilyMemb3Name());
            pst.setString(211, loanForm.getFamilyMemb3Relation());
            pst.setString(212, loanForm.getFamilyMemb3Sex());
            pst.setString(213, loanForm.getFamilyMemb3Age());
            pst.setString(214, loanForm.getFamilyMemb3Occup());
            pst.setString(215, loanForm.getFamilyMemb3Qualification());
            pst.setString(216, loanForm.getLoanAmountDue());
            pst.setString(217, loanForm.getLiveStock());
            pst.setString(218, loanForm.getAgrlImpl());
            pst.setString(219, loanForm.getActivity());
            pst.setString(220, loanForm.getAssetVehicle());
            pst.setString(221, loanForm.getLoanReuired());
            pst.setString(222, loanForm.getAssetAnyOther());
            pst.setString(223, loanForm.getLoanAccNomineeName());
            pst.setString(224, loanForm.getLoanSource());
            pst.setString(225, loanForm.getLoanAccNomineeRelation());
            pst.setString(226, loanForm.getLoanPurpose());
            pst.setString(227, loanForm.getLoanAccNomineeAge());
            pst.setString(228, loanForm.getAmountBorrowed());
            pst.setString(229, loanForm.getLoanAccNomineeResident());
            pst.setString(230, loanForm.getIsFPCaptured());
            pst.setString(231, "");//commented by Suresh on 22-03-17
            //System.out.println("loanForm.getRunningSince()="+loanForm.getRunningSince());
            //System.out.println("loanForm.getYearsofExp()="+loanForm.getYearsofExp());
            pst.setString(232, loanForm.getRunningSince());
            pst.setString(233, loanForm.getYearsofExp());
            pst.setString(234, loanForm.getSexofApplicant());
            pst.setString(235, loanForm.getIntRate());
            pst.setString(236, loanForm.getSubSectorCode());
            pst.setString(237, loanForm.getActivityCode());
            pst.setString(238, loanForm.getIndustryTypeCode());
            SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh:mm aaa");
            pst.setString(239, sdf.format(new Date()));
            pst.setString(240, loanForm.getEducation());
            pst.setString(241, loanForm.getPermSubDistrict());
            pst.setString(242, loanForm.getCommSubDistrict());
            pst.setString(243, loanForm.getPermVillage());
            pst.setString(244, loanForm.getCommVillage());
            pst.setInt(245, Integer.parseInt(loanForm.getCibilScore()));
            pst.setString(246, loanForm.getProductCode());
            pst.setString(247, loanForm.getCibilId());
            pst.setString(248, loanForm.getSubkLoanPurpose());
            System.out.println("HouseLoc_Latitude....  "+loanForm.getHouseLoc_Latitude());
            pst.setString(249, loanForm.getHouseLoc_Latitude());
            pst.setString(250, loanForm.getHouseLoc_Longitude());
            pst.setString(251, loanForm.getBusinessLoc_Latitude());
            pst.setString(252, loanForm.getBusinessLoc_Longitude());
            pst.setString(253, loanForm.getEkyc_AuthCode());
            pst.setString(254, loanForm.getEkyc_createdDatetime());
            pst.setString(255, loanForm.getEkyc_ApplicantPhoto());
            pst.setString(256, loanForm.getTempApplicationNo());
            System.out.println("update query="+query);
            logger.info("query data:"+pst);
            int updCount = pst.executeUpdate();
            if (updCount > 0) {
                return true;
            } else {
                logger.info("Application not Saved");
                return false;
            }
        } catch (Exception ex) {
            logger.error("ERROR: ", ex);
            reason = ex.getMessage();
            return false;
        }
    }
    
    public UBITempLoanOriginationResponse getDraftApplicationDetails(String tempApplicationId) {
        try {
            String query = "select * from Loanorigination where TempApplicationId=?";

            pst = con.prepareStatement(query);
            pst.setInt(1, Integer.parseInt(tempApplicationId));
            rest = pst.executeQuery();
            UBITempLoanOriginationResponse form = null;
            while (rest.next()) {
                form = new UBITempLoanOriginationResponse();

                //form.setApplicationId(rest.getString("ApplicationId"));//commented by Suresh on 22-03-17
                //form.setBcVerificationStatus(rest.getString("BcVerificationStatus"));//commented by Suresh on 22-03-17
                //form.setBcUpdatedDatetime(rest.getString("BcUpdatedDatetime"));//commented by Suresh on 22-03-17
                //form.setFxVerificationStatus(rest.getString("FxVerificationStatus"));//commented by Suresh on 22-03-17
                //form.setFxRemarks(rest.getString("FxRemarks"));//commented by Suresh on 22-03-17
                //form.setFxUpdatedDatetime(rest.getString("FxUpdatedDatetime"));//commented by Suresh on 22-03-17
                //form.setTeVerificationStatus(rest.getString("TeVerificationStatus"));//commented by Suresh on 22-03-17
                //form.setTeRemarks(rest.getString("TeRemarks"));//commented by Suresh on 22-03-17
                //form.setTeUpdatedDatetime(rest.getString("TeUpdatedDatetime"));//commented by Suresh on 22-03-17
                //form.setUhVerificationStatus(rest.getString("UhVerificationStatus"));//commented by Suresh on 22-03-17
                //form.setUhRemarks(rest.getString("UhRemarks"));//commented by Suresh on 22-03-17
                //form.setUhUpdatedDatetime(rest.getString("UhUpdatedDatetime"));//commented by Suresh on 22-03-17
                //form.setBankVerificationStatus(rest.getString("BankVerificationStatus"));//commented by Suresh on 22-03-17
                //form.setBankRemarks(rest.getString("BankRemarks"));//commented by Suresh on 22-03-17
                //form.setBankUpdatedDatetime(rest.getString("BankUpdatedDatetime"));//commented by Suresh on 22-03-17
                form.setDbAction(rest.getString("DbAction"));
                form.setApplicationNo(rest.getString("ApplicationNo"));
                form.setProductCode(rest.getString("product_code"));
                form.setTempApplicationNo(rest.getString("TempApplicationId"));
                form.setHouseLoc_Latitude(rest.getString("HouseLoc_Latitude"));
                form.setHouseLoc_Longitude(rest.getString("HouseLoc_Longitude"));
                form.setBusinessLoc_Latitude(rest.getString("BusinessLoc_Latitude"));
                form.setBusinessLoc_Longitude(rest.getString("BusinessLoc_Longitude"));
                form.setGroupId(rest.getString("GroupId"));
                form.setGroupName(rest.getString("GroupName"));
                form.setCustInfo(rest.getString("CustInfo"));
                form.setNewCust(rest.getString("NewCust"));
                form.setSubkId(rest.getString("SubkId"));
                form.setSbAccNo(rest.getString("SbAccNo"));
                form.setCustId(rest.getString("CustId"));
                form.setBcoMobile(rest.getString("BcoMobile"));
                form.setBcoPin(rest.getString("BcoPin"));
                form.setSavingACInfo(rest.getString("SavingACInfo"));
                form.setBcoId(rest.getString("BcoId"));
                form.setBcoName(rest.getString("BcoName"));
                form.setCustTitle(rest.getString("CustTitle"));
                form.setCustTitleCode(rest.getString("CustTitleCode"));
                form.setAppl1Name(rest.getString("Appl1Name"));
                form.setCibilScore(rest.getString("Cibil"));
                form.setCibilId(rest.getString("CibilId"));
                form.setCustTypeCode(rest.getString("CustTypeCode"));
                form.setFamilyExp(rest.getString("FamilyExp"));
//                form.setTotalyrlyfamExp(rest.getString("FamilyExp"));
                form.setJlgGroupName(rest.getString("JlgGroupName"));
                form.setJlgLeader(rest.getString("JlgLeader"));
//                form.setFamilySust(rest.getString("FamilySust"));
                //form.setAppl1Careof(rest.getString("Appl1Careof"));//commented by Suresh on 22-03-17
//                form.setMobileChrgs(rest.getString("MobileChrgs"));
                form.setPermHouseNo(rest.getString("PermHouseNo"));
//                form.setInternetChrgs(rest.getString("InternetChrgs"));
                form.setPermStreetNo(rest.getString("PermStreetNo"));
//                form.setTelevChrgs(rest.getString("TelevChrgs"));
                form.setPermLandMark(rest.getString("PermLandMark"));
//                form.setFuelChrgs(rest.getString("FuelChrgs"));
                form.setPermVillCity(rest.getString("PermVillCity"));
//                form.setElectrBill(rest.getString("ElectrBill"));
                form.setPermDistrict(rest.getString("PermDistrict"));
//                form.setStudyExp(rest.getString("StudyExp"));
                form.setPermState(rest.getString("PermState"));
                form.setBlockCode(rest.getString("BlockCode"));
//                form.setInsurancePrem(rest.getString("InsurancePrem"));
                form.setPermPinCode(rest.getString("PermPinCode"));
                form.setApplicantAddress(rest.getString("ApplicantAddress"));
                form.setNomineeDetails(rest.getString("NomineeDetails"));
                form.setSrcOfIncomeCode(rest.getString("SrcOfIncomeCode"));
//                form.setNetworthCode(rest.getString("NetworthCode"));
//                form.setAnnualTurnoverCode(rest.getString("AnnualTurnoverCode"));
                form.setMaritalStatutCode(rest.getString("MaritalStatutCode"));
                form.setGlSubheadCode(rest.getString("GlSubheadCode"));
                form.setConstitutionCode(rest.getString("ConstitutionCode"));
                form.setCasteCode(rest.getString("CasteCode"));
                form.setCommunityCode(rest.getString("CommunityCode"));
                form.setSchemeCode(rest.getString("SchemeCode"));
                form.setIntroducerStatusCode(rest.getString("IntroducerStatusCode"));
                form.setAppl1Address(rest.getString("Appl1Address"));
//                form.setPanchTax(rest.getString("PanchTax"));
                form.setTelephone(rest.getString("Telephone"));
//                form.setMiscExp(rest.getString("MiscExp"));
                form.setMobileNo(rest.getString("MobileNo"));
//                form.setTotalyrlyfamExp(rest.getString("TotalyrlyfamExp"));
                form.setYrlySurplus(rest.getString("YrlySurplus"));
                form.setIdProof(rest.getString("IdProof"));
                form.setIdProofImage(rest.getString("IdProofImage"));
//                form.setAvgWeeklySurplus(rest.getString("AvgWeeklySurplus"));
                form.setAddressProof(rest.getString("AddressProof"));
                form.setAddressProofImage(rest.getString("AddressProofImage"));
                form.setLoanAmount(rest.getString("LoanAmount"));
                form.setPmsbyPmjjbyCovrg(rest.getString("PmsbyPmjjbyCovrg"));
                form.setApproachFor(rest.getString("ApproachFor"));
                form.setPmsbyPmjjbyValidity(rest.getString("PmsbyPmjjbyValidity"));
                form.setPresentFinancer(rest.getString("PresentFinancer"));
                form.setAppl1Occupation(rest.getString("Appl1Occupation"));
                form.setRepayPeriod(rest.getString("RepayPeriod"));
                form.setApprxyrlyApp1Income(rest.getString("ApprxyrlyApp1Income"));
                form.setWeeklyInstalment(rest.getString("WeeklyInstalment"));
                form.setFamilyMembsOccupation(rest.getString("FamilyMembsOccupation"));
                form.setBankMitraRemarks(rest.getString("BankMitraRemarks"));
                //form.setYrlyOthFamilyMembIncome(rest.getString("YrlyOthFamilyMembIncome"));//commented by Suresh on 22-03-17
                form.setBankManagRemarks(rest.getString("BankManagRemarks"));
                //form.setTotalYrlyFamilyIncome(rest.getString("TotalYrlyFamilyIncome"));//commented by Suresh on 22-03-17
                form.setBcRecomendation(rest.getString("BcRecomendation"));
                form.setBcRemarks(rest.getString("BcRemarks"));
                form.setNewSubkId(rest.getString("NewSubkId"));
                form.setAppl1Image(rest.getString("Appl1Image"));
                form.setPermHusFathName(rest.getString("PermHusFathName"));
                form.setPermRelType(rest.getString("PermRelType"));
                form.setPermTelephone(rest.getString("PermTelephone"));
                form.setCommHusFathName(rest.getString("CommHusFathName"));
                form.setCommRelationType(rest.getString("CommRelationType"));
                form.setCommHouseNo(rest.getString("CommHouseNo"));
                form.setCommStreetNo(rest.getString("CommStreetNo"));
                form.setCommLandMark(rest.getString("CommLandMark"));
                form.setCommVillCity(rest.getString("CommVillCity"));
                form.setCommDistrict(rest.getString("CommDistrict"));
                form.setCommState(rest.getString("CommState"));
                form.setCommPinCode(rest.getString("CommPinCode"));
                form.setCommTelephone(rest.getString("CommTelephone"));
                form.setAreaVillageCode(rest.getString("AreaVillageCode"));
                form.setAreaBlockCode(rest.getString("AreaBlockCode"));
                form.setAreaDistCode(rest.getString("AreaDistCode"));
                form.setAreaStateCode(rest.getString("AreaStateCode"));
                form.setFhgType(rest.getString("FhgType"));
                form.setFhgName(rest.getString("FhgName"));
                form.setOperationMode(rest.getString("OperationMode"));
                form.setSex(rest.getString("Sex"));
                form.setPanGirNo(rest.getString("PanGirNo"));
                form.setDobDate(rest.getString("DobDate"));
                //form.setAnnualTurnover(rest.getString("AnnualTurnover"));//commented by Suresh on 22-03-17
                form.setCategory(rest.getString("Category"));
                form.setQualification(rest.getString("Qualification"));
                form.seteStatement(rest.getString("EStatement"));
                form.setHouseLoan(rest.getString("HouseLoan"));
                form.setChequeBook(rest.getString("ChequeBook"));
                form.setVehicleLoan(rest.getString("VehicleLoan"));
                form.setMobileBanking(rest.getString("MobileBanking"));
                form.setMutualFund(rest.getString("MutualFund"));
                form.setInternetBanking(rest.getString("InternetBanking"));
                form.setLifeInsurance(rest.getString("LifeInsurance"));
                form.setCreditCard(rest.getString("CreditCard"));
                form.setPension(rest.getString("Pension"));
                form.setAddOnOthers(rest.getString("AddOnOthers"));
                form.setCrossSellOthers(rest.getString("CrossSellOthers"));
                form.setAtmRequest(rest.getString("AtmRequest"));
                form.setSmsAlert(rest.getString("SmsAlert"));
                form.setEmailId(rest.getString("EmailId"));
                form.setIdProofType(rest.getString("IdProofType"));
                form.setAddressProofType(rest.getString("AddressProofType"));
                form.setIntroducerTitle(rest.getString("IntroducerTitle"));
                form.setIntroducerName(rest.getString("IntroducerName"));
                form.setIntroducerCustId(rest.getString("IntroducerCustId"));
                form.setIntroducerAccNo(rest.getString("IntroducerAccNo"));
                form.setIntroducerKnownYear(rest.getString("IntroducerKnownYear"));
                form.setNomineeAccNature(rest.getString("NomineeAccNature"));
                form.setNomineeAge(rest.getString("NomineeAge"));
                form.setNomineeAccNo(rest.getString("NomineeAccNo"));
                form.setNomineeDob(rest.getString("NomineeDob"));
                form.setNomineeAdDetails(rest.getString("NomineeAdDetails"));
                form.setNomineeGaurdianName(rest.getString("NomineeGaurdianName"));
                form.setNomineeName(rest.getString("NomineeName"));
                form.setNomineeAddress(rest.getString("NomineeAddress"));
                form.setNomineeGuardianAge(rest.getString("NomineeGuardianAge"));
                form.setNomineeRelation(rest.getString("NomineeRelation"));
                form.setNomineeGuardianAdd(rest.getString("NomineeGuardianAdd"));
                form.setMinorNomiGuarTitle(rest.getString("MinorNomiGuarTitle"));
                form.setMinorNomiGuarName(rest.getString("MinorNomiGuarName"));
                form.setMinorNomiGuarAge(rest.getString("MinorNomiGuarAge"));
                form.setMinorNomiGuarRelType(rest.getString("MinorNomiGuarRelType"));
                form.setMinorNomiGuarRelCode(rest.getString("MinorNomiGuarRelCode"));
                form.setNomineeCity(rest.getString("NomineeCity"));
                form.setWitness1Name(rest.getString("Witness1Name"));
                form.setWitness2Name(rest.getString("Witness2Name"));
                form.setWitness1Add(rest.getString("Witness1Add"));
                form.setWitness2Add(rest.getString("Witness2Add"));
                form.setWitness1Place(rest.getString("Witness1Place"));
                form.setWitness2Place(rest.getString("Witness2Place"));
                form.setWitness1Telephone(rest.getString("Witness1Telephone"));
                form.setWitness2Telephone(rest.getString("Witness2Telephone"));
                form.setAppl2Name(rest.getString("Appl2Name"));
                form.setAppl2Pincode(rest.getString("Appl2Pincode"));
                form.setAppl2FhgName(rest.getString("Appl2FhgName"));
                form.setAppl2Telephone(rest.getString("Appl2Telephone"));
                form.setAppl2Careof(rest.getString("Appl2Careof"));
                form.setAppl2Mobile(rest.getString("Appl2Mobile"));
                form.setAppl2HouseNo(rest.getString("Appl2HouseNo"));
                form.setAppl2Sex(rest.getString("Appl2Sex"));
                form.setAppl2StreetNo(rest.getString("Appl2StreetNo"));
                form.setAppl2Dob(rest.getString("Appl2Dob"));
                form.setAppl2Landmark(rest.getString("Appl2Landmark"));
                form.setAppl2Occupation(rest.getString("Appl2Occupation"));
                form.setAppl2VillCity(rest.getString("Appl2VillCity"));
                form.setAppl2Category(rest.getString("Appl2Category"));
                form.setAppl2District(rest.getString("Appl2District"));
                form.setAppl2IdProof(rest.getString("Appl2IdProof"));
                form.setAppl2State(rest.getString("Appl2State"));
                form.setAppl2AddProof(rest.getString("Appl2AddProof"));
                form.setRightThumb(rest.getString("RightThumb"));
                form.setRightIndex(rest.getString("RightIndex"));
                form.setRightMiddle(rest.getString("RightMiddle"));
                form.setRightRing(rest.getString("RightRing"));
                form.setRightSmall(rest.getString("RightSmall"));
                form.setLeftThumb(rest.getString("LeftThumb"));
                form.setLeftIndex(rest.getString("LeftIndex"));
                form.setLeftMiddle(rest.getString("LeftMiddle"));
                form.setLeftRing(rest.getString("LeftRing"));
                form.setLeftSmall(rest.getString("LeftSmall"));
                form.setCustPin(rest.getString("CustPin"));
                form.setConfirmCustPin(rest.getString("ConfirmCustPin"));
                form.setFamilyMemb1Name(rest.getString("FamilyMemb1Name"));
                form.setFamilyMemb1Relation(rest.getString("FamilyMemb1Relation"));
                form.setFamilyMemb1Sex(rest.getString("FamilyMemb1Sex"));
                form.setFamilyMemb1Age(rest.getString("FamilyMemb1Age"));
                form.setFamilyMemb1Occup(rest.getString("FamilyMemb1Occup"));
                form.setFamilyMemb1Qualification(rest.getString("FamilyMemb1Qualification"));
                form.setFamilyMemb2Name(rest.getString("FamilyMemb2Name"));
                form.setFamilyMemb2Relation(rest.getString("FamilyMemb2Relation"));
                form.setFamilyMemb2Sex(rest.getString("FamilyMemb2Sex"));
                form.setFamilyMemb2Age(rest.getString("FamilyMemb2Age"));
                form.setFamilyMemb2Occup(rest.getString("FamilyMemb2Occup"));
                form.setFamilyMemb2Qualification(rest.getString("FamilyMemb2Qualification"));
                form.setFamilyMemb3Name(rest.getString("FamilyMemb3Name"));
                form.setFamilyMemb3Relation(rest.getString("FamilyMemb3Relation"));
                form.setFamilyMemb3Sex(rest.getString("FamilyMemb3Sex"));
                form.setFamilyMemb3Age(rest.getString("FamilyMemb3Age"));
                form.setFamilyMemb3Occup(rest.getString("FamilyMemb3Occup"));
                form.setFamilyMemb3Qualification(rest.getString("FamilyMemb3Qualification"));
                form.setLoanAmountDue(rest.getString("LoanAmountDue"));
                form.setLiveStock(rest.getString("LiveStock"));
                form.setAgrlImpl(rest.getString("AgrlImpl"));
                form.setActivity(rest.getString("Activity"));
                form.setAssetVehicle(rest.getString("AssetVehicle"));
                form.setLoanReuired(rest.getString("LoanReuired"));
                form.setAssetAnyOther(rest.getString("AssetAnyOther"));
                form.setLoanAccNomineeName(rest.getString("LoanAccNomineeName"));
                form.setLoanSource(rest.getString("LoanSource"));
                form.setLoanAccNomineeRelation(rest.getString("LoanAccNomineeRelation"));
                form.setLoanPurpose(rest.getString("LoanPurpose"));
                form.setSubkLoanPurpose(rest.getString("SubkLoanPurpose"));
                form.setLoanAccNomineeAge(rest.getString("LoanAccNomineeAge"));
                form.setAmountBorrowed(rest.getString("AmountBorrowed"));
                form.setLoanAccNomineeResident(rest.getString("LoanAccNomineeResident"));
                form.setIsFPCaptured(rest.getString("IsFPCaptured"));
                //form.setSolId(rest.getString("SolId"));//commented by Suresh on 22-03-17

                form.setLoanAmountSanctioned(rest.getString("LoanAmountSactioned"));
                form.setNoOfInstalments(rest.getString("NoOfInstalments"));
                //form.setInterestRate(rest.getString("InterestRate"));//commented by Suresh on 22-03-17
                form.setInstalmentAmount(rest.getString("InstalmentAmount"));
                form.setYearsofExp(rest.getString("YearsOfExperience"));
                form.setRunningSince(rest.getString("RunningSince"));
                form.setSexofApplicant(rest.getString("Gender"));
                form.setIntRate(rest.getString("InstallmentAmt"));
                form.setSubSectorCode(rest.getString("SubSectorCode"));
                form.setActivityCode(rest.getString("ActivityCode"));
                form.setIndustryTypeCode(rest.getString("IndustryTypeCode"));
                form.setEducation(rest.getString("Education"));
                form.setPermSubDistrict(rest.getString("PermSubDistrict"));
                form.setCommSubDistrict(rest.getString("CommSubDistrict"));
                form.setPermVillage(rest.getString("PermVillage"));
                form.setCommVillage(rest.getString("CommVillage"));
                form.setEkyc_AuthCode(rest.getString("Ekyc_AuthCode"));
                form.setEkyc_createdDatetime(rest.getString("Ekyc_createdDatetime"));
                form.setEkyc_ApplicantPhoto(rest.getString("Ekyc_ApplicantPhoto"));
            }
            return form;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    public String getDraftAllApplicationDetails(String bcoMobile){
        String drafts="";
        try{
            
        String query = "select TempApplicationId,Appl1Name,MobileNo,TempAppLastUpdate from LoanOrigination where BcoMobile=? and TempStatus='Partial'";
          
            pst = con.prepareStatement(query);
            pst.setString(1, bcoMobile);
            rest = pst.executeQuery();
            while (rest.next()){
                System.out.print("TempApplicationId="+rest.getInt("TempApplicationId")+",Appl1Name="+rest.getString("Appl1Name")+",MobileNo="+rest.getString("MobileNo"));
                drafts +=rest.getInt("TempApplicationId")+"|";
                drafts +=rest.getString("Appl1Name")+"|";
                drafts +=rest.getString("MobileNo")+"|";
                drafts +=rest.getString("TempAppLastUpdate")+"#";
                
            }
        }catch(Exception e){logger.error("Exception:" + e);}
        return drafts;
    }
    
    public boolean deleteDraftApplicationDetails(String tempApplicationId){
        try{
            if(tempApplicationId!=null){
                pst = con.prepareStatement("update LoanOrigination set TempStatus='Completed' where TempApplicationId=?");
                pst.setString(1,tempApplicationId);
                int updCount = pst.executeUpdate();
                if (updCount > 0) {
                    return true;
                } else {
                    logger.info("Application not Saved");
                    return false;
                }
            }else{
                logger.error("Error: Temp Application ID is null");
                return false;
            }
        }catch(Exception e){
            logger.error("Exception: while deleting temp id: " + e);
            return false;
        }
    }
    public void closeAllConnections() {
        logger.info("closing all the connections..");
        try{
        if (pst != null) {
            pst.close();
        }
        if (rest != null) {
            rest.close();
        }
        if (con != null) {
            con.close();
        }
        }catch(Exception e){
            logger.error("Error while closing connection. "+e.getMessage());
        }
        logger.info("all the connections closed.");
    }
    /**
     * @return the reason
     */
    public String getReason() {
        return reason;
    }
}
