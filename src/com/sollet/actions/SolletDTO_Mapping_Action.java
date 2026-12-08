/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.sollet.actions;

import com.TPStatic.StaticClass;
import com.sollet.dao.SolletDTO_Mapping_DAO;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.util.XMLParser;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

/**
 *
 * @author 1033
 */
public class SolletDTO_Mapping_Action extends DispatchAction {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

    public ActionForward getServiceProviders(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        PrintWriter out = response.getWriter();
        try {
            logger = log.getLogger(SolletDTO_Mapping_Action.class);
            logger.info("Reached gerServiceProviders method");
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap resq_Map = parser.parseByDom(iStrm);
            //Pattern pattern = Pattern.compile("\\d{1,4}");
            String serviceType = "";

            try {
                logger.info("The service type " + resq_Map.get("SERVICETYPE"));
                serviceType = Base64Coder.decodeString(resq_Map.get("SERVICETYPE").toString());
            } catch (Exception e) {
                logger.error("Exception occured at getServiceProviders " + e);
                out.print("<SUBKTPGATEWAY><STATUS>" + Base64Coder.encodeString("205") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper Format of SERVICETYPE") + "</REASON><SERVICETYPE></SERVICETYPE><OPERATOR_DETAILS></OPERATOR_DETAILS></SUBKTPGATEWAY>");
                return mapping.findForward("");
            }

            // Matcher matcher = pattern.matcher(serviceType);
//
//            if (resq_Map.size() != 1) {
//                logger.error("Improper XML format");
//                out.print("<SUBKTPGATEWAY><STATUS>" + Base64Coder.encodeString("205") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper XML") + "</REASON><SERVICETYPE></SERVICETYPE><OPERATOR_DETAILS></OPERATOR_DETAILS></SUBKTPGATEWAY>");
//                return mapping.findForward("");
//            } else 

            if (serviceType == null || serviceType == "" || serviceType.isEmpty() || serviceType.equalsIgnoreCase("null")) {
                logger.error("Improper serviceType");
                out.print("<SUBKTPGATEWAY><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper Service Type") + "</REASON><SERVICETYPE></SERVICETYPE><OPERATOR_DETAILS></OPERATOR_DETAILS></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else {
                out.print("<SUBKTPGATEWAY><STATUS>" + Base64Coder.encodeString("0") + "</STATUS><REASON>" + Base64Coder.encodeString("SUCCESS") + "</REASON><SERVICETYPE>" + resq_Map.get("SERVICETYPE").toString() + "</SERVICETYPE><OPERATOR_DETAILS>" + Base64Coder.encodeString(new SolletDTO_Mapping_DAO().loadServiceProviders(serviceType, logger)) + "</OPERATOR_DETAILS></SUBKTPGATEWAY>");
                return mapping.findForward("");
            }
        } catch (Exception e) {
            out.print("<SUBKTPGATEWAY><STATUS>" + Base64Coder.encodeString("201") + "</STATUS><REASON>" + Base64Coder.encodeString(e.toString()) + "</REASON><SERVICETYPE></SERVICETYPE><OPERATOR_DETAILS></OPERATOR_DETAILS></SUBKTPGATEWAY>");
            logger.error("Exception occured at SolletDTO_Mapping_Action " + e);
        } finally {
            out.close();
        }
        return mapping.findForward("");
    }

    public ActionForward solletDTO_Recharge_Req(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        PrintWriter out = response.getWriter();
        SolletDTO_Mapping_DAO dtoObj = new SolletDTO_Mapping_DAO();
        String rc_Numbr = "";
        try {
            logger = log.getLogger(SolletDTO_Mapping_Action.class);
            logger.info("Reached solletDTO_Recharge_Req method");
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap resq_Map = parser.parseByDom(iStrm);

            Pattern bcoMobilePattern = Pattern.compile("\\d{10}");
            Pattern contactNumbrPattern = Pattern.compile("\\d{10}");
            Pattern bcoPinPattern = Pattern.compile("\\d{4}");
            Pattern rcNumberPattern = Pattern.compile("\\d{10,20}");
            Pattern rcAmountPattern = Pattern.compile("\\d{1,4}");

            String bcoMobile = "";
            String bcoPin = "";
            String serviceType = "";
            String rc_Operator = "";
            String rc_Type = "";
            String rc_Amount = "";
            String channel = "";
            String contactNumbr = "";

            try {

                bcoMobile = Base64Coder.decodeString(resq_Map.get("BCOMOBILE").toString());
                bcoPin = Base64Coder.decodeString(resq_Map.get("BCOPIN").toString());
                serviceType = Base64Coder.decodeString(resq_Map.get("SERVICETYPE").toString());
                rc_Operator = Base64Coder.decodeString(resq_Map.get("RECHARGE_OPERATOR").toString());
                rc_Type = Base64Coder.decodeString(resq_Map.get("RECHARGE_TYPE").toString());
                rc_Numbr = Base64Coder.decodeString(resq_Map.get("RECHARGE_NUMBER").toString());
                rc_Amount = Base64Coder.decodeString(resq_Map.get("RECHARGE_AMOUNT").toString());
                channel = Base64Coder.decodeString(resq_Map.get("CHANNEL").toString());
                contactNumbr = Base64Coder.decodeString(resq_Map.get("CONTACT_NUMBER").toString());

            } catch (Exception e) {
                logger.error("Exception occured at solletDTO_Recharge_Req " + e);
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("205") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper Encoder Format") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            }

            Matcher bcoMobileMatcher = bcoMobilePattern.matcher(bcoMobile);
            Matcher bcoPinMatcher = bcoPinPattern.matcher(bcoPin);
            Matcher rcNumberMatcher = rcNumberPattern.matcher(rc_Numbr);
            Matcher rcAmountMatcher = rcAmountPattern.matcher(rc_Amount);
            Matcher contactNumbrMatcher = contactNumbrPattern.matcher(contactNumbr);



//            if (resq_Map.size() != 9) {
//                logger.error("Improper XML format");
//                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("205") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper XML") + "</REASON></SUBKTPGATEWAY>");
//                return mapping.findForward("");
//            } else 

            if (bcoMobile == null || bcoMobile == "" || bcoMobile.isEmpty() || bcoMobile.equalsIgnoreCase("null") || !bcoMobileMatcher.matches()) {
                logger.error("Improper BCO Mobile Number");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper BCO Mobile Number") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (contactNumbr == null || contactNumbr == "" || contactNumbr.isEmpty() || contactNumbr.equalsIgnoreCase("null") || !contactNumbrMatcher.matches()) {
                logger.error("Improper Contact Mobile Number");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  Contact Mobile Number") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (bcoPin == null || bcoPin == "" || bcoPin.isEmpty() || bcoPin.equalsIgnoreCase("null") || !bcoPinMatcher.matches()) {
                logger.error("Improper BCO Pin");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  BCO Pin") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (serviceType == null || serviceType == "" || serviceType.isEmpty() || serviceType.equalsIgnoreCase("null")) {
                logger.error("Improper Service Type");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  Service Type") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (rc_Operator == null || rc_Operator == "" || rc_Operator.isEmpty() || rc_Operator.equalsIgnoreCase("null")) {
                logger.error("Improper Recharge Operator");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  Recharge Operator") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (rc_Type == null || rc_Type == "" || rc_Type.isEmpty() || rc_Type.equalsIgnoreCase("null")) {
                logger.error("Improper Recharge Type");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  Recharge Type") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (rc_Numbr == null || rc_Numbr == "" || rc_Numbr.isEmpty() || rc_Numbr.equalsIgnoreCase("null") || !rcNumberMatcher.matches()) {
                logger.error("Improper Recharge Number");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  Recharge Number") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (rc_Amount == null || rc_Amount == "" || rc_Amount.isEmpty() || rc_Amount.equalsIgnoreCase("null") || !rcAmountMatcher.matches()) {
                logger.error("Improper Recharge Amount");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  Recharge Amount") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else if (channel == null || channel == "" || channel.isEmpty() || channel.equalsIgnoreCase("null") || (!channel.equalsIgnoreCase("GPRS") && !channel.equalsIgnoreCase("WEB"))) {
                logger.error("Improper Channel");
                out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper  Recharge Channel") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            }

            try {
                logger.info("Sessions in static:" + StaticClass.UIDMAP);
                if (rc_Numbr != null && StaticClass.UIDMAP.put(rc_Numbr, Thread.currentThread()) != null) {
                    logger.info("Duplicate request");
                    Thread.sleep(20000);
                    StaticClass.UIDMAP.remove(rc_Numbr);
                    out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("S5") + "</STATUS><REASON>" + Base64Coder.encodeString("Transaction is in process") + "</REASON></SUBKTPGATEWAY>");
                    return mapping.findForward("");
                }
            } catch (Exception e) {
                logger.error("Exception while checking static table:" + e.getMessage());
            }


            // Verifing bco details and float amount

            String verifyRes = dtoObj.verifyRechargeDetails(bcoMobile, bcoPin, rc_Numbr, serviceType, rc_Amount, contactNumbr, logger);

            // If success then making recharge

            if (verifyRes.equalsIgnoreCase("success")) {
                ArrayList respList = dtoObj.makeRecharge(serviceType, rc_Operator, rc_Numbr, rc_Amount, bcoMobile, rc_Type, channel, contactNumbr, logger);

                out.print("<SUBKTPGATEWAY>"
                        + "<BCOMOBILE>" + resq_Map.get("BCOMOBILE").toString() + "</BCOMOBILE>"
//                        + "<BCOPIN>" + resq_Map.get("BCOPIN").toString() + "</BCOPIN>"
                        + "<SERVICETYPE>" + resq_Map.get("SERVICETYPE").toString() + "</SERVICETYPE>"
                        + "<RECHARGE_OPERATOR>" + resq_Map.get("RECHARGE_OPERATOR").toString() + "</RECHARGE_OPERATOR>"
                        + "<RECHARGE_TYPE>" + resq_Map.get("RECHARGE_TYPE").toString() + "</RECHARGE_TYPE>"
                        + "<RECHARGE_NUMBER>" + resq_Map.get("RECHARGE_NUMBER").toString() + "</RECHARGE_NUMBER>"
                        + "<RECHARGE_AMOUNT>" + resq_Map.get("RECHARGE_AMOUNT").toString() + "</RECHARGE_AMOUNT>"
                        + "<CHANNEL>" + resq_Map.get("CHANNEL").toString() + "</CHANNEL>"
                        + "<CONTACT_NUMBER>" + resq_Map.get("CONTACT_NUMBER").toString() + "</CONTACT_NUMBER>"
                        + "<TRANSACTION_ID>" + Base64Coder.encodeString(respList.get(0).toString()) + "</TRANSACTION_ID>"
                        + "<TRANSACTION_DATETIME>" + Base64Coder.encodeString((respList.get(5) == null) ? null : respList.get(5).toString()) + "</TRANSACTION_DATETIME>"
                        + "<SUBKID>" + ((respList.get(3) == null) ? Base64Coder.encodeString("null") : Base64Coder.encodeString((respList.get(3) == null) ? null : respList.get(3).toString())) + "</SUBKID>"
                        + "<ENROLL>" + ((respList.get(4) == null) ? Base64Coder.encodeString("null") : Base64Coder.encodeString(respList.get(4).toString())) + "</ENROLL>"
                        + "<STATUS>" + ((respList.get(1) == null) ? Base64Coder.encodeString("null") : Base64Coder.encodeString(respList.get(1).toString())) + "</STATUS>"
                        + "<REASON>" + ((respList.get(2) == null) ? Base64Coder.encodeString("null") : Base64Coder.encodeString(respList.get(2).toString())) + "</REASON>"
                        + "</SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else {
                out.print("<SUBKTPGATEWAY>"
                        + "<BCOMOBILE>" + resq_Map.get("BCOMOBILE").toString() + "</BCOMOBILE>"
//                        + "<BCOPIN>" + resq_Map.get("BCOPIN").toString() + "</BCOPIN>"
                        + "<SERVICETYPE>" + resq_Map.get("SERVICETYPE").toString() + "</SERVICETYPE>"
                        + "<RECHARGE_OPERATOR>" + resq_Map.get("RECHARGE_OPERATOR").toString() + "</RECHARGE_OPERATOR>"
                        + "<RECHARGE_TYPE>" + resq_Map.get("RECHARGE_TYPE").toString() + "</RECHARGE_TYPE>"
                        + "<RECHARGE_NUMBER>" + resq_Map.get("RECHARGE_NUMBER").toString() + "</RECHARGE_NUMBER>"
                        + "<RECHARGE_AMOUNT>" + resq_Map.get("RECHARGE_AMOUNT").toString() + "</RECHARGE_AMOUNT>"
                        + "<CHANNEL>" + resq_Map.get("CHANNEL").toString() + "</CHANNEL>"
                        + "<CONTACT_NUMBER>" + resq_Map.get("CONTACT_NUMBER").toString() + "</CONTACT_NUMBER>"
                        + "<TRANSACTION_ID></TRANSACTION_ID>"
                        + "<TRANSACTION_DATETIME></TRANSACTION_DATETIME>"
                        + "<SUBKID></SUBKID>"
                        + "<ENROLL></ENROLL>"
                        + "<STATUS>" + Base64Coder.encodeString("201") + "</STATUS>"
                        + "<REASON>" + ((verifyRes == null) ? Base64Coder.encodeString("null") : Base64Coder.encodeString(verifyRes)) + "</REASON>"
                        + "</SUBKTPGATEWAY>");
                return mapping.findForward("");
            }

        } catch (Exception e) {
            out.print("<SUBKTPGATEWAY><BCOMOBILE></BCOMOBILE><BCOPIN></BCOPIN><SERVICETYPE></SERVICETYPE><RECHARGE_OPERATOR></RECHARGE_OPERATOR><RECHARGE_TYPE></RECHARGE_TYPE><RECHARGE_NUMBER></RECHARGE_NUMBER><RECHARGE_AMOUNT></RECHARGE_AMOUNT><CHANNEL></CHANNEL><CONTACT_NUMBER></CONTACT_NUMBER><TRANSACTION_ID></TRANSACTION_ID><SUBKID></SUBKID><ENROLL></ENROLL><TRANSACTION_DATETIME></TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Internal Exception occured, Kindly try after some time") + "</REASON></SUBKTPGATEWAY>");
            logger.error("Exception occured at solletDTO_Recharge_Req " + e);
        } finally {
            if (rc_Numbr != null) {
                StaticClass.UIDMAP.remove(rc_Numbr);
            }
            out.close();
            dtoObj.closeDBConnections();


        }
        return mapping.findForward("");
    }

    public ActionForward solletDTO_LastTransDetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        PrintWriter out = response.getWriter();
        SolletDTO_Mapping_DAO daoObj = new SolletDTO_Mapping_DAO();
        try {
            logger = log.getLogger(SolletDTO_Mapping_Action.class);
            logger.info("Reached solletDTO_LastTrans method");
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap resq_Map = parser.parseByDom(iStrm);

            String rc_Numbr = "";
            Pattern rcNumberPattern = Pattern.compile("\\d{10,20}");

            try {
                rc_Numbr = Base64Coder.decodeString(resq_Map.get("RECHARGE_NUMBER").toString());
            } catch (Exception e) {
                logger.error(e);
                out.print("<SUBKTPGATEWAY><RECHARGE_NUMBER>" + resq_Map.get("RECHARGE_NUMBER").toString() + "</RECHARGE_NUMBER><TRANSACTION_ID></TRANSACTION_ID><STATUS>" + Base64Coder.encodeString("205") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper Encoder Format") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            }
            Matcher rcNumberMatcher = rcNumberPattern.matcher(rc_Numbr);
            if (rc_Numbr == null || rc_Numbr == "" || rc_Numbr.isEmpty() || rc_Numbr.equalsIgnoreCase("null") || !rcNumberMatcher.matches()) {
                logger.error("Improper Recharge Number");
                out.print("<SUBKTPGATEWAY><RECHARGE_NUMBER>" + resq_Map.get("RECHARGE_NUMBER").toString() + "</RECHARGE_NUMBER><TRANSACTION_ID></TRANSACTION_ID><STATUS>" + Base64Coder.encodeString("204") + "</STATUS><REASON>" + Base64Coder.encodeString("Improper Subscriber Id") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            }

            ArrayList list = daoObj.lastTransId(rc_Numbr, logger);
            if (list.size() > 0) {
                list.add(7, rc_Numbr);
                out.print("<SUBKTPGATEWAY><RECHARGE_NUMBER>" + resq_Map.get("RECHARGE_NUMBER").toString() + "</RECHARGE_NUMBER><RECHARGE_AMOUNT>" + Base64Coder.encodeString((String) list.get(4)) + "</RECHARGE_AMOUNT><TRANSACTION_ID>" + Base64Coder.encodeString((String) list.get(0)) + "</TRANSACTION_ID><TRANSACTION_DATETIME>" + Base64Coder.encodeString((String) list.get(6)) + "</TRANSACTION_DATETIME><STATUS>" + Base64Coder.encodeString("0") + "</STATUS><REASON>" + Base64Coder.encodeString(daoObj.getlastTransDetails(list, logger)) + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            } else {
                logger.info("No records found for number " + rc_Numbr);
                out.print("<SUBKTPGATEWAY><RECHARGE_NUMBER></RECHARGE_NUMBER><TRANSACTION_ID></TRANSACTION_ID><STATUS>" + Base64Coder.encodeString("201") + "</STATUS><REASON>" + Base64Coder.encodeString("No recharge information found") + "</REASON></SUBKTPGATEWAY>");
                return mapping.findForward("");
            }


        } catch (Exception e) {
            logger.error("Exception occured at solletDTO_LastTransDetails() " + e);
            out.print("<SUBKTPGATEWAY><RECHARGE_NUMBER></RECHARGE_NUMBER><STATUS>" + Base64Coder.encodeString("201") + "</STATUS><REASON>" + Base64Coder.encodeString("Internal Exception, Kindly try after some time") + "</REASON></SUBKTPGATEWAY>");
        } finally {
            out.close();
            daoObj.closeDBConnections();
        }
        return mapping.findForward("");
    }
}
