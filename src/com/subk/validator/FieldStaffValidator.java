/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.FieldStaffLoginForm;
import com.subk.util.Constants;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.log.Log;
import com.uniphore.util.TripleDES;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class FieldStaffValidator extends TransactionDao {

    private int empID;
    private String designation;
    private String mobile;
    private int reportTo;
    private String region;
    private String authPin;
    private String imeiNo;
    private String pinUpdateStatus;
    private String simNo;
    private String staffStatus;
    private String status;
    private String reason;
    Log log = new Log();
    Logger logger;

    public FieldStaffValidator() {
//        super();
        logger = log.getLogger(FieldStaffValidator.class);
    }

    public boolean validateFieldStaffProfile(String staffID, String staffPin,String imeiNumber,String simNumber) {
        logger.info(" validateFieldStaffProfile for staffID:" + staffID);
        if (!validateFieldStaffProfile(staffID)) {
            return false;
        }else if (!validateFieldStaffPin(staffPin)) {
            return false;
        }else if(!checkPinUpdateStatus()){
            return false;
        }else if(!validateIMEINumber(imeiNumber)){
            return false;
        }else if(!validateSIMNumber(simNumber)){
            return false;
        }else if(!checkStaffStatus()){
            return false;
        }
        return true;
    }
    
    public boolean validateFieldStaffProfile(String staffID, String staffPin) {
        logger.info(" validateFieldStaffProfile for staffID:" + staffID);
        if (!validateFieldStaffProfile(staffID)) {
            return false;
        }else if (!validateFieldStaffPin(staffPin)) {
            return false;
        }else if(!checkPinUpdateStatus()){
            return false;
        }else if(!checkStaffStatus()){
            return false;
        }
        return true;
    }
    
    

    public boolean validateFieldStaffProfile(String staffID) {
        logger.info(" validateFieldStaffProfile for staffID:" + staffID);
        if (!validateInputStaffID(staffID)) {
            return false;
        }
        empID = Integer.parseInt(staffID);
        HibernateDAO hDao=new HibernateDAO();
        try {
            Object object =hDao.loadObject(FieldStaffLoginForm.class, empID);
            if (object == null) {
                status = "S1";
                reason = Constants.NO_STAFF_FOUND;
                logger.info(reason);
                return false;
            } else {
                FieldStaffLoginForm fieldStaffLoginForm = (FieldStaffLoginForm) object;
                designation = fieldStaffLoginForm.getDesignation();
                mobile = fieldStaffLoginForm.getMobile();
                reportTo = fieldStaffLoginForm.getReportTo();
                region = fieldStaffLoginForm.getRegion();
                authPin = fieldStaffLoginForm.getAuthPin();
                imeiNo = fieldStaffLoginForm.getImeiNo();
                pinUpdateStatus = fieldStaffLoginForm.getPinUpdateStatus();
                simNo=fieldStaffLoginForm.getSimNo();
                staffStatus=fieldStaffLoginForm.getStatus();

                logger.info("FieldStaff Profile");
                logger.info(" designation:" + designation);
                logger.info(" mobile:" + mobile);
                logger.info(" reportTo:" + reportTo);
                logger.info(" region:" + region);
//                logger.info(" authPin:" + authPin);
                logger.info(" imeiNo:" + imeiNo);
                logger.info(" pinUpdateStatus:" + pinUpdateStatus);
                logger.info(" simNo:" + simNo);
                logger.info(" Staff Status:" + staffStatus);

                return true;
            }
        } catch (Exception e) {
            status = "S1";
            reason = Constants.NO_STAFF_FOUND;
            logger.error(reason);
            logger.error(e.getMessage());
            return false;
        }
    }

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public String getDesignation() {
        return designation;
    }
    
    private boolean validateFieldStaffPin(String authPin) {
        logger.info("validating FieldStaff Pin ");
        if (!validateInputStaffPin(authPin)) {
            return false;
        }
        String key = "THISISASAMPLETRIPLEDESKEY";
        try {
            TripleDES tdes = new TripleDES(key);
            String encPin = tdes.encrypt(authPin);
            if (encPin.equalsIgnoreCase(this.authPin)) {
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

    public boolean checkPinUpdateStatus() {

        if (pinUpdateStatus != null && pinUpdateStatus.equalsIgnoreCase("YES")) {
            return true;
        } else {
            status = "S26";
            reason = "Please change Pin";
            logger.info(reason);
            return false;
        }
    }

    public boolean validateIMEINumber(String imeiNumber) {
        logger.info("Validating imei number:" + imeiNumber);

//        if (this.imeiNo == null) {
//            status = Constants.IMEI_MISSING_IN_SERVER_RESPCODE;
//            reason ="IMEI number is not updated in Server. Please confirm through mail";
//            return false;
//        }
//
//        if (imeiNumber != null && imeiNumber.length() == 15) {
//            if (imeiNumber.equalsIgnoreCase(this.imeiNo)) {
//                return true;
//            } else {
//                status = "S5";
//                reason = "Mobile IMEI Number is not matched";
//                return false;
//            }
//        } else {
//            status = "S5";
//            reason = "Invalid IMEI number";
//            return false;
//        }
        return true;
    }

    public boolean validateSIMNumber(String simNumber) {
        logger.info("Validating SIM number:" + simNumber);

//        if (this.simNo == null) {
//            status = Constants.SIM_MISSING_IN_SERVER_RESPCODE;
//            reason = "SIM number is not updated in Server. Please confirm through mail";
//            return false;
//        }
//
//        if (simNumber != null) {
//            if (simNumber.equalsIgnoreCase(this.simNo)) {
//                return true;
//            } else {
//                status = "S5";
//                reason = "SIM Number is not matched";
//                return false;
//            }
//        } else {
//            status = "S5";
//            reason = "Invalid SIM number";
//            return false;
//        }
        return true;
    }

    public boolean validateInputStaffID(String staffID) {
//        if (staffID == null || staffID.length() != 6) {
          if (staffID == null ) {
            status = "S1";
            reason = Constants.INVALID_STAFF_ID;
            logger.info(reason);
            return false;
        } else {
            return true;
        }
    }

    public boolean validateInputStaffPin(String staffPin) {
        if (staffPin == null || staffPin.length() < 6 || staffPin.length() > 15) {
            status = "S1";
            reason = Constants.INVALID_STAFF_PIN;
            logger.info(reason);
            return false;
        } else {
            return true;
        }
    }
    
    public boolean validateInputStaffNewPassword(String staffNewPassword) {
        if (staffNewPassword == null || staffNewPassword.length() <6 || staffNewPassword.length() >15) {
            status = "S1";
            reason = Constants.INVALID_STAFF_NEW_PASSWORD;
            logger.info(reason);
            return false;
        } else {
            return true;
        }
    }

    public boolean checkStaffStatus() {
        if (staffStatus != null && staffStatus.equalsIgnoreCase("Active")) {
            return true;
        } else {
            status = "S1";
            reason = "Staff status is " + staffStatus;

            return false;
        }

    }

    public boolean validateBcoProfile(int bcoId) {

        try {
            BCOProfileDao pDao = new BCOProfileDao();
            BCOLoginForm bcoProfile = pDao.getBcoProfile(bcoId);
            if (bcoProfile == null) {
                reason = "profile not found";
                return false;
            }
            String status = bcoProfile.getBcoStatus();
            if (status == null || !status.equalsIgnoreCase("Active")) {
                reason = "Invalid bco status";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            reason = "Unable verify Bco profile";
            return false;
        }
    }
}
