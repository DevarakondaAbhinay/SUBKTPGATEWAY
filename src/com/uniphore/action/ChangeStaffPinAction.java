package com.uniphore.action;

import com.subk.dao.EmpAccessDao;
import com.subk.validator.EmpAccessValidator;
import com.subk.validator.FieldStaffValidator;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;


import com.uniphore.base64Coder.MasterEncoderDecoder;
import com.uniphore.dao.ConnectionManager;

public class ChangeStaffPinAction {

    public static com.uniphore.log.Log log = new com.uniphore.log.Log();
    Logger logger = log.getLogger(ChangeStaffPinAction.class);
    MasterEncoderDecoder mes = MasterEncoderDecoder.getInstance();

    public synchronized int changeCusPin(HttpServletRequest request, String staffMobile, String newPin) throws Exception {

        logger.info("@@@@@@@@@@@@@@@@@@@@@@@@@@@@CHANGE STAFF PIN - ACTION@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
        EmpAccessDao empDao = null;
        try {
            //Validation 1 : Service Provider
            staffMobile = mes.decoder(staffMobile);
            newPin = mes.decoder(newPin);
            String staffName = "";
            System.out.println("Trans type --> " + staffMobile);
            System.out.println("newPin     --> " + newPin);

            if (staffMobile == null || staffMobile.equals("") || newPin == null || newPin.equals("")) {
                request.setAttribute("status", "Inputfail");
                request.setAttribute("error", "Pass all param");
                logger.info("Resp : Pass all param");
                return 1;
            }

            //validate staff mobile number
            if (staffMobile.length() != 10) {
                request.setAttribute("status", "Invalid_mobilenos");
                request.setAttribute("staffMobile", staffMobile);
                request.setAttribute("error", "Mobile Number Should be 10 digit");
                logger.info("Resp : Invalid mobile Number");
                return 1;

            }

            //validate New Pin number
            if (newPin.length() != 4) {
                request.setAttribute("status", "Invalid_Pin");
                request.setAttribute("staffMobile", staffMobile);
                request.setAttribute("error", "New Pin Should be 4 digit");
                logger.info("Resp : Invalid Invalid_Pin Number");
                return 1;

            }


            /*    con = ConnectionManager.getHibernateSession("SUBKDB").connection();
             st = con.createStatement();
             String getNameqry = "SELECT name FROM Emp_Access WHERE (mobile = '" + staffMobile + "')";
             logger.info(getNameqry);
             ResultSet rs = st.executeQuery(getNameqry);
             while (rs.next()) {
             staffName = rs.getString(1).toString();
             logger.info("staffName:" + staffName);
             }
             if (staffName.equals("")) {
             request.setAttribute("status", "FPfail");
             request.setAttribute("staffMobile", staffMobile);
             request.setAttribute("error", "Invaild FS");
             logger.info("Resp : Invaild FS");
             return 1;
             }
             */


            EmpAccessValidator empValidator = new EmpAccessValidator();
            if (!empValidator.isValidEmp(staffMobile)) {
                request.setAttribute("status", "FPfail");
                request.setAttribute("staffMobile", staffMobile);
                request.setAttribute("error", "Invaild FS");
                logger.info("Resp : Invaild FS");
                return 1;
            }





//            String qry = "update  Emp_Access set PIN='" + newPin + "' where mobile='" + staffMobile + "'";
//            logger.info(qry);
//            System.out.println("Query Rslt : " + qry);
//            st.executeUpdate(qry);

            empDao = new EmpAccessDao();
            if (!empDao.updateEmpPin(staffMobile, newPin)) {
                request.setAttribute("status", "FPfail");
                request.setAttribute("staffMobile", staffMobile);
                request.setAttribute("error", "Unable to update pin");
                logger.info("Resp : Unable to update pin");
                return 1;
            }



            request.setAttribute("staffMobile", staffMobile);
            request.setAttribute("staffName", staffName);
            request.setAttribute("status", "SUCCESS");
            logger.info("Resp :update success");
        } catch (Exception e) {
            request.setAttribute("status", "fail");
            request.setAttribute("error", "Due to Technical error.");
            logger.info(e + "");
        } finally {
            if (empDao != null) {
                empDao.closeDBConnections();
            }
        }

        return 1;
    }
}
