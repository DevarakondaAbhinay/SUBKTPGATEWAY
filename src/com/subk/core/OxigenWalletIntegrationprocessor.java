/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.core;

import com.subk.dao.OxigenWalletIntegrationDao;
import com.subk.form.OxigenWalletIntegrationForm;
import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.subk.util.OxigenHttpReqestHanlder;
import com.subk.util.OxigenWalletIntegrationConstants;
import com.subk.util.OxigenWalletIntegrationRequestResponse;
import com.uniphore.util.ResourceBundleObject;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class OxigenWalletIntegrationprocessor {

    private Logger logger = Logger.getLogger(OxigenWalletIntegrationprocessor.class);

    public String verifyWallet(OxigenWalletIntegrationForm form) {

        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();
            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();

            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.VERIFY_WALLET_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiVerifyWalletRequest(form);
            logger.info("params:" + params);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            OxigenWalletIntegrationForm respForm = http.postRequest(url, params);
            String status = respForm.getResponseCode();
            logger.info("Response Code:" + status);
            respForm.setId(id);
            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process Verify wallet request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }

    public String createWallet(OxigenWalletIntegrationForm form) {
        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();


            dao = new OxigenWalletIntegrationDao();
            int bcoId = dao.getBcoId(form.getBcoMobile());;
            logger.info("BcoId:" + bcoId);
            long transId = dao.insertTxnDetails(bcoId, 0, form.getServiceType(), form.getCustomerMobileNo(), "Inprocess", id, null);
            if (transId == 0) {
                form.setResponseCode("S5");
                form.setResponseMessage(dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }

            form.setTransId(String.valueOf(transId));




            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.CREATE_WALLET_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiCreateWalletRequest(form);
            logger.info("params:" + params);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            OxigenWalletIntegrationForm respForm = http.postRequest(url, params);
            String status = respForm.getResponseCode();
            logger.info("Response Code:" + status);
            respForm.setId(id);
            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);

            String oxiTransId = respForm.getOxigenTransId();
            if (status != null && (status.equalsIgnoreCase("0") || status.equalsIgnoreCase("00"))) {
                flag = dao.updateTransactionStatus(transId, "Success", oxiTransId);
            } else {
                flag = dao.updateTransactionStatus(transId, "Fail", oxiTransId);
            }
            logger.info("Transaction details update status:" + flag);


            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process create wallet request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }

    public String balance(OxigenWalletIntegrationForm form) {
        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();

            int bcoId = dao.getBcoId(form.getBcoMobile());;
            logger.info("BcoId:" + bcoId);
            long transId = dao.insertTxnDetails(bcoId, 0, form.getServiceType(), form.getCustomerMobileNo(), "Inprocess", id, null);
            if (transId == 0) {
                form.setResponseCode("S5");
                form.setResponseMessage(dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }

            form.setTransId(String.valueOf(transId));


            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.BALANCE_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiBalanceEnqRequest(form);
            logger.info("params:" + params);
            url += params;
            logger.info("Url:" + url);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            OxigenWalletIntegrationForm respForm = http.sendGET(url);
            String status = respForm.getResponseCode();
            logger.info("Response Code:" + status);
            respForm.setId(id);
            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);

            String oxiTransId = respForm.getOxigenTransId();
            if (status != null && (status.equalsIgnoreCase("0") || status.equalsIgnoreCase("00"))) {
                flag = dao.updateTransactionStatus(transId, "Success", oxiTransId);
            } else {
                flag = dao.updateTransactionStatus(transId, "Fail", oxiTransId);
            }
            logger.info("Transaction details update status:" + flag);


            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process Balance enquiry request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }

    public String sendOTP(OxigenWalletIntegrationForm form) {
        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();
            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.SEND_OTP_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiSendOTPRequest(form);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            url += params;
            logger.info("Url:" + url);
            OxigenWalletIntegrationForm respForm = http.sendGET(url);
            String status = respForm.getResponseCode();
            logger.info("Response Code:" + status);
            respForm.setId(id);
            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process send OTP request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }

    public String accountVerification(OxigenWalletIntegrationForm form) {
        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();
            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            form.setKeyword("ACCOUNTVERIFY");
            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.ACCOUNT_VERIFICATION_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiAccountVerificationRequest(form);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            OxigenWalletIntegrationForm respForm = http.postRequest(url, params);
            String status = respForm.getResponseCode();
            logger.info("Response Code:" + status);
            respForm.setId(id);
            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process accountVerification request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }

    }

    public String walletToBank(OxigenWalletIntegrationForm form) {


        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();
            int bcoId = dao.getBcoId(form.getBcoMobile());
            logger.info("BcoId:" + bcoId);
            long transId = dao.insertTxnDetails(bcoId, Integer.valueOf(form.getAmount()), form.getServiceType(), form.getCustomerMobileNo(), "Inprocess", id, null);
            if (transId == 0) {
                form.setResponseCode("S5");
                form.setResponseMessage(dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }


            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            form.setKeyword("WALLET2BANK");
            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.WALLET_TO_BANK_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiWalletToBankRequest(form);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            OxigenWalletIntegrationForm respForm = http.postRequest(url, params);

            String status = respForm.getResponseCode();
            logger.info("Response Code:" + status);

            respForm.setId(id);
            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);
             respForm.setTransId(String.valueOf(transId));
            respForm.setAmount(form.getAmount());
            
            String oxiTransId = respForm.getOxigenTransId();
            if (status != null && (status.equalsIgnoreCase("0") || status.equalsIgnoreCase("00"))) {
                flag = dao.updateTransactionStatus(transId, "Success", oxiTransId);
            } else {
                flag = dao.updateTransactionStatus(transId, "Fail", oxiTransId);
            }
            logger.info("Transaction details update status:" + flag);

            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process walletToBank request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }

    public String verificationCode(OxigenWalletIntegrationForm form) {
        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();
            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.VERIFICATION_CODE_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiVerificationCodeRequest(form);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            url += params;
            logger.info("Url:" + url);
            OxigenWalletIntegrationForm respForm = http.sendGET(url);
            respForm.setId(id);
            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process verificationCode request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }

    public String load(OxigenWalletIntegrationForm form) {

        OxigenWalletIntegrationDao dao = null;
//        String finalResp = null;
        boolean flag = false;
        try {
            logger.info("Customer Mobile:" + form.getCustomerMobileNo());
            String id = DateTimeUtil.getDateTimeMillisec();
            logger.info("Id:" + id);
            form.setId(id);
            dao = new OxigenWalletIntegrationDao();
            int bcoId = dao.getBcoId(form.getBcoMobile());;
            logger.info("BcoId:" + bcoId);
            long transId = dao.insertTxnDetails(bcoId, Integer.valueOf(form.getAmount()), form.getServiceType(), form.getCustomerMobileNo(), "Inprocess", id, null);
            if (transId == 0) {
                form.setResponseCode("S5");
                form.setResponseMessage(dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }

            form.setTransId(String.valueOf(transId));

            flag = dao.saveRequestDetails(form);
            logger.info("Request details save status:" + flag);
            if (!flag) {
                form.setResponseCode("S5");
                form.setResponseMessage("Details not saved " + dao.getReason());
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            ResourceBundle rb = ResourceBundleObject.getInstance();

            String roId = rb.getString("OxigenWallet_ROID");
            form.setRoId(roId);
            String mPin = rb.getString("OxigenWallet_MPIN");
            form.setmPin(mPin);
            form.setKeyword("OXIGENWALLETTOP");

            String ip = rb.getString("OxigenWallet_IP");
            logger.info("Oxigen Integration IP:" + ip);
            if (ip == null) {
                form.setResponseCode("S5");
                form.setResponseMessage("Oxigen server ip not configured");
                return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
            }
            String url = "http://" + ip + OxigenWalletIntegrationConstants.LOAD_URL;
            logger.info("Url:" + url);
            String params = new OxigenWalletIntegrationRequestResponse().getOxiLoadRequest(form);
            OxigenHttpReqestHanlder http = new OxigenHttpReqestHanlder();
            OxigenWalletIntegrationForm respForm = http.postRequest(url, params);
            respForm.setId(id);


            flag = dao.updateResponseDetails(respForm);
            logger.info("Response details update status:" + flag);

            respForm.setTransId(String.valueOf(transId));
            respForm.setAmount(form.getAmount());

            String status = respForm.getResponseCode();
            logger.info("Response Code:" + status);
            if (status.equalsIgnoreCase("0") || status.equalsIgnoreCase("00")) {
                respForm.setResponseCode("00");
                String oxiTransId = respForm.getOxigenTransId();
                logger.info("Oxigen transid:" + oxiTransId);
                flag = dao.updateBcoFloat(bcoId, Constants.DEC_FLOAT_FLAG, Integer.valueOf(form.getAmount()), transId, oxiTransId);
                logger.info("Float update status:" + flag);
                if (flag) {
                    dao.updateTransactionStatus(transId, "Success", oxiTransId);
                    logger.info("Float update status:" + flag);
                } else {
                    dao.updateTransactionStatus(transId, "Fail", "Float update fialed");
                    logger.info("Float update status:" + flag);
                }
            } else {
                dao.updateTransactionStatus(transId, "Fail", respForm.getResponseMessage());
            }
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(respForm);
        } catch (Exception e) {
            logger.error("Exception:" + MyException.getExceptionLog(e));
            form.setResponseCode("S5");
            form.setResponseMessage("Unable to process load request");
            return new OxigenWalletIntegrationRequestResponse().getTPResponse(form);
        } finally {
            if (dao != null) {
                dao.closeDBConnections();
            }

        }
    }
}
