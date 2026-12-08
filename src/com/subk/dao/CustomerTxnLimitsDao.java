/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.forms.Customer_LimitAmtForm;
import com.uniphore.forms.Master_TxionLimitForm;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author Ramakrishna-IT
 */
public class CustomerTxnLimitsDao extends HibernateDAO {

    public float getPerDayTxnsAmount(String customerMobile, String[] trans_types) {
        Customer_LimitAmtForm claf = null;
        float txnAmount = 0f;
        Session session = getSession();

        String query = "from Customer_LimitAmtForm where cusMobileNumber='" + customerMobile + "' and transDate>getDate()-1  and transType in (:transTypesList)";
        logger.debug(query);
        Query q = session.createQuery(query);
        q.setParameterList("transTypesList", trans_types);
        List list = q.list();
        logger.info("List:" + list);
        for (int i = 0; i < list.size(); i++) {
            claf = (Customer_LimitAmtForm) list.get(i);
            txnAmount += claf.getTransAmount();
        }
        logger.info("PerDayTxnsAmount:" + txnAmount);

        return txnAmount;
    }

    public float getPerWeekTxnsAmount(String customerMobile, String[] trans_types) {
        Customer_LimitAmtForm claf = new Customer_LimitAmtForm();
        float txnAmount = 0f;
        Session session = getSession();

        String query = "from Customer_LimitAmtForm where cusMobileNumber='" + customerMobile + "' and transDate>getDate()-7  and transType in (:transTypesList)";
        logger.debug(query);
        Query q = session.createQuery(query);
        q.setParameterList("transTypesList", trans_types);
        List list = q.list();
        logger.info("list" + list);
        for (int i = 0; i < list.size(); i++) {
            claf = (Customer_LimitAmtForm) list.get(i);
            txnAmount += claf.getTransAmount();
        }
        logger.info("PerWeekTxnsAmount" + txnAmount);

        return txnAmount;
    }

    public float getPerMonthTxnsAmount(String customerMobile, String[] trans_types) {
        Customer_LimitAmtForm claf = null;
        float txnAmount = 0f;
        Session session = getSession();

        String query = "from Customer_LimitAmtForm where cusMobileNumber='" + customerMobile + "' and transDate>getDate()-30  and transType in (:transTypesList)";
        logger.debug(query);
        Query q = session.createQuery(query);
        q.setParameterList("transTypesList", trans_types);
        List list = q.list();
        logger.info("List" + list);
        for (int i = 0; i < list.size(); i++) {
            claf = (Customer_LimitAmtForm) list.get(i);
            txnAmount += claf.getTransAmount();
        }
        logger.info("PerMonthTxnsAmount" + txnAmount);

        return txnAmount;
    }

    public int getNoOfTxnsPerDay(String customerMobile, String[] trans_types) {
        int txnscount = 0;
        Session session = getSession();

        String query = "from Customer_LimitAmtForm where cusMobileNumber='" + customerMobile + "' and transDate>getDate()  and transType in (:transTypesList)";
        logger.debug(query);
        Query q = session.createQuery(query);
        q.setParameterList("transTypesList", trans_types);
        List list = q.list();
        logger.info("List" + list);
        txnscount = list.size();
        logger.info("NoOfTxnsPerDay" + txnscount);

        return txnscount;

    }

    public List getMasterTxnionLimits(String serviceProvider) {
        try {
            return loadObjectsList(Master_TxionLimitForm.class, "serviceProvider", serviceProvider);
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }
}
