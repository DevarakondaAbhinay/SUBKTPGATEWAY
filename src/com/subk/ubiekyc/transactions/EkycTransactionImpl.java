package com.subk.ubiekyc.transactions;

import com.subk.ubiekyc.dao.EkycDao;
import com.subk.ubiekyc.model.Ekyc_Request;
import com.subk.ubiekyc.network.HttpRequestHandler;
import com.subk.ubiekyc.network.HttpsRequest;
import com.subk.util.RRN_Formation;
import java.util.logging.Level;
import org.apache.log4j.Logger;

/**
 *
 * @author subashkumar.s
 */
public class EkycTransactionImpl implements EkycTransaction{
    Logger log = Logger.getLogger(EkycTransactionImpl.class);
    private EkycDao stanDao = new EkycDao();
    private RRN_Formation rrnFormation = new RRN_Formation();
    @Override
    public int getStan(String bankId){
        return EkycDao.getStan(bankId);
    }
    @Override
    public String generateRRN(int stan){
        return rrnFormation.formRRN2(String.valueOf(stan));
    }
    @Override
    public String getTerminalId(String bcoId){
        return stanDao.getTerminalId(bcoId);
    }
    @Override
    public String getBankAssociated(String bcoId){
        return stanDao.getBankAssociated(bcoId);
    }

    @Override
    public String sendServerRequest(String url,String jsonData) {
        String resp = null;
        try {
            log.info("serverUrl:" + url);
            log.info("serverRequest:" + jsonData);
            HttpsRequest httpsRequest = new HttpsRequest();
            resp = httpsRequest.callhttps(url, jsonData);
            log.info("Server Response:" + resp);
            return resp;
        } catch (Exception e) {
            log.error("Exception:" + e.getMessage());
            return resp;
        }
    }

    @Override
    public Long saveOrupdateReq_Resp(Object req) {
        Long userrefNumber = 0l;
        try {
            userrefNumber =  stanDao.saveOrUpdateObject(req);
        } catch (Exception ex) {
             log.error("Exception:" + ex.getMessage());
        }
        return userrefNumber;
    }
}
