package com.uniphore.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.subk.util.KBL_AutoReversal_Transaction;
import com.subk.util.RRN_Formation;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import com.uniphore.forms.ErrorUCIDFormTrans;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.Session;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.uniphore.common.SubStringValue;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.STANForm;
import com.uniphore.forms.WithDrawalForm;


import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
//import com.uniphore.forms.TransactionDetailsForm1;
import com.uniphore.dao.ConnectionManager;
import java.util.HashMap;
import java.util.ResourceBundle;

public class WithDrawalAction extends Action {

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
        float currentFloat, allowFloat, depAmount;
        float depositAmount = 0;
        float depositAmountwith;
        SimpleDateFormat formatter2;

        String authType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String destinationCusMobile = null;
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
        String source, unique;
        String transactionDatetime;
        String bankID;
        String url;
        int prizeMoney = 0;
        boolean serviceChkFlag = false;

        WithDrawalForm withDrawalForm1 = (WithDrawalForm) form;

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        TransactionDao tDao = new TransactionDao();

        try {
            logger = log.getLogger(WithDrawalAction.class);
            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            java.util.Date today = new java.util.Date();
            formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            SubStringValue ssv = new SubStringValue();
            ResponseCodeForm rcf = new ResponseCodeForm();
            serviceProvider = (String) request.getAttribute("serviceProvider");
            logger.info("serviceProvider" + serviceProvider);
            unique = (String) request.getAttribute("ucid");
            logger.info("unique" + unique);
            sourceCusMobile = (String) request.getAttribute("sourceCusMobile");
            logger.info("sourceCusMobile" + sourceCusMobile);
            final String SRCMobile = (String) request.getAttribute("sourceCusMobile");
            logger.info("SRCMobile" + SRCMobile);
            bcoMobile = (String) request.getAttribute("bcoMobile");
            logger.info("bcoMobile" + bcoMobile);
            BCOID = (Integer) request.getAttribute("bcoID");
            logger.info("BCOID" + BCOID);
            transAmount = (String) request.getAttribute("trans");
            logger.info("transAmount" + transAmount);
            depositAmountwith = Float.parseFloat(transAmount);
            authType = (String) request.getAttribute("authType");
            logger.info("authType" + authType);
            transactionDatetime = (String) request.getAttribute("transactionDatetime");
            logger.info("transactionDatetime" + transactionDatetime);
            destinationCusMobile = (String) request.getAttribute("destinationCusMobile");
            logger.info("destinationCusMobile" + destinationCusMobile);
            customer_name = (String) request.getAttribute("customer_name");
            logger.info("customer_name" + customer_name);
            channel = (String) request.getAttribute("channel");
            logger.info("channel" + channel);
            logger.info("channel channel" + channel);
            Long transID = (Long) request.getAttribute("TransIDtransdetails");
            logger.info("transID" + transID);
            logger.info("Bank=" + serviceProvider + " \n  unique  " + unique);
            prizeMoney = Integer.parseInt(request.getAttribute("prizeMoney").toString());
            logger.info("prizeMoney" + prizeMoney);
            serviceChkFlag = Boolean.parseBoolean(request.getAttribute("serviceChkFlag").toString());
            logger.info("serviceChkFlag" + serviceChkFlag);
            serviceType = (String) request.getAttribute("serviceType");
            logger.info("Servicetype:" + serviceType);
            withDrawalForm1.setServiceType(serviceType);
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
            String DSTMobile = subk.getSubkMobile();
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
            try {
                BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(BCOID));
                currentFloat = BcoFloat.getCurrentFloatAmount();
                allowFloat = BcoFloat.getAllowedFloat();
                depAmount = BcoFloat.getDepositAmount();
                if (depositAmount > currentFloat) {
                    logger.info("invalid_FloatAmount");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_FloatAmount");
                }
                logger.info(allowFloat + "" + depAmount + "" + currentFloat);
            } catch (Exception e) {
                logger.info("invalid_bcoMobile :" + e.getMessage());
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoMobile");
            }

            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            if (subk.getIsoService().equalsIgnoreCase("self")) {

                String MapURL = url;
                //String MapURL="http://10.7.139.17:8080/SubK_DEMO/subk.jsp?";
                String SParameters = "flag=1&mobilenumber=" + source + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String SMappingXMLSelf = hitMappingServer(MapURL, SParameters);

                logger.info("Mapping XML Self " + SMappingXMLSelf);
                if (SMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");


                }

                LinkedList Slst = Data(SMappingXMLSelf);
                String saccount = (String) Slst.get(0);
                if (saccount.equals("0")) {
                    logger.info("MappingServer src NO RECORD");
                    logger.info("*****************END*****************");
                    return mapping.findForward("MappingServerError0");
                }
                String DParameters = "flag=1&mobilenumber=" + pool_BCOMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String DMappingXMLSelf = hitMappingServer(MapURL, DParameters);
                logger.info("Source Account No " + saccount);
                if (DMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");
                }
                String sacc = ssv.subStringLast(saccount, 4);

                LinkedList Dlst = Data(DMappingXMLSelf);
                String daccount = (String) Dlst.get(0);
                if (daccount.equalsIgnoreCase("0")) {
                    logger.info("MappingServer DST NO RECORD");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }
                logger.info("Destination Account No " + daccount);
                String dacc = ssv.subStringLast(daccount, 4);
                long stanvalue = 0;
                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                    logger.info("Stan Value" + stanvalue);
                } catch (Exception stanerr) {
                    logger.info("Stan error" + stanerr);
                }
                String stanvalue_req = String.valueOf(stanvalue);
                String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
                ISO_DetailsStoreDao ids = null;
                HashMap isoReq = new HashMap();
                isoReq.put("TransNumber", transID);
                isoReq.put("SRCMobile", sourceCusMobile);
                isoReq.put("DSTMobile", DSTMobile);
                isoReq.put("Bank_Associated", serviceProvider);
                isoReq.put("UCID", unique);
                isoReq.put("ProcessingCode", "401010");
                isoReq.put("STAN", stanvalue);
                isoReq.put("Field60Reserved", "FINC");
                isoReq.put("TransAMT", transAmount);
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
                    withDrawalForm1.setReason(result);
                    withDrawalForm1.setStatus("S5");
                    return mapping.findForward("invalid_Txfailed");
                }
                long transL = transID;
                String trans = String.valueOf(transL);
                String mmdd = unique.substring(4, 8);
                String mmdd_stanvalue = mmdd + stanvalue_req;
                String ISOurl = url;
                // String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+saccount+"&CAcc="+daccount+"&amt="+transAmount+"&mob="+Slst.get(3)+"&cusid="+Slst.get(1)+"&ser1="+serl+"&bid=002";
                String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + transAmount + "&transtype=002&bcoid=" + BCOID + "&stan=" + stanvalue + "&srcmobile=" + Slst.get(4) + "&dstmobile=" + Dlst.get(4) + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;

                logger.info("ISO Parameter" + ISoParameter);
                String ISOMappingXMLSelf = hitMappingServer(ISOurl, ISoParameter);
                if (ISOMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");
                }
                logger.info("Mapping XML Self " + ISOMappingXMLSelf);
                LinkedList ISOSlst = ISO_Response(ISOMappingXMLSelf);
                logger.info(ISOSlst.get(0));
                ProcCode = (String) ISOSlst.get(0);
                TransAmt = (String) ISOSlst.get(1);
                SysTracNum = (String) ISOSlst.get(2);
                TransTime = (String) ISOSlst.get(3);
                AIIC = (String) ISOSlst.get(4);
                ResCode = (String) ISOSlst.get(5);
                MTI = (String) ISOSlst.get(6);
                Field54 = (String) ISOSlst.get(7);
                Balance = (String) ISOSlst.get(8);
                Field60 = (String) ISOSlst.get(9);

                HashMap isoResp = new HashMap();
                isoResp.put("TransNumber", transID);
                isoResp.put("SRCMobile", sourceCusMobile);
                isoResp.put("DSTMobile", DSTMobile);
                isoResp.put("STAN", SysTracNum);
                isoResp.put("ProcessingCode", "401010");
                isoResp.put("Field60Reserved", Field60);
                isoResp.put("DateTime", transactionDatetime);
                isoResp.put("ResponseCode", ResCode);
                isoResp.put("TransAMT", transAmount);
                isoResp.put("BALANCE", Balance);
                isoResp.put("MessageType", MTI);
                isoResp.put("AIIC", AIIC);
                isoResp.put("Field54Reserved", Field54);
                isoResp.put("Bank_Associated", serviceProvider);
                isoResp.put("previousFloat", currentFloat);
