/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.NPALoanCollection;
import com.uniphore.dao.ConnectionManager;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author suresh
 */
public class SB_NPA_Dao extends DatabaseDao{
    private Session session;
    private final String APPLICATION_NAME = "SUBKDB";
    public Serializable saveAndFlush(Object object) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        Serializable s = session.save(object);
        session.flush();
        return s;
    }
    public void saveOrUpdateObject(Object object) throws Exception{
//        session=getSession();
         session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        session.saveOrUpdate(object);
        session.flush();
    }
    public int getIncentivePercentageByNPA_Type_Id(int npa_type_id) {
        int incPer = 0;
        try {
            String query = "select Incentive_Percentage from NPA_Incentives_Master where NPA_Type_ID='" + npa_type_id + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return incPer;
            } else {
                HashMap map = (HashMap) list.get(0);
                incPer = (Integer) map.get("Incentive_Percentage");
                return incPer;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return incPer;
        }
    }
    public List<NPALoanCollection> getNPALoanCollections(String bcoId,String fromDate,String toDate)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from NPALoanCollection where bcoId =:bcoId and substring(submittedDate,1,8) between :fromDate and :toDate ";
        return session.createQuery(query)
                .setParameter("bcoId", bcoId)
                .setParameter("fromDate", fromDate)
                .setParameter("toDate", toDate)
                .list();
    }
}
