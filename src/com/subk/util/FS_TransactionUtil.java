/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.form.FS_TransactionForm;
import com.subk.form.FieldStaffFloatForm;
import com.subk.form.FieldStaffLoginForm;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class FS_TransactionUtil {

    String status = "";
    String transDateTime = "";
    String transID = "0";
    String reason = "";
    Log log = new Log();
    Logger logger = log.getLogger(FS_TransactionUtil.class);

    public void setFSDetails(FS_TransactionForm fstransform) throws Exception {
        setFSProfileDetails(fstransform);
        setFSFloatDetails(fstransform);
    }

    public void setBCODetails(FS_TransactionForm fstransform) {
        setBCOFloatDetails(fstransform);
        setBCOProfileDetails(fstransform);

    }

    public void setFSProfileDetails(FS_TransactionForm fstransform) {
        HibernateDAO hDao = new HibernateDAO();
        try {
            logger.info("setFSProfileDetails");
            String fsID = fstransform.getFsID();
            FieldStaffLoginForm fsloginform = (FieldStaffLoginForm) hDao.loadObject(FieldStaffLoginForm.class, Integer.parseInt(fsID));
            fstransform.setFsMobile(fsloginform.getMobile());
            fstransform.setFsName(fsloginform.getEmpName());
            fstransform.setDesignation(fsloginform.getDesignation());
        } catch (Exception e) {
            logger.error(e.getMessage());
        } finally {
            hDao.closeDBConnections();
        }
    }

    public boolean setBCOProfileDetails(FS_TransactionForm fstransform) {
        logger.info("setting BCO profile details");
        BCOProfileDao bDao = new BCOProfileDao();
        try {
            String bcoID = fstransform.getBcoID();
            logger.info("bco id:" + bcoID);
            BCOLoginForm bcoDetails = bDao.getBcoProfile(Integer.valueOf(bcoID));
            if (bcoDetails == null) {
                logger.info("No details found");
                return false;
            }
            logger.info("BCO mobile:" + bcoDetails.getBcoMobile());
            logger.info("BCO Name:" + bcoDetails.getBcoName());
            fstransform.setBcoMobile(bcoDetails.getBcoMobile());
            fstransform.setBcoName(bcoDetails.getBcoName());
            return true;

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        } finally {
            bDao.closeDBConnections();
        }
    }

    public void setFSFloatDetails(FS_TransactionForm fstransform) {
        logger.info("setFSFloatDetails");
        try {
            String fsID = fstransform.getFsID();
            HibernateDAO hDao = new HibernateDAO();
            FieldStaffFloatForm fsFloatForm = (FieldStaffFloatForm) hDao.loadObject(FieldStaffFloatForm.class, Long.parseLong(fsID));
            fstransform.setFsCurrentFloat(fsFloatForm.getCurrentFloatAmount());
            fstransform.setFsPrevFloat(fsFloatForm.getLastFloatAmount());
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    public boolean setBCOFloatDetails(FS_TransactionForm fstransform) {
        String bcoID = fstransform.getBcoID();
        HibernateDAO hDao = new HibernateDAO();
        try {
            Object obj = hDao.loadObject(BCOFloatForm.class, Long.parseLong(bcoID));
            if (obj != null) {
                BCOFloatForm bcoFloatform = (BCOFloatForm) obj;
                fstransform.setBcoCurrentFloat(bcoFloatform.getCurrentFloatAmount());
                fstransform.setBcoPrevFloat(bcoFloatform.getLastFloatAmount());
                fstransform.setBcoAllowedFloat(bcoFloatform.getAllowedFloat());
                return true;
            } else {
                status = "S1";
                logger.info("No BCO record found");
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            status = "S1";
            return false;
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransDateTime() {
        return transDateTime;
    }

    public void setTransDateTime(String transDateTime) {
        this.transDateTime = transDateTime;
    }

    public String getTransID() {
        return transID;
    }

    public void setTransID(String transID) {
        this.transID = transID;
    }

    public boolean sendSMS(String bcoMobile, int bcoID, String floatFlag, float amount, float currentFloat) {
        logger.info("Send Sms");
        logger.info("bcoMobile:" + bcoMobile);
        logger.info("bcoID:" + bcoID);
        logger.info("floatFlag:" + floatFlag);
        logger.info("amount:" + amount);
        logger.info("currentFloat:" + currentFloat);
        String type = "";
        String smsStatus = "";
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String sms_url = rb.getString("subk-sms-gateway-url");
            if (sms_url == null) {
                status = "S5";
                logger.info("sms url is not available in server");
                return false;
            }
            if (floatFlag.equalsIgnoreCase(Constants.INC_FLOAT_FLAG)) {
                type = "Increased";
            } else {
                type = "Decreased";
            }
            String template = "Dear BCSA, Your Float Amount is " + type + " By Rs " + amount + "0. Your Updated Float is Rs " + currentFloat + "0";
            Gateway gateway = new Gateway(sms_url);
            if (gateway.sendSMS(bcoMobile, template)) {
                smsStatus = "SUCCESS";
            } else {
                smsStatus = "fail";
            }
            logger.info("Send sms status:" + smsStatus);
            TransactionDao tDao = new TransactionDao();
            boolean smsUpdate = tDao.saveFloatUpdateSMS(bcoMobile, String.valueOf(bcoID), template, String.valueOf(amount), type, smsStatus);
            logger.info("No of records inserted in Datebase:" + smsUpdate);
            return true;
        } catch (Exception e) {
            logger.error(e.getMessage());
            return false;
        }

    }

    public Integer getNonWalletMinTransAmt() {
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String minAmt = rb.getString("NONWALLET_MIN_AMOUNT");
            logger.info("min amount allowed for Nonwallet bco Replenishment:" + minAmt);
            if (minAmt != null) {
                return Integer.valueOf(minAmt);

            } else {
                return 0;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return 0;
        }

    }

    public boolean sendSMStoNonWalletBco(String bcoMobile, String bcoId, String bcoName, int amount, String fsName) {
        logger.info("Send Sms");
        logger.info("bcoMobile:" + bcoMobile);
        logger.info("bcoId:" + bcoId);
        logger.info("bcoName:" + bcoName);
        logger.info("amount:" + amount);
        logger.info("fsName:" + fsName);


        ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources.uniphoreResource");
        String sms_url = rb.getString("subk-sms-gateway-url");
        String type = "";
        String smsStatus = "";


        try {
            if (sms_url == null) {
                status = "S5";
                reason = "sms url is not available in server";
                return false;
            }


            String template = "Dear " + bcoName + " " + bcoId + ",We have received amount Rs." + amount + "/- towards float replenishment. We will update your float soon. Regards," + fsName + ",Basix Sub-K iTransactions Ltd.";

            Gateway gateway = new Gateway(sms_url);
            if (gateway.sendSMS(bcoMobile, template)) {
                smsStatus = "SUCCESS";
            } else {
                smsStatus = "fail";
            }
            TransactionDao tDao = new TransactionDao();
            boolean smsUpdate = tDao.saveFloatUpdateSMS(bcoMobile, (bcoId), template, String.valueOf(amount), type, smsStatus);
            logger.info("No of records inserted in Datebase:" + smsUpdate);

            return true;
        } catch (Exception e) {
            logger.error(e.getMessage());
            return false;
        }

    }
    
   
}
