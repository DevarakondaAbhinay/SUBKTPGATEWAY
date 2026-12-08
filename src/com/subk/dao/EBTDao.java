/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.util.Constants;
import com.subk.util.DateTimeUtil;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ramakrishna-IT
 */
public class EBTDao extends TransactionDao {

    private String status;

    public String getStatus() {
        return status;
    }

    public boolean updateEbtForBcoCustomer(long transID, int bcoID, String cusMobileNo, float transAmt) {
        try {
            logger.info("EBT_Transaction_UPDATE parameters:");
            logger.info("bcoID:" + bcoID);
            logger.info("transAmt:" + transAmt);
            logger.info("transID:" + transID);
            logger.info("cusMobileNo:" + cusMobileNo);

            String procedureName = "EBT_Transaction_UPDATE";
            ArrayList inparms = new ArrayList();
            inparms.add(transID);
            inparms.add(bcoID);
            inparms.add(cusMobileNo);
            inparms.add(transAmt);
            ArrayList relt = executeProcReturnsOutParams(procedureName, inparms, 1);
            logger.info("result:" + relt);
            if (relt.isEmpty()) {
                status = "S5";
                reason = "Unable to process";
                return false;
            }
            String resp = String.valueOf(relt.get(0));
            if (resp.equalsIgnoreCase("success")) {
                status = "00";
                reason = "Success";
                return true;
            } else {
                status = "s5";
                reason = resp;
                return false;
            }
        } catch (Exception e) {
            logger.error("Exception:" + e.getMessage());
            status = "S5";
            reason = e.getMessage();
            return false;
        }
    }

    public String getBcoEbtReport(String bcoID) {
        logger.info("getBcoEbtReport for :" + bcoID);
        int cEbtAmtI = 0;
        int lastRefillAmtI = 0;


        try {
            String cEbtAmt = getBcoEbtWalletAmt(bcoID);
            String lastRefillAmt = getBcoLastRefillEbtAmt(bcoID);
            String txnsAfterRefill = getBcoEbtDetailsAfterRefill(bcoID);
            logger.info("Current Ebt Amt:" + cEbtAmt);
            logger.info("lastRefillAmt:" + lastRefillAmt);
            logger.info("txnsAfterRefill:" + txnsAfterRefill);

            try {
                cEbtAmtI = new BigDecimal(cEbtAmt).intValue();
            } catch (Exception e) {
            }
            try {
                lastRefillAmtI = new BigDecimal(lastRefillAmt).intValue();
            } catch (Exception e) {
            }


            return cEbtAmtI + "!" + lastRefillAmtI + "!" + txnsAfterRefill;

        } catch (Exception e) {
            e.printStackTrace();
            logger.error(e.getMessage());
            return null;
        }
    }

//    public String getBcoCurrentEbtAmt(String bcoID) {
//        logger.info("getBcoCurrentEbtAmt for :" + bcoID);
//        String ebtAmt = null;
//        try {
//            String query = "select EBTAmount from BCO_EBT_Wallet where BCO_ID=" + bcoID;
//            logger.info(query);
//
//            List list = executeRawQuery(query);
//            if (!list.isEmpty()) {
//                HashMap ht = (HashMap) list.get(0);
//                ebtAmt = String.valueOf(ht.get("EBTAmount"));
//            }
//        } catch (Exception e) {
//            logger.error(e.getMessage());
//        }
//        return ebtAmt;
//    }

    public String getBcoLastRefillEbtAmt(String bcoID) {
        logger.info("getBcoLastRefillEbtAmt for :" + bcoID);
        String refillEbtAmt = null;
        try {

            String query = "select top 1 Current_EBTAmount from bco_ebt_payment_details where BCO_ID=" + bcoID + " order by Updated_DateTime desc";
            logger.info(query);
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
                refillEbtAmt = String.valueOf(ht.get("Current_EBTAmount"));
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return refillEbtAmt;
    }

    public String getBcoEbtDetailsAfterRefill(String bcoID) {
        logger.info("getBcoEbtDetailsAfterRefill for :" + bcoID);
        String noOfTxns = null;
        String sumOfTxns = null;

        int noOfTxnsI = 0;
        float sumOfTxnsF = 0;

        try {

            String query = "select COUNT(1)TxnCount,SUM(Trans_Amount) TxnSum from Transaction_details where  BCO_ID=99999951 and Trans_Type='013' and Trans_DateTime> (select top 1 Updated_DateTime from bco_ebt_payment_details where BCO_ID=99999951 order by Updated_DateTime desc)";
            logger.info(query);
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
                noOfTxns = String.valueOf(ht.get("TxnCount"));
                sumOfTxns = String.valueOf(ht.get("TxnSum"));
                try {
                    noOfTxnsI = new BigDecimal(noOfTxns).intValue();
                } catch (Exception e) {
                }

                try {
                    sumOfTxnsF = new BigDecimal(sumOfTxns).floatValue();
                } catch (Exception e) {
                }

            }
        } catch (Exception e) {
            logger.error(e.getMessage());
        }

        return noOfTxnsI + "!" + sumOfTxnsF;
    }

