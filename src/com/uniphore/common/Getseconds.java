package com.uniphore.common;

import java.util.Calendar;

public class Getseconds {

	/**
	 * @param args
	 */
	synchronized	public long hhMMSS(String hhmmss) {
		
		//
		
		String hh = hhmmss.substring(0, 2);
		String mm = hhmmss.substring(2, 4);
		String ss = hhmmss.substring(4, 6);
		
		int hhI = Integer.parseInt(hh);
		int mmI = Integer.parseInt(mm);
		int ssI = Integer.parseInt(ss);
	    Calendar cal1 = Calendar.getInstance();
	    Calendar cal2 = Calendar.getInstance();
	    cal2.add(Calendar.HOUR, hhI);
	    cal2.add(Calendar.MINUTE, mmI);
	    cal2.add(Calendar.SECOND, ssI);
	      //System.out.println("Cal2-->:"+cal2);
	    long secs = (cal2.getTimeInMillis() - cal1.getTimeInMillis()) / 1000;
	   // String display = String.format("%02d:%02d:%02d", secs / 3600, (secs % 3600) / 60, (secs % 60));
	  //  System.out.println("Time-->:"+display);
	    //System.out.println("Secound-->:"+secs);
return secs;
	  }
public static void main(String args[])
{
	
	Getseconds gs = new Getseconds();
	gs.hhMMSS("152446");

}

}
