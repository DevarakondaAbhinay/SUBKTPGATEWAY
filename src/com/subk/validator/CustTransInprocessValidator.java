/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class CustTransInprocessValidator {

    private static HashMap<String, String> transCustHM = new HashMap();
    Logger logger = Logger.getLogger(CustTransInprocessValidator.class);

    public boolean isTransactionAllowed(String cusMobile) {
        try {
           if(isOldTransInprocess(cusMobile)){
               return false;
           }else{
               return true;
           }
        } catch (Exception e) {
            logger.error("Ex:"+e.getMessage());
            return false;
        }
    }

    private boolean isOldTransInprocess(String cusMobile) {
        logger.info("isOldTransInprocess:"+cusMobile);
        try {
            String oldTransTime = transCustHM.get(cusMobile);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            String currentTime = sdf.format(new Date());
            logger.info("currentTime:"+currentTime);
            if (oldTransTime == null) {
                transCustHM.put(cusMobile, currentTime);
                return false;
            } else {
                String oldTime = transCustHM.get(cusMobile);
                logger.info("oldTime:"+oldTime);
                int diff = getDiffBetweenTimesInMints(currentTime, oldTime);
                logger.info("Time Diff:"+diff);
                ResourceBundle rb = ResourceBundleObject.getInstance();
                String timeLimit = rb.getString("timediffbetweentransactions");
                logger.info("RequiredTimeDiff:"+timeLimit);
                int timeLmt = Integer.parseInt(timeLimit);
                timeLmt=timeLmt/60;
                logger.info("RequiredTimeDiff in min:"+timeLimit);
                if (timeLmt > diff) {
                    return true;
                } else {
                    return false;
                }
            }
        } catch (Exception e) {
           logger.error("Ex:"+e.getMessage());
            return true;
        }
    }

    private int getDiffBetweenTimesInMints(String dateTime1, String dateTime2) {
        logger.info("getDiffBetweenTimesInMints");
        logger.info("Date1:" + dateTime1);
        logger.info("Date2:" + dateTime2);
        int diffTime = 0;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            Date date1 = sdf.parse(dateTime1);
            Date date2 = sdf.parse(dateTime2);
            long diff = date1.getTime() - date2.getTime();
            logger.info("Diff in msec:" + diff);
            diffTime = (int) (diff / (1000 * 60));
            logger.info("Diff in min:" + diffTime);
        } catch (Exception e){
            logger.error("Ex:"+e.getMessage());
            return diffTime;
        } 
        return diffTime;
    }

    public static void main(String ar[]) {
        CustTransInprocessValidator obj = new CustTransInprocessValidator();
        System.out.println(obj.getDiffBetweenTimesInMints("20130328164420236", "20130328154420226"));

    }
}
