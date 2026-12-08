/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class RecurringDepositDao extends DatabaseDao {

    private String cusMobileNo;
    private String termType;
    private String termAmt;

    public boolean readRDDetails(String cusMobileNo) {
        logger.info("RD customer details loading for :" + cusMobileNo);
        this.cusMobileNo = cusMobileNo;
        try {
            String query = "select TermType,TermAmt from RD_Cus_Details where Cus_MobileNo='" + cusMobileNo + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            System.out.println("Resp:" + list);
            if (list.isEmpty()) {
                return false;
            }

            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                termType = String.valueOf(map.get("TermType"));
                termAmt = String.valueOf(map.get("TermAmt"));
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:"+e.getMessage());
            return false;
        }

    }

    public String getCusMobileNo() {
        return cusMobileNo;
    }

    public String getTermType() {
        return termType;
    }

    public String getTermAmt() {
        return termAmt;
    }
    
    
    
    
    
}
