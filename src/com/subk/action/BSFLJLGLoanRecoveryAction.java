/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.TPStatic.StaticClass;
import com.subk.core.JLGRecoveryRequest;
import com.subk.dao.BCO_Delphix_MappingDao;
import com.subk.dao.TransactionDao;
import com.subk.form.BSFLJlgGroupLoanDetails;
import com.subk.form.BSFLJlgLoanDetails;
import com.subk.util.BSFLConstants;
import com.subk.util.Constants;
import com.subk.validator.BSFLJLGValidator;
import com.subk.validator.TransactionValidator;
import com.subk.xml.BSFLXMLResponseGenerator;
import com.subk.xml.BSFL_XMLReader;
import com.uniphore.log.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna-IT
 */
public class BSFLJLGLoanRecoveryAction extends org.apache.struts.action.Action {

    private Logger logger = new Log().getLogger(BSFLJLGLoanRecoveryAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {


        logger.info("***************JLG Query Request Start*****************");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = null;
        BSFLJlgGroupLoanDetails groupDetails = null;
        String bcoMobile = null;
        String bcoPin = null;

        Double totAmount = 0.00;
        String loanNumber = "";
        String lsrId = null;
        String unitCode = null;
        String unitName = null;
        String jlgLoan = null;
        String transType = null;
        String mobTransId = null;
        String mobTransDateTime = null;
        String status = null;
        String reason = null;
        BSFLJLGValidator vln = new BSFLJLGValidator();
        String result = "";


        try {
            out = response.getWriter();

            try {
                groupDetails = BSFL_XMLReader.readInput(request.getInputStream());
                logger.info("Parsing completed.");
            } catch (Exception ex) {
                logger.error("Error while parsing" + ex.getMessage());
                result = BSFLXMLResponseGenerator.getResponseXML( ex.getMessage(), BSFLConstants.PARSER_ERR);
                out.write(result);
                out.flush();
                return mapping.findForward("");
            }

            
            if(!vln.isValidRequest(groupDetails)){
                result = BSFLXMLResponseGenerator.getResponseXML( "Invalid input data","S5");
                out.write(result);
                out.flush();
                return mapping.findForward("");
            }
            
            bcoMobile = groupDetails.getBcoMobile();
            bcoPin = groupDetails.getBcoPin();

            TransactionValidator tvalidator = new TransactionValidator();
            if (!tvalidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info("Bco profile validation failed" + tvalidator.getReason());
                result = BSFLXMLResponseGenerator.getResponseXML( tvalidator.getReason(), "S5");
                out.write(result);
                return mapping.findForward("");
            }

            
            

            TransactionDao tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);
            groupDetails.setBcoId(bcoId);

            BCO_Delphix_MappingDao mappingDao = new BCO_Delphix_MappingDao(bcoId);
            if (!mappingDao.isBCOMapped()) {
                result = BSFLXMLResponseGenerator.getResponseXML("BCO not mapped to LSR", "S5");
                out.write(result);
                return mapping.findForward("");
            }
            lsrId = mappingDao.getLsrID();
            unitCode = mappingDao.getUnitCode();
            unitName=mappingDao.getUnitName();
            lsrId = lsrId.toUpperCase();
            groupDetails.setLsrId(lsrId);
            groupDetails.setUnitCode(unitCode);
            groupDetails.setUnitName(unitName);

            String comCode =BSFLConstants.companyCode;
            String mainCode = BSFLConstants.mainCode;
            groupDetails.setCompCode(comCode);
            groupDetails.setMainCode(mainCode);


            String jlgGroupNo = groupDetails.getJlgGroupNo();
//            mobTransId = groupDetails.getMobTransId();
//            mobTransDateTime = groupDetails.getMobTransDateTime();
            lsrId = lsrId.toUpperCase();
            jlgLoan = groupDetails.getJlgLoan();
            logger.info("Input Parameters");
            logger.info("COMP_CODE : " + comCode);
            logger.info("MAIN_CODE : " + mainCode);
            logger.info("LSR Id: " + lsrId);
//            logger.info("MOB TRANS ID: " + mobTransId);
//            logger.info("MOB TRANS DATE TIME : " + mobTransDateTime);
            logger.info("JLG TYPE : " + jlgLoan);
            logger.info("JLG GROUP NO : " + jlgGroupNo);

            ArrayList<BSFLJlgLoanDetails> list = groupDetails.getLoanDetailsList();
            logger.info("TOTAL NO OF CUST : " + list.size());
            for (int i = 0; i < list.size(); i++) {
                BSFLJlgLoanDetails details = list.get(i);
                if (jlgLoan.equalsIgnoreCase("L")) {
                    loanNumber = vln.validateLoanNo(details.getLoanNumber());
                    logger.info("LOAN NUMBER : " + loanNumber);
                }
                totAmount += Double.valueOf(details.getCollectedAmount());
            }
            logger.info("TOTAL AMOUNT : " + totAmount);

            groupDetails.setTotColAmount(totAmount + "");


            BSFLJLGValidator inputValidator = new BSFLJLGValidator();
            if (!inputValidator.isValidRequest(groupDetails)) {
                result = BSFLXMLResponseGenerator.getResponseXML(BSFLConstants.INVALID_INPUT_MSG, BSFLConstants.INVALID_INPUT_CODE);
                out.write(result);
                out.flush();
                return mapping.findForward("");
            }


            double tAmount = totAmount;
            if (!tvalidator.isBcoHaveValidFloat(bcoId, (float) tAmount, Constants.DEC_FLOAT_FLAG)) {
                result = BSFLXMLResponseGenerator.getResponseXML(tvalidator.getReason(), "S5");
                out.write(result);
                return mapping.findForward("");
            }


            logger.info("Sessions in static:" + StaticClass.UIDMAP);
            if (StaticClass.UIDMAP.put(loanNumber, Thread.currentThread()) != null) {
                logger.info("Duplicate request");
                Thread.sleep(30000);
                StaticClass.UIDMAP.remove(loanNumber);
                result = BSFLXMLResponseGenerator.getResponseXML("Transaction is in process", "S5");
                out.write(result);
                return mapping.findForward("");
            }

            JLGRecoveryRequest recReq = new JLGRecoveryRequest();
            result = recReq.processRequest(groupDetails);
            logger.info("Result:"+result);
            out.print(result);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex in execute():" + e.getMessage());
            result = BSFLXMLResponseGenerator.getResponseXML("Unable to process request", "S5");
            out.write(result);
            out.flush();
            return mapping.findForward("");

        } finally {
            try {
                logger.info("Sessions in static before close:" + StaticClass.UIDMAP);
                StaticClass.UIDMAP.remove(loanNumber);
                logger.info("Sessions in static after close:" + StaticClass.UIDMAP);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }
            logger.info("Final Result:" + result);
            logger.info("-------- END ---------------");
        }

    }
}
