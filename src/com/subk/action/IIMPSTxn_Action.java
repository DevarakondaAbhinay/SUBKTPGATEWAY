package com.subk.action;

import com.subk.dao.IIMPS_Dao;
import com.subk.dao.StanDao;
import com.subk.form.IIMPS_RegForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.validator.IIMPS_Validator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

public class IIMPSTxn_Action extends DispatchAction {

    private Log log = new Log();
    private Logger logger = this.log.getLogger(IIMPSTxn_Action.class);

    public ActionForward processTxn(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger.info("##### IIMPS Transaction #######");
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String amount = null;
        String serviceType = null;
        PrintWriter out = null;
//    String frequency = null;
        IIMPS_Dao iimpsDao = new IIMPS_Dao();
        StanDao sDao=new StanDao();
        HashMap respHM = new HashMap();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap map = pis.parseByDom(is);
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE").toString());
                this.logger.info("BcoMobile:" + bcoMobile);
                bcoPin = Base64Coder.decodeString(map.get("BCO_PIN").toString());
//                System.out.println("bcoPin:" + bcoPin);
                cusMobile = Base64Coder.decodeString(map.get("SOURCE_CUST_MOBILE").toString());
                this.logger.info("cusMobile:" + cusMobile);
                amount = Base64Coder.decodeString(map.get("TRANS_AMOUNT").toString());
                this.logger.info("amount:" + amount);
                serviceType = Base64Coder.decodeString(map.get("SERVICE_TYPE").toString());
                this.logger.info("serviceType:" + serviceType);
//        frequency = Base64Coder.decodeString(map.get("FREQUENCY").toString());
//        this.logger.info("frequency:" + frequency);
            } catch (Exception e) {
                ParseInputStream pis;
                e.printStackTrace();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Parameters missing");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            respHM.put("BCOMOBILE", bcoMobile);
            respHM.put("CUSMOBILE", cusMobile);
            respHM.put("TRANSAMT", amount);
            respHM.put("SERVICE_TYPE", serviceType);
//      respHM.put("FREQUENCY", frequency);
            respHM.put("TRANSTYPE", "REGISTRATION");

            if ((serviceType == null) || (!serviceType.equalsIgnoreCase(Constants.IIMPS_TXN))) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Invalid Service type");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            IIMPS_Validator validations = new IIMPS_Validator();
           
            
            
            if(!validations.isValidBcoProfile(bcoMobile, bcoPin)){
                 respHM.put("STATUS", "S5");
                respHM.put("REASON", validations.getReason());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            HashMap cusValidationHM = validations.validateCustomerProfile(cusMobile, bcoMobile);
            this.logger.info("Validation response of cus_profile:" + cusValidationHM);
            String cusVStatus = String.valueOf(cusValidationHM.get("STATUS"));
            ActionForward localActionForward2;
            if (!"00".equalsIgnoreCase(cusVStatus)) {
                respHM.put("STATUS", cusVStatus);
                respHM.put("REASON", cusValidationHM.get("REASON").toString());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            
            if(!validations.isValidCustomerMapping(cusMobile, bcoMobile)){
                 respHM.put("STATUS", "S5");
                respHM.put("REASON", validations.getReason());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }
            
            if (!validations.validateAmount(amount)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", validations.getReason());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            String bcoID =String.valueOf(iimpsDao.getBcoId(bcoMobile));
            String bcoBank = iimpsDao.getBCOBank(bcoMobile);
            String bankID = iimpsDao.getBankId(bcoBank);

            this.logger.info("Bco Id:" + bcoID);
            this.logger.info("bcoBank:" + bcoBank);
            this.logger.info("bankID:" + bankID);

            respHM.put("BCOID", bcoID);
            respHM.put("BANK", bcoBank);

          
            
            if(!validations.isBcoHaveValidFloat(Integer.valueOf(bcoID), Float.valueOf(amount), Constants.DEC_FLOAT_FLAG)){
                 respHM.put("STATUS", "S5");
                respHM.put("REASON", validations.getReason());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }
            
            
            

            if (!validations.isRegisteredCustomer(cusMobile)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Not registered to IIMPS");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            String ucid = formatter.format(new Date());
            this.logger.info("UCID:" + ucid);
            String transDateTime = ucid.substring(0, 14);
            this.logger.info("transDateTime:" + transDateTime);
            respHM.put("TRANSDATETIME", transDateTime);
            
            long stan = sDao.getStan(bankID);

            this.logger.info("STAN:" + stan);

            long transID = iimpsDao.storeTxnDetailsUpdateFloat(String.valueOf(stan), bcoID, ucid, amount, serviceType, cusMobile, bcoBank);
            this.logger.info("TransID:" + transID);
            respHM.put("TRANSID", Long.valueOf(transID));
            if (transID == 0L) {
                String status = iimpsDao.getReason();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", status);
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            String cusName = iimpsDao.getCusName(cusMobile);
            this.logger.info("Customer Name:" + cusName);
            respHM.put("CUSNAME", cusName);

            /*  boolean regStatus = dao.storeRegDetails(cusMobile, Float.valueOf(amount).floatValue(), "Pending", transID, stan, frequency);
             String status;
             if (!regStatus) {
             status = dao.getReason();
             respHM.put("STATUS", "S5");
             respHM.put("REASON", status);
             out.print(formResponse(respHM));
             return mapping.findForward("");
             }
             */
            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");

            out.print(formResponse(respHM));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            e.printStackTrace();
            respHM.put("STATUS", "S5");
            respHM.put("REASON", "Unable to process");

            out.print(formResponse(respHM));
            return mapping.findForward("");
        } finally {
            
                iimpsDao.closeDBConnections();
                sDao.closeDBConnections();
            
            this.logger.info("----------- END --------------");
        }
    }

    public ActionForward fetchCustDetails(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger.info("##### IIMPS Customer Details #######");
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        PrintWriter out = null;
//    String frequency = null;
        IIMPS_Dao dao = null;
        HashMap respHM = new HashMap();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap map = pis.parseByDom(is);
                bcoMobile = Base64Coder.decodeString(map.get("BCO_MOBILE").toString());
                this.logger.info("BcoMobile:" + bcoMobile);
                bcoPin = Base64Coder.decodeString(map.get("BCO_PIN").toString());
//                System.out.println("bcoPin:" + bcoPin);
                cusMobile = Base64Coder.decodeString(map.get("SOURCE_CUST_MOBILE").toString());
                this.logger.info("cusMobile:" + cusMobile);
            } catch (Exception e) {
                ParseInputStream pis;
                e.printStackTrace();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Parameters missing");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }
            respHM.put("BCOMOBILE", bcoMobile);
            respHM.put("CUSMOBILE", cusMobile);
            respHM.put("TRANSTYPE", "REGISTRATION");
            IIMPS_Validator validations = new IIMPS_Validator();
            HashMap bcValidationHM = validations.validateBCProfile(bcoMobile, bcoPin);
            this.logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                respHM.put("STATUS", bcVStatus);
                respHM.put("REASON", bcValidationHM.get("REASON").toString());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }
            HashMap cusValidationHM = validations.validateCustomerProfile(cusMobile, bcoMobile);
            this.logger.info("Validation response of cus_profile:" + cusValidationHM);
            String cusVStatus = String.valueOf(cusValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(cusVStatus)) {
                respHM.put("STATUS", cusVStatus);
                respHM.put("REASON", cusValidationHM.get("REASON").toString());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }
            IIMPS_Dao iIMPSDao = new IIMPS_Dao();
            IIMPS_RegForm iimpsForm = iIMPSDao.loadIIMPSCustomer(cusMobile);
            if (iimpsForm == null) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Customer is not registered");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }
            String termAmt = iimpsForm.getAmount();
            logger.info("termAmt:" + termAmt);
            String status = iimpsForm.getStatus();
            logger.info("status:" + status);
            if (!"Active".equalsIgnoreCase(status)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Invalid registration status " + status);
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }
            BigDecimal bd = new BigDecimal(termAmt);
            int tAmt = bd.intValue();
            respHM.put("TRANSAMT", tAmt);
            String cusName = iIMPSDao.getCusName(cusMobile);
            this.logger.info("Customer Name:" + cusName);
            respHM.put("CUSNAME", cusName);
            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            out.print(formResponse(respHM));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            e.printStackTrace();
            respHM.put("STATUS", "S5");
            respHM.put("REASON", "Unable to process");
            out.print(formResponse(respHM));
            return mapping.findForward("");
        } finally {
            try {
                dao.closeDBConnections();
            } catch (Exception e) {
            }
            this.logger.info("----------- END --------------");
        }
    }

    public String formResponse(HashMap map) {
        String xml = "";
        xml = xml + "<SUBK_GATEWAY>";
        xml = xml + "<BCOID>" + map.get("BCOID") + "</" + "BCOID" + ">";
        xml = xml + "<BCOMOBILE>" + map.get("BCOMOBILE") + "</" + "BCOMOBILE" + ">";
        xml = xml + "<TRANSID>" + map.get("TRANSID") + "</" + "TRANSID" + ">";
        xml = xml + "<CUSMOBILE>" + map.get("CUSMOBILE") + "</" + "CUSMOBILE" + ">";
        xml = xml + "<CUSNAME>" + map.get("CUSNAME") + "</" + "CUSNAME" + ">";
        xml = xml + "<TRANSTYPE>" + map.get("TRANSTYPE") + "</" + "TRANSTYPE" + ">";
        xml = xml + "<SERVICE_TYPE>" + map.get("SERVICE_TYPE") + "</" + "SERVICE_TYPE" + ">";
        xml = xml + "<TRANSAMT>" + map.get("TRANSAMT") + "</" + "TRANSAMT" + ">";
        xml = xml + "<TRANSDATETIME>" + map.get("TRANSDATETIME") + "</" + "TRANSDATETIME" + ">";
        xml = xml + "<BANK>" + map.get("BANK") + "</" + "BANK" + ">";
        xml = xml + "<CUSTACCNO>" + map.get("CUSTACCNO") + "</" + "CUSTACCNO" + ">";
        xml = xml + "<BALANCE>" + map.get("BALANCE") + "</" + "BALANCE" + ">";
        xml = xml + "<FREQUENCY>" + map.get("FREQUENCY") + "</" + "FREQUENCY" + ">";
        xml = xml + "<STATUS>" + map.get("STATUS") + "</" + "STATUS" + ">";
        xml = xml + "<REASON>" + map.get("REASON") + "</" + "REASON" + ">";
        xml = xml + "<REMARKS>" + map.get("REMARKS") + "</" + "REMARKS" + ">";
        xml = xml + "</SUBK_GATEWAY>";
        this.logger.info("Response:" + xml);
        return xml;
    }
}