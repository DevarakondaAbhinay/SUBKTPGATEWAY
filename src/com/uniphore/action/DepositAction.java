package com.uniphore.action;

import java.io.BufferedReader;
import java.io.InputStream;
import com.uniphore.forms.ErrorUCIDFormTrans;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;
import org.hibernate.Session;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.common.SubStringValue;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.DepositForm;
import com.uniphore.forms.MappingForm;
import com.uniphore.forms.Outdial_form;
import com.uniphore.forms.ResponseCodeForm;
import com.uniphore.forms.STANForm;
import com.uniphore.forms.UCIDForm;

import com.uniphore.forms.SubkConfForm;
import com.uniphore.forms.TransactionDetailsForm;
//import com.uniphore.forms.TransactionDetailsForm1;
import com.uniphore.dao.ConnectionManager;
import com.subk.action.Arch2CashDepositAction;
import com.subk.dao.HibernateDAO;
import com.subk.dao.ISO_DetailsStoreDao;
import com.subk.dao.StanDao;
import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.subk.util.KBL_AutoReversal_Transaction;
import com.subk.util.RRN_Formation;
import com.subk.validator.Arch2Validator;
import com.subk.validator.TransactionValidator;
import java.io.Serializable;
import java.util.HashMap;
import java.util.ResourceBundle;

public class DepositAction extends Action {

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
        logger = log.getLogger(DepositAction.class);
        ResponseCodeForm rcf = new ResponseCodeForm();

        String bcoMobile = "";
        String bcoPin = "";
        String channel = "";
        String destinationCusMobile = "";
        String isDummy = "";
        String serviceType = "";
        String sourceCusMobile = "";
        String transAmount = "";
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

        int transAmtI;
        float currentFloat, allowFloat, depAmount;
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

        String bankID = "";
        String url = "";
        String srcCUSPIN = "";
        // prizemoney, serviceChkFlag added for lottery
        int prizeMoney = 0;
        boolean serviceChkFlag = false;
        String empID = null;

        logger.info("#######################CASH DEPOSIT#######################");

