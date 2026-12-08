/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.encryption;

import com.subk.dao.TransactionDao;
import com.subk.form.AEPS_TransactionForm;
import com.subk.util.ParseInputStream;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class AEPS_EncData {

    AEPS_TransactionForm transForm;
    Log log = new Log();
    Logger logger = log.getLogger(AEPS_EncData.class);
    String fp;
    static AEPS_EncData encData;
    static Encrypter2 encrypter2;

    private AEPS_EncData() {
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
//        String filePath = "C:\\uidai_auth_prod.cer";
            String filePath = rb.getString("AEPS_Cert_Path");
            encrypter2 = new Encrypter2(filePath);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        }
    }

    public static AEPS_EncData getInstatnce() {
        if (encData == null) {
            encData = new AEPS_EncData();
        }
        return encData;
    }

    public boolean encData(AEPS_TransactionForm transForm) {
        this.transForm = transForm;
        fp = transForm.getFingerPrint();
        fp = Base64Coder.decodeString(fp);
        byte[] fpArray = null;
        try {
            byte[] skey2 = encrypter2.generateSessionKey();
            byte[] encSkey = encrypter2.encryptUsingPublicKey(skey2);
            fpArray = fp.getBytes();
//            byte[] fpArray64 = Base64.encode(fp.getBytes());
//            String enc64FP = new String((fpArray64));
//            SimpleDateFormat sdf11 = new SimpleDateFormat("yyyy-MM-dd");
//            SimpleDateFormat sdf22 = new SimpleDateFormat("HH:mm:ss");
//            String datetime1 = sdf11.format(new Date()) + "T" + sdf22.format(new Date());
//            String testData = "<Pid ts='" + datetime1 + "'><Bios><Bio posh='RIGHT_INDEX' type='FMR'>" + enc64FP
//                    + "</Bio></Bios></Pid>";
//
//
//            logger.info("testData:" + testData);
            TransactionDao tDao = new TransactionDao();
            String bcoBank = tDao.getBCOBank(transForm.getBcoMobile());
            tDao.closeDBConnections();
            if (bcoBank != null && bcoBank.equalsIgnoreCase("RB")) {
                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(new ByteArrayInputStream(fpArray));
                logger.debug(map);
                String fpData = map.get("Bios");
                fpArray = Base64Coder.decode(fpData);
            }

            byte[] encFP = encrypter2.encryptUsingSessionKey(skey2, fpArray);

            HashGenerator hgen = new HashGenerator();
            byte[] hmacData = hgen.generateSha256Hash(fpArray);
            logger.info("hmacdata length:" + hmacData.length);
            byte[] encHmac = encrypter2.encryptUsingSessionKey(skey2, hmacData);
            logger.info("enchmac length:" + encHmac.length);
            logger.info("enchmac64 length:" + encHmac.length);
            String expdate = encrypter2.getCertificateIdentifier();
            logger.info("expdate:" + expdate);

//            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
//            String datetime = sdf.format(new Date());



            transForm.setFingerPrint(new String(Base64Coder.encode(encFP)));
            transForm.setHmac(new String(Base64Coder.encode(encHmac)));
            transForm.setSessionKey(new String(Base64Coder.encode(encSkey)));
            transForm.setPublicKeyExpDate(expdate);
//            transForm.setTransDatetime(datetime);


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }
        return true;
    }
}
