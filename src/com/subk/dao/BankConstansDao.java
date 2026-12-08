/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.util.HashMap;
import java.util.List;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class BankConstansDao extends DatabaseDao {

    private String reason;
    private String mti;
    private String procCode;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getMti() {
        return mti;
    }

    public void setMti(String mti) {
        this.mti = mti;
    }

    public String getProcCode() {
        return procCode;
    }

    public void setProcCode(String procCode) {
        this.procCode = procCode;
    }

    
    
    
    public boolean loadBankConstants(String bank, String transType) {

        try {
            String query = "select MTI,ProCode from Bank_constants where BankName='" + bank + "' and TransType='" + transType + "'";
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Bank Constants data not found";
                return false;
            }
            HashMap map = (HashMap) list.get(0);
            mti = (String) map.get("MTI");
            procCode = (String) map.get("ProCode");
            return true;
        } catch (Exception e) {
            Logger.getLogger(BankConstansDao.class).error("Exception:"+e.getMessage());
            reason = "Unable to get Bank Constants";
            return false;
        }
    }
}
