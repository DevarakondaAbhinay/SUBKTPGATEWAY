/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.encryption;



/**
 *
 * @author Sai Ampolu
 */

import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;

import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.BadPaddingException;

import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

class Aes256Encryption {
 
    public static String encrypt(String secretkey,String adhaar) throws NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException{
        try {
            byte[] messagesBytes = adhaar.getBytes(StandardCharsets.UTF_16LE);
            byte[] salt = new byte[]{0x49,0x76,0x61,0x6e,0x20,0x4d,0x65,0x64,0x76,0x65,0x64,0x65,0x76};

            char[] secretKeyChar = secretkey.toCharArray();

            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            PBEKeySpec pbeKeySpec = new PBEKeySpec(secretKeyChar,salt,1000,384);
            Key secretKey = factory.generateSecret(pbeKeySpec);
            byte[] key = new byte[32];
            byte[] iv = new byte[16];
            System.arraycopy(secretKey.getEncoded(), 0, key, 0, 32);
            System.arraycopy(secretKey.getEncoded(), 32, iv, 0, 16);

            SecretKeySpec secret = new SecretKeySpec(key,"AES");
            AlgorithmParameterSpec ivSpec = new IvParameterSpec(iv);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secret,ivSpec);
            byte[] result = cipher.doFinal(messagesBytes);

            String encodedResult = Base64.getEncoder().encodeToString(result);
            return encodedResult;


           } catch (NoSuchAlgorithmException ex) {
               Logger.getLogger(Aes256Encryption.class.getName()).log(Level.SEVERE, null, ex);
           } catch (InvalidKeySpecException ex) {
               Logger.getLogger(Aes256Encryption.class.getName()).log(Level.SEVERE, null, ex);
           }

           return null;
       }
 
    public static void main(String[] args){
        try {
            System.out.println(encrypt("Sub2161034AEPSXMLAPI","9179427995988030"));
        } catch (NoSuchPaddingException ex) {
            Logger.getLogger(Aes256Encryption.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InvalidKeyException ex) {
            Logger.getLogger(Aes256Encryption.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InvalidAlgorithmParameterException ex) {
            Logger.getLogger(Aes256Encryption.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IllegalBlockSizeException ex) {
            Logger.getLogger(Aes256Encryption.class.getName()).log(Level.SEVERE, null, ex);
        } catch (BadPaddingException ex) {
            Logger.getLogger(Aes256Encryption.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
 //9179426245117977
}