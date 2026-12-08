/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.core.JLGQueryRequest;
import com.subk.dao.BCO_Delphix_MappingDao;
import com.subk.dao.BSFLDelphixLoanDAO;
import com.subk.dao.TransactionDao;
import com.subk.util.BSFLConstants;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.subk.xml.BSFLXMLResponseGenerator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import java.io.PrintWriter;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna-IT
 */
public class BSFLJLGLoanDetailsAction extends org.apache.struts.action.Action {

    private Logger logger = new Log().getLogger(BSFLJLGLoanDetailsAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {


        logger.info("***************JLG Query Request Start*****************");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = null;
        HashMap<String, String> inputData = null;

        String jlgType = null;
        String loanNum = null;
        String bcoMobile = null;
        String bcoPin = null;
        String result = "";

        String comCode = null;
        String mainCode = null;
        String unitCode = null;
        String unitName = null;
        String lsrId = null;

        try {
            out = response.getWriter();
            ParseInputStream parser = new ParseInputStream();
            try {
                inputData = parser.parseByDom(request.getInputStream());
//                logger.info("Parsing completed." + inputData);
            } catch (Exception ex) {
                logger.error("Error while parsing" + ex.getMessage());
                result = BSFLXMLResponseGenerator.getResponseXML( ex.getMessage(), BSFLConstants.PARSER_ERR);
                out.write(result);
                out.flush();
                return mapping.findForward("");
            }

            try {
                bcoMobile = Base64Coder.decodeString(inputData.get(BSFLConstants.BCOMOBILE));
                logger.info("bcoMobile:" + bcoMobile);
                bcoPin = Base64Coder.decodeString(inputData.get(BSFLConstants.BCOPIN));
                System.out.println("bcoPin:" + bcoPin);
                jlgType = Base64Coder.decodeString(inputData.get(BSFLConstants.LoanType));
                logger.info("jlgType:" + jlgType);
                
                if(jlgType!=null && jlgType.equalsIgnoreCase("L")){
                loanNum = Base64Coder.decodeString(inputData.get(BSFLConstants.LoanNumber));
                }else
                 loanNum= Base64Coder.decodeString(inputData.get(BSFLConstants.JlgGroupNumber));
                
                
                logger.info("LoanNum:" + loanNum);
            } catch (Exception e) {
                logger.error("Error while parsing" + e.getMessage());
                result = BSFLXMLResponseGenerator.getResponseXML("Invalid input data", "S5");
                out.write(result);
                out.flush();
                return mapping.findForward("");
            }
            
            
            
            
            TransactionValidator tvalidator = new TransactionValidator();
            if (!tvalidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                logger.info("Bco profile validation failed" + tvalidator.getReason());
                result = BSFLXMLResponseGenerator.getResponseXML(tvalidator.getReason(), "S5");
                out.write(result);
                return mapping.findForward("");
            }
            TransactionDao tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);
            
            
            BCO_Delphix_MappingDao mappingDao = new BCO_Delphix_MappingDao(bcoId);
            if (!mappingDao.isBCOMapped()) {
                result = BSFLXMLResponseGenerator.getResponseXML("BCO not mapped to LSR", "S5");
                out.write(result);
                return mapping.findForward("");
            }
            lsrId = mappingDao.getLsrID();
            unitCode = mappingDao.getUnitCode();
//            unitName=mappingDao.getUnitCode();
            lsrId = lsrId.toUpperCase();


            JLGQueryRequest jlgDetails = new JLGQueryRequest();
            result = jlgDetails.processRequest(bcoId, jlgType, loanNum, lsrId, comCode, mainCode, unitCode, unitName);
            out.print(result);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex in execute():" + e.getMessage());
            result = BSFLXMLResponseGenerator.getResponseXML("Unable to process request", "S5");
            out.write(result);
            out.flush();
            return mapping.findForward("");

        } finally {
            logger.info("Final Result:" + result);
            logger.info("-------- END ---------------");
        }


    }
}
