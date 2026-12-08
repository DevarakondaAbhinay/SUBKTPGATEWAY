/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.encryption;

import com.evolute.mbs.util.HexString;
import com.subk.form.AEPS_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.ResourceBundleObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;
import org.bouncycastle.util.encoders.Base64;

/**
 *
 * @author Ramakrishna
 */
public class BcoAadhaarFPEncryptor {

    Logger logger = Logger.getLogger(BcoAadhaarFPEncryptor.class);
    AEPS_TransactionForm transForm;
    String fp;
    static BcoAadhaarFPEncryptor encData;
    static Encrypter2 encrypter2;

    private BcoAadhaarFPEncryptor() {
//        try {
//            ResourceBundle rb = ResourceBundleObject.getInstance();
//            String filePath = rb.getString("SB_AEPS_Cert_Path");
//            encrypter2 = new Encrypter2(filePath);
//        } catch (Exception e) {
//            logger.error("Ex:" + e.getMessage());
//        }
    }

    public static BcoAadhaarFPEncryptor getInstatnce() {
        if (encData == null) {
            encData = new BcoAadhaarFPEncryptor();
        }
        return encData;
    }

    public boolean encData(AEPS_TransactionForm transForm) {
        
//        String bcoBank=transForm.getBcoBank();
          String filePath =null;
          try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            
//            if(bcoBank!=null && bcoBank.equalsIgnoreCase("RB")){
//                filePath = rb.getString("RB_AEPS_Cert_Path");
//            }else{
//             filePath = rb.getString("SB_AEPS_Cert_Path");
//            }
            filePath = rb.getString("AEPS_Cert_Path");
            encrypter2 = new Encrypter2(filePath);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
        
        
        this.transForm = transForm;
        fp = transForm.getFingerPrint();
        fp = Base64Coder.decodeString(fp);
        
        String fp2=null;
        try {
            byte[] skey2 = encrypter2.generateSessionKey();
            byte[] encSkey = encrypter2.encryptUsingPublicKey(skey2);
            
//            System.out.println("FP:"+fp);
            
           String[] fps= fp.split("\\|");
            if(fps.length>1){
                fp=fps[0];
               fp2= fps[1];
            }
//            byte[] fpArray64 = Base64.encode(HexString.hexToBuffer(fp));
//            String enc64FP = new String((fpArray64));
            SimpleDateFormat sdf11 = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat sdf22 = new SimpleDateFormat("HH:mm:ss");
            String datetime1 = sdf11.format(new Date()) + "T" + sdf22.format(new Date());
            String testData = "<Pid ts='" + datetime1 + "'><Bios>";
               testData+=  "<Bio posh='RIGHT_INDEX' type='FMR'>" + new String( Base64.encode(HexString.hexToBuffer(fp))) + "</Bio>";
               if(fp2!=null){
                   logger.info("Dual finger");
                   testData+=  "<Bio posh='RIGHT_THUMB' type='FMR'>" + new String( Base64.encode(HexString.hexToBuffer(fp2))) + "</Bio>";
               }else{
                   logger.info("Single finger");
               }
               testData+= "</Bios></Pid>";
//            logger.info("testData:" + testData);
            
            byte[] encFP = encrypter2.encryptUsingSessionKey(skey2, testData.getBytes());

            HashGenerator hgen = new HashGenerator();
            byte[] hmacData = hgen.generateSha256Hash(testData.getBytes());
            logger.info("hmacdata length:" + hmacData.length);
            byte[] encHmac = encrypter2.encryptUsingSessionKey(skey2, hmacData);
            logger.info("enchmac length:" + encHmac.length);
            logger.info("enchmac64 length:" + encHmac.length);
            String expdate = encrypter2.getCertificateIdentifier();
            logger.info("expdate:" + expdate);


            transForm.setFingerPrint(new String(Base64Coder.encode(encFP)));
            transForm.setHmac(new String(Base64Coder.encode(encHmac)));
            transForm.setSessionKey(new String(Base64Coder.encode(encSkey)));
            transForm.setPublicKeyExpDate(expdate);


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
        return true;
    }
}
