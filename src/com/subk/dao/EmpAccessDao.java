/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.uniphore.forms.StaffLoginForm;
import java.util.List;

/**
 *
 * @author Ramakrishna
 */
public class EmpAccessDao extends DatabaseDao {

    public StaffLoginForm getEmpProfile(String empMobile) {
        try {
            HibernateDAO hDao = new HibernateDAO();
            List list = hDao.loadObjectsList(StaffLoginForm.class, "staffMobile", empMobile);
            if (list.isEmpty()) {
                return null;
            } else {
                return (StaffLoginForm) list.get(0);
            }
        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            return null;
        }

    }

    public boolean updateEmpPin(String empMobile, String pin) {

        try {
            String qry = "update  Emp_Access set PIN='" + pin + "' where mobile='" + empMobile + "'";
            logger.info(qry);
            int reslt = executeUpdate(qry);
            if (reslt > 0) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
            return false;
        }


    }
}
