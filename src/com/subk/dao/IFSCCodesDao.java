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
public class IFSCCodesDao extends DatabaseDao {


    public String getBanks() {
        String resp = "";
        try {
            String query = "select distinct(Bank) Bank from IfscCodes";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                resp += map.get("Bank") + "|";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public String getStates(String bank) {

        String resp = "";
        try {
            if (bank == null) {
                return null;
            }
            String query = "select distinct(State) State from IfscCodes where Bank='" + bank + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                resp += map.get("State") + "|";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public String getDistricts(String bank, String state) {

        String resp = "";
        try {
            if (bank == null || state == null) {
                return null;
            }
            String query = "select distinct(District) District from IfscCodes where Bank='" + bank + "' and State='" + state + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                resp += map.get("District") + "|";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public String getCities(String bank, String state, String district) {

        String resp = "";
        try {
            if (bank == null || state == null || district == null) {
                return null;
            }
            String query = "select distinct(City) City from IfscCodes where Bank='" + bank + "' and State='" + state + "' and District='" + district + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                resp += map.get("City") + "|";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public String getBranchDetails(String bank, String state, String district, String city) {

        String resp = "";
        try {
            if (bank == null || state == null || district == null || city == null) {
                return null;
            }
            String query = "select BranchName,IFSCCode from IfscCodes where Bank='" + bank + "' and State='" + state + "' and District='" + district + "' and City='" + city + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (list.isEmpty()) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                resp += map.get("BranchName") + "#" + map.get("IFSCCode") + "|";
            }
            return resp;
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }
}
