/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.form;

import java.util.HashMap;

/**
 *
 * @author Subk
 */
public class MappingServerResponseJB {
    
    private String procCode;
    private String transAmt;
    private String sysTranceNum;
    private String transTime;
    private String aiic;
    private String mti;
    private String field54;
    private String field60;
    private String balance;
    private String accNo;
    private String respCode;

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
    }
    
    
    public String getProcCode() {
        return procCode;
    }

    public void setProcCode(String procCode) {
        this.procCode = procCode;
    }

    public String getTransAmt() {
        return transAmt;
    }

    public void setTransAmt(String transAmt) {
        this.transAmt = transAmt;
    }

    public String getSysTranceNum() {
        return sysTranceNum;
    }

    public void setSysTranceNum(String sysTranceNum) {
        this.sysTranceNum = sysTranceNum;
    }

    public String getTransTime() {
        return transTime;
    }

    public void setTransTime(String transTime) {
        this.transTime = transTime;
    }

    public String getAiic() {
        return aiic;
    }

    public void setAiic(String aiic) {
        this.aiic = aiic;
    }

    public String getMti() {
        return mti;
    }

    public void setMti(String mti) {
        this.mti = mti;
    }

    public String getField54() {
        return field54;
    }

    public void setField54(String field54) {
        this.field54 = field54;
    }

    public String getField60() {
        return field60;
    }

    public void setField60(String field60) {
        this.field60 = field60;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getAccNo() {
        return accNo;
    }

    public void setAccNo(String accNo) {
        this.accNo = accNo;
    }
    
    

    public void initializeParameters(HashMap isoResponse){
        
        if (isoResponse.get("ProcCode") != null) {
            procCode = String.valueOf(isoResponse.get("ProcCode"));
        }

        if (isoResponse.get("TransAmt") != null) {
            transAmt = String.valueOf(isoResponse.get("TransAmt"));
        }

        if (isoResponse.get("SysTracNum") != null) {
            sysTranceNum = String.valueOf(isoResponse.get("SysTracNum"));
        }
        if (isoResponse.get("TransTime") != null) {
            transTime = String.valueOf(isoResponse.get("TransTime"));
        }
        if (isoResponse.get("AIIC") != null) {
            aiic = String.valueOf(isoResponse.get("AIIC"));
        }
        if (isoResponse.get("ResCode") != null) {
            respCode = String.valueOf(isoResponse.get("ResCode"));
        }
        if (isoResponse.get("MTI") != null) {
            mti = String.valueOf(isoResponse.get("MTI"));
        }
          if (isoResponse.get("Field54") != null) {
            field54 = String.valueOf(isoResponse.get("Field54"));
        }
            if (isoResponse.get("Field60") != null) {
            field60 = String.valueOf(isoResponse.get("Field60"));
        }
        if (isoResponse.get("Account") != null) {
            accNo = String.valueOf(isoResponse.get("Account"));
        }
        
        
         if (isoResponse.get("Balance") != null) {
            balance = String.valueOf(isoResponse.get("Balance"));
        }
        
    }
}
