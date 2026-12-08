/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.RBL_BC_CSR_MappingDao;
import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.rb.dao.TransactionRBDao;
import com.subk.rbl.AEPSAadharAuthRequest;
import com.subk.rbl.AEPSAadharAuthResponse;
import com.subk.rbl.RblAPIService;
import com.subk.rbl.RblAPIServiceImpl;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class RB_AEPS_AadhaarAuthentication extends AEPS_TransactionProcessor {

    String licenceKey;
    String csrId;
    String freshnessFactor;
    String serverResponse;
    RBL_BC_CSR_MappingDao mappingDao;

    public RB_AEPS_AadhaarAuthentication(AEPS_TransactionForm aepsForm) {
        super(aepsForm);
    }

    @Override
    public boolean setVariables() {
        super.setVariables();
//        mti = AEPSConstants.SB_MTI;
        logger.info("MTI:" + mti);
//        procCode = AEPSConstants.SB_PROCODE.get(serviceType);
        procCode = "100000";
        srcIINNo = "607393";
        posMode = "019";

        logger.info("procCode:" + procCode);


        return true;
    }

    @Override
    public boolean setDBVariables() {
//        super.setDBVariables();

        TransactionDao tDao = new TransactionDao();

        bcoId = (tDao.getBcoId(bcoMobile));
        logger.info("BcoId:" + bcoId);
        serviceProvider = tDao.getBCOBank(bcoMobile);
        logger.info("Service provider:" + serviceProvider);
        bankId = tDao.getBankId(serviceProvider);
        logger.info("Bank id:" + bankId);

        try {

            ResourceBundle rb = ResourceBundleObject.getInstance();
            serverUrl = rb.getString("RblApiUrl");
            if (serverUrl == null) {
                status = "S5";
                reason = "FIGUrl is not defined";
                return false;
            }

        } catch (Exception e) {
        }
        //code to set Complete server url

//            serverUrl = "http://" + serverUrl + AEPSConstants.AXIS_AEPS_DEMO_URL;
//            logger.info("URL:" + serverUrl);

        mappingDao = new RBL_BC_CSR_MappingDao();
            if (!mappingDao.getMappingData(bcoId)) {
                status = "S5";
                reason = "BC Vs CSR mapping data is not available in server";
                return false;
            }

            terminalId = mappingDao.getImei();
//            deviceId = mappingDao.getDeviceId();
            csrId = mappingDao.getCsrId();
//            csrPassword = mappingDao.getCsrPassword();
            freshnessFactor = mappingDao.getFreshnessFactor();

        BCOTerminalDetailsDao terminalDao = new BCOTerminalDetailsDao();
        if (!terminalDao.loadTerminalDetails(bcoId)) {
            status = "S5";
            reason = "Bco terminal Details are not found";
            return false;
        }

        terminalId = terminalDao.getTerminalId();
        logger.info("terminalId:" + terminalId);
//        terminalLoc = terminalDao.getTerminalLocation();
//        logger.info("terminalLoc:" + terminalLoc);
        agentID = terminalDao.getAgentId();
        logger.info("agentID:" + agentID);
        stateId = terminalDao.getStateCode(bcoId);
        logger.info("State Code:" + stateId);
        bcName = terminalDao.getBcName();
        logger.info("bcName:" + bcName);
        bcoPinCode = terminalDao.getPincode();
        logger.info("bcoPinCode:" + bcoPinCode);

//        if (terminalId == null || terminalLoc == null) {
//            status = "S5";
//            reason = "Bco terminal Details are null";
//            return false;
//        }
//        if (stateId == null) {
//            status = "S5";
//            reason = "Bco state Code missing";
//            return false;
//        }
//        if (bcoPinCode == null) {
//            status = "S5";
//            reason = "bco PinCode missing";
//            return false;
//        }


        serverUrl = serverUrl + "/doAdhaarAuthentication";//(Changed "http://" + serverUrl to serverUrl)
        logger.info("URL:" + serverUrl);
        return true;


    }


    @Override
    public boolean createServerRequest() {

        pan = srcIINNo + "0" + srcAadhaarNo;
//        String caId = null;
//        String bcoName = null;
        String terminalLocation = null;
        
//        String caTa = null;
//        String aua = "0000470000";
//        String subAua = "0000470000";
//        String ver = "1.0";
//        String acqId="200021";
//
//        try {
//            ResourceBundle rb = ResourceBundleObject.getInstance();
//            licenceKey = rb.getString("RB_AEPS_LICENCEKEY");
//
//            if (licenceKey == null) {
//                aepsForm.setStatus("S5");
//                aepsForm.setReason("Licence key missing");
//                return false;
//            }
//
//            ver = rb.getString("RB_AEPS_VERSION");
//
//            if (ver == null) {
//                aepsForm.setStatus("S5");
//                aepsForm.setReason("Bank API version not configured");
//                return false;
//            }
//
//            caId = "RNUSBK0" + terminalId;
//            logger.info("caId:" + caId);
//            bcoName = new String(AppendLength.appendLength(bcName.getBytes(), "ALPHA", 23));
//            logger.info("bcoName:" + bcoName);
          
//            stId = new String(AppendLength.appendLength(stateId.getBytes(), "NUMERIC", 2));
//            stId = "AP";
//            caTa = new String(AppendLength.appendLength((bcoName + terminalLocation + stateId + "IN").getBytes(), "ALPHA", 40));
//            logger.info("caTa:" + caTa);
//        } catch (Exception e) {
//            logger.info("caTa ex:" + e.getMessage());
//            aepsForm.setStatus("S5");
//            aepsForm.setReason("Invalid bcName or Terminal Loc or StateId");
//            return false;
//        }

//        terminalLocation = new String(AppendLength.appendLength(terminalLoc.getBytes(), "ALPHA", 13));
//        logger.info("terminalLocation:" + terminalLocation);
        String transDateTime = null;
        String localTransTime = null;
        String localDate = null;
        try {
            String datetime1 = aepsForm.getTransDatetime();
//    datetime1  = datetime1.substring(0, 4) + "-" + datetime1.substring(4, 6) + "-" + datetime1.substring(6, 8) + "T" + datetime1.substring(8, 10) + ":" + datetime1.substring(10, 12) + ":" + datetime1.substring(12, 14);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            Date tDate = sdf.parse(datetime1);
//        String transDateTime = datetime1.substring(4);
            transDateTime = sdf.format(new java.sql.Timestamp(tDate.getTime() - 19800000));
            transDateTime = transDateTime.substring(4);
            localTransTime = datetime1.substring(8);
            localDate = datetime1.substring(4, 8);

        } catch (Exception e) {
            logger.info("caTa ex:" + e.getMessage());
            aepsForm.setStatus("S5");
            aepsForm.setReason("Unable to form transaction times");
            return false;
        }

        AEPSAadharAuthRequest adhaarAuthRequest = new AEPSAadharAuthRequest();
        adhaarAuthRequest.setBcAgentId(csrId);
        adhaarAuthRequest.setCi(aepsForm.getPublicKeyExpDate());
        adhaarAuthRequest.setDc(aepsForm.getDc());
        adhaarAuthRequest.setDpId(aepsForm.getDpId());
        adhaarAuthRequest.setGeoLocation(aepsForm.getLatitude()+","+aepsForm.getLongitude());
        adhaarAuthRequest.setHmac(aepsForm.getHmac());
        adhaarAuthRequest.setIpAddress(aepsForm.getIpAddress());
        adhaarAuthRequest.setMc(aepsForm.getMc());
        adhaarAuthRequest.setMi(aepsForm.getMi());
        adhaarAuthRequest.setPid(aepsForm.getFingerPrint());
        adhaarAuthRequest.setRdsId(aepsForm.getRdServiceId());
        adhaarAuthRequest.setRdsVer(aepsForm.getRdServiceVersion());
        adhaarAuthRequest.setRequestId(String.valueOf(transID));
        adhaarAuthRequest.setSessionKey(aepsForm.getSessionKey());

//        serverRequest = "<Request_auth>"
//                + "<TransactionInfo>"
//                + "<Pan>" + pan + "</Pan>"
//                + "<Proc_Code>" + procCode + "</Proc_Code>"
//                + "<Transm_Date_time>" + transDateTime + "</Transm_Date_time>"
//                + "<Stan>" + stan + "</Stan>"
//                + "<Local_Trans_Time>" + localTransTime + "</Local_Trans_Time>"
//                + "<Local_date>" + localDate + "</Local_date>"
//                + "<Mcc>6012</Mcc>"
//                + "<Pos_entry_mode>019</Pos_entry_mode>"
//                + "<Pos_code>05</Pos_code>"
//                + "<AcqId>"+acqId+"</AcqId>"
//                + "<RRN>" + rrn + "</RRN>"
//                + "<CA_Tid>" + terminalId + "</CA_Tid>"
//                //                + "<CA_Tid>  public</CA_Tid>"
//                + "<CA_ID>RNUSBK064290684</CA_ID>"
//                + "<CA_TA>" + caTa + "</CA_TA>"
//                + "</TransactionInfo>"
//                + "<Auth uid='" + srcAadhaarNo + "' tid='" + terminalId + "' ac='" + aua + "' sa='" + subAua + "' ver='" + ver + "' txn='" + rrn + "' lk='" + licenceKey + "'>"
//                //                + "<Auth uid='" + srcAadhaarNo + "' tid='public' ac='STGRTNKR01' sa='STGRTNKR01' ver='1.6' txn='" + rrn + "' lk='" + licenceKey + "'>"
//                + "<Uses pi='n' pa='n' pfa='n' bio='y' bt='FMR' pin='n' otp='n' />"
//                + "<Meta udc='RNUSBK064290684' fdc='NC' idc='NA' pip='182.18.132.237' lot='P' lov='" + bcoPinCode + "'/>"
//                + "<Skey ci='" + expDate + "'>" + encSKey + "</Skey>"
//                + "<Data type='X'>" + fingerPrint + "</Data>"
//                + "<Hmac>" + hmac + "</Hmac>"
//                + "</Auth>"
//                + "</Request_auth>";

        serverRequest = new Gson().toJson(adhaarAuthRequest);



        return true;
    }

    @Override
    public boolean sendServerRequest() {
        try {
            logger.info("serverUrl:" + serverUrl);
            logger.info("serverRequest:" + serverRequest);
//            serverResponse = new UrlHit().hitServer(serverUrl, serverRequest);
//            HttpRequestHandler httpRequest = new HttpRequestHandler();
//            serverResponse = httpRequest.httpRequestHandle2(serverUrl, serverRequest);
            RblAPIService rblAPIService=new RblAPIServiceImpl();
            APIResponse apiResponse=rblAPIService.doAEPSTransaction(serverRequest, serverUrl);
            serverResponse = apiResponse.getResponseBody();
            logger.info("Server Response:" + serverResponse);
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean readSeverResponse() {
        try {
//            respProcCode = serverResponse.get("Proc_Code") == null ? null : serverResponse.get("Proc_Code").toString();
//            logger.info("respProcCode:" + respProcCode);
//            respStan = serverResponse.get("Stan") == null ? null : serverResponse.get("Stan").toString();
//            logger.info("respStan:" + respStan);
//            respDatetime = serverResponse.get("Transm_Date_time") == null ? null : serverResponse.get("Transm_Date_time").toString();
//            logger.info("respDatetime:" + respDatetime);
//            respCode = serverResponse.get("ResponseCode") == null ? null : serverResponse.get("ResponseCode").toString();
//            logger.info("respCode:" + respCode);
//            field90 = serverResponse.get("ResponseMsg") == null ? null : serverResponse.get("ResponseMsg").toString();
//            logger.info("Response message:" + field90);

               
              AEPSAadharAuthResponse aadharAuthResponse = new Gson().fromJson(serverResponse,AEPSAadharAuthResponse.class);
              logger.info(aadharAuthResponse.toString());
              if(aadharAuthResponse.getStatus().equalsIgnoreCase("00") && aadharAuthResponse.getStatus() != null){
                  aepsForm.setStatus(aadharAuthResponse.getStatus());
                  aepsForm.setReason("Login Success");
              }else{
                  aepsForm.setStatus(aadharAuthResponse.getStatus());
                  aepsForm.setReason(aadharAuthResponse.getReason());
              }
              
              logger.info("Aadhar Authentication status: "+aadharAuthResponse.getStatus());
              logger.info("Reason:"+aadharAuthResponse.getReason());

            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean updateBcofloat() {
        return true;
    }

    
    @Override
    public boolean setFinalResponse(){
        return true;
    }
    
    @Override
    public boolean saveTransDetails() {     
        TransactionRBDao transDao = new TransactionRBDao();
        logger.info("This RB_AEPS_XML AADHAR AUTHENTICATION");
        transID = transDao.insertAEPSTxnDetails(String.valueOf(stan), String.valueOf(bcoId), ucid, Float.valueOf(transAmt), serviceType, null, serviceProvider, transStatus, channel, authType, remarks,aepsForm.getLoanAccountNo());
        logger.info("transID:" + transID);
        if (transID == 0) {
            logger.info("Inserting Transaction details failed:" + transDao.getReason());
            status = "S5";
            reason = transDao.getReason();
            return false;
        }
        transDao.closeDBConnections();
        return true;
    }
    
    @Override
    public boolean updateTransStatus() {
        TransactionRBDao transDao = new TransactionRBDao();
        try {
            boolean rslt = transDao.updateTransactionStatus(transID, transStatus, remarks);
            if (!rslt) {
                status = "S5";
                reason = transDao.getReason();
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        } finally {
            transDao.closeDBConnections();
        }
    }
}
