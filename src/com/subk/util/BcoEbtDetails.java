/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.DatabaseDao;
import java.util.Hashtable;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class BcoEbtDetails extends DatabaseDao {

    private boolean isEbtEnabled;
    private boolean isEbtWalletEnabled;
    private boolean isEbtWalletDetailsAvailable;
    private float ebtAmout;
    private long lastTransID;
    private float allowedEbtAmt;
    private String ebtStartDt;
    private String ebtEndDt;
    private float perDayLimit;
    private int perDayTxnsLimit;
    private int bcoID;

    public BcoEbtDetails(int bcoID) {
    this.bcoID=bcoID;
    init(bcoID);
    }

    
    
    
    public boolean isIsEbtEnabled() {
        return isEbtEnabled;
    }

    public void setIsEbtEnabled(boolean isEbtEnabled) {
        this.isEbtEnabled = isEbtEnabled;
    }

    public boolean isIsEbtWalletEnabled() {
        return isEbtWalletEnabled;
    }

    public void setIsEbtWalletEnabled(boolean isEbtWalletEnabled) {
        this.isEbtWalletEnabled = isEbtWalletEnabled;
    }

    public boolean isIsEbtWalletDetailsAvailable() {
        return isEbtWalletDetailsAvailable;
    }

    public void setIsEbtWalletDetailsAvailable(boolean isEbtWalletDetailsAvailable) {
        this.isEbtWalletDetailsAvailable = isEbtWalletDetailsAvailable;
    }

    public float getEbtAmout() {
        return ebtAmout;
    }

    public void setEbtAmout(float ebtAmout) {
        this.ebtAmout = ebtAmout;
    }

    public long getLastTransID() {
        return lastTransID;
    }

    public void setLastTransID(long lastTransID) {
        this.lastTransID = lastTransID;
    }

    public float getAllowedEbtAmt() {
        return allowedEbtAmt;
    }

    public void setAllowedEbtAmt(float allowedEbtAmt) {
        this.allowedEbtAmt = allowedEbtAmt;
    }

    public String getEbtStartDt() {
        return ebtStartDt;
    }

    public void setEbtStartDt(String ebtStartDt) {
        this.ebtStartDt = ebtStartDt;
    }

    public String getEbtEndDt() {
        return ebtEndDt;
    }

    public void setEbtEndDt(String ebtEndDt) {
        this.ebtEndDt = ebtEndDt;
    }

    public float getPerDayLimit() {
        return perDayLimit;
    }

    public void setPerDayLimit(float perDayLimit) {
        this.perDayLimit = perDayLimit;
    }

    public int getPerDayTxnsLimit() {
        return perDayTxnsLimit;
    }

    public void setPerDayTxnsLimit(int perDayTxnsLimit) {
        this.perDayTxnsLimit = perDayTxnsLimit;
    }

    public boolean fetchEbtEnableDetails() {
       
        try {
            String query1 = "select Is_EBTEnabled,Is_EBTWallet_Enabled from BCO_Profile where BCO_ID=" + bcoID;

            List list = executeRawQuery(query1);
            if (list.isEmpty()) {
                return false;
            }
            Hashtable ht = (Hashtable) list.get(0);
            String isEbtEnabled = String.valueOf(ht.get("Is_EBTEnabled"));
            if (isEbtEnabled != null && isEbtEnabled.equalsIgnoreCase("YES")) {
                this.isEbtEnabled = true;
            } else {
                this.isEbtEnabled = false;
            }
            String isEbtWalletEnabled = String.valueOf(ht.get("Is_EBTWallet_Enabled"));
            if (isEbtWalletEnabled != null && isEbtWalletEnabled.equalsIgnoreCase("YES")) {
                this.isEbtWalletEnabled = true;
            } else {
                this.isEbtWalletEnabled = false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();

            return false;
        }

    }

    public boolean fetchEbtWalletDetails() {
        try {
            String query1 = "select EBTAmount,Last_TransID,Allowed_EBTAmout,EBT_StartDate,EBT_EndDate,Created_DateTime,Updated_DateTime,Per_DayLimit,NoOf_Trans_PerDay from BCO_EBT_Wallet where BCO_ID=" + bcoID;

            List list = executeRawQuery(query1);
            if (list.isEmpty()) {
                return false;
            }
            Hashtable ht = (Hashtable) list.get(0);
            String ebtAmt = String.valueOf(ht.get("EBTAmount"));
            ebtAmout = Float.valueOf(ebtAmt);
            String lastTransID = String.valueOf(ht.get("Last_TransID"));
            if (lastTransID != null) {
                this.lastTransID = Long.valueOf(lastTransID);
            }
            String allowdEbtAmt = String.valueOf(ht.get("Allowed_EBTAmout"));
            this.allowedEbtAmt = Float.valueOf(allowdEbtAmt);
            this.ebtStartDt = String.valueOf(ht.get("EBT_StartDate"));
            this.ebtEndDt = String.valueOf(ht.get("EBT_EndDate"));
            String perDayLimit = String.valueOf(ht.get("Per_DayLimit"));
            this.perDayLimit = Float.valueOf(perDayLimit);
            String perDayTxnsLimit = String.valueOf(ht.get("NoOf_Trans_PerDay"));
            this.perDayTxnsLimit = Integer.valueOf(perDayTxnsLimit);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    public boolean init(int bcoID){
        if(!fetchEbtEnableDetails()){
            return false;
        }
        if(isEbtWalletEnabled){
            if(!fetchEbtWalletDetails()){
                return false;
            }
        }
        return true;
    }
    
    
    
    
    
    
}
