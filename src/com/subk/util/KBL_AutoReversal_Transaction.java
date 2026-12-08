/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.util;

import com.subk.dao.ISO_DetailsStoreDao;
import com.uniphore.log.Log;
import com.uniphore.util.HttpRequestHandler;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class KBL_AutoReversal_Transaction {

    public static HashMap<String, String> processingCodes = new HashMap<String, String>();
    Log log = new Log();
    Logger logger = log.getLogger(KBL_AutoReversal_Transaction.class);
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("archUsername");
    private final String password = rb.getString("archPassword");
    private final String authKey = rb.getString("archAuthKey");

    static {
        processingCodes.put("001", "490000");
        processingCodes.put("002", "010000");
        processingCodes.put("003", "400000");


    }

    public void processReversalRequest(long TransID, String SRCMobile, String DSTMobile, String reqUrl, String transtype, String CAcc, String DAcc, String stan_old, String stan_new, String unique_old, String unique_new, String rrn, String amount, String serviceProvider, String bank_id, String bcoid) {

        String processCode = processingCodes.get(transtype);

        ISO_DetailsStoreDao ids = null;
        try {
            HashMap isoReq = new HashMap();
            isoReq.put("TransNumber", TransID);
            isoReq.put("SRCMobile", SRCMobile);
            isoReq.put("DSTMobile", DSTMobile);
            isoReq.put("Bank_Associated", serviceProvider);
            isoReq.put("UCID", unique_new);
            isoReq.put("ProcessingCode", processCode);
            isoReq.put("STAN", stan_new);
            isoReq.put("Field60Reserved", "FINC");
            isoReq.put("TransAMT", amount);
            isoReq.put("TransTYPE", "001");
            isoReq.put("RRN", rrn);
            isoReq.put("MessageType", "0200");
            isoReq.put("AIIC", "0000000004");
            isoReq.put("CATI_Ser1", "BASXFTR");
            isoReq.put("CATI_Ser2", "1505");
            isoReq.put("CANL_ID", "20");
            isoReq.put("CANL_Mobile", bcoid);
            isoReq.put("CCYCode", "102");
            isoReq.put("CCYCode", "102");
            isoReq.put("PAN", bcoid);
            isoReq.put("BRANCH_ID", "003");
            logger.info("ISO request parameters inserting into DB:" + isoReq);
            ids = new ISO_DetailsStoreDao(isoReq);
            boolean resp = false;
            resp = ids.insertIsoRequest();
            logger.info("ISO_Request parametes insertion result:" + resp);

        } catch (Exception proerr) {
            logger.info("Exception occured while inserting details into ISO_Request" + proerr.getMessage());
        }



        String transAmountP = amount + "00";
        HashMap hmap = new HashMap();
        try {
            String field56 = "1200" + "000000" + stan_old + unique_old.substring(0, 14) + "06627298";
            String url = "flag=5&stn=" + stan_new + "&MMDDhhmmss=" + unique_new.substring(4, 14)
                    + "&hhmmss=" + unique_new.substring(8, 14) + "&MMDD=" + unique_new.substring(4, 8)
                    + "&rrn=" + rrn + "&DAcc="
                    + DAcc + "&CAcc=" + CAcc + "&amt="
                    + transAmountP + "&transtype=" + transtype
                    + "&ser1=BASXFTR&bid=" + bank_id
                    + "&field56=" + field56
                    + "&yyyy=" + unique_new.substring(0, 4)
                    + "&bcoid=" + bcoid
                    + "&username="+username+"&password="+password+"&authkey="+authKey;

            url = reqUrl + url;
            logger.info("Reversal request:" + url);
            HttpRequestHandler hreq = new HttpRequestHandler();
            hmap = hreq.HttpRequestHandle(url, "");
            logger.info("Response for Reversal request:" + hmap);

        } catch (Exception e) {
            logger.error("Exception occured while processing Reversal Req:" + e.getMessage());
        }
        if (hmap != null && hmap.size() > 0) {

            try {
                String ResCode = hmap.get("ResCode").toString();
                String ProcCode = hmap.get("ProcCode").toString();
                String TransAmt = hmap.get("TransAmt").toString();
                String SysTracNum = hmap.get("SysTracNum").toString();
                String AIIC = hmap.get("AIIC").toString();
                String Field54 = hmap.get("Field54").toString();
                String Balance = hmap.get("Balance").toString();
                String field60 = hmap.get("field60").toString();
                String MTI = hmap.get("MTI").toString();

                HashMap isoResp = new HashMap();
                isoResp.put("TransNumber", TransID);
                isoResp.put("SRCMobile", SRCMobile);
                isoResp.put("DSTMobile", DSTMobile);
                isoResp.put("STAN", SysTracNum);
                isoResp.put("ProcessingCode", processCode);
                isoResp.put("Field60Reserved", field60);
                isoResp.put("DateTime", unique_new.substring(0, 14));
                isoResp.put("ResponseCode", ResCode);
                isoResp.put("TransAMT", amount);
                isoResp.put("BALANCE", Balance);
                isoResp.put("MessageType", MTI);
                isoResp.put("AIIC", AIIC);
                isoResp.put("Field54Reserved", Field54);
                isoResp.put("Bank_Associated", serviceProvider);
                isoResp.put("previousFloat", 0);

                isoResp.put("currentFloat", 0);
                isoResp.put("BCOID", bcoid);
                isoResp.put("FloatFlag", "0");
                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();

            } catch (Exception e) {
                e.printStackTrace();
                logger.info("Ex:" + e.getMessage());
            }


        }







    }
}
