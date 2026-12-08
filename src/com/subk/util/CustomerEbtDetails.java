/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.DatabaseDao;
import java.math.BigDecimal;
import java.util.Hashtable;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class CustomerEbtDetails extends DatabaseDao {

    private String cusMobileNo;
    private boolean isEbtEnabled;
    private boolean isEbtWalletAvilable;
    private float ebtAmount;
    
    private String reason;

    public CustomerEbtDetails(String cusMobileNo) {
        this.cusMobileNo = cusMobileNo;
    }

    public String getReason() {
        return reason;
    }

    
    
    public boolean isIsEbtEnabled() {
        return isEbtEnabled;
    }

    public void setIsEbtEnabled(boolean isEbtEnabled) {
        this.isEbtEnabled = isEbtEnabled;
    }

    public boolean isIsEbtWalletAvilable() {
        return isEbtWalletAvilable;
    }

    public void setIsEbtWalletAvilable(boolean isEbtWalletAvilable) {
        this.isEbtWalletAvilable = isEbtWalletAvilable;
    }

    public float getEbtAmount() {
        return ebtAmount;
    }

    public void setEbtAmount(float ebtAmount) {
        this.ebtAmount = ebtAmount;
    }

    public boolean checkCusEbt() {
        try {
            String query1 = "select Is_EBTEnabled  from Cus_Profile where Cus_MobileNo='" + cusMobileNo + "'";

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
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean fetchEbtAmount() {
        if (!isEbtEnabled) {
            return false;
        }

        try {
            String query1 = "select EBTAmount from  Cus_EBT_Amount where Cus_MobileNo='" + cusMobileNo + "'";

            List list = executeRawQuery(query1);
            if (list.isEmpty()) {
                return false;
            }
            Hashtable ht = (Hashtable) list.get(0);
            String amt = String.valueOf(ht.get("EBTAmount"));
            ebtAmount = Float.valueOf(amt);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isEbtTransAllowed(float tranAmt) {
        try {
            if(!isEbtEnabled)
                return false;
            
            if(!fetchEbtAmount()){
                return false;
            }

            int transAmtI=new BigDecimal(tranAmt).intValue();
            int ebtAmtI=new BigDecimal(ebtAmount).intValue();
            
            
            if(ebtAmtI==0 || ebtAmtI-transAmtI<0){
                reason="Insufficient EBT amount "+ebtAmtI;
                return false;
            }else if( ebtAmtI-transAmtI ==0 || ebtAmtI-transAmtI>=10 ){
                return true;
            }else{
                reason="Please withdraw your total EBT amount:"+ebtAmtI;
                return false;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            reason=e.getMessage();
            return false;
        }
    }
    
    public boolean updateEbtAmount(String ebtFlag,float transAmt){
        try{
            fetchEbtAmount();
            int ebtAmtI=new BigDecimal(ebtAmount).intValue();
            int transamtI=new BigDecimal(transAmt).intValue();
            if(ebtFlag.equalsIgnoreCase(Constants.INC_FLOAT_FLAG)){
                ebtAmtI=ebtAmtI+transamtI;
            }else{
                ebtAmtI=ebtAmtI-transamtI;
            }
            String query="update Cus_EBT_Amount set EBTAmount= where Cus_MobileNo='"+cusMobileNo+"'";
           int res= executeUpdate(query);
            if(res>0){
                return true;
            }else{
                return false;
            }
        }catch(Exception e){
            e.printStackTrace();
            reason=e.getMessage();
            return false;
        }
    }

    
 
    
    
    
    public boolean insertEbtAudit(int bcoID,float currentEbtAmount,float lastEbtAmount,long transID,String datetime){
        try{
           String query="insert into Cus_EBT_Audit(BCO_ID,Cust_Mobile,Current_EBTAmount,Last_EBTAmount,Last_TransID,Trans_DateTime) values ("+bcoID+",'"+cusMobileNo+"',"+currentEbtAmount+","+lastEbtAmount+",'"+transID+"','"+datetime+"')";
            
           int res= executeUpdate(query);
            if(res>0){
                return true;
            }else{
                return false;
            }
        }catch(Exception e){
            e.printStackTrace();
            reason=e.getMessage();
            return false;
        }
    }    
    
    
}
