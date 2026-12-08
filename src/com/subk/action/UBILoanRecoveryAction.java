/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.dao.UBILoanRecoveryDao;
import com.subk.form.UBILoanRecoveryForm;
import com.subk.form.UBILoanRecoveryMasterForm;
import com.subk.form.UBILoanRecoveryTxnForm;
import com.subk.jaxb.JAXBUtil;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.subk.validator.UBILoanRecoveryTxnValidator;
import com.subk.util.TransactionProcessor;
import com.subk.util.UBILoanRecoveryTransactionProcessor;
import com.subk.xml.UBILoanRecoveryXMLReader;
import com.subk.xml.UBILoanRecoveryXMlResponse;
import com.subk.xml.XMLGenerate;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOFloatForm;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author Ramakrishna
 */
public class UBILoanRecoveryAction extends DispatchAction {

    public ActionForward getRecoveryData(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        Logger logger = Logger.getLogger(UBILoanRecoveryAction.class);
        logger.info(" ########## Get UBI loan Recovery data  #########  ");
        PrintWriter out = null;
        String finalResp = "";
        XMLGenerate xmlGenerate = new XMLGenerate("LoanRecovery");
        String bcoId = null;
        String recoveryId = null;
        String recoveryType = null;
        UBILoanRecoveryDao recoveryDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                if (map.get("BcoId") != null) {
                    bcoId = Base64Coder.decodeString(map.get("BcoId"));
                }
                if (map.get("RecoveryId") != null) {
                    recoveryId = Base64Coder.decodeString(map.get("RecoveryId"));
                }
                if (map.get("RecoveryType") != null) {
                    recoveryType = Base64Coder.decodeString(map.get("RecoveryType"));
                }

                logger.info("BcoId:" + bcoId);
                logger.info("RecoveryId:" + recoveryId);
//                logger.info("RecoveryType:" + recoveryIdType);
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGenerate.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            if (recoveryType == null || (!recoveryType.equalsIgnoreCase("G") && !recoveryType.equalsIgnoreCase("I"))) {
                logger.info("Invalid recovery type");
                finalResp = xmlGenerate.response("S5", "Invalid recovery type");
                out.print(finalResp);
                return mapping.findForward("");
            }

            recoveryDao = new UBILoanRecoveryDao();
            String date = DateTimeUtil.getDateTime().substring(0, 8);
            UBILoanRecoveryMasterForm recoveryData = recoveryDao.getMappedLoansData(Integer.valueOf(bcoId), recoveryId, recoveryType, date);
            if (recoveryData == null || recoveryData.getLoandata().isEmpty()) {
                finalResp = xmlGenerate.response("S5", "No records found");
                out.print(finalResp);
                return mapping.findForward("");
            }

            recoveryData.setStatus("00");
            recoveryData.setReason("Success");

            finalResp = new JAXBUtil().convertObjectToXml(recoveryData, UBILoanRecoveryMasterForm.class);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
        } finally {

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        return mapping.findForward("");
    }

    public ActionForward doRecoveryTransaction(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        Logger logger = Logger.getLogger(UBILoanRecoveryAction.class);
        logger.info(" ########## UBI Loan Recovery txn  #########  ");
        PrintWriter out = null;
        String finalResp = "";
        XMLGenerate xmlGenerate = new XMLGenerate("LoanRecovery");
        String recoveryId = null;
//        String recoveryIdType = null;
        UBILoanRecoveryDao recoveryDao = null;
        UBILoanRecoveryTxnForm transactionForm = null;
        HibernateDAO hDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
//                BufferedReader br = new BufferedReader(new InputStreamReader(is));
//                String line = null;
//                String requestData = "";
//                while ((line = br.readLine()) != null) {
//                    requestData += line;
//                }
//                logger.info("Request data:" + requestData);
//                transactionForm = (UBILoanRecoveryTxnForm) new JAXBUtil().convertXmlToObject(requestData, UBILoanRecoveryTxnForm.class);
                transactionForm = UBILoanRecoveryXMLReader.readInput(is);

            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGenerate.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }

            String channel = transactionForm.getChannel();
            logger.info("Channel:" + channel);
            System.out.println("@@@@@@@@TransAmount:" + transactionForm.getLoanRecoveryTxnList().get(0).getTransAmount());
            if (channel == null || channel.equalsIgnoreCase("web")) {
                logger.info("CSC login done");
//                CSCProfileDao loginDao = new CSCProfileDao(transactionForm.getUserId(), transactionForm.getPassword());
//                if (!loginDao.isUserExist()) {
//                    logger.info("User not found");
//                    finalResp = xmlGenerate.response("S5", "Invalid User");
//                    out.print(finalResp);
//                    return mapping.findForward("");
//                }
//                if (!loginDao.isActive()) {
//                    logger.info("User is Inactive");
//                    finalResp = xmlGenerate.response("S5", "User is Inactive");
//                    out.print(finalResp);
//                    return mapping.findForward("");
//                }
            } else {
                TransactionValidator tValidator = new TransactionValidator();
                if (tValidator.isValidBcoProfile(transactionForm.getBcoMobile(), transactionForm.getBcoPin())) {
                    finalResp = xmlGenerate.response("S5", tValidator.getReason());
                    out.print(finalResp);
                    return mapping.findForward("");
                }
            }

            recoveryDao = new UBILoanRecoveryDao();
            int bcoId = recoveryDao.getBcoId(transactionForm.getBcoMobile());
            logger.info("BCOId:" + bcoId);
            if (bcoId == 0) {
                finalResp = xmlGenerate.response("S5", "Invalid BCSA/CSR");
                out.print(finalResp);
                return mapping.findForward("");
            }

            transactionForm.setBcoId(bcoId);

