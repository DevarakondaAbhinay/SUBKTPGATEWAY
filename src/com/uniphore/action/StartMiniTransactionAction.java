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
import java.util.StringTokenizer;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import com.uniphore.forms.BalTransactionForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.StartMiniTransactionForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.UCIDForm;
//import com.uniphore.forms.RegistrationForm;
//import com.uniphore.forms.Response;

import java.util.List;

import com.uniphore.common.ParseXMLString;
import com.uniphore.common.SpitString;
import com.uniphore.common.SplitMINI;
import com.uniphore.common.SubStringValue;
import com.uniphore.common.UrlHit;
import java.util.HashMap;
import java.util.ResourceBundle;

/**
 *
 * @author Thaneswaran KC
 *
 */
public class StartMiniTransactionAction extends Action {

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

        //BcoAuth bcoAuth=null;
        //BcoAuth bcoAuth1=null;
        //FormEntity fe=new FormEntity();
        String bankName = null;
        String custransMobile = null;
        long TransIDtransdetails = 0;
        long transBcoID = 0;
        long stan = 0;
        logger = log.getLogger(StartMiniTransactionAction.class);
        SimpleDateFormat formatter;
        java.util.Date today = new java.util.Date();
        formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        //
        MessageResources messageResources = getResources(request);
        HttpSession sessionss = request.getSession(true);

        System.out.println("Enter Start Transation");
        String outDialUCID = (String) sessionss.getAttribute("ucid");
        String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
        //System.out.println(unique);
        String[] valuebal = null;
        String bankAssociated = null;
        String srcACC = null;
        String dateTime = unique;
        String MMDDhhmmss = dateTime.substring(4, 14);
        String MMDD = MMDDhhmmss.substring(0, 4);
        String hhmmss = MMDDhhmmss.substring(4, 10);
        //logger.info("Input Receieved to WEB Service for Mini Statement");
        //System.out.println(" MMDDhhmmss :"+MMDDhhmmss);
        //System.out.println(" MMDD :"+MMDD);
        //System.out.println(" hhmmss :"+hhmmss);
        //	bcoAuth=new BcoAuth(application_name);
        //Connection conn=bcoAuth.conn;
        //logger.info(" conn Success ::"+bcoAuth.conn);
        //	bcoAuth1=new BcoAuth(application_name);
        //	Connection conn2=bcoAuth1.conn;
        //System.out.println(" session ::"+bcoAuth.session);
        //Session session = bcoAuth.getSession(application_name);
        //	Session session1 = bcoAuth.getSession(application_name);
        //Session sessiont =null;
        //Session sessionstan =null ; 
        StartMiniTransactionForm stMiniForm = null;
        UCIDForm uf = (UCIDForm) form;
        //BCOLoginForm course = new BCOLoginForm();
        //stBalForm = (StartBalTransactionForm) form;
        //long ucid = uf.getUcid();
        long ucid = Long.valueOf(outDialUCID);
        uf.setUcid(ucid);
        System.out.println("ucid :  " + ucid);
        String stanBanKID = null;
        String TransStatus = null;
        //course  = (BCOLoginForm)session.load(BCOLoginForm.class,id);
        SubStringValue sv = new SubStringValue();
        stMiniForm = new StartMiniTransactionForm();
        //produce

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();

        //Context initCtx = new InitialContext();
        //Context envCtx = (Context) initCtx.lookup("java:comp/env");
        //DataSource ds = (DataSource)envCtx.lookup("jdbc/SUBKDB");
        //System.out.println("DS :  "+ds);
        //System.out.println("DS123 : "+ds.toString());
        // connpro= ds.getConnection();

        java.sql.ResultSet rs = null;
        java.sql.CallableStatement ps = null;
        logger.info("uf.getUcid()" + uf.getUcid());
        ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();


