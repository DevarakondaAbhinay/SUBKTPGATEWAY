/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.BCO_Delphix_MappingDao;
import com.subk.dao.BSFLDelphixLoanDAO;
import com.subk.dao.BSFLSubkDao;
import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.util.BSFLConstants;
import com.subk.util.DateTimeUtil;
import com.subk.xml.BSFLXMLResponseGenerator;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import org.apache.log4j.Logger;

/**
 *
 * @author subashkumar.s
 */
public class JLGQueryRequest {

    private Logger log = Logger.getLogger(JLGQueryRequest.class);
    private String rslt;

    public String processRequest(int bcoId, String jlgType, String jlgLoanNum, String lsrId, String comCode, String mainCode, String unitCode, String unitName) {
        BSFLDelphixLoanDAO dao = null;
        BSFLJlgGroupLoanDetails outGroupDetails = new BSFLJlgGroupLoanDetails();

        comCode = BSFLConstants.companyCode;
        mainCode = BSFLConstants.mainCode;
        String serviceType;

        outGroupDetails.setLsrId(lsrId);
        outGroupDetails.setBcoId(bcoId);
        outGroupDetails.setUnitCode(unitCode);
        outGroupDetails.setCompCode(comCode);
        outGroupDetails.setMainCode(mainCode);
        outGroupDetails.setJlgLoan(jlgType);

        if (jlgType != null && jlgType.equalsIgnoreCase("J")) {
            serviceType="JLG Group Fetching";
            outGroupDetails.setServiceType(serviceType);
            outGroupDetails.setJlgGroupNo(jlgLoanNum);
        } else {
            serviceType="JLG Loan Fetching";
            outGroupDetails.setServiceType(serviceType);
            BSFLJlgLoanDetails loanDetails = new BSFLJlgLoanDetails();
            loanDetails.setLoanNumber(jlgLoanNum);
            ArrayList<BSFLJlgLoanDetails> list = new ArrayList<BSFLJlgLoanDetails>();
            list.add(loanDetails);
            outGroupDetails.setLoanDetailsList(list);
        }

        log.info("Input Parameters");
        log.info("COMP_CODE : " + comCode);
        log.info("MAIN_CODE : " + mainCode);
        log.info("LSR Id: " + lsrId);
        log.info("JLG_TYPE : " + jlgType);
        log.info("JLG_LOAN_NUMBER: " + jlgLoanNum);

        String dateTime = DateTimeUtil.getDateTime();
        outGroupDetails.setTransDateTime(dateTime);
        BSFLSubkDao transDao = new BSFLSubkDao();

        try {
            transDao.saveDelphixRecoRequest(outGroupDetails);
            dao = new BSFLDelphixLoanDAO();
            outGroupDetails = dao.callJlgQry(comCode, mainCode, unitCode, jlgType, jlgLoanNum, lsrId);
            int noofCus = 0;
            if (outGroupDetails.getLoanDetailsList() != null) {
                noofCus = outGroupDetails.getLoanDetailsList().size();
            }
            

            outGroupDetails.setLsrId(lsrId);
            outGroupDetails.setBcoId(bcoId);
            outGroupDetails.setUnitCode(unitCode);
            outGroupDetails.setTransDateTime(dateTime);
            outGroupDetails.setServiceType(serviceType);
            outGroupDetails.setJlgLoan(jlgType);
            transDao.saveDelphixRecoResponse(outGroupDetails);
            if (noofCus == 0) {
                String errorMsg = outGroupDetails.getReason();
                log.info("LOAN_NO : " + jlgLoanNum);
                log.info("REASON : " + errorMsg);
                rslt = BSFLXMLResponseGenerator.getResponseXML(errorMsg, BSFLConstants.NO_OS_CODE);
                return rslt;
            }
            log.info("NUMBER OF CUSTOMER : " + noofCus);
            rslt = BSFLXMLResponseGenerator.getRespLoanRecXML(outGroupDetails);
            return rslt;
        } catch (SQLException ex) {
            log.error("Ex1 in processRequest():" + ex.getMessage());
            rslt = BSFLXMLResponseGenerator.getResponseXML(BSFLConstants.SQL_EXCEPTION_MSG, BSFLConstants.SQL_EXCEPTION_CODE);
            return rslt;
        } catch (Exception e) {
            log.error("Ex2 in processRequest():" + e.getMessage());
            rslt = BSFLXMLResponseGenerator.getResponseXML("Unable to process the request", "S5");
            return rslt;
        }


    }
}
