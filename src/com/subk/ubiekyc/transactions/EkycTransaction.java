/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.ubiekyc.transactions;

import com.subk.ubiekyc.model.Ekyc_Request;

/**
 *
 * @author subashkumar.s
 */
public interface EkycTransaction {
    public int getStan(String bankId);
    public String generateRRN(int stan);
    public String getTerminalId(String bcoId);
    public String getBankAssociated(String bcoId);
    public String sendServerRequest(String url,String jsonData);
    
    public Long saveOrupdateReq_Resp(Object req);
}
