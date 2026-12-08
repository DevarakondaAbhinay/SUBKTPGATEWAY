/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.PaypointMTDao;
import com.subk.form.PaypointMTBenificiaryForm;
import com.subk.form.PaypointMTForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.HttpRequestHandler2;
import com.subk.util.MyException;
import com.subk.util.ParseInputStream;
import com.subk.util.PaypointMTConstants;
import com.subk.util.PaypointMTRequestResponse;
import com.subk.xml.PaypointMTParser;
import com.uniphore.util.ResourceBundleObject;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class PaypointMTprocessor {

    private ResourceBundle rb;

    public PaypointMTprocessor() throws Exception {

        rb = ResourceBundleObject.getInstance();
    }
    private Logger logger = Logger.getLogger(PaypointMTprocessor.class);

    public String getCustomerStatus(String bcoMobile, String cusMobile) {
        PaypointMTForm pForm = new PaypointMTForm();
        pForm.setBcoMobile(bcoMobile);
        pForm.setCusMobileNo(cusMobile);
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setServiceType("Customer Status");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.GetCustomerStatus_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getCustomerStatusRequest(cusMobile);
            logger.info("Get customer status xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);


            logger.info("Response:" + respMap);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            pForm.setRefNo(refNo);
            if (status == null || !status.equalsIgnoreCase("Success")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");

                String cardBalance = respMap.get("CardBalance");
                logger.info("card Balance:" + cardBalance);
                pForm.setCardBalance(cardBalance);

                String customerName = respMap.get("CustomerName");
                logger.info("Customer Name:" + customerName);
                pForm.setCusName(customerName);

                String emailID = respMap.get("EmailID");
                logger.info("EmailID:" + emailID);
                pForm.setCusEmailId(emailID);

                String mobileNo = respMap.get("MobileNo");
                logger.info("MobileNo:" + mobileNo);
                pForm.setCusMobileNo(mobileNo);

                String cardStatus = respMap.get("CardStatus");
                logger.info("cardStatus:" + cardStatus);
                pForm.setCardStatus(cardStatus);

                String kycTypeName = respMap.get("KYCTypeName");
                logger.info("kycTypeName:" + kycTypeName);
                pForm.setKycTypeName(kycTypeName);


            }
            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String registerCustomer(String bcoMobile, String cusMobile, String cusTitle, String cusName, String dob) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setServiceType("Register customer");
        pForm.setCusMobileNo(cusMobile);
        pForm.setCusTitle(cusTitle);
        pForm.setCusName(cusName);
        pForm.setCusDOB(dob);
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");
            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.RegisterCustomer_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getRegisterCustomerRequest(cusMobile, cusTitle, cusName, dob);
            logger.info("Register customer xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);
            logger.info("Response:" + respMap);

            pForm.setRefNo(refNo);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");
            }

            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String verifyCustomerOTP(String bcoMobile, String cusMobile, String verificationCode) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setServiceType("Verifiy Customer OTP");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.VerifyCustomerOTP_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getVerifyCustomerOTPRequest(cusMobile, verificationCode);
            logger.info("Verifiy customer otp request xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);
            logger.info("Response:" + respMap);

            pForm.setRefNo(refNo);

            String status = respMap.get("Status");
            logger.info("Status:" + status);
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");
            }

            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String regenerateCustomerOTP(String bcoMobile, String cusMobile) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setCusMobileNo(cusMobile);
        pForm.setServiceType("Regenerate Customer OTp");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");
            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.RegenerateCustomerOTP_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getRegenerateCustomerOTPRequest(cusMobile);
            logger.info("Regenerate customer otp request xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);
            logger.info("Response:" + respMap);

            pForm.setRefNo(refNo);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");
            }

            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String getBeneficiaryList(String bcoMobile, String cusMobile) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setCusMobileNo(cusMobile);
        pForm.setServiceType("Benificiary List");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.GetBeneficiaryList_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getBeneficiaryListRequest(cusMobile);
            logger.info("Benificiary List request xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
//            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);
            PaypointMTParser parser = new PaypointMTParser();
            pForm = parser.parseBenificiaryList(is);

            pForm.setRefNo(refNo);
            String status = pForm.getStatus();
            logger.info("Status:" + status);
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = pForm.getErrorNo();
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = pForm.getErrorDesc();
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");
            }

            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String activateDeactivateBeneficiary(PaypointMTBenificiaryForm benForm) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setBenificiaryForm(benForm);
        pForm.setServiceType("Activate Deactivate Benificiary");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.ActivateDeactivateBeneficiary_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getActivateDeactivateBeneficiaryRequest(benForm);
            logger.info("Activate deactivate benificiary request xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);

            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);
            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);
            logger.info("Response:" + respMap);

            pForm.setRefNo(refNo);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");

                String cusMobile = respMap.get("Mobile");
                logger.info("customer Mobile:" + cusMobile);
                pForm.setCusMobileNo(cusMobile);

                PaypointMTBenificiaryForm bForm = new PaypointMTBenificiaryForm();

                String benName = respMap.get("BeneficiaryName");
                logger.info("benificiary Name:" + benName);
                bForm.setBenMobile(benName);

                String benMobile = respMap.get("BeneficiaryMobile");
                logger.info("benificiary Name:" + benMobile);
                bForm.setBenMobile(benMobile);

                String benBankName = respMap.get("BeneficiaryBankName");
                logger.info("benificiary bank Name:" + benBankName);
                bForm.setBenBankName(benBankName);

                String benAcNo = respMap.get("BeneficiaryBankAccNo");
                logger.info("benificiary Ac No:" + benAcNo);
                bForm.setBenBankAccNo(benAcNo);

                String benIFSCCode = respMap.get("BeneficiaryIFSCCode");
                logger.info("benificiary IFSC code:" + benIFSCCode);
                bForm.setBenIFSCCode(benIFSCCode);


                String branchName = respMap.get("BeneficiaryBranchName");
                logger.info("benificiary branch Name:" + branchName);
                bForm.setBenBranchName(branchName);

                String benStatus = respMap.get("BeneficiaryStatus");
                logger.info("benificiary Status:" + benStatus);
                bForm.setBenStatus(benStatus);

                pForm.setBenificiaryForm(benForm);

            }

            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String getBankList(String bcoMobile) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setServiceType("Bank List");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.GetBankList_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getBankListRequest();
            logger.info("Get bank list request xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);


            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);



            PaypointMTParser parser = new PaypointMTParser();
            pForm = parser.parseBanksList(is);

            pForm.setRefNo(refNo);
            String status = pForm.getStatus();
            logger.info("Status:" + status);
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = pForm.getErrorNo();
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = pForm.getErrorDesc();
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");
            }
            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);


        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String getIFSCCode(String bcoMobile, String bankName, String state, String city, String branch) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setBankName(bankName);
        pForm.setCity(city);
        pForm.setBranchName(branch);
        pForm.setServiceType("IFSC code");
        pForm.setRefNo(refNo);
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.GetIFSCCode_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getIFSCCodeRequest(bankName, state, city, branch);
            logger.info("Get ifsccode request xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);


            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);


            PaypointMTParser parser = new PaypointMTParser();
            pForm = parser.parseIFSCCode(is);

            pForm.setRefNo(refNo);
            String status = pForm.getStatus();
            logger.info("Status:" + status);
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = pForm.getErrorNo();
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = pForm.getErrorDesc();
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {
                pForm.setStatus("00");
                pForm.setReason("Success");
            }
            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String submitPaymentDetails(String bcoMobile, String cusMobile, String tpin, String transAmt, String transMode, PaypointMTBenificiaryForm benForm) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String transType = Constants.PAYPOINT_MT;
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setCusMobileNo(cusMobile);
        pForm.setAmount(transAmt);
        pForm.setTransMode(transMode);
        pForm.setBenificiaryForm(benForm);
        pForm.setServiceType("Remittance");
        pForm.setRefNo(refNo);
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.SubmitPaymentDetails_URL;
            url = "http://" + ip + url;


            pDao = new PaypointMTDao();
            int bcoId = pDao.getBcoId(bcoMobile);


            float totalCom = 10f;
            float subkComm = 0f;
            float spComm = 0f;
            float bcFee = totalCom + 15;
            float totalAmt = 0f;


            long transId = pDao.saveTransactionDetails(bcoId, Integer.valueOf(transAmt), transType, cusMobile, totalCom, "Inprocess", null, subkComm, spComm);
            if (transId == 0) {
                pForm.setStatus("S5");
                pForm.setReason(pDao.getReason());
                return pForm.formTPResponse();
            }


            String xmlRequest = new PaypointMTRequestResponse().getSubmitPaymentDetailsRequest(transId + "", cusMobile, tpin, transAmt, transMode, benForm);
            logger.info("Get submit payment details xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);

            flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(transAmt), transId, "Transation amount");
            logger.info("Float update Status:" + flag);
            if (!flag) {
                flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(transAmt), transId, "Transation amount");
                logger.info("Float update Status:" + flag);
                if (!flag) {
                    flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(transAmt), transId, "Transation amount");
                    logger.info("Float update Status:" + flag);
                }
            }
            if (!flag) {
                pForm.setStatus("S5");
                pForm.setReason(pDao.getReason());
                return pForm.formTPResponse();
            }



            float totaCo = new BigDecimal(totalCom).floatValue();

            flag = pDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, totaCo, transId, "Commision amount");
            logger.info("Commision update Status:" + flag);





            HashMap<String, String> respMap = null;
            try {
                HttpRequestHandler2 http = new HttpRequestHandler2();
                InputStream is = http.HttpRequestHandle(url, xmlRequest);
                respMap = new ParseInputStream().parseByDom2(is);
                logger.info("Response:" + respMap);
            } catch (Exception e) {
                logger.error(MyException.getExceptionLog(e));
                respMap = new HashMap<String, String>();
                respMap.put("Status", "Success");
            }


            pForm.setRefNo(refNo);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            String errorDesc = null;
            String paypointTransId = null;
            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);

                //Commission amount reversal
                flag = pDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, totaCo, transId, "Commision amount reversal");
                logger.info("Commision update Status:" + flag);

                //transaction amount reversal

                flag = pDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmt), transId, "Transaction amount reversal");
                logger.info("Float update Status1:" + flag);
                if (!flag) {
                    flag = pDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmt), transId, "Transaction amount reversal");
                    logger.info("Float update Status2:" + flag);
                    if (!flag) {
                        flag = pDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, Float.valueOf(transAmt), transId, "Transaction amount reversal");
                        logger.info("Float update Status3:" + flag);
                    }
                }
            } else {
                status = "Success";
                pForm.setStatus("00");
                pForm.setReason("Success");

                paypointTransId = respMap.get("MTRequestNo");
                logger.info("Paypoint trans Id:" + paypointTransId);
                pForm.setSpTransId(paypointTransId);

                String amount = respMap.get("TransferAmount");
                logger.info("Trans Amount:" + amount);
                pForm.setAmount(amount);


                String interfaceTranNo = respMap.get("InterfaceTranNo");
                logger.info("Trans id:" + interfaceTranNo);


                pForm.setTransId(transId + "");
                pForm.setTransCharge(String.format("%.2f", bcFee));
                String totamt = String.format("%.2f", bcFee + Float.valueOf(amount));
                pForm.setTotalAmount(totamt);

                pForm.setTransId(interfaceTranNo);

            }
            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

            pDao.updateTransactionStatus(transId, paypointTransId, status, errorDesc);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String getTransactionStatus(String bcoMobile, String cusMobile, String mtRequestNo) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setSpTransId(mtRequestNo);
        pForm.setServiceType("Transaction status");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.GetTransactionStatus_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().getTransactionStatusRequest(cusMobile, mtRequestNo);
            logger.info("Get Transaction status xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);


            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);

            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);

            pForm.setRefNo(refNo);
            logger.info("Response:" + respMap);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            String reason = respMap.get("Msg");
            logger.info("reason:" + reason);




            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {

                String transId = respMap.get("InterfaceTranNo");
                logger.info("TransId:" + transId);
                pForm.setTransId(transId);

                String spTransId = respMap.get("RequestNo");
                logger.info("TransId:" + spTransId);
                pForm.setSpTransId(spTransId);


                String custName = respMap.get("SenderName");
                logger.info("custName:" + custName);
                pForm.setCusName(custName);

                String custMobile = respMap.get("SenderMobileNo");
                logger.info("custMobile:" + custMobile);
                pForm.setCusMobileNo(custMobile);

                String transStatus = respMap.get("Status");
                logger.info("transStatus:" + transStatus);
                pForm.setReason(transStatus);


                String benName = respMap.get("ReceiverName");
                logger.info("benName:" + benName);
                pForm.setBenName(benName);

                String bankName = respMap.get("BankName");
                logger.info("BankName:" + bankName);
                pForm.setBankName(bankName);

                String branchName = respMap.get("BranchName");
                logger.info("branchName:" + branchName);
                pForm.setBranchName(branchName);


                pForm.setStatus("00");
                pForm.setReason("Success");
            }


            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }

    public String resetWalletPIN(String bcoMobile, String cusMobile) {
        PaypointMTForm pForm = new PaypointMTForm();
        final String refNo = DateTimeUtil.getDateTimeMillisec();
        pForm.setRefNo(refNo);
        pForm.setServiceType("Reset Wallet Pin");
        PaypointMTDao pDao = null;
        try {
            String ip = rb.getString("Paypoint_MoneyTransfer_Axis2_IP");

            if (ip == null) {
                pForm.setStatus("S5");
                pForm.setReason("Paypoint MoneyTransfer ip not configured");
                return pForm.formTPResponse();
            }
            String url = PaypointMTConstants.ResetWalletPIN_URL;
            url = "http://" + ip + url;
            String xmlRequest = new PaypointMTRequestResponse().resetWalletPIN(cusMobile);
            logger.info("Request xml:" + xmlRequest);

            pDao = new PaypointMTDao();
            boolean flag = pDao.savePaypointRequestAudit(pForm);
            logger.info("Request details save status:" + flag);


            HttpRequestHandler2 http = new HttpRequestHandler2();
            InputStream is = http.HttpRequestHandle(url, xmlRequest);

            HashMap<String, String> respMap = new ParseInputStream().parseByDom2(is);

            pForm.setRefNo(refNo);
            logger.info("Response:" + respMap);
            String status = respMap.get("Status");
            logger.info("Status:" + status);
            String reason = respMap.get("Msg");
            logger.info("reason:" + reason);




            if (status != null && status.equalsIgnoreCase("Fail")) {
                String errorNo = respMap.get("ErrorNo");
                logger.info("Error No:" + errorNo);
                pForm.setErrorNo(errorNo);
                pForm.setStatus(errorNo);
                String errorDesc = respMap.get("ErrorDesc");
                logger.info("Error Desc:" + errorDesc);
                pForm.setErrorDesc(errorDesc);
                pForm.setReason(errorDesc);
            } else {

                String response = respMap.get("Response");
                logger.info("transStatus:" + response);
                pForm.setReason(response);
                pForm.setErrorDesc(response);
                pForm.setStatus("00");
            }


            flag = pDao.savePaypointResponseAudit(pForm);
            logger.info("Response details save status:" + flag);

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            pForm.setStatus("S5");
            pForm.setReason("Unable to process");

        } finally {
            if (pDao != null) {
                pDao.closeDBConnections();
            }
        }
        return pForm.formTPResponse();
    }
}
