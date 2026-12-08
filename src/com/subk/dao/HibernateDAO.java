/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.BCOAlertResponseHistory;
import com.subk.form.FXAppraisalForm;
import com.subk.form.ISO_Response;
import com.uniphore.dao.ConnectionManager;
import com.subk.form.TransactionDetails;
import com.uniphore.forms.KBTopTenTransactionsForm;
import com.uniphore.util.TripleDES;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author Murali
 */
public class HibernateDAO extends DatabaseDao {

    private Session session;
    private final String APPLICATION_NAME = "SUBKDB";

    public Object loadObject(Class cls, Serializable searchValue) throws Exception {
//        logger.info("Loading class:" + cls);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        Object obj = session.load(cls, searchValue);
        return obj;
    }

    public List loadObjectsList(Class cls, String searchProperty, Serializable searchValue) throws Exception {
        List list = null;
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        String query = "from " + cls.getName() + " where " + searchProperty + "='" + searchValue + "'";
        logger.info("Query:" + query);
        list = session.createQuery(query).list();
        return list;
    }

    public List loadObjectsList(String hqlQuery) throws Exception {
        List list = null;
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        //String query="from "+cls.getName()+" where "+searchProperty+"='"+searchValue+"'";
        logger.info("Query:" + hqlQuery);
        list = session.createQuery(hqlQuery).list();
        return list;
    }
    
    //here this method returns the top 3 records of given query
    public List top3LoadObjectsList(String hqlQuery) throws Exception {
        List list = null;
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        //String query="from "+cls.getName()+" where "+searchProperty+"='"+searchValue+"'";
        logger.info("Query:" + hqlQuery);
        list = session.createQuery(hqlQuery).setMaxResults(3).list();
        return list;
    }

//    public Serializable saveObject(Object object) {
//        return session.save(object);
//    }
    public void saveOrUpdateObject(Object object) throws Exception{
//        session=getSession();
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        session.saveOrUpdate(object);
        session.flush();
    }

//    public void flushSession() {
//        super.flushSession();
//    }

    public void mergeAndFlush(Object object) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        session.merge(object);
        session.flush();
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

