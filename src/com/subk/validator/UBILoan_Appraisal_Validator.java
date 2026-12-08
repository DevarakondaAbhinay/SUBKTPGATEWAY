/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.FXAppraisalForm;
import com.subk.util.UBILoanAppraisalExceptions;
import com.subk.util.UBILoanConstants;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Suresh
 */
public class UBILoan_Appraisal_Validator {
    private Logger logger = Logger.getLogger(UBILoan_Appraisal_Validator.class);
    
    protected boolean isValid;
    protected String status;
    protected String reason;

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }
    
    public boolean isValid() {
        return isValid;
    }
    
    public UBILoan_Appraisal_Validator(FXAppraisalForm form) {
        initValidate(form);
    }
    
    public void initValidate(FXAppraisalForm form) {
        try{
            isValid=isValidAppraisalData(form);
            if(isValid){
                isValid=isValidAppraisalForm(form);
                if(isValid){
                    isValid=isValidGuarantorCriteria(form);
                }
            }
        
        }catch(Exception e){
            isValid = false;
            status=e.getCause().getLocalizedMessage();
            reason=e.getMessage();
            System.out.println("Exception occured1: "+e);
            logger.info("Exception occured1: "+e);
            e.printStackTrace();
        }
    }
    public boolean isValidAppraisalData(FXAppraisalForm form){
        try{
            if(form.getHouseLoc_Ref1_Name()==null||form.getHouseLoc_Ref1_Name().equalsIgnoreCase("")||form.getHouseLoc_Ref1_Name().equalsIgnoreCase("null")){
                status="E000";
                reason="Missing HouseLoc_Ref1_Name";
                return false;
            }
            if(form.getBusinessLoc_Ref1_Name()==null||form.getBusinessLoc_Ref1_Name().equalsIgnoreCase("")||form.getBusinessLoc_Ref1_Name().equalsIgnoreCase("null")){
                status="E000";
                reason="Missing BusinessLoc_Ref1_Name";
                return false;
            }
            if(form.getSupplier1_Name()==null||form.getSupplier1_Name().equalsIgnoreCase("")||form.getSupplier1_Name().equalsIgnoreCase("null")){
                status="E000";
                reason="Missing Supplier1_Name";
                return false;
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            float  currentRatio = Float.parseFloat(rb.getString("UBI_FXAppraisal_CurrentRatio"));
            if("101".equalsIgnoreCase(form.getProductCode())&&form.getSubmission().equalsIgnoreCase("Final")){
                //CurrentRatio validation
                if(!(Float.parseFloat(form.getCurrentRatioLastYear1())>=currentRatio))
                {
                    status="E000";
                    reason="CurrentRatio must be >="+currentRatio+" for LastYear1";
                    return false;
                }else if(!(Float.parseFloat(form.getCurrentRatioLastYear2())>=currentRatio))
                {
                    status="E000";
                    reason="CurrentRatio must be >="+currentRatio+" for LastYear2";
                    return false;
                }else if(!(Float.parseFloat(form.getCurrentRatioCurrentYear())>=currentRatio))
                {
                    status="E000";
                    reason="CurrentRatio must be >="+currentRatio+" for CurrentYear";
                    return false;
                }else if(!(Float.parseFloat(form.getCurrentRatioProjectedNextYear1())>=currentRatio))
                {
                    status="E000";
                    reason="CurrentRatio must be >="+currentRatio+" for ProjectedNextYear1";
                    return false;
                }else if(!(Float.parseFloat(form.getCurrentRatioProjectedNextYear2())>=currentRatio))
                {
                    status="E000";
                    reason="CurrentRatio must be >="+currentRatio+" for ProjectedNextYear2";
                    return false;
                }else if(!(Float.parseFloat(form.getCurrentRatioProjectedNextYear3())>=currentRatio))
                {
                    status="E000";
                    reason="CurrentRatio must be >="+currentRatio+" for ProjectedNextYear3";
                    return false;
                }
                //TOL/TNW 3:1 ratio validation
                if(Float.parseFloat(form.getTotalOutstandingLiabilitiesLastYear1())>(3*Float.parseFloat(form.getTangibleNetWorthLastYear1())))
                {
                    status="E000";
                    reason="TOL/TNW must be 3:1 for LastYear1";
                    return false;
                }else if(Float.parseFloat(form.getTotalOutstandingLiabilitiesLastYear2())>(3*Float.parseFloat(form.getTangibleNetWorthLastYear2())))
                {
                    status="E000";
                    reason="TOL/TNW must be 3:1 for LastYear2";
                    return false;
                }else if(Float.parseFloat(form.getTotalOutstandingLiabilitiesCurrentYear())>(3*Float.parseFloat(form.getTangibleNetWorthCurrentYear())))
                {
                    status="E000";
                    reason="TOL/TNW must be 3:1 for CurrentYear";
                    return false;
                }else if(Float.parseFloat(form.getTotalOutstandingLiabilitiesProjectedNextYear1())>(3*Float.parseFloat(form.getTangibleNetWorthProjectedNextYear1())))
                {
                    status="E000";
                    reason="TOL/TNW must be 3:1 for ProjectedNextYear1";
                    return false;
                }else if(Float.parseFloat(form.getTotalOutstandingLiabilitiesProjectedNextYear2())>(3*Float.parseFloat(form.getTangibleNetWorthProjectedNextYear2())))
                {
                    status="E000";
                    reason="TOL/TNW must be 3:1 for ProjectedNextYear2";
                    return false;
                }else if(Float.parseFloat(form.getTotalOutstandingLiabilitiesProjectedNextYear3())>(3*Float.parseFloat(form.getTangibleNetWorthProjectedNextYear3())))
                {
                    status="E000";
                    reason="TOL/TNW must be 3:1 for ProjectedNextYear3";
                    return false;
                }    
            }
        }catch(Exception e){
                e.printStackTrace();
                status="E000";
                reason="Error Occur while isValidAppraisalData:"+e.getMessage();
                return false;
        }
        return true;
    }
    public static void main(String[] args){
        FXAppraisalForm form=new FXAppraisalForm();
        form.setTypeOfApplication("fdgfdg");
        form.setTypeOfGuarantor("Guarantor");
        form.setGuarantorProfessional("Farmer");
       // form.setLoanAmount("200000");
        form.setFX_Recommended_LoanAmount("350000");
        form.setGuarantorIncomeOrAssertValue("1");
        UBILoan_Appraisal_Validator validator=new UBILoan_Appraisal_Validator(form);
        System.out.println("return="+validator.isValidGuarantorCriteria(form));
        System.out.println("status="+validator.getStatus());
        System.out.println("reason="+validator.getReason());
    }
    public boolean isValidGuarantorCriteria(FXAppraisalForm form){
        String[] PrivateEmployeeCriteria=null;
        String[] BusinessPersonCriteria=null;
        String[] FarmerCriteria=null;
        int OthersCriteria=0;
        try{
            ResourceBundle rb = ResourceBundleObject.getInstance();
            PrivateEmployeeCriteria = rb.getString("UBI_Guarantor_PrivateEmployeeCriteria").split("#");
            BusinessPersonCriteria = rb.getString("UBI_Guarantor_BusinessPersonCriteria").split("#");
            FarmerCriteria = rb.getString("UBI_Guarantor_FarmerCriteria").split("#");
            OthersCriteria = Integer.parseInt(rb.getString("UBI_Guarantor_OthersCriteria"));
        if(!form.getTypeOfApplication().equalsIgnoreCase("JLG")){
            logger.info("Application type Individual");
            if(UBILoanConstants.GuarantorType.Guarantor.toString().equalsIgnoreCase(form.getTypeOfGuarantor())){
                logger.info("Guarantor..........Type");
                if(form.getGuarantorProfessional().equalsIgnoreCase(UBILoanConstants.GuarantorProfession.GovernmentEmployee.toString()))
                {
                    logger.info("Govt Employee");
                    return true;
                }
                if(form.getGuarantorProfessional().equalsIgnoreCase(UBILoanConstants.GuarantorProfession.PrivateEmployee.toString()))
                {
                    logger.info("Private Employee");
                    int PrivateEmployeeSalary=0;
                    for (int i = 0; i < PrivateEmployeeCriteria.length; i++) {
                        String[] Criteria=PrivateEmployeeCriteria[i].split("\\|");
                        if (Integer.parseInt(form.getFX_Recommended_LoanAmount()) >Integer.parseInt(Criteria[1])) {
                            PrivateEmployeeSalary=Integer.parseInt(Criteria[0]);
                            break;
                        }
                    }
                    if(!(Integer.parseInt(form.getGuarantorIncomeOrAssertValue()) >=PrivateEmployeeSalary)){
                        status="E000";
                        reason="As per Guarantor Private Employee salary must be >="+PrivateEmployeeSalary;
                        logger.info(reason);
                        return false;
                    }
                }
                if(form.getGuarantorProfessional().equalsIgnoreCase(UBILoanConstants.GuarantorProfession.BusinessPerson.toString()))
                {
                    logger.info("Business");
                    int BusinessPersonAnnulIncome=0;
                    for (int i = 0; i < BusinessPersonCriteria.length; i++) {
                        String[] Criteria=BusinessPersonCriteria[i].split("\\|");
                        if (Integer.parseInt(form.getFX_Recommended_LoanAmount()) >Integer.parseInt(Criteria[1])) {
                            BusinessPersonAnnulIncome=Integer.parseInt(Criteria[0]);
                            break;
                        }
                    }
                    if(!(Integer.parseInt(form.getGuarantorIncomeOrAssertValue()) >=BusinessPersonAnnulIncome)){
                        status="E000";
                        reason="As per Guarantor Business person Annul Income must be >="+BusinessPersonAnnulIncome;
                        logger.info(reason);
                        return false;
                    }
                }
                if(form.getGuarantorProfessional().equalsIgnoreCase(UBILoanConstants.GuarantorProfession.Farmer.toString()))
                {
                    logger.info("Former");
                    int FarmerAcers=0;
                    for (int i = 0; i < FarmerCriteria.length; i++) {
                        String[] Criteria=FarmerCriteria[i].split("\\|");
                        if (Integer.parseInt(form.getFX_Recommended_LoanAmount()) >Integer.parseInt(Criteria[1])) {
                            FarmerAcers=Integer.parseInt(Criteria[0]);
                            break;
                        }
                    }
                    if(!(Integer.parseInt(form.getGuarantorIncomeOrAssertValue()) >=FarmerAcers)){
                        status="E000";
                        reason="As per Guarantor Farmer Acers must be >="+FarmerAcers;
                        logger.info(reason);
                        return false;
                    }
                }
                if(form.getGuarantorProfessional().equalsIgnoreCase(UBILoanConstants.GuarantorProfession.OtherSelfEmployed.toString()))
                {
                    logger.info("Other");
                    if(!(Integer.parseInt(form.getGuarantorIncomeOrAssertValue()) >=(OthersCriteria*Integer.parseInt(form.getLoanAmount())))){
                        status="E000";
                        reason="As per Guarantor Property value must be >="+(OthersCriteria*Integer.parseInt(form.getLoanAmount()));
                        logger.info(reason);
                        return false;
                    }
                }
            }else{
                logger.info("Co applicant..........Type");
            }
        }else{
            logger.info("Application type JLG");
        }
            logger.info(reason);
            return true;
        }catch(Exception e){
                e.printStackTrace();
                status="E000";
                reason="Error Occur while isValidGuarantorCriteria:"+e.getMessage();
                return false;
        }
    }
    public boolean isValidAppraisalForm(FXAppraisalForm form)throws UBILoanAppraisalExceptions{
        //Step1 Validations
        logger.info("Step 1 Validations Started...");
        if(form.getNo_of_Dependents()!=null){
           if(form.getNo_of_Dependents().length()>UBILoanAppraisalExceptions.errorMessages.get("E001").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E001",form.getNo_of_Dependents().length());
            } 
        }
        if(form.getNo_of_Adults()!=null){
           if(form.getNo_of_Adults().length()>UBILoanAppraisalExceptions.errorMessages.get("E002").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E002",form.getNo_of_Adults().length());
            } 
        }
        if(form.getNo_of_Children()!=null){
           if(form.getNo_of_Children().length()>UBILoanAppraisalExceptions.errorMessages.get("E003").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E003",form.getNo_of_Children().length());
            } 
        }
        if(form.getIsChildrenGoingToSchool()!=null){
           if(form.getIsChildrenGoingToSchool().length()>UBILoanAppraisalExceptions.errorMessages.get("E004").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E004",form.getIsChildrenGoingToSchool().length());
            } 
        }
        if(form.getLatest_House_Electricity_Payment()!=null){
           if(form.getLatest_House_Electricity_Payment().length()>UBILoanAppraisalExceptions.errorMessages.get("E005").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E005",form.getLatest_House_Electricity_Payment().length());
            } 
        }
        if(form.getHouse_Ownership()!=null){
           if(form.getHouse_Ownership().length()>UBILoanAppraisalExceptions.errorMessages.get("E006").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E006",form.getHouse_Ownership().length());
            } 
        }
        if(form.getOwned_Details()!=null){
           if(form.getOwned_Details().length()>UBILoanAppraisalExceptions.errorMessages.get("E007").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E007",form.getOwned_Details().length());
            } 
        }
        if(form.getResidingIn_CurrentHouse_Since()!=null){
           if(form.getResidingIn_CurrentHouse_Since().length()>UBILoanAppraisalExceptions.errorMessages.get("E008").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E008",form.getResidingIn_CurrentHouse_Since().length());
            } 
        }
        if(form.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication()!=null){
           if(form.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication().length()>UBILoanAppraisalExceptions.errorMessages.get("E009").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP1","E009",form.getIsClient_LivingIn_SameHouse_AsPer_LoanApplication().length());
            } 
        }
//        if (form.getHouseLoc_Latitude() == null || form.getHouseLoc_Latitude().equalsIgnoreCase("") || form.getHouseLoc_Latitude().equalsIgnoreCase("null")) {
//            status = "E000";
//            reason = "Missing HouseLoc_Latitude";
//            return false;
//        }
//        if (form.getHouseLoc_Longitude() == null || form.getHouseLoc_Longitude().equalsIgnoreCase("") || form.getHouseLoc_Longitude().equalsIgnoreCase("null")) {
//            status = "E000";
//            reason = "Missing HouseLoc_Longitude";
//            return false;
//        }
        logger.info("Step 1 Validations Success---");
        logger.info("Step 2 Validations Started...");
        if(form.getOriginal_Client_IdentityProof()!=null){
           if(form.getOriginal_Client_IdentityProof().length()>UBILoanAppraisalExceptions.errorMessages.get("E010").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP2","E010",form.getOriginal_Client_IdentityProof().length());
            } 
        }
        if(form.getOriginal_Client_AddressProof()!=null){
           if(form.getOriginal_Client_AddressProof().length()>UBILoanAppraisalExceptions.errorMessages.get("E011").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP2","E011",form.getOriginal_Client_AddressProof().length());
            } 
        }
        if(form.getOriginal_Client_OwnershipProof()!=null){
           if(form.getOriginal_Client_OwnershipProof().length()>UBILoanAppraisalExceptions.errorMessages.get("E012").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP2","E012",form.getOriginal_Client_OwnershipProof().length());
            } 
        }
        if(form.getOriginal_Client_UtilityBillsProof()!=null){
           if(form.getOriginal_Client_UtilityBillsProof().length()>UBILoanAppraisalExceptions.errorMessages.get("E013").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP2","E013",form.getOriginal_Client_UtilityBillsProof().length());
            } 
        }
        if(form.getOriginal_Guarantor_IdentityProof()!=null){
           if(form.getOriginal_Guarantor_IdentityProof().length()>UBILoanAppraisalExceptions.errorMessages.get("E014").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP2","E014",form.getOriginal_Guarantor_IdentityProof().length());
            } 
        }
        if(form.getOriginal_Guarantor_AddressProof()!=null){
           if(form.getOriginal_Guarantor_AddressProof().length()>UBILoanAppraisalExceptions.errorMessages.get("E015").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP2","E015",form.getOriginal_Guarantor_AddressProof().length());
            } 
        }                
        logger.info("Step 2 Validations Success---");
        logger.info("Step 3 Validations Started...");
        if(form.getHouseLoc_Ref1_Name()!=null){
           if(form.getHouseLoc_Ref1_Name().length()>UBILoanAppraisalExceptions.errorMessages.get("E016").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E016",form.getHouseLoc_Ref1_Name().length());
            } 
        }
        if(form.getHouseLoc_Ref1_Occupation()!=null){
           if(form.getHouseLoc_Ref1_Occupation().length()>UBILoanAppraisalExceptions.errorMessages.get("E017").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E017",form.getHouseLoc_Ref1_Occupation().length());
            } 
        }
        if(form.getHouseLoc_Ref1_Relation()!=null){
           if(form.getHouseLoc_Ref1_Relation().length()>UBILoanAppraisalExceptions.errorMessages.get("E018").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E018",form.getHouseLoc_Ref1_Relation().length());
            } 
        }
        if(form.getHouseLoc_Ref1_LengthOfTimeKnown()!=null){
           if(form.getHouseLoc_Ref1_LengthOfTimeKnown().length()>UBILoanAppraisalExceptions.errorMessages.get("E019").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E019",form.getHouseLoc_Ref1_LengthOfTimeKnown().length());
            } 
        }
        if(form.getHouseLoc_Ref1_Feedback()!=null){
           if(form.getHouseLoc_Ref1_Feedback().length()>UBILoanAppraisalExceptions.errorMessages.get("E020").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E020",form.getHouseLoc_Ref1_Feedback().length());
            } 
        }
        if(form.getHouseLoc_Ref2_Name()!=null){
           if(form.getHouseLoc_Ref2_Name().length()>UBILoanAppraisalExceptions.errorMessages.get("E021").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E021",form.getHouseLoc_Ref2_Name().length());
            } 
        }
        if(form.getHouseLoc_Ref2_Occupation()!=null){
           if(form.getHouseLoc_Ref2_Occupation().length()>UBILoanAppraisalExceptions.errorMessages.get("E017").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E017",form.getHouseLoc_Ref2_Occupation().length());
            } 
        }
        if(form.getHouseLoc_Ref2_Relation()!=null){
           if(form.getHouseLoc_Ref2_Relation().length()>UBILoanAppraisalExceptions.errorMessages.get("E018").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E018",form.getHouseLoc_Ref2_Relation().length());
            } 
        }
        if(form.getHouseLoc_Ref2_LengthOfTimeKnown()!=null){
           if(form.getHouseLoc_Ref2_LengthOfTimeKnown().length()>UBILoanAppraisalExceptions.errorMessages.get("E019").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E019",form.getHouseLoc_Ref2_LengthOfTimeKnown().length());
            } 
        }
        if(form.getHouseLoc_Ref2_Feedback()!=null){
           if(form.getHouseLoc_Ref2_Feedback().length()>UBILoanAppraisalExceptions.errorMessages.get("E020").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP3","E020",form.getHouseLoc_Ref2_Feedback().length());
            } 
        }
        logger.info("Step 3 Validations Success---");
        logger.info("Step 4 Validations Started...");
        if(form.getBusinessLoc_Ref1_Name()!=null){
           if(form.getBusinessLoc_Ref1_Name().length()>UBILoanAppraisalExceptions.errorMessages.get("E016").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E016",form.getBusinessLoc_Ref1_Name().length());
            } 
        }
        if(form.getBusinessLoc_Ref1_Occupation()!=null){
           if(form.getBusinessLoc_Ref1_Occupation().length()>UBILoanAppraisalExceptions.errorMessages.get("E017").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E017",form.getBusinessLoc_Ref1_Occupation().length());
            } 
        }
        if(form.getBusinessLoc_Ref1_Relation()!=null){
           if(form.getBusinessLoc_Ref1_Relation().length()>UBILoanAppraisalExceptions.errorMessages.get("E018").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E018",form.getBusinessLoc_Ref1_Relation().length());
            } 
        }
        if(form.getBusinessLoc_Ref1_LengthOfTimeKnown()!=null){
           if(form.getBusinessLoc_Ref1_LengthOfTimeKnown().length()>UBILoanAppraisalExceptions.errorMessages.get("E019").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E019",form.getBusinessLoc_Ref1_LengthOfTimeKnown().length());
            } 
        }
        if(form.getBusinessLoc_Ref1_Feedback()!=null){
           if(form.getBusinessLoc_Ref1_Feedback().length()>UBILoanAppraisalExceptions.errorMessages.get("E020").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E020",form.getBusinessLoc_Ref1_Feedback().length());
            } 
        }
        if(form.getBusinessLoc_Ref2_Name()!=null){
           if(form.getBusinessLoc_Ref2_Name().length()>UBILoanAppraisalExceptions.errorMessages.get("E021").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E021",form.getBusinessLoc_Ref2_Name().length());
            } 
        }
        if(form.getBusinessLoc_Ref2_Occupation()!=null){
           if(form.getBusinessLoc_Ref2_Occupation().length()>UBILoanAppraisalExceptions.errorMessages.get("E017").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E017",form.getBusinessLoc_Ref2_Occupation().length());
            } 
        }
        if(form.getBusinessLoc_Ref2_Relation()!=null){
           if(form.getBusinessLoc_Ref2_Relation().length()>UBILoanAppraisalExceptions.errorMessages.get("E018").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E018",form.getBusinessLoc_Ref2_Relation().length());
            } 
        }
        if(form.getBusinessLoc_Ref2_LengthOfTimeKnown()!=null){
           if(form.getBusinessLoc_Ref2_LengthOfTimeKnown().length()>UBILoanAppraisalExceptions.errorMessages.get("E019").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E019",form.getBusinessLoc_Ref2_LengthOfTimeKnown().length());
            } 
        }
        if(form.getBusinessLoc_Ref2_Feedback()!=null){
           if(form.getBusinessLoc_Ref2_Feedback().length()>UBILoanAppraisalExceptions.errorMessages.get("E020").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP4","E020",form.getBusinessLoc_Ref2_Feedback().length());
            } 
        }
//        if (form.getBusinessLoc_Latitude() == null || form.getBusinessLoc_Latitude().equalsIgnoreCase("") || form.getBusinessLoc_Latitude().equalsIgnoreCase("null")) {
//            status = "E000";
//            reason = "Missing BusinessLoc_Latitude";
//            return false;
//        }
//        if (form.getBusinessLoc_Longitude() == null || form.getBusinessLoc_Longitude().equalsIgnoreCase("") || form.getBusinessLoc_Longitude().equalsIgnoreCase("null")) {
//            status = "E000";
//            reason = "Missing BusinessLoc_Longitude";
//            return false;
//        }
        logger.info("Step 4 Validations Success---");
        logger.info("Step 5 Validations Started...");
        if(form.getSupplier1_Name()!=null){
           if(form.getSupplier1_Name().length()>UBILoanAppraisalExceptions.errorMessages.get("E022").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E022",form.getSupplier1_Name().length());
            } 
        }
        if(form.getSupplier1_MobileNo()!=null){
           if(form.getSupplier1_MobileNo().length()>UBILoanAppraisalExceptions.errorMessages.get("E023").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E023",form.getSupplier1_MobileNo().length());
            } 
        }
        if(form.getSupplier1_FrequencyOfPurchasesPerYr()!=null){
           if(form.getSupplier1_FrequencyOfPurchasesPerYr().length()>UBILoanAppraisalExceptions.errorMessages.get("E024").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E024",form.getSupplier1_FrequencyOfPurchasesPerYr().length());
            } 
        }
        if(form.getSupplier1_ClientSinceKnow()!=null){
           if(form.getSupplier1_ClientSinceKnow().length()>UBILoanAppraisalExceptions.errorMessages.get("E025").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E025",form.getSupplier1_ClientSinceKnow().length());
            } 
        }
        if(form.getSupplier1_AvgPurchase_EachTime()!=null){
           if(form.getSupplier1_AvgPurchase_EachTime().length()>UBILoanAppraisalExceptions.errorMessages.get("E026").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E026",form.getSupplier1_AvgPurchase_EachTime().length());
            } 
        }
        if(form.getSupplier1_Feedback()!=null){
           if(form.getSupplier1_Feedback().length()>UBILoanAppraisalExceptions.errorMessages.get("E020").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E020",form.getSupplier1_Feedback().length());
            } 
        }
        if(form.getSupplier2_Name()!=null){
           if(form.getSupplier2_Name().length()>UBILoanAppraisalExceptions.errorMessages.get("E027").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E027",form.getSupplier2_Name().length());
            } 
        }
        if(form.getSupplier2_MobileNo()!=null){
           if(form.getSupplier2_MobileNo().length()>UBILoanAppraisalExceptions.errorMessages.get("E023").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E023",form.getSupplier2_MobileNo().length());
            } 
        }
        if(form.getSupplier2_FrequencyOfPurchasesPerYr()!=null){
           if(form.getSupplier2_FrequencyOfPurchasesPerYr().length()>UBILoanAppraisalExceptions.errorMessages.get("E024").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E024",form.getSupplier2_FrequencyOfPurchasesPerYr().length());
            } 
        }
        if(form.getSupplier2_ClientSinceKnow()!=null){
           if(form.getSupplier2_ClientSinceKnow().length()>UBILoanAppraisalExceptions.errorMessages.get("E025").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E025",form.getSupplier2_ClientSinceKnow().length());
            } 
        }
        if(form.getSupplier2_AvgPurchase_EachTime()!=null){
           if(form.getSupplier2_AvgPurchase_EachTime().length()>UBILoanAppraisalExceptions.errorMessages.get("E026").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E026",form.getSupplier2_AvgPurchase_EachTime().length());
            } 
        }
        if(form.getSupplier2_Feedback()!=null){
           if(form.getSupplier2_Feedback().length()>UBILoanAppraisalExceptions.errorMessages.get("E020").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP5","E020",form.getSupplier2_Feedback().length());
            } 
        }
        logger.info("Step 5 Validations Success---");
        logger.info("Step 6 Validations Started...");
        if(form.getNo_Of_FullTime_FamilyMembers_AsEmp()!=null){
           if(form.getNo_Of_FullTime_FamilyMembers_AsEmp().length()>UBILoanAppraisalExceptions.errorMessages.get("E028").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP6","E028",form.getNo_Of_FullTime_FamilyMembers_AsEmp().length());
            } 
        }
        if(form.getNo_Of_FullTime_EmpOrWorkers()!=null){
           if(form.getNo_Of_FullTime_EmpOrWorkers().length()>UBILoanAppraisalExceptions.errorMessages.get("E029").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP6","E029",form.getNo_Of_FullTime_EmpOrWorkers().length());
            } 
        }
        if(form.getNo_Of_PartTime_FamilyMembers_AsEmp()!=null){
           if(form.getNo_Of_PartTime_FamilyMembers_AsEmp().length()>UBILoanAppraisalExceptions.errorMessages.get("E030").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP6","E030",form.getNo_Of_PartTime_FamilyMembers_AsEmp().length());
            } 
        }
        if(form.getNo_Of_PartTime_EmpOrWorkers()!=null){
           if(form.getNo_Of_PartTime_EmpOrWorkers().length()>UBILoanAppraisalExceptions.errorMessages.get("E031").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP6","E031",form.getNo_Of_PartTime_EmpOrWorkers().length());
            } 
        }
        logger.info("Step 6 Validations Success---");
        logger.info("Step 7 Validations Started...");
        if(form.getBusiness_Relocation_Risk()!=null){
           if(form.getBusiness_Relocation_Risk().length()>UBILoanAppraisalExceptions.errorMessages.get("E032").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E032",form.getBusiness_Relocation_Risk().length());
            } 
        }
        if(form.getBusiness_ManagedBy()!=null){
           if(form.getBusiness_ManagedBy().length()>UBILoanAppraisalExceptions.errorMessages.get("E033").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E033",form.getBusiness_ManagedBy().length());
            } 
        }
        if(form.getIsBorrower_having_valid_BusinessDocuments()!=null){
           if(form.getIsBorrower_having_valid_BusinessDocuments().length()>UBILoanAppraisalExceptions.errorMessages.get("E034").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E034",form.getIsBorrower_having_valid_BusinessDocuments().length());
            } 
        }
        if(form.getLevel_Of_Formalisation()!=null){
           if(form.getLevel_Of_Formalisation().length()>UBILoanAppraisalExceptions.errorMessages.get("E035").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E035",form.getLevel_Of_Formalisation().length());
            } 
        }
        if(form.getMarket_Reputation()!=null){
           if(form.getMarket_Reputation().length()>UBILoanAppraisalExceptions.errorMessages.get("E036").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E036",form.getMarket_Reputation().length());
            } 
        }
        if(form.getSocial_Reputation()!=null){
           if(form.getSocial_Reputation().length()>UBILoanAppraisalExceptions.errorMessages.get("E037").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E037",form.getSocial_Reputation().length());
            } 
        }
        if(form.getLatest_Shop_Electricity_Payment()!=null){
           if(form.getLatest_Shop_Electricity_Payment().length()>UBILoanAppraisalExceptions.errorMessages.get("E038").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E038",form.getLatest_Shop_Electricity_Payment().length());
            } 
        }
        if(form.getHousekeeping_Of_BusinessPremises()!=null){
           if(form.getHousekeeping_Of_BusinessPremises().length()>UBILoanAppraisalExceptions.errorMessages.get("E039").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E039",form.getHousekeeping_Of_BusinessPremises().length());
            } 
        }
        if(form.getBusiness_PurchaseRecords()!=null){
           if(form.getBusiness_PurchaseRecords().length()>UBILoanAppraisalExceptions.errorMessages.get("E040").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E040",form.getBusiness_PurchaseRecords().length());
            } 
        }
        if(form.getBusiness_SalesRecords()!=null){
           if(form.getBusiness_SalesRecords().length()>UBILoanAppraisalExceptions.errorMessages.get("E041").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E041",form.getBusiness_SalesRecords().length());
            } 
        }
        if(form.getPreferred_RepaymentMode()!=null){
           if(form.getPreferred_RepaymentMode().length()>UBILoanAppraisalExceptions.errorMessages.get("E042").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP7","E042",form.getPreferred_RepaymentMode().length());
            } 
        }     
        logger.info("Step 7 Validations Success---");
        logger.info("Step 8 Validations Started...");
        if(form.getMonthly_Main_BusinessSales()!=null){
           if(form.getMonthly_Main_BusinessSales().length()>UBILoanAppraisalExceptions.errorMessages.get("E043").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E043",form.getMonthly_Main_BusinessSales().length());
            } 
        }
        if(form.getMonthly_Other_BusinessSales1()!=null){
           if(form.getMonthly_Other_BusinessSales1().length()>UBILoanAppraisalExceptions.errorMessages.get("E044").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E044",form.getMonthly_Other_BusinessSales1().length());
            } 
        } 
        if(form.getMonthly_Other_BusinessSales2()!=null){
           if(form.getMonthly_Other_BusinessSales2().length()>UBILoanAppraisalExceptions.errorMessages.get("E045").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E045",form.getMonthly_Other_BusinessSales2().length());
            } 
        } 
        if(form.getMonthly_InputCost_For_MainBusinessExpenditure()!=null){
           if(form.getMonthly_InputCost_For_MainBusinessExpenditure().length()>UBILoanAppraisalExceptions.errorMessages.get("E046").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E046",form.getMonthly_InputCost_For_MainBusinessExpenditure().length());
            } 
        }
        if(form.getMonthly_InputCost_For_OtherBusinessExpenditure()!=null){
           if(form.getMonthly_InputCost_For_OtherBusinessExpenditure().length()>UBILoanAppraisalExceptions.errorMessages.get("E047").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E047",form.getMonthly_InputCost_For_OtherBusinessExpenditure().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Salaries()!=null){
           if(form.getMonthly_BusinessExpenditure_Salaries().length()>UBILoanAppraisalExceptions.errorMessages.get("E048").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E048",form.getMonthly_BusinessExpenditure_Salaries().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Rent()!=null){
           if(form.getMonthly_BusinessExpenditure_Rent().length()>UBILoanAppraisalExceptions.errorMessages.get("E049").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E049",form.getMonthly_BusinessExpenditure_Rent().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Utilities()!=null){
           if(form.getMonthly_BusinessExpenditure_Utilities().length()>UBILoanAppraisalExceptions.errorMessages.get("E050").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E050",form.getMonthly_BusinessExpenditure_Utilities().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Electricity()!=null){
           if(form.getMonthly_BusinessExpenditure_Electricity().length()>UBILoanAppraisalExceptions.errorMessages.get("E051").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E051",form.getMonthly_BusinessExpenditure_Electricity().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Water()!=null){
           if(form.getMonthly_BusinessExpenditure_Water().length()>UBILoanAppraisalExceptions.errorMessages.get("E052").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E052",form.getMonthly_BusinessExpenditure_Water().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Telephone()!=null){
           if(form.getMonthly_BusinessExpenditure_Telephone().length()>UBILoanAppraisalExceptions.errorMessages.get("E053").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E053",form.getMonthly_BusinessExpenditure_Telephone().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Internet()!=null){
           if(form.getMonthly_BusinessExpenditure_Internet().length()>UBILoanAppraisalExceptions.errorMessages.get("E054").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E054",form.getMonthly_BusinessExpenditure_Internet().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Cable()!=null){
           if(form.getMonthly_BusinessExpenditure_Cable().length()>UBILoanAppraisalExceptions.errorMessages.get("E055").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E055",form.getMonthly_BusinessExpenditure_Cable().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Transportation()!=null){
           if(form.getMonthly_BusinessExpenditure_Transportation().length()>UBILoanAppraisalExceptions.errorMessages.get("E056").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E056",form.getMonthly_BusinessExpenditure_Transportation().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_ShopInsurance()!=null){
           if(form.getMonthly_BusinessExpenditure_ShopInsurance().length()>UBILoanAppraisalExceptions.errorMessages.get("E057").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E057",form.getMonthly_BusinessExpenditure_ShopInsurance().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Tax()!=null){
           if(form.getMonthly_BusinessExpenditure_Tax().length()>UBILoanAppraisalExceptions.errorMessages.get("E058").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E058",form.getMonthly_BusinessExpenditure_Tax().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_Maintenance()!=null){
           if(form.getMonthly_BusinessExpenditure_Maintenance().length()>UBILoanAppraisalExceptions.errorMessages.get("E059").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E059",form.getMonthly_BusinessExpenditure_Maintenance().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_LoanRepayments()!=null){
           if(form.getMonthly_BusinessExpenditure_LoanRepayments().length()>UBILoanAppraisalExceptions.errorMessages.get("E060").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E060",form.getMonthly_BusinessExpenditure_LoanRepayments().length());
            } 
        }
        if(form.getMonthly_BusinessExpenditure_OtherExpenses()!=null){
           if(form.getMonthly_BusinessExpenditure_OtherExpenses().length()>UBILoanAppraisalExceptions.errorMessages.get("E061").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP8","E061",form.getMonthly_BusinessExpenditure_OtherExpenses().length());
            } 
        }
        logger.info("Step 8 Validations Success---");
        logger.info("Step 9 Validations Started...");
        if(form.getMonthly_Household_Income()!=null){
           if(form.getMonthly_Household_Income().length()>UBILoanAppraisalExceptions.errorMessages.get("E062").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E062",form.getMonthly_Household_Income().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Goods()!=null){
           if(form.getMonthly_HouseholdExpenses_Goods().length()>UBILoanAppraisalExceptions.errorMessages.get("E063").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E063",form.getMonthly_HouseholdExpenses_Goods().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Rent()!=null){
           if(form.getMonthly_HouseholdExpenses_Rent().length()>UBILoanAppraisalExceptions.errorMessages.get("E049").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E049",form.getMonthly_HouseholdExpenses_Rent().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_AvgMedicine()!=null){
           if(form.getMonthly_HouseholdExpenses_AvgMedicine().length()>UBILoanAppraisalExceptions.errorMessages.get("E064").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E064",form.getMonthly_HouseholdExpenses_AvgMedicine().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Education()!=null){
           if(form.getMonthly_HouseholdExpenses_Education().length()>UBILoanAppraisalExceptions.errorMessages.get("E065").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E065",form.getMonthly_HouseholdExpenses_Education().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Electricity()!=null){
           if(form.getMonthly_HouseholdExpenses_Electricity().length()>UBILoanAppraisalExceptions.errorMessages.get("E051").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E051",form.getMonthly_HouseholdExpenses_Electricity().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Water()!=null){
           if(form.getMonthly_HouseholdExpenses_Water().length()>UBILoanAppraisalExceptions.errorMessages.get("E052").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E052",form.getMonthly_HouseholdExpenses_Water().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Cable()!=null){
           if(form.getMonthly_HouseholdExpenses_Cable().length()>UBILoanAppraisalExceptions.errorMessages.get("E055").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E055",form.getMonthly_HouseholdExpenses_Cable().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Communication()!=null){
           if(form.getMonthly_HouseholdExpenses_Communication().length()>UBILoanAppraisalExceptions.errorMessages.get("E066").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E066",form.getMonthly_HouseholdExpenses_Communication().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Transportation()!=null){
           if(form.getMonthly_HouseholdExpenses_Transportation().length()>UBILoanAppraisalExceptions.errorMessages.get("E067").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E067",form.getMonthly_HouseholdExpenses_Transportation().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_HealthInsurance()!=null){
           if(form.getMonthly_HouseholdExpenses_HealthInsurance().length()>UBILoanAppraisalExceptions.errorMessages.get("E068").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E068",form.getMonthly_HouseholdExpenses_HealthInsurance().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_LifeInsurance()!=null){
           if(form.getMonthly_HouseholdExpenses_LifeInsurance().length()>UBILoanAppraisalExceptions.errorMessages.get("E069").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E069",form.getMonthly_HouseholdExpenses_LifeInsurance().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_AccidentInsurance()!=null){
           if(form.getMonthly_HouseholdExpenses_AccidentInsurance().length()>UBILoanAppraisalExceptions.errorMessages.get("E070").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E070",form.getMonthly_HouseholdExpenses_AccidentInsurance().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Savings()!=null){
           if(form.getMonthly_HouseholdExpenses_Savings().length()>UBILoanAppraisalExceptions.errorMessages.get("E071").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E071",form.getMonthly_HouseholdExpenses_Savings().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_FinanSupportToRelatives()!=null){
           if(form.getMonthly_HouseholdExpenses_FinanSupportToRelatives().length()>UBILoanAppraisalExceptions.errorMessages.get("E072").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E072",form.getMonthly_HouseholdExpenses_FinanSupportToRelatives().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_LoanRepayments()!=null){
           if(form.getMonthly_HouseholdExpenses_LoanRepayments().length()>UBILoanAppraisalExceptions.errorMessages.get("E060").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E060",form.getMonthly_HouseholdExpenses_LoanRepayments().length());
            } 
        }
        if(form.getMonthly_HouseholdExpenses_Other()!=null){
           if(form.getMonthly_HouseholdExpenses_Other().length()>UBILoanAppraisalExceptions.errorMessages.get("E061").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP9","E061",form.getMonthly_HouseholdExpenses_Other().length());
            } 
        }
        logger.info("Step 9 Validations Success---");
        logger.info("Step 10 Validations Started...");
        if(form.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR()!=null){
           if(form.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR().length()>UBILoanAppraisalExceptions.errorMessages.get("E073").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP10","E073",form.getMonthly_HouseholdExpenses_PreferredEMIByCustomerToCSR().length());
            } 
        }
        logger.info("Step 10 Validations Success---");
        logger.info("Step 11 Validations Started...");
        logger.info("Step 11 Validations Success---");
        logger.info("Step 12 Validations Started...");
        if(form.getBusinessSector()!=null){
           if(form.getBusinessSector().length()>UBILoanAppraisalExceptions.errorMessages.get("E074").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E074",form.getBusinessSector().length());
            } 
        }
        if(form.getBusinessPremise_Ownership()!=null){
           if(form.getBusinessPremise_Ownership().length()>UBILoanAppraisalExceptions.errorMessages.get("E075").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E075",form.getBusinessPremise_Ownership().length());
            } 
        }
        if(form.getIfRented_Since_HowManyYears()!=null){
           if(form.getIfRented_Since_HowManyYears().length()>UBILoanAppraisalExceptions.errorMessages.get("E076").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E076",form.getIfRented_Since_HowManyYears().length());
            } 
        }
        if(form.getBusinessLocation()!=null){
           if(form.getBusinessLocation().length()>UBILoanAppraisalExceptions.errorMessages.get("E077").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E077",form.getBusinessLocation().length());
            } 
        }
        if(form.getLoanPurpose()!=null){
           if(form.getLoanPurpose().length()>UBILoanAppraisalExceptions.errorMessages.get("E078").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E078",form.getLoanPurpose().length());
            } 
        }
        if(form.getAlternateIncome()!=null){
           if(form.getAlternateIncome().length()>UBILoanAppraisalExceptions.errorMessages.get("E079").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E079",form.getAlternateIncome().length());
            } 
        }
        if(form.getBankingTransactions()!=null){
           if(form.getBankingTransactions().length()>UBILoanAppraisalExceptions.errorMessages.get("E080").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E080",form.getBankingTransactions().length());
            } 
        }
        if(form.getCreditBeureau_History()!=null){
           if(form.getCreditBeureau_History().length()>UBILoanAppraisalExceptions.errorMessages.get("E081").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP12","E081",form.getCreditBeureau_History().length());
            } 
        }
        logger.info("Step 12 Validations Success---");
        logger.info("Step 13 Validations Started...");
        if(form.getGuarantorName()!=null){
           if(form.getGuarantorName().length()>UBILoanAppraisalExceptions.errorMessages.get("E086").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E086",form.getGuarantorName().length());
            } 
        }
        if(form.getGuarantorContactNo()!=null){
           if(form.getGuarantorContactNo().length()>UBILoanAppraisalExceptions.errorMessages.get("E087").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E087",form.getGuarantorContactNo().length());
            } 
        }
        if(form.getGuarantorRelationshipWithApplicant()!=null){
           if(form.getGuarantorRelationshipWithApplicant().length()>UBILoanAppraisalExceptions.errorMessages.get("E088").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E088",form.getGuarantorRelationshipWithApplicant().length());
            } 
        }
        if(form.getGuarantorCurrentAddressHNo()!=null){
           if(form.getGuarantorCurrentAddressHNo().length()>UBILoanAppraisalExceptions.errorMessages.get("E089").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E089",form.getGuarantorCurrentAddressHNo().length());
            } 
        }
        if(form.getGuarantorCurrentAddressFloor()!=null){
           if(form.getGuarantorCurrentAddressFloor().length()>UBILoanAppraisalExceptions.errorMessages.get("E090").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E090",form.getGuarantorCurrentAddressFloor().length());
            } 
        }
        if(form.getGuarantorCurrentAddressStreet()!=null){
           if(form.getGuarantorCurrentAddressStreet().length()>UBILoanAppraisalExceptions.errorMessages.get("E091").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E091",form.getGuarantorCurrentAddressStreet().length());
            } 
        }
        if(form.getGuarantorCurrentAddressLocality()!=null){
           if(form.getGuarantorCurrentAddressLocality().length()>UBILoanAppraisalExceptions.errorMessages.get("E092").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E092",form.getGuarantorCurrentAddressLocality().length());
            } 
        }
        if(form.getGuarantorCurrentAddressLandmark()!=null){
           if(form.getGuarantorCurrentAddressLandmark().length()>UBILoanAppraisalExceptions.errorMessages.get("E093").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E093",form.getGuarantorCurrentAddressLandmark().length());
            } 
        }
        if(form.getGuarantorCurrentAddressPlace()!=null){
           if(form.getGuarantorCurrentAddressPlace().length()>UBILoanAppraisalExceptions.errorMessages.get("E094").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E094",form.getGuarantorCurrentAddressPlace().length());
            } 
        }
        if(form.getGuarantorCurrentAddressDist()!=null){
           if(form.getGuarantorCurrentAddressDist().length()>UBILoanAppraisalExceptions.errorMessages.get("E095").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E095",form.getGuarantorCurrentAddressDist().length());
            } 
        }
        if(form.getGuarantorCurrentAddressPin()!=null){
           if(form.getGuarantorCurrentAddressPin().length()>UBILoanAppraisalExceptions.errorMessages.get("E096").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E096",form.getGuarantorCurrentAddressPin().length());
            } 
        }
        if(form.getGuarantorBusinessAddressShopName()!=null){
           if(form.getGuarantorBusinessAddressShopName().length()>UBILoanAppraisalExceptions.errorMessages.get("E097").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E097",form.getGuarantorBusinessAddressShopName().length());
            } 
        }
        if(form.getGuarantorBusinessAddressHNo()!=null){
           if(form.getGuarantorBusinessAddressHNo().length()>UBILoanAppraisalExceptions.errorMessages.get("E089").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E089",form.getGuarantorBusinessAddressHNo().length());
            } 
        }
        if(form.getGuarantorBusinessAddressFloor()!=null){
           if(form.getGuarantorBusinessAddressFloor().length()>UBILoanAppraisalExceptions.errorMessages.get("E090").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E090",form.getGuarantorBusinessAddressFloor().length());
            } 
        }
        if(form.getGuarantorBusinessAddressStreet()!=null){
           if(form.getGuarantorBusinessAddressStreet().length()>UBILoanAppraisalExceptions.errorMessages.get("E091").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E091",form.getGuarantorBusinessAddressStreet().length());
            } 
        }
        if(form.getGuarantorBusinessAddressLocality()!=null){
           if(form.getGuarantorBusinessAddressLocality().length()>UBILoanAppraisalExceptions.errorMessages.get("E092").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E092",form.getGuarantorBusinessAddressLocality().length());
            } 
        }
        if(form.getGuarantorBusinessAddressLandmark()!=null){
           if(form.getGuarantorBusinessAddressLandmark().length()>UBILoanAppraisalExceptions.errorMessages.get("E093").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E093",form.getGuarantorBusinessAddressLandmark().length());
            } 
        }
        if(form.getGuarantorBusinessAddressPlace()!=null){
           if(form.getGuarantorBusinessAddressPlace().length()>UBILoanAppraisalExceptions.errorMessages.get("E094").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E094",form.getGuarantorBusinessAddressPlace().length());
            } 
        }
        if(form.getGuarantorBusinessAddressDist()!=null){
           if(form.getGuarantorBusinessAddressDist().length()>UBILoanAppraisalExceptions.errorMessages.get("E095").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E095",form.getGuarantorBusinessAddressDist().length());
            } 
        }
        if(form.getGuarantorBusinessAddressPin()!=null){
           if(form.getGuarantorBusinessAddressPin().length()>UBILoanAppraisalExceptions.errorMessages.get("E096").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E096",form.getGuarantorBusinessAddressPin().length());
            } 
        }
        if(form.getGuarantorPermanentAddressHNo()!=null){
           if(form.getGuarantorPermanentAddressHNo().length()>UBILoanAppraisalExceptions.errorMessages.get("E089").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E089",form.getGuarantorPermanentAddressHNo().length());
            } 
        }
        if(form.getGuarantorPermanentAddressFloor()!=null){
           if(form.getGuarantorPermanentAddressFloor().length()>UBILoanAppraisalExceptions.errorMessages.get("E090").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E090",form.getGuarantorPermanentAddressFloor().length());
            } 
        }
        if(form.getGuarantorPermanentAddressStreet()!=null){
           if(form.getGuarantorPermanentAddressStreet().length()>UBILoanAppraisalExceptions.errorMessages.get("E091").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E091",form.getGuarantorPermanentAddressStreet().length());
            } 
        }
        if(form.getGuarantorPermanentAddressLocality()!=null){
           if(form.getGuarantorPermanentAddressLocality().length()>UBILoanAppraisalExceptions.errorMessages.get("E092").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E092",form.getGuarantorPermanentAddressLocality().length());
            } 
        }
        if(form.getGuarantorPermanentAddressLandmark()!=null){
           if(form.getGuarantorPermanentAddressLandmark().length()>UBILoanAppraisalExceptions.errorMessages.get("E093").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E093",form.getGuarantorPermanentAddressLandmark().length());
            } 
        }
        if(form.getGuarantorPermanentAddressPlace()!=null){
           if(form.getGuarantorPermanentAddressPlace().length()>UBILoanAppraisalExceptions.errorMessages.get("E094").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E094",form.getGuarantorPermanentAddressPlace().length());
            } 
        }
        if(form.getGuarantorPermanentAddressDist()!=null){
           if(form.getGuarantorPermanentAddressDist().length()>UBILoanAppraisalExceptions.errorMessages.get("E095").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E095",form.getGuarantorPermanentAddressDist().length());
            } 
        }
        if(form.getGuarantorPermanentAddressPin()!=null){
           if(form.getGuarantorPermanentAddressPin().length()>UBILoanAppraisalExceptions.errorMessages.get("E096").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP13","E096",form.getGuarantorPermanentAddressPin().length());
            } 
        }
        logger.info("Step 13 Validations Success---");
        logger.info("Step 14 Validations Started...");
        if(form.getFX_Appraisal_Comments()!=null){
           if(form.getFX_Appraisal_Comments().length()>UBILoanAppraisalExceptions.errorMessages.get("E082").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP14","E082",form.getFX_Appraisal_Comments().length());
            } 
        }
        if(form.getFX_Recommended_LoanAmount()!=null){
           if(form.getFX_Recommended_LoanAmount().length()>UBILoanAppraisalExceptions.errorMessages.get("E083").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP14","E083",form.getFX_Recommended_LoanAmount().length());
            } 
        }
        if(form.getFX_Recommended_InstalmentAmount()!=null){
           if(form.getFX_Recommended_InstalmentAmount().length()>UBILoanAppraisalExceptions.errorMessages.get("E084").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP14","E084",form.getFX_Recommended_InstalmentAmount().length());
            } 
        }
        if(form.getFX_Recommended_NoOfMonths()!=null){
           if(form.getFX_Recommended_NoOfMonths().length()>UBILoanAppraisalExceptions.errorMessages.get("E085").getLimit()){
               throw new UBILoanAppraisalExceptions("STEP14","E085",form.getFX_Recommended_NoOfMonths().length());
            } 
        }
        logger.info("Step 14 Validations Success---");
        if("101".equalsIgnoreCase(form.getProductCode())){
            logger.info("Step 15 Validations Started...");
            if (form.getNameOfTheAccount() != null) {
                if (form.getNameOfTheAccount().length() > UBILoanAppraisalExceptions.errorMessages.get("E098").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E098", form.getNameOfTheAccount().length());
                }
            }
            if (form.getGeneralConstitution() != null) {
                if (form.getGeneralConstitution().length() > UBILoanAppraisalExceptions.errorMessages.get("E099").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E099", form.getGeneralConstitution().length());
                }
            }
            if (form.getBookDebtOrganizationCode() != null) {
                if (form.getBookDebtOrganizationCode().length() > UBILoanAppraisalExceptions.errorMessages.get("E100").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E100", form.getBookDebtOrganizationCode().length());
                }
            }
            if (form.getOccupationActivityCode() != null) {
                if (form.getOccupationActivityCode().length() > UBILoanAppraisalExceptions.errorMessages.get("E101").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E101", form.getOccupationActivityCode().length());
                }
            }
            if (form.getSectorCode() != null) {
                if (form.getSectorCode().length() > UBILoanAppraisalExceptions.errorMessages.get("E102").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E102", form.getSectorCode().length());
                }
            }
            if (form.getFullAddressOfTheService() != null) {
                if (form.getFullAddressOfTheService().length() > UBILoanAppraisalExceptions.errorMessages.get("E103").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E103", form.getFullAddressOfTheService().length());
                }
            }
            if (form.getPhoneNumber() != null) {
                if (form.getPhoneNumber().length() > UBILoanAppraisalExceptions.errorMessages.get("E104").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E104", form.getPhoneNumber().length());
                }
            }
            if (form.getLandLine() != null) {
                if (form.getLandLine().length() > UBILoanAppraisalExceptions.errorMessages.get("E105").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E105", form.getLandLine().length());
                }
            }
            if (form.getDateOfRegistration() != null) {
                if (form.getDateOfRegistration().length() > UBILoanAppraisalExceptions.errorMessages.get("E106").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E106", form.getDateOfRegistration().length());
                }
            }
            if (form.getPartner1Name() != null) {
                if (form.getPartner1Name().length() > UBILoanAppraisalExceptions.errorMessages.get("E107").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E107", form.getPartner1Name().length());
                }
            }
            if (form.getPartner1FatherOrHusbandName() != null) {
                if (form.getPartner1FatherOrHusbandName().length() > UBILoanAppraisalExceptions.errorMessages.get("E108").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E108", form.getPartner1FatherOrHusbandName().length());
                }
            }
            if (form.getPartner1DateOfBirth() != null) {
                if (form.getPartner1DateOfBirth().length() > UBILoanAppraisalExceptions.errorMessages.get("E109").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E109", form.getPartner1DateOfBirth().length());
                }
            }
            if (form.getPartner1ResidenceOwnedOrNot() != null) {
                if (form.getPartner1ResidenceOwnedOrNot().length() > UBILoanAppraisalExceptions.errorMessages.get("E110").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E110", form.getPartner1ResidenceOwnedOrNot().length());
                }
            }
            if (form.getPartner1PhoneNumber() != null) {
                if (form.getPartner1PhoneNumber().length() > UBILoanAppraisalExceptions.errorMessages.get("E111").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E111", form.getPartner1PhoneNumber().length());
                }
            }
            if (form.getPartner1Sex() != null) {
                if (form.getPartner1Sex().length() > UBILoanAppraisalExceptions.errorMessages.get("E112").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E112", form.getPartner1Sex().length());
                }
            }
            if (form.getPartner1PANNumber() != null) {
                if (form.getPartner1PANNumber().length() > UBILoanAppraisalExceptions.errorMessages.get("E113").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E113", form.getPartner1PANNumber().length());
                }
            }
            if (form.getPartner1FullAddress() != null) {
                if (form.getPartner1FullAddress().length() > UBILoanAppraisalExceptions.errorMessages.get("E114").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E114", form.getPartner1FullAddress().length());
                }
            }
            if (form.getPartner1NetWorth() != null) {
                if (form.getPartner1NetWorth().length() > UBILoanAppraisalExceptions.errorMessages.get("E115").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E115", form.getPartner1NetWorth().length());
                }
            }
            if (form.getPartner2Name() != null) {
                if (form.getPartner2Name().length() > UBILoanAppraisalExceptions.errorMessages.get("E116").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E116", form.getPartner2Name().length());
                }
            }
            if (form.getPartner2FatherOrHusbandName() != null) {
                if (form.getPartner2FatherOrHusbandName().length() > UBILoanAppraisalExceptions.errorMessages.get("E117").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E117", form.getPartner2FatherOrHusbandName().length());
                }
            }
            if (form.getPartner2DateOfBirth() != null) {
                if (form.getPartner2DateOfBirth().length() > UBILoanAppraisalExceptions.errorMessages.get("E118").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E118", form.getPartner2DateOfBirth().length());
                }
            }
            if (form.getPartner2ResidenceOwnedOrNot() != null) {
                if (form.getPartner2ResidenceOwnedOrNot().length() > UBILoanAppraisalExceptions.errorMessages.get("E119").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E119", form.getPartner2ResidenceOwnedOrNot().length());
                }
            }
            if (form.getPartner2PhoneNumber() != null) {
                if (form.getPartner2PhoneNumber().length() > UBILoanAppraisalExceptions.errorMessages.get("E120").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E120", form.getPartner2PhoneNumber().length());
                }
            }
            if (form.getPartner2Sex() != null) {
                if (form.getPartner2Sex().length() > UBILoanAppraisalExceptions.errorMessages.get("E121").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E121", form.getPartner2Sex().length());
                }
            }
            if (form.getPartner2PANNumber() != null) {
                if (form.getPartner2PANNumber().length() > UBILoanAppraisalExceptions.errorMessages.get("E122").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E122", form.getPartner2PANNumber().length());
                }
            }
            if (form.getPartner2FullAddress() != null) {
                if (form.getPartner2FullAddress().length() > UBILoanAppraisalExceptions.errorMessages.get("E123").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E123", form.getPartner2FullAddress().length());
                }
            }
            if (form.getPartner2NetWorth() != null) {
                if (form.getPartner2NetWorth().length() > UBILoanAppraisalExceptions.errorMessages.get("E124").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E124", form.getPartner2NetWorth().length());
                }
            }
            if (form.getPartner3Name() != null) {
                if (form.getPartner3Name().length() > UBILoanAppraisalExceptions.errorMessages.get("E125").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E125", form.getPartner3Name().length());
                }
            }
            if (form.getPartner3FatherOrHusbandName() != null) {
                if (form.getPartner3FatherOrHusbandName().length() > UBILoanAppraisalExceptions.errorMessages.get("E126").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E126", form.getPartner3FatherOrHusbandName().length());
                }
            }
            if (form.getPartner3DateOfBirth() != null) {
                if (form.getPartner3DateOfBirth().length() > UBILoanAppraisalExceptions.errorMessages.get("E127").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E127", form.getPartner3DateOfBirth().length());
                }
            }
            if (form.getPartner3ResidenceOwnedOrNot() != null) {
                if (form.getPartner3ResidenceOwnedOrNot().length() > UBILoanAppraisalExceptions.errorMessages.get("E128").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E128", form.getPartner3ResidenceOwnedOrNot().length());
                }
            }
            if (form.getPartner3PhoneNumber() != null) {
                if (form.getPartner3PhoneNumber().length() > UBILoanAppraisalExceptions.errorMessages.get("E129").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E129", form.getPartner3PhoneNumber().length());
                }
            }
            if (form.getPartner3Sex() != null) {
                if (form.getPartner3Sex().length() > UBILoanAppraisalExceptions.errorMessages.get("E130").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E130", form.getPartner3Sex().length());
                }
            }
            if (form.getPartner3PANNumber() != null) {
                if (form.getPartner3PANNumber().length() > UBILoanAppraisalExceptions.errorMessages.get("E131").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E131", form.getPartner3PANNumber().length());
                }
            }
            if (form.getPartner3FullAddress() != null) {
                if (form.getPartner3FullAddress().length() > UBILoanAppraisalExceptions.errorMessages.get("E132").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E132", form.getPartner3FullAddress().length());
                }
            }
            if (form.getPartner3NetWorth() != null) {
                if (form.getPartner3NetWorth().length() > UBILoanAppraisalExceptions.errorMessages.get("E133").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E133", form.getPartner3NetWorth().length());
                }
            }
            if (form.getTradeLicenseOrShopRegistrationNo() != null) {
                if (form.getTradeLicenseOrShopRegistrationNo().length() > UBILoanAppraisalExceptions.errorMessages.get("E134").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E134", form.getTradeLicenseOrShopRegistrationNo().length());
                }
            }
            if (form.getLicenceIssuingAuthority() != null) {
                if (form.getLicenceIssuingAuthority().length() > UBILoanAppraisalExceptions.errorMessages.get("E135").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E135", form.getLicenceIssuingAuthority().length());
                }
            }
            if (form.getLicenceValidityPeriod() != null) {
                if (form.getLicenceValidityPeriod().length() > UBILoanAppraisalExceptions.errorMessages.get("E136").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E136", form.getLicenceValidityPeriod().length());
                }
            }
            if (form.getReferenceName1() != null) {
                if (form.getReferenceName1().length() > UBILoanAppraisalExceptions.errorMessages.get("E137").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E137", form.getReferenceName1().length());
                }
            }
            if (form.getReferenceMobileNo1() != null) {
                if (form.getReferenceMobileNo1().length() > UBILoanAppraisalExceptions.errorMessages.get("E138").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E138", form.getReferenceMobileNo1().length());
                }
            }
            if (form.getReferenceName2() != null) {
                if (form.getReferenceName2().length() > UBILoanAppraisalExceptions.errorMessages.get("E139").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E139", form.getReferenceName2().length());
                }
            }
            if (form.getReferenceMobileNo2() != null) {
                if (form.getReferenceMobileNo2().length() > UBILoanAppraisalExceptions.errorMessages.get("E140").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP15", "E140", form.getReferenceMobileNo2().length());
                }
            }
            logger.info("Step 15 Validations Success---");
            logger.info("Step 16 Validations Started...");
            if (form.getTermLoanExistingLimit() != null) {
                if (form.getTermLoanExistingLimit().length() > UBILoanAppraisalExceptions.errorMessages.get("E141").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E141", form.getTermLoanExistingLimit().length());
                }
            }
            if (form.getTermLoanOutStandingBalanceOnDate() != null) {
                if (form.getTermLoanOutStandingBalanceOnDate().length() > UBILoanAppraisalExceptions.errorMessages.get("E142").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E142", form.getTermLoanOutStandingBalanceOnDate().length());
                }
            }
            if (form.getTermLoanSubLimitExisting() != null) {
                if (form.getTermLoanSubLimitExisting().length() > UBILoanAppraisalExceptions.errorMessages.get("E143").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E143", form.getTermLoanSubLimitExisting().length());
                }
            }
            if (form.getTermLoanSubLimitProposed() != null) {
                if (form.getTermLoanSubLimitProposed().length() > UBILoanAppraisalExceptions.errorMessages.get("E144").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E144", form.getTermLoanSubLimitProposed().length());
                }
            }
            if (form.getTermLoanRateOfInterestExisting() != null) {
                if (form.getTermLoanRateOfInterestExisting().length() > UBILoanAppraisalExceptions.errorMessages.get("E145").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E145", form.getTermLoanRateOfInterestExisting().length());
                }
            }
            if (form.getTermLoanRateOfInterestProposed() != null) {
                if (form.getTermLoanRateOfInterestProposed().length() > UBILoanAppraisalExceptions.errorMessages.get("E146").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E146", form.getTermLoanRateOfInterestProposed().length());
                }
            }
            if (form.getTermLoanPrimarySecurityExistingValue() != null) {
                if (form.getTermLoanPrimarySecurityExistingValue().length() > UBILoanAppraisalExceptions.errorMessages.get("E147").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E147", form.getTermLoanPrimarySecurityExistingValue().length());
                }
            }
            if (form.getTermLoanPrimarySecurityProposedValue() != null) {
                if (form.getTermLoanPrimarySecurityProposedValue().length() > UBILoanAppraisalExceptions.errorMessages.get("E148").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E148", form.getTermLoanPrimarySecurityProposedValue().length());
                }
            }
            if (form.getWorkingCapitalTermLoanExistingLimit() != null) {
                if (form.getWorkingCapitalTermLoanExistingLimit().length() > UBILoanAppraisalExceptions.errorMessages.get("E149").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E149", form.getWorkingCapitalTermLoanExistingLimit().length());
                }
            }
            if (form.getWorkingCapitalTermLoanOutStandingBalanceOnDate() != null) {
                if (form.getWorkingCapitalTermLoanOutStandingBalanceOnDate().length() > UBILoanAppraisalExceptions.errorMessages.get("E150").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E150", form.getWorkingCapitalTermLoanOutStandingBalanceOnDate().length());
                }
            }
            if (form.getWorkingCapitalTermLoanSubLimitExisting() != null) {
                if (form.getWorkingCapitalTermLoanSubLimitExisting().length() > UBILoanAppraisalExceptions.errorMessages.get("E151").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E151", form.getWorkingCapitalTermLoanSubLimitExisting().length());
                }
            }
            if (form.getWorkingCapitalTermLoanSubLimitProposed() != null) {
                if (form.getWorkingCapitalTermLoanSubLimitProposed().length() > UBILoanAppraisalExceptions.errorMessages.get("E152").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E152", form.getWorkingCapitalTermLoanSubLimitProposed().length());
                }
            }
            if (form.getWorkingCapitalTermLoanRateOfInterestExisting() != null) {
                if (form.getWorkingCapitalTermLoanRateOfInterestExisting().length() > UBILoanAppraisalExceptions.errorMessages.get("E153").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E153", form.getWorkingCapitalTermLoanRateOfInterestExisting().length());
                }
            }
            if (form.getWorkingCapitalTermLoanRateOfInterestProposed() != null) {
                if (form.getWorkingCapitalTermLoanRateOfInterestProposed().length() > UBILoanAppraisalExceptions.errorMessages.get("E154").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E154", form.getWorkingCapitalTermLoanRateOfInterestProposed().length());
                }
            }
            if (form.getWorkingCapitalTermLoanPrimarySecurityExistingValue() != null) {
                if (form.getWorkingCapitalTermLoanPrimarySecurityExistingValue().length() > UBILoanAppraisalExceptions.errorMessages.get("E155").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E155", form.getWorkingCapitalTermLoanPrimarySecurityExistingValue().length());
                }
            }
            if (form.getWorkingCapitalTermLoanPrimarySecurityProposedValue() != null) {
                if (form.getWorkingCapitalTermLoanPrimarySecurityProposedValue().length() > UBILoanAppraisalExceptions.errorMessages.get("E156").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E156", form.getWorkingCapitalTermLoanPrimarySecurityProposedValue().length());
                }
            }
            if (form.getTotalExistingLimit() != null) {
                if (form.getTotalExistingLimit().length() > UBILoanAppraisalExceptions.errorMessages.get("E157").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E157", form.getTotalExistingLimit().length());
                }
            }
            if (form.getTotalOutStandingBalanceOnDate() != null) {
                if (form.getTotalOutStandingBalanceOnDate().length() > UBILoanAppraisalExceptions.errorMessages.get("E158").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E158", form.getTotalOutStandingBalanceOnDate().length());
                }
            }
            if (form.getTotalSubLimitExisting() != null) {
                if (form.getTotalSubLimitExisting().length() > UBILoanAppraisalExceptions.errorMessages.get("E159").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E159", form.getTotalSubLimitExisting().length());
                }
            }
            if (form.getTotalSubLimitProposed() != null) {
                if (form.getTotalSubLimitProposed().length() > UBILoanAppraisalExceptions.errorMessages.get("E160").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E160", form.getTotalSubLimitProposed().length());
                }
            }
            if (form.getTotalRateOfInterestExisting() != null) {
                if (form.getTotalRateOfInterestExisting().length() > UBILoanAppraisalExceptions.errorMessages.get("E161").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E161", form.getTotalRateOfInterestExisting().length());
                }
            }
            if (form.getTotalRateOfInterestProposed() != null) {
                if (form.getTotalRateOfInterestProposed().length() > UBILoanAppraisalExceptions.errorMessages.get("E162").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E162", form.getTotalRateOfInterestProposed().length());
                }
            }
            if (form.getTotalPrimarySecurityExistingValue() != null) {
                if (form.getTotalPrimarySecurityExistingValue().length() > UBILoanAppraisalExceptions.errorMessages.get("E163").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E163", form.getTotalPrimarySecurityExistingValue().length());
                }
            }
            if (form.getTotalPrimarySecurityProposedValue() != null) {
                if (form.getTotalPrimarySecurityProposedValue().length() > UBILoanAppraisalExceptions.errorMessages.get("E164").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP16", "E164", form.getTotalPrimarySecurityProposedValue().length());
                }
            }
            logger.info("Step 16 Validations Success---");
            logger.info("Step 17 Validations Started...");
            if (form.getTangibleNetWorthBenchmarkValues() != null) {
                if (form.getTangibleNetWorthBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E165").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E165", form.getTangibleNetWorthBenchmarkValues().length());
                }
            }
            if (form.getTangibleNetWorthLastYear1() != null) {
                if (form.getTangibleNetWorthLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E166").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E166", form.getTangibleNetWorthLastYear1().length());
                }
            }
            if (form.getTangibleNetWorthLastYear2() != null) {
                if (form.getTangibleNetWorthLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E167").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E167", form.getTangibleNetWorthLastYear2().length());
                }
            }
            if (form.getTangibleNetWorthCurrentYear() != null) {
                if (form.getTangibleNetWorthCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E168").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E168", form.getTangibleNetWorthCurrentYear().length());
                }
            }
            if (form.getTangibleNetWorthProjectedNextYear1() != null) {
                if (form.getTangibleNetWorthProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E169").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E169", form.getTangibleNetWorthProjectedNextYear1().length());
                }
            }
            if (form.getTangibleNetWorthProjectedNextYear2() != null) {
                if (form.getTangibleNetWorthProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E170").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E170", form.getTangibleNetWorthProjectedNextYear2().length());
                }
            }
            if (form.getTangibleNetWorthProjectedNextYear3() != null) {
                if (form.getTangibleNetWorthProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E171").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E171", form.getTangibleNetWorthProjectedNextYear3().length());
                }
            }
            if (form.getTermLiabilitiesBenchmarkValues() != null) {
                if (form.getTermLiabilitiesBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E172").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E172", form.getTermLiabilitiesBenchmarkValues().length());
                }
            }
            if (form.getTermLiabilitiesLastYear1() != null) {
                if (form.getTermLiabilitiesLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E173").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E173", form.getTermLiabilitiesLastYear1().length());
                }
            }
            if (form.getTermLiabilitiesLastYear2() != null) {
                if (form.getTermLiabilitiesLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E174").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E174", form.getTermLiabilitiesLastYear2().length());
                }
            }
            if (form.getTermLiabilitiesCurrentYear() != null) {
                if (form.getTermLiabilitiesCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E175").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E175", form.getTermLiabilitiesCurrentYear().length());
                }
            }
            if (form.getTermLiabilitiesProjectedNextYear1() != null) {
                if (form.getTermLiabilitiesProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E176").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E176", form.getTermLiabilitiesProjectedNextYear1().length());
                }
            }
            if (form.getTermLiabilitiesProjectedNextYear2() != null) {
                if (form.getTermLiabilitiesProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E177").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E177", form.getTermLiabilitiesProjectedNextYear2().length());
                }
            }
            if (form.getTermLiabilitiesProjectedNextYear3() != null) {
                if (form.getTermLiabilitiesProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E178").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E178", form.getTermLiabilitiesProjectedNextYear3().length());
                }
            }
            if (form.getNetBlockBenchmarkValues() != null) {
                if (form.getNetBlockBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E179").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E179", form.getNetBlockBenchmarkValues().length());
                }
            }
            if (form.getNetBlockLastYear1() != null) {
                if (form.getNetBlockLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E180").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E180", form.getNetBlockLastYear1().length());
                }
            }
            if (form.getNetBlockLastYear2() != null) {
                if (form.getNetBlockLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E181").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E181", form.getNetBlockLastYear2().length());
                }
            }
            if (form.getNetBlockCurrentYear() != null) {
                if (form.getNetBlockCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E182").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E182", form.getNetBlockCurrentYear().length());
                }
            }
            if (form.getNetBlockProjectedNextYear1() != null) {
                if (form.getNetBlockProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E183").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E183", form.getNetBlockProjectedNextYear1().length());
                }
            }
            if (form.getNetBlockProjectedNextYear2() != null) {
                if (form.getNetBlockProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E184").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E184", form.getNetBlockProjectedNextYear2().length());
                }
            }
            if (form.getNetBlockProjectedNextYear3() != null) {
                if (form.getNetBlockProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E185").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E185", form.getNetBlockProjectedNextYear3().length());
                }
            }
            if (form.getNonCurrentAssetBenchmarkValues() != null) {
                if (form.getNonCurrentAssetBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E186").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E186", form.getNonCurrentAssetBenchmarkValues().length());
                }
            }
            if (form.getNonCurrentAssetLastYear1() != null) {
                if (form.getNonCurrentAssetLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E187").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E187", form.getNonCurrentAssetLastYear1().length());
                }
            }
            if (form.getNonCurrentAssetLastYear2() != null) {
                if (form.getNonCurrentAssetLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E188").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E188", form.getNonCurrentAssetLastYear2().length());
                }
            }
            if (form.getNonCurrentAssetCurrentYear() != null) {
                if (form.getNonCurrentAssetCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E189").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E189", form.getNonCurrentAssetCurrentYear().length());
                }
            }
            if (form.getNonCurrentAssetProjectedNextYear1() != null) {
                if (form.getNonCurrentAssetProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E190").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E190", form.getNonCurrentAssetProjectedNextYear1().length());
                }
            }
            if (form.getNonCurrentAssetProjectedNextYear2() != null) {
                if (form.getNonCurrentAssetProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E191").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E191", form.getNonCurrentAssetProjectedNextYear2().length());
                }
            }
            if (form.getNonCurrentAssetProjectedNextYear3() != null) {
                if (form.getNonCurrentAssetProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E192").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E192", form.getNonCurrentAssetProjectedNextYear3().length());
                }
            }
            if (form.getCurrentAssetBenchmarkValues() != null) {
                if (form.getCurrentAssetBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E193").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E193", form.getCurrentAssetBenchmarkValues().length());
                }
            }
            if (form.getCurrentAssetLastYear1() != null) {
                if (form.getCurrentAssetLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E194").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E194", form.getCurrentAssetLastYear1().length());
                }
            }
            if (form.getCurrentAssetLastYear2() != null) {
                if (form.getCurrentAssetLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E195").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E195", form.getCurrentAssetLastYear2().length());
                }
            }
            if (form.getCurrentAssetCurrentYear() != null) {
                if (form.getCurrentAssetCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E196").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E196", form.getCurrentAssetCurrentYear().length());
                }
            }
            if (form.getCurrentAssetProjectedNextYear1() != null) {
                if (form.getCurrentAssetProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E197").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E197", form.getCurrentAssetProjectedNextYear1().length());
                }
            }
            if (form.getCurrentAssetProjectedNextYear2() != null) {
                if (form.getCurrentAssetProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E198").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E198", form.getCurrentAssetProjectedNextYear2().length());
                }
            }
            if (form.getCurrentAssetProjectedNextYear3() != null) {
                if (form.getCurrentAssetProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E199").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E199", form.getCurrentAssetProjectedNextYear3().length());
                }
            }
            if (form.getCurrentLiabilitiesBenchmarkValues() != null) {
                if (form.getCurrentLiabilitiesBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E200").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E200", form.getCurrentLiabilitiesBenchmarkValues().length());
                }
            }
            if (form.getCurrentLiabilitiesLastYear1() != null) {
                if (form.getCurrentLiabilitiesLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E201").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E201", form.getCurrentLiabilitiesLastYear1().length());
                }
            }
            if (form.getCurrentLiabilitiesLastYear2() != null) {
                if (form.getCurrentLiabilitiesLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E202").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E202", form.getCurrentLiabilitiesLastYear2().length());
                }
            }
            if (form.getCurrentLiabilitiesCurrentYear() != null) {
                if (form.getCurrentLiabilitiesCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E203").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E203", form.getCurrentLiabilitiesCurrentYear().length());
                }
            }
            if (form.getCurrentLiabilitiesProjectedNextYear1() != null) {
                if (form.getCurrentLiabilitiesProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E204").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E204", form.getCurrentLiabilitiesProjectedNextYear1().length());
                }
            }
            if (form.getCurrentLiabilitiesProjectedNextYear2() != null) {
                if (form.getCurrentLiabilitiesProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E205").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E205", form.getCurrentLiabilitiesProjectedNextYear2().length());
                }
            }
            if (form.getCurrentLiabilitiesProjectedNextYear3() != null) {
                if (form.getCurrentLiabilitiesProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E206").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E206", form.getCurrentLiabilitiesProjectedNextYear3().length());
                }
            }
            if (form.getNetWorkingCapitalBenchmarkValues() != null) {
                if (form.getNetWorkingCapitalBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E207").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E207", form.getNetWorkingCapitalBenchmarkValues().length());
                }
            }
            if (form.getNetWorkingCapitalLastYear1() != null) {
                if (form.getNetWorkingCapitalLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E208").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E208", form.getNetWorkingCapitalLastYear1().length());
                }
            }
            if (form.getNetWorkingCapitalLastYear2() != null) {
                if (form.getNetWorkingCapitalLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E209").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E209", form.getNetWorkingCapitalLastYear2().length());
                }
            }
            if (form.getNetWorkingCapitalCurrentYear() != null) {
                if (form.getNetWorkingCapitalCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E210").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E210", form.getNetWorkingCapitalCurrentYear().length());
                }
            }
            if (form.getNetWorkingCapitalProjectedNextYear1() != null) {
                if (form.getNetWorkingCapitalProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E211").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E211", form.getNetWorkingCapitalProjectedNextYear1().length());
                }
            }
            if (form.getNetWorkingCapitalProjectedNextYear2() != null) {
                if (form.getNetWorkingCapitalProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E212").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E212", form.getNetWorkingCapitalProjectedNextYear2().length());
                }
            }
            if (form.getNetWorkingCapitalProjectedNextYear3() != null) {
                if (form.getNetWorkingCapitalProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E213").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E213", form.getNetWorkingCapitalProjectedNextYear3().length());
                }
            }
            if (form.getNetSalesBenchmarkValues() != null) {
                if (form.getNetSalesBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E214").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E214", form.getNetSalesBenchmarkValues().length());
                }
            }
            if (form.getNetSalesLastYear1() != null) {
                if (form.getNetSalesLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E215").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E215", form.getNetSalesLastYear1().length());
                }
            }
            if (form.getNetSalesLastYear2() != null) {
                if (form.getNetSalesLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E216").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E216", form.getNetSalesLastYear2().length());
                }
            }
            if (form.getNetSalesCurrentYear() != null) {
                if (form.getNetSalesCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E217").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E217", form.getNetSalesCurrentYear().length());
                }
            }
            if (form.getNetSalesProjectedNextYear1() != null) {
                if (form.getNetSalesProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E218").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E218", form.getNetSalesProjectedNextYear1().length());
                }
            }
            if (form.getNetSalesProjectedNextYear2() != null) {
                if (form.getNetSalesProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E219").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E219", form.getNetSalesProjectedNextYear2().length());
                }
            }
            if (form.getNetSalesProjectedNextYear3() != null) {
                if (form.getNetSalesProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E220").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E220", form.getNetSalesProjectedNextYear3().length());
                }
            }
            if (form.getProfitAfterTaxBenchmarkValues() != null) {
                if (form.getProfitAfterTaxBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E221").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E221", form.getProfitAfterTaxBenchmarkValues().length());
                }
            }
            if (form.getProfitAfterTaxLastYear1() != null) {
                if (form.getProfitAfterTaxLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E222").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E222", form.getProfitAfterTaxLastYear1().length());
                }
            }
            if (form.getProfitAfterTaxLastYear2() != null) {
                if (form.getProfitAfterTaxLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E223").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E223", form.getProfitAfterTaxLastYear2().length());
                }
            }
            if (form.getProfitAfterTaxCurrentYear() != null) {
                if (form.getProfitAfterTaxCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E224").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E224", form.getProfitAfterTaxCurrentYear().length());
                }
            }
            if (form.getProfitAfterTaxProjectedNextYear1() != null) {
                if (form.getProfitAfterTaxProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E225").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E225", form.getProfitAfterTaxProjectedNextYear1().length());
                }
            }
            if (form.getProfitAfterTaxProjectedNextYear2() != null) {
                if (form.getProfitAfterTaxProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E226").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E226", form.getProfitAfterTaxProjectedNextYear2().length());
                }
            }
            if (form.getProfitAfterTaxProjectedNextYear3() != null) {
                if (form.getProfitAfterTaxProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E227").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E227", form.getProfitAfterTaxProjectedNextYear3().length());
                }
            }
            if (form.getCashGenerationBenchmarkValues() != null) {
                if (form.getCashGenerationBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E228").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E228", form.getCashGenerationBenchmarkValues().length());
                }
            }
            if (form.getCashGenerationLastYear1() != null) {
                if (form.getCashGenerationLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E229").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E229", form.getCashGenerationLastYear1().length());
                }
            }
            if (form.getCashGenerationLastYear2() != null) {
                if (form.getCashGenerationLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E230").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E230", form.getCashGenerationLastYear2().length());
                }
            }
            if (form.getCashGenerationCurrentYear() != null) {
                if (form.getCashGenerationCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E231").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E231", form.getCashGenerationCurrentYear().length());
                }
            }
            if (form.getCashGenerationProjectedNextYear1() != null) {
                if (form.getCashGenerationProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E232").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E232", form.getCashGenerationProjectedNextYear1().length());
                }
            }
            if (form.getCashGenerationProjectedNextYear2() != null) {
                if (form.getCashGenerationProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E233").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E233", form.getCashGenerationProjectedNextYear2().length());
                }
            }
            if (form.getCashGenerationProjectedNextYear3() != null) {
                if (form.getCashGenerationProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E234").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E234", form.getCashGenerationProjectedNextYear3().length());
                }
            }
            if (form.getCurrentRatioBenchmarkValues() != null) {
                if (form.getCurrentRatioBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E235").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E235", form.getCurrentRatioBenchmarkValues().length());
                }
            }
            if (form.getCurrentRatioLastYear1() != null) {
                if (form.getCurrentRatioLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E236").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E236", form.getCurrentRatioLastYear1().length());
                }
            }
            if (form.getCurrentRatioLastYear2() != null) {
                if (form.getCurrentRatioLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E237").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E237", form.getCurrentRatioLastYear2().length());
                }
            }
            if (form.getCurrentRatioCurrentYear() != null) {
                if (form.getCurrentRatioCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E238").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E238", form.getCurrentRatioCurrentYear().length());
                }
            }
            if (form.getCurrentRatioProjectedNextYear1() != null) {
                if (form.getCurrentRatioProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E239").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E239", form.getCurrentRatioProjectedNextYear1().length());
                }
            }
            if (form.getCurrentRatioProjectedNextYear2() != null) {
                if (form.getCurrentRatioProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E240").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E240", form.getCurrentRatioProjectedNextYear2().length());
                }
            }
            if (form.getCurrentRatioProjectedNextYear3() != null) {
                if (form.getCurrentRatioProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E241").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E241", form.getCurrentRatioProjectedNextYear3().length());
                }
            }
            if (form.getTOLorTNW_BenchmarkValues() != null) {
                if (form.getTOLorTNW_BenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E242").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E242", form.getTOLorTNW_BenchmarkValues().length());
                }
            }
            if (form.getTOLorTNW_LastYear1() != null) {
                if (form.getTOLorTNW_LastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E243").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E243", form.getTOLorTNW_LastYear1().length());
                }
            }
            if (form.getTOLorTNW_LastYear2() != null) {
                if (form.getTOLorTNW_LastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E244").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E244", form.getTOLorTNW_LastYear2().length());
                }
            }
            if (form.getTOLorTNW_CurrentYear() != null) {
                if (form.getTOLorTNW_CurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E245").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E245", form.getTOLorTNW_CurrentYear().length());
                }
            }
            if (form.getTOLorTNW_ProjectedNextYear1() != null) {
                if (form.getTOLorTNW_ProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E246").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E246", form.getTOLorTNW_ProjectedNextYear1().length());
                }
            }
            if (form.getTOLorTNW_ProjectedNextYear2() != null) {
                if (form.getTOLorTNW_ProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E247").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E247", form.getTOLorTNW_ProjectedNextYear2().length());
                }
            }
            if (form.getTOLorTNW_ProjectedNextYear3() != null) {
                if (form.getTOLorTNW_ProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E248").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E248", form.getTOLorTNW_ProjectedNextYear3().length());
                }
            }
            if (form.getFixedAssetCoverageRatioBenchmarkValues() != null) {
                if (form.getFixedAssetCoverageRatioBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E249").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E249", form.getFixedAssetCoverageRatioBenchmarkValues().length());
                }
            }
            if (form.getFixedAssetCoverageRatioLastYear1() != null) {
                if (form.getFixedAssetCoverageRatioLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E250").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E250", form.getFixedAssetCoverageRatioLastYear1().length());
                }
            }
            if (form.getFixedAssetCoverageRatioLastYear2() != null) {
                if (form.getFixedAssetCoverageRatioLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E251").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E251", form.getFixedAssetCoverageRatioLastYear2().length());
                }
            }
            if (form.getFixedAssetCoverageRatioCurrentYear() != null) {
                if (form.getFixedAssetCoverageRatioCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E252").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E252", form.getFixedAssetCoverageRatioCurrentYear().length());
                }
            }
            if (form.getFixedAssetCoverageRatioProjectedNextYear1() != null) {
                if (form.getFixedAssetCoverageRatioProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E253").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E253", form.getFixedAssetCoverageRatioProjectedNextYear1().length());
                }
            }
            if (form.getFixedAssetCoverageRatioProjectedNextYear2() != null) {
                if (form.getFixedAssetCoverageRatioProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E254").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E254", form.getFixedAssetCoverageRatioProjectedNextYear2().length());
                }
            }
            if (form.getFixedAssetCoverageRatioProjectedNextYear3() != null) {
                if (form.getFixedAssetCoverageRatioProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E255").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E255", form.getFixedAssetCoverageRatioProjectedNextYear3().length());
                }
            }
            if (form.getCommentOnFinancialParametersBenchmarkValues() != null) {
                if (form.getCommentOnFinancialParametersBenchmarkValues().length() > UBILoanAppraisalExceptions.errorMessages.get("E256").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E256", form.getCommentOnFinancialParametersBenchmarkValues().length());
                }
            }
            if (form.getCommentOnFinancialParametersLastYear1() != null) {
                if (form.getCommentOnFinancialParametersLastYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E257").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E257", form.getCommentOnFinancialParametersLastYear1().length());
                }
            }
            if (form.getCommentOnFinancialParametersLastYear2() != null) {
                if (form.getCommentOnFinancialParametersLastYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E258").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E258", form.getCommentOnFinancialParametersLastYear2().length());
                }
            }
            if (form.getCommentOnFinancialParametersCurrentYear() != null) {
                if (form.getCommentOnFinancialParametersCurrentYear().length() > UBILoanAppraisalExceptions.errorMessages.get("E259").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E259", form.getCommentOnFinancialParametersCurrentYear().length());
                }
            }
            if (form.getCommentOnFinancialParametersProjectedNextYear1() != null) {
                if (form.getCommentOnFinancialParametersProjectedNextYear1().length() > UBILoanAppraisalExceptions.errorMessages.get("E260").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E260", form.getCommentOnFinancialParametersProjectedNextYear1().length());
                }
            }
            if (form.getCommentOnFinancialParametersProjectedNextYear2() != null) {
                if (form.getCommentOnFinancialParametersProjectedNextYear2().length() > UBILoanAppraisalExceptions.errorMessages.get("E261").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E261", form.getCommentOnFinancialParametersProjectedNextYear2().length());
                }
            }
            if (form.getCommentOnFinancialParametersProjectedNextYear3() != null) {
                if (form.getCommentOnFinancialParametersProjectedNextYear3().length() > UBILoanAppraisalExceptions.errorMessages.get("E262").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP17", "E262", form.getCommentOnFinancialParametersProjectedNextYear3().length());
                }
            }
            logger.info("Step 17 Validations Success---");
            logger.info("Step 18 Validations Started...");
            if (form.getCostOfLandAndBuilding() != null) {
                if (form.getCostOfLandAndBuilding().length() > UBILoanAppraisalExceptions.errorMessages.get("E263").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E263", form.getCostOfLandAndBuilding().length());
                }
            }
            if (form.getCostOfPlantAndMachinery() != null) {
                if (form.getCostOfPlantAndMachinery().length() > UBILoanAppraisalExceptions.errorMessages.get("E264").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E264", form.getCostOfPlantAndMachinery().length());
                }
            }
            if (form.getCostOfOtherFixedAssets() != null) {
                if (form.getCostOfOtherFixedAssets().length() > UBILoanAppraisalExceptions.errorMessages.get("E265").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E265", form.getCostOfOtherFixedAssets().length());
                }
            }
            if (form.getMarginMoneyOfWorkingCapital() != null) {
                if (form.getMarginMoneyOfWorkingCapital().length() > UBILoanAppraisalExceptions.errorMessages.get("E266").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E266", form.getMarginMoneyOfWorkingCapital().length());
                }
            }
            if (form.getProvisionForContingencies() != null) {
                if (form.getProvisionForContingencies().length() > UBILoanAppraisalExceptions.errorMessages.get("E267").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E267", form.getProvisionForContingencies().length());
                }
            }
            if (form.getPreoperativeExpenses() != null) {
                if (form.getPreoperativeExpenses().length() > UBILoanAppraisalExceptions.errorMessages.get("E268").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E268", form.getPreoperativeExpenses().length());
                }
            }
            if (form.getTotalCostOfProject() != null) {
                if (form.getTotalCostOfProject().length() > UBILoanAppraisalExceptions.errorMessages.get("E269").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E269", form.getTotalCostOfProject().length());
                }
            }
            if (form.getPromotersCapital() != null) {
                if (form.getPromotersCapital().length() > UBILoanAppraisalExceptions.errorMessages.get("E270").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E270", form.getPromotersCapital().length());
                }
            }
            if (form.getPromotersTermLoan() != null) {
                if (form.getPromotersTermLoan().length() > UBILoanAppraisalExceptions.errorMessages.get("E271").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E271", form.getPromotersTermLoan().length());
                }
            }
            if (form.getTotalMeansOfFinance() != null) {
                if (form.getTotalMeansOfFinance().length() > UBILoanAppraisalExceptions.errorMessages.get("E272").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E272", form.getTotalMeansOfFinance().length());
                }
            }
            if (form.getRepaymentAverageDSCR() != null) {
                if (form.getRepaymentAverageDSCR().length() > UBILoanAppraisalExceptions.errorMessages.get("E273").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E273", form.getRepaymentAverageDSCR().length());
                }
            }
            if (form.getRepaymentPeriod() != null) {
                if (form.getRepaymentPeriod().length() > UBILoanAppraisalExceptions.errorMessages.get("E274").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E274", form.getRepaymentPeriod().length());
                }
            }
            if (form.getNetProfit_Projected_FY1() != null) {
                if (form.getNetProfit_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E275").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E275", form.getNetProfit_Projected_FY1().length());
                }
            }
            if (form.getNetProfit_Projected_FY2() != null) {
                if (form.getNetProfit_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E276").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E276", form.getNetProfit_Projected_FY2().length());
                }
            }
            if (form.getNetProfit_Projected_FY3() != null) {
                if (form.getNetProfit_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E277").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E277", form.getNetProfit_Projected_FY3().length());
                }
            }
            if (form.getNetProfit_Projected_FY4() != null) {
                if (form.getNetProfit_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E278").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E278", form.getNetProfit_Projected_FY4().length());
                }
            }
            if (form.getNetProfit_Projected_FY5() != null) {
                if (form.getNetProfit_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E279").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E279", form.getNetProfit_Projected_FY5().length());
                }
            }
            if (form.getInterestOnTermLoan_Projected_FY1() != null) {
                if (form.getInterestOnTermLoan_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E280").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E280", form.getInterestOnTermLoan_Projected_FY1().length());
                }
            }
            if (form.getInterestOnTermLoan_Projected_FY2() != null) {
                if (form.getInterestOnTermLoan_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E281").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E281", form.getInterestOnTermLoan_Projected_FY2().length());
                }
            }
            if (form.getInterestOnTermLoan_Projected_FY3() != null) {
                if (form.getInterestOnTermLoan_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E282").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E282", form.getInterestOnTermLoan_Projected_FY3().length());
                }
            }
            if (form.getInterestOnTermLoan_Projected_FY4() != null) {
                if (form.getInterestOnTermLoan_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E283").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E283", form.getInterestOnTermLoan_Projected_FY4().length());
                }
            }
            if (form.getInterestOnTermLoan_Projected_FY5() != null) {
                if (form.getInterestOnTermLoan_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E284").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E284", form.getInterestOnTermLoan_Projected_FY5().length());
                }
            }
            if (form.getDepreciationAndPreoperative_Projected_FY1() != null) {
                if (form.getDepreciationAndPreoperative_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E285").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E285", form.getDepreciationAndPreoperative_Projected_FY1().length());
                }
            }
            if (form.getDepreciationAndPreoperative_Projected_FY2() != null) {
                if (form.getDepreciationAndPreoperative_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E286").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E286", form.getDepreciationAndPreoperative_Projected_FY2().length());
                }
            }
            if (form.getDepreciationAndPreoperative_Projected_FY3() != null) {
                if (form.getDepreciationAndPreoperative_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E287").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E287", form.getDepreciationAndPreoperative_Projected_FY3().length());
                }
            }
            if (form.getDepreciationAndPreoperative_Projected_FY4() != null) {
                if (form.getDepreciationAndPreoperative_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E288").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E288", form.getDepreciationAndPreoperative_Projected_FY4().length());
                }
            }
            if (form.getDepreciationAndPreoperative_Projected_FY5() != null) {
                if (form.getDepreciationAndPreoperative_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E289").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E289", form.getDepreciationAndPreoperative_Projected_FY5().length());
                }
            }
            if (form.getTotal_A_Projected_FY1() != null) {
                if (form.getTotal_A_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E290").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E290", form.getTotal_A_Projected_FY1().length());
                }
            }
            if (form.getTotal_A_Projected_FY2() != null) {
                if (form.getTotal_A_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E291").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E291", form.getTotal_A_Projected_FY2().length());
                }
            }
            if (form.getTotal_A_Projected_FY3() != null) {
                if (form.getTotal_A_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E292").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E292", form.getTotal_A_Projected_FY3().length());
                }
            }
            if (form.getTotal_A_Projected_FY4() != null) {
                if (form.getTotal_A_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E293").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E293", form.getTotal_A_Projected_FY4().length());
                }
            }
            if (form.getTotal_A_Projected_FY5() != null) {
                if (form.getTotal_A_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E294").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E294", form.getTotal_A_Projected_FY5().length());
                }
            }
            if (form.getPaymentTowardsPrincipal_Projected_FY1() != null) {
                if (form.getPaymentTowardsPrincipal_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E295").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E295", form.getPaymentTowardsPrincipal_Projected_FY1().length());
                }
            }
            if (form.getPaymentTowardsPrincipal_Projected_FY2() != null) {
                if (form.getPaymentTowardsPrincipal_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E296").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E296", form.getPaymentTowardsPrincipal_Projected_FY2().length());
                }
            }
            if (form.getPaymentTowardsPrincipal_Projected_FY3() != null) {
                if (form.getPaymentTowardsPrincipal_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E297").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E297", form.getPaymentTowardsPrincipal_Projected_FY3().length());
                }
            }
            if (form.getPaymentTowardsPrincipal_Projected_FY4() != null) {
                if (form.getPaymentTowardsPrincipal_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E298").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E298", form.getPaymentTowardsPrincipal_Projected_FY4().length());
                }
            }
            if (form.getPaymentTowardsPrincipal_Projected_FY5() != null) {
                if (form.getPaymentTowardsPrincipal_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E299").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E299", form.getPaymentTowardsPrincipal_Projected_FY5().length());
                }
            }
            if (form.getPaymentTowardsInterest_Projected_FY1() != null) {
                if (form.getPaymentTowardsInterest_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E300").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E300", form.getPaymentTowardsInterest_Projected_FY1().length());
                }
            }
            if (form.getPaymentTowardsInterest_Projected_FY2() != null) {
                if (form.getPaymentTowardsInterest_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E301").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E301", form.getPaymentTowardsInterest_Projected_FY2().length());
                }
            }
            if (form.getPaymentTowardsInterest_Projected_FY3() != null) {
                if (form.getPaymentTowardsInterest_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E302").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E302", form.getPaymentTowardsInterest_Projected_FY3().length());
                }
            }
            if (form.getPaymentTowardsInterest_Projected_FY4() != null) {
                if (form.getPaymentTowardsInterest_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E303").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E303", form.getPaymentTowardsInterest_Projected_FY4().length());
                }
            }
            if (form.getPaymentTowardsInterest_Projected_FY5() != null) {
                if (form.getPaymentTowardsInterest_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E304").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E304", form.getPaymentTowardsInterest_Projected_FY5().length());
                }
            }
            if (form.getTotal_B_Projected_FY1() != null) {
                if (form.getTotal_B_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E305").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E305", form.getTotal_B_Projected_FY1().length());
                }
            }
            if (form.getTotal_B_Projected_FY2() != null) {
                if (form.getTotal_B_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E306").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E306", form.getTotal_B_Projected_FY2().length());
                }
            }
            if (form.getTotal_B_Projected_FY3() != null) {
                if (form.getTotal_B_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E307").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E307", form.getTotal_B_Projected_FY3().length());
                }
            }
            if (form.getTotal_B_Projected_FY4() != null) {
                if (form.getTotal_B_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E308").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E308", form.getTotal_B_Projected_FY4().length());
                }
            }
            if (form.getTotal_B_Projected_FY5() != null) {
                if (form.getTotal_B_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E309").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E309", form.getTotal_B_Projected_FY5().length());
                }
            }
            if (form.getDSCR_Projected_FY1() != null) {
                if (form.getDSCR_Projected_FY1().length() > UBILoanAppraisalExceptions.errorMessages.get("E310").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E310", form.getDSCR_Projected_FY1().length());
                }
            }
            if (form.getDSCR_Projected_FY2() != null) {
                if (form.getDSCR_Projected_FY2().length() > UBILoanAppraisalExceptions.errorMessages.get("E361").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E361", form.getDSCR_Projected_FY2().length());
                }
            }
            if (form.getDSCR_Projected_FY3() != null) {
                if (form.getDSCR_Projected_FY3().length() > UBILoanAppraisalExceptions.errorMessages.get("E362").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E362", form.getDSCR_Projected_FY3().length());
                }
            }
            if (form.getDSCR_Projected_FY4() != null) {
                if (form.getDSCR_Projected_FY4().length() > UBILoanAppraisalExceptions.errorMessages.get("E363").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E363", form.getDSCR_Projected_FY4().length());
                }
            }
            if (form.getDSCR_Projected_FY5() != null) {
                if (form.getDSCR_Projected_FY5().length() > UBILoanAppraisalExceptions.errorMessages.get("E364").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E364", form.getDSCR_Projected_FY5().length());
                }
            }
            if (form.getAverageDSCR() != null) {
                if (form.getAverageDSCR().length() > UBILoanAppraisalExceptions.errorMessages.get("E311").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E311", form.getAverageDSCR().length());
                }
            }
            if (form.getRepaymentObligation() != null) {
                if (form.getRepaymentObligation().length() > UBILoanAppraisalExceptions.errorMessages.get("E312").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP18", "E312", form.getRepaymentObligation().length());
                }
            }
            logger.info("Step 18 Validations Success---");
            logger.info("Step 19 Validations Started...");
            if (form.getPromissoryNote_AmountCoveredDocument() != null) {
                if (form.getPromissoryNote_AmountCoveredDocument().length() > UBILoanAppraisalExceptions.errorMessages.get("E313").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E313", form.getPromissoryNote_AmountCoveredDocument().length());
                }
            }
            if (form.getPromissoryNote_DateOfExecution() != null) {
                if (form.getPromissoryNote_DateOfExecution().length() > UBILoanAppraisalExceptions.errorMessages.get("E314").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E314", form.getPromissoryNote_DateOfExecution().length());
                }
            }
            if (form.getPromissoryNote_ExecutedBy() != null) {
                if (form.getPromissoryNote_ExecutedBy().length() > UBILoanAppraisalExceptions.errorMessages.get("E315").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E315", form.getPromissoryNote_ExecutedBy().length());
                }
            }
            if (form.getTermLoanAgreement_AmountCoveredDocument() != null) {
                if (form.getTermLoanAgreement_AmountCoveredDocument().length() > UBILoanAppraisalExceptions.errorMessages.get("E316").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E316", form.getTermLoanAgreement_AmountCoveredDocument().length());
                }
            }
            if (form.getTermLoanAgreement_DateOfExecution() != null) {
                if (form.getTermLoanAgreement_DateOfExecution().length() > UBILoanAppraisalExceptions.errorMessages.get("E317").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E317", form.getTermLoanAgreement_DateOfExecution().length());
                }
            }
            if (form.getTermLoanAgreement_ExecutedBy() != null) {
                if (form.getTermLoanAgreement_ExecutedBy().length() > UBILoanAppraisalExceptions.errorMessages.get("E318").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E318", form.getTermLoanAgreement_ExecutedBy().length());
                }
            }
            if (form.getHypOfPlantAndMachinery_AmountCoveredDocument() != null) {
                if (form.getHypOfPlantAndMachinery_AmountCoveredDocument().length() > UBILoanAppraisalExceptions.errorMessages.get("E319").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E319", form.getHypOfPlantAndMachinery_AmountCoveredDocument().length());
                }
            }
            if (form.getHypOfPlantAndMachinery_DateOfExecution() != null) {
                if (form.getHypOfPlantAndMachinery_DateOfExecution().length() > UBILoanAppraisalExceptions.errorMessages.get("E320").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E320", form.getHypOfPlantAndMachinery_DateOfExecution().length());
                }
            }
            if (form.getHypOfPlantAndMachinery_ExecutedBy() != null) {
                if (form.getHypOfPlantAndMachinery_ExecutedBy().length() > UBILoanAppraisalExceptions.errorMessages.get("E321").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E321", form.getHypOfPlantAndMachinery_ExecutedBy().length());
                }
            }
            if (form.getHypOfStockAndReceivable_AmountCoveredDocument() != null) {
                if (form.getHypOfStockAndReceivable_AmountCoveredDocument().length() > UBILoanAppraisalExceptions.errorMessages.get("E322").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E322", form.getHypOfStockAndReceivable_AmountCoveredDocument().length());
                }
            }
            if (form.getHypOfStockAndReceivable_DateOfExecution() != null) {
                if (form.getHypOfStockAndReceivable_DateOfExecution().length() > UBILoanAppraisalExceptions.errorMessages.get("E323").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E323", form.getHypOfStockAndReceivable_DateOfExecution().length());
                }
            }
            if (form.getHypOfStockAndReceivable_ExecutedBy() != null) {
                if (form.getHypOfStockAndReceivable_ExecutedBy().length() > UBILoanAppraisalExceptions.errorMessages.get("E324").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E324", form.getHypOfStockAndReceivable_ExecutedBy().length());
                }
            }
            if (form.getPersonalGuarantee_AmountCoveredDocument() != null) {
                if (form.getPersonalGuarantee_AmountCoveredDocument().length() > UBILoanAppraisalExceptions.errorMessages.get("E325").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E325", form.getPersonalGuarantee_AmountCoveredDocument().length());
                }
            }
            if (form.getPersonalGuarantee_DateOfExecution() != null) {
                if (form.getPersonalGuarantee_DateOfExecution().length() > UBILoanAppraisalExceptions.errorMessages.get("E326").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E326", form.getPersonalGuarantee_DateOfExecution().length());
                }
            }
            if (form.getPersonalGuarantee_ExecutedBy() != null) {
                if (form.getPersonalGuarantee_ExecutedBy().length() > UBILoanAppraisalExceptions.errorMessages.get("E327").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E327", form.getPersonalGuarantee_ExecutedBy().length());
                }
            }
            if (form.getPersonalGuarantee_ReasonsOfDeficiencyIfAny() != null) {
                if (form.getPersonalGuarantee_ReasonsOfDeficiencyIfAny().length() > UBILoanAppraisalExceptions.errorMessages.get("E328").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP19", "E328", form.getPersonalGuarantee_ReasonsOfDeficiencyIfAny().length());
                }
            }
            logger.info("Step 19 Validations Success---");
            logger.info("Step 20 Validations Started...");
            if (form.getStock_WhetherWthBankClause() != null) {
                if (form.getStock_WhetherWthBankClause().length() > UBILoanAppraisalExceptions.errorMessages.get("E329").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E329", form.getStock_WhetherWthBankClause().length());
                }
            }
            if (form.getStock_AmountCoveredByInsurance() != null) {
                if (form.getStock_AmountCoveredByInsurance().length() > UBILoanAppraisalExceptions.errorMessages.get("E330").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E330", form.getStock_AmountCoveredByInsurance().length());
                }
            }
            if (form.getStock_ValidUpto() != null) {
                if (form.getStock_ValidUpto().length() > UBILoanAppraisalExceptions.errorMessages.get("E331").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E331", form.getStock_ValidUpto().length());
                }
            }
            if (form.getStock_NameOfTheCompany() != null) {
                if (form.getStock_NameOfTheCompany().length() > UBILoanAppraisalExceptions.errorMessages.get("E332").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E332", form.getStock_NameOfTheCompany().length());
                }
            }
            if (form.getPlantMachinery_WhetherWthBankClause() != null) {
                if (form.getPlantMachinery_WhetherWthBankClause().length() > UBILoanAppraisalExceptions.errorMessages.get("E333").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E333", form.getPlantMachinery_WhetherWthBankClause().length());
                }
            }
            if (form.getPlantMachinery_AmountCoveredByInsurance() != null) {
                if (form.getPlantMachinery_AmountCoveredByInsurance().length() > UBILoanAppraisalExceptions.errorMessages.get("E334").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E334", form.getPlantMachinery_AmountCoveredByInsurance().length());
                }
            }
            if (form.getPlantMachinery_ValidUpto() != null) {
                if (form.getPlantMachinery_ValidUpto().length() > UBILoanAppraisalExceptions.errorMessages.get("E335").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E335", form.getPlantMachinery_ValidUpto().length());
                }
            }
            if (form.getPlantMachinery_NameOfTheCompany() != null) {
                if (form.getPlantMachinery_NameOfTheCompany().length() > UBILoanAppraisalExceptions.errorMessages.get("E336").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E336", form.getPlantMachinery_NameOfTheCompany().length());
                }
            }
            if (form.getOthers_WhetherWthBankClause() != null) {
                if (form.getOthers_WhetherWthBankClause().length() > UBILoanAppraisalExceptions.errorMessages.get("E337").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E337", form.getOthers_WhetherWthBankClause().length());
                }
            }
            if (form.getOthers_AmountCoveredByInsurance() != null) {
                if (form.getOthers_AmountCoveredByInsurance().length() > UBILoanAppraisalExceptions.errorMessages.get("E338").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E338", form.getOthers_AmountCoveredByInsurance().length());
                }
            }
            if (form.getOthers_ValidUpto() != null) {
                if (form.getOthers_ValidUpto().length() > UBILoanAppraisalExceptions.errorMessages.get("E339").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E339", form.getOthers_ValidUpto().length());
                }
            }
            if (form.getOthers_NameOfTheCompany() != null) {
                if (form.getOthers_NameOfTheCompany().length() > UBILoanAppraisalExceptions.errorMessages.get("E340").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP20", "E340", form.getOthers_NameOfTheCompany().length());
                }
            }
            logger.info("Step 20 Validations Success---");
            logger.info("Step 21 Validations Started...");
            if (form.getLastYear_CreditRelationSince() != null) {
                if (form.getLastYear_CreditRelationSince().length() > UBILoanAppraisalExceptions.errorMessages.get("E341").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E341", form.getLastYear_CreditRelationSince().length());
                }
            }
            if (form.getLastYear_LastReviewOn() != null) {
                if (form.getLastYear_LastReviewOn().length() > UBILoanAppraisalExceptions.errorMessages.get("E342").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E342", form.getLastYear_LastReviewOn().length());
                }
            }
            if (form.getLastYear_InterestEarned() != null) {
                if (form.getLastYear_InterestEarned().length() > UBILoanAppraisalExceptions.errorMessages.get("E343").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E343", form.getLastYear_InterestEarned().length());
                }
            }
            if (form.getLastYear_CommissionEarned() != null) {
                if (form.getLastYear_CommissionEarned().length() > UBILoanAppraisalExceptions.errorMessages.get("E344").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E344", form.getLastYear_CommissionEarned().length());
                }
            }
            if (form.getLastYear_ServiceChargesAndOtherIncomeEarned() != null) {
                if (form.getLastYear_ServiceChargesAndOtherIncomeEarned().length() > UBILoanAppraisalExceptions.errorMessages.get("E345").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E345", form.getLastYear_ServiceChargesAndOtherIncomeEarned().length());
                }
            }
            if (form.getCurrentYear_CreditRelationSince() != null) {
                if (form.getCurrentYear_CreditRelationSince().length() > UBILoanAppraisalExceptions.errorMessages.get("E346").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E346", form.getCurrentYear_CreditRelationSince().length());
                }
            }
            if (form.getCurrentYear_LastReviewOn() != null) {
                if (form.getCurrentYear_LastReviewOn().length() > UBILoanAppraisalExceptions.errorMessages.get("E347").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E347", form.getCurrentYear_LastReviewOn().length());
                }
            }
            if (form.getCurrentYear_InterestEarned() != null) {
                if (form.getCurrentYear_InterestEarned().length() > UBILoanAppraisalExceptions.errorMessages.get("E348").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E348", form.getCurrentYear_InterestEarned().length());
                }
            }
            if (form.getCurrentYear_CommissionEarned() != null) {
                if (form.getCurrentYear_CommissionEarned().length() > UBILoanAppraisalExceptions.errorMessages.get("E349").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E349", form.getCurrentYear_CommissionEarned().length());
                }
            }
            if (form.getCurrentYear_ServiceChargesAndOtherIncomeEarned() != null) {
                if (form.getCurrentYear_ServiceChargesAndOtherIncomeEarned().length() > UBILoanAppraisalExceptions.errorMessages.get("E350").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E350", form.getCurrentYear_ServiceChargesAndOtherIncomeEarned().length());
                }
            }
            if (form.getProofOfIdentity() != null) {
                if (form.getProofOfIdentity().length() > UBILoanAppraisalExceptions.errorMessages.get("E351").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E351", form.getProofOfIdentity().length());
                }
            }
            if (form.getProofOfResidence() != null) {
                if (form.getProofOfResidence().length() > UBILoanAppraisalExceptions.errorMessages.get("E352").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E352", form.getProofOfResidence().length());
                }
            }
            if (form.getProofOfCaste() != null) {
                if (form.getProofOfCaste().length() > UBILoanAppraisalExceptions.errorMessages.get("E353").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E353", form.getProofOfCaste().length());
                }
            }
            if (form.getProofOfIdentityOrAddressOfTheBusiness() != null) {
                if (form.getProofOfIdentityOrAddressOfTheBusiness().length() > UBILoanAppraisalExceptions.errorMessages.get("E354").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E354", form.getProofOfIdentityOrAddressOfTheBusiness().length());
                }
            }
            if (form.getFinancialInstitution() != null) {
                if (form.getFinancialInstitution().length() > UBILoanAppraisalExceptions.errorMessages.get("E355").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E355", form.getFinancialInstitution().length());
                }
            }
            if (form.getStatementOfBankAccounts() != null) {
                if (form.getStatementOfBankAccounts().length() > UBILoanAppraisalExceptions.errorMessages.get("E356").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E356", form.getStatementOfBankAccounts().length());
                }
            }
            if (form.getLastTwoYearsBalanceSheets() != null) {
                if (form.getLastTwoYearsBalanceSheets().length() > UBILoanAppraisalExceptions.errorMessages.get("E357").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E357", form.getLastTwoYearsBalanceSheets().length());
                }
            }
            if (form.getProjectedBalanceSheets() != null) {
                if (form.getProjectedBalanceSheets().length() > UBILoanAppraisalExceptions.errorMessages.get("E358").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E358", form.getProjectedBalanceSheets().length());
                }
            }
            if (form.getSalesAchieved() != null) {
                if (form.getSalesAchieved().length() > UBILoanAppraisalExceptions.errorMessages.get("E359").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E359", form.getSalesAchieved().length());
                }
            }
            if (form.getProjectReport() != null) {
                if (form.getProjectReport().length() > UBILoanAppraisalExceptions.errorMessages.get("E360").getLimit()) {
                    throw new UBILoanAppraisalExceptions("STEP21", "E360", form.getProjectReport().length());
                }
            }
            logger.info("Step 20 Validations Success---");
        }
        return true;
    }
}
