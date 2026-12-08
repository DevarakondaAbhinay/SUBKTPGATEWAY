    /*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.core.UBILoanProductsSingleton;
import com.subk.form.LoanAccountOpenstatus;
import com.subk.form.LoanOrigination;
import com.subk.form.LoanOriginationForm;
import com.subk.util.UBILoanOriginationConstants;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanOriginationXMLGenerate extends XMLGenerate {

    Logger logger = Logger.getLogger(UBILoanOriginationXMLGenerate.class);

    public UBILoanOriginationXMLGenerate(String rootTag) {
        super(rootTag);
    }

    private String convertDatetime(String datetime) {
        if (datetime == null) {
            return null;
        }
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMddHHmmss");
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd-MM-yyyy");
        String s = "";
        try {
            s = sdf2.format(sdf1.parse(datetime));
        } catch (Exception e) {
        }
        return s;
    }

    public String response(List<LoanOriginationForm> formList) {

        String resp = "";

        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<Loans>";


        for (int i = 0; i < formList.size(); i++) {
            LoanOriginationForm form = formList.get(i);
            resp += form.getApplicationId() + "|";
            resp += convertDatetime(form.getCreatedDatetime()) + "|";
            resp += form.getApplicantName() + "|";
            resp += form.getCus_MobileNo() + "|";
            resp += form.getGuarantorName() + "|";
            resp += form.getfXVerificationStatus() + "|";
            resp += convertDatetime(form.getFxUpdatedDatetime()) + "|";
            resp += form.getfXAppraisalVerificationStatus() + "|";
            resp += convertDatetime(form.getFxAppraisalUpdatedDatetime()) + "|";
            resp += form.gettEVerificationStatus() + "|";
            resp += convertDatetime(form.gettEUpdatedDatetime()) + "|";
            resp += form.getuHVerificationStatus() + "|";
            resp += convertDatetime(form.getuHUpdatedDatetime()) + "|";
            resp += form.getBankVerificationStatus() + "|";
            resp += convertDatetime(form.getBankUpdatedDatetime()) + "|";
            resp += UBILoanProductsSingleton.getProductTypeMap().get(form.getProductCode()) + "|";
            resp += form.getSolID_CODE() + "|";
            resp += form.getCibilReportUpload()+ "#";
        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;

    }
    public String responseForBC(List<LoanOriginationForm> formList,String MIN_JLGMembers,String MAX_JLGMembers,String jlg) {

        String resp = "";

        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<MIN_JLGMembers>"+MIN_JLGMembers+"</MIN_JLGMembers>";
        resp += "<MAX_JLGMembers>"+MAX_JLGMembers+"</MAX_JLGMembers>";
        resp += "<MaxLoanAmountInJLG>"+jlg+"</MaxLoanAmountInJLG>";
        resp += "<Loans>";


        for (int i = 0; i < formList.size(); i++) {
            LoanOriginationForm form = formList.get(i);
            resp += form.getApplicationId() + "|";
            resp += convertDatetime(form.getCreatedDatetime()) + "|";
            resp += form.getApplicantName() + "|";
            resp += form.getCus_MobileNo() + "|";
            resp += form.getGuarantorName() + "|";
            resp += form.getfXVerificationStatus() + "|";
            resp += convertDatetime(form.getFxUpdatedDatetime()) + "|";
            resp += form.getfXAppraisalVerificationStatus() + "|";
            resp += convertDatetime(form.getFxAppraisalUpdatedDatetime()) + "|";
            resp += form.gettEVerificationStatus() + "|";
            resp += convertDatetime(form.gettEUpdatedDatetime()) + "|";
            resp += form.getuHVerificationStatus() + "|";
            resp += convertDatetime(form.getuHUpdatedDatetime()) + "|";
            resp += form.getBankVerificationStatus() + "|";
            resp += convertDatetime(form.getBankUpdatedDatetime()) + "|";
            resp += UBILoanProductsSingleton.getProductTypeMap().get(form.getProductCode()) + "#";
        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;

    }
    public String responseForGroupDetails(List<LoanOriginationForm> formList,HashMap<String,String> hashMap) {

        String resp = "";

        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<GroupName>"+hashMap.get("GroupName")+"</GroupName>";
        resp += "<GroupCreatedDatetime>"+hashMap.get("CreatedDatetime")+"</GroupCreatedDatetime>";
        resp += "<Loans>";


        for (int i = 0; i < formList.size(); i++) {
            LoanOriginationForm form = formList.get(i);
            resp += form.getApplicationId() + "|";
            resp += form.getApplicantName() + "|";
            resp += convertDatetime(form.getCreatedDatetime()) + "#";
        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;

    }
    public String responseForPendingForAppraisal(List<LoanOriginationForm> formList) {

        String resp = "";

        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<Loans>";


        for (int i = 0; i < formList.size(); i++) {
            LoanOriginationForm form = formList.get(i);
            resp += form.getApplicationId() + "|";
            resp += convertDatetime(form.getCreatedDatetime()) + "|";
            resp += form.getApplicantName() + "|";
            resp += form.getCus_MobileNo() + "|";
            resp += form.getVillage() + "|";
            resp += form.getfXVerificationStatus() + "|";
            resp += convertDatetime(form.getFxUpdatedDatetime()) + "|";
            resp += form.getfXAppraisalVerificationStatus() + "|";
            resp += convertDatetime(form.getFxAppraisalUpdatedDatetime()) + "|";
            resp += form.gettEVerificationStatus() + "|";
            resp += convertDatetime(form.gettEUpdatedDatetime()) + "|";
            resp += form.getuHVerificationStatus() + "|";
            resp += convertDatetime(form.getuHUpdatedDatetime()) + "|";
            resp += form.getBankVerificationStatus() + "|";
            resp += convertDatetime(form.getBankUpdatedDatetime()) + "|";
            resp += UBILoanProductsSingleton.getProductTypeMap().get(form.getProductCode()) + "|";
            
            resp += form.getLoanAmount()+ "|";
            resp += form.getEquatedWeeklyInstalment()+ "|";
            resp += form.getProposedRepaymentPeriodforTakeoverLoan()+ "|";
            resp += form.getGender()+ "|";
            resp += form.getiDProofValue()+ "|";
            resp += form.getAddressProofValue()+ "|";
            resp += form.getiDProof()+ "|";
            resp += form.getAddressProof()+ "|";
            resp += form.getAnnual_Income()+ "|";
            resp += form.getFamilyExpenditure()+ "|";
            resp += form.getCibilReportUpload()+ "#";
        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;

    }
    public String bmResponse(List<LoanOriginationForm> formList) {

        String resp = "";

        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<Loans>";


        for (int i = 0; i < formList.size(); i++) {
            LoanOriginationForm form = formList.get(i);

            resp += form.getApplicationId() + "|";
            resp += convertDatetime(form.getCreatedDatetime()) + "|";
            resp += form.getApplicantName() + "|";
            resp += form.getCus_MobileNo() + "|";
            resp += form.getVillage() + "|";
            resp += form.getLoanAmount() + "|";
            resp += form.getfXVerificationStatus() + "|";
            resp += convertDatetime(form.getFxUpdatedDatetime()) + "|";
            resp += form.gettEVerificationStatus() + "|";
            resp += convertDatetime(form.gettEUpdatedDatetime()) + "|";
            resp += form.getuHVerificationStatus() + "|";
            resp += convertDatetime(form.getuHUpdatedDatetime()) + "|";
            resp += form.getBankVerificationStatus() + "|";
            resp += convertDatetime(form.getBankUpdatedDatetime()) + "|";
            resp += form.getProposedRepaymentPeriodforTakeoverLoan() + "|";
            resp += form.getGender() + "#";


        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;

    }

    public String response2(List<LoanOriginationForm> formList) {
        String resp = "";

        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<Loans>";


        for (int i = 0; i < formList.size(); i++) {
            LoanOriginationForm form = formList.get(i);
            resp += form.getApplicationId() + "|";
            resp += convertDatetime(form.getCreatedDatetime()) + "|";
            resp += form.getApplicantName() + "|";
            resp += form.getCus_MobileNo() + "|";
            resp += form.getVillage() + "|";
            resp += form.getLoanAmount() + "|";
            resp += convertDatetime(form.getUpdatedDatetime()) + "|";
            resp += form.getFinalStatusBy() + "|";
            resp += form.getFinalRemarks() + "|";
            resp += UBILoanProductsSingleton.getProductTypeMap().get(form.getProductCode()) + "#";


        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;

    }
 public String response3(List<LoanOriginationForm> formList) {

        String resp = "";

        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<Loans>";


        for (int i = 0; i < formList.size(); i++) {
            LoanOriginationForm form = formList.get(i);
            resp += form.getApplicationId() + "|";
            resp += convertDatetime(form.getCreatedDatetime()) + "|";
            resp += form.getApplicantName() + "|";
            resp += form.getCus_MobileNo() + "|";
            resp += form.getVillage() + "|";
            resp += form.getLoanAmount() + "|";
             resp += form.getLoanAmountSanctioned() + "|";
            resp += convertDatetime(form.getUpdatedDatetime()) + "|";
//            resp += form.getFinalStatusBy() + "|";
//            resp += form.getFinalRemarks() + "|";
            resp += UBILoanProductsSingleton.getProductTypeMap().get(form.getProductCode()) + "|";
            resp += form.getSolID_CODE()+ "#";

        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;

    }
    
    private String formXml(LoanOriginationForm form) {
        logger.info("formXml Cus_Address: " + form.getCus_Address());
        logger.info("formXml Cus_MobileNo: " + form.getCus_MobileNo());
        logger.info("formXml Cus Gender: " + form.getGender());
        logger.info("formXml perm Dist: " + form.getPermSubDistrict());
        logger.info("formXml   perm vill: " + form.getPermVillage());
        String resp = "";

//        resp += "<" + UBILoanOriginationConstants.CUSTOMER_ID + ">" + form.getCustomer_ID() + "</" + UBILoanOriginationConstants.CUSTOMER_ID + ">";
        resp += "<" + UBILoanOriginationConstants.CUS_NAME + ">" + form.getCus_Name() + "</" + UBILoanOriginationConstants.CUS_NAME + ">";
        resp += "<" + UBILoanOriginationConstants.CUS_ADDRESS + ">" + form.getCus_Address() + "</" + UBILoanOriginationConstants.CUS_ADDRESS + ">";

        resp += "<" + UBILoanOriginationConstants.BANK_ASSOCIATED + ">" + form.getBank_Associated() + "</" + UBILoanOriginationConstants.BANK_ASSOCIATED + ">";
        resp += "<" + UBILoanOriginationConstants.CREATED_DATETIME + ">" + form.getCreated_DateTime() + "</" + UBILoanOriginationConstants.CREATED_DATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.UPDATED_DATETIME + ">" + form.getUpdated_DateTime() + "</" + UBILoanOriginationConstants.UPDATED_DATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.BCOID + ">" + form.getBcoID() + "</" + UBILoanOriginationConstants.BCOID + ">";
        resp += "<" + UBILoanOriginationConstants.STATE + ">" + form.getState() + "</" + UBILoanOriginationConstants.STATE + ">";
        resp += "<" + UBILoanOriginationConstants.DISTRICT + ">" + form.getDistrict() + "</" + UBILoanOriginationConstants.DISTRICT + ">";
        resp += "<" + UBILoanOriginationConstants.MANDAL + ">" + form.getMandal() + "</" + UBILoanOriginationConstants.MANDAL + ">";
        resp += "<" + UBILoanOriginationConstants.VILLAGE + ">" + form.getVillage() + "</" + UBILoanOriginationConstants.VILLAGE + ">";
        resp += "<" + UBILoanOriginationConstants.CITY + ">" + form.getCity() + "</" + UBILoanOriginationConstants.CITY + ">";
        resp += "<" + UBILoanOriginationConstants.PINCODE + ">" + form.getPincode() + "</" + UBILoanOriginationConstants.PINCODE + ">";
        resp += "<" + UBILoanOriginationConstants.GENDER + ">" + form.getGender() + "</" + UBILoanOriginationConstants.GENDER + ">";
        resp += "<" + UBILoanOriginationConstants.DOB + ">" + form.getdOB() + "</" + UBILoanOriginationConstants.DOB + ">";
        resp += "<" + UBILoanOriginationConstants.MARITAL_STATUS + ">" + form.getMarital_Status() + "</" + UBILoanOriginationConstants.MARITAL_STATUS + ">";
        resp += "<" + UBILoanOriginationConstants.EDUCATION + ">" + form.getEducation() + "</" + UBILoanOriginationConstants.EDUCATION + ">";
        resp += "<" + UBILoanOriginationConstants.CUSTOMER_OCCUPATION + ">" + form.getCustomer_Occupation() + "</" + UBILoanOriginationConstants.CUSTOMER_OCCUPATION + ">";
        resp += "<" + UBILoanOriginationConstants.APPLICANTYEARLYINCOME + ">" + form.getAnnual_Income() + "</" + UBILoanOriginationConstants.APPLICANTYEARLYINCOME + ">";
        resp += "<" + UBILoanOriginationConstants.SOURCE_OF_FUNDS + ">" + form.getSource_Of_Funds() + "</" + UBILoanOriginationConstants.SOURCE_OF_FUNDS + ">";
        resp += "<" + UBILoanOriginationConstants.CUSTOMER_CATEGORY + ">" + form.getCustomer_Category() + "</" + UBILoanOriginationConstants.CUSTOMER_CATEGORY + ">";
//        resp += "<" + UBILoanOriginationConstants.ANNUAL_INCOME + ">" + form.getAnnual_Income() + "</" + UBILoanOriginationConstants.ANNUAL_INCOME + ">";
        resp += "<" + UBILoanOriginationConstants.RESIDENTIAL_STATUS + ">" + form.getResidential_Status() + "</" + UBILoanOriginationConstants.RESIDENTIAL_STATUS + ">";
        resp += "<" + UBILoanOriginationConstants.ACCOUNT_NO + ">" + form.getAccount_No() + "</" + UBILoanOriginationConstants.ACCOUNT_NO + ">";
        resp += "<" + UBILoanOriginationConstants.PURPOSE_OF_OPENING_ACCOUNT + ">" + form.getPurpose_Of_Opening_Account() + "</" + UBILoanOriginationConstants.PURPOSE_OF_OPENING_ACCOUNT + ">";
        resp += "<" + UBILoanOriginationConstants.ACCOUNTOPERATIONTYPE + ">" + form.getAccountOperationType() + "</" + UBILoanOriginationConstants.ACCOUNTOPERATIONTYPE + ">";
        resp += "<" + UBILoanOriginationConstants.SUBK_STATUS + ">" + form.getSubk_status() + "</" + UBILoanOriginationConstants.SUBK_STATUS + ">";
        resp += "<" + UBILoanOriginationConstants.AUTH_TYPE + ">" + form.getAuth_Type() + "</" + UBILoanOriginationConstants.AUTH_TYPE + ">";
        resp += "<" + UBILoanOriginationConstants.IS_FP_CAPTURED + ">" + form.getIs_FP_Captured() + "</" + UBILoanOriginationConstants.IS_FP_CAPTURED + ">";
        resp += "<" + UBILoanOriginationConstants.CUS_MOBILENO + ">" + form.getCus_MobileNo() + "</" + UBILoanOriginationConstants.CUS_MOBILENO + ">";
        resp += "<" + UBILoanOriginationConstants.CUSTOMER_COMMUNITY + ">" + form.getCustomer_Community() + "</" + UBILoanOriginationConstants.CUSTOMER_COMMUNITY + ">";
        resp += "<" + UBILoanOriginationConstants.AGE + ">" + form.getAge() + "</" + UBILoanOriginationConstants.AGE + ">";
        resp += "<" + UBILoanOriginationConstants.BANKCUSTOMERID + ">" + form.getBankCustomerId() + "</" + UBILoanOriginationConstants.BANKCUSTOMERID + ">";
        resp += "<" + UBILoanOriginationConstants.ACCOUNTOPENDATE + ">" + form.getAccountOpenDate() + "</" + UBILoanOriginationConstants.ACCOUNTOPENDATE + ">";
        resp += "<" + UBILoanOriginationConstants.SUBKID + ">" + form.getSubkId() + "</" + UBILoanOriginationConstants.SUBKID + ">";
        resp += "<" + UBILoanOriginationConstants.CUST_TITLE_CODE + ">" + form.getCust_Title_CODE() + "</" + UBILoanOriginationConstants.CUST_TITLE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.CUST_TYPE_CODE + ">" + form.getCust_Type_CODE() + "</" + UBILoanOriginationConstants.CUST_TYPE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.FATHERHUSBANDGUARDIANNAME + ">" + form.getFatherHusbandGuardianName() + "</" + UBILoanOriginationConstants.FATHERHUSBANDGUARDIANNAME + ">";
        resp += "<" + UBILoanOriginationConstants.RELATIONTYPE + ">" + form.getRelationType() + "</" + UBILoanOriginationConstants.RELATIONTYPE + ">";
        resp += "<" + UBILoanOriginationConstants.OCCUPATION_CODE + ">" + form.getOccupation_CODE() + "</" + UBILoanOriginationConstants.OCCUPATION_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.COMMUNITY_CODE + ">" + form.getCommunity_CODE() + "</" + UBILoanOriginationConstants.COMMUNITY_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.CONSTITUTION_CODE + ">" + form.getConstitution_CODE() + "</" + UBILoanOriginationConstants.CONSTITUTION_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.CUST_STATUS_CODE + ">" + form.getCust_Status_CODE() + "</" + UBILoanOriginationConstants.CUST_STATUS_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.MARITAL_STATUS_CODE + ">" + form.getMarital_Status_CODE() + "</" + UBILoanOriginationConstants.MARITAL_STATUS_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.ADDRESSTYPE + ">" + form.getAddressType() + "</" + UBILoanOriginationConstants.ADDRESSTYPE + ">";
        resp += "<" + UBILoanOriginationConstants.SOLID_CODE + ">" + form.getSolID_CODE() + "</" + UBILoanOriginationConstants.SOLID_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_CITY_CODE + ">" + form.getComm_City_CODE() + "</" + UBILoanOriginationConstants.COMM_CITY_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_STATE_CODE + ">" + form.getComm_State_CODE() + "</" + UBILoanOriginationConstants.COMM_STATE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_PINCODE + ">" + form.getComm_Pincode() + "</" + UBILoanOriginationConstants.COMM_PINCODE + ">";
        resp += "<" + UBILoanOriginationConstants.PERMANENT_CITY_CODE + ">" + form.getPermanent_City_CODE() + "</" + UBILoanOriginationConstants.PERMANENT_CITY_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.PERMANENT_STATE_CODE + ">" + form.getPermanent_State_CODE() + "</" + UBILoanOriginationConstants.PERMANENT_STATE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.PERMANENT_PINCODE + ">" + form.getPermanent_Pincode() + "</" + UBILoanOriginationConstants.PERMANENT_PINCODE + ">";

        resp += "<" + UBILoanOriginationConstants.PERM_TELEPHONE + ">" + form.getPermTelephone() + "</" + UBILoanOriginationConstants.PERM_TELEPHONE + ">";


        resp += "<" + UBILoanOriginationConstants.VILLAGE_CODE + ">" + form.getVillageCode() + "</" + UBILoanOriginationConstants.VILLAGE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.AREA_VILLAGE_CODE + ">" + form.getAreaVillageCode() + "</" + UBILoanOriginationConstants.AREA_VILLAGE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.AREA_BLOCK_CODE + ">" + form.getAreaBlockCode() + "</" + UBILoanOriginationConstants.AREA_BLOCK_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.AREA_DIST_CODE + ">" + form.getAreaDistrictCode() + "</" + UBILoanOriginationConstants.AREA_DIST_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.AREA_STATE_CODE + ">" + form.getAreaStateCode() + "</" + UBILoanOriginationConstants.AREA_STATE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.CASTE_CODE + ">" + form.getCaste_CODE() + "</" + UBILoanOriginationConstants.CASTE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.TELEPHONENO + ">" + form.getTelephoneNo() + "</" + UBILoanOriginationConstants.TELEPHONENO + ">";
        resp += "<" + UBILoanOriginationConstants.IDPROOF_CODE + ">" + form.getiDProof_CODE() + "</" + UBILoanOriginationConstants.IDPROOF_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.IDPROOFVALUE + ">" + form.getiDProofValue() + "</" + UBILoanOriginationConstants.IDPROOFVALUE + ">";
        resp += "<" + UBILoanOriginationConstants.ADDPROOF_CODE + ">" + form.getAddProof_CODE() + "</" + UBILoanOriginationConstants.ADDPROOF_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.ADDRESSPROOFVALUE + ">" + form.getAddressProofValue() + "</" + UBILoanOriginationConstants.ADDRESSPROOFVALUE + ">";
        resp += "<" + UBILoanOriginationConstants.ADDRESSPROOFIMAGE + ">" + form.getAddressProofImage() + "</" + UBILoanOriginationConstants.ADDRESSPROOFIMAGE + ">";
        resp += "<" + UBILoanOriginationConstants.ANNUALINCOME_CODE + ">" + form.getAnnualIncome_CODE() + "</" + UBILoanOriginationConstants.ANNUALINCOME_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.SRCOFINCOME_CODE + ">" + form.getsRCofIncome_CODE() + "</" + UBILoanOriginationConstants.SRCOFINCOME_CODE + ">";
  /*      resp += "<" + UBILoanOriginationConstants.NETWORTH_CODE + ">" + form.getNetworth_CODE() + "</" + UBILoanOriginationConstants.NETWORTH_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.ANNUALTURNOVER_CODE + ">" + form.getAnnualTurnover_CODE() + "</" + UBILoanOriginationConstants.ANNUALTURNOVER_CODE + ">"; */ //commented by Suresh
        resp += "<" + UBILoanOriginationConstants.OPERATION_CODE + ">" + form.getOperation_CODE() + "</" + UBILoanOriginationConstants.OPERATION_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.SCHEME_CODE + ">" + form.getScheme_CODE() + "</" + UBILoanOriginationConstants.SCHEME_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.GI_SUBHEAD_CODE + ">" + form.getgI_Subhead_CODE() + "</" + UBILoanOriginationConstants.GI_SUBHEAD_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.INTRODUCER_TITLE_CODE + ">" + form.getIntroducer_Title_CODE() + "</" + UBILoanOriginationConstants.INTRODUCER_TITLE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.INTRODUCERNAME + ">" + form.getIntroducerName() + "</" + UBILoanOriginationConstants.INTRODUCERNAME + ">";
        resp += "<" + UBILoanOriginationConstants.INTRODUCERCUSTOMERID + ">" + form.getIntroducerCustomerId() + "</" + UBILoanOriginationConstants.INTRODUCERCUSTOMERID + ">";
        resp += "<" + UBILoanOriginationConstants.INTRODUCERACNO + ">" + form.getIntroducerAcNo() + "</" + UBILoanOriginationConstants.INTRODUCERACNO + ">";
        resp += "<" + UBILoanOriginationConstants.INTRODUCER_STATUS_CODE + ">" + form.getIntroducer_Status_CODE() + "</" + UBILoanOriginationConstants.INTRODUCER_STATUS_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.INTRODUCERKNOWNYEAR + ">" + form.getIntroducerKnownYear() + "</" + UBILoanOriginationConstants.INTRODUCERKNOWNYEAR + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEENAME + ">" + form.getNomineeName() + "</" + UBILoanOriginationConstants.NOMINEENAME + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEE_FATHERHUSBANDNAME + ">" + form.getNominee_FatherHusbandName() + "</" + UBILoanOriginationConstants.NOMINEE_FATHERHUSBANDNAME + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEE_RELATION_CODE + ">" + form.getNominee_Relation_CODE() + "</" + UBILoanOriginationConstants.NOMINEE_RELATION_CODE + ">";
