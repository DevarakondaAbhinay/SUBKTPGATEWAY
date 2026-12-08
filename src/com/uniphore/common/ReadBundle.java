/*
 * Created on Oct 6, 2009
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.uniphore.common;

import java.util.ResourceBundle;

/**
 * @author Administrator
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class ReadBundle {
	public static String getKeyValue(String propertiesFile,String keyWord)
	{
		String KeyValue =null;
	try
        {
	ResourceBundle bundle = ResourceBundle.getBundle(propertiesFile);
	KeyValue = bundle.getString(keyWord);
	System.out.println(propertiesFile);
	}
	catch(Exception e)
	{
		System.out.println(e);
	}
	return KeyValue;
	}
}