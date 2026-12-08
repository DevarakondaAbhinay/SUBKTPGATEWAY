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
public class BCO_Delphix_MappingDao extends DatabaseDao{

   private int bcoID;
   private String lsrID;
   private String unitCode;
   private String unitName;
    
    public BCO_Delphix_MappingDao(int bcoID) {
    this.bcoID=bcoID;
    
    }
    
    public boolean isBCOMapped(){
        
        String query="select LSR_ID,Unit_Code,Unit_Name from BCO_Delphix_Mapping where BCO_ID="+bcoID;
        try{
            List list=  executeRawQuery(query);
            if(list.isEmpty())
                return false;
            
            HashMap hm=(HashMap) list.get(0);
           lsrID=String.valueOf( hm.get("LSR_ID"));
           unitCode=String.valueOf( hm.get("Unit_Code"));
           unitName=String.valueOf( hm.get("Unit_Name"));
            return true;
            
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }

        
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public int getBcoID() {
        return bcoID;
    }

    public void setBcoID(int bcoID) {
        this.bcoID = bcoID;
    }

    public String getLsrID() {
        return lsrID;
    }

    public void setLsrID(String lsrID) {
        this.lsrID = lsrID;
    }

    public String getUnitCode() {
        return unitCode;
    }

    public void setUnitCode(String unitCode) {
        this.unitCode = unitCode;
    }
    
    
    
    
    
}
