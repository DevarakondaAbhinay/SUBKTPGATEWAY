/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.encryption;

import com.subk.form.FIG_TransactionForm;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;
import org.bouncycastle.util.encoders.Base64;

/**
 *
 * @author Ramakrishna-IT
 */
public class SB_FIG_EncData {

    FIG_TransactionForm transForm;
    Log log = new Log();
    Logger logger = log.getLogger(SB_FIG_EncData.class);
    String fp;
    static SB_FIG_EncData encData;
    static Encrypter2 encrypter2;

    private SB_FIG_EncData() {
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
//        String filePath = "C:\\SYND-PublicCert.pem";
            String filePath = rb.getString("SB_FIG_Cert_Path");
            encrypter2 = new Encrypter2(filePath);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
    }

    public static SB_FIG_EncData getInstatnce() {
        if (encData == null) {
            encData = new SB_FIG_EncData();
        }
        return encData;
    }

    public boolean encData(FIG_TransactionForm transForm) {
        this.transForm = transForm;
        fp = transForm.getFingerPrint();
        fp = Base64Coder.decodeString(fp);
        System.out.println("fp1:" + fp);

        try {
//           byte[] fp2= HexString.hexToBuffer(fp);
//            System.out.println("fp2:"+new String(fp2));
            byte[] skey2 = encrypter2.generateSessionKey();
            byte[] encSkey = encrypter2.encryptUsingPublicKey(skey2);
            byte[] encFP = encrypter2.encryptUsingSessionKey(skey2, fp.getBytes());
            encFP = Base64.encode(encFP);
            encSkey = Base64.encode(encSkey);

            String expdate = encrypter2.getCertificateIdentifier();
            transForm.setFingerPrint(new String(Base64Coder.encode(encFP)));
            transForm.setSessionKey(new String(Base64Coder.encode(encSkey)));

//            transForm.setFingerPrint(new String((encFP)));
//            transForm.setSessionKey(new String((encSkey)));

//            transForm.setSessionKey(new String(Base64Coder.encode(encSkey)));

            transForm.setPublicKeyExpDate(expdate);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
        return true;
    }
}
