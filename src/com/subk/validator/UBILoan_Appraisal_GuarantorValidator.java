/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.FXAppraisalForm;
import org.apache.log4j.Logger;

/**
 *
 * @author suresh
 */
public class UBILoan_Appraisal_GuarantorValidator extends UBILoan_Appraisal_Validator{
    private Logger logger = Logger.getLogger(UBILoan_Appraisal_GuarantorValidator.class);
    
    public UBILoan_Appraisal_GuarantorValidator(FXAppraisalForm form) {
        super(form);
    }
    
    @Override
    public void initValidate(FXAppraisalForm form) {
        try{
      
                isValid=isValidAppraisalForm(form);
                if(isValid){
                    isValid=isValidGuarantorCriteria(form);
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
}
