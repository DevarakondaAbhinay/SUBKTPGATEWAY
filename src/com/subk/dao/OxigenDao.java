/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.MyException;
import com.uniphore.forms.OXIDTHProviderForm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class OxigenDao extends TransactionDao {

    public String getTID(String bcoMobile) {
        String query = "select TID from OXI_MASTER where ContactNo='" + bcoMobile + "'";
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return null;
        }
        HashMap map = (HashMap) list.get(0);
        return (String) map.get("TID");

    }

    public String getTID() {
        String query = "select top 1 a.BCO_ID,MAX(Trans_DateTime) date_a,max(b.TID) TID, max(b.rocode) RoCode from Transaction_details a, OXI_MASTER b where left(a.Trans_Type,5) = (select Service_Ref from ListOfServices where Service_Name = 'DTH Top Up') and a.BCO_ID = b.BCO_ID group by a.BCO_ID  order by 2 asc";
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return null;
        }
        HashMap map = (HashMap) list.get(0);
        return (String) map.get("TID");

    }

    public boolean updateSubscriberId(long transId, String subscriberId) {

        String query = "update Transaction_details set Subscriber_Id='" + subscriberId + "' where Trans_ID=" + transId;
        logger.info(query);
        int rslt = executeUpdate(query);
        if (rslt == 0) {
            return false;
        } else {
            return true;
        }

    }

    public boolean updateTransStatus(long transId, String transStatus, String oxiStatus, String remarks) {

        String query = "update Transaction_details set Trans_Status='" + transStatus + "' , OXI_Status='" + oxiStatus + "',Remarks='" + remarks + "' where Trans_ID=" + transId;
        logger.info(query);
        int rslt = executeUpdate(query);
        if (rslt == 0) {
            return false;
        } else {
            return true;
        }

    }

    public boolean insertOxiRequestParams(String merchantRefNo, String transAmt, String dateTime, long stan, String bcoMobile, String ucid, String service, long transid) {
        String query = "INSERT INTO OXI_RequestParameters (MerRef, Amount, DateTime, Status, BankRef, Quanity, CLID, UCID, Service,SubKTransID) values(";
        query += "'" + merchantRefNo + "',";//Cust Mob No
        query += "'" + transAmt + "',";
        query += "'" + dateTime + "',";//TransDT
        query += "'0',";//status
        query += "'" + stan + "',";//BankRef
        query += "'0',";//Qty
        query += "'" + bcoMobile + "',";//CLID
        query += "'" + ucid + "',";
        query += "'MobilePrePaid',";//Service
        query += "" + transid + ")";
        logger.info(query);
        int rslt = executeUpdate(query);
        if (rslt == 0) {
            return false;
        } else {
            return true;
        }

    }

    public String getCustomerSubkId(String contactNo) {

        String query = "select Cus_MobileNo from Cus_Profile where Contact_NO ='" + contactNo + "'";
        logger.info(query);
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return null;
        }
        HashMap map = (HashMap) list.get(0);
        return (String) map.get("Cus_MobileNo");

    }

    public long getOxiTransId(String TransID) {
        String query = "select TransID from OXI_RequestParameters where SubKTransID='" + TransID + "'";
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return 0;
        }
        HashMap map = (HashMap) list.get(0);
        return (Long) map.get("TransID");

    }

    public boolean insertOxiTransaction(String bankRefNo, String respCode, String status, String clid, String ucid, String datetime, String oxiTransId) {
        String query = "insert into OXI_Transaction (TransID,Rescode,Status,Clid,ucid,TransTime,OXITransID) values(";
        query += "'" + bankRefNo + "',";
        query += "'" + respCode + "',";
        query += "'" + status + "',";
        query += "'" + clid + "',";
        query += "'" + ucid + "',";
        query += "GETDATE(),";
        query += "'" + oxiTransId + "'";
        query += ")";
        logger.info(query);
        int rslt = executeUpdate(query);
        if (rslt == 0) {
            return false;
        } else {
            return true;
        }

    }

    public OXIDTHProviderForm getOxigenDTHProviders(int id) {
        HibernateDAO hdao = new HibernateDAO();
        try {
            return (OXIDTHProviderForm) hdao.loadObject(OXIDTHProviderForm.class, id);
        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            return null;
        }
    }
    
    
     public List getOxigenDTHProviders() {
        try {
            
            String qry="select ID,service_Provider from OXI_DTH_Provider";
            
           return executeRawQuery(qry);
            
        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            return null;
        }
    }
}
