/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.form.SBAccount;
import com.uniphore.forms.TransactionForm2;
import java.util.HashMap;

/**
 *
 * @author abhilashd
 */
public class SBOnlineAccountOpening_Transactionvalidator extends SBOnlineAccountOpening_ValidatorDao {

    public HashMap bcovalidationcheck(SBAccount account) {
        HashMap bcValidationHM = new HashMap();
        HashMap responsemap = new HashMap();
        try {
            String bcomobile = account.getBcoMobile();
            String bcoPin = account.getBcoPin();
            String servicetype = account.getServiceType();
            logger.info("bcomobile:  " + bcomobile);
            logger.info("servicetype:  " + servicetype);
            if (bcomobile == null || bcoPin == null) {
                responsemap.put("status", "S5");
                responsemap.put("Reason", "Invalid BCO Details");
            } else {
                bcValidationHM = SBOnlineAccountvalidateBCProfile(bcomobile, bcoPin);
                logger.info("Validation response of bco_profile:" + bcValidationHM);
                String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
                if (!"00".equalsIgnoreCase(bcVStatus)) {
                    reason = bcValidationHM.get("REASON").toString();
                    responsemap.put("status", "S5");
                    responsemap.put("Reason", reason);
                }else{
                    
                    responsemap.put("status", "00");
                    responsemap.put("Reason", reason);
                    responsemap.put("TerminalID", bcValidationHM.get("TerminalID"));
                    responsemap.put("BranchID", bcValidationHM.get("BranchID"));
                    responsemap.put("BCoId", bcValidationHM.get("BCoId"));
                    
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            responsemap.put("status", "S5");
            responsemap.put("Reason", "Unable to Proccess Request");
        }
        return responsemap;
    }
    
     public boolean isServiceUp(String serviceType, String serviceProvider) {
        if(serviceType==null || serviceProvider==null){
            reason="Invalid ServiceDown check Details";
            return false;
        }
        HashMap serviceDownHM = validateSeviceDown(serviceType, serviceProvider);
        logger.info("Validation response of Service_down:" + serviceDownHM);
        String serviceDownStatus = String.valueOf(serviceDownHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(serviceDownStatus)) {
            reason = serviceDownHM.get("REASON").toString();
            return false;
        }
        return true;
    }
     
   public boolean isvalidateFileds(SBAccount account) {
       if(account.getUserreferenceNumber()==0){
            reason="UserreferenceNumber is Missing";
            return false;
        }
       
        if(account.getCustomershortName()==null || account.getCustomershortName().equals("")){
            reason="CustomershortName is Missing";
            return false;
        }
        if(account.getPrefix()==null || account.getPrefix().equals("")){
            reason="Customer Prefix is Missing or Invalid";
            return false;
        }
        if(account.getFirstName()==null || account.getFirstName().equals("")){
            reason="FirstName is Missing";
            return false;
        }
        if(account.getCustAddress1()==null || account.getCustAddress1().equals("")){
            reason="CustAddress1 is Missing";
            return false;
        }
        if(account.getPermanentaddrs_sameas_currentaddrs()==null || account.getPermanentaddrs_sameas_currentaddrs().equals("")){
            reason="Check if Permanentaddrs_sameas_currentaddrs is mandatory filed is missing";
            return false;
        }
        if(account.getPermanentaddrs_sameas_currentaddrs()=="N"){
            if(account.getCurrentAddress1()==null || account.getCurrentAddress1().equals("")){
            reason= "CurrentAddress1 is Missing";
            return false;
            }
        }
        if(account.getCustCity()==null || account.getCustCity().equals("")){
            reason="CustCity is Missing";
            return false;
        }
        if(account.getZipcode()==null || account.getZipcode().equals("")){
            reason="Zipcode is Missing";
            return false;
        }
//        if(account.getCustPhone()==null || account.getCustPhone().equals("")){
//            reason="CustPhone is Missing";
//            return false;
//        }
        if(account.getCustMobile()==null || account.getCustMobile().equals("")){
            reason="CustMobile is Missing";
            return false;
        }
//        if(account.getEmailID()==null || account.getEmailID().equals("")){
//            reason="EmailID is Missing";
//            return false;
//        }
        if(account.getDateOfBirth()==null || account.getDateOfBirth().equals("")){
            reason="DateOfBirth is Missing";
            return false;
        }
        if(account.getSex()==null || account.getSex().equals("")){
            reason="Gender is Missing";
            return false;
        }
        if(account.getMaritalStatus()==null || account.getMaritalStatus().equals("")){
            reason="MaritalStatus is Missing";
            return false;
        }
        if(account.getReligion()==null || account.getReligion().equals("")){
            reason="Religion is Missing";
            return false;
        }
        if(account.getProfession()==null || account.getProfession().equals("")){
            reason="Profession is Missing";
            return false;
        }
        if(account.getStateCode()==null || account.getStateCode().equals("")){
            reason="StateCode is Missing";
            return false;
        }
        if(account.getDistrictCode()==null || account.getDistrictCode().equals("")){
            reason="DistrictCode is Missing";
            return false;
        }
        if(account.getSubdistrictCode()==null || account.getSubdistrictCode().equals("")){
            reason="SubdistrictCode is Missing";
            return false;
        }
        if(account.getVillageCode()==null || account.getVillageCode().equals("")){
            reason="VillageCode is Missing";
            return false;
        }
        if(account.getAadhaarNumber()==null || account.getAadhaarNumber().equals("")){
            reason="AadhaarNumber is Missing";
            return false;
        }
        
        if(account.getSameIDFrAddrProof()==null || account.getSameIDFrAddrProof().equals("")){
            reason="SameIDFrAddrProof is Missing";
            return false;
        }
//        if(account.getTelephoneBill()==null || account.getTelephoneBill().equals("") || account.getBankStatement()==null || account.getBankStatement().equals("") || account.getElectricityBill()== null || account.getElectricityBill().equals("") || account.getRationCard()== null || account.getRationCard().equals("") || account.getEmployeeLetter()== null || account.getEmployeeLetter().equals("") || account.getLetterFromPub()== null|| account.getLetterFromPub().equals("") || account.getOthersDocAddr()== null || account.getOthersDocAddr().equals("")){
//            reason="Mandatory filed is Missing";
//            return false;
//        }
//        if(account.getVoterID()==null || account.getVoterID().equals("")){
//            reason="VoterID is Missing";
//            return false;
//        }
        return true;
    }  
public boolean isvalidatenewdedupFileds(SBAccount account) {
    if(account.getAadhaarNumber()==null || account.getAadhaarNumber().equals("")){
            reason="AadhaarNumber is Missing";
            return false;
        }else if(account.getAadhaarNumber().length()!=12){
          reason="InvalidAadhaar Number";
            return false;  
        }
    return true;
    }     

}
