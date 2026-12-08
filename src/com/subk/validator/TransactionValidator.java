/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.HibernateDAO;
import com.subk.dao.TransactionDao;
import com.subk.util.Constants;
import com.subk.util.FingerPrint;
import com.uniphore.forms.BCOLoginForm;
import com.uniphore.forms.Customer_DetailsActionForm;
import com.uniphore.util.ResourceBundleObject;
import com.uniphore.util.TripleDES;
import java.util.HashMap;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

/**
 *
 * @author Ramakrishna-IT
 */
public class TransactionValidator extends Validations {

   

    public boolean isValidCustomerMapping(String cusMobile, String bcoMobile) {
        if(cusMobile==null || bcoMobile==null){
            reason="Invalid Customer Mapping data";
            return false;
        }
        
        HashMap cusValidationHM = validateCustomerProfile(cusMobile, bcoMobile);
        logger.info("Validation response of cus_profile:" + cusValidationHM);
        String cusVStatus = String.valueOf(cusValidationHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(cusVStatus)) {
            reason = (cusValidationHM.get("REASON").toString());
            return false;
        }
        return true;
    }
    
    
     public boolean isValidCustomerProfile(String cusMobile, String cusPin) {
//        logger.info("validate Customer Profile for cusMobile:" + cusMobile + ",cusPin:" + cusPin);
        TransactionDao tDao = new TransactionDao();
        HibernateDAO hDao = new HibernateDAO();
        try {
            if (cusMobile == null || cusMobile.length() < 10) {
                reason = "Invalid Customer Mobile";
                return false;
            } else if (cusPin == null || cusPin.length() < 4) {
                reason = "Invalid customer pin";
                return false;
            }


         Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) hDao.loadObject(Customer_DetailsActionForm.class, cusMobile);

            if (cdaf == null) {
                 reason = "Customer not found";
                return false;
            }

            String bcPin = cdaf.getCusPin();
            TripleDES tdes = new TripleDES("THISISASAMPLETRIPLEDESKEY");
            String encPin = tdes.encrypt(cusPin);
            if (!bcPin.equalsIgnoreCase(encPin)) {
                reason = "Invalid Customer Pin";
                return false;
            }
            if (!"Active".equalsIgnoreCase(cdaf.getStatus())) {
                reason = "Customer not active";
                return false;
            }

          

            return true;


        } catch (Exception e) {
            logger.info("Ex:"+e.getMessage());
            reason="Unable to verify customer profile";
            return false;

        } finally {
            tDao.closeDBConnections();
            hDao.closeDBConnections();
        }

    }

    public boolean isValidBcoProfile(String bcoMobile, String bcoPin) {
        if(bcoMobile==null || bcoPin==null){
            reason="Invalid BCO Details";
            return false;
        }
        HashMap bcValidationHM = validateBCProfile(bcoMobile, bcoPin);
        logger.info("Validation response of bco_profile:" + bcValidationHM);
        String bcVStatus = String.valueOf(bcValidationHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(bcVStatus)) {
            reason = bcValidationHM.get("REASON").toString();
            return false;
        }

        return true;
    }

    public boolean isServiceUp(String serviceType, String serviceProvider) {
        if(serviceType==null || serviceProvider==null){
            reason="Invalid ServiceDown check Details";
            return false;
        }
        HashMap serviceDownHM = validateSeviceDown(serviceType, serviceProvider);
        logger.info("Validation response of Service_down:" + serviceDownHM);
        String serviceDownStatus = String.valueOf(serviceDownHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(serviceDownStatus)) {
            reason = serviceDownHM.get("REASON").toString();
            return false;
        }
        return true;
    }

    public boolean isValidFP(String customerMobileNo, String fpData) {
        if(customerMobileNo==null || fpData==null){
            reason="Invalid FP validation Details";
            return false;
        }
//        HashMap fpRespHM = validateFingerPrint(customerMobileNo, fpData);
        String respCode=null;
       
        
        
        try {
            ResourceBundle rb = ResourceBundleObject.getInstance();
            String fp_Through_TP = rb.getString("FP_TP");
            String fp_Server_Url = rb.getString("BIOMETRIC_SERVICE_URL");
            if (fp_Through_TP != null && fp_Through_TP.equalsIgnoreCase("1")) {

                FingerPrint fpObj = new FingerPrint(logger);
                HashMap isValidHM = fpObj.authenticateFP2(fp_Server_Url, customerMobileNo, fpData);
                respCode = isValidHM.get("STATUS").toString();
                reason = isValidHM.get("REASON").toString();
            }else{
                return true;
            }
            if(respCode!=null && respCode.equalsIgnoreCase("00")){
                return true;
            }else{
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception occured in validateSeviceDown:" + e.getMessage());
            e.printStackTrace();
            respCode = "S5";
            reason = "Unable to verify FP";
            return false;
        }
    }

    public boolean isTxnHaveproperTimegap(String sourceCusMobile, int BCOID) {
        System.out.println("sourceCusMobile:"+sourceCusMobile);
        System.out.println("BCOID:"+BCOID);
         if(sourceCusMobile==null ||BCOID==0){
            reason="Invalid Transaction Inprocess Details";
            return false;
        }
        HashMap inprocessHM = validateCheckInprocess(sourceCusMobile, BCOID);
        logger.info("Validation response of Checkinprocess:" + inprocessHM);
        String inprocessResp = String.valueOf(inprocessHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(inprocessResp)) {
            reason = inprocessHM.get("REASON").toString();
            return false;
        }
        return true;

    }

    public boolean isBcoHaveValidFloat(int bcoID, float depositAmount, String floatFlag) {
         if(bcoID==0|| depositAmount==0.0f ||floatFlag==null){
            reason="Invalid Float validation details";
            return false;
        }
        HashMap floatValidationHM = validateBCOFloat(bcoID, depositAmount, floatFlag);
        logger.info("Validation response of bco_float:" + floatValidationHM);
        String floatVStatus = String.valueOf(floatValidationHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(floatVStatus)) {
            reason = floatValidationHM.get("REASON").toString();
            return false;
        }
        return true;
    }

     public int isBcoTransTypeValidForFloatChecking(String bcoMobile,String serviceType){
         TransactionDao tdao=new TransactionDao();
         
         String serviceProvider = tdao.getBCOBank(bcoMobile);
         int bp_id=tdao.getBPId(bcoMobile);
         
         if(bcoMobile==null ||serviceType==null||serviceProvider==null||bp_id==0){
            reason = "Missing FloatSkipper(BP_ID) Details";
            return 2;
         }
         String floatSkipperServs=tdao.getServicesByBPId(serviceProvider, bp_id);
         logger.info("FloatSkipper Services="+floatSkipperServs+" BY BP_ID="+bp_id+" for "+serviceProvider);
         if(floatSkipperServs!=null){
             StringTokenizer st = new StringTokenizer(floatSkipperServs, "|");
                while (st.hasMoreTokens()) {
                    String ttype = st.nextToken();
                    if (serviceType.equalsIgnoreCase(ttype)) {
                        return 0;
                    }
                }
         }
             
         return 1;
     }
    
    public boolean isCustomerTxnWithinTxnLimits(String serviceProvider, String customerMobileNo, int amount, String serviceType) {
        if(serviceProvider==null || customerMobileNo==null || amount==0|| serviceType==null){
            reason="Invalid checkCustTxnLimits details";
            return false;
        }
        HashMap limitRespHM = validateCustomerTxnLimits(serviceProvider, customerMobileNo, amount, serviceType);
        logger.info("Validation response of Customer_txions_limits:" + limitRespHM);
        String limitResp = String.valueOf(limitRespHM.get("STATUS"));
        if (!"00".equalsIgnoreCase(limitResp)) {
            reason = limitRespHM.get("REASON").toString();
            return false;
        }
        return true;
    }

    public boolean isValidDstCustomerMapping(String dstMobile, String bcoMobileno) {
        if(dstMobile==null || bcoMobileno==null ){
            reason="Invalid validateDstCustomerMapping details";
            return false;
        }
        logger.info("validateDstCustomerMapping for DestMobile:" + dstMobile + ", bcoMobileno:" + bcoMobileno);

        try {
            if (dstMobile == null || dstMobile.length() < 10) {
                reason = "Invalid Customer Mobile Number";
                return false;
            } else if (bcoMobileno == null || bcoMobileno.length() < 10) {
                reason = "Invalid BC Mobile number";
                return false;
            }

            HibernateDAO dao = new HibernateDAO();
//            DatabaseDao dbDao = new DatabaseDao();
            BCOLoginForm bcDetails = (BCOLoginForm) dao.loadObject(BCOLoginForm.class, bcoMobileno);

            if (bcDetails == null) {
                reason = "BCO not found";
                return false;
            }

            String bcBank = bcDetails.getBcoBank();

//            ClassDao cDao2 = new ClassDao(Customer_DetailsActionForm.class, dstMobile);
            Customer_DetailsActionForm cdaf = (Customer_DetailsActionForm) dao.loadObject(Customer_DetailsActionForm.class, dstMobile);
            if (cdaf == null) {
                reason = "Customer not found";
                return false;
            }

            String cusBank = cdaf.getBankAssociated();

            if (!"Active".equalsIgnoreCase(cdaf.getStatus())) {
                reason = "Customer status is InActive";
                return false;
            }
            if (cusBank == null) {
                reason = "Customer is not mapped to Bank";
                return false;
            }
            logger.info("Customer bank:" + cusBank);
            logger.info("bc bank:" + bcBank);
            if (!bcBank.equalsIgnoreCase(cusBank)) {
                reason = "BC and Customer are not mapped to same Bank";
                return false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Exception occured in validateCustomerProfile:" + e.getMessage());
            reason = "Unable to check";
            return false;
        }
    }

 /*   public boolean isValidRequestDateTime(String reqDateTime, int allowedMinDiff) {
         if(reqDateTime==null || allowedMinDiff==0 ){
            reason="Invalid validateReqDateTime details";
            return false;
        }
         
        logger.info("validateDateTime for reqDateTime:" + reqDateTime + ", allowedMinDiff:" + allowedMinDiff);
        try {
            Date dt = new Date();
            logger.info("Current Date Time:" + dt);
            long currTime = dt.getTime();
            logger.info("Current Date Time in MillSec:" + currTime);
            SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
            logger.info("Req Date Time:" + df.parse(reqDateTime));
            long reqTime = df.parse(reqDateTime).getTime();
            logger.info("Req datetime in MillSec: " + reqTime);
            long diff = currTime - reqTime;
            logger.info("Time diff:" + diff);
            if (diff < 0) {
                reason = "User Time is faster Than ServerTime";
                return false;
            }
            int mints = (int) (diff / (60 * 1000));
            logger.info("Diff in Mints:" + mints);
            if (mints <= allowedMinDiff) {
                return true;
            } else {
                reason = "Invalid User Time ";
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception:"+e.getStackTrace());
            reason=e.getMessage();
            return false;
        }
    }
    */
    
     public boolean isTransAllowed(String cusMobileNo, String serviceType) {

         EbtValidator ebtValidator=new EbtValidator();
        try {
            if (!ebtValidator.isEbtEnabledCustomer(cusMobileNo)) {
                return true;
            }

            if (serviceType.equalsIgnoreCase(Constants.balanceEnquiry_Type) || serviceType.equalsIgnoreCase(Constants.ministatement_Type)) {
                if (!ebtValidator.isLastEBTTxnFinished(cusMobileNo)) {
                    reason = "Last EBT transaction is Inprocess";
                    logger.info(reason);
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            logger.error("Ex:"+e.getMessage());
            return false;
        }
    }
    
}
