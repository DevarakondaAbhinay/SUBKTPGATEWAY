/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.HelpDeskCallData;
import com.subk.form.HelpDeskHistory;
import com.subk.form.HelpDeskRemarks;
import com.subk.form.HelpdeskApplication;
import com.subk.form.LoanOrigination;
import com.subk.form.ClusterManagerHistory;
import com.subk.form.OperationskApplication;
import com.subk.util.DateTimeUtil;
import com.subk.util.UBILoanConstants;
import com.uniphore.dao.ConnectionManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.hibernate.Session;

/**
 *
 * @author suresh
 */
public class UBIHelpDeskDao extends DatabaseDao{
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
    public String getActivityByCode(String code) {
        String bcoId = null;
        try {
            String query = "select DESCRIPTION from Master_Activity where CODE='" + code + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (String) map.get("DESCRIPTION");
                return bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }
    public String getVillageNameBySubkId(String subkId) {
        String bcoId = null;
        try {
            String query = "select VillageDesc from Master_UBI_Location_Data  join SavingAccountProfile on AreaStateCode=Permanent_State_CODE and DistrictCode=Permanent_District and SubDistrictCode=PermSubDistrict and VillageCode=PermVillage where SubkId='" + subkId + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                return null;
            } else {
                HashMap map = (HashMap) list.get(0);
                bcoId = (String) map.get("VillageDesc");
                return bcoId;
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
            return null;
        }
    }
    public void getBusinessAddressAndCsrDetailsByApplicationId(LoanOrigination loanOrigination) {
        try {
            String query = "select p . applicationid , f.State ,b.BCO_Name as CsrName,EmpName as UnitName, CONCAT ( Comm_HusbandFatherName , ',' , Comm_HouseNoName , ',' , Comm_StreetNoName , ',' , Comm_LandMark , ',' , Comm_City_CODE , ',' , Comm_District , ',' , Comm_State_CODE , ',' , Comm_Pincode , ',' , Comm_Telephone ) Business_address from LoanPreacquisition p join LoanOrigination l on p . applicationid = l . ApplicationId join SavingAccountProfile s on l . SubkId = s . SubKId join Field_Staff f on l . SolID_CODE = f . EmpID join BCO_Profile b on b. BCO_ID = p . BCO_ID where p . ApplicationId ='" + loanOrigination.getApplicationId() + "'";
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                
            } else {
                HashMap map = (HashMap) list.get(0);
                loanOrigination.setState((String) map.get("State"));
                loanOrigination.setCsrName((String) map.get("CsrName"));
                loanOrigination.setUnitName((String) map.get("UnitName"));
                loanOrigination.setBusinessAddress((String) map.get("Business_address"));
                
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
        }
    }
    public int getPendingCallsCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and bCVerificationStatus=:bCVerificationStatus and hdVerificationStatus =:hdVerificationStatus and mobileNoUpdationFlag is null and callDataReviewFlag is null";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("bCVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("hdVerificationStatus", UBILoanConstants.PENDING).iterate().next());
    }
    public List<LoanOrigination> getPendingCalls(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and bCVerificationStatus=:bCVerificationStatus and hdVerificationStatus =:hdVerificationStatus and mobileNoUpdationFlag is null and callDataReviewFlag is null";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("bCVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("hdVerificationStatus", UBILoanConstants.PENDING)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public int getCallCompletedApplicationsCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and bCVerificationStatus=:bCVerificationStatus and hdVerificationStatus =:hdVerificationStatus";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("bCVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("hdVerificationStatus", UBILoanConstants.APPROVED).iterate().next());
    }
    public List<LoanOrigination> getCallCompletedApplications(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and bCVerificationStatus=:bCVerificationStatus and hdVerificationStatus =:hdVerificationStatus";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("bCVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("hdVerificationStatus", UBILoanConstants.APPROVED)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public int getCompletedApplicationsCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and bCVerificationStatus=:bCVerificationStatus and cmVerificationStatus =:cmVerificationStatus";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("bCVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("cmVerificationStatus", UBILoanConstants.APPROVED).iterate().next());
    }
    public List<LoanOrigination> getCompletedApplications(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and bCVerificationStatus=:bCVerificationStatus and cmVerificationStatus =:cmVerificationStatus";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("bCVerificationStatus", UBILoanConstants.APPROVED)
                .setParameter("cmVerificationStatus", UBILoanConstants.APPROVED)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public int getRejectedApplicationsCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and hdVerificationStatus =:hdVerificationStatus";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.REJECTED)
                .setParameter("hdVerificationStatus", UBILoanConstants.REJECTED).iterate().next());
    }
    public List<LoanOrigination> getRejectedApplications(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and hdVerificationStatus =:hdVerificationStatus";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.REJECTED)
                .setParameter("hdVerificationStatus", UBILoanConstants.REJECTED)
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public LoanOrigination getPendingApplicationById(Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationId=:applicationId";
        return (LoanOrigination)session.createQuery(query).setParameter("applicationId", applicationId).uniqueResult();
    }
    public String getApplicantShopeName(Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "Select c.shopName from LoanPreacquisition p,CreditBureauData c  where p.CibilId=CONVERT(varchar,c.cbId) and p.applicationId=:applicationId";
        return (String)session.createQuery(query).setParameter("applicationId", applicationId).uniqueResult();
    }
    public List<HelpDeskRemarks> getHelpDeskRemarks()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from HelpDeskRemarks where status=:status";
        return session.createQuery(query)
                .setParameter("status", "Active").list();
    }
    public List<HelpDeskHistory> getHelpDeskHistory(Long applicationId)throws Exception{
        List<HelpDeskHistory> historys=new ArrayList<HelpDeskHistory>();
        try {
            String query = "select empname,applicationId,dateTime,cusMobileNo,remarksId from helpdesk_history h join Field_staff f on h.userid=f.empid and h.applicationId ="+applicationId;
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                
            } else {
                for(int i=0;i<list.size();i++){
                    HelpDeskHistory helpDeskHistory=new HelpDeskHistory();
                    HashMap map = (HashMap) list.get(i);
                    helpDeskHistory.setUserId(String.valueOf(map.get("empname")));
                    helpDeskHistory.setApplicationId(Long.parseLong((String)map.get("applicationId")));
                    helpDeskHistory.setDateTime((String) map.get("dateTime"));
                    helpDeskHistory.setPhoneNo((String) map.get("cusMobileNo"));
                    helpDeskHistory.setRemarksId((Integer) map.get("remarksId"));
                    
                    historys.add(helpDeskHistory);
                }
                
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
        }
        return historys;
    }
    public List<ClusterManagerHistory> getOperationsHistory(Long applicationId)throws Exception{
        List<ClusterManagerHistory> historys=new ArrayList<ClusterManagerHistory>();
        try {
            String query = "select empname,applicationId,dateTime,cusMobileNo,remarks from operations_history h join Field_staff f on h.userid=f.empid and h.applicationId ="+applicationId;
            logger.info(query);
            List list = executeRawQuery(query);
            logger.info(list);
            if (list.isEmpty()) {
                
            } else {
                for(int i=0;i<list.size();i++){
                    ClusterManagerHistory managerHistory=new ClusterManagerHistory();
                    HashMap map = (HashMap) list.get(i);
                    managerHistory.setUserId(String.valueOf(map.get("empname")));
                    managerHistory.setApplicationId((Long) map.get("applicationId"));
                    managerHistory.setDateTime((String) map.get("dateTime"));
                    managerHistory.setPhoneNo((String) map.get("cusMobileNo"));
                    managerHistory.setRemarks((String) map.get("remarks"));
                    
                    historys.add(managerHistory);
                }
                
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
        }
        return historys;
    }
    public void setPickFlag(String loginId,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update LoanOrigination set pickedByHelpDeskId =:pickedByHelpDeskId where applicationId =:applicationId";
        session.createQuery(query)
        .setParameter("pickedByHelpDeskId", loginId)
        .setParameter("applicationId", applicationId)
        .executeUpdate();
    }
    public void updateHdVerificationStatusAndCallDataFlag(String status,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update LoanOrigination set hdVerificationStatus =:hdVerificationStatus,hdUpdatedDatetime =:hdUpdatedDatetime,mobileNoUpdationFlag =:mobileNoUpdationFlag,callDataReviewFlag =:callDataReviewFlag where applicationId =:applicationId";
        session.createQuery(query)
        .setParameter("hdVerificationStatus", status)
        .setParameter("hdUpdatedDatetime", DateTimeUtil.getDateTime())
        .setParameter("mobileNoUpdationFlag", null)
        .setParameter("callDataReviewFlag", "True")
        .setParameter("applicationId", applicationId)
        .executeUpdate();
    }
//    public void updateOPVerificationStatus(String status,Long applicationId)throws Exception{
//        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        String query = "update LoanOrigination set opVerificationStatus =:opVerificationStatus,opUpdatedDatetime =:opUpdatedDatetime where applicationId =:applicationId";
//        session.createQuery(query)
//        .setParameter("opVerificationStatus", status)
//        .setParameter("opUpdatedDatetime", DateTimeUtil.getDateTime())        
//        .setParameter("applicationId", applicationId)
//        .executeUpdate();
//    }
    public HelpDeskCallData getHelpDeskCallDataById(Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from HelpDeskCallData where applicationId=:applicationId";
        return (HelpDeskCallData)session.createQuery(query).setParameter("applicationId", applicationId).uniqueResult();
    }
    public void updateCmVerificationStatusAndMobileNoFlag(String status,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update LoanOrigination set cmVerificationStatus =:cmVerificationStatus,cmUpdatedDatetime =:cmUpdatedDatetime,mobileNoUpdationFlag =:mobileNoUpdationFlag,callDataReviewFlag =:callDataReviewFlag where applicationId =:applicationId";
        session.createQuery(query)
        .setParameter("cmVerificationStatus", status)
        .setParameter("cmUpdatedDatetime", DateTimeUtil.getDateTime()) 
        .setParameter("mobileNoUpdationFlag", "True")
        .setParameter("callDataReviewFlag", null)
        .setParameter("applicationId", applicationId)
        .executeUpdate();
    }
    public void updateCmVerificationStatusAndCallDataFlag(String status,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update LoanOrigination set cmVerificationStatus =:cmVerificationStatus,cmUpdatedDatetime =:cmUpdatedDatetime,mobileNoUpdationFlag =:mobileNoUpdationFlag,callDataReviewFlag =:callDataReviewFlag where applicationId =:applicationId";
        session.createQuery(query)
        .setParameter("cmVerificationStatus", status)
        .setParameter("cmUpdatedDatetime", DateTimeUtil.getDateTime())  
        .setParameter("mobileNoUpdationFlag", null)
        .setParameter("callDataReviewFlag", "True")
        .setParameter("applicationId", applicationId)
        .executeUpdate();
    }
    public int getPendingForMobileNoUpdationCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and cmVerificationStatus =:cmVerificationStatus and mobileNoUpdationFlag =:mobileNoUpdationFlag";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameter("mobileNoUpdationFlag", "True")
                .iterate().next());
    }
    public List<LoanOrigination> getPendingForMobileNoUpdation(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and cmVerificationStatus =:cmVerificationStatus and mobileNoUpdationFlag =:mobileNoUpdationFlag";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameter("mobileNoUpdationFlag", "True")
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public int getPendingForCallDataReviewCount()throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(applicationId) from LoanOrigination where applicationStatus=:applicationStatus and cmVerificationStatus =:cmVerificationStatus and callDataReviewFlag =:callDataReviewFlag";
        return ((Integer)session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameter("callDataReviewFlag", "True")
                .iterate().next());
    }
    public List<LoanOrigination> getPendingForCallDataReview(int currentRecord,int entriesPerPage)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from LoanOrigination where applicationStatus=:applicationStatus and cmVerificationStatus =:cmVerificationStatus and callDataReviewFlag =:callDataReviewFlag";
        return session.createQuery(query)
                .setParameter("applicationStatus", UBILoanConstants.PROCESS)
                .setParameter("cmVerificationStatus", UBILoanConstants.PENDING)
                .setParameter("callDataReviewFlag", "True")
                .setFirstResult(currentRecord)
                .setMaxResults(entriesPerPage).list();
    }
    public void updateCMVerificationStatusAndMobileNoFlag(String status,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update LoanOrigination set cmVerificationStatus =:cmVerificationStatus,cmUpdatedDatetime =:cmUpdatedDatetime,pickedByHelpDeskId =:pickedByHelpDeskId,mobileNoUpdationFlag =:mobileNoUpdationFlag where applicationId =:applicationId";
        session.createQuery(query)
        .setParameter("cmVerificationStatus", null)
        .setParameter("cmUpdatedDatetime", null)
        .setParameter("pickedByHelpDeskId",null)
        .setParameter("mobileNoUpdationFlag",null)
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
    public void updateCMVerificationStatusAndHdVerificationStatus(String status,Long applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "";
        if (UBILoanConstants.APPROVED.equalsIgnoreCase(status)) {
            query = "update LoanOrigination set hdVerificationStatus =:hdVerificationStatus,hdUpdatedDatetime =:hdUpdatedDatetime,cmVerificationStatus =:cmVerificationStatus,cmUpdatedDatetime =:cmUpdatedDatetime,pickedByHelpDeskId =:pickedByHelpDeskId where applicationId =:applicationId";
        } else {
            query = "update LoanOrigination set hdVerificationStatus =:hdVerificationStatus,hdUpdatedDatetime =:hdUpdatedDatetime,cmVerificationStatus =:cmVerificationStatus,cmUpdatedDatetime =:cmUpdatedDatetime,pickedByHelpDeskId =:pickedByHelpDeskId,applicationStatus = '"+UBILoanConstants.REJECTED+"',UpdatedDatetime = '"+DateTimeUtil.getDateTime()+"' where applicationId =:applicationId";
        }
        session.createQuery(query)
        .setParameter("hdVerificationStatus", status)
        .setParameter("hdUpdatedDatetime",DateTimeUtil.getDateTime())
        .setParameter("cmVerificationStatus", status)
        .setParameter("cmUpdatedDatetime", DateTimeUtil.getDateTime())
        .setParameter("pickedByHelpDeskId",null)
        .setParameter("applicationId", applicationId)
        .executeUpdate();
    }
    public HashMap getFieldStaffNamesByIds(Set<Integer> fieldStaffSet)throws Exception{
        HashMap<String, String> hashMap=new HashMap<String, String>();
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select empID,empName from FieldStaffLoginForm where empID IN(:empID)";
        if(!fieldStaffSet.isEmpty()){
            List<Object[]> fieldStaffs= (List<Object[]>)session.createQuery(query).setParameterList("empID", fieldStaffSet).list();
            for(Object[] fieldStaff: fieldStaffs)
               hashMap.put(String.valueOf(fieldStaff[0]), (String)fieldStaff[1]);
        }
         return hashMap;
    }
    public HashMap getCsrDetailsByApplicationIds(List<LoanOrigination> loanOriginationlist) {
        HashMap<Long, String> hashMap=new HashMap<Long, String>();
        try {
            String bcos = "(";
            if (loanOriginationlist != null && loanOriginationlist.size() > 0) {
                for (int i = 0; i < loanOriginationlist.size(); i++) {
                    bcos += loanOriginationlist.get(i).getApplicationId() + ",";
                }
                bcos = bcos.substring(0, bcos.length() - 1) + ")";
            }
            String query = "select p . applicationid , f.State ,b.BCO_Name as CsrName,EmpName as UnitName from LoanPreacquisition p join LoanOrigination l on p . applicationid = l . ApplicationId join SavingAccountProfile s on l . SubkId = s . SubKId join Field_Staff f on l . SolID_CODE = f . EmpID join BCO_Profile b on b. BCO_ID = p . BCO_ID where p . ApplicationId in" + bcos;
            logger.info(query);
            if (loanOriginationlist != null){
                List list = executeRawQuery(query);
                logger.info(list);
                if (list.isEmpty()) {

                } else {
                    if (list != null && list.size() > 0) {
                        for (int i = 0; i < list.size(); i++) {
                            HashMap map = (HashMap) list.get(i);
                            hashMap.put((Long) map.get("applicationid"), (String) map.get("State")+"|"+(String) map.get("CsrName")+"|"+(String) map.get("UnitName"));
                        }
                    }
                }
            }
        } catch (Exception ex) {
            logger.error("Exception:" + ex.getMessage());
        }
        return hashMap;
    }
    public List<HelpdeskApplication> getApplications(List<LoanOrigination> list,HashMap<String,String> fieldStaffList,HashMap<Long,String> csrDetailsList){
        List<HelpdeskApplication> helpdeskApplications=new ArrayList<HelpdeskApplication>();
        for (LoanOrigination origination:list) {
            HelpdeskApplication helpdeskApplication=new HelpdeskApplication();
            helpdeskApplication.setApplicationId(origination.getApplicationId());
            helpdeskApplication.setApplicantName(origination.getLoanPreacquisition().getApplicantName());
            helpdeskApplication.setCusMobileNo(origination.getLoanPreacquisition().getCus_MobileNo());
            String csrData[]=csrDetailsList.get(origination.getApplicationId()).split("\\|");
            helpdeskApplication.setState(csrData[0]);
            helpdeskApplication.setCsrName(csrData[1]);
            helpdeskApplication.setUnitName(csrData[2]);
            helpdeskApplication.setHelpdeskUserName(fieldStaffList.get(origination.getPickedByHelpDeskId()));
            
            helpdeskApplication.setDateOfSubmision(origination.getbCUpdatedDatetime());
            if(UBILoanConstants.APPROVED.toString().equalsIgnoreCase(origination.getCmVerificationStatus())){
                helpdeskApplication.setApprovedBy(UBILoanConstants.CM.toString());
                helpdeskApplication.setUpdatedDatetime(origination.getCmUpdatedDatetime());
            }else if(UBILoanConstants.APPROVED.toString().equalsIgnoreCase(origination.getHdVerificationStatus())){
                helpdeskApplication.setApprovedBy(UBILoanConstants.HD.toString());
                helpdeskApplication.setUpdatedDatetime(origination.getHdUpdatedDatetime());
            }
            if(UBILoanConstants.REJECTED.toString().equalsIgnoreCase(origination.getCmVerificationStatus())){
                helpdeskApplication.setRejectedBy(UBILoanConstants.CM.toString());
                helpdeskApplication.setUpdatedDatetime(origination.getCmUpdatedDatetime());
            }else if(UBILoanConstants.REJECTED.toString().equalsIgnoreCase(origination.getHdVerificationStatus())){
                helpdeskApplication.setRejectedBy(UBILoanConstants.HD.toString());
                helpdeskApplication.setUpdatedDatetime(origination.getHdUpdatedDatetime());
            }
            if(UBILoanConstants.PENDING.toString().equalsIgnoreCase(origination.getCmVerificationStatus())){
                helpdeskApplication.setUpdatedDatetime(origination.getCmUpdatedDatetime());
            }else if(UBILoanConstants.PENDING.toString().equalsIgnoreCase(origination.getHdVerificationStatus())){
                helpdeskApplication.setUpdatedDatetime(origination.getHdUpdatedDatetime());
            }
            
            helpdeskApplications.add(helpdeskApplication);
        }
        return helpdeskApplications;
    }
    public HelpdeskApplication getApplication(LoanOrigination loanOrigination,String shopeName){
        HelpdeskApplication helpdeskApplication=new HelpdeskApplication();
            helpdeskApplication.setApplicationId(loanOrigination.getApplicationId());
            helpdeskApplication.setApplicantName(loanOrigination.getLoanPreacquisition().getApplicantName());
            helpdeskApplication.setCusMobileNo(loanOrigination.getLoanPreacquisition().getCus_MobileNo());
            helpdeskApplication.setPermanentAddress(loanOrigination.getLoanPreacquisition().getAddress());
            helpdeskApplication.setHelpdeskUserName(loanOrigination.getPickedByHelpDeskId());
            
            helpdeskApplication.setVillageName(getVillageNameBySubkId(loanOrigination.getSubkId()));
            helpdeskApplication.setLoanAmount(loanOrigination.getLoanPreacquisition().getLoanAmount());
            helpdeskApplication.setLoanPurpose(loanOrigination.getLoanPreacquisition().getLoanPurpose());
            helpdeskApplication.setInterestRate(loanOrigination.getInterestRate());
            helpdeskApplication.setEMI(loanOrigination.getLoanPreacquisition().getEMI());
            helpdeskApplication.setActivity(getActivityByCode(loanOrigination.getActivityCode()));
            if("101".equalsIgnoreCase(loanOrigination.getProductCode()))
                helpdeskApplication.setLoanProcessingFee("1");
            else
                helpdeskApplication.setLoanProcessingFee("0");
            helpdeskApplication.setState(loanOrigination.getState());
            helpdeskApplication.setCsrName(loanOrigination.getCsrName());
            helpdeskApplication.setUnitName(loanOrigination.getUnitName());
            helpdeskApplication.setBusinessAddress(loanOrigination.getBusinessAddress());
            helpdeskApplication.setShopName(shopeName);
        
        return helpdeskApplication;
    }
}