        String source;
        MessageResources messageResources = getResources(request);
        TransactionDetailsForm transactionForm = new TransactionDetailsForm();
        Outdial_form outdailForm = new Outdial_form();
        //ucid
        java.util.Date today = new java.util.Date();
        formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        formatter2 = new SimpleDateFormat("MM/dd/yyyy");

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        TransactionDao tDao = new TransactionDao();
        try {

            DepositForm depositForm = (DepositForm) form;
            ErrorUCIDFormTrans uf1 = new ErrorUCIDFormTrans();
            SubStringValue ssv = new SubStringValue();
            MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();
            if (depositForm.getServiceType() != null) {
                serviceType = mes.decoder(depositForm.getServiceType());
                depositForm.setServiceType(serviceType);
                logger.info("serviceType : " + serviceType);
            }

            if (depositForm.getBcoMobile() != null) {
                bcoMobile = mes.decoder(depositForm.getBcoMobile());
                depositForm.setBcoMobile(bcoMobile);
                logger.info("bcoMobile :" + bcoMobile);
            }
            logger.info("bcoMobile :" + bcoMobile);
            if (depositForm.getBcoPin() != null) {
                bcoPin = mes.decoder(depositForm.getBcoPin());
                depositForm.setBcoPin(bcoPin);
//                logger.info("bcoPin :" + bcoPin);
            }
            if (depositForm.getSrcCUSMob() != null) {
                sourceCusMobile = mes.decoder(depositForm.getSrcCUSMob());
            }
            final String DSTMobile = mes.decoder(depositForm.getSrcCUSMob());
            depositForm.setSrcCUSMob(sourceCusMobile);
            logger.info("srcCUSMob :" + sourceCusMobile);
            if (depositForm.getSrcCUSPIN() != null) {
                srcCUSPIN = mes.decoder(depositForm.getSrcCUSPIN());
            }
            depositForm.setSrcCUSPIN(srcCUSPIN);
//            logger.info("srcCUSPIN :" + srcCUSPIN);
            if (depositForm.getDstCUSMob() != null) {
                destinationCusMobile = mes.decoder(depositForm.getDstCUSMob());
            }
            depositForm.setDstCUSMob(destinationCusMobile);
            logger.info("dstCUSMob :" + destinationCusMobile);
            depositForm.setAuthType("FP");

            if (depositForm.getIsDummy() != null) {
                isDummy = mes.decoder(depositForm.getIsDummy());
            }
            depositForm.setIsDummy(isDummy);
            logger.info("isDummy :" + isDummy);
            if (depositForm.getTransAMT() != null) {
                transAmount = mes.decoder(depositForm.getTransAMT());
            }
            depositForm.setTransAMT(transAmount);
            logger.info("transAmount :" + transAmount);
            if (depositForm.getChannel() != null) {
                channel = mes.decoder(depositForm.getChannel());
            }
            depositForm.setChannel(channel);
            logger.info("channel :" + channel);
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


            int bcoMobileLength = bcoMobile.length();
            int sourceCusMobileLength = sourceCusMobile.length();
            int bcoPinLength = bcoPin.length();
            logger.info("BCO Mobile " + bcoMobile + "bcoMobileLength" + bcoMobileLength);
            if (bcoMobileLength != 10) {
                logger.info("invalid_bcoMobileno LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoMobileno");
            }
            if (sourceCusMobileLength != 10) {
                logger.info("invalid_sourceCusMobile LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_sourceCusMobile");
            }

            if (bcoPinLength != 4) {
                logger.info("invalid_bcoPin LENGTH");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoPin");
            }




            try {
                bco = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
                BCOID = bco.getBcoID();
                pin = bco.getBcoPin();
                serviceProvider = bco.getBcoBank();
                String status = bco.getBcoStatus();
                empID = bco.getEmpID();
                if (status.equalsIgnoreCase("inactive")) {
                    logger.info("invalid_BCO_inactive");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_BCO_inactive");
                }

                logger.info("bco serviceProvider " + serviceProvider);

            } catch (Exception e) {
                logger.info("invalid_customer RECORD");
                logger.info("ERROR :" + e);
                //logger.debug(e.printStackTrace());
                e.printStackTrace();
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_customer");
            }


            TransactionValidator tValidator = new TransactionValidator();
            
            
            
            if (!tValidator.isValidBcoProfile(bcoMobile, bcoPin)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tValidator.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }




            if (Arch2Validator.isArch2Bank(serviceProvider)) {
                Arch2CashDepositAction nda = new Arch2CashDepositAction();
                return nda.execute(mapping, form, request, response);
            }



            logger.info("DONE");
            String perdayBco = "";
            String maxtxionBco = "";
            BCOFloatForm BcoFloat = new BCOFloatForm();
            depositAmount = Float.parseFloat(transAmount);
            logger.info("BCO ID" + BCOID);
//            logger.info("Pin" + pin);
            try {
                BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(BCOID));
                logger.info("BCO ID123" + BCOID);
                currentFloat = BcoFloat.getCurrentFloatAmount();
                logger.info("currentFloat" + currentFloat);
                allowFloat = BcoFloat.getAllowedFloat();
                depAmount = BcoFloat.getDepositAmount();
                perdayBco = BcoFloat.getPerDay();
                maxtxionBco = BcoFloat.getMaxtxion();
                if ((depositAmount) > allowFloat) {
                    logger.info("(depositAmount+currentFloat) > allowFloat");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_FloatAmount");
                }
                if (depositAmount > currentFloat) {
                    logger.info("invalid_FloatAmount");
                    logger.info("*****************END*****************");
                    return mapping.findForward("invalid_FloatAmount");
                }
                logger.info(allowFloat + "" + depAmount + "" + currentFloat);
            } catch (Exception e) {
                logger.info("Error :" + e);
                e.printStackTrace();
                logger.info("invalid_bcoMobile RECORD");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bcoMobile");
            }
            logger.info("bcoMobile" + bcoMobile);
//            logger.info("bcoPin" + bcoPin);
            logger.info("channel" + channel);
            logger.info("destinationCusMobile" + destinationCusMobile);
            logger.info("isDummy" + isDummy);
            logger.info("serviceType" + serviceType);
            logger.info("sourceCusMobile" + sourceCusMobile);
            logger.info("transAmount" + transAmount);
//            logger.info("sourceCusPIN" + sourceCusPIN);


