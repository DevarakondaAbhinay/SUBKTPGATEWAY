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
import com.uniphore.forms.StartBalTransactionForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna
 */
public class Arch2BalanceEnquiryAction extends Action {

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

        SimpleDateFormat formatter2;

        String authType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String destinationCusMobile = "0";
        String serviceType = null;
        String sourceCusMobile = null;
        String transAmount = "0";
        String sourceCusPIN = null;
        int BCOID;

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

//        StanDao stanDao = new StanDao();

        StartBalTransactionForm balTranscourse = (StartBalTransactionForm) form;

        request.setAttribute("stBalForm", balTranscourse);
        request.setAttribute("startBal", balTranscourse);

        TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
        HibernateDAO dao = new HibernateDAO();
        TransactionDao transDao = new TransactionDao();
        try {

            logger = log.getLogger(Arch2BalanceEnquiryAction.class);

            logger.info("########### Arch2 Balance Enquiry #############33333");


            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            java.util.Date today = new java.util.Date();
            formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            SubStringValue ssv = new SubStringValue();
            ResponseCodeForm rcf = new ResponseCodeForm();

            fp = request.getParameter("fingerPrint");
            fp = Base64Coder.decodeString(fp);
//            System.out.println("FP:" + fp);
            sourceCusMobile = balTranscourse.getSrcCUSMob();
            sourceCusPIN = balTranscourse.getSrcCUSPIN();
            logger.info("sourceCusMobile" + sourceCusMobile);
            bcoMobile = balTranscourse.getBcoMobile();
            logger.info("bcoMobile" + bcoMobile);


            bcoPin = balTranscourse.getBcoPin();
//            logger.info("bcopin" + bcoPin);


            authType = balTranscourse.getAuthType();
            logger.info("authType" + authType);

            destinationCusMobile = "0";
            logger.info("destinationCusMobile" + destinationCusMobile);

            channel = balTranscourse.getChannel();
            logger.info("channel" + channel);
            logger.info("prizeMoney" + prizeMoney);
            serviceType = balTranscourse.getServiceType();
            logger.info("Servicetype:" + serviceType);


//            formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
//            formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");


//            final String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            final String unique = DateTimeUtil.getDateTimeMillisec();
            logger.info(unique);

//            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            String transactionDatetime = DateTimeUtil.getDateTime();


            TransactionValidator validations = new TransactionValidator();

            if (!validations.isValidBcoProfile(bcoMobile, bcoPin)) {
                balTranscourse.setBcoStatus("S5");
                balTranscourse.setBcoReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            BCOLoginForm bcoDetails = (BCOLoginForm) dao.loadObject(BCOLoginForm.class, bcoMobile);
            BCOID = bcoDetails.getBcoID();
            serviceProvider = bcoDetails.getBcoBank();
            String empID = bcoDetails.getEmpID();


            balTranscourse.setBcoID(BCOID);
            balTranscourse.setBcoBank(serviceProvider);
            balTranscourse.setTransType("BalanceEnquiry");

            //Validating customer profile
            if (!validations.isValidCustomerMapping(sourceCusMobile, bcoMobile)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            if (!validations.isValidCustomerProfile(sourceCusMobile, sourceCusPIN)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            customer_name = transDao.getCustomerName(sourceCusMobile);
            //Validating Service Down status
            if (!validations.isServiceUp(Constants.balanceEnquiry_Type, serviceProvider)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }



            CustomerFPValidator fpValidator = new CustomerFPValidator();
            if (!fpValidator.isValidCustomerFP(sourceCusMobile, serviceProvider, fp)) {
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp(fpValidator.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }


//            if (!validations.isTxnHaveproperTimegap(sourceCusMobile, BCOID)) {
//                balTranscourse.setBcoReason("S5");
//                balTranscourse.setBcoDesp(validations.getReason());
//                return mapping.findForward(RESPONSE_FORWARD);
//            }

            SubkConfForm subk = new SubkConfForm();
            try {
                subk = (SubkConfForm) dao.loadObject(SubkConfForm.class, serviceProvider);
                logger.info(" getSubkCusID :" + subk.getSubkCusID());
                logger.info(" getSubkAcc :" + subk.getSubkAcc());
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                logger.info(" getSubkBankID :" + subk.getIsoService());
                source = sourceCusMobile;
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig");
                logger.info("*****************END*****************");
                return mapping.findForward("response");

            }

            String DSTMobile = destinationCusMobile;
            try {
                MappingForm mf = new MappingForm();
                mf = (MappingForm) dao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);

            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig");
                logger.info("*****************END*****************");
                return mapping.findForward("response");
            }

            long stanvalue = 0;
            try {
                stanvalue = StanDao.getStan(subk.getSubkBankID());
                logger.info("Stan Value" + stanvalue);
            } catch (Exception stanerr) {
                logger.info("Stan error" + stanerr);
            }
            long TransID = transDao.insertTxnDetails(String.valueOf(stanvalue), String.valueOf(BCOID), unique, Float.valueOf(transAmount), serviceType, sourceCusMobile, serviceProvider, "InProcess", channel, "FP", null);
            logger.info("TransId:"+TransID);
            balTranscourse.setTranID(String.valueOf(TransID));
            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            long transL = TransID;
            String stanvalue_req = String.valueOf(stanvalue);
            String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
            transDao.insertIsoRequestDetails(TransID, sourceCusMobile, "0", stanvalue + "", "312000", "FINC", transAmount, serviceType, rrn,
                    "0200", null, null, "0000000004", "BASXFTR", "1505", "20", bcoMobile, "102", bcoMobile, "003",
                    serviceProvider, null, unique);


            String ISOurl = url;
//                String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + transAmount + "&transtype=002&bcoid=" + BCOID + "&stan=" + stanvalue + "&srcmobile=" + Slst.get(4) + "&dstmobile=" + Dlst.get(4) + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&username=administrator&password=uniphore&authkey=Kvifnzo";
            //              logger.info("ISO Parameter" + ISoParameter);

            String ISoParameter = "flag=3&transid=" + TransID + "&transamt=" + transAmount + "&transtype=005&bcoid=" + BCOID + "&stan=" + stanvalue + "&dstmobile=" + destinationCusMobile + "&srcmobile=" + sourceCusMobile + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&datetime=" + transactionDatetime + "&username="+username+"&password="+password+"&authkey="+authKey;

            String terminalId = null;
            String terminalLoc = null;
            BCOTerminalDetailsDao termianalDao = new BCOTerminalDetailsDao();
            if (termianalDao.loadTerminalDetails(BCOID)) {
                terminalId = termianalDao.getTerminalId();
                terminalLoc = termianalDao.getTerminalLocation();
            }

            ISoParameter += "&terminalid=" + terminalId + "&terminalloc=" + terminalLoc + "&fp=" + fp;
            logger.info("ISO Parameter:" + ISoParameter);

            HashMap mappingResp = new UrlHit().hitServer(ISOurl, ISoParameter);
            logger.info("Response from Mapping server:" + mappingResp);


            if (mappingResp.isEmpty()) {
                logger.info("MappingServerError");
                uf1.setTransID(TransID);
                uf1.setTranIDStatus("FAIL");
                dao.mergeAndFlush(uf1);
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp("MappingServerError");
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

            //  logger.info("Calling new procedure with prize money ISOResponse_Dep_Webservice_V3(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ");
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
                logger.error("Error: "+e);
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
            isoResp.put("TransAMT", Integer.parseInt(transAmount));
            isoResp.put("BALANCE", Balance);
            isoResp.put("MessageType", MTI);
            isoResp.put("AIIC", AIIC);
            isoResp.put("Field54Reserved", Field54);
            isoResp.put("Bank_Associated", serviceProvider);
            isoResp.put("previousFloat", 0);
            isoResp.put("currentFloat", 0);
            isoResp.put("BCOID", BCOID);
            isoResp.put("FloatFlag", "0");

            logger.info("ISO response parameters inserting into DB:" + isoResp);
            ISO_DetailsStoreDao ids = new ISO_DetailsStoreDao(isoResp);
            boolean isoRespReslt = ids.insertIsoResponse();

            logger.info("Inserting into iso_response status:" + isoRespReslt);

            if (ResCode.equalsIgnoreCase("00")) {
                balTranscourse.setBcoMobile(bcoMobile);
                balTranscourse.setBcoID((BCOID));
                balTranscourse.setTranID(String.valueOf(TransID));
                balTranscourse.setSrcCUSMob(source);
                balTranscourse.setCusName(customer_name);
                balTranscourse.setTransType("BalanceEnquiry");
                balTranscourse.setTransAMT("0");
                balTranscourse.setTransDateTime(transactionDatetime);
                balTranscourse.setBcoBank(serviceProvider);
                balTranscourse.setSrcBal(Balance);
                balTranscourse.setBcoReason("00");
                balTranscourse.setBcoDesp("Success");
                balTranscourse.setSrcACC(account);

                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("005");
                transactionForm1.setTransAMT(Integer.valueOf(transAmount));
                transactionForm1.setUcid(Long.valueOf(unique));
                transactionForm1.setCusMob(source);
                transactionForm1.setBcoID(BCOID);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                transactionForm1.setAuthType(authType);
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("Success");
                transactionForm1.setStan(stanvalue);
                transactionForm1.setEmpID(empID);

            } else {
                balTranscourse.setBcoMobile(bcoMobile);
                balTranscourse.setBcoID((BCOID));
                balTranscourse.setTranID(String.valueOf(TransID));
                balTranscourse.setSrcCUSMob(source);
                balTranscourse.setCusName(customer_name);
                balTranscourse.setTransType("WithDrawal");
                balTranscourse.setTransAMT("0");
                balTranscourse.setTransDateTime(transactionDatetime);
                balTranscourse.setBcoBank(serviceProvider);
                balTranscourse.setSrcBal(Balance);
                balTranscourse.setBcoReason("30");
                balTranscourse.setBcoDesp("FAIL");
                balTranscourse.setSrcACC(account);
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("005");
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
                        String respMsg = transDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + respMsg);
                        balTranscourse.setBcoReason(ResCode);
                        balTranscourse.setBcoDesp(respMsg);
                        transactionForm1.setTransStatus("FAIL");
                        dao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("response");
                    } catch (Exception e) {
                        logger.error("Error: "+e);
                    }
                }
                try {
                    dao.mergeAndFlush(transactionForm1);
                } catch (Exception transupadteerr) {
                    logger.info("transupadteerr" + transupadteerr);
                    logger.info("invalid_Txfailed");
                    //  return mapping.findForward("response");
                }
            } catch (Exception e) {
                transactionForm1.setBcoID(BCOID);
                logger.info(unique);
                transactionForm1.setUcid(Long.valueOf(unique));

                //money as integer it become to change to money datatype 
                transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("005");

                transactionForm1.setCusMob(source);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                logger.info("Trans Catch Channel" + channel);
                //transactionForm1.setProcessStatus(0);
                transactionForm1.setAuthType(authType);
                transactionForm1.setTransID(transL);

                transactionForm1.setTransStatus("FAIL");
                dao.mergeAndFlush(transactionForm1);
                logger.info("invalid_Txfailed");
                logger.error(e.getMessage());
                balTranscourse.setBcoReason("S5");
                balTranscourse.setBcoDesp("Unable to process request");
                return mapping.findForward("response");
            }
            logger.info("BCO ID" + BCOID);
            logger.info("BCO ID  " + BCOID);
            String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            logger.info("updatetime  " + updatetime);
            logger.info("source mobile " + source);
            try {
                claf.setTransAmount(0);
                claf.setCusMobileNumber(source);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);
                dao.mergeAndFlush(claf);
            } catch (Exception limiterrr) {
                logger.info("limiterrrS" + limiterrr);
            }
            logger.info("TRANSACTION SUCCESS");
            balTranscourse.setBcoReason("00");
            balTranscourse.setBcoDesp("SUCCESS");
            return mapping.findForward("response");

        } catch (Exception e) {
            logger.error("Ex:" + MyException.getExceptionLog(e));
            balTranscourse.setBcoReason("S5");
            balTranscourse.setBcoDesp("Unable to process this transction. Please try after some time");
            return mapping.findForward("response");

        } finally {
            dao.closeDBConnections();
            logger.info("*****************END*****************");
        }
    }
}
