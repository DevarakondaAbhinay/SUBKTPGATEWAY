/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.EKYCDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.form.Aadhaar_SeedingForm;
import com.subk.json.EKYC;
import com.subk.json.EKYCParser;
import com.uniphore.common.UrlHit;
import java.util.HashMap;

/**
 *
 * @author Ramakrishna-IT
 */
public class SB_Aadhaar_Seeding_Status_Enquiry_eKYC_TransactionProcessor extends AEPS_TransactionProcessor {

    static String mcc = "6012";
    static String posCode = "05";
    static String bio = "Y";
    static String bt = "FMR";
    /*static String pip = "127.0.0.1";
    static String fdc = "NC";
    static String idc = "NA";
    static String lot = "P";*/
    static String type = "X";
    public String communicationId ="";
    

    public SB_Aadhaar_Seeding_Status_Enquiry_eKYC_TransactionProcessor(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
    }

    @Override
    public boolean setVariables() {
        return super.setVariables();
    }

    @Override
    public boolean setDBVariables() {
        if (!super.setDBVariables()) {
            return false;
        }
        serverUrl = "http://" + serverUrl + AEPSConstants.SB_AadhaarSeeding_DEMO_URL;
        logger.info("URL:" + serverUrl);
        return true;

    }

//    @Override
//    public boolean generateRRN() {
//        return true;
//    }
    @Override
    public boolean saveRequestDetails() {
        return true;
    }

    @Override
    public boolean createServerRequest() {
        //Code to form JSON reqeust

        EKYC eKyc = new EKYC();
        eKyc.setMcc(mcc);
        eKyc.setPosEntryMode(posMode);
        eKyc.setPosCode("05");
        eKyc.setCaTid(terminalId);

        try {
//            System.out.println("modifing TerminalID");
            String tId = new String(AppendLength.appendLength((terminalId).getBytes(), "NUMERIC", 12));
//            System.out.println("Mod TerminalID:"+tId);
            logger.info("Mod TerminalID:" + tId);
            String caId = new String(AppendLength.appendLength(("SYB" + tId).getBytes(), "ALPHA", 15));
            logger.info("caId:" + caId);
            eKyc.setCaId(caId);
            eKyc.setUdc(caId);
        } catch (Exception e) {
            logger.error("caId formation Ex:" + e.getMessage());
            aepsForm.setStatus("S5");
            aepsForm.setReason("Invalid Terminal ID");
            return false;
        }

        try {
            String bcoName = new String(AppendLength.appendLength(bcName.getBytes(), "ALPHA", 23));
            logger.info("bcoName:" + bcoName);
            String terminalLocation = new String(AppendLength.appendLength(terminalLoc.getBytes(), "ALPHA", 13));
            logger.info("terminalLocation:" + terminalLocation);
            String stId = new String(AppendLength.appendLength(stateId.getBytes(), "NUMERIC", 2));
            logger.info("stId:" + stId);
            //Address of BC
            String caTa = new String(AppendLength.appendLength((bcoName + terminalLocation + stId + "IN").getBytes(), "ALPHA", 40));
            logger.info("caTa:" + caTa);
            eKyc.setCaTa(caTa);
        } catch (Exception e) {
            logger.info("caTa ex:" + e.getMessage());
            aepsForm.setStatus("S5");
            aepsForm.setReason("Invalid bcName or Terminal Loc or StateId");
            return false;
        }

        eKyc.setBio(bio);
        eKyc.setBt(bt);
//        eKyc.setUdc("SUBK" + bcoId);
        /*eKyc.setPip(pip);
        eKyc.setFdc(fdc);
        eKyc.setIdc(idc);
        eKyc.setLot(lot);
        eKyc.setLov(bcoPinCode);*/
        eKyc.setCi(expDate);
        eKyc.setEncodedSk(encSKey);
        eKyc.setType(type);
        eKyc.setEncodedValue(fingerPrint);
        eKyc.setEncodedHmac(hmac);
        eKyc.setUid(srcAadhaarNo);
        eKyc.setDpid(aepsForm.getDpId());
        eKyc.setRdsid(aepsForm.getRdServiceId());
        eKyc.setRdsver(aepsForm.getRdServiceVersion());
        eKyc.setDc(aepsForm.getDc());
        eKyc.setMi(aepsForm.getMi());
        eKyc.setMc(aepsForm.getMc());

        //added for EKYC 2.5
         communicationId = "SYB06" + rrn;
        eKyc.setCommunicatioId(communicationId);

//        SimpleDateFormat sdf11 = new SimpleDateFormat("yyyy-MM-dd");
//        SimpleDateFormat sdf22 = new SimpleDateFormat("HH:mm:ss");
//        String datetime1 = sdf11.format(new Date()) + "T" + sdf22.format(new Date());
        String datetime1 = aepsForm.getTransDatetime();
        datetime1 = datetime1.substring(0, 4) + "-" + datetime1.substring(4, 6) + "-" + datetime1.substring(6, 8) + "T" + datetime1.substring(8, 10) + ":" + datetime1.substring(10, 12) + ":" + datetime1.substring(12, 14);
        eKyc.setPidTs(datetime1);
        logger.info("datetime1:" + datetime1);
        serverRequest = eKyc.getBioJSONString();
//        logger.info("serverRequest:" + serverRequest);

        return true;
    }

