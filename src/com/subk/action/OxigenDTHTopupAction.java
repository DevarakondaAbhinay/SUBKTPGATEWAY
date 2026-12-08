package com.subk.action;

import com.subk.core.OxigenTopUpProcessor;
import com.subk.dao.OxigenDao;
import com.subk.form.OxigenTopupForm;
import com.subk.util.Constants;
import com.subk.validator.TransactionValidator;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.DynaActionForm;
import com.uniphore.base64Coder.MasterEncoderDecoder;
import java.io.PrintWriter;

public class OxigenDTHTopupAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger = log.getLogger(OxigenDTHTopupAction.class);

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        int BCO_ID = 0;
        String serviceType = "", bcoMobile = "", bcoPin = "", srcCUSMob = "";
        String authType, isDummy, transAMT = "", channel;
        String opt1 = "", opt2 = "", subscrID, servicePro;
        OxigenTopupForm oxigenForm = new OxigenTopupForm();
        String finalResp = "";
        PrintWriter out = response.getWriter();
        OxigenDao oxiDao = null;
        try {
            logger.info("----------- Oxigen DTH Topup ------------");
            DynaActionForm oxiForm = (DynaActionForm) form;
            serviceType = oxiForm.get("serviceType").toString();
            logger.info("serviceType" + serviceType);
            bcoMobile = oxiForm.get("bcoMobile").toString();
            logger.info("bcoMobile" + bcoMobile);
            bcoPin = oxiForm.get("bcoPin").toString();
            logger.info("bcoPin" + bcoPin);
            srcCUSMob = oxiForm.get("srcCUSMob").toString();
            logger.info("srcCUSMob" + srcCUSMob);
            authType = oxiForm.get("authType").toString();
            logger.info("authType" + authType);
            isDummy = oxiForm.get("isDummy").toString();
            logger.info("isDummy" + isDummy);
            transAMT = oxiForm.get("transAMT").toString();
            logger.info("transAMT" + transAMT);
            channel = oxiForm.get("channel").toString();
            logger.info("channel" + channel);
           

            subscrID = oxiForm.get("subscrID").toString();
             logger.info("subscrID" + subscrID);
            servicePro = oxiForm.get("servicePro").toString();
             logger.info("servicePro" + servicePro);





            if (serviceType.trim().length() == 0 || bcoMobile.trim().length() == 0 || bcoPin.trim().length() == 0 || transAMT.trim().length() == 0 || servicePro.trim().length() == 0 || subscrID.trim().length() == 0) {
                oxigenForm.setStatus("S5");
                oxigenForm.setReason("parameter missing");
                finalResp = oxigenForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            serviceType = MasterEncoderDecoder.decoder(serviceType);
            oxigenForm.setServiceType(serviceType);
            
            bcoMobile = MasterEncoderDecoder.decoder(bcoMobile);
            oxigenForm.setBcoMobile(bcoMobile);
            logger.info("bcoMobile:" + bcoMobile);
            
            bcoPin = MasterEncoderDecoder.decoder(bcoPin);
            
            srcCUSMob = MasterEncoderDecoder.decoder(srcCUSMob);
            oxigenForm.setCusMobile(srcCUSMob);
            logger.info("Customer Mobile:"+srcCUSMob);
            
            authType = MasterEncoderDecoder.decoder(authType);
            oxigenForm.setAuthType(authType);
            logger.info("Auth type:"+authType);
//        isDummy = MasterEncoderDecoder.decoder(isDummy);
            transAMT = MasterEncoderDecoder.decoder(transAMT);
            oxigenForm.setTransAmount(transAMT);
            logger.info("Trans Amt:"+transAMT);
            
            channel = MasterEncoderDecoder.decoder(channel);
            oxigenForm.setChannel(channel);
            logger.info("Channel:"+channel);


            subscrID = MasterEncoderDecoder.decoder(subscrID);
            oxigenForm.setSubscriberId(subscrID);
            logger.info("Subscriber id:" + subscrID);
            
            servicePro = MasterEncoderDecoder.decoder(servicePro);
            oxigenForm.setServiceProviderId(servicePro);
            logger.info("ServiceProvider Id:" + servicePro);

            TransactionValidator tValidator = new TransactionValidator();

            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {

                oxigenForm.setStatus("S5");
                oxigenForm.setReason(tValidator.getReason());
                finalResp = oxigenForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");

            }

            oxiDao = new OxigenDao();
            BCO_ID = (oxiDao.getBcoId(bcoMobile));
            //Validate Service Type
            if (!serviceType.equals(Constants.dthTopup_Type)) {
                oxigenForm.setStatus("S5");
                oxigenForm.setReason("Invalid Service Type");
                finalResp = oxigenForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (!tValidator.isTxnHaveproperTimegap(srcCUSMob, BCO_ID)) {
                oxigenForm.setStatus("S5");
                oxigenForm.setReason(tValidator.getReason());
                finalResp = oxigenForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }

            if (!tValidator.isBcoHaveValidFloat(BCO_ID, new Float(transAMT), Constants.DEC_FLOAT_FLAG)) {
                oxigenForm.setStatus("S5");
                oxigenForm.setReason(tValidator.getReason());
                finalResp = oxigenForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            opt1 = oxiDao.getTID(bcoMobile);
            logger.info("OPT:" + opt1);
            if (opt1 == null) {
                opt1 = oxiDao.getTID();
            }
            if (opt1 == null) {
                oxigenForm.setStatus("S5");
                oxigenForm.setReason("BCO Mobile Number Not In OXI_MASTER");
                finalResp = oxigenForm.formResponse();
                out.println(finalResp);
                return mapping.findForward("");

            }
            opt2 = opt1;
            logger.info("Opt1=" + opt1);
            logger.info("Opt2=" + opt2);
            oxigenForm.setOpt1(opt1);
            oxigenForm.setOpt2(opt2);

            OxigenTopUpProcessor oxiProcessor = new OxigenTopUpProcessor();
            finalResp = oxiProcessor.processDTHTopupRequest(oxigenForm);
            out.println(finalResp);
            return mapping.findForward("");

        } catch (Exception e) {
            oxigenForm.setStatus("S5");
            oxigenForm.setReason("Unable to process");
            finalResp = oxigenForm.formResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            if (oxiDao != null) {
                oxiDao.closeDBConnections();
            }
            logger.info("Final Resp:" + finalResp);
            logger.info("-------- END ------");

        }


    }
}