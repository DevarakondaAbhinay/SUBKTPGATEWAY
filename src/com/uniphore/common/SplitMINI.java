package com.uniphore.common;

import java.util.StringTokenizer;

public class SplitMINI {

	synchronized  public String seperateMini(String line) {

        // String sMessage = "8008201010000222|9923569442|1008216010000034|889|4|";
         String sMessage = line;

         StringTokenizer st = new StringTokenizer(sMessage, "|");
         int tokenCount = st.countTokens();
         String[] array = new String[tokenCount];
         int arrLen =array.length;
         System.out.println("arrLen"+arrLen);
         System.out.println("tokenCount"+tokenCount);
         boolean checkContains=sMessage.contains("NO");
if(arrLen ==1)
{
	if(checkContains==true)
	{
		sMessage="|"+"|"+"|"+"|"+"|"+"|";
	}
	else
	{
	sMessage=sMessage+"|"+"|"+"|"+"|"+"|";
	}
	
}
else if(arrLen ==2)
{
	sMessage=sMessage+"|"+"|"+"|"+"|";
}
else if(arrLen ==3)
{
	sMessage=sMessage+"|"+"|"+"|";
}
else if(arrLen ==4)
{
	sMessage=sMessage+"|"+"|";
}
else if(arrLen ==5)
{
	sMessage=sMessage+"|";
}
else if(arrLen ==6)
{
	sMessage=sMessage;
}

else if(arrLen ==0)
{
	sMessage="|"+"|"+"|"+"|"+"|"+"|";
}
else
{
	sMessage=sMessage;
}
  /*
         for (int i = 0; i < tokenCount; i++) {
             array[i] = st.nextToken();
             System.out.println(array[i]);
             }
*/
       //  return array;
         return sMessage;
     }//seperate
    
    public static void main(String args[])
    {
    	SplitMINI sm =new SplitMINI();
    	String a=sm.seperateMini("0000000000000000&amp;001+10+110503000000|002+30+110503000000|002+20+110503000000|001+50+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+100+110503000000|002+30+110503000000|002+20+110503000000|001+50+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+10+110503000000|002+100+110503000000|");
  System.out.println("a"+a);
    
    }

}
