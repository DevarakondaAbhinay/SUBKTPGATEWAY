/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.HibernateDAO;
import com.subk.form.FieldStaffLoginForm;
import com.subk.form.HOLC_TransactionForm;
import com.subk.util.Constants;
import com.uniphore.log.Log;
import com.uniphore.util.TripleDES;
import org.apache.log4j.Logger;

/**
 *
 * @author suresh
 */
public class HOLCValidator {
    Log log = new Log();
    Logger logger;
    
    private int empId;
    private String empName;
    private String designation;
    private int role;
    private String password;
//    private String createDateTime;
//    private String updateDateTime;
    private String holcStatus;
    private String status;
    private String reason;

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public String getDesignation() {
        return designation;
    }

    public int getRole() {
        return role;
    }
    
    public HOLCValidator() {
        logger = log.getLogger(HOLCValidator.class);
    }
    public boolean validateHOLCProfile(int empId, String password,String designation) {
        logger.info(" validateHOLCProfile for empId:" + empId);
        if (!validateHOLCProfile(empId)) {
            return false;
        }else if (!validateHOLCPassword(password)) {
            return false;
        }
        return true;
    }
    public boolean validateHOLCProfile(int empId) {
        logger.info(" validateHOLCProfile for empId:" + empId);
        if (!validateInputEmpID(empId)) {
            return false;
        }
        empId = empId;
        HibernateDAO hDao=new HibernateDAO();
        try {
            Object object =hDao.loadObject(HOLC_TransactionForm.class, empId);
            if (object == null) {
                status = "S1";
                reason = Constants.NO_HOLC_FOUND;
                logger.info(reason);
                return false;
            } else {
                HOLC_TransactionForm holctf = (HOLC_TransactionForm) object;
                designation = holctf.getDesignation();
                password=holctf.getPassword();
                empName = holctf.getEmpName();
                designation = holctf.getDesignation();
                role = holctf.getRole();
                holcStatus = holctf.getHolcStatus();

                logger.info("HOLC Profile");
                logger.info(" designation:" + designation);
                logger.info(" empName:" + empName);
                logger.info(" role:" + role);
                logger.info(" holcStatus:" + holcStatus);

                return true;
            }
        } catch (Exception e) {
            status = "S1";
            reason = Constants.NO_HOLC_FOUND;
            logger.error(reason);
            logger.error(e.getMessage());
            return false;
        }
    }
    public boolean validateInputEmpID(int empId) {
          if (empId == 0 ) {
            status = "S1";
            reason = Constants.INVALID_HOLC_ID;
            logger.info(reason);
            return false;
        } else {
            return true;
        }
    }
    private boolean validateHOLCPassword(String password) {
        logger.info("validating HOLC Password ");
        if (!validateInputPassword(password)) {
            return false;
        }
        String key = "THISISASAMPLETRIPLEDESKEY";
        try {
            TripleDES tdes = new TripleDES(key);
            String encPin = tdes.encrypt(password);
            if (encPin.equalsIgnoreCase(this.password)) {
                return true;
            } else {
                status = "S3";
                reason = Constants.AUTH_FAILED;
                logger.info(reason);
                return false;
            }
        } catch (Exception e) {
            status = "S3";
            reason = Constants.AUTH_FAILED;
            logger.error(reason);
            logger.error(e.getMessage());
            return false;
        }
    }
    public boolean validateInputPassword(String password) {
        if (password == null || password.length() < 6 || password.length() > 15) {
            status = "S1";
            reason = Constants.INVALID_HOLC_PASSWORD;
            logger.info(reason);
            return false;
        } else {
            return true;
        }
    }
}
