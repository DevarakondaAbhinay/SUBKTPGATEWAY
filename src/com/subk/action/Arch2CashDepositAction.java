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
import com.subk.validator.TransactionValidator;
import com.uniphore.common.UrlHit;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.DepositForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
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
public class Arch2CashDepositAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("archUsername");
    private final String password = rb.getString("archPassword");
    private final String authKey = rb.getString("archAuthKey");

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        logger = log.getLogger(Arch2CashDepositAction.class);

        HibernateDAO hDao = new HibernateDAO();
        TransactionDao transDao = new TransactionDao();
        ISO_DetailsStoreDao ids = null;

        String bcoMobile = "";
        String bcoPin = "";
        String channel = "";
        String destinationCusMobile = "";
        String isDummy = "";
        String serviceType = "";
        String sourceCusMobile = "0";
        String transAmount = "0";
        String transAmountP = "";
        String sourceCusPIN = "";
        int BCOID = 0;
        long TransID = 0;
        String pin = "";
        BCOLoginForm bco;
        String serviceProvider;
        SimpleDateFormat formatter;
        SimpleDateFormat formatter1;
        SimpleDateFormat formatter2;
        String DSTMobile = "0";
        int transAmtI;
        float currentFloat = 0, allowFloat = 0, depAmount = 0;
        float depositAmount;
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
        long stanvalue = 0;
        String customer_name = "";
        String account = "";
        String empID = null;
        String bankID = "";
        String url = "";
        String srcCUSPIN = "";
        int prizeMoney = 0;
        boolean serviceChkFlag = false;
        logger.info("#######################Arch2 CASH DEPOSIT#######################");
        String source;
        MessageResources messageResources = getResources(request);
        TransactionDetailsForm transactionForm = new TransactionDetailsForm();
        java.util.Date today = new java.util.Date();
        formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        formatter2 = new SimpleDateFormat("MM/dd/yyyy");
        try {
            DepositForm depositForm = (DepositForm) form;
            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            bcoMobile = depositForm.getBcoMobile();
            bcoPin = depositForm.getBcoPin();
            channel = depositForm.getChannel();
            destinationCusMobile = depositForm.getDstCUSMob();
            isDummy = depositForm.getIsDummy();
            serviceType = depositForm.getServiceType();
            sourceCusMobile = depositForm.getSrcCUSMob();
            transAmount = depositForm.getTransAMT();
            sourceCusPIN = depositForm.getSrcCUSPIN();
            transAmtI = Integer.valueOf(transAmount);
            logger.info("bcoMobile" + bcoMobile);
            logger.info("channel" + channel);
            logger.info("destinationCusMobile" + destinationCusMobile);
            logger.info("isDummy" + isDummy);
            logger.info("serviceType" + serviceType);
            logger.info("sourceCusMobile" + sourceCusMobile);
            logger.info("transAmount" + transAmount);

            TransactionValidator tvalidations = new TransactionValidator();
            if (!tvalidations.isValidBcoProfile(bcoMobile, bcoPin)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tvalidations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }

            BCOLoginForm bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
            BCOID = bcoDetails.getBcoID();
            serviceProvider = bcoDetails.getBcoBank();
            empID = bcoDetails.getEmpID();
            depositAmount = Float.parseFloat(transAmount);

            if (!tvalidations.isBcoHaveValidFloat(BCOID, depositAmount, Constants.DEC_FLOAT_FLAG)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tvalidations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }

            if (!tvalidations.isValidCustomerMapping(sourceCusMobile, bcoMobile)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tvalidations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }

//            if (!tvalidations.isValidCustomerProfile(sourceCusMobile, sourceCusPIN)) {
//                depositForm.setStatus("S5");
//                depositForm.setReason(tvalidations.getReason());
//                return mapping.findForward("TRANSACTION_FAILED");
//            }




            //Validating Service Down status
            if (!tvalidations.isServiceUp(Constants.deposit_Type, serviceProvider)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tvalidations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }


            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, sourceCusMobile);
            customer_name = cdaf.getCusName();


            if (!tvalidations.isTxnHaveproperTimegap(sourceCusMobile, BCOID)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tvalidations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");

            }


            if (!tvalidations.isCustomerTxnWithinTxnLimits(serviceProvider, sourceCusMobile, transAmtI, serviceType)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tvalidations.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }

            //insert transaction details
//            String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            String unique = DateTimeUtil.getDateTimeMillisec();
            logger.info(unique);
