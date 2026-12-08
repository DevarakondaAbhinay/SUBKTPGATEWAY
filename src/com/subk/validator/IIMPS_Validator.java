package com.subk.validator;

import com.subk.dao.BCOProfileDao;
import com.subk.dao.CustomerProfileDao;
import com.subk.dao.IIMPS_Dao;
import com.subk.form.IIMPS_RegForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.log.Log;
import com.uniphore.util.ResourceBundleObject;
import java.util.HashMap;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

public class IIMPS_Validator extends TransactionValidator {

    public boolean isRegisteredCustomer(String cusMobile) {
        this.logger.info("isRegCustomer for customer:" + cusMobile);
        IIMPS_Dao iIMPSDao = new IIMPS_Dao();
        IIMPS_RegForm iimpsForm = iIMPSDao.loadIIMPSCustomer(cusMobile);
        this.logger.info("Details:" + iimpsForm);
        if (iimpsForm == null) {
            this.reason = "Details not found";
            return false;
        }
        return true;
    }

    public boolean canBeRefunded(String cusMobile) {
        this.logger.info("canBeRefunded for cusMobile:" + cusMobile);
        IIMPS_Dao iIMPSDao = new IIMPS_Dao();
        IIMPS_RegForm iimpsForm = iIMPSDao.loadIIMPSCustomer(cusMobile);
        if (iimpsForm == null) {
            this.reason = "Detais not found";
            return false;
        }
        String status = iimpsForm.getStatus();
        String refStatus = iimpsForm.getRefundStatus();

        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String iimpsRefStatus = String.valueOf(rb.getString("IIMPS_REFUND_STATUS"));
            this.logger.info("Status for Refund:" + iimpsRefStatus);
            if (iimpsRefStatus == null) {
                this.reason = "Status for Refund is not defined";
                return false;
            }
            if ((status != null) && (status.equalsIgnoreCase(iimpsRefStatus))) {
                if ((refStatus != null) && (refStatus.equalsIgnoreCase("YES"))) {
                    this.reason = "Already Refunded";
                    return false;
                }
                return true;
            }
            this.reason = "Invalid status for Refund";
            return false;
        } catch (Exception e) {
            this.reason = "Unbale to check Registration status";
            this.logger.error("Exception:" + e.getMessage());
        }
        return false;
    }

    public boolean validateAmount(String amount) {
        this.logger.info("validateAmount:" + amount);
        try {
            if (amount == null) {
                this.reason = "Invalid Amount";
                return false;
            }
            int amt = Integer.valueOf(amount).intValue();
            if (amt > 0 && amt % 100 == 0) {
                return true;
            }
            this.reason = "Invalid Amount";
            return false;
        } catch (Exception e) {
            this.logger.error(e.getMessage());
            this.reason = "Invalid Amount";
        }
        return false;
    }

    public HashMap validateCustomerProfile(String customerMobile, String bcoMobileno) {
        this.logger.info("validateCustomerProfile for customerMobile:" + customerMobile + ", bcoMobileno:" + bcoMobileno);
        HashMap respHM = new HashMap();

        try {
            if ((customerMobile == null) || (customerMobile.length() < 10)) {
                String respCode = "S6";
                String respMsg = "Invalid Customer Mobile Number";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            if ((bcoMobileno == null) || (bcoMobileno.length() < 10)) {
                String respCode = "S1";
                String respMsg = "Invalid BC Mobile number";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            BCOProfileDao profileDao = new BCOProfileDao();
            BCOLoginForm bcDetails = profileDao.getBcoProfile(bcoMobileno);;

            String bcBank = bcDetails.getBcoBank();

            if (!"Active".equalsIgnoreCase(bcDetails.getBcoStatus())) {
                String respCode = "S4";
                String respMsg = "BC status is InActive";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            if (bcBank == null) {
                String respCode = "S8";
                String respMsg = "BC is not mapped to Bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            CustomerProfileDao cusProfile = new CustomerProfileDao();
            Customer_DetailsActionForm cdaf = cusProfile.getCustomerProfile(customerMobile);
            String cusBank = cdaf.getBankAssociated();

            if (!"Active".equalsIgnoreCase(cdaf.getStatus())) {
                String respCode = "S7";
                String respMsg = "Customer status is InActive";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            if (cusBank == null) {
                String respCode = "S9";
                String respMsg = "Customer is not mapped to Bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            this.logger.info("Customer bank:" + cusBank);
            this.logger.info("bc bank:" + bcBank);

            if (!bcBank.equalsIgnoreCase(cusBank)) {
                String respCode = "S10";
                String respMsg = "BC and Customer are not mapped to same Bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            if ((cdaf.getIsFPCaptured() == null) || (!"YES".equalsIgnoreCase(cdaf.getIsFPCaptured()))) {
                String respCode = "S12";
                String respMsg = "Customer FP is not registered";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            if (bcBank.equalsIgnoreCase("CLAB")) {
                String cusHubID = cdaf.getHubID();
                String bcHubID = bcDetails.getHubID();

                if (bcHubID == null) {
                    String respCode = "S22";
                    String respMsg = "Hub_ID is not set to Employee";
                    respHM.put("STATUS", respCode);
                    respHM.put("REASON", respMsg);
                    return respHM;
                }
                if (cusHubID == null) {
                    String respCode = "S23";
                    String respMsg = "Hub_ID is not set to Customer";
                    respHM.put("STATUS", respCode);
                    respHM.put("REASON", respMsg);
                    return respHM;
                }

                if (!bcHubID.equalsIgnoreCase(cusHubID)) {
                    String respCode = "S24";
                    String respMsg = "Customer Hub_ID and Emp Hub_id are not matched";
                    respHM.put("STATUS", respCode);
                    respHM.put("REASON", respMsg);
                    return respHM;
                }

            } else if (cdaf.getBcoID() != bcDetails.getBcoID()) {
                String respCode = "S5";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", "Customer is not mapped to this BC");
                return respHM;
            }

            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            return respHM;
        } catch (Exception e) {

            logger.error("Exception occured in validateCustomerProfile:" + e.getMessage());
            String respCode = "S5";

            respHM.put("STATUS", respCode);

            respHM.put("REASON", "Customer details not found");
        }
        return respHM;
    }
}