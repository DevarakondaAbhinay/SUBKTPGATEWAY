/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.util.ParseInputStream;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.KBTopTenTransactionsForm;
import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.log.Log;
import com.uniphore.util.TripleDES;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author suresh
 */
public class Transaction_History_Action extends DispatchAction {

    /* forward name="success" path="" */
    private static final String RESPONSE = "response";
    Log log = new Log();
    Logger logger = null;
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String key = rb.getString("tripleDESKey");

    public ActionForward getTopTransactions(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(Transaction_History_Action.class);
        logger.info("##############--getTopTransactions --##############");
        String status = "";
        String reason = "";
        String bcoMobile = "0";
        String bcoPin = "";
        PrintWriter out = null;
        String result = "";
        String frmDate = "";
        String toDate = "";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

        TripleDES tres = new TripleDES(key);
        TransactionValidator transactionValidator = null;
        HibernateDAO hDao = null;
        TransactionDao tDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                bcoMobile = (String) hm.get("BCO_MOBILE");
                bcoPin = (String) hm.get("BCO_PIN");
                frmDate = (String) hm.get("FROM_DATE");
                toDate = (String) hm.get("TO_DATE");
                bcoMobile = tres.decrypt(bcoMobile);
                bcoPin = tres.decrypt(bcoPin);
                if(frmDate!=null && toDate!=null){
                frmDate = tres.decrypt(frmDate);
                toDate = tres.decrypt(toDate);
                logger.info("bcoMobile:" + bcoMobile);
                System.out.println("bcoPin:" + bcoPin);
                Date frmdate = sdf.parse(frmDate);
                Date todate = sdf.parse(toDate);

                int diffInDays = (int) ((todate.getTime() - frmdate.getTime()) / (1000 * 60 * 60 * 24));
                logger.info("diff is" + diffInDays);
                if (diffInDays > 3) {
                    status = "S5";
                    reason = "Difference between dates cannot be greater than 3";
                    result = formResponse(status, reason);
                    out.print(result);
                    return mapping.findForward("");
                }
                }

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                status = "S5";
                reason = transactionValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            hDao = new HibernateDAO();
            tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);
            if(frmDate!=null && toDate!=null){
            List<TransactionDetailsForm> forms = (List<TransactionDetailsForm>) hDao.getTopTransaction(TransactionDetailsForm.class, bcoId, frmDate, toDate);
            if (forms == null || forms.isEmpty()) {
                status = "S5";
                reason = "Transactions Data not found";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
             result = formTransactionsData(forms);
            }else{
            
             List<TransactionDetailsForm> forms = (List<TransactionDetailsForm>) hDao.getTopTransactionMitraPortal(TransactionDetailsForm.class, bcoId);
            if (forms == null || forms.isEmpty()) {
                status = "S5";
                reason = "Transactions Data not found";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
             result = formTransactionsData(forms);
            }
           
            out.println(result);
            return mapping.findForward("");
        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }

    public ActionForward getCurrentFloat(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(Transaction_History_Action.class);
        logger.info("##############--getCurrentFloat --##############");
        TripleDES tres = new TripleDES(key);
        String status = "";

        String reason = "";
        String bcoMobile = "0";
        String bcoPin = "";
        PrintWriter out = null;
        String result = "";
        TransactionValidator transactionValidator = null;
        HibernateDAO hDao = null;
        TransactionDao tDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                bcoMobile = (String) hm.get("BCO_MOBILE");
                bcoPin = (String) hm.get("BCO_PIN");
                bcoMobile = tres.decrypt(bcoMobile);
                bcoPin = tres.decrypt(bcoPin);
                logger.info("bcoMobile:" + bcoMobile);
                System.out.println("bcoPin:" + bcoPin);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                status = "S5";
                reason = transactionValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            hDao = new HibernateDAO();
            tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);
            logger.info("Bco Id is " + bcoId);

            try {

                BCOFloatForm BcoFloat = new BCOFloatForm();

                BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(bcoId));

                float currentFloat = BcoFloat.getCurrentFloatAmount();
                logger.info("BCO ID currentFloat" + currentFloat);

                result = formFloatBalance(currentFloat);
                out.println(result);
                return mapping.findForward("");
            } catch (Exception floaterr) {

                logger.info("floaterr" + floaterr);
            }
        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.info("exception is " + e.getMessage());
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }

        return mapping.findForward("");
    }

    public ActionForward getBCFloatHistory(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(Transaction_History_Action.class);
        logger.info("##############--getBCFloatHistory --##############");
        String status = "";
        String reason = "";
        String bcoMobile = "0";
        String bcoPin = "";
        String frmDate = "";
        String toDate = "";
        PrintWriter out = null;
        String result = "";
        TransactionValidator transactionValidator = null;
        HibernateDAO hDao = null;
        TransactionDao tDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                bcoMobile = (String) hm.get("BCO_MOBILE");
                bcoPin = (String) hm.get("BCO_PIN");
                frmDate = (String) hm.get("FROM_DATE");
                toDate = (String) hm.get("TO_DATE");
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                bcoPin = Base64Coder.decodeString(bcoPin);
                frmDate = Base64Coder.decodeString(frmDate);
                toDate = Base64Coder.decodeString(toDate);
                logger.info("bcoMobile:" + bcoMobile);
                logger.info("bcoPin:" + bcoPin);
                logger.info("frmDate:" + frmDate);
                logger.info("toDate:" + toDate);
            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null || frmDate == null || toDate == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                status = "S5";
                reason = transactionValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            hDao = new HibernateDAO();
            tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);
            String bcoID = Integer.toString(bcoId);;
            List<TransactionDetailsForm> forms = null;
