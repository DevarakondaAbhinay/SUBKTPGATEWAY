/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.forms.Customer_DetailsActionForm;
import java.util.List;

/**
 *
 * @author Murali
 */
public class CustomerProfileDao extends DatabaseDao {


    public Customer_DetailsActionForm getCustomerProfile(String cusMobile) {
        HibernateDAO hDao = new HibernateDAO();
        try {
           List list= hDao.loadObjectsList(Customer_DetailsActionForm.class, "cusMobileNo", cusMobile);
            if(list.isEmpty()){
                reason="Details not found";
                return null;
            }
            return (Customer_DetailsActionForm) list.get(0);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public boolean updateCusRegStatus(String cusMobile,int bcoId,String isFpCaptured,String cusPin,String hubID){
        try{
            String query="update cus_profile set is_FP_Captured='"+isFpCaptured+"',BCO_ID="+bcoId+" ,Auth_PIN='"+cusPin+"', HUB_ID='"+hubID+"'  where cus_mobileno='"+cusMobile+"'";
            logger.info(query);
            int rslt=executeUpdate(query);;
            if(rslt>0)
                return true;
            else{
             reason="Cus_profile not updated";
                return false;
            }
        }catch(Exception e){
            reason="Unable to update cus profile";
            logger.error("Ex:"+e.getMessage());
            return false;
        }
    }
    
    
    
}
