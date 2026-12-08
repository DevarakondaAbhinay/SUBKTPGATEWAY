/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.PioneerDao;
import com.subk.form.PioneerForm;
import com.subk.form.PioneerSeedsMasterForm;
import com.subk.form.PioneerSeedsOrderForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna
 */
public class PioneerOrderValidator extends PioneerValidator {

    public boolean isValid(PioneerSeedsOrderForm orderForm) {

        if (!isRegFarmer(orderForm.getFarmerMobile())) {
            return false;
        }

        if (!isValidOrderDetails(orderForm.getProductType(), orderForm.getHybridType(), orderForm.getOrderQuantity(), orderForm.getDiscountAmount(), orderForm.getTotalAmt(), orderForm.getCouponCode())) {
            return false;
        }
        return true;

    }
    

    public boolean isValidOrderDetails(String prodtype, String hybridType, Float orderQuantity, Float orderDiscount, Float orderTotalAmt, String couponCode) {
        PioneerDao pDao = new PioneerDao();
        boolean discountFlag = false;
        try {
            PioneerSeedsMasterForm seedsMaster = pDao.getProductDetails(prodtype, hybridType);
            if (seedsMaster == null) {
                reason = "Product details not found";
                return false;
            }
            Float pricePerKg = seedsMaster.getPricePerKg().floatValue();
            Float discAmtperKg = seedsMaster.getDiscountAmtPerKg().floatValue();
            Float kgPerPackage = seedsMaster.getKgsperPacket();

            

            if (couponCode == null) {
                discAmtperKg=0.0f;
                orderDiscount=0.0f;
                
            }else {
                discountFlag = isValidCoupon(couponCode);
            logger.info("Coupon status:" + discountFlag);
            if(!discountFlag)
                return false;
            }

            float rslt = orderQuantity % kgPerPackage;
            logger.info("Result:" + rslt);
            if (rslt != 0.0f) {
                reason = "Invalid order Quantity";
                return false;
            }
            float totalAmt = orderQuantity * (pricePerKg - discAmtperKg);
            logger.info("Total as per server:" + totalAmt);
            if (totalAmt != orderTotalAmt) {
                reason = "Invalid order total amount";
                return false;
            }

            float disAmt = orderQuantity * discAmtperKg;
            logger.info("Discount amount as per server:" + disAmt);
            if (disAmt != orderDiscount) {
                reason = "Invalid order Discount amount";
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify order details";
            return false;
        }
    }
}
