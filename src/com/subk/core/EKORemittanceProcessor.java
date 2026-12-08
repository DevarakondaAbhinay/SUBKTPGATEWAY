/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.EKORemittanceDao;
import com.subk.form.EKORemittanceForm;
import com.subk.json.EKORemittanceParser;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.EKOCommisionsWithGSTCal;
import com.subk.util.EKOHttpRequestHandler;
import com.subk.util.MyException;
import com.uniphore.util.ResourceBundleObject;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class EKORemittanceProcessor {

    private ResourceBundle rb;
    private String url;
    private String initiatorId;
    private String developerKey;

    public EKORemittanceProcessor() throws Exception {

        rb = ResourceBundleObject.getInstance();
    }
    private Logger logger = Logger.getLogger(EKORemittanceProcessor.class);

    public String getCustomerStatus(String bcoMobile, String cusMobile) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Get Customer";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            ekoForm.setServiceType(serviceType);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);
            logger.info("Request details update flag:" + flag);
            url = url + "/customers/mobile_number:" + cusMobile + "?initiator_id=" + initiatorId;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);
            String response = new EKOHttpRequestHandler().sendGet(url, headPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String addCustomer(String bcoMobile, String cusMobile, String cusName) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Add Customer";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setName(cusName);
            ekoForm.setServiceType(serviceType);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/customers/mobile_number:" + cusMobile;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("name", cusName);
            bodyPrams.put("initiator_id", initiatorId);

            String response = new EKOHttpRequestHandler().sendPut(url, headPrams, bodyPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String resendAddCustomerdOTP(String bcoMobile, String cusMobile) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Resend Add Customer OTP";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/customers/mobile_number:" + cusMobile + "/otp";
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("initiator_id", initiatorId);

            String response = new EKOHttpRequestHandler().sendPost(url, headPrams, bodyPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String verifyCustomerIdentity(String bcoMobile, String cusMobile, String otp) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Verify customer identity";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/customers/verification/otp:" + otp;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("initiator_id", initiatorId);
            bodyPrams.put("id", cusMobile);
            bodyPrams.put("id_type", "mobile_number");

            String response = new EKOHttpRequestHandler().sendPut(url, headPrams, bodyPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String getBankDetails(String bcoMobile, String bankCode) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Get Bank Details";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setBank_code(bankCode);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/banks?bank_code=" + bankCode + "&initiator_id=" + initiatorId;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


//            HashMap<String, String> bodyPrams = new HashMap<String, String>();
//            bodyPrams.put("initiator_id", initiatorId);
//            bodyPrams.put("id", cusMobile);
//            bodyPrams.put("id_type", "mobile_number");

            String response = new EKOHttpRequestHandler().sendGet(url, headPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String accountNameInfo(String bcoMobile, String cusMobile, String accountNo, String bankCode) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Account Name Info";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setAccount(accountNo);
            ekoForm.setBank_code(bankCode);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            String ubiAcCustomer = rb.getString("EKO_BULK_ACCOUNTVERIFY_CUSTOMER");
            if (ubiAcCustomer == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO-Bulk account verify customer is not configured in property file");
                return ekoForm.formTPResponse();
            }
            if (!cusMobile.equalsIgnoreCase(ubiAcCustomer)) {
                initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
                developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            } else {
                logger.info("Bulk account verify customer");
                initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID_BULK");
                developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey_BULK");
            }

            logger.info("initiatorId:" + initiatorId);

            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/banks/bank_code:" + bankCode + "/accounts/" + accountNo;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("initiator_id", initiatorId);
            bodyPrams.put("customer_id", cusMobile);

            String response = new EKOHttpRequestHandler().sendPost(url, headPrams, bodyPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String addRecipient(String bcoMobile, String cusMobile, String recipientName, String recipientMobile, String accountNo, String ifscCode, String bankCode) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Add recipient";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setRecipient_name(recipientName);
            ekoForm.setRecipient_mobile(recipientMobile);
            ekoForm.setAccount(accountNo);
            ekoForm.setIfsc(ifscCode);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);

            if (ifscCode != null && ifscCode.length() > 0) {
                url = url + "/customers/mobile_number:" + cusMobile + "/recipients/acc_ifsc:" + accountNo + "_" + ifscCode;
            } else {
                url = url + "/customers/mobile_number:" + cusMobile + "/recipients/acc_bankcod:" + accountNo + "_" + bankCode;
            }

            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("initiator_id", initiatorId);
            bodyPrams.put("recipient_name", recipientName);
            bodyPrams.put("mobile", recipientMobile);
            bodyPrams.put("recipient_type", "3");

            String response = new EKOHttpRequestHandler().sendPut(url, headPrams, bodyPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String getAllRecipients(String bcoMobile, String cusMobile) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Get All recipients";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/customers/mobile_number:" + cusMobile + "/recipients?initiator_id=" + initiatorId;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


//            HashMap<String, String> bodyPrams = new HashMap<String, String>();
//            bodyPrams.put("initiator_id", initiatorId);
//            bodyPrams.put("recipient_name", recipientName);
//            bodyPrams.put("mobile", recipientMobile);
//            bodyPrams.put("recipient_type", "3");

            String response = new EKOHttpRequestHandler().sendGet(url, headPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String getRecipient(String bcoMobile, String cusMobile, String recipientId) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Get recipient";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setRecipientId(recipientId);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/customers/mobile_number:" + cusMobile + "/recipients/recipient_id:" + recipientId + "?initiator_id=" + initiatorId;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


//            HashMap<String, String> bodyPrams = new HashMap<String, String>();
//            bodyPrams.put("initiator_id", initiatorId);
//            bodyPrams.put("recipient_name", recipientName);
//            bodyPrams.put("mobile", recipientMobile);
//            bodyPrams.put("recipient_type", "3");

            String response = new EKOHttpRequestHandler().sendGet(url, headPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String deleteRecipient(String bcoMobile, String cusMobile, String recipientId) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Delete recipient";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setRecipientId(recipientId);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/customers/mobile_number:5669023498/recipients/recipient_id:" + recipientId;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


//            HashMap<String, String> bodyPrams = new HashMap<String, String>();
//            bodyPrams.put("initiator_id", initiatorId);
//            bodyPrams.put("recipient_name", recipientName);
//            bodyPrams.put("mobile", recipientMobile);
//            bodyPrams.put("recipient_type", "3");

            String response = new EKOHttpRequestHandler().sendGet(url, headPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String getAllBanks(String bcoMobile) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Get all banks";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setServiceType(serviceType);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();
            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/banks?initiator_id=" + initiatorId;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


//            HashMap<String, String> bodyPrams = new HashMap<String, String>();
//            bodyPrams.put("initiator_id", initiatorId);
//            bodyPrams.put("recipient_name", recipientName);
//            bodyPrams.put("mobile", recipientMobile);
//            bodyPrams.put("recipient_type", "3");

            String response = new EKOHttpRequestHandler().sendGet(url, headPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String doTransaction(String bcoMobile, String cusMobile, String recipientId, String amount, String channel) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Remittance Transaction";
        String transType = Constants.EKO_REMITTANCE;
        EKORemittanceDao ekoDao = null;
        EKOCommisionsWithGSTCal comCal = null;
        String kycStatus = "NON-KYC";
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setCustomerMobileNo(cusMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setRecipientId(recipientId);
            ekoForm.setAmount(amount);
            ekoForm.setChannel(channel);


            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }

            float totalCom = 0f;
            float subkComm = 0f;
            float ekoComm = 0f;
            float bcFee = 0f;
            float totalAmt = 0f;
            try {
// ########################Commented by Subash for new GST calculation#########################
//                EKOCommisionsCal comCal = new EKOCommisionsCal(Float.valueOf(amount));
//
//                if (Integer.valueOf(channel) == 1) {
//                    comCal.calNEFTCommision();
//
//                    float temp1 = Float.valueOf(rb.getString("NEFT_BC_TRANS_FEE1"));
//                    logger.info("NEFT_BC_TRANS_FEE1:" + temp1);
//
//                    float temp2 = Float.valueOf(rb.getString("NEFT_BC_TRANS_FEE2"));
//                    logger.info("NEFT_BC_TRANS_FEE2:" + temp2);
//
//                    temp2 = temp2 * Float.valueOf(amount) / 100;
//                    logger.info("NEFT_BC_TRANS_FEE cal:" + temp2);
//                    if (temp1 > temp2) {
//                        bcFee = temp1;
//                    } else {
//                        bcFee = temp2;
//                    }
//                    logger.info("Final NEFT BC transaction fee:" + bcFee);
//
//                } else if (Integer.valueOf(channel) == 2) {
//                    comCal.calIMPSCommision();
//
//                    float temp1 = Float.valueOf(rb.getString("IMPS_BC_TRANS_FEE1"));
//                    logger.info("IMPS_BC_TRANS_FEE1:" + temp1);
//
//                    float temp2 = Float.valueOf(rb.getString("IMPS_BC_TRANS_FEE2"));
//                    logger.info("IMPS_BC_TRANS_FEE2:" + temp2);
//
//                    temp2 = temp2 * Float.valueOf(amount) / 100;
//                    logger.info("IMPS_BC_TRANS_FEE cal:" + temp2);
//                    if (temp1 > temp2) {
//                        bcFee = temp1;
//                    } else {
//                        bcFee = temp2;
//                    }
//                    logger.info("Final IMPS BC transaction fee:" + bcFee);
//
//                } else {
//                    ekoForm.setStatus("S5");
//                    ekoForm.setReason("Invalid transaction mode");
//                    return ekoForm.formTPResponse();
//                }
                
//                kycStatus = ekoDao.getEKOCustKycType(cusMobile);
                logger.info("KYC Status:" + kycStatus);
                
                comCal = new EKOCommisionsWithGSTCal(Float.valueOf(amount),kycStatus);
                
                comCal.calICommision();
                
                float temp1 = Float.valueOf(rb.getString("BC_TRANS_FEE"));
                logger.info("BC_TRANS_FEE:" + temp1);
                
                bcFee = Float.valueOf(String.format("%.2f", temp1));
                logger.info("BC Comm:" + temp1);
                
                totalCom = comCal.getTotalCustCharges();
                subkComm = comCal.getSubkComm();
                ekoComm = comCal.getTotalEkoFee();

            } catch (Exception e) {
                logger.error("Ex while cal charges:" + e.getMessage());
                logger.error(MyException.getExceptionLog(e));

                ekoForm.setStatus("S5");
                ekoForm.setReason("Unable to calculate commisions");
                return ekoForm.formTPResponse();
            }

            ekoDao = new EKORemittanceDao();
            int bcoId = ekoDao.getBcoId(bcoMobile);
            totalAmt = Float.valueOf(amount)+totalCom;
            String totalAmount = String.format("%.2f", totalAmt);
            logger.info("Total trans amount:" + totalAmt);
            long transId = ekoDao.saveTransactionDetails(bcoId, Integer.valueOf(amount), transType, cusMobile, totalCom, "Inprocess", null, subkComm, ekoComm);
            if (transId == 0) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoDao.getReason());
                return ekoForm.formTPResponse();
            }

            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/transactions";
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("initiator_id", initiatorId);
            bodyPrams.put("recipient_id", recipientId);
            bodyPrams.put("amount", amount);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String date = sdf.format(new Date());
            sdf = new SimpleDateFormat("HH:mm:ss");
            String time = sdf.format(new Date());
            String timestamp = date + "T" + time + "Z";
//		System.out.println(datetime);


            bodyPrams.put("timestamp", timestamp);
            bodyPrams.put("currency", "INR");
            bodyPrams.put("customer_id", cusMobile);
            bodyPrams.put("client_ref_id", transId + "");
            bodyPrams.put("hold_timeout", "0");
            bodyPrams.put("state", "1");
            bodyPrams.put("channel", channel);




            //updating bco float
            flag = ekoDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(totalAmount), transId, "Transation amount");
            logger.info("Float update Status:" + flag);
            if (!flag) {
                flag = ekoDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(totalAmount), transId, "Transation amount");
                logger.info("Float update Status:" + flag);
                if (!flag) {
                    flag = ekoDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Float.valueOf(totalAmount), transId, "Transation amount");
                    logger.info("Float update Status:" + flag);
                }
            }


            if (!flag) {
                ekoForm.setStatus("S5");
                ekoForm.setReason(ekoDao.getReason());
                return ekoForm.formTPResponse();
            }
            
            boolean saveEkoCommFlag = ekoDao.saveEkoComm(transId, bcoId, Integer.valueOf(amount), comCal,kycStatus);
            logger.info("Saving EKO Comm Details Flag:" + saveEkoCommFlag);

            float totaCo = new BigDecimal(totalCom).floatValue();
//#################Commented by Subash comm amt is already added in trans amt######################################
//            flag = ekoDao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, totaCo, transId, "Commision amount");
//            logger.info("Commision update Status:" + flag);

            String response = null;
            try {
                response = new EKOHttpRequestHandler().sendPost(url, headPrams, bodyPrams);
            } catch (Exception e) {
                logger.error(MyException.getExceptionLog(e));

            }
            logger.info("Server response:" + response);
            EKORemittanceForm respForm = null;
            if (response == null) {
                logger.info("No response recevied from server");
                respForm = new EKORemittanceForm();
                respForm.setStatus("00");
                respForm.setReason("Success");
                respForm.setTxStatusDesc("No response from server");
                respForm.setAmount(amount);
            } else {
                response = response.trim();
                respForm = new EKORemittanceParser(response).getParsedData();
                logger.info("Response obj:" + respForm);
                if (respForm == null) {
                    respForm = new EKORemittanceForm();
                    respForm.setStatus("00");
                    respForm.setReason("Success");
                    respForm.setTxStatusDesc("Invalid response from server");
                    respForm.setAmount(amount);
                }
            }
            respForm.setRefNo(refNo);
            respForm.setTransId(transId + "");
            String status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            String ekoTransId = respForm.getEkoTransId();
            respForm.setTotalComm(totalCom + "");


            if (!status.equalsIgnoreCase("00")) {
// ###################Commented by Subash comm amt is already added #######################                
//                flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, totaCo, transId, "Commision amount reversal");
//                logger.info("Commision update Status:" + flag);

                flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, Float.valueOf(totalAmount), transId, "Transaction amount reversal");
                logger.info("Float update Status1:" + flag);
                if (!flag) {
                    flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, Float.valueOf(totalAmount), transId, "Transaction amount reversal");
                    logger.info("Float update Status2:" + flag);
                    if (!flag) {
                        flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, Float.valueOf(totalAmount), transId, "Transaction amount reversal");
                        logger.info("Float update Status3:" + flag);
                    }
                }
            }

            if (status.equalsIgnoreCase("00")) {
                ekoForm.setStatus("00");
                flag = ekoDao.updateTransactionStatus(transId, ekoTransId, "Success", null);
                logger.info("Transaction details update Status:" + flag);
                flag = ekoDao.insertCustomerLimitAmt(cusMobile, Float.valueOf(amount), transType);
                logger.info("Customer limits update status:" + flag);
                respForm.setStatus("00");
                respForm.setReason("Success");
                respForm.setTransId(transId + "");
// ###########################Changed by Subash#####################################
//                respForm.setFee(String.valueOf(bcFee));
//                respForm.setTotalAmount(String.valueOf(bcFee + Float.valueOf(amount)));
                respForm.setFee(String.valueOf(totalCom));
                respForm.setTotalAmount(String.valueOf(totalCom + Float.valueOf(amount)));
                return respForm.formTPResponse();
            } else {
                ekoDao.updateTransactionStatus(transId, ekoTransId, "Fail", reason);
                respForm.setStatus(status);
                respForm.setReason(reason);
                return respForm.formTPResponse();
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String resendRefundOTP(String bcoMobile, String transId, String ekoTransId) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Resend Refund OTP";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setTransId(transId);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();

            if (transId != null && !transId.equalsIgnoreCase("")) {
                EKORemittanceForm eForm = ekoDao.getTransDetailBasedonSubkTransId(transId);
                if (eForm == null) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction details not found");
                    return ekoForm.formTPResponse();
                }
                String status = eForm.getStatus();
                if (!status.equalsIgnoreCase("Success")) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction cannot be refunded");
                    return ekoForm.formTPResponse();
                }
                ekoTransId = eForm.getEkoTransId();
                logger.info("Fetched eko transaction id:" + ekoTransId);
            } else if (ekoTransId != null && !ekoTransId.equalsIgnoreCase("")) {
                EKORemittanceForm eForm = ekoDao.getTransDetailBasedonEKOTransId(ekoTransId);
                if (eForm == null) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction details not found");
                    return ekoForm.formTPResponse();
                }
                String status = eForm.getStatus();
                if (!status.equalsIgnoreCase("Success")) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction cannot be refunded");
                    return ekoForm.formTPResponse();
                }
            }

            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/transactions/" + ekoTransId + "/refund/otp";
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("initiator_id", initiatorId);
//            bodyPrams.put("mobile_number", cusMobile);

            String response = new EKOHttpRequestHandler().sendPost(url, headPrams, bodyPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String refundTransaction(String bcoMobile, String transId, String ekoTransId, String otp) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Resend Refund OTP";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setTransId(transId);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);
            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }
            ekoDao = new EKORemittanceDao();

            int bcoId = ekoDao.getBcoId(bcoMobile);
            logger.info("BCO id:" + bcoId);

            float transAmt = 0;
            float totalComm = 0;

            if (transId != null && !transId.equalsIgnoreCase("")) {
                EKORemittanceForm eForm = ekoDao.getTransDetailBasedonSubkTransId(transId);
                if (eForm == null) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction details not found");
                    return ekoForm.formTPResponse();
                }
                int bcoID = eForm.getBcoId();;
                if (bcoId != bcoID) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("BC is not authorized to refund this transaction");
                    return ekoForm.formTPResponse();
                }

                String status = eForm.getStatus();
                if (!status.equalsIgnoreCase("Success")) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction cannot be refunded");
                    return ekoForm.formTPResponse();
                }
                ekoTransId = eForm.getEkoTransId();
                logger.info("Fetched eko transaction id:" + ekoTransId);
                transAmt = Float.valueOf(eForm.getAmount());
                logger.info("Trans amount:" + transAmt);
                totalComm = Float.valueOf(eForm.getCommAmount());
                logger.info("Total commission:" + totalComm);
            } else if (ekoTransId != null && !ekoTransId.equalsIgnoreCase("")) {
                EKORemittanceForm eForm = ekoDao.getTransDetailBasedonEKOTransId(ekoTransId);
                if (eForm == null) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction details not found");
                    return ekoForm.formTPResponse();
                }
                int bcoID = eForm.getBcoId();;
                if (bcoId != bcoID) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("BC is not authorized to refund this transaction");
                    return ekoForm.formTPResponse();
                }


                String status = eForm.getStatus();
                if (!status.equalsIgnoreCase("Success")) {
                    ekoForm.setStatus("S5");
                    ekoForm.setReason("Transaction cannot be refunded");
                    return ekoForm.formTPResponse();
                }
                transId = eForm.getTransId();
                logger.info("Subk transId:" + transId);
                transAmt = Float.valueOf(eForm.getAmount());
                logger.info("Trans amount:" + transAmt);
                totalComm = Float.valueOf(eForm.getCommAmount());
                logger.info("Total commission:" + totalComm);

            }



            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/transactions/" + ekoTransId + "/refund";
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


            HashMap<String, String> bodyPrams = new HashMap<String, String>();
            bodyPrams.put("initiator_id", initiatorId);
            bodyPrams.put("otp", otp);
            bodyPrams.put("state", "1");
            bodyPrams.put("client_ref_id", transId);

            String response = new EKOHttpRequestHandler().sendPost(url, headPrams, bodyPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            String status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);

            if (!status.equalsIgnoreCase("00")) {
                respForm.setStatus(status);
                respForm.setReason(reason);
                return respForm.formTPResponse();
            }



            ekoForm.setStatus("00");
            flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, transAmt, Long.valueOf(transId), "Transaction amount reversal");
            logger.info("Float update Status1:" + flag);
            if (!flag) {
                flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, transAmt, Long.valueOf(transId), "Transaction amount reversal");
                logger.info("Float update Status2:" + flag);
                if (!flag) {
                    flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, transAmt, Long.valueOf(transId), "Transaction amount reversal");
                    logger.info("Float update Status3:" + flag);
                }
            }
