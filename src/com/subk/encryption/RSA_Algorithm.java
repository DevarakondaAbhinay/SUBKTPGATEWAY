/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.encryption;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/**
 *
 * @author Suresh
 */
public class RSA_Algorithm {


    public static KeyPair getKeyPair() {
        KeyPair kp = null;
        try {
            KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
            kpg.initialize(1024);
            kp = kpg.genKeyPair();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
        return kp;
    }

    public static byte[] getPublicKeyInBytes(KeyPair kp) {
        PublicKey publicKey = kp.getPublic();
        byte[] publicKeyBytes = publicKey.getEncoded();
        return publicKeyBytes;
    }

    public static byte[] getPrivateKeyInBytes(KeyPair kp) {
        PrivateKey privateKey = kp.getPrivate();
        byte[] privateKeyBytes = privateKey.getEncoded();
        return privateKeyBytes;
    }

    public static byte[] encrypt(String plain, byte[] pubKey) throws NoSuchAlgorithmException,
            NoSuchPaddingException, InvalidKeyException,
            IllegalBlockSizeException, BadPaddingException {
        byte[] encrypted;
        byte[] byteKeyPublic = pubKey;
        byte[] encryptedBytes;
        PublicKey publicKey = null;
        try {
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(byteKeyPublic);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            publicKey = keyFactory.generatePublic(keySpec);

        } catch (InvalidKeySpecException e) {
            e.printStackTrace();
        }
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA256AndMGF1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        encryptedBytes = cipher.doFinal(plain.getBytes());
        encrypted = encryptedBytes;
        return encrypted;
    }

    public static String decrypt(byte[] result, byte[] privKey) throws NoSuchAlgorithmException,
            NoSuchPaddingException, InvalidKeyException,
            IllegalBlockSizeException, BadPaddingException {

        byte[] decryptedBytes;

        byte[] byteKeyPrivate = privKey;

        KeyFactory kf = KeyFactory.getInstance("RSA");

        PrivateKey privateKey = null;
        try {

            privateKey = kf.generatePrivate(new PKCS8EncodedKeySpec(byteKeyPrivate));

        } catch (InvalidKeySpecException e) {
            e.printStackTrace();
        }

        String decrypted;

        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        decryptedBytes = cipher.doFinal(result);
        decrypted = new String(decryptedBytes);
        return decrypted;

    }
}
