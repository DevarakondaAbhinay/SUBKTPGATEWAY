/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.uniphore.action;

import com.subk.dao.EmpAccessDao;
import com.subk.dao.HibernateDAO;
import com.subk.util.FingerPrint;
import com.subk.validator.EmpAccessValidator;
import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.forms.FSRegistrationForm;
import com.uniphore.forms.StaffLoginForm;
import com.uniphore.dao.ConnectionManager;
import java.util.HashMap;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.MessageResources;

/**
 *
 * @author Ramakrishna-IT
 */
public class FSRegistrationAction extends Action {

    com.uniphore.log.Log log = new com.uniphore.log.Log();
    Logger logger;

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
        logger = log.getLogger(FSRegistrationAction.class);

        logger.info("########## FS Registration ################");


        String staffMobile = null;
        String staffPin = null;
        String managerMobile = null;
        String managerPin = null;
        String fingerPrint = null;
        String serviceType = null;


        FSRegistrationForm fsForm = (FSRegistrationForm) form;
        MasterEncoderDecoder med = MasterEncoderDecoder.getInstance();



        if (fsForm.getServiceType() != null) {
            serviceType = med.decoder(fsForm.getServiceType());
            fsForm.setServiceType(serviceType);
        }
        logger.info("ServiceType:" + serviceType);

        if (fsForm.getStaffMobile() != null) {
            staffMobile = med.decoder(fsForm.getStaffMobile());
            fsForm.setStaffMobile(staffMobile);
        }
        logger.info("Staff Mobile:" + staffMobile);

        if (fsForm.getStaffPin() != null) {
            staffPin = med.decoder(fsForm.getStaffPin());
            fsForm.setStaffPin(staffPin);
        }
        logger.info("Staff Pin:" + staffPin);


        if (fsForm.getManagerMobile() != null) {
            managerMobile = med.decoder(fsForm.getManagerMobile());
            fsForm.setManagerMobile(managerMobile);
        }
        logger.info("managerMobile:" + managerMobile);


        if (fsForm.getManagerPin() != null) {
            managerPin = med.decoder(fsForm.getManagerPin());
            fsForm.setManagerPin(managerPin);
        }
        logger.info("managerPin:" + managerPin);


        if (fsForm.getFingerPrint() != null) {
            fingerPrint = (fsForm.getFingerPrint());

        }
        System.out.println("fingerPrint:" + fingerPrint);




        if (!serviceType.equalsIgnoreCase("109")) {

            fsForm.setStatus("S1");
            fsForm.setReason("Invalid ServiceType");
            logger.info("Reason :Invalid ServiceType");
            logger.info("*****************END*****************");
            return mapping.findForward("response");
        }


        if (managerMobile.length() != 10) {
            fsForm.setStatus("S1");
            fsForm.setReason("Invalid managerMobile");
            logger.info("Reason :Invalid managerMobile");
            logger.info("*****************END*****************");
            return mapping.findForward("response");
        }


        if (managerPin.length() != 4) {
            fsForm.setStatus("S1");
            fsForm.setReason("Invalid managerPin");
            logger.info("Reason :Invalid managerPin");
            logger.info("*****************END*****************");
            return mapping.findForward("response");
        }

        if (staffMobile.length() != 10) {
            fsForm.setStatus("S1");
            fsForm.setReason("Invalid StaffMobile");
            logger.info("Reason :Invalid StaffMobile");
            logger.info("*****************END*****************");
            return mapping.findForward("response");
        }


        if (staffPin.length() != 4) {
            fsForm.setStatus("S1");
            fsForm.setReason("Invalid staffPin");
            logger.info("Reason :Invalid staffPin");
            logger.info("*****************END*****************");
            return mapping.findForward("response");
        }


