/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.StanDao;
import com.subk.form.MappingServerResponseJB;
import com.subk.util.Constants;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.TransactionDao;
import com.subk.util.ParseInputStream;
import com.subk.util.RRN_Formation;
import com.subk.validator.TransactionValidator;
import com.uniphore.common.UrlHit;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.DepositForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;

/**
 *
 * @author Ramakrishna-IT
 */
public class BankLoanRecoveryAction extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String RESPONSE_FORWARD = "response";
    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("archUsername");
    private final String password = rb.getString("archPassword");
    private final String authKey = rb.getString("archAuthKey");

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

        float currentFloat = 0, allowFloat = 0, depAmount = 0;

        logger = log.getLogger(BankLoanRecoveryAction.class);
        logger.info("################ Bank Loan Recovery  #################");
        DepositForm deposit = (DepositForm) form;
        TransactionDetailsForm transactionForm = new TransactionDetailsForm();
        HibernateDAO hDao = new HibernateDAO();
        TransactionDao tDao = new TransactionDao();
        ISO_DetailsStoreDao ids = null;
        StanDao stanDao = new StanDao();
//        DatabaseDao dbdao = new DatabaseDao();
        ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
        try {
            InputStream is = request.getInputStream();
            ParseInputStream pis = new ParseInputStream();
            HashMap hm = pis.parseByDom(is);

            deposit.initializeParameters(hm);

            MessageResources messageResources = getResources(request);

            String bcoMobile = deposit.getBcoMobile();
            String bcoPin = deposit.getBcoPin();
            String cusMobile = deposit.getSrcCUSMob();
            String transAmt = deposit.getTransAMT();
            String serviceType = deposit.getServiceType();
            String serviceProvider = deposit.getBank();
            String channel = deposit.getChannel();


            String empID = "";
            int bcoID = 0;
            String customer_name = "";

            if (bcoMobile == null || bcoPin == null || cusMobile == null || transAmt == null || serviceType == null) {

                deposit.setStatus("S5");
                deposit.setReason("Pass all parameters");
                return mapping.findForward(RESPONSE_FORWARD);
            }


            if (!serviceType.equalsIgnoreCase(Constants.BANK_LOAN_RECOVERY)) {
                deposit.setStatus("S5");
                deposit.setReason("Invalid Service type");
                return mapping.findForward(RESPONSE_FORWARD);
            }


            TransactionValidator validations = new TransactionValidator();
            //Validating Bco profile

            if (!validations.isValidBcoProfile(bcoMobile, bcoPin)) {
                deposit.setStatus("S5");
                deposit.setReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            try {
                BCOLoginForm bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
                bcoID = bcoDetails.getBcoID();
                serviceProvider = bcoDetails.getBcoBank();
                empID = bcoDetails.getEmpID();
                logger.info("bc bank:" + serviceProvider);
                deposit.setBcoID(String.valueOf(bcoID));
                deposit.setBank(serviceProvider);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }



            try {
                Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, cusMobile);
                customer_name = cdaf.getCusName();
                deposit.setCusName(customer_name);
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
            }



            //Validating customer profile
            if (!validations.isValidCustomerMapping(cusMobile, bcoMobile)) {
                deposit.setStatus("S5");
                deposit.setReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }


            //Validating bco float  


            if (!validations.isBcoHaveValidFloat(bcoID, Float.parseFloat(transAmt), Constants.DEC_FLOAT_FLAG)) {
                deposit.setStatus("S5");
                deposit.setReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }

            //Validating Service Down status
            if (!validations.isServiceUp(Constants.BANK_LOAN_RECOVERY, serviceProvider)) {
                deposit.setStatus("S5");
                deposit.setReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }



            //Validating customer transaction limits
            if (!validations.isCustomerTxnWithinTxnLimits(serviceProvider, cusMobile, bcoID, serviceType)) {
                deposit.setStatus("S");
                deposit.setReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }


            if (!validations.isTxnHaveproperTimegap(cusMobile, bcoID)) {
                deposit.setStatus("S5");
                deposit.setReason(validations.getReason());
                return mapping.findForward(RESPONSE_FORWARD);
            }


            String bankID = "";
            String url = "";
            try {
                SubkConfForm subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                MappingForm mf = (MappingForm) hDao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);
            } catch (Exception e) {
                logger.error("invalid_bankname_Subkconfig" + e.getMessage());
                deposit.setStatus("S5");
                deposit.setReason(messageResources.getMessage("Deposit.invalid_Bank_Reason"));
                return mapping.findForward(RESPONSE_FORWARD);
            }



            long stanvalue = 0;
            String rrn = "0";

            try {
                stanvalue = stanDao.getStan(bankID);//.getStan(session_subk, application_name, bankID);
                logger.info("STAN:" + stanvalue);
                rrn = new RRN_Formation().formRRN(String.valueOf(stanvalue), serviceProvider);
            } catch (Exception errstan) {
                logger.error("Stan error" + errstan);
                deposit.setStatus("S5");
                deposit.setReason("Unable to crated STAN");
                return mapping.findForward(RESPONSE_FORWARD);
            }

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            java.util.Date today = new java.util.Date();
            String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            long TransID = 0;
            TransactionDao txnDao = new TransactionDao();
            TransID = txnDao.insertTxnDetails(String.valueOf(stanvalue), String.valueOf(bcoID), unique, Float.valueOf(transAmt), serviceType, cusMobile, serviceProvider, "InProcess", channel, "FP", null);
            logger.info("TransID:" + TransID);
            if (TransID == 0) {
                logger.info("reason:" + txnDao.getReason());
                logger.info("Unable to save transaction details");
                deposit.setStatus("S5");
                deposit.setReason("Unable to save transaction details");
                return mapping.findForward(RESPONSE_FORWARD);
            }

            
            txnDao.insertIsoRequestDetails(TransID, cusMobile, "0", stanvalue + "", "401010", "FINC", transAmt, serviceType, rrn,
                    "0200", null, null, "0000000004", "BASXFTR", "1505", "20", bcoMobile, "102", bcoMobile, "003",
                    serviceProvider, null, unique);
            
            
            TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
            long transL = 0;
            try {
                transL = TransID;
                String trans = String.valueOf(transL);
                String ISOurl = url;
                String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + transAmt + "&transtype=" + serviceType + "&bcoid=" + bcoID + "&stan=" + stanvalue + "&dstmobile=0&srcmobile=" + cusMobile + "&acctype=1&dstacctype=1&bid=" + bankID + "&datetime=" + transactionDatetime + "&username="+username+"&password="+password+"&authkey="+authKey;
                logger.info("ISO Parameter" + ISoParameter);


                HashMap mappingResp = new UrlHit().hitServer(ISOurl, ISoParameter);

//                HashMap mappingResp=new HashMap();
//                mappingResp.put("ProcCode", "401010");
//                mappingResp.put("TransAmt", transAmt);
//                mappingResp.put("SysTracNum",stanvalue);
//                mappingResp.put("TransTime",transactionDatetime);
//                mappingResp.put("AIIC", "0000000004");
//                mappingResp.put("ResCode", "00");
//                mappingResp.put("MTI", "210");
//                mappingResp.put("Field54", "0");
//                mappingResp.put("Balance", "1000");
//                mappingResp.put("Account", "123456789012345");
//                mappingResp.put("Field60", "2010201020102010BASX");










                logger.info("Response from Mapping server:" + mappingResp);
                if (mappingResp.size() == 0) {
                    logger.info("MappingServerError");
                    deposit.setStatus("S5");
                    deposit.setReason("MappingServerError");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
//                    session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                    hDao.mergeAndFlush(uf1);
//                    session_subk.merge(uf1);
//                    session_subk.flush();
                    return mapping.findForward(RESPONSE_FORWARD);
                }
                MappingServerResponseJB mappingJB = new MappingServerResponseJB();
                mappingJB.initializeParameters(mappingResp);

                String ProcCode = mappingJB.getProcCode();
                String TransAmt = mappingJB.getTransAmt();
                String SysTracNum = mappingJB.getSysTranceNum();
                String TransTime = mappingJB.getTransTime();
                String AIIC = mappingJB.getAiic();
                String ResCode = mappingJB.getRespCode();

                String MTI = mappingJB.getMti();
                String Field54 = mappingJB.getMti();
                String Balance = mappingJB.getBalance();
                String Field60 = mappingJB.getField60();
                String account = mappingJB.getAccNo();
                try {
                    if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                        if (Long.valueOf(SysTracNum) != stanvalue) {
                            logger.warn("@@@ STAN mismatch in CBS Request and Response. Request STAN:" + stanvalue + "; Response STAN:" + SysTracNum);
                            logger.info("Transaction Failed.");
                            logger.info("Response code:S21");
                            ResCode = "S21";
                        }
                    }
                } catch (Exception e) {
                    logger.error("Ex:" + e.getMessage());
                }

                try {
                    BCOFloatForm BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(bcoID));
                    currentFloat = BcoFloat.getCurrentFloatAmount();
                } catch (Exception e) {
                    logger.error("Ex:" + e.getMessage());
                }
                HashMap isoResp = new HashMap();
                isoResp.put("TransNumber", TransID);
                isoResp.put("SRCMobile", cusMobile);
                isoResp.put("DSTMobile", "0");
                isoResp.put("STAN", SysTracNum);
                isoResp.put("ProcessingCode", "401010");
                isoResp.put("Field60Reserved", Field60);
                isoResp.put("DateTime", transactionDatetime);
                isoResp.put("ResponseCode", ResCode);
                isoResp.put("TransAMT", Integer.parseInt(TransAmt));
                isoResp.put("BALANCE", Balance);
                isoResp.put("MessageType", MTI);
                isoResp.put("AIIC", AIIC);
                isoResp.put("Field54Reserved", Field54);
                isoResp.put("Bank_Associated", serviceProvider);
                isoResp.put("previousFloat", currentFloat);
                if (ResCode.equals("00")) {
                    currentFloat = currentFloat - Integer.parseInt(TransAmt);
                }
                isoResp.put("currentFloat", currentFloat);
                isoResp.put("BCOID", bcoID);
                isoResp.put("FloatFlag", "1");
                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();


                logger.info("Inserting into iso_response status:" + isoRespReslt);


                if (ResCode.equalsIgnoreCase("00")) {
                    deposit.setBcoMobile(bcoMobile);
                    deposit.setBcoID(String.valueOf(bcoID));
                    deposit.setTransid(trans);
                    //depositForm.setDstCUSMob(sourceCusMobile);
                    deposit.setCusName(customer_name);
                    deposit.setTransType("Bank Loan Recovery");
                    deposit.setTransAMT(TransAmt);
                    deposit.setTransDateTime(transactionDatetime);
                    System.out.print(deposit.getTransAMT());
                    logger.info("Before setting " + serviceProvider);
                    deposit.setBank(serviceProvider);
                    deposit.setBalance(Balance);
                    deposit.setStatus("00");
                    deposit.setReason("Success");
                    //depositForm.setSaccount(sacc);
                    deposit.setSaccount(account);
                    deposit.setDaccount(account);//(saccount);
                    // deposit.setPrizeMoney(prizeMoney);


                    transactionForm1.setBcoID(bcoID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmt));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType(serviceType);

                    transactionForm1.setEmpID(empID);
                    transactionForm1.setCusMob(cusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);
                    //  transactionForm1.setAuthType(authType);
                    transactionForm1.setAuthType("FP");
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("Success");
                    transactionForm1.setStan(stanvalue);


                } else {
                    deposit.setBcoMobile(bcoMobile);
                    deposit.setBcoID(String.valueOf(bcoID));
                    deposit.setTransid(trans);
                    //depositForm.setDstCUSMob(sourceCusMobile);
                    deposit.setCusName(customer_name);
                    deposit.setTransType("Deposit");
                    deposit.setTransAMT(transAmt);
                    deposit.setTransDateTime(transactionDatetime);
                    System.out.print(deposit.getTransAMT());
                    logger.info("Before setting " + serviceProvider);
                    deposit.setBank(serviceProvider);
                    deposit.setBalance(Balance);
                    deposit.setStatus(ResCode);
                    deposit.setReason("FAIL");
                    //depositForm.setSaccount(sacc);
                    deposit.setSaccount(account);
                    deposit.setDaccount(account);//(saccount);



                    transactionForm1.setBcoID(bcoID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmt));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType(serviceType);

                    transactionForm1.setEmpID(empID);

                    transactionForm1.setCusMob(cusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);
                    //   transactionForm1.setAuthType(authType);
                    transactionForm1.setAuthType("FP");
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("FAIL");
                    transactionForm1.setStan(stanvalue);




                }

                /*    if (ResCode.equalsIgnoreCase("00") &&  !isoRespReslt) {
                 deposit.setReason(ids.getReason());
                 deposit.setStatus(ids.getStatus());
                   
                 transactionForm1.setRemarks("CBS response is not stored");
                 transactionForm1.setTransStatus("FAIL");
                    
                 session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                 session_subk.merge(transactionForm1);
                 session_subk.flush();  
                 return mapping.findForward(RESPONSE_FORWARD); 
                 }
                 */
                if (!isoRespReslt) {
                    transactionForm1.setRemarks("CBS response is not stored");
                }

                if (!ResCode.equalsIgnoreCase("00")) {
                    try {
                        String respMsg = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + respMsg);
                        deposit.setReason(respMsg);
                        deposit.setStatus(ResCode);
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward(RESPONSE_FORWARD);

                    } catch (Exception e) {
                        logger.error("Error while getting Responsecode message:" + e.getMessage());
                        return mapping.findForward(RESPONSE_FORWARD);
                    }
                }

                try {
                    hDao.mergeAndFlush(transactionForm1);
                } catch (Exception transupadteerr) {
                    logger.info("transupadteerr" + transupadteerr);
//                    logger.info("invalid_Txfailed");
//                    deposit.setStatus("S5");
//                    deposit.setReason("Unable to process");
//                    return mapping.findForward(RESPONSE_FORWARD);
                }

            } catch (Exception e) {
                transactionForm1.setBcoID(bcoID);
                logger.info(unique);
                transactionForm1.setUcid(Long.valueOf(unique));
                transactionForm1.setTransAMT(Integer.valueOf(transAmt));
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType(serviceType);
                transactionForm1.setCusMob(cusMobile);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                transactionForm1.setAuthType("FP");
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("FAIL");
                hDao.mergeAndFlush(transactionForm1);
                logger.info("invalid_Txfailed");

//                return mapping.findForward("invalid_Txfailed");

                logger.error("Exception occured processing CBS Response" + e.getMessage());
                String result = messageResources.getMessage("Deposit.invalid_Txfailed_Reason");
                logger.info("Result:" + result);
                deposit.setStatus("S5");
                deposit.setReason(result);
                return mapping.findForward(RESPONSE_FORWARD);

            }


            SimpleDateFormat formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            logger.info("updatetime  " + updatetime);


            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            try {
                logger.info("source mobile " + cusMobile);
                claf.setTransAmount(Float.valueOf(transAmt));
                claf.setCusMobileNumber(cusMobile);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);
                hDao.saveAndFlush(claf);
                logger.info("Customer_LimitAmt table is updated successfully");
            } catch (Exception limiterr) {
                logger.info("limiterr " + limiterr);
            }
//            logger.info("SUCCESS");
            //   deposit.setTransAMT(Integer.toString(Integer.parseInt(transAmt)));
//            deposit.setStatus("00");
//            deposit.setReason("SUCCESS");
            return mapping.findForward(RESPONSE_FORWARD);

        } catch (Exception e) {
            logger.error(e.getMessage());
            deposit.setStatus("S5");
            deposit.setReason("Unable to process. please try after some time");
            return mapping.findForward(RESPONSE_FORWARD);


        } finally {
            logger.info("Final Status:" + deposit.getStatus());
            logger.info("Final Reason:" + deposit.getReason());
            hDao.closeDBConnections();
            stanDao.closeDBConnections();
            ids.closeDBConnections();
//            ConnectionManager.closeHibernateSession(session_subk);
            logger.info("------- END -----");


        }


    }
}
