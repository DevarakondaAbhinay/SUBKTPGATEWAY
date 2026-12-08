package com.uniphore.action;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateDifferent {
	
	public String dateDifference(String dFrom,String dTo){
		SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date tTime = null;
		try {
			tTime = timeFormat.parse(dTo);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Date fTime = new Date(dFrom);
		Long timeDiff = tTime.getTime() - fTime.getTime();
		String dayTimeDiff="";
		if (timeDiff / (24 * 60) > 0)
		dayTimeDiff = Long.toString(timeDiff / ((long)24 * 60*60*1000)) + " Day ";
		dayTimeDiff += Long.toString(((long)timeDiff % ((long)24*60*60*1000)) / (60*1000*60)) + " hr " + Long.toString((long) ((long)timeDiff % ((long)24*60*60*1000))/(1000*60)%((long)60))+ " min";
		return dayTimeDiff;
		} 
	public static void main(String[] args){
		  Calendar calendar1 = Calendar.getInstance();
		  Calendar calendar2 = Calendar.getInstance();
		  calendar1.set(2007, 01, 10);
		  calendar2.set(2007, 07, 01);
		  long milliseconds1 = calendar1.getTimeInMillis();
		  long milliseconds2 = calendar2.getTimeInMillis();
		  long diff = milliseconds2 - milliseconds1;
		  long diffSeconds = diff / 1000;
		  long diffMinutes = diff / (60 * 1000);
		  long diffHours = diff / (60 * 60 * 1000);
		  long diffDays = diff / (24 * 60 * 60 * 1000);
		  System.out.println("\nThe Date Different Example");
		  System.out.println("Time in milliseconds: " + diff
		 + " milliseconds.");
		  System.out.println("Time in seconds: " + diffSeconds
		 + " seconds.");
		  System.out.println("Time in minutes: " + diffMinutes 
		+ " minutes.");
		  System.out.println("Time in hours: " + diffHours 
		+ " hours.");
		  System.out.println("Time in days: " + diffDays 
		+ " days.");
		  }

}
