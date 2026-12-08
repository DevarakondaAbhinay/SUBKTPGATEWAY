/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.action;

import com.subk.dao.KotakInsuranceDataDao;
import com.subk.form.KotakInsuranceDataForm;
import com.subk.util.ParseInputStream;
import com.subk.validator.KotakInsuranceDataValidator;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * @author Ramakrishna
 */
public class Kotak_InsuranceData_Action extends Action {

   
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) {
        Logger logger = Logger.getLogger(Kotak_InsuranceData_Action.class);
        logger.info("##############-- Kotak Insurance data collection --##############");
        PrintWriter out = null;
        String finalResp = "";
        KotakInsuranceDataForm dataForm = new KotakInsuranceDataForm();
        try {
            out = response.getWriter();
            try {
                InputStream is = request.getInputStream();
                ParseInputStream pis = new ParseInputStream();
                HashMap<String, String> map = pis.parseByDom(is);
                System.out.println("map:"+map);
                dataForm.initializeParameters(map);
                logger.info("Bco Mobile:" + dataForm.getBcoMobile());
                logger.info("Application No:" + dataForm.getApplicationNo());
                logger.info("Title:" + dataForm.getTitle());
                logger.info("Surname:" + dataForm.getSurname());
                logger.info("Firstname:" + dataForm.getFirstName());
                logger.info("Middlename:" + dataForm.getMiddleName());
                logger.info("DOB:" + dataForm.getDob());
                logger.info("Gender:" + dataForm.getGender());
                logger.info("Maritalstatus:" + dataForm.getMaritalStatus());
                logger.info("MaidenName:" + dataForm.getMaidenName());
                logger.info("ContactNo:" + dataForm.getContactNo());
                logger.info("village:" + dataForm.getVillage());
                logger.info("mandal:" + dataForm.getMandal());
                logger.info("district:" + dataForm.getDistrict());
                logger.info("pincode:" + dataForm.getPincode());
            } catch (Exception e) {
                logger.error("Ex:" + e.getMessage());
                dataForm.setStatus("S5");
                dataForm.setReason("Invalid input data");
                finalResp = dataForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            KotakInsuranceDataValidator validator = new KotakInsuranceDataValidator();
            if (!validator.isValidBcoProfile(dataForm.getBcoMobile(), dataForm.getBcoPin())) {
                dataForm.setStatus("S5");
                dataForm.setReason(validator.getReason());
                finalResp = dataForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            if (dataForm.getApplicationNo() == null) {
                dataForm.setStatus("S5");
                dataForm.setReason("Application number is missing");
                finalResp = dataForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            Long appNo = Long.valueOf(dataForm.getApplicationNo());
            if (!validator.isValidApplicationNo(appNo)) {
                dataForm.setStatus("S5");
                dataForm.setReason(validator.getReason());
                finalResp = dataForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            KotakInsuranceDataDao dao = new KotakInsuranceDataDao();
            
            if (dao.isDuplicateApplicationNo(appNo)) {
                dataForm.setStatus("S5");
                dataForm.setReason("Duplicate application number");
                finalResp = dataForm.formTPResponse();
                out.println(finalResp);
                return mapping.findForward("");
            }
            
            int bcoId = dao.getBcoId(dataForm.getBcoId());
            dataForm.setBcoId(bcoId + "");


            boolean flag = dao.saveInsuranceData(dataForm);
            logger.info("Save details status:" + flag);

            if (!flag) {
                String reason = dao.getReason();
                logger.info("Fail reason:" + reason);
                dataForm.setStatus("S5");
                dataForm.setReason(reason);
            } else {
                dataForm.setStatus("00");
                dataForm.setReason("Success");
            }
            finalResp = dataForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");

        } catch (Exception e) {
            logger.error("Ex:" + e.getMessage());
            dataForm.setStatus("S5");
            dataForm.setReason("Unable to process request");
            finalResp = dataForm.formTPResponse();
            out.println(finalResp);
            return mapping.findForward("");
        } finally {
            logger.info("Final Response:" + finalResp);
            logger.info("--------  END ---------------");
        }
    }
}
