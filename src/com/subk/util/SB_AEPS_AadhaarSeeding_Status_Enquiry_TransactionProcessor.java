/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.form.AEPS_TransactionForm;
import com.subk.form.Aadhaar_SeedingForm;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public class SB_AEPS_AadhaarSeeding_Status_Enquiry_TransactionProcessor extends SB_Aadhaar_Seeding_Status_Enquiry_eKYC_TransactionProcessor {

    Aadhaar_SeedingForm aadhaarSeedingForm;

    public SB_AEPS_AadhaarSeeding_Status_Enquiry_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
        aadhaarSeedingForm = (Aadhaar_SeedingForm) aepsForm;
    }

    public String getResponse(HashMap map) {
        aadhaarSeedingForm = (Aadhaar_SeedingForm) aepsForm;
        System.out.println("Inputdata:" + map);
        String response = "";
//        response += "<SUBK_GATEWAY>";
//        response += "<CUSNAME>" + map.get("name") + "</CUSNAME>";
//        response += "<DOB>" + map.get("dob") + "</DOB>";
//        response += "<GENDER>" + map.get("gender") + "</GENDER>";
//        response += "<PHONE>" + map.get("phone") + "</PHONE>";
//        response += "<EMAIL>" + map.get("email") + "</EMAIL>";
//        response += "<CO>" + map.get("co") + "</CO>";
//        response += "<STREET>" + map.get("street") + "</STREET>";
//        response += "<HOUSE>" + map.get("house") + "</HOUSE>";
//        response += "<LM>" + map.get("lm") + "</LM>";
//        response += "<LC>" + map.get("lc") + "</LC>";
//        response += "<VTC>" + map.get("vtc") + "</VTC>";
//        response += "<SUBDIST>" + map.get("subdist") + "</SUBDIST>";
//        response += "<DIST>" + map.get("dist") + "</DIST>";
//        response += "<STATE>" + map.get("state") + "</STATE>";
//        response += "<PC>" + map.get("pc") + "</PC>";
//        response += "<PO>" + map.get("po") + "</PO>";
//        response += "<PHT>" + (org.json.simple.JSONArray) map.get("pht") + "</PHT>";
////        response += "<PHT>" + map.get("pht") + "</PHT>";
//        response += "<SOURCE_AADHAAR_NO>" + map.get("uid") + "</SOURCE_AADHAAR_NO>";
//        response += "<RET>" + map.get("ret") + "</RET>";
//        response += "<STATUS>" + map.get("respCode") + "</STATUS>";
//        response += "<REASON>" + map.get("respDesc") + "</REASON>";
//        response += "<UIDAIAUTHCODE>" + map.get("uidaiAuthCode") + "</UIDAIAUTHCODE>";
//        response += "<IASKREFID>" + map.get("iaskRefId") + "</IASKREFID>";
//        response += "<RRN>" + map.get("rrn") + "</RRN>";
//        response += "<GENERATEDKEYFORKYCRESPONSE>" + map.get("generatedKeyForKycResponse") + "</GENERATEDKEYFORKYCRESPONSE>";
//        response += "<BCOID>" + bcoId + "</BCOID>";
//        response += "<BCOMOBILE>" + bcoMobile + "</BCOMOBILE>";
//        response += "<TRANSID>" + transID + "</TRANSID>";
//        response += "<TRANSTYPE>Aadhaar Seeding</TRANSTYPE>";
//        response += "<SERVICE_TYPE>" + serviceType + "</SERVICE_TYPE>";
//        response += "<TRANSDATETIME>" + transactionDatetime + "</TRANSDATETIME>";
//        response += "<BANK>" + serviceProvider + "</BANK>";
//        response += "<BCONAME>" + bcName + "</BCONAME>";
//        response += "<TERMINALLOC>" + terminalLoc + "</TERMINALLOC>";
//        response += "<TERMINALID>" + terminalId + "</TERMINALID>";
//        response += "<TERMINALID>" + terminalId + "</TERMINALID>";
//        response += "<AUTHCODE>" + terminalId + "</AUTHCODE>";
//        response += " <CUSTACCNO>" + aadhaarSeedingForm.getAccount_No() + " </CUSTACCNO>";
//        response += " <CUST_BANK_ID>" + aadhaarSeedingForm.getCustBankId() + " </CUST_BANK_ID>";
//        response += "</SUBK_GATEWAY>";

      
        response += "<SUBK_GATEWAY>";
//        response += "<CUSNAME>" + map.get("name") + "</CUSNAME>";
//        response += "<DOB>" + map.get("dob") + "</DOB>";
//        response += "<GENDER>" + map.get("gender") + "</GENDER>";
//        response += "<PHONE>" + map.get("phone") + "</PHONE>";
//        response += "<EMAIL>" + map.get("email") + "</EMAIL>";
//        response += "<CO>" + map.get("co") + "</CO>";
//        response += "<STREET>" + map.get("street") + "</STREET>";
//        response += "<HOUSE>" + map.get("house") + "</HOUSE>";
//        response += "<LM>" + map.get("lm") + "</LM>";
//        response += "<LC>" + map.get("lc") + "</LC>";
//        response += "<VTC>" + map.get("vtc") + "</VTC>";
//        response += "<SUBDIST>" + map.get("subdist") + "</SUBDIST>";
//        response += "<DIST>" + map.get("dist") + "</DIST>";
//        response += "<STATE>" + map.get("state") + "</STATE>";
//        response += "<PC>" + map.get("pc") + "</PC>";
//        response += "<PO>" + map.get("po") + "</PO>";
//        response += "<PHT>" +(org.json.simple.JSONArray) map.get("pht") + "</PHT>";
//        response += "<PHT>" + map.get("pht") + "</PHT>";
        response += "<SOURCE_AADHAAR_NO>" + aepsForm.getSrcAadhaarNo() + "</SOURCE_AADHAAR_NO>";
//        response += "<RET>" + map.get("ret") + "</RET>";
        response += "<STATUS>" + map.get("respCode") + "</STATUS>";
        response += "<REASON>" + map.get("respDesc") + "</REASON>";
        response+="<BANK_NAME>"+map.get("bankName")+"</BANK_NAME>";
//        response+="<BANKIIN>"+map.get("bankIIN")+"</BANKIIN>";
        response+="<MAPPINGSTATUS>"+map.get("mappingStatus")+"</MAPPINGSTATUS>";
        
        response += "<UIDAIAUTHCODE>" + map.get("uidaiAuthCode") + "</UIDAIAUTHCODE>";
//        response += "<IASKREFID>" + map.get("iaskRefId") + "</IASKREFID>";
        response += "<RRN>" + map.get("rrn") + "</RRN>";
//        response += "<GENERATEDKEYFORKYCRESPONSE>" + map.get("generatedKeyForKycResponse") + "</GENERATEDKEYFORKYCRESPONSE>";
      //  response += "<BCOID>" + bcoId + "</BCOID>";
        response += "<BCOMOBILE>" + bcoMobile + "</BCOMOBILE>";
//        response += "<TRANSID>" + transID + "</TRANSID>";
//        response += "<TRANSTYPE>eKYC</TRANSTYPE>";
        response += "<SERVICE_TYPE>" + serviceType + "</SERVICE_TYPE>";
        
//        response += "<TRANSDATETIME>" + transactionDatetime + "</TRANSDATETIME>";
//        response += "<BANK>" + serviceProvider + "</BANK>";
//        response += "<BCONAME>" + bcName + "</BCONAME>";
//        response += "<TERMINALLOC>" + terminalLoc + "</TERMINALLOC>";
//        response += "<TERMINALID>" + terminalId + "</TERMINALID>";
//        response += "<TERMINALID>" + terminalId + "</TERMINALID>";
//        response += "<AUTHCODE>" + terminalId + "</AUTHCODE>";
        response += "</SUBK_GATEWAY>";






        logger.info("response:" + response);

        return response;
    }
}
