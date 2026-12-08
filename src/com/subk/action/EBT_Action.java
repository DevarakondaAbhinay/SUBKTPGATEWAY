/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.EBTDao;
import com.subk.dao.HibernateDAO;
import com.subk.dao.ISODao;
import com.subk.util.KBL_AutoReversal_Transaction;
import com.subk.util.Constants;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.util.FingerPrint;
import com.subk.validator.EbtValidator;
import com.uniphore.base64Coder.Base64Coder;
import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.common.SubStringValue;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.ErrorUCIDFormTrans;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.forms.WithDrawalForm;
import com.uniphore.log.Log;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.io.StringReader;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/**
 *
 * @author Ramakrishna-IT
 */
public class EBT_Action extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String SUCCESS = "response";
    Log log = new Log();
    Logger logger = null;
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
            HttpServletRequest request, HttpServletResponse response) {


        DataSource ds_biometic;
        String customer_name;



        String serviceProvider = null;
        SimpleDateFormat formatter;
        SimpleDateFormat formatter1;

        int transAmtI;
        float currentFloat = 0, allowFloat = 0, depAmount = 0;
        float depositAmount = 0;

        SimpleDateFormat formatter2;

        String authType = null;
        String bcoMobile = null;
        String bcoPin = null;
        String channel = null;
        String destinationCusMobile = null;
        String isDummy = null;
        String serviceType = null;
        final String ebt_ServiceType = Constants.EBT_Type;

        String SRCMobile = null;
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
        SubStringValue ssv = new SubStringValue();

        WithDrawalForm withDrawalForm1 = (WithDrawalForm) form;
        request.setAttribute("WithDrawalForm", withDrawalForm1);
        MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
        Customer_LimitAmtForm claf = new Customer_LimitAmtForm();

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        ISO_DetailsStoreDao ids = null;
//        EBTDao eDao = new EBTDao();
        ISODao iDao = new ISODao();
        BCOProfileDao bpDao = new BCOProfileDao();
        TransactionDao tDao = new TransactionDao();

        try {
            logger = log.getLogger(EBT_Action.class);
            logger.info("--------------- EBT Action ----------");
            java.util.Date today = new java.util.Date();
            formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            formatter2 = new SimpleDateFormat("MM/dd/yyyy");

            bcoMobile = withDrawalForm1.getBcoMobile();
            bcoPin = withDrawalForm1.getBcoPin();
            channel = withDrawalForm1.getChannel();
            destinationCusMobile = withDrawalForm1.getDstCUSMob();
            serviceType = withDrawalForm1.getServiceType();
            SRCMobile = withDrawalForm1.getSrcCUSMob();
            transAmount = withDrawalForm1.getTransAMT();
            sourceCusPIN = withDrawalForm1.getSrcCUSPIN();

            logger.info("bcoMobile:" + bcoMobile);
            logger.info("bcoPin:" + bcoPin);
            logger.info("channel:" + channel);
            logger.info("destinationCusMobile:" + destinationCusMobile);
            logger.info("serviceType:" + ebt_ServiceType);
            logger.info("SRCMobile:" + SRCMobile);
            logger.info("transAmount:" + transAmount);
            logger.info("sourceCusPIN:" + sourceCusPIN);

            depositAmount = Float.parseFloat(transAmount);

            transAmtI = Integer.valueOf(transAmount);
            int bcoMobileLength = bcoMobile.length();
            int sourceCusMobileLength = SRCMobile.length();
            int sourceCusPINLength = sourceCusPIN.length();
            int bcoPinLength = bcoPin.length();
            logger.info("BCO Mobile " + bcoMobile + "bcoMobileLength" + bcoMobileLength);
            //  withDrawalForm1.setServiceType(ebt_ServiceType);
            withDrawalForm1.setServiceType(serviceType);


            final String unique = formatter.format(new java.sql.Timestamp(new Date().getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));

            String empID = null;
            try {
                bco = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class,
                        bcoMobile);
                BCOID = bco.getBcoID();
                pin = bco.getBcoPin();
                empID = bco.getEmpID();
                serviceProvider = bco.getBcoBank();
                String status = bco.getBcoStatus();
                if (status.equalsIgnoreCase("inactive")) {
                    logger.info("invalid_BCO_inactive");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_BCO_inactive");
                }

            } catch (Exception e) {
                logger.info("invalid_bcoMobile RECORDS");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoMobile");
            }



            Customer_DetailsActionForm cdaf = new Customer_DetailsActionForm();
            String dummy;
            int customer_id;
            String cpin;
            String bankAssociated;
            try {
                cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, SRCMobile);

                customer_name = cdaf.getCusName();
                cpin = cdaf.getCusPin();
                String status = cdaf.getStatus();
                bankAssociated = cdaf.getBankAssociated();
                dummy = cdaf.getDummy();
                customer_id = cdaf.getCustomerID();




            } catch (Exception e) {
                logger.info("invalid_customer");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_customer");
            }




            EbtValidator ebtValidator = new EbtValidator();
            if (!ebtValidator.isEbtAmountAvailableForCustomer(SRCMobile, transAmount)) {
                withDrawalForm1.setStatus(ebtValidator.getStatus());
                withDrawalForm1.setReason(ebtValidator.getReason());
                return mapping.findForward("invalid_Txfailed");
            }



            BCOFloatForm BcoFloat = new BCOFloatForm();
            BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(BCOID));

            if (!ebtValidator.isEbtWalletEnabled(String.valueOf(BCOID))) {
                try {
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
                    logger.info("invalid_bcoMobile");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_bcoMobile");
                }
            } else {
                if (!ebtValidator.isBcoHaveEbtWallet(String.valueOf(BCOID), transAmount)) {
                    withDrawalForm1.setStatus(ebtValidator.getStatus());
                    withDrawalForm1.setReason(ebtValidator.getReason());
                    return mapping.findForward("invalid_Txfailed");
                }
            }


            MessageResources messageResources = getResources(request);
            FingerPrint fpObj = new FingerPrint(logger);
            if (!"RB".equalsIgnoreCase(serviceProvider)) {
                if (!ebtValidator.isValidFP(SRCMobile, Base64Coder.decodeString(withDrawalForm1.getFingerPrint()))) {
                    withDrawalForm1.setStatus("S5");
                    withDrawalForm1.setReason(ebtValidator.getReason());
                    return mapping.findForward("invalid_Txfailed");
                }
            } else {
                String rbFP_Server_Url = messageResources.getMessage("RB_BIOMETRIC_URL");
                HashMap isValidHM = fpObj.sendFPtoRB(rbFP_Server_Url, SRCMobile, withDrawalForm1.getFingerPrint(), "3");
                String responseCode = isValidHM.get("STATUS").toString();
                String reason = isValidHM.get("REASON").toString();
                if (!responseCode.equalsIgnoreCase(responseCode)) {
                    withDrawalForm1.setStatus("S5");
                    withDrawalForm1.setReason(reason);
                    logger.info(reason);
                    logger.info("*****************END*****************");
                    return mapping.findForward("fp_mismatch");
                }

            }


            SubkConfForm subk = new SubkConfForm();
            try {
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
                logger.info(" getSubkCusID :" + subk.getSubkCusID());
                logger.info(" getSubkAcc :" + subk.getSubkAcc());
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                logger.info(" getSubkBankID :" + subk.getIsoService());
                source = SRCMobile;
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


            TransactionDetailsForm transactionForm = new TransactionDetailsForm();
            long transID = 0;
            try {
                transactionForm.setBcoID(BCOID);
                transactionForm.setUcid(Long.valueOf(unique));
                transactionForm.setEmpID(empID);
                transactionForm.setTransAMT(Integer.valueOf(transAmount));
                transactionForm.setTransDateTime(transactionDatetime);
                transactionForm.setCapDateTime(transactionDatetime);
                transactionForm.setTransType(ebt_ServiceType);
                transactionForm.setTransStatus("InProcess");
                transactionForm.setCusMob(SRCMobile);
                transactionForm.setBcoBank(serviceProvider);
                transactionForm.setChannel(channel);
                transactionForm.setAuthType("FP");
                Serializable id = hDao.saveAndFlush(transactionForm);
                Long trans = (Long) id;
                transID = trans.longValue();
            } catch (Exception e) {
            }








            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            if (subk.getIsoService().equalsIgnoreCase("self")) {
                String MapURL = url;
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
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    hDao.mergeAndFlush(uf1);
                    //session_subk2.saveOrUpdate(uf1);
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
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    hDao.mergeAndFlush(uf1);
                    // session_subk2.saveOrUpdate(uf1);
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
                } catch (Exception stanerr) {
                    logger.info("Stan error" + stanerr);
                }

                iDao.saveToISORequest(stanvalue, SRCMobile, DSTMobile, bcoMobile, serviceProvider, unique);
                //connection=ds_subk.getConnection();
//                q = hDao.prepareCall(" { call ISORequest_WD_Webservice(?,?,?,?,?,?) }");
//                q.setLong(1, stanvalue);
//                //q.setString(2,source);
//                //q.setString(3,pool_BCOMobile);
//                q.setString(2, SRCMobile);
//                logger.info("PRO SRC" + SRCMobile);
//                q.setString(3, DSTMobile);
//                logger.info("PRO DST" + DSTMobile);
//                q.setString(4, bcoMobile);
//
//                //getting from bco form (bank name)
//                q.setString(5, serviceProvider);
//                //q.setLong(6,Long.valueOf(unique));
//                q.setString(6, unique);
//
//                q.executeUpdate();

                ////
                //ISORequestForm isoRequestForm=new ISORequestForm();
                //isoRequestForm=(ISORequestForm) session_subk.load(ISORequestForm.class, stanvalue);
                //String serl=isoRequestForm.getSer1();
                long transL = transID;
                String trans = String.valueOf(transL);

                String stanvalue_req = String.valueOf(stanvalue);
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
                    // uf.setTranIDStatus("Failed");
                    ////uf1.setStan(stan);
                    hDao.mergeAndFlush(uf1);
                    //session_subk2.saveOrUpdate(uf1);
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



                /*          logger.info("Calling new procedure with prize money ISOResponse_Dep_Webservice_V4(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ");
                 r = connection.prepareCall(" { call ISOResponse_Dep_Webservice_V4(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
                 r.setLong(1, transL);
                 r.setString(2, SRCMobile);
                 r.setString(3, subk.getSubkMobile());
                 //Code to check whether Stan in cbs request and response are matched or not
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
                 r.setString(8, transAmount);//transAmount
                 r.setString(9, Balance);
                 r.setString(10, MTI);
                 r.setString(11, AIIC);
                 r.setString(12, Field54);
                 r.setString(13, serviceProvider);
                 r.setString(14, TransTime);
                 float withAmountAudit = currentFloat + depositAmount;
                 r.setFloat(15, currentFloat);
                 if (ResCode.equals("00")) {
                 r.setFloat(16, withAmountAudit);
                 } else {
                 r.setFloat(16, currentFloat);//prevoius balance wont change
                 }
                 r.setInt(17, BCOID);
                 r.setString(18, transactionDatetime);
                 r.setString(19, Integer.toString(prizeMoney));
                 r.executeUpdate();
                 */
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
                HashMap isoResp = new HashMap();
                isoResp.put("TransNumber", transID);
                isoResp.put("SRCMobile", SRCMobile);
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
//                    if (ResCode.equals("00")) {
//                        currentFloat = currentFloat - depositAmount;
//                    }
                isoResp.put("currentFloat", currentFloat);
                isoResp.put("BCOID", BCOID);
                isoResp.put("FloatFlag", "0"); //This is EBT transaction.
                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();
                logger.info("Inserting into iso_response status:" + isoRespReslt);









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
                    //	withDrawalForm1.setChannel(channel);
                    withDrawalForm1.setSaccount(sacc);
                    withDrawalForm1.setDaccount(dacc);//(saccount);
                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    //  transactionForm1.setTransType(ebt_ServiceType);
                    transactionForm1.setTransType(serviceType);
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
//                    withDrawalForm1.setPrizeMoney(prizeMoney);
//                    if (serviceChkFlag == true) {
//                        transactionForm1.setRemarks("050");
//                    } else {
//                        transactionForm1.setRemarks("");
//                    }




                    logger.info("EBT details storing");
                    EBTDao ebtDao = new EBTDao();
                    boolean rslt = ebtDao.updateEbtForBcoCustomer(transID, BCOID, SRCMobile, transAmtI);
                    logger.info("EBT update status:" + rslt);
                    if (!rslt) {
                        ResCode = "S30";
                        String reason = ebtDao.getReason();
                        logger.info("reason:" + reason);
                        withDrawalForm1.setStatus(ResCode);
                        withDrawalForm1.setReason(reason);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("invalid_Txfailed");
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
                    transactionForm1.setTransType(ebt_ServiceType);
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


                    // Step 6 (self)  rollback the winner count by calling the lucky draw reversal method in case of failure
                    // This if condition to check whether the it is previously rollbacked or not
                /*    if (serviceChkFlag == true) {
                     // Call the lucky draw reversal method
                     transactionForm1.setRemarks("050");
                     new LotteryWinner().rollbackWinnerCounter(SRCMobile, bcoMobile);
                     withDrawalForm1.setPrizeMoney(0);
                     }
                     */
                }
                try {
                    //ResCode="08";
                    if (!ResCode.equalsIgnoreCase("00")) {
                        /*     session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                         List status = session_subk.createQuery("from ResponseCodeForm rcf  where RespCode='" + ResCode + "'").list();
                         logger.info(status.size());
                         for (int i = 0; i < status.size(); i++) {
                         ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
                         logger.info("Failure Reason:"+respCode.getResponse());
                         withDrawalForm1.setReason(respCode.getResponse());
                         withDrawalForm1.setStatus(ResCode);
                         }
                         */
                        logger.info("Responsecode:" + ResCode);
                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        withDrawalForm1.setReason(reason);
                        withDrawalForm1.setStatus(ResCode);




                        transactionForm1.setTransStatus("FAIL");
                        //session_subk1.update(transactionForm1);
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("invalid_Txfailed");
                    }
                    try {
                        hDao.mergeAndFlush(transactionForm1);
                        //session_subk1.update(transactionForm1);
                    } catch (Exception transUpdate) {
                        logger.info("transUpdate error" + transUpdate);
                    }

                } catch (Exception e) {
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType(ebt_ServiceType);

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
                    return mapping.findForward("invalid_Txfailed");
                }



                depositAmount = Float.parseFloat(transAmount);
                logger.info("BCO ID" + BCOID);
//                logger.info("Pin" + pin);
                /////bco float
                logger.info("BCO ID  " + BCOID);
                /*     try {
                 BcoFloat.setBcoID(BCOID);
                 BcoFloat.setLastFloatAmount(currentFloat);
                 BcoFloat.setLastTransID(transL);
                 BcoFloat.setUpdatedDateTime(transactionDatetime);
                 BcoFloat.setCurrentFloatAmount(currentFloat + depositAmount);
                 session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                 session_subk.update(BcoFloat);
                 session_subk.flush();
                 } catch (Exception floaterr) {
                 logger.info("floaterr  " + floaterr);
                 }
                
                 */
                // Customer_DetailsActionForm cusDetail=new Customer_DetailsActionForm();
                String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
                logger.info("updatetime  " + updatetime);

                // logger.info("Customer id "+customer_id);
                logger.info("source mobile " + source);
                try {
                    claf.setTransAmount(Float.valueOf(transAmount));
                    claf.setCusMobileNumber(source);
                    claf.setTransDate(updatetime);
                    claf.setTransType(ebt_ServiceType);


                    hDao.saveAndFlush(claf);
                } catch (Exception limiterrr) {
                    logger.info("limiterrrS" + limiterrr);
                }
                // session_subk.close();
                // connection.close();
                logger.info("TRANSACTION SUCCESS");
                logger.info("*****************END*****************");
                withDrawalForm1.setTransAMT(Integer.toString(Integer.parseInt(transAmount)));
                return mapping.findForward("valid");






            }///self end
            //with
            // String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+saccount+"&CAcc="+daccount+"&amt="+transAmount+"&mob="+Slst.get(3)+"&cusid="+Slst.get(1)+"&ser1="+serl+"&bid="+subk.getSubkBankID();
            //dep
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
                /*
                 * else if(SMappingXMLSelf.contains("000000")) {
                 * logger.info("MappingServerError NO RECORDS");
                 * logger.info("*****************END*****************"); return
                 * mapping.findForward("MappingServerError0"); }
                 */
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
                        // uf.setTranIDStatus("Failed");
                        ////uf1.setStan(stan);
                        hDao.mergeAndFlush(uf1);
                        //session_subk2.saveOrUpdate(uf1);
                        return mapping.findForward("MappingServerError0");

                    }
                    logger.info("Destination Account No " + daccount);
                    dacc = ssv.subStringLast(daccount, 4);

                } else {
                    daccount = "0";
                    dacc = "0";
                    DSTMobile = "0";



                }

                //ISORequest_Dep @stan bigint,@src varchar(15),@dst varchar(15),@bcomobile varchar(15),@bank varchar(10),@UCID bigint

                //Query q = 


                long stanvalue = 0;

                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());
                    logger.info("Stan Value" + stanvalue);
                } catch (Exception stanerr) {
                    logger.info("Stan ERROR" + stanerr);
                }

                iDao.saveToISORequest(stanvalue, SRCMobile, DSTMobile, bcoMobile, serviceProvider, unique);

                //connection=ds_subk.getConnection();
