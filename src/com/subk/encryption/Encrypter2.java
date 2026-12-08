/**
 * *****************************************************************************
 * DISCLAIMER: The sample code or utility or tool described herein is provided
 * on an "as is" basis, without warranty of any kind. UIDAI does not warrant or
 * guarantee the individual success developers may have in implementing the
 * sample code on their environment.
 *
 * UIDAI does not warrant, guarantee or make any representations of any kind
 * with respect to the sample code and does not make any representations or
 * warranties regarding the use, results of use, accuracy, timeliness or
 * completeness of any data or information relating to the sample code. UIDAI
 * disclaims all warranties, express or implied, and in particular, disclaims
 * all warranties of merchantability, fitness for a particular purpose, and
 * warranties related to the code, or any service or software related thereto.
 *
 * UIDAI is not responsible for and shall not be liable directly or indirectly
 * for any direct, indirect damages or costs of any type arising out of use or
 * any action taken by you or others related to the sample code.
 *
 * THIS IS NOT A SUPPORTED SOFTWARE.
 * ****************************************************************************
 */
package com.subk.encryption;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import com.evolute.mbs.util.HexString;
import com.uniphore.log.Log;
import java.util.logging.Level;
import javax.crypto.spec.SecretKeySpec;
import org.apache.log4j.Logger;

/**
 * This class provides utility methods that can be used for encryption of
 * various data as per the UIDAI Authentication API.
 *
 * It uses <a href="http://www.bouncycastle.org/">Bouncy Castle APIs</a>.
 *
 * @author UIDAI
 *
 */
public final class Encrypter2 {

    private static final String JCE_PROVIDER = "BC";
    private static final String ASYMMETRIC_ALGO = "RSA/ECB/PKCS1Padding";
    private static final int SYMMETRIC_KEY_SIZE = 256;
    private static final String CERTIFICATE_TYPE = "X.509";
    private PublicKey publicKey;
    private Date certExpiryDate;
    Log log=new Log();
    Logger logger=log.getLogger(Encrypter2.class);

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    public Encrypter2() {
    }
    
