/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Sai Ampolu
 */
public class CustomerRegistration extends org.apache.struts.action.Action {
    
     private Logger logger = Logger.getLogger(CustomerRegistration.class);
    @Override
    public ActionForward execute(ActionMapping actionMapping,ActionForm form, 
            HttpServletRequest request,HttpServletResponse response){
        String salutation = "";
        String firstName = "";
        String lastName = "";
        String dateOfBirth = "";
        String staffEmpId = ""; //staffFlag dependents
        String phoneNum = "";
        String email = "";
        String phoneNumCityCode = "";
        String guardianName = "";
        String gender = "";
        String leadSource = "";
        String manager = "";
        String nativeLang = "";
        String nativeLangCode = "";
        String occupation = "";
        String prefName = "";
        String region = "";
        String relationshipOpeningDt = "";
        String segmentationClass = "";
        String shortName = "";
        String subSegment = "";
        
        String telex = "";
        String pagerNum = "";
        String addrCategory = "";
        String freeTextLabel = "";
        String prefAddr = "";
        String addrLine1 = "";
        String addrLine2 = "";
        String city = "";
        String state = "";
        String postalCode = "";
        String startDt = "";
        String endDt = "";
        String holdMailFlag = "";
        String suburb = "";
        
        String salutationCodeofIntroducer = "";
        String nameOfIntroducer = "";
        String statusCodeOfIntroducer = "";
        String tradeFinFlag = "";
        String taxDeductionTable = "";
        String isEBankingEnabled = "";
        String pan = "";
        logger.info("########################### Customer Registration############################");
        System.out.println("customer Registration");
        return actionMapping.findForward("");
    }
}
