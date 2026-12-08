/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.util.HashMap;
import java.util.List;

/**
 *
 * @author RK
 */
public class RUPAYDao extends DatabaseDao {

    public String getPEDSerialNo(int bcoId) {
        try {
            String query = "Select PEDSerialNo from BCO_Profile where bco_id=" + bcoId;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }

            HashMap map = (HashMap) list.get(0);
            logger.info("Result:" + map);
            return (String) map.get("PEDSerialNo");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public String getKeyExchangeDatetime(int bcoId) {
        try {
            String query = "Select KeyExchangeDatetime from BCO_Profile where bco_id=" + bcoId;
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                reason = "Details not found";
                return null;
            }

            HashMap map = (HashMap) list.get(0);
            logger.info("Result:" + map);
            return (String) map.get("KeyExchangeDatetime");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public boolean updateKeyExchangeDatetime(int bcoId, String datetime) {
        try {

            String qry = "update BCO_Profile set KeyExchangeDatetime='" + datetime + "' where bco_id=" + bcoId;
            logger.info(qry);
            int result = executeUpdate(qry);

            if (result > 0) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
    }
    
         public String getPEDMACId(String bcoMobile) {
        try {
            String query = "select PEDMACId from BCO_Profile where bco_mobileno='" + bcoMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
            return (String) map.get("PEDMACId");
        } catch (Exception ex) {
            logger.info("Error while getting PED mac id details: " + ex.getMessage());
            return null;
        }
    }
         
         
}
