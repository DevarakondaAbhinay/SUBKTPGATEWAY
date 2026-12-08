/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.BSFLDelphixLoanDAO;
import com.subk.dao.BSFLSubkDao;
import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.util.BSFLConstants;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.validator.BSFLJLGValidator;
import com.subk.xml.BSFLXMLResponseGenerator;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import org.apache.log4j.Logger;

/**
 *
 * @author subashkumar.s
 */
public class JLGRecoveryRequest {

    private Logger log = Logger.getLogger(JLGRecoveryRequest.class);

    public String processRequest(BSFLJlgGroupLoanDetails groupDetails) {
        BSFLDelphixLoanDAO dao = null;
        String transStatus = "Inprocess";
        String remarks = "";
        int bcoId = groupDetails.getBcoId();
        double totAmount = Double.valueOf(groupDetails.getTotColAmount());
        String jlgGroupNo = groupDetails.getJlgGroupNo();
        String lsrId = groupDetails.getLsrId();
        String unitCode = groupDetails.getUnitCode();
        String unitName = groupDetails.getUnitName();
        String jlgLoan = null;
        String transType = null;

        HashMap<String, String> transInsFloatUPd = null;
        String status = "";
        String reason = "";
        String result = "";
        String comCode = groupDetails.getCompCode();
        String mainCode = groupDetails.getMainCode();
        jlgLoan = groupDetails.getJlgLoan();
        String loanNo = "";
        long transID = 0;
        boolean rsltFlag = false;
        String serviceType;
        try {
            if (jlgLoan.equalsIgnoreCase("J")) {
                transType = BSFLConstants.JlgType;
                loanNo = groupDetails.getJlgGroupNo();
                serviceType="JLG Group recovery";
                groupDetails.setServiceType(serviceType);
            } else {
                transType = BSFLConstants.IndType;
                serviceType="JLG Loan recovery";
                groupDetails.setServiceType(serviceType);
                BSFLJlgLoanDetails details = (BSFLJlgLoanDetails) groupDetails.getLoanDetailsList().get(0);
                loanNo = details.getLoanNumber();
            }


            String ucid = DateTimeUtil.getDateTimeMillisec();
            log.info(ucid);
            String transactionDatetime = DateTimeUtil.getDateTime();
            log.info("TransDatetime:" + transactionDatetime);
            groupDetails.setTransDateTime(transactionDatetime);

            BSFLSubkDao transDao = new BSFLSubkDao();
            try {
                rsltFlag = transDao.saveJLGRecoRequest(groupDetails);
                log.info("Saving Recovery Mobile Request details Status:" + rsltFlag);
                if (!rsltFlag) {
                    result = BSFLXMLResponseGenerator.getResponseXML("Unable to save Mobile request details", "S5");
                    return result;
                }

                transID = transDao.insertTxnDetails("0", String.valueOf(bcoId), ucid, (float) totAmount, transType, loanNo, "SUBK", transStatus, "GPRS", "", remarks);
                log.info("transID:" + transID);
                if (transID == 0) {
                    log.info("Inserting Transaction details failed:" + transDao.getReason());
                    reason = transDao.getReason();
                    result = BSFLXMLResponseGenerator.getResponseXML(reason, "S5");
                    return result;
                }
                groupDetails.setTransId(transID + "");

                rsltFlag = transDao.saveDelphixRecoRequest(groupDetails);
                log.info("saving Delphix request details status:" + rsltFlag);
                if (!rsltFlag) {
                    result = BSFLXMLResponseGenerator.getResponseXML("Unable to save Delphix request details", "S5");
                    return result;
                }

                dao = new BSFLDelphixLoanDAO();
                groupDetails = dao.callJlgRecovery(comCode, mainCode, unitCode, transID + "", groupDetails);
                reason = groupDetails.getReason();
                status = groupDetails.getStatus();
                log.info("status:" + status);
                log.info("reason:" + reason);

                groupDetails.setUnitName(unitName);
                groupDetails.setUnitCode(unitCode);
                groupDetails.setTransId(transID + "");
                 groupDetails.setServiceType(serviceType);

                boolean reslt = dao.mobileNosUpdation(comCode, mainCode, unitCode, groupDetails);
                log.info("Mobile Nos Updation staus:" + reslt);
            } catch (SQLException ex) {
                log.error("Ex1 in processRequest():" + ex.getMessage());
                result = BSFLXMLResponseGenerator.getResponseXML(BSFLConstants.SQL_EXCEPTION_MSG, BSFLConstants.SQL_EXCEPTION_CODE);
                return result;
            } catch (Exception ex) {
                log.error("Ex while calling Delphix procedure:" + ex.getMessage());
                result = BSFLXMLResponseGenerator.getResponseXML(ex.getMessage(), BSFLConstants.SQL_EXCEPTION_CODE);
                remarks = "Delphix DB error";
                transDao.updateTransactionStatus(transID, "Fail", remarks);

                return result;
            }
            transDao.saveDelphixRecoResponse(groupDetails);
            if (status == null) {
                log.info("Transaction Failed in Delphix");
                transDao.updateTransactionStatus(transID, "Fail", "Invalid response from Delphix");
                groupDetails.setStatus("S5");
                groupDetails.setReason("Invalid response from Delphix");
            } else if (status.equalsIgnoreCase("00")) {
                log.info("JLG Recovery Success");

                groupDetails.setStatus("00");
                groupDetails.setReason("SUCCESS");
                transDao.updateTransactionStatus(transID, "SUCCESS", "");
                rsltFlag = transDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, (float) totAmount, transID, "");
                if (!rsltFlag) {
                    transDao.updateTransactionStatus(transID, "SUCCESS", "Float not effected");
                }

            } else {
                log.info("Transaction Failed in Delphix");
                transDao.updateTransactionStatus(transID, "Fail", reason);
            }
            rsltFlag = transDao.saveJLGRecoResponse(groupDetails);
            log.info("JLG reco response save status:" + rsltFlag);
            result = BSFLXMLResponseGenerator.getRespLoanRecXML(groupDetails);
            return result;
        } catch (Exception e) {
            log.error("Ex in processRequest():" + e.getMessage());
            result = BSFLXMLResponseGenerator.getResponseXML("Unable to process Transaction", "S5");
            return result;
        }




    }
}