    @Override
    public boolean sendServerRequest() {
        try {
            logger.info("serverUrl:" + serverUrl);
//            logger.info("serverRequest:" + serverRequest);
            UrlHit urlHit = new UrlHit();

            String serverResp = urlHit.hitMappingServer(serverUrl, serverRequest);
            logger.info("serverResp:" + serverResp);

            //Code to read JSON response
            EKYCParser parser = new EKYCParser(serverResp);
//            logger.info("Parsed Resp:" + serverResponse);
            serverResponse = parser.getBioParsedData();
//            logger.info("serverResponse:"+serverResponse);

        } catch (Exception e) {
            logger.error("Unable to send request to server:" + e.getMessage());
//            respCode = "S5";
//            reason = e.getMessage();

            aepsForm.setStatus("S5");
            aepsForm.setReason("Invalid bcName or Terminal Loc or StateId");

            return false;
        }

        return true;
    }

    @Override
    public boolean readSeverResponse() {
        aepsForm.setStatus((String) serverResponse.get("respCode"));
        aepsForm.setReason((String) serverResponse.get("respDesc"));
        respCode = (String) serverResponse.get("respCode");
        aepsForm.setRrn((String) serverResponse.get("rrn"));
        aepsForm.setBankIIN((String) serverResponse.get("bankIIN"));
        aepsForm.setMappingStatus((String) serverResponse.get("mappingStatus"));
        aepsForm.setBankName((String) serverResponse.get("bankName"));
        logger.info("Response code:" + respCode);
        String resp = getResponse(serverResponse);
//        logger.info("Response:" + resp);
        transForm.setDesp(resp);
        System.out.println("transForm.get     " + transForm.getDesp());
        System.out.println("resp in XMLLLLLLLLLLLLLLLLLLLLLLLl  " + resp);

        remarks = serverResponse.get("rrn") == null ? null : serverResponse.get("rrn").toString();

        transForm.setSubk_status("Success");
        return true;
    }

    @Override
    public boolean saveResponseDetails() {

        HashMap respDate = serverResponse;

        String rDesc = (String) respDate.get("respDesc");
        try {
            rDesc = rDesc.replace("'", "");
        } catch (Exception e) {
            logger.error("RespDec Ex:" + e.getMessage());
        }

        EKYCDao ekycDao = new EKYCDao();
        try {
            ekycDao.AadhaarSeedingStatusEnquiryResponse((String) respDate.get("communicationId"), (String) respDate.get("rrn"), (String) respDate.get("respCode"), (String) respDate.get("ts"), (String) respDate.get("bankIIN"), (String) respDate.get("bankName"), (String) respDate.get("mappingStatus"), rDesc, (String) respDate.get("uidaiAuthCode"), (String) respDate.get("txn"), (String) respDate.get("lastUpdatedTime"));
        } finally {
            ekycDao.closeDBConnections();
        }
        return true;
    }

    @Override
    public boolean updateBcofloat() {
        return true;
    }

    @Override
    public boolean setFinalResponse() {
        //Code to form final reasponse

        return true;
    }

    public String getResponse(HashMap map) {

        System.out.println("HASHMappppppppppppppppppppppppppppppppppppppppppppp  " + map);

        String response = "";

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
        response += "<SOURCE_AADHAAR_NO>" + map.get("uid") + "</SOURCE_AADHAAR_NO>";
//        response += "<RET>" + map.get("ret") + "</RET>";
        response += "<STATUS>" + map.get("respCode") + "</STATUS>";
        response += "<REASON>" + map.get("respDesc") + "</REASON>";
        response += "<BANK_NAME>" + map.get("bankName") + "</BANK_NAME>";
        response += "<BANKIIN>" + map.get("bankIIN") + "</BANKIIN>";
        response += "<MAPPINGSTATUS>" + map.get("mappingStatus") + "</MAPPINGSTATUS>";

//        response += "<UIDAIAUTHCODE>" + map.get("uidaiAuthCode") + "</UIDAIAUTHCODE>";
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

//        logger.info("response:" + response);
        return response;
    }

}
