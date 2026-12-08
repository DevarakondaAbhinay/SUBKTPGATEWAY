/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.CreditBureauApplication;
import com.subk.form.CreditBureauData;
import com.subk.form.LoanOrigination;
import com.subk.form.LoanPreacquisition;
import com.subk.util.UBILoanConstants;
import com.uniphore.dao.ConnectionManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.hibernate.Session;

/**
 *
 * @author suresh
 */
public class UBICreditBureauDao extends DatabaseDao {

    private Session session;
    private final String APPLICATION_NAME = "SUBKDB";

    public Object loadObject(Class cls, Serializable searchValue) throws Exception {
//        logger.info("Loading class:" + cls);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        Object obj = session.load(cls, searchValue);
        return obj;
    }

    public Serializable saveAndFlush(Object object) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        Serializable s = session.save(object);
        session.flush();
        return s;
    }

    public void updateAndFlush(Object object) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//         session = getSession();
        session.update(object);
        session.flush();
    }

    public String getBranchIdByStaffId(String designation, String staffId) {
        String bcoId = null;
        try {
            String query = "";
            if (designation == null || designation.equalsIgnoreCase("BC")) {
                query = "select Branch_ID from BCO_Profile where BCO_MobileNo='" + staffId + "'";
            } else {
                query = "select distinct Branch_ID from BCO_Profile where SupervisorID='" + staffId + "'";
            }
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (String) map.get("Branch_ID");
                return bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }

    public HashMap getOdAndCibilByApplicationId(String applicationId) {
        HashMap map = null;
        try {
            String query = "select OD,Cibil from loanorigination l join LoanPreacquisition p on l.applicationId=p.applicationId join Unit_OD_Status u on l.SolID_CODE=u.solID where l.applicationid='" + applicationId + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return map;
            } else {
                map = (HashMap) list.get(0);
                return map;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return map;
        }
    }

    public List<String> getUnitsListByTeId(int teId) {
        List<String> unitsList = new ArrayList<>();
        try {
            String query = "select UnitId from UnitMapping_CIBIL where TeId='" + teId + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                for (int i = 0; i < list.size(); i++) {
                    HashMap map = (HashMap) list.get(i);
                    unitsList.add((String) map.get("UnitId"));
                }
                return unitsList;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }

    public List<String> getCSRListByTeId(int teId) {
        List<String> unitsList = new ArrayList<>();
        try {
            String query = "select BCO_MobileNo  from BCO_Profile where Branch_ID in(select UnitId from UnitMapping_CIBIL where TeId='" + teId + "')";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                for (int i = 0; i < list.size(); i++) {
                    HashMap map = (HashMap) list.get(i);
                    unitsList.add((String) map.get("BCO_MobileNo"));
                }
                return unitsList;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        List<String> unitsList = new ArrayList<>();
        unitsList.add("suresh");
        unitsList.add("kumar");
        unitsList.add("suresh");
        System.out.println(unitsList);
        Set<String> unitsSet = new HashSet<>();
        unitsSet.add("suresh");
        unitsSet.add("kumar");
        unitsSet.add("suresh");
        System.out.println(unitsSet);
    }

    public Set<String> getCSRAndFXSetByCmId(int cmId) {
        Set<String> unitsList = new HashSet<>();
        try {
            String query = "select BCO_MobileNo,SupervisorID  from BCO_Profile where Branch_ID in(select UnitId from UnitMapping_CIBIL where CmId='" + cmId + "')";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                for (int i = 0; i < list.size(); i++) {
                    HashMap map = (HashMap) list.get(i);
                    unitsList.add((String) map.get("BCO_MobileNo"));
                    unitsList.add((String) map.get("SupervisorID"));
                }
                return unitsList;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }

    public HashMap getApplicantDetailsById(Long applicationId, List<String> bcoIdslist) {
        HashMap map = null;
        logger.info("Bco list:" + bcoIdslist);
        String bcos = "(";
        if (bcoIdslist != null && bcoIdslist.size() > 0) {
            for (int i = 0; i < bcoIdslist.size(); i++) {
                bcos += bcoIdslist.get(i) + ",";
            }
            bcos = bcos.substring(0, bcos.length() - 1) + ")";
        }
        try {
            String query = "select ApplicantName,MobileNo from LoanPreacquisition where BCO_ID in " + bcos + " and ApplicationId='" + applicationId + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return map;
            } else {
                map = (HashMap) list.get(0);
                return map;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return map;
        }
    }

    public List<CreditBureauData> pendingForCIBILApproval(String loginId, String customerType) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and fieldStaffId=:fieldStaffId";
        if (customerType != null) {
            query += " and customerType is not null";
        } else {
            query += " and customerType is null";
        }
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.PROCESS)
                .setParameter("fieldStaffId", loginId)
                .list();
    }

    public List<CreditBureauData> CIBILClearedApplications(String loginId, String customerType) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and fieldStaffId=:fieldStaffId";
        if (customerType != null) {
            query += " and customerType is not null";
        } else {
            query += " and customerType is null";
        }
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.APPROVED)
                .setParameter("fieldStaffId", loginId)
                .list();
    }

    public List<CreditBureauData> CIBILClearedGuarantorApplicationsByApplicationId(String applicationId) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and applicationId=:applicationId and customerType is not null";
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.APPROVED)
                .setParameter("applicationId", applicationId)
                .list();
    }
    
    public int getCbCIBILRejectedApplicationsCount(List<String> csrList) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(cbId) from CreditBureauData where cbStatus=:cbStatus and fieldStaffId IN(:fieldStaffId)";
        return ((Integer) session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.REJECTED)
                .setParameterList("fieldStaffId", csrList).iterate().next());
    }
    
    public List<CreditBureauData> CIBILRejectedApplications(List<String> csrList, int currentRecord, int entriesPerPage) throws Exception {
        System.out.println("List::::::::::::::::::::::::::   "+csrList);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and fieldStaffId IN(:fieldStaffId)";
        System.out.println("Query To String::::::::::::::   "+query.toString());
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.REJECTED)
                .setParameterList("fieldStaffId", csrList)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage)
                .list();
    }
    public List<CreditBureauData> CIBILRejectedApplicationsForMobile(List<String> csrList) throws Exception {
        System.out.println("List::::::::::::::::::::::::::   "+csrList);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and fieldStaffId IN(:fieldStaffId)";
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.REJECTED)
                .setParameterList("fieldStaffId", csrList)
                .list();
    }

    public int getpendingForReportUploadCount(List<String> unitsList) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(cbId) from CreditBureauData where cbStatus=:cbStatus and cbVerificationStatus=:cbVerificationStatus and branchId IN(:branchId)";
        return ((Integer) session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.PROCESS)
                .setParameter("cbVerificationStatus", UBILoanConstants.PENDING)
                .setParameterList("branchId", unitsList)
                .iterate().next());
    }
    
    public List<CreditBureauData> pendingForReportUpload(List<String> unitsList, int currentRecord, int entriesPerPage) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and cbVerificationStatus=:cbVerificationStatus and branchId IN(:branchId)";
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.PROCESS)
                .setParameter("cbVerificationStatus", UBILoanConstants.PENDING)
                .setParameterList("branchId", unitsList)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage)
                .list();
    }

    public CreditBureauData getCreditBureauDataByCibilId(long cbId) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from CreditBureauData where cbId=:cbId";
        return (CreditBureauData) session.createQuery(query).setParameter("cbId", cbId).uniqueResult();
    }
    
    public int getReportUploadedApplicationsCount(List<String> unitsList) throws Exception {
         List<String> statussList = new ArrayList<String>();
        statussList.add(UBILoanConstants.PROCESS);
        statussList.add(UBILoanConstants.COMPLETED);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(cbId) from CreditBureauData where cbStatus NOT IN(:cbStatus) and branchId IN(:branchId)";
        return ((Integer) session.createQuery(query)
                 .setParameterList("cbStatus", statussList)
                .setParameterList("branchId", unitsList).iterate().next());
    }
    

    public List<CreditBureauData> ReportUploadedApplications(List<String> unitsList, int currentRecord, int entriesPerPage) throws Exception {
        List<String> statussList = new ArrayList<String>();
        statussList.add(UBILoanConstants.PROCESS);
        statussList.add(UBILoanConstants.COMPLETED);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus NOT IN(:cbStatus) and branchId IN(:branchId)";
        return session.createQuery(query)
                .setParameterList("cbStatus", statussList)
                .setParameterList("branchId", unitsList)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage)
                .list();
    }

    public int getPendingForCIBILVerificationCount() throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(cbId) from CreditBureauData where cbStatus=:cbStatus and opVerificationStatus =:opVerificationStatus";
        return ((Integer) session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.PROCESS)
                .setParameter("opVerificationStatus", UBILoanConstants.PENDING).iterate().next());
    }

    public List<CreditBureauData> getPendingForCIBILVerification(int currentRecord, int entriesPerPage) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and opVerificationStatus =:opVerificationStatus";
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.PROCESS)
                .setParameter("opVerificationStatus", UBILoanConstants.PENDING)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }

    public int getPendingForCIBILClearenceCount(Set<String> csrFXSet) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(cbId) from CreditBureauData where cbStatus=:cbStatus and cbVerificationStatus=:cbVerificationStatus and cmVerificationStatus =:cmVerificationStatus and fieldStaffId IN(:fieldStaffId)";
        return ((Integer) session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.PROCESS)
                .setParameter("cbVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameterList("fieldStaffId", csrFXSet).iterate().next());
    }

    public List<CreditBureauData> getPendingForCIBILClearence(int currentRecord, int entriesPerPage, Set<String> csrList) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and cbVerificationStatus=:cbVerificationStatus and cmVerificationStatus =:cmVerificationStatus and fieldStaffId IN(:fieldStaffId)";
        return session.createQuery(query)
                .setParameter("cbStatus", UBILoanConstants.PROCESS)
                .setParameter("cbVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameterList("fieldStaffId", csrList)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }

    public int getCMCIBIApplicationsCount(String verificationStatus, Set<String> csrFXSet) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(cbId) from CreditBureauData where cbStatus=:cbStatus and cmVerificationStatus =:cmVerificationStatus and fieldStaffId IN(:fieldStaffId)";
        return ((Integer) session.createQuery(query)
                .setParameter("cbStatus", verificationStatus)
                .setParameter("cmVerificationStatus", verificationStatus)
                .setParameterList("fieldStaffId", csrFXSet).iterate().next());
    }

    public List<CreditBureauData> getCMCIBILApplications(int currentRecord, int entriesPerPage, String verificationStatus, Set<String> csrFXSet) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from CreditBureauData where cbStatus=:cbStatus and cmVerificationStatus =:cmVerificationStatus and fieldStaffId IN(:fieldStaffId)";
        return session.createQuery(query)
                .setParameter("cbStatus", verificationStatus)
                .setParameter("cmVerificationStatus", verificationStatus)
                .setParameterList("fieldStaffId", csrFXSet)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }

    public List<CreditBureauApplication> getApplications(List<CreditBureauData> list) {
        List<CreditBureauApplication> bureauApplications = new ArrayList<CreditBureauApplication>();
        for (CreditBureauData bureauData : list) {
            CreditBureauApplication bureauApplication = new CreditBureauApplication();

            bureauApplication.setCbId(bureauData.getCbId());
            bureauApplication.setCibilScore(bureauData.getCibilScore());
            bureauApplication.setKycUpload1(bureauData.getKycUpload1());
            bureauApplication.setKycUpload2(bureauData.getKycUpload2());
            bureauApplication.setCibilConcernFormUpload(bureauData.getCibilConcernFormUpload());
            bureauApplication.setAadharFrontUpload(bureauData.getAadharFrontUpload());
            bureauApplication.setAadharBackUpload(bureauData.getAadharBackUpload());
            bureauApplication.setApplicantName(bureauData.getApplicantName());
            bureauApplication.setShopName(bureauData.getShopName());
            bureauApplication.setAddress(bureauData.getAddress());
            bureauApplication.setMobileNo(bureauData.getMobileNo());
            bureauApplication.setLoanAmount(bureauData.getLoanAmount());
            bureauApplication.setAadharNumber(bureauData.getAadharNumber());
            bureauApplication.setApplicationId(bureauData.getApplicationId());
            bureauApplication.setCustomerType(bureauData.getCustomerType());
            bureauApplication.setSubkId(bureauData.getSubkId());
            bureauApplication.setCibilScore(bureauData.getCibilScore());
            bureauApplication.setCibilReportUpload(bureauData.getCibilReportUpload());
            bureauApplication.setFieldStaffUpdatedDatetime(bureauData.getFieldStaffUpdatedDatetime());
            bureauApplication.setCbUpdatedDatetime(bureauData.getCbUpdatedDatetime());
            bureauApplication.setCbVerificationStatus(bureauData.getCbVerificationStatus());
            bureauApplication.setCbRemarks(bureauData.getCbRemarks());
            bureauApplication.setCmVerificationStatus(bureauData.getCmVerificationStatus());
            bureauApplication.setCmUpdatedDatetime(bureauData.getCmUpdatedDatetime());
            bureauApplication.setCmRemarks(bureauData.getCmRemarks());

            bureauApplications.add(bureauApplication);
        }
        return bureauApplications;
    }

    public boolean checkCustomermobilenoisExist(String mobileno, String aadharno) {
        boolean isexist = false;
        System.out.println("..........checkCustomermobilenoisExist Dao Start............");
        try {
            session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
            String query = "select count(cbId) from CreditBureauData where  mobileNo=:mobileNo";
            System.out.println("Mobile No Query.........   "+query);
            int count = ((Integer) session.createQuery(query)
                    .setParameter("mobileNo", mobileno)
                    .iterate().next());
            if (count >= 1) {
                isexist = false;
            } else {
                String query1 = "select count(aadharNumber) from CreditBureauData where  aadharNumber=:aadharno";
                System.out.println("Mobile No Query.........   "+query1);
                int aadharno1 = ((Integer) session.createQuery(query1)
                        .setParameter("aadharno", aadharno)
                        .iterate().next());
                if (aadharno1 == 0) {
                    isexist = true;
                } else {
                    isexist = false;
                }
            }
           
        } catch (Exception e) {
            isexist = false;
            e.printStackTrace();
            System.out.println("Exception Occured in checkCustomermobilenoisExist:.......  " + e.getMessage());
        }
        System.out.println("..........checkCustomermobilenoisExist Dao End............");
         return isexist;
    }
    
    public int getCIBILPendingAtCMApplicationsCount(List<String> unitsList) throws Exception {
         List<String> statussList = new ArrayList<String>();
        statussList.add(UBILoanConstants.PROCESS);
        statussList.add(UBILoanConstants.COMPLETED);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(cbId) from CreditBureauData where cmVerificationStatus=:cmVerificationStatus and branchId IN(:branchId)";
        return ((Integer) session.createQuery(query)
                 .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameterList("branchId", unitsList).iterate().next());
    }
    
    public List<CreditBureauData> CIBILPendingAtCMApplications(List<String> unitsList, int currentRecord, int entriesPerPage) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from CreditBureauData where cmVerificationStatus=:cmVerificationStatus and branchId IN(:branchId)";
        return session.createQuery(query)
                .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameterList("branchId", unitsList)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage)
                .list();
    }
   // updateCibilAadharNo
    
    public boolean updateCibilAadharNo(String aadharNumber, String cbId) throws Exception {
        System.out.println("updateCibilAadharNo dao class**********************");
        System.out.println("Cibil ID"+cbId+"            Aadhaar NUmber" +aadharNumber);
        long id = Long.valueOf(cbId);
        boolean issaved = true;
        try {
            session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
            String query = "update  CreditBureauData  set aadharNumber=:aadharNumber where cbId=:cbId";
            int count = session.createQuery(query)
                    .setParameter("aadharNumber", aadharNumber)
                    .setParameter("cbId", id).executeUpdate();

            if (count > 0) {
                issaved = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.info("Exception Occured >>>>>>>>>" + e.getMessage());
           issaved = false;
        }
        return issaved;
    }

}