//        resp += "<" + UBILoanOriginationConstants.NOMINEERELATIONSHIP2 + ">" + form.getNomineeRelationship2() + "</" + UBILoanOriginationConstants.NOMINEERELATIONSHIP2 + ">";

        resp += "<" + UBILoanOriginationConstants.NOMINEE_CITY_CODE + ">" + form.getNominee_City_CODE() + "</" + UBILoanOriginationConstants.NOMINEE_CITY_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEDOB + ">" + form.getNomineeDOB() + "</" + UBILoanOriginationConstants.NOMINEEDOB + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEADDRESS + ">" + form.getNomineeAddress() + "</" + UBILoanOriginationConstants.NOMINEEADDRESS + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEACTYPE + ">" + form.getNomineeAcType() + "</" + UBILoanOriginationConstants.NOMINEEACTYPE + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEACNO + ">" + form.getNomineeAcNo() + "</" + UBILoanOriginationConstants.NOMINEEACNO + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEADDITIONALDETAILS + ">" + form.getNomineeAdditionalDetails() + "</" + UBILoanOriginationConstants.NOMINEEADDITIONALDETAILS + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEAGE + ">" + form.getNomineeAge() + "</" + UBILoanOriginationConstants.NOMINEEAGE + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEENOMINEENAME + ">" + form.getNomineeNomineeName() + "</" + UBILoanOriginationConstants.NOMINEENOMINEENAME + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEENOMINEEAGE + ">" + form.getNomineeNomineeAge() + "</" + UBILoanOriginationConstants.NOMINEENOMINEEAGE + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEENOMINEEADDRESS + ">" + form.getNomineeNomineeAddress() + "</" + UBILoanOriginationConstants.NOMINEENOMINEEADDRESS + ">";
        resp += "<" + UBILoanOriginationConstants.LOANACNOMINEEDETAILS + ">" + form.getLoanACNomineeDetails() + "</" + UBILoanOriginationConstants.LOANACNOMINEEDETAILS + ">";


        resp += "<" + UBILoanOriginationConstants.PANGIRNO + ">" + form.getpANGIRNo() + "</" + UBILoanOriginationConstants.PANGIRNO + ">";
        resp += "<" + UBILoanOriginationConstants.EMAILID + ">" + form.getEmailId() + "</" + UBILoanOriginationConstants.EMAILID + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORATM + ">" + form.getRequestforATM() + "</" + UBILoanOriginationConstants.REQUESTFORATM + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORSMSALERT + ">" + form.getRequestforSMSAlert() + "</" + UBILoanOriginationConstants.REQUESTFORSMSALERT + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORSTATEMENT + ">" + form.getRequestforStatement() + "</" + UBILoanOriginationConstants.REQUESTFORSTATEMENT + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORCHEQUEBOOK + ">" + form.getRequestforChequeBook() + "</" + UBILoanOriginationConstants.REQUESTFORCHEQUEBOOK + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORMOBILEBANKING + ">" + form.getRequestforMobileBanking() + "</" + UBILoanOriginationConstants.REQUESTFORMOBILEBANKING + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORINTERNETBANKING + ">" + form.getRequestforInternetBanking() + "</" + UBILoanOriginationConstants.REQUESTFORINTERNETBANKING + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORCREDITCARD + ">" + form.getRequestforCreditCard() + "</" + UBILoanOriginationConstants.REQUESTFORCREDITCARD + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFOROTHERADDON + ">" + form.getRequestforOtherAddon() + "</" + UBILoanOriginationConstants.REQUESTFOROTHERADDON + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTEDOTHERADDONDETAILS + ">" + form.getRequestedOtherAddonDetails() + "</" + UBILoanOriginationConstants.REQUESTEDOTHERADDONDETAILS + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORHOUSINGLOAN + ">" + form.getRequestforHousingLoan() + "</" + UBILoanOriginationConstants.REQUESTFORHOUSINGLOAN + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORVEHICLELOAN + ">" + form.getRequestforVehicleLoan() + "</" + UBILoanOriginationConstants.REQUESTFORVEHICLELOAN + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORMUTUALFUND + ">" + form.getRequestforMutualFund() + "</" + UBILoanOriginationConstants.REQUESTFORMUTUALFUND + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFORINSURANCE + ">" + form.getRequestforInsurance() + "</" + UBILoanOriginationConstants.REQUESTFORINSURANCE + ">";
     //   resp += "<" + UBILoanOriginationConstants.INSURANCEPREMIUM + ">" + form.getInsurancePremium() + "</" + UBILoanOriginationConstants.INSURANCEPREMIUM + ">"; //commented by Suresh

        resp += "<" + UBILoanOriginationConstants.REQUESTFORPENSION + ">" + form.getRequestforPension() + "</" + UBILoanOriginationConstants.REQUESTFORPENSION + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTFOROTHERPRODUCT + ">" + form.getRequestforOtherproduct() + "</" + UBILoanOriginationConstants.REQUESTFOROTHERPRODUCT + ">";
        resp += "<" + UBILoanOriginationConstants.REQUESTEDOTHERPRODUCTDETAILS + ">" + form.getRequestedOtherProductDetails() + "</" + UBILoanOriginationConstants.REQUESTEDOTHERPRODUCTDETAILS + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS1NAME + ">" + form.getWitness1Name() + "</" + UBILoanOriginationConstants.WITNESS1NAME + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS1ADDRESS + ">" + form.getWitness1Address() + "</" + UBILoanOriginationConstants.WITNESS1ADDRESS + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS1PLACE + ">" + form.getWitness1Place() + "</" + UBILoanOriginationConstants.WITNESS1PLACE + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS1TELNO + ">" + form.getWitness1TelNo() + "</" + UBILoanOriginationConstants.WITNESS1TELNO + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS2NAME + ">" + form.getWitness2Name() + "</" + UBILoanOriginationConstants.WITNESS2NAME + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS2ADDRESS + ">" + form.getWitness2Address() + "</" + UBILoanOriginationConstants.WITNESS2ADDRESS + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS2PLACE + ">" + form.getWitness2Place() + "</" + UBILoanOriginationConstants.WITNESS2PLACE + ">";
        resp += "<" + UBILoanOriginationConstants.WITNESS2TELNO + ">" + form.getWitness2TelNo() + "</" + UBILoanOriginationConstants.WITNESS2TELNO + ">";
        resp += "<" + UBILoanOriginationConstants.APPLICANTNAME2 + ">" + form.getApplicantName2() + "</" + UBILoanOriginationConstants.APPLICANTNAME2 + ">";
        resp += "<" + UBILoanOriginationConstants.FATHERHUSBANDGUARDIANNAME2 + ">" + form.getFatherHusbandGuardianName2() + "</" + UBILoanOriginationConstants.FATHERHUSBANDGUARDIANNAME2 + ">";
        resp += "<" + UBILoanOriginationConstants.RELATIONTYPE2 + ">" + form.getRelationType2() + "</" + UBILoanOriginationConstants.RELATIONTYPE2 + ">";
        resp += "<" + UBILoanOriginationConstants.OCCUPATION_CODE2 + ">" + form.getOccupation_CODE2() + "</" + UBILoanOriginationConstants.OCCUPATION_CODE2 + ">";
        resp += "<" + UBILoanOriginationConstants.COMMUNITY_CODE2 + ">" + form.getCommunity_CODE2() + "</" + UBILoanOriginationConstants.COMMUNITY_CODE2 + ">";
        resp += "<" + UBILoanOriginationConstants.CONSTITUTION_CODE2 + ">" + form.getConstitution_CODE2() + "</" + UBILoanOriginationConstants.CONSTITUTION_CODE2 + ">";
        resp += "<" + UBILoanOriginationConstants.CUST_STATUS_CODE2 + ">" + form.getCust_Status_CODE2() + "</" + UBILoanOriginationConstants.CUST_STATUS_CODE2 + ">";
        resp += "<" + UBILoanOriginationConstants.CO2 + ">" + form.getCo2() + "</" + UBILoanOriginationConstants.CO2 + ">";
        resp += "<" + UBILoanOriginationConstants.HNONAME2 + ">" + form.gethNoName2() + "</" + UBILoanOriginationConstants.HNONAME2 + ">";
        resp += "<" + UBILoanOriginationConstants.STREETNONAME2 + ">" + form.getStreetNoName2() + "</" + UBILoanOriginationConstants.STREETNONAME2 + ">";
        resp += "<" + UBILoanOriginationConstants.VILLAGECITY2 + ">" + form.getVillageCity2() + "</" + UBILoanOriginationConstants.VILLAGECITY2 + ">";
        resp += "<" + UBILoanOriginationConstants.DISTRICT2 + ">" + form.getDistrict2() + "</" + UBILoanOriginationConstants.DISTRICT2 + ">";
        resp += "<" + UBILoanOriginationConstants.STATE2 + ">" + form.getState2() + "</" + UBILoanOriginationConstants.STATE2 + ">";
        resp += "<" + UBILoanOriginationConstants.PINCODE2 + ">" + form.getPincode2() + "</" + UBILoanOriginationConstants.PINCODE2 + ">";
        resp += "<" + UBILoanOriginationConstants.TELEPHONENO2 + ">" + form.getTelephoneNo2() + "</" + UBILoanOriginationConstants.TELEPHONENO2 + ">";
        resp += "<" + UBILoanOriginationConstants.MOBILENO2 + ">" + form.getMobileNo2() + "</" + UBILoanOriginationConstants.MOBILENO2 + ">";
        resp += "<" + UBILoanOriginationConstants.SEX2 + ">" + form.getSex2() + "</" + UBILoanOriginationConstants.SEX2 + ">";
        resp += "<" + UBILoanOriginationConstants.DOB2 + ">" + form.getdOB2() + "</" + UBILoanOriginationConstants.DOB2 + ">";
