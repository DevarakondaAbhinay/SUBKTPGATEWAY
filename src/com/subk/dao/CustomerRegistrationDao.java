/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class CustomerRegistrationDao extends DatabaseDao {

    public boolean insertCustStatusHist(String customerId, String customerMobile, String statusId, String channel, String initiatedBy) {

        try {
            String qry = "insert into CUST_STATUS_HIST(Customer_ID,Cus_MobileNo,Created_DateTime,Status_ID,Channel,Initiated_By) values(" + customerId + "," + customerMobile + ",convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''),'4','" + channel + "','" + initiatedBy + "')";
            logger.info(qry);
            int result = executeUpdate(qry);
            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }

    }

    public String getCustomerID(String cusMobile) {

        if (cusMobile == null || cusMobile.equalsIgnoreCase("") || cusMobile.equalsIgnoreCase("0")) {
            return null;
        }
        String id = null;
        String query = "select Customer_ID from Cus_Profile where Cus_mobileNo='" + cusMobile + "'";
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return null;
        }
        HashMap map = (HashMap) list.get(0);
        id = ((Integer)map.get("Customer_ID")).toString();
        return id;
    }

    public boolean insertCusProfile(String cusMobile, String secretpin, int bcoID, String bcHubID, String bankAssociated) {
        try {
            String query = "insert into Cus_Profile(Cus_MobileNo,Auth_PIN,Is_FP_Captured,Status,bco_id,Created_Datetime,HUB_ID,Bank_Associated) values('" + cusMobile + "','" + secretpin + "','YES','Inactive'," + bcoID + ",convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''),'" + bcHubID + "','" + bankAssociated + "')";
            logger.info(query);
            int rslt = executeUpdate(query);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;

        }



    }
    
    
    public boolean insertSubscription(String cusMobile,String bcoMobile){
        
           try {
            String query ="insert into Subscription(MobileNumber,ReEnroll_Access,PinReg,Opt_Lang,RegisteredBY,RegisteredDateTime) values('" + cusMobile + "',1,1,'01','" + bcoMobile + "',convert(varchar,getdate(),112)+replace(convert(varchar,getdate(),108),':',''))";
            logger.info(query);
            int rslt = executeUpdate(query);
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;

        }
        
    }
    
    
}
