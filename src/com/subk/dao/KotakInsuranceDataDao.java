/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.KotakInsuranceDataForm;
import com.subk.util.DateTimeUtil;
import com.subk.util.MyException;
import com.uniphore.forms.BCOLoginForm;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class KotakInsuranceDataDao extends TransactionDao {

    public boolean saveInsuranceData(KotakInsuranceDataForm dForm) {
        try {

            String query = "insert into KotakInsuranceData(ApplicationNo,BcoId,DateTime,Title,Surname,FirstName,MiddleName,DOB,Gender,MaritalStatus,MaidenName,ContactNo,Village,Mandal,District,Pincode,Remarks) values  (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            logger.info(query);
            Connection con = getConnection1();
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, dForm.getApplicationNo());
            pstmt.setString(2, dForm.getBcoId());
            pstmt.setString(3, DateTimeUtil.getDateTime());
            pstmt.setString(4, dForm.getTitle());
            pstmt.setString(5, dForm.getSurname());
            pstmt.setString(6, dForm.getFirstName());
            pstmt.setString(7, dForm.getMiddleName());
            pstmt.setString(8, dForm.getDob());
            pstmt.setString(9, dForm.getGender());
            pstmt.setString(10, dForm.getMaritalStatus());
            pstmt.setString(11, dForm.getMaidenName());
            pstmt.setString(12, dForm.getContactNo());
            pstmt.setString(13, dForm.getVillage());
            pstmt.setString(14, dForm.getMandal());
            pstmt.setString(15, dForm.getDistrict());
            pstmt.setString(16, dForm.getPincode());
            pstmt.setString(17, dForm.getRemarks());

            int rslt = pstmt.executeUpdate();;
            if (rslt > 0) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to save InsuranceData";
            return false;
        }
    }

    public BCOLoginForm getBcoProfile(String bcoMobile) {
        HibernateDAO hDao = new HibernateDAO();
        try {
            BCOLoginForm profileForm = (BCOLoginForm) hDao.loadObject(BCOLoginForm.class, bcoMobile);
            return profileForm;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            return null;
        } finally {
            hDao.closeDBConnections();
        }

    }

    public List getAllowedSeries() {
        try {
            String selectQuery = "select StartNo,EndNo from KotakInsuranceAppNoAllowSeries  where Status='1'";
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                reason = "Application number series not configured";
                return null;
            }
            return list;
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            reason = "Unable to get application number series";
            return null;
        }
    }
    
    
     public boolean isDuplicateApplicationNo(long applicationNo) {
        try {
            String selectQuery = "select * from KotakInsuranceData  where ApplicationNo="+applicationNo;
            logger.info(selectQuery);
            List list = executeRawQuery(selectQuery);
            logger.info("List:" + list);
            if (list.isEmpty()) {
                return false;
            }else{
                return true;
            }
        } catch (Exception e) {
            logger.error(MyException.getExceptionLog(e));
            return true;
        }
    }
}
