/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;


import com.uniphore.log.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class SaveRegProofs {
    
    Log log=new Log();
    Logger logger;
    public SaveRegProofs() {
    logger=log.getLogger(SaveRegProofs.class);
    }
    
    
    
    
    public  boolean saveFile(InputStream filecontent,String folderPath,String filename ,String bcoID,String cusID){
        
        logger.info("saveFile()");
        logger.info("filecontent:"+filecontent);
        logger.info("folderPath:"+folderPath);
        logger.info("filename:"+filename);
        logger.info("bcoID:"+bcoID);
        logger.info("cusID:"+cusID);
        
        
          //Code to save Proof files
        try{
           try{
             boolean re=  new File(folderPath).mkdir();
             logger.info(folderPath+":"+re);
           }catch(Exception e){ }
           
           try{
             boolean re=  new File(folderPath).mkdir();
             logger.info(folderPath+":"+re);
           }catch(Exception e){ }
           
           folderPath=folderPath+"\\"+bcoID+"\\";
           
           try{
             boolean re=  new File(folderPath).mkdir();
             logger.info(folderPath+":"+re);
           }catch(Exception e){ }
           
           try{
             boolean re=  new File(folderPath).mkdir();
             logger.info(folderPath+":"+re);
           }catch(Exception e){ }
           
                
            folderPath=folderPath+"\\"+cusID+"\\";
            
           try{
             boolean re=  new File(folderPath).mkdir();
             logger.info(folderPath+":"+re);
           }catch(Exception e){ }
           
           try{
             boolean re=  new File(folderPath).mkdir();
             logger.info(folderPath+":"+re);
           }catch(Exception e){ }
                    
               
                String datetime= new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                filename=datetime+"_"+filename;
                
                
                
                 
                 String absFileName=folderPath+filename;

                 logger.info("Final File path:"+absFileName);
              FileOutputStream   outputStream = 
                    new FileOutputStream(new File(absFileName));
 
		int read = 0;
		byte[] bytes = new byte[1024];
 
		while ((read = filecontent.read(bytes)) != -1) {
			outputStream.write(bytes, 0, read);
		}
            
            outputStream.close();
            logger.info("File is saved Successfully");
            return true;
            
        }catch(Exception e){
            logger.error("Exception while saveing file."+e.getMessage());
            return false;
        }
    }
    
    
}
