/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.EBTDao;
import com.subk.util.Constants;
import java.math.BigDecimal;

/**
 *
 * @author Ramakrishna-IT
 */
public class EbtValidator extends TransactionValidator {

    private String status;

    public String getStatus() {
        return status;
    }

    public boolean isEbtEnabledBC(String bcoID) {
        EBTDao ebtDao = new EBTDao();
        try {
            logger.info("Validating EBT for BCO:" + bcoID);

            String ebtStatus = ebtDao.getBcoEBTEnableStatus(bcoID);
            if (ebtStatus == null || !ebtStatus.equalsIgnoreCase("YES")) {
                status = "S5";
                reason = "EBT is not Mapped";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:" + e.getMessage());
            return false;
        } finally {
            ebtDao.closeDBConnections();
        }
    }

    public boolean isEbtWalletEnabled(String bcoID) {
        EBTDao ebtDao = new EBTDao();
        try {
            logger.info("Validating EBT wallet for BCO:" + bcoID);
            String ebtWalletStatus = ebtDao.getEbtWalletEnableStatusToBco(bcoID);
            if (ebtWalletStatus == null || !ebtWalletStatus.equalsIgnoreCase("YES")) {
                status = "S5";
                reason = "EBT Wallet is not Mapped";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:" + e.getMessage());
            return false;
        } finally {
            ebtDao.closeDBConnections();
        }
    }

    public boolean isEbtEnabledCustomer(String cusMobile) {
        EBTDao ebtDao = new EBTDao();
        try {
            logger.info("Validating EBT for Customer:" + cusMobile);
            String ebtStatus = ebtDao.getEbtEnableStatusToCustomer(cusMobile);
            if (ebtStatus == null || !ebtStatus.equalsIgnoreCase("YES")) {
                status = "S5";
                reason = "EBT is not Mapped";
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:" + e.getMessage());
            return false;
        } finally {
            ebtDao.closeDBConnections();
        }
    }

    public boolean isEbtAmountAvailableForCustomer(String cusMobile, String transAmt) {
        EBTDao ebtDao = new EBTDao();
        try {
            logger.info("Validating EBT for Customer:" + cusMobile);
            String ebtAmt = ebtDao.getEbtAmountAvailableForCustomer(cusMobile);
            BigDecimal bigDec = new BigDecimal(ebtAmt);
            int amt = bigDec.intValue();
            logger.info("Ebt Amount:" + amt);
            logger.info("Trans Amount:" + Integer.parseInt(transAmt));
            if (amt >= Integer.parseInt(transAmt)) {
                if ((amt - Integer.parseInt(transAmt)) == 0 || amt - Integer.parseInt(transAmt) >= 10) {
                    return true;
                } else {
                    status = "S5";
                    reason = "Please withdraw your total EBT amount:" + amt;
                    return false;
                }
            } else {
                status = "S5";
                reason = "Insufficient Customer EBT amt " + amt;
                return false;
            }

        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:"+e.getMessage());
            return false;
        }finally{
            ebtDao.closeDBConnections();
                    
        }
    }

    public boolean isBcoHaveEbtWallet(String bcoID, String transAmt) {
        EBTDao ebtDao=new EBTDao();
        try {
            logger.info("Validating EBT wallet for BCO:" + bcoID);
             String ebtAmt = ebtDao.getBcoEbtWalletAmt(bcoID);
             
             if(ebtAmt==null){
                 reason=ebtDao.getReason();
                 return false;
             }
             BigDecimal bigDec = new BigDecimal(ebtAmt);
                int amt = bigDec.intValue();
                int transAmtI = Integer.parseInt(transAmt);
                logger.info("Ebt Amount:" + amt);

                if (amt >= transAmtI) {
                    return true;
                } else {
                    status = "S5";
                    reason = "Insufficient Wallet for BCO";
                    return false;
                }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:"+e.getMessage());
            return false;
        }finally{
            ebtDao.closeDBConnections();
        }
    }

    public boolean isCustomerHaveEbtAmt(String cusMobile) {
        EBTDao ebtDao=new EBTDao();
        try {
            logger.info("Validating EBT for Customer:" + cusMobile);
            
            String ebtAmt = ebtDao.getCustomerEbtAmt(cusMobile);
              BigDecimal bigDec = new BigDecimal(ebtAmt);
                int amt = bigDec.intValue();

                logger.info("Ebt Amount:" + amt);

                if (amt > 0) {
                    return true;
                } else {
                    return false;
                }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:"+e.getMessage());
            return false;
        }
    }

    public boolean validateDetails(String bcoMobile, String bcoPin, String cusMobile, String transAmt) {
        EBTDao ebtDao=new EBTDao();
        try{
        if (bcoMobile == null || bcoPin == null) {
            reason = "Invalid BCO Details";
            return false;
        }

        if (cusMobile == null) {
            reason = "Invalid customer Mobile";
            return false;
        }

        if (transAmt == null) {
            reason = "Invalid transaction Amt";
            return false;
        }

        if (!isValidBcoProfile(bcoMobile, bcoPin)) {
            return false;
        }
//        if (ebtValidator.isEbtEnabledCustomer(cusMobile) && ebtValidator.isCustomerHaveEbtAmt(cusMobile)) {
//        }
        if (!isEbtAmountAvailableForCustomer(cusMobile, transAmt)) {
            return false;
        }

        int bcoId =ebtDao.getBcoId(bcoMobile);
        if (!isEbtEnabledBC(String.valueOf(bcoId))) {
            return false;
        }

        if (!isEbtWalletEnabled(String.valueOf(bcoId))) {
            if (!isBcoHaveValidFloat(bcoId, Float.valueOf(transAmt), Constants.INC_FLOAT_FLAG)) {
                return false;
            }
        } else {
            if (!isBcoHaveEbtWallet(String.valueOf(bcoId), transAmt)) {
                return false;
            }
        }
        }finally{
            ebtDao.closeDBConnections();
        }
        
        return true;
    }

    public boolean isLastEBTTxnFinished(String cusMobileNo) {
        EBTDao ebtDao = new EBTDao();
        try {

            String trans_status = ebtDao.getLastEBTtxnStatus(cusMobileNo);

            if (trans_status != null && trans_status.equalsIgnoreCase("InProcess")) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return false;
        }finally{
            ebtDao.closeDBConnections();
        }
    }

   
      
      
      
}
