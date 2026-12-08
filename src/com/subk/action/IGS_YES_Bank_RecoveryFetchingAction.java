/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCO_Delphix_MappingDao;
import com.subk.dao.TransactionDao;
import com.subk.form.YES_Bank_Loan_Details;
import com.subk.form.YES_Bank_SHG_Group_Details;
import com.subk.util.HttpRequestHandler2;
import com.subk.util.YESBankLoanRecoveryUtil;
import com.subk.util.YES_Bank_Constants;
import com.subk.validator.YES_Bank_Loan_RecoveryValidator;
import com.subk.xml.YESBank_XMLCreation;
import com.subk.xml.YESBank_XMLReader;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.io.PrintWriter;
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
public class IGS_YES_Bank_RecoveryFetchingAction extends DispatchAction {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    Log log = new Log();
    Logger logger = null;

    public ActionForward fetchSHGGroupDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        logger = log.getLogger(IGS_YES_Bank_RecoveryFetchingAction.class);
        logger.info("################## IGS YES bank SHG Details fetching##################");

        
        YES_Bank_SHG_Group_Details shgDetails = null;
        String rslt = "";
        PrintWriter out = null;
        MessageResources messageResources = getResources(request);
        try {
            out = response.getWriter();
            InputStream is = request.getInputStream();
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
            String shgNo = shgDetails.getShgNumber();
            logger.info("BCO Mobile:" + bcoMobile);
            System.out.println("BCO pin:" + bcoPin);
            logger.info("SHG No:" + shgNo);


            if (bcoMobile == null || bcoPin == null || shgNo == null) {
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


            int bcoID = new TransactionDao().getBcoId(bcoMobile);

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

            shgDetails.setBcoID(String.valueOf(bcoID));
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
            shgDetails.setServiceType(YES_Bank_Constants.SHG_DETAILS);

              YESBankLoanRecoveryUtil recoveryUtil = new YESBankLoanRecoveryUtil();
            recoveryUtil.storeLoanRequestDetails(shgDetails);
            
            String delphixRequest = YESBank_XMLCreation.createXMLString(shgDetails);

            String url = "http://" + ip + YES_Bank_Constants.fetchSHGGroupDetailURL;

            InputStream respStream = null;
            YES_Bank_SHG_Group_Details groupDetails2 = null;
            try {
                HttpRequestHandler2 handler = new HttpRequestHandler2();
                respStream = handler.HttpRequestHandle(url, delphixRequest);
                groupDetails2 = YESBank_XMLReader.readInput(respStream);
            } catch (Exception e) {
                logger.error("Exception while connection Delphix:" + e.getMessage());
                shgDetails.setStatus("S5");
                shgDetails.setReason("Unable to Connect Delphix Server");
                rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                out.print(rslt);
                return mapping.findForward("");
            }
            
            groupDetails2.setServiceType(YES_Bank_Constants.SHG_DETAILS);
              recoveryUtil.storeLoanResponseDetails(groupDetails2);
            
//            StringBuilder cmdReturn=new StringBuilder();
//            int c;
//            while ((c = respStream.read()) != -1) {
//                cmdReturn.append((char) c);
//               
//            }
//            rslt=cmdReturn.toString();
            rslt = YESBank_XMLCreation.createXMLString(groupDetails2);
            out.print(rslt);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error(e.getMessage());
            shgDetails.setStatus("S5");
            shgDetails.setReason("Unable to Process the Request");
            try{
            rslt = YESBank_XMLCreation.createXMLString(shgDetails);
            }catch(Exception ex){}
            out.print(rslt);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + rslt);

        }
    }

    public ActionForward fetchLoanDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            {
        logger = log.getLogger(IGS_YES_Bank_RecoveryFetchingAction.class);
        logger.info("################## IGS YES bank Loan  Details fetching##################");

      
        YES_Bank_SHG_Group_Details shgDetails = null;
        String rslt = "";
        PrintWriter out = null;
        MessageResources messageResources = getResources(request);
        try {
            out = response.getWriter();
              InputStream is = request.getInputStream();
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
            String loanNo = null;
            // String shgNo = shgDetails.getShgNumber();
            try {
                YES_Bank_Loan_Details loanDetails = shgDetails.getLoanDetailsList().get(0);
                loanNo = loanDetails.getLoanNumber();
                logger.info("BCO Mobile:" + bcoMobile);
                System.out.println("BCO pin:" + bcoPin);
//            logger.info("SHG No:" + shgNo);
                logger.info("Loan No:" + loanNo);
                if (bcoMobile == null || bcoPin == null || loanNo == null) {
                    shgDetails.setStatus("S5");
                    shgDetails.setReason("Pass all paramters");
                    rslt = YESBank_XMLCreation.createXMLString(shgDetails);
                    out.print(rslt);
                    return mapping.findForward("");
                }

            } catch (Exception e) {
                shgDetails.setStatus("S5");
                shgDetails.setReason("Missing Loan Number");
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


            int bcoID = new TransactionDao().getBcoId(bcoMobile);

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

            shgDetails.setBcoID(String.valueOf(bcoID));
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

            shgDetails.setServiceType(YES_Bank_Constants.LOAN_DETAILS);

              YESBankLoanRecoveryUtil recoveryUtil = new YESBankLoanRecoveryUtil();
            recoveryUtil.storeLoanRequestDetails(shgDetails);
            
            String delphixRequest = YESBank_XMLCreation.createXMLString(shgDetails);

            String url = "http://" + ip + YES_Bank_Constants.fetchLoanDetailsURL;

            InputStream respStream = null;
            YES_Bank_SHG_Group_Details groupDetails2 = null;
            try {
                HttpRequestHandler2 handler = new HttpRequestHandler2();
                respStream = handler.HttpRequestHandle(url, delphixRequest);
                groupDetails2 = YESBank_XMLReader.readInput(respStream);
            } catch (Exception e) {
                groupDetails2=new YES_Bank_SHG_Group_Details();
                logger.error("Exception while connection Delphix:" + e.getMessage());
                shgDetails.setStatus("S5");
                shgDetails.setReason("Unable to Connect Delphix Server");
                rslt = YESBank_XMLCreation.createXMLString(groupDetails2);
                out.print(rslt);
                return mapping.findForward("");
            }

//            StringBuilder cmdReturn=new StringBuilder();
//            int c;
//            while ((c = respStream.read()) != -1) {
//                cmdReturn.append((char) c);
//            }
//            rslt=cmdReturn.toString();
//            out.print(rslt);
//            return mapping.findForward("");

              groupDetails2.setServiceType(YES_Bank_Constants.LOAN_DETAILS);
              recoveryUtil.storeLoanResponseDetails(groupDetails2);
              
              
            rslt = YESBank_XMLCreation.createXMLString(groupDetails2);
            out.print(rslt);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error(e.getMessage());
            shgDetails.setStatus("S5");
            shgDetails.setReason("Unable to Process the Request");
            try{
            rslt = YESBank_XMLCreation.createXMLString(shgDetails);
            }catch(Exception es){}
            out.print(rslt);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + rslt);

        }
    }
}
