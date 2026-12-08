/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.xml;

import com.subk.form.SBAccount;
import com.uniphore.base64Coder.Base64Coder;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.log4j.Logger;

/**
 *
 * @author abhilashd
 */
public class SBAccountOpeningXMLGenerate extends XMLGenerate {

    Logger log = Logger.getLogger(SBAccountOpeningXMLGenerate.class);

    public SBAccountOpeningXMLGenerate(String rootTag) {
        super(rootTag);
    }

    public String generateNewDedupReq(SBAccount sbObj) {
        log.info("##############generateNewDedupReq ############################");
        String xmlString = "<SBNewDedup>"
                + "<userReferenceNumberString>" + Base64Coder.encodeString(String.valueOf(sbObj.getUserreferenceNumber())) + "</userReferenceNumberString>"
                + "<aadhaarNumber>" + Base64Coder.encodeString(sbObj.getAadhaarNumber()) + "</aadhaarNumber>";
        if (sbObj.getPANCard().equals(" ") || sbObj.getPANCard().equals("Null")) {
            xmlString += "<panCard></panCard>";
        } else {
            xmlString += "<panCard>" + Base64Coder.encodeString(sbObj.getPANCard()) + "</panCard>";

        }
        if (sbObj.getPassport().equals(" ") || sbObj.getPassport().equals("Null")) {
            xmlString += "<passport></passport>";
        } else {
            xmlString += "<passport>" + Base64Coder.encodeString(sbObj.getPassport()) + "</passport>";
        }
        if (sbObj.getVoterID().equals(" ") || sbObj.getVoterID().equals("Null")) {
            xmlString += "<voterID></voterID>";
        } else {
            xmlString += "<voterID>" + Base64Coder.encodeString(sbObj.getVoterID()) + "</voterID>";
        }
        if (sbObj.getDrivingLicense().equals(" ") || sbObj.getDrivingLicense().equals("Null")) {
            xmlString += "<drivingLicense></drivingLicense>";
        } else {
            xmlString += "<drivingLicense>" + Base64Coder.encodeString(sbObj.getDrivingLicense()) + "</drivingLicense>";
        }
        xmlString += "</SBNewDedup>";
        log.info("##############generateNewDedupReq ############################");
        return xmlString;
    }

