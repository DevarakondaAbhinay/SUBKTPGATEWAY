/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.logging.Level;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class BankIINDetailsDao extends DatabaseDao {

    public String getBankIIN(String bcoBank,String serviceType) {
        String query="";
        List lst = new ArrayList<Hashtable>();
        if("SKO".equalsIgnoreCase(bcoBank)){
            if(serviceType.equalsIgnoreCase("230") || serviceType.equalsIgnoreCase("231") || serviceType.equalsIgnoreCase("232")){
                query = "select BankName,IIN from Master_BankIIN where SupportingBank='FINO' order by BankName";
            }
            else{
                query = "select BankName,IIN from Master_BankIIN where SupportingBank='RB' order by BankName";
            }
        }          
        else{
         query = "select BankName,IIN,Disabled_Trans_Type from Master_BankIIN where SupportingBank=? order by BankName";   
        }
        logger.info("Query:::"+query);
        PreparedStatement pstmt;
        try {
            pstmt = getConnection1().prepareCall(query);
            pstmt.setString(1, bcoBank);
            ResultSet Rst = pstmt.executeQuery();
            ResultSetMetaData mdata = Rst.getMetaData();
            while (Rst.next()) {
                HashMap ht = new HashMap();
                for (int i = 1; i <= mdata.getColumnCount(); i++) {
                    Object key = mdata.getColumnName(i);
                    Object val = Rst.getObject(mdata.getColumnName(i));
//                    System.out.println("V=" + val);
                    ht.put(key, val);
                }
                lst.add(ht);
            }
             logger.info("Result:"+lst);
        } catch (Exception ex) {
            logger.error("Exception : "+ex);
        }

        List list = lst;
        if (list.isEmpty()) {
            return null;
        }
        String bankIIN = "";
        if(serviceType!=null){
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                String[] serviceTypes={};
                if(map.get("Disabled_Trans_Type")!=null)
                 serviceTypes= map.get("Disabled_Trans_Type").toString().split("\\|");
                if(!Arrays.asList(serviceTypes).contains(serviceType))
                bankIIN += map.get("BankName") + "#" + map.get("IIN") + "|";
            }
        }else{
            for (int i = 0; i < list.size(); i++) {
                HashMap map = (HashMap) list.get(i);
                bankIIN += map.get("BankName") + "#" + map.get("IIN") + "|";
            }
        }
         logger.info("IIN details:" + bankIIN);
        return bankIIN;
    }
}