//            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            String transactionDatetime = DateTimeUtil.getDateTime();
            try {
                transactionForm.setBcoID(BCOID);
                transactionForm.setUcid(Long.valueOf(unique));
                //money as integer it become to change to money datatype 
                transactionForm.setTransAMT(Integer.valueOf(transAmount));
                transactionForm.setTransDateTime(transactionDatetime);
                transactionForm.setCapDateTime(transactionDatetime);
                transactionForm.setTransType("001");
                transactionForm.setTransStatus("InProcess");
                transactionForm.setCusMob(sourceCusMobile);
                transactionForm.setBcoBank(serviceProvider);
                transactionForm.setChannel(channel);
                transactionForm.setAuthType("FP");
                transactionForm.setEmpID(empID);
                Serializable id = hDao.saveAndFlush(transactionForm);
                Long trans = (Long) id;
                TransID = trans.longValue();
                logger.info("Generated Transaction Id:" + TransID);
            } catch (Exception Transerr) {
                logger.info("Transerr" + Transerr);
            }
            SubkConfForm subk = new SubkConfForm();
            try {
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
                logger.info(" getSubkCusID :" + subk.getSubkCusID());
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                logger.info(" getIsoService :" + subk.getIsoService());
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig" + e);
                return mapping.findForward("invalid_bankname_Subkconfig");
            }
            try {
                MappingForm mf = new MappingForm();
                mf = (MappingForm) hDao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig" + e);
                return mapping.findForward("invalid_bankname_Subkconfig");
            }
//            long TransIDtransdetails = 0;
//            try {
//                UCIDForm ufcourse = new UCIDForm();
//                //check session
//                List studentResult = hDao.loadObjectsList("from UCIDForm uf where UCID=" + unique + "");
//                logger.info(studentResult.size() + "" + studentResult.get(0));
//                for (int i = 0; i < studentResult.size(); i++) {
//                    UCIDForm OB = (UCIDForm) studentResult.get(i);
//                    TransIDtransdetails = OB.getTransID();
//                }
//
//            } catch (Exception errtransID) {
//                logger.info("invalid_from UCIDForm uf where UCID=" + unique + "");
//                logger.info("errtransID" + errtransID);
//                errtransID.printStackTrace();
//                return mapping.findForward("Invalid");
//            }
            
            try {
                stanvalue = StanDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
            } catch (Exception errstan) {
                logger.info("Stan error" + MyException.getExceptionLog(errstan));
                depositForm.setStatus("S5");
                depositForm.setReason("STAN generation problem");
                return mapping.findForward("TRANSACTION_FAILED");
            }
            String stanvalue_req = String.valueOf(stanvalue);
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
                isoReq.put("TransAMT", transAmtI);
                isoReq.put("TransTYPE", "001");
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
                    depositForm.setStatus("S5");
                    depositForm.setReason(result);
                    return mapping.findForward("TRANSACTION_FAILED");
                }
            } catch (Exception proerr) {
                logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                String result = "Unable to process transaction. Please try after some time.";
                logger.info("Inserting into ISO_Request table is failed:" + result);
                depositForm.setStatus("S5");
                depositForm.setReason(result);
                return mapping.findForward("TRANSACTION_FAILED");
            }