//resp += "<"+UBILoanOriginationConstants.IDPROOFTYPE2+">" + form.getIDProofType2() + "</"+UBILoanOriginationConstants.IDPROOFTYPE2+">";
//resp += "<"+UBILoanOriginationConstants.IDPROOFIMAGE2+">" + form.getIDProofImage2() + "</"+UBILoanOriginationConstants.IDPROOFIMAGE2+">";
//resp += "<"+UBILoanOriginationConstants.ADDRESSPROOFTYPE2+">" + form.getAddressProofType2() + "</"+UBILoanOriginationConstants.ADDRESSPROOFTYPE2+">";
//resp += "<"+UBILoanOriginationConstants.ADDRESSPROOFIMAGE2+">" + form.getAddressProofImage2() + "</"+UBILoanOriginationConstants.ADDRESSPROOFIMAGE2+">";
        resp += "<" + UBILoanOriginationConstants.PRODUCTCODE + ">" + form.getProductCode()+ "</" + UBILoanOriginationConstants.PRODUCTCODE + ">";        
        resp += "<" + UBILoanOriginationConstants.APPLICATIONID + ">" + form.getApplicationId() + "</" + UBILoanOriginationConstants.APPLICATIONID + ">";
        resp += "<" + UBILoanOriginationConstants.APPLICANTNAME + ">" + form.getApplicantName() + "</" + UBILoanOriginationConstants.APPLICANTNAME + ">";
        resp += "<" + UBILoanOriginationConstants.CIBILSCORE + ">" + form.getCibilScore()+ "</" + UBILoanOriginationConstants.CIBILSCORE + ">";
        resp += "<" + UBILoanOriginationConstants.CIBILID + ">" + form.getCibilId()+ "</" + UBILoanOriginationConstants.CIBILID + ">";
        resp += "<" + UBILoanOriginationConstants.SUBKLOANPURPOSE + ">" + form.getSubkLoanPurpose()+ "</" + UBILoanOriginationConstants.SUBKLOANPURPOSE + ">";
        resp += "<" + UBILoanOriginationConstants.GROUPNAME + ">" + form.getGroupName() + "</" + UBILoanOriginationConstants.GROUPNAME + ">";
        resp += "<" + UBILoanOriginationConstants.GROUPLEADERNAME + ">" + form.getGroupLeaderName() + "</" + UBILoanOriginationConstants.GROUPLEADERNAME + ">";
