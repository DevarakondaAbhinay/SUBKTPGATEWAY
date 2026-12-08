/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.PioneerDao;
import com.subk.form.PioneerFarmerProfileForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public  class PioneerValidator {

    Logger logger=Logger.getLogger(PioneerValidator.class);
    protected String reason;

    public String getReason() {
        return reason;
    }

    public boolean isRegFarmer(String farmerMobile) {
        try {
            PioneerDao pDao = new PioneerDao();
            PioneerFarmerProfileForm farmerProfile = pDao.fetchFarmerProfile(farmerMobile);
            if (farmerProfile == null) {
                reason="Farmer profile not found";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason="Unable to getFarmer profile";
            return false;
        }
    }
    
     public boolean isValidCoupon(String couponCode) {
         if(couponCode==null){
             reason="wrong data";
             return false;
         }
        try {
            boolean flag = false;
            long coupon = Long.valueOf(couponCode);
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String serieses = rb.getString("PIONEER_COUPON_SERIES");
            if (serieses == null) {
                logger.info("Series not defined for coupon");
                reason = "Series not defined for coupon";
                return false;
            }
            String[] series = serieses.split(";");
            for (String ss : series) {
                String endPoints[] = ss.split("-");
                if (endPoints.length != 2) {
                    continue;
                }
                String bPoint = endPoints[0];
                String ePoint = endPoints[1];
                bPoint = bPoint.trim();
                ePoint = ePoint.trim();
                long bP = Long.valueOf(bPoint);
                long eP = Long.valueOf(ePoint);
                if (bP <= coupon && coupon <= eP) {
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                reason = "Invalid coupon";
                return false;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason="Unable to verify coupon series";
            return false;
        }
        PioneerDao pDao = new PioneerDao();
        if(pDao.isUsedCoupon(couponCode)){
          reason="Coupon already used";
            return false;
        }else{
            return true;
        }
        
    }
   
}