        TransactionDao tDao = new TransactionDao();
        try {


            UCIDForm ufcourse = new UCIDForm();
            try {
                List studentResult = hDao.loadObjectsList("from UCIDForm uf where UCID=" + ucid + "");
                System.out.println(studentResult.size() + "" + studentResult.get(0));

                for (int i = 0; i < studentResult.size(); i++) {
                    UCIDForm OB = (UCIDForm) studentResult.get(i);
                    bankName = OB.getBank();
                    custransMobile = OB.getCusMobile();
                    transBcoID = OB.getBcoID();
                    TransIDtransdetails = OB.getTransID();
                    TransStatus = OB.getTranIDStatus();
// 	      		System.out.println("bank List"+OB.getBank());
//	 	       	System.out.println(OB.getCusMobile());
//	 	       	System.out.println(OB.getTransID());
//	 	       	System.out.println(OB.getUcid());
                    logger.info("Retrieved record for MIni from trans Details");

                }//for
            } catch (Exception eucid) {
                // TODO: handle exception
                logger.error(" Error 1 :" + eucid);
                return mapping.findForward("Fail");
            }

            //ufcourse=(UCIDForm)session.load(UCIDForm.class,uf.getUcid());
            //System.out.println(" bank :"+ufcourse.getBank() );
            SubkConfForm subk = new SubkConfForm();
            try {
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, bankName);
                stanBanKID = subk.getSubkBankID();
            } catch (Exception ebank) {
                // TODO: handle exception
                logger.error(" Error 1 :" + ebank);
                return mapping.findForward("Fail");
            }
            //subk  = (SubkConfForm)session.load(SubkConfForm.class,"002");
            System.out.println(" getSubkCusID :" + subk.getSubkCusID());
            System.out.println(" getSubkAcc :" + subk.getSubkAcc());
            System.out.println(" getSubkBankID :" + subk.getSubkBankID());
            stanBanKID = subk.getSubkBankID();
            //select maapind server url;

            MappingForm mf = new MappingForm();
            try {
                mf = (MappingForm) hDao.loadObject(MappingForm.class, subk.getSubkBankID());
            } catch (Exception eid) {
                // TODO: handle exception
                logger.error(" Error 1 :" + eid);
                return mapping.findForward("Fail");
            }
            //balance Funcation
            //hit mapping Server

            //check iso or not

            //sessionsta = bcoAuth.getSession(application_name);
            UrlHit ul = new UrlHit();
            ParseXMLString pxml = new ParseXMLString();
            String flag = "0";
            /*
             String MapURL=mf.getSubkMapUrl();
             String Parameters="flag=1&mobilenumber="+custransMobile+"&acctype=1&bid="+subk.getSubkBankID()+"";
             String MappingXML = ul.hitMappingServer(MapURL, Parameters);
	    			
             String MiniParameters ="flag=6&acc="+value[0]+"&stn="+stan+"&MMDDhhmmss="+MMDDhhmmss+"&hhmmss="+hhmmss+"&MMDD="+MMDD+"&rrn="+MMDD+stan+"&DAcc="+value[0]+"&mob="+value[4]+"&cusid="+value[3]+"&ser1=BASXBAL&bid="+subk.getSubkBankID()+"";
             String MiniXMLSELF ="";
             */

            //String MiniParameters ="flag=6&acc="+value[0]+"&stn="+stan+"&MMDDhhmmss="+MMDDhhmmss+"&hhmmss="+hhmmss+"&MMDD="+MMDD+"&rrn="+MMDD+stan+"&DAcc="+value[0]+"&mob="+value[4]+"&cusid="+value[3]+"&ser1=BASXBAL&bid="+subk.getSubkBankID()+"";
            if (subk.getIsoService().equalsIgnoreCase("CBS")) {
                logger.info("CBS");
                String MapURLCBS = mf.getSubkMapUrl();
                System.out.println("MapURLSELF" + MapURLCBS);
                String ParametersCBS = "flag=1&mobilenumber=" + custransMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "";
                String MappingXMLCBS = "";
                try {

                    MappingXMLCBS = ul.hitMappingServer(MapURLCBS, ParametersCBS);
                    logger.info("MappingXMLCBS" + MapURLCBS + ParametersCBS);

                    if (MappingXMLCBS.equalsIgnoreCase("101")) {
                        uf.setTranIDStatus("FAIL");
                        //uf.setStan(stan);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.mini.message19"));
                        logger.info("Mapping server is done");
                        logger.info("Reason :" + "19");
                        logger.info("DESP :" + messageResources.getMessage("error.mini.message19"));
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        // session.saveOrUpdate(uf1);
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("Fail");
                    }

                } catch (Exception ehit1) {
                    // TODO: handle exception
                    logger.error(" Error  :" + ehit1);
                    uf.setTranIDStatus("FAIL");
                    //uf.setStan(stan);
                    uf.setRescode("19");
                    //stBalForm.setBcoReason("25");
                    //stBalForm.setBcoDesp("Details not in mapping server");
                    uf.setDesp(messageResources.getMessage("error.mini.message19"));
                    logger.info("Mapping server is done");
                    logger.info("Reason :" + "19");
                    logger.info("DESP :" + messageResources.getMessage("error.mini.message19"));
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransIDtransdetails);
                    uf1.setTranIDStatus("FAIL");
                    uf.setTranIDStatus("FAIL");
                    //uf1.setStan(stan);
                    hDao.mergeAndFlush(uf1);
                    // session.saveOrUpdate(uf1);
                    return mapping.findForward("Fail");

                }
                //System.out.println("Mapxml;"+MappingXMLSELF);
                logger.info("MappingXMLCBS" + MappingXMLCBS);
                //insert iso request.
                //ParametersSELF.equalsIgnoreCase(anotherString)
                flag = "1";
                String sendParse = pxml.getMapXMLParser(MappingXMLCBS.trim(), flag);
                //System.out.println("sendParse"+sendParse);
                SpitString sp = new SpitString();
                String[] value = sp.seperate(sendParse);
//                    System.out.println("value"+value);
//                    System.out.println("value 0"+value[0]);//accno
//                    System.out.println("value 1"+value[1]);//cuserID
//                    System.out.println("value 2"+value[2]);//nuid
//                    System.out.println("value 3"+value[3]);//Bank Custer ID
//                    System.out.println("value 4"+value[4]);//customer Mobi No
//                    System.out.println("value 5"+value[5]);//customer Name
//                    System.out.println("value 6"+value[6]);//cus address
                //System.out.println("value 6"+value[6]);
                //System.out.println("value 7"+value[7]);
                logger.info("Not Response for CUS from Mapping server");
                String check = value[0];

