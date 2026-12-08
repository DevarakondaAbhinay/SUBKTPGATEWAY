package com.subk.ubiekyc.services;

import com.google.gson.Gson;
import com.subk.ubiekyc.model.Ekyc_Request;
import com.subk.ubiekyc.transactions.EkycTransaction;
import com.subk.ubiekyc.transactions.EkycTransactionImpl;
import com.subk.util.ResourceBundleObjectForUBI;
import java.util.HashMap;
import java.util.ResourceBundle;

/**
 *
 * @author subashkumar.s
 */
public class EkycServiceImpl implements EkycService{
    private String vendorCode;
    private String serverUrl;
    EkycTransaction ekycTransaction = new EkycTransactionImpl();
    ResourceBundle rb1;
    
    public EkycServiceImpl(){
        try{
            rb1 = ResourceBundleObjectForUBI.getInstance();
            serverUrl = rb1.getString("EkycUrl");
            vendorCode = rb1.getString("EkycVendorCode");
        }catch(Exception ex){
            
        }
    }
    @Override
    public int getStan(String bankId){
        return ekycTransaction.getStan(bankId);
    }
    @Override
    public String generateRRN(int stan){
        return ekycTransaction.generateRRN(stan);
    }
    @Override
    public String getTerminalId(String bcoId){
       return ekycTransaction.getTerminalId(bcoId);
    }
    
    @Override
    public String getBankAssociated(String bcoId){
        return ekycTransaction.getBankAssociated(bcoId);
    }

    /**
     * @return the ekycTransaction
     */
    public EkycTransaction getEkycTransaction() {
        return ekycTransaction;
    }

    /**
     * @param ekycTransaction the ekycTransaction to set
     */
    public void setEkycTransaction(EkycTransaction ekycTransaction) {
        this.ekycTransaction = ekycTransaction;
    }

    /**
     * @return the vendorCode
     */
    @Override
    public String getVendorCode() {
        return vendorCode;
    }


    /**
     * @return the serverUrl
     */
    @Override
    public String getServerUrl() {
        return serverUrl;
    }

    @Override
    public String sendServerRequest(String jsonData){
        return ekycTransaction.sendServerRequest(serverUrl, jsonData);
    }

    @Override
    public Ekyc_Request getrequestMap(HashMap ekycMap) {
        HashMap<String, String> json = new HashMap<String, String>();
        Gson g = new Gson();
        Ekyc_Request req = new Ekyc_Request();
        json.put("VendorCode", vendorCode);
        req.setVendorCode(vendorCode);
        json.put("TerminalID", (String)ekycMap.get("TerminalID"));
        req.setTerminalID((String)ekycMap.get("TerminalID"));
        json.put("Aadhaar_VID", (String)ekycMap.get("AadharNumber"));
        req.setAadhaar_VID((String)ekycMap.get("AadharNumber"));
        json.put("STAN", (String)ekycMap.get("STAN"));
        req.setSTAN((String)ekycMap.get("STAN"));
        json.put("RRN", (String)ekycMap.get("RRN"));
        req.setRRN((String)ekycMap.get("RRN"));
        json.put("TransactionDateTime", (String)ekycMap.get("transDatedTime"));
        req.setTransactionDateTime((String)ekycMap.get("transDatedTime"));
        json.put("TransactionDate", (String)ekycMap.get("transDate"));
        req.setTransactionDate((String)ekycMap.get("transDate"));
        json.put("TransactionTime", (String)ekycMap.get("transTime"));
        req.setTransactionTime((String)ekycMap.get("transTime"));
        json.put("fCount", "1");
        req.setfCount("1");
        json.put("fType", "0");
        req.setfType("0");
        json.put("iCount", "");
        req.setiCount("");
        json.put("iType", "");
        req.setiType("");
        json.put("pCount", "");
        req.setpCount("");
        json.put("pType", "");
        req.setpType("");
        json.put("nmPoints", (String)ekycMap.get("nmPoints"));
        req.setNmPoints((String)ekycMap.get("nmPoints"));
        json.put("qScore", (String)ekycMap.get("qScore"));
        req.setqScore((String)ekycMap.get("qScore"));
        json.put("dpId", (String)ekycMap.get("dpId"));
        req.setDpId((String)ekycMap.get("dpId"));
        json.put("rdsId", (String)ekycMap.get("rdsId"));
        req.setRdsId((String)ekycMap.get("rdsId"));
        json.put("rdsVer", (String)ekycMap.get("rdsVer"));
        req.setRdsVer((String)ekycMap.get("rdsVer"));
        json.put("dc", (String)ekycMap.get("dc"));
        req.setDc((String)ekycMap.get("dc"));
        json.put("mi", (String)ekycMap.get("mi"));
        req.setMi((String)ekycMap.get("mi"));
        json.put("mc", (String)ekycMap.get("mc"));
        req.setMc((String)ekycMap.get("mc"));
        json.put("Skey", (String)ekycMap.get("skey"));
        req.setSkey((String)ekycMap.get("skey"));
        json.put("ci", (String)ekycMap.get("ci"));
        req.setCi((String)ekycMap.get("ci"));
        json.put("Hmac", (String)ekycMap.get("hmac"));
        req.setHmac((String)ekycMap.get("hmac"));
        json.put("Data", (String)ekycMap.get("fdata"));
        req.setData((String)ekycMap.get("fdata"));
        json.put("type", "X");
        req.setType("X");
        System.out.println("Request bean::::::::::::::::::::::  "+g.toJson(req));
        return req;
    }

    @Override
    public Long saveOrupdateReq_Resp(Object req) {
        return ekycTransaction.saveOrupdateReq_Resp(req);
    }
}