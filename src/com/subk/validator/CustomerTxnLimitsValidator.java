/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.CustomerTxnLimitsDao;
import com.uniphore.forms.Master_TxionLimitForm;
import com.uniphore.util.ResourceBundleObject;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import java.util.StringTokenizer;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna-IT
 */
public class CustomerTxnLimitsValidator {

    public static String MIN_LIMIT = "TXN_AMT_LIMIT_MIN";
    public static String MAX_LIMIT = "TXN_AMT_LIMIT_MAX";
    public static String DAY_LIMIT = "TXN_AMT_LIMIT_DAY";
    public static String WEEK_LIMIT = "TXN_AMT_LIMIT_WEEK";
    public static String MONTH_LIMIT = "TXN_AMT_LIMIT_MONTH";
    public static String NOOFDAY_LIMIT = "TXN_COUNT_LIMIT_DAY";

    public HashMap validateTxnlimits(String serviceProvider, String sourceCusMobile, int transAmtI, String trans_type, Logger logger) {

        logger.info("serviceProvider:" + serviceProvider);
        logger.debug("CusMobile:" + sourceCusMobile);
        logger.info("transAmtI:" + transAmtI);
        logger.info("trans_type:" + trans_type);
        HashMap respMap = new HashMap();
        respMap.put("STATUS", "S5");
        respMap.put("REASON", "Fail");
        ResourceBundle rb = null;
        boolean limitEnabled = false;
        try {
            rb = ResourceBundleObject.getInstance();
        } catch (Exception e) {
        }
        CustomerTxnLimitsDao limitsDao = new CustomerTxnLimitsDao();
        try {
            Master_TxionLimitForm masterLimit = null;
            List list = limitsDao.getMasterTxnionLimits(serviceProvider);
            logger.info("Response:" + list);
            for (int i = 0; i < list.size(); i++) {
                masterLimit = (Master_TxionLimitForm) list.get(i);
                String transTypes1 = masterLimit.getTransTypes();
                if (transTypes1 == null || transTypes1.equalsIgnoreCase("")) {
                    break;
                }
                StringTokenizer st = new StringTokenizer(transTypes1, "|");
                String transTypes[] = new String[st.countTokens()];
                int j = 0;
                while (st.hasMoreTokens()) {
                    String ttype = st.nextToken();
                    transTypes[j++] = ttype;
                    if (trans_type.equalsIgnoreCase(ttype)) {
                        limitEnabled = true;
                    }
                }
                logger.info(transTypes);
                if (limitEnabled) {
                    Integer min = masterLimit.getMintxion();
                    Integer max = masterLimit.getMaxtxion();
                    Integer perdayLimit = masterLimit.getPerDay();
                    Integer perWeekLimit = masterLimit.getPerWeek();
                    Integer perMonthLimit = masterLimit.getPermonth();
                    Integer noOfTxnsDayLimit = masterLimit.getNoOfTxionDay();

                    logger.info("min:" + min + ", max:" + max + ",perdayLimit:" + perdayLimit + ",perWeekLimit:" + perWeekLimit + ",perMonthLimit:" + perMonthLimit + ",noOfTxnsDayLimit:" + noOfTxnsDayLimit);


                    if (min != null && transAmtI < min) {
                        logger.info("Customer  txn amount  less than min_limit");
                        logger.info("Customer reached min_limit");
                        String resp = rb.getString(MIN_LIMIT).toString();
                        logger.info("Response:" + resp);
                        respMap.put("STATUS", "S1");
                        respMap.put("REASON", resp);
                        return respMap;
                    }
                    if (max != null && transAmtI > max) {
                        logger.info("Customer  txn amount  greater than max_limit");
                        logger.info("Customer reached max_limit");
                        String resp = rb.getString(MAX_LIMIT).toString();
                        logger.info("Response:" + resp);
                        respMap.put("STATUS", "S1");
                        respMap.put("REASON", resp);
                        return respMap;
                    }
                    float perDayTxnsAmount = limitsDao.getPerDayTxnsAmount(sourceCusMobile, transTypes);
                    logger.info("Customer total txns Amount per day:" + perDayTxnsAmount);
                    if (perdayLimit != null && perdayLimit < (perDayTxnsAmount + transAmtI)) {
                        //  return "invalid_TxionTransAmtDay";
                        logger.info("Customer per day txn amount become:" + (perDayTxnsAmount + transAmtI));
                        logger.info("Customer perDay limit reached");
                        String resp = rb.getString(DAY_LIMIT).toString();
                        logger.info("Response:" + resp);
                        respMap.put("STATUS", "S1");
                        respMap.put("REASON", resp);

                        return respMap;
                    }

                    float perWeekTxnsAmount = limitsDao.getPerWeekTxnsAmount(sourceCusMobile, transTypes);
                    logger.info("Customer total txns Amount per week:" + perWeekTxnsAmount);
                    if (perWeekLimit != null && perWeekLimit < (perWeekTxnsAmount + transAmtI)) {
                        //   return "invalid_TxionTransAmtWeek";
                        logger.info("Customer perWeek limit reached");
                        String resp = rb.getString(WEEK_LIMIT).toString();
                        logger.info("Response:" + resp);
                        respMap.put("STATUS", "S1");
                        respMap.put("REASON", resp);

                        return respMap;
                    }


                    float perMonthTxnsLimit = limitsDao.getPerMonthTxnsAmount(sourceCusMobile, transTypes);
                    logger.info("Customer total txns Amount per Month:" + perMonthTxnsLimit);
                    if (perMonthLimit != null && perMonthLimit < (perMonthTxnsLimit + transAmtI)) {
                        //return "invalid_TxionTransAmtMonth";

                        logger.info("Customer perMonth limit reached");
                        String resp = rb.getString(MONTH_LIMIT).toString();
                        logger.info("Response:" + resp);
                        respMap.put("STATUS", "S1");
                        respMap.put("REASON", resp);
                        return respMap;

                    }


                    int noOfTxnsDay = limitsDao.getNoOfTxnsPerDay(sourceCusMobile, transTypes);
                    logger.info("Customer Number of txns per Day:" + noOfTxnsDay);
                    if (noOfTxnsDayLimit != null && noOfTxnsDayLimit < (noOfTxnsDay + 1)) {
                        //return "invalid_TxionNoTrans";
                        logger.info("Customer number of txns perDay reached");
                        String resp = rb.getString(NOOFDAY_LIMIT).toString();
                        logger.info("Response:" + resp);
                        respMap.put("STATUS", "S1");
                        respMap.put("REASON", resp);
                        return respMap;

                    }

                }

            }


            respMap.put("STATUS", "00");
            respMap.put("REASON", "SUCCESS");
            return respMap;


        } catch (Exception txnLimiterr) {
            logger.info("txnLimiterr: " + txnLimiterr.getMessage());
            respMap.put("STATUS", "S5");
            respMap.put("REASON", "Unable to verify limits");
            return respMap;
        } finally {
            logger.info("Final response from CustomerTxnLimits :" + respMap);

        }
    }
}