    //method is created By Suresh, For the Purpose of Transaction Details
    public List loadObjectsList(Class cls, String transDate, List<String> serviceTypes,int bcoId) throws Exception {
        List list = null;
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
//        session = getSession();
        String query = "from " + cls.getName() + " where bcoID =:bcoID and transDateTime like :transDate and transType in (:types)";
        logger.info("Query:" + query);
        list = session.createQuery(query)
                .setParameter("bcoID",bcoId)
                .setParameter("transDate",transDate+'%')
                .setParameterList("types", serviceTypes)
                .list();
        return list;
    }
    public int getTotalTransactions(Class cls, String transDate, List<String> serviceTypes,int bcoId) throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select count(transID) from " + cls.getName() + " where bcoID =:bcoID and transDateTime like :transDate and transType in (:types)";
        return ((Integer)session.createQuery(query)
                .setParameter("bcoID",bcoId)
                .setParameter("transDate",transDate+'%')
                .setParameterList("types", serviceTypes)
                .iterate().next());
    }
    public List<TransactionDetails> getAllTransaction(Class cls, String transDate, List<String> serviceTypes,int bcoId,int firstResult,int maxResults)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from " + cls.getName() + " where bcoID =:bcoID and transDateTime like :transDate and transType in (:types)";
        return session.createQuery(query)
                .setParameter("bcoID",bcoId)
                .setParameter("transDate",transDate+'%')
                .setParameterList("types", serviceTypes)
                .setFirstResult(firstResult)
                .setMaxResults(maxResults)
                .list();
    }
    public List getTopTransaction(Class cls, int bcoId, String frmdate, String toDate) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        // String query = " from " + cls.getName() + " where bcoID =:bcoID order by transDateTime desc";
        frmdate = frmdate.concat("000000");
        toDate = toDate.concat("235959");

        String query = " from " + cls.getName() + " where bcoID =:bcoID and transDateTime  BETWEEN :stDate and :edDate";
        logger.info("Query:" + query);

        return session.createQuery(query)
                .setParameter("bcoID", bcoId)
                .setParameter("stDate", frmdate)
                .setParameter("edDate", toDate)
                // .setMaxResults(maxResults)
                .list();
    }
    
    public List getTopTransactionMitraPortal(Class cls, int bcoId) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
       
        String query = " from " + cls.getName() + " where bcoID =:bcoID";
        logger.info("Query:" + query);

        return session.createQuery(query)
                .setParameter("bcoID", bcoId)
                 // .setMaxResults(maxResults)
                .list();
    }
    
    //method to fetch top ten KB Transaction of ONUS and OFFUS
    public List<KBTopTenTransactionsForm> getTopTenKBTransaction(int bcoId) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        List<KBTopTenTransactionsForm> topTenTransactionsForms = new ArrayList<KBTopTenTransactionsForm>();
        String query = "select top 10 Trans_ID, Trans_Type,BCO_ID,Trans_Amount,Trans_Datetime,Trans_Status,\n"
                + "	CusMobileNo,IIF(ir.CATI_Ser1='607270','ONUS','OFFUS') Bank_Type\n"
                + "from transaction_details td\n"
                + "join ISO_Request ir on td.Trans_ID=ir.TransNumber\n"
                + "where service_provider_name='kb' and trans_type like '06%' and BCO_ID='" + bcoId + "' order by trans_datetime ";
        logger.info("Query:" + query);
        List list = executeRawQuery(query);
        if (list.isEmpty()) {
            return null;
        } else {
            for (int i = 0; i <list.size(); i++) {
                KBTopTenTransactionsForm tenTransactionsForm = new KBTopTenTransactionsForm();
                HashMap map = (HashMap) list.get(i);
                tenTransactionsForm.setTransID((Long) map.get("Trans_ID"));
                tenTransactionsForm.setBankType((String) map.get("Bank_Type"));
                tenTransactionsForm.setTransType((String) map.get("Trans_Type"));
                tenTransactionsForm.setTransDateTime((String) map.get("Trans_Datetime"));
                tenTransactionsForm.setCusMobileNo((String) map.get("CusMobileNo"));
                tenTransactionsForm.setBcoID((Long) map.get("BCO_ID"));
                tenTransactionsForm.setTransAMT((BigDecimal) (map.get("Trans_Amount")));
                tenTransactionsForm.setTransStatus((String) map.get("Trans_Status"));
                topTenTransactionsForms.add(tenTransactionsForm);
            }
        }
        return topTenTransactionsForms;
    }

    public List<ISO_Response> getAllTransactionsWithBalance(Class cls, List<Long> list) throws Exception {
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from " + cls.getName() + " where transNumber in (:ids)";
        logger.info("Query:" + query);
        return session.createQuery(query)
                .setParameterList("ids", list)
                .list();
    }
    public List getBcoAlertMessages(Class cls,int bcoId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = " from " + cls.getName() + " where bcoID =:bcoID and (confirmationStatus is null or Confirmation_Status not in ('Agree'))" ;
        logger.info("Query:" + query);
        return session.createQuery(query)
                .setParameter("bcoID",bcoId)
                .list();
    }
    public List getBcoAlertTypes(Class cls,List<String> messageTypes)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from " + cls.getName() + " where id in (:ids)";
        logger.info("Query:" + query);
        return session.createQuery(query)
                .setParameterList("ids", messageTypes)
                .list();
    }
    public void updateMessageSentCount(Class cls,int count,String date,long id)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update " + cls.getName() + " set messageSentCount =:count,lastSentDate =:date where messageId =:id";
        session.createQuery(query)
                .setParameter("count", count)
                .setParameter("date", date)
                .setParameter("id", id)
                .executeUpdate();
    }
    public void updateMessageAlertConfirmation(Class cls,String confStatus,String confDate,String bcResponse,long msgId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update " + cls.getName() + " set confirmationStatus =:confStatus,confirmationDate =:confDate,bcResponse =:bcResponse where messageId =:id";
        session.createQuery(query)
                .setParameter("confStatus", confStatus)
                .setParameter("confDate", confDate)
                .setParameter("bcResponse", bcResponse)
                .setParameter("id", msgId)
                .executeUpdate();
    }
    public void updateUH_Recommendation(String remarks,String loanAmount,String instalmentAmount,String noOfMonths,String applicationId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update FXAppraisalForm set UH_Appraisal_Comments =:remarks,UH_Recommended_LoanAmount =:loanAmount,UH_Recommended_InstalmentAmount =:instalmentAmount,UH_Recommended_NoOfMonths =:noOfMonths where ApplicationId =:applicationId";
        session.createQuery(query)
                .setParameter("remarks", remarks)
                .setParameter("loanAmount", loanAmount)
                .setParameter("instalmentAmount", instalmentAmount)
                .setParameter("noOfMonths", noOfMonths)
                .setParameter("applicationId", applicationId)
                .executeUpdate();
    }
    public Map getRecommendations(String applicationId)throws Exception{
        Map map=new HashMap();
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select fx.FX_Recommended_LoanAmount, fx.FX_Recommended_InstalmentAmount,fx.FX_Recommended_NoOfMonths,fx.UH_Recommended_LoanAmount,fx.UH_Recommended_InstalmentAmount,fx.UH_Recommended_NoOfMonths,fx.UH_Appraisal_Comments,lp.loanAmount from FXAppraisalForm fx, LoanPreacquisition lp where lp.applicationId=fx.ApplicationId and fx.ApplicationId =:applicationId";
        Query q=session.createQuery(query)
                .setParameter("applicationId", applicationId);
        List<Object[]> employees= (List<Object[]>)q.list();
     for(Object[] employee: employees){

         map.put("FX_Recommended_LoanAmount",employee[0]);
         map.put("FX_Recommended_InstalmentAmount",employee[1]);
         map.put("FX_Recommended_NoOfMonths",employee[2]);
         map.put("UH_Recommended_LoanAmount",employee[3]);
         map.put("UH_Recommended_InstalmentAmount",employee[4]);
         map.put("UH_Recommended_NoOfMonths",employee[5]);
         map.put("UH_Appraisal_Comments",employee[6]);
         map.put("LoanAmount",employee[7]); 
        }
        return map;
    }
    public void updateFieldStaffPassword(Class cls,String newPassword,String loginId)throws Exception{
        String key = "THISISASAMPLETRIPLEDESKEY";
        TripleDES myEncryptor = null;
        myEncryptor = new TripleDES(key);
        String secretpin = null;
        secretpin = myEncryptor.encrypt(newPassword);

        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update " + cls.getName() + " set authPin =:authPin where empID =:empID";
        session.createQuery(query)
                .setParameter("authPin", secretpin)
                .setParameter("empID", Integer.parseInt(loginId))
                .executeUpdate();
    }
    public void UpdateGuarantorDetailsInFXAppraisal(FXAppraisalForm appraisalForm)throws Exception{
        System.out.println("UpdateGuarantorDetailsInFXAppraisal::  "+appraisalForm);
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update FXAppraisalForm set TypeOfGuarantor =:TypeOfGuarantor,GuarantorName =:GuarantorName,GuarantorPhoto =:GuarantorPhoto,GuarantorIDProofType =:GuarantorIDProofType,GuarantorIDProofValue =:GuarantorIDProofValue,GuarantorIDProofUpload =:GuarantorIDProofUpload,GuarantorAddressProofType =:GuarantorAddressProofType,GuarantorAddressProofValue =:GuarantorAddressProofValue,GuarantorAddressProofUpload =:GuarantorAddressProofUpload,GuarantorIncomeOrAssertValue =:GuarantorIncomeOrAssertValue,GuarantorIncomeOrAssertUpload =:GuarantorIncomeOrAssertUpload,GuarantorProfessional =:GuarantorProfessional,GuarantorContactNo =:GuarantorContactNo,GuarantorRelationshipWithApplicant =:GuarantorRelationshipWithApplicant,GuarantorIdCardUpload =:GuarantorIdCardUpload,GuarantorITRLastYear1Upload =:GuarantorITRLastYear1Upload,GuarantorITRLastYear2Upload =:GuarantorITRLastYear2Upload,GuarantorBankStatementUpload =:GuarantorBankStatementUpload,GuarantorCibil =:GuarantorCibil,GuarantorCibilUpload =:GuarantorCibilUpload,GuarantorCurrentAddressHNo =:GuarantorCurrentAddressHNo,GuarantorCurrentAddressFloor =:GuarantorCurrentAddressFloor,GuarantorCurrentAddressStreet =:GuarantorCurrentAddressStreet,GuarantorCurrentAddressLocality =:GuarantorCurrentAddressLocality,GuarantorCurrentAddressLandmark =:GuarantorCurrentAddressLandmark,GuarantorCurrentAddressPlace =:GuarantorCurrentAddressPlace,GuarantorCurrentAddressDist =:GuarantorCurrentAddressDist,GuarantorCurrentAddressPin =:GuarantorCurrentAddressPin,GuarantorBusinessAddressShopName =:GuarantorBusinessAddressShopName,GuarantorBusinessAddressHNo =:GuarantorBusinessAddressHNo,GuarantorBusinessAddressFloor =:GuarantorBusinessAddressFloor,GuarantorBusinessAddressStreet =:GuarantorBusinessAddressStreet,GuarantorBusinessAddressLocality =:GuarantorBusinessAddressLocality,GuarantorBusinessAddressLandmark =:GuarantorBusinessAddressLandmark,GuarantorBusinessAddressPlace =:GuarantorBusinessAddressPlace,GuarantorBusinessAddressDist =:GuarantorBusinessAddressDist,GuarantorBusinessAddressPin =:GuarantorBusinessAddressPin,GuarantorPermanentAddressHNo =:GuarantorPermanentAddressHNo,GuarantorPermanentAddressFloor =:GuarantorPermanentAddressFloor,GuarantorPermanentAddressStreet =:GuarantorPermanentAddressStreet,GuarantorPermanentAddressLocality =:GuarantorPermanentAddressLocality,GuarantorPermanentAddressLandmark =:GuarantorPermanentAddressLandmark,GuarantorPermanentAddressPlace =:GuarantorPermanentAddressPlace,GuarantorPermanentAddressDist =:GuarantorPermanentAddressDist,GuarantorPermanentAddressPin =:GuarantorPermanentAddressPin where ApplicationId =:applicationId";
        session.createQuery(query)
                .setParameter("TypeOfGuarantor", appraisalForm.getTypeOfGuarantor())
                .setParameter("GuarantorName", appraisalForm.getGuarantorName())
                .setParameter("GuarantorPhoto", appraisalForm.getGuarantorPhoto())
                .setParameter("GuarantorIDProofType", appraisalForm.getGuarantorIDProofType())
                .setParameter("GuarantorIDProofValue", appraisalForm.getGuarantorIDProofValue())
                .setParameter("GuarantorIDProofUpload", appraisalForm.getGuarantorIDProofUpload())
                .setParameter("GuarantorAddressProofType", appraisalForm.getGuarantorAddressProofType())
                .setParameter("GuarantorAddressProofValue", appraisalForm.getGuarantorAddressProofValue())
                .setParameter("GuarantorAddressProofUpload", appraisalForm.getGuarantorAddressProofUpload())
                .setParameter("GuarantorIncomeOrAssertValue", appraisalForm.getGuarantorIncomeOrAssertValue())
                .setParameter("GuarantorIncomeOrAssertUpload", appraisalForm.getGuarantorIncomeOrAssertUpload())
                .setParameter("GuarantorProfessional", appraisalForm.getGuarantorProfessional())
                .setParameter("GuarantorContactNo", appraisalForm.getGuarantorContactNo())
                .setParameter("GuarantorRelationshipWithApplicant", appraisalForm.getGuarantorRelationshipWithApplicant())
                .setParameter("GuarantorIdCardUpload", appraisalForm.getGuarantorIdCardUpload())
                .setParameter("GuarantorITRLastYear1Upload", appraisalForm.getGuarantorITRLastYear1Upload())
                .setParameter("GuarantorITRLastYear2Upload", appraisalForm.getGuarantorITRLastYear2Upload())
                .setParameter("GuarantorBankStatementUpload", appraisalForm.getGuarantorBankStatementUpload())
                .setParameter("GuarantorCibil", appraisalForm.getGuarantorCibil())
                .setParameter("GuarantorCibilUpload", appraisalForm.getGuarantorCibilUpload())
                .setParameter("GuarantorCurrentAddressHNo", appraisalForm.getGuarantorCurrentAddressHNo())
                .setParameter("GuarantorCurrentAddressFloor", appraisalForm.getGuarantorCurrentAddressFloor())
                .setParameter("GuarantorCurrentAddressStreet", appraisalForm.getGuarantorCurrentAddressStreet())
                .setParameter("GuarantorCurrentAddressLocality", appraisalForm.getGuarantorCurrentAddressLocality())
                .setParameter("GuarantorCurrentAddressLandmark", appraisalForm.getGuarantorCurrentAddressLandmark())
                .setParameter("GuarantorCurrentAddressPlace", appraisalForm.getGuarantorCurrentAddressPlace())
                .setParameter("GuarantorCurrentAddressDist", appraisalForm.getGuarantorCurrentAddressDist())
                .setParameter("GuarantorCurrentAddressPin", appraisalForm.getGuarantorCurrentAddressPin())
                .setParameter("GuarantorBusinessAddressShopName", appraisalForm.getGuarantorBusinessAddressShopName())
                .setParameter("GuarantorBusinessAddressHNo", appraisalForm.getGuarantorBusinessAddressHNo())
                .setParameter("GuarantorBusinessAddressFloor", appraisalForm.getGuarantorBusinessAddressFloor())
                .setParameter("GuarantorBusinessAddressStreet", appraisalForm.getGuarantorBusinessAddressStreet())
                .setParameter("GuarantorBusinessAddressLocality", appraisalForm.getGuarantorBusinessAddressLocality())
                .setParameter("GuarantorBusinessAddressLandmark", appraisalForm.getGuarantorBusinessAddressLandmark())
                .setParameter("GuarantorBusinessAddressPlace", appraisalForm.getGuarantorBusinessAddressPlace())
                .setParameter("GuarantorBusinessAddressDist", appraisalForm.getGuarantorBusinessAddressDist())
                .setParameter("GuarantorBusinessAddressPin", appraisalForm.getGuarantorBusinessAddressPin())
                .setParameter("GuarantorPermanentAddressHNo", appraisalForm.getGuarantorPermanentAddressHNo())
                .setParameter("GuarantorPermanentAddressFloor", appraisalForm.getGuarantorPermanentAddressFloor())
                .setParameter("GuarantorPermanentAddressStreet", appraisalForm.getGuarantorPermanentAddressStreet())
                .setParameter("GuarantorPermanentAddressLocality", appraisalForm.getGuarantorPermanentAddressLocality())
                .setParameter("GuarantorPermanentAddressLandmark", appraisalForm.getGuarantorPermanentAddressLandmark())
                .setParameter("GuarantorPermanentAddressPlace", appraisalForm.getGuarantorPermanentAddressPlace())
                .setParameter("GuarantorPermanentAddressDist", appraisalForm.getGuarantorPermanentAddressDist())
                .setParameter("GuarantorPermanentAddressPin", appraisalForm.getGuarantorPermanentAddressPin())
                .setParameter("applicationId", appraisalForm.getApplicationId())
                .executeUpdate();
    }

    public void UpdateImageUrlsInFXAppraisal(FXAppraisalForm appraisalForm)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "update FXAppraisalForm set HousePowerBillPhoto =:HousePowerBillPhoto,ShopPowerBillPhoto =:ShopPowerBillPhoto,RentAgreementPhoto1 =:RentAgreementPhoto1,RentAgreementPhoto2=:RentAgreementPhoto2,ShopLicencePhoto =:ShopLicencePhoto,InsidePicture1 =:InsidePicture1,InsidePicture2=:InsidePicture2,OutsidePicture1 =:OutsidePicture1,OutsidePicture2 =:OutsidePicture2,PurchaseBillPhoto1=:PurchaseBillPhoto1,PurchaseBillPhoto2 =:PurchaseBillPhoto2,SalesBillPhoto1 =:SalesBillPhoto1,SalesBillPhoto2=:SalesBillPhoto2,GuarantorPhoto =:GuarantorPhoto,GuarantorIDProofUpload =:GuarantorIDProofUpload,GuarantorAddressProofUpload =:GuarantorAddressProofUpload,GuarantorIncomeOrAssertUpload =:GuarantorIncomeOrAssertUpload,ApplicantPhoto =:ApplicantPhoto,HousePhoto =:HousePhoto,IDProofUpload =:IDProofUpload,AddressProofUpload=:AddressProofUpload where ApplicationId =:applicationId";
        session.createQuery(query)
                .setParameter("HousePowerBillPhoto", appraisalForm.getHousePowerBillPhoto())
                .setParameter("ShopPowerBillPhoto", appraisalForm.getShopPowerBillPhoto())
                .setParameter("RentAgreementPhoto1", appraisalForm.getRentAgreementPhoto1())
                .setParameter("RentAgreementPhoto2", appraisalForm.getRentAgreementPhoto2())
                .setParameter("ShopLicencePhoto", appraisalForm.getShopLicencePhoto())
                .setParameter("InsidePicture1", appraisalForm.getInsidePicture1())
                .setParameter("InsidePicture2", appraisalForm.getInsidePicture2())
                .setParameter("OutsidePicture1", appraisalForm.getOutsidePicture1())
                .setParameter("OutsidePicture2", appraisalForm.getOutsidePicture2())
                .setParameter("PurchaseBillPhoto1", appraisalForm.getPurchaseBillPhoto1())
                .setParameter("PurchaseBillPhoto2", appraisalForm.getPurchaseBillPhoto2())
                .setParameter("SalesBillPhoto1", appraisalForm.getSalesBillPhoto1())
                .setParameter("SalesBillPhoto2", appraisalForm.getSalesBillPhoto2())
                .setParameter("GuarantorPhoto", appraisalForm.getGuarantorPhoto())
                .setParameter("GuarantorIDProofUpload", appraisalForm.getGuarantorIDProofUpload())
                .setParameter("GuarantorAddressProofUpload", appraisalForm.getGuarantorAddressProofUpload())
                .setParameter("GuarantorIncomeOrAssertUpload", appraisalForm.getGuarantorIncomeOrAssertUpload())
                .setParameter("ApplicantPhoto", appraisalForm.getApplicantPhoto())
                .setParameter("HousePhoto", appraisalForm.getHousePhoto())
                .setParameter("IDProofUpload", appraisalForm.getIDProofUpload())
                .setParameter("AddressProofUpload", appraisalForm.getAddressProofUpload())
                .setParameter("applicationId", appraisalForm.getApplicationId())
                .executeUpdate();
    }

     public String getUploadedCibilReportUrl(long cbId) throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "select cibilReportUpload from CreditBureauData where  cbId=:cbId";
        return ((String) session.createQuery(query)
                .setParameter("cbId", cbId)
                .iterate().next());

    }
     public Object getAccountDetailsByCustId(Class cls,String custId)throws Exception{
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        String query = "from " + cls.getName() + " where cusId=:cusId";
        logger.info("Query:" + query);
        return session.createQuery(query)
                .setParameter("cusId", custId).uniqueResult();
    }

    public String getBcFloattSatement(String bcoId, String frmDate, String toDate) throws Exception {
        String result = "";
        CallableStatement csmt = null;
        Connection con=null;
        ResourceBundle rb = ResourceBundle.getBundle("com.uniphore.Resources//uniphoreResource");
        String driver = rb.getString("DRIVER");
        String url = rb.getString("url");
        Class.forName(driver);
        con = DriverManager.getConnection(url);
        csmt = con.prepareCall("{call Bco_Statement_Mobile(?,?,?)}");
        csmt.setString(1, bcoId);
        csmt.setString(2, frmDate);
        csmt.setString(3, toDate);
        ResultSet rs;
        rs = csmt.executeQuery();
        while (rs.next()) {
            result += rs.getString("trans_id") + "!";
            result += rs.getString("trans_type") + "!";
            result += rs.getString("trans_status") + "!";
            result += rs.getString("PreviousFloat_Amount") + "!";
            result += rs.getString("Trans_Amount") + "!";
            result += rs.getString("CurrentFloat_Amount") + "!";
            result += rs.getString("BCO_ID") + "!";
            result += rs.getString("BCO_Name") + "!";
            result += rs.getString("bank_associated") + "!";
            result += rs.getString("Trans_datetime") + "!";
            result += rs.getString("Service_Provider_name") + "!";
            result += rs.getString("FA_Remarks") + "!";
            result += rs.getString("Original_datetime") + "!";
            result += rs.getString("Status") + "#";
        }
        csmt.close();
        return result;
    }
}
