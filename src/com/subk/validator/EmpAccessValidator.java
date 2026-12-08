/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.validator;

import com.subk.dao.EmpAccessDao;
import com.uniphore.forms.StaffLoginForm;
import com.uniphore.log.Log;
import org.apache.log4j.Logger;

/**
 *
 * @author Ramakrishna
 */
public class EmpAccessValidator {

    Logger logger = new Log().getLogger(EmpAccessValidator.class);

    public boolean isValidEmp(String empMobile) {
        try {
            EmpAccessDao empDao = new EmpAccessDao();
            StaffLoginForm profile = empDao.getEmpProfile(empMobile);
            if (profile == null) {
                return false;
            } else {
                return true;
            }

        } catch (Exception e) {
            logger.error("ex:" + e.getMessage());
            return false;
        }

    }
}
