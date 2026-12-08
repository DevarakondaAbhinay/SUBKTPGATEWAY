/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.AadharAuthentication;

import com.subk.dao.RBL_BC_CSR_MappingDao;
import com.subk.dao.TransactionDao;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import com.google.gson.Gson;
import com.subk.core.APIResponse;
import com.subk.dao.StanDao;
import com.subk.util.HttpConnection;
import com.subk.util.RRN_Formation;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Sai Ampolu
 */
public class AadharAuthValidator {
    String bcAgentId = null;
    String data;
    String mc;
    String mi;
    String dpid;
    String rdsVer;
    String rdsId;
    String expireDate;
    String skey;
    String hmac;
    String bcoBank;
    String geolocation;
    String ipAddress;
    String reason;
    String serverUrl;
    String stan;
    String rrn;
    RBL_BC_CSR_MappingDao mappingDao = null;
    TransactionDao tDao = null;
    
    public String doAadhaarAuthention(String bcMobile,String data, String mc, String mi, String dpid, String dc, String rdsVer,
            String rdsId,String expDate, String skey, String hmac, String bcoBank,int bcoId, String aadharNo){
        
        if("RB".equalsIgnoreCase(bcoBank) ){
            
            try{
                ResourceBundle rb = ResourceBundleObject.getInstance();
                serverUrl = rb.getString("RblApiUrl");
                if(serverUrl == null || "".equalsIgnoreCase(serverUrl)){
                    reason = "BankUrl is null";
                    return reason;
                }
                serverUrl = serverUrl+"/doAdhaarAuthentication";
                mappingDao = new RBL_BC_CSR_MappingDao();
                if (!mappingDao.getMappingData(bcoId)) {
                   reason = "BC Vs CSR mapping data is not available in server";
                   return reason;
               }
                bcAgentId =mappingDao.getCsrId();
                if(bcAgentId == null || "".equalsIgnoreCase(bcAgentId)){
                    reason ="CSRId is null";
                    return reason;
                }
//                 StanDao sDao = new StanDao();
//                stan = sDao.getStan(bankId);
//                rrn = new RRN_Formation().formRRN(String.valueOf(stan), serviceProvider);
                
              
                RB_AadharAuthReq adharAuthReq = new RB_AadharAuthReq();
                adharAuthReq.assignValues(bcAgentId, mc, mi, data, rdsId, rdsVer, skey, hmac, dpid, dc, expDate, geolocation, ipAddress);
                String json = new Gson().toJson(adharAuthReq);
                System.out.println(json);
                HttpConnection http = new HttpConnection();
                APIResponse apiResponse = http.httpsPostRequest(serverUrl, json);
                if(apiResponse.getHttpstatuscode()==200){
                    System.out.println("Reason: "+apiResponse.getHttpsReason());
                    System.out.println("AadharAuthenticationResponseBody :"+apiResponse.getResponseBody());
                    return "SUCCESS";
                }
                return "";
            }catch(Exception ex){
                Logger.getLogger(AadharAuthValidator.class.getName()).log(Level.SEVERE, null, ex);
                return "exception in CSR mapping data";
            }
            
        }else if("ING".equalsIgnoreCase(bcoBank)){
            try {
                ResourceBundle rb = ResourceBundleObject.getInstance();
                serverUrl = rb.getString("KotakApiUrl");
                if(serverUrl == null || "".equalsIgnoreCase(serverUrl)){
                    reason = "BankUrl is null";
                    return reason;
                }
                serverUrl = serverUrl + "/doAadharAuthentication";
                Kotak_AadharAuthReq authReq = new Kotak_AadharAuthReq();
                authReq.assignValues(aadharNo, expDate, dc, dpid, hmac, mc, mi, rdsId, rdsVer, skey, data);
                String requestJson =  new Gson().toJson(authReq);
                HttpConnection http = new HttpConnection();
                APIResponse apiResponse = http.httpsPostRequest(serverUrl, requestJson);
                if(apiResponse.getHttpstatuscode() == 200){
                    System.out.println("Reason: "+apiResponse.getHttpsReason());
                    System.out.println("AadharAuthenticationResponseBody :"+apiResponse.getResponseBody());
                    return "SUCCESS";
                }
                return "";
            } catch (Exception ex) {
                Logger.getLogger(AadharAuthValidator.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return null;
    }
}
