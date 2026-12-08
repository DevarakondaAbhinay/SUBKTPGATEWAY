/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.form.MappingServerResponseJB;
import com.subk.util.Constants;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.util.ParseInputStream;
import com.subk.util.RRN_Formation;
import com.subk.validator.RecurringDepositValidator;
import com.uniphore.common.UrlHit;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.DepositForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.ISORequestForm;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.forms.UCIDForm;
import java.io.InputStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna-IT
 */
public class RecurringDepositTxnAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    public static final String RESPONSE = "response";
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("archUsername");
    private final String password = rb.getString("archPassword");
    private final String authKey = rb.getString("archAuthKey");

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {


        long TransID = 0;

        logger = log.getLogger(RecurringDepositTxnAction.class);
        logger.info("################ Recurring Deposit Action #################");

        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");;
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");

        //   formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        //  formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        SimpleDateFormat formatter2 = new SimpleDateFormat("MM/dd/yyyy");
        java.util.Date today = new java.util.Date();

        InputStream is = request.getInputStream();
        ParseInputStream pis = new ParseInputStream();
        HashMap reqFields = pis.parseByDom(is);

        //DepositForm depositDetails=(DepositForm)form;
        DepositForm depositDetails = new DepositForm();
        request.setAttribute("rdResponse", depositDetails);

        TransactionDetailsForm transForm = new TransactionDetailsForm();
//        ResponseCodeMessage2 rcm=new ResponseCodeMessage2("SUBK");
        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        TransactionDao tDao = new TransactionDao();

        ISO_DetailsStoreDao ids = null;
        request.setAttribute("form", depositDetails);
        ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
        String customer_name = "";
        String serviceProvider = "";
        TransactionDao transDao = new TransactionDao();
        try {
            depositDetails.initializeParameters(reqFields);

            String bcoMobileNo = depositDetails.getBcoMobile();
            String bcoPin = depositDetails.getBcoPin();
            String customerMobileNo = depositDetails.getSrcCUSMob();
            //  String accType=depositDetails.getAccType();
            String amount = depositDetails.getTransAMT();
            String serviceType = depositDetails.getServiceType();
            String transType = depositDetails.getTransType();

            String channel = depositDetails.getChannel();
            String termType = depositDetails.getRdTermType();
            String termAmt = depositDetails.getRdTermAmt();




            logger.info("bcoMobileNo:" + bcoMobileNo);
            logger.info("bcoPin:" + bcoPin);
            logger.info("customerMobileNo:" + customerMobileNo);
            logger.info("amount:" + amount);
            logger.info("serviceType:" + serviceType);
            logger.info("transType:" + transType);
            logger.info("serviceProvider:" + serviceProvider);
            logger.info("Term Type:" + termType);
            logger.info("Term Amount:" + termAmt);



            if (bcoMobileNo == null || bcoPin == null || customerMobileNo == null || amount == null || serviceType == null) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Missing Input parameters");
                return mapping.findForward(RESPONSE);
            }

            logger.info("All the parameters are supplied");


            if (serviceType == null || !serviceType.equalsIgnoreCase(Constants.RECURRING_DEPOSIT)) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Invalid Service type");
                return mapping.findForward(RESPONSE);
            }


            int bcoID = 0;




            RecurringDepositValidator rdValidator = new RecurringDepositValidator();
            if (!rdValidator.isValidBcoProfile(bcoMobileNo, bcoPin)) {
                depositDetails.setStatus("S5");
                depositDetails.setReason(rdValidator.getReason());
                return mapping.findForward(RESPONSE);
            }



            BCOLoginForm bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobileNo);
            bcoID = bcoDetails.getBcoID();

            serviceProvider = bcoDetails.getBcoBank();
            String empID = bcoDetails.getEmpID();

            logger.info("bc bank:" + serviceProvider);

            depositDetails.setBcoID(String.valueOf(bcoID));
            depositDetails.setBank(serviceProvider);


            //Code to check customer profile

            String respCode;
            String respMsg;
            //  ResponseCodeMessage rcm=new ResponseCodeMessage("SUBK");


            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, customerMobileNo);
            String cusBank = cdaf.getBankAssociated();
            customer_name = cdaf.getCusName();
            logger.info("Customer bank:" + cusBank);
            if (cusBank == null) {
                respCode = "S9";
                respMsg = tDao.getResponseCodeMessge(respCode, cusBank);
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }


            if (!serviceProvider.equalsIgnoreCase(cusBank)) {

                respCode = "S10";
                respMsg = tDao.getResponseCodeMessge(respCode, cusBank);
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }


            if (serviceProvider.equalsIgnoreCase("CLAB")) {
                String cusHubID = cdaf.getHubID();
                String bcHubID = bcoDetails.getHubID();

                if (bcHubID == null) {
                    respCode = "S22";
                    respMsg = tDao.getResponseCodeMessge(respCode, cusBank);
                    depositDetails.setStatus(respCode);
                    depositDetails.setReason(respMsg);
                    return mapping.findForward(RESPONSE);
                }
                if (cusHubID == null) {
                    respCode = "S23";
                    respMsg = tDao.getResponseCodeMessge(respCode, cusBank);
                    depositDetails.setStatus(respCode);
                    depositDetails.setReason(respMsg);
                    return mapping.findForward(RESPONSE);
                }

                if (!bcHubID.equalsIgnoreCase(cusHubID)) {
                    respCode = "S24";
                    respMsg = tDao.getResponseCodeMessge(respCode, cusBank);
                    depositDetails.setStatus(respCode);
                    depositDetails.setReason(respMsg);
                    return mapping.findForward(RESPONSE);
                }


            } else if (cdaf.getBcoID() != bcoID) {
                respCode = "S5";
                respMsg = "Customer is not mapped to BC";
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);

            }




            if (!rdValidator.isValidateTxnAmt(customerMobileNo, Integer.parseInt(amount))) {
                respCode = "S5";
                respMsg = rdValidator.getReason();
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }





            if (!rdValidator.isBcoHaveValidFloat(bcoID, Float.parseFloat(amount), Constants.DEC_FLOAT_FLAG)) {
                depositDetails.setStatus("S5");
                depositDetails.setReason(rdValidator.getReason());
                return mapping.findForward(RESPONSE);
            }




            if (!rdValidator.isServiceUp(Constants.RECURRING_DEPOSIT, serviceProvider)) {
                depositDetails.setStatus("S5");
                depositDetails.setReason(rdValidator.getReason());
                return mapping.findForward(RESPONSE);
            }








            if (!rdValidator.isTxnHaveproperTimegap(customerMobileNo, bcoID)) {
                depositDetails.setStatus("S5");
                depositDetails.setReason(rdValidator.getReason());
                return mapping.findForward(RESPONSE);
            }


            //insert transaction details
            String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            TransactionDetailsForm transactionForm = new TransactionDetailsForm();
            try {
                transactionForm.setBcoID(bcoID);
                transactionForm.setUcid(Long.valueOf(unique));
                //money as integer it become to change to money datatype 
                transactionForm.setTransAMT(Integer.valueOf(amount));
                transactionForm.setTransDateTime(transactionDatetime);
                transactionForm.setCapDateTime(transactionDatetime);
                transactionForm.setTransType(serviceType);
                transactionForm.setTransStatus("InProcess");
                transactionForm.setCusMob(customerMobileNo);
                transactionForm.setBcoBank(serviceProvider);
                transactionForm.setChannel(channel);
                transactionForm.setAuthType("FP");
                transactionForm.setEmpID(empID);
                Serializable id = hDao.saveAndFlush(transactionForm);
                Long trans = (Long) id;
                TransID = trans.longValue();
            } catch (Exception Transerr) {
                logger.info("Transerr" + Transerr);
                Transerr.printStackTrace();
            }
            SubkConfForm subk = new SubkConfForm();
            String bankID = "";
            try {
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
                logger.info(" getSubkCusID :" + subk.getSubkCusID());
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                logger.info(" getIsoService :" + subk.getIsoService());
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig" + e);
                e.printStackTrace();
                depositDetails.setStatus("S5");
                depositDetails.setReason("Invalid bank Name");
                return mapping.findForward(RESPONSE);
            }

            String url = "";
            try {
                MappingForm mf = new MappingForm();
                mf = (MappingForm) hDao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);

            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig" + e);
                e.printStackTrace();
                depositDetails.setStatus("S5");
                depositDetails.setReason("Invalid bank Name in Mapping");
                return mapping.findForward(RESPONSE);
            }
            long TransIDtransdetails = 0;
            try {
                UCIDForm ufcourse = new UCIDForm();
                List studentResult = hDao.loadObjectsList("from UCIDForm uf where UCID=" + unique + "");
                logger.info(studentResult.size() + "" + studentResult.get(0));
                for (int i = 0; i < studentResult.size(); i++) {
                    UCIDForm OB = (UCIDForm) studentResult.get(i);
                    TransIDtransdetails = OB.getTransID();
                }

            } catch (Exception errtransID) {
                logger.info("invalid_from UCIDForm uf where UCID=" + unique + "");
                logger.info("errtransID" + errtransID);
                errtransID.printStackTrace();
                depositDetails.setStatus("S5");
                depositDetails.setReason("Invalid UCID");
                return mapping.findForward(RESPONSE);
            }
            String MapURL = url;
            long stanvalue = 0;
            try {

                stanvalue = sDao.getStan(subk.getSubkBankID());
            } catch (Exception errstan) {
                logger.info("Stan error" + errstan);
                errstan.printStackTrace();
            }
            String stanvalue_req = String.valueOf(stanvalue);
            String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
            // connection = ConnectionManager.getDBConnection(application_name);
            try {
                HashMap isoReq = new HashMap();
                isoReq.put("TransNumber", TransID);
                isoReq.put("SRCMobile", customerMobileNo);
                isoReq.put("DSTMobile", "0");
                isoReq.put("Bank_Associated", serviceProvider);
                isoReq.put("UCID", unique);
                isoReq.put("ProcessingCode", "401010");
                isoReq.put("STAN", stanvalue);
                isoReq.put("Field60Reserved", "FINC");
                isoReq.put("TransAMT", Integer.parseInt(amount));
                isoReq.put("TransTYPE", serviceType);
                isoReq.put("RRN", rrn);
                isoReq.put("MessageType", "0200");
                isoReq.put("AIIC", "0000000004");
                isoReq.put("CATI_Ser1", "BASXFTR");
                isoReq.put("CATI_Ser2", "1505");
                isoReq.put("CANL_ID", "20");
                isoReq.put("CANL_Mobile", bcoMobileNo);
                isoReq.put("CCYCode", "102");
                isoReq.put("CCYCode", "102");
                isoReq.put("PAN", bcoMobileNo);
                isoReq.put("BRANCH_ID", "003");
                logger.info("ISO request parameters inserting into DB:" + isoReq);
                ids = new ISO_DetailsStoreDao(isoReq);
                boolean resp = false;
                resp = ids.insertIsoRequest();
                logger.info("ISO_Request parametes insertion result:" + resp);
                if (!resp) {
                    String result = "Unable to process transaction. Please try after some time.";
                    logger.info("Inserting into ISO_Request table is failed:" + result);
                    depositDetails.setStatus("S5");
                    depositDetails.setReason(result);
                    return mapping.findForward(RESPONSE);
                }
            } catch (Exception proerr) {
                logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                String result = "Unable to process transaction. Please try after some time.";
                logger.info("Inserting into ISO_Request table is failed:" + result);
                depositDetails.setStatus("S5");
                depositDetails.setReason(result);
                return mapping.findForward(RESPONSE);
            }
            ISORequestForm isoRequestForm = new ISORequestForm();
            TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
            long transL = 0;
            String ProcCode = "";
            String TransAmt = "";
            String SysTracNum = "";
            String TransTime = "";
            String AIIC = "";
            String ResCode = "";
            String MTI = "";
            String Field54 = "";
            String Balance = "";
            String Field60 = "";
            String account = "";
            try {
                transL = TransID;
                String trans = String.valueOf(transL);
                String ISOurl = url;
                String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + amount + "&transtype=" + serviceType + "&bcoid=" + bcoID + "&stan=" + stanvalue + "&dstmobile=0&srcmobile=" + customerMobileNo + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&datetime=" + transactionDatetime + "&username="+username+"&password="+password+"&authkey="+authKey;
                logger.info("ISO Parameter" + ISoParameter);
                HashMap mappingResp = new UrlHit().hitServer(ISOurl, ISoParameter);
                logger.info("Response from Mapping server:" + mappingResp);
                if (mappingResp.size() == 0) {
                    logger.info("MappingServerError");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    depositDetails.setStatus("S5");
                    depositDetails.setReason("Mapping server Error");
                    return mapping.findForward(RESPONSE);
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
                account = mappingJB.getAccNo();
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
                    e.printStackTrace();
                }
                BCOFloatForm BcoFloat = null;
                float currentFloat = 0;
                try {
                    BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(bcoID));
                    currentFloat = BcoFloat.getCurrentFloatAmount();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                HashMap isoResp = new HashMap();
                isoResp.put("TransNumber", TransID);
                isoResp.put("SRCMobile", customerMobileNo);
                isoResp.put("DSTMobile", "0");
                isoResp.put("STAN", SysTracNum);
                isoResp.put("ProcessingCode", "401010");
                isoResp.put("Field60Reserved", Field60);
                isoResp.put("DateTime", transactionDatetime);
                isoResp.put("ResponseCode", ResCode);
                isoResp.put("TransAMT", TransAmt);
                isoResp.put("BALANCE", Balance);
                isoResp.put("MessageType", MTI);
                isoResp.put("AIIC", AIIC);
                isoResp.put("Field54Reserved", Field54);
                isoResp.put("Bank_Associated", serviceProvider);
                isoResp.put("previousFloat", currentFloat);
//                if (ResCode.equals("00")) {
//                    currentFloat = currentFloat - Float.parseFloat(amount);
//                }
                isoResp.put("currentFloat", currentFloat);
                isoResp.put("BCOID", bcoID);
                isoResp.put("FloatFlag", "0");
                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();
                logger.info("Inserting into iso_response status:" + isoRespReslt);
                
                
                    if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                    boolean rslt = transDao.updateBcoFloat(bcoID, Constants.DEC_FLOAT_FLAG,Float.valueOf(amount), "NO", TransID, "", "", "", "", "");
                    if (!rslt) {
                        logger.info("Float Updation Attempt 1 failed");
                        rslt = transDao.updateBcoFloat(bcoID, Constants.DEC_FLOAT_FLAG, Float.valueOf(amount), "NO", TransID, "", "", "", "", "");
                        if (!rslt) {
                            logger.info("Float Updation Attempt 2 failed");
                            rslt = transDao.updateBcoFloat(bcoID, Constants.DEC_FLOAT_FLAG, Float.valueOf(amount), "NO", TransID, "", "", "", "", "");
                            if (!rslt) {
                                logger.info("Float Updation Attempt 3 failed");
                                ResCode = "S5";
                                String reason = transDao.getReason();
                                logger.info("Reason:" + reason);
                                depositDetails.setReason(reason);
                                depositDetails.setStatus(ResCode);
//                                transactionForm1.setTransStatus("FAIL");
//                                hDao.mergeAndFlush(transactionForm1);
                                transDao.updateTransactionStatus(TransID, "Fail", reason);
                                return mapping.findForward(RESPONSE);
                            }
                        }
                    }
                }
                
                
                
                
                
                
                
                if (ResCode.equalsIgnoreCase("00")) {
                    depositDetails.setBcoMobile(bcoMobileNo);
                    depositDetails.setBcoID(String.valueOf(bcoID));
                    depositDetails.setTransid(trans);
                    //depositForm.setDstCUSMob(sourceCusMobile);
                    depositDetails.setCusName(customer_name);
                    depositDetails.setTransType("Recurring Deposit");
                    depositDetails.setTransAMT(TransAmt);
                    depositDetails.setTransDateTime(transactionDatetime);
                    System.out.print(TransAmt);
                    logger.info("Before setting " + serviceProvider);
                    depositDetails.setBank(serviceProvider);
                    depositDetails.setBalance(Balance);
                    depositDetails.setStatus("00");
                    depositDetails.setReason("Success");
                    //depositForm.setSaccount(sacc);
                    depositDetails.setSaccount(account);
                    depositDetails.setDaccount(account);//(saccount);
                    //   depositDetails.setPrizeMoney(prizeMoney);
                    transactionForm1.setBcoID(bcoID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));
                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(amount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType(serviceType);

                    transactionForm1.setEmpID(empID);
                    transactionForm1.setCusMob(customerMobileNo);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    transactionForm1.setAuthType("FP");
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("Success");
                    transactionForm1.setStan(stanvalue);
                } else {
                    depositDetails.setBcoMobile(bcoMobileNo);
                    depositDetails.setBcoID(String.valueOf(bcoID));
                    depositDetails.setTransid(trans);
                    //depositForm.setDstCUSMob(sourceCusMobile);
                    depositDetails.setCusName(customer_name);
                    depositDetails.setTransType("Deposit");
                    depositDetails.setTransAMT(amount);
                    depositDetails.setTransDateTime(transactionDatetime);
                    System.out.print(amount);
                    logger.info("Before setting " + serviceProvider);
                    depositDetails.setBank(serviceProvider);
                    depositDetails.setBalance(Balance);
                    depositDetails.setStatus("30");
                    depositDetails.setReason("FAIL");
                    //depositForm.setSaccount(sacc);
                    depositDetails.setSaccount(account);
                    depositDetails.setDaccount(account);//(saccount);
                    transactionForm1.setBcoID(bcoID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));
                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(amount));
                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType(serviceType);
                    transactionForm1.setEmpID(empID);
                    transactionForm1.setCusMob(customerMobileNo);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);
                    //   transactionForm1.setAuthType(authType);
                    transactionForm1.setAuthType("FP");
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("FAIL");
                    transactionForm1.setStan(stanvalue);
                }
                if (!isoRespReslt) {
                    transactionForm1.setRemarks("CBS response is not stored");
                }
                if (!ResCode.equalsIgnoreCase("00")) {
                    try {
//                            ResponseCodeMessage2 rcm2 = new ResponseCodeMessage2(serviceProvider);

                        respMsg = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Respcode:" + ResCode);
                        logger.info("Failure Reason:" + respMsg);
                        depositDetails.setReason(respMsg);
                        depositDetails.setStatus(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward(RESPONSE);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                try {
                    hDao.mergeAndFlush(transactionForm1);
                } catch (Exception transupadteerr) {
                    logger.info("transupadteerr" + transupadteerr);
                    transupadteerr.printStackTrace();
                    logger.info("invalid_Txfailed");
                    depositDetails.setStatus("S5");
                    depositDetails.setReason("Invalid Txn Failed");
                    return mapping.findForward(RESPONSE);
                }
            } catch (Exception e) {
                transactionForm1.setBcoID(bcoID);
                logger.info(unique);
                transactionForm1.setUcid(Long.valueOf(unique));
                transactionForm1.setTransAMT(Integer.valueOf(amount));
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType(serviceType);
                transactionForm1.setCusMob(customerMobileNo);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                transactionForm1.setAuthType("FP");
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("FAIL");
                hDao.mergeAndFlush(transactionForm1);
                logger.info("invalid_Txfailed");
                e.printStackTrace();
                depositDetails.setStatus("S5");
                depositDetails.setReason("Invalid Txn Failed");
                return mapping.findForward(RESPONSE);
            }
            String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            logger.info("updatetime  " + updatetime);
            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            try {
                logger.info("source mobile " + customerMobileNo);
                claf.setTransAmount(Float.valueOf(amount));
                claf.setCusMobileNumber(customerMobileNo);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);
                hDao.saveAndFlush(claf);
            } catch (Exception limiterr) {
                logger.info("limiterr " + limiterr);
                limiterr.printStackTrace();
            }
            logger.info("valid_TxN SUCCESS");
            depositDetails.setTransAMT(amount);
            return mapping.findForward(RESPONSE);
        } catch (Exception e) {
            String respCode = "S5";
            logger.error("Exception occured in InitialDepositAction-execute():" + e.getMessage());
            String respMsg = tDao.getResponseCodeMessge(respCode, serviceProvider);
            depositDetails.setStatus(respCode);
            depositDetails.setReason(respMsg);
            return mapping.findForward(RESPONSE);



        } finally {
            logger.info("Final Status:" + depositDetails.getStatus());
            logger.info("Final Reason:" + depositDetails.getReason());
            logger.info("--------------- END ---------------");
            hDao.closeDBConnections();
            sDao.closeDBConnections();
            tDao.closeDBConnections();
            if (ids != null) {
                ids.closeDBConnections();
            }
            tDao.closeDBConnections();
        }



    }
}