    public String getBcoEbtTxnsDetails(String bcoID) {
        logger.info("getBcoEbtDetailsAfterRefill for :" + bcoID);
        String report = null;

        try {

            String query = "select convert(varchar,Trans_ID)+'|'+convert(varchar,Trans_Amount)+'|'+Trans_Datetime+'|'+CusMobileNo Report from transaction_details where bco_id=" + bcoID + " and trans_type='" + Constants.EBT_Type + "' and Trans_Status='success'  order by trans_id desc";
            logger.info(query);
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
                report = String.valueOf(ht.get("Report"));

            }
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return report;
    }

    public String getCusEbtAmount(String cusMobile) {
        logger.info("getCusEbtAmount for :" + cusMobile);
        String ebtAmt = null;

        try {

            String query = "select EBTAmount from Cus_Ebt_amount where cus_mobileno='" + cusMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(1);
                ebtAmt = String.valueOf(ht.get("EBTAmount"));

            }
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return ebtAmt;
    }

    public String getLastEBTtxnStatus(String cusMobile) {
        logger.info("getCusEbtAmount for :" + cusMobile);
        try {
            String query = "select top 1 Trans_Status from transaction_details where CusMobileNo='" + cusMobile + "' and Trans_Type='" + Constants.EBT_Type + "' order by Trans_ID desc";
            logger.info(query);
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(1);
                return (String) ht.get("Trans_Status");

            } else {
                reason = "No record found";
                return null;
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            reason = "Unable to get lastEbt txn status";
            return null;
        }
    }

    public String getBcoEBTEnableStatus(String bcoID) {
        try {
            logger.info("Validating EBT for BCO:" + bcoID);
            String query = "select Is_EBTEnabled from bco_profile where BCO_ID=" + bcoID;
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
                return (String) ht.get("Is_EBTEnabled");

            } else {
                reason = "No bco found";
                return null;
            }
        } catch (Exception e) {
            reason = e.getMessage();
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public String getEbtWalletEnableStatusToBco(String bcoID) {
        try {
            logger.info("Validating EBT wallet for BCO:" + bcoID);
            String query = "select Is_EBTWallet_Enabled from bco_profile where BCO_ID=" + bcoID;
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
                return (String) ht.get("Is_EBTWallet_Enabled");
            } else {
                status = "S5";
                reason = "No bco found";
                return null;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public String getEbtEnableStatusToCustomer(String cusMobile) {
        try {
            logger.info("Validating EBT for Customer:" + cusMobile);
            String query = "select Is_EBTEnabled from Cus_Profile where Cus_MobileNo='" + cusMobile + "'";
            List list = executeRawQuery(query);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
                return (String) ht.get("Is_EBTEnabled");
            } else {
                status = "S5";
                reason = "No Customer found";
                return null;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }

    public String getEbtAmountAvailableForCustomer(String cusMobile) {
        try {
            logger.info("Validating EBT for Customer:" + cusMobile);
            String query = "select EBTAmount from Cus_EBT_Amount where Cus_MobileNo='" + cusMobile + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
                return ((BigDecimal)ht.get("EBTAmount")).toString();


            } else {
                status = "S5";
                reason = "No Customer found";
                return null;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:" + e.getMessage());
            return null;
        }
    }
    
    
    
     public String getBcoEbtWalletAmt(String bcoID) {
        try {
            logger.info("Validating EBT wallet for BCO:" + bcoID);
            
            String datetime= DateTimeUtil.getDateTime();
            String query = "select EBTAmount from bco_ebt_wallet where EBT_StartDate<'"+datetime+"' and EBT_EndDate>'"+datetime+"' and bco_id=" + bcoID;
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info("Result:" + list);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
               return ((BigDecimal)ht.get("EBTAmount")).toString();
            } else {
                status = "S5";
                reason = "Wallet not found for BCO";
                return null;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:"+e.getMessage());
            return null;
        }
    }
     
     
       public String getCustomerEbtAmt(String cusMobile) {
        try {
            logger.info("Validating EBT for Customer:" + cusMobile);
            String query = "select EBTAmount from Cus_EBT_Amount where Cus_MobileNo='" + cusMobile + "'";
            logger.info(query);
            List list =executeRawQuery(query);
            logger.info("Result:" + list);
            if (!list.isEmpty()) {
                HashMap ht = (HashMap) list.get(0);
               return ((BigDecimal)ht.get("EBTAmount")).toString();
            } else {
                status = "S5";
                reason = "No Customer found";
                return null;
            }
        } catch (Exception e) {
            status = "S5";
            reason = e.getMessage();
            logger.error("Ex:"+e.getMessage());
            return null;
        }
    }
     
}