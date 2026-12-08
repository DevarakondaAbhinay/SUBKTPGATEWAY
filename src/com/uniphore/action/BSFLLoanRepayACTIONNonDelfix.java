/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.action;

import com.subk.dao.BSFLLoanRecoveryDao;
import com.subk.dao.SmsDao;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.SMS;
import com.subk.validator.BSFLLoanRecoveryValidator;
import com.uniphore.base64Coder.Base64Coder;
//import com.uniphore.common.BcoCommCalc;
import com.uniphore.util.XMLParser;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author RAMAKRISHNA
 */
public class BSFLLoanRepayACTIONNonDelfix extends org.apache.struts.actions.DispatchAction {

    /*
     * forward name="success" path=""
     */
    public final String serviceType = Constants.pfLoanRecovery_Type;
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;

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
    //@Override
    public ActionForward GetBSFLLoandetails(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        //Following line are added by Ramakrishna
        logger = log.getLogger(BSFLLoanRepayACTIONNonDelfix.class);
        logger.info("------GetBSFLLoandetails() in BSFLLoanRepayACTIONNonDelfix--------");
        logger.info("Service type:" + serviceType);
        // end
        PrintWriter out = response.getWriter();
        BSFLLoanRecoveryDao bsflDao = new BSFLLoanRecoveryDao();
        try {
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap responseHash = parser.parseByDom(iStrm);
            String skoMobile = responseHash.get("SKOMOBILENO").toString();
            String skoPin = responseHash.get("SKOPIN").toString();
            String loanNumber = responseHash.get("LOAN_NUMBER").toString();
            String center_Code = responseHash.get("CENTERCODE").toString();
            if (skoMobile.length() == 0) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>SKO Mobile NO Is Missing</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            } else if (skoPin.length() == 0) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>SKO Pin Is Missing</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            } else if (loanNumber.length() == 0) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>Loan No Is Missing</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            } else if (center_Code.length() == 0) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>Center Code Is Missing</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }
            try {
                skoMobile = Base64Coder.decodeString(skoMobile);
                skoPin = Base64Coder.decodeString(skoPin);
                loanNumber = Base64Coder.decodeString(loanNumber);
                center_Code = Base64Coder.decodeString(center_Code);
            } catch (Exception e) {
                logger.info("Exception:" + e.getMessage());
                String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>ERROR ON DECODING INPUT DATA:" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }
            logger.info("SKOMobile: " + skoMobile);
            logger.info("SKOPin: " + skoPin);
            logger.info("LoanNumber:" + loanNumber);
            logger.info("Center code:" + center_Code);
            if (skoMobile.length() != 10) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>SKO Mobile NO Is Not Valid</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");

            } else if (skoPin.length() != 4) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>SKO Pin Is NOt Valid</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }

            BSFLLoanRecoveryValidator tValidator = new BSFLLoanRecoveryValidator();
            if (!tValidator.isValidBcoProfile(skoMobile, skoPin)) {
                out.print("<SUBK_TPGATEWAY><STATUS>02</STATUS><REASON>BCO Authentication Failed</REASON></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }




            HashMap loanDets = bsflDao.getPFloanDetails(loanNumber, center_Code);
            if (loanDets == null) {
                String resp = "<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>Loan details not found</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }


            String unitNo = (String) loanDets.get("UnitNo");
            String unitName = (String) loanDets.get("UnitName");
            String custName = (String) loanDets.get("CustName");
            String loanNo = (String) loanDets.get("LoanNo");
            //String shAmt = (String) loanDets.get("ScheduledAmt");//changed for Suryoday 
            String shAmt = (String) loanDets.get("OutstandingAmt");
            String custMob = (String) loanDets.get("MobileNo");
            String bcoid = (String) loanDets.get("BCO_ID");

            int bco_id = bsflDao.getBcoId(skoMobile);

            if (bco_id != Integer.valueOf(bcoid)) {
                String resp = "<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>Loan number is not mapped to BC</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }


            logger.info("Loan details are exist for " + custName);


            String output = "<SUBK_TPGATEWAY>"
                    + "<CUSNAME>" + custName + "</CUSNAME>"
                    + "<CUSTMOB>" + custMob + "</CUSTMOB>"
                    + "<STATUS>00</STATUS>"
                    + "<LOAN_AMOUNT>" + shAmt + "</LOAN_AMOUNT>"
                    + "<LOAN_NUMBER>" + loanNumber + "</LOAN_NUMBER>"
                    + "<CENTERCODE>" + center_Code + "</CENTERCODE>"
                    + "<REASON>SUCCESS</REASON>"
                    + "</SUBK_TPGATEWAY>";
            logger.info("Response for loan details fetching:\n" + output);
            out.print(output);
            return mapping.findForward("");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            logger.info("Exception:" + e.getMessage());
            String resp = "<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
            logger.info(resp);
            out.print(resp);
            return mapping.findForward("");
        } finally {
            bsflDao.closeDBConnections();
        }
    }

    public ActionForward BSFLLoandetailsSubmit(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        logger = log.getLogger(BSFLLoanRepayACTIONNonDelfix.class);
        logger.info("------BSFLLoandetailsSubmit() in BSFLLoanRepayACTIONNonDelfix--------");
        logger.info("Service type:" + serviceType);
        PrintWriter out = response.getWriter();
        BSFLLoanRecoveryDao bsflDao = new BSFLLoanRecoveryDao();
        try {
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap responseHash = parser.parseByDom(iStrm);
            String skoMobile = responseHash.get("SKOMOBILENO").toString();
            String skoPin = responseHash.get("SKOPIN").toString();
            String loanNumber = responseHash.get("LOAN_NUMBER").toString();
            String loanAmount = responseHash.get("LOAN_AMOUNT").toString();
            String channel_type = responseHash.get("CHANNEL").toString();
            String Center_Code = responseHash.get("CENTERCODE").toString();
            String cusName = responseHash.get("CUSNAME").toString();
            ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
            try {
                skoMobile = Base64Coder.decodeString(skoMobile);
                skoPin = Base64Coder.decodeString(skoPin);
                loanNumber = Base64Coder.decodeString(loanNumber);
                loanAmount = Base64Coder.decodeString(loanAmount);
                channel_type = Base64Coder.decodeString(channel_type);
                Center_Code = Base64Coder.decodeString(Center_Code);
                cusName = Base64Coder.decodeString(cusName);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                logger.info("Exception:" + e.getMessage());
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>ERROR ON DECODING INPUT DATA:" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }
            logger.info("Successfully decoded parameters");


            BSFLLoanRecoveryValidator tValidator = new BSFLLoanRecoveryValidator();
            if (!tValidator.isValidBcoProfile(skoMobile, skoPin)) {
                out.print("<SUBK_TPGATEWAY><STATUS>02</STATUS><REASON>BCO Authentication Failed</REASON></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }


            int bcoId = (bsflDao.getBcoId(skoMobile));
            float transAmt = Float.parseFloat(loanAmount);

            if (!tValidator.isBcoHaveValidFloat(bcoId, transAmt, Constants.DEC_FLOAT_FLAG)) {
                out.print("<SUBK_TPGATEWAY><STATUS>S5</STATUS><REASON>" + tValidator.getReason() + "</REASON></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }

            if (!tValidator.isTxnHaveproperTimegap(loanNumber, bcoId)) {
                out.print("<SUBK_TPGATEWAY><STATUS>S5</STATUS><REASON>" + rb.getString("BLRP.Inprocess_Reason_BLRP") + "</REASON></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }

            if (!tValidator.isBSFLoanTxnWithinLimits(loanNumber, (int) transAmt)) {
                out.print("<SUBK_TPGATEWAY><STATUS>S5</STATUS><REASON>" + tValidator.getReason() + "</REASON></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }


            String receiptNo = bsflDao.getBLRPseqno();
            logger.info("Receipt No:" + receiptNo);
            if (receiptNo == null) {
                out.print("<SUBK_TPGATEWAY><STATUS>S5</STATUS><REASON>" + bsflDao.getReason() + "</REASON></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }
            String dateTime = DateTimeUtil.getDateTime();
            logger.info("datetime:" + dateTime);
            String ucid = DateTimeUtil.getDateTimeMillisec();
            logger.info("ucid:" + ucid);
            String bcoBank = bsflDao.getBCOBank(skoMobile);
            logger.info("bcoBank:" + bcoBank);
            String remarks = cusName + "~" + Center_Code;
            long transId = bsflDao.insertTxnDetailsUpdateFloat("0", String.valueOf(bcoId), ucid, String.valueOf(transAmt), serviceType, loanNumber, "SUBK", "SUCCESS", Constants.DEC_FLOAT_FLAG, remarks);
            if (transId == 0) {
                out.print("<SUBK_TPGATEWAY><STATUS>S5</STATUS><REASON>" + bsflDao.getReason() + "</REASON></SUBK_TPGATEWAY>");
                return mapping.findForward("");
            }
            boolean updateFlag = bsflDao.insertBPTransaction(String.valueOf(bcoId), dateTime, "SUCCESS", transAmt, receiptNo, transId, loanNumber, serviceType);
            logger.info("BP Transaction update flag:" + updateFlag);
            String ctKey = "BLRP_SKO";
            updateFlag = bsflDao.addRecoveryComm(ctKey, skoMobile, String.valueOf(bcoId), String.valueOf(transId), dateTime, String.valueOf(transAmt));
            logger.info("BLRP_SKO  update flag:" + updateFlag);

            ctKey = "BLRP_SUBK";
            updateFlag = bsflDao.addRecoveryComm(ctKey, skoMobile, String.valueOf(bcoId), String.valueOf(transId), dateTime, String.valueOf(transAmt));
            logger.info("BLRP_SUBK update flag:" + updateFlag);
            String bcoName = bsflDao.getBCOBank(skoMobile);



            try {

                String outstandingAmt = bsflDao.getPFloanOutstandingAmt(loanNumber, Center_Code);
                if (outstandingAmt != null) {
                    String mobile = bsflDao.getPFloanOutstandingAmt(loanNumber, Center_Code);
                    int remainAmt = (int) (Float.parseFloat(outstandingAmt) - transAmt);
                    Date d = new Date();
                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy hh:mm a");
                    String date = sdf.format(d);
                    SMS sms = new SMS();
                    String smsMsg = "Thank you, we have received a sum of Rs." + (int) transAmt + "/- towards your loan account " + loanNumber + " on " + date + ". The outstanding principal balance is now Rs. " + remainAmt + "/-";
                    logger.info(smsMsg);
                    sms.sendSMS(mobile, smsMsg);
                } else {
                    logger.info("Invalid Outstanding amount. Message not sent");
                }


            } catch (Exception e) {
                e.printStackTrace();
                logger.info("Sending SMS to Customer for BSFL loan recovery failed:" + e.getMessage());
            }


            String resp = "<SUBK_TPGATEWAY><STATUS>00</STATUS><REASON>Success</REASON><TRANSID>" + transId + "</TRANSID><TRANSDATETIME>" + dateTime + "</TRANSDATETIME><BCOID>" + bcoId + "</BCOID><BCONAME>" + bcoName + "</BCONAME><LOAN_NUMBER>" + loanNumber + "</LOAN_NUMBER><TRANSAMOUNT>" + transAmt + "</TRANSAMOUNT><RECEIPT_ID>" + receiptNo + "</RECEIPT_ID></SUBK_TPGATEWAY>";
            logger.info("Final Resposne:" + resp);
            out.print(resp);

            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
            logger.error(resp);
            out.print(resp);
            return mapping.findForward("");
        }
    }

    public ActionForward LSRLOANREQUEST(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        //Following line are added by Ramakrishna
        logger = log.getLogger(BSFLLoanRepayACTIONNonDelfix.class);
        logger.info("------LSRLOANREQUEST() in BSFLLoanRepayACTIONNonDelfix--------");
        logger.info("Service type:" + serviceType);
        // end
        PrintWriter out = response.getWriter();
        BSFLLoanRecoveryValidator bsflValidator = new BSFLLoanRecoveryValidator();
        BSFLLoanRecoveryDao bsflDao = null;
        try {
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap responseHash = parser.parseByDom(iStrm);

            String skoMobile = "";
            String skoPin = "";
            String loanNumber = "";
            String loanReqAmount = "";
            String villagePin = "";

            try {
                skoMobile = Base64Coder.decodeString(responseHash.get("SKOMOBILENO").toString());
                skoPin = Base64Coder.decodeString(responseHash.get("SKOPIN").toString());
                loanNumber = Base64Coder.decodeString(responseHash.get("LOAN_NUMBER").toString());
                loanReqAmount = Base64Coder.decodeString(responseHash.get("LOAN_REQ_AMOUNT").toString());
                villagePin = Base64Coder.decodeString(responseHash.get("VIL_PINCODE").toString());
            } catch (Exception e) {
                System.out.println(e.getMessage());
                logger.info("Exception:" + e.getMessage());
                String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>ERROR ON DECODING INPUT DATA:" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                return mapping.findForward("");
            }
            //BCO Validation

            if (!bsflValidator.isValidBcoProfile(skoMobile, skoPin)) {
                String resp = "<SUBK_TPGATEWAY><STATUS>S5</STATUS><REASON>BCO Authentication Failed</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }


            if (villagePin == null || villagePin == "" || villagePin.isEmpty() || villagePin.equalsIgnoreCase("null")) {
                String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>Village pincode not found</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                logger.info(resp);
                return mapping.findForward("");
            }

            if (villagePin.length() != 6) {
                String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>Improper Village PinCode, Must be 6 digit</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                logger.info(resp);
                return mapping.findForward("");
            }

            Pattern pattern = Pattern.compile("\\d{6}");
            Matcher matcher = pattern.matcher(villagePin);
            if (!matcher.matches()) {
                String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>Invalid Village PinCode</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            }

            bsflDao = new BSFLLoanRecoveryDao();
            if (bsflDao.getLsrVillageMap(villagePin) == null) {
                String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>Village PinCode not mapped to LSR</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                logger.info(resp);
                return mapping.findForward("");
            }


            if (!bsflDao.saveBSFLLoanRequest(loanNumber, loanReqAmount, skoMobile)) {
                String resp = "<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>LSR Request Failed</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                logger.info(resp);
                return mapping.findForward("");
            }


            String resp = "<SUBK_TPGATEWAY><STATUS>00</STATUS><REASON>LSR Request SUCCESS</REASON></SUBK_TPGATEWAY>";
            logger.info(resp);
            out.print(resp);
            return mapping.findForward("");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            logger.info("Exception:" + e.getMessage());
            String resp = "<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
            out.print(resp);
            logger.info(resp);
            return mapping.findForward("");
        }

    }

    /**
     *
     * Get the last 5 transaction information to the BCO
     *
     * @param mapping
     * @param form
     * @param request
     * @param response
     * @return
     * @throws Exception
     */
    public ActionForward LASTTRANSRPTREQ(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        PrintWriter out = response.getWriter();
        //Following line are added by Ramakrishna
        logger = log.getLogger(BSFLLoanRepayACTIONNonDelfix.class);
        logger.info("------LASTTRANSRPTREQ() in BSFLLoanRepayACTIONNonDelfix--------");
        logger.info("Service type:" + serviceType);
        // end
        // String skoMobile = "";
        //  String skoPin = "";
        BSFLLoanRecoveryDao bsflDao = null;
        try {

            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap responseHash = parser.parseByDom(iStrm);




            if (responseHash.get("SKOMOBILENO") == null || responseHash.get("SKOMOBILENO").toString().isEmpty() || responseHash.get("SKOMOBILENO").toString().equalsIgnoreCase("null")) {
                String resp = "<SUBK_TPGATEWAY>"
                        + "<STATUS>05</STATUS>"
                        + "<REASON>IMPROPER SKO MOBILE NUMBER</REASON>"
                        + "</SUBK_TPGATEWAY>";
                logger.info(resp);
                out.println(resp);
                return mapping.findForward("");
            }
            if (responseHash.get("SKOPIN") == null || responseHash.get("SKOPIN").toString().isEmpty() || responseHash.get("SKOPIN").toString().equalsIgnoreCase("null")) {
                String resp = "<SUBK_TPGATEWAY>"
                        + "<STATUS>05</STATUS>"
                        + "<REASON>IMPROPER SKO MOBILE NUMBER</REASON>"
                        + "</SUBK_TPGATEWAY>";
                logger.info(resp);
                out.println(resp);
                return mapping.findForward("");
            }
            String skoMobile = Base64Coder.decodeString(responseHash.get("SKOMOBILENO").toString());
            String skoPin = Base64Coder.decodeString(responseHash.get("SKOPIN").toString());


            if (skoMobile.length() != 10) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>SKO Mobile NO Is Not Valid</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                logger.info(resp);
                return mapping.findForward("");

            } else if (skoPin.length() != 4) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>SKO Pin Is NOt Valid</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                logger.info(resp);
                return mapping.findForward("");
            }


            BSFLLoanRecoveryValidator bsflValidator = new BSFLLoanRecoveryValidator();
            if (!bsflValidator.isValidBcoProfile(skoMobile, skoPin)) {
                String resp = "<SUBK_TPGATEWAY><STATUS>02</STATUS><REASON>" + bsflValidator.getReason() + "</REASON></SUBK_TPGATEWAY>";
                out.print(resp);
                logger.info(resp);
                return mapping.findForward("");
            }

            bsflDao = new BSFLLoanRecoveryDao();
            String res = bsflDao.getLastTransactions(skoMobile, serviceType);
            if (res != null && !res.isEmpty()) {
                String resp = "<SUBK_TPGATEWAY>"
                        + "<STATUS>00</STATUS>"
                        + "<REASON>SUCCESS</REASON>"
                        + "<RESULT>" + res + "</RESULT>"
                        + "</SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");
            } else {
                String resp = "<SUBK_TPGATEWAY><STATUS>04</STATUS><REASON>Improper BCO Mobile</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
            }
            return mapping.findForward("");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            String resp = "<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
            logger.info(resp);
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (bsflDao != null) {
                bsflDao.closeDBConnections();
            }
        }

    }

    /**
     * Send response to the bco To print the receipt of the particular
     * transaction ID
     *
     * @param mapping
     * @param form
     * @param request
     * @param response
     * @return
     * @throws Exception
     */
    public ActionForward LASTTRANSRPTRESP(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        PrintWriter out = response.getWriter();
        //Following line are added by Ramakrishna
        logger = log.getLogger(BSFLLoanRepayACTIONNonDelfix.class);
        logger.info("------LASTTRANSRPTRESP() in BSFLLoanRepayACTIONNonDelfix--------");
        logger.info("Service type:" + serviceType);
        BSFLLoanRecoveryDao bsflDao = null;
        String skoMobile = null;
        String tranId = null;

        try {
            InputStream iStrm = request.getInputStream();
            XMLParser parser = new XMLParser();
            HashMap responseHash = parser.parseByDom(iStrm);





            logger.info("ther transId is  " + responseHash.get("TRANSID"));
            if (responseHash.get("TRANSID") == null || responseHash.get("TRANSID").toString().isEmpty() || responseHash.get("TRANSID").toString().equalsIgnoreCase("null")) {
                String resp = "<SUBK_TPGATEWAY>"
                        + "<STATUS>05</STATUS>"
                        + "<REASON>IMPROPER TRANSACTION ID</REASON>"
                        + "</SUBK_TPGATEWAY>";
                out.println(resp);
                logger.info(resp);
                return mapping.findForward("");
            }

            if (responseHash.get("SKOMOBILENO") == null || responseHash.get("SKOMOBILENO").toString().isEmpty() || responseHash.get("SKOMOBILENO").toString().equalsIgnoreCase("null")) {
                String resp = "<SUBK_TPGATEWAY>"
                        + "<STATUS>05</STATUS>"
                        + "<REASON>IMPROPER SKO MOBILE NUMBER</REASON>"
                        + "</SUBK_TPGATEWAY>";
                logger.info(resp);
                out.println(resp);
                return mapping.findForward("");
            }

            skoMobile = Base64Coder.decodeString(responseHash.get("SKOMOBILENO").toString());
            logger.info("skoMobile:" + skoMobile);

            if (skoMobile.length() != 10) {
                String resp = "<SUBK_TPGATEWAY><STATUS>01</STATUS><REASON>SKO Mobile NO Is Not Valid</REASON></SUBK_TPGATEWAY>";
                logger.info(resp);
                out.print(resp);
                return mapping.findForward("");

            }

            tranId = Base64Coder.decodeString((String) responseHash.get("TRANSID"));
            bsflDao = new BSFLLoanRecoveryDao();
            HashMap hm = bsflDao.getTransDetails(tranId, skoMobile, serviceType);

            if (hm != null || !hm.isEmpty()) {
                String resp = "<SUBK_TPGATEWAY>"
                        + "<STATUS>00</STATUS>"
                        + "<REASON>SUCCESS</REASON>"
                        + "<SKONAME>" + hm.get("bcoName") + "</SKONAME>"
                        + "<SKOMOBILENO>" + hm.get("bcoMob") + "</SKOMOBILENO>"
                        + "<TRANSDATETIME>" + hm.get("transDate") + "</TRANSDATETIME>"
                        + "<TRANSAMT>" + hm.get("transAmt") + "</TRANSAMT>"
                        + "<TRANS_STATUS>" + hm.get("transStatus") + "</TRANS_STATUS>"
                        + "<TRANSID>" + hm.get("transId") + "</TRANSID>"
                        + "<BCOID>" + hm.get("bcoId") + "</BCOID>"
                        + "<LOANNUMBER>" + hm.get("loanNo") + "</LOANNUMBER>"
                        + "<CUSNAME>" + hm.get("cusName") + "</CUSNAME>"
                        + "<UNITCODE>" + hm.get("unitCode") + "</UNITCODE>"
                        + "<RECEIPT_ID>" + hm.get("receiptId") + "</RECEIPT_ID>"
                        + "</SUBK_TPGATEWAY>";
                logger.info("Transaction Response:" + resp);
                out.print(resp);
            } else {
                String resp = "<SUBK_TPGATEWAY>"
                        + "<STATUS>04</STATUS>"
                        + "<REASON>Failed due to internal Problem</REASON>"
                        + "</SUBK_TPGATEWAY>";
                logger.info(resp);
                out.println(resp);
            }
            return mapping.findForward("");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            String resp = "<SUBK_TPGATEWAY><STATUS>05</STATUS><REASON>" + e.getMessage() + "</REASON></SUBK_TPGATEWAY>";
            logger.info(resp);
            out.print(resp);
            return mapping.findForward("");
        } finally {
            if (bsflDao != null) {
                bsflDao.closeDBConnections();
            }
        }
    }
}
