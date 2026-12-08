package com.uniphore.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.util.RRN_Formation;
import java.text.SimpleDateFormat;

//import javax.resource.spi.ConnectionManager;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import com.uniphore.forms.BalTransactionForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.StartBalTransactionForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.UCIDForm;
//import com.uniphore.forms.RegistrationForm;
//import com.uniphore.forms.Response;

import java.util.List;

import com.uniphore.common.ParseXMLString;
import com.uniphore.common.SpitString;
import com.uniphore.common.SubStringValue;
import com.uniphore.common.UrlHit;
import java.util.HashMap;
import java.util.ResourceBundle;

/**
 *
 * @author Thaneswaran KC
 *
 */
public class StartBalTransactionAction extends Action {
    //BcoAuth bcoAuth=null;
    //BcoAuth bcoAuth1=null;
    //FormEntity fe=new FormEntity();

    //String tid=null;
//logs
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
        String tid = null;
        String bankName = null;
        String custransMobile = null;
        long TransIDtransdetails = 0;
        long transBcoID = 0;
        long stan = 0;

        MessageResources messageResources = getResources(request);
        //System.out.println(messageResources.getMessage("login.serviceType"));
        String bankAssociated = null;
        String srcACC = null;
        logger = log.getLogger(StartBalTransactionAction.class);
        SimpleDateFormat formatter;
        HttpSession sessionss = request.getSession(true);
        java.util.Date today = new java.util.Date();
        formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        String outDialUCID = (String) sessionss.getAttribute("ucid");
        String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
        //System.out.println(unique);
        String[] valuebal = null;
        String dateTime = unique;
        String MMDDhhmmss = dateTime.substring(4, 14);
        String MMDD = MMDDhhmmss.substring(0, 4);
        String hhmmss = MMDDhhmmss.substring(4, 10);
        SubStringValue sv = new SubStringValue();
        //bcoAuth=new BcoAuth(application_name);
        //Connection conn=bcoAuth.conn;

        //Session session = bcoAuth.getSession(application_name);
        //Session session1 = bcoAuth.getSession(application_name);
        StartBalTransactionForm stBalForm = null;
        UCIDForm uf = (UCIDForm) form;
        ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();

        long ucid = Long.valueOf(outDialUCID);
        uf.setUcid(ucid);
        //long ucid = uf.getUcid();
        String stanBanKID = null;
        String TransStatus = null;
        //	Session sessiont =null;
        //Session sessionstan =null ;
        //course  = (BCOLoginForm)session.load(BCOLoginForm.class,id);

        stBalForm = new StartBalTransactionForm();

        //produce

        //Context initCtx = new InitialContext();
        //Context envCtx = (Context) initCtx.lookup("java:comp/env");
        //DataSource ds = (DataSource)envCtx.lookup("jdbc/SUBKDB");

        //connpro= ds.getConnection();
        //	java.sql.ResultSet rs =null;
        java.sql.CallableStatement ps = null;

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        TransactionDao tDao = new TransactionDao();

        try {


            UCIDForm ufcourse = new UCIDForm();
            List studentResult = hDao.loadObjectsList("from UCIDForm uf where UCID=" + uf.getUcid() + "");
            System.out.println(studentResult.size() + "" + studentResult.get(0));

            for (int i = 0; i < studentResult.size(); i++) {
                UCIDForm OB = (UCIDForm) studentResult.get(i);
                bankName = OB.getBank();
                custransMobile = OB.getCusMobile();
                transBcoID = OB.getBcoID();
                TransIDtransdetails = OB.getTransID();
                TransStatus = OB.getTranIDStatus();

                logger.info("Retrived Record from Transaction details");

            }


            SubkConfForm subk = new SubkConfForm();
            //remove
            try {
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, bankName);
                //subk  = (SubkConfForm)session.load(SubkConfForm.class,"002");
                System.out.println(" getSubkCusID :" + subk.getSubkCusID());
                System.out.println(" getSubkAcc :" + subk.getSubkAcc());
                System.out.println(" getSubkBankID :" + subk.getSubkBankID());
                stanBanKID = subk.getSubkBankID();
                bankAssociated = subk.getSubkBank();
                //select maapind server url;
            } catch (Exception errsubkConf) {
                logger.info("ERROR" + errsubkConf);
                logger.info("*****************END*****************");

                return mapping.findForward("Fail");

            }
            //remove
            MappingForm mf = new MappingForm();
            try {
                mf = (MappingForm) hDao.loadObject(MappingForm.class, subk.getSubkBankID());

            } catch (Exception errsubkID) {
                logger.info("ERROR" + errsubkID);
                // TODO: handle exception
                logger.info("*****************END*****************");
                return mapping.findForward("Fail");
            }