//                q = connection.prepareCall(" { call ISORequest_WD_Webservice(?,?,?,?,?,?) }");
//                q.setLong(1, stanvalue);
//                //q.setString(2,source);
//                //q.setString(3,pool_BCOMobile);
//                q.setString(2, SRCMobile);
//                logger.info("PRO SRC" + SRCMobile);
//                q.setString(3, DSTMobile);
//                logger.info("PRO DST" + DSTMobile);
//                q.setString(4, bcoMobile);
//
//                //getting from bco form (bank name)
//                q.setString(5, serviceProvider);
//                q.setString(6, unique);
//                q.executeUpdate();

                ////
                //ISORequestForm isoRequestForm=new ISORequestForm();
                //isoRequestForm=(ISORequestForm) session_subk.load(ISORequestForm.class, stanvalue);
                //String serl=isoRequestForm.getSer1();




                long transL = transID;
                String trans = String.valueOf(transL);

                String stanvalue_req = String.valueOf(stanvalue);
                String mmdd = unique.substring(4, 8);

                String mmdd_stanvalue = mmdd + stanvalue_req;
                String ISOurl = url;
                String transAmountP = transAmount + "00";

                String ISoParameter = null;
                ISoParameter = "flag=3&stn=" + stanvalue_req + "&acc=" + saccount + "&MMDDhhmmss=" + unique.substring(4, 14) + "&hhmmss=" + unique.substring(8, 14) + "&MMDD=" + unique.substring(4, 8) + "&rrn=" + mmdd_stanvalue + "&DAcc=" + saccount + "&CAcc=" + daccount + "&amt=" + transAmountP + "&mob=" + Slst.get(4) + "&cusid=" + Slst.get(3) + "&ser1=BASXFTR&bid=" + subk.getSubkBankID() + "&tid=" + transL
                        + "&username="+username+"&password="+password+"&authkey="+authKey + "&transtype=002";


                //Code to get year.
                String year = new SimpleDateFormat("yyyy").format(new java.util.Date());
                ISoParameter = ISoParameter + "&yyyy=" + year + "&bcoid=" + BCOID;

                //Code for DE-42.. By Ramakrishna
                if (subk.getSubkBankID().equalsIgnoreCase("001")) {
                    String villageid = bpDao.getVillageId(Integer.toString(BCOID));
//                    try {
//                        Statement stmt = connection.createStatement();
//                        String query = "select ISNULL(BD_Village_ID,'0') from bco_profile where BCO_ID=" + BCOID;
//                        System.out.println(query);
//                        logger.info(query);
//                        ResultSet rs = stmt.executeQuery(query);
//
//                        if (rs.next()) {
//                            villageid = rs.getString(1);
//                            System.out.println("villageid:" + villageid);
//                        }
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        logger.info("Exception:" + e.getMessage());
//                    }
                    String bcovillids = BCOID + "|" + villageid;
                    System.out.println("bcovillids:" + bcovillids);

                    ISoParameter = ISoParameter + "&bcovillids=" + bcovillids;


                }

                System.out.println("### Req url:" + ISoParameter);

                //code end... Ramakrishna            




                //}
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




                /*  
                 logger.info("Calling new procedure with prize money ISOResponse_Dep_Webservice_V4(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ");
                 r = connection.prepareCall(" { call ISOResponse_Dep_Webservice_V4(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
                 r.setLong(1, transL);
                 r.setString(2, SRCMobile);
                 r.setString(3, DSTMobile);
                 r.setString(4, stanvalue_req);
                 //Code to check whether Stan in cbs request and response are matched or not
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
                 r.setString(8, transAmount);//transAmount
                 r.setString(9, Balance);
                 r.setString(10, MTI);
                 r.setString(11, AIIC);
                 r.setString(12, Field54);
                 r.setString(13, serviceProvider);
                 r.setString(14, TransTime);
                 float withAmountAudit = currentFloat + depositAmount;
                 r.setFloat(15, currentFloat);
                 if (ResCode.equals("00")) {
                 r.setFloat(16, withAmountAudit);
                 } else {
                 r.setFloat(16, currentFloat);
                 logger.info("currentFloat esle : " + (currentFloat));
                 }
                 r.setInt(17, BCOID);
                 r.setString(18, transactionDatetime);
                 logger.info("Audit previous Float : " + (currentFloat + depositAmount));
                 r.setString(19, Integer.toString(prizeMoney));
                 r.executeUpdate();
                 */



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
                HashMap isoResp = new HashMap();
                isoResp.put("TransNumber", transID);
                isoResp.put("SRCMobile", SRCMobile);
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
//                    if (ResCode.equals("00")) {
//                        currentFloat = currentFloat - depositAmount;
//                    }
                isoResp.put("currentFloat", currentFloat);
                isoResp.put("BCOID", BCOID);
                isoResp.put("FloatFlag", "0"); //This is EBT transaction.
                logger.info("ISO response parameters inserting into DB:" + isoResp);
                ids = new ISO_DetailsStoreDao(isoResp);
                boolean isoRespReslt = ids.insertIsoResponse();
                logger.info("Inserting into iso_response status:" + isoRespReslt);


