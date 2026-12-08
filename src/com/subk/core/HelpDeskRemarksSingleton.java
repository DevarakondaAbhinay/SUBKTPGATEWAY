/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.UBIHelpDeskDao;
import com.subk.form.HelpDeskRemarks;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;

/**
 *
 * @author suresh
 */
public class HelpDeskRemarksSingleton {
    
    private Logger logger = Logger.getLogger(HelpDeskRemarksSingleton.class);
    
    private static HelpDeskRemarksSingleton single_instance = null;
    
    public Map<Integer,String> forwardedToMap=null;
    
    public Map<Integer,String> RemarkMap=null;
    
    public List<HelpDeskRemarks> helpDeskRemarks=null;

    public Map<Integer, String> getForwardedToMap() {
        return forwardedToMap;
    }

    public Map<Integer, String> getRemarkMap() {
        return RemarkMap;
    }
    
    public List<HelpDeskRemarks> getHelpDeskRemarks() {
        return helpDeskRemarks;
    }
    
    private HelpDeskRemarksSingleton() 
    { 
        try{
        UBIHelpDeskDao helpDeskDao=new UBIHelpDeskDao();
            helpDeskRemarks=helpDeskDao.getHelpDeskRemarks();
            forwardedToMap=new HashMap<Integer,String>();
            RemarkMap=new HashMap<Integer,String>();
            if(helpDeskRemarks!=null)
            for(HelpDeskRemarks deskRemarks:helpDeskRemarks){
                forwardedToMap.put(deskRemarks.getRemarkId(), deskRemarks.getForwardedTo());
                RemarkMap.put(deskRemarks.getRemarkId(), deskRemarks.getRemarks());
            }
            logger.info("helpDeskRemarks loaded list="+helpDeskRemarks+",forwardedToMap="+forwardedToMap);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public static Map getForwardedMap() 
    { 
        if (single_instance == null) 
            single_instance = new HelpDeskRemarksSingleton(); 
  
        return single_instance.getForwardedToMap(); 
    }
    public static Map getRemarksMap() 
    { 
        if (single_instance == null) 
            single_instance = new HelpDeskRemarksSingleton(); 
  
        return single_instance.getRemarkMap(); 
    }
    public static List getHelpDeskRemarksList() 
    { 
        if (single_instance == null) 
            single_instance = new HelpDeskRemarksSingleton(); 
  
        return single_instance.getHelpDeskRemarks(); 
    }
}
