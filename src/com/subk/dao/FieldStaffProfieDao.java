/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.dao;

import com.subk.form.FieldStaffLoginForm;

/**
 *
 * @author RK
 */
public class FieldStaffProfieDao extends HibernateDAO {

    public FieldStaffLoginForm getStaffprofile(int empId) {
        try {
            Object object = loadObject(FieldStaffLoginForm.class, empId);
            if (object == null) {
                reason = "Staff profile not found";
                logger.info(reason);
                return null;
            } else {
                return (FieldStaffLoginForm) object;

            }
        } catch (Exception e) {
            logger.error("Ex in getStaffProfile():" + e.getMessage());
            return null;

        }

    }
}
