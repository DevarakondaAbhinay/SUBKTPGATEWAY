package com.uniphore.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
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
import java.util.Calendar;
import java.util.LinkedList;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import com.uniphore.forms.ErrorUCIDFormTrans;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.uniphore.common.SendMail;
import com.uniphore.common.SubStringValue;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.STANForm;
import com.uniphore.forms.FundTransferForm;


import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
//import com.uniphore.forms.TransactionDetailsForm1;
import com.uniphore.dao.ConnectionManager;
import java.util.HashMap;

public class FundTransferAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
    private final String username = rb.getString("archUsername");
    private final String password = rb.getString("archPassword");
    private final String authKey = rb.getString("archAuthKey");

    //Context context;
    //DataSource ds_subk;
    //DataSource ds_biometic;
    //Connection conn;
    //Connection conn1;
    //Connection conn2;
    //Connection conn3;
    //BcoAuth bcoAuth;
    //BcoAuth bcoAuth1;
    //BcoAuth bcoAuth2;
    //BcoAuth bcoAuth3;
    //String DSN_Biometric="jdbc/Biometric";
    //Session session_biometric;
    //HttpSession session=;
    //public LinkedList data=new LinkedList();
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {


        String serviceProvider = null;
        SimpleDateFormat formatter;
        SimpleDateFormat formatter1;
        SimpleDateFormat formatter2;
        int transAmtI;
        float currentFloat = 0, allowFloat = 0, depAmount = 0;
        float depositAmount = 0;
        String mode = "TRANSFER";

        String authType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String destinationCusMobile = null;
        String isDummy = null;
        String serviceType = null;
        String sourceCusMobile = null;
        String transAmount = null;
        String sourceCusPIN = null;
        int BCOID = 0;
        String pin = null;
        BCOLoginForm bco;
        String ProcCode = "";
        String TransAmt = null;
        String SysTracNum = null;
        String TransTime = null;
        String AIIC = null;
        String ResCode = null;
        String MTI = null;
        String Field54 = null;
        String Balance = null;
        String SubkMobile = null;
        String Field60 = null;
        String source, unique = null;
        String customer_name = null;
        String transactionDatetime = null;
        String bankID = null;
        String url = null;

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        TransactionDao tDao = new TransactionDao();

        FundTransferForm fundTransferForm1 = (FundTransferForm) form;

        try {
            logger = log.getLogger(FundTransferAction.class);
            Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
            java.util.Date today = new java.util.Date();
            formatter2 = new SimpleDateFormat("MM/dd/yyyy");
            ResponseCodeForm rcf = new ResponseCodeForm();

            SubStringValue ssv = new SubStringValue();
            serviceProvider = (String) request.getAttribute("serviceProvider");
            logger.info("serviceProvider" + serviceProvider);
            String checkSetBCO = (String) request.getAttribute("setBCO");
            logger.info("checkSetBCO" + checkSetBCO);
            unique = (String) request.getAttribute("ucid");
            logger.info("unique" + unique);
            sourceCusMobile = (String) request.getAttribute("sourceCusMobile");
            logger.info("sourceCusMobile" + sourceCusMobile);
            final String SRCMobile = (String) request.getAttribute("sourceCusMobile");
            logger.info("SRCMobile" + SRCMobile);
            bcoMobile = (String) request.getAttribute("bcoMobile");
            logger.info("bcoMobile" + bcoMobile);

            //BCOID = (Integer) sessionvpp.getAttribute("bcoID");
            BCOID = (Integer) request.getAttribute("bcoID");
            logger.info("BCOID" + BCOID);

            //transAmount = (String) sessionvpp.getAttribute("trans");
            transAmount = (String) request.getAttribute("trans");
            logger.info("transAmount" + transAmount);

            //authType = (String) sessionvpp.getAttribute("authType");
            authType = (String) request.getAttribute("authType");
            logger.info("authType" + authType);

            //transactionDatetime = (String) sessionvpp.getAttribute("transactionDatetime");
            transactionDatetime = (String) request.getAttribute("transactionDatetime");
            logger.info("transactionDatetime" + transactionDatetime);

            //destinationCusMobile = (String) sessionvpp.getAttribute("destinationCusMobile");
            destinationCusMobile = (String) request.getAttribute("destinationCusMobile");
            logger.info("destinationCusMobile" + destinationCusMobile);


            //final String DSTMobile = (String) sessionvpp.getAttribute("destinationCusMobile");
            final String DSTMobile = (String) request.getAttribute("destinationCusMobile");
            logger.info("DSTMobile" + DSTMobile);



            //channel = (String) sessionvpp.getAttribute("channel");
            channel = (String) request.getAttribute("channel");
            logger.info("channel" + channel);

            //customer_name = (String) sessionvpp.getAttribute("customer_name");
            customer_name = (String) request.getAttribute("customer_name");
            logger.info("customer_name" + customer_name);


            //Long transID = (Long) sessionvpp.getAttribute("TransIDtransdetails");
            Long transID = (Long) request.getAttribute("TransIDtransdetails");
            logger.info("transID" + transID);


            logger.info("Bank=" + serviceProvider + " \n  unique  " + unique);

            //serviceType=(String) sessionvpp.getAttribute("serviceType");
            serviceType = (String) request.getAttribute("serviceType");
            logger.info("serviceType" + serviceType);

            SubkConfForm subk = new SubkConfForm();
            try {
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
                logger.info(" getSubkCusID :" + subk.getSubkCusID());
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                logger.info(" getSubkAcc :" + subk.getSubkAcc());
                //logger.info(" getSubkBankID :"+subk.getSubkBankID());
                logger.info(" getSubkBankID :" + subk.getIsoService());
                //	source = subk.getSubkMobile();//SubkMobile
                SubkMobile = subk.getSubkMobile();//SubkMobile sourceCusMobile
                //For Fund transfer
                source = sourceCusMobile;
//                sourceCusMobile = destinationCusMobile;
                logger.info("source " + source);
                logger.info("dest " + sourceCusMobile);

            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bankname_Subkconfig");

            }
            //get bco float.
            BCOFloatForm BcoFloat = new BCOFloatForm();
            logger.info("checkSetBCO" + checkSetBCO);
            try {
                if (checkSetBCO.equals("Checktrue")) {

                    String BCSASms = "Dear BCSA,We have received an amount Rs." + transAmount + ".Your Current float is now increased to Rs." + (currentFloat + depositAmount) + ".Thank you Sub-K";
                    logger.info("BCSASms" + BCSASms);
                    logger.info("BCSASms length" + BCSASms.length());

                    depositAmount = Float.parseFloat(transAmount);
                    logger.info("BCO ID" + BCOID);
//                    logger.info("Pin" + pin);
                    float currentfloatamt;
                    try {
                        //thanes tune
                        //BcoFloat=(BCOFloatForm) session_subk.load(BCOFloatForm.class,Long.valueOf(BCOID));
                        //currentFloat=BcoFloat.getCurrentFloatAmount();
                        //	allowFloat=BcoFloat.getAllowedFloat();
                        //depAmount=BcoFloat.getDepositAmount();


                        //currentFloat = (Float) sessionvpp.getAttribute("currentFloat");
                        currentFloat = (Float) request.getAttribute("currentFloat");
                        logger.info("currentFloat" + currentFloat);

                        //allowFloat = (Float) sessionvpp.getAttribute("allowFloat");
                        allowFloat = (Float) request.getAttribute("allowFloat");
                        logger.info("allowFloat" + allowFloat);

                        //depAmount = (Float) sessionvpp.getAttribute("depAmount");
                        depAmount = (Float) request.getAttribute("depAmount");
                        logger.info("depAmount" + depAmount);

                        if ((depositAmount + currentFloat) > allowFloat) {
                            return mapping.findForward("invalid_FloatAmount");
                        }
                        currentfloatamt = currentFloat + depositAmount;
                        logger.info(allowFloat + "" + depAmount + "" + currentFloat);
//		
//		
//		
                    } catch (Exception e) {
                        logger.info("invalid_bcoMobile" + e);
                        logger.info("*****************END*****************");
                        return mapping.findForward("invalid_bcoMobile");
                    }
                }
            } catch (Exception bcocheck) {
                logger.info("bcocheck ERROR" + bcocheck);
            }


            try {
                MappingForm mf = new MappingForm();
                mf = (MappingForm) hDao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);

            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig" + e);
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bankname_Subkconfig");
            }


            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            if (subk.getIsoService().equalsIgnoreCase("self")) {


                //String MapURL="http://10.7.139.17:8080/SubK_DEMO/subk.jsp?";

                String MapURL = url;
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
                    // session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");


                }

                LinkedList Slst = Data(SMappingXMLSelf);
                String saccount = (String) Slst.get(0);
                if (saccount.equals("0")) {
                    logger.info("MappingServerError src NO RECORDS");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    // session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }
                String sacc = ssv.subStringLast(saccount, 4);
                String DParameters = "flag=1&mobilenumber=" + destinationCusMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String DMappingXMLSelf = hitMappingServer(MapURL, DParameters);
                logger.info("Source Account No " + saccount);
                if (DMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    // session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");


                }
                /*
                 else if(DMappingXMLSelf.contains("000000"))
                 {
                 logger.info("MappingServerError NO RECORDS");
                 logger.info("*****************END*****************");
                 return mapping.findForward("MappingServerError0");
                 }
                 */
                LinkedList Dlst = Data(DMappingXMLSelf);
                String daccount = (String) Dlst.get(0);
                if (daccount.equalsIgnoreCase("0")) {
                    logger.info("MappingServerError src NO RECORDS");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    //.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }
                logger.info("Destination Account No " + daccount);

                String dacc = ssv.subStringLast(daccount, 4);

                //ISORequest_Dep @stan bigint,@src varchar(15),@dst varchar(15),@bcomobile varchar(15),@bank varchar(10),@UCID bigint

                //Query q = 

                long stanvalue = 0;

                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                    logger.info("Stan Value" + stanvalue);
                } catch (Exception Stanerr) {
                    logger.info("Stan ERROR" + Stanerr);
                }


                //connection=ds_subk.getConnection();
        /*        q = connection.prepareCall(" { call ISORequest_FT_Webservice(?,?,?,?,?,?) }");
                 q.setLong(1, stanvalue);
                 q.setString(2, SRCMobile);
                 logger.info("PRO SRC" + SRCMobile);
                 q.setString(3, DSTMobile);
                 logger.info("PRO DST" + DSTMobile);
                 q.setString(4, bcoMobile);
                 q.setString(5, serviceProvider);
                 q.setString(6, unique);
                 q.executeUpdate();
                 */

                long transL = transID;
                String trans = String.valueOf(transL);

                String stanvalue_req = String.valueOf(stanvalue);
                String mmdd = unique.substring(4, 8);

                String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);


                ISO_DetailsStoreDao ids = null;
                try {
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
                    isoReq.put("TransTYPE", "003");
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
                        fundTransferForm1.setReason(result);
                        fundTransferForm1.setStatus("S5");
                        return mapping.findForward("invalid_Txfailed");
                    }
                } catch (Exception proerr) {
                    logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                    String result = "Unable to process transaction. Please try after some time.";
                    logger.info("Inserting into ISO_Request table is failed:" + result);
                    fundTransferForm1.setReason(result);
                    fundTransferForm1.setStatus("S5");
                    logger.info("invalid_Txfailed");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_Txfailed");
                }








                String ISOurl = url;
                // String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+saccount+"&CAcc="+daccount+"&amt="+transAmount+"&mob="+Slst.get(3)+"&cusid="+Slst.get(1)+"&ser1="+serl+"&bid=002";
                String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + transAmount + "&transtype=003&bcoid=" + BCOID + "&stan=" + stanvalue + "&srcmobile=" + Slst.get(4) + "&dstmobile=" + Dlst.get(4) + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;

                logger.info("ISO Parameter" + ISoParameter);
                String ISOMappingXMLSelf = hitMappingServer(ISOurl, ISoParameter);

                logger.info("Mapping XML Self " + ISOMappingXMLSelf);
                if (ISOMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError NO RECORDS");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    // session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");


                }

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

                //transnumber,src,dst,stn,   proccode,field60,
                //rescode,transamt,balance,MTi,Aiic,Field54,bankAssociated
                logger.info("SubkMobile -pool mobile" + SubkMobile);
                logger.info("check DST mobile " + sourceCusMobile);
                try {
                    /*     if (checkSetBCO.equals("Checktrue") && SubkMobile.equals(sourceCusMobile)) {
                     r = connection.prepareCall(" {call ISOResponse_Fund_Webservice_V1(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
                     logger.info("true pro for BCSA self");
                     r.setString(17, "1");
                     } else {
                     r = connection.prepareCall(" { call ISOResponse_Fund_Webservice_V1(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
                     logger.info("false pro for BCSA self");
                     r.setString(17, "0");
                     }
                     r.setLong(1, transL);
                     r.setString(2, SRCMobile);
                     r.setString(3, DSTMobile);
                     r.setString(4, SysTracNum);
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
                     r.setString(5, Field60);
                     r.setString(6, ProcCode);
                     r.setString(7, ResCode);
                     r.setString(8, transAmount);
                     r.setString(9, Balance);
                     r.setString(10, MTI);
                     r.setString(11, AIIC);
                     r.setString(12, Field54);
                     r.setString(13, serviceProvider);
                     r.setString(14, TransTime);
                     r.setFloat(15, currentFloat);
                     Float auditfund = currentFloat + depositAmount;
                     if (ResCode.equals("00")) {
                     r.setFloat(16, auditfund);
                     logger.info("Audit Current Float :" + (currentFloat + depositAmount));
                     } else {
                     r.setFloat(16, currentFloat);
                     }
                     logger.info("Audit Current Float : " + (currentFloat + depositAmount));
                     logger.info("Audit previous Float : " + currentFloat);
                     r.executeUpdate();
                     */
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
                    isoResp.put("previousFloat", 0);
                    isoResp.put("currentFloat", 0);
                    isoResp.put("BCOID", BCOID);
                    isoResp.put("FloatFlag", "0");
                    logger.info("ISO response parameters inserting into DB:" + isoResp);
                    ids = new ISO_DetailsStoreDao(isoResp);
                    boolean isoRespReslt = ids.insertIsoResponse();



                } catch (Exception asd) {
                    logger.info("Response DB ERROR : " + asd);
                }
                //r.executeUpdate();
                TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
                if (ResCode.equalsIgnoreCase("00")) {
                    fundTransferForm1.setBcoMobile(bcoMobile);
                    fundTransferForm1.setBcoID(String.valueOf(BCOID));
                    fundTransferForm1.setTransid(trans);
                    //fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setCusName(customer_name);
                    fundTransferForm1.setTransType("FundTransfer");
                    fundTransferForm1.setTransAMT(transAmount);
                    fundTransferForm1.setTransDateTime(transactionDatetime);
                    fundTransferForm1.setBank(serviceProvider);
                    fundTransferForm1.setBalance(Balance);
                    fundTransferForm1.setStatus("00");
                    fundTransferForm1.setReason("Success");
                    fundTransferForm1.setSaccount(sacc);
                    fundTransferForm1.setDaccount(dacc);//(saccount);
                    fundTransferForm1.setServiceType(serviceType);
                    //TransactionDetailsForm transactionForm1=new TransactionDetailsForm();

                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("003");

                    //usMob(destinationCusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);
                    //bco id
                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoID(BCOID);
                    //	transactionForm1.setCUSMob(destinationCusMobile);

                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("Success");
                    transactionForm1.setStan(stanvalue);
                    transactionForm1.setAuthType(authType);





                } else {
                    fundTransferForm1.setBcoMobile(bcoMobile);
                    fundTransferForm1.setBcoID(String.valueOf(BCOID));
                    fundTransferForm1.setTransid(trans);
                    //fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setCusName(customer_name);
                    fundTransferForm1.setTransType("FundTransfer");
                    fundTransferForm1.setTransAMT(transAmount);
                    fundTransferForm1.setTransDateTime(transactionDatetime);
                    fundTransferForm1.setBank(serviceProvider);
                    fundTransferForm1.setBalance(Balance);
                    fundTransferForm1.setStatus("00");
                    fundTransferForm1.setReason("Success");
                    fundTransferForm1.setSaccount(sacc);
                    fundTransferForm1.setDaccount(dacc);//(saccount);
                    fundTransferForm1.setServiceType(serviceType);

                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("003");

                    //usMob(destinationCusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);
                    //bco id
                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoID(BCOID);
                    //	transactionForm1.setCUSMob(destinationCusMobile);

                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("Success");
                    transactionForm1.setStan(stanvalue);
                    transactionForm1.setAuthType(authType);
                }
                try {
                    //ResCode="08";
                    if (!ResCode.equalsIgnoreCase("00")) {
                        logger.info("ResponseCode:" + ResCode);
//                        session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
//                        List status = session_subk.createQuery("from ResponseCodeForm rcf  where RespCode='" + ResCode + "'").list();
//                        logger.info(status.size());
//                        for (int i = 0; i < status.size(); i++) {
//                            ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
//                            logger.info("Failure Reason:"+respCode.getResponse());
//                            fundTransferForm1.setReason(respCode.getResponse());
//                            fundTransferForm1.setStatus(ResCode);
//                        }


                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        fundTransferForm1.setReason(reason);
                        fundTransferForm1.setStatus(ResCode);



                        transactionForm1.setTransStatus("FAIL");
                        //session_subk1.update(transactionForm1);
                        hDao.mergeAndFlush(transactionForm1);
                        logger.info("invalid_Txfailed");
                        logger.info("*****************END*****************");
                        return mapping.findForward("invalid_Txfailed");
                    }
                    // session_subk2.merge(transactionForm1);
                    hDao.mergeAndFlush(transactionForm1);

                } catch (Exception e) {
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("003");

                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);

                    transactionForm1.setTransID(transL);
                    transactionForm1.setAuthType(authType);
                    transactionForm1.setTransStatus("FAIL");
                    //session_subk2.update(transactionForm1);
                    hDao.mergeAndFlush(transactionForm1);
                    logger.info("invalid_Txfailed");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_Txfailed");
                }
                //SubkMobile sourceCusMobile
                if (checkSetBCO.equals("Checktrue") && ResCode.equalsIgnoreCase("00") && SubkMobile.equals(sourceCusMobile)) {
                    // BCOFloatForm BcoFloat=new BCOFloatForm();
                    String BCSASms = "Dear BCSA,We have received an amount Rs." + transAmount + ".Your Current float is now increased to Rs." + (currentFloat + depositAmount) + ".Thank you Sub-K";
                    logger.info("BCSASms" + BCSASms);
                    logger.info("BCSASms length" + BCSASms.length());

                    depositAmount = Float.parseFloat(transAmount);
                    logger.info("BCO ID" + BCOID);
//                    logger.info("Pin" + pin);
                    float currentfloatamt;
                    /*	try {
                     BcoFloat=(BCOFloatForm) session_subk.load(BCOFloatForm.class,Long.valueOf(BCOID));
                     currentFloat=BcoFloat.getCurrentFloatAmount();
                     allowFloat=BcoFloat.getAllowedFloat();
                     depAmount=BcoFloat.getDepositAmount();
                     if(depositAmount>allowFloat)
                     return mapping.findForward("invalid_FloatAmount");
			   
                     if((depositAmount+currentFloat) > allowFloat)
                     return mapping.findForward("invalid_FloatAmount");
                     currentfloatamt = currentFloat+depositAmount; 
                     logger.info(allowFloat+""+depAmount+""+currentFloat);
                     //				
                     //				
                     //				
                     } catch (Exception e) {
                     logger.info("invalid_bcoMobile");
                     logger.info("*****************END*****************");
                     return mapping.findForward("invalid_bcoMobile");
                     }
                     */
                    try {
                        logger.info("BCO ID  " + BCOID);
                        BcoFloat.setBcoID(BCOID);
                        BcoFloat.setLastFloatAmount(currentFloat);
                        BcoFloat.setLastTransID(transL);
                        BcoFloat.setUpdatedDateTime(transactionDatetime);
                        BcoFloat.setCurrentFloatAmount(currentFloat + depositAmount);
                        BcoFloat.setDepositAmount(depositAmount);
                        hDao.updateAndFlush(BcoFloat);
                    } catch (Exception floTERR) {
                        logger.info("floTERR  " + floTERR);
                    }

                    //BCO payment table insert
               /*     try {
                     String insertBCOPayment = "INSERT INTO BCOPayment_Details(BCO_ID, CurrentFloat_Amount, Allowed_Float,Deposit_Amount,Mode,Cheque,Bank,cash,Last_FloatAmount,Updated_DateTime) VALUES (" + BCOID + ", " + (currentFloat + depositAmount) + ", " + allowFloat + "," + depositAmount + ",'" + mode + "', null,'" + serviceProvider + "',null," + currentFloat + ",'" + transactionDatetime + "')";
                     logger.info("insertBCOPayment" + insertBCOPayment);
                     qcc.insertQuery(insertBCOPayment, con);
                     } catch (Exception wert1) {
                     logger.info("insertBCOPayment ERROR" + wert1);
                     }*/

                    //send SMS.

                    /*       try {
                     ResourceBundle rb;
                     rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
                     String driver = rb.getString("DRIVER");
                     logger.info("DRIVER-DB" + driver);
                     String url1 = rb.getString("DB-URL-SMS");
                     logger.info("DB-URL" + url);
                     String username = rb.getString("USERNAME");
                     logger.info("USERNAME-DB" + username);
                     String pwd = rb.getString("PASSWORD");
                     logger.info("PASSWORD-DB" + pwd);
                     Class.forName(driver);
                     Connection conn = DriverManager.getConnection(url1, username, pwd);
                     logger.info("PCMC-DB Connection SUCCESS" + conn);
                     Statement st = conn.createStatement();
                     String query = "INSERT INTO SendSMSTable (SendersNum, ReceipientNum, ReceipientPort, MessageType, Message, SMPPID, Status, TS, SendThrouModem) VALUES ('0', '" + bcoMobile + "', 0, 1, '" + BCSASms + "', 123, 0, GETDATE(), 1)";
                     st.executeUpdate(query);
                     logger.info("Inserted in PCMC");
                     } catch (Exception smserr) {
                     logger.info("PCMC ERROR" + smserr);
                     }*/

                    //Send EMAIL

                    try {
                        String mail_from = "", mail_pwd = "";

                        String host = "";
                        ResourceBundle rbmail;
                        rbmail = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
                        String mail_to = rbmail.getString("mail-to");

                        String cc1 = rbmail.getString("mail-cc");

                        String[] mail_cc = cc1.split(",");
                        for (int i = 0; i < mail_cc.length; i++) {
                            System.out.println("CC=" + mail_cc[i]);
                        }

                        Calendar cal = Calendar.getInstance();
                        SimpleDateFormat df = new SimpleDateFormat("ddMMyyyy");
                        String endDate = df.format(cal.getTime());

                        String subject = " BCSA Transcation Float Alert" + endDate + "";
                        logger.info("Mail subject" + subject);
                        float mailTotal = (currentFloat + depositAmount);
                        logger.info("Mail content" + mailTotal);
                        //String content="Dear Sir,\n\tThe attachment to this mail carries the \"Subk Daily Transaction Report\" of "+bankName+" on "+endDate+". For any queries on the report attached, please send an email to vijay@uniphore.com.\n\nThanks and Regards,\nUniphore Team";
                        String content = "Dear Sir,\n\n\tBCSA with ID " + BCOID + " has credited Rs." + depositAmount + " into Sub-K pool account.\n\tThe BCSA float is now increased to  RS." + mailTotal + "\n\n\n\n\tThank you\n\tSub-K";
                        logger.info("Mail content" + content);
                        SendMail mail = new SendMail();
                        mail.sendMail(mail_to, mail_cc, subject, content);
                        logger.info("Mail SEND");
                    } catch (Exception mailerr) {
                        logger.info("Mail ERROR" + mailerr);
                    }




                }//setBCO ceck if
                // Customer_DetailsActionForm cusDetail=new Customer_DetailsActionForm();
                String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
                logger.info("updatetime  " + updatetime);

                // logger.info("Customer id "+customer_id);
                logger.info("source mobile " + source);
                claf.setTransAmount(Float.valueOf(transAmount));
                claf.setCusMobileNumber(source);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);

                hDao.saveAndFlush(claf);
                //session_subk.close();
                //connection.close();
                logger.info("TRANSACTION SUCCESS");
                logger.info("*****************END*****************");
                return mapping.findForward("valid");






            }//self
            else if (subk.getIsoService().equalsIgnoreCase("CBS")) {

                String MapURL = url;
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
                    //session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");


                }

                LinkedList Slst = Data(SMappingXMLSelf);
                String saccount = (String) Slst.get(0);
                if (saccount.equalsIgnoreCase("0")) {
                    logger.info("MappingServerErroR SRC NO RECORDS");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    //session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }

                String sacc = ssv.subStringLast(saccount, 4);
                String DParameters = "flag=1&mobilenumber=" + destinationCusMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String DMappingXMLSelf = hitMappingServer(MapURL, DParameters);
                logger.info("Source Account No " + saccount);
                if (DMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    //session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");


                }
                /*
                 else if(DMappingXMLSelf.contains("000000"))
                 {
                 logger.info(" SRC MappingServerError NO RECORD");
                 logger.info("*****************END*****************");
                 return mapping.findForward("MappingServerError0");
                 }
                 */
                LinkedList Dlst = Data(DMappingXMLSelf);
                String daccount = (String) Dlst.get(0);
                if (daccount.equalsIgnoreCase("0")) {
                    logger.info("MappingServerErroR DST NO RECORDS");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    //session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }
                logger.info("Destination Account No " + daccount);

                String dacc = ssv.subStringLast(daccount, 4);

                //ISORequest_Dep @stan bigint,@src varchar(15),@dst varchar(15),@bcomobile varchar(15),@bank varchar(10),@UCID bigint

                //Query q = 



                long stanvalue = 0;
                try {
                    /*STANForm sf=new STANForm();
                     sf=(STANForm) session_subk.load(STANForm.class, subk.getSubkBankID());
                     stanvalue = sf.getStanvalue();
                     long stanvalue1 =stanvalue+1;
                     sf.setStanvalue(stanvalue1);
                     sf.setStanBankID(subk.getSubkBankID());
                     session_subk.save(sf);
                     session_subk.flush();*/
                    //stanvalue=	getStan(session_subk,application_name,subk.getSubkBankID());
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name,);
                    logger.info("Stan Value" + stanvalue);
                } catch (Exception stanerr) {
                    logger.info("Stan error" + stanerr);
                }


                /*       q = connection.prepareCall(" { call ISORequest_FT_Webservice(?,?,?,?,?,?) }");
                 q.setLong(1, stanvalue);
                 q.setString(2, SRCMobile);
                 logger.info("PRO SRC" + SRCMobile);
                 q.setString(3, DSTMobile);
                 logger.info("PRO DST" + DSTMobile);
                 q.setString(4, bcoMobile);
                 q.setString(5, serviceProvider);
                 q.setString(6, unique);
                 q.executeUpdate();

                
                 */

                String stanvalue_req = String.valueOf(stanvalue);
                String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);


                ISO_DetailsStoreDao ids = null;
                try {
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
                    isoReq.put("TransTYPE", "003");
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
                        fundTransferForm1.setReason(result);
                        fundTransferForm1.setStatus("S5");
                        return mapping.findForward("invalid_Txfailed");
                    }
                } catch (Exception proerr) {
                    logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                    String result = "Unable to process transaction. Please try after some time.";
                    logger.info("Inserting into ISO_Request table is failed:" + result);
                    fundTransferForm1.setReason(result);
                    fundTransferForm1.setStatus("S5");
                    logger.info("invalid_Txfailed");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_Txfailed");
                }



                long transL = transID;
                String trans = String.valueOf(transL);


                String mmdd = unique.substring(4, 8);

                String mmdd_stanvalue = mmdd + stanvalue_req;
                String ISOurl = url;
                String transAmountP = transAmount + "00";
                String ISoParameter = null;
                // String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+saccount+"&CAcc="+daccount+"&amt="+transAmount+"&mob="+Slst.get(3)+"&cusid="+Slst.get(1)+"&ser1="+serl+"&bid=002";
                //String ISoParameter="flag=3&transid="+trans+"&transamt="+transAmount+"&transtype=003&bcoid="+BCOID+"&stan="+stanvalue+"&srcmobile="+Slst.get(4)+"&dstmobile="+Dlst.get(4)+"&acctype=1&dstacctype=1&bid="+subk.getSubkBankID()+"&username=administrator&password=uniphore&authkey=Kvifnzo";
                //String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+daccount+"&CAcc="+saccount+"&amt="+transAmountP+"&mob="+Slst.get(4)+"&cusid="+Slst.get(3)+"&ser1="+stanvalue+"&bid="+subk.getSubkBankID()+"&username=administrator&password=uniphore&authkey=Kvifnzo";
			/*if(subk.getSubkBankID().equals("001"))
                 {
                 ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+saccount+"&CAcc="+daccount+"&amt="+transAmountP+"&mob="+Slst.get(4)+"&cusid="+Slst.get(3)+"&ser1=BASXFTR&bid="+subk.getSubkBankID()+"&tid="+transL+"&username=administrator&password=uniphore&authkey=Kvifnzo";
                 }*/
                //else
                //{
                ISoParameter = "flag=3&stn=" + stanvalue_req + "&acc=" + saccount + "&MMDDhhmmss=" + unique.substring(4, 14) + "&hhmmss=" + unique.substring(8, 14) + "&MMDD=" + unique.substring(4, 8) + "&rrn=" + mmdd_stanvalue + "&DAcc=" + saccount + "&CAcc=" + daccount + "&amt=" + transAmountP + "&mob=" + Slst.get(4) + "&cusid=" + Slst.get(3) + "&ser1=BASXFTR&bid=" + subk.getSubkBankID() + "&tid=" + transL
                        + "&username="+username+"&password="+password+"&authkey="+authKey + "&transtype=" + serviceType;

                //Code to get year.
                String year = new SimpleDateFormat("yyyy").format(new java.util.Date());
                ISoParameter = ISoParameter + "&yyyy=" + year + "&bcoid=" + BCOID;


                //Code for DE-42.. By Ramakrishna
                if (subk.getSubkBankID().equalsIgnoreCase("001")) {
                    String villageid = "";
                    try {
                        /*    Statement stmt = connection.createStatement();
                         String query = "select ISNULL(BD_Village_ID,'0') from bco_profile where BCO_ID=" + BCOID;
                         System.out.println(query);
                         logger.info(query);
                         ResultSet rs = stmt.executeQuery(query);

                         if (rs.next()) {
                         villageid = rs.getString(1);
                         System.out.println("villageid:" + villageid);
                         }*/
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

                //code end... Ramakrishna            








                //}

                logger.info("ISO Parameter" + ISoParameter);
                String ISOMappingXMLCBS = hitMappingServer(ISOurl, ISoParameter);

                logger.info("Mapping XML CBS " + ISOMappingXMLCBS);
                if (ISOMappingXMLCBS.equalsIgnoreCase("MappingServerError")) {
                    logger.info("  MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(transID);
                    uf1.setTranIDStatus("FAIL");
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    //session_subk2.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");


                }

                LinkedList ISOSlst = ISO_Response(ISOMappingXMLCBS);
                logger.info(ISOSlst.get(0));
                ProcCode = (String) ISOSlst.get(0);
                TransAmt = (String) ISOSlst.get(1);
                SysTracNum = (String) ISOSlst.get(2);
                TransTime = (String) ISOSlst.get(3);
                AIIC = (String) ISOSlst.get(4);
                ResCode = (String) ISOSlst.get(5);
                //ResCode= "00";
                MTI = (String) ISOSlst.get(6);
                Field54 = (String) ISOSlst.get(7);
                Balance = (String) ISOSlst.get(8);
                Field60 = (String) ISOSlst.get(9);
                logger.info("SubkMobile" + SubkMobile);
                logger.info("sourceCusMobile" + sourceCusMobile);



                /*     if (checkSetBCO.equals("Checktrue") && SubkMobile.equals(sourceCusMobile)) {
                 r = connection.prepareCall(" { call ISOResponse_Fund_Webservice_V1(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
                 logger.info("true BCSA pro call CBS");
                 r.setString(17, "1");
                 } else {
                 r = connection.prepareCall(" { call ISOResponse_Fund_Webservice_V1(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
                 logger.info("false BCSA pro call CBS");
                 r.setString(17, "0");
                 }
                 r.setLong(1, transL);
                 r.setString(2, SRCMobile);
                 r.setString(3, DSTMobile);
                 r.setString(4, SysTracNum);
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
                 r.setString(5, Field60);
                 r.setString(6, ProcCode);
                 r.setString(7, ResCode);
                 r.setString(8, transAmount);
                 r.setString(9, Balance);
                 r.setString(10, MTI);
                 r.setString(11, AIIC);
                 r.setString(12, Field54);
                 r.setString(13, serviceProvider);
                 r.setString(14, TransTime);
                 r.setFloat(15, currentFloat);
                 //logger.info("Audit Current Float :"+currentFloat);
                 Float auditfund = currentFloat + depositAmount;
                 if (ResCode.equals("00")) {
                 r.setFloat(16, auditfund);
                 logger.info("Audit Current Float :" + currentFloat + depositAmount);
                 } else {
                 r.setFloat(16, currentFloat);
                 //logger.info("Audit Current Float :"+currentFloat);
                 }
                 logger.info("Audit Current Float : " + (currentFloat + depositAmount));
                 logger.info("Audit Previous Float : " + currentFloat);
                 r.executeUpdate();
                 */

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
                isoResp.put("previousFloat", 0);
                isoResp.put("currentFloat", 0);
                isoResp.put("BCOID", BCOID);
                isoResp.put("FloatFlag", "0");
                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();


                TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
                if (ResCode.equalsIgnoreCase("00")) {
                    fundTransferForm1.setBcoMobile(bcoMobile);
                    fundTransferForm1.setBcoID(String.valueOf(BCOID));
                    fundTransferForm1.setTransid(trans);
                    //fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setCusName(customer_name);
                    fundTransferForm1.setTransType("FundTransfer");
                    fundTransferForm1.setTransAMT(transAmount);
                    fundTransferForm1.setTransDateTime(transactionDatetime);
                    fundTransferForm1.setBank(serviceProvider);
                    fundTransferForm1.setBalance(Balance);
                    fundTransferForm1.setStatus("00");
                    fundTransferForm1.setReason("Success");
                    fundTransferForm1.setSaccount(sacc);
                    fundTransferForm1.setDaccount(dacc);//(saccount);
                    fundTransferForm1.setServiceType(serviceType);

                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("003");

                    //usMob(destinationCusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);
                    //bco id
                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoID(BCOID);
                    //	transactionForm1.setCUSMob(destinationCusMobile);

                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("Success");
                    transactionForm1.setStan(stanvalue);
                    transactionForm1.setAuthType(authType);
                } else {
                    fundTransferForm1.setBcoMobile(bcoMobile);
                    fundTransferForm1.setBcoID(String.valueOf(BCOID));
                    fundTransferForm1.setTransid(trans);
                    //fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setSrcCUSMob(source);
                    fundTransferForm1.setCusName(customer_name);
                    fundTransferForm1.setTransType("FundTransfer");
                    fundTransferForm1.setTransAMT(transAmount);
                    fundTransferForm1.setTransDateTime(transactionDatetime);
                    fundTransferForm1.setBank(serviceProvider);
                    fundTransferForm1.setBalance(Balance);
                    fundTransferForm1.setStatus("30");
                    fundTransferForm1.setReason("FAIL");
                    fundTransferForm1.setSaccount(sacc);
                    fundTransferForm1.setDaccount(dacc);//(saccount);
                    fundTransferForm1.setServiceType(serviceType);

                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("003");

                    //usMob(destinationCusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);
                    //bco id
                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoID(BCOID);
                    //	transactionForm1.setCUSMob(destinationCusMobile);

                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("FAIL");
                    transactionForm1.setStan(stanvalue);
                    transactionForm1.setAuthType(authType);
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
                        autoReversal.processReversalRequest(transID, SRCMobile, DSTMobile, url, serviceType, daccount, saccount, stanvalue_req, stanvalue1_req1, unique, unique1,
                                mmdd_stanvalue1, transAmount, serviceProvider, bankID, String.valueOf(BCOID));
                    }
                } catch (Exception errstan) {
                    errstan.printStackTrace();
                    logger.error("Exception while processing Reversal" + errstan.getMessage());
                }




                try {
                    //ResCode="08";
                    if (!ResCode.equalsIgnoreCase("00")) {

                        /* logger.info(ResCode);
                         session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                         List status = session_subk.createQuery("from ResponseCodeForm rcf  where RespCode='" + ResCode + "'").list();


                         logger.info(status.size());

                         for (int i = 0; i < status.size(); i++) {
                         ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
                         logger.info("Failure Reason:"+respCode.getResponse());
                         fundTransferForm1.setReason(respCode.getResponse());
                         fundTransferForm1.setStatus(ResCode);
                         }
                        
                         */
                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        fundTransferForm1.setReason(reason);
                        fundTransferForm1.setStatus(ResCode);


                        transactionForm1.setTransStatus("FAIL");
                        // session_subk1.update(transactionForm1);
                        hDao.mergeAndFlush(transactionForm1);
                        logger.info(" invalid_Txfailed");
                        logger.info("*****************END*****************");
                        return mapping.findForward("invalid_Txfailed");
                    }
                    hDao.mergeAndFlush(transactionForm1);
                    // session_subk2.update(transactionForm1);
                    // session_subk.flush();

                } catch (Exception e) {
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType("003");

                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    //transactionForm1.setProcessStatus(0);

                    transactionForm1.setTransID(transL);
                    transactionForm1.setAuthType(authType);
                    transactionForm1.setTransStatus("FAIL");
                    //session_subk2.update(transactionForm1);
                    hDao.mergeAndFlush(transactionForm1);
                    logger.info(" invalid_Txfailed");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_Txfailed");
                }
                if (checkSetBCO.equals("Checktrue") && ResCode.equalsIgnoreCase("00") && SubkMobile.equals(sourceCusMobile)) {
                    //  BCOFloatForm BcoFloat=new BCOFloatForm();

                    depositAmount = Float.parseFloat(transAmount);
                    logger.info("BCO ID" + BCOID);
//                    logger.info("Pin" + pin);
                    float currentfloatamt;
                    String BCSASms = null;

                    try {
                        logger.info("BCO ID  " + BCOID);
                        BcoFloat.setBcoID(BCOID);
                        BcoFloat.setLastFloatAmount(currentFloat);
                        BcoFloat.setLastTransID(transL);
                        BcoFloat.setUpdatedDateTime(transactionDatetime);
                        BcoFloat.setCurrentFloatAmount(currentFloat + depositAmount);
                        BcoFloat.setDepositAmount(depositAmount);
                        hDao.updateAndFlush(BcoFloat);
                    } catch (Exception floaterr) {
                        logger.info("floaterr  " + floaterr);
                    }
                    //send SMS.

                    //BCO payment table insert
                 /*   try {
                     String insertBCOPayment = "INSERT INTO BCOPayment_Details(BCO_ID, CurrentFloat_Amount, Allowed_Float,Deposit_Amount,Mode,Cheque,Bank,cash,Last_FloatAmount,Updated_DateTime) VALUES (" + BCOID + ", " + (currentFloat + depositAmount) + ", " + allowFloat + "," + depositAmount + ",'" + mode + "', null,'" + serviceProvider + "',null," + currentFloat + ",'" + transactionDatetime + "')";
                     logger.info("insertBCOPayment" + insertBCOPayment);
                     qc.insertQuery(insertBCOPayment, con);
                     } catch (Exception wert1) {
                     logger.info("insertBCOPayment ERROR" + wert1);
                     }*/
                    /*       try {
                     ResourceBundle rb;
                     rb = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
                     String driver = rb.getString("DRIVER");
                     logger.info("DRIVER-DB" + driver);
                     String url1 = rb.getString("DB-URL-SMS");
                     logger.info("DB-URL" + url);
                     String username = rb.getString("USERNAME");
                     logger.info("USERNAME-DB" + username);
                     String pwd = rb.getString("PASSWORD");
                     logger.info("PASSWORD-DB" + pwd);

                     Class.forName(driver);
                     Connection conn = DriverManager.getConnection(url1, username, pwd);
                     logger.info("PCMC-DB Connection SUCCESS" + conn);
                     Statement st = conn.createStatement();
                     String query = "INSERT INTO SendSMSTable (SendersNum, ReceipientNum, ReceipientPort, MessageType, Message, SMPPID, Status, TS, SendThrouModem) VALUES ('0', '" + bcoMobile + "', 0, 1, '" + BCSASms + "', 123, 0, GETDATE(), 1)";
                     st.executeUpdate(query);
                     logger.info("Increase in PCMC");
                     } catch (Exception smserr) {
                     logger.info("PCMC ERROR" + smserr);
                     }*/

                    //Send EMAIL

                    //Send EMAIL

                    try {
                        String mail_from = "", mail_pwd = "";

                        String host = "";
                        ResourceBundle rbmail;
                        rbmail = ResourceBundle.getBundle("com.uniphore.Resources/uniphoreResource");
                        String mail_to = rbmail.getString("mail-to");

                        String cc1 = rbmail.getString("mail-cc");

                        String[] mail_cc = cc1.split(",");
                        for (int i = 0; i < mail_cc.length; i++) {
                            System.out.println("CC=" + mail_cc[i]);
                        }

                        Calendar cal = Calendar.getInstance();
                        SimpleDateFormat df = new SimpleDateFormat("ddMMyyyy");
                        String endDate = df.format(cal.getTime());

                        String subject = " BCSA Transcation Float Alert" + endDate + "";
                        logger.info("Mail subject" + subject);
                        float mailTotal = (currentFloat + depositAmount);
                        logger.info("Mail content" + mailTotal);
                        //String content="Dear Sir,\n\tThe attachment to this mail carries the \"Subk Daily Transaction Report\" of "+bankName+" on "+endDate+". For any queries on the report attached, please send an email to vijay@uniphore.com.\n\nThanks and Regards,\nUniphore Team";
                        String content = "Dear Sir,\n\n\tBCSA with ID " + BCOID + " has credited Rs." + depositAmount + " into Sub-K pool account.\n\tThe BCSA float is now increased to  RS." + mailTotal + "\n\n\n\n\tThank you\n\tSub-K";
                        logger.info("Mail content" + content);

                        SendMail mail = new SendMail();
                        mail.sendMail(mail_to, mail_cc, subject, content);
                        logger.info("MAIL SEND ");
                    } catch (Exception mailerr) {
                        logger.info("MAIL ERROR " + mailerr);
                    }










                }//check set BCO.//if end 

                // Customer_DetailsActionForm cusDetail=new Customer_DetailsActionForm();
                String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
                logger.info("updatetime  " + updatetime);

                // logger.info("Customer id "+customer_id);
                logger.info("source mobile " + source);
                claf.setTransAmount(Float.valueOf(transAmount));
                claf.setCusMobileNumber(source);
                claf.setTransDate(updatetime);
                claf.setTransType(serviceType);

                hDao.saveAndFlush(claf);
                // session_subk.close();
                //connection.close();
                logger.info(" TRANSACTION SUCCESS");
                logger.info("*****************END*****************");
                return mapping.findForward("valid");


            }//cbs
            else {
                //connection.close();
                logger.info(" TRANSACTION FAILED");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid");

            }
        } catch (Exception e) {
            // TODO: handle exception
            logger.info("ERROR " + e);
        } finally {
            hDao.closeDBConnections();
            sDao.closeDBConnections();
            tDao.closeDBConnections();
            logger.info("*****************FINALLY -END*****************");

        }
        fundTransferForm1.setReason("Error");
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

    //synchronized public String hitMappingServer(String urlmap,String Parameter)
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

                logger.info(line);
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
             else if(ResultResponse.contains("000000"))
             {
             return "MappingServerError";
             }
             */ else {
                return ResultResponse;
            }

        } catch (Exception ex) {

            return "MappingServerError";
        }


    }

    synchronized public LinkedList Data(String MappingXML) throws Exception {
        DocumentBuilder dbf = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        InputSource is = new InputSource();
        is.setCharacterStream(new StringReader(MappingXML));
        Document doc = dbf.parse(is);
        NodeList nodes = doc.getElementsByTagName("customer");
        logger.info("nodes" + nodes.item(0));
        LinkedList data = new LinkedList();
        String AccountNumber = "";
        String CusomerID = "";
        String NUID = "";
        String Bank_custid = "";
        String Customer_mobile = "";
        String Customer_address = "";
        String Customer_name = "";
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
            try {
                NodeList CAf60 = element.getElementsByTagName("Field60");
                line = (Element) CAf60.item(0);
                logger.info("Field60: " + getCharacterDataFromElement(line));
                String Field60 = getCharacterDataFromElement(line);
                parse.add(Field60);
            } catch (Exception err) {
                NodeList CAf60 = element.getElementsByTagName("field60");
                line = (Element) CAf60.item(0);
                logger.info("Field60: " + getCharacterDataFromElement(line));
                String Field60 = getCharacterDataFromElement(line);
                parse.add(Field60);

            }




            // parse = AccountNumber+Sepe+CusomerID+Sepe+NUID+Sepe+Bank_custid+Sepe+Customer_mobile+Sepe+Name0+Sepe+Value0+Sepe+Index0+Sepe;
        }
        return parse;

    }
}