                srcACC = value[0];
                //srcACC = sv.subStringLast(value[0], 4);
                //logger.info("srcACC : "+"*********"+srcACC);
                if (!check.equals("0")) {
                    srcACC = sv.subStringLast(value[0], 4);
                    logger.info("srcACC : " + "*********" + srcACC);
                    uf.setCusSRCACC(srcACC);
                    System.out.println("check : " + check);
                    String MiniURL = mf.getSubkMapUrl();
                    //get stan
                    //  STANForm st = new STANForm();
//                    List stanResult = session.createQuery("from STANForm st where Bank_ID="+stanBanKID+"").list();
//                    for(int i=0;i<stanResult.size();i++){
//                    	STANForm stOB=(STANForm)stanResult.get(i);
//    	 	      		int staID = stOB.getStanvalue();
//    	 	      	 System.out.println("staID"+staID);
//                    }
                    // STANForm stcourse = new STANForm();
                    // STANForm st = new STANForm();
                    try {
                        /* stcourse = (STANForm)session.load(STANForm.class,stanBanKID);
                         stan=stcourse.getStanvalue();
                         // System.out.println("stan"+stan);
                         long addstan = stan+1;
                         // System.out.println("addstan"+addstan);
                   
                         stcourse.setStanBankID(stanBanKID);
                         stcourse.setStanvalue(addstan);
                    
                         // Transaction transaction;
                         // transaction = session.beginTransaction();
                         //transaction.begin();
                         session.saveOrUpdate(stcourse);
                         //  stcourse.setStanvalue(addstan);
                         session.flush();*/
                        stan = sDao.getStan(stanBanKID);//	GetUpdateStan.getStan(session,application_name,stanBanKID);
                        logger.info("stan value : " + "*********" + stan);
                    } catch (Exception ebid2) {
                        // TODO: handle exception
                        logger.error(" Error  :" + ebid2);
                        logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }
                    /*      try {
                     ps = connpro.prepareCall("{call ISORequest_MiniStatement(?,?,?,?,?)}");
                     ps.setLong(1, stan);
                     ps.setString(2, value[4]);
                     ps.setLong(3, TransIDtransdetails);
                     // ps.setString(4, stanBanKID);
                     ps.setString(4, bankName);
                     ps.setString(5, outDialUCID);
                     ps.executeUpdate();
                     } catch (Exception eisores1) {
                     logger.error(" Error  :" + eisores1);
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
                        isoReq.put("SRCMobile", value[4]);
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



////http://localhost:8080/SubK_DEMO/subk.jsp?flag=6&transid=10000010811&transamt=0&transtype=008&bcoid=99999957&stan=208210&srcmobile=9999999908&dstmobile=0&acctype=1&dstacctype=0&bid=002&username=administrator&password=uniphore&authkey=Kvifnzo
                    System.out.println("stan :" + stan);
                    String cus = value[4];
                    //String MiniParameters ="flag=6&transid="+TransIDtransdetails+"&transamt=0&transtype=008&bcoid="+transBcoID+"&stan="+stan+"&srcmobile="+cus+"&dstmobile=0&acctype=1&dstacctype=0&bid="+subk.getSubkBankID()+"&username=administrator&password=uniphore&authkey=Kvifnzo";
                    String MiniParameters = "flag=6&acc=" + value[0] + "&stn=" + stan + "&MMDDhhmmss=" + MMDDhhmmss + "&hhmmss=" + hhmmss + "&MMDD=" + MMDD + "&rrn=" + MMDD + stan + "&DAcc=" + value[0] + "&mob=" + value[4] + "&cusid=" + value[3] + "&ser1=BASXBAL&bid=" + subk.getSubkBankID() + "&tid=" + TransIDtransdetails + "&username="+username+"&password="+password+"&authkey="+authKey;

                    String year = new SimpleDateFormat("yyyy").format(new java.util.Date());
                    MiniParameters = MiniParameters + "&yyyy=" + year + "&bcoid=" + transBcoID;

                    String MiniXMLCBS = "";
                    try {
                        MiniXMLCBS = ul.hitMappingServer(MiniURL, MiniParameters);
                        if (MappingXMLCBS.equalsIgnoreCase("101")) {
                            uf.setTranIDStatus("FAIL");
                            //uf.setStan(stan);
                            uf.setRescode("19");
                            //stBalForm.setBcoReason("25");
                            //stBalForm.setBcoDesp("Details not in mapping server");
                            uf.setDesp(messageResources.getMessage("error.mini.message19"));
                            logger.info("Mapping server is done");
                            logger.info("Reason :" + "19");
                            logger.info("DESP :" + messageResources.getMessage("error.mini.message19"));
                            logger.info("*****************END*****************");
                            uf1.setTransID(TransIDtransdetails);
                            uf1.setTranIDStatus("FAIL");
                            uf.setTranIDStatus("FAIL");
                            //uf1.setStan(stan);
                            // session.saveOrUpdate(uf1);
                            hDao.mergeAndFlush(uf1);
                            return mapping.findForward("Fail");
                        }
                        uf.setTranIDStatus("FAIL");
                        //uf.setStan(stan);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.mini.message19"));
                        logger.info("Mapping server is done");
                        logger.info("*****************END*****************");
                    } catch (Exception ehit3) {
                        // TODO: handle exception
                        logger.error(" Error  :" + ehit3);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.mini.message19"));
                        logger.info("Mapping server is done");
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        //session.saveOrUpdate(uf1);
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("Fail");
                    }
                    logger.info("MiniXMLCBS" + MiniXMLCBS);
                    ParseXMLString Minipxml = new ParseXMLString();
                    //System.out.println("BalXMLSELF;"+MiniXMLSELF);


                    flag = "2";
                    String sendBalParse = pxml.getMapXMLParser(MiniXMLCBS.trim(), flag);
                    logger.info("sendBalParse" + sendBalParse);

                    valuebal = sp.seperate(sendBalParse);
                    int a = valuebal.length;
                    System.out.println("aaaaaaaaaaa" + a);
//                    System.out.println("valuebal 0"+valuebal[0]);
//                    System.out.println("valuebal 1"+valuebal[1]);
//                    System.out.println("valuebal 2"+valuebal[2]);
//                    System.out.println("valuebal 3"+valuebal[3]);
//                    System.out.println("valuebal 4"+valuebal[4]);
//                    System.out.println("valuebal 5"+valuebal[5]);//res
//                    System.out.println("valuebal 6"+valuebal[6]);
//                    System.out.println("valuebal 7"+valuebal[7]);//
                    System.out.println("valuebal 8" + valuebal[8]);//bal
                    System.out.println("valuebal 9" + valuebal[9]);
                    logger.info("MINI" + valuebal[8]);
                    String sMessage = valuebal[8];
                    StringTokenizer stBal = new StringTokenizer(sMessage, "&");
                    int tokenCount = stBal.countTokens();
                    String[] array = new String[tokenCount];

                    for (int i = 0; i < tokenCount; i++) {
                        array[i] = stBal.nextToken();
                        System.out.println("String balance" + array[0]);
                    }
                    logger.info("Got Response from mapping server for MINI");

                    /* try {
                     ps = connpro.prepareCall("{call ISOResponse_Mini_Webservice(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
                     ps.setLong(1, TransIDtransdetails);
                     ps.setString(2, cus);
                     ps.setString(3, "0");
                     String strstan = String.valueOf(stan);
                     ps.setString(4, valuebal[2]);
                     ps.setString(5, valuebal[9]);
                     ps.setString(6, valuebal[0]);
                     ps.setString(7, valuebal[5]);
                     ps.setString(8, "0");
                     ps.setString(9, array[0]);
                     ps.setString(10, valuebal[6]);
                     ps.setString(11, valuebal[4]);
                     ps.setString(12, valuebal[7]);
                     ps.setString(13, bankAssociated);
                     ps.setString(14, valuebal[3]);
                     ps.setString(15, valuebal[8]);
                     ps.executeUpdate();
                     } catch (Exception eisoResp2) {
                     logger.error(" Error  :" + eisoResp2);
                     logger.info("*****************END*****************");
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

                    System.out.println("valuebal[5] *********" + valuebal[5]);
                    if (valuebal[5].equals("00")) {
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("SUCCESS");
                        logger.info(" Transaction success");
                        uf.setStan(stan);

                        //session.save(ufcourse);
                        //sessiont.update(uf);
                        hDao.mergeAndFlush(uf);
                        //sessiont.saveOrUpdate(uf);

                    } else {

                        //get desp from db

                        // List status = sessiont.createQuery("from ResponseCodeForm rcf  where RespCode='"+valuebal[5]+"' and Bank_Associated='"+bankName+"'").list();
                        List status = hDao.loadObjectsList("from ResponseCodeForm rcf  where RespCode='" + valuebal[5] + "' and Bank_Associated='" + bankName + "'");
                        System.out.println(status.size());

                        for (int i = 0; i < status.size(); i++) {
                            ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
                            uf.setDesp(respCode.getResponse());
                            //withDrawalForm1.setReason(respCode.getResponse());
                            //.setStatus(ResCode);	
                        }
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("Fail");
                        uf.setRescode("30");
                        //uf.setDesp(messageResources.getMessage("error.mini.message30"));
                        logger.info(" Transaction Fail");
                        logger.info("Reason :" + "30");
                        logger.info("DESP :" + messageResources.getMessage("error.mini.message30"));
                        uf.setStan(stan);

                        //session.save(ufcourse);
                        //sessiont.update(uf);
                        hDao.mergeAndFlush(uf);
                        //sessiont.saveOrUpdate(uf);
                        logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }
                    //ufcourse  = (UCIDForm)session.load(UCIDForm.class,subk.getSubkBankID());

                    //Select the reason????

                    String Query = "";

                } else {
                    String tid = String.valueOf(TransIDtransdetails);
                    uf.setTranID(tid);
                    uf.setSrcBal("");
                    uf.setRescode("25");
                    uf.setCusSRCACC("");
                    uf.setDesp(messageResources.getMessage("error.mini.message25"));
                    logger.info("Details not in mapping server");
                    logger.info("Reason :" + "25");
                    logger.info("DESP :" + messageResources.getMessage("error.mini.message25"));
                    return mapping.findForward("Fail");

                }

            }// if //paste
            else if (subk.getIsoService().equalsIgnoreCase("self")) {
                logger.info("self");
                String MapURLSELF = mf.getSubkMapUrl();
                System.out.println("MapURLSELF" + MapURLSELF);
                String ParametersSELF = "flag=1&mobilenumber=" + custransMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "";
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
                        uf.setDesp(messageResources.getMessage("error.mini.message19"));
                        logger.info("Mapping server is done");
                        logger.info("Reason :" + "19");
                        logger.info("DESP :" + messageResources.getMessage("error.mini.message19"));
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        hDao.saveOrUpdateObject(uf1);
                        return mapping.findForward("Fail");
                    }

                } catch (Exception ehit1) {
                    // TODO: handle exception
                    logger.error(" Error  :" + ehit1);
                    uf.setTranIDStatus("FAIL");
                    //uf.setStan(stan);
                    uf.setRescode("19");
                    //stBalForm.setBcoReason("25");
                    //stBalForm.setBcoDesp("Details not in mapping server");
                    uf.setDesp(messageResources.getMessage("error.mini.message19"));
                    logger.info("Mapping server is done");
                    logger.info("Reason :" + "19");
                    logger.info("DESP :" + messageResources.getMessage("error.mini.message19"));
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransIDtransdetails);
                    uf1.setTranIDStatus("FAIL");
                    uf.setTranIDStatus("FAIL");
                    //uf1.setStan(stan);
                    hDao.saveOrUpdateObject(uf1);
                    return mapping.findForward("Fail");

                }
                //System.out.println("Mapxml;"+MappingXMLSELF);
                logger.info("MappingXMLSELF" + MappingXMLSELF);
                //insert iso request.
                //ParametersSELF.equalsIgnoreCase(anotherString)
                flag = "1";
                String sendParse = pxml.getMapXMLParser(MappingXMLSELF.trim(), flag);
                //System.out.println("sendParse"+sendParse);
                SpitString sp = new SpitString();
                String[] value = sp.seperate(sendParse);
//                    System.out.println("value"+value);
//                    System.out.println("value 0"+value[0]);//accno
//                    System.out.println("value 1"+value[1]);//cuserID
//                    System.out.println("value 2"+value[2]);//nuid
//                    System.out.println("value 3"+value[3]);//Bank Custer ID
//                    System.out.println("value 4"+value[4]);//customer Mobi No
//                    System.out.println("value 5"+value[5]);//customer Name
//                    System.out.println("value 6"+value[6]);//cus address
                //System.out.println("value 6"+value[6]);
                //System.out.println("value 7"+value[7]);
                logger.info("Not Response for CUS from Mapping server");
                String check = value[0];

                srcACC = value[0];
                //srcACC = sv.subStringLast(value[0], 4);
                //logger.info("srcACC : "+"*********"+srcACC);
                if (!check.equals("0")) {
                    srcACC = sv.subStringLast(value[0], 4);
                    logger.info("srcACC : " + "*********" + srcACC);
                    uf.setCusSRCACC(srcACC);
                    System.out.println("check : " + check);
                    String MiniURL = mf.getSubkMapUrl();
                    //get stan
                    //  STANForm st = new STANForm();
//                    List stanResult = session.createQuery("from STANForm st where Bank_ID="+stanBanKID+"").list();
//                    for(int i=0;i<stanResult.size();i++){
//                    	STANForm stOB=(STANForm)stanResult.get(i);
//    	 	      		int staID = stOB.getStanvalue();
//    	 	      	 System.out.println("staID"+staID);
//                    }
                    // STANForm stcourse = new STANForm();
                    // STANForm st = new STANForm();
                    try {
                        /* stcourse = (STANForm)session.load(STANForm.class,stanBanKID);
                         stan=stcourse.getStanvalue();
                         // System.out.println("stan"+stan);
                         long addstan = stan+1;
                         // System.out.println("addstan"+addstan);
                   
                         stcourse.setStanBankID(stanBanKID);
                         stcourse.setStanvalue(addstan);
                    
                         // Transaction transaction;
                         // transaction = session.beginTransaction();
                         //transaction.begin();
                         session.saveOrUpdate(stcourse);
                         //  stcourse.setStanvalue(addstan);
                         session.flush();*/

                        stan = sDao.getStan(stanBanKID);//	GetUpdateStan.getStan(session,application_name,stanBanKID);
                        logger.info("stan value : " + "*********" + stan);
                    } catch (Exception ebid2) {
                        // TODO: handle exception
                        logger.error(" Error  :" + ebid2);
                        logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }


                    /*           try {
                     ps = connpro.prepareCall("{call ISORequest_MiniStatement(?,?,?,?,?)}");
                     ps.setLong(1, stan);
                     ps.setString(2, value[4]);
                     ps.setLong(3, TransIDtransdetails);
                     ps.setString(4, bankName);
                     ps.setString(5, outDialUCID);
                     ps.executeUpdate();
                     } catch (Exception eisores1) {
                     logger.error(" Error  :" + eisores1);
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
                        isoReq.put("SRCMobile", value[4]);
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



////http://localhost:8080/SubK_DEMO/subk.jsp?flag=6&transid=10000010811&transamt=0&transtype=008&bcoid=99999957&stan=208210&srcmobile=9999999908&dstmobile=0&acctype=1&dstacctype=0&bid=002&username=administrator&password=uniphore&authkey=Kvifnzo
                    System.out.println("stan :" + stan);
                    String cus = value[4];
                    String MiniParameters = "flag=6&transid=" + TransIDtransdetails + "&transamt=0&transtype=008&bcoid=" + transBcoID + "&stan=" + stan + "&srcmobile=" + cus + "&dstmobile=0&acctype=1&dstacctype=0&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                    String MiniXMLSELF = "";
                    try {
                        MiniXMLSELF = ul.hitMappingServer(MiniURL, MiniParameters);
                        if (MappingXMLSELF.equalsIgnoreCase("101")) {
                            uf.setTranIDStatus("FAIL");
                            //uf.setStan(stan);
                            uf.setRescode("19");
                            //stBalForm.setBcoReason("25");
                            //stBalForm.setBcoDesp("Details not in mapping server");
                            uf.setDesp(messageResources.getMessage("error.mini.message19"));
                            logger.info("Mapping server is done");
                            logger.info("Reason :" + "19");
                            logger.info("DESP :" + messageResources.getMessage("error.mini.message19"));
                            logger.info("*****************END*****************");
                            uf1.setTransID(TransIDtransdetails);
                            uf1.setTranIDStatus("FAIL");
                            uf.setTranIDStatus("FAIL");
                            //uf1.setStan(stan);
                            hDao.saveOrUpdateObject(uf1);
                            return mapping.findForward("Fail");
                        }
                        uf.setTranIDStatus("FAIL");
                        //uf.setStan(stan);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.mini.message19"));
                        logger.info("Mapping server is done");
                        logger.info("*****************END*****************");
                    } catch (Exception ehit3) {
                        // TODO: handle exception
                        logger.error(" Error  :" + ehit3);
                        uf.setRescode("19");
                        //stBalForm.setBcoReason("25");
                        //stBalForm.setBcoDesp("Details not in mapping server");
                        uf.setDesp(messageResources.getMessage("error.mini.message19"));
                        logger.info("Mapping server is done");
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransIDtransdetails);
                        uf1.setTranIDStatus("FAIL");
                        uf.setTranIDStatus("FAIL");
                        //uf1.setStan(stan);
                        hDao.saveOrUpdateObject(uf1);
                        return mapping.findForward("Fail");
                    }
                    logger.info("MiniXMLSELF" + MiniXMLSELF);
                    ParseXMLString Minipxml = new ParseXMLString();
                    //System.out.println("BalXMLSELF;"+MiniXMLSELF);


                    flag = "2";
                    String sendBalParse = pxml.getMapXMLParser(MiniXMLSELF.trim(), flag);
                    logger.info("sendBalParse" + sendBalParse);

                    valuebal = sp.seperate(sendBalParse);
                    int a = valuebal.length;
                    System.out.println("aaaaaaaaaaa" + a);
//                    System.out.println("valuebal 0"+valuebal[0]);
//                    System.out.println("valuebal 1"+valuebal[1]);
//                    System.out.println("valuebal 2"+valuebal[2]);
//                    System.out.println("valuebal 3"+valuebal[3]);
//                    System.out.println("valuebal 4"+valuebal[4]);
//                    System.out.println("valuebal 5"+valuebal[5]);//res
//                    System.out.println("valuebal 6"+valuebal[6]);
//                    System.out.println("valuebal 7"+valuebal[7]);//
                    System.out.println("valuebal 8" + valuebal[8]);//bal
                    System.out.println("valuebal 9" + valuebal[9]);
                    logger.info("MINI" + valuebal[8]);
                    logger.info("MINI CHENNA ********" + valuebal[5]);
                    String sMessage = valuebal[8];
                    StringTokenizer stBal = new StringTokenizer(sMessage, "&");
                    int tokenCount = stBal.countTokens();
                    String[] array = new String[tokenCount];

                    for (int i = 0; i < tokenCount; i++) {
                        array[i] = stBal.nextToken();
                        System.out.println("String balance" + array[0]);
                    }
                    logger.info("Got Response from mapping server for MINI");
                    /*           try {
                     ps = connpro.prepareCall("{call ISOResponse_Mini_Webservice(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
                     ps.setLong(1, TransIDtransdetails);
                     ps.setString(2, cus);
                     ps.setString(3, "0");
                     String strstan = String.valueOf(stan);
                     ps.setString(4, valuebal[2]);
                     ps.setString(5, valuebal[9]);
                     ps.setString(6, valuebal[0]);
                     ps.setString(7, valuebal[5]);
                     ps.setString(8, "0");
                     ps.setString(9, array[0]);
                     ps.setString(10, valuebal[6]);
                     ps.setString(11, valuebal[4]);
                     ps.setString(12, valuebal[7]);
                     ps.setString(13, bankAssociated);
                     ps.setString(14, valuebal[3]);
                     ps.setString(15, valuebal[8]);
                     ps.executeUpdate();
                     } catch (Exception eisoResp2) {
                     logger.error(" Error  :" + eisoResp2);
                     logger.info("*****************END*****************");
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
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("SUCCESS");
                        logger.info(" Transaction success");
                        uf.setStan(stan);

                        //session.save(ufcourse);
                        //sessiont.update(uf);
                        //sessiont.saveOrUpdate(uf);
                        hDao.mergeAndFlush(uf);
                    } else {

                        //get desp from db

                        // List status = sessiont.createQuery("from ResponseCodeForm rcf  where RespCode='"+valuebal[5]+"' and Bank_Associated='"+bankName+"'").list();
                        List status = hDao.loadObjectsList("from ResponseCodeForm rcf  where RespCode='" + valuebal[5] + "' and Bank_Associated='" + bankName + "'");

                        System.out.println(status.size());

                        for (int i = 0; i < status.size(); i++) {
                            ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
                            uf.setDesp(respCode.getResponse());
                            //withDrawalForm1.setReason(respCode.getResponse());
                            //.setStatus(ResCode);	
                        }
                        uf.setTransID(TransIDtransdetails);
                        uf.setTranIDStatus("Fail");
                        uf.setRescode("30");
                        //uf.setDesp(messageResources.getMessage("error.mini.message30"));
                        logger.info(" Transaction Fail");
                        logger.info("Reason :" + "30");
                        logger.info("DESP :" + messageResources.getMessage("error.mini.message30"));
                        uf.setStan(stan);

                        //session.save(ufcourse);
                        //sessiont.update(uf);
                        hDao.mergeAndFlush(uf);
                        //sessiont.saveOrUpdate(uf);
                        logger.info("*****************END*****************");
                        return mapping.findForward("Fail");
                    }
                    //ufcourse  = (UCIDForm)session.load(UCIDForm.class,subk.getSubkBankID());

                    //Select the reason????

                    String Query = "";

                } else {
                    String tid = String.valueOf(TransIDtransdetails);
                    uf.setTranID(tid);
                    uf.setSrcBal("");
                    uf.setRescode("25");
                    uf.setCusSRCACC("");
                    uf.setDesp(messageResources.getMessage("error.mini.message25"));
                    logger.info("Details not in mapping server");
                    logger.info("Reason :" + "25");
                    logger.info("DESP :" + messageResources.getMessage("error.mini.message25"));
                    return mapping.findForward("Fail");

                }//check else

            }//else if // copy

            //}
            BalTransactionForm balTransForm = new BalTransactionForm();
            if (valuebal[5] != null) {


                String tid = String.valueOf(TransIDtransdetails);
                uf.setTranID(tid);
                //System.out.println(balTransForm.setTranID(tid));
                //Add  "|" 
                SplitMINI sm = new SplitMINI();
                String miniS = sm.seperateMini(valuebal[8]);
                logger.info(" miniS" + miniS);
                uf.setSrcBal(miniS);
                // seperate the MINI for ||||| 



                logger.info("*****************END*****************");
                return mapping.findForward("Success");
            } else {
                //long 
                //long lObj2 = Long.valueOf(TransIDtransdetails);
                System.out.println("STEP 9");
                String tid = String.valueOf(TransIDtransdetails);

                uf.setTranID(tid);
                uf.setSrcBal("");
                uf.setCusSRCACC("");
                uf.setRescode("19");
                uf.setDesp(messageResources.getMessage("error.mini.message19"));
                logger.info(" No Response from Mapping server");
                logger.info("Reason :" + "19");
                logger.info("DESP :" + messageResources.getMessage("error.mini.message19"));
                logger.info("*****************END*****************");
                uf1.setTransID(TransIDtransdetails);
                uf1.setTranIDStatus("FAIL");
                uf.setTranIDStatus("FAIL");
                //uf1.setStan(stan);
                hDao.saveOrUpdateObject(uf1);
                return mapping.findForward("Fail");

            }//copy

        } catch (Exception err) {
            logger.error(" Error 1 :" + err);
            logger.info("*****************END*****************");
            return mapping.findForward("Fail");
        } finally {
            sessionss.removeAttribute("ucid");
            HttpSession sessionvpp = request.getSession(false);
            // bcoAuth.releaseHibernateSession(session);
            //bcoAuth.releaseConnection(conn);
            //session.close();
//				try
//	            {
//	              if (session != null) {
//	                if (session.isOpen()) {
//	                   // session.flush();
//	                  java.sql.Connection conn1 = session.close();
//	                  if (conn1 != null)
//	                   conn1 =null;
//	                }
//	                session = null;
//	              }
//	            }
//	              catch (Exception e) {
//	                // TODO: handle exception
//	                  System.out.println(e);
//	            }
            try {
                hDao.closeDBConnections();
                sDao.closeDBConnections();
                tDao.closeDBConnections();
                try {
                    super.finalize();
                } catch (Throwable e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            } catch (Exception e) {
                // TODO: handle exception
                logger.info("ERROR" + e);
                logger.info("*****************END*****************");
                //System.out.println(e);
            }
        }//finally 



    }
}
