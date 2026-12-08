/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.ubiekyc.services;

import com.subk.ubiekyc.model.Ekyc_Request;
import java.util.HashMap;

/**
 *
 * @author subashkumar.s
 */
public interface EkycService {
    public int getStan(String bankId);
    public String generateRRN(int stan);
    public String getTerminalId(String bcoId);
    public String getBankAssociated(String bcoId);
    public String getVendorCode();
    public String getServerUrl();
    public String sendServerRequest(String jsonData);
    public Ekyc_Request getrequestMap(HashMap ekycMap);
    
    public Long saveOrupdateReq_Resp(Object req);
}
