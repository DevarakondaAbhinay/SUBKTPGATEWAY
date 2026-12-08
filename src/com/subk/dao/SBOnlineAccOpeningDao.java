/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.action.SBAccountOpeningAPIAction;
import com.subk.util.MyException;
import com.subk.util.UBILoanConstants;
import com.uniphore.dao.ConnectionManager;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author abhilashd
 */
public class SBOnlineAccOpeningDao extends DatabaseDao {

    private Logger log = Logger.getLogger(SBOnlineAccOpeningDao.class);
    private Session session;
    private final String APPLICATION_NAME = "SUBKDB";

    public int Customervalidationcheck(String aadharno, String custmobileno) throws Exception {
        log.info("**************Customervalidationcheck Dao Start************ ");

        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        int count = 0;
        try {
            String query = "select count(userreferenceNumber) from SBAccount where AadhaarNumber=:aadhaarNumber and accountopenstatus =:accountopenstatus";
            count = (Integer) session.createQuery(query)
                    .setParameter("aadhaarNumber", aadharno)
                    .setParameter("accountopenstatus", "Success")
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();

        }
        System.out.println("Count from DB::::::::::::::   " + count);
        log.info("**************Customervalidationcheck Dao End************* ");
        return count;
    }

    public Long saveOrUpdateObject(Object object) throws Exception {
        log.info("**************SB Online Account Opening saveOrUpdateObject Dao Start************ ");
//        session=getSession();
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        Long userrefNumber = (Long) session.save(object);
        System.out.println("saveOrUpdateObject    " + userrefNumber);
        session.flush(); 
        session.clear();
        log.info("************** SB Online Account Opening saveOrUpdateObject Dao End************ ");
        return userrefNumber;
    }

    public void UpdateSBAccountopeningObject(Object object) throws Exception {
        log.info("**************SB Online Account Opening UpdateObject Dao Start************ ");
//        session=getSession();
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        session.saveOrUpdate(object);
        session.flush();
        session.clear();
        log.info("************** SB Online Account Opening UpdateObject Dao End************ ");
    }

    public int Customermobilenovalidationcheck(String aadharno, String custmobileno) throws Exception {
        log.info("**************Customervalidationcheck Dao Start************ ");

        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        int count = 0;
        try {
            String query = "select count(userreferenceNumber) from SBAccount where custMobile=:custMobile and accountopenstatus =:accountopenstatus";
            count = (Integer) session.createQuery(query)
                    .setParameter("custMobile", custmobileno)
                    .setParameter("accountopenstatus", "Success")
                    .uniqueResult();
            System.out.println("Mobile No Count "+count);
        } catch (Exception e) {
            e.printStackTrace();

        }
        System.out.println("Count from DB::::::::::::::   " + count);
        log.info("**************Customervalidationcheck Dao End************* ");
        return count;
    }

    public String getSBLocationDistrictsByStateCode(String stateCode) throws Exception {
        StringBuilder resp = new StringBuilder();
        List<HashMap> maplist = new ArrayList<>();
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        try {
            Query query1 = session.createSQLQuery("select districtID, districtDesc from SB_District_Master where stateid='" + stateCode + "' group by districtID, districtDesc");
            List<Object[]> list = query1.list();
            if (list.isEmpty()) {
                reason = "District Details not found";
                return null;
            }
            for (Object[] obj : list) {
                int i = 0;
                int districtid = ((Integer) obj[i++]);
                String desc = ((String) obj[i++]);
                HashMap hashMap = new HashMap();
                hashMap.put("districtDesc", desc);
                hashMap.put("districtID", districtid);
                maplist.add(hashMap);
            }
            System.out.println("Listtttttttttttttt   " + maplist.toString());
            for (HashMap map : maplist) {
                resp.append(map.get("districtDesc")).append("|").append(map.get("districtID")).append("#");
            }

            return resp.toString();

        } catch (Exception e) {
            e.printStackTrace();
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get details";
            return null;
        }
    }

    public String getSBLocationSubdistrictsByDistrictCode(String districtCode) throws Exception {
        StringBuilder resp = new StringBuilder();
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        List<HashMap> maplist = new ArrayList<>();
        try {
            Query query = session.createSQLQuery("select subdistrictID, subdistrictDesc from SB_SubDistrict_Master where districtID='" + districtCode + "' group by subdistrictID, subdistrictDesc");
            List<Object[]> list = query.list();
            if (list.isEmpty()) {
                reason = "SubDistrict Details not found";
                return null;
            }
            for (Object[] obj : list) {
                int i = 0;
                int subdistrictID = ((Integer) obj[i++]);
                String subdistrictDesc = ((String) obj[i++]);
                HashMap hashMap = new HashMap();
                hashMap.put("subdistrictDesc", subdistrictDesc);
                hashMap.put("subdistrictID", subdistrictID);
                maplist.add(hashMap);
            }
            for (HashMap map : maplist) {
                resp.append(map.get("subdistrictDesc")).append("|").append(map.get("subdistrictID")).append("#");
            }
            return resp.toString();

        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get details";
            return null;
        }
    }

    public String getSBLocationVillageCodeBySubdistrictCode(String subdistrictCode) throws Exception  {
        StringBuilder resp = new StringBuilder();
        List<HashMap> maplist = new ArrayList<>();
         session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
        try {
            Query query = session.createSQLQuery("select villageID, villageDesc from SB_Village_Master where subdistrictID='" + subdistrictCode + "' group by villageID, villageDesc");
            List<Object[]> list = query.list();
            if (list.isEmpty()) {
                reason = "Village Details not found";
                return null;
            }
            for (Object[] obj : list) {
                int i = 0;
                int villageID = ((Integer) obj[i++]);
                String villageDesc = ((String) obj[i++]);
                HashMap hashMap = new HashMap();
                hashMap.put("villageDesc", villageDesc);
                hashMap.put("villageID", villageID);
                maplist.add(hashMap);
            }
            for (HashMap map : maplist) {
                resp.append(map.get("villageDesc")).append("|").append(map.get("villageID")).append("#");
            }
            return resp.toString();
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get details";
            return null;
        }
    }

    public String getAccOpeningRefNumber(long userreferenceNumber) throws SQLException, Exception{
        log.info("**************getting usrRefforAccopen Dao Start************* ");
        String usrRefforAccopen = null;
        session = ConnectionManager.getCheckHBSession(getSession(), APPLICATION_NAME);
            Query query = session.createSQLQuery("Select ReferenceNoForAccountOpen FROM  SB_Online_Accountopening where UserReferenceNumber ="+ userreferenceNumber);
              List<String> list = query.list();
            if (list.isEmpty()) {
                return null;
            }
            usrRefforAccopen = list.get(0);
            log.info("UsrRefforAccopen " + usrRefforAccopen);
        log.info("**************getting usrRefforAccopen Dao End************* ");
        return usrRefforAccopen;
    }
}