            //sessionstan = bcoAuth.getSession(application_name);
            UrlHit ul = new UrlHit();
            ParseXMLString pxml = new ParseXMLString();
            String flag = "0";
            // String BalParameters ="flag=2&acc="+value[0]+"&stn="+stan+"&MMDDhhmmss="+MMDDhhmmss+"&hhmmss="+hhmmss+"&MMDD="+MMDD+"&rrn="+MMDD+stan+"&DAcc="+value[0]+"&mob="+value[4]+"&cusid="+value[3]+"&ser1=BASXBAL&bid="+subk.getSubkBankID()+"&username=administrator&password=uniphore&authkey=Kvifnzo";
            if (subk.getIsoService().equalsIgnoreCase("CBS")) {
                //call to mapping Server
                //http://localhost:8080/SubK_DEMO/subk.jsp?flag=2&acc=unibasixtest01&stn=207148&MMDDhhmmss=0119145103&hhmmss=145103&MMDD=0119&rrn=0119207148&DAcc=unibasixtest01&mob=9884301998&cusid=11111111&ser1=BASXBAL&bid=001

                //String MapURL="http://10.7.139.17:8080/SubK_DEMO/subk.jsp?";
                logger.info("CBS");
                //logger.info("SELF");
                String MapURLCBS = mf.getSubkMapUrl();
                System.out.println("MapURLCBS" + MapURLCBS);
                String ParametersCBS = "flag=1&mobilenumber=" + custransMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String MappingXMLCBS = "";
                try {

                    MappingXMLCBS = ul.hitMappingServer(MapURLCBS, ParametersCBS);
                    logger.info("MappingXMLCBS" + MapURLCBS + ParametersCBS);
                    System.out.println("The balance enq  " + MappingXMLCBS);
                    if (MappingXMLCBS.equalsIgnoreCase("101")) {
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        //session.saveOrUpdate(uf1);
                        hDao.mergeAndFlush(uf1);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.balance.message19"));
                        //logger.info("Mapping server is done");
                        logger.info("Reason :" + "19");
                        logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                        logger.info("*****************END*****************");
                        //

                        //uf1.setTransID(TransIDtransdetails);
                        //ufcourse.setTranIDStatus("FAILED");
                        //uf1.setStan(stan);
                        //logger.info("Transaction success");


                        logger.info("NO Response Updated SUCCESS");
                        return mapping.findForward("Fail");
                    }
                } catch (Exception e2) {
                    // TODO: handle exception
                    logger.error("Error" + e2);


                    uf.setTranIDStatus("FAIL");
                    //uf.setStan(stan);
                    uf.setRescode("19");
                    //stBalForm.setBcoReason("25");
                    //stBalForm.setBcoDesp("Details not in mapping server");
                    uf.setDesp(messageResources.getMessage("error.balance.message19"));
                    //logger.info("Mapping server is done");
                    logger.info("Reason :" + "19");
                    logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransIDtransdetails);
                    uf1.setTranIDStatus("FAIL");
                    uf.setTranIDStatus("FAIL");
                    //uf1.setStan(stan);
                    // session.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("Fail");

                    //return mapping.findForward("Fail"); 
                }
                //System.out.println("Mapxml;"+MappingXMLSELF);
                logger.info("MappingXMLCBS" + MappingXMLCBS);
                //insert iso request.
                //ParametersSELF.equalsIgnoreCase(anotherString)
                flag = "1";
                String sendParse = pxml.getMapXMLParser(MappingXMLCBS.trim(), flag);
                System.out.println("sendParse" + sendParse);
                SpitString sp = new SpitString();
                String[] value = sp.seperate(sendParse);

                String check = value[0];
                //srcACC = value[0];

