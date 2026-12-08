/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class Arch2Validator {

     static Logger logger = new Log().getLogger(Arch2Validator.class);

    public static boolean isArch2Bank(String bankName) throws Exception {
        boolean resultFlag=false;
        ResourceBundle rb = ResourceBundleObject.getInstance();
        String offlinebanks = rb.getString("Arch2BANKS");
        logger.info("Arch2BANKS:"+offlinebanks);
        if (offlinebanks == null) {
            throw new Exception("Architecture2 banks are not configured");
        }
        String[] banks = offlinebanks.split("\\|");
        for (String bank : banks) {
            if (bank.equalsIgnoreCase(bankName)) {
               resultFlag= true;
               break;
            }
        }
        logger.info("check status for isArch2Bank:"+resultFlag);
        return resultFlag;
    }
}
