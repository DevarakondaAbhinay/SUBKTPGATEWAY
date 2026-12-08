/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCO_Delphix_MappingDao;
import com.subk.dao.Delphix_Loan_RecoveryDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.form.YES_Bank_Loan_Details;
import com.subk.form.YES_Bank_SHG_Group_Details;
import com.subk.util.Constants;
import com.subk.util.HttpRequestHandler2;
import com.subk.util.YESBankLoanRecoveryUtil;
import com.subk.util.YES_Bank_Constants;
import com.subk.validator.YES_Bank_Loan_RecoveryValidator;
import com.subk.xml.YESBank_XMLCreation;
import com.subk.xml.YESBank_XMLReader;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.MessageResources;

/**
 *
 * @author Ramakrishna-IT
 */
public class IGS_YES_Bank_RecoveryTransactionAction extends DispatchAction {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    Log log = new Log();
    Logger logger = null;
    StanDao sDao = new StanDao();

    public ActionForward shgGroupRecovery(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {


        logger = log.getLogger(IGS_YES_Bank_RecoveryTransactionAction.class);
        logger.info("################## IGS YES bank SHG Loan Recovery Transaction ##################");

        InputStream is = request.getInputStream();
        YES_Bank_SHG_Group_Details shgDetails = null;
        String rslt = "";
        PrintWriter out = null;
        String tranType = Constants.YESBank_SHG_Loan_Recovery;
        MessageResources messageResources = getResources(request);


        TransactionDao tDao=new TransactionDao();
        try {
            out = response.getWriter();
            try {
                shgDetails = YESBank_XMLReader.readInput(is);
                //    shgDetails = YESBankLoanRecoveryUtil.decodeDetails(shgDetails);
            } catch (Exception e) {
                logger.error(e.getMessage());
                shgDetails = new YES_Bank_SHG_Group_Details();
                shgDetails.setStatus("S5");
                shgDetails.setReason("Invalid input stream");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }


            String bcoMobile = shgDetails.getBcoMobile();
            String bcoPin = shgDetails.getBcoPin();
            String shgNo = shgDetails.getShgNumber();
            String totalPaidAmount = shgDetails.getTotalPaidAmout();

            logger.info("BCO Mobile:" + bcoMobile);
            System.out.println("BCO pin:" + bcoPin);
            logger.info("SHG No:" + shgNo);
            logger.info("Total Paid Amount:" + totalPaidAmount);

            if (bcoMobile == null || bcoPin == null || shgNo == null || totalPaidAmount == null) {
                shgDetails.setStatus("S5");
                shgDetails.setReason("Pass all paramters");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }

            YES_Bank_Loan_RecoveryValidator validator = new YES_Bank_Loan_RecoveryValidator();


            HashMap bcValidationHM = validator.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                shgDetails.setStatus(bcVStatus);
                shgDetails.setReason(bcValidationHM.get("REASON").toString());
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }

            int bcoID = tDao.getBcoId(bcoMobile);
            String bcoBank = tDao.getBCOBank(bcoMobile);

            logger.info("bcoID:" + bcoID);
            logger.info("bcoBank:" + bcoBank);


            if (!validator.validateTotalPaidAmount(shgDetails)) {
                shgDetails.setStatus("S5");
                shgDetails.setReason(validator.getReason());
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }



            HashMap floatValidationHM = validator.validateBCOFloat((bcoID), Float.valueOf(totalPaidAmount), "DEC");
            logger.info("Validation response of bco_float:" + floatValidationHM);
            String floatVStatus = String.valueOf(floatValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(floatVStatus)) {
                shgDetails.setStatus(floatVStatus);
                shgDetails.setReason(floatValidationHM.get("REASON").toString());
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }




            BCO_Delphix_MappingDao delphixMapping = new BCO_Delphix_MappingDao((bcoID));

            if (!delphixMapping.isBCOMapped()) {
                shgDetails.setStatus("S5");
                shgDetails.setReason("Delphix details are not mapped to BCO");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }

            String lsrID = delphixMapping.getLsrID();
            String unitCode = delphixMapping.getUnitCode();

            //   shgDetails.setBcoID(bcoID);
            shgDetails.setLsrID(lsrID);
            shgDetails.setUnitCode(unitCode);
            String companyCode = "";
            String repayType = "";
            String mainCode = "";
            String ip = "";
            try {
                companyCode = messageResources.getMessage("IGS_YES_LOAN_COMPANYCODE");
                repayType = messageResources.getMessage("IGS_YES_LOAN_REPAYTYPE");
                mainCode = messageResources.getMessage("IGS_YES_LOAN_MAINCODE");
                ip = messageResources.getMessage("IGS_YES_DELPHIX_IP");

            } catch (Exception e) {
                logger.info("Exception while getting delphix constans:" + e.getMessage());
                shgDetails.setStatus("S5");
                shgDetails.setReason("Delphix constants are not Defined in Server");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }
            shgDetails.setCompanyCode(companyCode);
            shgDetails.setRepayType(repayType);
            shgDetails.setMainCode(mainCode);
            shgDetails.setTransType(tranType);



            Delphix_Loan_RecoveryDao recoveryDao = new Delphix_Loan_RecoveryDao();
            long Stan = sDao.getStan(bcoBank);

            logger.info("STAN:" + Stan);

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            SimpleDateFormat formatter2 = new SimpleDateFormat("ddMMyyyyHHmmss");


            java.util.Date today = new java.util.Date();
            final String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            String requestDateTime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            shgDetails.setDateTime(requestDateTime);


            long TransId = recoveryDao.saveTransactionDetails(Stan,String.valueOf(bcoID), unique, totalPaidAmount, transactionDatetime, transactionDatetime, tranType, "InProcess", shgNo, "YESBank-IGS", "GPRS", null, null);
            logger.info("Trans_id:" + TransId);
            shgDetails.setTransID(String.valueOf(TransId));
            shgDetails.setServiceType(YES_Bank_Constants.SHG_RECOVERY);

            YESBankLoanRecoveryUtil recoveryUtil = new YESBankLoanRecoveryUtil();

            recoveryUtil.storeLoanRequestDetails(shgDetails);

            String delphixRequest = YESBank_XMLCreation.createXMLString(shgDetails);

            String url = "http://" + ip + YES_Bank_Constants.shgGroupRecoveryURL;


            InputStream respStream = null;
            YES_Bank_SHG_Group_Details respDetails = null;
            try {
                HttpRequestHandler2 handler = new HttpRequestHandler2();
                respStream = handler.HttpRequestHandle(url, delphixRequest);



                respDetails = YESBank_XMLReader.readInput(respStream);
            } catch (Exception e) {
                logger.error("Exception while connection Delphix:" + e.getMessage());
                respDetails = new YES_Bank_SHG_Group_Details();
                respDetails.setStatus("S5");
                respDetails.setReason("Unable to Connect Delphix Server");
                rslt = YESBank_XMLCreation.createXMLString(respDetails);
                out.print(rslt);
                return mapping.findForward("");
            }

            respDetails.setTransType(tranType);
            respDetails.setBcoID(String.valueOf(bcoID));
            respDetails.setServiceType(YES_Bank_Constants.SHG_RECOVERY);
            recoveryUtil.storeLoanResponseDetails(respDetails);

            String status = respDetails.getStatus();
            String reason = respDetails.getReason();
            logger.info("Server Respoonse Status:" + status);
            logger.info("Server Respoonse Reason:" + reason);
            String trans_Status = "Fail";
            if (status != null && status.equalsIgnoreCase("00")) {

                trans_Status = "Success";
                logger.info("Transaction is Success ");
                boolean resp = recoveryDao.updateBCOFloat((bcoID), Constants.DEC_FLOAT_FLAG, Float.valueOf(totalPaidAmount), TransId);
                logger.info("Float updation Response:" + resp);
                if (!resp) {
                    logger.info("Float is not updted");
                    status = "S5";
                    trans_Status = "Fail";
                    reason = recoveryDao.getReason();
                    respDetails.setStatus(status);
                    respDetails.setReason(reason);
                }
            }
            recoveryDao.updateTransactionStatus(TransId, trans_Status, reason);
            rslt = YESBank_XMLCreation.createXMLString(respDetails);

            logger.info("Final Response:" + rslt);
            out.print(rslt);

            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            shgDetails.setStatus("S5");
            shgDetails.setReason("Unable to Process the Request");
            rslt = YESBank_XMLCreation.createXMLString(shgDetails);
            out.print(rslt);
            return mapping.findForward("");
        } finally {
            sDao.closeDBConnections();
            tDao.closeDBConnections();
            logger.info("Final Response:" + rslt);
        }
    }

