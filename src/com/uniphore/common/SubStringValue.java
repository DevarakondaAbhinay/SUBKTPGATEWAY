package com.uniphore.common;

public class SubStringValue {

	/**
	 * @param args
	 */
	
	public String subStringLast(String inputString,int lengthString)
	{
		int sl = inputString.length();
		if(sl <=lengthString)
		{
			return inputString;
		}
		
		int startindex = sl-lengthString;
		
		return "********"+inputString.substring(startindex);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SubStringValue sv =new SubStringValue();
		String a = sv.subStringLast("thaneswaran", 4);
System.out.println("name : "+a);
	}

}
