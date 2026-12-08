/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.InitialDepositDao;
import com.subk.dao.StanDao;
import com.subk.form.InitialDepositDetailsForm;
import com.subk.form.InitialDepositForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.validator.Validations;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.TransactionDetailsForm;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.HashMap;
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
public class InitialDepositAction extends Action {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    org.apache.log4j.Logger logger;
    final String RESPONSE = "SUCCESS";

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {



        logger = log.getLogger(InitialDepositAction.class);
        logger.info("################ InitialDepositAction #################");

        HibernateDAO hDao = new HibernateDAO();
        StanDao sDao = new StanDao();
        InitialDepositDao initDao = new InitialDepositDao();

        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");;
        SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
        java.util.Date today = new java.util.Date();

        InputStream is = request.getInputStream();
        ParseInputStream pis = new ParseInputStream();
        HashMap reqFields = pis.parseByDom(is);
        logger.info("Input Data:" + reqFields);

        InitialDepositForm depositDetails = (InitialDepositForm) form;
        TransactionDetailsForm transForm = new TransactionDetailsForm();
        request.setAttribute("form", depositDetails);
        
        try {

            depositDetails.initializeProperties(reqFields);

            String bcoMobileNo = depositDetails.getBcoMobileNo();
            String bcoPin = depositDetails.getBcoPin();
            String customerMobileNo = depositDetails.getCustomerMobileNo();
            String accType = depositDetails.getAccType();
            String amount = depositDetails.getAmount();
            String serviceType = depositDetails.getServiceType();
            String transType = depositDetails.getTransType();
            String serviceProvider = depositDetails.getServiceProvider();
            String termType = depositDetails.getTermType();

            logger.info("bcoMobileNo:" + bcoMobileNo);
//            logger.info("bcoPin:" + bcoPin);
            logger.info("customerMobileNo:" + customerMobileNo);
            logger.info("accType:" + accType);
            logger.info("amount:" + amount);
            logger.info("serviceType:" + serviceType);
            logger.info("transType:" + transType);
            logger.info("serviceProvider:" + serviceProvider);
            logger.info("termType:" + termType);



            if (bcoMobileNo == null) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Missing Bco SubkID ");
                return mapping.findForward(RESPONSE);
            } else if (bcoPin == null) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Missing Bco Pin");
                return mapping.findForward(RESPONSE);
            } else if (customerMobileNo == null) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Missing Customer SubkID ");
                return mapping.findForward(RESPONSE);
            } else if (accType == null) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Missing Account type ");
                return mapping.findForward(RESPONSE);
            } else if (amount == null) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Missing Deposit Amount ");
                return mapping.findForward(RESPONSE);
            } else if (serviceType == null) {
                depositDetails.setStatus("S5");
                depositDetails.setReason("Missing Service Type ");
                return mapping.findForward(RESPONSE);
            }

            logger.info("All the parameters are supplied");

            int bcoID = 0;


            Validations validations = new Validations();

            HashMap bcValidationHM = validations.validateBCProfile(bcoMobileNo, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                depositDetails.setStatus(bcVStatus);
                depositDetails.setReason(bcValidationHM.get("REASON").toString());
                return mapping.findForward(RESPONSE);

            }


            /*    HashMap cusValidationHM= validations.validateCustomerProfile(customerMobileNo,bcoMobileNo);
             logger.info("Validation response of cus_profile:"+cusValidationHM);
             String cusVStatus=String.valueOf(cusValidationHM.get("STATUS"));
             if(!"00".equalsIgnoreCase(cusVStatus)){
             depositDetails.setStatus(cusVStatus);
             depositDetails.setReason(cusValidationHM.get("REASON").toString());
             return mapping.findForward("TRANSACTION_FAILED");  
             }
             */




            BCOLoginForm bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobileNo);
            bcoID = bcoDetails.getBcoID();
            serviceProvider = bcoDetails.getBcoBank();
            String empID = bcoDetails.getEmpID();
            logger.info("bc bank:" + serviceProvider);
            depositDetails.setBcoID(bcoID);
            depositDetails.setServiceProvider(serviceProvider);






            //Code to check customer profile

            String respCode;
            String respMsg;
            //  ResponseCodeMessage rcm=new ResponseCodeMessage("SUBK");

            if (customerMobileNo == null || customerMobileNo.length() < 10) {
                respCode = "S6";
                respMsg =initDao.getResponseCodeMessge(respCode, "SUBK");
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }
            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, customerMobileNo);
            String cusBank = cdaf.getBankAssociated();
            logger.info("Customer bank:" + cusBank);
            if (cusBank == null) {
                respCode = "S9";
                respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }


            if (!serviceProvider.equalsIgnoreCase(cusBank)) {

                respCode = "S10";
                respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }

            if (cdaf.getIsFPCaptured() == null || !("YES".equalsIgnoreCase(cdaf.getIsFPCaptured()))) {
                respCode = "S12";
                respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }


            if (serviceProvider.equalsIgnoreCase("CLAB")) {
                String cusHubID = cdaf.getHubID();
                String bcHubID = bcoDetails.getHubID();

                if (bcHubID == null) {
                    respCode = "S22";
                    respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
                    depositDetails.setStatus(respCode);
                    depositDetails.setReason(respMsg);
                    return mapping.findForward(RESPONSE);
                }
                if (cusHubID == null) {
                    respCode = "S23";
                    respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
                    depositDetails.setStatus(respCode);
                    depositDetails.setReason(respMsg);
                    return mapping.findForward(RESPONSE);
                }

                if (!bcHubID.equalsIgnoreCase(cusHubID)) {
                    respCode = "S24";
                    respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
                    depositDetails.setStatus(respCode);
                    depositDetails.setReason(respMsg);
                    return mapping.findForward(RESPONSE);
                }


            }



            HashMap floatValidationHM = validations.validateBCOFloat(bcoID, Float.parseFloat(amount), "DEC");
            logger.info("Validation response of bco_float:" + floatValidationHM);
            String floatVStatus = String.valueOf(floatValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(floatVStatus)) {
                depositDetails.setStatus(floatVStatus);
                depositDetails.setReason(floatValidationHM.get("REASON").toString());
                return mapping.findForward(RESPONSE);
            }




            HashMap serviceDownHM = validations.validateSeviceDown(Constants.initialDeposit_Type, serviceProvider);
            logger.info("Validation response of Service_down:" + serviceDownHM);
            String serviceDownStatus = String.valueOf(serviceDownHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(serviceDownStatus)) {
                depositDetails.setStatus(serviceDownStatus);
                depositDetails.setReason(serviceDownHM.get("REASON").toString());
                return mapping.findForward(RESPONSE);

            }






            HashMap limitRespHM = validations.validateCustomerTxnLimits(serviceProvider, customerMobileNo, bcoID, serviceType);
            logger.info("Validation response of Customer_txions_limits:" + limitRespHM);
            String limitResp = String.valueOf(limitRespHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(limitResp)) {
                depositDetails.setStatus(limitResp);
                depositDetails.setReason(limitRespHM.get("REASON").toString());
                return mapping.findForward(RESPONSE);
            }



            HashMap inprocessHM = validations.validateCheckInprocess(customerMobileNo, bcoID);
            logger.info("Validation response of Checkinprocess:" + inprocessHM);
            String inprocessResp = String.valueOf(inprocessHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(inprocessResp)) {
                depositDetails.setStatus(inprocessResp);
                depositDetails.setReason(inprocessHM.get("REASON").toString());
                return mapping.findForward(RESPONSE);
            }


            HashMap duplicatHM = validations.validateDuplicateInitialDepositRequest(customerMobileNo, accType);
            logger.info("Validation response of Checking Mutiple initial deposit:" + duplicatHM);
            String duplicateStatus = String.valueOf(duplicatHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(duplicateStatus)) {
                depositDetails.setStatus(duplicateStatus);
                depositDetails.setReason(duplicatHM.get("REASON").toString());
                return mapping.findForward(RESPONSE);
            }



            int amountI = Integer.valueOf(amount);

            String unique = formatter.format(new java.sql.Timestamp(today.getTime()));
            logger.info(unique);
            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));

            long stan = sDao.getStan(Constants.CLAB_BANKID);


            depositDetails.setTransDateTime(transactionDatetime);

            InitialDepositDetailsForm iddetails = new InitialDepositDetailsForm();
            iddetails.setCusMobileNo(customerMobileNo);
            iddetails.setAcType(accType);
            iddetails.setAmount(amountI);
            iddetails.setBankName(serviceProvider);
            iddetails.setDepositDateTime(transactionDatetime);
            iddetails.setAcStatus("Process");
            iddetails.setBcoID((long) bcoID);
            iddetails.setStan(stan);

            hDao.saveAndFlush(iddetails);
            logger.info("Initial deposit details are successfully inserted in InitialDeposit_details table");

            try {

                transForm.setBcoID(bcoID);
                transForm.setTransType(Constants.initialDeposit_Type);
                transForm.setUcid(Long.valueOf(unique));
                transForm.setTransAMT(amountI);
                transForm.setTransDateTime(transactionDatetime);
                transForm.setCapDateTime(transactionDatetime);
                transForm.setTransStatus("Success");
                transForm.setCusMob(customerMobileNo);
                transForm.setBcoBank(serviceProvider);
                transForm.setChannel("GPRS");
                transForm.setAuthType("FP");
                transForm.setEmpID(empID);
                transForm.setStan(stan);

                Long transID = (Long) hDao.saveAndFlush(transForm);

                logger.info("InitialDeposit details are successfully inserted in Transaction_Details table; ID:" + transID);

                iddetails.setTransID(transID);
                hDao.mergeAndFlush(iddetails);

                depositDetails.setTransid(String.valueOf(transID));
                /*          
                 BCOFloatForm bcoFloat=(BCOFloatForm) hDao.loadObject(BCOFloatForm.class,Long.valueOf(bcoID));
                 float previousFloat=bcoFloat.getLastFloatAmount();
                 float currentFloat=bcoFloat.getCurrentFloatAmount();
                 logger.info("BC float details:");
                 logger.info("Previous float:"+previousFloat);
                 logger.info("Current float:"+currentFloat);
                 previousFloat=currentFloat;
                 currentFloat=currentFloat-amountI;
                 bcoFloat.setLastFloatAmount(previousFloat);
                 bcoFloat.setCurrentFloatAmount(currentFloat);
                 bcoFloat.setLastTransID(transID);
                 bcoFloat.setUpdatedDateTime(transactionDatetime);
                 hDao.saveAndFlush(bcoFloat);
                 String faquery="insert into Float_Audit (Trans_ID, PreviousFloat_Amount,CurrentFloat_Amount)values ("+transID+","+previousFloat+","+currentFloat+")";   
                 session_subk=ConnectionManager.getCheckHBSession(session_subk, application_name);
                 Connection con= session_subk.connection();
                 Statement stmt= con.createStatement();
                 int result= stmt.executeUpdate(faquery);
                 logger.info("Number of records inserted into Float_Audit table:"+result);
                 */


                if (!initDao.updateBcoFloat(bcoID, Constants.DEC_FLOAT_FLAG, amountI, transID, null)) {
                    depositDetails.setStatus("S5");
                    depositDetails.setReason(initDao.getReason());
                    return mapping.findForward(RESPONSE);
                }



                if (accType.equalsIgnoreCase(Constants.PROD_CODE_RD)) {


                    logger.info("Insrting RD_Cus_Details");
                    /*                  String query = "insert into RD_Cus_Details(Cus_MobileNo,TermType,TermAmt) values ('" + customerMobileNo + "','" + termType + "'," + amountI + ")";
                     logger.info("Query:" + query);
                     session_subk = ConnectionManager.getCheckHBSession(session_subk, application_name);
                     Connection con2 = session_subk.connection();
                     Statement stmt2 = con2.createStatement();
                     int result2 = stmt2.executeUpdate(query);
                     logger.info("Number of records inserted into RD_Cus_Details table:" + result2);
                     */
                    initDao.insertRDCutomerDetails(customerMobileNo, termType, amountI);

                }

                depositDetails.setStatus("00");
                depositDetails.setReason("SUCCESS");

                return mapping.findForward(RESPONSE);


            } catch (Exception e) {
                respCode = "S5";
                logger.error("Exception occured in InitialDepositAction-execute():" + e.getMessage());
                respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
                depositDetails.setStatus(respCode);
                depositDetails.setReason(respMsg);
                return mapping.findForward(RESPONSE);
            }

        } catch (Exception e) {
            String respCode = "S5";
            logger.error("Exception occured in InitialDepositAction-execute():" + e.getMessage());
            String respMsg = initDao.getResponseCodeMessge(respCode, "SUBK");
            depositDetails.setStatus(respCode);
            depositDetails.setReason(respMsg);
            return mapping.findForward(RESPONSE);
        } finally {
            hDao.closeDBConnections();
            sDao.closeDBConnections();
            initDao.closeDBConnections();
            logger.info("Final status:" + depositDetails.getStatus());
            logger.info("Final Reason:" + depositDetails.getReason());
            logger.info("--------------- END ---------------");
        }

    }
}
