/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.RBL_BC_CSR_MappingDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.util.AEPSConstants;
import com.subk.util.DateTimeUtil;
import com.subk.util.HttpsConnection;
import com.subk.util.MyException;
import com.subk.util.RRN_Formation;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.HttpRequestHandler;
import com.uniphore.util.ResourceBundleObject;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class RB_BC_LoginProcessor {

    Logger logger = Logger.getLogger(RB_BC_LoginProcessor.class);
    String reason;
    String freshnessFactor;

    public String getReason() {
        return reason;
    }

    public boolean doLogin(int bcoId) {

        RBL_BC_CSR_MappingDao mappingDao = null;
        String deviceId = null;
        String csrId = null;
        String csrPassword = null;
        String terminalId = null;
        try {

            mappingDao = new RBL_BC_CSR_MappingDao();
            if (!mappingDao.getMappingData(bcoId)) {
                reason = "BC Vs CSR mapping data is not available in server";
                return false;
            }

//            terminalId = String.valueOf(bcoId);
            terminalId = mappingDao.getImei();
            deviceId = mappingDao.getDeviceId();
            csrId = mappingDao.getCsrId();
            csrPassword = mappingDao.getCsrPassword();

            logger.info("terminalId:" + terminalId);
            logger.info("deviceId:" + deviceId);
            logger.info("csrId:" + csrId);

            TransactionDao tDao = null;

            StanDao sDao = null;
            String rrn = null;
            try {
                sDao = new StanDao();
                tDao = new TransactionDao();
                String bankId = tDao.getBankId("RB");
                int stan = sDao.getStan(bankId);
                logger.info("Stan :" + stan);
                rrn = new RRN_Formation().formRRN2(String.valueOf(stan));
                logger.info("RRN :" + rrn);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                reason = e.getMessage();
                return false;
            } finally {
                if (tDao != null) {
                    tDao.closeDBConnections();
                }
                if (sDao != null) {
                    sDao.closeDBConnections();
                }
            }


            String xmlRequest = formXmlRequest(terminalId, csrId, csrPassword, deviceId, rrn);
            logger.info("Login Request:" + xmlRequest);

            ResourceBundle rb = ResourceBundleObject.getInstance();
            String serverUrl = rb.getString("SubK_DEMO_IP");
            serverUrl =  serverUrl + AEPSConstants.RB_AEPS_DEMO_URL;//Changed "http://" + serverUrl to serverUrl
            logger.info("URL:" + serverUrl);
            HashMap<String, String> response = new HashMap<>();

            if (serverUrl.contains("http:")) {
                logger.info("http Request");
                HttpRequestHandler httpRequest = new HttpRequestHandler();
                response = httpRequest.httpRequestHandler(serverUrl, xmlRequest);
            } else if (serverUrl.contains("https:")) {
                logger.info("https Request");
                HttpsConnection httpsRequest = new HttpsConnection();
                response = httpsRequest.httpsRequestHandler(serverUrl, xmlRequest);
            }



//            HttpRequestHandler httpRequest = new HttpRequestHandler();
//            HashMap<String, String> response = httpRequest.httpRequestHandler(serverUrl, xmlRequest);
            logger.info("Server Response:" + response);
            String respCode = response.get(AEPSConstants.RESPCODE);
            if (respCode == null || !respCode.equalsIgnoreCase("00")) {
                reason = response.get(AEPSConstants.EXTDATA);
                logger.info("Login failed. Reason:" + reason);
                return false;
            }

            freshnessFactor = response.get(AEPSConstants.FRESHNESSFACTOR);
            boolean flag = mappingDao.updateFreshnessFactor(bcoId, freshnessFactor);
            if (!flag) {
                reason = mappingDao.getReason();
                return false;
            }
            return true;

        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            return false;
        } finally {
            if (mappingDao != null) {
                mappingDao.closeDBConnections();
            }
        }


    }

    public String getFreshnessFactor() {
        return freshnessFactor;
    }

    private String formXmlRequest(String terminalId, String csrId, String csrPassword, String deviceId, String rrn) {
        String xml = "<CsrLogin>";
        xml += "<" + AEPSConstants.TERMINALID + ">" + Base64Coder.encodeString(terminalId) + "</" + AEPSConstants.TERMINALID + ">";
        xml += "<" + AEPSConstants.CSRID + ">" + Base64Coder.encodeString(csrId) + "</" + AEPSConstants.CSRID + ">";
        xml += "<" + AEPSConstants.CSRPASSWORD + ">" + Base64Coder.encodeString(csrPassword) + "</" + AEPSConstants.CSRPASSWORD + ">";
        xml += "<" + AEPSConstants.DEVICEID + ">" + Base64Coder.encodeString(deviceId) + "</" + AEPSConstants.DEVICEID + ">";
        xml += "<" + AEPSConstants.PROCCODE + ">" + Base64Coder.encodeString("BCLOGIN") + "</" + AEPSConstants.PROCCODE + ">";
        xml += "<" + AEPSConstants.TRANSDATETIME + ">" + Base64Coder.encodeString(DateTimeUtil.getDateTime()) + "</" + AEPSConstants.TRANSDATETIME + ">";
        xml += "<" + AEPSConstants.RRN + ">" + Base64Coder.encodeString(rrn) + "</" + AEPSConstants.RRN + ">";


        xml += "</CsrLogin>";
        return xml;
    }
}
