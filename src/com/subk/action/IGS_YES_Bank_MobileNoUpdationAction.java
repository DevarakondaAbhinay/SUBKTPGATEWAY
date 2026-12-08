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
import com.subk.util.ParseInputStream;
import com.subk.util.YESBankLoanRecoveryUtil;
import com.subk.util.YES_Bank_Constants;
import com.subk.validator.YES_Bank_Loan_RecoveryValidator;
import com.subk.xml.YESBank_XMLCreation;
import com.subk.xml.YESBank_XMLReader;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;

/**
 *
 * @author Ramakrishna-IT
 */
public class IGS_YES_Bank_MobileNoUpdationAction extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    Log log = new Log();
    Logger logger = null;

    /**
     * This is the action called from the Struts framework.
     *
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @throws java.lang.Exception
     * @return
     */
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(IGS_YES_Bank_MobileNoUpdationAction.class);
        logger.info("################## IGS YES bank Mobile Number updation ##################");

        String finalResponse = null;
        PrintWriter out = null;
        String bcoMobile = null;
        String bcoPin = null;
        String loanNo = null;
        String mobileNo = null;

        try {

            out = response.getWriter();
            MessageResources messageResources = getResources(request);
            InputStream is = request.getInputStream();
            ParseInputStream pis = new ParseInputStream();
            try {

                HashMap map = pis.parseByDom(is);
                logger.info("Input data:" + map);
                bcoMobile = Base64Coder.decodeString(String.valueOf(map.get("BCO_MOBILE")));
                bcoPin = Base64Coder.decodeString(String.valueOf(map.get("BCO_PIN")));
                loanNo = Base64Coder.decodeString(String.valueOf(map.get("Loan_Number")));
                mobileNo = Base64Coder.decodeString(String.valueOf(map.get("Phone")));


            } catch (Exception e) {
                logger.error(e.getMessage());
                finalResponse = formResponse("", "S1", "Parameter Missing");
                out.print(finalResponse);
                return mapping.findForward("");
            }


            logger.info("BCO Mobile:" + bcoMobile);
            System.out.println("BCO pin:" + bcoPin);
            logger.info("loanNo:" + loanNo);
            logger.info("loanNo:" + loanNo);
            logger.info("mobileNo:" + mobileNo);



            YES_Bank_Loan_RecoveryValidator validator = new YES_Bank_Loan_RecoveryValidator();
            HashMap bcValidationHM = validator.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                finalResponse = formResponse("", bcVStatus, bcValidationHM.get("REASON").toString());
                out.print(finalResponse);

                out.print(finalResponse);
                return mapping.findForward("");
            }


            int bcoID = new TransactionDao().getBcoId(bcoMobile);
            //String bcoBank = dBHelper.getBcoBank(bcoMobile);

            YES_Bank_SHG_Group_Details groupDetails = new YES_Bank_SHG_Group_Details();
            groupDetails.setBcoMobile(bcoMobile);
            groupDetails.setBcoID(bcoMobile);
            YES_Bank_Loan_Details loanDetails = new YES_Bank_Loan_Details();
            loanDetails.setLoanNumber(loanNo);
            loanDetails.setCustomerMobile(mobileNo);

            ArrayList<YES_Bank_Loan_Details> cusDetatails = new ArrayList<YES_Bank_Loan_Details>();
            cusDetatails.add(loanDetails);

            groupDetails.setLoanDetailsList(cusDetatails);
            BCO_Delphix_MappingDao delphixMapping = new BCO_Delphix_MappingDao((bcoID));

            if (!delphixMapping.isBCOMapped()) {


                finalResponse = formResponse(loanNo, "S5", "Delphix details are not mapped to BCO");

                out.print(finalResponse);
                return mapping.findForward("");
            }

            String lsrID = delphixMapping.getLsrID();
            String unitCode = delphixMapping.getUnitCode();

            groupDetails.setLsrID(lsrID);
            groupDetails.setUnitCode(unitCode);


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
                finalResponse = formResponse(loanNo, "S5", "Delphix constants are not Defined in Server");
                out.print(finalResponse);
                return mapping.findForward("");
            }
            groupDetails.setCompanyCode(companyCode);
            groupDetails.setRepayType(repayType);
            groupDetails.setMainCode(mainCode);


            YESBankLoanRecoveryUtil recoveryUtil = new YESBankLoanRecoveryUtil();
            recoveryUtil.storeLoanRequestDetails(groupDetails);

            String delphixRequest = YESBank_XMLCreation.createXMLString(groupDetails);

            String url = "http://" + ip + YES_Bank_Constants.mobileNoUpdationURL;

            InputStream respStream = null;
            HashMap respMap = null;
            try {
                HttpRequestHandler2 handler = new HttpRequestHandler2();
                respStream = handler.HttpRequestHandle(url, delphixRequest);
                // respMap = pis.parseByDom(respStream);
                groupDetails = YESBank_XMLReader.readInput(respStream);

            } catch (Exception e) {
                logger.error("Exception while connection Delphix:" + e.getMessage());
                finalResponse = formResponse(loanNo, "S5", "Unable to Connect Delphix Server");
                out.print(finalResponse);
                return mapping.findForward("");
            }
            String status = groupDetails.getStatus();
            String reason = groupDetails.getReason();

            logger.info("Response from Server:" + status);
            logger.info("Response from Server:" + reason);
            recoveryUtil.storeLoanResponseDetails(groupDetails);

            if (status != null && status.equalsIgnoreCase("00")) {
                finalResponse = formResponse(loanNo, "00", "Success");
                out.print(finalResponse);
                return mapping.findForward("");
            } else {
                finalResponse = formResponse(loanNo, "S5", reason);
                out.print(finalResponse);
                return mapping.findForward("");
            }

        } catch (Exception e) {
            logger.error(e.getMessage());
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResponse);
            logger.info("---------- END --------");
        }

    }

    public String formResponse(String loanNo, String status, String reason) {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<Loan_Number>" + loanNo + "</Loan_Number>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "</SUBK_GATEWAY>";
        logger.info(resp);
        return resp;
    }
}