    /**
     * Constructor
     *
     * @param publicKeyFileName Location of UIDAI public key file (.cer file)
     */
    public Encrypter2(String publicKeyFileName) {
        FileInputStream fileInputStream = null;
        try {
            CertificateFactory certFactory = CertificateFactory.getInstance(CERTIFICATE_TYPE, JCE_PROVIDER);
            System.out.println("Cer File path:" + new File(publicKeyFileName).getAbsolutePath());
            fileInputStream = new FileInputStream(new File(publicKeyFileName));
            X509Certificate cert = (X509Certificate) certFactory.generateCertificate(fileInputStream);
            publicKey = cert.getPublicKey();
            logger.info("publicKey:" + publicKey);
            certExpiryDate = cert.getNotAfter();
            logger.info("certExpiryDate:" + certExpiryDate);
        } catch (Exception e) {
            e.printStackTrace();
           logger.error("Could not intialize encryption module:"+e.getMessage());
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Creates a AES key that can be used as session key (skey)
     *
     * @return
     * @throws NoSuchAlgorithmException
     * @throws NoSuchProviderException
     */
    public byte[] generateSessionKey() throws NoSuchAlgorithmException, NoSuchProviderException {
        KeyGenerator kgen = KeyGenerator.getInstance("AES", JCE_PROVIDER);
        kgen.init(SYMMETRIC_KEY_SIZE);
        SecretKey key = kgen.generateKey();
        byte[] symmKey = key.getEncoded();
        return symmKey;
    }

    /**
     * Encrypts given data using UIDAI public key
     *
     * @param data Data to encrypt
     * @return Encrypted data
     * @throws IOException
     * @throws GeneralSecurityException
     */
    public byte[] encryptUsingPublicKey(byte[] data) throws IOException, GeneralSecurityException {
        System.out.println("----------encryptUsingPublicKey START--------------");
        // encrypt the session key with the public key
        Cipher pkCipher = Cipher.getInstance(ASYMMETRIC_ALGO, JCE_PROVIDER);

        pkCipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encSessionKey = pkCipher.doFinal(data);

        System.out.println("Cipher length:" + pkCipher.getBlockSize());
        System.out.println("Input data length:" + data.length);
        System.out.println("-----------encryptUsingPublicKey END-------------");

        return encSessionKey;
    }

    /**
     * Encrypts given data using session key
     *
     * @param skey Session key
     * @param data Data to encrypt
     * @return Encrypted data
     * @throws InvalidCipherTextException
     */
    public byte[] encryptUsingSessionKey(byte[] skey, byte[] data) throws InvalidCipherTextException {
        System.out.println("----------encryptUsingSessionKey  START-------------");
        PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(new AESEngine(), new PKCS7Padding());

        cipher.init(true, new KeyParameter(skey));

        System.out.println("Data length:" + data.length);
        int outputSize = cipher.getOutputSize(data.length);

        System.out.println(" outputSize:" + outputSize);
        byte[] tempOP = new byte[outputSize];
        System.out.println();
        for (byte b : tempOP) {
            System.out.print(b + ",");
        }
        System.out.println("\n ######### Tempop in hex" + HexString.bufferToHex(tempOP) + "\n");

        int processLen = cipher.processBytes(data, 0, data.length, tempOP, 0);
        System.out.println();
        for (byte b : data) {
            System.out.print(b + ",");
        }
        System.out.println();
        System.out.println("######### input data in hex" + HexString.bufferToHex(data) + "\n");
        for (byte b : tempOP) {
            System.out.print(b + ",");
        }
        System.out.println();
        System.out.println("######### final Tempop in hex" + HexString.bufferToHex(tempOP) + "\n");
        System.out.println("processLen" + processLen);
        int outputLen = cipher.doFinal(tempOP, processLen);

        System.out.println("outputLen:" + outputLen);
        byte[] result = new byte[processLen + outputLen];
        System.arraycopy(tempOP, 0, result, 0, result.length);

        System.out.println("processLen:" + processLen);
        System.out.println("result.length:" + result.length);



        System.out.println("Cipher length:" + cipher.getBlockSize());
        System.out.println("Input data length:" + data.length);
        System.out.println("-----------encryptUsingSessionKey END------------");

        return result;

    }

    /**
     * Decrypts given data using session key
     *
     * @param skey Session key
     * @param data Data to encrypt
     * @return Decrypted data
     * @throws InvalidCipherTextException
     */
    public byte[] decryptUsingSessionKey(byte[] skey, byte[] data) throws InvalidCipherTextException {
        System.out.println("----------encryptUsingSessionKey  START-------------");
        PaddedBufferedBlockCipher cipher = new PaddedBufferedBlockCipher(new AESEngine(), new PKCS7Padding());

        cipher.init(false, new KeyParameter(skey));

        System.out.println("Data length:" + data.length);
        int outputSize = cipher.getOutputSize(data.length);

        System.out.println(" outputSize:" + outputSize);
        byte[] tempOP = new byte[outputSize];
        System.out.println();
        for (byte b : tempOP) {
            System.out.print(b + ",");
        }
        System.out.println("\n ######### Tempop in hex" + HexString.bufferToHex(tempOP) + "\n");

        int processLen = cipher.processBytes(data, 0, data.length, tempOP, 0);
        System.out.println();
        for (byte b : data) {
            System.out.print(b + ",");
        }
        System.out.println();
        System.out.println("######### input data in hex" + HexString.bufferToHex(data) + "\n");
        for (byte b : tempOP) {
            System.out.print(b + ",");
        }
        System.out.println();
        System.out.println("######### final Tempop in hex" + HexString.bufferToHex(tempOP) + "\n");
        System.out.println("processLen" + processLen);
        int outputLen = cipher.doFinal(tempOP, processLen);

        System.out.println("outputLen:" + outputLen);
        byte[] result = new byte[processLen + outputLen];
        System.arraycopy(tempOP, 0, result, 0, result.length);

        System.out.println("processLen:" + processLen);
        System.out.println("result.length:" + result.length);



        System.out.println("Cipher length:" + cipher.getBlockSize());
        System.out.println("Input data length:" + data.length);
        System.out.println("-----------encryptUsingSessionKey END------------");

        return result;

    }
    
    /**
     * Returns UIDAI certificate's expiry date in YYYYMMDD format using GMT time
     * zone. It can be used as certificate identifier
     *
     * @return Certificate identifier for UIDAI public certificate
     */
    public String getCertificateIdentifier() {
        SimpleDateFormat ciDateFormat = new SimpleDateFormat("yyyyMMdd");
        ciDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String certificateIdentifier = ciDateFormat.format(this.certExpiryDate);
        return certificateIdentifier;
    }
    
    /**
     * Creates a AES key that can be used as Random key (key)
     *
     * @return
     * @throws NoSuchAlgorithmException
     * @throws NoSuchProviderException
     */
    public byte[] generateRandomKey() throws NoSuchAlgorithmException, NoSuchProviderException {
        KeyGenerator generator = KeyGenerator.getInstance("AES");
        generator.init(128);
        SecretKey key = generator.generateKey();
        byte[] randomKey = key.getEncoded();
        return randomKey;
    }
    
    /**
     * Encrypts given data using  key
     *
     * @param key  key
     * @param data Data to encrypt
     * @return Encrypted data
     * @throws InvalidCipherTextException
     */
    public byte[] encrypt(byte[] key, byte[] data)throws IOException,NoSuchAlgorithmException,NoSuchProviderException,GeneralSecurityException{
        Cipher cipher = Cipher.getInstance("AES");
        SecretKeySpec skeySpec = new SecretKeySpec(key, "AES");
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec);
        byte[] encryptedData = cipher.doFinal(data);
        return encryptedData;
    }
    
    /**
     * Decrypts given data using  key
     *
     * @param key  key
     * @param data Data to encrypt
     * @return Decrypted data
     * @throws InvalidCipherTextException
     */
    public byte[] decrypt(byte[] key, byte[] data)throws IOException,NoSuchAlgorithmException,NoSuchProviderException,GeneralSecurityException{
        Cipher cipher = Cipher.getInstance("AES");
        SecretKeySpec skeySpec1 = new SecretKeySpec(key, "AES");
        cipher.init(Cipher.DECRYPT_MODE, skeySpec1);
        byte[] decryptedData = cipher.doFinal(data);
        return decryptedData;
    }
    
    private final static char[] hexArray = "0123456789ABCDEF".toCharArray();

    /**
     * converting bytes to Hes String
     *
     * @param bytes  
     * @return Hex String 
     */
    public static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 0xFF;
            hexChars[j * 2] = hexArray[v >>> 4];
            hexChars[j * 2 + 1] = hexArray[v & 0x0F];
        }
        return new String(hexChars);
    }
    
    public static void main(String[] args){
        try {
            Encrypter2 enc = new Encrypter2();
            String data = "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";
            
            byte[] requestData =enc.decryptUsingSessionKey(Base64CoderForAES.decode("FROxEohm0iylqs/bBYt4sJWoqS6xj158VJeth/Agz7s="), Base64CoderForAES.decode(data));
            System.out.println(requestData);
            System.out.println(new String(requestData));
        } catch (InvalidCipherTextException ex) {
            java.util.logging.Logger.getLogger(Encrypter2.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