//            ISORequestForm isoRequestForm = new ISORequestForm();
            TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
            long transL = 0;
            try {
                transL = TransID;
                String trans = String.valueOf(transL);
                String ISOurl = url;
                String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + transAmount + "&transtype=001&bcoid=" + BCOID + "&stan=" + stanvalue + "&dstmobile=0&srcmobile=" + sourceCusMobile + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&datetime=" + transactionDatetime + "&username="+username+"&password="+password+"&authkey="+authKey;
                String terminalId = null;
                String terminalLoc = null;
                BCOTerminalDetailsDao termianalDao = new BCOTerminalDetailsDao();
                if (termianalDao.loadTerminalDetails(BCOID)) {
                    terminalId = termianalDao.getTerminalId();
                    terminalLoc = termianalDao.getTerminalLocation();
                }
//            fp=Base64Coder.decodeString(fp);
//            System.out.println("FP:"+fp);
                ISoParameter += "&terminalid=" + terminalId + "&terminalloc=" + terminalLoc;
                logger.info("ISO Parameter:" + ISoParameter);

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
                    logger.error("Error: "+e);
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
                isoResp.put("TransAMT", transAmtI);
                isoResp.put("BALANCE", Balance);
                isoResp.put("MessageType", MTI);
                isoResp.put("AIIC", AIIC);
                isoResp.put("Field54Reserved", Field54);
                isoResp.put("Bank_Associated", serviceProvider);
                isoResp.put("previousFloat", currentFloat);
                isoResp.put("currentFloat", currentFloat);
                isoResp.put("FloatFlag", "0");
                isoResp.put("BCOID", BCOID);

                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();
                logger.info("Inserting into iso_response status:" + isoRespReslt);


                if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                    boolean rslt = transDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                    if (!rslt) {
                        logger.info("Float Updation Attempt 1 failed");
                        rslt = transDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                        if (!rslt) {
                            logger.info("Float Updation Attempt 2 failed");
                            rslt = transDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                            if (!rslt) {
                                logger.info("Float Updation Attempt 3 failed");
                                ResCode = "S5";
                                String reason = transDao.getReason();
                                logger.info("Reason:" + reason);
                                depositForm.setReason(reason);
                                depositForm.setStatus(ResCode);
//                                transactionForm1.setTransStatus("FAIL");
//                                hDao.mergeAndFlush(transactionForm1);
                                transDao.updateTransactionStatus(TransID, "Fail", reason);
                                logger.info("*****************END*****************");
                                return mapping.findForward("TRANSACTION_FAILED");
                            }
                        }
                    }
                }
                if (ResCode.equalsIgnoreCase("00")) {
                    depositForm.setBcoMobile(bcoMobile);
                    depositForm.setBcoID(String.valueOf(BCOID));
                    depositForm.setTransid(trans);
                    //depositForm.setDstCUSMob(sourceCusMobile);
                    depositForm.setCusName(customer_name);
                    depositForm.setTransType("Deposit");
                    depositForm.setTransAMT(transAmount);
                    depositForm.setTransDateTime(transactionDatetime);
                    System.out.print(depositForm.getTransAMT());
                    logger.info("Before setting " + serviceProvider);
                    depositForm.setBank(serviceProvider);
                    depositForm.setBalance(Balance);
                    depositForm.setStatus("00");
                    depositForm.setReason("Success");
                    //depositForm.setSaccount(sacc);
                    depositForm.setSaccount(account);
                    depositForm.setDaccount(account);//(saccount);
                    depositForm.setPrizeMoney(prizeMoney);
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));
                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("001");

                    transactionForm1.setEmpID(empID);
                    transactionForm1.setCusMob(sourceCusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    transactionForm1.setAuthType("FP");
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("Success");
                    transactionForm1.setStan(stanvalue);
                } else {
                    depositForm.setBcoMobile(bcoMobile);
                    depositForm.setBcoID(String.valueOf(BCOID));
                    depositForm.setTransid(trans);
                    //depositForm.setDstCUSMob(sourceCusMobile);
                    depositForm.setCusName(customer_name);
                    depositForm.setTransType("Deposit");
                    depositForm.setTransAMT(transAmount);
                    depositForm.setTransDateTime(transactionDatetime);
                    System.out.print(depositForm.getTransAMT());
                    logger.info("Before setting " + serviceProvider);
                    depositForm.setBank(serviceProvider);
                    depositForm.setBalance(Balance);
                    depositForm.setStatus("30");
                    depositForm.setReason("FAIL");
                    //depositForm.setSaccount(sacc);
                    depositForm.setSaccount(account);
                    depositForm.setDaccount(account);//(saccount);
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));
                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));
                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("001");
                    transactionForm1.setEmpID(empID);
                    transactionForm1.setCusMob(sourceCusMobile);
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
                        String respMsg = transDao.getResponseCodeMessge(ResCode, serviceProvider);;
                        logger.info("Failure Respcode:" + ResCode);
                        logger.info("Failure Reason:" + respMsg);
                        depositForm.setReason(respMsg);
                        depositForm.setStatus(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("TRANSACTION_FAILED");
                    } catch (Exception e) {
                        logger.error("Error: "+e);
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
                transactionForm1.setTransAMT(Integer.valueOf(transAmount));
                transactionForm1.setTransDateTime(transactionDatetime);
                transactionForm1.setCapDateTime(transactionDatetime);
                transactionForm1.setTransType("001");
                transactionForm1.setCusMob(sourceCusMobile);
                transactionForm1.setBcoBank(serviceProvider);
                transactionForm1.setChannel(channel);
                transactionForm1.setAuthType("FP");
                transactionForm1.setTransID(transL);
                transactionForm1.setTransStatus("FAIL");
                hDao.mergeAndFlush(transactionForm1);
                logger.info("invalid_Txfailed");
                logger.error("Error: "+e);
                return mapping.findForward("invalid_Txfailed");
            }
            String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
            logger.info("updatetime  " + updatetime);
            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            try {
                logger.info("source mobile " + sourceCusMobile);
                claf.setTransAmount(Float.valueOf(transAmount));
                claf.setCusMobileNumber(sourceCusMobile);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);
            } catch (Exception limiterr) {
                logger.info("limiterr " + limiterr);
            }
            logger.info("valid_TxN SUCCESS");
            depositForm.setTransAMT(transAmount);
            //depositForm.setTransAMT(Integer.toString(Integer.parseInt(transAmount) - prizeMoney));
            return mapping.findForward("valid");


        }//try
        catch (Exception err) {
            logger.info("err" + err);
            return mapping.findForward("invalid");
        } finally {

            hDao.closeDBConnections();
            if (ids != null) {
                ids.closeDBConnections();
            }
            transDao.closeDBConnections();
            logger.info("*****************FINALLY -END*****************");
        }
    }//main
}
