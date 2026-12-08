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
import com.subk.util.DateTimeUtil;
import com.subk.util.FingerPrint;
import com.subk.util.MyException;
import com.subk.util.RRN_Formation;
import com.subk.validator.CustomerFPValidator;
import com.subk.validator.TransactionValidator;
import com.uniphore.base64Coder.Base64Coder;

import com.uniphore.common.SubStringValue;
import com.uniphore.common.UrlHit;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.StartMiniTransactionForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.ResourceBundle;
import java.util.StringTokenizer;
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
public class Arch2MinistatementAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    private static final String RESPONSE_FORWARD = "response";
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("archUsername");
    private final String password = rb.getString("archPassword");
    private final String authKey = rb.getString("archAuthKey");

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {

        String customer_name;
        String serviceProvider = null;
//        SimpleDateFormat formatter;
//        SimpleDateFormat formatter1;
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
//        String transAmount = "0";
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
        String fp = "";
        StartMiniTransactionForm miniTranscourse = (StartMiniTransactionForm) form;
        TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();

        HibernateDAO hDao = new HibernateDAO();
        TransactionDao tDao = new TransactionDao();
        ISO_DetailsStoreDao ids = null;

        try {
            logger = log.getLogger(Arch2MinistatementAction.class);
            logger.info("########### Arch2 Ministatement #############33333");
            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            java.util.Date today = new java.util.Date();
            formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            SubStringValue ssv = new SubStringValue();
            ResponseCodeForm rcf = new ResponseCodeForm();
            fp = request.getParameter("fingerPrint");
            sourceCusMobile = miniTranscourse.getSrcCUSMob();
            logger.info("sourceCusMobile" + sourceCusMobile);
            sourceCusPIN = miniTranscourse.getSrcCUSPIN();
            bcoMobile = miniTranscourse.getBcoMobile();
            logger.info("bcoMobile" + bcoMobile);
            bcoPin = miniTranscourse.getBcoPin();
            authType = miniTranscourse.getAuthType();
            logger.info("authType" + authType);
            destinationCusMobile = "0";
            logger.info("destinationCusMobile" + destinationCusMobile);
            channel = miniTranscourse.getChannel();
            logger.info("channel" + channel);
            logger.info("prizeMoney" + prizeMoney);
            serviceType = miniTranscourse.getServiceType();
            logger.info("Servicetype:" + serviceType);
//            formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
//            formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
//            final String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            final String unique = DateTimeUtil.getDateTimeMillisec();
            logger.info(unique);
//            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            String transactionDatetime = DateTimeUtil.getDateTime();



            TransactionValidator validations = new TransactionValidator();
            //Validating Bco profile

            if (!validations.isValidBcoProfile(bcoMobile, bcoPin)) {
                miniTranscourse.setBcoStatus("S5");
                miniTranscourse.setBcoReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            BCOLoginForm bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
            BCOID = bcoDetails.getBcoID();
            serviceProvider = bcoDetails.getBcoBank();
            String empID = bcoDetails.getEmpID();


            miniTranscourse.setBcoID(BCOID);
            miniTranscourse.setBcoBank(serviceProvider);
            miniTranscourse.setTransType("MiniStatement");

            //Validating customer profile
            if (!validations.isValidCustomerMapping(sourceCusMobile, bcoMobile)) {
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            if (!validations.isValidCustomerProfile(sourceCusMobile, sourceCusPIN)) {
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            customer_name = tDao.getCustomerName(sourceCusMobile);


            //Validating Service Down status
            if (!validations.isServiceUp(Constants.ministatement_Type, serviceProvider)) {
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }




            CustomerFPValidator fpValidator = new CustomerFPValidator();
            if (!fpValidator.isValidCustomerFP(sourceCusMobile, serviceProvider, fp)) {
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp(fpValidator.getReason());
                return mapping.findForward(RESPONSE_FORWARD);

            }



            if (!validations.isTxnHaveproperTimegap(sourceCusMobile, BCOID)) {
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }



            TransactionDetailsForm transactionForm = new TransactionDetailsForm();
            transactionForm.setBcoID(BCOID);
            transactionForm.setUcid(Long.valueOf(unique));
            transactionForm.setEmpID(empID);
            transactionForm.setTransAMT(0);
            transactionForm.setTransDateTime(transactionDatetime);
            transactionForm.setCapDateTime(transactionDatetime);
            transactionForm.setTransType("008");
            transactionForm.setTransStatus("InProcess");
            transactionForm.setCusMob(sourceCusMobile);
            transactionForm.setBcoBank(serviceProvider);
            transactionForm.setChannel(channel);
            transactionForm.setAuthType("FP");
            Serializable id = hDao.saveAndFlush(transactionForm);
            Long trans = (Long) id;
            long TransID = trans.longValue();
            miniTranscourse.setTranID(String.valueOf(TransID));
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
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp("Invalid Bank Name in config");
                logger.error("invalid_bankname_Subkconfig");
                logger.error("*****************END*****************");
                return mapping.findForward("response");
            }
            String DSTMobile = destinationCusMobile;
            try {
                MappingForm mf = new MappingForm();
                mf = (MappingForm) hDao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);

            } catch (Exception e) {
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp("Invalid Bank Name in Mapping");
                logger.error("invalid_bankname_Subkconfig");

                logger.error("*****************END*****************");
                return mapping.findForward("response");
            }
            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();

            long stanvalue = 0;
            try {
                stanvalue = StanDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                logger.info("Stan Value" + stanvalue);
            } catch (Exception stanerr) {
                logger.info("Stan error" + stanerr);
            }
            long transL = TransID;
            String stanvalue_req = String.valueOf(stanvalue);
//            String mmdd = unique.substring(4, 8);
//            String mmdd_stanvalue = mmdd + stanvalue_req;
            String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
            try {
                HashMap isoReq = new HashMap();
                isoReq.put("TransNumber", TransID);
                isoReq.put("SRCMobile", sourceCusMobile);
                isoReq.put("DSTMobile", DSTMobile);
                isoReq.put("Bank_Associated", serviceProvider);
                isoReq.put("UCID", unique);
                isoReq.put("ProcessingCode", "312000");
                isoReq.put("STAN", stanvalue);
                isoReq.put("Field60Reserved", "FINC");
                isoReq.put("TransAMT", 0);
                isoReq.put("TransTYPE", "008");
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
                isoReq.put("BRANCH_ID", "008");
                logger.info("ISO request parameters inserting into DB:" + isoReq);
                ids = new ISO_DetailsStoreDao(isoReq);
                boolean resp = false;
                resp = ids.insertIsoRequest();
                logger.info("ISO_Request parametes insertion result:" + resp);
                if (!resp) {
                    String result = "Unable to process transaction. Please try after some time.";
                    logger.info("Inserting into ISO_Request table is failed:" + result);
                    miniTranscourse.setBcoReason("S5");
                    miniTranscourse.setBcoDesp(result);
                    return mapping.findForward("response");
                }
            } catch (Exception proerr) {
                logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                String result = "Unable to process transaction. Please try after some time.";
                logger.info("Inserting into ISO_Request table is failed:" + result);
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp(result);
                return mapping.findForward("response");
            }
            String ISOurl = url;
            String ISoParameter = "flag=3&transid=" + trans + "&transamt=0&transtype=008&bcoid=" + BCOID + "&stan=" + stanvalue + "&dstmobile=" + destinationCusMobile + "&srcmobile=" + sourceCusMobile + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&datetime=" + transactionDatetime + "&username="+username+"&password="+password+"&authkey="+authKey;

            String terminalId = null;
            String terminalLoc = null;
            BCOTerminalDetailsDao termianalDao = new BCOTerminalDetailsDao();
            if (termianalDao.loadTerminalDetails(BCOID)) {
                terminalId = termianalDao.getTerminalId();
                terminalLoc = termianalDao.getTerminalLocation();
            }
            fp = Base64Coder.decodeString(fp);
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
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp("Mapping Server Error");
                return mapping.findForward("response");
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
            String mini = Balance;
            String balance1 = "";
            StringTokenizer st = new StringTokenizer(Balance, "&");
            if (st.hasMoreTokens()) {
                balance1 = st.nextToken();
            }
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

            HashMap isoResp = new HashMap();
            isoResp.put("TransNumber", TransID);
            isoResp.put("SRCMobile", sourceCusMobile);
            isoResp.put("DSTMobile", DSTMobile);
            isoResp.put("STAN", SysTracNum);
            isoResp.put("ProcessingCode", "312000");
            isoResp.put("Field60Reserved", Field60);
            isoResp.put("DateTime", transactionDatetime);
            isoResp.put("ResponseCode", ResCode);
            isoResp.put("TransAMT", 0);
            isoResp.put("BALANCE", balance1);
            isoResp.put("MessageType", MTI);
            isoResp.put("AIIC", AIIC);
            isoResp.put("Field54Reserved", Field54);
            isoResp.put("Bank_Associated", serviceProvider);
            isoResp.put("previousFloat", 0);
            isoResp.put("MiniStatement", mini);

            isoResp.put("currentFloat", 0);
            isoResp.put("BCOID", BCOID);
            isoResp.put("FloatFlag", "0");
            logger.info("ISO response parameters inserting into DB:" + isoResp);
            ids = new ISO_DetailsStoreDao(isoResp);
            boolean isoRespReslt = ids.insertIsoResponse();
            logger.info("Inserting into iso_response status:" + isoRespReslt);
            if (ResCode.equalsIgnoreCase("00")) {
                miniTranscourse.setBcoMobile(bcoMobile);
                miniTranscourse.setBcoID((BCOID));
                miniTranscourse.setTranID(String.valueOf(trans));
                miniTranscourse.setSrcCUSMob(source);
                miniTranscourse.setCusName(customer_name);
                miniTranscourse.setTransType("Ministatement");
                miniTranscourse.setTransAMT("0");
                miniTranscourse.setTransDateTime(transactionDatetime);
                miniTranscourse.setBcoBank(serviceProvider);
                miniTranscourse.setSrcBal(Balance);
                miniTranscourse.setBcoReason("00");
                miniTranscourse.setBcoDesp("Success");
                miniTranscourse.setSrcACC(account);
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("008");
                transactionForm1.setTransAMT(0);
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
            } else {
                miniTranscourse.setBcoMobile(bcoMobile);
                miniTranscourse.setBcoID((BCOID));
                miniTranscourse.setTranID(String.valueOf(TransID));
                miniTranscourse.setSrcCUSMob(source);
                miniTranscourse.setCusName(customer_name);
                miniTranscourse.setTransType("WithDrawal");
                miniTranscourse.setTransAMT("0");
                miniTranscourse.setTransDateTime(transactionDatetime);
                miniTranscourse.setBcoBank(serviceProvider);
                miniTranscourse.setSrcBal(Balance);
                miniTranscourse.setBcoReason("30");
                miniTranscourse.setBcoDesp("FAIL");
//                    balTranscourse.setSaccount(account);
//                    balTranscourse.setDaccount(account);//(saccount);
                miniTranscourse.setSrcACC(account);
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("008");
                transactionForm1.setTransAMT(0);
                transactionForm1.setUcid(Long.valueOf(unique));
                transactionForm1.setCusMob(source);
                transactionForm1.setBcoID(BCOID);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                logger.info("Trans Channel" + channel);
                //transactionForm1.setProcessStatus(0);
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
                        miniTranscourse.setBcoReason(respMsg);
                        miniTranscourse.setBcoDesp(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("response");

                    } catch (Exception e) {
                        logger.error("ERROR : "+e.getMessage());
                    }


                }
                try {
                    hDao.mergeAndFlush(transactionForm1);
                } catch (Exception transupadteerr) {
                    logger.info("transupadteerr" + transupadteerr);
                    logger.info("invalid_Txfailed");

                    //   return mapping.findForward("invalid_Txfailed");
                }
            } catch (Exception e) {
                transactionForm1.setBcoID(BCOID);
                logger.info(unique);
                transactionForm1.setUcid(Long.valueOf(unique));
                //money as integer it become to change to money datatype 
                transactionForm1.setTransAMT(0);
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("008");
                transactionForm1.setCusMob(source);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                logger.info("Trans Catch Chammel" + channel);
                //transactionForm1.setProcessStatus(0);
                transactionForm1.setAuthType(authType);
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("FAIL");
                hDao.mergeAndFlush(transactionForm1);
                // session_subk1.update(transactionForm1);
                //session_subk1.flush();
                logger.info("invalid_Txfailed");
                miniTranscourse.setBcoReason("S5");
                miniTranscourse.setBcoDesp("Unable to process transaction");
                return mapping.findForward("response");
            }
            logger.info("BCO ID" + BCOID);
//                logger.info("Pin" + pin);
            logger.info("BCO ID  " + BCOID);
            String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            logger.info("updatetime  " + updatetime);
            logger.info("source mobile " + source);
            try {
                claf.setTransAmount(0);
                claf.setCusMobileNumber(source);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);
                hDao.saveAndFlush(claf);
            } catch (Exception limiterrr) {
                logger.info("limiterrrS" + limiterrr.getMessage());
            }
            logger.info("TRANSACTION SUCCESS");
            return mapping.findForward("response");
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            miniTranscourse.setBcoReason("S5");
            miniTranscourse.setBcoDesp("Unable to process this transction. Please try after some time");
            return mapping.findForward("response");
        } finally {
            hDao.closeDBConnections();
            if (ids != null) {
                ids.closeDBConnections();
            }
            tDao.closeDBConnections();
            logger.info("*****************END*****************");
        }
    }
}
