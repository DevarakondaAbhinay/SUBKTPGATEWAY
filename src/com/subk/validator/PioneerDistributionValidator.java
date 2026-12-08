/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.PioneerDao;
import com.subk.form.PioneerForm;
import com.subk.form.PioneerSeedsOrderForm;
import com.subk.util.PioneerConstants;

/**
 *
 * @author Ramakrishna
 */
public class PioneerDistributionValidator extends PioneerValidator {

    
    
    public boolean isValid(PioneerSeedsOrderForm orderForm){
        if (!isRegFarmer(orderForm.getFarmerMobile()) || !isValidOrder(orderForm.getTransID()) || !isValidDistributingQuantity(orderForm.getTransID(),orderForm.getDistributedQuantity())) {
            return false;
        } 
        else
            return true;
    }
    

   

    

    public boolean isValidOrder(long transId) {
        PioneerDao pDao = new PioneerDao();
        try {
            PioneerSeedsOrderForm orderForm = pDao.getOrderDetails(transId);
            if (orderForm == null) {
                reason = pDao.getReason();
                return false;
            }
            String sOrderStatus = orderForm.getOrderStatus();
            if (sOrderStatus.equalsIgnoreCase(PioneerConstants.ORDER_COMPLETED_STATUS)) {
                reason = "Order already dispatched";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify TransId";
            return false;
        } finally {
            pDao.closeDBConnections();
        }
    }

    public boolean isValidDistributingQuantity(long transId,float distributingQuantity) {
        PioneerDao pDao = new PioneerDao();
        try {
            float pendOrderQuantity = pDao.getPendingOrderQuantity(transId);
            logger.info("Order Pending at server:" + pendOrderQuantity);
            
            if(pendOrderQuantity==0.0f){
                reason="Already complete order quantity distributed";
            }
            if (distributingQuantity > pendOrderQuantity) {
                reason = "Distributing quantity exceds pending quantity";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify TransId";
            return false;
        } finally {
            pDao.closeDBConnections();
        }
    }
}