//                if (ResCode.equals("00")) {
//                    currentFloat = currentFloat + Float.valueOf(transAmount);
//                      isoResp.put("FloatFlag", "1");
//                }else{
//                    isoResp.put("FloatFlag", "0");
//                }
                isoResp.put("FloatFlag", "0");
                isoResp.put("currentFloat", currentFloat);
                isoResp.put("BCOID", BCOID);

                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();

                TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();

                if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                    boolean rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmount), "NO", transID, "", "", "", "", "");
                    if (!rslt) {
                        logger.info("Float Updation Attempt 1 failed");
                        rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmount), "NO", transID, "", "", "", "", "");
                        if (!rslt) {
                            logger.info("Float Updation Attempt 2 failed");
                            rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmount), "NO", transID, "", "", "", "", "");
                            if (!rslt) {
                                logger.info("Float Updation Attempt 3 failed");
                                ResCode = "S5";
                                String reason = tDao.getReason();
                                withDrawalForm1.setReason(reason);
                                withDrawalForm1.setStatus(ResCode);
//                            transactionForm1.setTransStatus("FAIL");
//                            transactionForm1.setTransID(transL);
//                            hDao.mergeAndFlush(transactionForm1);
                                tDao.updateTransactionStatus(transL, "Fail", reason);
                                return mapping.findForward("invalid_Txfailed");
                            }
                        }
                    }
                }

                if (ResCode.equalsIgnoreCase("00")) {
                    withDrawalForm1.setBcoMobile(bcoMobile);
                    withDrawalForm1.setBcoID(String.valueOf(BCOID));
                    withDrawalForm1.setTransid(trans);
                    withDrawalForm1.setSrcCUSMob(source);
                    withDrawalForm1.setCusName(customer_name);
                    withDrawalForm1.setTransType("WithDrawal");
                    withDrawalForm1.setTransAMT(transAmount);
                    withDrawalForm1.setTransDateTime(transactionDatetime);
                    withDrawalForm1.setBank(serviceProvider);
                    withDrawalForm1.setBalance(Balance);
                    withDrawalForm1.setStatus("00");
                    withDrawalForm1.setReason("Success");
                    withDrawalForm1.setSaccount(sacc);
                    withDrawalForm1.setDaccount(dacc);//(saccount);

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("002");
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
                    withDrawalForm1.setPrizeMoney(prizeMoney);
                    if (serviceChkFlag == true) {
                        transactionForm1.setRemarks("050");
                    } else {
                        transactionForm1.setRemarks("");
                    }

                } else {
                    withDrawalForm1.setBcoMobile(bcoMobile);
                    withDrawalForm1.setBcoID(String.valueOf(BCOID));
                    withDrawalForm1.setTransid(trans);
                    withDrawalForm1.setSrcCUSMob(source);
                    withDrawalForm1.setCusName(customer_name);
                    withDrawalForm1.setTransType("WithDrawal");
                    withDrawalForm1.setTransAMT(transAmount);
                    withDrawalForm1.setTransDateTime(transactionDatetime);
                    withDrawalForm1.setBank(serviceProvider);
                    withDrawalForm1.setBalance(Balance);
                    withDrawalForm1.setStatus("30");
                    withDrawalForm1.setReason("FAIL");
                    withDrawalForm1.setSaccount(sacc);
                    withDrawalForm1.setDaccount(dacc);//(saccount);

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
                    //transactionForm1.setProcessStatus(0);
                    transactionForm1.setAuthType(authType);
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("FAIL");
                    transactionForm1.setStan(stanvalue);

                }
                try {
                    if (!ResCode.equalsIgnoreCase("00")) {
                        logger.info("Responsecode:" + ResCode);
                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        withDrawalForm1.setReason(reason);
                        withDrawalForm1.setStatus(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("invalid_Txfailed");
                    }
                    try {
                        hDao.mergeAndFlush(transactionForm1);
                    } catch (Exception transUpdate) {
                        logger.info("transUpdate error" + transUpdate);
                    }

                } catch (Exception e) {
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));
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
                logger.info("*****************END*****************");
                withDrawalForm1.setTransAMT(Integer.toString(Integer.parseInt(transAmount)));
                return mapping.findForward("valid");






            }///self end
            // String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+saccount+"&CAcc="+daccount+"&amt="+transAmount+"&mob="+Slst.get(3)+"&cusid="+Slst.get(1)+"&ser1="+serl+"&bid="+subk.getSubkBankID();
            //String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+daccount+"&CAcc="+saccount+"&amt="+transAmount+"&mob="+Slst.get(4)+"&cusid="+Slst.get(3)+"&ser1="+stanvalue+"&bid="+subk.getSubkBankID()+"&username=administrator&password=uniphore&authkey=Kvifnzo";
            else if (subk.getIsoService().equalsIgnoreCase("CBS")) {
                String MapURL = url;
                //String MapURL="http://10.7.139.17:8080/SubK_DEMO/subk.jsp?";
                String SParameters = "flag=1&mobilenumber=" + source + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String SMappingXMLSelf = hitMappingServer(MapURL, SParameters);

                logger.info("Mapping XML Self " + SMappingXMLSelf);
                if (SMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    hDao.mergeAndFlush(uf1);
                    //session_subk2.saveOrUpdate(uf1);
                    return mapping.findForward("MappingServerError");


                }
                LinkedList Slst = Data(SMappingXMLSelf);
                String saccount = (String) Slst.get(0);
                if (saccount.equals("0")) {
                    logger.info("MappingServerError SRC NO RECORDS");
                    logger.info("*****************END*****************");
                    return mapping.findForward("MappingServerError0");
                }
                logger.info("Source Account No " + saccount);
                String sacc = ssv.subStringLast(saccount, 4);
                String dacc = "";
                String daccount = "";
                if (!serviceProvider.equalsIgnoreCase("KB")) {
                    String DParameters = "flag=1&mobilenumber=" + pool_BCOMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                    String DMappingXMLSelf = hitMappingServer(MapURL, DParameters);
                    if (DMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                        logger.info("MappingServerError DOWN");
                        logger.info("*****************END*****************");
                        uf1.setTransID(transID);
                        uf1.setTranIDStatus("FAIL");
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("MappingServerError");
                    }
                    LinkedList Dlst = Data(DMappingXMLSelf);
                    daccount = (String) Dlst.get(0);
                    if (daccount.equals("0")) {
                        logger.info("MappingServerError DST NO RECORDS");
                        logger.info("*****************END*****************");
                        uf1.setTransID(transID);
                        uf1.setTranIDStatus("FAIL");
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("MappingServerError0");

                    }
                    logger.info("Destination Account No " + daccount);
                    dacc = ssv.subStringLast(daccount, 4);

                } else {
                    daccount = "0";
                    dacc = "0";
                    DSTMobile = "0";
                }
                long stanvalue = 0;
                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                    logger.info("Stan Value" + stanvalue);
                } catch (Exception stanerr) {
                    logger.info("Stan ERROR" + stanerr);
                }

                String stanvalue_req = String.valueOf(stanvalue);
                String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
                ISO_DetailsStoreDao ids = null;

                HashMap isoReq = new HashMap();
                isoReq.put("TransNumber", transID);
                isoReq.put("SRCMobile", SRCMobile);
                isoReq.put("DSTMobile", DSTMobile);
                isoReq.put("Bank_Associated", serviceProvider);
                isoReq.put("UCID", unique);
                isoReq.put("ProcessingCode", "401010");
                isoReq.put("STAN", stanvalue);
                isoReq.put("Field60Reserved", "FINC");
                isoReq.put("TransAMT", transAmount);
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
                    withDrawalForm1.setReason(result);
                    withDrawalForm1.setStatus("S5");
                    return mapping.findForward("invalid_Txfailed");
                }


                long transL = transID;
                String trans = String.valueOf(transL);
                String mmdd = unique.substring(4, 8);
                String mmdd_stanvalue = mmdd + stanvalue_req;
                String ISOurl = url;
                String transAmountP = transAmount + "00";
                String ISoParameter = null;
                ISoParameter = "flag=3&stn=" + stanvalue_req + "&acc=" + saccount + "&MMDDhhmmss=" + unique.substring(4, 14) + "&hhmmss=" + unique.substring(8, 14) + "&MMDD=" + unique.substring(4, 8) + "&rrn=" + mmdd_stanvalue + "&DAcc=" + saccount + "&CAcc=" + daccount + "&amt=" + transAmountP + "&mob=" + Slst.get(4) + "&cusid=" + Slst.get(3) + "&ser1=BASXFTR&bid=" + subk.getSubkBankID() + "&tid=" + transL
                        + "&username="+username+"&password="+password+"&authkey="+authKey+ "&transtype=" + serviceType;


                String year = new SimpleDateFormat("yyyy").format(new java.util.Date());
                ISoParameter = ISoParameter + "&yyyy=" + year + "&bcoid=" + BCOID;

                if (subk.getSubkBankID().equalsIgnoreCase("001")) {
                    String villageid = "";
                    try {
                        villageid = String.valueOf(tDao.getBcoVillageId(BCOID));
                    } catch (Exception e) {
                        e.printStackTrace();
                        logger.info("Exception:" + e.getMessage());
                    }
                    String bcovillids = BCOID + "|" + villageid;
                    System.out.println("bcovillids:" + bcovillids);

                    ISoParameter = ISoParameter + "&bcovillids=" + bcovillids;


                }

                System.out.println("### Req url:" + ISoParameter);
                //String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+daccount+"&CAcc="+saccount+"&amt="+transAmountP+"&mob="+Slst.get(4)+"&cusid="+Slst.get(3)+"&ser1="+stanvalue+"&bid="+subk.getSubkBankID()+"&username=administrator&password=uniphore&authkey=Kvifnzo";
                logger.info("ISO Parameter" + ISoParameter);
                String ISOMappingXMLSelf = hitMappingServer(ISOurl, ISoParameter);
                if (ISOMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    return mapping.findForward("MappingServerError");
                }
                logger.info("Mapping XML Self " + ISOMappingXMLSelf);
                LinkedList ISOSlst = ISO_Response(ISOMappingXMLSelf);
                logger.info(ISOSlst.get(0));
                ProcCode = (String) ISOSlst.get(0);
                TransAmt = (String) ISOSlst.get(1);
                SysTracNum = (String) ISOSlst.get(2);
                TransTime = (String) ISOSlst.get(3);
                AIIC = (String) ISOSlst.get(4);
                ResCode = (String) ISOSlst.get(5);
                MTI = (String) ISOSlst.get(6);
                Field54 = (String) ISOSlst.get(7);
                Balance = (String) ISOSlst.get(8);
                Field60 = (String) ISOSlst.get(9);

                logger.info("Calling new procedure with prize money ISOResponse_Dep_Webservice_V4(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ");

                HashMap isoResp = new HashMap();
                isoResp.put("TransNumber", transID);
                isoResp.put("SRCMobile", sourceCusMobile);
                isoResp.put("DSTMobile", DSTMobile);
                isoResp.put("STAN", SysTracNum);
                isoResp.put("ProcessingCode", "401010");
                isoResp.put("Field60Reserved", Field60);
                isoResp.put("DateTime", transactionDatetime);
                isoResp.put("ResponseCode", ResCode);
                isoResp.put("TransAMT", transAmount);
                isoResp.put("BALANCE", Balance);
                isoResp.put("MessageType", MTI);
                isoResp.put("AIIC", AIIC);
                isoResp.put("Field54Reserved", Field54);
                isoResp.put("Bank_Associated", serviceProvider);
                isoResp.put("previousFloat", currentFloat);
