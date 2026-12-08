/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.HibernateDAO;
import com.subk.dao.InitialDepositDao;
import com.subk.form.InitialDepositDetailsForm;
import com.subk.form.InitialDepositForm;
import com.subk.util.Constants;
import com.subk.util.ParseInputStream;
import com.subk.validator.Validations;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.forms.TransactionDetailsForm;
import com.uniphore.log.Log;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;

/**
 *
 * @author Ramakrishna-IT
 */
public class InitialDeposit_RefundAction extends org.apache.struts.action.Action {

    /* forward name="success" path="" */
    private static final String SUCCESS = "success";
    Log log = new Log();
    Logger logger;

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


        logger = log.getLogger(InitialDeposit_RefundAction.class);

        logger.info("################## InitialDeposit_RefundAction ##########################3");

        InitialDepositForm refundDetails = (InitialDepositForm) form;
        HibernateDAO hDao = new HibernateDAO();
        InitialDepositDao iDao = new InitialDepositDao();
        try {


            InputStream is = request.getInputStream();
            ParseInputStream pis = new ParseInputStream();
            HashMap hm = pis.parseByDom(is);


            refundDetails.initializeProperties(hm);

            request.setAttribute("form", refundDetails);

            String bcoMobileNo = refundDetails.getBcoMobileNo();
            String bcoPin = refundDetails.getBcoPin();
            String customerMobileNo = refundDetails.getCustomerMobileNo();
            String accType = refundDetails.getAccType();
            //  String amount=refundDetails.getAmount();
            String serviceType = refundDetails.getServiceType();
            //  String transType=refundDetails.getTransType();
            String serviceProvider = refundDetails.getServiceProvider();

            String bioData = refundDetails.getBioData();

            logger.info("bcoMobileNo:" + bcoMobileNo);
//            logger.info("bcoPin:" + bcoPin);
            logger.info("customerMobileNo:" + customerMobileNo);
            logger.info("accType:" + accType);
            //   logger.info("amount:" + amount);
            logger.info("serviceType:" + serviceType);
            //  logger.info("transType:" + transType);
            logger.info("serviceProvider:" + serviceProvider);

            System.out.println("FP:" + bioData);

            if (bcoMobileNo == null) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Missing Bco SubkID ");
                return mapping.findForward("TRANSACTION_FAILED");
            } else if (bcoPin == null) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Missing Bco Pin");
                return mapping.findForward("TRANSACTION_FAILED");
            } else if (customerMobileNo == null) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Missing Customer SubkID ");
                return mapping.findForward("TRANSACTION_FAILED");
            } else if (accType == null) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Missing Account type ");
                return mapping.findForward("TRANSACTION_FAILED");
            } else if (serviceType == null) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Missing Service Type ");
                return mapping.findForward("TRANSACTION_FAILED");
            } else if (!serviceType.equalsIgnoreCase(Constants.initialDepositRefund_Type)) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Invalid Service type");
                return mapping.findForward("TRANSACTION_FAILED");
            } else if (bioData == null) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Missing FP data");
                return mapping.findForward("TRANSACTION_FAILED");
            }


            logger.info("All the parameters are supplied");



            int bcoID = 0;


            Validations validations = new Validations();

            HashMap bcValidationHM = validations.validateBCProfile(bcoMobileNo, bcoPin);
            logger.info("Validation response of bco_profile:" + bcValidationHM);
            String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(bcVStatus)) {
                refundDetails.setStatus(bcVStatus);
                refundDetails.setReason(String.valueOf(bcValidationHM.get("REASON")));
                return mapping.findForward("TRANSACTION_FAILED");

            }


            BCOLoginForm bcoDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobileNo);
            bcoID = bcoDetails.getBcoID();
            serviceProvider = bcoDetails.getBcoBank();
            String empID = bcoDetails.getEmpID();

            logger.info("bc bank:" + serviceProvider);

            refundDetails.setBcoID(bcoID);
            refundDetails.setServiceProvider(serviceProvider);






            //Code to check customer profile

            String respCode;
            String respMsg;
            //  ResponseCodeMessage rcm=new ResponseCodeMessage("SUBK");

            if (customerMobileNo == null || customerMobileNo.length() < 10) {
                respCode = "S6";
                respMsg =iDao.getResponseCodeMessge(respCode, "SUBK");
                refundDetails.setStatus(respCode);
                refundDetails.setReason(respMsg);
                return mapping.findForward("TRANSACTION_FAILED");
            }
            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, customerMobileNo);
            String cusBank = cdaf.getBankAssociated();
            logger.info("Customer bank:" + cusBank);
            if (cusBank == null) {
                respCode = "S9";
                respMsg = iDao.getResponseCodeMessge(respCode, "SUBK");
                refundDetails.setStatus(respCode);
                refundDetails.setReason(respMsg);
                return mapping.findForward("TRANSACTION_FAILED");
            }


            if (!serviceProvider.equalsIgnoreCase(cusBank)) {

                respCode = "S10";
                respMsg = iDao.getResponseCodeMessge(respCode, "SUBK");
                refundDetails.setStatus(respCode);
                refundDetails.setReason(respMsg);
                return mapping.findForward("TRANSACTION_FAILED");
            }

            if (cdaf.getIsFPCaptured() == null || !("YES".equalsIgnoreCase(cdaf.getIsFPCaptured()))) {
                respCode = "S12";
                respMsg = iDao.getResponseCodeMessge(respCode, "SUBK");
                refundDetails.setStatus(respCode);
                refundDetails.setReason(respMsg);
                return mapping.findForward("TRANSACTION_FAILED");
            }
            if (serviceProvider.equalsIgnoreCase("CLAB")) {
                String cusHubID = cdaf.getHubID();
                String bcHubID = bcoDetails.getHubID();

                if (bcHubID == null) {
                    respCode = "S22";
                    respMsg =iDao.getResponseCodeMessge(respCode, "SUBK");
                    refundDetails.setStatus(respCode);
                    refundDetails.setReason(respMsg);
                    return mapping.findForward("TRANSACTION_FAILED");
                }
                if (cusHubID == null) {
                    respCode = "S23";
                    respMsg = iDao.getResponseCodeMessge(respCode, "SUBK");
                    refundDetails.setStatus(respCode);
                    refundDetails.setReason(respMsg);
                    return mapping.findForward("TRANSACTION_FAILED");
                }

                if (!bcHubID.equalsIgnoreCase(cusHubID)) {
                    respCode = "S24";
                    respMsg =iDao.getResponseCodeMessge(respCode, "SUBK");
                    refundDetails.setStatus(respCode);
                    refundDetails.setReason(respMsg);
                    return mapping.findForward("TRANSACTION_FAILED");
                }


            }




            refundDetails.setBcoID(bcoID);
            refundDetails.setServiceProvider(serviceProvider);




            HashMap serviceDownHM = validations.validateSeviceDown(Constants.initialDepositRefund_Type, serviceProvider);
            logger.info("Validation response of Service_down:" + serviceDownHM);
            String serviceDownStatus = String.valueOf(serviceDownHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(serviceDownStatus)) {
                refundDetails.setStatus(serviceDownStatus);
                refundDetails.setReason(String.valueOf(serviceDownHM.get("REASON")));
                return mapping.findForward("TRANSACTION_FAILED");

            }




            HashMap inprocessHM = validations.validateCheckInprocess(customerMobileNo, bcoID);
            logger.info("Validation response of Checkinprocess:" + inprocessHM);
            String inprocessResp = String.valueOf(inprocessHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(inprocessResp)) {
                refundDetails.setStatus(inprocessResp);
                refundDetails.setReason(String.valueOf(inprocessHM.get("REASON")));
                return mapping.findForward("TRANSACTION_FAILED");
            }


            HashMap fpRespHM = validations.validateFingerPrint(customerMobileNo, bioData);
            logger.info("Validation of finger print data response:" + fpRespHM);
            String fpValidationResp = String.valueOf(fpRespHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(fpValidationResp)) {
                refundDetails.setStatus(fpValidationResp);
                refundDetails.setReason(String.valueOf(fpRespHM.get("REASON")));
                return mapping.findForward("TRANSACTION_FAILED");
            }



            //Code to load Initial Deposit details

            InitialDepositDetailsForm iddetails = iDao.getInitialDepositDetails(customerMobileNo, accType);

            if (iddetails == null) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Details not found");
                return mapping.findForward("TRANSACTION_FAILED");
            }

            String refundStatus = iddetails.getRefundStatus();
            logger.info("Refund status:" + refundStatus);
            if ("YES".equalsIgnoreCase(refundStatus)) {
                logger.info("Amount is already refunded");
                refundDetails.setStatus("S5");
                refundDetails.setReason("Amount is already refunded");
                return mapping.findForward("TRANSACTION_FAILED");
            }



            String accountStatus = iddetails.getAcStatus();
            logger.info("Account Status:" + accountStatus);


            MessageResources messageResources = getResources(request);
            String rejAccStatus = messageResources.getMessage("ID_REFUND_ACCOUNT_STATUS");
            logger.info("Account status for Refund should be :" + rejAccStatus);

            if (rejAccStatus == null || "".equalsIgnoreCase(rejAccStatus)) {
                refundDetails.setStatus("S5");
                refundDetails.setReason("Account status for Refund is not set");
                return mapping.findForward("TRANSACTION_FAILED");
            }

            if (!rejAccStatus.equalsIgnoreCase(accountStatus)) {

                respCode = "S25";
                respMsg =iDao.getResponseCodeMessge(respCode, "SUBK");

                logger.info("Response:" + respMsg);
                refundDetails.setStatus(respCode);
                refundDetails.setReason(respMsg);
                return mapping.findForward("TRANSACTION_FAILED");
            }

            //  String amount=iddetails.getAmount()

            int amountI = iddetails.getAmount();
            refundDetails.setAmount(String.valueOf(amountI));

            logger.info("Initial Deposit amount is :" + amountI);
            logger.info("Deposited date is :" + iddetails.getDepositDateTime());


            HashMap floatValidationHM = validations.validateBCOFloat(bcoID, amountI, "INC");
            logger.info("Validation response of bco_float:" + floatValidationHM);
            String floatVStatus = String.valueOf(floatValidationHM.get("STATUS"));
            if (!"00".equalsIgnoreCase(floatVStatus)) {
                refundDetails.setStatus(floatVStatus);
                refundDetails.setReason(floatValidationHM.get("REASON").toString());
                return mapping.findForward("TRANSACTION_FAILED");
            }




            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssSSS");;
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyyMMddHHmmss");
            java.util.Date today = new java.util.Date();

            String unique = formatter.format(new java.sql.Timestamp(today.getTime()));


            logger.info(unique);

            String transactionDatetime = formatter1.format(new java.sql.Timestamp(today.getTime()));
            refundDetails.setTransDateTime(transactionDatetime);
            // refundDetails.setServiceProvider(serviceProvider);


            TransactionDetailsForm transForm = new TransactionDetailsForm();



            transForm.setBcoID(bcoID);
            transForm.setTransType(Constants.initialDepositRefund_Type);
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
            Long transID = (Long) hDao.saveAndFlush(transForm);
            logger.info("InitialDeposit details are successfully inserted in Transaction_Details table; ID:" + transID);
            iddetails.setRefundStatus("YES");
            iddetails.setTransID(transID);
            hDao.mergeAndFlush(iddetails);

            refundDetails.setTransid(String.valueOf(transID));



            /*      BCOFloatForm bcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(bcoID));
             float previousFloat = bcoFloat.getLastFloatAmount();
             float currentFloat = bcoFloat.getCurrentFloatAmount();
             logger.info("BC float details:");
             logger.info("Previous float1:" + previousFloat);
             logger.info("Current float1:" + currentFloat);
             previousFloat = currentFloat;
             currentFloat = currentFloat + amountI;
             logger.info("Updated BC float details:");
             logger.info("Previous float2:" + previousFloat);
             logger.info("Current float2:" + currentFloat);
             bcoFloat.setLastFloatAmount(previousFloat);
             bcoFloat.setCurrentFloatAmount(currentFloat);
             bcoFloat.setLastTransID(transID);
             bcoFloat.setUpdatedDateTime(transactionDatetime);
             hDao.saveAndFlush(bcoFloat);
             String faquery = "insert into Float_Audit (Trans_ID, PreviousFloat_Amount,CurrentFloat_Amount)values (" + transID + "," + previousFloat + "," + currentFloat + ")";
             Connection con = session_subk.connection();
             Statement stmt = con.createStatement();
             int result = stmt.executeUpdate(faquery);
             logger.info("Number of records inserted into Float_Audit table:" + result);
             */
            String floatFlag = Constants.INC_FLOAT_FLAG;
            String remarks = "Initial Deposit Refund";
            boolean floatUpdateFlag = iDao.updateBcoFloat(bcoID, floatFlag, amountI, transID, remarks);
            logger.info("Float update status:" + floatUpdateFlag);
            refundDetails.setStatus("00");
            refundDetails.setReason("SUCCESS");
            return mapping.findForward("SUCCESS");
        } catch (Exception e) {
            String respCode = "S5";
            logger.error("Exception occured in InitialDepositAction-execute():" + e.getMessage());
            String respMsg =iDao.getResponseCodeMessge(respCode, "SUBK");
            refundDetails.setStatus(respCode);
            refundDetails.setReason(respMsg);
            return mapping.findForward("TRANSACTION_FAILED");
        }finally{
            iDao.closeDBConnections();
            logger.info("--------------END -----------------");
        }




    }
}
