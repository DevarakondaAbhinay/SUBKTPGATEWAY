/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.VayamProdDistributionDao;
import com.subk.form.VayamProdDistributionForm;
import com.subk.form.VayamProductForm;

/**
 *
 * @author RK
 */
public class VayamValidator extends TransactionValidator {

    public boolean isValidTotalTransAmount(VayamProdDistributionForm distributionDetails) {

        int quantity = 0;
        String prodCode = null;
        float total = 0;
        VayamProdDistributionDao vayamDao = new VayamProdDistributionDao();
        try {

            float amount = Float.valueOf(distributionDetails.getTransAmt());
            VayamProductForm[] products = distributionDetails.getProducts();
            for (int i = 0; i < products.length; i++) {
                VayamProductForm prod = products[i];
                prodCode = prod.getProductCode();
                quantity = prod.getQuantity();
                Float price = vayamDao.getProdPrice(prodCode);
                prod.setPrice(price);
                if (price == null) {
                    reason = vayamDao.getReason();
                    return false;
                }
                total += quantity * price;
            }
            if (total != amount) {
                reason = "Total amount is not correct";
                return false;
            }
            return true;

        } catch (Exception e) {
            logger.error("Ex in isValidTransAmount():" + e.getMessage());
            reason = "Unablt to validate total amount";
            return false;
        }


    }
}