        HibernateDAO hDao = new HibernateDAO();
        try {


            StaffLoginForm staffcourse = null;


            try {

//            List status = session.createQuery("from StaffLoginForm slf  where mobile='" + managerMobile + "'").list();
                List status = hDao.loadObjectsList(StaffLoginForm.class, "mobile", managerMobile);

                for (int i = 0; i < status.size(); i++) {
                    staffcourse = (StaffLoginForm) status.get(i);
                }
                System.out.println("ManagerBank" + staffcourse.getStaffBank());
                System.out.println("" + staffcourse.getStaffPin());
                System.out.println("MangerAccess" + staffcourse.getStaffAccess());
                System.out.println("MangerName" + staffcourse.getStaffName());
                System.out.println("MangerID" + staffcourse.getStaffID());
            } catch (Exception err) {
                System.out.println("ERROR :: " + err);
                fsForm.setStatus("S1");
                fsForm.setReason("No Manager found with this details");
                logger.info("Reason :No Manager found with this details");
                logger.info("*****************END*****************");
                return mapping.findForward("response");
            }
            if (!staffcourse.getStaffPin().equals(managerPin)) {
                fsForm.setStatus("S1");
                fsForm.setReason("Authentication Failed");
                logger.info("Reason :Authentication Failed");
                logger.info("*****************END*****************");
                return mapping.findForward("response");
            }
            if (!staffcourse.getStaffAccess().equalsIgnoreCase("FS")) {
                fsForm.setStatus("S1");
                fsForm.setReason("Not authorized to do Registration");
                logger.info("Reason :Not authorized to do Registration");
                logger.info("*****************END*****************");
                return mapping.findForward("response");
            }
            try {
                MessageResources messageResources = getResources(request);
                String fp_Through_TP = messageResources.getMessage("FP_TP");
                String fp_Server_Url = messageResources.getMessage("BIOMETRIC_SERVICE_URL");
                if (fp_Through_TP != null && fp_Through_TP.equalsIgnoreCase("1")) {
                    if (fingerPrint == null) {
                        fsForm.setStatus("S1");
                        fsForm.setReason("FS fingerPrint is missed");
                        logger.info("Reason :FS fingerPrint is missed");
                        logger.info("*****************END*****************");
                        return mapping.findForward("response");
                    }
                    FingerPrint fpObj = new FingerPrint(logger);

                    HashMap regStatusHM = fpObj.fpRegisration(fp_Server_Url, staffcourse.getStaffID(), staffMobile, fingerPrint, "000000");
                    String responseCode = regStatusHM.get("STATUS").toString();
                    if (!responseCode.equalsIgnoreCase("00")) {
                        String reason = regStatusHM.get("REASON").toString();
                        fsForm.setStatus("S1");
                        fsForm.setReason(reason);
                        logger.info("Reason :" + reason);
                        logger.info("*****************END*****************");
                        return mapping.findForward("response");
                    }
                }
            } catch (Exception e) {
                fsForm.setStatus("S2");
                fsForm.setReason("FS finger print registration failed " + e);
                logger.info("FS finger print registration failed " + e);
                logger.info("*****************END*****************");
                return mapping.findForward("response");
            }




       /*     con = ConnectionManager.getHibernateSession("SUBKDB").connection();
            st = con.createStatement();
            String getNameqry = "SELECT name FROM Emp_Access WHERE (mobile = '" + staffMobile + "')";
            logger.info(getNameqry);
            rs = st.executeQuery(getNameqry);
            while (!rs.next()) {
                fsForm.setStatus("S1");
                fsForm.setReason("Invaild FS");
                logger.info("Reason :Invaild FS");
                logger.info("*****************END*****************");
                return mapping.findForward("response");
            }
            */
            
            EmpAccessValidator empValidator=new EmpAccessValidator();
            if(!empValidator.isValidEmp(staffMobile)){
                 fsForm.setStatus("S1");
                fsForm.setReason("Invaild FS");
                logger.info("Reason :Invaild FS");
                logger.info("*****************END*****************");
                return mapping.findForward("response");
            }
            
            
            
//            String qry = "update  Emp_Access set PIN='" + staffPin + "' where mobile='" + staffMobile + "'";
//            logger.info(qry);
//            System.out.println("Query Rslt : " + qry);
//            st.executeUpdate(qry);
            
            
            EmpAccessDao empDao=new EmpAccessDao();
            if(!empDao.updateEmpPin(staffMobile, staffPin)){
                  fsForm.setStatus("S5");
                fsForm.setReason("Unable update pin");
                logger.info("Reason :Unable update pin");
                 logger.info("*****************END*****************");
                return mapping.findForward("response");
            }
            



            fsForm.setStatus("00");
            fsForm.setReason("SUCCESS");
            logger.info("Reason :SUCCESS");
            logger.info("*****************END*****************");
            return mapping.findForward("response");


        } catch (Exception e) {
            e.printStackTrace();

            fsForm.setStatus("S2");
            fsForm.setReason("Failed to Register FS " + e);
            logger.info("Failed to Register FS " + e);
            logger.info("*****************END*****************");
            return mapping.findForward("response");
        }
    }
}