//            = (List<TransactionDetailsForm>) hDao.getTopTransaction(TransactionDetailsForm.class, bcoId, 10);
            String rs = hDao.getBcFloattSatement(bcoID, frmDate, toDate);
            logger.info("Result:" + rs);
            if (rs == null || rs.equalsIgnoreCase("")) {
                status = "S5";
                reason = "Float Transactions Data not found";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            result = formFloatTransactionsData(rs);
            out.println(result);
            return mapping.findForward("");
        } catch (Exception e) {
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }
//API method to fetch Top Ten Transactions for KB

    public ActionForward getTopKBTransactions(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(Transaction_History_Action.class);
        logger.info("##############--getTopTransactions --##############");
        String status = "";
        String reason = "";
        String bcoMobile = "0";
        String bcoPin = "";
        PrintWriter out = null;
        String result = "";

        TransactionValidator transactionValidator = null;
        HibernateDAO hDao = null;
        TransactionDao tDao = null;
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap hm = pis.parseByDom(is);

                bcoMobile = (String) hm.get("BCO_MOBILE");
                bcoPin = (String) hm.get("BCO_PIN");
                bcoMobile = Base64Coder.decodeString(bcoMobile);
                bcoPin = Base64Coder.decodeString(bcoPin);
                logger.info("bcoMobile:" + bcoMobile);
                System.out.println("bcoPin:" + bcoPin);

            } catch (Exception e) {
                logger.error("Exception:" + e.getMessage());
                status = "S5";
                reason = "Pass all parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null) {
                status = "S5";
                reason = "Pass all input parameters";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            //bc Validation
            transactionValidator = new TransactionValidator();
            if (!transactionValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                status = "S5";
                reason = transactionValidator.getReason();
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            hDao = new HibernateDAO();
            tDao = new TransactionDao();
            int bcoId = tDao.getBcoId(bcoMobile);
            //KB Mapping Validation
            String bcoBank = tDao.getBCOBank(bcoMobile);
            if (!bcoBank.equalsIgnoreCase("KB")) {
                status = "S5";
                reason = "BCO Not Mapped to KB";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            ArrayList<KBTopTenTransactionsForm> forms = new ArrayList<KBTopTenTransactionsForm>();
            forms = (ArrayList<KBTopTenTransactionsForm>) hDao.getTopTenKBTransaction(bcoId);
            if (forms == null || forms.isEmpty()) {
                status = "S5";
                reason = "Transactions Data not found";
                result = formResponse(status, reason);
                out.print(result);
                return mapping.findForward("");
            }
            logger.info("LIST::" + forms.get(0));
            result = formKBTransactionsData(forms);
            out.println(result);
            return mapping.findForward("");
        } catch (Exception e) {
            e.printStackTrace();
            status = "S5";
            reason = "Unable to process. Please try again";
            logger.error(reason);
            logger.error(e.getMessage());
            result = formResponse(status, reason);
            out.println(result);
            return mapping.findForward("");
        } finally {
            if (hDao != null) {
                hDao.closeDBConnections();
            }
            if (tDao != null) {
                tDao.closeDBConnections();
            }
            logger.info("Final Response:" + result);
            logger.info("--------------End -------------");

        }
    }

    private String formResponse(String status, String reason) {
        String resp = "";
        resp += "<TP_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</TP_GATEWAY>";
        return resp;
    }

    private String formFloatHistoryResponse(String output) {

        String result = "";
        result = "<TP_GATEWAY>";
        result += "<FLOATHISTORY>";
        result += output;
        result += "</FLOATHISTORY>";
        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "</TP_GATEWAY>";

        return result;
    }

    private String formTransactionsData(List<TransactionDetailsForm> forms) {

        String result = "";
        result = "<TP_GATEWAY>";
        result += "<TRANSACTIONS>";
        for (TransactionDetailsForm detailsForm : forms) {

            result += detailsForm.getTransID() + "|";
            result += detailsForm.getBcoID() + "|";
            result += detailsForm.getTransType() + "|";
            result += detailsForm.getTransDateTime() + "|";
            result += detailsForm.getCusMob() + "|";
            result += detailsForm.getTransAMT() + "|";
            result += detailsForm.getTransStatus() + "#";

        }
        result += "</TRANSACTIONS>";
        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "</TP_GATEWAY>";

        return result;
    }

    private String formFloatBalance(float currentFloat) {
        String result = "";
        result = "<TP_GATEWAY>";

        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "<CURRENTFLOAT>" + currentFloat + "</CURRENTFLOAT>";
        result += "</TP_GATEWAY>";

        return result;

    }

    private String formFloatTransactionsData(String rs) {

        String result = "";
        result = "<TP_GATEWAY>";
        result += "<FLOAT_TRANSACTIONS>";

        result += rs;

        result += "</FLOAT_TRANSACTIONS>";
        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "</TP_GATEWAY>";

        return result;
    }

    private String formKBTransactionsData(List<KBTopTenTransactionsForm> forms) {
        String result = "";
        result = "<TP_GATEWAY>";
        result += "<TRANSACTIONS>";
        logger.info("LIST:" + forms);
        for (KBTopTenTransactionsForm detailsForm : forms) {
            result += detailsForm.getTransID() + "|";
            result += detailsForm.getBcoID() + "|";
            result += detailsForm.getTransType() + "|";
            result += detailsForm.getTransDateTime() + "|";
            result += detailsForm.getCusMobileNo() + "|";
            result += detailsForm.getTransAMT() + "|";
            result += detailsForm.getBankType() + "|";
            result += detailsForm.getTransStatus() + "#";

        }
        result += "</TRANSACTIONS>";
        result += "<STATUS>00</STATUS>";
        result += "<REASON>SUCCESS</REASON>";
        result += "</TP_GATEWAY>";

        return result;
    }
}
