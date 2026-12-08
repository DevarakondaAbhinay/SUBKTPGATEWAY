/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.MyException;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class RBL_BC_CSR_MappingDao extends DatabaseDao {

    int bcoId;
    String csrId;
    String csrPassword;
    String deviceId;
    String freshnessFactor;
    private String imei;

    public int getBcoId() {
        return bcoId;
    }

    public String getCsrPassword() {
        return csrPassword;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getFreshnessFactor() {
        return freshnessFactor;
    }

    public String getCsrId() {
        return csrId;
    }

    public boolean getMappingData(int bcoId) {

        try {
            String query = "select CSR_ID,CSR_Password,DeviceID,FreshnessFactor,imei from RBL_BC_CSR_Mapping where BCO_ID=" + bcoId;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return false;
            }
            logger.debug(list);
            HashMap map = (HashMap) list.get(0);
            csrId = (String) map.get("CSR_ID");
            csrPassword = (String) map.get("CSR_Password");
            deviceId = (String) map.get("DeviceID");
            freshnessFactor = (String) map.get("FreshnessFactor");
            imei = (String) map.get("imei");
            
            //imei number should be 15 digit
            if(imei.length() < 15){
                String temp = "000000000000000";
                int len = 15-imei.length();
                imei=temp.substring(0, len)+imei;
            }
            return true;
        } catch (Exception e) {
            logger.error("Unable to get Mapping data:" + MyException.getExceptionLog(e));
            return false;
        }
    }

    public boolean updateFreshnessFactor(int bcoId, String freshnessFactor) {

        try {
            String query = "update RBL_BC_CSR_Mapping set FreshnessFactor='" + freshnessFactor + "' where BCO_ID=" + bcoId;
            logger.info(query);
            int rsp = executeUpdate(query);
            if (rsp == 0) {
                reason = "FreshnessFactor is not updated";
                return false;
            } else {
                return true;
            }


        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            reason = "Unble to update FreshnessFactor";
            return false;
        }

    }

    /**
     * @return the imei
     */
    public String getImei() {
        return imei;
    }

    /**
     * @param imei the imei to set
     */
    public void setImei(String imei) {
        this.imei = imei;
    }
}
