/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.HOLC_TransactionForm;
import com.subk.form.HolcApprovels;
import com.subk.form.LoanApplication;
import com.subk.form.LoanOrigination;
import com.subk.form.LoanOriginationForm;
import com.subk.form.UBILoanProduct;
import com.subk.form.UnitODStatus;
import com.subk.util.UBILoanConstants;
import com.uniphore.dao.ConnectionManager;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author suresh
 */
public class UBILoanDao extends DatabaseDao{
    private Session session;
    private final String APPLICATION_NAME = "SUBKDB";
    public Serializable saveAndFlush(Object object) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        Serializable s = session.save(object);
        session.flush();
        return s;
    }
    public UnitODStatus getUnitODStatus(String solID)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from UnitODStatus where solID=:solID";
        return (UnitODStatus)session.createQuery(query).setParameter("solID", solID).uniqueResult();
    }
    public List<HolcApprovels> getHolcApprovels(long applicationid)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from HolcApprovels where applicationid=:applicationid";
        return session.createQuery(query).setParameter("applicationid", applicationid).list();
    }
    public HolcApprovels getLatestHolcApprovelByApplicationid(long applicationid)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from HolcApprovels where applicationid=:applicationid order by updateDateTime desc";
        return (HolcApprovels)session.createQuery(query).setParameter("applicationid", applicationid)
                .setMaxResults(1)
                .uniqueResult();
    }
    public List<HOLC_TransactionForm> getHolcProfiles(List<Integer> empidsList)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from HOLC_TransactionForm where empId in(:empId)";
        return session.createQuery(query).setParameterList("empId", empidsList).list();
    }
    public List<UBILoanProduct> getUBILoanProducts()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from UBILoanProduct ";
        return session.createQuery(query).list();
    }
    public UBILoanProduct getUBILoanProductByProcCode(long procCode)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from UBILoanProduct where productCode=:productCode";
        return (UBILoanProduct)session.createQuery(query).setParameter("productCode", procCode).uniqueResult();
    }
    public int getHOLCPendingApplicationsCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        //String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and uHVerificationStatus=:uHVerificationStatus and ( HOLCVerificationStatus is null or HOLCVerificationStatus =:HOLCVerificationStatus)";
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and uHVerificationStatus=:uHVerificationStatus and HOLCVerificationStatus =:HOLCVerificationStatus";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("uHVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("HOLCVerificationStatus", UBILoanConstants.PENDING).iterate().next());
    }
    public List<LoanOrigination> getHOLCPendingApplications(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and uHVerificationStatus=:uHVerificationStatus and HOLCVerificationStatus =:HOLCVerificationStatus";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("uHVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("HOLCVerificationStatus", UBILoanConstants.PENDING)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public int getHOLCApplicationsCount(String status)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where HOLCVerificationStatus=:HOLCVerificationStatus";
        return ((Integer)session.createQuery(query)
                .setParameter("HOLCVerificationStatus", status).iterate().next());
    }
    public List<LoanOrigination> getHOLCApplications(String status,int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where HOLCVerificationStatus=:HOLCVerificationStatus";
        return session.createQuery(query)
                .setParameter("HOLCVerificationStatus", status)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public List<LoanApplication> getLoans(List<LoanOrigination> list){
        List<LoanApplication> loanApplications=new ArrayList<LoanApplication>();
        for (LoanOrigination origination:list) {
            LoanApplication loanApplication=new LoanApplication();
            loanApplication.setApplicationId(origination.getApplicationId());
            loanApplication.setCreatedDatetime(convertDatetime(origination.getLoanPreacquisition().getCreatedDatetime()));
            loanApplication.setApplicantName(origination.getLoanPreacquisition().getApplicantName());
            loanApplication.setCus_MobileNo(origination.getLoanPreacquisition().getCus_MobileNo());
            loanApplication.setVillage(origination.getLoanPreacquisition().getVillage());
            loanApplication.setfXVerificationStatus(origination.getfXVerificationStatus());
            loanApplication.setFxUpdatedDatetime(convertDatetime(origination.getFxUpdatedDatetime()));
            loanApplication.setfXAppraisalVerificationStatus(origination.getfXAppraisalVerificationStatus());
            loanApplication.setFxAppraisalUpdatedDatetime(convertDatetime(origination.getFxAppraisalUpdatedDatetime()));
            loanApplication.settEVerificationStatus(origination.gettEVerificationStatus());
            loanApplication.settEUpdatedDatetime(convertDatetime(origination.gettEUpdatedDatetime()));
            loanApplication.setuHVerificationStatus(origination.getuHVerificationStatus());
            loanApplication.setuHUpdatedDatetime(convertDatetime(origination.getuHUpdatedDatetime()));
            loanApplication.setHOLCVerificationStatus(origination.getHOLCVerificationStatus());
            loanApplication.setHOLCUpdatedDatetime(convertDatetime(origination.getHOLCUpdatedDatetime()));
            loanApplication.setBankVerificationStatus(origination.getBankVerificationStatus());
            loanApplication.setBankUpdatedDatetime(convertDatetime(origination.getBankUpdatedDatetime()));
            loanApplication.setSolid_code(origination.getSolId());
            loanApplications.add(loanApplication);
        }
        return loanApplications;
    }
    private String convertDatetime(String datetime) {
        if (datetime == null) {
            return null;
        }
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMddHHmmss");
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd-MM-yyyy");
        String s = "";
        try {
            s = sdf2.format(sdf1.parse(datetime));
        } catch (Exception e) {
        }
        return s;
    }
}