                if (!check.trim().equals("0")) {
                    srcACC = sv.subStringLast(value[0], 4);
                    logger.info("srcACC : " + "*********" + srcACC);
                    uf.setCusSRCACC(srcACC);
                    System.out.println("check :" + check);
                    String BalURL = mf.getSubkMapUrl();
                    //get stan  
                    try {
                        stan = sDao.getStan(stanBanKID);// GetUpdateStan.getStan(session, application_name, stanBanKID);
                        logger.info("stan value : " + "*********" + stan);
                    } catch (Exception stanerr) {
                        logger.info("stanerr : " + "*********" + stanerr);
                    }
                    //ISO Reqest
              /*      try {
                     ps = connpro.prepareCall("{call ISORequest_Enquiry(?,?,?,?,?)}");
                     ps.setLong(1, stan);
                     ps.setString(2, value[4]);
                     ps.setLong(3, TransIDtransdetails);
                     //ps.setString(4, stanBanKID);
                     //bankName
                     ps.setString(4, bankName);
                     ps.setString(5, outDialUCID);
                     ps.executeUpdate();
                     //outDialUCID
                     } catch (Exception e3) {
                     // TODO: handle exception
                     logger.error("Error" + e3);
                     logger.info("*****************END*****************");
                     return mapping.findForward("Fail");
                     }
                     */

                    String stanvalue_req = String.valueOf(stan);
                    String rrn = new RRN_Formation().formRRN(stanvalue_req, bankName);
                    ISO_DetailsStoreDao ids = null;
                    try {
                        HashMap isoReq = new HashMap();
                        isoReq.put("TransNumber", TransIDtransdetails);
                        isoReq.put("SRCMobile", custransMobile);
                        isoReq.put("DSTMobile", "0");
                        isoReq.put("Bank_Associated", bankName);
                        isoReq.put("UCID", unique);
                        isoReq.put("ProcessingCode", "312000");
                        isoReq.put("STAN", stanvalue_req);
                        isoReq.put("Field60Reserved", "FINC");
                        isoReq.put("TransAMT", 0);
                        isoReq.put("TransTYPE", "005");
                        isoReq.put("RRN", rrn);
                        isoReq.put("MessageType", "0200");
                        isoReq.put("AIIC", "0000000004");
                        isoReq.put("CATI_Ser1", "BASXFTR");
                        isoReq.put("CATI_Ser2", "1505");
                        isoReq.put("CANL_ID", "20");
                        isoReq.put("CANL_Mobile", transBcoID);
                        isoReq.put("CCYCode", "102");
                        isoReq.put("CCYCode", "102");
                        isoReq.put("PAN", transBcoID);
                        isoReq.put("BRANCH_ID", "008");
                        logger.info("ISO request parameters inserting into DB:" + isoReq);
                        ids = new ISO_DetailsStoreDao(isoReq);
                        boolean resp = false;
                        resp = ids.insertIsoRequest();
                        logger.info("ISO_Request parametes insertion result:" + resp);
                        if (!resp) {
                            String result = "Unable to process transaction. Please try after some time.";
                            logger.info("Inserting into ISO_Request table is failed:" + result);
                            uf.setRescode("S5");
                            uf.setTranIDStatus(result);
                            return mapping.findForward("Fail");
                        }
                    } catch (Exception proerr) {
                        logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                        String result = "Unable to process transaction. Please try after some time.";
                        logger.info("Inserting into ISO_Request table is failed:" + result);
                        uf.setRescode("S5");
                        uf.setTranIDStatus(result);
                        return mapping.findForward("Fail");
                    }

                    String cus = value[4];
                    System.out.println("Before balance flag 2");




                    String BalParameters = "flag=2&acc=" + value[0] + "&stn=" + stan + "&MMDDhhmmss=" + MMDDhhmmss + "&hhmmss=" + hhmmss + "&MMDD=" + MMDD + "&rrn=" + MMDD + stan + "&DAcc=" + value[0] + "&mob=" + value[4] + "&cusid=" + value[3] + "&ser1=BASXBAL&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;


                    //Code to get year.
                    String year = new SimpleDateFormat("yyyy").format(new java.util.Date());
                    BalParameters = BalParameters + "&yyyy=" + year + "&bcoid=" + transBcoID;

                    //Code for DE-42.. By Ramakrishna
                    if (subk.getSubkBankID().equalsIgnoreCase("001")) {
                        String villageid = "";
//                        try {
//                            Statement stmt = connpro.createStatement();
//                            String query = "select ISNULL(BD_Village_ID,'0') from bco_profile where BCO_ID=" + transBcoID;
//                            System.out.println(query);
//                            logger.info(query);
//                            ResultSet rs = stmt.executeQuery(query);
//
//                            if (rs.next()) {
//                                villageid = rs.getString(1);
//                                System.out.println("villageid:" + villageid);
//                            }
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                            logger.info("Exception:" + e.getMessage());
//                        }
                        villageid = String.valueOf(tDao.getBcoVillageId(transBcoID));
                        String bcovillids = transBcoID + "|" + villageid;
                        logger.info("bcovillids:" + bcovillids);


                        BalParameters = BalParameters + "&bcovillids=" + bcovillids;

                    }

                    logger.info("### Req url:" + BalParameters);

                    //code end... Ramakrishna            





                    String BalXMLCBS = "";
                    try {
                        BalXMLCBS = ul.hitMappingServer(BalURL, BalParameters);
                        if (MappingXMLCBS.equalsIgnoreCase("101")) {
                            uf.setTranIDStatus("FAIL");
                            //uf.setStan(stan);
                            uf.setRescode("19");
                            //stBalForm.setBcoReason("25");
                            //stBalForm.setBcoDesp("Details not in mapping server");
                            uf.setDesp(messageResources.getMessage("error.balance.message19"));
                            //logger.info("Mapping server is done");
                            logger.info("Reason :" + "19");
                            logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                            logger.info("*****************END*****************");
                            uf1.setTransID(TransIDtransdetails);
                            uf1.setTranIDStatus("FAIL");
                            uf.setTranIDStatus("FAIL");
                            //uf1.setStan(stan);
                            // session.saveOrUpdate(uf1);
                            hDao.mergeAndFlush(uf1);
                            return mapping.findForward("Fail");
                        }
                        logger.info("BalXMLCBS" + BalURL + BalParameters);
                    } catch (Exception e4) {
                        // TODO: handle exception
                        logger.error("Error" + e4);
                        uf.setTranIDStatus("FAIL");
                        //uf.setStan(stan);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.balance.message19"));
                        //logger.info("Mapping server is done");
                        logger.info("Reason :" + "19");
                        logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                        logger.info("*****************END*****************");
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        // session.saveOrUpdate(uf1);
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("Fail");
                    }

                    ParseXMLString Balpxml = new ParseXMLString();
                    //System.out.println("BalXMLSELF;"+BalXMLSELF);
                    logger.info("BalXMLCBS" + BalXMLCBS);

                    flag = "2";
                    String sendBalParse = pxml.getMapXMLParser(BalXMLCBS.trim(), flag);
                    System.out.println("sendBalParse" + sendBalParse);

                    valuebal = sp.seperate(sendBalParse);

                    logger.info("Got balance Resonse");
                    /*      try {
                     ps = connpro.prepareCall("{call ISOResponse_BAL_Webservice(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
                     ps.setLong(1, TransIDtransdetails);
                     ps.setString(2, cus);
                     ps.setString(3, "0");
                     String strstan = String.valueOf(stan);
                     ps.setString(4, valuebal[2]);
                     ps.setString(5, valuebal[9]);
                     ps.setString(6, valuebal[0]);
                     ps.setString(7, valuebal[5]);
                     ps.setString(8, "0");
                     ps.setString(9, valuebal[8]);
                     ps.setString(10, valuebal[6]);
                     ps.setString(11, valuebal[4]);
                     ps.setString(12, valuebal[7]);
                     ps.setString(13, bankAssociated);
                     ps.setString(14, valuebal[3]);
                     ps.executeUpdate();
                     logger.info("STEp1");
                     } catch (Exception e5) {
                     logger.error("Error" + e5);
                     logger.info("*****************END*****************");
                     uf1.setTransID(TransIDtransdetails);
                     uf1.setTranIDStatus("FAIL");
                     uf.setTranIDStatus("FAIL");
                     hDao.mergeAndFlush(uf1);
                     return mapping.findForward("Fail");
                     }
                     */

                    HashMap isoResp = new HashMap();
                    isoResp.put("TransNumber", TransIDtransdetails);
                    isoResp.put("SRCMobile", custransMobile);
                    isoResp.put("DSTMobile", 0);
                    isoResp.put("STAN", stan);
                    isoResp.put("ProcessingCode", "312000");
                    isoResp.put("Field60Reserved", valuebal[9]);
                    isoResp.put("DateTime", dateTime);
                    isoResp.put("ResponseCode", valuebal[5]);
                    isoResp.put("TransAMT", "0");
                    isoResp.put("BALANCE", valuebal[8]);
                    isoResp.put("MessageType", valuebal[6]);
                    isoResp.put("AIIC", valuebal[4]);
                    isoResp.put("Field54Reserved", valuebal[7]);
                    isoResp.put("Bank_Associated", bankAssociated);
                    isoResp.put("previousFloat", 0);
                    isoResp.put("currentFloat", 0);
                    isoResp.put("BCOID", transBcoID);
                    isoResp.put("FloatFlag", "0");
                    logger.info("ISO response parameters inserting into DB:" + isoResp);
                    ids = new ISO_DetailsStoreDao(isoResp);
                    boolean isoRespReslt = ids.insertIsoResponse();



                    logger.info("STEp2");
                    //checjthanes
                    if (valuebal[5].equals("00")) {
                        //UCIDForm uf1 = new UCIDForm();
                        //uf1 = (UCIDForm)session.load(UCIDForm.class,TransIDtransdetails);
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("SUCCESS");
                        uf.setStan(stan);
                        logger.info("Transaction success");
                        //sessiont.saveOrUpdate(uf);
                        hDao.mergeAndFlush(uf);
                        logger.info("STEp3");
                    } else {
                        //get desp from db
                        List status = hDao.loadObjectsList("from ResponseCodeForm rcf  where RespCode='" + valuebal[5] + "' and Bank_Associated='" + bankName + "'");


                        System.out.println(status.size());

                        for (int i = 0; i < status.size(); i++) {
                            ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
                            uf.setDesp(respCode.getResponse());
                            //withDrawalForm1.setReason(respCode.getResponse());
                            //.setStatus(ResCode);	
                        }
                        /*
                         * uf.setTransID(TransIDtransdetails); tid =
                         * String.valueOf(TransIDtransdetails);
                         * uf.setTranID(tid); uf.setTranIDStatus("FAIL");
                         * uf.setStan(stan); uf.setRescode("30");
                         *
                         * logger.info("Transaction failed");
                         * session.update(uf); session.flush();
                         */

                        uf.setRescode("30");
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("FAIL");
                        uf.setStan(stan);
                        logger.info("Transaction Failed");
                        //sessiont.saveOrUpdate(uf);
                        hDao.mergeAndFlush(uf);
                        logger.error("STEp4");
                        logger.info("Reason :" + "30");
                        logger.info("DESP :" + messageResources.getMessage("error.balance.message30"));
                        logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }
                    //ufcourse  = (UCIDForm)session.load(UCIDForm.class,subk.getSubkBankID());

                    //Select the reason????
                    System.out.println("STEP");
                    String Query = "";

                } //check mapping 
                else {
                    System.out.println("STEP9");
                    //BalTransactionForm balTransForm= new BalTransactionForm();
                    tid = String.valueOf(TransIDtransdetails);
                    uf.setTranID(tid);
                    uf.setSrcBal("");
                    uf.setRescode("25");
                    uf.setCusSRCACC("");
                    //stBalForm.setBcoReason("25");
                    //stBalForm.setBcoDesp("Details not in mapping server");
                    uf.setDesp(messageResources.getMessage("error.balance.message25"));
                    logger.info("Details not in mapping server");
                    logger.info("Reason :" + "25");
                    logger.info("DESP :" + messageResources.getMessage("error.balance.message25"));
                    logger.error("STEp5");
                    logger.info("*****************END*****************");
                    uf.setTransID(TransIDtransdetails);
                    tid = String.valueOf(TransIDtransdetails);
                    uf.setTranID(tid);
                    //uf.setTranIDStatus("Failed");


                    //	session.update(uf);
                    //session.flush();
                    return mapping.findForward("Fail");

                }//check else

            }//main if//cbs
            else if (subk.getIsoService().equalsIgnoreCase("self")) {
                logger.info("SELF");
                String MapURLSELF = mf.getSubkMapUrl();
                System.out.println("MapURLSELF" + MapURLSELF);
                String ParametersSELF = "flag=1&mobilenumber=" + custransMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String MappingXMLSELF = "";
                try {

                    MappingXMLSELF = ul.hitMappingServer(MapURLSELF, ParametersSELF);
                    logger.info("MappingXMLSELF" + MapURLSELF + ParametersSELF);

                    if (MappingXMLSELF.equalsIgnoreCase("101")) {
                        uf.setTranIDStatus("FAIL");
                        //uf.setStan(stan);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.balance.message19"));
                        //logger.info("Mapping server is done");
                        logger.info("Reason :" + "19");
                        logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        //session.saveOrUpdate(uf1);
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("Fail");
                    }
                } catch (Exception e2) {
                    // TODO: handle exception
                    logger.error("Error" + e2);


                    uf.setTranIDStatus("FAIL");
                    //uf.setStan(stan);
                    uf.setRescode("19");
                    //stBalForm.setBcoReason("25");
                    //stBalForm.setBcoDesp("Details not in mapping server");
                    uf.setDesp(messageResources.getMessage("error.balance.message19"));
                    //logger.info("Mapping server is done");
                    logger.info("Reason :" + "19");
                    logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransIDtransdetails);
                    uf1.setTranIDStatus("FAIL");
                    uf.setTranIDStatus("FAIL");
                    //uf1.setStan(stan);
                    //session.saveOrUpdate(uf1);
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("Fail");

                    //return mapping.findForward("Fail"); 
                }
                //System.out.println("Mapxml;"+MappingXMLSELF);
                logger.info("MappingXMLSELF" + MappingXMLSELF);
                //insert iso request.
                //ParametersSELF.equalsIgnoreCase(anotherString)
                flag = "1";
                String sendParse = pxml.getMapXMLParser(MappingXMLSELF.trim(), flag);
                System.out.println("sendParse" + sendParse);
                SpitString sp = new SpitString();
                String[] value = sp.seperate(sendParse);

                String check = value[0];
                //srcACC = value[0];

                if (!check.trim().equals("0")) {
                    srcACC = sv.subStringLast(value[0], 4);
                    logger.info("srcACC : " + "*********" + srcACC);
                    uf.setCusSRCACC(srcACC);
                    System.out.println("check :" + check);
                    String BalURL = mf.getSubkMapUrl();
                    //get stan
                    try {

                        stan = sDao.getStan(stanBanKID);// GetUpdateStan.getStan(session, application_name, stanBanKID);
                        logger.info("stan value : " + "*********" + stan);
                    } catch (Exception stanerr) {
                        logger.info("stan EROR : " + "*********" + stanerr);
                    }
                    //ISO Reqest
   /*                 try {
                     ps = connpro.prepareCall("{call ISORequest_Enquiry(?,?,?,?,?)}");
                     ps.setLong(1, stan);
                     ps.setString(2, value[4]);
                     ps.setLong(3, TransIDtransdetails);
                     ps.setString(4, bankName);
                     ps.setString(5, outDialUCID);
                     ps.executeUpdate();
                     } catch (Exception e3) {
                     logger.error("Error" + e3);
                     logger.info("*****************END*****************");
                     return mapping.findForward("Fail");
                     }
                     */

                    String stanvalue_req = String.valueOf(stan);
                    String rrn = new RRN_Formation().formRRN(stanvalue_req, bankName);
                    ISO_DetailsStoreDao ids = null;
                    try {
                        HashMap isoReq = new HashMap();
                        isoReq.put("TransNumber", TransIDtransdetails);
                        isoReq.put("SRCMobile", custransMobile);
                        isoReq.put("DSTMobile", "0");
                        isoReq.put("Bank_Associated", bankName);
                        isoReq.put("UCID", unique);
                        isoReq.put("ProcessingCode", "312000");
                        isoReq.put("STAN", stanvalue_req);
                        isoReq.put("Field60Reserved", "FINC");
                        isoReq.put("TransAMT", 0);
                        isoReq.put("TransTYPE", "008");
                        isoReq.put("RRN", rrn);
                        isoReq.put("MessageType", "0200");
                        isoReq.put("AIIC", "0000000004");
                        isoReq.put("CATI_Ser1", "BASXFTR");
                        isoReq.put("CATI_Ser2", "1505");
                        isoReq.put("CANL_ID", "20");
                        isoReq.put("CANL_Mobile", transBcoID);
                        isoReq.put("CCYCode", "102");
                        isoReq.put("CCYCode", "102");
                        isoReq.put("PAN", transBcoID);
                        isoReq.put("BRANCH_ID", "008");
                        logger.info("ISO request parameters inserting into DB:" + isoReq);
                        ids = new ISO_DetailsStoreDao(isoReq);
                        boolean resp = false;
                        resp = ids.insertIsoRequest();
                        logger.info("ISO_Request parametes insertion result:" + resp);
                        if (!resp) {
                            String result = "Unable to process transaction. Please try after some time.";
                            logger.info("Inserting into ISO_Request table is failed:" + result);
                            uf.setRescode("S5");
                            uf.setTranIDStatus(result);
                            return mapping.findForward("Fail");
                        }
                    } catch (Exception proerr) {
                        logger.info("Exception occured while inserting details into ISO_Request" + proerr);
                        String result = "Unable to process transaction. Please try after some time.";
                        logger.info("Inserting into ISO_Request table is failed:" + result);
                        uf.setRescode("S5");
                        uf.setTranIDStatus(result);
                        return mapping.findForward("Fail");
                    }



                    String cus = value[4];
                    String BalParameters = "flag=2&transid=" + TransIDtransdetails + "&transamt=0&transtype=005&bcoid=" + transBcoID + "&stan=" + stan + "&srcmobile=" + cus + "&dstmobile=0&acctype=1&dstacctype=0&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                    String BalXMLSELF = "";
                    try {
                        BalXMLSELF = ul.hitMappingServer(BalURL, BalParameters);
                        if (MappingXMLSELF.equalsIgnoreCase("101")) {
                            uf.setTranIDStatus("FAIL");
                            //uf.setStan(stan);
                            uf.setRescode("19");
                            //stBalForm.setBcoReason("25");
                            //stBalForm.setBcoDesp("Details not in mapping server");
                            uf.setDesp(messageResources.getMessage("error.balance.message19"));
                            //logger.info("Mapping server is done");
                            logger.info("Reason :" + "19");
                            logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                            logger.info("*****************END*****************");
                            uf1.setTransID(TransIDtransdetails);
                            uf1.setTranIDStatus("FAIL");
                            uf.setTranIDStatus("FAIL");
                            //uf1.setStan(stan);
                            //session.saveOrUpdate(uf1);
                            hDao.mergeAndFlush(uf1);
                            return mapping.findForward("Fail");
                        }
                        logger.info("BalXMLSELF" + BalURL + BalParameters);
                    } catch (Exception e4) {
                        // TODO: handle exception
                        logger.error("Error" + e4);
                        uf.setTranIDStatus("FAIL");
                        //uf.setStan(stan);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.balance.message19"));
                        //logger.info("Mapping server is done");
                        logger.info("Reason :" + "19");
                        logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        //session.saveOrUpdate(uf1);
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("Fail");
                    }

                    ParseXMLString Balpxml = new ParseXMLString();
                    //System.out.println("BalXMLSELF;"+BalXMLSELF);
                    logger.info("BalXMLSELF" + BalXMLSELF);

                    flag = "2";
                    String sendBalParse = pxml.getMapXMLParser(BalXMLSELF.trim(), flag);
                    System.out.println("sendBalParse" + sendBalParse);

                    valuebal = sp.seperate(sendBalParse);

                    logger.info("Got balance Resonse");
                    /*        try {
                     System.out.println("ISO Response");
                     ps = connpro.prepareCall("{call ISOResponse_BAL_Webservice(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
                     ps.setLong(1, TransIDtransdetails);
                     ps.setString(2, cus);
                     ps.setString(3, "0");
                     String strstan = String.valueOf(stan);
                     ps.setString(4, valuebal[2]);
                     ps.setString(5, valuebal[9]);
                     ps.setString(6, valuebal[0]);
                     ps.setString(7, valuebal[5]);
                     ps.setString(8, "0");
                     ps.setString(9, valuebal[8]);
                     ps.setString(10, valuebal[6]);
                     ps.setString(11, valuebal[4]);
                     ps.setString(12, valuebal[7]);
                     ps.setString(13, bankAssociated);
                     ps.setString(14, valuebal[3]);
                     ps.executeUpdate();
                     } catch (Exception e5) {
                     logger.error("Error" + e5);
                     logger.info("*****************END*****************");
                     uf1.setTransID(TransIDtransdetails);
                     uf1.setTranIDStatus("FAIL");
                     uf.setTranIDStatus("FAIL");
                     hDao.mergeAndFlush(uf1);
                     return mapping.findForward("Fail");
                     }
                     */

                    HashMap isoResp = new HashMap();
                    isoResp.put("TransNumber", TransIDtransdetails);
                    isoResp.put("SRCMobile", custransMobile);
                    isoResp.put("DSTMobile", 0);
                    isoResp.put("STAN", stan);
                    isoResp.put("ProcessingCode", "312000");
                    isoResp.put("Field60Reserved", valuebal[9]);
                    isoResp.put("DateTime", dateTime);
                    isoResp.put("ResponseCode", valuebal[5]);
                    isoResp.put("TransAMT", "0");
                    isoResp.put("BALANCE", valuebal[8]);
                    isoResp.put("MessageType", valuebal[6]);
                    isoResp.put("AIIC", valuebal[4]);
                    isoResp.put("Field54Reserved", valuebal[7]);
                    isoResp.put("Bank_Associated", bankName);
                    isoResp.put("previousFloat", 0);
                    isoResp.put("currentFloat", 0);
                    isoResp.put("BCOID", transBcoID);
                    isoResp.put("FloatFlag", "0");
                    logger.info("ISO response parameters inserting into DB:" + isoResp);
                    ids = new ISO_DetailsStoreDao(isoResp);
                    boolean isoRespReslt = ids.insertIsoResponse();


                    if (valuebal[5].equals("00")) {
                        //UCIDForm uf1 = new UCIDForm();
                        //uf1 = (UCIDForm)session.load(UCIDForm.class,TransIDtransdetails);
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("SUCCESS");
                        uf.setStan(stan);
                        logger.info("Transaction success");
                        //sessiont.saveOrUpdate(uf);
                        hDao.mergeAndFlush(uf);

                    } else {
                        //get desp from db
                        List status = hDao.loadObjectsList("from ResponseCodeForm rcf  where RespCode='" + valuebal[5] + "' and Bank_Associated='" + bankName + "'");


                        System.out.println(status.size());

                        for (int i = 0; i < status.size(); i++) {
                            ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
                            uf.setDesp(respCode.getResponse());
                            //withDrawalForm1.setReason(respCode.getResponse());
                            //.setStatus(ResCode);	
                        }
                        /*
                         * uf.setTransID(TransIDtransdetails); tid =
                         * String.valueOf(TransIDtransdetails);
                         * uf.setTranID(tid); uf.setTranIDStatus("FAIL");
                         * uf.setStan(stan); uf.setRescode("30");
                         * //stBalForm.setBcoDesp("Details not in mapping
                         * server");
                         * //uf.setDesp(messageResources.getMessage("error.balance.message30"));
                         * logger.info("Transaction failed");
                         * session.update(uf); session.flush();
                         */
                        uf.setRescode("30");
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("FAIL");
                        uf.setStan(stan);
                        logger.info("Transaction Failed");
                        //sessiont.saveOrUpdate(uf);
                        hDao.mergeAndFlush(uf);
                        logger.info("Reason :" + "30");
                        logger.info("DESP :" + messageResources.getMessage("error.balance.message30"));
                        logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }
                    //ufcourse  = (UCIDForm)session.load(UCIDForm.class,subk.getSubkBankID());

                    //Select the reason????
                    // System.out.println("STEP");
                    String Query = "";

                } //check mapping 
                else {
                    //System.out.println("STEP9");
                    //BalTransactionForm balTransForm= new BalTransactionForm();
                    tid = String.valueOf(TransIDtransdetails);
                    uf.setTranID(tid);
                    uf.setSrcBal("");
                    uf.setRescode("25");
                    uf.setCusSRCACC("");
                    //stBalForm.setBcoReason("25");
                    //stBalForm.setBcoDesp("Details not in mapping server");
                    uf.setDesp(messageResources.getMessage("error.balance.message25"));
                    logger.info("Details not in mapping server");
                    logger.info("Reason :" + "25");
                    logger.info("DESP :" + messageResources.getMessage("error.balance.message25"));

                    return mapping.findForward("Fail");

                }//check else


            }//copy //SELF

            //}

            if (valuebal[5] != null) {

                tid = String.valueOf(TransIDtransdetails);
                uf.setTranID(tid);
                //System.out.println(balTransForm.setTranID(tid));
                uf.setSrcBal(valuebal[8]);
                //uf.
                // uf.setBcoReason(valuebal[5]);
                // uf.setBcoDesp("EMPTY");
                logger.info("*****************END*****************");
                return mapping.findForward("Success");
            } else {
                //long 
                //long lObj2 = Long.valueOf(TransIDtransdetails);

                BalTransactionForm balTransForm = new BalTransactionForm();
                tid = String.valueOf(TransIDtransdetails);

                uf.setTranID(tid);
                uf.setSrcBal("");
                //uf.setBcoReason("19");
                uf.setRescode("19");
                uf.setCusSRCACC("");
                balTransForm.setBcoDesp(messageResources.getMessage("error.balance.message19"));
                uf.setDesp(messageResources.getMessage("error.balance.message19"));
                logger.info("No Response from Mapping server");
                logger.info("Reason :" + "19");
                logger.info("DESP :" + messageResources.getMessage("error.balance.message19"));
                logger.info("*****************END*****************");
                uf1.setTransID(TransIDtransdetails);
                uf1.setTranIDStatus("FAIL");
                uf.setTranIDStatus("FAIL");
                //uf1.setStan(stan);
                //session.saveOrUpdate(uf1);
                hDao.mergeAndFlush(uf1);
                return mapping.findForward("Fail");

            }

        } catch (Exception err) {
//            System.out.println(" Error 1 :" + err);
            logger.info("ERROR" + err.getMessage());
            logger.info("*****************END*****************");
            uf.setTransID(TransIDtransdetails);
            tid = String.valueOf(TransIDtransdetails);
            uf.setTranID(tid);
            //uf.setTranIDStatus("Failed");

            hDao.updateAndFlush(uf);
            uf1.setTransID(TransIDtransdetails);
            uf1.setTranIDStatus("FAIL");
            uf.setTranIDStatus("FAIL");
            //uf1.setStan(stan);
            // session.saveOrUpdate(uf1);
            hDao.mergeAndFlush(uf1);
            return mapping.findForward("Fail");
        } finally {

            sessionss.removeAttribute("ucid");
//            HttpSession sessionvpp = request.getSession(false);
            try {
                hDao.closeDBConnections();
                sDao.closeDBConnections();
                tDao.closeDBConnections();

            } catch (Exception e) {
                // TODO: handle exception
                logger.info("ERROR" + e);
                logger.info("*****************END*****************");
                //System.out.println(e);
            }
        }//finally



    }
}
