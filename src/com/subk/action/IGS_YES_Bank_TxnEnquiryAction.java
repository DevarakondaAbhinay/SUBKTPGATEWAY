/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.Delphix_Loan_RecoveryDao;
import com.subk.form.YES_Bank_SHG_Group_Details;
import com.subk.util.ParseInputStream;
import com.subk.util.YES_Bank_Constants;
import com.subk.validator.YES_Bank_Loan_RecoveryValidator;
import com.subk.xml.YESBank_XMLCreation;
import com.uniphore.base64Coder.Base64Coder;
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

/**
 *
 * @author Ramakrishna-IT
 */
public class IGS_YES_Bank_TxnEnquiryAction extends DispatchAction {

    /* forward name="success" path="" */
    Log log = new Log();
    Logger logger = log.getLogger(IGS_YES_Bank_TxnEnquiryAction.class);

    ;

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
    public ActionForward last5SHGDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        logger.info("################## IGS YES bank Last 5 SHG details ##################");

        String finalResponse = null;
        PrintWriter out = null;
        String bcoMobile = null;
        String bcoPin = null;
        Delphix_Loan_RecoveryDao dao = null;
        try {

            out = response.getWriter();

            InputStream is = request.getInputStream();
            ParseInputStream pis = new ParseInputStream();

            try {

                HashMap map = pis.parseByDom(is);
                logger.info("Input Data:" + map);
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE").toString());
                bcoPin = Base64Coder.decodeString(map.get("BCO_PIN").toString());

            } catch (Exception e) {
                logger.error(e.getMessage());
                finalResponse = formResponse("S1", "Parameters Missing", null);
                out.print(finalResponse);
                return mapping.findForward("");
            }
            logger.info("BCO Mobile:" + bcoMobile);
//            System.out.println("BCO pin:" + bcoPin);


            YES_Bank_Loan_RecoveryValidator validator = new YES_Bank_Loan_RecoveryValidator();
            HashMap bcValidationHM = validator.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                finalResponse = formResponse(bcVStatus, bcValidationHM.get("REASON").toString(), null);
                out.print(finalResponse);
                return mapping.findForward("");
            }

            
            int bcoID = dao.getBcoId(bcoMobile);

            dao = new Delphix_Loan_RecoveryDao();

            String resp = dao.fetchSGHDetails(String.valueOf(bcoID));
            if (resp != null) {
                finalResponse = formResponse("00", "Success", resp);
                out.print(finalResponse);
                return mapping.findForward("");
            } else {
                finalResponse = formResponse("S5", "No records Found", "");
                out.print(finalResponse);
                return mapping.findForward("");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            finalResponse = formResponse("S5", "Unable to Process", null);
            out.print(finalResponse);
            return mapping.findForward("");
        } finally {
             try{
            dao.closeDBConnections();
            }catch(Exception e){}
            logger.info("Final Response:" + finalResponse);
            logger.info("------ END -----");
        }
    }

    public ActionForward transIdDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        logger.info("################## IGS YES bank TransId details ##################");

        String finalResponse = null;
        PrintWriter out = null;
        String bcoMobile = null;
        String bcoPin = null;
        String transId = null;
        Delphix_Loan_RecoveryDao dao = null;
        YES_Bank_SHG_Group_Details details = new YES_Bank_SHG_Group_Details();
        try {

            out = response.getWriter();

            InputStream is = request.getInputStream();
            ParseInputStream pis = new ParseInputStream();
            try {

                HashMap map = pis.parseByDom(is);
                logger.info("Input Data:" + map);
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE").toString());
                bcoPin = Base64Coder.decodeString(map.get("BCO_PIN").toString());
                transId = Base64Coder.decodeString(map.get("Trans_Id").toString());

            } catch (Exception e) {
                e.printStackTrace();
                logger.error(e.getMessage());
                details.setStatus("S1");
                details.setReason("Parameters Missing");
                finalResponse = YESBank_XMLCreation.createXMLString(details);
                out.print(finalResponse);
                return mapping.findForward("");
            }
            logger.info("BCO Mobile:" + bcoMobile);
//            System.out.println("BCO pin:" + bcoPin);
            logger.info("transId:" + transId);


            YES_Bank_Loan_RecoveryValidator validator = new YES_Bank_Loan_RecoveryValidator();
            HashMap bcValidationHM = validator.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
//                finalResponse = formResponse(bcVStatus, bcValidationHM.get("REASON").toString(), null);
                details.setStatus(bcVStatus);
                details.setReason(bcValidationHM.get("REASON").toString());
                finalResponse = YESBank_XMLCreation.createXMLString(details);

                out.print(finalResponse);
                return mapping.findForward("");
            }

            int bcoID = dao.getBcoId(bcoMobile);

            dao = new Delphix_Loan_RecoveryDao();

//            String resp = dao.fetchSGHDetails(bcoID);
            details = dao.fetchTransIdDetails(transId);

            if (details != null) {
                details.setBcoID(String.valueOf(bcoID));
                finalResponse = YESBank_XMLCreation.createXMLString(details);
                out.print(finalResponse);
                return mapping.findForward("");
            } else {
//                finalResponse = formResponse("S5", "No records Found", "");
                details=new YES_Bank_SHG_Group_Details();
                details.setStatus("S5");
                details.setReason("No records Found");
                finalResponse = YESBank_XMLCreation.createXMLString(details);
                out.print(finalResponse);
                return mapping.findForward("");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
//            finalResponse = formResponse("S5", "Unable to Process", null);

            details.setStatus("S5");
            details.setReason("Unable to Process");
            finalResponse = YESBank_XMLCreation.createXMLString(details);

            out.print(finalResponse);
            return mapping.findForward("");
        } finally {
            try{
            dao.closeDBConnections();
            }catch(Exception e){}
            logger.info("Final Response:" + finalResponse);
            logger.info("------ END -----");
        }
    }

    public String formResponse(String status, String reason, String details) {
        String resp = "";
        resp += "<SUBK_GATEWAY>";
        resp += "<STATUS>" + status + "</STATUS>";
        resp += "<REASON>" + reason + "</REASON>";
        resp += "<" + YES_Bank_Constants.TshgDetails + ">" + details + "</" + YES_Bank_Constants.TshgDetails + ">";
        resp += "</SUBK_GATEWAY>";
        logger.info(resp);
        return resp;
    }
}
