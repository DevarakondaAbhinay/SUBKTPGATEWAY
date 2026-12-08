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
import org.bouncycastle.util.encoders.Base64;

public class IIMPSReg_Action extends DispatchAction {

    private Log log = new Log();
    private Logger logger = this.log.getLogger(IIMPSReg_Action.class);

    public ActionForward register(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger.info("##### IMPS Registration #######");
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String amount = null;
        String serviceType = null;
        PrintWriter out = null;
        String frequency = null;

        HashMap respHM = new HashMap();
        StanDao sdao = new StanDao();
        IIMPS_Dao dao = new IIMPS_Dao();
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
                frequency = Base64Coder.decodeString(map.get("FREQUENCY").toString());
                this.logger.info("frequency:" + frequency);
            } catch (Exception e) {
                ParseInputStream pis;
                e.printStackTrace();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Parameters missing");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            if (bcoMobile == null || bcoPin == null || cusMobile == null || amount == null || serviceType == null || frequency == null) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Parameter missing");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            respHM.put("BCOMOBILE", bcoMobile);
            respHM.put("CUSMOBILE", cusMobile);
            respHM.put("TRANSAMT", amount);
            respHM.put("SERVICE_TYPE", serviceType);
            respHM.put("FREQUENCY", frequency);
            respHM.put("TRANSTYPE", "REGISTRATION");

