/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOTerminalDetailsDao;
import com.subk.dao.HibernateDAO;
import com.subk.form.MappingServerResponseJB;
import com.subk.util.Constants;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.util.FingerPrint;
import com.subk.util.RRN_Formation;
import com.subk.validator.CustomerFPValidator;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.common.SubStringValue;
import com.uniphore.common.UrlHit;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.forms.WithDrawalForm;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;

/**
 *
 * @author Ramakrishna
 */
public class Arch2WithDrawalAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("archUsername");
    private final String password = rb.getString("archPassword");
    private final String authKey = rb.getString("archAuthKey");

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {

        String customer_name;
        String serviceProvider = null;
        SimpleDateFormat formatter;
        SimpleDateFormat formatter1;
        int transAmtI;
        float currentFloat = 0, allowFloat, depAmount;
        float depositAmount = 0;
        float depositAmountwith;
        SimpleDateFormat formatter2;
        String authType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String destinationCusMobile = "0";
        String isDummy = null;
        String serviceType = null;
        String sourceCusMobile = null;
        String pool_BCOMobile = null;
        String transAmount = null;
        String sourceCusPIN = null;
        int BCOID;
        String pin = null;
        BCOLoginForm bco;

        String ProcCode;
        String TransAmt;
        String SysTracNum;
        String TransTime;
        String AIIC;
        String ResCode;
        String MTI;
        String Field54;
        String Balance;
        String Field60;
        String source;

        String bankID;
        String url;
        int prizeMoney = 0;
        boolean serviceChkFlag = false;

        WithDrawalForm withDrawalForm1 = (WithDrawalForm) form;
        TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        ISO_DetailsStoreDao ids = null;
        TransactionDao tDao = new TransactionDao();

        try {
            logger = log.getLogger(Arch2WithDrawalAction.class);
            logger.info("########### Offline withdrawal #############33333");
            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            java.util.Date today = new java.util.Date();
            formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            SubStringValue ssv = new SubStringValue();
            ResponseCodeForm rcf = new ResponseCodeForm();
            sourceCusMobile = withDrawalForm1.getSrcCUSMob();
            logger.info("sourceCusMobile" + sourceCusMobile);
            sourceCusPIN = withDrawalForm1.getSrcCUSPIN();
            bcoMobile = withDrawalForm1.getBcoMobile();
            logger.info("bcoMobile" + bcoMobile);
            bcoPin = withDrawalForm1.getBcoPin();
//            logger.info("bcopin" + bcoPin);
            transAmount = withDrawalForm1.getTransAMT();
            logger.info("transAmount" + transAmount);
            depositAmountwith = Float.parseFloat(transAmount);
            transAmtI = Integer.parseInt(transAmount);
            authType = withDrawalForm1.getAuthType();
            logger.info("authType" + authType);
            destinationCusMobile = "0'";
            logger.info("destinationCusMobile" + destinationCusMobile);
            channel = withDrawalForm1.getChannel();
            logger.info("channel" + channel);
            logger.info("prizeMoney" + prizeMoney);
            serviceType = withDrawalForm1.getServiceType();
            logger.info("Servicetype:" + serviceType);
            formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            final String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            TransactionValidator validations = new TransactionValidator();
            HashMap bcValidationHM = validations.validateBCProfile(bcoMobile, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                withDrawalForm1.setStatus(bcVStatus);
                withDrawalForm1.setReason(bcValidationHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }
            BCOLoginForm bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
            BCOID = bcoDetails.getBcoID();
            serviceProvider = bcoDetails.getBcoBank();
            String empID = bcoDetails.getEmpID();
            withDrawalForm1.setBcoID(String.valueOf(BCOID));
            withDrawalForm1.setBank(serviceProvider);
            withDrawalForm1.setTransType("WithDrawal");
            depositAmount = Float.parseFloat(transAmount);
            HashMap floatValidationHM = validations.validateBCOFloat(BCOID, depositAmount, "INC");
            logger.info("Validation response of bco_float:" + floatValidationHM);
            String floatVStatus = String.valueOf(floatValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(floatVStatus)) {
                withDrawalForm1.setStatus(floatVStatus);
                withDrawalForm1.setReason(floatValidationHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }
            HashMap cusValidationHM = validations.validateCustomerProfile(sourceCusMobile, bcoMobile);
            logger.info("Validation response of cus_profile:" + cusValidationHM);
            String cusVStatus = String.valueOf(cusValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(cusVStatus)) {
                withDrawalForm1.setStatus(cusVStatus);
                withDrawalForm1.setReason(cusValidationHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }

            if (!validations.isValidCustomerProfile(sourceCusMobile, sourceCusPIN)) {
                withDrawalForm1.setStatus("S5");
                withDrawalForm1.setReason(validations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }


            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, sourceCusMobile);
            customer_name = cdaf.getCusName();
            HashMap serviceDownHM = validations.validateSeviceDown(Constants.withdrawal_Type, serviceProvider);
            logger.info("Validation response of Service_down:" + serviceDownHM);
            String serviceDownStatus = String.valueOf(serviceDownHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(serviceDownStatus)) {
                withDrawalForm1.setStatus(serviceDownStatus);
                withDrawalForm1.setReason(serviceDownHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }


              CustomerFPValidator fpValidator = new CustomerFPValidator();
            if (!fpValidator.isValidCustomerFP(sourceCusMobile,serviceProvider, Base64Coder.decodeString(withDrawalForm1.getFingerPrint()))) {
                logger.info("FP verification failed:"+fpValidator.getReason());
                withDrawalForm1.setStatus("S5");
                withDrawalForm1.setReason(fpValidator.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }

      /*      FingerPrint fpObj = new FingerPrint(logger);
            if (!"RB".equalsIgnoreCase(serviceProvider)) {
                if (!validations.isValidFP(sourceCusMobile, Base64Coder.decodeString(fp))) {
                    miniTranscourse.setBcoReason("S5");
                    miniTranscourse.setBcoDesp(validations.getReason());
                    return mapping.findForward(RESPONSE_FORWARD);
                }
                
                
                 if (!fpValidator.isValidCustomerFP(sourceCusMobile, serviceProvider, fp)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(fpValidator.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }
                 
                 
                 
            } else {
                //RB fp validation request
                MessageResources messageResources = getResources(request);
                String rbFP_Server_Url = messageResources.getMessage("RB_BIOMETRIC_URL");
                HashMap isValidHM = fpObj.sendFPtoRB(rbFP_Server_Url, sourceCusMobile, withDrawalForm1.getFingerPrint(), "3");
                String responseCode = isValidHM.get("STATUS").toString();
                String reason = isValidHM.get("REASON").toString();
                if (!responseCode.equalsIgnoreCase("00")) {

                    withDrawalForm1.setStatus(responseCode);
                    withDrawalForm1.setReason(reason);
                    return mapping.findForward("TRANSACTION_FAILED");



                }

            }
*/





            HashMap inprocessHM = validations.validateCheckInprocess(sourceCusMobile, BCOID);
            logger.info("Validation response of Checkinprocess:" + inprocessHM);
            String inprocessResp = String.valueOf(inprocessHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(inprocessResp)) {
                withDrawalForm1.setStatus(inprocessResp);
                withDrawalForm1.setReason(inprocessHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }
            HashMap limitRespHM = validations.validateCustomerTxnLimits(serviceProvider, sourceCusMobile, transAmtI, serviceType);
            logger.info("Validation response of Customer_txions_limits:" + limitRespHM);
            String limitResp = String.valueOf(limitRespHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(limitResp)) {
                withDrawalForm1.setStatus(limitResp);
                withDrawalForm1.setReason(limitRespHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }
            TransactionDetailsForm transactionForm = new TransactionDetailsForm();
            transactionForm.setBcoID(BCOID);
            transactionForm.setUcid(Long.valueOf(unique));
            transactionForm.setEmpID(empID);
            transactionForm.setTransAMT(Integer.valueOf(transAmount));
            transactionForm.setTransDateTime(transactionDatetime);
            transactionForm.setCapDateTime(transactionDatetime);
            transactionForm.setTransType("002");
            transactionForm.setTransStatus("InProcess");
            transactionForm.setCusMob(sourceCusMobile);
            transactionForm.setBcoBank(serviceProvider);
            transactionForm.setChannel(channel);
            transactionForm.setAuthType("FP");
            Serializable id = hDao.saveAndFlush(transactionForm);
            Long trans = (Long) id;
            long TransID = trans.longValue();
            long TransIDtransdetails = 0;
            SubkConfForm subk = new SubkConfForm();
            try {
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
                logger.info(" getSubkCusID :" + subk.getSubkCusID());
                logger.info(" getSubkAcc :" + subk.getSubkAcc());
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                logger.info(" getSubkBankID :" + subk.getIsoService());
                source = sourceCusMobile;
                pool_BCOMobile = subk.getSubkMobile();
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bankname_Subkconfig");
            }
            String DSTMobile = "0";
            try {
                MappingForm mf = new MappingForm();
                mf = (MappingForm) hDao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bankname_Subkconfig");
            }
            BCOFloatForm BcoFloat = new BCOFloatForm();
            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            String MapURL = url;
            long stanvalue = 0;
            try {
                stanvalue = sDao.getStan(subk.getSubkBankID());//  GetUpdateStan.getStan(session_subk, application_name, );
                logger.info("Stan Value" + stanvalue);
            } catch (Exception stanerr) {
                logger.info("Stan error" + stanerr);
            }
            long transL = TransID;
            String stanvalue_req = String.valueOf(stanvalue);
            String mmdd = unique.substring(4, 8);
            String mmdd_stanvalue = mmdd + stanvalue_req;
            String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
            try {
                HashMap isoReq = new HashMap();
                isoReq.put("TransNumber", TransID);
                isoReq.put("SRCMobile", sourceCusMobile);
                isoReq.put("DSTMobile", DSTMobile);
                isoReq.put("Bank_Associated", serviceProvider);
                isoReq.put("UCID", unique);
                isoReq.put("ProcessingCode", "401010");
                isoReq.put("STAN", stanvalue);
                isoReq.put("Field60Reserved", "FINC");
                isoReq.put("TransAMT", Integer.parseInt(transAmount));
                isoReq.put("TransTYPE", "002");
                isoReq.put("RRN", rrn);
                isoReq.put("MessageType", "0200");
                isoReq.put("AIIC", "0000000004");
                isoReq.put("CATI_Ser1", "BASXFTR");
                isoReq.put("CATI_Ser2", "1505");
                isoReq.put("CANL_ID", "20");
                isoReq.put("CANL_Mobile", bcoMobile);
                isoReq.put("CCYCode", "102");
                isoReq.put("CCYCode", "102");
                isoReq.put("PAN", bcoMobile);
                isoReq.put("BRANCH_ID", "003");
                logger.info("ISO request parameters inserting into DB:" + isoReq);
                ids = new ISO_DetailsStoreDao(isoReq);
                boolean resp = false;
                resp = ids.insertIsoRequest();
                logger.info("ISO_Request parametes insertion result:" + resp);
                if (!resp) {
                    String result = "Unable to process transaction. Please try after some time.";
                    logger.info("Inserting into ISO_Request table is failed:" + result);
                    withDrawalForm1.setStatus("S5");
                    withDrawalForm1.setReason(result);
                    return mapping.findForward("TRANSACTION_FAILED");
                }
            } catch (Exception proerr) {
                logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                String result = "Unable to process transaction. Please try after some time.";
                logger.info("Inserting into ISO_Request table is failed:" + result);
                withDrawalForm1.setStatus("S5");
                withDrawalForm1.setReason(result);
                return mapping.findForward("TRANSACTION_FAILED");
            }
            String ISOurl = url;
            String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + transAmount + "&transtype=002&bcoid=" + BCOID + "&stan=" + stanvalue + "&dstmobile=0&srcmobile=" + sourceCusMobile + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&datetime=" + transactionDatetime + "&username="+username+"&password="+password+"&authkey="+authKey;

            String terminalId = null;
            String terminalLoc = null;
            BCOTerminalDetailsDao termianalDao = new BCOTerminalDetailsDao();
            if (termianalDao.loadTerminalDetails(BCOID)) {
                terminalId = termianalDao.getTerminalId();
                terminalLoc = termianalDao.getTerminalLocation();
            }
            String fp = Base64Coder.decodeString(withDrawalForm1.getFingerPrint());
            System.out.println("FP:" + fp);
            ISoParameter += "&terminalid=" + terminalId + "&terminalloc=" + terminalLoc + "&fp=" + fp;

            logger.info("ISO Parameter" + ISoParameter);
            HashMap mappingResp = new UrlHit().hitServer(ISOurl, ISoParameter);
            logger.info("Response from Mapping server:" + mappingResp);
            if (mappingResp.size() == 0) {
                logger.info("MappingServerError");
                uf1.setTransID(TransID);
                uf1.setTranIDStatus("FAIL");
                hDao.mergeAndFlush(uf1);
                return mapping.findForward("MappingServerError");
            }
            MappingServerResponseJB mappingJB = new MappingServerResponseJB();
            mappingJB.initializeParameters(mappingResp);
            ProcCode = mappingJB.getProcCode();
            TransAmt = mappingJB.getTransAmt();
            SysTracNum = mappingJB.getSysTranceNum();
            TransTime = mappingJB.getTransTime();
            AIIC = mappingJB.getAiic();
            ResCode = mappingJB.getRespCode();
            MTI = mappingJB.getMti();
            Field54 = mappingJB.getMti();
            Balance = mappingJB.getBalance();
            Field60 = mappingJB.getField60();
            String account = mappingJB.getAccNo();
            try {
                if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                    if (!stanvalue_req.equalsIgnoreCase(SysTracNum)) {
                        logger.warn("@@@ STAN mismatch in CBS Request and Response. Request STAN:" + stanvalue_req + "; Response STAN:" + SysTracNum);
                        logger.info("Transaction Failed.");
                        logger.info("Response code:S21");
                        ResCode = "S21";
                    }
                }
            } catch (Exception e) {
               logger.error("ERROR : "+e.getMessage());
            }
            try {
                BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(BCOID));
                currentFloat = BcoFloat.getCurrentFloatAmount();
                logger.info("Previous float:" + currentFloat);
            } catch (Exception e) {
                logger.error("ERROR : "+e.getMessage());
            }
            HashMap isoResp = new HashMap();
            isoResp.put("TransNumber", TransID);
            isoResp.put("SRCMobile", sourceCusMobile);
            isoResp.put("DSTMobile", DSTMobile);
            isoResp.put("STAN", SysTracNum);
            isoResp.put("ProcessingCode", "401010");
            isoResp.put("Field60Reserved", Field60);
            isoResp.put("DateTime", transactionDatetime);
            isoResp.put("ResponseCode", ResCode);
            isoResp.put("TransAMT", Integer.parseInt(transAmount));
            isoResp.put("BALANCE", Balance);
            isoResp.put("MessageType", MTI);
            isoResp.put("AIIC", AIIC);
            isoResp.put("Field54Reserved", Field54);
            isoResp.put("Bank_Associated", serviceProvider);
            isoResp.put("previousFloat", currentFloat);

            isoResp.put("currentFloat", currentFloat);
            isoResp.put("FloatFlag", "0");
            isoResp.put("BCOID", BCOID);
            isoResp.put("TransTYPE", "002");

            logger.info("ISO response parameters inserting into DB:" + isoResp);
            ids = new ISO_DetailsStoreDao(isoResp);
            boolean isoRespReslt = ids.insertIsoResponse();
            logger.info("Inserting into iso_response status:" + isoRespReslt);


            if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                boolean rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                if (!rslt) {
                    logger.info("Float Updation Attempt 1 failed");
                    rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                    if (!rslt) {
                        logger.info("Float Updation Attempt 2 failed");
                        rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                        if (!rslt) {
                            logger.info("Float Updation Attempt 3 failed");
                            ResCode = "S5";
                            String reason = tDao.getReason();
                            logger.info("Reason:" + reason);
                            withDrawalForm1.setReason(reason);
                            withDrawalForm1.setStatus(ResCode);
//                            transactionForm1.setTransStatus("FAIL");
//                            transactionForm1.setTransID(transL);
//                            hDao.mergeAndFlush(transactionForm1);
                            tDao.updateTransactionStatus(transL, "Fail", reason);
                            return mapping.findForward("TRANSACTION_FAILED");
                        }
                    }
                }
            }



            if (ResCode.equalsIgnoreCase("00")) {
                withDrawalForm1.setBcoMobile(bcoMobile);
                withDrawalForm1.setBcoID(String.valueOf(BCOID));
                withDrawalForm1.setTransid(String.valueOf(trans));
                withDrawalForm1.setSrcCUSMob(source);
                withDrawalForm1.setCusName(customer_name);
                withDrawalForm1.setTransType("WithDrawal");
                withDrawalForm1.setTransAMT(transAmount);
                withDrawalForm1.setTransDateTime(transactionDatetime);
                withDrawalForm1.setBank(serviceProvider);
                withDrawalForm1.setBalance(Balance);
                withDrawalForm1.setStatus("00");
                withDrawalForm1.setReason("Success");
                withDrawalForm1.setSaccount(account);
                withDrawalForm1.setDaccount(account);//(saccount);
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("002");
                transactionForm1.setTransAMT(Integer.valueOf(transAmount));
                transactionForm1.setUcid(Long.valueOf(unique));
                transactionForm1.setCusMob(source);
                transactionForm1.setBcoID(BCOID);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                //transactionForm1.setProcessStatus(0);
                transactionForm1.setAuthType(authType);
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("Success");
                transactionForm1.setStan(stanvalue);
                transactionForm1.setEmpID(empID);
                withDrawalForm1.setPrizeMoney(prizeMoney);
            } else {
                withDrawalForm1.setBcoMobile(bcoMobile);
                withDrawalForm1.setBcoID(String.valueOf(BCOID));
                withDrawalForm1.setTransid(String.valueOf(TransID));
                withDrawalForm1.setSrcCUSMob(source);
                withDrawalForm1.setCusName(customer_name);
                withDrawalForm1.setTransType("WithDrawal");
                withDrawalForm1.setTransAMT(transAmount);
                withDrawalForm1.setTransDateTime(transactionDatetime);
                withDrawalForm1.setBank(serviceProvider);
                withDrawalForm1.setBalance(Balance);
                withDrawalForm1.setStatus("30");
                withDrawalForm1.setReason("FAIL");
                withDrawalForm1.setSaccount(account);
                withDrawalForm1.setDaccount(account);//(saccount);
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("002");
                transactionForm1.setTransAMT(Integer.valueOf(transAmount));
                transactionForm1.setUcid(Long.valueOf(unique));
                transactionForm1.setCusMob(source);
                transactionForm1.setBcoID(BCOID);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                logger.info("Trans Chammel" + channel);
                transactionForm1.setAuthType(authType);
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("FAIL");
                transactionForm1.setStan(stanvalue);
                transactionForm1.setEmpID(empID);
            }
            if (!isoRespReslt) {
                transactionForm1.setRemarks("CBS response is not stored");
            }
            try {
                if (!ResCode.equalsIgnoreCase("00")) {
                    try {
                        String respMsg = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + respMsg);
                        withDrawalForm1.setReason(respMsg);
                        withDrawalForm1.setStatus(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("TRANSACTION_FAILED");

                    } catch (Exception e) {
                        logger.error("ERROR : "+e.getMessage());
                    }

                }


                try {
                    hDao.mergeAndFlush(transactionForm1);
                } catch (Exception transupadteerr) {
                    logger.info("transupadteerr" + transupadteerr);
                    logger.info("invalid_Txfailed");
                    return mapping.findForward("invalid_Txfailed");
                }
            } catch (Exception e) {
                transactionForm1.setBcoID(BCOID);
                logger.info(unique);
                transactionForm1.setUcid(Long.valueOf(unique));
                //money as integer it become to change to money datatype 
                transactionForm1.setTransAMT(Integer.valueOf(transAmount));
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("002");
                transactionForm1.setCusMob(source);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                logger.info("Trans Catch Chammel" + channel);
                transactionForm1.setAuthType(authType);
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("FAIL");
                hDao.mergeAndFlush(transactionForm1);
                logger.info("invalid_Txfailed");
                return mapping.findForward("invalid_Txfailed");
            }
            depositAmount = Float.parseFloat(transAmount);
            logger.info("BCO ID" + BCOID);
//                logger.info("Pin" + pin);
            logger.info("BCO ID  " + BCOID);
            String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            logger.info("updatetime  " + updatetime);
            logger.info("source mobile " + source);
            try {
                claf.setTransAmount(Float.valueOf(transAmount));
                claf.setCusMobileNumber(source);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);
                hDao.saveAndFlush(claf);
            } catch (Exception limiterrr) {
                logger.info("limiterrrS" + limiterrr);
            }
            logger.info("TRANSACTION SUCCESS");
            withDrawalForm1.setTransAMT(Integer.toString(Integer.parseInt(transAmount)));
            return mapping.findForward("valid");


        } catch (Exception e) {
            withDrawalForm1.setStatus("S5");
            withDrawalForm1.setReason("Unable to process this transction. Please try after some time");
            return mapping.findForward("TRANSACTION_FAILED");

        } finally {

            hDao.closeDBConnections();
            sDao.closeDBConnections();
            if (ids != null) {
                ids.closeDBConnections();
            }
            logger.info("*****************END*****************");


        }








    }
}