//                if (ResCode.equalsIgnoreCase("00")) {
//                    logger.info("Updating EBT details");
//                    EBTDao ebtDao = new EBTDao();
//
//                    System.out.println("Float1:" + BcoFloat.getCurrentFloatAmount());
//
//                    boolean rslt = ebtDao.updateEbtForBcoCustomer(transID, BCOID, SRCMobile, transAmtI);
//
//                    session_subk.flush();
//                    System.out.println("Float2:" + BcoFloat.getCurrentFloatAmount());
//
//                    logger.info("EBT details updation status:" + rslt);
//                    if (!rslt) {
//                        ResCode = "S30";
//                        logger.info("reason:" + ebtDao.getReason());
//                        
//                        
//                    }
//
//                }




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
                    transactionForm1.setTransType(ebt_ServiceType);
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



                    logger.info("EBT details storing");
                    EBTDao ebtDao = new EBTDao();
                    boolean rslt = ebtDao.updateEbtForBcoCustomer(transID, BCOID, SRCMobile, transAmtI);
                    logger.info("EBT update status:" + rslt);
                    if (!rslt) {
                        ResCode = "S30";
                        String reason = ebtDao.getReason();
                        logger.info("reason:" + reason);
                        withDrawalForm1.setStatus(ResCode);
                        withDrawalForm1.setReason(reason);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        return mapping.findForward("invalid_Txfailed");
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
                    transactionForm1.setTransType(ebt_ServiceType);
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

                    // Step 6 (CBS) rollback the winner count by calling the lucky draw reversal method in case of failure
                    // This if condition to check whether the it is previously rollbacked or not
                  /*  if (serviceChkFlag == true) {
                     transactionForm1.setRemarks("050");
                     new LotteryWinner().rollbackWinnerCounter(SRCMobile, bcoMobile);
                     withDrawalForm1.setPrizeMoney(0);
                     }*/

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
                        autoReversal.processReversalRequest(transID, SRCMobile, "0", url, serviceType, daccount, saccount, stanvalue_req, stanvalue1_req1, unique, unique1, mmdd_stanvalue1, transAmount, serviceProvider, bankID, String.valueOf(BCOID));
                    }
                } catch (Exception errstan) {
                    errstan.printStackTrace();
                    logger.error("Exception while processing Reversal" + errstan.getMessage());
                }




                try {
                    //ResCode="08";
                    if (!ResCode.equalsIgnoreCase("00")) {
                        /*  session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                         List status = session_subk.createQuery("from ResponseCodeForm rcf  where RespCode='" + ResCode + "'").list();


                         logger.info(status.size());

                         for (int i = 0; i < status.size(); i++) {
                         ResponseCodeForm respCode = (ResponseCodeForm) status.get(i);
                         logger.info("Failure Reason:"+respCode.getResponse());
                         withDrawalForm1.setReason(respCode.getResponse());
                         withDrawalForm1.setStatus(ResCode);
                         }
                         */

                        logger.info("Responsecode:" + ResCode);
                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        withDrawalForm1.setReason(reason);
                        withDrawalForm1.setStatus(ResCode);


                        transactionForm1.setTransStatus("FAIL");
                        //session_subk1.update(transactionForm1);
                        hDao.mergeAndFlush(transactionForm1);
                        logger.info("invalid_Txfailed");
                        logger.info("*****************END*****************");
                        return mapping.findForward("invalid_Txfailed");
                    }
                    hDao.mergeAndFlush(transactionForm1);
                    //session_subk1.update(transactionForm1);

                } catch (Exception e) {
                    transactionForm1.setBcoID(BCOID);
                    logger.info(unique);
                    transactionForm1.setUcid(Long.valueOf(unique));

                    //money as integer it become to change to money datatype 
                    transactionForm1.setTransAMT(Integer.valueOf(transAmount));

                    transactionForm1.setTransDateTime(transactionDatetime);
                    transactionForm1.setCapDateTime(transactionDatetime);
                    transactionForm1.setTransType(ebt_ServiceType);

                    transactionForm1.setCusMob(source);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    logger.info("Trans catch Chammel" + channel);
                    //transactionForm1.setProcessStatus(0);
                    transactionForm1.setAuthType(authType);
                    transactionForm1.setTransID(transL);

                    transactionForm1.setTransStatus("FAIL");
                    //session_subk1.update(transactionForm1);
                    hDao.mergeAndFlush(transactionForm1);
                    logger.info("invalid_Txfailed");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_Txfailed");
                }



                depositAmount = Float.parseFloat(transAmount);
                logger.info("BCO ID" + BCOID);
