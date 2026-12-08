/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.PioneerDao;
import com.subk.dao.TransactionDao;
import com.subk.form.PioneerForm;
import com.subk.form.PioneerSeedsMasterForm;
import com.subk.form.PioneerSeedsOrderForm;
import com.subk.util.Constants;
import com.subk.util.PioneerConstants;

/**
 *
 * @author Ramakrishna
 */
public class PioneerOrderCancelValidator extends PioneerValidator {

   

    public boolean isValid(PioneerSeedsOrderForm orderForm) {

        if ( !isRegFarmer(orderForm.getFarmerMobile()) || !isValidCancelRequest(orderForm.getTransID())) {
            return false;
        }
      
       return true;
    }



    public boolean isValidCancelRequest(long transId){
        PioneerDao pDao= new PioneerDao();
        try{
           String orderStatus= pDao.getOrderStatus(transId);
           
           if(orderStatus.equalsIgnoreCase(PioneerConstants.ORDER_COMPLETED_STATUS)){
               logger.info("Order already completed");
               reason="Order already completed";
               return false;
           }else if(orderStatus.equalsIgnoreCase(PioneerConstants.ORDER_CANCEL_STATUS)){
               logger.info("Order already cancelled");
               reason="Order already cancelled";
               return false;
           }else{
            return true;   
           }
        }catch(Exception e){
            logger.error("Ex:"+e.getMessage());
            reason="Unable to process order status checking";
            return false;
        }
    }
}
