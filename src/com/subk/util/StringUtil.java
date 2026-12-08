/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import java.security.SecureRandom;
import java.util.Random;

/**
 *
 * @author suresh
 */
public class StringUtil {
   public static String getRandomString(int size){
		 String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890";
	        StringBuilder salt = new StringBuilder();
	        SecureRandom rnd = new SecureRandom();
	        while (salt.length() < size) { // length of the random string.
	            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
	            salt.append(SALTCHARS.charAt(index));
	        }
	        String saltStr = salt.toString();
	        return saltStr;
    } 
}