//                logger.info("Pin" + pin);
                /////bco float
                logger.info("BCO ID  " + BCOID);
                /*    BcoFloat.setBcoID(BCOID);
                 BcoFloat.setLastFloatAmount(currentFloat);
                 BcoFloat.setLastTransID(transL);
                 BcoFloat.setUpdatedDateTime(transactionDatetime);
                 BcoFloat.setCurrentFloatAmount(currentFloat + depositAmount);
                 session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                 session_subk.update(BcoFloat);
                 session_subk.flush();
                 */


                // Customer_DetailsActionForm cusDetail=new Customer_DetailsActionForm();
                String updatetime = formatter2.format(new java.sql.Timestamp(today.getTime()));
                logger.info("updatetime  " + updatetime);

                // logger.info("Customer id "+customer_id);
                logger.info("source mobile " + source);
                claf.setTransAmount(Float.valueOf(transAmount));
                claf.setCusMobileNumber(source);
                claf.setTransDate(updatetime);
                claf.setTransType(ebt_ServiceType);


                hDao.saveAndFlush(claf);
                //session_subk.close();
                //connection.close();
                logger.info("TRANSACTION SUCCESS");

                //withDrawalForm1.setTransAMT(Integer.toString(Integer.parseInt(transAmount) - prizeMoney));

                withDrawalForm1.setTransAMT(Integer.toString(Integer.parseInt(transAmount)));
                System.out.println("Trans Amount " + withDrawalForm1.getTransAMT());
                return mapping.findForward("valid");





            }//cbs
            else {
                //connection.close();

                return mapping.findForward("invalid");

            }
        } catch (Exception e) {
            // TODO: handle exception
            logger.info("ERROR :" + e);
            withDrawalForm1.setReason("Error");
            return mapping.findForward("invalid_Txfailed");

        } finally {
            hDao.closeDBConnections();
            sDao.closeDBConnections();
            iDao.closeDBConnections();
            tDao.closeDBConnections();
            logger.info("*****************FINALLY -END*****************");
        }








    }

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

    synchronized public static String getCharacterDataFromElement(Element e) {
        Node child = e.getFirstChild();
        if (child instanceof CharacterData) {
            CharacterData cd = (CharacterData) child;
            return cd.getData();
        }
        return "?";
    }
}
