/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 *
 * @author Ramakrishna
 */
public class OperatorsDao extends DatabaseDao {

    public String getOperators(String serviceType) {
        Connection con = null;
        CallableStatement csmt = null;
        ResultSet rs = null;
        StringBuilder sb = new StringBuilder();
        try {
            logger.info("Loading service provider for service " + serviceType + " calling procedure call spGetOperators(?) with serviceType as input");
            con = getConnection1();
            csmt = con.prepareCall("{ call spGetOperators(?)}");
            csmt.setString(1, serviceType);
            rs = csmt.executeQuery();
            while (rs.next()) {
                sb.append(rs.getString("OC_Optr_Code")).append("|").append(rs.getString("OC_Optr_Name")).append("#");
            }
            logger.info("Operators Response " + sb.toString());
            return sb.toString();
        } catch (Exception e) {
            logger.error("Exception occured at OperatorsDao , getOperators method " + e);
            reason="Unable to get operators details";
            return null;
        }

    }
}
