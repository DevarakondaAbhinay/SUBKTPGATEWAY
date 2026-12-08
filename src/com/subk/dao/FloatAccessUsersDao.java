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
public class FloatAccessUsersDao extends DatabaseDao {

    private boolean isExist;
    protected String userStatus;

    public FloatAccessUsersDao(String userName, String password) {
        loadProfile(userName, password);
    }

    private boolean loadProfile(String userName, String password) {
        try {
            password = PasswordEncoder.Encrypt(password);
            String query = "Select Status from FloatUpdateUsers where UserName='" + userName + "' and Password='" + password + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (list.isEmpty()) {
                reason = "Invalid User";
                isExist = false;
                return false;
            } else {
                userStatus = String.valueOf(((HashMap) list.get(0)).get("Status"));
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
        if (userStatus != null && userStatus.equalsIgnoreCase("Active")) {
            return true;
        } else {
            return false;
        }
    }
}