//        resp += "<" + UBILoanOriginationConstants.CO + ">" + form.getcO() + "</" + UBILoanOriginationConstants.CO + ">";
//        resp += "<" + UBILoanOriginationConstants.HNONAME + ">" + form.gethNoName() + "</" + UBILoanOriginationConstants.HNONAME + ">";
//        resp += "<" + UBILoanOriginationConstants.STREETNONAME + ">" + form.getStreetNoName() + "</" + UBILoanOriginationConstants.STREETNONAME + ">";
//        resp += "<" + UBILoanOriginationConstants.VILLAGECITY + ">" + form.getVillageCity() + "</" + UBILoanOriginationConstants.VILLAGECITY + ">";
//        resp += "<" + UBILoanOriginationConstants.MOBILENO + ">" + form.getMobileNo() + "</" + UBILoanOriginationConstants.MOBILENO + ">";
//        resp += "<" + UBILoanOriginationConstants.SEX + ">" + form.getSex() + "</" + UBILoanOriginationConstants.SEX + ">";
//        resp += "<" + UBILoanOriginationConstants.COMMUNITY + ">" + form.getCommunity() + "</" + UBILoanOriginationConstants.COMMUNITY + ">";
//        resp += "<" + UBILoanOriginationConstants.AADHAARNO + ">" + form.getAadhaarNo() + "</" + UBILoanOriginationConstants.AADHAARNO + ">";
//        resp += "<" + UBILoanOriginationConstants.PANNO + ">" + form.getpANNo() + "</" + UBILoanOriginationConstants.PANNO + ">";
//        resp += "<" + UBILoanOriginationConstants.RATIONCARDNO + ">" + form.getRationCardNo() + "</" + UBILoanOriginationConstants.RATIONCARDNO + ">";
//        resp += "<" + UBILoanOriginationConstants.FATHERNAME + ">" + form.getFatherName() + "</" + UBILoanOriginationConstants.FATHERNAME + ">";
//        resp += "<" + UBILoanOriginationConstants.MOTHERNAME + ">" + form.getMotherName() + "</" + UBILoanOriginationConstants.MOTHERNAME + ">";
//        resp += "<" + UBILoanOriginationConstants.HUSBENDNAME + ">" + form.getHusbendName() + "</" + UBILoanOriginationConstants.HUSBENDNAME + ">";
        resp += "<" + UBILoanOriginationConstants.BCO_NAME + ">" + form.getbCO_NAME() + "</" + UBILoanOriginationConstants.BCO_NAME + ">";
        resp += "<" + UBILoanOriginationConstants.IDPROOF + ">" + form.getiDProof() + "</" + UBILoanOriginationConstants.IDPROOF + ">";
        resp += "<" + UBILoanOriginationConstants.ADDRESSPROOF + ">" + form.getAddressProof() + "</" + UBILoanOriginationConstants.ADDRESSPROOF + ">";
        resp += "<" + UBILoanOriginationConstants.COVERAGEUNDERPMSBYORPMJJBY + ">" + form.getCoverageUnderPMSBYorPMJJBY() + "</" + UBILoanOriginationConstants.COVERAGEUNDERPMSBYORPMJJBY + ">";
        resp += "<" + UBILoanOriginationConstants.VALIDITYPERIODPMSBYORPMJJBY + ">" + form.getValidityPeriodPMSBYorPMJJBY() + "</" + UBILoanOriginationConstants.VALIDITYPERIODPMSBYORPMJJBY + ">";