//                if (!flag) {
//                    ekoDao.updateTransactionStatus(Long.valueOf(transId), "Fail", "Reversal done");
//
//                    respForm.setStatus("S5");
//                    respForm.setReason(ekoDao.getReason());
//                    return respForm.formTPResponse();
//                }

            //Commision amount


            flag = ekoDao.updateBcoFloat(bcoId, Constants.INC_FLOAT_FLAG, totalComm, Long.valueOf(transId), "Commission amount reversal");
            logger.info("Commision update Status:" + flag);

            flag = ekoDao.updateTransactionStatus(Long.valueOf(transId), "Fail", "Reversal done");
            logger.info("Transaction details update Status:" + flag);
            respForm.setStatus("00");
            respForm.setReason("Success");
            respForm.setTransId(transId + "");

            return respForm.formTPResponse();



        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }

    public String transactionEnquiry(String bcoMobile, String transId) {
        EKORemittanceForm ekoForm = new EKORemittanceForm();
        String serviceType = "Transaction Enquiry";
        EKORemittanceDao ekoDao = null;
        try {
            ekoForm.setBcoMobile(bcoMobile);
            ekoForm.setServiceType(serviceType);
            ekoForm.setTransId(transId);
            String refNo = DateTimeUtil.getDateTimeMillisec();
            ekoForm.setRefNo(refNo);

            ekoDao = new EKORemittanceDao();
            EKORemittanceForm eDetails = ekoDao.getTransDetailBasedonSubkTransId(transId);
            if (eDetails == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Transaction details not found");
                return ekoForm.formTPResponse();
            }

            String transStatus = eDetails.getStatus();
            logger.info("trans Status:" + transStatus);
            if (!transStatus.equalsIgnoreCase("Success")) {
                eDetails.setStatus("S5");
                eDetails.setReason(transStatus);
                return eDetails.formTPResponse();
            }
            String ekoTransId = eDetails.getEkoTransId();


            url = rb.getString("EKO_REMITTANCE_URL");
            logger.info("url:" + url);
            initiatorId = rb.getString("EKO_REMITTANCE_InitiatorID");
            logger.info("initiatorId:" + initiatorId);
            developerKey = rb.getString("EKO_REMITTANCE_DeveloperKey");
            logger.info("developerKey:" + developerKey);
            if (url == null || initiatorId == null || developerKey == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("EKO constants are not configured in property file");
                return ekoForm.formTPResponse();
            }

            boolean flag = ekoDao.saveRequestAudit(ekoForm);

            logger.info("Request details update flag:" + flag);
            url = url + "/transactions/" + ekoTransId + "?initiator_id=" + initiatorId;
            logger.info("Formed url:" + url);
            HashMap<String, String> headPrams = new HashMap<String, String>();
            headPrams.put("developer_key", developerKey);


//            HashMap<String, String> bodyPrams = new HashMap<String, String>();
//            bodyPrams.put("initiator_id", initiatorId);
//            bodyPrams.put("recipient_name", recipientName);
//            bodyPrams.put("mobile", recipientMobile);
//            bodyPrams.put("recipient_type", "3");

            String response = new EKOHttpRequestHandler().sendGet(url, headPrams);
            logger.info("Server response:" + response);
            if (response == null) {
                ekoForm.setStatus("S5");
                ekoForm.setReason("Invalid response from server");
                return ekoForm.formTPResponse();
            }
            response = response.trim();
            EKORemittanceForm respForm = new EKORemittanceParser(response).getParsedData();
            logger.info("Response obj:" + respForm);
            if (respForm == null) {
                respForm = new EKORemittanceForm();
                respForm.setStatus("S5");
                respForm.setReason("Invalid response from server");
                return respForm.formTPResponse();
            }
            respForm.setRefNo(refNo);
            Object status = respForm.getStatus();
            logger.info("Status:" + status);
            String reason = respForm.getReason();
            logger.info("reason:" + reason);
            flag = ekoDao.saveResponseAudit(respForm);
            logger.info("Response details update flag:" + flag);
            return respForm.formTPResponse();
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            ekoForm.setStatus("S5");
            ekoForm.setReason("Unable to process");
            return ekoForm.formTPResponse();
        } finally {
            if (ekoDao != null) {
                ekoDao.closeDBConnections();
            }
        }

    }
}
