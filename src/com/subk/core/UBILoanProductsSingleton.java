/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.UBILoanDao;
import com.subk.form.UBILoanProduct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author suresh
 */
public class UBILoanProductsSingleton {
    
    private static UBILoanProductsSingleton single_instance = null;
    
    public Map<Long,String> loanMap=null;
    
    public List<UBILoanProduct> loanProducts=null;

    public Map<Long, String> getLoanMap() {
        return loanMap;
    }

    public List<UBILoanProduct> getLoanProducts() {
        return loanProducts;
    }
    
    private UBILoanProductsSingleton() 
    { 
        try{
        UBILoanDao loanDao=new UBILoanDao();
            loanProducts=loanDao.getUBILoanProducts();
            loanMap=new HashMap<Long,String>();
            if(loanProducts!=null)
            for(UBILoanProduct loanProduct:loanProducts){
                loanMap.put(loanProduct.getProductCode(), loanProduct.getProductName());
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    } 
  
    public static Map getProductTypeMap() 
    { 
        if (single_instance == null) 
            single_instance = new UBILoanProductsSingleton(); 
  
        return single_instance.getLoanMap(); 
    }
    
    public static List getUBILoanProductsList() 
    { 
        if (single_instance == null) 
            single_instance = new UBILoanProductsSingleton(); 
  
        return single_instance.getLoanProducts(); 
    }
}