//        resp += "<" + UBILoanOriginationConstants.ANNUALINCOME_CODE + ">" + form.getApplicantYearlyIncome() + "</" + UBILoanOriginationConstants.APPLICANTYEARLYINCOME + ">";
        resp += "<" + UBILoanOriginationConstants.FAMILYMEMBERSOCCUPATION + ">" + form.getFamilyMembersOccupation() + "</" + UBILoanOriginationConstants.FAMILYMEMBERSOCCUPATION + ">";
        resp += "<" + UBILoanOriginationConstants.FAMILYMEMBERSYEARLYINCOME + ">" + form.getFamilyMembersYearlyIncome() + "</" + UBILoanOriginationConstants.FAMILYMEMBERSYEARLYINCOME + ">";
    //    resp += "<" + UBILoanOriginationConstants.FAMILYSUSTENANCE + ">" + form.getFamilySustenance() + "</" + UBILoanOriginationConstants.FAMILYSUSTENANCE + ">"; //commented by Suresh
        resp += "<" + UBILoanOriginationConstants.FAMILYEXPENDITURE + ">" + form.getFamilyExpenditure() + "</" + UBILoanOriginationConstants.FAMILYEXPENDITURE + ">";
        resp += "<" + UBILoanOriginationConstants.TOTALYEARLYFAMILYINCOME + ">" + form.getTotalYearlyFamilyIncome() + "</" + UBILoanOriginationConstants.TOTALYEARLYFAMILYINCOME + ">";


    /*    resp += "<" + UBILoanOriginationConstants.MOBILECHARGES + ">" + form.getMobileCharges() + "</" + UBILoanOriginationConstants.MOBILECHARGES + ">";
        resp += "<" + UBILoanOriginationConstants.INTERNETCHARGES + ">" + form.getInternetCharges() + "</" + UBILoanOriginationConstants.INTERNETCHARGES + ">";
        resp += "<" + UBILoanOriginationConstants.TELEVISIONCHARGES + ">" + form.getTelevisionCharges() + "</" + UBILoanOriginationConstants.TELEVISIONCHARGES + ">";
        resp += "<" + UBILoanOriginationConstants.FUELCHARGES + ">" + form.getFuelCharges() + "</" + UBILoanOriginationConstants.FUELCHARGES + ">";
        resp += "<" + UBILoanOriginationConstants.ELECTRICITYBILL + ">" + form.getElectricityBill() + "</" + UBILoanOriginationConstants.ELECTRICITYBILL + ">";
        resp += "<" + UBILoanOriginationConstants.STUDYEXPENSES + ">" + form.getStudyExpenses() + "</" + UBILoanOriginationConstants.STUDYEXPENSES + ">";
        resp += "<" + UBILoanOriginationConstants.MUNICIPALITYTAX + ">" + form.getMunicipalityTax() + "</" + UBILoanOriginationConstants.MUNICIPALITYTAX + ">";
        resp += "<" + UBILoanOriginationConstants.MISCELLANEOUSEXPENSES + ">" + form.getMiscellaneousExpenses() + "</" + UBILoanOriginationConstants.MISCELLANEOUSEXPENSES + ">"; */ //commented by Suresh
        resp += "<" + UBILoanOriginationConstants.RUNNINGSINCE + ">" + form.getRunningSince() + "</" + UBILoanOriginationConstants.RUNNINGSINCE + ">";
        resp += "<" + UBILoanOriginationConstants.YEARSOFEXPERIENCE + ">" + form.getYearsOfExperience() + "</" + UBILoanOriginationConstants.YEARSOFEXPERIENCE + ">";
        resp += "<" + UBILoanOriginationConstants.YEARLYSURPLUS + ">" + form.getYearlySurplus() + "</" + UBILoanOriginationConstants.YEARLYSURPLUS + ">";
        resp += "<" + UBILoanOriginationConstants.AVGWEEKLYSURPLUS + ">" + form.getAvgWeeklySurplus() + "</" + UBILoanOriginationConstants.AVGWEEKLYSURPLUS + ">";
        resp += "<" + UBILoanOriginationConstants.LOANAMOUNT + ">" + form.getLoanAmount() + "</" + UBILoanOriginationConstants.LOANAMOUNT + ">";
        resp += "<" + UBILoanOriginationConstants.ISFIRSTTIMELOANORTAKEOVER + ">" + form.getIsFirstTimeLoanorTakeover() + "</" + UBILoanOriginationConstants.ISFIRSTTIMELOANORTAKEOVER + ">";
        resp += "<" + UBILoanOriginationConstants.PRESENTFINANCIERFORTAKEOVERLOAN + ">" + form.getPresentFinancierforTakeoverLoan() + "</" + UBILoanOriginationConstants.PRESENTFINANCIERFORTAKEOVERLOAN + ">";
        resp += "<" + UBILoanOriginationConstants.PROPOSEDREPAYMENTPERIODFORTAKEOVERLOAN + ">" + form.getProposedRepaymentPeriodforTakeoverLoan() + "</" + UBILoanOriginationConstants.PROPOSEDREPAYMENTPERIODFORTAKEOVERLOAN + ">";
        resp += "<" + UBILoanOriginationConstants.EQUATEDWEEKLYINSTALMENT + ">" + form.getEquatedWeeklyInstalment() + "</" + UBILoanOriginationConstants.EQUATEDWEEKLYINSTALMENT + ">";
        resp += "<" + UBILoanOriginationConstants.BCREMARKS + ">" + form.getbCRemarks() + "</" + UBILoanOriginationConstants.BCREMARKS + ">";
        resp += "<" + UBILoanOriginationConstants.BANKOFFICIALREMARKS + ">" + form.getBankOfficialRemarks() + "</" + UBILoanOriginationConstants.BANKOFFICIALREMARKS + ">";
        resp += "<" + UBILoanOriginationConstants.APPLICATIONSTATUS + ">" + form.getApplicationStatus() + "</" + UBILoanOriginationConstants.APPLICATIONSTATUS + ">";
        resp += "<" + UBILoanOriginationConstants.CREATEDDATETIME + ">" + form.getCreatedDatetime() + "</" + UBILoanOriginationConstants.CREATEDDATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.UPDATEDDATETIME + ">" + form.getUpdatedDatetime() + "</" + UBILoanOriginationConstants.UPDATEDDATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.REMARKS + ">" + form.getRemakrs() + "</" + UBILoanOriginationConstants.REMARKS + ">";
        resp += "<" + UBILoanOriginationConstants.BCRECOMMENDATION + ">" + form.getbCRecommendation() + "</" + UBILoanOriginationConstants.BCRECOMMENDATION + ">";
        resp += "<" + UBILoanOriginationConstants.LOANACNO + ">" + form.getLoanAcNo() + "</" + UBILoanOriginationConstants.LOANACNO + ">";
        resp += "<" + UBILoanOriginationConstants.SAVINGACCOUNTNO + ">" + form.getSavingAccountNo() + "</" + UBILoanOriginationConstants.SAVINGACCOUNTNO + ">";
        resp += "<" + UBILoanOriginationConstants.LIVESTOCK + ">" + form.getLiveStock() + "</" + UBILoanOriginationConstants.LIVESTOCK + ">";
        resp += "<" + UBILoanOriginationConstants.AGRLIMPLEMENTS + ">" + form.getAgrlImplements() + "</" + UBILoanOriginationConstants.AGRLIMPLEMENTS + ">";
        resp += "<" + UBILoanOriginationConstants.VEHICLES + ">" + form.getVehicles() + "</" + UBILoanOriginationConstants.VEHICLES + ">";
        resp += "<" + UBILoanOriginationConstants.OTHERASSETS + ">" + form.getOtherAssets() + "</" + UBILoanOriginationConstants.OTHERASSETS + ">";
        resp += "<" + UBILoanOriginationConstants.LOANAVAILEDSOURCE + ">" + form.getLoanAvailedSource() + "</" + UBILoanOriginationConstants.LOANAVAILEDSOURCE + ">";
        resp += "<" + UBILoanOriginationConstants.LOANAVAILEDPURPOSE + ">" + form.getLoanAvailedPurpose() + "</" + UBILoanOriginationConstants.LOANAVAILEDPURPOSE + ">";
        resp += "<" + UBILoanOriginationConstants.LOANAVAILEDAMOUNTBORROWED + ">" + form.getLoanAvailedAmountBorrowed() + "</" + UBILoanOriginationConstants.LOANAVAILEDAMOUNTBORROWED + ">";
        resp += "<" + UBILoanOriginationConstants.LOANAVAILEDAMOUNTDUE + ">" + form.getLoanAvailedAmountDue() + "</" + UBILoanOriginationConstants.LOANAVAILEDAMOUNTDUE + ">";
        resp += "<" + UBILoanOriginationConstants.F1NAME + ">" + form.getF1Name() + "</" + UBILoanOriginationConstants.F1NAME + ">";
        resp += "<" + UBILoanOriginationConstants.F1RELATIONSHIP + ">" + form.getF1Relationship() + "</" + UBILoanOriginationConstants.F1RELATIONSHIP + ">";
        resp += "<" + UBILoanOriginationConstants.F1SEX + ">" + form.getF1Sex() + "</" + UBILoanOriginationConstants.F1SEX + ">";
        resp += "<" + UBILoanOriginationConstants.F1AGE + ">" + form.getF1Age() + "</" + UBILoanOriginationConstants.F1AGE + ">";
        resp += "<" + UBILoanOriginationConstants.F1OCCUPATION + ">" + form.getF1Occupation() + "</" + UBILoanOriginationConstants.F1OCCUPATION + ">";
        resp += "<" + UBILoanOriginationConstants.F1EDUCATION + ">" + form.getF1Education() + "</" + UBILoanOriginationConstants.F1EDUCATION + ">";
        resp += "<" + UBILoanOriginationConstants.F2NAME + ">" + form.getF2Name() + "</" + UBILoanOriginationConstants.F2NAME + ">";
        resp += "<" + UBILoanOriginationConstants.F2RELATIONSHIP + ">" + form.getF2Relationship() + "</" + UBILoanOriginationConstants.F2RELATIONSHIP + ">";
        resp += "<" + UBILoanOriginationConstants.F2SEX + ">" + form.getF2Sex() + "</" + UBILoanOriginationConstants.F2SEX + ">";
        resp += "<" + UBILoanOriginationConstants.F2AGE + ">" + form.getF2Age() + "</" + UBILoanOriginationConstants.F2AGE + ">";
        resp += "<" + UBILoanOriginationConstants.F2OCCUPATION + ">" + form.getF2Occupation() + "</" + UBILoanOriginationConstants.F2OCCUPATION + ">";
        resp += "<" + UBILoanOriginationConstants.F2EDUCATION + ">" + form.getF2Education() + "</" + UBILoanOriginationConstants.F2EDUCATION + ">";
        resp += "<" + UBILoanOriginationConstants.F3NAME + ">" + form.getF3Name() + "</" + UBILoanOriginationConstants.F3NAME + ">";
        resp += "<" + UBILoanOriginationConstants.F3RELATIONSHIP + ">" + form.getF3Relationship() + "</" + UBILoanOriginationConstants.F3RELATIONSHIP + ">";
        resp += "<" + UBILoanOriginationConstants.F3SEX + ">" + form.getF3Sex() + "</" + UBILoanOriginationConstants.F3SEX + ">";
        resp += "<" + UBILoanOriginationConstants.F3AGE + ">" + form.getF3Age() + "</" + UBILoanOriginationConstants.F3AGE + ">";
        resp += "<" + UBILoanOriginationConstants.F3OCCUPATION + ">" + form.getF3Occupation() + "</" + UBILoanOriginationConstants.F3OCCUPATION + ">";
        resp += "<" + UBILoanOriginationConstants.F3EDUCATION + ">" + form.getF3Education() + "</" + UBILoanOriginationConstants.F3EDUCATION + ">";
