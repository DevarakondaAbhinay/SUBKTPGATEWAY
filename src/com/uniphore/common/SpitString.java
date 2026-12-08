/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.common;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Administrator
 */
public class SpitString {

	synchronized public String[] seperate(String line) {

       // String sMessage = "8008201010000222|9923569442|1008216010000034|889|4|";
        String sMessage = line;

        StringTokenizer st = new StringTokenizer(sMessage, "!");
        int tokenCount = st.countTokens();
        String[] array = new String[tokenCount];

        for (int i = 0; i < tokenCount; i++) {
            array[i] = st.nextToken();
            //System.out.println(array[i]);
        }

return array;
    }//seperate


     public String upload() throws IOException {

             File file = null;
    FileReader freader = null;
    LineNumberReader lnreader = null;
    try{
      file = new File("c:\\FI test data.txt");
            try {
                freader = new FileReader(file);
            }
            catch (FileNotFoundException ex) {
               // Logger.getLogger(SpitString.class.getName()).log(Level.SEVERE, null, ex);
            }
      lnreader = new LineNumberReader(freader);
      String line = "";
      while ((line = lnreader.readLine()) != null){

          //thanes
System.out.println("Line:  " + lnreader.getLineNumber() + ": " + line);
          SpitString sp = new SpitString();
String [] value = sp.seperate(line);

for(int i=0;i<value.length;)
{
    String s0=value[i];

    System.out.println("  Bank Customer Id : "+s0);
i++;
 String s1=value[i];
// char a=  s1.charAt(2);
  String Mobile ="";
    Pattern p = Pattern.compile("\\d");
    Matcher m = p.matcher(s1);
    while(m.find())
    {
        Mobile = Mobile+s1.charAt(m.start());
    }
           long Mobnumbe1 = Long.parseLong(null);
Mobile = String.valueOf(Mobnumbe1);
    System.out.println("Customer Mobile Number Mobile123 : "+Mobile);
 //String sr = s1.replaceAll("/[^a-zA-Z 0-9]+/g+-","ss");

  //int b=    Character.getNumericValue(a);
   System.out.println("Customer Mobile Number : "+s1);
   System.out.println("Mobile Mobile Number replace : "+Mobile);
  //  System.out.println("Customer Mobile Number numberic: "+Character.getNumericValue('\u0041'));
 i++;

 String s2=value[i];
  System.out.println("Account Number : "+s2);
 i++;
 String s3=value[i];
  System.out.println("Balance : "+s3);
 i++;
 String s4=value[i];
  System.out.println("Account Type : "+s4);
  i++;
}

          //rthanes

        //System.out.println("Line:  " + lnreader.getLineNumber() + ": " + line);
System.out.println("End" );
      }//while
    }
    finally{
      freader.close();
      lnreader.close();
    }
         return null;
     }


    public static void main(String args[]) {



        SpitString sp = new SpitString();
        try {
            //sp.upload();


            String m="91546549597502571";
            System.out.println(m.substring(m.length()-10,10));

            /*String [] value = sp.seperate("8008201010000222|9923569442|1008216010000034|889|4|");
            for(int i=0;i<value.length;)
            {
            String s0=value[i];
            System.out.println(s0);
            i++;
            String s1=value[i];
            System.out.println(s1);
            i++;
            String s2=value[i];
            System.out.println(s2);
            i++;
            String s3=value[i];
            System.out.println(s3);
            i++;
            String s4=value[i];
            System.out.println(s4);
            i++;
            }
             */
        } catch (Exception ex) {
            Logger.getLogger(SpitString.class.getName()).log(Level.SEVERE, null, ex);
        }


    }//main
}
