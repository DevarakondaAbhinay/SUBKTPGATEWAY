/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.LoanOrigination;
import com.subk.form.LoanOriginationForm;
import com.subk.util.UBILoanConstants;
import com.uniphore.dao.ConnectionManager;
import java.io.Serializable;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author abhilash.d
 */
public class UBIHOLoanApplicationDao extends DatabaseDao {

    private Session session;
    private final String APPLICATION_NAME = "SUBKDB";

    public Serializable saveAndFlush(Object object) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        Serializable s = session.save(object);
        session.flush();
        return s;
    }

    public int getOperationsPendingApplicationsCount() throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        //String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and uHVerificationStatus=:uHVerificationStatus and ( HOLCVerificationStatus is null or HOLCVerificationStatus =:HOLCVerificationStatus)";
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and uHVerificationStatus=:uHVerificationStatus";
        return ((Integer) session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("uHVerificationStatus", UBILoanConstants.PENDING).iterate().next());
    }

    public List<LoanOrigination> getOperationsPendingApplications(int currentrecord, int entrysperpage) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and uHVerificationStatus=:uHVerificationStatus";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("uHVerificationStatus", UBILoanConstants.PENDING)
                .setFirstResult(currentrecord)
                .setMaxResults(entrysperpage).list();
    }

}
