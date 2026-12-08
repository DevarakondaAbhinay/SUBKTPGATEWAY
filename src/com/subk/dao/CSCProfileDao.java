/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.encryption.PasswordEncoder;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class CSCProfileDao extends TransactionDao {

    private boolean isExist;
    protected String cscStatus;

    public CSCProfileDao(String cscMobile, String password) {
        loadProfile(cscMobile, password);
    }

    private boolean loadProfile(String cscMobile, String password) {
        try {
            password = PasswordEncoder.Encrypt(password);
//            password= Base64Coder.encodeString(password);
            String query = "select Status from bco_profile where BCO_MobileNo='"+cscMobile+"' and Password='"+password+"'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                reason = "Invalid User";
                isExist = false;
                return false;
            } else {
                cscStatus = String.valueOf(((HashMap) list.get(0)).get("Status"));
                isExist = true;
                return true;
            }

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable to verify User credentials";
            isExist = false;
            return false;
        }
    }

    public boolean isUserExist() {
        return isExist;
    }

    public boolean isActive() {
        if (cscStatus != null && cscStatus.equalsIgnoreCase("Active")) {
            return true;
        } else {
            reason="User Inactive ";
            return false;
        }
    }
}