//        resp += "<" + UBILoanOriginationConstants.NOMINEERELATIONSHIP + ">" + form.getNomineeRelationship2() + "</" + UBILoanOriginationConstants.NOMINEERELATIONSHIP + ">";
        resp += "<" + UBILoanOriginationConstants.FINANCIALASSISTANCESOUGHTFORACTIVITY + ">" + form.getFinancialAssistanceSoughtforActivity() + "</" + UBILoanOriginationConstants.FINANCIALASSISTANCESOUGHTFORACTIVITY + ">";
        resp += "<" + UBILoanOriginationConstants.FINANCIALASSISTANCESOUGHTFORLOANREQUIRED + ">" + form.getFinancialAssistanceSoughtforLoanRequired() + "</" + UBILoanOriginationConstants.FINANCIALASSISTANCESOUGHTFORLOANREQUIRED + ">";
        resp += "<" + UBILoanOriginationConstants.BCVERIFICATIONSTATUS + ">" + form.getbCVerificationStatus() + "</" + UBILoanOriginationConstants.BCVERIFICATIONSTATUS + ">";
        resp += "<" + UBILoanOriginationConstants.BCUPDATEDDATETIME + ">" + form.getbCUpdatedDatetime() + "</" + UBILoanOriginationConstants.BCUPDATEDDATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.FXVERIFICATIONSTATUS + ">" + form.getfXVerificationStatus() + "</" + UBILoanOriginationConstants.FXVERIFICATIONSTATUS + ">";
        resp += "<" + UBILoanOriginationConstants.FXREMARKS + ">" + form.getfXRemarks() + "</" + UBILoanOriginationConstants.FXREMARKS + ">";
        resp += "<" + UBILoanOriginationConstants.FXUPDATEDDATETIME + ">" + form.getFxUpdatedDatetime() + "</" + UBILoanOriginationConstants.FXUPDATEDDATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.TEVERIFICATIONSTATUS + ">" + form.gettEVerificationStatus() + "</" + UBILoanOriginationConstants.TEVERIFICATIONSTATUS + ">";
        resp += "<" + UBILoanOriginationConstants.TEREMARKS + ">" + form.gettERemarks() + "</" + UBILoanOriginationConstants.TEREMARKS + ">";
        resp += "<" + UBILoanOriginationConstants.TEUPDATEDDATETIME + ">" + form.gettEUpdatedDatetime() + "</" + UBILoanOriginationConstants.TEUPDATEDDATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.UHVERIFICATIONSTATUS + ">" + form.getuHVerificationStatus() + "</" + UBILoanOriginationConstants.UHVERIFICATIONSTATUS + ">";
        resp += "<" + UBILoanOriginationConstants.UHREMARKS + ">" + form.getuHRemarks() + "</" + UBILoanOriginationConstants.UHREMARKS + ">";
        resp += "<" + UBILoanOriginationConstants.UHUPDATEDDATETIME + ">" + form.getuHUpdatedDatetime() + "</" + UBILoanOriginationConstants.UHUPDATEDDATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.BANKVERIFICATIONSTATUS + ">" + form.getBankVerificationStatus() + "</" + UBILoanOriginationConstants.BANKVERIFICATIONSTATUS + ">";
        resp += "<" + UBILoanOriginationConstants.BANKREMARKS + ">" + form.getBankRemarks() + "</" + UBILoanOriginationConstants.BANKREMARKS + ">";
        resp += "<" + UBILoanOriginationConstants.BANKUPDATEDDATETIME + ">" + form.getBankUpdatedDatetime() + "</" + UBILoanOriginationConstants.BANKUPDATEDDATETIME + ">";
        resp += "<" + UBILoanOriginationConstants.REMARKS + ">" + form.getRemarks() + "</" + UBILoanOriginationConstants.REMARKS + ">";




        resp += "<" + UBILoanOriginationConstants.PERM_HUSBANDFATHERNAME + ">" + form.getPerm_HusbandFatherName() + "</" + UBILoanOriginationConstants.PERM_HUSBANDFATHERNAME + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_HUSBANDFATHERRELATIONTYPE + ">" + form.getPerm_HusbandFatherRelationType() + "</" + UBILoanOriginationConstants.PERM_HUSBANDFATHERRELATIONTYPE + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_HOUSENONAME + ">" + form.getPerm_HouseNoName() + "</" + UBILoanOriginationConstants.PERM_HOUSENONAME + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_STREETNONAME + ">" + form.getPerm_StreetNoName() + "</" + UBILoanOriginationConstants.PERM_STREETNONAME + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_LANDMARK + ">" + form.getPerm_LandMark() + "</" + UBILoanOriginationConstants.PERM_LANDMARK + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_DISTRICT + ">" + form.getPerm_District() + "</" + UBILoanOriginationConstants.PERM_DISTRICT + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_TELEPHONE + ">" + form.getPermTelephone() + "</" + UBILoanOriginationConstants.PERM_TELEPHONE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_HUSBANDFATHERNAME + ">" + form.getComm_HusbandFatherName() + "</" + UBILoanOriginationConstants.COMM_HUSBANDFATHERNAME + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_HUSBANDFATHERRELATIONTYPE + ">" + form.getComm_HusbandFatherRelationType() + "</" + UBILoanOriginationConstants.COMM_HUSBANDFATHERRELATIONTYPE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_HOUSENONAME + ">" + form.getComm_HouseNoName() + "</" + UBILoanOriginationConstants.COMM_HOUSENONAME + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_STREETNONAME + ">" + form.getComm_StreetNoName() + "</" + UBILoanOriginationConstants.COMM_STREETNONAME + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_LANDMARK + ">" + form.getComm_LandMark() + "</" + UBILoanOriginationConstants.COMM_LANDMARK + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_DISTRICT + ">" + form.getComm_District() + "</" + UBILoanOriginationConstants.COMM_DISTRICT + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_TELEPHONE + ">" + form.getComm_Telephone() + "</" + UBILoanOriginationConstants.COMM_TELEPHONE + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_SUBDISTRICT + ">" + form.getPermSubDistrict() + "</" + UBILoanOriginationConstants.PERM_SUBDISTRICT + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_SUBDISTRICT + ">" + form.getCommSubDistrict() + "</" + UBILoanOriginationConstants.COMM_SUBDISTRICT + ">";
        resp += "<" + UBILoanOriginationConstants.PERM_VILLAGE + ">" + form.getPermVillage() + "</" + UBILoanOriginationConstants.PERM_VILLAGE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_VILLAGE + ">" + form.getCommvillage() + "</" + UBILoanOriginationConstants.COMM_VILLAGE + ">";

        resp += "<" + UBILoanOriginationConstants.COLLATERAL_CODE + ">" + form.getCollateralCode() + "</" + UBILoanOriginationConstants.COLLATERAL_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.COLLATERAL_GROUP + ">" + form.getCollateralGroup() + "</" + UBILoanOriginationConstants.COLLATERAL_GROUP + ">";
        resp += "<" + UBILoanOriginationConstants.COLLATERAL_CLASS + ">" + form.getCollateralClass() + "</" + UBILoanOriginationConstants.COLLATERAL_CLASS + ">";


        resp += "<" + UBILoanOriginationConstants.NOMINEENAME2 + ">" + form.getNomineeName2() + "</" + UBILoanOriginationConstants.NOMINEENAME2 + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEERELATIONSHIP2 + ">" + form.getNomineeRelationship2() + "</" + UBILoanOriginationConstants.NOMINEERELATIONSHIP2 + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEAGE2 + ">" + form.getNomineeAge2() + "</" + UBILoanOriginationConstants.NOMINEEAGE2 + ">";
        resp += "<" + UBILoanOriginationConstants.NOMINEEADDRESS2 + ">" + form.getNomineeAddress2() + "</" + UBILoanOriginationConstants.NOMINEEADDRESS2 + ">";


        resp += "<" + UBILoanOriginationConstants.APPROVEDLOANAMOUNT + ">" + form.getLoanAmountSanctioned() + "</" + UBILoanOriginationConstants.APPROVEDLOANAMOUNT + ">";
        resp += "<" + UBILoanOriginationConstants.NOOFTERMS + ">" + form.getNoOfInstalments() + "</" + UBILoanOriginationConstants.NOOFTERMS + ">";
        resp += "<" + UBILoanOriginationConstants.INTERESTRATE + ">" + form.getInterestRate() + "</" + UBILoanOriginationConstants.INTERESTRATE + ">";
        resp += "<" + UBILoanOriginationConstants.INTERESTRATESANCTIONED + ">" + form.getInterestRateSanctioned() + "</" + UBILoanOriginationConstants.INTERESTRATESANCTIONED + ">";
        resp += "<" + UBILoanOriginationConstants.EMIAMOUNT + ">" + form.getInstalmentAmount() + "</" + UBILoanOriginationConstants.EMIAMOUNT + ">";

        resp += "<" + UBILoanOriginationConstants.SUB_SECTOR_CODE + ">" + form.getSubsectorCode() + "</" + UBILoanOriginationConstants.SUB_SECTOR_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.ACTIVITY_CODE + ">" + form.getActivityCode() + "</" + UBILoanOriginationConstants.ACTIVITY_CODE + ">";


        resp += "<" + UBILoanOriginationConstants.SAVINGACINFO + ">" + form.getSavingACInfo() + "</" + UBILoanOriginationConstants.SAVINGACINFO + ">";
        
        resp += "<UH_Recommended_LoanAmount>" + form.getUH_Recommended_LoanAmount() + "</UH_Recommended_LoanAmount>";
        resp += "<UH_Recommended_InstalmentAmount>" + form.getUH_Recommended_InstalmentAmount() + "</UH_Recommended_InstalmentAmount>";
        resp += "<UH_Recommended_NoOfMonths>" + form.getUH_Recommended_NoOfMonths() + "</UH_Recommended_NoOfMonths>";
        
        resp += "<HouseLoc_Latitude>" + form.getHouseLoc_Latitude()+ "</HouseLoc_Latitude>";
        resp += "<HouseLoc_Longitude>" + form.getHouseLoc_Longitude()+ "</HouseLoc_Longitude>";
        resp += "<BusinessLoc_Latitude>" + form.getBusinessLoc_Latitude() + "</BusinessLoc_Latitude>";
        resp += "<BusinessLoc_Longitude>" + form.getBusinessLoc_Longitude() + "</BusinessLoc_Longitude>";
        resp += "<Ekyc_ApplicantPhoto>"+form.getEkyc_ApplicantPhoto()+"</Ekyc_ApplicantPhoto>";
        
        return resp;
    }

    public String request(LoanOriginationForm form) {
        String resp = "";
        resp += "<" + rootTg + ">";
        resp += formXml(form);
        resp += "<" + UBILoanOriginationConstants.TRANSTYPE + ">" + form.getTransType() + "</" + UBILoanOriginationConstants.TRANSTYPE + ">";
        resp += "</" + rootTg + ">";
        return resp;
    }

    public String response(LoanOriginationForm form) {
        String resp = "";
        resp += "<" + rootTg + ">";

        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";

        resp += formXml(form);

        resp += "</" + rootTg + ">";
        return resp;
    }
    public String response4(LoanOriginationForm form) {
        String resp = "";
        resp += "<" + rootTg + ">";

        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<" + UBILoanOriginationConstants.SUBKID + ">" + form.getSubkId() + "</" + UBILoanOriginationConstants.SUBKID + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_HOUSENONAME + ">" + form.getComm_HouseNoName() + "</" + UBILoanOriginationConstants.COMM_HOUSENONAME + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_STREETNONAME + ">" + form.getComm_StreetNoName() + "</" + UBILoanOriginationConstants.COMM_STREETNONAME + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_LANDMARK + ">" + form.getComm_LandMark() + "</" + UBILoanOriginationConstants.COMM_LANDMARK + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_STATE_CODE + ">" + form.getComm_State_CODE() + "</" + UBILoanOriginationConstants.COMM_STATE_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_DISTRICT + ">" + form.getComm_District() + "</" + UBILoanOriginationConstants.COMM_DISTRICT + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_SUBDISTRICT + ">" + form.getCommSubDistrict() + "</" + UBILoanOriginationConstants.COMM_SUBDISTRICT + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_VILLAGE + ">" + form.getCommvillage() + "</" + UBILoanOriginationConstants.COMM_VILLAGE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_CITY_CODE + ">" + form.getComm_City_CODE() + "</" + UBILoanOriginationConstants.COMM_CITY_CODE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_TELEPHONE + ">" + form.getComm_Telephone() + "</" + UBILoanOriginationConstants.COMM_TELEPHONE + ">";
        resp += "<" + UBILoanOriginationConstants.COMM_PINCODE + ">" + form.getComm_Pincode() + "</" + UBILoanOriginationConstants.COMM_PINCODE + ">";
        resp += "</" + rootTg + ">";
        return resp;
    }
    
    
    public String accountopenresponse(List<LoanAccountOpenstatus> formList) {
        String resp = "";
        resp += "<" + rootTg + ">";
        resp += "<Status>00</Status>";
        resp += "<Reason>Success</Reason>";
        resp += "<Loans>";
        for (int i = 0; i < formList.size(); i++) {
            LoanAccountOpenstatus form = formList.get(i);
            resp += form.getApplicationid()+ "|";
          resp += form.getApplicantName()+ "|";
          resp += form.getUhUpdateddatetime()+ "|";
           resp += form.getBankupdateddatetime()+ "|";
            resp += form.getSavingaccountno()+ "|";
            resp += form.getSavingAccountOpenDate()+ "|";
            resp += form.getSavingAccountOpenstatus()+ "|";
             resp += form.getSavingRemarks()+ "|";
             resp += form.getLoanAcNo()+ "|";
             resp += form.getLoanAccountOpenDate()+ "|";
               resp += form.getLoanAccountOpenstatus()+ "|";
               resp += form.getLoanRemarks()+ "|";
            resp += ""+ "#";
        }

        resp += "</Loans>";
        resp += "</" + rootTg + ">";
        return resp;
    }
}
