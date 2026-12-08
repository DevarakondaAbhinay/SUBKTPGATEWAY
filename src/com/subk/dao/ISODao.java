/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.log.Log;
import java.sql.CallableStatement;
import java.sql.SQLException;
import org.apache.log4j.Logger;

/**
 *
 * @author Murali
 */
public class ISODao extends DatabaseDao {

    Log log = new Log();
    Logger logger;

    public ISODao() {
        logger = log.getLogger(ISODao.class);
    }

    public void saveToISORequest(long stan, String srcMobile, String destMobile, String bcoMobile, String serviceProvider, String ucid) throws SQLException {
        CallableStatement cs = getCallableStatement(" { call ISORequest_WD_Webservice(?,?,?,?,?,?) }");
        cs.setLong(1, stan);
        cs.setString(2, srcMobile);
        logger.info("PRO SRC" + srcMobile);
        cs.setString(3, destMobile);
        logger.info("PRO DST" + destMobile);
        cs.setString(4, bcoMobile);

        //getting from bco form (bank name)
        cs.setString(5, serviceProvider);
        //q.setLong(6,Long.valueOf(unique));
        cs.setString(6, ucid);

        cs.executeUpdate();

    }

    public void saveISORequestReversalData(long transId, String srcMobile, String destMobile, String stan, String processCode, String amount, String transType, String rrn, String serviceProvider, String ucid) throws SQLException {
        CallableStatement cstmt = getCallableStatement("{call ISORequest(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        logger.info("Collable obj:" + cstmt);
        cstmt.setLong(1, transId);
        cstmt.setString(2, srcMobile);
        cstmt.setString(3, destMobile);
        cstmt.setString(4, stan);
        cstmt.setString(5, processCode);
        cstmt.setString(6, "0");
        cstmt.setString(7, amount);
        cstmt.setString(8, transType);
        cstmt.setString(9, rrn);
        cstmt.setString(10, "1420");
        cstmt.setString(11, "Reversal");
        cstmt.setString(12, "0");
        cstmt.setString(13, "0");
        cstmt.setString(14, "0");
        cstmt.setString(15, "0");
        cstmt.setString(16, "0");
        cstmt.setString(17, "0");
        cstmt.setString(18, "0");
        cstmt.setString(19, "0");
        cstmt.setString(20, "0");
        cstmt.setString(21, serviceProvider);
        cstmt.setString(22, "0");
        cstmt.setString(23, ucid);
        cstmt.executeUpdate();
    }

    public void saveISOResponseReversalData(long transId, String srcMobile, String destMobile, String stan, String processingCode, String field60, String responseCode, String transAmount, String balance, String mti, String aiic, String field54, String serviceProvider) throws SQLException {

        CallableStatement cstmt = getCallableStatement("{call ISOResponse(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        System.out.println("Collable obj:" + cstmt);

        cstmt.setLong(1, transId);
        cstmt.setString(2, srcMobile);
        cstmt.setString(3, destMobile);
        cstmt.setString(4, stan);
        cstmt.setString(5, processingCode);
        cstmt.setString(6, field60);
        cstmt.setString(7, responseCode);
        cstmt.setString(8, transAmount);
        cstmt.setString(9, balance);
        cstmt.setString(10, mti);
        cstmt.setString(11, aiic);
        cstmt.setString(12, "Reversal"); //Field 90
        cstmt.setString(13, field54);
        cstmt.setString(14, serviceProvider);
        cstmt.setString(15, "0");
        cstmt.setString(16, "0");
        cstmt.setString(17, "0");
        cstmt.setString(18, "0");
        cstmt.setString(19, "0");
        cstmt.setString(20, "0");
        cstmt.setString(21, "0");

        cstmt.executeUpdate();
    }
}