            try {
                Customer_DetailsActionForm cdaf = new Customer_DetailsActionForm();
                cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, sourceCusMobile);
                customer_name = cdaf.getCusName();
            } catch (Exception e) {
            }

            

            if (!tValidator.isValidCustomerMapping(sourceCusMobile, bcoMobile)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tValidator.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }




            if (!tValidator.isBcoHaveValidFloat(BCOID, depositAmount, Constants.DEC_FLOAT_FLAG)) {
                depositForm.setStatus("S5");
                depositForm.setReason(tValidator.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }



            if (!tValidator.isServiceUp(serviceType, serviceProvider)) {
                logger.info("Service_Down:" + tValidator.getReason());
                depositForm.setReason("S5");
                depositForm.setReason(tValidator.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }





            if (!tValidator.isCustomerTxnWithinTxnLimits(serviceProvider, sourceCusMobile, transAmtI, serviceType)) {
                String reason = tValidator.getReason();
                logger.info("Transaction reached Transaction limits:" + reason);
                depositForm.setStatus("S5");
                depositForm.setReason(reason);
                return mapping.findForward("TRANSACTION_FAILED");
            }



            if (!tValidator.isTxnHaveproperTimegap(sourceCusMobile, BCOID)) {
                logger.info("inProcess_Check");
                depositForm.setStatus("S5");
                depositForm.setReason(tValidator.getReason());
                return mapping.findForward("TRANSACTION_FAILED");
            }
            logger.info("checking whether lucky draw service enabled or not");
            String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            try {
                transactionForm.setBcoID(BCOID);
                transactionForm.setUcid(Long.valueOf(unique));
                transactionForm.setTransAMT(Integer.valueOf(transAmount));
                transactionForm.setTransDateTime(transactionDatetime);
                transactionForm.setCapDateTime(transactionDatetime);
                transactionForm.setTransType("001");
                transactionForm.setTransStatus("InProcess");
                transactionForm.setCusMob(sourceCusMobile);
                transactionForm.setBcoBank(serviceProvider);
                transactionForm.setChannel(channel);
                transactionForm.setAuthType("FP");
                transactionForm.setRemarks("Prize money ");
                transactionForm.setEmpID(empID);
                Serializable id = hDao.saveAndFlush(transactionForm);
                Long trans = (Long) id;
                TransID = trans.longValue();

            } catch (Exception Transerr) {
                logger.info("Transerr" + Transerr.getMessage());
                Transerr.printStackTrace();
            }

            SubkConfForm subk = new SubkConfForm();
            try {
                //check session
                subk = (SubkConfForm) hDao.loadObject(SubkConfForm.class, serviceProvider);
                logger.info(" getSubkCusID :" + subk.getSubkCusID());
                logger.info(" getSubkAcc :" + subk.getSubkAcc());
                bankID = subk.getSubkBankID();
                logger.info(" getSubkBankID :" + bankID);
                logger.info(" getSubkBankID :" + subk.getIsoService());
                source = subk.getSubkMobile();
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig" + e.getMessage());
                e.printStackTrace();
                return mapping.findForward("invalid_bankname_Subkconfig");
            }
            String SRCMobile = subk.getSubkMobile();
            logger.info("Pool mobile:" + SRCMobile);
            try {
                MappingForm mf = new MappingForm();
                mf = (MappingForm) hDao.loadObject(MappingForm.class, bankID);
                url = mf.getSubkMapUrl();
                logger.info("URL  " + url);
            } catch (Exception e) {
                logger.info("invalid_bankname_Subkconfig" + e.getMessage());
                e.printStackTrace();
                logger.info("*****************END*****************");
                return mapping.findForward("invalid_bankname_Subkconfig");
            }

            if (subk.getIsoService().equalsIgnoreCase("self")) {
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
                    logger.error("errtransID" + errtransID.getMessage());
                    errtransID.printStackTrace();
                    logger.info("*****************END*****************");
                    return mapping.findForward("Invalid");
                }
                //String MapURL="http://10.7.139.17:8080/SubK_DEMO/subk.jsp?";
                String MapURL = url;
                String SParameters = "flag=1&mobilenumber=" + source + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String SMappingXMLSelf = hitMappingServer(MapURL, SParameters);
                if (SMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");
                }

                logger.info("Mapping XML Self " + SMappingXMLSelf);
                LinkedList Slst = Data(SMappingXMLSelf);
                String saccount = (String) Slst.get(0);
                String DParameters = "flag=1&mobilenumber=" + sourceCusMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String sacc = ssv.subStringLast(saccount, 4);
                String DMappingXMLSelf = hitMappingServer(MapURL, DParameters);
                logger.info("Source Account No " + saccount);
                if (DMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError DOWN");
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");
                }

                if (saccount.equals("0")) {
                    logger.info("MappingServerError SRC NO RECORD");
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }
                LinkedList Dlst = Data(DMappingXMLSelf);
                String daccount = (String) Dlst.get(0);
                logger.info("Destination Account No " + daccount);
                String dacc = ssv.subStringLast(daccount, 4);
                if (daccount.equals("0")) {
                    logger.info("MappingServerError dst NO RECORD");
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }

                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                } catch (Exception errstan) {
                    logger.info("Stan error:" + errstan.getMessage());
                    errstan.printStackTrace();
                }
                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                } catch (Exception errstan) {
                    logger.info("Stan error" + errstan.getMessage());
                    errstan.printStackTrace();
                }
                String stanvalue_req = String.valueOf(stanvalue);
                String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
                ISO_DetailsStoreDao ids = null;
                try {
                    HashMap isoReq = new HashMap();
                    isoReq.put("TransNumber", TransID);
                    isoReq.put("SRCMobile", SRCMobile);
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
                TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();
                long transL = 0;
                try {
                    transL = TransID;
                    String trans = String.valueOf(transL);
                    String mmdd = unique.substring(4, 8);
                    String ISOurl = url;
                    String ISoParameter = "flag=3&transid=" + trans + "&transamt=" + transAmount + "&transtype=001&bcoid=" + BCOID + "&stan=" + stanvalue + "&srcmobile=" + Slst.get(4) + "&dstmobile=" + Dlst.get(4) + "&acctype=1&dstacctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                    logger.info("ISO Parameter" + ISoParameter);
                    String ISOMappingXMLSelf = hitMappingServer(ISOurl, ISoParameter);
                    if (ISOMappingXMLSelf.equalsIgnoreCase("MappingServerError")) {
                        logger.info("MappingServerErroR");
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransID);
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
                    isoResp.put("TransNumber", TransID);
                    isoResp.put("SRCMobile", source);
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
//                         isoResp.put("FloatFlag", "1");
//                    }else{
//                         isoResp.put("FloatFlag", "0");
//                    }
                    isoResp.put("FloatFlag", "0");
                    isoResp.put("currentFloat", currentFloat);
                    isoResp.put("BCOID", BCOID);

                    logger.info("ISO response parameters inserting into DB:" + isoResp);
                    ids = new ISO_DetailsStoreDao(isoResp);
                    boolean isoRespReslt = ids.insertIsoResponse();


                    if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                        boolean rslt = tDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                        if (!rslt) {
                            logger.info("Float Updation Attempt 1 failed");
                            rslt = tDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                            if (!rslt) {
                                logger.info("Float Updation Attempt 2 failed");
                                rslt = tDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                                if (!rslt) {
                                    logger.info("Float Updation Attempt 3 failed");
                                    ResCode = "S5";
                                    String reason = tDao.getReason();
                                    logger.info("Reason:" + reason);
                                    depositForm.setReason(reason);
                                    depositForm.setStatus(ResCode);
                                    transactionForm1.setTransStatus("FAIL");
//                                transactionForm1.setTransID(TransID);
//                                hDao.mergeAndFlush(transactionForm1);
                                    tDao.updateTransactionStatus(TransID, "Fail", reason);
                                    logger.info("*****************END*****************");
                                    return mapping.findForward("invalid_Txfailed");
                                }
                            }

                        }
                    }


                    if (ResCode.equalsIgnoreCase("00")) {
                        logger.info("Transaction Success");
                        depositForm.setBcoMobile(bcoMobile);
                        depositForm.setBcoID(String.valueOf(BCOID));
                        depositForm.setTransid(trans);
                        depositForm.setCusName(customer_name);
                        depositForm.setTransType("Deposit");
                        depositForm.setTransAMT(transAmount);
                        depositForm.setTransDateTime(transactionDatetime);
                        depositForm.setBank(serviceProvider);
                        depositForm.setBalance(Balance);
                        depositForm.setStatus("00");
                        depositForm.setReason("Success");
                        depositForm.setSaccount(dacc);
                        depositForm.setDaccount(dacc);//(saccount);
                        depositForm.setPrizeMoney(prizeMoney);
                        transactionForm1.setBcoID(BCOID);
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
                        transactionForm1.setTransStatus("Success");
                        transactionForm1.setStan(stanvalue);
                    } else {
                        logger.info("Transaction Fail");
                        depositForm.setBcoMobile(bcoMobile);
                        depositForm.setBcoID(String.valueOf(BCOID));
                        depositForm.setTransid(trans);
                        depositForm.setCusName(customer_name);
                        depositForm.setTransType("Deposit");
                        depositForm.setTransAMT(transAmount);
                        depositForm.setTransDateTime(transactionDatetime);
                        depositForm.setBank(serviceProvider);
                        depositForm.setBalance(Balance);
                        depositForm.setStatus("30");
                        depositForm.setReason("FAIL");
                        depositForm.setSaccount(dacc);
                        depositForm.setDaccount(dacc);//(saccount);
                        transactionForm1.setBcoID(BCOID);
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
                        transactionForm1.setStan(stanvalue);
                    }
                    if (!ResCode.equalsIgnoreCase("00")) {
                        logger.info("ResponseCode:" + ResCode);
                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        depositForm.setReason(reason);
                        depositForm.setStatus(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
                        logger.info("invalid_Txfailed");
                        logger.info("*****************END*****************");
                        return mapping.findForward("invalid_Txfailed");
                    }
                    try {
                        hDao.mergeAndFlush(transactionForm1);
                    } catch (Exception transupadteerr) {
                        logger.info("transupadteerr" + transupadteerr);
                        transupadteerr.printStackTrace();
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
                    e.printStackTrace();
                    logger.info("*****************END*****************");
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
                    hDao.saveAndFlush(claf);
                } catch (Exception limiterr) {
                    logger.info("limiterr " + limiterr);
                    limiterr.printStackTrace();
                }
                logger.info("valid_TxN SUCCESS");
                logger.info("*****************END*****************");
                depositForm.setTransAMT(Integer.toString(Integer.parseInt(transAmount) - prizeMoney));
                return mapping.findForward("valid");

            }//if self
            //CBS start here
            else if (subk.getIsoService().equalsIgnoreCase("CBS")) {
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
                    errtransID.printStackTrace();
                    logger.info("*****************END*****************");
                    return mapping.findForward("Invalid");
                }

                String MapURL = url;
                String SParameters = null;
                String saccount = "";
                String sacc = "";
                LinkedList Slst = new LinkedList();
                if (!serviceProvider.equalsIgnoreCase("KB")) {
                    SParameters = "flag=1&mobilenumber=" + source + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                    String SMappingXMLCBS = hitMappingServer(MapURL, SParameters);
                    if (SMappingXMLCBS.equalsIgnoreCase("MappingServerError")) {
                        logger.info("MappingServerError");
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransID);
                        uf1.setTranIDStatus("FAIL");
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("MappingServerError");
                    }
                    logger.info("Mapping XML CBS " + SMappingXMLCBS);
                    Slst = Data(SMappingXMLCBS);
                    saccount = (String) Slst.get(0);
                    sacc = ssv.subStringLast(saccount, 4);
                    logger.info("Source Account No " + saccount);
                    if (saccount.equals("0")) {
                        logger.info("MappingServerError SRC NO RECORD");
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransID);
                        uf1.setTranIDStatus("FAIL");
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("MappingServerError0");
                    }
                } else {
                    saccount = "0";
                    sacc = "0";
                    SRCMobile = "0";

                }

                //Code to check Destination mobile account details(Customer mobile Account).. START
                String DParameters = "flag=1&mobilenumber=" + sourceCusMobile + "&acctype=1&bid=" + subk.getSubkBankID() + "&username="+username+"&password="+password+"&authkey="+authKey;
                String DMappingXMLCBS = hitMappingServer(MapURL, DParameters);
                if (DMappingXMLCBS.equalsIgnoreCase("MappingServerError")) {
                    logger.info("MappingServerError");
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError");
                }
                LinkedList Dlst = Data(DMappingXMLCBS);
                String daccount = (String) Dlst.get(0);
                logger.info("Destination Account No " + daccount);
                String dacc = ssv.subStringLast(daccount, 4);
                if (daccount.equals("0")) {
                    logger.info("MappingServerError DST NO RECORD");
                    logger.info("*****************END*****************");
                    uf1.setTransID(TransID);
                    uf1.setTranIDStatus("FAIL");
                    hDao.mergeAndFlush(uf1);
                    return mapping.findForward("MappingServerError0");
                }

                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                } catch (Exception errstan) {
                    errstan.printStackTrace();
                    logger.info("Stan error" + errstan);
                }

                try {
                    stanvalue = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                } catch (Exception errstan) {
                    logger.info("Stan error" + errstan);
                    errstan.printStackTrace();
                }
                String stanvalue_req = String.valueOf(stanvalue);
                String rrn = new RRN_Formation().formRRN(stanvalue_req, serviceProvider);
                ISO_DetailsStoreDao ids = null;
                try {
                    HashMap isoReq = new HashMap();
                    isoReq.put("TransNumber", TransID);
                    isoReq.put("SRCMobile", source);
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

                TransactionDetailsForm transactionForm1 = new TransactionDetailsForm();


                long transL = 0;
                try {
                    transL = TransID;
                    String trans = String.valueOf(transL);
                    String mmdd = unique.substring(4, 8);
                    String mmdd_stanvalue = mmdd + stanvalue_req;
                    String ISOurl = url;
                    // String ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+saccount+"&CAcc="+daccount+"&amt="+transAmount+"&mob="+Slst.get(3)+"&cusid="+Slst.get(1)+"&ser1="+serl+"&bid=002";
                    //String ISoParameter="flag=3&transid="+trans+"&transamt="+transAmount+"&transtype=001&bcoid="+BCOID+"&stan="+stanvalue+"&srcmobile="+Slst.get(4)+"&dstmobile="+Dlst.get(4)+"&acctype=1&dstacctype=1&bid="+subk.getSubkBankID()+"&username=administrator&password=uniphore&authkey=Kvifnzo";
                    transAmount = transAmount;
                    transAmountP = transAmount + "00";
                    logger.info("transAmount with PAISA :" + transAmount);
                    String ISoParameter = null;

                    //	 ISoParameter="flag=3&stn="+stanvalue_req+"&acc="+saccount+"&MMDDhhmmss="+unique.substring(4, 14)+"&hhmmss="+unique.substring(8, 14)+"&MMDD="+unique.substring(4, 8)+"&rrn="+mmdd_stanvalue+"&DAcc="+daccount+"&CAcc="+saccount+"&amt="+transAmount+"&mob="+Slst.get(4)+"&cusid="+Slst.get(3)+"&ser1="+stanvalue+"&bid="+subk.getSubkBankID()+"&tid="+transL+"&username=administrator&password=uniphore&authkey=Kvifnzo";


                    //   ISoParameter = "flag=3&stn=" + stanvalue_req + "&acc=" + saccount + "&MMDDhhmmss=" + unique.substring(4, 14) + "&hhmmss=" + unique.substring(8, 14) + "&MMDD=" + unique.substring(4, 8) + "&rrn=" + mmdd_stanvalue + "&DAcc=" + saccount + "&CAcc=" + daccount + "&amt=" + transAmountP + "&mob=" + Slst.get(4) + "&cusid=" + Slst.get(3) + "&ser1=BASXFTR&bid=" + subk.getSubkBankID() + "&tid=" + transL + "&username=administrator&password=uniphore&authkey=Kvifnzo";
                    ISoParameter = "flag=3&stn=" + stanvalue_req + "&acc=" + saccount + "&MMDDhhmmss=" + unique.substring(4, 14)
                            + "&hhmmss=" + unique.substring(8, 14) + "&MMDD=" + unique.substring(4, 8) + "&rrn=" + mmdd_stanvalue + "&DAcc="
                            + saccount + "&CAcc=" + daccount + "&amt=" + transAmountP + "&mob=" + source + "&cusid=" + subk.getSubkCusID() + "&transtype=" + serviceType
                            + "&ser1=BASXFTR&bid=" + subk.getSubkBankID() + "&tid=" + transL + "&username="+username+"&password="+password+"&authkey="+authKey;

                    //Code to get year.
                    String year = new SimpleDateFormat("yyyy").format(new java.util.Date());
                    ISoParameter = ISoParameter + "&yyyy=" + year + "&bcoid=" + BCOID;


                    //Code for DE-42.. By Ramakrishna
                    if (subk.getSubkBankID().equalsIgnoreCase("001")) {
                        String villageid = "";
                        try {
                            villageid = String.valueOf(tDao.getBcoVillageId(BCOID));
                        } catch (Exception e) {
                            e.printStackTrace();
                            logger.error("Exception:" + e.getMessage());
                        }
                        String bcovillids = BCOID + "|" + villageid;
                        System.out.println("bcovillids:" + bcovillids);
                        ISoParameter = ISoParameter + "&bcovillids=" + bcovillids;
                    }

                    System.out.println("### Req url:" + ISoParameter);
                    logger.info("ISO Parameter" + ISoParameter);
                    String ISOMappingXMLCBS = hitMappingServer(ISOurl, ISoParameter);
                    if (ISOMappingXMLCBS.equalsIgnoreCase("MappingServerError")) {
                        logger.info("MappingServerError");
                        logger.info("*****************END*****************");
                        uf1.setTransID(TransID);
                        uf1.setTranIDStatus("FAIL");
                        hDao.mergeAndFlush(uf1);
                        return mapping.findForward("MappingServerError");
                    }
                    logger.info("Mapping XML CBS " + ISOMappingXMLCBS);
                    LinkedList ISOSlst = ISO_Response(ISOMappingXMLCBS);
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
                    isoResp.put("TransNumber", TransID);
                    isoResp.put("SRCMobile", source);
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
//                        isoResp.put("FloatFlag", "1");
//                    } else {
//                        isoResp.put("FloatFlag", "0");
//                    }
                    isoResp.put("FloatFlag", "0");
                    isoResp.put("currentFloat", currentFloat);
                    isoResp.put("BCOID", BCOID);

                    logger.info("ISO response parameters inserting into DB:" + isoResp);
                    ids = new ISO_DetailsStoreDao(isoResp);
                    boolean isoRespReslt = ids.insertIsoResponse();
                    logger.info("ISO response inserting status:" + isoRespReslt);

                    if (ResCode != null && ResCode.equalsIgnoreCase("00")) {
                        boolean rslt = tDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                        if (!rslt) {
                            logger.info("Float Updation Attempt 1 failed");
                            rslt = tDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                            if (!rslt) {
                                logger.info("Float Updation Attempt 2 failed");
                                rslt = tDao.updateBcoFloat(BCOID, Constants.DEC_FLOAT_FLAG, depositAmount, "NO", TransID, "", "", "", "", "");
                                if (!rslt) {
                                    logger.info("Float Updation Attempt 3 failed");
                                    ResCode = "S5";
                                    String reason = tDao.getReason();
                                    logger.info("Reason:" + reason);
                                    depositForm.setReason(reason);
                                    depositForm.setStatus(ResCode);
//                                transactionForm1.setTransStatus("FAIL");
//                                hDao.mergeAndFlush(transactionForm1);
                                    tDao.updateTransactionStatus(TransID, "Fail", reason);
                                    logger.info("*****************END*****************");
                                    return mapping.findForward("invalid_Txfailed");
                                }
                            }
                        }
                    }


                    if (ResCode.equalsIgnoreCase("00")) {
                        depositForm.setBcoMobile(bcoMobile);
                        depositForm.setBcoID(String.valueOf(BCOID));
                        depositForm.setTransid(trans);
                        depositForm.setCusName(customer_name);
                        depositForm.setTransType("Deposit");
                        depositForm.setTransAMT(transAmount);//transAmount
                        depositForm.setTransDateTime(transactionDatetime);
                        logger.info("Before setting " + serviceProvider);
                        depositForm.setBank(serviceProvider);
                        depositForm.setBalance(Balance);
                        depositForm.setStatus("00");
                        depositForm.setReason("Success");
                        depositForm.setSaccount(dacc);
                        depositForm.setDaccount(dacc);//(saccount);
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
                        transactionForm1.setTransStatus("Success");
                        transactionForm1.setStan(stanvalue);
                        depositForm.setPrizeMoney(prizeMoney);
                        if (serviceChkFlag == true) {
                            transactionForm1.setRemarks("050");
                        } else {
                            transactionForm1.setRemarks("");
                        }
                    } else {
                        depositForm.setBcoMobile(bcoMobile);
                        depositForm.setBcoID(String.valueOf(BCOID));
                        depositForm.setTransid(trans);
                        depositForm.setCusName(customer_name);
                        depositForm.setTransType("Deposit");
                        depositForm.setTransAMT(transAmount);//transAmount
                        depositForm.setTransDateTime(transactionDatetime);
                        depositForm.setBank(serviceProvider);
                        depositForm.setBalance(Balance);
                        depositForm.setStatus("30");
                        depositForm.setReason("FAIL");
                        depositForm.setSaccount(dacc);
                        depositForm.setDaccount(dacc);//(saccount);
                        transactionForm1.setBcoID(BCOID);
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
                        transactionForm1.setStan(stanvalue);
                    }


                    try {
                        if (serviceProvider.equalsIgnoreCase("KB") && ResCode.equalsIgnoreCase("UNI9999")) {
                            long stanvalue1 = 0;
                            stanvalue1 = sDao.getStan(subk.getSubkBankID());// GetUpdateStan.getStan(session_subk, application_name, subk.getSubkBankID());
                            logger.info("Reversal STAN value:" + stanvalue1);
                            String stanvalue1_req1 = String.valueOf(stanvalue1);
                            String unique1 = formatter.format(new java.sql.Timestamp(today.getTime()));
                            String mmdd1 = unique1.substring(4, 8);
                            String mmdd_stanvalue1 = mmdd1 + stanvalue1_req1;
                            KBL_AutoReversal_Transaction autoReversal = new KBL_AutoReversal_Transaction();
                            autoReversal.processReversalRequest(TransID, "0", sourceCusMobile, url, serviceType, daccount, saccount, stanvalue_req, stanvalue1_req1, unique, unique1, mmdd_stanvalue1, transAmount, serviceProvider, bankID, String.valueOf(BCOID));
                        }
                    } catch (Exception errstan) {
                        errstan.printStackTrace();
                        logger.error("Exception while processing Reversal" + errstan.getMessage());
                    }



                    if (!ResCode.equalsIgnoreCase("00")) {
                        logger.info("ResponseCode:" + ResCode);
                        String reason = tDao.getResponseCodeMessge(ResCode, serviceProvider);
                        logger.info("Failure Reason:" + reason);
                        depositForm.setReason(reason);
                        depositForm.setStatus(ResCode);
                        transactionForm1.setTransStatus("FAIL");
                        hDao.mergeAndFlush(transactionForm1);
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
                    transactionForm1.setTransType("001");
                    transactionForm1.setCusMob(sourceCusMobile);
                    transactionForm1.setBcoBank(serviceProvider);
                    transactionForm1.setChannel(channel);
                    transactionForm1.setAuthType("FP");
                    transactionForm1.setTransID(transL);
                    transactionForm1.setTransStatus("FAIL");
                    hDao.mergeAndFlush(transactionForm1);
                    logger.error("Ex:" + e.getMessage());
                    logger.error("invalid_Txfailed");
                    e.printStackTrace();
                    logger.info("*****************END*****************");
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
                    hDao.saveAndFlush(claf);
                } catch (Exception limiterr) {
                    logger.info("limiterr  " + limiterr);
                    limiterr.printStackTrace();
                }
                logger.info("valid SUCCESS");
                logger.info("*****************END*****************");
                depositForm.setTransAMT(Integer.toString(Integer.parseInt(transAmount) - prizeMoney));
                return mapping.findForward("valid");
            } //elsf if cbs
            else {
                logger.info("invalid");
                logger.info("*****************END*****************");
                return mapping.findForward("invalid");
            }
        }//try
        catch (Exception err) {
            logger.info("invalid");
            logger.error("err" + err.getMessage());
            err.printStackTrace();
            logger.info("*****************END*****************");
            return mapping.findForward("invalid");
        } finally {
            hDao.closeDBConnections();
            sDao.closeDBConnections();
            tDao.closeDBConnections();
            logger.info("*****************FINALLY -END*****************");
        }
    }//main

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

            // return ResultResponse;
        } catch (Exception ex) {
            return "MappingServerError";


        }


    }

    synchronized public LinkedList Data(String MappingXML) throws Exception {
        String AccountNumber = "";
        String CusomerID = "";
        String NUID = "";
        String Bank_custid = "";
        String Customer_mobile = "";
        String Customer_address = "";
        String Customer_name = "";
        DocumentBuilder dbf = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        InputSource is = new InputSource();
        is.setCharacterStream(new StringReader(MappingXML));
        Document doc = dbf.parse(is);
        NodeList nodes = doc.getElementsByTagName("customer");
        logger.info("nodes" + nodes.item(0));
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
            } catch (Exception ee) {
                NodeList CAf60 = element.getElementsByTagName("field60");
                line = (Element) CAf60.item(0);
                logger.info("Field60: " + getCharacterDataFromElement(line));
                Field60 = getCharacterDataFromElement(line);
                parse.add(Field60);
            }


            // parse = AccountNumber+Sepe+CusomerID+Sepe+NUID+Sepe+Bank_custid+Sepe+Customer_mobile+Sepe+Name0+Sepe+Value0+Sepe+Index0+Sepe;
        }
        return parse;

    }
}