            if ((serviceType == null) || (!serviceType.equalsIgnoreCase(Constants.IIMPS_REG))) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Invalid Service type");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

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
            ActionForward localActionForward2;
            if (!"00".equalsIgnoreCase(cusVStatus)) {
                respHM.put("STATUS", cusVStatus);
                respHM.put("REASON", cusValidationHM.get("REASON").toString());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            if (!validations.validateAmount(amount)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", validations.getReason());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            int bcoID = dao.getBcoId(bcoMobile);
            String bcoBank = dao.getBCOBank(bcoMobile);
            String bankID = dao.getBankId(bcoBank);

            this.logger.info("Bco Id:" + bcoID);
            this.logger.info("bcoBank:" + bcoBank);
            this.logger.info("bankID:" + bankID);

            respHM.put("BCOID", bcoID);
            respHM.put("BANK", bcoBank);

            HashMap floatValidationHM = validations.validateBCOFloat(Integer.valueOf(bcoID).intValue(), Float.valueOf(amount).floatValue(), "DEC");
            this.logger.info("Validation response of bco_float:" + floatValidationHM);
            String floatVStatus = String.valueOf(floatValidationHM.get("STATUS"));
            ActionForward localActionForward3;
            if (!"00".equalsIgnoreCase(floatVStatus)) {
                respHM.put("STATUS", floatVStatus);
                respHM.put("REASON", floatValidationHM.get("REASON").toString());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            if (validations.isRegisteredCustomer(cusMobile)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Already registered for IIMPS");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            String ucid = formatter.format(new Date());
            this.logger.info("UCID:" + ucid);
            String transDateTime = ucid.substring(0, 14);
            this.logger.info("transDateTime:" + transDateTime);
            respHM.put("TRANSDATETIME", transDateTime);

            long stan = sdao.getStan(bankID);

            this.logger.info("STAN:" + stan);

            long transID = dao.storeTxnDetailsUpdateFloat(String.valueOf(stan), String.valueOf(bcoID), ucid, amount, serviceType, cusMobile, bcoBank);
            this.logger.info("TransID:" + transID);
            respHM.put("TRANSID", Long.valueOf(transID));
            if (transID == 0L) {
                String status = dao.getReason();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", status);
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            String cusName = dao.getCusName(cusMobile);
            this.logger.info("Customer Name:" + cusName);
            respHM.put("CUSNAME", cusName);

            boolean regStatus = dao.storeRegDetails(cusMobile, Float.valueOf(amount).floatValue(), "Pending", transID, stan, frequency);
            String status;
            if (!regStatus) {
                status = dao.getReason();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", status);
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");

            out.print(formResponse(respHM));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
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

    public ActionForward refundReg(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger.info("##### IMPS Registration Refund #######");
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String amount = null;
        String serviceType = null;
        String fingerPrint = null;

        PrintWriter out = null;

        HashMap respHM = new HashMap();
        IIMPS_Dao dao = new IIMPS_Dao();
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

                serviceType = Base64Coder.decodeString(map.get("SERVICE_TYPE").toString());
                this.logger.info("serviceType:" + serviceType);

                fingerPrint = map.get("BIO_DATA").toString();
                System.out.println("FP:" + fingerPrint);
            } catch (Exception e) {
                ParseInputStream pis;
                e.printStackTrace();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Parameters missing");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            this.logger.info("BcoMobile:" + bcoMobile);
            this.logger.info("cusMobile:" + cusMobile);
            this.logger.info("amount:" + amount);
            System.out.println("bcoPin:" + bcoPin);
            this.logger.info("serviceType:" + serviceType);

            if (bcoMobile == null || bcoPin == null || cusMobile == null || serviceType == null || fingerPrint == null) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "parameter missing");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }



            if ((serviceType == null) || (!serviceType.equalsIgnoreCase(Constants.IIMPS_REG))) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Invalid Service type");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            respHM.put("BCOMOBILE", bcoMobile);
            respHM.put("CUSMOBILE", cusMobile);

            respHM.put("SERVICE_TYPE", serviceType);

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

            fingerPrint = new String(Base64.encode(fingerPrint.getBytes()));

            HashMap fpRespHM = validations.validateFingerPrint(cusMobile, fingerPrint);
            this.logger.info("Validation of finger print data response:" + fpRespHM);
            String fpValidationResp = String.valueOf(fpRespHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(fpValidationResp)) {
                respHM.put("STATUS", fpValidationResp);
                respHM.put("REASON", String.valueOf(fpRespHM.get("REASON")));
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            int bcoID = dao.getBcoId(bcoMobile);
            String bcoBank = dao.getBCOBank(bcoMobile);
            String bankID = dao.getBankId(bcoBank);

            this.logger.info("Bco Id:" + bcoID);
            this.logger.info("bcoBank:" + bcoBank);
            this.logger.info("bankID:" + bankID);

            respHM.put("BCOID", bcoID);
            respHM.put("BANK", bcoBank);

            if (!validations.canBeRefunded(cusMobile)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", validations.getReason());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            String cusName = dao.getCusName(cusMobile);
            this.logger.info("Customer Name:" + cusName);
            respHM.put("CUSNAME", cusName);

            IIMPS_RegForm regForm = dao.loadIIMPSCustomer(cusMobile);
            respHM.put("TRANSID", regForm.getTransID());

            respHM.put("TRANSAMT", regForm.getAmount());

            respHM.put("TRANSTYPE", "REFUND");

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            String ucid = formatter.format(new Date());
            this.logger.info("UCID:" + ucid);
            String transDateTime = ucid.substring(0, 14);
            this.logger.info("transDateTime:" + transDateTime);
            respHM.put("TRANSDATETIME", transDateTime);
            ActionForward localActionForward5;
            if (!dao.refundReg(String.valueOf(bcoID), cusMobile)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", dao.getReason());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");

            out.print(formResponse(respHM));
            return mapping.findForward("");
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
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

    public ActionForward regStatusEnquiry(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        this.logger.info("##### IMPS Registration status enquiry #######");
        String bcoMobile = null;
        String bcoPin = null;
        String cusMobile = null;
        String serviceType = null;
        IIMPS_Dao dao = new IIMPS_Dao();
        PrintWriter out = null;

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
                serviceType = Base64Coder.decodeString(map.get("SERVICE_TYPE").toString());
                this.logger.info("serviceType:" + serviceType);
            } catch (Exception e) {
                ParseInputStream pis;
                e.printStackTrace();
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Parameters missing");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            if ((serviceType == null) || (!serviceType.equalsIgnoreCase(Constants.IIMPS_REG))) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Invalid Service type");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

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
            ActionForward localActionForward2;
            if (!"00".equalsIgnoreCase(cusVStatus)) {
                respHM.put("STATUS", cusVStatus);
                respHM.put("REASON", cusValidationHM.get("REASON").toString());
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }

            if (!validations.isRegisteredCustomer(cusMobile)) {
                respHM.put("STATUS", "S5");
                respHM.put("REASON", "Registration is not done for this customer");
                out.print(formResponse(respHM));
                return mapping.findForward("");
            }


            IIMPS_RegForm regForm = dao.loadIIMPSCustomer(cusMobile);
            String custStatus = regForm.getStatus();
            String remarks = regForm.getRemarks();

            String cusName = dao.getCusName(cusMobile);
            this.logger.info("Customer Name:" + cusName);
            respHM.put("CUSNAME", cusName);

            respHM.put("STATUS", "00");
            respHM.put("REASON", custStatus);
            respHM.put("REMARKS", remarks);

            out.print(formResponse(respHM));
            return mapping.findForward("");
        } catch (Exception e) {
            HashMap bcValidationHM;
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