    public ActionForward loanRecovery(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {


        logger = log.getLogger(IGS_YES_Bank_RecoveryTransactionAction.class);
        logger.info("################## IGS YES bank Individual Loan Recovery Transaction ##################");

        InputStream is = request.getInputStream();
        YES_Bank_SHG_Group_Details shgDetails = null;
        String rslt = "";
        PrintWriter out = null;
        String tranType = Constants.bsflLoanRePayment_Type;
        MessageResources messageResources = getResources(request);
        TransactionDao tDao=new TransactionDao();
        try {
            out = response.getWriter();
            try {
                shgDetails = YESBank_XMLReader.readInput(is);
//                shgDetails = YESBankLoanRecoveryUtil.decodeDetails(shgDetails);
            } catch (Exception e) {
                logger.error(e.getMessage());
                shgDetails = new YES_Bank_SHG_Group_Details();
                shgDetails.setStatus("S5");
                shgDetails.setReason("Invalid input stream");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }


            String bcoMobile = shgDetails.getBcoMobile();
            String bcoPin = shgDetails.getBcoPin();

            YES_Bank_Loan_Details loanDetails = shgDetails.getLoanDetailsList().get(0);

            //  String shgNo = shgDetails.getShgNumber();
            String loanNo = loanDetails.getLoanNumber();
            //  String totalPaidAmount = shgDetails.getTotalPaidAmout();
            String paidAmount = loanDetails.getPaidAmount();

            logger.info("BCO Mobile:" + bcoMobile);
            System.out.println("BCO pin:" + bcoPin);
            logger.info("Loan No:" + loanNo);
            logger.info("paidAmount:" + paidAmount);

            if (bcoMobile == null || bcoPin == null || loanNo == null || paidAmount == null) {
                shgDetails.setStatus("S5");
                shgDetails.setReason("Pass all paramters");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }



            YES_Bank_Loan_RecoveryValidator validator = new YES_Bank_Loan_RecoveryValidator();


            HashMap bcValidationHM = validator.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                shgDetails.setStatus(bcVStatus);
                shgDetails.setReason(bcValidationHM.get("REASON").toString());
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }

            int bcoID = tDao.getBcoId(bcoMobile);
            String bcoBank = tDao.getBCOBank(bcoMobile);

            logger.info("bcoID:" + bcoID);
            logger.info("bcoBank:" + bcoBank);

            HashMap floatValidationHM = validator.validateBCOFloat((bcoID), Float.valueOf(paidAmount), "DEC");
            logger.info("Validation response of bco_float:" + floatValidationHM);
            String floatVStatus = String.valueOf(floatValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(floatVStatus)) {
                shgDetails.setStatus(floatVStatus);
                shgDetails.setReason(floatValidationHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }




            BCO_Delphix_MappingDao delphixMapping = new BCO_Delphix_MappingDao((bcoID));

            if (!delphixMapping.isBCOMapped()) {
                shgDetails.setStatus("S5");
                shgDetails.setReason("Delphix details are not mapped to BCO");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }

            String lsrID = delphixMapping.getLsrID();
            String unitCode = delphixMapping.getUnitCode();

            //    shgDetails.setBcoID(bcoID);
            shgDetails.setLsrID(lsrID);
            shgDetails.setUnitCode(unitCode);
            String companyCode = "";
            String repayType = "";
            String mainCode = "";
            String ip = "";
            try {
                companyCode = messageResources.getMessage("IGS_YES_LOAN_COMPANYCODE");
                repayType = messageResources.getMessage("IGS_YES_LOAN_REPAYTYPE");
                mainCode = messageResources.getMessage("IGS_YES_LOAN_MAINCODE");
                ip = messageResources.getMessage("IGS_YES_DELPHIX_IP");

            } catch (Exception e) {
                shgDetails.setStatus("S5");
                shgDetails.setReason("Delphix constants are not Defined in Server");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }
            shgDetails.setCompanyCode(companyCode);
            shgDetails.setRepayType(repayType);
            shgDetails.setMainCode(mainCode);
            shgDetails.setTransType(tranType);



            Delphix_Loan_RecoveryDao recoveryDao = new Delphix_Loan_RecoveryDao();
            long Stan = sDao.getStan(bcoBank);

            logger.info("STAN:" + Stan);

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            SimpleDateFormat formatter2 = new SimpleDateFormat("ddMMyyyyHHmmss");

            java.util.Date today = new java.util.Date();
            final String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            String requestDateTime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            shgDetails.setDateTime(requestDateTime);

            long TransId = recoveryDao.saveTransactionDetails(Stan,String.valueOf(bcoID), unique, paidAmount, transactionDatetime, transactionDatetime, tranType, "InProcess", loanNo, "YESBank-IGS", "GPRS", null, null);

            shgDetails.setTransID(String.valueOf(TransId));
            shgDetails.setServiceType(YES_Bank_Constants.LOAN_RECOVERY);


            YESBankLoanRecoveryUtil recoveryUtil = new YESBankLoanRecoveryUtil();
            recoveryUtil.storeLoanRequestDetails(shgDetails);

            String delphixRequest = YESBank_XMLCreation.createXMLString(shgDetails);

            String url = "http://" + ip + YES_Bank_Constants.loanRecoveryURL;

            InputStream respStream = null;
            YES_Bank_SHG_Group_Details respDetails = null;
            try {
                HttpRequestHandler2 handler = new HttpRequestHandler2();
                respStream = handler.HttpRequestHandle(url, delphixRequest);
                respDetails = YESBank_XMLReader.readInput(respStream);
            } catch (Exception e) {
                e.printStackTrace();
                logger.error("Exception while connection Delphix:" + e.getMessage());
                shgDetails.setStatus("S5");
                shgDetails.setReason("Unable to Connect Delphix Server");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }

            respDetails.setTransType(tranType);

            respDetails.setServiceType(YES_Bank_Constants.LOAN_RECOVERY);
            recoveryUtil.storeLoanResponseDetails(respDetails);

            String status = respDetails.getStatus();
            String reason = respDetails.getReason();
            logger.info("Server Respoonse Status:" + status);
            logger.info("Server Respoonse Reason:" + reason);
            if (status != null && status.equalsIgnoreCase("Success")) {
                logger.info("Transaction is Success ");
                boolean resp = recoveryDao.updateBCOFloat((bcoID), Constants.DEC_FLOAT_FLAG, Float.valueOf(paidAmount), TransId);
                logger.info("Float updation Response:" + resp);
                if (!resp) {
                    logger.info("Float is not updted");
                    status = "Fail";
                    reason = recoveryDao.getReason();
                    respDetails.setStatus(status);
                    respDetails.setReason(reason);
                }
            }
            recoveryDao.updateTransactionStatus(TransId, status, reason);
            rslt = YESBank_XMLCreation.createXMLString(respDetails);

            logger.info("Final Response:" + rslt);
            out.print(rslt);

            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Ex:"+e.getMessage());
            shgDetails.setStatus("S5");
            shgDetails.setReason("Unable to Process the Request");
            rslt = YESBank_XMLCreation.createXMLString(shgDetails);
            out.print(rslt);
            return mapping.findForward("");
        } finally {
            sDao.closeDBConnections();
            tDao.closeDBConnections();
            logger.info("Final Response:" + rslt);
        }
    }
}
