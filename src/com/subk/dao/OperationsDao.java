/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.LoanOrigination;
import com.subk.form.OperationskApplication;
import com.subk.util.DateTimeUtil;
import com.subk.util.UBILoanConstants;
import com.uniphore.dao.ConnectionManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author suresh
 */
public class OperationsDao extends DatabaseDao{
    private Session session;
    private final String APPLICATION_NAME = "SUBKDB";
    public Serializable saveAndFlush(Object object) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        Serializable s = session.save(object);
        session.flush();
        return s;
    }
    public int getPendingForReviewCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and opVerificationStatus =:opVerificationStatus";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("opVerificationStatus", UBILoanConstants.PENDING).iterate().next());
    }
    public List<LoanOrigination> getPendingForReview(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and opVerificationStatus =:opVerificationStatus";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("opVerificationStatus", UBILoanConstants.PENDING)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public int getReviewedApplicationsCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and opVerificationStatus =:opVerificationStatus";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("opVerificationStatus", UBILoanConstants.APPROVED).iterate().next());
    }
    public List<LoanOrigination> getReviewedApplications(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and opVerificationStatus =:opVerificationStatus";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("opVerificationStatus", UBILoanConstants.APPROVED)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public void updateOPVerificationStatus(String status,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update LoanOrigination set opVerificationStatus =:opVerificationStatus,opUpdatedDatetime =:opUpdatedDatetime,pickedByHelpDeskId =:pickedByHelpDeskId where applicationId =:applicationId";
        session.createQuery(query)
        .setParameter("opVerificationStatus", status)
        .setParameter("opUpdatedDatetime", DateTimeUtil.getDateTime())
        .setParameter("pickedByHelpDeskId",null)
        .setParameter("applicationId", applicationId)
        .executeUpdate();
    }
    public void updateCusMobileNo(String cusMobileNo,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update LoanPreacquisition set cus_MobileNo =:cus_MobileNo where applicationId =:applicationId";
        session.createQuery(query)
        .setParameter("cus_MobileNo", cusMobileNo)     
        .setParameter("applicationId", applicationId)
        .executeUpdate();
    }
    public List<OperationskApplication> getApplications(List<LoanOrigination> list){
        List<OperationskApplication> operationskApplications=new ArrayList<OperationskApplication>();
        for (LoanOrigination origination:list) {
            OperationskApplication operationskApplication=new OperationskApplication();
            
            operationskApplication.setApplicationId(origination.getApplicationId());
            operationskApplication.setApplicantName(origination.getLoanPreacquisition().getApplicantName());
            operationskApplication.setCusMobileNo(origination.getLoanPreacquisition().getCus_MobileNo());
            operationskApplication.setPermanentAddress(origination.getLoanPreacquisition().getAddress());
            
            operationskApplications.add(operationskApplication);
        }
        return operationskApplications;
    }
}
