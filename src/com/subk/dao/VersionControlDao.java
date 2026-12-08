/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.util.HashMap;
import java.util.List;

/**
 *
 * @author suresh
 */
public class VersionControlDao extends DatabaseDao {
    
    public HashMap getCurrentAndroidVersionDetails() {
        try {
            String query = "select top 1 * from  Appversion where active=1 order by createdDateTime desc";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.debug("Result:" + list);
            if (list.isEmpty()) {
                return null;
            }
            HashMap map = (HashMap) list.get(0);
//            return (String) map.get("AadhaarNo");
            return map;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;

        }
    }
}
