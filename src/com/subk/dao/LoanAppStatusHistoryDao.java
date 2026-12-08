/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.DateTimeUtil;

/**
 *
 * @author Ramakrishna
 */
public class LoanAppStatusHistoryDao extends TransactionDao{
    
    
    public boolean saveHistory(long appId,String appStatus,String updatedBy,String remarks){
        
        try{
            String query="insert into LoanAppStatusHistory(ApplicationId,ApplicationStatus,UpdatedBy,UpdatedDatetime,Remarks) values ("+appId+",'"+appStatus+"','"+updatedBy+"','"+ DateTimeUtil.getDateTime()+"','"+remarks+"')";
            logger.info(query);
            int rslt=executeUpdate(query);
            if(rslt==0){
                reason="Application status not saved ";
                return false;
            }
            return true;
                
            
        }catch(Exception e){
            reason="Unable to save Application status";
            return false;
        }
    }
}