            UBILoanRecoveryTxnValidator txnValidator = new UBILoanRecoveryTxnValidator(transactionForm);
            if (!txnValidator.isValid()) {
                finalResp = xmlGenerate.response("S5", txnValidator.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            /*          long transId = recoveryDao.saveTransaction(transactionForm);
             logger.info("TransId:" + transId);
             if (transId == 0) {
             finalResp = xmlGenerate.response("S5", recoveryDao.getReason());
             out.print(finalResp);
             return mapping.findForward("");
             }
             transactionForm.setTransId(String.valueOf(transId));
             boolean flag = recoveryDao.saveLoanRecoverySummary(transactionForm);
             if (!flag) {
             recoveryDao.updateTransactionStatus(transId, "Fail", recoveryDao.getReason());
             finalResp = xmlGenerate.response("S5", recoveryDao.getReason());
             out.print(finalResp);
             return mapping.findForward("");
             }

             flag = recoveryDao.updateBcoFloat(transactionForm.getBcoId(), Constants.DEC_FLOAT_FLAG, Float.valueOf(transactionForm.getTotalTransAmount()), "NO", transId, "", "", "", "", "");

             if (!flag) {
             recoveryDao.updateBcoFloat(transactionForm.getBcoId(), Constants.DEC_FLOAT_FLAG, Float.valueOf(transactionForm.getTotalTransAmount()), "NO", transId, "", "", "", "", "");
             }

             if (!flag) {
             recoveryDao.updateTransactionStatus(transId, "Fail", recoveryDao.getReason());
             recoveryDao.updateRecoverySummary(transId, "Fail", recoveryDao.getReason());
             }
             */

            String bcoName = recoveryDao.getBCOName(transactionForm.getBcoMobile());
            TransactionProcessor transProcessor = null;
            int successCount = 0;
            int failCount = 0;
            double transAmount = 0;

            for (UBILoanRecoveryForm loanForm : transactionForm.getLoanRecoveryTxnList()) {
                String status = loanForm.getStatus();
                if (status == null || status.equalsIgnoreCase("00")) {
                    loanForm.setBcoID(String.valueOf(bcoId));
                    loanForm.setBcoName(bcoName);
                    loanForm.setChannel(channel);
                    loanForm.setBcoMobile(transactionForm.getBcoMobile());
                    transProcessor = new UBILoanRecoveryTransactionProcessor(loanForm);

                }
                if (loanForm.getStatus() != null && loanForm.getStatus().endsWith("00")) {
                    successCount++;
                    transAmount += Double.valueOf(loanForm.getTransAMT());
                } else {
                    failCount++;
                }
                logger.info("Transaction Status for " + loanForm.getLoanAcNo() + ":" + loanForm.getStatus());
                logger.info("Transaction Reason for " + loanForm.getLoanAcNo() + ":" + loanForm.getReason());
            }

            float bcoFloat = 0;
            try {
                 hDao = new HibernateDAO();
               BCOFloatForm bcoFloatForm = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(bcoId));
                bcoFloat = bcoFloatForm.getCurrentFloatAmount();
            } catch (Exception e) {
                logger.error("Ex:" + MyException.getExceptionLog(e));
            }
            DecimalFormat df = new DecimalFormat(".##");
            
            transactionForm.setBcoFloat(df.format(bcoFloat));
            transactionForm.setSuccessTxnsCount(successCount);
            transactionForm.setFailTxnsCount(failCount);
            
            transactionForm.setTotalTransAmount(df.format(transAmount));
            transactionForm.setStatus("00");
            transactionForm.setReason("Success");
            finalResp = new UBILoanRecoveryXMlResponse().formXmlResponse(transactionForm);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
        } finally {

            if (recoveryDao != null) {
                recoveryDao.closeDBConnections();
            }
            if (hDao != null) {
                hDao.closeDBConnections();
            }
            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        return mapping.findForward("");
    }

    public ActionForward getTransactionReport(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        Logger logger = Logger.getLogger(UBILoanRecoveryAction.class);
        logger.info(" ########## Get UBI Recovery txn report  #########  ");
        PrintWriter out = null;
        String finalResp = "";
        XMLGenerate xmlGenerate = new XMLGenerate("LoanRecovery");
        String bcoId = null;
        String transDate = null;
        UBILoanRecoveryDao recoveryDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                HashMap<String, String> map = new ParseInputStream().parseByDom(is);
                logger.debug("map:" + map);
                if (map.get("BcoId") != null) {
                    bcoId = Base64Coder.decodeString(map.get("BcoId"));
                }
                logger.info("BcoId:" + bcoId);
                if (map.get("TransDate") != null) {
                    transDate = Base64Coder.decodeString(map.get("TransDate"));
                }
                logger.info("TransDate:" + transDate);
            } catch (Exception e) {
                logger.error("Error:" + MyException.getExceptionLog(e));
                finalResp = xmlGenerate.response("S5", "Unable to parse request");
                out.print(finalResp);
                return mapping.findForward("");
            }
            recoveryDao = new UBILoanRecoveryDao();
            UBILoanRecoveryTxnForm transactionForm = recoveryDao.getTransactionReport(Integer.valueOf(bcoId), transDate);

            if (transactionForm == null || transactionForm.getLoanRecoveryTxnList().isEmpty()) {
                finalResp = xmlGenerate.response("S5", recoveryDao.getReason());
                out.print(finalResp);
                return mapping.findForward("");
            }
            transactionForm.setStatus("00");
            transactionForm.setReason("Success");
            finalResp = new UBILoanRecoveryXMlResponse().formXmlResponse(transactionForm);
            out.print(finalResp);
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Error:" + MyException.getExceptionLog(e));
        } finally {

            logger.info("Final response:" + finalResp);
            logger.info("--------- END -----------");
        }
        return mapping.findForward("");
    }
}
