/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author Ramakrishna-IT
 */
public class DateTimeUtil {

    public static synchronized String getDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        return sdf.format(new Date());
    }
    
    public static synchronized String getDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return sdf.format(new Date());
    }

    public static synchronized String getDateTimeMillisec() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        return sdf.format(new Date());
    }

    /**
     * used to calculate difference between two dates
     *
     * @param date1 To date
     * @param date2 From date
     * @return difference in
     *
     */
    public static synchronized long differenceBetweenTwodates(Date date1, Date date2) {
        long time1 = date1.getTime();
        long time2 = date2.getTime();
        long difftime = time1 - time2;
        return difftime / (1000);
    }
    
    //here this method return the number of days difference between two dates
    public static synchronized long differenceDaysBetweenTwodates(Date currentDate, Date previousDate) {
    	try {
    		
		    long diff = currentDate.getTime() - previousDate.getTime();
			
		    long days=TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
		    return days;
    	}catch(Exception e) {
    		e.printStackTrace();
    		return -1;
    	}
    }

    public static void main(String args[]) throws Exception {

        SimpleDateFormat s = new SimpleDateFormat("yyyyMMddHHmmss");
        String d = s.format(new java.sql.Timestamp(new Date().getTime() - 2460000));
        Date d1 = s.parse(d);
        long r = DateTimeUtil.differenceBetweenTwodates(new Date(), d1);
        System.out.println("Result:" + r);
    }
}
