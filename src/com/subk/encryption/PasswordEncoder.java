/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.encryption;

import com.uniphore.util.TripleDES;

/**
 *
 * @author Ramakrishna
 */
public class PasswordEncoder {

     public static String Encrypt(String password) {
        String encPassword = null;
        String key = "THISISASAMPLETRIPLEDESKEY";
        try {
            TripleDES myEncryptor = new TripleDES(key);
            encPassword = myEncryptor.encrypt(password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encPassword;
    }
}
