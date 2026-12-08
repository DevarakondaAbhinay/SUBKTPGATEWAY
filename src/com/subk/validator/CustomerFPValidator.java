/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class CustomerFPValidator {

    private Logger logger=Logger.getLogger(CustomerFPValidator.class);
    private String reason;

    public String getReason() {
        return reason;
    }
    public boolean isValidCustomerFP(String customerId, String customerBank, String fp) throws Exception {
        logger.info("Validating customer FP:"+customerId);
        if (customerBank.equalsIgnoreCase("RB")) {
           /* ResourceBundle rb = ResourceBundleObject.getInstance();
            String rbFP_Server_Url = rb.getString("RB_BIOMETRIC_URL");
            FingerPrint fpObj = new FingerPrint(logger);
            HashMap isValidHM = fpObj.sendFPtoRB(rbFP_Server_Url, customerId, fp, "3");
            String responseCode = isValidHM.get("STATUS").toString();
            reason = isValidHM.get("REASON").toString();
            if (!responseCode.equalsIgnoreCase("00")) {
                return false;
            } else {
                return true;
            }*/
            return true;
        } else if (customerBank.equalsIgnoreCase("CLAB")) {
            return true;
        } else {
            TransactionValidator tValidator=new TransactionValidator();
            if (!tValidator.isValidFP(customerId, fp)) {
                reason=tValidator.getReason();
                return false;
            } else {
                return true;
            }
        }
    }
}