//                if (ResCode.equals("00")) {
//                    currentFloat = currentFloat + Float.valueOf(transAmount);
//                    isoResp.put("FloatFlag", "1");
//                } else {
//                    isoResp.put("FloatFlag", "0");
//                }
                isoResp.put("FloatFlag", "0");
                isoResp.put("currentFloat", currentFloat);
                isoResp.put("BCOID", BCOID);
                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();

                if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                    boolean rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmount), "NO", transID, "", "", "", "", "");
                    if (!rslt) {
                        logger.info("Float Updation Attempt 1 failed");
                        rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmount), "NO", transID, "", "", "", "", "");
                        if (!rslt) {
                            logger.info("Float Updation Attempt 2 failed");
                            rslt = tDao.updateBcoFloat(BCOID, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmount), "NO", transID, "", "", "", "", "");
                            if (!rslt) {
                                logger.info("Float Updation Attempt 3 failed");
                                ResCode = "S5";
                                String reason = tDao.getReason();
                                withDrawalForm1.setReason(reason);
                                withDrawalForm1.setStatus(ResCode);
//                            transactionForm1.setTransStatus("FAIL");
//                            transactionForm1.setTransID(transL);
//                            hDao.mergeAndFlush(transactionForm1);
                                tDao.updateTransactionStatus(transL, "Fail", reason);
                                return mapping.findForward("invalid_Txfailed");
                            }
                        }
                    }
                }


                TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
                if (ResCode.equalsIgnoreCase("00")) {
                    withDrawalForm1.setBcoMobile(bcoMobile);
                    withDrawalForm1.setBcoID(String.valueOf(BCOID));
                    withDrawalForm1.setTransid(trans);
                    withDrawalForm1.setSrcCUSMob(source);
                    withDrawalForm1.setCusName(customer_name);
                    withDrawalForm1.setTransType("WithDrawal");
                    withDrawalForm1.setTransAMT(transAmount);
                    withDrawalForm1.setTransDateTime(transactionDatetime);
                    withDrawalForm1.setBank(serviceProvider);
                    withDrawalForm1.setBalance(Balance);
                    withDrawalForm1.setStatus("00");
                    withDrawalForm1.setReason("Success");
                    withDrawalForm1.setSaccount(sacc);
                    withDrawalForm1.setDaccount(dacc);//(saccount);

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
                    //transactionForm1.setProcessStatus(0);
                    transactionForm1.setAuthType(authType);
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("Success");
                    transactionForm1.setStan(stanvalue);
                    withDrawalForm1.setPrizeMoney(prizeMoney);

                    if (serviceChkFlag == true) {
                        transactionForm1.setRemarks("050");
                    } else {
                        transactionForm1.setRemarks("");
                    }

                } else {
                    withDrawalForm1.setBcoMobile(bcoMobile);
                    withDrawalForm1.setBcoID(String.valueOf(BCOID));
                    withDrawalForm1.setTransid(trans);
                    withDrawalForm1.setSrcCUSMob(source);
                    withDrawalForm1.setCusName(customer_name);
                    withDrawalForm1.setTransType("WithDrawal");
                    withDrawalForm1.setTransAMT(transAmount);
                    withDrawalForm1.setTransDateTime(transactionDatetime);
                    withDrawalForm1.setBank(serviceProvider);
                    withDrawalForm1.setBalance(Balance);
                    withDrawalForm1.setStatus("30");
                    withDrawalForm1.setReason("FAIL");
                    withDrawalForm1.setSaccount(sacc);
                    withDrawalForm1.setDaccount(dacc);//(saccount);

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
                    //transactionForm1.setProcessStatus(0);
                    transactionForm1.setAuthType(authType);
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("FAIL");
                    transactionForm1.setStan(stanvalue);

                }
                //Code to Initiate Revesal
                try {
                    if (serviceProvider.equalsIgnoreCase("KB") && ResCode.equalsIgnoreCase("UNI9999")) {
                        long stanvalue1 = 0;
                        stanvalue1 = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                        logger.info("Reversal STAN value:" + stanvalue1);
                        String stanvalue1_req1 = String.valueOf(stanvalue1);
                        formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                        String unique1 = formatter.format(new java.sql.Timestamp(today.getTime()));
                        String mmdd1 = unique1.substring(4, 8);
                        String mmdd_stanvalue1 = mmdd1 + stanvalue1_req1;
                        KBL_AutoReversal_Transaction autoReversal = new KBL_AutoReversal_Transaction();
                        autoReversal.processReversalRequest(transID, sourceCusMobile, "0", url, serviceType, daccount, saccount, stanvalue_req, stanvalue1_req1, unique, unique1,
                                mmdd_stanvalue1, transAmount, serviceProvider, bankID, String.valueOf(BCOID));
                    }
                } catch (Exception errstan) {
                    errstan.printStackTrace();
                    logger.error("Exception while processing Reversal" + errstan.getMessage());
                }

                try {
                    //ResCode="08";
                    if (!ResCode.equalsIgnoreCase("00")) {
                        logger.info("Responsecode:" + ResCode);
                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        withDrawalForm1.setReason(reason);
                        withDrawalForm1.setStatus(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        logger.info("invalid_Txfailed");
                        logger.info("*****************END*****************");
                        return mapping.findForward("invalid_Txfailed");
                    }
                    hDao.mergeAndFlush(transactionForm1);

                } catch (Exception e) {
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));
                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("002");
                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    logger.info("Trans catch Chammel" + channel);
                    transactionForm1.setAuthType(authType);
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("FAIL");
                    //session_subk1.update(transactionForm1);
                    hDao.mergeAndFlush(transactionForm1);
                    logger.info("invalid_Txfailed");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_Txfailed");
                }


                String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
                logger.info("updatetime  " + updatetime);
                logger.info("source mobile " + source);
                claf.setTransAmount(Float.valueOf(transAmount));
                claf.setCusMobileNumber(source);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);


                hDao.saveAndFlush(claf);
                logger.info("TRANSACTION SUCCESS");
                logger.info("*****************END*****************");
                withDrawalForm1.setTransAMT(Integer.toString(Integer.parseInt(transAmount)));
                return mapping.findForward("valid");
            }//cbs
            else {
                logger.info("*****************END*****************");
                return mapping.findForward("invalid");

            }
        } catch (Exception e) {
            logger.info("ERROR :" + e.getMessage());
            logger.info("*****************END*****************");
        } finally {
            try {
                hDao.closeDBConnections();
                sDao.closeDBConnections();
                tDao.closeDBConnections();
                logger.info("*****************FINALLY -END*****************");
            } catch (Exception err) {
                logger.info("finally error" + err);
            }
        }

        withDrawalForm1.setReason("Error");
        logger.info("*****************END*****************");
        return mapping.findForward("invalid_Txfailed");
    }

    synchronized public static String getCharacterDataFromElement(Element e) {
        Node child = e.getFirstChild();
        if (child instanceof CharacterData) {
            CharacterData cd = (CharacterData) child;
            return cd.getData();
        }
        return "?";
    }

    //synchronized public String hitMappingServer(String urlmap, String Parameter) {
    public String hitMappingServer(String urlmap, String Parameter) {
        String line = "";
        logger.info("input;" + urlmap + Parameter);
        try {

            String ResultResponse = "";

            String xmlData = Parameter;
//mappingURL
            xmlData = xmlData.replaceAll("^\\s+", "");
            URL url = new URL(urlmap);
            logger.info("Request xmlData= " + url + xmlData);
            URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            conn.setDoInput(true);
            //conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(xmlData);
            wr.flush();
            wr.close();

            logger.info("Request Send Success");
            logger.info("waiting for response........");
            conn.connect();

            InputStream is = conn.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);



            line = br.readLine();
            do {
//                logger.info(line);
                ResultResponse = ResultResponse + line;
                line = br.readLine();
            } while (line != null);//do
            logger.info("xml response........" + ResultResponse);
            if (ResultResponse.length() == 0) {
                return "MappingServerError";
            } else if (ResultResponse.equalsIgnoreCase("")) {
                return "MappingServerError";
            } else if (ResultResponse.equalsIgnoreCase(null)) {
                return "MappingServerError";
            } /*
             * else if(ResultResponse.contains("000000")) { return
             * "MappingServerError"; }
             */ else {
                return ResultResponse;
            }

        } catch (Exception ex) {

            return "MappingServerError";
        }


    }

    public LinkedList Data(String MappingXML) throws Exception {
        DocumentBuilder dbf = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        InputSource is = new InputSource();
        is.setCharacterStream(new StringReader(MappingXML));
        Document doc = dbf.parse(is);
        NodeList nodes = doc.getElementsByTagName("customer");
        logger.info("nodes" + nodes.item(0));
        String AccountNumber = "";
        String CusomerID = "";
        String NUID = "";
        String Bank_custid = "";
        String Customer_mobile = "";
        String Customer_address = "";
        String Customer_name = "";
        LinkedList data = new LinkedList();

        for (int i = 0; i < nodes.getLength(); i++) {
            Element element = (Element) nodes.item(i);
            NodeList AC = element.getElementsByTagName("AccountNumber");
            Element line = (Element) AC.item(0);
            AccountNumber = String.valueOf(getCharacterDataFromElement(line));
            logger.info("AccountNumber: " + AccountNumber);
            data.addFirst(AccountNumber);

            NodeList RS = element.getElementsByTagName("CusomerID");
            line = (Element) RS.item(0);
            CusomerID = getCharacterDataFromElement(line);
            logger.info("CusomerID: " + CusomerID);
            data.add(1, CusomerID);


            NodeList SID = element.getElementsByTagName("NUID");
            line = (Element) SID.item(0);
            NUID = getCharacterDataFromElement(line);
            logger.info("NUID: " + NUID);
            data.add(2, NUID);





            NodeList TOUT = element.getElementsByTagName("Bank_custid");
            line = (Element) TOUT.item(0);
            Bank_custid = getCharacterDataFromElement(line);
            logger.info("Bank_custid: " + Bank_custid);
            data.add(3, Bank_custid);

            NodeList UA = element.getElementsByTagName("Customer_mobile");
            line = (Element) UA.item(0);
            Customer_mobile = getCharacterDataFromElement(line);
            logger.info("Customer_mobile: " + Customer_mobile);
            data.add(4, Customer_mobile);


            NodeList CM = element.getElementsByTagName("Customer_name");
            line = (Element) CM.item(0);
            Customer_name = getCharacterDataFromElement(line);
            logger.info("Customer_name: " + Customer_name);
            data.add(5, Customer_name);

            NodeList CA = element.getElementsByTagName("Customer_address");
            line = (Element) CA.item(0);
            Customer_address = getCharacterDataFromElement(line);
            logger.info("Customer_address: " + Customer_address);
            data.addLast(Customer_address);

        }
        logger.info("All Value " + data);


        return data;

    }

    synchronized public LinkedList ISO_Response(String xmlRecords) throws Exception {


        LinkedList parse = new LinkedList();

        DocumentBuilderFactory dbf =
                DocumentBuilderFactory.newInstance();
        logger.info("dbf" + dbf);
        DocumentBuilder db = dbf.newDocumentBuilder();
        logger.info("db" + db);
        InputSource is = new InputSource();
        logger.info("is" + is);
        is.setCharacterStream(new StringReader(xmlRecords));

        Document doc = db.parse(is);
        logger.info("doc" + doc);
        NodeList nodes = doc.getElementsByTagName("bcbanking");
        logger.info("nodes" + nodes);
        // iterate the employees
        for (int i = 0; i < nodes.getLength(); i++) {
            Element element = (Element) nodes.item(i);

            NodeList LG = element.getElementsByTagName("ProcCode");
            Element line = (Element) LG.item(0);
            logger.info("ProcCode: " + getCharacterDataFromElement(line));
            String ProcCode = getCharacterDataFromElement(line);
            parse.add(ProcCode);
            NodeList RS = element.getElementsByTagName("TransAmt");
            line = (Element) RS.item(0);
            logger.info("TransAmt: " + getCharacterDataFromElement(line));
            String TransAmt = getCharacterDataFromElement(line);
            parse.add(TransAmt);

            NodeList SID = element.getElementsByTagName("SysTracNum");
            line = (Element) SID.item(0);
            logger.info("SysTracNum: " + getCharacterDataFromElement(line));
            String SysTracNum = getCharacterDataFromElement(line);
            parse.add(SysTracNum);



            NodeList TOUT = element.getElementsByTagName("TransTime");
            line = (Element) TOUT.item(0);
            logger.info("TransTime: " + getCharacterDataFromElement(line));
            String TransTime = getCharacterDataFromElement(line);
            parse.add(TransTime);
            NodeList UA = element.getElementsByTagName("AIIC");
            line = (Element) UA.item(0);
            logger.info("AIIC: " + getCharacterDataFromElement(line));
            String AIIC = getCharacterDataFromElement(line);
            parse.add(AIIC);

            NodeList CM = element.getElementsByTagName("ResCode");
            line = (Element) CM.item(0);
            logger.info("ResCode: " + getCharacterDataFromElement(line));
            String ResCode = getCharacterDataFromElement(line);
            parse.add(ResCode);
            NodeList CA = element.getElementsByTagName("MTI");
            line = (Element) CA.item(0);
            logger.info("MTI: " + getCharacterDataFromElement(line));
            String MTI = getCharacterDataFromElement(line);
            parse.add(MTI);
            NodeList CAf54 = element.getElementsByTagName("Field54");
            line = (Element) CAf54.item(0);
            logger.info("Field54: " + getCharacterDataFromElement(line));
            String Field54 = getCharacterDataFromElement(line);
            parse.add(Field54);
            NodeList CAbal = element.getElementsByTagName("Balance");
            line = (Element) CAbal.item(0);
            logger.info("Balance: " + getCharacterDataFromElement(line));
            String Balance = getCharacterDataFromElement(line);
            parse.add(Balance);
            String Field60 = null;
            try {
                NodeList CAf60 = element.getElementsByTagName("Field60");
                line = (Element) CAf60.item(0);
                logger.info("Field60: " + getCharacterDataFromElement(line));
                Field60 = getCharacterDataFromElement(line);
                parse.add(Field60);
            } catch (Exception err) {
                NodeList CAf60 = element.getElementsByTagName("field60");
                line = (Element) CAf60.item(0);
                logger.info("Field60: " + getCharacterDataFromElement(line));
                Field60 = getCharacterDataFromElement(line);
                parse.add(Field60);
            }




            // parse = AccountNumber+Sepe+CusomerID+Sepe+NUID+Sepe+Bank_custid+Sepe+Customer_mobile+Sepe+Name0+Sepe+Value0+Sepe+Index0+Sepe;
        }
        System.out.println("linked list at tpgateway: " + parse.toString());
        return parse;

    }

    synchronized public long getStan(Session session_subk, String application_name, String bankID) throws Exception {
        long stanvalue = 0;
        try {

            STANForm sf = new STANForm();
            //check session
            session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
            sf = (STANForm) session_subk.load(STANForm.class, bankID);
            session_subk.flush();
            stanvalue = sf.getStanvalue();
            long stanvalue1 = stanvalue + 1;
            sf.setStanvalue(stanvalue1);
            sf.setStanBankID(bankID);
            //check session
            session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
            //session_subk.merge(sf);
            session_subk.save(sf);
            session_subk.flush();
            logger.info("Stan Value" + stanvalue);
        } catch (Exception errstan) {
            logger.info("Stan error" + errstan);
            errstan.printStackTrace();
            return 0;
        }


        return stanvalue;
    }
}