    public String generateAccountOpeningDatareq(SBAccount sbObj, 
            String refNo) {
        String xmlString = "<SBOnlineAccountOpeningdata>"
                + "<userID>" + Base64Coder.encodeString(String.valueOf(sbObj.getCustomerID())) + "</userID>"
                + "<userReferenceNumber>" + Base64Coder.encodeString(refNo) + "</userReferenceNumber>"
                + "<branchCode>" + Base64Coder.encodeString(sbObj.getBranchCode()) + "</branchCode>"
                + "<customerIc>" + Base64Coder.encodeString(String.valueOf(sbObj.getCustomerIc())) + "</customerIc>"
                + "<date>" + Base64Coder.encodeString(String.valueOf(sbObj.getDate())) + "</date>";
        if (sbObj.getCustomershortName().length() > 20) {
            xmlString += "<customershortName>" + Base64Coder.encodeString(sbObj.getCustomershortName().substring(0, 20).toUpperCase()) + "</customershortName>";
        } else {
            xmlString += "<customershortName>" + Base64Coder.encodeString(sbObj.getCustomershortName().toUpperCase()) + "</customershortName>";
        }
        
        if (sbObj.getPrefix().length() > 4) {
            xmlString += "<prefix>" + Base64Coder.encodeString(sbObj.getPrefix().substring(0, 4)) + "</prefix>";
        } else {
            xmlString += "<prefix>" + Base64Coder.encodeString(sbObj.getPrefix()) + "</prefix>";
        }
        
        if (sbObj.getFirstName().length() > 20) {
            xmlString += "<firstName>" + Base64Coder.encodeString(sbObj.getFirstName().substring(0, 20).toUpperCase()) + "</firstName>";
        } else {
            xmlString += "<firstName>" + Base64Coder.encodeString(sbObj.getFirstName().toUpperCase()) + "</firstName>";
        }
        
        if (sbObj.getMiddleName()==null||"".equalsIgnoreCase(sbObj.getMiddleName())||"null".equalsIgnoreCase(sbObj.getMiddleName())) {
            xmlString += "<middleName></middleName>";
        } else {
            xmlString += "<middleName>" + Base64Coder.encodeString(sbObj.getMiddleName().toUpperCase()) + "</middleName>";
        }
        
        if (sbObj.getLastName().length() > 20) {
            xmlString += "<lastName>" + Base64Coder.encodeString(sbObj.getLastName().substring(0, 20).toUpperCase()) + "</lastName>";
        } else {
            xmlString += "<lastName>" + Base64Coder.encodeString(sbObj.getLastName().toUpperCase()) + "</lastName>";
        }
        
        if(sbObj.getPermanentaddrs_sameas_currentaddrs().equalsIgnoreCase("N")){
            
            if (sbObj.getCurrentAddress1().length() > 35) {
                xmlString += "<custAddress1>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCurrentAddress1().substring(0, 35)).toUpperCase()) + "</custAddress1>";
            } else {
                xmlString += "<custAddress1>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress1()).toUpperCase()) + "</custAddress1>";
            }
            if (sbObj.getCurrentAddress2()==null||"".equalsIgnoreCase(sbObj.getCurrentAddress2())||"null".equalsIgnoreCase(sbObj.getCurrentAddress2())) {
                xmlString += "<custAddress2></custAddress2>";
            } else if (sbObj.getCurrentAddress2().length() > 35) {
                xmlString += "<custAddress2>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCurrentAddress2().substring(0, 35)).toUpperCase()) + "</custAddress2>";
            } else {
                xmlString += "<custAddress2>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress2()).toUpperCase()) + "</custAddress2>";
            }
            if (sbObj.getCurrentAddress3()==null||"".equalsIgnoreCase(sbObj.getCurrentAddress3())||"null".equalsIgnoreCase(sbObj.getCurrentAddress3())) {
                xmlString += "<custAddress3></custAddress3>";
            } else if (sbObj.getCurrentAddress3().length() > 35) {
                xmlString += "<custAddress3>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCurrentAddress3().substring(0, 35)).toUpperCase()) + "</custAddress3>";
            } else {
                xmlString += "<custAddress3>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCurrentAddress3()).toUpperCase()) + "</custAddress3>";
            }
        
        }else{
             if (sbObj.getCustAddress1().length() > 35) {
                xmlString += "<custAddress1>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress1().substring(0, 35)).toUpperCase()) + "</custAddress1>";
            } else {
                xmlString += "<custAddress1>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress1()).toUpperCase()) + "</custAddress1>";
            }
            if (sbObj.getCustAddress2()==null||"".equalsIgnoreCase(sbObj.getCustAddress2())||"null".equalsIgnoreCase(sbObj.getCustAddress2())) {
                xmlString += "<custAddress2></custAddress2>";
            } else if (sbObj.getCustAddress2().length() > 35) {
                xmlString += "<custAddress2>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress2().substring(0, 35)).toUpperCase()) + "</custAddress2>";
            } else {
                xmlString += "<custAddress2>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress2()).toUpperCase()) + "</custAddress2>";
            }
            if (sbObj.getCustAddress3()==null||"".equalsIgnoreCase(sbObj.getCustAddress3())||"null".equalsIgnoreCase(sbObj.getCustAddress3())) {
                xmlString += "<custAddress3></custAddress3>";
            } else if (sbObj.getCustAddress3().length() > 35) {
                xmlString += "<custAddress3>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress3().substring(0, 35)).toUpperCase()) + "</custAddress3>";
            } else {
                xmlString += "<custAddress3>" + Base64Coder.encodeString(replcaeSpecialCharecters(sbObj.getCustAddress3()).toUpperCase()) + "</custAddress3>";
            }
        }
        
        if (sbObj.getCustCity().length() > 40) {
            xmlString += "<custCity>" + Base64Coder.encodeString(sbObj.getCustCity().substring(0, 40).toUpperCase()) + "</custCity>";
        } else {
            xmlString += "<custCity>" + Base64Coder.encodeString(sbObj.getCustCity().toUpperCase()) + "</custCity>";
        }
        
        if (sbObj.getCustState().length() > 40) {
            xmlString += "<custState>" + Base64Coder.encodeString(sbObj.getCustState().substring(0, 40).toUpperCase()) + "</custState>";
        } else {
            xmlString += "<custState>" + Base64Coder.encodeString(sbObj.getCustState().toUpperCase()) + "</custState>";
        }
        
        if (sbObj.getZipcode().length() > 6) {
            xmlString += "<zipCode>" + Base64Coder.encodeString(sbObj.getZipcode().substring(0, 6)) + "</zipCode>";
        } else {
            xmlString += "<zipCode>" + Base64Coder.encodeString(sbObj.getZipcode()) + "</zipCode>";
        }
        
        if (sbObj.getCustPhone()==null||"".equalsIgnoreCase(sbObj.getCustPhone())||"null".equalsIgnoreCase(sbObj.getCustPhone())) {
            xmlString += "<custPhone></custPhone>";
        } else {
            xmlString += "<custPhone>" + Base64Coder.encodeString(sbObj.getCustPhone()) + "</custPhone>";
        }
        
        if (sbObj.getCustMobile().length() > 10) {
            xmlString += "<custMobile>" + Base64Coder.encodeString(sbObj.getCust_ekyc_mobileNo().substring(0, 10)) + "</custMobile>";
        } else {
            xmlString += "<custMobile>" + Base64Coder.encodeString(sbObj.getCust_ekyc_mobileNo()) + "</custMobile>";
        }
        
        if (sbObj.getEmailID().equals(" ") || sbObj.getEmailID().equalsIgnoreCase("Null")|| "null".equalsIgnoreCase(sbObj.getEmailID())) {
            xmlString += "<emailID></emailID>";
        } else {
            xmlString += "<emailID>" + Base64Coder.encodeString(sbObj.getEmailID()) + "</emailID>";
        }
        
        if (sbObj.getDateOfBirth().length() > 10) {
            xmlString += "<dateOfBirth>" + Base64Coder.encodeString(sbObj.getDateOfBirth().substring(0, 10)) + "</dateOfBirth>";
        } else {
            xmlString += "<dateOfBirth>" + Base64Coder.encodeString(sbObj.getDateOfBirth()) + "</dateOfBirth>";
        }
        
        if (sbObj.getSex().length() > 1) {
            xmlString += "<sex>" + Base64Coder.encodeString(sbObj.getSex().substring(0, 1).toUpperCase()) + "</sex>";
        } else {
            xmlString += "<sex>" + Base64Coder.encodeString(sbObj.getSex().toUpperCase()) + "</sex>";
        }
        
        if (sbObj.getMaritalStatus().length() > 10) {
            xmlString += "<maritalStatus>" + Base64Coder.encodeString(sbObj.getMaritalStatus().substring(0, 10).toUpperCase()) + "</maritalStatus>";
        } else {
            xmlString += "<maritalStatus>" + Base64Coder.encodeString(sbObj.getMaritalStatus().toUpperCase()) + "</maritalStatus>";
        }
        
        if (sbObj.getReligion().length() > 11) {
            xmlString += "<religion>" + Base64Coder.encodeString(sbObj.getReligion().substring(0, 11)) + "</religion>";
        } else {
            xmlString += "<religion>" + Base64Coder.encodeString(sbObj.getReligion().toUpperCase()) + "</religion>";
        }
        
        if (sbObj.getProfession().length() > 2) {
            xmlString += "<profession>" + Base64Coder.encodeString(sbObj.getProfession().substring(0, 2)) + "</profession>";
        } else {
            xmlString += "<profession>" + Base64Coder.encodeString(sbObj.getProfession()) + "</profession>";
        }
        
        if (sbObj.getStateCode().length() > 2) {
            xmlString += "<stateCode>" + Base64Coder.encodeString(sbObj.getStateCode().substring(0, 2)) + "</stateCode>";
        } else {
            xmlString += "<stateCode>" + Base64Coder.encodeString(sbObj.getStateCode()) + "</stateCode>";
        }
        
        if (sbObj.getDistrictCode().length() > 3) {
            xmlString += "<districtCode>" + Base64Coder.encodeString(sbObj.getDistrictCode().substring(0, 3)) + "</districtCode>";
        } else {
            xmlString += "<districtCode>" + Base64Coder.encodeString(sbObj.getDistrictCode()) + "</districtCode>";
        }
        
        if (sbObj.getSubdistrictCode().length() > 5) {
            xmlString += "<subDistrictCode>" + Base64Coder.encodeString(sbObj.getSubdistrictCode().substring(0, 5)) + "</subDistrictCode>";
        } else {
            xmlString += "<subDistrictCode>" + Base64Coder.encodeString(sbObj.getSubdistrictCode()) + "</subDistrictCode>";
        }
        
        if (sbObj.getVillageCode().length() > 6) {
            xmlString += "<villageCode>" + Base64Coder.encodeString(sbObj.getVillageCode().substring(0, 6)) + "</villageCode>";
        } else {
            xmlString += "<villageCode>" + Base64Coder.encodeString(sbObj.getVillageCode()) + "</villageCode>";
        }
        
        if (sbObj.getAadhaarNumber().length() > 12) {
            xmlString += "<aadhaarNumber>" + Base64Coder.encodeString(sbObj.getAadhaarNumber().substring(0, 12)) + "</aadhaarNumber>";
        } else {
            xmlString += "<aadhaarNumber>" + Base64Coder.encodeString(sbObj.getAadhaarNumber()) + "</aadhaarNumber>";
        }
        
        if (sbObj.getPANCard()==null||"".equalsIgnoreCase(sbObj.getPANCard())||"null".equalsIgnoreCase(sbObj.getPANCard())) {
            xmlString += "<panCard></panCard>";
        } else if (sbObj.getPANCard().length() > 10) {
            xmlString += "<panCard>" + Base64Coder.encodeString(sbObj.getPANCard().substring(0, 10)) + "</panCard>";
        }else{
              xmlString += "<panCard>" + Base64Coder.encodeString(sbObj.getPANCard()) + "</panCard>";
        }
        
        if (sbObj.getVoterID()==null||"".equalsIgnoreCase(sbObj.getVoterID())||"null".equalsIgnoreCase(sbObj.getVoterID())) {
            xmlString += "<voterID></voterID>";
        } else if (sbObj.getVoterID().length() > 10) {
            xmlString += "<voterID>" + Base64Coder.encodeString(sbObj.getVoterID().substring(0, 10)) + "</voterID>";
        }else{
              xmlString += "<voterID>" + Base64Coder.encodeString(sbObj.getVoterID()) + "</voterID>";
        }
        
        if (sbObj.getPassport()==null||"".equalsIgnoreCase(sbObj.getPassport())||"null".equalsIgnoreCase(sbObj.getPassport())) {
            xmlString += "<passport></passport>";
        } else if (sbObj.getPassport().length() > 10) {
            xmlString += "<passport>" + Base64Coder.encodeString(sbObj.getPassport().substring(0, 10)) + "</passport>";
        }else{
              xmlString += "<passport>" + Base64Coder.encodeString(sbObj.getPassport()) + "</passport>";
        }
        
        if (sbObj.getDrivingLicense()==null||"".equalsIgnoreCase(sbObj.getDrivingLicense())||"null".equalsIgnoreCase(sbObj.getDrivingLicense())) {
            xmlString += "<drivingLicense></drivingLicense>";
        } else if (sbObj.getDrivingLicense().length() > 10) {
            xmlString += "<drivingLicense>" + Base64Coder.encodeString(sbObj.getDrivingLicense().substring(0, 10)) + "</drivingLicense>";
        }else{
              xmlString += "<drivingLicense>" + Base64Coder.encodeString(sbObj.getDrivingLicense()) + "</drivingLicense>";
        }
        
        if (sbObj.getSameIDFrAddrProof().length() > 1) {
            xmlString += "<sameIDFrAddrProof>" + Base64Coder.encodeString(sbObj.getSameIDFrAddrProof().substring(0, 1).toUpperCase()) + "</sameIDFrAddrProof>";
        } else {
            xmlString += "<sameIDFrAddrProof>" + Base64Coder.encodeString(sbObj.getSameIDFrAddrProof().toUpperCase()) + "</sameIDFrAddrProof>";
        }
        
        if (sbObj.getTelephoneBill().length() > 1) {
            xmlString += "<telephoneBill>" + Base64Coder.encodeString(sbObj.getTelephoneBill().substring(0, 1).toUpperCase()) + "</telephoneBill>";
        } else {
            xmlString += "<telephoneBill>" + Base64Coder.encodeString(sbObj.getTelephoneBill().toUpperCase()) + "</telephoneBill>";
        }
        
        if (sbObj.getBankStatement().length() > 1) {
            xmlString += "<bankStatement>" + Base64Coder.encodeString(sbObj.getBankStatement().substring(0, 1).toUpperCase()) + "</bankStatement>";
        } else {
            xmlString += "<bankStatement>" + Base64Coder.encodeString(sbObj.getBankStatement().toUpperCase()) + "</bankStatement>";
        }
        
        if (sbObj.getElectricityBill().length() > 1) {
            xmlString += "<electricityBill>" + Base64Coder.encodeString(sbObj.getElectricityBill().substring(0, 1).toUpperCase()) + "</electricityBill>";
        } else {
            xmlString += "<electricityBill>" + Base64Coder.encodeString(sbObj.getElectricityBill().toUpperCase()) + "</electricityBill>";
        }
        
        if (sbObj.getRationCard().length() > 1) {
            xmlString += "<rationCard>" + Base64Coder.encodeString(sbObj.getRationCard().substring(0, 1).toUpperCase()) + "</rationCard>";
        } else {
            xmlString += "<rationCard>" + Base64Coder.encodeString(sbObj.getRationCard().toUpperCase()) + "</rationCard>";
        }
        
        if (sbObj.getEmployeeLetter().length() > 1) {
            xmlString += "<employeeLetter>" + Base64Coder.encodeString(sbObj.getEmployeeLetter().substring(0, 1).toUpperCase()) + "</employeeLetter>";
        } else {
            xmlString += "<employeeLetter>" + Base64Coder.encodeString(sbObj.getEmployeeLetter().toUpperCase()) + "</employeeLetter>";
        }
        
        if (sbObj.getLetterFromPub().length() > 1) {
            xmlString += "<letterFromPub>" + Base64Coder.encodeString(sbObj.getLetterFromPub().substring(0, 1).toUpperCase()) + "</letterFromPub>";
        } else {
            xmlString += "<letterFromPub>" + Base64Coder.encodeString(sbObj.getLetterFromPub().toUpperCase()) + "</letterFromPub>";
        }
        
        if (sbObj.getOthersDocAddr().length() > 1) {
            xmlString += "<othersDocAddr>" + Base64Coder.encodeString(sbObj.getOthersDocAddr().substring(0, 1).toUpperCase()) + "</othersDocAddr>";
        } else {
            xmlString += "<othersDocAddr>" + Base64Coder.encodeString(sbObj.getOthersDocAddr().toUpperCase()) + "</othersDocAddr>";
        }
        if (sbObj.getOthersDocAddr().length() > 1) {
            xmlString += "<selfDeclaration>" + Base64Coder.encodeString(sbObj.getOthersDocAddr().substring(0, 1).toUpperCase()) + "</selfDeclaration>";
        } else {
            xmlString += "<selfDeclaration>" + Base64Coder.encodeString(sbObj.getOthersDocAddr().toUpperCase()) + "</selfDeclaration>";
        }
        
        xmlString += "</SBOnlineAccountOpeningdata>";
        log.info("##############generateNewDedupReq ############################");
        return xmlString;
    }

    public String response(String status, String reason) {
        String resp = "";
        resp += "<" + rootTg + ">";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</" + rootTg + ">";
        return resp;
    }

    public String sendresponse(String status, String reason) {
        String resp = "";
        resp += "<" + rootTg + ">";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</" + rootTg + ">";
        return resp;
    }

    public String sendhashmapresponse(HashMap tags) {
        String resp = "";
        resp += "<" + rootTg + ">";
        Iterator it = tags.keySet().iterator();
        Object key = null;
        while (it.hasNext()) {
            key = it.next();
            resp += "<" + key + ">" + tags.get(key) + "</" + key + ">";
        }
        resp += "</" + rootTg + ">";
        return resp;
    }
    
    public String replcaeSpecialCharecters(String rplceString){
        String text = null;
        text = rplceString.replaceAll("[^a-zA-Z0-9/ ]", " ");
        System.out.println(text); 
        return text;
    }
    

}
