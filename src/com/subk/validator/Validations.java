/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.HibernateDAO;
import com.subk.dao.InitialDepositDao;
import com.subk.dao.TransactionDao;
import com.subk.util.FingerPrint;
import com.subk.dao.CheckInProcessDao;
import com.uniphore.forms.BCOFloatForm;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;

/**
 *
 * @author Ramakrishna-IT
 */
public class Validations {

    private com.uniphore.log.Log log = new com.uniphore.log.Log();
    protected org.apache.log4j.Logger logger = log.getLogger(Validations.class);
    protected String reason;
   

    public String getReason() {
        return reason;
    }

    public HashMap validateBCProfile(String bcoMobileno, String bcoPin) {
//        logger.info("validateBCProfile for bcoMobileno:" + bcoMobileno + ",bcoPin:" + bcoPin);
        HashMap respHM = new HashMap();
        String respCode;
        String respMsg;
        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();
        try {
            if (bcoMobileno == null || bcoMobileno.length() < 10) {
                respCode = "S1";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg = "Invalid bco mobile";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            } else if (bcoPin == null || bcoPin.length() < 4) {
                respCode = "S2";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg = "Bco pin missing";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }


            BCOLoginForm bcDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobileno);

            if (bcDetails == null) {
                respCode = "S5";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", "BCO not found");
                return respHM;
            }

            String bcPin = bcDetails.getBcoPin();
            TripleDES tdes = new TripleDES("THISISASAMPLETRIPLEDESKEY");
            String encPin = tdes.encrypt(bcoPin);
            if (!bcPin.equalsIgnoreCase(encPin)) {
                respCode = "S3";
                respMsg ="Bco authentication failed";
//                 respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            if (!"Active".equalsIgnoreCase(bcDetails.getBcoStatus())) {
                respCode = "S4";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                  respMsg ="BC not active";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            if (bcDetails.getBcoBank() == null) {
                respCode = "S8";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                  respMsg ="BC is not mapped to bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            return respHM;


        } catch (Exception e) {
            respCode = "S5";
            logger.error("Exception occured in validateBCProfile:" + e.getMessage());
//            respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
            respMsg = "Invalid BCO";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;

        } finally {
            tDao.closeDBConnections();
            hDao.closeDBConnections();
        }

    }

    public HashMap validateCustomerProfile(String customerMobile, String bcoMobileno) {
        logger.info("validateCustomerMapping for customerMobile:" + customerMobile + ", bcoMobileno:" + bcoMobileno);
        HashMap respHM = new HashMap();


        String respCode;
        String respMsg;
        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();
        try {
            if (customerMobile == null || customerMobile.length() < 10) {
                respCode = "S6";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg ="Invalid customer mobile";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            } else if (bcoMobileno == null || bcoMobileno.length() < 10) {
                respCode = "S1";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="Invalid bco mobile";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }




            BCOLoginForm bcDetails = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobileno);

            if (bcDetails == null) {
                respCode = "S5";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", "BCO not found");
                return respHM;
            }



            String bcBank = bcDetails.getBcoBank();
            if (!"Active".equalsIgnoreCase(bcDetails.getBcoStatus())) {
                respCode = "S4";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="BC is not active";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            if (bcBank == null) {
                respCode = "S8";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="BCO not mapped to bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, customerMobile);
            if (cdaf == null) {
                respCode = "S5";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", "Customer not found");
                return respHM;
            }

            String cusBank = cdaf.getBankAssociated();

            if (!"Active".equalsIgnoreCase(cdaf.getStatus())) {
                respCode = "S7";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="Customer is not active";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            if (cusBank == null) {
                respCode = "S9";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="Customer is not mapped to bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            logger.info("Customer bank:" + cusBank);
            logger.info("bc bank:" + bcBank);
            if (!bcBank.equalsIgnoreCase(cusBank)) {

                respCode = "S10";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="BCO and customer are not mapped to same bank";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            if (cdaf.getIsFPCaptured() == null || !("YES".equalsIgnoreCase(cdaf.getIsFPCaptured()))) {
                respCode = "S12";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="customer FP capturing not completed";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            if (bcBank.equalsIgnoreCase("CLAB")) {
                String cusHubID = cdaf.getHubID();
                String bcHubID = bcDetails.getHubID();

                if (bcHubID == null) {
                    respCode = "S22";
//                    respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                    respMsg="HUB id not mapped to BC";
                    respHM.put("STATUS", respCode);
                    respHM.put("REASON", respMsg);
                    return respHM;
                }
                if (cusHubID == null) {
                    respCode = "S23";
//                    respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                    respMsg="HUB id not mapped to customer";
                    respHM.put("STATUS", respCode);
                    respHM.put("REASON", respMsg);
                    return respHM;
                }

                if (!bcHubID.equalsIgnoreCase(cusHubID)) {
                    respCode = "S24";
//                    respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                    respMsg="Hub id mismatch for customer and bc";
                    respHM.put("STATUS", respCode);
                    respHM.put("REASON", respMsg);
                    return respHM;
                }


            } 
//            else if (!bcBank.equalsIgnoreCase("SB") && !bcBank.equalsIgnoreCase("Axis")) {
//                if (!(cdaf.getBcoID() == bcDetails.getBcoID())) {
//                    respCode = "S221";
//                    respMsg =tDao.getResponseCodeMessge(respCode, "SUBK");
//                    respHM.put("STATUS", respCode);
//                    respHM.put("REASON", respMsg);
//                    return respHM;
//                }
//
//            }
             else if (!bcBank.equalsIgnoreCase("SB") ) {
                if (!(cdaf.getBcoID() == bcDetails.getBcoID())) {
                    respCode = "S221";
//                    respMsg =tDao.getResponseCodeMessge(respCode, "SUBK");
                    respMsg="Custome is not mapped to this BC";
                    respHM.put("STATUS", respCode);
                    respHM.put("REASON", respMsg);
                    return respHM;
                }

            }



            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            return respHM;


        } catch (Exception e) {
            logger.error("Exception occured in validateCustomerProfile:" + e.getMessage());
            respCode = "S5";
//            respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
            respMsg="Invalid customer";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;
        } finally {
            hDao.closeDBConnections();
            tDao.closeDBConnections();
        }




    }

    public HashMap validateBCOFloat(int bcoID, float depositAmount, String operationType) {
        logger.info("validateBCOFloat for bcoID:" + bcoID + ", depositAmount:" + depositAmount + ",operationType:" + operationType);
        HashMap respHM = new HashMap();
        String respCode = null;
        String respMsg = null;
        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();
        try {
            BCOFloatForm BcoFloat = (BCOFloatForm) hDao.loadObject(BCOFloatForm.class, Long.valueOf(bcoID));

            if (BcoFloat == null) {
                respCode = "S5";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", "BCO float not found");
                return respHM;
            }

            logger.info("BCO ID123" + bcoID);
            float currentFloat = BcoFloat.getCurrentFloatAmount();
            logger.info("currentFloat" + currentFloat);
            float allowFloat = BcoFloat.getAllowedFloat();
            float depAmount = BcoFloat.getDepositAmount();
            //   String  perdayBco = BcoFloat.getPerDay();
            // String  maxtxionBco = BcoFloat.getMaxtxion();
            logger.info("Allowed Float:" + allowFloat + "; Current Float:" + currentFloat);

            if (depositAmount > currentFloat && "DEC".equalsIgnoreCase(operationType)) {
                logger.info("(depositAmount > currentFloat");
                respCode = "S5";
                respMsg = "Insufficient BC float";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;

            }
            if ((depositAmount + currentFloat) > allowFloat && "INC".equalsIgnoreCase(operationType)) {
                logger.info("(depositAmount + currentFloat) > allowFloat");
                respCode = "S11";
                respMsg = "BC float reached Allowed float";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;

            }

            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            return respHM;
        } catch (Exception e) {
            logger.error("Exception occured in validateBCOFloat:" + e.getMessage());
//            e.printStackTrace();
            respCode = "S5";
//            respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
            respMsg="BC float not found";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;
        } finally {
            tDao.closeDBConnections();
            hDao.closeDBConnections();
        }
    }

    public HashMap validateSeviceDown(String serviceType, String serviceProvider) {
        logger.info("validateSeviceDown for serviceType:" + serviceType + ", serviceProvider:" + serviceProvider);

        HashMap respHM = new HashMap();
        String respCode = null;
        String respMsg = null;
        TransactionDao tDao = new TransactionDao();
        try {

            List list = tDao.getServiceDowndetails(serviceType, serviceProvider);
            if (list != null && !list.isEmpty()) {
                HashMap map = (HashMap) list.get(0);
                respCode = "S05";
                respMsg = (String) map.get("Reason");
                logger.info("Service_Down:" + respMsg);
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            respHM.put("STATUS", "00");
            respHM.put("REASON", "Success");
            return respHM;


        } catch (Exception e) {
            logger.error("Exception occured in validateSeviceDown:" + e.getMessage());
            respCode = "S5";
            respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;
        } finally {
            tDao.closeDBConnections();
        }


    }

    public HashMap validateCustomerTxnLimits(String serviceProvider, String customerMobileNo, int amount, String serviceType) {
        logger.debug("validateCustomerTxnLimits for serviceProvider:" + serviceProvider + ", customerMobileNo:" + customerMobileNo + ", amount:" + amount + ", serviceType:" + serviceType);
        HashMap respHM = new HashMap();
        String respCode = null;
        String respMsg = null;
        try {
            CustomerTxnLimitsValidator ctl = new CustomerTxnLimitsValidator();
            return respHM = ctl.validateTxnlimits(serviceProvider, customerMobileNo, amount, serviceType, logger);
        } catch (Exception e) {
            logger.error("Exception occured in validateSeviceDown:" + e.getMessage());
            respCode = "S5";
            respMsg = "Unable to verify customer transction limits";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;
        }
    }

    public HashMap validateCheckInprocess(String sourceCusMobile, int BCOID) {
        logger.info("validateCheckInprocess for :" + sourceCusMobile + ", BCOID:" + BCOID);

        HashMap respHM = new HashMap();
        String respCode = "S5";
        String respMsg = "Fail";
        TransactionDao tDao = new TransactionDao();
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String delayInprocess = rb.getString("check.delayInproces.message");

            //   String delayInprocess = messageResources.getMessage("check.delayInproces.message");
            logger.info("delayInprocess" + delayInprocess);
            long delayLong = Long.parseLong(delayInprocess);// In seconds
            CheckInProcessDao cp = new CheckInProcessDao();
            boolean TransCheck = false;
            // String inprocesThread = messageResources.getMessage("check.delayInproces.Thread");
            String inprocesThread = rb.getString("check.delayInproces.Thread");
            TransCheck = cp.check(sourceCusMobile, delayLong, BCOID, inprocesThread);
            logger.info("TransCheck for In process :" + TransCheck);
            if (TransCheck) {
                respCode = "S19";
                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }

            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            return respHM;


        } catch (Exception e) {
            logger.error("Exception occured in validateSeviceDown:" + e.getMessage());
            respCode = "S5";
            respMsg = "Unable to validate checkinprocess";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;
        }
    }

    public HashMap validateDuplicateInitialDepositRequest(String CusMobileNo, String accType) {
        logger.info("validateDuplicateInitialDepositRequest for CusMobileNo:" + CusMobileNo + ", accType:" + accType);
        HashMap respHM = new HashMap();
        String respCode = "S5";
        String respMsg = "Fail";
        InitialDepositDao iDao = new InitialDepositDao();
        TransactionDao tDao = new TransactionDao();
        try {

            List list = iDao.getcustomerInitialDepositDetails(CusMobileNo, accType);
            if (list != null && !list.isEmpty()) {
                respCode = "S20";
//                respMsg = tDao.getResponseCodeMessge(respCode, "SUBK");
                respMsg="Duplicate transaction";
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            return respHM;

        } catch (Exception e) {
            logger.error("Exception occured in validateSeviceDown:" + e.getMessage());
            respCode = "S5";
            respMsg = "Unable to verify inital deposit is duplicate";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;
        }
    }

    public HashMap validateFingerPrint(String customerMobileNo, String fpData) {
        logger.info("Validating finger print data for Customer :" + customerMobileNo);
        HashMap respHM = new HashMap();
        String respCode = "S5";
        String respMsg = "Fail";
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            //  MessageResources messageResources = getResources(request);
            String fp_Through_TP = rb.getString("FP_TP");
            String fp_Server_Url = rb.getString("BIOMETRIC_SERVICE_URL");
            if (fp_Through_TP != null && fp_Through_TP.equalsIgnoreCase("1")) {

                FingerPrint fpObj = new FingerPrint(logger);
                HashMap isValidHM = fpObj.authenticateFP(fp_Server_Url, customerMobileNo, fpData);
                respCode = isValidHM.get("STATUS").toString();
                respMsg = isValidHM.get("REASON").toString();
                respHM.put("STATUS", respCode);
                respHM.put("REASON", respMsg);
                return respHM;
            }
            respHM.put("STATUS", "00");
            respHM.put("REASON", "SUCCESS");
            return respHM;

        } catch (Exception e) {
            logger.error("Exception occured in validateSeviceDown:" + e.getMessage());
            respCode = "S5";
            respMsg = "Unable to verify FP";
            respHM.put("STATUS", respCode);
            respHM.put("REASON", respMsg);
            return respHM;

        }





    }

//    public boolean isLastEBTTxnFinished(String cusMobileNo) {
//        boolean response = true;
//        try {
//            String query = "select top 1 Trans_Status from transaction_details where CusMobileNo='" + cusMobileNo + "' and Trans_Type='" + Constants.EBT_Type + "' order by Trans_ID desc";
//            logger.info(query);
//            List list = dBHelper.executeRawQuery(query);
//            logger.info("Result:" + list);
//            for (int i = 0; i < list.size(); i++) {
//                java.util.HashMap ht = (java.util.HashMap) list.get(i);
//                String trans_status = String.valueOf(ht.get("Trans_Status"));
//                if (trans_status != null && trans_status.equalsIgnoreCase("InProcess")) {
//                    response = false;
//                    break;
//                }
//            }
//            return response;
//        } catch (Exception e) {
//            logger.error("Ex:" + e.getMessage());
//            return response;
//        }
//
//    }
    public boolean isArch2Mapped(String bank) {
        this.logger.info("isArch2Mapped for :" + bank);
        boolean isArch2Mapped = false;
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String mappedBanks = rb.getString("Arch2MappedBanks");
            this.logger.info("Banks:" + mappedBanks);
            String[] banks = mappedBanks.split("\\|");
            for (int i = 0; i < banks.length; i++) {
                if (bank.equalsIgnoreCase(banks[i])) {
                    isArch2Mapped = true;
                    break;
                }
            }
        } catch (Exception e) {
            this.logger.error(e.getMessage());
            reason = "Arch2MappedBanks is not defined";
            isArch2Mapped = false;
        }
        return isArch2Mapped;
    }

    public boolean isBiometricAtBank(String bank) {
        this.logger.info("isBiometricAtBank for :" + bank);
        boolean isBiometricAtBank = false;
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String mappedBanks = rb.getString("Biometric_At_Banks");
            this.logger.info("Banks:" + mappedBanks);
            String[] banks = mappedBanks.split("\\|");
            for (int i = 0; i < banks.length; i++) {
                if (bank.equalsIgnoreCase(banks[i])) {
                    isBiometricAtBank = true;
                    break;
                }
            }
        } catch (Exception e) {
            this.logger.error(e.getMessage());
            reason = "Biometric_At_Banks is not defined";
            isBiometricAtBank = false;
        }
        return isBiometricAtBank;
    }

    public boolean isFPEnabledForDeposit() {
        boolean isFPEnabled = false;
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String fp_Deposit = rb.getString("DEPOSIT_FP");
            if ((fp_Deposit != null) && (fp_Deposit.equalsIgnoreCase("1"))) {
                isFPEnabled = true;
            }
        } catch (Exception e) {
            reason = "DEPOSIT_FP is not defined";
            isFPEnabled = false;
        }
        return isFPEnabled;
    }

    public boolean validateCustomerPin(String customerMobile, String cusPin) {
//        logger.info("validateCustomerPin for customerMobile:" + customerMobile + ", cusPin:" + cusPin);
        String respCode;
        HibernateDAO hDao = new HibernateDAO();
        TransactionDao tDao = new TransactionDao();
        try {
            if (customerMobile == null || customerMobile.length() < 10) {
                respCode = "S6";
//                reason = tDao.getResponseCodeMessge(respCode, "SUBK");
                reason="Invalid customer mobile";
                return false;
            } else if (cusPin == null) {
                reason = "Invalid Customer Pin";
                return false;
            }

            TripleDES tdes = new TripleDES("THISISASAMPLETRIPLEDESKEY");
            String encPin = tdes.encrypt(cusPin);

            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, customerMobile);
            if (cdaf == null) {
                reason = "Customer not found";
                return false;
            }
            if (!encPin.equalsIgnoreCase(cdaf.getCusPin())) {
                reason = "Invalid Customer Pin";
                return false;
            }
            return true;
        } catch (Exception e) {
            logger.error("Exception occured in validateCustomerProfile:" + e.getMessage());
            reason = "Unable to Process";
            return false;
        } finally {
            hDao.closeDBConnections();
            tDao.closeDBConnections();
        }
    }
}
